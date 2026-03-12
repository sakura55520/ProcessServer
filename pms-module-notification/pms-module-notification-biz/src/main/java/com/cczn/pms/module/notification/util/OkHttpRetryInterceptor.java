package com.cczn.pms.module.notification.util;

import lombok.extern.slf4j.Slf4j;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

/**
 * @Description okhttp自定义重试拦截器
 * @Author wupeng
 * @Date 2023/12/11 15:24
 **/
@Slf4j
public class OkHttpRetryInterceptor implements Interceptor {


    /**
     * 最大重试次数
     */
    private final int maxRetry;

    public OkHttpRetryInterceptor(int maxRetry) {
        this.maxRetry = maxRetry;
    }

    @Override
    public Response intercept(Chain chain) {
        return retry(chain, 0);
    }

    private Response retry(Chain chain, int retryCet) {
        Request request = chain.request();
        Response response;
        try {
            response = chain.proceed(request);
        } catch (Exception e) {
            if (maxRetry > retryCet) {
                return retry(chain, retryCet + 1);
            }
            log.error("==> 请求接口【{}】第{}次重试失败，异常信息：{}", request.url(), retryCet, e.getMessage());
            try {
                TimeUnit.SECONDS.sleep(30);
            } catch (InterruptedException ex) {
                throw new RuntimeException(ex);
            }
            return new Response.Builder().build();
        }
        return response;
    }
}
