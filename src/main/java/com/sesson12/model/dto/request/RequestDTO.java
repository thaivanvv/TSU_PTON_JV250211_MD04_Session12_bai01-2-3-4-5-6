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
public class RequestDTO {
    @NotBlank(message = "Khong duoc de trong")
    private String username;
    @NotBlank(message = "khong duoc de trong")
    private String password;
}
