package com.sanstha.sanstha_backend.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sanstha.sanstha_backend.dto.ContentRequest;
import com.sanstha.sanstha_backend.dto.ContentResponse;
import com.sanstha.sanstha_backend.service.ContentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/content")
@RequiredArgsConstructor
public class ContentController {

	private final ContentService contentService;

	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ContentResponse addContent(
	        @RequestBody ContentRequest request,
	        Authentication authentication
	) {
	    String mobile = authentication.getName();
	    return contentService.addContent(request, mobile);
	}

	@GetMapping("/{type}")
	public List<ContentResponse> getByType(@PathVariable String type) {
		return contentService.getContentByType(type);
	}
}