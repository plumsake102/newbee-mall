package com.service;
import  com.entity.NewBeeMallGoods;
import com.service.NewBeeMallGoodsService;
import com.util.PageResult;
import com.util.PageQueryUtil;

import java.util.List;
public interface NewBeeMallGoodsService {
    PageResult getNewBeeMallGoodsPage(PageQueryUtil pageUtil);
    String saveNewBeeMallGoods(NewBeeMallGoods goods);
    void batchSaveNewBeeMallGoods(List<NewBeeMallGoods> newBeeMallGoodsList);
    String updateNewBeeMallGoods(NewBeeMallGoods goods);
    Boolean batchUpdateSellStatus(Long[] ids,int sellStatus);
    NewBeeMallGoods getNewBeeMallGoodsById(Long id);
    PageResult searchNewBeeMallGoods(PageQueryUtil pageUtil);
}
