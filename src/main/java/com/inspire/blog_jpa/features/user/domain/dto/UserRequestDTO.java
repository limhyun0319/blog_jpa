package com.inspire.blog_jpa.features.user.domain.dto;

import org.antlr.v4.runtime.misc.NotNull;

import com.inspire.blog_jpa.features.user.domain.entity.UserEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Builder
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDTO {
    
    @Email(message="이메일 형식이 아닙니다.")
    @jakarta.validation.constraints.NotNull
    private String email; 

    @NotBlank(message="비밀번호는 필수입력 항목입니다.")
    @Size(min=8, max=20)
    private String password;

    @NotBlank(message="비밀번호는 필수입력 항목입니다.")
    private String name;

    private String role;

    // JPA xxxEntity 기반으로 동작하므로 DTO -> Entity
    public static UserEntity toEntity(UserRequestDTO request){
        return UserEntity.builder()
                    .email(request.getEmail())
                    .password(request.getPassword())
                    .name(request.getName())
                    .role(request.getRole())
                    .build();
    }
}
