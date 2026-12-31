package com.itmentorcommunityplatform.intervalrepetitionservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.itmentorcommunityplatform.intervalrepetitionservice.projection.Estimation;

import java.util.Map;

public record NextQuestionResponseDto(


        Long questionId,

        Long categoryId,

        String title,

        String answer,

        @JsonProperty("interview_prep_website_url")
        String interviewPrepWebsiteUrl,

        Map<Estimation, Integer> intervals,

        @JsonProperty("questions_left")
        Integer questionsLeft

) {
}
