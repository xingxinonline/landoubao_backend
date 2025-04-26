package com.landoubao.dao.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

// DO实体类：UserDeviceBindDO.java
@Data
@TableName("user_device_bind")
@Schema( description = "用户与设备绑定关系表")
public class UserDeviceBindDO {
    @TableId(type = IdType.AUTO)
    @Schema(description = "主键ID")
    private Long id;
    @Schema(description = "用户ID，关联iot_user_info.id")
    private Long userId;
    @Schema(description = "设备唯一ID")
    private String deviceId;
    @Schema(description = "设备名称")
    private String deviceName;
    @Schema(description = "绑定验证码")
    private String bindCode;
    @Schema(description = "绑定状态：1-已绑定，0-已解绑")
    private Integer bindStatus;
    @Schema(description = "绑定时间")
    private Date bindTime;
    @Schema(description = "解绑时间")
    private Date unbindTime;
    @Schema(description = "创建时间")
    private Date createTime;
    @Schema(description = "更新时间")
    private Date updateTime;
    @Schema(description = "创建人")
    private String createBy;
    @Schema(description = "更新人")
    private String updateBy;
    @TableLogic(value = "0", delval = "1")
    @Schema(description = "逻辑删除")
    private Integer isDeleted;
}
