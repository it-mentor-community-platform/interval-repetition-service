package com.itmentorcommunityplatform.intervalrepetitionservice.repository;

import com.itmentorcommunityplatform.intervalrepetitionservice.entity.UserQuestionSchedule;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface UserQuestionScheduleRepository extends CrudRepository<UserQuestionSchedule, Long> {

    Optional<UserQuestionSchedule> findUserQuestionScheduleByUserIdAndQuestionId(Long userId, Long questionId);

    @Query("""
             INSERT INTO user_question_schedules (
                 user_id,
                 question_id,
                 successful_repetitions,
                 ease_factor,
                 "interval",
                 next_review_at,
                 last_review_at
             )
             VALUES (
                 :#{#userQuestionSchedule.userId},
                 :#{#userQuestionSchedule.questionId},
                 :#{#userQuestionSchedule.successfulRepetitions},
                 :#{#userQuestionSchedule.easeFactor},
                 :#{#userQuestionSchedule.interval},
                 :#{#userQuestionSchedule.nextReviewAt},
                 :#{#userQuestionSchedule.lastReviewAt}
             )
             ON CONFLICT (user_id, question_id)
             DO UPDATE SET
                 successful_repetitions = EXCLUDED.successful_repetitions,
                 ease_factor = EXCLUDED.ease_factor,
                 "interval" = EXCLUDED."interval",
                 next_review_at = EXCLUDED.next_review_at,
                 last_review_at = EXCLUDED.last_review_at
              RETURNING  id,
                         user_id,
                         question_id,
                         successful_repetitions,
                         ease_factor,
                         "interval",
                         next_review_at,
                         last_review_at;
         """)
    UserQuestionSchedule upsertUserQuestionSchedule(UserQuestionSchedule userQuestionSchedule);

    @Modifying
    @Transactional
    @Query(value = """
        DELETE FROM user_question_schedules
        WHERE user_id = :userId
          AND question_id IN (
              SELECT id
              FROM questions
              WHERE category_id = :categoryId
          )
        """)
    void deleteUserQuestionScheduleByUserIdAndCategoryId(
            @Param("userId") Long userId,
            @Param("categoryId") Long categoryId
    );

}
