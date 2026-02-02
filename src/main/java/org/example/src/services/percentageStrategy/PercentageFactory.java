package org.example.src.services.percentageStrategy;

import org.example.src.data.model.AccountType;
import org.example.src.exceptions.InvalidAccountTypeException;
import org.springframework.stereotype.Component;

@Component
public class PercentageFactory {
    private PerCentageStrategy strategy;

    public PerCentageStrategy create(String type) {
        if(type.equals(String.valueOf(AccountType.BUSINESS))) return new BusinessPercentStrategy();
        if(type.equals(String.valueOf(AccountType.RETAIL))) return new RetailPercentStrategy();
        throw new InvalidAccountTypeException("Invalid Account Type");
    }

}
