package com.hxl.interceptor;

import com.hxl.utils.JWTUtils;
import io.micrometer.common.util.StringUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/*
  拦截器：
    拦截器首先会执行preHandle代码
      返回false：postHandle、afterCompletion 乃至 Controller 层及以后的代码都不执行
      返回true：先走Controller层及以后的代码，然后回来执行postHandle、最后执行afterCompletion
    postHandle 和 afterCompletion 区别
      postHandle: 存在多个拦截器时，只要有一个拦截器中的preHandle返回false，所有的拦截器中的postHandle都不执行
      afterCompletion：存在多个拦截器时，afterCompletion执行与否，只受当前拦截器中的preHandle结果控制，true则执行
 */
@Component
@Slf4j
public class LoginInterceptor implements HandlerInterceptor {
    @Autowired
    private JWTUtils jwtUtils;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        log.info("LoginInterceptor的preHandle执行了");
        String token = request.getHeader("token");
        if (StringUtils.isBlank(token)) {
            response.setStatus(401);
            return false;
        }
        try {
            jwtUtils.parseToken(token);
        } catch (Exception e) {
            response.setStatus(401);
            return false;
        }
        return true;
    }
}
