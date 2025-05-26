package constant;

public interface RedisConstant {
    /**
     * 微信登录access_token
     */
    String ACCESS_TOKEN_KEY = "access_token:";

    /**
     * 用户token
     */
    String USER_TOKEN_KEY = "user_token:";

    /**
     * 用户id token
     */
    String USER_ID_TOKEN_KEY = "user_id_token:";

    /**
     * 设备验证码key
     */
    String DEVICE_CODE_KEY = "device_code:";

    /**
     * 设备信息key
     */
    String DEVICE_INFO_KEY = "device_info:";

    /**
     * 用户隐私信息key
     */
    String USER_PRIVACY_KEY = "doc:user_privacy";

    /**
     * 用户协议key
     */
    String USER_PROTOCOL_KEY = "doc:user_protocol";

    /**
     * 用户协议key
     */
    String USAGE_INSTRUCTIONS_KEY = "doc:usage_instructions";
}
