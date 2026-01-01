package com.security.demo.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.security.demo.model.User;
import com.security.demo.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Override
	public User createUser(User user) {
//		User newUser=new User();
//		List<User> UserList=new ArrayList();
//		UserList.add(user);
//		newUser.setId(user.getId());
//		newUser.setFirstName(user.getFirstName());
//		newUser.setLastName(user.getLastName());
//		newUser.setDOB(user.getDOB());
//		newUser.setEmail(user.getEmail());
//		newUser.setMobile(user.getMobile());
		
		return user;
	}

}
