package com.api.admin;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import com.api.admin.param.BatchIdParam;
import com.api.admin.param.CarouselAddParam;
import com.api.admin.param.CarouselEditParam;
import com.common.ServiceResultEnum;
import com.config.annotation.TokenToAdminUser;
import com.entity.AdminUserToken;
import com.entity.Carousel;
import com.service.NewBeeMallCarouselService;
import com.util.BeanUtil;
import com.util.PageQueryUtil;
import com.util.Result;
import com.util.ResultGenerator;
import org.apache.ibatis.annotations.Param;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;


import java.util.HashMap;
import java.util.Map;


@RestController
@Tag( name= "v1",description = "8-1后台管理系统轮播图模块接口")
@RequestMapping("/manage-api/v1")
public class NewBeeAdminCarouselAPI {
    private static final Logger logger=LoggerFactory.getLogger(NewBeeAdminCarouselAPI.class);

    @Resource
    NewBeeMallCarouselService newBeeMallCarouselService;


    //列表
    @RequestMapping(value = "/carousels",method = RequestMethod.GET)
    @Operation( summary = "轮播图列表",description = "轮播图列表")
    public Result list(@RequestParam(required = false) @Param(value = "页码") Integer pageNumber,
                       @RequestParam(required = false) @Param(value="每页条数") Integer pageSize,
                       @TokenToAdminUser AdminUserToken adminUser){
        if(pageNumber<=0||pageNumber<1||pageSize==null||pageSize<10){
            return ResultGenerator.genFailResult("分页参数异常");
        }
        Map params=new HashMap(4);
        params.put("page",pageNumber);
        params.put("pageSize",pageSize);
        PageQueryUtil pageUtil=new PageQueryUtil(params);
        return ResultGenerator.genSuccessResult(newBeeMallCarouselService.getCarouselPage(pageUtil));
    }

    //添加
    @RequestMapping(value = "/caousels",method = RequestMethod.POST)
    @Operation(summary = "新增轮播图",description = "新增轮播图")
    public Result save(@RequestBody @Valid CarouselAddParam carouselAddParam, @TokenToAdminUser AdminUserToken adminUser)
    {
        logger.info("adminUser:{}",adminUser.toString());
        Carousel carousel=new Carousel();
        BeanUtil.copyProperties(carouselAddParam,carousel);
        String result=newBeeMallCarouselService.saveCarousel(carousel);
        if(ServiceResultEnum.SUCCESS.getResult().equals(result))
        {
            return ResultGenerator.genSuccessResult();
        }
        else
        {
            return ResultGenerator.genFailResult(result);
        }
    }

    //修改
    @RequestMapping(value = "/carousels",method = RequestMethod.PUT)
    @Operation(summary = "修改轮播图信息",description = "修改轮播图信息")
    public Result udpate(@RequestBody CarouselEditParam carouselEditParam,@TokenToAdminUser AdminUserToken adminUser)
    {
        logger.info("adminUser:{}",adminUser.toString());
        Carousel carousel=new Carousel();
        BeanUtil.copyProperties(carouselEditParam,carousel);
        String result=newBeeMallCarouselService.updateCarousel(carousel);
        if(ServiceResultEnum.SUCCESS.getResult().equals(result))
        {
            return ResultGenerator.genSuccessResult();
        }
        else
        {
            return ResultGenerator.genFailResult(result);
        }
    }

    //详情
    @RequestMapping(value = "/carousels/{id}",method =RequestMethod.GET)
    @Operation(summary = "获取单轮播图信息",description = "根据id查询")
    public Result info(@PathVariable("id")Integer id,@TokenToAdminUser AdminUserToken adminUser)
    {
        logger.info("adminUser:{}",adminUser.toString());
        Carousel carousel=newBeeMallCarouselService.getCarouselById(id);
        if(carousel==null)
        {
            return ResultGenerator.genFailResult(ServiceResultEnum.DATA_NOT_EXIST.getResult());

        }
        return ResultGenerator.genSuccessResult(carousel);
    }

    //删除
    @RequestMapping(value = "/carousels",method = RequestMethod.DELETE)
    @Operation(summary = "批量删除轮播图信息",description = "批量删除轮播图信息")
    public Result delete(@RequestBody BatchIdParam batchIdParam,@TokenToAdminUser AdminUserToken adminUser)
    {
        logger.info("adminUser:{}",adminUser.toString());
        if(batchIdParam==null||batchIdParam.getIds().length<1)
        {
            return ResultGenerator.genFailResult("参数异常");
        }
        if(newBeeMallCarouselService.deleteBatch(batchIdParam.getIds()))
        {
            return ResultGenerator.genSuccessResult();
        }
        else
        {
            return ResultGenerator.genFailResult("删除失败");
        }
    }




}
