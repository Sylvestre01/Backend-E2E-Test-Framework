package com.model;

import java.math.BigDecimal;

public class PaymentDTO {
    private Long id;
    private String type;   // e.g. "FUNDING", "REPAYMENT"
    private BigDecimal amount;
    private String rawResponse;    // optional field

    public PaymentDTO() {}

    public PaymentDTO(Long id, String type, BigDecimal amount, String rawResponse) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.rawResponse = rawResponse;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getRawResponse() { return rawResponse; }
    public void setRawResponse(String rawResponse) { this.rawResponse = rawResponse; }
}
