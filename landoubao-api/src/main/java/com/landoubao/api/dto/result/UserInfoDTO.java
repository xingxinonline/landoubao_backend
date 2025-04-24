package com.landoubao.api.dto.result;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "用户信息")
public class UserInfoDTO {
    @Schema(description = "用户id", example = "1")
    private Long id;

    @Schema(description = "昵称", example = "Landoubao")
    private String nickname;

    @Schema(description = "头像", example = "https://landoubao.com/avatar.jpg")
    private String avatarUrl;

    @Schema(description = "手机号", example = "13800000000")
    private String phone;
}
