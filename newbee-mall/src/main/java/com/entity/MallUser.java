package com.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import lombok.Data;

import java.math.BigInteger;
import java.util.Date;

@Data
public class MallUser {
    private Long userId;
    private String nickName;
    private String passwordMd5;
    private String loginName;
    private String introduceSign;
    private Byte isDeleted;
    private Byte lockedFlag;

    @JsonFormat(pattern ="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")

    private Date createTime;

}
