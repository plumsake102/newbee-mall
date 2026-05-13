package com.api.mall.param;

import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
public class SaveOrderParam implements Serializable {
    @Schema(name = "订单id数组")
    private Long[] cartItemIds;
    @Schema(name = "地址id")
    private Long addressId;
}
