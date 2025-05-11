package com.landoubao.dao.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

@Schema(description = "设备类型数据对象")
@Data
@Accessors(chain = true)
@TableName("device_category")
public class DeviceCategoryDO {
    @Schema(description = "主键ID", example = "1")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "设备类型", required = true, example = "1-蓝豆包")
    @TableField("device_type")
    @NotBlank(message = "设备类型不能为空")
    private Integer deviceType;

    @Schema(description = "设备显示名称", required = true, example = "蓝豆包智能终端")
    @NotBlank(message = "设备名称不能为空")
    private String deviceName;

    @Schema(description = "缩略图URL", example = "https://cdn.example.com/thumbnail.jpg")
    private String avatarUrl;

    @Schema(description = "设备大图URL", example = "https://cdn.example.com/detail.jpg")
    private String detailImage;

    @Schema(description = "设备描述", example = "集成AI语音交互功能的智能设备")
    private String description;

    @TableField(fill = FieldFill.INSERT)
    @Schema(hidden = true)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(hidden = true)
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
    @TableLogic
    private Integer isDeleted;
}
