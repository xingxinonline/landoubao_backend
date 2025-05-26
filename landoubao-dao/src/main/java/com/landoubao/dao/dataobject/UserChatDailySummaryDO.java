package com.landoubao.dao.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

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

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 设备唯一ID
     */
    private String deviceId;

    @Schema(description =  "汇总区间开始日期", required = true, example = "2025-05-05")
    private Date startDate;

    @Schema(description =  "汇总区间结束日期", required = true, example = "2025-05-09")
    private Date endDate;

    /**
     * 总消息条数
     */
    private Integer totalMessages;

    /**
     * 用户发送消息数
     */
    private Integer userMessages;

    /**
     * 助手回复消息数
     */
    private Integer assistantMessages;

    /**
     * 总token数（用于统计消耗）
     */
    private Integer totalTokens;
    /**
     * 每日总结标题
     */
    private String title;
    /**
     * 每日总结内容
     */
    private String summaryContent;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 创建人
     */
    private String createBy;

    /**
     * 更新人
     */
    private String updateBy;
}
