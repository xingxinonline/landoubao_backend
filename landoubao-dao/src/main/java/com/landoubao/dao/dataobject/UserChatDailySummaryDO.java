package com.landoubao.dao.dataobject;

import com.baomidou.mybatisplus.annotation.*;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

@Data
@Accessors(chain = true)
@TableName("user_chat_daily_summary")
public class UserChatDailySummaryDO {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description =  "用户ID", required = true, example = "123456")
    private Long userId;

    @Schema(description =  "设备唯一ID", required = true, example = "DEV-001")
    private String deviceId;

    @Schema(description =  "汇总区间开始日期", required = true, example = "2025.05.05")
    @JsonFormat(pattern = "yyyy.MM.dd")
    private Date startDate;

    @Schema(description =  "汇总区间结束日期", required = true, example = "2025.05.09")
    @JsonFormat(pattern = "yyyy.MM.dd")
    private Date endDate;

    @Schema(description =  "总消息条数", example = "50")
    private Integer totalMessages;

    @Schema(description =  "用户发送消息数", example = "30")
    private Integer userMessages;

    @Schema(description =  "助手回复消息数", example = "20")
    private Integer assistantMessages;

    @Schema(description =  "总token数（用于统计消耗）", example = "4500")
    private Integer totalTokens;

    @Schema(description =  "标题", example = "标题")
    private String title;

    @Schema(description =  "每日总结内容", required = true, example = "今日主要讨论了AI技术的应用...")
    private String summaryContent;

    @TableField(fill = FieldFill.INSERT)
    @Schema(hidden = true)
    private Date createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    @Schema(hidden = true)
    private Date updateTime;

    @Schema(description =  "创建人", hidden = true)
    private String createBy;

    @Schema(description =  "更新人", hidden = true)
    private String updateBy;

    @Schema(description =  "逻辑删除", hidden = true)
    @TableLogic(value = "0", delval = "1")
    private Integer isDeleted;
}
