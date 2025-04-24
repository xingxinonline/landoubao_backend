package com.landoubao.api.dto.result;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.landoubao.common.enuns.SenderRoleEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(description = "对话历史记录实体")
public class UserChatHistoryDTO {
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
}
