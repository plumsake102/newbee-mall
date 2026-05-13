package com.service;

import com.api.mall.vo.NewBeeMallUserAddressVO;
import com.entity.MallUserAddress;

import java.util.List;

public interface NewBeeMallUserAddressService {
    List<NewBeeMallUserAddressVO>getMyAddress(Long UserId);
    Boolean saveUserAddress(MallUserAddress mallUserAddress);
    Boolean updateMallUserAddress(MallUserAddress mallUserAddress);
    MallUserAddress getMallUserAddressById(Long addressId);
    MallUserAddress getMyDefaultAddressByUserId(Long userId);
    Boolean deleteById(Long addressId);

}
