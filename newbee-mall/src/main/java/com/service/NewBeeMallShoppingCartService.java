package com.service;
import com.api.mall.param.SaveCartItemParam;
import com.api.mall.param.UpdateCartItemParam;
import com.api.mall.vo.NewBeeMallShoppingCartItemVO;
import com.entity.NewBeeMallShoppingCartItem;
import com.util.PageQueryUtil;
import com.util.PageResult;

import java.util.List;

public interface NewBeeMallShoppingCartService {
    String saveNewBeeMallCartItem(SaveCartItemParam saveCartItemParam,Long userId);
    String updateNewBeeMallCartItem(UpdateCartItemParam updateCartItemParam,Long userId);
    NewBeeMallShoppingCartItem getNewBeeMallCartItemById(Long newBeeMallShoppingCartItemId);
    Boolean deleteById(Long shoppingCartItemId,Long userId);
    List<NewBeeMallShoppingCartItemVO>getMyShoppingCartItems(Long newBeeMallUserId);
    List<NewBeeMallShoppingCartItemVO>getCartItemsForSettle(List<Long> cartItemIds,Long newBeeMallUserId);
    PageResult getMyShoppingCartItems(PageQueryUtil pageUtil);
}
