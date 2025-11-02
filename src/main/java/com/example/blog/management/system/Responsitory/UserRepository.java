package com.example.blog.management.system.Responsitory;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.blog.management.system.user.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	@SuppressWarnings("unchecked")
	User save(User user);
	  Optional<User> findByEmail(String email);    // You can add custom queries later, e.g.:
    // Optional<User> findByUsername(String username);
}