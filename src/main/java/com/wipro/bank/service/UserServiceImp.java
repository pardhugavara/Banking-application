package com.wipro.bank.service;

import java.math.BigDecimal;
import java.math.BigInteger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.wipro.bank.config.JwtTokenProvider;
import com.wipro.bank.config.SecurityConfig;
import com.wipro.bank.dto.AccountInfo;
import com.wipro.bank.dto.BankResponse;
import com.wipro.bank.dto.CreditDebitRequest;
import com.wipro.bank.dto.EmailDetails;
import com.wipro.bank.dto.EnquiryRequest;
import com.wipro.bank.dto.LoginDto;
import com.wipro.bank.dto.Transactiondto;
import com.wipro.bank.dto.TransferRequest;
import com.wipro.bank.dto.UserRequest;
import com.wipro.bank.entity.Role;
import com.wipro.bank.entity.User;
import com.wipro.bank.repo.UserRepo;
import com.wipro.bank.utils.AccountUtils;

@Service
public class UserServiceImp implements UserService {
    @Autowired
    UserRepo userRepo;
    @Autowired
    EmailService emailService;
    
    @Autowired
   transactionService transactionService;
    
  @Autowired
    SecurityConfig securityConfig;

  @Autowired
  private PasswordEncoder passwordEncoder;
  
  @Autowired
AuthenticationManager authenticationManager;
  @Autowired
  JwtTokenProvider jwtTokenProvider;

  @Override

  public BankResponse createAccount(UserRequest userRequest) {
      if (userRepo.existsByEmail(userRequest.getEmail())) {
          return BankResponse.builder()
                  .responseCode(AccountUtils.AccountExistscode)
                  .responseMessage(AccountUtils.AccountExistsMsg)
                  .accountInfo(null)
                  .build();
      }

      User newUser = User.builder()
              .firstName(userRequest.getFirstName())
              .lastName(userRequest.getLastName())
              .otherName(userRequest.getOtherName())
              .gender(userRequest.getGender())
              .address(userRequest.getAddress())
              .stateOfOrigin(userRequest.getStateOfOrigin())
              .accountNumber(AccountUtils.generateAccountNumber())
              .email(userRequest.getEmail())
              .password(passwordEncoder.encode(userRequest.getPassword()))
              .accountBalance(BigDecimal.ZERO)
              .phoneNumber(userRequest.getPhoneNumber())
              .alternatePhoneNumber(userRequest.getAlternatePhoneNumber())
              .Status("Active")
              .role(Role.valueOf("ROLE_ADMIN".toString()))
              .build();

      User savedUser = userRepo.save(newUser);

      return BankResponse.builder()
              .responseCode(AccountUtils.Accountcreationcode)
              .responseMessage(AccountUtils.AccountCreationMessage)
              .accountInfo(AccountInfo.builder()
                      .accountName(savedUser.getFirstName() + " " + savedUser.getLastName())
                      .accountNumber(savedUser.getAccountNumber())
                      .accountBalance(savedUser.getAccountBalance())
                      .build())
              .build();
  }


  @Override
	public BankResponse balanceEnquiry(EnquiryRequest enquiryRequest) {
		// TODO Auto-generated method stub
		boolean isaccexist=userRepo.existsByAccountNumber(enquiryRequest.getAccountNumber());
		
		if(!isaccexist) {
			return BankResponse.builder()
					.accountInfo(null)
					.responseCode(AccountUtils.Accountnotexistcode)
					.responseMessage(AccountUtils.AccountnotexistMessage)
					.build();
		}
		User founduser=userRepo.findByAccountNumber(enquiryRequest.getAccountNumber());
		return BankResponse.builder()
				.responseCode(AccountUtils.Accountfoundcode)
				.responseMessage(AccountUtils.AccountdoundMessage)
				.accountInfo(AccountInfo.builder()
						.accountName(founduser.getFirstName()+" "+founduser.getLastName())
						.accountNumber(founduser.getAccountNumber())
						.accountBalance(founduser.getAccountBalance())
						.build())
				.build();
	}

	@Override
	public String nameEnquiry(EnquiryRequest enquiryRequest) {
boolean isaccexist=userRepo.existsByAccountNumber(enquiryRequest.getAccountNumber());
		
		if(!isaccexist) {
			return AccountUtils.AccountnotexistMessage;
		}
		User founduser=userRepo.findByAccountNumber(enquiryRequest.getAccountNumber());
		
		return founduser.getFirstName()+" "+founduser.getLastName();
	}

	@Override
	public BankResponse creditAccount(CreditDebitRequest request) {
		boolean isaccexist=userRepo.existsByAccountNumber(request.getAccountNumber());
		if(!isaccexist) {
			return BankResponse.builder()
					.accountInfo(null)
					.responseCode(AccountUtils.Accountnotexistcode)
					.responseMessage(AccountUtils.AccountnotexistMessage)
					.build();
		}
		User founduser=userRepo.findByAccountNumber(request.getAccountNumber());
			founduser.setAccountBalance(founduser.getAccountBalance().add(request.getAmount()));
			userRepo.save(founduser);
			
			//transaction

		    Transactiondto transactiondto=Transactiondto.builder()
		    		.accountNumber(founduser.getAccountNumber())
		    		.transactinoType("CREDIT")
		    		.amount(request.getAmount())
		    		
		    		.build();
		    
		    transactionService.savetransaction(transactiondto);
			
		return BankResponse.builder()
				.responseCode(AccountUtils.Accountcreditcode)
				.responseMessage(AccountUtils.Accountcreditmessage)
				.accountInfo(AccountInfo.builder()
						.accountBalance(founduser.getAccountBalance())
						.accountName(founduser.getFirstName()+" "+founduser.getLastName())
						.accountNumber(founduser.getAccountNumber())
						.build())
				.build();
	}

