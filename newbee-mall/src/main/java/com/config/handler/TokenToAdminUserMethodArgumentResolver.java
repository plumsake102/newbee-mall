package com.config.handler;
import com.common.Constants;
import com.common.NewBeeMallException;
import com.common.ServiceResultEnum;
import com.config.annotation.TokenToAdminUser;
import com.config.annotation.TokenToMallUser;
import com.dao.NewBeeMallAdminUserTokenMapper;
import com.entity.AdminUserToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.MethodParameter;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

@Component
public class TokenToAdminUserMethodArgumentResolver implements  HandlerMethodArgumentResolver{
    @Autowired
    private NewBeeMallAdminUserTokenMapper newBeeMallAdminUserTokenMapper;

    public TokenToAdminUserMethodArgumentResolver(){

    }

    public boolean supportsParameter(MethodParameter parameter){
        if(parameter.hasParameterAnnotation(TokenToMallUser.class))
        {
            return true;
        }
        return false;
    }
    public Object resolveArgument(MethodParameter parameter, ModelAndViewContainer mavContainer, NativeWebRequest webRequest, WebDataBinderFactory binderFactory) {
        if (parameter.getParameterAnnotation(TokenToAdminUser.class) instanceof TokenToAdminUser) {
            String token = webRequest.getHeader("token");
            if (null != token && !"".equals(token) && token.length() == Constants.TOKEN_LENGTH) {
                AdminUserToken adminUserToken = newBeeMallAdminUserTokenMapper.selectByToken(token);
                if (adminUserToken == null) {
                    NewBeeMallException.fail(ServiceResultEnum.ADMIN_NOT_LOGIN_ERROR.getResult());
                } else if (adminUserToken.getExpireTime().getTime() <= System.currentTimeMillis()) {
                    NewBeeMallException.fail(ServiceResultEnum.ADMIN_TOKEN_EXPIRE_ERROR.getResult());
                }
                return adminUserToken;
            } else {
                NewBeeMallException.fail(ServiceResultEnum.ADMIN_NOT_LOGIN_ERROR.getResult());
            }
        }
        return null;
    }


}
