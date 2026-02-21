package com.blackrock.autosave.model;

public class InvalidTransaction extends Transaction{
    private String message;

    public InvalidTransaction(Transaction t, String message) {
        super(t.getDate(), t.getAmount(), t.getCeiling(), t.getRemanent());
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
