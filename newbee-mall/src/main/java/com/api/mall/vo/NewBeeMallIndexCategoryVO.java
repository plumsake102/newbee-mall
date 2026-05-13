package com.api.mall.vo;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.List;
@Data
public class NewBeeMallIndexCategoryVO implements Serializable{
    @Schema(name = "当前一级分类id")
    private Long categoryId;
    @Schema(name = "当前分类级别")
    private Byte categoryLevel;
    @Schema(name = "当前一级分类名称")
    private String categoryName;
    @Schema(name = "二级分类列表")
    private List<SecondLevelCategoryVO> secondLevelCategoryVOS;
}
