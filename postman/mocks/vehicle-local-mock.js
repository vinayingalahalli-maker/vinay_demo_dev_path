const http = require('http');
const PORT = process.env.PORT || 4500;

const server = http.createServer((req, res) => {

  // @endpoint POST /vehicles
  if (pm.mock.matchRequest('postman/collections/Vehicle Service Collection/Create a vehicle.request.yaml', req)) {
    return pm.mock.sendExample('postman/collections/Vehicle Service Collection/.resources/Create a vehicle.resources/examples/201 - Success.example.yaml', res);
  }
  if (pm.mock.matchRequest('postman/collections/Vehicle Service Collection/Create a vehicle.request.yaml', req)) {
    return pm.mock.sendExample('postman/collections/Vehicle Service Collection/.resources/Create a vehicle.resources/examples/409 - Vehicle already exists.example.yaml', res);
  }
  if (pm.mock.matchRequest('postman/collections/Vehicle Service Collection/Create a vehicle.request.yaml', req)) {
    return pm.mock.sendExample('postman/collections/Vehicle Service Collection/.resources/Create a vehicle.resources/examples/400 - Missing required attribute.example.yaml', res);
  }
  if (pm.mock.matchRequest('postman/collections/Vehicle Service Collection/Create a vehicle.request.yaml', req)) {
    return pm.mock.sendExample('postman/collections/Vehicle Service Collection/.resources/Create a vehicle.resources/examples/500 - Unexpected error.example.yaml', res);
  }

  // @endpoint GET /vehicles/:id
  if (pm.mock.matchRequest('postman/collections/Vehicle Service Collection/Retrieve a vehicle.request.yaml', req)) {
    return pm.mock.sendExample('postman/collections/Vehicle Service Collection/.resources/Retrieve a vehicle.resources/examples/200 - Success.example.yaml', res);
  }
  if (pm.mock.matchRequest('postman/collections/Vehicle Service Collection/Retrieve a vehicle.request.yaml', req)) {
    return pm.mock.sendExample('postman/collections/Vehicle Service Collection/.resources/Retrieve a vehicle.resources/examples/404 - Not found.example.yaml', res);
  }
  if (pm.mock.matchRequest('postman/collections/Vehicle Service Collection/Retrieve a vehicle.request.yaml', req)) {
    return pm.mock.sendExample('postman/collections/Vehicle Service Collection/.resources/Retrieve a vehicle.resources/examples/500 - Unexpected error.example.yaml', res);
  }

  // @endpoint PATCH /vehicles/:id
  if (pm.mock.matchRequest('postman/collections/Vehicle Service Collection/Update a collection.request.yaml', req)) {
    return pm.mock.sendExample('postman/collections/Vehicle Service Collection/.resources/Update a collection.resources/examples/200 - Success.example.yaml', res);
  }
  if (pm.mock.matchRequest('postman/collections/Vehicle Service Collection/Update a collection.request.yaml', req)) {
    return pm.mock.sendExample('postman/collections/Vehicle Service Collection/.resources/Update a collection.resources/examples/400 - Missing request body.example.yaml', res);
  }
  if (pm.mock.matchRequest('postman/collections/Vehicle Service Collection/Update a collection.request.yaml', req)) {
    return pm.mock.sendExample('postman/collections/Vehicle Service Collection/.resources/Update a collection.resources/examples/500 - Unexpected error.example.yaml', res);
  }

  // @endpoint DELETE /vehicles/:id
  if (pm.mock.matchRequest('postman/collections/Vehicle Service Collection/Delete a vehicle.request.yaml', req)) {
    return pm.mock.sendExample('postman/collections/Vehicle Service Collection/.resources/Delete a vehicle.resources/examples/204 - Success.example.yaml', res);
  }
  if (pm.mock.matchRequest('postman/collections/Vehicle Service Collection/Delete a vehicle.request.yaml', req)) {
    return pm.mock.sendExample('postman/collections/Vehicle Service Collection/.resources/Delete a vehicle.resources/examples/500 - Unexpected error.example.yaml', res);
  }

  // @endpoint GET /vehicles
  if (pm.mock.matchRequest('postman/collections/Vehicle Service Collection/Get all vehicles.request.yaml', req)) {
    return pm.mock.sendExample('postman/collections/Vehicle Service Collection/.resources/Get all vehicles.resources/examples/200 - Success.example.yaml', res);
  }
  if (pm.mock.matchRequest('postman/collections/Vehicle Service Collection/Get all vehicles.request.yaml', req)) {
    return pm.mock.sendExample('postman/collections/Vehicle Service Collection/.resources/Get all vehicles.resources/examples/500 - Unexpected error.example.yaml', res);
  }

  res.writeHead(404, { 'Content-Type': 'application/json' });
  res.end(JSON.stringify({ error: 'Endpoint not defined' }));
});

server.listen(PORT);
