package com.api.admin;

import com.api.admin.param.GoodsCategoryEditParam;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;

import com.api.admin.param.GoodsCategoryAddParam;
import com.api.admin.param.BatchIdParam;
import com.api.admin.param.GoodsCategoryAddParam;

import com.common.NewBeeMallCategoryLevelEnum;
import com.common.ServiceResultEnum;

import com.config.annotation.TokenToAdminUser;
import com.entity.AdminUserToken;
import com.entity.GoodsCategory;

import com.service.NewBeeMallCategoryService;
import com.util.BeanUtil;
import com.util.PageQueryUtil;
import com.util.Result;
import com.util.ResultGenerator;

import jakarta.annotation.PreDestroy;
import org.apache.ibatis.annotations.Param;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ClassUtils;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;
import java.util.Collections;
import java.util.HashMap;

@RestController
@Tag(name="v1",description="8-2.后台管理系统")
@RequestMapping("/manage-api/v1")
public class NewBeeAdminGoodsCategoryAPI {
    private static final Logger logger = LoggerFactory.getLogger(NewBeeAdminGoodsCategoryAPI.class);

    @Resource
    private NewBeeMallCategoryService newBeeMallCategoryService;

    //列表
    @RequestMapping(value = "/categories",method = RequestMethod.GET)
    @Operation(summary ="商品分类列表",description="用于级别和上级分类id查询")
    public Result list(@RequestParam(required = false) @Param(value = "页码")Integer pageNumber,
        @RequestParam(required = false) @Param(value = "每页条数") Integer pageSize,
        @RequestParam(required = false) @Param(value = "分类级别") Integer categoryLeve,
        @RequestParam(required = false) @Param(value = "上级分类的id") Long parentId,@TokenToAdminUser AdminUserToken adminUser){
        logger.info("adminUser:{}",adminUser.toString());
        if (pageNumber == null || pageSize <1|| pageSize > 10||categoryLeve<0||categoryLeve>3||parentId==null||parentId<0){
           return ResultGenerator.genFailResult("分页参数异常");
        }
        Map params = new HashMap(8);
        params.put("categoryLeve",categoryLeve);
        params.put("parentId",parentId);
        params.put("limit",pageSize);
        params.put("categoryLevel",categoryLeve);
        PageQueryUtil pageUtil = new PageQueryUtil(params);
        return ResultGenerator.genSuccessResult(newBeeMallCategoryService.getCategoriesPage(pageUtil));
    }

    //列表
    @RequestMapping(value = "/categories4Select", method = RequestMethod.GET)
    @Operation(summary = "商品分类列表", description = "用于三级分类联动效果制作")
    public Result listForSelect(@RequestParam("categoryId") Long categoryId, @TokenToAdminUser AdminUserToken adminUser) {
        logger.info("adminUser:{}", adminUser.toString());
        if (categoryId == null || categoryId < 1) {
            return ResultGenerator.genFailResult("缺少参数！");
        }
        GoodsCategory category = newBeeMallCategoryService.getGoodsCategoryById(categoryId);
        //既不是一级分类也不是二级分类则为不返回数据
        if (category == null || category.getCategoryLevel() == NewBeeMallCategoryLevelEnum.LEVEL_THREE.getLevel()) {
            return ResultGenerator.genFailResult("参数异常！");
        }
        Map categoryResult = new HashMap(4);
        if (category.getCategoryLevel() == NewBeeMallCategoryLevelEnum.LEVEL_ONE.getLevel()) {
            //如果是一级分类则返回当前一级分类下的所有二级分类，以及二级分类列表中第一条数据下的所有三级分类列表
            //查询一级分类列表中第一个实体的所有二级分类
            List<GoodsCategory> secondLevelCategories = newBeeMallCategoryService.selectByLevelAndParentIdsAndNumber(Collections.singletonList(categoryId), NewBeeMallCategoryLevelEnum.LEVEL_TWO.getLevel());
            if (!CollectionUtils.isEmpty(secondLevelCategories)) {
                //查询二级分类列表中第一个实体的所有三级分类
                List<GoodsCategory> thirdLevelCategories = newBeeMallCategoryService.selectByLevelAndParentIdsAndNumber(Collections.singletonList(secondLevelCategories.get(0).getCategoryId()), NewBeeMallCategoryLevelEnum.LEVEL_THREE.getLevel());
                categoryResult.put("secondLevelCategories", secondLevelCategories);
                categoryResult.put("thirdLevelCategories", thirdLevelCategories);
            }
        }
        if (category.getCategoryLevel() == NewBeeMallCategoryLevelEnum.LEVEL_TWO.getLevel()) {
            //如果是二级分类则返回当前分类下的所有三级分类列表
            List<GoodsCategory> thirdLevelCategories = newBeeMallCategoryService.selectByLevelAndParentIdsAndNumber(Collections.singletonList(categoryId), NewBeeMallCategoryLevelEnum.LEVEL_THREE.getLevel());
            categoryResult.put("thirdLevelCategories", thirdLevelCategories);
        }
        return ResultGenerator.genSuccessResult(categoryResult);
    }


