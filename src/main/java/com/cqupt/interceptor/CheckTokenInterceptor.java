package com.cqupt.interceptor;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * @Author Esther
 * @Date $2025/6/19 $14:30
 * @Version 1.0
 * @注释
 */

@Component
public class CheckTokenInterceptor  implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        // 放行预检请求，如果是options就直接方向
        if (request.getMethod().equalsIgnoreCase("options")) {
            return true;
        }

        // 图片的静态资源也不用拦截
        if (request.getRequestURL().toString().contains("/images")) {
            return true;
        }

        // 获取token
        String token = request.getHeader("token");
        if (token == null) {
            throw new RuntimeException("token为空，请登录");
        }else {
            // 检查token的有效性、时效性、正确性
            JwtParser parser = Jwts.parser();
            // 解析token，这个token必须和key所产生的token是一致的
            parser.setSigningKey("cqupt123456");
            // 验证token是否正确
            Jws<Claims> claimsJws = parser.parseClaimsJws(token);
        }

        return true;
    }


}
