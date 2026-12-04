package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.entity.Loan;
import com.example.library.entity.Member;
import com.example.library.exception.BookNotAvailableException;
import com.example.library.exception.ResourceNotFoundException;
import com.example.library.repository.BookRepository;
import com.example.library.repository.LoanRepository;
import com.example.library.repository.MemberRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LoanService {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final LoanRepository loanRepository;

    public LoanService(BookRepository bookRepository, MemberRepository memberRepository, LoanRepository loanRepository) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.loanRepository = loanRepository;
    }

    @Transactional
    public Loan borrowBook(Long bookId, Long memberId) {
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new ResourceNotFoundException("Book not found with Id : " + bookId));
        if (!book.isAvailable()) {
            throw new BookNotAvailableException("Book not available!");
        }

        Member member = memberRepository.findById(memberId).orElseThrow(() -> new ResourceNotFoundException("Member not found with Id : " + memberId));
        Loan loan = new Loan();
        loan.setBook(book);
        loan.setMember(member);
        loan.setBorrowDate(LocalDate.now());
        book.setAvailable(false);
        bookRepository.save(book);
        return loanRepository.save(loan);
    }

    @Transactional
    public Loan returnBook(Long loanId) {
        Loan loan = loanRepository.findById(loanId).orElseThrow(() -> new ResourceNotFoundException("Loan not found with Id : " + loanId));
        if (loan.getReturnDate() != null) {
            throw new RuntimeException("Book has already been returned!");
        }

        loan.setReturnDate(LocalDate.now());
        Book book = loan.getBook();
        book.setAvailable(true);
        bookRepository.save(book);
        return loanRepository.save(loan);
    }

    public List<Loan> getLoanByMemberId(Long memberId) {
        memberRepository.findById(memberId).orElseThrow(() -> new ResourceNotFoundException("Member not found with Id : " + memberId));
        return loanRepository.findByMemberId(memberId);
    }

    public void deleteLoan(Long loanId) {
        Loan loan = loanRepository.findById(loanId).orElseThrow(() -> new ResourceNotFoundException("Loan not found with Id: " + loanId));
        loanRepository.delete(loan);
    }

    public List<Loan> findLoansByMemberName(String name) {
        return loanRepository.findLoansByMemberName(name);
    }

    public List<Loan> findActiveLoansByMemberName(String name) {
        return loanRepository.findActiveLoansByMemberName(name);
    }

    public List<Loan> findAllWithMember() {
        return loanRepository.findAllWithMember();
    }

}
