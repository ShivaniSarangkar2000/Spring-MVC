package com.tka.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dao.UserDao;
import com.tka.entity.User;

@Service
public class UserService {

	@Autowired
	UserDao dao;

	public boolean registerUser(User user) {

		boolean isRegister = dao.registerUser(user);
		return isRegister;
	}

	public List<User> allusers() {
		List<User> list = dao.allusers();
		return list;

	}
	public void deleteUser(String  username) {

		dao.deleteUser(username);
}
}