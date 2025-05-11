package com.landoubao.common.enums;

import com.landoubao.common.exception.CommonError;

/**
 * @Author: Mr.WenMing Zhang
 * @Date: 2025/04/27 17:37
 * @Description:
 **/
public enum ResponseCodeEnum implements CommonError {
    DEVICE_IS_NOT_EXIST("5001", "设备不存在", "设备不存在"),
    DEVICE_CODE_IS_ERROR("5004", "设备验证码错误", "设备验证码错误"),
    DEVICE_IS_BIND("5005", "设备已绑定", "设备已绑定"),
    DEVICE_IS_UNBIND("5006", "设备未绑定", "设备未绑定"),
    DEVICE_TYPE_NOT_EXIST("5007", "设备类型不存在", "设备类型不存在"),
    LOGIN_FAILED("5008", "登录失败", "登录失败"),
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
