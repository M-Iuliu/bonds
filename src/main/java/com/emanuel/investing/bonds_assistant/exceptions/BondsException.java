package com.emanuel.investing.bonds_assistant.exceptions;

import lombok.Getter;

@Getter
public class BondsException extends RuntimeException {

    private final BondsError error;

    public BondsException(BondsError error) {
        super(error.getMessage());
        this.error = error;
    }

}