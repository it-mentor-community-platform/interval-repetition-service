package com.itmentorcommunityplatform.intervalrepetitionservice.projection;

public record NextQuestion(

        Long id,

        Long categoryId,

        String title,

        String answer,

        String interviewPrepWebsiteUrl,

        Double ef,

        Integer successfulRepetitions,

        Integer interval,

        Integer questionsLeft

) {
}