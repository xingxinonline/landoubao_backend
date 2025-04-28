package com.landoubao.api.dto.result;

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
    /**
     * 主键ID
     */
    @Schema(description =  "主键ID", example = "1")
    private Long id;
    
    /**
     * 设备唯一ID
     */
    @Schema(description =  "设备唯一ID", example = "DEV12345")
    private String deviceId;
    
    /**
     * 设备名称
     */
    @Schema(description =  "设备名称", example = "智能设备001")
    private String deviceName;

    @Schema(description = "缩略图URL", example = "https://cdn.example.com/thumbnail.jpg")
    private String avatarUrl;

    @Schema(description = "设备大图URL", example = "https://cdn.example.com/detail.jpg")
    private String detailImage;
    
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

    /**
     * 设备在线状态：0-未绑定，1-已绑定
     */
    @Schema(description =  "设备在线状态：0-未绑定，1-已绑定", allowableValues = "0,1", example = "1")
    private Integer bindStatus;
    
    /**
     * 创建时间
     */
    @Schema(description =  "创建时间", example = "2023-01-01 12:00:00")
    private Date createTime;
    
    /**
     * 更新时间
     */
    @Schema(description =  "更新时间", example = "2023-01-02 10:00:00")
    private Date updateTime;
}
