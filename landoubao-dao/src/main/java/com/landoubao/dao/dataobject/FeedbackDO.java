package com.landoubao.dao.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("feedback")  // 指定表名
public class FeedbackDO {
    @TableId(type = IdType.AUTO)    // 自增主键
    private Long id;

    // 其他字段（无需注解，默认下划线转驼峰映射）
    private Long submitUserId;
    private String submitContacts;
    private String submitContent;

    @TableField(fill = FieldFill.INSERT)          // 插入时自动填充时间
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)   // 插入和更新时自动填充时间
    private LocalDateTime updateTime;

    @TableField(fill = FieldFill.INSERT)          // 插入时填充创建人
    private String createBy;

    @TableField(fill = FieldFill.INSERT_UPDATE)   // 插入和更新时填充更新人
    private String updateBy;

    @TableLogic(value = "0", delval = "1")        // 逻辑删除（0未删除，1已删除）
    private Integer isDeleted;
}
