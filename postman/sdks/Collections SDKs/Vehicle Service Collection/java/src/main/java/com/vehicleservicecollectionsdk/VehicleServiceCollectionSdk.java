package com.vehicleservicecollectionsdk;

import com.vehicleservicecollectionsdk.config.ApiKeyAuthConfig;
import com.vehicleservicecollectionsdk.config.VehicleServiceCollectionSdkConfig;
import com.vehicleservicecollectionsdk.http.Environment;
import com.vehicleservicecollectionsdk.http.interceptors.DefaultHeadersInterceptor;
import com.vehicleservicecollectionsdk.http.interceptors.RetryInterceptor;
import com.vehicleservicecollectionsdk.services.VehicleServiceCollectionSdkService;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;

/**
 * The Vehicle Service Collection provides a complete set of RESTful API endpoints for managing vehicles. It supports creating, retrieving, updating, and deleting vehicle records. All requests use `{{baseUrl}}` as the base URL and communicate using JSON.
 */
public class VehicleServiceCollectionSdk {

  public final VehicleServiceCollectionSdkService vehicleServiceCollectionSdk;

  private final VehicleServiceCollectionSdkConfig config;

  /**
   * Constructs a new instance of VehicleServiceCollectionSdk with default configuration.
   */
  public VehicleServiceCollectionSdk() {
    // Default configs
    this(VehicleServiceCollectionSdkConfig.builder().build());
  }

  /**
   * Constructs a new instance of VehicleServiceCollectionSdk with custom configuration.
   * Initializes all services, HTTP client, and optional OAuth token manager.
   *
   * @param config The SDK configuration including base URL, authentication, timeout, and retry settings
   */
  public VehicleServiceCollectionSdk(VehicleServiceCollectionSdkConfig config) {
    this.config = config;

    final OkHttpClient httpClient = new OkHttpClient.Builder()
      .addInterceptor(new DefaultHeadersInterceptor(config))
      .addInterceptor(new RetryInterceptor(config.getRetryConfig()))
      .readTimeout(config.getTimeout(), TimeUnit.MILLISECONDS)
      .build();

    this.vehicleServiceCollectionSdk = new VehicleServiceCollectionSdkService(httpClient, config);
  }

  /**
   * Sets the environment for all API requests.
   *
   * @param environment The environment to use (e.g., DEFAULT, PRODUCTION, STAGING)
   */
  public void setEnvironment(Environment environment) {
    setBaseUrl(environment.getUrl());
  }

  /**
   * Sets the base URL for all API requests.
   *
   * @param baseUrl The base URL to use for API requests
   */
  public void setBaseUrl(String baseUrl) {
    this.config.setBaseUrl(baseUrl);
  }

  /**
   * Sets the API key for all API requests.
   *
   * @param apiKey The API key to use for authentication
   */
  public void setApiKey(String apiKey) {
    ApiKeyAuthConfig apiKeyAuthConfig = this.config.getApiKeyAuthConfig();
    apiKeyAuthConfig.setApiKey(apiKey);
  }

  /**
   * Sets the API key header name for all API requests.
   *
   * @param apiKeyHeader The header name to use for the API key
   */
  public void setApiKeyHeader(String apiKeyHeader) {
    ApiKeyAuthConfig apiKeyAuthConfig = this.config.getApiKeyAuthConfig();
    apiKeyAuthConfig.setApiKeyHeader(apiKeyHeader);
  }
}
// c029837e0e474b76bc487506e8799df5e3335891efe4fb02bda7a1441840310c
