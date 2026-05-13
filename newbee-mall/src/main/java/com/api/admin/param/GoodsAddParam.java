package com.api.admin.param;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
@Data
public class GoodsAddParam {
    @Schema(description = "商品名")
    @NotEmpty(message = "商品名不能为空")
    @Length(max = 128,message = "商品名内容过长")
    private String goodsName;


    @Schema(description = "商品简介")
    @NotEmpty(message = "商品简介不能为空")
    @Length(max = 128,message = "简介内容过长")
    private String goodsIntro;


    @Schema(description = "分类id")
    @NotNull(message = "分类id不能为空")
    @Min(value = 1,message = "分类id最低为1")
    private Long goodsCategoryId;


    @Schema(description = "商品主图")
    @NotEmpty(message = "商品主图不能为空")
    private  String goodsCoverImg;

    @Schema(description = "originalPrice价格")
    @NotNull(message = "originalPrice不能为空")
    @Min(value = 1,message = "价格最低为1")
    @Max(value = 1000000,message = "original最高为1000000")
    private Integer originalPrice;

    @Schema(description = "sellPrice库存")
    @NotNull(message = "sellPrice不能为空")
    @Max(value = 1000000,message = "sellPrice最高为1000000")
    @Min(value = 1,message = "sellPrice最低为1")
    private Integer sellPrice;


    @Schema(description = "商品库存")
    @NotNull(message = "库存不能为空")
    @Min(value = 1,message = "库存最低为1")
    @Max(value = 1000000,message = "库存最高为1000000")
    private Integer stockNum;


    @Schema(description = "商品标签")
    @NotEmpty(message = "商品标签不能为空")
    @Length(max = 16,message = "商品标签内容过长")
    private String tag;

    private Byte goodsSellStatus;


    @Schema(description = "商品详情")
    @NotEmpty(message = "商品详情不能为空")
    private String goodsDetailContent;
}
