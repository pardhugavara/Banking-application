package com.wipro.bank.service;

import com.wipro.bank.dto.BankResponse;
import com.wipro.bank.dto.CreditDebitRequest;
import com.wipro.bank.dto.EnquiryRequest;
import com.wipro.bank.dto.LoginDto;
import com.wipro.bank.dto.TransferRequest;
import com.wipro.bank.dto.UserRequest;

public interface UserService {
BankResponse createAccount(UserRequest userRequest);

BankResponse balanceEnquiry(EnquiryRequest enquiryRequest);

String nameEnquiry(EnquiryRequest enquiryRequest);

 BankResponse creditAccount(CreditDebitRequest request);
 
 BankResponse debitamount(CreditDebitRequest request);
 
 BankResponse transfer(TransferRequest request);
 
 BankResponse Login(LoginDto loginDto);
}
