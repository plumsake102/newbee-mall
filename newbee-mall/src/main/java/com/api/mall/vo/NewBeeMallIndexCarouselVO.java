package com.api.mall.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
public class NewBeeMallIndexCarouselVO implements Serializable{
    @Schema(name = "轮播图图片地址")
    private String carouselUrl;
    @Schema(name = "轮播图点击过后跳转地址")
    private String redirectUrl;
}
