package org.example.src.services;

import org.example.src.dto.request.BuyAirtimeRequest;
import org.example.src.dto.request.DoTransferRequest;
import org.example.src.dto.response.BuyAirtimeResponse;
import org.example.src.dto.response.DoTransferResponse;

public interface AccountService {
    DoTransferResponse doTransfer (DoTransferRequest request);
    BuyAirtimeResponse buyTransfer (BuyAirtimeRequest request);
}
