package com.landoubao.common.enuns;

import com.landoubao.common.exception.CommonError;

/**
 * @Author: Mr.WenMing Zhang
 * @Date: 2025/04/27 17:37
 * @Description:
 **/
public enum ResponseCodeEnum implements CommonError {
    DEVICE_IS_NOT_EXIST("5001", "设备不存在", "设备不存在"),
    DEVICE_CODE_IS_NOT_EXIST("5002", "设备验证码不存在", "设备验证码不存在"),
    DEVICE_CODE_IS_EXPIRED("5003", "设备验证码已过期", "设备验证码已过期"),
    DEVICE_CODE_IS_ERROR("5004", "设备验证码错误", "设备验证码错误"),
    DEVICE_IS_BIND("5005", "设备已绑定", "设备已绑定"),
    DEVICE_IS_UNBIND("5006", "设备未绑定", "设备未绑定"),
    ;
    private String code;
    private String msg;
    private String friendlyMsg;

    ResponseCodeEnum(String code, String msg, String friendlyMsg) {
        this.code = code;
        this.msg = msg;
        this.friendlyMsg = friendlyMsg;
    }

    @Override
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    @Override
    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    @Override
    public String getFriendlyMsg() {
        return friendlyMsg;
    }

    public void setFriendlyMsg(String friendlyMsg) {
        this.friendlyMsg = friendlyMsg;
    }
}
