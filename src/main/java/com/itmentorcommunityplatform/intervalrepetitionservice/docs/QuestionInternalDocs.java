package com.itmentorcommunityplatform.intervalrepetitionservice.docs;


import com.itmentorcommunityplatform.intervalrepetitionservice.dto.QuestionInsertInternalResponseDto;
import com.itmentorcommunityplatform.intervalrepetitionservice.dto.QuestionRequestDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Operation(
        summary = "Insert or update question (internal)",
        description = """
                Внутренний эндпоинт для импорта вопросов из Google Spreadsheet.

                Вопрос идентифицируется по `title`. Если вопроса с таким `title` нет в БД,
                он добавляется (INSERT), иначе данные обновляются (UPDATE).

                Специализация и категория создаются автоматически вместе с вопросом,
                если ещё не существуют.
                """,
        requestBody = @RequestBody(
                required = true,
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = QuestionRequestDto.class),
                        examples = @ExampleObject(
                                name = "Question insert or update example",
                                value = """
                                        {
                                          "specialization": "Java",
                                          "category": "Java Core",
                                          "category_interview_prep_website_url": "https://zhukovsd.github.io/java-backend-interview-prep/tech-questions/fundamentals/java-core/",
                                          "title": "Какие типы ссылок существуют в Java?",
                                          "answer": "Сильная ссылка...",
                                          "question_interview_prep_website_url": "https://zhukovsd.github.io/java-backend-interview-prep/tech-questions/fundamentals/java-core/#3-какие-типы-ссылок-существуют-в-java"
                                        }
                                        """
                        )
                )
        )
)
@ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "Question processed successfully",
                content = @Content(
                        mediaType = "application/json",
                        schema = @Schema(implementation = QuestionInsertInternalResponseDto.class),
                        examples = @ExampleObject(
                                name = "Success response",
                                value = """
                                        {
                                          "question": {
                                            "id": 1,
                                            "categoryId": 1,
                                            "title": "Какие типы ссылок существуют в Java?",
                                            "answer": "Сильная ссылка...",
                                            "interview_prep_website_url": "https://zhukovsd.github.io/java-backend-interview-prep/tech-questions/fundamentals/java-core/#3-какие-типы-ссылок-существуют-в-java",
                                            "enabled": true
                                          },
                                          "category": {
                                            "id": 1,
                                            "specializationId": 1,
                                            "name": "Java Core",
                                            "interview_prep_website_url": "https://zhukovsd.github.io/java-backend-interview-prep/tech-questions/fundamentals/java-core/"
                                          },
                                          "specialization": {
                                            "id": 1,
                                            "name": "Java"
                                          }
                                        }
                                        """
                        )
                )
        ),
        @ApiResponse(
                responseCode = "400",
                description = "Validation error",
                content = @Content(
                        mediaType = "application/json",
                        examples = @ExampleObject(
                                value = "{\"message\":\"Title must not be blank\"}"
                        )
                )
        ),
        @ApiResponse(
                responseCode = "500",
                description = "An unexpected error occurred"
        )
})
public @interface QuestionInternalDocs {
}
