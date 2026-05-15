package com.example.demo.model.dto;

import com.example.demo.enums.JobCategory;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {
    @Nullable
    private Long id;
    @Nonnull
    private String firstName;
    @Nonnull
    private String lastName;
    @Nonnull
    private String email;
    @Nonnull
    private String phoneNumber;
    @Nonnull
    private JobCategory jobCategory;
    @Nonnull
    private String jobTitle;
    @Nonnull
    private String avatar;
}
