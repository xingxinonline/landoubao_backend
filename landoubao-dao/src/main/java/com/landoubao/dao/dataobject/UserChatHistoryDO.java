package com.landoubao.dao.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.landoubao.common.enuns.SenderRoleEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("user_chat_history")
@Schema(description = "对话历史记录实体")
public class UserChatHistoryDO {
    @TableId(type = IdType.AUTO)
    @Schema(description =  "主键ID", example = "123456789")
    private Long id;
    @Schema(description =  "用户ID", required = true, example = "100001")
    private Long userId;
    @Schema(description =  "设备唯一ID", required = true, example = "DVC-2024X")
    private String deviceUid;
    @Schema(description =  "发送人角色", required = true, example = "USER")
    @TableField("sender_role")
    private SenderRoleEnum senderRole;
    @Schema(description =  "原始消息内容", required = true)
    private String msgContent;
    @Schema(description =  "消息类型", example = "TEXT")
    @TableField("msg_type")
    private String msgType;
    @Schema(description =  "消息发送时间", example = "2024-03-20 14:30:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime sendTime;
    @TableField(fill = FieldFill.INSERT)
    @Schema(description =  "创建时间", hidden = true)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description =  "更新时间", hidden = true)
    private LocalDateTime updateTime;
    @TableField(fill = FieldFill.INSERT)
    @Schema(description =  "创建人", hidden = true)
    private String createBy;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(description =  "更新人", hidden = true)
    private String updateBy;
    @TableLogic(value = "0", delval = "1")
    @Schema(description =  "逻辑删除标记", hidden = true)
    private Integer isDeleted;
}
