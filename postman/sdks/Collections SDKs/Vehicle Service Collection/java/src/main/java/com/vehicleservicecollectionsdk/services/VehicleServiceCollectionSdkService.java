package com.vehicleservicecollectionsdk.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.vehicleservicecollectionsdk.config.RequestConfig;
import com.vehicleservicecollectionsdk.config.VehicleServiceCollectionSdkConfig;
import com.vehicleservicecollectionsdk.exceptions.ApiError;
import com.vehicleservicecollectionsdk.http.Environment;
import com.vehicleservicecollectionsdk.http.HttpMethod;
import com.vehicleservicecollectionsdk.http.ModelConverter;
import com.vehicleservicecollectionsdk.http.util.RequestBuilder;
import com.vehicleservicecollectionsdk.models.CreateAVehicleRequest;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import lombok.NonNull;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/**
 * VehicleServiceCollectionSdkService Service
 */
public class VehicleServiceCollectionSdkService extends BaseService {

  private RequestConfig createAVehicleConfig;
  private RequestConfig retrieveAVehicleConfig;
  private RequestConfig updateACollectionConfig;
  private RequestConfig deleteAVehicleConfig;
  private RequestConfig getAllVehiclesConfig;

  /**
   * Constructs a new instance of VehicleServiceCollectionSdkService.
   *
   * @param httpClient The HTTP client to use for requests
   * @param config The SDK configuration
   */
  public VehicleServiceCollectionSdkService(
    @NonNull OkHttpClient httpClient,
    VehicleServiceCollectionSdkConfig config
  ) {
    super(httpClient, config);
  }

  /**
   * Sets method-level configuration for {@code createAVehicle}.
   * Method-level overrides take precedence over service-level configuration but are
   * overridden by request-level configurations.
   *
   * @param config The configuration overrides to apply at the method level
   * @return This service instance for method chaining
   */
  public VehicleServiceCollectionSdkService setCreateAVehicleConfig(RequestConfig config) {
    this.createAVehicleConfig = config;
    return this;
  }

  /**
   * Sets method-level configuration for {@code retrieveAVehicle}.
   * Method-level overrides take precedence over service-level configuration but are
   * overridden by request-level configurations.
   *
   * @param config The configuration overrides to apply at the method level
   * @return This service instance for method chaining
   */
  public VehicleServiceCollectionSdkService setRetrieveAVehicleConfig(RequestConfig config) {
    this.retrieveAVehicleConfig = config;
    return this;
  }

  /**
   * Sets method-level configuration for {@code updateACollection}.
   * Method-level overrides take precedence over service-level configuration but are
   * overridden by request-level configurations.
   *
   * @param config The configuration overrides to apply at the method level
   * @return This service instance for method chaining
   */
  public VehicleServiceCollectionSdkService setUpdateACollectionConfig(RequestConfig config) {
    this.updateACollectionConfig = config;
    return this;
  }

  /**
   * Sets method-level configuration for {@code deleteAVehicle}.
   * Method-level overrides take precedence over service-level configuration but are
   * overridden by request-level configurations.
   *
   * @param config The configuration overrides to apply at the method level
   * @return This service instance for method chaining
   */
  public VehicleServiceCollectionSdkService setDeleteAVehicleConfig(RequestConfig config) {
    this.deleteAVehicleConfig = config;
    return this;
  }

  /**
   * Sets method-level configuration for {@code getAllVehicles}.
   * Method-level overrides take precedence over service-level configuration but are
   * overridden by request-level configurations.
   *
   * @param config The configuration overrides to apply at the method level
   * @return This service instance for method chaining
   */
  public VehicleServiceCollectionSdkService setGetAllVehiclesConfig(RequestConfig config) {
    this.getAllVehiclesConfig = config;
    return this;
  }

