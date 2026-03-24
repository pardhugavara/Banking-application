package com.wipro.bank.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.bank.entity.User;

public interface UserRepo extends JpaRepository<User, Long>{
Boolean existsByEmail(String email);

Boolean existsByAccountNumber(String accountNumber);

User findByAccountNumber(String accountNumber);

Optional<User> findByEmail(String email);
}
