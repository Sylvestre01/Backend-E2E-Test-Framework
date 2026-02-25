package com.model;

import java.math.BigDecimal;

public class AmountDTO {
    private String currency;
    private BigDecimal amount;

    public AmountDTO() {}

    public AmountDTO(String currency, BigDecimal amount) {
        this.currency = currency;
        this.amount = amount;
    }

    // Getters and Setters
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}
