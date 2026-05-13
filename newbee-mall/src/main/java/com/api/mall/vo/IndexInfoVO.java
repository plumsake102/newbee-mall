package com.api.mall.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.List;
@Data
public class IndexInfoVO implements Serializable{
    @Schema(name = "轮播图（列表）")
    private List<NewBeeMallIndexCarouselVO> carousels;
    @Schema(name = "首页热销商品（列表）")
    private List<NewBeeMallIndexConfigGoodsVO>hotGoods;
    @Schema(name = "首页新品推荐（列表）")
    private List<NewBeeMallIndexConfigGoodsVO> newGoods;
    @Schema(name = "首页推荐商品（列表）")
    private List<NewBeeMallIndexConfigGoodsVO> recommendGoods;
}
