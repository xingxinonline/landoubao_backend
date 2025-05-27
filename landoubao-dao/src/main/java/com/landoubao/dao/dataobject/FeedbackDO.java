package com.landoubao.dao.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@TableName("feedback")  // 指定表名
public class FeedbackDO {
    @TableId(type = IdType.AUTO)    // 自增主键
    private Long id;

    // 其他字段（无需注解，默认下划线转驼峰映射）
    private Long submitUserId;
    private String submitContacts;
    private String submitContent;

    private Date createTime;

    private Date updateTime;

    private String createBy;

    private String updateBy;

    @Schema(description =  "逻辑删除", hidden = true)
    @TableLogic(value = "0", delval = "1")
    private Integer isDeleted;
}
