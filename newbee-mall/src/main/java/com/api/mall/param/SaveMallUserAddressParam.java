package com.api.mall.param;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
@Data
public class SaveMallUserAddressParam {
    @Schema(description = "收件人名称")
    private String userName;
    @Schema(description = "收件人联系人方式")
    private String userPhone;
    @Schema(description = "是否默认收货地址 0-不是 1-是")
    private Byte defaultFlag;
    @Schema(description = "省")
    private String provinceName;
    @Schema(description = "市")
    private String cityName;
    @Schema(description = "区/县")
    private String regionName;
    @Schema(description = "详细地址")
    private String detailAddress;
}
