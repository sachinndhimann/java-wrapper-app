package com.tasksphere.client.tasks;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tasksphere.client.common.ApiException;
import okhttp3.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class TaskClient {

    private final String baseUrl;
    private final String token;
    private final OkHttpClient http = new OkHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public TaskClient(String baseUrl, String token) {
        this.baseUrl = baseUrl;
        this.token = token;
    }

    public Task create(String title, String description) throws Exception {
        Map<String, String> payload = Map.of(
            "title", title,
            "description", description
        );

        Request request = new Request.Builder()
            .url(baseUrl + "/api/tasks")
            .post(RequestBody.create(
                mapper.writeValueAsString(payload),
                MediaType.parse("application/json")))
            .header("Authorization", "Bearer " + token)
            .build();

        try (Response response = http.newCall(request).execute()) {
            String responseBody = response.body().string();
            
            if (!response.isSuccessful()) {
                throw new ApiException(response.code(), responseBody);
            }

            return mapper.readValue(responseBody, Task.class);
        } catch (IOException e) {
            throw new ApiException("Network error: " + e.getMessage());
        }
    }

    public Task get(int taskId) throws Exception {
        Request request = new Request.Builder()
            .url(baseUrl + "/api/tasks/" + taskId)
            .get()
            .header("Authorization", "Bearer " + token)
            .build();

        try (Response response = http.newCall(request).execute()) {
            String responseBody = response.body().string();
            
            if (!response.isSuccessful()) {
                throw new ApiException(response.code(), responseBody);
            }

            return mapper.readValue(responseBody, Task.class);
        } catch (IOException e) {
            throw new ApiException("Network error: " + e.getMessage());
        }
    }

    public Task[] list() throws Exception {
        Request request = new Request.Builder()
            .url(baseUrl + "/api/tasks")
            .get()
            .header("Authorization", "Bearer " + token)
            .build();

        try (Response response = http.newCall(request).execute()) {
            String responseBody = response.body().string();
            
            if (!response.isSuccessful()) {
                throw new ApiException(response.code(), responseBody);
            }

            return mapper.readValue(responseBody, Task[].class);
        } catch (IOException e) {
            throw new ApiException("Network error: " + e.getMessage());
        }
    }

    public Task update(int taskId, String title, String description, String status) throws Exception {
        Map<String, String> payload = new HashMap<>();
        if (title != null) payload.put("title", title);
        if (description != null) payload.put("description", description);
        if (status != null) payload.put("status", status);

        Request request = new Request.Builder()
            .url(baseUrl + "/api/tasks/" + taskId)
            .put(RequestBody.create(
                mapper.writeValueAsString(payload),
                MediaType.parse("application/json")))
            .header("Authorization", "Bearer " + token)
            .build();

        try (Response response = http.newCall(request).execute()) {
            String responseBody = response.body().string();
            
            if (!response.isSuccessful()) {
                throw new ApiException(response.code(), responseBody);
            }

            return mapper.readValue(responseBody, Task.class);
        } catch (IOException e) {
            throw new ApiException("Network error: " + e.getMessage());
        }
    }

    public void delete(int taskId) throws Exception {
        Request request = new Request.Builder()
            .url(baseUrl + "/api/tasks/" + taskId)
            .delete()
            .header("Authorization", "Bearer " + token)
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
