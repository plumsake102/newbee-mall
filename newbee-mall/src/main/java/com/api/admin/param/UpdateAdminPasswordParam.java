package com.api.admin.param;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class UpdateAdminPasswordParam {
    @NotEmpty(message = "初始密码不能为空")
    private String originalPassword;
    @NotEmpty(message = "新密码不能为空")
    private String newPassword;
}
