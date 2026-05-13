package com.service;

import  com.api.mall.vo.NewBeeMallIndexConfigGoodsVO;
import  com.entity.IndexConfig;
import com.util.PageResult;
import com.util.PageQueryUtil;

import java.util.List;
public interface NewBeeMallIndexConfigService {
    List<NewBeeMallIndexConfigGoodsVO>getConfigGoodsForIndex(int configType,int number);
    PageResult getConfigsPage(PageQueryUtil pageUtil);
    String saveIndexConfig(IndexConfig indexConfig);
    String updateIndexConfig(IndexConfig indexConfig);
    IndexConfig getIndexConfigById(Long id);
    Boolean deleteBatch(Long[] ids);
}
