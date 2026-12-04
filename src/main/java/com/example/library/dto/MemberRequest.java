package com.example.library.dto;

import com.example.library.entity.Member;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MemberRequest {

    @NotBlank(message = "Member name cannot be empty!")
    private String name;

    @NotBlank(message = "Email cannot be empty!")
    @Email(message = "Provide valid email address!")
    private String email;

    public Member toEntity() {
        Member member = new Member();
        member.setName(this.name);
        member.setEmail(this.email);
        return member;
    }

}
