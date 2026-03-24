package com.wipro.bank.controller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.bank.dto.BankResponse;
import com.wipro.bank.dto.CreditDebitRequest;
import com.wipro.bank.dto.EnquiryRequest;
import com.wipro.bank.dto.LoginDto;
import com.wipro.bank.dto.TransferRequest;
import com.wipro.bank.dto.UserRequest;
import com.wipro.bank.service.UserService;



import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {


    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @PostMapping
    public BankResponse createAccount(@RequestBody UserRequest userRequest) {
        logger.info("Create account request received for user: {}", userRequest.getEmail());
        BankResponse response = userService.createAccount(userRequest);
        logger.info("Account created successfully for user: {}", userRequest.getEmail());
        return response;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDto logindto) {
        logger.info("Login request received for user: {}", logindto.getEmail());
        try {
            BankResponse response = userService.Login(logindto);
            logger.info("Login successful for user: {}", logindto.getEmail());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Login failed for user: {}", logindto.getEmail(), e);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Login failed: " + e.getMessage());
        }
    }	
//	@PostMapping
//public BankResponse createAccount(@RequestBody UserRequest userRequest) {
//	return userService.createAccount(userRequest);
//	
//}
//	@PostMapping("/login")
//	public BankResponse login(@RequestBody LoginDto logindto) {
//		return userService.Login(logindto);	
//	}
	@GetMapping("/balenq")
	public BankResponse balanceenquiry(@RequestBody EnquiryRequest enquiryRequest) {
		return userService.balanceEnquiry(enquiryRequest);
	}
	@GetMapping("/nameenq")
	public String Nameenquiry(@RequestBody EnquiryRequest enquiryRequest) {
		return userService.nameEnquiry(enquiryRequest);
	}
	@PostMapping("/credit")
	public BankResponse creditmoney(@RequestBody CreditDebitRequest req) {
		return userService.creditAccount(req);
	}
	@PostMapping("/debit")
	public BankResponse debitmoney(@RequestBody CreditDebitRequest req) {
		return userService.debitamount(req);
	}
	@PostMapping("transfer")
	public BankResponse tranfermoney(@RequestBody TransferRequest request) {
		return userService.transfer(request);
		
	}
	@GetMapping("/test")
	public String testCors() {
	    return "CORS is working!";
	}

	
}
