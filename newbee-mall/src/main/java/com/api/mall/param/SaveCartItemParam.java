package com.api.mall.param;

import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
@Data
public class SaveCartItemParam implements Serializable{
    @Schema(name = "商品数量")
    private Integer goodsCount;
    @Schema(name = "商品id")
    private Long goodsId;
}
