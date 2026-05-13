package com.service;
import com.api.mall.param.MallUserUpdateParam;
import com.util.PageQueryUtil;
import com.util.PageResult;
public interface NewBeeMallUserService {
    String register(String loginName, String password);
    String login(String loginName, String passwordMD5);
    Boolean updateUserInfo(MallUserUpdateParam mallUser, Long userId);
    Boolean logout(Long userId);
    Boolean lockUsers(Long[] ids, int lockStatus);
    PageResult getNewBeeMallUsersPage(PageQueryUtil pageUtil);

}
