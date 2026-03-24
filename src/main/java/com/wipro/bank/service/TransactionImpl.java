package com.wipro.bank.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.bank.dto.Transactiondto;
import com.wipro.bank.entity.Transaction;
import com.wipro.bank.repo.TransactionRepo;
@Service
public class TransactionImpl implements transactionService{
@Autowired
TransactionRepo repo;
	@Override
	public void savetransaction(Transactiondto transactiondto) {
		// TODO Auto-generated method stub
		Transaction transaction=Transaction.builder()
				.transactinoType(transactiondto.getTransactinoType())
				.accountNumber(transactiondto.getAccountNumber())
				.amount(transactiondto.getAmount())
				.status("Success")
				.build();
		repo.save(transaction);
	}

}
