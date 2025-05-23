package com.landoubao.api.dto.result;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * 设备信息传输对象
 */
@Data
@Accessors(chain = true)
@Schema(description = "设备信息传输对象")
public class DeviceInfoDTO {

    @Schema(description =  "主键ID", example = "1")
    private Long id;

    @Schema(description =  "绑定的用户ID", example = "1")
    private Long userId;

    @Schema(description =  "设备唯一ID", example = "DEV12345")
    private String deviceId;

    @Schema(description =  "设备类型：1-蓝豆包", example = "1")
    private Integer deviceType;

    @Schema(description =  "设备名称", example = "智能设备001")
    private String deviceName;

    @Schema(description = "缩略图URL", example = "https://cdn.example.com/thumbnail.jpg")
    private String avatarUrl;

    @Schema(description = "设备大图URL", example = "https://cdn.example.com/detail.jpg")
    private String detailImage;

    @Schema(description =  "设备token", example = "tokensecret123")
    private String accessToken;

    @Schema(description =  "设备mac地址", example = "00:1A:2B:3C:4D:5E")
    private String macAddress;

    @Schema(description =  "设备固件版本", example = "V2.3.1")
    private String firmwareVersion;

    @Schema(description =  "激活时间", example = "2023-01-01 12:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date activeTime;

    @Schema(description =  "激活日期", example = "2023-01-01")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date activeDate;

    @Schema(description =  "设备在线状态：0-离线，1-在线", allowableValues = "0,1", example = "1")
    private Integer onlineStatus;

    @Schema(description =  "设备在线状态：0-未绑定，1-已绑定", allowableValues = "0,1", example = "1")
    private Integer bindStatus;

    @Schema(description =  "设备电量百分比", allowableValues = "0-100", example = "80")
    private Integer voltagePercentage;
}
