package com.jdbc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.jdbc.entity.User;
import com.jdbc.utility.DBConnection;

//✅ This class implements UserDAO interface and provides actual database logic (CRUD operations)
public class UserDAOImp implements UserDAO {

	// 🔹 SQL queries for CRUD operations
		private static final String INSERT_USER = 
				"INSERT INTO user(userid, username, password, email, address, role, createDate, lastLoginDate) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

		private static final String GET_USER = 
				"SELECT * FROM user WHERE userid = ?";

		private static final String UPDATE_USER = 
				"UPDATE user SET username = ?, password = ?, email = ?, address = ?, role = ? WHERE userid = ?";

		private static final String DELETE_USER = 
				"DELETE FROM user WHERE userid = ?";

		private static final String GET_ALL_USERS = 
				"SELECT * FROM user";

		// ======================================
		// 🔹 Add a new user to database
		// ======================================
		@Override
		public void addUser(User user) {
			// try-with-resources: automatically closes connection and statement
			try (Connection connection = DBConnection.getConnection();
				 PreparedStatement pstmt = connection.prepareStatement(INSERT_USER)) 
			{		
				// Setting parameters in PreparedStatement
				pstmt.setInt(1, user.getUserid());                      // user ID
				pstmt.setString(2, user.getUsername());                // username
				pstmt.setString(3, user.getPassword());                // password
				pstmt.setString(4, user.getEmail());                   // email
				pstmt.setString(5, user.getAddress());                 // address
				pstmt.setString(6, user.getRole());                    // role
				pstmt.setTimestamp(7, new Timestamp(System.currentTimeMillis())); // created date (now)
				pstmt.setTimestamp(8, new Timestamp(System.currentTimeMillis())); // last login date (now)

				// Execute update query
				int result = pstmt.executeUpdate();
				System.out.println("✅ Rows inserted: " + result);

			} catch (SQLException e) {
				e.printStackTrace();
			}		
		}

		// ======================================
		// 🔹 Retrieve a single user by ID
		// ======================================
		@Override
		public User getUser(int id) {
			User user = null;

			try (Connection connection = DBConnection.getConnection();
				 PreparedStatement pstmt = connection.prepareStatement(GET_USER)) 
			{
				pstmt.setInt(1, id); // set the userid value
				ResultSet result = pstmt.executeQuery(); // run query

				// If user is found, create User object
				if (result.next()) {
					user = new User(
							result.getInt("userid"),
							result.getString("username"),
							result.getString("password"),
							result.getString("email"),
							result.getString("address"),
							result.getString("role"),
							result.getTimestamp("createDate"),
							result.getTimestamp("lastLoginDate")
					);
				}

			} catch (SQLException e) {
				e.printStackTrace();
			}

			return user; // return User object or null
		}

		// ======================================
		// 🔹 Update an existing user
		// ======================================
		@Override
		public void updateUser(User user) {
			try (Connection connection = DBConnection.getConnection();
				 PreparedStatement pstmnt = connection.prepareStatement(UPDATE_USER)) 
			{
				// Set updated values
				pstmnt.setString(1, user.getUsername());
				pstmnt.setString(2, user.getPassword());
				pstmnt.setString(3, user.getEmail());
				pstmnt.setString(4, user.getAddress());
				pstmnt.setString(5, user.getRole());
				pstmnt.setInt(6, user.getUserid()); // user ID to update

				// Execute update
				int resUpdate = pstmnt.executeUpdate();
				System.out.println("✅ Rows updated: " + resUpdate);

			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		// ======================================
		// 🔹 Delete a user by ID
		// ======================================
		@Override
		public void deleteUser(int id) {
			try (Connection connection = DBConnection.getConnection();
				 PreparedStatement pstmt = connection.prepareStatement(DELETE_USER)) 
			{
				pstmt.setInt(1, id); // set userid
				int result = pstmt.executeUpdate();

				if (result > 0) {
					System.out.println("✅ User with ID " + id + " deleted successfully.");
				} else {
					System.out.println("⚠️ No user found with ID " + id);
				}

			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		// ======================================
		// 🔹 Retrieve all users from database
		// ======================================
		@Override
		public List<User> getAllUsers() {
			List<User> users = new ArrayList<>(); // store all users

			try (Connection connection = DBConnection.getConnection();
				 PreparedStatement pstmt = connection.prepareStatement(GET_ALL_USERS);
				 ResultSet result = pstmt.executeQuery()) 
			{
				// Loop through all rows in result
				while (result.next()) {
					User user = new User(
							result.getInt("userid"),
							result.getString("username"),
							result.getString("password"),
							result.getString("email"),
							result.getString("address"),
							result.getString("role"),
							result.getTimestamp("createDate"),
							result.getTimestamp("lastLoginDate")
					);
					users.add(user); // add each user to list
				}

			} catch (SQLException e) {
				e.printStackTrace();
			}

			return users; // return list of all users
		}
	}