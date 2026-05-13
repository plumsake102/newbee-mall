package com.api.mall.param;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import jakarta.validation.constraints.NotEmpty;
import java.io.Serializable;

@Data
public class MallUserLoginParam implements Serializable {
    @Schema(description = "登录名")
    @NotEmpty(message = "登录名不能为空")
    private String loginName;

    @Schema(description = "用户名密码（需要md5加密）")
    @NotEmpty(message = "密码不能为空")
    private String passwordMd5;

}

