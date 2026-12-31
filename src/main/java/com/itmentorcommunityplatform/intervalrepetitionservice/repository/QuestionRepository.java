package com.itmentorcommunityplatform.intervalrepetitionservice.repository;

import com.itmentorcommunityplatform.intervalrepetitionservice.entity.Question;
import com.itmentorcommunityplatform.intervalrepetitionservice.projection.NextQuestion;
import com.itmentorcommunityplatform.intervalrepetitionservice.projection.QuestionWithStateAndInterval;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface QuestionRepository extends CrudRepository<Question, Long> {

    @Query("""
        SELECT q.*,
               CASE
                   WHEN uqs.id IS NULL THEN 'NEW'
                   WHEN uqs.interval < 21 THEN 'LEARNING'
                   ELSE 'LEARNED'
               END AS state,
               GREATEST(0, TO_TIMESTAMP(uqs.next_review_at)::date - CURRENT_DATE) AS next_review
        FROM questions q
        LEFT JOIN user_question_schedules uqs
            ON uqs.question_id = q.id AND uqs.user_id = :userId
        WHERE q.category_id = :categoryId
        """)
    List<QuestionWithStateAndInterval> findAllByCategoryIdWithStateAndInterval(Long categoryId, Long userId);

    @Query("""
                INSERT INTO questions (
                    category_id,
                    title,
                    answer,
                    enabled,
                    interview_prep_website_url
                )
                VALUES (
                    :#{#question.categoryId},
                    :#{#question.title},
                    :#{#question.answer},
                    :#{#question.enabled},
                    :#{#question.interviewPrepWebsiteUrl}
                )
                ON CONFLICT (title)
                DO UPDATE SET
                    category_id = EXCLUDED.category_id,
                    answer = EXCLUDED.answer,
                    enabled = EXCLUDED.enabled,
                    interview_prep_website_url = EXCLUDED.interview_prep_website_url
                RETURNING *
            """)
    Question upsertImportedQuestion(Question question);


    @Query("""
                SELECT  q.id,
                        q.category_id,
                        q.title,
                        q.answer,
                        q.interview_prep_website_url,
                        COALESCE(uqs.ease_factor, 2.5)        	AS ef,
                	    COALESCE(uqs.successful_repetitions, 0)   AS successful_repetitions,
                	    COALESCE(uqs.interval, 0)             	AS interval,
                        COUNT(*) OVER () - 1 AS questions_left
                FROM questions q
                JOIN user_category_selections ucs
                    ON ucs.category_id = q.category_id
                        AND ucs.user_id = :userId
                LEFT JOIN user_question_schedules uqs
                        ON uqs.question_id = q.id
                            AND uqs.user_id = :userId
                WHERE (uqs.question_id IS NULL
                        OR uqs.next_review_at <= EXTRACT(EPOCH FROM now()))
                        AND q.enabled
                ORDER BY uqs.next_review_at NULLS FIRST
                LIMIT 1;
            """)
    Optional<NextQuestion> getNextQuestionForRepetitionBySelectedCategories(Long userId);


    @Query("""
                SELECT  q.id,
                        q.category_id,
                        q.title,
                        q.answer,
                        q.interview_prep_website_url,
                        COALESCE(uqs.ease_factor, 2.5)        	AS ef,
                        COALESCE(uqs.successful_repetitions, 0) AS successful_repetitions,
                        COALESCE(uqs.interval, 0)             	AS interval,
                        COUNT(*) OVER () - 1 AS questions_left
                FROM questions q
                LEFT JOIN user_question_schedules uqs
                    ON uqs.question_id = q.id
                   AND uqs.user_id = :userId
                WHERE q.category_id = :categoryId
                  AND (
                      uqs.question_id IS NULL
                      OR uqs.next_review_at <= EXTRACT(EPOCH FROM now())
                  )AND q.enabled
                ORDER BY uqs.next_review_at NULLS FIRST
                LIMIT 1;
            """)
    Optional<NextQuestion> getNextQuestionForRepetitionByCategoryId(Long userId, Long categoryId);



}
