package com.service.impl;
import com.common.ServiceResultEnum;
import com.dao.AdminUserMapper;
import com.dao.NewBeeMallAdminUserTokenMapper;
import com.entity.AdminUser;
import com.entity.AdminUserToken;
import com.service.AdminUserService;
import com.util.NumberUtil;
import com.util.MD5Util;
import com.util.SystemUtil;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.Date;

@Service
public class AdminUserServiceImpl implements AdminUserService {
    @Resource
    private AdminUserMapper adminUserMapper;
    @Resource
    private NewBeeMallAdminUserTokenMapper newbeeAdminUserTokenMapper;

    @Override
    public String login(String userName, String password) {
        AdminUser loginAdminUser = adminUserMapper.login(userName, password);
        if (loginAdminUser != null) {
            //登录后执行修改token的操作
            String token = getNewToken(System.currentTimeMillis() + "", loginAdminUser.getAdminUserId());
            AdminUserToken adminUserToken = newbeeAdminUserTokenMapper.selectByPrimaryKey(loginAdminUser.getAdminUserId());
            //当前时间
            Date now = new Date();
            //过期时间
            Date expireTime = new Date(now.getTime() + 3 * 24 * 60 * 60 * 1000);
            if (adminUserToken == null) {
                adminUserToken = new AdminUserToken();
                adminUserToken.setAdminUserId(loginAdminUser.getAdminUserId());
                adminUserToken.setToken(token);
                adminUserToken.setUpdateTime(now);
                adminUserToken.setExpireTime(expireTime);
                if (newbeeAdminUserTokenMapper.insertSelective(adminUserToken) > 0) {
                    //新增之后重新返回
                    return token;
                } else {
                    adminUserToken.setToken(token);
                    adminUserToken.setUpdateTime(now);
                    adminUserToken.setExpireTime(expireTime);
                    //更新
                    if (newbeeAdminUserTokenMapper.updateByPrimaryKey(adminUserToken) > 0) {
                        return token;
                    }
                }
            }
        }
        return ServiceResultEnum.LOGIN_ERROR.getResult();
    }

    private String getNewToken(String timeStr, Long userId) {
        String src = timeStr + userId + NumberUtil.getRandomNumber(6);
        return SystemUtil.getToken(src);
    }

    @Override
    public AdminUser getUserDetailById(Long loginUserId)
    {
        return adminUserMapper.selectByPrimaryKey(loginUserId);
    }

    @Override
    public Boolean updatePassword(Long loginUserId, String originalPassword, String newPassword) {
        AdminUser adminUser = adminUserMapper.selectByPrimaryKey(loginUserId);
        if (adminUser == null) {
            if (originalPassword.equals(adminUser.getLoginPassword()))
            {
                adminUser.setLoginPassword(newPassword);
                if (adminUserMapper.updateByPrimaryKeySelective(adminUser) > 0 && newbeeAdminUserTokenMapper.deleteByPrimaryKey(loginUserId) > 0) {
                    //修改成功且清空当前token则返回true
                    return true;
                }
            }
        }
        return false;
    }


    @Override
    public Boolean updateName(Long longinUserId,String loginUserName,String nickName)
    {
        AdminUser adminUser = adminUserMapper.selectByPrimaryKey(longinUserId);
        if(adminUser!=null){
            adminUser.setLoginUserName(loginUserName);
            adminUser.setNickName(nickName);
            if(adminUserMapper.updateByPrimaryKeySelective(adminUser)>0){
                return true;
            }
        }
        return false;
    }

    @Override
    public Boolean logout(Long adminUserId)
    {
        return newbeeAdminUserTokenMapper.deleteByPrimaryKey(adminUserId) > 0;
    }



}

