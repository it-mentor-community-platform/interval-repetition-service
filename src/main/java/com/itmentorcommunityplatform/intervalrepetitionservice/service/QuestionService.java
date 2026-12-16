package com.itmentorcommunityplatform.intervalrepetitionservice.service;

import com.itmentorcommunityplatform.intervalrepetitionservice.dto.NextQuestionResponseDto;
import com.itmentorcommunityplatform.intervalrepetitionservice.dto.QuestionInsertInternalResponseDto;
import com.itmentorcommunityplatform.intervalrepetitionservice.dto.QuestionRequestDto;
import com.itmentorcommunityplatform.intervalrepetitionservice.entity.Category;
import com.itmentorcommunityplatform.intervalrepetitionservice.entity.Question;
import com.itmentorcommunityplatform.intervalrepetitionservice.entity.Specialization;
import com.itmentorcommunityplatform.intervalrepetitionservice.exception.ResourceNotFoundException;
import com.itmentorcommunityplatform.intervalrepetitionservice.mapper.NextQuestionMapper;
import com.itmentorcommunityplatform.intervalrepetitionservice.mapper.QuestionInternalResponseMapper;
import com.itmentorcommunityplatform.intervalrepetitionservice.projection.Estimation;
import com.itmentorcommunityplatform.intervalrepetitionservice.projection.NextQuestion;
import com.itmentorcommunityplatform.intervalrepetitionservice.repository.CategoryRepository;
import com.itmentorcommunityplatform.intervalrepetitionservice.repository.QuestionRepository;
import com.itmentorcommunityplatform.intervalrepetitionservice.repository.SpecializationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class QuestionService {

    private final CategoryService categoryService;
    private final ReviewAttemptService reviewAttemptService;

    private final SpecializationRepository specializationRepository;
    private final CategoryRepository categoryRepository;
    private final QuestionRepository questionRepository;

    private final QuestionInternalResponseMapper mapper;
    private final NextQuestionMapper nextQuestionMapper;

    @Transactional
    public QuestionInsertInternalResponseDto save(QuestionRequestDto question) {

        Specialization spec = specializationRepository
                .findByName(question.specialization())
                .orElseGet(() -> specializationRepository.save(
                        new Specialization(question.specialization()))
                );

        Category category = categoryRepository
                .findByNameAndSpecializationId(question.category(),
                        spec.getId())
                .orElseGet(() -> categoryRepository.save(
                        new Category(spec.getId(), question.category()))
                );

        Question finalQ = questionRepository
                .findByTitle(question.title())
                .map(q -> {
                    q.setAnswer(question.answer());
                    return q;
                })
                .orElseGet(() -> new Question(
                        category.getId(),
                        question.title(),
                        question.answer(),
                        true
                ));

        questionRepository.save(finalQ);

        return mapper.map(finalQ, category, spec);
    }


    public Optional<NextQuestionResponseDto> getNextQuestionFromSelectedCategories(Long userId) {

        return questionRepository
                .getNextQuestionForRepetitionBySelectedCategories(userId)
                .map(question ->{
                    Map<Estimation, Integer> intervalsPrediction = reviewAttemptService.getIntervalsPrediction(question);
                    return nextQuestionMapper.toResponse(question, intervalsPrediction);
                });

    }

    public Optional<NextQuestionResponseDto> getNextQuestionFromCertainCategory(Long userId, Long categoryId) {

        categoryService.checkIfCategoryExists(categoryId);

        return questionRepository
                        .getNextQuestionForRepetitionByCategoryId(userId, categoryId)
                        .map(question ->{
                                Map<Estimation, Integer> intervalsPrediction = reviewAttemptService.getIntervalsPrediction(question);
                            return nextQuestionMapper.toResponse(question, intervalsPrediction);
                        });
    }

    public void checkIfExists(Long questionId){
        questionRepository.findById(questionId).orElseThrow(() -> new ResourceNotFoundException("Question with id " + questionId + " not found!"));
    }


}
