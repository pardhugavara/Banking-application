package com.wipro.bank.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransferRequest {
private String sourceAccountNumber;
private String destinationAccountNumber;
private BigDecimal amount;
}
