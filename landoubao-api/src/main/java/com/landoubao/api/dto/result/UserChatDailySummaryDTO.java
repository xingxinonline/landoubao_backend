package com.landoubao.api.dto.result;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

@ApiModel("对话日报汇总传输对象")
@Data
@Accessors(chain = true)
public class UserChatDailySummaryDTO {
    @ApiModelProperty(value = "主键ID", example = "1")
    private Long id;

    @ApiModelProperty(value = "用户ID", required = true, example = "123456")
    private Long userId;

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

    @ApiModelProperty(value = "创建时间", example = "2023-04-16 10:00:00")
    private Date createTime;

    @ApiModelProperty(value = "更新时间", example = "2023-04-16 10:30:00")
    private Date updateTime;

    @ApiModelProperty(value = "创建人", example = "system")
    private String createBy;

    @ApiModelProperty(value = "更新人", example = "admin")
    private String updateBy;

    @ApiModelProperty(value = "逻辑删除", hidden = true)
    private Integer isDeleted;
}
