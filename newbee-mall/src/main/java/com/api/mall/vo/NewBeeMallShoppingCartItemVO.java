package com.api.mall.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
@Data
public class NewBeeMallShoppingCartItemVO implements Serializable {

    @Schema(name = "购物项id")
    private Long cartItemId;

    @Schema(name = "商品id")
    private Long goodsId;

    @Schema(name = "商品数量")
    private Integer goodsCount;

    @Schema(name = "商品名称")
    private String goodsName;

    @Schema(name = "商品图片")
    private String goodsCoverImg;

    @Schema(name = "商品价格")
    private Integer sellingPrice;
}
