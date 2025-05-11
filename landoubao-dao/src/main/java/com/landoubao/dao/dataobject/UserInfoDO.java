// landoubao-dao/src/main/java/com/werfamily/landoubao/dao/entity/UserInfo.java

package com.landoubao.dao.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@TableName("user_info")  // 指定数据库表名
public class UserInfoDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("wechat_openid")
    private String wechatOpenid;

    @TableField("nickname")
    private String nickname;

    @Schema(description = "生日", example = "2013-01-01")
    private Date birthday;

    @Schema(description = "性别 0女 1男", example = "1")
    private Integer gender;

    @TableField("avatar_url")
    private String avatarUrl;

    @TableField("phone")
    private String phone;

    @TableField("create_time")
    private LocalDateTime createTime;

    @TableField("update_time")
    private LocalDateTime updateTime;

    @TableField("create_by")
    private String createBy;

    @TableField("update_by")
    private String updateBy;

    @TableField("is_deleted")
    private Integer isDeleted;
}
