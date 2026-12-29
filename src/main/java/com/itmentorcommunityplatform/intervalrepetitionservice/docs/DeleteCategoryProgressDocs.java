package com.itmentorcommunityplatform.intervalrepetitionservice.docs;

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
        summary = "Delete category progress",
        description = """
                Deletes the current user's progress for all questions
                in the specified category.

                After successful deletion:
                - All questions in the category are considered new.
                - The repetition history for all questions is deleted.
                - The next repetition dates are reset.
                - The number of learned questions and questions available
                  for repetition is reset to zero.

                The category itself, its questions, and the user's progress
                in other categories remain unchanged.

                The user is identified by the `X-Telegram-User-Id` request header.
                The category is identified by the `categoryId` path variable.
                """
)
@ApiResponses({
        @ApiResponse(
                responseCode = "204",
                description = "Category progress deleted successfully",
                content = @Content
        ),
        @ApiResponse(
                responseCode = "400",
                description = "Invalid or missing X-Telegram-User-Id header or invalid category ID",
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
                                                  "message": "Invalid category ID"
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
public @interface DeleteCategoryProgressDocs {

}
