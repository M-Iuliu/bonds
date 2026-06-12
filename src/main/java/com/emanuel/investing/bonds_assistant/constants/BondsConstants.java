package com.emanuel.investing.bonds_assistant.constants;

import org.springframework.http.HttpStatus;

public class BondsConstants {

    private BondsConstants() {
        //disable instantiation
    }

    // HTTP Status Codes (from HttpStatus enum)
    public static final HttpStatus STATUS_OK = HttpStatus.OK; // 200
    public static final HttpStatus STATUS_CREATED = HttpStatus.CREATED; // 201
    public static final HttpStatus STATUS_INTERNAL_SERVER_ERROR = HttpStatus.INTERNAL_SERVER_ERROR; // 500
    public static final HttpStatus STATUS_UPDATED = HttpStatus.OK; // 200
    public static final HttpStatus STATUS_PATCH = HttpStatus.OK; // 200
    public static final HttpStatus STATUS_DELETE = HttpStatus.NO_CONTENT; // 204

    // Optional: You can also add custom messages corresponding to status codes if needed.
    public static String SAVING = "Saving Data";
    public static final String MESSAGE_UPDATED = "Resource was updated successfully.";
    public static final String MESSAGE_OK = "Request was successful.";
    public static final String MESSAGE_CREATED = "Resource was created successfully.";
    public static final String MESSAGE_INTERNAL_SERVER_ERROR = "Internal Server Error.";
    public static final String MESSAGE_PATCH = "Resource was partially updated successfully.";
    public static final String MESSAGE_DELETE = "Resource was deleted successfully.";

}