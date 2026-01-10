package com.sanstha.sanstha_backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sanstha.sanstha_backend.entity.User;

public interface UserRepository extends JpaRepository<User , Long>{
	
	Optional<User> findByMobile(String mobile);
	boolean existsByMobile(String mobile);


}
