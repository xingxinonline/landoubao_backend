package com.landoubao.api.dto.result;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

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

    @Schema(description = "生日", example = "2013-01-01")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date birthday;

    @Schema(description = "性别 0女 1男", example = "1")
    private Integer gender;
}
