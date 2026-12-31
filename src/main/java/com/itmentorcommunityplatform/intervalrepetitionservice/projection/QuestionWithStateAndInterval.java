package com.itmentorcommunityplatform.intervalrepetitionservice.projection;


public record QuestionWithStateAndInterval(


        Long id,

        Long categoryId,

        String title,

        QuestionState state,

        Integer nextReview,

        String answer

) {
}
