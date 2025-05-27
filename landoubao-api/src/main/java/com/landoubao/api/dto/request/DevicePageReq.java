package com.landoubao.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;


@Data
public class DevicePageReq extends PageReq{
    @Schema(description =  "绑定的用户ID", example = "1")
    private Long userId;

    @Schema(description =  "设备唯一ID", example = "DEV12345")
    private String deviceId;

    @Schema(description =  "设备类型：1-蓝豆包", example = "1")
    private Integer deviceType;

    @Schema(description =  "设备在线状态：0-离线，1-在线", allowableValues = "0,1", example = "1")
    private Integer onlineStatus;

    @Schema(description =  "设备在线状态：0-未绑定，1-已绑定", allowableValues = "0,1", example = "1")
    private Integer bindStatus;
}
