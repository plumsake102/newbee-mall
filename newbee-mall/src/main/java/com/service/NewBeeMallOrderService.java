package com.service;

import com.api.mall.vo.NewBeeMallOrderDetailVO;
import com.api.mall.vo.NewBeeMallOrderItemVO;
import com.api.mall.vo.NewBeeMallShoppingCartItemVO;
import com.entity.MallUser;
import com.entity.MallUserAddress;
import com.entity.NewBeeMallOrder;
import com.entity.NewBeeMallOrderItem;
import com.util.PageQueryUtil;
import com.util.PageResult;

import java.util.List;
public interface NewBeeMallOrderService {
    NewBeeMallOrderDetailVO getOrderDetailByOrderId(Long orderId);
    NewBeeMallOrderDetailVO getOrderDetailByOrderNo(String orderNo,Long userId);
    PageResult getMyOrders(PageQueryUtil pageUtil);
    String cancelOrder(String orderNo,Long userId);

    String finishOrder(String orderNo,Long userId);
    String paySuccess(String orderNo,int payType);
    String saveOrder(MallUser loginMallUser,MallUserAddress address, List<NewBeeMallShoppingCartItemVO> itemsForSave);
    PageResult getNewBeeMallOrdersPage(PageQueryUtil pageUtil);
    String updateOrderInfo(NewBeeMallOrder newBeeMallOrder);
    String checkDone(Long[] ids);
    String checkOut(Long[] ids);
    String closeOrder(Long[] ids);
    List<NewBeeMallOrderItemVO> getOrderItems(Long orderId);
}
