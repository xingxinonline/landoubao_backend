package com.landoubao.api.config;

import org.apache.ibatis.logging.Log;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CustomSqlLogger implements Log {
    private final Logger logger;

    public CustomSqlLogger(String clazz) {
        this.logger = LoggerFactory.getLogger(clazz);
    }

    public CustomSqlLogger() {
        this.logger = LoggerFactory.getLogger(CustomSqlLogger.class);
    }

    @Override
    public boolean isDebugEnabled() {
        return logger.isDebugEnabled();
    }

    @Override
    public boolean isTraceEnabled() {
        return logger.isTraceEnabled();
    }

    @Override
    public void error(String s, Throwable e) {
        logger.error(s, e);
    }

    @Override
    public void error(String s) {
        logger.error(s);
    }

    @Override
    public void debug(String s) {
        if (isDebugEnabled()) {
            logger.debug("SQL Debug: {}", s); // 确保日志输出
        }
    }

    @Override
    public void trace(String s) {
        if (isTraceEnabled()) {
            logger.trace("SQL Trace: {}", s);
        }
    }

    @Override
    public void warn(String s) {
        logger.warn(s);
    }
}