package com.example.library.dto;

import com.example.library.entity.Loan;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;


@Getter
@Setter
public class LoanResponse {

    private Long id;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    private Long bookId;
    private Long memberId;

    public static LoanResponse from(Loan loan) {
        LoanResponse response = new LoanResponse();

        response.setId(loan.getId());
        response.setBorrowDate(loan.getBorrowDate());
        response.setReturnDate(loan.getReturnDate());
        response.setBookId(loan.getBook().getId());
        response.setMemberId(loan.getMember().getId());

        return response;
    }

}
