package com.marvel.courseware.model;

import lombok.Data;

@Data
public class WXAuth {
    private String encryptedData; // 微信传递的加密数据，后端解密
    private String iv; // 微信传递，解密算法初始向量
    private String sessionId; // 第一步传递前端的sessionId
}
