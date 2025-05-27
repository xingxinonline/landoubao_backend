package com.landoubao.dao.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * 设备信息传输对象
 */
@Data
@Accessors(chain = true)
@TableName("device_info")
public class DeviceInfoDO {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;
    
    /**
     * 设备唯一ID
     */
    private String deviceId;
    
    /**
     * 设备名称
     */
    private String deviceName;

    @NotBlank(message = "设备类型不能为空")
    private Integer deviceType;

    @Schema(description = "缩略图URL", example = "https://cdn.example.com/thumbnail.jpg")
    private String avatarUrl;

    @Schema(description = "设备大图URL", example = "https://cdn.example.com/detail.jpg")
    private String detailImage;
    /**
     * 设备token
     */
    private String accessToken;
    
    /**
     * 设备mac地址
     */
    private String macAddress;
    
    /**
     * 设备固件版本
     */
    private String firmwareVersion;
    
    /**
     * 激活时间
     */
    private Date activeTime;
    
    /**
     * 设备在线状态：0-离线，1-在线
     */
    private Integer onlineStatus;

    /**
     * 设备在线状态：0-未绑定，1-已绑定
     */
    private Integer bindStatus;

    /**
     * 设备电量百分比
     */
    private Integer voltagePercentage;
    
    /**
     * 创建时间
     */
    private Date createTime;
    
    /**
     * 更新时间
     */
    private Date updateTime;
    
    /**
     * 创建人
     */
    private String createBy;
    
    /**
     * 更新人
     */
    private String updateBy;
    
    /**
     * 逻辑删除
     */
    @Schema(description =  "逻辑删除", hidden = true)
    @TableLogic(value = "0", delval = "1")
    private Integer isDeleted;
}
