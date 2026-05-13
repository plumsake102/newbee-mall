package com.api.admin.param;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import java.io.Serializable;
@Data
public class AdminLoginParam {
    @Schema(description = "登录名")
    @NotEmpty(message="登录名不能为空")
    private String userName;

    @Schema(description = "管理员密码（需要md5）加密")
    @NotEmpty(message = "管理员密码不能为空")
    private String passwordMd5;
}
