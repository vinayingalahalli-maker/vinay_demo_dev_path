// Vehicle Service Digital Twin — stateful local mock
// Sources: index.yaml, postman/collections/Vehicle Service Collection/*.request.yaml
//          + all .resources/*/examples/*.example.yaml
//
// pm.state keys (namespace: vehicle-service)
//   vehicle-service:vehicles  — JSON array of vehicle objects
//   vehicle-service:nextId    — integer auto-increment counter

const http = require('http');
const PORT = process.env.PORT || 4500;

// ─── helpers ────────────────────────────────────────────────────────────────

function json(res, status, body) {
  const payload = JSON.stringify(body);
  res.writeHead(status, { 'Content-Type': 'application/json' });
  res.end(payload);
}

function readBody(req) {
  return new Promise((resolve) => {
    let raw = '';
    req.on('data', (chunk) => { raw += chunk; });
    req.on('end', () => {
      try { resolve(JSON.parse(raw)); }
      catch (_) { resolve(null); }
    });
  });
}

// Seed data mirrors the canonical examples in the collection
const SEED_VEHICLES = [
  { id: 1, nickName: 'The Lisa Marie', vin: '4M2DV11W4RDJ53329',
    make: 'Mercury', model: 'Villager', year: '1994', miles: 159864 },
  { id: 2, nickName: 'Dolly', vin: 'JN8AZ2KR1AT169594',
    make: 'Nissan', model: 'Cube', year: '2010', miles: 59000 }
];

// ─── state initialisation ───────────────────────────────────────────────────

async function getState() {
  let vehicles = await pm.state.get('vehicle-service:vehicles');
  let nextId   = await pm.state.get('vehicle-service:nextId');
  if (!vehicles) {
    vehicles = JSON.parse(JSON.stringify(SEED_VEHICLES));
    nextId   = SEED_VEHICLES.length + 1;
    await pm.state.set('vehicle-service:vehicles', vehicles);
    await pm.state.set('vehicle-service:nextId',   nextId);
  }
  return { vehicles, nextId };
}

async function saveVehicles(vehicles) {
  await pm.state.set('vehicle-service:vehicles', vehicles);
}

async function saveNextId(nextId) {
  await pm.state.set('vehicle-service:nextId', nextId);
}

// ─── request handler ────────────────────────────────────────────────────────

const server = http.createServer(async (req, res) => {
  const { method, url } = req;

  // strip query string for routing
  const path = url.split('?')[0];

  // ── @endpoint GET /vehicles ──────────────────────────────────────────────
  if (method === 'GET' && path === '/vehicles') {
    const { vehicles } = await getState();
    if (vehicles.length === 0) {
      res.writeHead(204);
      res.end();
      return;
    }
    json(res, 200, vehicles);
    return;
  }

  // ── @endpoint POST /vehicles ─────────────────────────────────────────────
  if (method === 'POST' && path === '/vehicles') {
    const body = await readBody(req);
    if (!body || !body.vin) {
      json(res, 400, { message: 'Request body missing required attribute: vin' });
      return;
    }
    const { vehicles, nextId } = await getState();
    const duplicate = vehicles.find((v) => v.vin === body.vin);
    if (duplicate) {
      json(res, 409, {
        message: `Vehicle with VIN ${body.vin} already exists. Existing vehicle ID: ${duplicate.id}`
      });
      return;
    }
    const newVehicle = {
      id:       nextId,
      nickName: body.nickName || '',
      vin:      body.vin,
      make:     body.make    || '',
      model:    body.model   || '',
      year:     body.year    || '',
      miles:    body.miles   !== undefined ? body.miles : 0
    };
    vehicles.push(newVehicle);
    await saveVehicles(vehicles);
    await saveNextId(nextId + 1);
    json(res, 201, newVehicle);
    return;
  }

  // ── @endpoint GET /vehicles/:id ──────────────────────────────────────────
  if (method === 'GET' && /^\/vehicles\/[^/]+$/.test(path)) {
    const id = parseInt(path.split('/')[2], 10);
    const { vehicles } = await getState();
    const vehicle = vehicles.find((v) => v.id === id);
    if (!vehicle) {
      json(res, 404, { message: `Vehicle with id: ${id} not found.` });
      return;
    }
    json(res, 200, vehicle);
    return;
  }

  // ── @endpoint PATCH /vehicles/:id ────────────────────────────────────────
  if (method === 'PATCH' && /^\/vehicles\/[^/]+$/.test(path)) {
    const id   = parseInt(path.split('/')[2], 10);
    const body = await readBody(req);
    if (!body || Object.keys(body).length === 0) {
      json(res, 400, { message: 'No request body.' });
      return;
    }
    const { vehicles } = await getState();
    const idx = vehicles.findIndex((v) => v.id === id);
    if (idx === -1) {
      json(res, 404, { message: `Vehicle with id: ${id} not found.` });
      return;
    }
    // Merge only recognised fields (partial update)
    const allowed = ['nickName', 'vin', 'make', 'model', 'year', 'miles'];
    allowed.forEach((field) => {
      if (body[field] !== undefined) vehicles[idx][field] = body[field];
    });
    await saveVehicles(vehicles);
    json(res, 200, vehicles[idx]);
    return;
  }

  // ── @endpoint DELETE /vehicles/:id ───────────────────────────────────────
  if (method === 'DELETE' && /^\/vehicles\/[^/]+$/.test(path)) {
    const id = parseInt(path.split('/')[2], 10);
    const { vehicles } = await getState();
    const idx = vehicles.findIndex((v) => v.id === id);
    if (idx === -1) {
      json(res, 404, { message: `Vehicle with id: ${id} not found.` });
      return;
    }
    vehicles.splice(idx, 1);
    await saveVehicles(vehicles);
    res.writeHead(204);
    res.end();
    return;
  }

  // ── @endpoint GET /health ────────────────────────────────────────────────
  if (method === 'GET' && path === '/health') {
    const { vehicles } = await getState();
    json(res, 200, { status: 'ok', service: 'Vehicle Service Digital Twin', vehicleCount: vehicles.length });
    return;
  }

  // ── 404 fallback ─────────────────────────────────────────────────────────
  json(res, 404, { message: `Route not found: ${method} ${path}` });
});

server.listen(PORT);