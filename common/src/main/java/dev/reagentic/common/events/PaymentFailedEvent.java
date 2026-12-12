package dev.reagentic.common.events;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import dev.reagentic.common.money.Money;

import java.time.Instant;


public record PaymentFailedEvent(
        String eventType,
        String paymentId,
        String sourceAccountId,
        Money amount,
        String currency,
        String reason,
        String idempotencyKey,
        boolean debitApplied,
        boolean compensateApplied,
        long timestamp) {

    public PaymentFailedEvent {
        if (timestamp == 0) timestamp = Instant.now().toEpochMilli();
    }

    
    @JsonCreator
    public static PaymentFailedEvent from(
            @JsonProperty("eventType") String eventType,
            @JsonProperty("paymentId") String paymentId,
            @JsonProperty("sourceAccountId") String sourceAccountId,
            @JsonProperty("amount") Money amount,
            @JsonProperty("currency") String currency,
            @JsonProperty("reason") String reason,
            @JsonProperty("idempotencyKey") String idempotencyKey,
            @JsonProperty("debitApplied") Boolean debitApplied,
            @JsonProperty("compensateApplied") Boolean compensateApplied,
            @JsonProperty("timestamp") long timestamp) {
        boolean debit = debitApplied != null && debitApplied;
        boolean compensated = compensateApplied != null ? compensateApplied : debit;
        return new PaymentFailedEvent(eventType, paymentId, sourceAccountId, amount, currency, reason,
                idempotencyKey, debit, compensated, timestamp);
    }

    public PaymentFailedEvent(String paymentId, String sourceAccountId, Money amount, String currency,
                              String reason, String idempotencyKey, long timestamp) {
        this("PaymentFailed", paymentId, sourceAccountId, amount, currency, reason, idempotencyKey, false, false, timestamp);
    }

    public PaymentFailedEvent(String paymentId, String sourceAccountId, Money amount, String currency,
                              String reason, String idempotencyKey, boolean debitApplied, long timestamp) {
        this("PaymentFailed", paymentId, sourceAccountId, amount, currency, reason, idempotencyKey, debitApplied, debitApplied, timestamp);
    }

    public PaymentFailedEvent(String paymentId, String sourceAccountId, Money amount, String currency,
                              String reason, String idempotencyKey, boolean debitApplied, boolean compensateApplied, long timestamp) {
        this("PaymentFailed", paymentId, sourceAccountId, amount, currency, reason, idempotencyKey, debitApplied, compensateApplied, timestamp);
    }
}