  /**
   * Creates a new vehicle record in the system.
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Content-Type | application/json |
   * | Accept | application/json |
   *
   * **Request Body (JSON)**
   * | Field | Type | Description |
   * |-------|------|-------------|
   * | nickName | string | A friendly name for the vehicle |
   * | vin | string | Vehicle Identification Number (17 characters) |
   * | make | string | Manufacturer of the vehicle (e.g. Mercury) |
   * | model | string | Model name of the vehicle (e.g. Villager) |
   * | year | string | Model year of the vehicle (e.g. "1994") |
   * | miles | number | Current odometer reading in miles |
   *
   * **Example Request Body**
   * ```json
   * {
   * "nickName": "The Lisa Marie",
   * "vin": "4M2DV11W4RDJ53329",
   * "make": "Mercury",
   * "model": "Villager",
   * "year": "1994",
   * "miles": 159864
   * }
   * ```
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 201 Created | Vehicle successfully created. Returns the new vehicle object. |
   * | 400 Bad Request | Invalid or missing fields in the request body. |
   *
   * @param createAVehicleRequest {@link CreateAVehicleRequest} Request Body
   * @return response of {@code Object}
   */
  public Object createAVehicle(@NonNull CreateAVehicleRequest createAVehicleRequest)
    throws ApiError {
    return this.createAVehicle(createAVehicleRequest, null);
  }

  /**
   * Creates a new vehicle record in the system.
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Content-Type | application/json |
   * | Accept | application/json |
   *
   * **Request Body (JSON)**
   * | Field | Type | Description |
   * |-------|------|-------------|
   * | nickName | string | A friendly name for the vehicle |
   * | vin | string | Vehicle Identification Number (17 characters) |
   * | make | string | Manufacturer of the vehicle (e.g. Mercury) |
   * | model | string | Model name of the vehicle (e.g. Villager) |
   * | year | string | Model year of the vehicle (e.g. "1994") |
   * | miles | number | Current odometer reading in miles |
   *
   * **Example Request Body**
   * ```json
   * {
   * "nickName": "The Lisa Marie",
   * "vin": "4M2DV11W4RDJ53329",
   * "make": "Mercury",
   * "model": "Villager",
   * "year": "1994",
   * "miles": 159864
   * }
   * ```
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 201 Created | Vehicle successfully created. Returns the new vehicle object. |
   * | 400 Bad Request | Invalid or missing fields in the request body. |
   *
   * @param createAVehicleRequest {@link CreateAVehicleRequest} Request Body
   * @return response of {@code Object}
   */
  public Object createAVehicle(
    @NonNull CreateAVehicleRequest createAVehicleRequest,
    RequestConfig requestConfig
  ) throws ApiError {
    RequestConfig resolvedConfig = this.getResolvedConfig(this.createAVehicleConfig, requestConfig);
    Request request = this.buildCreateAVehicleRequest(createAVehicleRequest, resolvedConfig);
    Response response = this.execute(request, resolvedConfig);
    byte[] bodyBytes = ModelConverter.readBytes(response);
    return ModelConverter.convert(bodyBytes, new TypeReference<Object>() {});
  }

  /**
   * Creates a new vehicle record in the system.
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Content-Type | application/json |
   * | Accept | application/json |
   *
   * **Request Body (JSON)**
   * | Field | Type | Description |
   * |-------|------|-------------|
   * | nickName | string | A friendly name for the vehicle |
   * | vin | string | Vehicle Identification Number (17 characters) |
   * | make | string | Manufacturer of the vehicle (e.g. Mercury) |
   * | model | string | Model name of the vehicle (e.g. Villager) |
   * | year | string | Model year of the vehicle (e.g. "1994") |
   * | miles | number | Current odometer reading in miles |
   *
   * **Example Request Body**
   * ```json
   * {
   * "nickName": "The Lisa Marie",
   * "vin": "4M2DV11W4RDJ53329",
   * "make": "Mercury",
   * "model": "Villager",
   * "year": "1994",
   * "miles": 159864
   * }
   * ```
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 201 Created | Vehicle successfully created. Returns the new vehicle object. |
   * | 400 Bad Request | Invalid or missing fields in the request body. |
   *
   * @param createAVehicleRequest {@link CreateAVehicleRequest} Request Body
   * @return response of {@code CompletableFuture<Object>}
   */
  public CompletableFuture<Object> createAVehicleAsync(
    @NonNull CreateAVehicleRequest createAVehicleRequest
  ) throws ApiError {
    return this.createAVehicleAsync(createAVehicleRequest, null);
  }

