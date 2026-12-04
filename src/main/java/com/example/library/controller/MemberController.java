package com.example.library.controller;

import com.example.library.dto.LoanResponse;
import com.example.library.dto.MemberRequest;
import com.example.library.dto.MemberResponse;
import com.example.library.entity.Member;
import com.example.library.service.LoanService;
import com.example.library.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;
    private final LoanService loanService;

    public MemberController(MemberService memberService, LoanService loanService) {
        this.memberService = memberService;
        this.loanService = loanService;
    }

    @GetMapping
    public List<MemberResponse> getAllMembers() {
        return memberService.getAllMembers().stream().map(MemberResponse::from).toList();
    }

    @PostMapping
    public MemberResponse saveMember(@Valid @RequestBody MemberRequest memberRequest) {
        Member member = memberRequest.toEntity();
        Member savedMember = memberService.saveMember(member);
        return MemberResponse.from(savedMember);
    }

    @GetMapping("/{id}")
    public MemberResponse getMemberById(@PathVariable Long id) {
        return MemberResponse.from(memberService.getMemberById(id));
    }

    @PutMapping("/{id}")
    public MemberResponse updateMember(@PathVariable Long id, @Valid @RequestBody MemberRequest memberRequest) {
        Member member = memberRequest.toEntity();
        Member updatedMember = memberService.updateMember(id,member);
        return MemberResponse.from(updatedMember);
    }

    @DeleteMapping("/{id}")
    public String deleteMember(@PathVariable Long id) {
        memberService.deleteMember(id);
        return "Member deleted successfully!";
    }

    @GetMapping("/{id}/loans")
    public List<LoanResponse> getMemberLoans(@PathVariable Long id) {
        return loanService.getLoanByMemberId(id).stream().map(LoanResponse::from).toList();
    }

}
