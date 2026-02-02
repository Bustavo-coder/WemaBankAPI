package org.example.src.services;

import org.example.src.data.model.Account;
import org.example.src.data.model.Transaction;
import org.example.src.data.model.TransactionStatus;
import org.example.src.data.model.TransactionType;
import org.example.src.data.repository.AccountRepository;
import org.example.src.data.repository.TransactionRepository;
import org.example.src.dto.request.BuyAirtimeRequest;
import org.example.src.dto.request.DoTransferRequest;
import org.example.src.dto.response.BuyAirtimeResponse;
import org.example.src.dto.response.DoTransferResponse;
import org.example.src.exceptions.AccountNotFound;
import org.example.src.exceptions.InvalidAccountBalance;
import org.example.src.services.percentageStrategy.PerCentageStrategy;
import org.example.src.services.percentageStrategy.PercentageFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.example.src.utils.Mapper.map;

@Service
public class  AccountServiceImpl implements AccountService {
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private TransactionRepository transactionRepository;
    @Autowired
    private PercentageFactory factory;
    @Override
    @Transactional
    public DoTransferResponse doTransfer(DoTransferRequest request) {
        Account senderaccount = accountRepository.findByAccountNumber(request.getSenderNumber()).orElseThrow(() -> new AccountNotFound("Sender Account Not Found"));
        Account receiveraccount = accountRepository.findByAccountNumber(request.getReceiverNumber()).orElseThrow(() -> new AccountNotFound("Receiver Account Not Found"));
        BigDecimal charges = calculateFees(new BigDecimal(request.getAmount()));
        BigDecimal percentageFee = getPercentageAmount(senderaccount.getAccountType().name(),senderaccount.getTransactionCount(),new BigDecimal(request.getAmount()),charges);
        BigDecimal totalChargesFee = getTotalChargesFee(charges,percentageFee);
        BigDecimal totalAmount = totalChargesFee.add(new BigDecimal(request.getAmount()));
        validateAccountBalance(senderaccount.getBalance(),totalAmount);
        withdraw(senderaccount,totalAmount);
        deposit(receiveraccount,new BigDecimal(request.getAmount()));
        senderaccount.setTransactionCount(senderaccount.getTransactionCount() + 1);
        Transaction transaction = map(request.getAmount(),senderaccount.getAccountNumber(),receiveraccount.getAccountNumber(), charges, percentageFee,totalAmount);
        transaction.setStatus(TransactionStatus.COMPLETED);
        accountRepository.save(senderaccount);
        accountRepository.save(receiveraccount);
        transaction.setType(TransactionType.TRANSFER);
        transactionRepository.save(transaction);
        return null;
    }


    private void validateAccountBalance(BigDecimal balance,BigDecimal totalAmount) {
       if(balance.compareTo(totalAmount) < 0) throw new InvalidAccountBalance("Account Balance to Low");
    }

    private void withdraw(Account account, BigDecimal amount) {
         account.setBalance(account.getBalance().subtract(amount));
         accountRepository.save(account);
    }
    private void deposit(Account account, BigDecimal amount) {
        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);
    }

    private BigDecimal calculateFees(BigDecimal amount) {
        return amount.multiply(new BigDecimal("0.05"));
    }

    private BigDecimal getPercentageAmount(String accountType,long transaction,BigDecimal transactionAmount,BigDecimal transactionChargesFee){
        PerCentageStrategy perCentageStrategy = factory.create(accountType);
        return(transactionChargesFee.multiply(perCentageStrategy.getDiscount(transaction, transactionAmount))) ;
    }
    private BigDecimal getTotalChargesFee(BigDecimal chargesFee,BigDecimal percentageAmount){
        return chargesFee.subtract(percentageAmount);
    }



    @Override
    public BuyAirtimeResponse buyTransfer(BuyAirtimeRequest request) {
        return null;
    }
}
