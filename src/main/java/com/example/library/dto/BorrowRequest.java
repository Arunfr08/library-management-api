package com.example.library.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BorrowRequest {
    @NotNull(message = "Book ID cannot be empty!")
    private Long bookId;

    @NotNull(message = "Member ID cannot be empty!")
    private Long memberId;
}
