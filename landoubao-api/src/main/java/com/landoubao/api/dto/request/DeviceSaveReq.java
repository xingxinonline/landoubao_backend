package com.landoubao.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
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

    /**
     * 设备名称
     */
    @Schema(description =  "设备名称", example = "智能设备001")
    private String deviceName;

    /**
     * 设备token
     */
    @Schema(description =  "设备token", example = "tokensecret123")
    private String accessToken;

    /**
     * 设备mac地址
     */
    @Schema(description =  "设备mac地址", example = "00:1A:2B:3C:4D:5E")
    private String macAddress;

    /**
     * 设备固件版本
     */
    @Schema(description =  "设备固件版本", example = "V2.3.1")
    private String firmwareVersion;

    /**
     * 激活时间
     */
    @Schema(description =  "激活时间", example = "2023-01-01 12:00:00")
    private Date activeTime;

    /**
     * 设备在线状态：0-离线，1-在线
     */
    @Schema(description =  "设备在线状态：0-离线，1-在线", allowableValues = "0,1", example = "1")
    private Integer onlineStatus;
}
