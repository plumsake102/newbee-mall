package com.api.mall.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;
@Data
public class MallUserUpdateParam {
    @Schema(description = "用户昵称")
    private String nickName;
    @Schema(description = "用户密码（需要md5）加密")
    private String password;
    @Schema(description = "个性签名")
    private String introduceSign;
}
