package com.wipro.bank.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collection;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.AssertFalse.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User implements UserDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private String firstName;
private String lastName;
private String otherName;
private String gender;
private String address;
private String stateOfOrigin;
private String accountNumber;
private BigDecimal accountBalance;
private String email;
private String password;
private String phoneNumber;
private String alternatePhoneNumber;

private String Status;
private Role role;
@CreationTimestamp
private LocalDate createdAt;
@UpdateTimestamp
private LocalDate modifiedAt;
@Override
public Collection<? extends GrantedAuthority> getAuthorities() {
	// TODO Auto-generated method stub
	return java.util.List.of(new SimpleGrantedAuthority(role.name())) ;
}
@Override
public String getUsername() {
	// TODO Auto-generated method stub
	return email;
}

@Override
public boolean isAccountNonExpired() {
	return true;
	
}
@Override
public boolean isAccountNonLocked() {
	return true;
	
}
@Override
public boolean isCredentialsNonExpired() {
	return	true;
}
@Override
public boolean isEnabled() {
	return true;
}
@Override
public String getPassword() {
	return password;
}
}
