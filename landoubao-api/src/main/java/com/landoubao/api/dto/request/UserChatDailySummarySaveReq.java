package com.landoubao.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import lombok.experimental.Accessors;

@Schema(description = "对话日报汇总保存传输对象")
@Data
@Accessors(chain = true)
public class UserChatDailySummarySaveReq {

    @Schema(description =  "设备唯一ID", required = true, example = "DEV-001")
    @NotEmpty(message = "设备唯一ID不能为空")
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
}
