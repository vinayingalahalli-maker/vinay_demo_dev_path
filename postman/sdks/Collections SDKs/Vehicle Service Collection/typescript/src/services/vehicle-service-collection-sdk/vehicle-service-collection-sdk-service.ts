import { z } from 'zod';
import { BaseService } from '../base-service';
import { ContentType, HttpResponse, SdkConfig } from '../../http/types';
import { RequestBuilder } from '../../http/transport/request-builder';
import { SerializationStyle } from '../../http/serialization/base-serializer';
import { ThrowableError } from '../../http/errors/throwable-error';
import { Environment } from '../../http/environment';
import {
  CreateAVehicleRequest,
  createAVehicleRequestRequest,
} from './models/create-a-vehicle-request';

/**
 * Service class for VehicleServiceCollectionSdkService operations.
 * Provides methods to interact with VehicleServiceCollectionSdkService-related API endpoints.
 * All methods return promises and handle request/response serialization automatically.
 */
export class VehicleServiceCollectionSdkService extends BaseService {
  protected createAVehicleConfig?: Partial<SdkConfig>;

  protected retrieveAVehicleConfig?: Partial<SdkConfig>;

  protected updateACollectionConfig?: Partial<SdkConfig>;

  protected deleteAVehicleConfig?: Partial<SdkConfig>;

  protected getAllVehiclesConfig?: Partial<SdkConfig>;

  /**
   * Sets method-level configuration for createAVehicle.
   * @param config - Partial configuration to override service-level defaults
   * @returns This service instance for method chaining
   */
  setCreateAVehicleConfig(config: Partial<SdkConfig>): this {
    this.createAVehicleConfig = config;
    return this;
  }

  /**
   * Sets method-level configuration for retrieveAVehicle.
   * @param config - Partial configuration to override service-level defaults
   * @returns This service instance for method chaining
   */
  setRetrieveAVehicleConfig(config: Partial<SdkConfig>): this {
    this.retrieveAVehicleConfig = config;
    return this;
  }

  /**
   * Sets method-level configuration for updateACollection.
   * @param config - Partial configuration to override service-level defaults
   * @returns This service instance for method chaining
   */
  setUpdateACollectionConfig(config: Partial<SdkConfig>): this {
    this.updateACollectionConfig = config;
    return this;
  }

  /**
   * Sets method-level configuration for deleteAVehicle.
   * @param config - Partial configuration to override service-level defaults
   * @returns This service instance for method chaining
   */
  setDeleteAVehicleConfig(config: Partial<SdkConfig>): this {
    this.deleteAVehicleConfig = config;
    return this;
  }

  /**
   * Sets method-level configuration for getAllVehicles.
   * @param config - Partial configuration to override service-level defaults
   * @returns This service instance for method chaining
   */
  setGetAllVehiclesConfig(config: Partial<SdkConfig>): this {
    this.getAllVehiclesConfig = config;
    return this;
  }

