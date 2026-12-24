package com.itmentorcommunityplatform.intervalrepetitionservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

public record QuestionRequestDto(

        @NotBlank(message = "Specialization must not be blank")
        String specialization,

        @NotBlank(message = "Category must not be blank")
        String category,

        @JsonProperty("category_interview_prep_website_url")
        String categoryInterviewPrepWebsiteUrl,

        @NotBlank(message = "Title must not be blank")
        String title,

        @NotBlank(message = "Answer must not be blank")
        String answer,

        @JsonProperty("question_interview_prep_website_url")
        String questionInterviewPrepWebsiteUrl
) {
}
