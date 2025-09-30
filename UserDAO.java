package com.jdbc.dao;

import java.util.List;

import com.jdbc.entity.User;

public interface UserDAO {

	void addUser(User user);

	User getUser(int id);

	void updateUser(User user);

	void deleteUser(int id);

	List<User>getAllUsers();


}
