package com.blackrock.autosave.model;

import lombok.Getter;

import java.util.List;

@Getter
public class ValidatorResponse {
    private List<Transaction> valid;
    private List<InvalidTransaction> invalid;
    private List<Transaction> duplicate;

    public ValidatorResponse(List<Transaction> valid,
                             List<InvalidTransaction> invalid,
                             List<Transaction> duplicate) {
        this.valid = valid;
        this.invalid = invalid;
        this.duplicate = duplicate;
    }

}
