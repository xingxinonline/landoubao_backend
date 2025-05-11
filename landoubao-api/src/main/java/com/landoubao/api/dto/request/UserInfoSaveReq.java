package com.landoubao.api.dto.request;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@Schema(description = "用户信息")
public class UserInfoSaveReq {

    @Schema(description = "昵称", example = "Landoubao")
    private String nickname;

    @Schema(description = "生日", example = "2013-01-01 00:00:00")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date birthday;

    @Schema(description = "性别 0女 1男", example = "1")
    private Integer gender;
}
