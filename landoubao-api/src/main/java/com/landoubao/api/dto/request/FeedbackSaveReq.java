package com.landoubao.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class FeedbackSaveReq {
    @Schema(description = "联系方式")
    private String submitContacts;
    @Schema(description = "反馈内容")
    private String submitContent;
}
