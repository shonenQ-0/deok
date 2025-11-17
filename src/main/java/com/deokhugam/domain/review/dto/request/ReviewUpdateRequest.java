package com.deokhugam.domain.review.dto.request;

public record ReviewUpdateRequest(
        String content,
        Integer rating
) {}
