package com.example.library.repository;

import com.example.library.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;


public interface LoanRepository extends JpaRepository<Loan,Long> {
    List<Loan> findByMemberId(Long memberId);

    @Query("SELECT l FROM Loan l JOIN l.member m WHERE m.name = :name")
    List<Loan> findLoansByMemberName(@Param("name") String name);

    @Query("SELECT l FROM Loan l JOIN l.member m WHERE m.name = :name AND l.returnDate IS NULL")
    List<Loan> findActiveLoansByMemberName(@Param("name") String name);

    @Query("SELECT l FROM Loan l JOIN FETCH l.member JOIN FETCH l.book")
    List<Loan> findAllWithMember();

}