  /**
 * Creates a new vehicle record in the system.
**Headers**
| Key | Value |
|-----|-------|
| Content-Type | application/json |
| Accept | application/json |

**Request Body (JSON)**
| Field | Type | Description |
|-------|------|-------------|
| nickName | string | A friendly name for the vehicle |
| vin | string | Vehicle Identification Number (17 characters) |
| make | string | Manufacturer of the vehicle (e.g. Mercury) |
| model | string | Model name of the vehicle (e.g. Villager) |
| year | string | Model year of the vehicle (e.g. "1994") |
| miles | number | Current odometer reading in miles |

**Example Request Body**
```json
{
  "nickName": "The Lisa Marie",
  "vin": "4M2DV11W4RDJ53329",
  "make": "Mercury",
  "model": "Villager",
  "year": "1994",
  "miles": 159864
}
```

**Responses**
| Status | Description |
|--------|-------------|
| 201 Created | Vehicle successfully created. Returns the new vehicle object. |
| 400 Bad Request | Invalid or missing fields in the request body. |
 * @param {Partial<SdkConfig>} [requestConfig] - The request configuration for retry and validation.
 * @returns {Promise<HttpResponse<any>>} - 201 - Success
 */
  async createAVehicle(
    body: CreateAVehicleRequest,
    requestConfig?: Partial<SdkConfig>,
  ): Promise<any> {
    const resolvedConfig = this.getResolvedConfig(this.createAVehicleConfig, requestConfig);
    const request = new RequestBuilder()
      .setConfig(resolvedConfig)
      .setBaseUrl(resolvedConfig)
      .setMethod('POST')
      .setPath('/vehicles')
      .setRequestSchema(createAVehicleRequestRequest)
      .addApiKeyAuth(resolvedConfig?.apiKey, 'X-API-Key', 'header')
      .setRequestContentType(ContentType.Json)
      .addResponse({
        schema: z.any(),
        contentType: ContentType.Json,
        status: 201,
      })
      .addError({
        error: ThrowableError,
        contentType: ContentType.Json,
        status: 400,
      })
      .addError({
        error: ThrowableError,
        contentType: ContentType.Json,
        status: 409,
      })
      .addError({
        error: ThrowableError,
        contentType: ContentType.Json,
        status: 500,
      })
      .addHeaderParam({ key: 'Content-Type', value: 'application/json' })
      .addBody(body)
      .build();
    return this.client.callDirect<any>(request);
  }

  /**
 * Retrieves a single vehicle record by its unique identifier.
**Path Parameters**
| Parameter | Type | Description |
|-----------|------|-------------|
| id | string | The unique ID of the vehicle to retrieve |

**Headers**
| Key | Value |
|-----|-------|
| Accept | application/json |

**Responses**
| Status | Description |
|--------|-------------|
| 200 OK | Returns the vehicle object matching the given ID. |
| 404 Not Found | No vehicle found with the specified ID. |
 * @param {string} id - 
 * @param {Partial<SdkConfig>} [requestConfig] - The request configuration for retry and validation.
 * @returns {Promise<HttpResponse<any>>} - 200 - Success
 */
  async retrieveAVehicle(id: string, requestConfig?: Partial<SdkConfig>): Promise<any> {
    const resolvedConfig = this.getResolvedConfig(this.retrieveAVehicleConfig, requestConfig);
    const request = new RequestBuilder()
      .setConfig(resolvedConfig)
      .setBaseUrl(resolvedConfig)
      .setMethod('GET')
      .setPath('/vehicles/{id}')
      .setRequestSchema(z.any())
      .addApiKeyAuth(resolvedConfig?.apiKey, 'X-API-Key', 'header')
      .setRequestContentType(ContentType.Json)
      .addResponse({
        schema: z.any(),
        contentType: ContentType.Json,
        status: 200,
      })
      .addError({
        error: ThrowableError,
        contentType: ContentType.Json,
        status: 404,
      })
      .addError({
        error: ThrowableError,
        contentType: ContentType.Json,
        status: 500,
      })
      .addPathParam({
        key: 'id',
        value: id,
      })
      .build();
    return this.client.callDirect<any>(request);
  }

