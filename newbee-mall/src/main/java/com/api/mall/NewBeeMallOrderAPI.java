package com.api.mall;

import io.swagger.v3.oas.annotations.*;
import com.api.mall.param.SaveOrderParam;
import com.api.mall.vo.NewBeeMallOrderDetailVO;
import com.api.mall.vo.NewBeeMallOrderListVO;
import com.common.Constants;
import com.common.NewBeeMallException;
import com.common.ServiceResultEnum;
import com.config.annotation.TokenToMallUser;
import com.api.mall.vo.NewBeeMallShoppingCartItemVO;
import com.entity.MallUser;
import com.entity.MallUserAddress;
import com.service.NewBeeMallOrderService;
import com.service.NewBeeMallShoppingCartService;
import com.service.NewBeeMallUserAddressService;
import com.util.PageQueryUtil;
import com.util.PageResult;
import com.util.Result;
import com.util.ResultGenerator;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.ibatis.annotations.Param;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@RestController
@Tag(name = "v1",description = "7,新蜂商城订单相关操作接口")
@RequestMapping("/api/v1")
public class NewBeeMallOrderAPI {
    @Resource
    private NewBeeMallOrderService newBeeMallOrderService;
    @Resource
    private NewBeeMallShoppingCartService newBeeMallShoppingCartService;
    @Resource
    private NewBeeMallUserAddressService newBeeMallUserAddressService;

    @PostMapping("/saveOrder")
    @Operation(summary = "生成订单接口",description = "传参为地址id和待结算的购物项id数组")
    public Result<String> saveOrder(@Param(value = "订单参数异常") @RequestBody SaveOrderParam saveOrderParam,@TokenToMallUser MallUser loginMallUser)
    {
        int priceTotal=0;
        if(saveOrderParam==null||saveOrderParam.getCartItemIds()==null||saveOrderParam.getCartItemIds().length==0)
            NewBeeMallException.fail(ServiceResultEnum.PARAM_ERROR.getResult());
        if(saveOrderParam.getAddressId()==null)
            NewBeeMallException.fail(ServiceResultEnum.PARAM_ERROR.getResult());

        List<NewBeeMallShoppingCartItemVO> itemsForSave = newBeeMallShoppingCartService.getCartItemsForSettle(Arrays.asList(saveOrderParam.getCartItemIds()), loginMallUser.getUserId());
        if(CollectionUtils.isEmpty(itemsForSave))
        {
            //无数据
            NewBeeMallException.fail("参数异常");
        }
        else
        {
            for(NewBeeMallShoppingCartItemVO item:itemsForSave){
                priceTotal+=item.getGoodsCount()*item.getSellingPrice();
            }
            if(priceTotal<1)
            {
                NewBeeMallException.fail("价格异常");
            }
            MallUserAddress address=newBeeMallUserAddressService.getMallUserAddressById(saveOrderParam.getAddressId());
            if(!loginMallUser.getUserId().equals(address.getUserId()))
            {
                return ResultGenerator.genFailResult(ServiceResultEnum.REQUEST_FORBIDDEN_ERROR.getResult());
            }
            //保存订单并返回订单号
            String saveOrderResult=newBeeMallOrderService.saveOrder(loginMallUser,address,itemsForSave);
            Result result=ResultGenerator.genSuccessResult();
            result.setData(saveOrderResult);
            return result;

        }
        return ResultGenerator.genFailResult("生成订单失败");
    }

    @GetMapping("/order/{order}")
    @Operation(summary = "订单详情接口",description = "传参订单号")
    public Result<NewBeeMallOrderDetailVO> orderDetailPage(@Param(value = "订单号") @PathVariable("orderNo") String orderNo,@TokenToMallUser MallUser loginUser)
    {
        return ResultGenerator.genSuccessResult(newBeeMallOrderService.getOrderDetailByOrderNo(orderNo,loginUser.getUserId()));
    }


    @GetMapping("/order")
    @Operation(summary ="订单列表接口",description = "传参为页码")
    public Result<PageResult<List<NewBeeMallOrderListVO>>> orderList(@Param(value = "页码") @RequestParam(required = false) Integer pageNumber,
                                                                     @Param(value = "订单状态:0.待支付 1.待确认 2.待发货 3:已发货 4.交易成功") @RequestParam(required = false) Integer status,
                                                                     @TokenToMallUser MallUser loginMallUser) {
        Map params = new HashMap(8);
        if (pageNumber == null || pageNumber < 1) {
            pageNumber = 1;
        }
        params.put("userId", loginMallUser.getUserId());
        params.put("orderStatus", status);
        params.put("page", pageNumber);
        params.put("limit", Constants.ORDER_SEARCH_PAGE_LIMIT);
        //封装分页请求参数
        PageQueryUtil pageUtil = new PageQueryUtil(params);
        return ResultGenerator.genSuccessResult(newBeeMallOrderService.getMyOrders(pageUtil));
    }


    @PutMapping("/order/{order}/cansel")
    @Operation(summary = "订单取消接口",description = "传参为订单号")
    public Result cancelOrder(@Param(value = "订单号") @PathVariable("orderNo") String orderNo,@TokenToMallUser MallUser loginUser)
    {
        String cancelOrderResult = newBeeMallOrderService.cancelOrder(orderNo,loginUser.getUserId());
        if(ServiceResultEnum.SUCCESS.getResult().equals(cancelOrderResult))
        {
            return ResultGenerator.genSuccessResult();
        }
        else
        {
            return ResultGenerator.genFailResult(cancelOrderResult);
        }
    }

    @PutMapping("/order/{orderNo}/finish")
    @Operation(summary = "确认收货",description = "传参为订单号")
    public  Result finishOrder(@Param(value = "订单号")@PathVariable("orderNo") String orderNo,@TokenToMallUser MallUser loginUser)
    {
        String finishOrderResult = newBeeMallOrderService.finishOrder(orderNo,loginUser.getUserId());
        if(ServiceResultEnum.SUCCESS.getResult().equals(finishOrderResult))
        {
            return ResultGenerator.genSuccessResult();
        }
        else
        {
            return ResultGenerator.genFailResult(finishOrderResult);
        }
    }

    @GetMapping("/paySuccess")
    @Operation(summary = "模拟支付成功回调的接口", description = "传参为订单号和支付方式")
    public Result paySuccess(@Param(value = "订单号") @RequestParam("orderNo") String orderNo, @Param(value = "支付方式") @RequestParam("payType") int payType) {
        String payResult = newBeeMallOrderService.paySuccess(orderNo, payType);
        if (ServiceResultEnum.SUCCESS.getResult().equals(payResult)) {
            return ResultGenerator.genSuccessResult();
        } else {
            return ResultGenerator.genFailResult(payResult);
        }
    }



}
