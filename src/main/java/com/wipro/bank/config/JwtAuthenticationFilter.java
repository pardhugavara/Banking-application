package com.wipro.bank.config;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import io.micrometer.common.lang.NonNull;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
@Component
@AllArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter{
	@Autowired
private JwtTokenProvider jwtTokenProvider;
	@Autowired
private UserDetailsService userDetailsService;
	@Override
	protected void doFilterInternal(@NonNull HttpServletRequest request,@NonNull HttpServletResponse response,@NotNull FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		String token=getTokenFromRequest(request);
		if(StringUtils.hasText(token)&& jwtTokenProvider.validatetoken(token)) {
			String userName=jwtTokenProvider.getUserName(token);
				UserDetails userDetails=userDetailsService.loadUserByUsername(userName);
				UsernamePasswordAuthenticationToken authtoken=new UsernamePasswordAuthenticationToken(userName,null, userDetails.getAuthorities());
				authtoken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(authtoken);
		}
		filterChain.doFilter(request, response);
		
	}
	private String getTokenFromRequest(HttpServletRequest request) {
		// TODO Auto-generated method stub
		String barertoken=request.getHeader("Authorization");
		if(StringUtils.hasText(barertoken)&& barertoken.startsWith("Bearer ")) {
			return barertoken.substring(7);
		}
		return null;
	}

}
