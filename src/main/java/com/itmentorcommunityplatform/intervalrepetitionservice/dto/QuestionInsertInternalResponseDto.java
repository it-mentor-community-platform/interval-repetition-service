package com.itmentorcommunityplatform.intervalrepetitionservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record QuestionInsertInternalResponseDto(
        Question question,
        Category category,
        Specialization specialization
) {

    public record Question(
            Long id,
            Long categoryId,
            String title,
            String answer,
            @JsonProperty("interview_prep_website_url")
            String interviewPrepWebsiteUrl,
            boolean enabled
    ) {
    }

    public record Category(
            Long id,
            Long specializationId,
            String name,
            @JsonProperty("interview_prep_website_url")
            String interviewPrepWebsiteUrl
    ) {
    }

    public record Specialization(
            Long id,
            String name
    ) {
    }
}
