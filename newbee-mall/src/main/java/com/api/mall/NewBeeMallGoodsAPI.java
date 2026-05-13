package com.api.mall;

import io.swagger.v3.oas.annotations.*;
import com.api.mall.vo.NewBeeMallSearchGoodsVO;
import com.common.Constants;
import com.common.NewBeeMallException;
import com.common.ServiceResultEnum;
import com.config.annotation.TokenToMallUser;
import com.api.mall.vo.NewBeeMallGoodsDetailVO;
import com.entity.MallUser;
import com.entity.NewBeeMallGoods;
import com.service.NewBeeMallGoodsService;
import com.util.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.ibatis.annotations.Param;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@RestController
@Tag(name = "v1",description = "4.新蜂商城相关接口")
@RequestMapping("/api/v1")
public class NewBeeMallGoodsAPI {
    private static final Logger logger = LoggerFactory.getLogger(NewBeeMallGoodsAPI.class);
    @Resource
    private NewBeeMallGoodsService newBeeMallGoodsService;

    @GetMapping("/search")
    @Operation(summary = "商品搜索接口" ,description = "根据关键字和分类id进行搜索")
    public Result<PageResult<List<NewBeeMallSearchGoodsVO>>> search(@RequestParam(required = false)@Param(value = "搜索关键字") String keyword,
                                                                    @RequestParam(required = false)@Param(value = "分类id") Long goodsCategoryId,
                                                                    @RequestParam(required = false)@Param(value = "orderBy")String orderBy,
                                                                    @RequestParam(required = false)@Param(value = "page")Integer pageNumber,
                                                                    @TokenToMallUser MallUser loginMallUser)
    {
        logger.info("goods search api,keyword={},categoryId={},orderBy={},page={}",keyword, goodsCategoryId, orderBy, pageNumber, loginMallUser.getUserId());
        Map params=new HashMap(8);
        //两个搜索参数都为空，直接返回异常值
        if(goodsCategoryId==null&&!StringUtils.hasText((keyword)))
        {
            NewBeeMallException.fail("非法的搜索参数");
        }
        if(pageNumber==null||pageNumber<1)
        {
            pageNumber=1;
        }
        params.put("goodsCategoryId",goodsCategoryId);
        params.put("orderBy",orderBy);
        params.put("limit",Constants.GOODS_SEARCH_PAGE_LIMIT);
        //对keyword做过滤去掉空格
        if(StringUtils.hasText(keyword))
        {
            params.put("keyword",keyword);
        }
        if(StringUtils.hasText(orderBy))
        {
            params.put("orderBy",orderBy);
        }
        //搜索上架状态下的商品
        params.put("goodsSellStatus", Constants.SELL_STATUS_UP);
        //封装商品数据
        PageQueryUtil pageUtil=new PageQueryUtil(params);
        return ResultGenerator.genSuccessResult(newBeeMallGoodsService.searchNewBeeMallGoods(pageUtil));

    }

    @GetMapping("/goods/detail//{goodsId}")
    @Operation(summary = "商品详情接口",description = "传参为商品id")
    public Result<NewBeeMallGoodsDetailVO> goodsDetail(@Param(value = "商品id") @PathVariable("goodsId") Long goodsId, @TokenToMallUser MallUser loginMallUser)
    {
        logger.info("goods detail api ,goodsId={},userId={}",goodsId,loginMallUser.getUserId());
        if(goodsId<1)
            return ResultGenerator.genFailResult("参数异常");
        NewBeeMallGoods goods=newBeeMallGoodsService.getNewBeeMallGoodsById(goodsId);
        if(Constants.SELL_STATUS_UP!=goods.getGoodsSellStatus())
            NewBeeMallException.fail(ServiceResultEnum.GOODS_PUT_DOWN.getResult());
        NewBeeMallGoodsDetailVO goodsDetailVO=new NewBeeMallGoodsDetailVO();
        BeanUtil.copyProperties(goods,goodsDetailVO);
        goodsDetailVO.setGoodsCarouselList(goods.getGoodsCarousel().split(","));
        return  ResultGenerator.genSuccessResult(goodsDetailVO);
    }








}