  /**
   * Creates a new vehicle record in the system.
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Content-Type | application/json |
   * | Accept | application/json |
   *
   * **Request Body (JSON)**
   * | Field | Type | Description |
   * |-------|------|-------------|
   * | nickName | string | A friendly name for the vehicle |
   * | vin | string | Vehicle Identification Number (17 characters) |
   * | make | string | Manufacturer of the vehicle (e.g. Mercury) |
   * | model | string | Model name of the vehicle (e.g. Villager) |
   * | year | string | Model year of the vehicle (e.g. "1994") |
   * | miles | number | Current odometer reading in miles |
   *
   * **Example Request Body**
   * ```json
   * {
   * "nickName": "The Lisa Marie",
   * "vin": "4M2DV11W4RDJ53329",
   * "make": "Mercury",
   * "model": "Villager",
   * "year": "1994",
   * "miles": 159864
   * }
   * ```
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 201 Created | Vehicle successfully created. Returns the new vehicle object. |
   * | 400 Bad Request | Invalid or missing fields in the request body. |
   *
   * @param createAVehicleRequest {@link CreateAVehicleRequest} Request Body
   * @return response of {@code CompletableFuture<Object>}
   */
  public CompletableFuture<Object> createAVehicleAsync(
    @NonNull CreateAVehicleRequest createAVehicleRequest,
    RequestConfig requestConfig
  ) throws ApiError {
    RequestConfig resolvedConfig = this.getResolvedConfig(this.createAVehicleConfig, requestConfig);
    Request request = this.buildCreateAVehicleRequest(createAVehicleRequest, resolvedConfig);
    CompletableFuture<Response> futureResponse = this.executeAsync(request, resolvedConfig);
    return futureResponse.thenApplyAsync(response -> {
      byte[] bodyBytes = ModelConverter.readBytes(response);
      return ModelConverter.convert(bodyBytes, new TypeReference<Object>() {});
    });
  }

  private Request buildCreateAVehicleRequest(
    @NonNull CreateAVehicleRequest createAVehicleRequest,
    RequestConfig resolvedConfig
  ) {
    return new RequestBuilder(
      HttpMethod.POST,
      resolveBaseUrl(resolvedConfig, Environment.DEFAULT),
      "vehicles"
    )
      .setApiKeyAuth(resolveApiKeyAuthConfig(resolvedConfig))
      .setJsonContent(createAVehicleRequest)
      .build();
  }

  /**
   * Retrieves a single vehicle record by its unique identifier.
   *
   * **Path Parameters**
   * | Parameter | Type | Description |
   * |-----------|------|-------------|
   * | id | string | The unique ID of the vehicle to retrieve |
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Accept | application/json |
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 200 OK | Returns the vehicle object matching the given ID. |
   * | 404 Not Found | No vehicle found with the specified ID. |
   *
   * @param id String
   * @return response of {@code Object}
   */
  public Object retrieveAVehicle(@NonNull String id) throws ApiError {
    return this.retrieveAVehicle(id, null);
  }

  /**
   * Retrieves a single vehicle record by its unique identifier.
   *
   * **Path Parameters**
   * | Parameter | Type | Description |
   * |-----------|------|-------------|
   * | id | string | The unique ID of the vehicle to retrieve |
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Accept | application/json |
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 200 OK | Returns the vehicle object matching the given ID. |
   * | 404 Not Found | No vehicle found with the specified ID. |
   *
   * @param id String
   * @return response of {@code Object}
   */
  public Object retrieveAVehicle(@NonNull String id, RequestConfig requestConfig) throws ApiError {
    RequestConfig resolvedConfig =
      this.getResolvedConfig(this.retrieveAVehicleConfig, requestConfig);
    Request request = this.buildRetrieveAVehicleRequest(id, resolvedConfig);
    Response response = this.execute(request, resolvedConfig);
    byte[] bodyBytes = ModelConverter.readBytes(response);
    return ModelConverter.convert(bodyBytes, new TypeReference<Object>() {});
  }

