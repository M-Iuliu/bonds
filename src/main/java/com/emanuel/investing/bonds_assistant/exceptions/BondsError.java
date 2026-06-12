package com.emanuel.investing.bonds_assistant.exceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum BondsError {

    BOND_NOT_FOUND(HttpStatus.NOT_FOUND, "Bond not found"),
    BOND_ALREADY_EXISTS(HttpStatus.CONFLICT, "Bond already exists"),
    INVALID_PRICE(HttpStatus.BAD_REQUEST, "Invalid Price format");

    private final HttpStatus status;
    private final String message;

    BondsError(HttpStatus status, String message) {
        this.status = status;
        this.message = message;
    }

}
