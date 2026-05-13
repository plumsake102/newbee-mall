package com.api.admin;
import io.swagger.v3.oas.annotations.*;
import com.api.admin.param.BatchIdParam;
import com.api.mall.vo.NewBeeMallOrderDetailVO;
import com.common.ServiceResultEnum;
import com.config.annotation.TokenToAdminUser;
import com.entity.AdminUserToken;
import com.service.NewBeeMallOrderService;
import com.util.PageQueryUtil;
import com.util.Result;
import com.util.ResultGenerator;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.ibatis.annotations.Param;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.util.HashMap;
import java.util.Map;


@RestController
@Tag(name = "v1",description = "8-5.后台管理系统订单模块接口")
@RequestMapping("/manage-api/v1")
public class NewBeeAdminOrderAPI {
    private static final Logger logger = LoggerFactory.getLogger(NewBeeAdminOrderAPI.class);
    @Resource
    private NewBeeMallOrderService newBeeMallOrderService;
    //列表
    @RequestMapping(value = "/orders",method = RequestMethod.GET)
    @Operation(summary = "订单列表",description = "可根据订单号和订单状态筛选")
    public Result list(@RequestParam(required = false) @Param(value = "页码") Integer pageNumber,
                       @RequestParam(required = false) @Param(value = "每页条数") Integer pageSize,
                       @RequestParam(required = false) @Param(value = "订单号") String orderNo,
                       @RequestParam(required = false) @Param(value = "订单状态") Integer orderStatus,@TokenToAdminUser AdminUserToken adminUser)
    {
        logger.info("adminUser:{}",adminUser.toString());
        if(pageNumber==null|| pageNumber<1||pageSize==null||pageSize<1){
            return ResultGenerator.genFailResult("分页参数异常");
        }
        Map params=new HashMap(0);
        params.put("page",pageNumber);
        params.put("pageSize",pageSize);
        if(StringUtils.hasText(orderNo) )
        {
            params.put("orderNo",orderNo);
        }
        if(orderStatus!=null)
        {
            params.put("orderStatus",orderStatus);
        }
        PageQueryUtil pageUtil=new PageQueryUtil(params);
        return ResultGenerator.genSuccessResult(newBeeMallOrderService.getNewBeeMallOrdersPage(pageUtil));


    }


    @GetMapping("/orders/{orderId}")
    @Operation(summary = "订单详情接口", description = "传参为订单号")
    public Result<NewBeeMallOrderDetailVO> orderDetailPage(@Param(value = "订单号") @PathVariable("orderId") Long orderId, @TokenToAdminUser AdminUserToken adminUser) {
        logger.info("adminUser:{}", adminUser.toString());
        return ResultGenerator.genSuccessResult(newBeeMallOrderService.getOrderDetailByOrderId(orderId));
    }

    /**
     * 配货
     */
    @RequestMapping(value = "/orders/checkDone", method = RequestMethod.PUT)
    @Operation(summary = "修改订单状态为配货成功", description = "批量修改")
    public Result checkDone(@RequestBody BatchIdParam batchIdParam, @TokenToAdminUser AdminUserToken adminUser) {
        logger.info("adminUser:{}", adminUser.toString());
        if (batchIdParam==null||batchIdParam.getIds().length < 1) {
            return ResultGenerator.genFailResult("参数异常！");
        }
        String result = newBeeMallOrderService.checkDone(batchIdParam.getIds());
        if (ServiceResultEnum.SUCCESS.getResult().equals(result)) {
            return ResultGenerator.genSuccessResult();
        } else {
            return ResultGenerator.genFailResult(result);
        }
    }

    /**
     * 出库
     */
    @RequestMapping(value = "/orders/checkOut", method = RequestMethod.PUT)
    @Operation(summary = "修改订单状态为已出库", description = "批量修改")
    public Result checkOut(@RequestBody BatchIdParam batchIdParam, @TokenToAdminUser AdminUserToken adminUser) {
        logger.info("adminUser:{}", adminUser.toString());
        if (batchIdParam==null||batchIdParam.getIds().length < 1) {
            return ResultGenerator.genFailResult("参数异常！");
        }
        String result = newBeeMallOrderService.checkOut(batchIdParam.getIds());
        if (ServiceResultEnum.SUCCESS.getResult().equals(result)) {
            return ResultGenerator.genSuccessResult();
        } else {
            return ResultGenerator.genFailResult(result);
        }
    }

    /**
     * 关闭订单
     */
    @RequestMapping(value = "/orders/close", method = RequestMethod.PUT)
    @Operation(summary = "修改订单状态为商家关闭", description = "批量修改")
    public Result closeOrder(@RequestBody BatchIdParam batchIdParam, @TokenToAdminUser AdminUserToken adminUser) {
        logger.info("adminUser:{}", adminUser.toString());
        if (batchIdParam==null||batchIdParam.getIds().length < 1) {
            return ResultGenerator.genFailResult("参数异常！");
        }
        String result = newBeeMallOrderService.closeOrder(batchIdParam.getIds());
        if (ServiceResultEnum.SUCCESS.getResult().equals(result)) {
            return ResultGenerator.genSuccessResult();
        } else {
            return ResultGenerator.genFailResult(result);
        }
    }
}
