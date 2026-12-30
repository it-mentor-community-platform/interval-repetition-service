package com.itmentorcommunityplatform.intervalrepetitionservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.itmentorcommunityplatform.intervalrepetitionservice.projection.QuestionState;

public record QuestionResponseDto(

        Long id,

        String title,

        String answer,

        QuestionState state,

        @JsonProperty("next_review")
        Integer nextReview

) {
}
