package com.jdbc;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.jdbc.dao.UserDAO;
import com.jdbc.dao.UserDAOImp;
import com.jdbc.entity.User;

@SpringBootApplication
public class AdvJavaApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdvJavaApplication.class, args);


		Scanner sc =new Scanner(System.in);

		System.out.print("Enter User ID: ");
		int id = sc.nextInt();
		sc.nextLine(); // consume newline

		System.out.print("Enter Username: ");
		String name = sc.nextLine();

		System.out.print("Enter Password: ");
		String password = sc.nextLine();

		System.out.print("Enter Email: ");
		String email = sc.nextLine();

		System.out.print("Enter Address: ");
		String address = sc.nextLine();

		System.out.print("Enter Role (e.g., admin/user): ");
		String role = sc.nextLine();

		// Normally dates are auto-generated, but left here for structure
		System.out.println("Create Date and Last Login Date will be set automatically.");

		User user = new User(id, name, password, email, address, role, null, null);

		UserDAO impl = new UserDAOImp();

		// Add user
		impl.addUser(user);
		System.out.println("✅ User added successfully!\n");

		// Get user
		User user1 = impl.getUser(id);
		System.out.println("Fetched User: " + user1 + "\n");

		// Update user password
		user1.setPassword("7542055096");
		impl.updateUser(user1);
		System.out.println("✅ User password updated successfully!\n");

		// Get updated user
		User user2 = impl.getUser(id);
		System.out.println("Updated User: " + user2 + "\n");

		// Delete user
		System.out.print("Enter User ID to delete: ");
		int deleteId = sc.nextInt();
		impl.deleteUser(deleteId);

		// Get all users
		List<User> allUsers = impl.getAllUsers();
		System.out.println("\n===== All Users in Database =====");
		for (User u : allUsers) {
			System.out.println(u);
		}
		sc.close();
	}

}
