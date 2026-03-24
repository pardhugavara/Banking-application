package com.wipro.bank.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Transactiondto {
	private String transactinoType;
	private BigDecimal amount;
	private String accountNumber;
	private String status;

}
