package org.example.src.controllers;

import org.example.src.data.model.Account;
import org.example.src.data.model.ResponseObject;
import org.example.src.dto.request.DoTransferRequest;
import org.example.src.exceptions.BankException;
import org.example.src.services.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/account")
public class AccountServiceController {
    @Autowired
    AccountService accountService;

    @PostMapping("/transfer")
    public ResponseEntity<?> doTransfer(@RequestBody DoTransferRequest request) {
        try {
            return new ResponseEntity<>(new ResponseObject(true,accountService.doTransfer(request)), HttpStatus.OK);
        }
        catch (BankException b){
            return new ResponseEntity<>(new ResponseObject(false,b.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
}
