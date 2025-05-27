package com.landoubao.api.dto.request;

import lombok.Data;

@Data
public class PageReq {
    private int pageIndex = 1;
    private int pageSize = 10;
}