	@Override
	public BankResponse debitamount(CreditDebitRequest request) {
		// TODO Auto-generated method stub
		boolean isaccexist=userRepo.existsByAccountNumber(request.getAccountNumber());
		if(!isaccexist) {
			return BankResponse.builder()
					.accountInfo(null)
					.responseCode(AccountUtils.Accountnotexistcode)
					.responseMessage(AccountUtils.AccountnotexistMessage)
					.build();
		}
		User usertodebit=userRepo.findByAccountNumber(request.getAccountNumber());
		BigInteger avlbal=(usertodebit.getAccountBalance().toBigInteger());
		BigInteger dibitamount=(request.getAmount().toBigInteger());
		
		if(avlbal.intValue()<dibitamount.intValue()) {
			return BankResponse.builder()
					.accountInfo(null)
					.responseCode(AccountUtils.lessdebitamountcode)
					.responseMessage(AccountUtils.lessdebitamountmessage)
					.build();
		}

	   
		
		else {
			usertodebit.setAccountBalance(usertodebit.getAccountBalance().subtract(request.getAmount()));
			userRepo.save(usertodebit);
			
			 Transactiondto transactiondto=Transactiondto.builder()
			    		.accountNumber(usertodebit.getAccountNumber())
			    		.transactinoType("CREDIT")
			    		.amount(request.getAmount())
			    		
			    		.build();
			    
			    transactionService.savetransaction(transactiondto);
			return BankResponse.builder()
					.responseCode(AccountUtils.Accountdebitcode)
					.responseMessage(AccountUtils.Accountdebitmessage)
					.accountInfo(AccountInfo.builder()
							.accountBalance(usertodebit.getAccountBalance())
							.accountName(usertodebit.getFirstName()+""+usertodebit.getLastName())
							.accountNumber(usertodebit.getAccountNumber())
							.build())
					.build();
			
		}
		
	}

	@Override
	public BankResponse transfer(TransferRequest request) {
	    // Check if source account exists
	    boolean sourceAccExist = userRepo.existsByAccountNumber(request.getSourceAccountNumber());
	    if (!sourceAccExist) {
	        return BankResponse.builder()
	                .accountInfo(null)
	                .responseCode(AccountUtils.Accountnotexistcode)
	                .responseMessage(AccountUtils.AccountnotexistMessage)
	                .build();
	    }

	    // Check if destination account exists
	    boolean destinationAccExist = userRepo.existsByAccountNumber(request.getDestinationAccountNumber());
	    if (!destinationAccExist) {
	        return BankResponse.builder()
	                .accountInfo(null)
	                .responseCode(AccountUtils.Accountnotexistcode)
	                .responseMessage(AccountUtils.AccountnotexistMessage)
	                .build();
	    }

	    // Retrieve source account
	    User sourceAccount = userRepo.findByAccountNumber(request.getSourceAccountNumber());
	    // Check if the source account has sufficient balance
	    if (request.getAmount().compareTo(sourceAccount.getAccountBalance()) > 0)	 {
	        return BankResponse.builder()
	                .accountInfo(null)
	                .responseCode(AccountUtils.insuuficientitcode)
	                .responseMessage(AccountUtils.insufficientmessage)
	                .build();
	    }

	    // Perform the transfer
	    sourceAccount.setAccountBalance(sourceAccount.getAccountBalance().subtract(request.getAmount()));
	    userRepo.save(sourceAccount);

	    User destinationAccount = userRepo.findByAccountNumber(request.getDestinationAccountNumber());
	    destinationAccount.setAccountBalance(destinationAccount.getAccountBalance().add(request.getAmount()));
	    userRepo.save(destinationAccount);


		 Transactiondto transactiondto=Transactiondto.builder()
		    		.accountNumber(destinationAccount.getAccountNumber())
		    		.transactinoType("CREDIT")
		    		.amount(request.getAmount())
		    		
		    		.build();
		    
		    transactionService.savetransaction(transactiondto);
	    return BankResponse.builder()
	            .accountInfo(null)
	            .responseCode(AccountUtils.transfercode)
	            .responseMessage(AccountUtils.transfermessage)
	            .build();
	}

	
	public BankResponse Login(LoginDto logindto) {
		Authentication authentication=null;
		authentication=authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(logindto.getEmail(),logindto.getPassword())
				);
		
		EmailDetails logialert=EmailDetails.builder()
				.subject("you are logged in")
				.recipient(logindto.getEmail())
				.messageBody("you logged into ur account")
				.build();
	emailService.sendEmailAlert(logialert);
	
	return BankResponse.builder()
			.responseCode("login success")
			.responseMessage(jwtTokenProvider.generateToken(authentication))
			.build();
	}
	
}
