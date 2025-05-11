package com.landoubao.api.dto.request;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.landoubao.common.enums.SenderRoleEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
@Schema(description = "对话历史记录实体")
public class ChatHistoryDTO {

    @Schema(description =  "设备唯一ID", required = true, example = "DVC-2024X")
    private String deviceId;

    @Schema(description =  "发送人角色：用户-user，设备-device", required = true, example = "USER")
    @TableField("sender_role")
    private SenderRoleEnum senderRole;

    @Schema(description =  "原始消息内容", required = true)
    private String msgContent;

    @Schema(description =  "消息类型：文本-text，音频-audio，图片-image", example = "TEXT")
    @TableField("msg_type")
    private String msgType;

    @Schema(description =  "消息发送时间", example = "2024-03-20 14:30:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime sendTime;
}
