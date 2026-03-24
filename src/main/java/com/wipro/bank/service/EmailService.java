package com.wipro.bank.service;

import com.wipro.bank.dto.EmailDetails;

public interface EmailService {

	
	void sendEmailAlert(EmailDetails emailDetails);
}
