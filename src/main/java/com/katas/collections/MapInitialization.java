package com.katas.collections;

import java.util.Map;

/**
 * Demonstrates the use Map.of and getOrDefault().
 */
public class MapInitialization {

    /**
     * Returns status code with their descriptions.
     */
    String getStatusDescription(int statusCode) {
        Map<Integer, String> statusDescriptions = Map.of(
            200, "OK",
            201, "Created",
            400, "Bad Request",
            401, "Unauthorized",
            403, "Forbidden",
            404, "Not Found",
            500, "Internal Server Error"
        );
        return statusDescriptions.getOrDefault(statusCode, "Unknown Status");
    }
}
