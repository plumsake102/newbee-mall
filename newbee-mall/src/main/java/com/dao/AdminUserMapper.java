package com.dao;

import com.entity.AdminUser;
import org.apache.ibatis.annotations.Param;

public interface AdminUserMapper {
    int insert(AdminUser record);
    int insertSelective(AdminUser record);
    AdminUser selectByPrimaryKey(Long adminUerId);
    AdminUser login(@Param("userName") String userName, @Param("password") String password);
    int updateByPrimaryKeySelective(AdminUser record);
    int updateByPrimaryKey(AdminUser record);
}
