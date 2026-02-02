package org.example.src.services.percentageStrategy;

import java.math.BigDecimal;

public class BusinessPercentStrategy  implements PerCentageStrategy{
    public BigDecimal getDiscount(long transactionCount, BigDecimal transactionAmount) {
        boolean isGreater = transactionAmount.compareTo(new BigDecimal("150000")) >= 0;
        if(transactionCount > 3 && isGreater){
            return new BigDecimal("0.27");
        }
        return new BigDecimal("0");
    }
}