  /**
   * Retrieves a single vehicle record by its unique identifier.
   *
   * **Path Parameters**
   * | Parameter | Type | Description |
   * |-----------|------|-------------|
   * | id | string | The unique ID of the vehicle to retrieve |
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Accept | application/json |
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 200 OK | Returns the vehicle object matching the given ID. |
   * | 404 Not Found | No vehicle found with the specified ID. |
   *
   * @param id String
   * @return response of {@code CompletableFuture<Object>}
   */
  public CompletableFuture<Object> retrieveAVehicleAsync(@NonNull String id) throws ApiError {
    return this.retrieveAVehicleAsync(id, null);
  }

  /**
   * Retrieves a single vehicle record by its unique identifier.
   *
   * **Path Parameters**
   * | Parameter | Type | Description |
   * |-----------|------|-------------|
   * | id | string | The unique ID of the vehicle to retrieve |
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Accept | application/json |
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 200 OK | Returns the vehicle object matching the given ID. |
   * | 404 Not Found | No vehicle found with the specified ID. |
   *
   * @param id String
   * @return response of {@code CompletableFuture<Object>}
   */
  public CompletableFuture<Object> retrieveAVehicleAsync(
    @NonNull String id,
    RequestConfig requestConfig
  ) throws ApiError {
    RequestConfig resolvedConfig =
      this.getResolvedConfig(this.retrieveAVehicleConfig, requestConfig);
    Request request = this.buildRetrieveAVehicleRequest(id, resolvedConfig);
    CompletableFuture<Response> futureResponse = this.executeAsync(request, resolvedConfig);
    return futureResponse.thenApplyAsync(response -> {
      byte[] bodyBytes = ModelConverter.readBytes(response);
      return ModelConverter.convert(bodyBytes, new TypeReference<Object>() {});
    });
  }

  private Request buildRetrieveAVehicleRequest(@NonNull String id, RequestConfig resolvedConfig) {
    return new RequestBuilder(
      HttpMethod.GET,
      resolveBaseUrl(resolvedConfig, Environment.DEFAULT),
      "vehicles/{id}"
    )
      .setApiKeyAuth(resolveApiKeyAuthConfig(resolvedConfig))
      .setPathParameter("id", id)
      .build();
  }

  /**
   * Partially updates an existing vehicle record. Only the fields provided in the request body will be updated.
   *
   * **Path Parameters**
   * | Parameter | Type | Description |
   * |-----------|------|-------------|
   * | id | string | The unique ID of the vehicle to update |
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Content-Type | application/json |
   * | Accept | application/json |
   *
   * **Request Body (JSON)**
   *
   * Send only the fields you wish to update. All fields are optional.
   *
   * | Field | Type | Description |
   * |-------|------|-------------|
   * | nickName | string | A friendly name for the vehicle |
   * | vin | string | Vehicle Identification Number (17 characters) |
   * | make | string | Manufacturer of the vehicle |
   * | model | string | Model name of the vehicle |
   * | year | string | Model year of the vehicle |
   * | miles | number | Current odometer reading in miles |
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 200 OK | Vehicle successfully updated. Returns the updated vehicle object. |
   * | 400 Bad Request | Invalid fields in the request body. |
   * | 404 Not Found | No vehicle found with the specified ID. |
   *
   * @param id String
   * @param input Object Request Body
   * @return response of {@code Object}
   */
  public Object updateACollection(@NonNull String id, @NonNull Object input) throws ApiError {
    return this.updateACollection(id, input, null);
  }

