package com.landoubao.dao.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

@Schema(description = "对话历史记录传输对象")
@Data
@Accessors(chain = true)
@TableName("user_chat_history")
public class UserChatHistoryDO {
    @Schema(description =  "主键ID", example = "1")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description =  "用户ID", required = true, example = "20240001")
    private Long userId;

    @Schema(description =  "设备唯一ID", required = true, example = "DEVICE-7X6H5")
    private String deviceId;

    @Schema(description =  "对话轮次ID", required = true, example = "CHAT_20240415001")
    private String chatId;

    @Schema(description =  "发送人角色", required = true, example = "user", allowableValues = "user,device")
    private String senderRole;

    @Schema(description =  "消息内容", required = true, example = "请帮我查看订单状态")
    private String msgContent;

    @Schema(description =  "消息类型", example = "text", allowableValues = "text,image,audio")
    private String msgType;

    @Schema(description =  "消息发送时间", example = "2024-04-15 14:30:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date sendTime;

    @Schema(description =  "对话轮次开始时间", example = "2024-04-15 14:28:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date chatStartTime;

    @Schema(description =  "对话轮次结束时间", example = "2024-04-15 14:35:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date chatEndTime;

    @Schema(description =  "创建人", hidden = true)
    private String createBy;

    @Schema(description =  "更新人", hidden = true)
    private String updateBy;

    @TableField(fill = FieldFill.INSERT)
    @Schema(hidden = true)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(hidden = true)
    private Date updateTime;

    @Schema(description =  "逻辑删除", hidden = true)
    @TableLogic(value = "0", delval = "1")
    private Integer isDeleted;
}