    //添加
    @RequestMapping(value = "/categories", method = RequestMethod.POST)
    @Operation(summary = "新增分类", description = "新增分类")
    public Result save(@RequestBody @Valid GoodsCategoryAddParam goodsCategoryAddParam, @TokenToAdminUser AdminUserToken adminUser) {
        logger.info("adminUser:{}", adminUser.toString());
        GoodsCategory goodsCategory = new GoodsCategory();
        BeanUtil.copyProperties(goodsCategoryAddParam, goodsCategory);
        String result = newBeeMallCategoryService.saveCategory(goodsCategory);
        if (ServiceResultEnum.SUCCESS.getResult().equals(result)) {
            return ResultGenerator.genSuccessResult();
        } else {
            return ResultGenerator.genFailResult(result);
        }
    }

    //修改
    @RequestMapping(value = "/categories",method = RequestMethod.PUT)
    @Operation(summary = "修改分类信息",description = "修改分类信息")
    public Result update(@RequestBody @Valid GoodsCategoryEditParam goodsCategoryEditParam,@TokenToAdminUser TokenToAdminUser adminUser)
    {
        logger.info("adminUser:{}", adminUser.toString());
        GoodsCategory goodsCategory = new GoodsCategory();
        BeanUtil.copyProperties(goodsCategoryEditParam, goodsCategory);
        String result = newBeeMallCategoryService.updateGoodsCategory(goodsCategory);
        if(ServiceResultEnum.SUCCESS.getResult().equals(result)) {
            return ResultGenerator.genSuccessResult();
        } else {
            return ResultGenerator.genFailResult(result);
        }
    }

    //详情
    @RequestMapping(value = "/categories/{id}",method = RequestMethod.GET)
    @Operation(summary = "获取分类信息",description = "获取分类信息")
    public Result info(@RequestParam("id")Long id,@TokenToAdminUser TokenToAdminUser adminUser)
    {
        logger.info("adminUser:{}", adminUser.toString());
        GoodsCategory goodsCategory=newBeeMallCategoryService.getGoodsCategoryById(id);
        if(goodsCategory==null)
        {
            return ResultGenerator.genFailResult("未能查询到数据");
        }
        return ResultGenerator.genSuccessResult(goodsCategory);

    }
    //删除
    @RequestMapping(value = "/categories", method = RequestMethod.DELETE)
    @Operation(summary = "批量删除分类信息", description = "批量删除分类信息")
    public Result delete(@RequestBody BatchIdParam batchIdParam, @TokenToAdminUser AdminUserToken adminUser) {
        logger.info("adminUser:{}", adminUser.toString());
        if (batchIdParam == null || batchIdParam.getIds().length < 1) {
            return ResultGenerator.genFailResult("参数异常！");
        }
        if (newBeeMallCategoryService.deleteBatch(batchIdParam.getIds())) {
            return ResultGenerator.genSuccessResult();
        } else {
            return ResultGenerator.genFailResult("删除失败");
        }
    }

}
