package com.intro.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.intro.Entity.User;
import com.intro.repository.UserRepo;
@Service
public class UserService {
	@Autowired
	private UserRepo userrepo;
	
	public User RegisterUser(User user) {
		return userrepo.save(user);
		
	}

}
