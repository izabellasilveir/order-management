package com.example.order_management.utils;

import java.util.HashMap;
import java.util.Map;

public class BaseUtils {

    public static Map<String, Object> createSuccessResponse(String message, Object data) {
        Map<String, Object> response = new HashMap();
        response.put("success", true);
        response.put("data", data);
        response.put("message", message);

        return response;
    }

    
    public static Map<String, Object> createErrorResponse(String message) {
        Map<String, Object> response = new HashMap();
        response.put("success", false);
        response.put("message", message);

        return response;
    }
}
