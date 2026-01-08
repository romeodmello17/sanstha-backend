package com.sanstha.sanstha_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sanstha.sanstha_backend.entity.Content;

public interface ContentRepository extends JpaRepository<Content, Long> {

	List<Content> findByType(String type);
}