  /**
 * Partially updates an existing vehicle record. Only the fields provided in the request body will be updated.
**Path Parameters**
| Parameter | Type | Description |
|-----------|------|-------------|
| id | string | The unique ID of the vehicle to update |

**Headers**
| Key | Value |
|-----|-------|
| Content-Type | application/json |
| Accept | application/json |

**Request Body (JSON)**

Send only the fields you wish to update. All fields are optional.

| Field | Type | Description |
|-------|------|-------------|
| nickName | string | A friendly name for the vehicle |
| vin | string | Vehicle Identification Number (17 characters) |
| make | string | Manufacturer of the vehicle |
| model | string | Model name of the vehicle |
| year | string | Model year of the vehicle |
| miles | number | Current odometer reading in miles |

**Responses**
| Status | Description |
|--------|-------------|
| 200 OK | Vehicle successfully updated. Returns the updated vehicle object. |
| 400 Bad Request | Invalid fields in the request body. |
| 404 Not Found | No vehicle found with the specified ID. |
 * @param {string} id - 
 * @param {Partial<SdkConfig>} [requestConfig] - The request configuration for retry and validation.
 * @returns {Promise<HttpResponse<any>>} - 200 - Success
 */
  async updateACollection(id: string, body: any, requestConfig?: Partial<SdkConfig>): Promise<any> {
    const resolvedConfig = this.getResolvedConfig(this.updateACollectionConfig, requestConfig);
    const request = new RequestBuilder()
      .setConfig(resolvedConfig)
      .setBaseUrl(resolvedConfig)
      .setMethod('PATCH')
      .setPath('/vehicles/{id}')
      .setRequestSchema(z.any())
      .addApiKeyAuth(resolvedConfig?.apiKey, 'X-API-Key', 'header')
      .setRequestContentType(ContentType.Json)
      .addResponse({
        schema: z.any(),
        contentType: ContentType.Json,
        status: 200,
      })
      .addError({
        error: ThrowableError,
        contentType: ContentType.Json,
        status: 400,
      })
      .addError({
        error: ThrowableError,
        contentType: ContentType.Json,
        status: 500,
      })
      .addPathParam({
        key: 'id',
        value: id,
      })
      .addHeaderParam({ key: 'Content-Type', value: 'application/json' })
      .addBody(body)
      .build();
    return this.client.callDirect<any>(request);
  }

  /**
 * Permanently deletes a vehicle record from the system.
**Path Parameters**
| Parameter | Type | Description |
|-----------|------|-------------|
| id | string | The unique ID of the vehicle to delete |

**Headers**
| Key | Value |
|-----|-------|
| Accept | application/json |

**Responses**
| Status | Description |
|--------|-------------|
| 200 OK | Vehicle successfully deleted. |
| 404 Not Found | No vehicle found with the specified ID. |
 * @param {string} id - 
 * @param {Partial<SdkConfig>} [requestConfig] - The request configuration for retry and validation.
 * @returns {Promise<HttpResponse<string>>} - 204 - Success
 */
  async deleteAVehicle(id: string, requestConfig?: Partial<SdkConfig>): Promise<string> {
    const resolvedConfig = this.getResolvedConfig(this.deleteAVehicleConfig, requestConfig);
    const request = new RequestBuilder()
      .setConfig(resolvedConfig)
      .setBaseUrl(resolvedConfig)
      .setMethod('DELETE')
      .setPath('/vehicles/{id}')
      .setRequestSchema(z.any())
      .addApiKeyAuth(resolvedConfig?.apiKey, 'X-API-Key', 'header')
      .setRequestContentType(ContentType.Json)
      .addResponse({
        schema: z.string(),
        contentType: ContentType.Json,
        status: 204,
      })
      .addError({
        error: ThrowableError,
        contentType: ContentType.Json,
        status: 500,
      })
      .addPathParam({
        key: 'id',
        value: id,
      })
      .build();
    return this.client.callDirect<string>(request);
  }

  /**
 * Returns a list of all vehicle records stored in the system.
**Headers**
| Key | Value |
|-----|-------|
| Accept | application/json |

**Responses**
| Status | Description |
|--------|-------------|
| 200 OK | Returns an array of vehicle objects. |
| 204 No Content | No vehicles found in the system. |
 * @param {Partial<SdkConfig>} [requestConfig] - The request configuration for retry and validation.
 * @returns {Promise<HttpResponse<any>>} - 200 - Success
 */
  async getAllVehicles(requestConfig?: Partial<SdkConfig>): Promise<any> {
    const resolvedConfig = this.getResolvedConfig(this.getAllVehiclesConfig, requestConfig);
    const request = new RequestBuilder()
      .setConfig(resolvedConfig)
      .setBaseUrl(resolvedConfig)
      .setMethod('GET')
      .setPath('/vehicles')
      .setRequestSchema(z.any())
      .addApiKeyAuth(resolvedConfig?.apiKey, 'X-API-Key', 'header')
      .setRequestContentType(ContentType.Json)
      .addResponse({
        schema: z.any(),
        contentType: ContentType.Json,
        status: 200,
      })
      .addError({
        error: ThrowableError,
        contentType: ContentType.Json,
        status: 500,
      })
      .build();
    return this.client.callDirect<any>(request);
  }
}
