package com.api.mall.param;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import java.io.Serializable;
@Data
public class MallUserRegisterParam implements Serializable {
    @Schema(description = "登录名")
    @NotEmpty(message = "登录名不能为空")
    private String loginName;

    @Schema(description = "用户名")
    @NotEmpty(message = "登录名不能为空")
    private String password;
}
