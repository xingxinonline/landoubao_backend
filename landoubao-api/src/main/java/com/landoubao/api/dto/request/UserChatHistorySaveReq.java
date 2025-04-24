package com.landoubao.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "对话历史记录保存实体")
public class UserChatHistorySaveReq {
    @Schema(description = "对话历史记录列表", required = true)
    @NotNull(message = "对话历史记录列表不能为空")
    private List<ChatHistoryDTO> chatHistoryList;
}
