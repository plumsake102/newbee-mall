package com.api.mall.vo;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Data
public class NewBeeMallOrderDetailVO implements Serializable{
    @Schema(name = "订单号")
    private String orderNo;

    @Schema(name = "订单价格")
    private Integer totalPrice;

    @Schema(name = "订单支付状态码")
    private Byte payStatus;

    @Schema(name = "订单支付方式")
    private Byte payType;

    @Schema(name = "订单支付方式")
    private String payTypeString;

    @Schema(name = "订单支付时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date payTime;

    @Schema(name = "订单状态码")
    private Byte orderStatus;

    @Schema(name = "订单状态")
    private String orderStatusString;

    @Schema(name = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @Schema(name = "订单项列表")
    private List<NewBeeMallOrderItemVO> newBeeMallOrderItemVOS;
}
