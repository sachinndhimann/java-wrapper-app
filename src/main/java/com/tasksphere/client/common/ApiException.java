package com.tasksphere.client.common;

public class ApiException extends Exception {
    private final int statusCode;
    private final String responseBody;

    public ApiException(String message) {
        super(message);
        this.statusCode = -1;
        this.responseBody = message;
    }

    public ApiException(int statusCode, String responseBody) {
        super("API request failed with status " + statusCode + ": " + responseBody);
        this.statusCode = statusCode;
        this.responseBody = responseBody;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getResponseBody() {
        return responseBody;
    }
}
