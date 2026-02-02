package org.example.src.services.percentageStrategy;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
@Service
public class RetailPercentStrategy implements PerCentageStrategy {
    @Override
    public BigDecimal getDiscount(long transactionCount, BigDecimal transactionAmount) {
        boolean isGreater = transactionAmount.compareTo(new BigDecimal("50000")) >= 0;
        if(transactionCount > 3 && isGreater){
            return new BigDecimal("0.18");
        }
        return new BigDecimal("0");
    }


}
