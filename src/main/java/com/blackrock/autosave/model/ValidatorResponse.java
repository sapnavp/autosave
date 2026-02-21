package com.blackrock.autosave.model;

import java.util.List;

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

    public List<Transaction> getValid() { return valid; }
    public List<InvalidTransaction> getInvalid() { return invalid; }
    public List<Transaction> getDuplicate() { return duplicate; }
}
