package com.landoubao.api.dto.result;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class AuthTokenResp {
    @Schema(description = "token", example = "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbiIsImV4cCI6MTY3MjI2NzQ1NywiaWF0IjoxNjcyMjY3NDU3fQ.1_Q-XZzQYJqQV")
    private String token;
}
