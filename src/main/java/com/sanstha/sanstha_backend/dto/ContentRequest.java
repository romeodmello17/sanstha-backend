package com.sanstha.sanstha_backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ContentRequest {
	private String title;
	private String description;
	private String type;
	private String mediaUrl;

}
