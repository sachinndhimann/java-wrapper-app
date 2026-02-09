package com.tasksphere.client.auth;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tasksphere.client.common.ApiException;
import okhttp3.*;

import java.io.IOException;
import java.util.Map;

public class AuthClient {

    private final String baseUrl;
    private final OkHttpClient http = new OkHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public AuthClient(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public String login(String username, String password) throws Exception {
        Map<String, String> payload = Map.of(
            "username", username,
            "password", password
        );

        Request request = new Request.Builder()
            .url(baseUrl + "/api/auth/login")
            .post(RequestBody.create(
                mapper.writeValueAsString(payload),
                MediaType.parse("application/json")))
            .build();

        try (Response response = http.newCall(request).execute()) {
            String responseBody = response.body().string();
            
            if (!response.isSuccessful()) {
                throw new ApiException(response.code(), responseBody);
            }

            Map<String, Object> result = mapper.readValue(responseBody, Map.class);
            return (String) result.get("token");
        } catch (IOException e) {
            throw new ApiException("Network error: " + e.getMessage());
        }
    }

    public void register(String username, String password, String email) throws Exception {
        Map<String, String> payload = Map.of(
            "username", username,
            "password", password,
            "email", email
        );

        Request request = new Request.Builder()
            .url(baseUrl + "/api/auth/register")
            .post(RequestBody.create(
                mapper.writeValueAsString(payload),
                MediaType.parse("application/json")))
            .build();

        try (Response response = http.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                String responseBody = response.body().string();
                throw new ApiException(response.code(), responseBody);
            }
        } catch (IOException e) {
            throw new ApiException("Network error: " + e.getMessage());
        }
    }
}
