package com.dao;

import com.entity.GoodsCategory;
import com.util.PageQueryUtil;
import org.apache.ibatis.annotations.Param;
import java.util.List;
public interface GoodsCategoryMapper {
    int deleteByPrimaryKey(Long categoryId);
    int insert(GoodsCategory record);
    int insertSelective(GoodsCategory record);
    GoodsCategory selectByPrimaryKey(Long categoryId);
    GoodsCategory selectByLevelAndName(@Param("categoryLevel")Byte  categoryLevel, @Param("categoryName") String categoryName);

    int updateByPrimaryKey(GoodsCategory record);
    int updateByPrimaryKeySelective(GoodsCategory record);
    List<GoodsCategory> findGoodsCategoryList(PageQueryUtil pageUtil);
    int getTotalGoodsCategories(PageQueryUtil pageUtil);
    int deleteBatch(Long[] ids);

    List<GoodsCategory>selectByParentIdsAndLevelAndNumber(@Param("parentIds")List<Long>parentIds, @Param("categoryLevel")int categoryLevel, @Param("number")int number);
}
