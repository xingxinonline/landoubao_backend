package com.landoubao.api.dto.result;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

@Schema(description = "对话日报汇总传输对象")
@Data
@Accessors(chain = true)
public class UserChatDailySummaryDTO {
    @Schema(description =  "主键ID", example = "1")
    private Long id;

    @Schema(description =  "用户ID", required = true, example = "123456")
    private Long userId;

    @Schema(description =  "设备唯一ID", required = true, example = "DEV-001")
    private String deviceId;

    @Schema(description =  "汇总日期(格式:YYYYMMDD)", required = true, example = "20250416")
    private Integer summaryDate;

    @Schema(description =  "总消息条数", example = "50")
    private Integer totalMessages;

    @Schema(description =  "用户发送消息数", example = "30")
    private Integer userMessages;

    @Schema(description =  "助手回复消息数", example = "20")
    private Integer assistantMessages;

    @Schema(description =  "总token数（用于统计消耗）", example = "4500")
    private Integer totalTokens;

    @Schema(description =  "每日总结内容", required = true, example = "今日主要讨论了AI技术的应用...")
    private String summaryContent;

    @Schema(description =  "创建时间", example = "2023-04-16 10:00:00")
    private Date createTime;

    @Schema(description =  "更新时间", example = "2023-04-16 10:30:00")
    private Date updateTime;

    @Schema(description =  "创建人", example = "system")
    private String createBy;

    @Schema(description =  "更新人", example = "admin")
    private String updateBy;

    @Schema(description =  "逻辑删除", hidden = true)
    private Integer isDeleted;
}
