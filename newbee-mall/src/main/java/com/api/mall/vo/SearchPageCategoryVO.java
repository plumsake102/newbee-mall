package com.api.mall.vo;

import com.entity.GoodsCategory;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.util.List;

/**
 * 搜索页面分类数据VO
 */
@Schema(name = "搜索页面分类数据")
public class SearchPageCategoryVO implements Serializable {
    
    @Schema(name = "第一级分类名称")
    private String firstLevelCategoryName;

    @Schema(name = "第二级分类列表")
    private List<GoodsCategory> secondLevelCategoryList;

    @Schema(name = "第二级分类名称")
    private String secondLevelCategoryName;

    @Schema(name = "第三级分类列表")
    private List<GoodsCategory> thirdLevelCategoryList;

    @Schema(name = "当前选中分类名称")
    private String currentCategoryName;

    public String getFirstLevelCategoryName() {
        return firstLevelCategoryName;
    }

    public void setFirstLevelCategoryName(String firstLevelCategoryName) {
        this.firstLevelCategoryName = firstLevelCategoryName;
    }

    public List<GoodsCategory> getSecondLevelCategoryList() {
        return secondLevelCategoryList;
    }

    public void setSecondLevelCategoryList(List<GoodsCategory> secondLevelCategoryList) {
        this.secondLevelCategoryList = secondLevelCategoryList;
    }

    public String getSecondLevelCategoryName() {
        return secondLevelCategoryName;
    }

    public void setSecondLevelCategoryName(String secondLevelCategoryName) {
        this.secondLevelCategoryName = secondLevelCategoryName;
    }

    public List<GoodsCategory> getThirdLevelCategoryList() {
        return thirdLevelCategoryList;
    }

    public void setThirdLevelCategoryList(List<GoodsCategory> thirdLevelCategoryList) {
        this.thirdLevelCategoryList = thirdLevelCategoryList;
    }

    public String getCurrentCategoryName() {
        return currentCategoryName;
    }

    public void setCurrentCategoryName(String currentCategoryName) {
        this.currentCategoryName = currentCategoryName;
    }
}