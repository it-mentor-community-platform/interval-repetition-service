package com.itmentorcommunityplatform.intervalrepetitionservice.docs;

import com.itmentorcommunityplatform.intervalrepetitionservice.dto.CategoryWithQuestionsResponseDto;
import com.itmentorcommunityplatform.intervalrepetitionservice.dto.ErrorDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Operation(
        summary = "Get category with questions",
        description = """
                Returns a category with its questions and the current user's learning progress.

                The response contains information about:

                - the category ID and name;
                - the specialization it belongs to;
                - the URL of the interview preparation website for the specialization
                  (`null` if it is not set);
                - the number of new questions (never reviewed before);
                - the number of questions ready for repetition;
                - the number of learned questions (repetition interval is at least 21 days);
                - the total number of questions;
                - the list of questions belonging to the category.

                Each question contains the following fields:

                - `id` — unique question identifier;
                - `title` — question title;
                - `answer` — answer to the question;
                - `state` — current learning state of the question;
                - `next_review` — number of calendar days remaining until the next review.

                The question state is determined according to the user's repetition schedule:

                - `NEW` — the question has never been reviewed by the user;
                - `LEARNING` — the repetition interval is less than 21 days;
                - `LEARNED` — the repetition interval is at least 21 days.

                The `next_review` field is calculated based on the next scheduled review date:

                - `0` — the question is new, overdue, or scheduled for review today;
                - a positive number — the number of calendar days remaining
                  until the next scheduled review.

                The counters are not mutually exclusive. A learned question can also be ready
                for repetition when its next review is due.

                The user is identified by the `X-Telegram-User-Id` request header.
                The category is identified by the `categoryId` path parameter.

                ### Example response

                ```json
                {
                  "id": 4,
                  "name": "Python Core",
                  "specialization": "Python Backend",
                  "interview_prep_website_url": "https://example.com/python-interview",
                  "new_questions": 1,
                  "questions_ready_to_repeat": 1,
                  "learned_questions": 1,
                  "all_questions": 3,
                  "questions": [
                    {
                      "id": 101,
                      "title": "What is the difference between == and is?",
                      "answer": "The == operator compares values, while is checks object identity.",
                      "state": "NEW",
                      "next_review": 0
                    },
                    {
                      "id": 102,
                      "title": "What is a decorator in Python?",
                      "answer": "A decorator is a callable that modifies or extends the behavior of another callable.",
                      "state": "LEARNING",
                      "next_review": 5
                    },
                    {
                      "id": 103,
                      "title": "What is a generator in Python?",
                      "answer": "A generator is an iterator that produces values lazily using the yield keyword.",
                      "state": "LEARNED",
                      "next_review": 67
                    }
                  ]
                }
                ```
                """
)
@ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Category with questions and learning progress retrieved successfully",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(
                                implementation = CategoryWithQuestionsResponseDto.class
                        ),
                        examples = @ExampleObject(
                                name = "Category with questions and learning progress",
                                value = """
                                        {
                                          "id": 4,
                                          "name": "Python Core",
                                          "specialization": "Python Backend",
                                          "interview_prep_website_url": "https://example.com/python-interview",
                                          "new_questions": 1,
                                          "questions_ready_to_repeat": 1,
                                          "learned_questions": 1,
                                          "all_questions": 3,
                                          "questions": [
                                            {
                                              "id": 101,
                                              "title": "What is the difference between == and is?",
                                              "answer": "The == operator compares values, while is checks object identity.",
                                              "state": "NEW",
                                              "next_review": 0
                                            },
                                            {
                                              "id": 102,
                                              "title": "What is a decorator in Python?",
                                              "answer": "A decorator is a callable that modifies or extends the behavior of another callable.",
                                              "state": "LEARNING",
                                              "next_review": 5
                                            },
                                            {
                                              "id": 103,
                                              "title": "What is a generator in Python?",
                                              "answer": "A generator is an iterator that produces values lazily using the yield keyword.",
                                              "state": "LEARNED",
                                              "next_review": 30
                                            }
                                          ]
                                        }
                                        """
                        )
                )
        ),
        @ApiResponse(
                responseCode = "400",
                description = "Invalid or missing request parameters",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ErrorDto.class),
                        examples = {
                                @ExampleObject(
                                        name = "Missing user ID header",
                                        value = """
                                                {
                                                  "message": "User ID header is required"
                                                }
                                                """
                                ),
                                @ExampleObject(
                                        name = "Invalid category ID",
                                        value = """
                                                {
                                                  "message": "Category ID must be positive"
                                                }
                                                """
                                )
                        }
                )
        ),
        @ApiResponse(
                responseCode = "404",
                description = "Category not found",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ErrorDto.class),
                        examples = @ExampleObject(
                                name = "Category not found",
                                value = """
                                        {
                                          "message": "Category not found"
                                        }
                                        """
                        )
                )
        ),
        @ApiResponse(
                responseCode = "500",
                description = "An unexpected error occurred",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ErrorDto.class)
                )
        )
})
public @interface GetCategoryWithQuestionsDocs {

}
