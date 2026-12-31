package com.itmentorcommunityplatform.intervalrepetitionservice.projection;

public record CategoryWithStatistics(
        Long id,

        String name,

        String specializationName,

        String interviewPrepWebsiteUrl,

        Boolean selected,

        Integer newQuestions,

        Integer questionsReadyToRepeat,

        Integer learnedQuestions,

        Integer allQuestions

) {
}
