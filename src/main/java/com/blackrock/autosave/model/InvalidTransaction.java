package com.blackrock.autosave.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class InvalidTransaction extends Transaction{
    private String message;

    public InvalidTransaction(Transaction t, String message) {
        super(t.getDate(), t.getAmount(), t.getCeiling(), t.getRemanent());
        this.message = message;
    }

}