  /**
   * Partially updates an existing vehicle record. Only the fields provided in the request body will be updated.
   *
   * **Path Parameters**
   * | Parameter | Type | Description |
   * |-----------|------|-------------|
   * | id | string | The unique ID of the vehicle to update |
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Content-Type | application/json |
   * | Accept | application/json |
   *
   * **Request Body (JSON)**
   *
   * Send only the fields you wish to update. All fields are optional.
   *
   * | Field | Type | Description |
   * |-------|------|-------------|
   * | nickName | string | A friendly name for the vehicle |
   * | vin | string | Vehicle Identification Number (17 characters) |
   * | make | string | Manufacturer of the vehicle |
   * | model | string | Model name of the vehicle |
   * | year | string | Model year of the vehicle |
   * | miles | number | Current odometer reading in miles |
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 200 OK | Vehicle successfully updated. Returns the updated vehicle object. |
   * | 400 Bad Request | Invalid fields in the request body. |
   * | 404 Not Found | No vehicle found with the specified ID. |
   *
   * @param id String
   * @param input Object Request Body
   * @return response of {@code Object}
   */
  public Object updateACollection(
    @NonNull String id,
    @NonNull Object input,
    RequestConfig requestConfig
  ) throws ApiError {
    RequestConfig resolvedConfig =
      this.getResolvedConfig(this.updateACollectionConfig, requestConfig);
    Request request = this.buildUpdateACollectionRequest(id, input, resolvedConfig);
    Response response = this.execute(request, resolvedConfig);
    byte[] bodyBytes = ModelConverter.readBytes(response);
    return ModelConverter.convert(bodyBytes, new TypeReference<Object>() {});
  }

  /**
   * Partially updates an existing vehicle record. Only the fields provided in the request body will be updated.
   *
   * **Path Parameters**
   * | Parameter | Type | Description |
   * |-----------|------|-------------|
   * | id | string | The unique ID of the vehicle to update |
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Content-Type | application/json |
   * | Accept | application/json |
   *
   * **Request Body (JSON)**
   *
   * Send only the fields you wish to update. All fields are optional.
   *
   * | Field | Type | Description |
   * |-------|------|-------------|
   * | nickName | string | A friendly name for the vehicle |
   * | vin | string | Vehicle Identification Number (17 characters) |
   * | make | string | Manufacturer of the vehicle |
   * | model | string | Model name of the vehicle |
   * | year | string | Model year of the vehicle |
   * | miles | number | Current odometer reading in miles |
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 200 OK | Vehicle successfully updated. Returns the updated vehicle object. |
   * | 400 Bad Request | Invalid fields in the request body. |
   * | 404 Not Found | No vehicle found with the specified ID. |
   *
   * @param id String
   * @param input Object Request Body
   * @return response of {@code CompletableFuture<Object>}
   */
  public CompletableFuture<Object> updateACollectionAsync(
    @NonNull String id,
    @NonNull Object input
  ) throws ApiError {
    return this.updateACollectionAsync(id, input, null);
  }

  /**
   * Partially updates an existing vehicle record. Only the fields provided in the request body will be updated.
   *
   * **Path Parameters**
   * | Parameter | Type | Description |
   * |-----------|------|-------------|
   * | id | string | The unique ID of the vehicle to update |
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Content-Type | application/json |
   * | Accept | application/json |
   *
   * **Request Body (JSON)**
   *
   * Send only the fields you wish to update. All fields are optional.
   *
   * | Field | Type | Description |
   * |-------|------|-------------|
   * | nickName | string | A friendly name for the vehicle |
   * | vin | string | Vehicle Identification Number (17 characters) |
   * | make | string | Manufacturer of the vehicle |
   * | model | string | Model name of the vehicle |
   * | year | string | Model year of the vehicle |
   * | miles | number | Current odometer reading in miles |
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 200 OK | Vehicle successfully updated. Returns the updated vehicle object. |
   * | 400 Bad Request | Invalid fields in the request body. |
   * | 404 Not Found | No vehicle found with the specified ID. |
   *
   * @param id String
   * @param input Object Request Body
   * @return response of {@code CompletableFuture<Object>}
   */
  public CompletableFuture<Object> updateACollectionAsync(
    @NonNull String id,
    @NonNull Object input,
    RequestConfig requestConfig
  ) throws ApiError {
    RequestConfig resolvedConfig =
      this.getResolvedConfig(this.updateACollectionConfig, requestConfig);
    Request request = this.buildUpdateACollectionRequest(id, input, resolvedConfig);
    CompletableFuture<Response> futureResponse = this.executeAsync(request, resolvedConfig);
    return futureResponse.thenApplyAsync(response -> {
      byte[] bodyBytes = ModelConverter.readBytes(response);
      return ModelConverter.convert(bodyBytes, new TypeReference<Object>() {});
    });
  }

