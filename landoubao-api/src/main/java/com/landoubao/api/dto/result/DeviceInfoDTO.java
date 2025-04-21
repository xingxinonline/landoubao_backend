package com.landoubao.api.dto.result;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * 设备信息传输对象
 */
@Data
@Accessors(chain = true)
@ApiModel(value = "DeviceInfoDTO", description = "设备信息传输对象")
public class DeviceInfoDTO {
    /**
     * 主键ID
     */
    @ApiModelProperty(value = "主键ID", example = "1", access = "read-only")
    private Long id;
    
    /**
     * 设备唯一ID
     */
    @ApiModelProperty(value = "设备唯一ID", example = "DEV12345")
    private String deviceId;
    
    /**
     * 设备名称
     */
    @ApiModelProperty(value = "设备名称", example = "智能设备001")
    private String deviceName;
    
    /**
     * 设备token
     */
    @ApiModelProperty(value = "设备token", example = "tokensecret123")
    private String accessToken;
    
    /**
     * 设备mac地址
     */
    @ApiModelProperty(value = "设备mac地址", example = "00:1A:2B:3C:4D:5E")
    private String macAddress;
    
    /**
     * 设备固件版本
     */
    @ApiModelProperty(value = "设备固件版本", example = "V2.3.1")
    private String firmwareVersion;
    
    /**
     * 激活时间
     */
    @ApiModelProperty(value = "激活时间", example = "2023-01-01 12:00:00", access = "read-only")
    private Date activeTime;
    
    /**
     * 设备在线状态：0-离线，1-在线
     */
    @ApiModelProperty(value = "设备在线状态：0-离线，1-在线", allowableValues = "0,1", example = "1")
    private Integer onlineStatus;
    
    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间", example = "2023-01-01 12:00:00", access = "read-only")
    private Date createTime;
    
    /**
     * 更新时间
     */
    @ApiModelProperty(value = "更新时间", example = "2023-01-02 10:00:00", access = "read-only")
    private Date updateTime;
}
