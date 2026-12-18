package com.itmentorcommunityplatform.intervalrepetitionservice.mapper;

import com.itmentorcommunityplatform.intervalrepetitionservice.dto.NextQuestionResponseDto;
import com.itmentorcommunityplatform.intervalrepetitionservice.projection.Estimation;
import com.itmentorcommunityplatform.intervalrepetitionservice.projection.NextQuestion;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Map;

@Mapper(componentModel = "spring")
public interface NextQuestionMapper {

    @Mapping(target = "questionId", source = "nextQuestion.id")
    NextQuestionResponseDto toResponse(NextQuestion nextQuestion, Map<Estimation, Integer> intervals);

}