  private Request buildUpdateACollectionRequest(
    @NonNull String id,
    @NonNull Object input,
    RequestConfig resolvedConfig
  ) {
    return new RequestBuilder(
      HttpMethod.PATCH,
      resolveBaseUrl(resolvedConfig, Environment.DEFAULT),
      "vehicles/{id}"
    )
      .setApiKeyAuth(resolveApiKeyAuthConfig(resolvedConfig))
      .setPathParameter("id", id)
      .setJsonContent(input)
      .build();
  }

  /**
   * Permanently deletes a vehicle record from the system.
   *
   * **Path Parameters**
   * | Parameter | Type | Description |
   * |-----------|------|-------------|
   * | id | string | The unique ID of the vehicle to delete |
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Accept | application/json |
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 200 OK | Vehicle successfully deleted. |
   * | 404 Not Found | No vehicle found with the specified ID. |
   *
   * @param id String
   * @return response of {@code String}
   */
  public String deleteAVehicle(@NonNull String id) throws ApiError {
    return this.deleteAVehicle(id, null);
  }

  /**
   * Permanently deletes a vehicle record from the system.
   *
   * **Path Parameters**
   * | Parameter | Type | Description |
   * |-----------|------|-------------|
   * | id | string | The unique ID of the vehicle to delete |
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Accept | application/json |
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 200 OK | Vehicle successfully deleted. |
   * | 404 Not Found | No vehicle found with the specified ID. |
   *
   * @param id String
   * @return response of {@code String}
   */
  public String deleteAVehicle(@NonNull String id, RequestConfig requestConfig) throws ApiError {
    RequestConfig resolvedConfig = this.getResolvedConfig(this.deleteAVehicleConfig, requestConfig);
    Request request = this.buildDeleteAVehicleRequest(id, resolvedConfig);
    Response response = this.execute(request, resolvedConfig);
    byte[] bodyBytes = ModelConverter.readBytes(response);
    return ModelConverter.toBodyString(bodyBytes);
  }

  /**
   * Permanently deletes a vehicle record from the system.
   *
   * **Path Parameters**
   * | Parameter | Type | Description |
   * |-----------|------|-------------|
   * | id | string | The unique ID of the vehicle to delete |
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Accept | application/json |
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 200 OK | Vehicle successfully deleted. |
   * | 404 Not Found | No vehicle found with the specified ID. |
   *
   * @param id String
   * @return response of {@code CompletableFuture<String>}
   */
  public CompletableFuture<String> deleteAVehicleAsync(@NonNull String id) throws ApiError {
    return this.deleteAVehicleAsync(id, null);
  }

