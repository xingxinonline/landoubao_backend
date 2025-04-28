package com.landoubao.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;

@Data
public class DeviceSaveReq {
    /**
     * 设备唯一ID
     */
    @Schema(description =  "设备唯一ID", example = "DEV12345")
    @NotEmpty(message = "设备ID不能为空")
    private String deviceId;

    @NotNull(message = "设备类型不能为空")
    @Schema(description =  "设备类型", example = "1-蓝豆包")
    private Integer deviceType;

    @Schema(description =  "设备token", example = "tokensecret123")
    private String accessToken;

    @Schema(description =  "设备mac地址", example = "00:1A:2B:3C:4D:5E")
    private String macAddress;

    @Schema(description =  "设备固件版本", example = "V2.3.1")
    private String firmwareVersion;

    @Schema(description =  "激活时间", example = "2023-01-01 12:00:00")
    private Date activeTime;

    @Schema(description =  "设备在线状态：0-离线，1-在线", allowableValues = "0,1", example = "1")
    private Integer onlineStatus;
}
