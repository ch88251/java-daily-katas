package com.katas.collections;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MapInitializationTest {

    @Test
    void testGetStatusDescription() {
        MapInitialization mapInitialization = new MapInitialization();
        assertEquals("OK", mapInitialization.getStatusDescription(200));
        assertEquals("Created", mapInitialization.getStatusDescription(201));
        assertEquals("Bad Request", mapInitialization.getStatusDescription(400));
        assertEquals("Unauthorized", mapInitialization.getStatusDescription(401));
        assertEquals("Forbidden", mapInitialization.getStatusDescription(403));
        assertEquals("Not Found", mapInitialization.getStatusDescription(404));
        assertEquals("Internal Server Error", mapInitialization.getStatusDescription(500));
        assertEquals("Unknown Status", mapInitialization.getStatusDescription(999));
    }
}
