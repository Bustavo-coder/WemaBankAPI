package org.example.src.services;

import org.example.src.data.model.Account;
import org.example.src.data.model.AccountType;
import org.example.src.data.repository.AccountRepository;
import org.example.src.dto.request.DoTransferRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.math.BigDecimal;
import java.time.ZonedDateTime;

import static org.testng.AssertJUnit.assertEquals;
import static org.testng.AssertJUnit.assertTrue;

@SpringBootTest
public class AccountServiceTest {
    @Autowired
    private AccountService accountService;
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private GeneratingNumberService generatingNumberService;


    @Test
    @DisplayName("test do Transfer With a business account 4th transaction and discount 27% on chargesFee")
   public void doTransfer() {
        Account senderAccount = Account.builder().
                balance(new BigDecimal("170000")).accountType(AccountType.BUSINESS).
                accountNumber(generatingNumberService.generateAccountNumber()).
                transactionCount(4).
                build();
        Account receiverAccount = Account.builder().
                balance(new BigDecimal("100")).accountType(AccountType.BUSINESS)
                .accountNumber(generatingNumberService.generateAccountNumber()).
                build();
       senderAccount =  accountRepository.save(senderAccount);
       receiverAccount =  accountRepository.save(receiverAccount);
        DoTransferRequest request = DoTransferRequest.builder().
                amount("155000").receiverNumber(receiverAccount.getAccountNumber()).
                senderNumber(senderAccount.getAccountNumber()).build();
        accountService.doTransfer(request);
        assertEquals("9342.5000", accountRepository.findById(senderAccount.getId()).get().getBalance().toString());
    }

}