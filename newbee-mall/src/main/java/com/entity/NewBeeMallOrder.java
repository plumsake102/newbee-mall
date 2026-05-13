package com.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import lombok.Data;
@Data
public class NewBeeMallOrder {
    private Long orderId;
    private String orderNo;
    private Long userId;
    private Integer totalPrice;
    private Byte payStatus;
    private Byte payType;
    private Date payTime;
    private Byte orderStatus;
    private String extraInfo;
    private Byte isDeleted;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    private Date createTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    private Date updateTime;

}
