package com.zabbix.reports.config;

import org.springframework.retry.RetryCallback;
import org.springframework.retry.RetryContext;
import org.springframework.retry.listener.RetryListenerSupport;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RetryListener extends RetryListenerSupport {
    private static Logger logger = LoggerFactory.getLogger(RetryListener.class);
    @Override
    public <T, E extends Throwable> void close(RetryContext context,
                                               RetryCallback<T, E> callback, Throwable throwable) {
        logger.info("RetryListener::close");
        super.close(context, callback, throwable);
    }

    @Override
    public <T, E extends Throwable> void onError(RetryContext context,
                                                 RetryCallback<T, E> callback, Throwable throwable) {
        logger.info("RetryListener:onError");
        super.onError(context, callback, throwable);
    }

    @Override
    public <T, E extends Throwable> boolean open(RetryContext context,
                                                 RetryCallback<T, E> callback) {
        logger.info("RetryListener:open");
        return super.open(context, callback);
    }
}
