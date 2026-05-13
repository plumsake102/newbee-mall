package com.service;

import com.api.mall.vo.NewBeeMallIndexCarouselVO;
import com.util.PageQueryUtil;
import com.entity.Carousel;
import com.util.PageResult;

import java.util.List;
public interface NewBeeMallCarouselService {
    //返回固定数量的轮播图对象（首页调用）
    List<NewBeeMallIndexCarouselVO> getCarouselForIndex(int number);
    //后台分页
    PageResult getCarouselPage(PageQueryUtil pageUtil);
    String saveCarousel(Carousel carousel);
    String updateCarousel(Carousel carousel);
    Carousel getCarouselById(Integer id);
    Boolean deleteBatch(Long[] ids);
}
