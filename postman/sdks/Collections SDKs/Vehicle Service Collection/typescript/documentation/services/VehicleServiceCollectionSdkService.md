# VehicleServiceCollectionSdkService

A list of all methods in the `VehicleServiceCollectionSdkService` service. Click on the method name to view detailed information about that method.

| Methods                                 | Description                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| :-------------------------------------- | :------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| [createAVehicle](#createavehicle)       | Creates a new vehicle record in the system. **Headers** \| Key \| Value \| \|-----\|-------\| \| Content-Type \| application/json \| \| Accept \| application/json \| **Request Body (JSON)** \| Field \| Type \| Description \| \|-------\|------\|-------------\| \| nickName \| string \| A friendly name for the vehicle \| \| vin \| string \| Vehicle Identification Number (17 characters) \| \| make \| string \| Manufacturer of the vehicle (e.g. Mercury) \| \| model \| string \| Model name of the vehicle (e.g. Villager) \| \| year \| string \| Model year of the vehicle (e.g. "1994") \| \| miles \| number \| Current odometer reading in miles \| **Example Request Body** `json {   "nickName": "The Lisa Marie",   "vin": "4M2DV11W4RDJ53329",   "make": "Mercury",   "model": "Villager",   "year": "1994",   "miles": 159864 } ` **Responses** \| Status \| Description \| \|--------\|-------------\| \| 201 Created \| Vehicle successfully created. Returns the new vehicle object. \| \| 400 Bad Request \| Invalid or missing fields in the request body. \|                                                                                                                     |
| [retrieveAVehicle](#retrieveavehicle)   | Retrieves a single vehicle record by its unique identifier. **Path Parameters** \| Parameter \| Type \| Description \| \|-----------\|------\|-------------\| \| id \| string \| The unique ID of the vehicle to retrieve \| **Headers** \| Key \| Value \| \|-----\|-------\| \| Accept \| application/json \| **Responses** \| Status \| Description \| \|--------\|-------------\| \| 200 OK \| Returns the vehicle object matching the given ID. \| \| 404 Not Found \| No vehicle found with the specified ID. \|                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| [updateACollection](#updateacollection) | Partially updates an existing vehicle record. Only the fields provided in the request body will be updated. **Path Parameters** \| Parameter \| Type \| Description \| \|-----------\|------\|-------------\| \| id \| string \| The unique ID of the vehicle to update \| **Headers** \| Key \| Value \| \|-----\|-------\| \| Content-Type \| application/json \| \| Accept \| application/json \| **Request Body (JSON)** Send only the fields you wish to update. All fields are optional. \| Field \| Type \| Description \| \|-------\|------\|-------------\| \| nickName \| string \| A friendly name for the vehicle \| \| vin \| string \| Vehicle Identification Number (17 characters) \| \| make \| string \| Manufacturer of the vehicle \| \| model \| string \| Model name of the vehicle \| \| year \| string \| Model year of the vehicle \| \| miles \| number \| Current odometer reading in miles \| **Responses** \| Status \| Description \| \|--------\|-------------\| \| 200 OK \| Vehicle successfully updated. Returns the updated vehicle object. \| \| 400 Bad Request \| Invalid fields in the request body. \| \| 404 Not Found \| No vehicle found with the specified ID. \| |
| [deleteAVehicle](#deleteavehicle)       | Permanently deletes a vehicle record from the system. **Path Parameters** \| Parameter \| Type \| Description \| \|-----------\|------\|-------------\| \| id \| string \| The unique ID of the vehicle to delete \| **Headers** \| Key \| Value \| \|-----\|-------\| \| Accept \| application/json \| **Responses** \| Status \| Description \| \|--------\|-------------\| \| 200 OK \| Vehicle successfully deleted. \| \| 404 Not Found \| No vehicle found with the specified ID. \|                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| [getAllVehicles](#getallvehicles)       | Returns a list of all vehicle records stored in the system. **Headers** \| Key \| Value \| \|-----\|-------\| \| Accept \| application/json \| **Responses** \| Status \| Description \| \|--------\|-------------\| \| 200 OK \| Returns an array of vehicle objects. \| \| 204 No Content \| No vehicles found in the system. \|                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

## createAVehicle

Creates a new vehicle record in the system. **Headers** \| Key \| Value \| \|-----\|-------\| \| Content-Type \| application/json \| \| Accept \| application/json \| **Request Body (JSON)** \| Field \| Type \| Description \| \|-------\|------\|-------------\| \| nickName \| string \| A friendly name for the vehicle \| \| vin \| string \| Vehicle Identification Number (17 characters) \| \| make \| string \| Manufacturer of the vehicle (e.g. Mercury) \| \| model \| string \| Model name of the vehicle (e.g. Villager) \| \| year \| string \| Model year of the vehicle (e.g. "1994") \| \| miles \| number \| Current odometer reading in miles \| **Example Request Body** `json {   "nickName": "The Lisa Marie",   "vin": "4M2DV11W4RDJ53329",   "make": "Mercury",   "model": "Villager",   "year": "1994",   "miles": 159864 } ` **Responses** \| Status \| Description \| \|--------\|-------------\| \| 201 Created \| Vehicle successfully created. Returns the new vehicle object. \| \| 400 Bad Request \| Invalid or missing fields in the request body. \|

- HTTP Method: `POST`
- Endpoint: `/vehicles`

**Parameters**

| Name | Type                                                        | Required | Description       |
| :--- | :---------------------------------------------------------- | :------- | :---------------- |
| body | [CreateAVehicleRequest](../models/CreateAVehicleRequest.md) | ✅       | The request body. |

**Return Type**

`any`

**Example Usage Code Snippet**

```typescript
import { CreateAVehicleRequest, VehicleServiceCollectionSdk } from 'vehicle-service-collection-sdk';

(async () => {
  const vehicleServiceCollectionSdk = new VehicleServiceCollectionSdk({
    apiKey: 'YOUR_API_KEY',
  });

  const createAVehicleRequest: CreateAVehicleRequest = {
    nickName: 'The Lisa Marie',
    vin: '4M2DV11W4RDJ53328',
    make: 'Mercury',
    model: 'Villager',
    year: '1994',
    miles: 159864,
  };

  const data =
    await vehicleServiceCollectionSdk.vehicleServiceCollectionSdk.createAVehicle(
      createAVehicleRequest,
    );

  console.log(data);
})();
```

## retrieveAVehicle

Retrieves a single vehicle record by its unique identifier. **Path Parameters** \| Parameter \| Type \| Description \| \|-----------\|------\|-------------\| \| id \| string \| The unique ID of the vehicle to retrieve \| **Headers** \| Key \| Value \| \|-----\|-------\| \| Accept \| application/json \| **Responses** \| Status \| Description \| \|--------\|-------------\| \| 200 OK \| Returns the vehicle object matching the given ID. \| \| 404 Not Found \| No vehicle found with the specified ID. \|

- HTTP Method: `GET`
- Endpoint: `/vehicles/{id}`

**Parameters**

| Name | Type   | Required | Description |
| :--- | :----- | :------- | :---------- |
| id   | string | ✅       |             |

**Return Type**

`any`

**Example Usage Code Snippet**

```typescript
import { VehicleServiceCollectionSdk } from 'vehicle-service-collection-sdk';

(async () => {
  const vehicleServiceCollectionSdk = new VehicleServiceCollectionSdk({
    apiKey: 'YOUR_API_KEY',
  });

  const data = await vehicleServiceCollectionSdk.vehicleServiceCollectionSdk.retrieveAVehicle('id');

  console.log(data);
})();
```

## updateACollection

Partially updates an existing vehicle record. Only the fields provided in the request body will be updated. **Path Parameters** \| Parameter \| Type \| Description \| \|-----------\|------\|-------------\| \| id \| string \| The unique ID of the vehicle to update \| **Headers** \| Key \| Value \| \|-----\|-------\| \| Content-Type \| application/json \| \| Accept \| application/json \| **Request Body (JSON)** Send only the fields you wish to update. All fields are optional. \| Field \| Type \| Description \| \|-------\|------\|-------------\| \| nickName \| string \| A friendly name for the vehicle \| \| vin \| string \| Vehicle Identification Number (17 characters) \| \| make \| string \| Manufacturer of the vehicle \| \| model \| string \| Model name of the vehicle \| \| year \| string \| Model year of the vehicle \| \| miles \| number \| Current odometer reading in miles \| **Responses** \| Status \| Description \| \|--------\|-------------\| \| 200 OK \| Vehicle successfully updated. Returns the updated vehicle object. \| \| 400 Bad Request \| Invalid fields in the request body. \| \| 404 Not Found \| No vehicle found with the specified ID. \|

- HTTP Method: `PATCH`
- Endpoint: `/vehicles/{id}`

**Parameters**

| Name | Type   | Required | Description       |
| :--- | :----- | :------- | :---------------- |
| body | any    | ✅       | The request body. |
| id   | string | ✅       |                   |

**Return Type**

`any`

**Example Usage Code Snippet**

```typescript
import { VehicleServiceCollectionSdk } from 'vehicle-service-collection-sdk';

(async () => {
  const vehicleServiceCollectionSdk = new VehicleServiceCollectionSdk({
    apiKey: 'YOUR_API_KEY',
  });

  const input = {};

  const data = await vehicleServiceCollectionSdk.vehicleServiceCollectionSdk.updateACollection(
    'id',
    input,
  );

  console.log(data);
})();
```

## deleteAVehicle

Permanently deletes a vehicle record from the system. **Path Parameters** \| Parameter \| Type \| Description \| \|-----------\|------\|-------------\| \| id \| string \| The unique ID of the vehicle to delete \| **Headers** \| Key \| Value \| \|-----\|-------\| \| Accept \| application/json \| **Responses** \| Status \| Description \| \|--------\|-------------\| \| 200 OK \| Vehicle successfully deleted. \| \| 404 Not Found \| No vehicle found with the specified ID. \|

- HTTP Method: `DELETE`
- Endpoint: `/vehicles/{id}`

**Parameters**

| Name | Type   | Required | Description |
| :--- | :----- | :------- | :---------- |
| id   | string | ✅       |             |

**Return Type**

`string`

**Example Usage Code Snippet**

```typescript
import { VehicleServiceCollectionSdk } from 'vehicle-service-collection-sdk';

(async () => {
  const vehicleServiceCollectionSdk = new VehicleServiceCollectionSdk({
    apiKey: 'YOUR_API_KEY',
  });

  const data = await vehicleServiceCollectionSdk.vehicleServiceCollectionSdk.deleteAVehicle('id');

  console.log(data);
})();
```

## getAllVehicles

Returns a list of all vehicle records stored in the system. **Headers** \| Key \| Value \| \|-----\|-------\| \| Accept \| application/json \| **Responses** \| Status \| Description \| \|--------\|-------------\| \| 200 OK \| Returns an array of vehicle objects. \| \| 204 No Content \| No vehicles found in the system. \|

- HTTP Method: `GET`
- Endpoint: `/vehicles`

**Return Type**

`any`

**Example Usage Code Snippet**

```typescript
import { VehicleServiceCollectionSdk } from 'vehicle-service-collection-sdk';

(async () => {
  const vehicleServiceCollectionSdk = new VehicleServiceCollectionSdk({
    apiKey: 'YOUR_API_KEY',
  });

  const data = await vehicleServiceCollectionSdk.vehicleServiceCollectionSdk.getAllVehicles();

  console.log(data);
})();
```
