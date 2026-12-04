package com.example.library.controller;

import com.example.library.dto.BorrowRequest;
import com.example.library.dto.LoanResponse;
import com.example.library.entity.Loan;
import com.example.library.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loans")
public class LoanController {

    private final LoanService loanService;
    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping
    public LoanResponse bookBorrow(@Valid @RequestBody BorrowRequest borrowRequest) {
        Loan loan = loanService.borrowBook(borrowRequest.getBookId(),borrowRequest.getMemberId());
        return LoanResponse.from(loan);
    }

    @PutMapping("/{id}/return")
    public LoanResponse returnBook(@PathVariable Long id) {
        Loan loan = loanService.returnBook(id);
        return LoanResponse.from(loan);
    }

    @DeleteMapping("/{id}")
    public String deleteLoan(@PathVariable Long id) {
        loanService.deleteLoan(id);
        return "Loan deleted successfully!";
    }

    @GetMapping("/search/member")
    public List<LoanResponse> findLoansByMemberName(@RequestParam String name) {
        return loanService.findLoansByMemberName(name).stream().map(LoanResponse::from).toList();
    }

    @GetMapping("/active/member")
    public List<LoanResponse> findActiveLoansByMemberName(@RequestParam String name) {
        return loanService.findActiveLoansByMemberName(name).stream().map(LoanResponse::from).toList();
    }

    @GetMapping("/with-members")
    public List<LoanResponse> findAllWithMember() {
        return loanService.findAllWithMember().stream().map(LoanResponse::from).toList();
    }

}
