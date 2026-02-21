package com.blackrock.autosave.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;


    @Setter
    @Getter
    public class FilterResponse {

        private List<Transaction> valid;
        private List<InvalidTransaction> invalid;

        public FilterResponse() {
        }

        public FilterResponse(List<Transaction> valid, List<InvalidTransaction> invalid) {
            this.valid = valid;
            this.invalid = invalid;
        }

    }

