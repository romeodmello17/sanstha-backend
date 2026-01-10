package com.sanstha.sanstha_backend.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sanstha.sanstha_backend.dto.ContentRequest;
import com.sanstha.sanstha_backend.dto.ContentResponse;
import com.sanstha.sanstha_backend.entity.Content;
import com.sanstha.sanstha_backend.entity.User;
import com.sanstha.sanstha_backend.repository.ContentRepository;
import com.sanstha.sanstha_backend.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ContentService {

    private final ContentRepository contentRepository;
    private final UserRepository userRepository;

    public ContentResponse addContent(ContentRequest request, String adminMobile) {

        User admin = userRepository.findByMobile(adminMobile)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        Content content = Content.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .type(request.getType())
                .mediaUrl(request.getMediaUrl())
                .uploadedBy(admin)
                .createdAt(LocalDateTime.now())
                .build();

        Content saved = contentRepository.save(content);

        return ContentResponse.builder()
                .id(saved.getId())
                .title(saved.getTitle())
                .description(saved.getDescription())
                .type(saved.getType())
                .mediaUrl(saved.getMediaUrl())
                .build();
    }

    public List<ContentResponse> getContentByType(String type) {

        return contentRepository.findByType(type).stream()
                .map(c -> ContentResponse.builder()
                        .id(c.getId())
                        .title(c.getTitle())
                        .description(c.getDescription())
                        .type(c.getType())
                        .mediaUrl(c.getMediaUrl())
                        .build())
                .toList();
    }
}
