package com.sesson12.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class LoggingDto {
    @NotBlank(message = "khong de trong")
    private String username;
    @NotBlank(message = "khong de trong")
    private String password;
    @NotBlank(message = "khong de trong")
    private String phoneNumber;
    @NotBlank(message = "khong de trong")
    private String fullName;
}
