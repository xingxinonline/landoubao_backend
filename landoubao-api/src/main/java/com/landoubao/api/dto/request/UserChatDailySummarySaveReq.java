package com.landoubao.api.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

@ApiModel("对话日报汇总保存传输对象")
@Data
@Accessors(chain = true)
public class UserChatDailySummarySaveReq {

    @ApiModelProperty(value = "设备唯一ID", required = true, example = "DEV-001")
    private String deviceId;

    @ApiModelProperty(value = "汇总日期(格式:YYYYMMDD)", required = true, example = "20250416")
    private Integer summaryDate;

    @ApiModelProperty(value = "总消息条数", example = "50")
    private Integer totalMessages;

    @ApiModelProperty(value = "用户发送消息数", example = "30")
    private Integer userMessages;

    @ApiModelProperty(value = "助手回复消息数", example = "20")
    private Integer assistantMessages;

    @ApiModelProperty(value = "总token数（用于统计消耗）", example = "4500")
    private Integer totalTokens;

    @ApiModelProperty(value = "每日总结内容", required = true, example = "今日主要讨论了AI技术的应用...")
    private String summaryContent;
}
