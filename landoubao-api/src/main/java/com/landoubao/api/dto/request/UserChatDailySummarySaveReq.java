package com.landoubao.api.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Schema(description = "对话日报汇总保存传输对象")
@Data
@Accessors(chain = true)
public class UserChatDailySummarySaveReq {

    @Schema(description =  "设备唯一ID", required = true, example = "DEV-001")
    @NotEmpty(message = "设备唯一ID不能为空")
    private String deviceId;

    @Schema(description =  "汇总区间开始日期", required = true, example = "2025-05-05")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "开始日期不能为空")
    private Date startDate;

    @Schema(description =  "汇总区间结束日期", required = true, example = "2025-05-09")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "结束日期不能为空")
    private Date endDate;

    @Schema(description =  "总消息条数", example = "50")
    private Integer totalMessages;

    @Schema(description =  "用户发送消息数", example = "30")
    private Integer userMessages;

    @Schema(description =  "助手回复消息数", example = "20")
    private Integer assistantMessages;

    @Schema(description =  "总token数（用于统计消耗）", example = "4500")
    private Integer totalTokens;

    @Schema(description =  "每日总结内容", required = true, example = "今日主要讨论了AI技术的应用...")
    @NotEmpty(message = "每日总结内容不能为空")
    private String summaryContent;
}
