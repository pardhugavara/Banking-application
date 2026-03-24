package com.wipro.bank.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountInfo {
	private String accountName;
	private String accountNumber;
	private BigDecimal accountBalance;
}
