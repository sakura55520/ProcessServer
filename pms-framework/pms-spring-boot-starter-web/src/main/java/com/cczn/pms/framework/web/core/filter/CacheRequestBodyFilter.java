package com.cczn.pms.framework.web.core.filter;

import com.cczn.pms.framework.common.util.servlet.ServletUtils;
import org.apache.catalina.connector.Request;
import org.apache.catalina.connector.RequestFacade;
import org.apache.tomcat.util.http.MimeHeaders;
import org.springframework.util.ReflectionUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.lang.reflect.Field;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Request Body 缓存 Filter，实现它的可重复读取
 *
 * PMS
 */
public class CacheRequestBodyFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws IOException, ServletException {
        // 如果是登录接口 app会传authorization 导致报密码错误 过滤去除authorization请求头
        if (request.getRequestURI().contains("/login")){
            reduceRequestHeader(request);
        }
        filterChain.doFilter(new CacheRequestBodyWrapper(request), response);
    }

    /**
     * 删除请求头中的参数
     */
    private void reduceRequestHeader(HttpServletRequest request){
        // 从 RequestFacade 中获取 org.apache.catalina.connector.Request
        Field connectorField = ReflectionUtils.findField(RequestFacade.class, "request", Request.class);
        connectorField.setAccessible(true);
        Request connectorRequest = null;
        try {
            connectorRequest = (Request) connectorField.get(request);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
        // 从 org.apache.catalina.connector.Request 中获取 org.apache.coyote.Request
        Field coyoteField = ReflectionUtils.findField(Request.class, "coyoteRequest", org.apache.coyote.Request.class);
        coyoteField.setAccessible(true);
        org.apache.coyote.Request coyoteRequest = null;
        try {
            coyoteRequest = (org.apache.coyote.Request) coyoteField.get(connectorRequest);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }

        // 从 org.apache.coyote.Request 中获取 MimeHeaders
        Field mimeHeadersField =  ReflectionUtils.findField(org.apache.coyote.Request.class, "headers", MimeHeaders.class);
        mimeHeadersField.setAccessible(true);
        MimeHeaders mimeHeaders = null;
        try {
            mimeHeaders = (MimeHeaders) mimeHeadersField.get(coyoteRequest);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
        // 删除请求头参数
        mimeHeaders.removeHeader("Authorization");
    }
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        // 只处理 json 请求内容
        return !ServletUtils.isJsonRequest(request);
    }

}
