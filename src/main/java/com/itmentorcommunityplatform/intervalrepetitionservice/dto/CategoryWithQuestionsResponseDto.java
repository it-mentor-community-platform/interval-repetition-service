package com.itmentorcommunityplatform.intervalrepetitionservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record CategoryWithQuestionsResponseDto (

        Long id,

        String name,

        String specialization,

        @JsonProperty("interview_prep_website_url")
        String interviewPrepWebsiteUrl,

        @JsonProperty("new_questions")
        Integer newQuestions,

        @JsonProperty("questions_ready_to_repeat")
        Integer questionsReadyToRepeat,

        @JsonProperty("learned_questions")
        Integer learnedQuestions,

        @JsonProperty("all_questions")
        Integer allQuestions,

        List<QuestionResponseDto> questions

){
}
