package com.user.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.user.entity.User;

@Service
public class UserServiceImpl implements UserService{
	
	//fake user list
	
	List<User> list=List.of(
			new User(1311L,"Max","12345678"),
			new User(1312L,"John","7536188"),
			new User(1313L,"Sarah","93765131")
			);

	@Override
	public User getUser(Long id) {
		return list.stream().filter(user -> user.getUserId().equals(id)).findAny().orElse(null);
	}

}
