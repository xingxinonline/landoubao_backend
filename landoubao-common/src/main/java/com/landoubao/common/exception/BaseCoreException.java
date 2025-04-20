package com.landoubao.common.exception;

import java.io.Serializable;

/**
 * @Author: Mr.WenMing Zhang
 * @Date: 2025/04/16 17:40
 * @Description:
 **/

public class BaseCoreException extends RuntimeException implements Serializable {
    private String code;
    private String msg;

    public BaseCoreException(String code, String msg){
        super(msg);
        this.code = code;
    }
    public BaseCoreException(CommonError commonError){
        super(commonError.getFriendlyMsg());
        this.code = commonError.getCode();
        this.msg = commonError.getFriendlyMsg();
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }


    public void setMsg(String msg) {
        this.msg = msg;
    }
}
