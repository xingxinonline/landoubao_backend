package com.landoubao.api.handler;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.landoubao.api.dto.result.PageInfo;

import java.util.ArrayList;
import java.util.Objects;

/**
 * @ClassName PageToPageInfo
 * @Description
 * @Author sishengchao
 * @Date 2024/1/3 10:59
 * @Version 1.0
 */
public abstract class PageUtil {
    private PageUtil() {
    }

    public static  <R,T> PageInfo<R> toPageInfo(Page<T> page, Class<R> clazz) {
        PageInfo<R> pageResp = new PageInfo<>();
        pageResp.setPageCount(0);
        pageResp.setList(new ArrayList<>());
        pageResp.setPageSize(1);
        pageResp.setTotal(0);
        pageResp.setPageSize(10);
        if(Objects.isNull(page)){
            return pageResp;
        }
        pageResp.setTotal(Long.valueOf(page.getTotal()).intValue());
        pageResp.setPageCount(Long.valueOf(page.getPages()).intValue());
        pageResp.setPageSize(Long.valueOf(page.getSize()).intValue());
        pageResp.setpageNo(Long.valueOf(page.getCurrent()).intValue());
        if (CollectionUtil.isNotEmpty(page.getRecords())) {
            pageResp.setList(BeanUtil.copyToList(page.getRecords(), clazz));
        } else {
            pageResp.setList(new ArrayList<>());
        }
        return pageResp;
    }

    public static <R> PageInfo<R> emptyPageResp() {
        PageInfo<R> pageResp = new PageInfo<>();
        pageResp.setpageNo(0);
        pageResp.setList(new ArrayList<>());
        pageResp.setPageSize(10);
        return pageResp;
    }
}
