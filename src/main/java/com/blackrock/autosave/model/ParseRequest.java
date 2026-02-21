package com.blackrock.autosave.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class ParseRequest {
    private List<Expense> expenses;

}
