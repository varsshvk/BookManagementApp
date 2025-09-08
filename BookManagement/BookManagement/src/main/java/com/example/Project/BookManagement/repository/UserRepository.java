package com.example.Project.BookManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Project.BookManagement.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	User findByUsername(String username);

	

}
