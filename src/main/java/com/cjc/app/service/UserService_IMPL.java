package com.cjc.app.service;

import java.util.HashSet;
import java.util.Set;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.cjc.app.model.User;
import com.cjc.app.repository.UserRepository;
@Service
public class UserService_IMPL implements UserService , UserDetailsService
{
	private UserRepository userrepository;
	private PasswordEncoder encoder;
	
	public UserService_IMPL(UserRepository userrepository, PasswordEncoder encoder) {
		super();
		this.userrepository = userrepository;
		this.encoder = encoder;
	}

	@Override
	public User saveUser(User user) {
		String password = user.getPassword();
		String encodedPAssword = encoder.encode(password);
		user.setPassword(encodedPAssword);
		return userrepository.save(user);
		 
	}
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User dbuser= userrepository.findByUserName(username);
		GrantedAuthority authority=new SimpleGrantedAuthority(dbuser.getRole());
		
		Set<GrantedAuthority> auth=new HashSet<GrantedAuthority>();
		auth. add(authority);
		return new org.springframework.security.core.userdetails.User(username, dbuser.getPassword(), auth);
		 
	}
	

}
