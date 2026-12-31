package com.itmentorcommunityplatform.intervalrepetitionservice.docs;

import com.itmentorcommunityplatform.intervalrepetitionservice.dto.ErrorDto;
import com.itmentorcommunityplatform.intervalrepetitionservice.dto.SelectedCategoryResponseDto;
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
        summary = "Get selected categories",
        description = """
                Returns all categories selected by the current user for interval repetition.

                Each category contains information about:

                - the category ID and name;
                - the specialization it belongs to;
                - the number of new questions (never repeated before);
                - the number of questions ready for repetition (due for repetition right now);
                - the number of learned questions (repetition interval is longer than 21 days);
                - the total number of questions.

                The counters are not mutually exclusive: a learned question can also be ready for repetition
                when its next repetition is due.

                The user is identified by the `X-Telegram-User-Id` request header.

                ### Example response

                ```json
                [
                  {
                    "id": 10,
                    "name": "Java Core",
                    "specialization": "Java",
                    "new_questions": 15,
                    "questions_ready_to_repeat": 5,
                    "learned_questions": 10,
                    "all_questions": 30
                  },
                  {
                    "id": 11,
                    "name": "Collections",
                    "specialization": "Java",
                    "new_questions": 8,
                    "questions_ready_to_repeat": 10,
                    "learned_questions": 12,
                    "all_questions": 25
                  }
                ]
                ```
                """
)
@ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Selected categories retrieved successfully",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(
                                implementation = SelectedCategoryResponseDto.class
                        ),
                        examples = @ExampleObject(
                                name = "Selected categories response example",
                                value = """
                                        [
                                          {
                                            "id": 10,
                                            "name": "Java Core",
                                            "specialization": "Java",
                                            "new_questions": 15,
                                            "questions_ready_to_repeat": 5,
                                            "learned_questions": 10,
                                            "all_questions": 30
                                          },
                                          {
                                            "id": 11,
                                            "name": "Collections",
                                            "specialization": "Java",
                                            "new_questions": 8,
                                            "questions_ready_to_repeat": 10,
                                            "learned_questions": 12,
                                            "all_questions": 25
                                          }
                                        ]
                                        """
                        )
                )
        ),
        @ApiResponse(
                responseCode = "400",
                description = "Invalid or missing X-Telegram-User-Id header",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = ErrorDto.class),
                        examples = @ExampleObject(
                                name = "Missing user ID header",
                                value = """
                                        {
                                          "message": "User ID header is required"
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
public @interface GetSelectedCategoriesDocs {

}


