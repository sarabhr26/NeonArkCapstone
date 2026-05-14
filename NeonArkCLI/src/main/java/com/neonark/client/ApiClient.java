package com.neonark.client;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/*
 * Handles HTTP communication with the backend API.
 */
public class ApiClient {

    /*
     * Base backend URL.
     */
    private static final String BASE_URL =
            "http://localhost:8080";

    private final HttpClient httpClient;

    /*
     * Constructor.
     */
    public ApiClient() {
        this.httpClient =
                HttpClient.newHttpClient();
    }

    /*
     * Send GET request.
     */
    public String get(String endpoint)
            throws IOException,
            InterruptedException {

        HttpRequest request =
                HttpRequest.newBuilder()
                        .uri(
                                URI.create(
                                        BASE_URL + endpoint
                                )
                        )
                        .GET()
                        .build();

        HttpResponse<String> response =
                httpClient.send(
                        request,
                        HttpResponse.BodyHandlers.ofString()
                );

        return response.body();
    }
    /*
     * Send POST request.
     */
    public String post(String endpoint, String jsonBody)
            throws IOException,
            InterruptedException {

        HttpRequest request =
                HttpRequest.newBuilder()
                        .uri(
                                URI.create(
                                        BASE_URL + endpoint
                                )
                        )
                        .header(
                                "Content-Type",
                                "application/json"
                        )
                        .POST(
                                HttpRequest.BodyPublishers
                                        .ofString(jsonBody)
                        )
                        .build();

        HttpResponse<String> response =
                httpClient.send(
                        request,
                        HttpResponse.BodyHandlers.ofString()
                );

        return response.body();
    }
    /*
     * Send PUT request.
     */
    public String put(String endpoint, String jsonBody)
            throws IOException,
            InterruptedException {

        HttpRequest request =
                HttpRequest.newBuilder()
                        .uri(URI.create(BASE_URL + endpoint))
                        .header("Content-Type", "application/json")
                        .PUT(HttpRequest.BodyPublishers.ofString(jsonBody))
                        .build();

        HttpResponse<String> response =
                httpClient.send(
                        request,
                        HttpResponse.BodyHandlers.ofString()
                );

        return response.body();
    }


    /*
     * Send DELETE request.
     */
    public String delete(String endpoint)
            throws IOException,
            InterruptedException {

        HttpRequest request =
                HttpRequest.newBuilder()
                        .uri(
                                URI.create(
                                        BASE_URL + endpoint
                                )
                        )
                        .DELETE()
                        .build();

        HttpResponse<String> response =
                httpClient.send(
                        request,
                        HttpResponse.BodyHandlers.ofString()
                );

        return response.body();
    }
}