  /**
   * Permanently deletes a vehicle record from the system.
   *
   * **Path Parameters**
   * | Parameter | Type | Description |
   * |-----------|------|-------------|
   * | id | string | The unique ID of the vehicle to delete |
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Accept | application/json |
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 200 OK | Vehicle successfully deleted. |
   * | 404 Not Found | No vehicle found with the specified ID. |
   *
   * @param id String
   * @return response of {@code CompletableFuture<String>}
   */
  public CompletableFuture<String> deleteAVehicleAsync(
    @NonNull String id,
    RequestConfig requestConfig
  ) throws ApiError {
    RequestConfig resolvedConfig = this.getResolvedConfig(this.deleteAVehicleConfig, requestConfig);
    Request request = this.buildDeleteAVehicleRequest(id, resolvedConfig);
    CompletableFuture<Response> futureResponse = this.executeAsync(request, resolvedConfig);
    return futureResponse.thenApplyAsync(response -> {
      byte[] bodyBytes = ModelConverter.readBytes(response);
      return ModelConverter.toBodyString(bodyBytes);
    });
  }

  private Request buildDeleteAVehicleRequest(@NonNull String id, RequestConfig resolvedConfig) {
    return new RequestBuilder(
      HttpMethod.DELETE,
      resolveBaseUrl(resolvedConfig, Environment.DEFAULT),
      "vehicles/{id}"
    )
      .setApiKeyAuth(resolveApiKeyAuthConfig(resolvedConfig))
      .setPathParameter("id", id)
      .build();
  }

  /**
   * Returns a list of all vehicle records stored in the system.
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Accept | application/json |
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 200 OK | Returns an array of vehicle objects. |
   * | 204 No Content | No vehicles found in the system. |
   *
   * @return response of {@code Object}
   */
  public Object getAllVehicles() throws ApiError {
    return this.getAllVehicles(null);
  }

  /**
   * Returns a list of all vehicle records stored in the system.
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Accept | application/json |
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 200 OK | Returns an array of vehicle objects. |
   * | 204 No Content | No vehicles found in the system. |
   *
   * @return response of {@code Object}
   */
  public Object getAllVehicles(RequestConfig requestConfig) throws ApiError {
    RequestConfig resolvedConfig = this.getResolvedConfig(this.getAllVehiclesConfig, requestConfig);
    Request request = this.buildGetAllVehiclesRequest(resolvedConfig);
    Response response = this.execute(request, resolvedConfig);
    byte[] bodyBytes = ModelConverter.readBytes(response);
    return ModelConverter.convert(bodyBytes, new TypeReference<Object>() {});
  }

  /**
   * Returns a list of all vehicle records stored in the system.
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Accept | application/json |
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 200 OK | Returns an array of vehicle objects. |
   * | 204 No Content | No vehicles found in the system. |
   *
   * @return response of {@code CompletableFuture<Object>}
   */
  public CompletableFuture<Object> getAllVehiclesAsync() throws ApiError {
    return this.getAllVehiclesAsync(null);
  }

  /**
   * Returns a list of all vehicle records stored in the system.
   *
   * **Headers**
   * | Key | Value |
   * |-----|-------|
   * | Accept | application/json |
   *
   * **Responses**
   * | Status | Description |
   * |--------|-------------|
   * | 200 OK | Returns an array of vehicle objects. |
   * | 204 No Content | No vehicles found in the system. |
   *
   * @return response of {@code CompletableFuture<Object>}
   */
  public CompletableFuture<Object> getAllVehiclesAsync(RequestConfig requestConfig)
    throws ApiError {
    RequestConfig resolvedConfig = this.getResolvedConfig(this.getAllVehiclesConfig, requestConfig);
    Request request = this.buildGetAllVehiclesRequest(resolvedConfig);
    CompletableFuture<Response> futureResponse = this.executeAsync(request, resolvedConfig);
    return futureResponse.thenApplyAsync(response -> {
      byte[] bodyBytes = ModelConverter.readBytes(response);
      return ModelConverter.convert(bodyBytes, new TypeReference<Object>() {});
    });
  }

  private Request buildGetAllVehiclesRequest(RequestConfig resolvedConfig) {
    return new RequestBuilder(
      HttpMethod.GET,
      resolveBaseUrl(resolvedConfig, Environment.DEFAULT),
      "vehicles"
    )
      .setApiKeyAuth(resolveApiKeyAuthConfig(resolvedConfig))
      .build();
  }
}
