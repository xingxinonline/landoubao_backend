package com.landoubao.common.enuns;

public enum MsgTypeEnum {
        TEXT("text", "文本"),
        IMAGE("image", "图片"),
        AUDIO("audio", "音频");
        private String code;
        private String desc;
        MsgTypeEnum(String code, String desc) {
            this.code = code;
            this.desc = desc;
        }
    }