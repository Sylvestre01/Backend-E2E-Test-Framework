package com.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public class BalanceResponse {
    private BigDecimal balance;
    private String currency;

    public BalanceResponse() {}

    // Constructor for deserializing a plain number
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public BalanceResponse(BigDecimal balance) {
        this.balance = balance;
        this.currency = "EUR"; // default currency; adjust if endpoint provides it later
    }

    // Optional constructor for object-style responses (not used now, but kept for completeness)
    public BalanceResponse(@JsonProperty("balance") BigDecimal balance,
                           @JsonProperty("currency") String currency) {
        this.balance = balance;
        this.currency = currency;
    }

    // Getters and Setters
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
}
