package org.example.src.services.percentageStrategy;



import java.math.BigDecimal;

public interface PerCentageStrategy {
    BigDecimal getDiscount(long transaction, BigDecimal transactionAmount);
}
