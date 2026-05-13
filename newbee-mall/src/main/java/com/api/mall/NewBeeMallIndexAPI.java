package com.api.mall;

import io.swagger.v3.oas.annotations.*;
import com.common.Constants;
import com.common.IndexConfigTypeEnum;
import com.api.mall.vo.IndexInfoVO;
import com.api.mall.vo.NewBeeMallIndexCarouselVO;
import com.api.mall.vo.NewBeeMallIndexConfigGoodsVO;
import com.service.NewBeeMallCarouselService;
import com.service.NewBeeMallIndexConfigService;
import com.util.Result;
import com.util.ResultGenerator;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

    @RestController
    @Tag(name = "v1", description = "1.新蜂商城首页接口")
    @RequestMapping("/api/v1")
    public class NewBeeMallIndexAPI {

        @Resource
        private NewBeeMallCarouselService newBeeMallCarouselService;

        @Resource
        private NewBeeMallIndexConfigService newBeeMallIndexConfigService;

        @GetMapping("/index-infos")
        @Operation(summary = "获取首页数据", description = "轮播图、新品、推荐等")
        public Result<IndexInfoVO> indexInfo() {
            IndexInfoVO indexInfoVO = new IndexInfoVO();
            List<NewBeeMallIndexCarouselVO> carousels = newBeeMallCarouselService.getCarouselForIndex(Constants.INDEX_CAROUSEL_NUMBER);
            List<NewBeeMallIndexConfigGoodsVO> hotGoods = newBeeMallIndexConfigService.getConfigGoodsForIndex(IndexConfigTypeEnum.INDEX_GOODS_HOT.getType(), Constants.INDEX_GOODS_HOT_NUMBER);
            List<NewBeeMallIndexConfigGoodsVO> newGoods = newBeeMallIndexConfigService.getConfigGoodsForIndex(IndexConfigTypeEnum.INDEX_GOODS_NEW.getType(), Constants.INDEX_GOODS_NEW_NUMBER);
            List<NewBeeMallIndexConfigGoodsVO> recommendGoods = newBeeMallIndexConfigService.getConfigGoodsForIndex(IndexConfigTypeEnum.INDEX_GOODS_RECOMMEND.getType(), Constants.INDEX_GOODS_RECOMMEND_NUMBER);
            indexInfoVO.setCarousels(carousels);
            indexInfoVO.setHotGoods(hotGoods);
            indexInfoVO.setNewGoods(newGoods);
            indexInfoVO.setRecommendGoods(recommendGoods);
            return ResultGenerator.genSuccessResult(indexInfoVO);
        }
    }


