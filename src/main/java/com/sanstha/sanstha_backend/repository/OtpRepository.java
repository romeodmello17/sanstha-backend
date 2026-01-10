package com.sanstha.sanstha_backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

import com.sanstha.sanstha_backend.entity.OtpCode;

public interface OtpRepository extends JpaRepository<OtpCode, Long>{

	Optional<OtpCode> findByMobile(String mobile);
	
	 @Modifying
	    @Transactional
	void deleteByMobile(String mobile);
}
