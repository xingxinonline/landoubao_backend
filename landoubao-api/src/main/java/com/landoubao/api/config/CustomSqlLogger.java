package com.landoubao.api.config;

import org.apache.ibatis.logging.Log;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.apache.ibatis.logging.Log;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CustomSqlLogger implements Log {
    private final Logger logger;

    // 添加带 String 参数的构造函数
    public CustomSqlLogger(String clazz) {
        this.logger = LoggerFactory.getLogger(clazz);
    }

    // 无参构造函数（可选，但建议保留以兼容性）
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
        logger.debug("SQL: {}", s);
    }

    @Override
    public void trace(String s) {
        logger.trace(s);
    }

    @Override
    public void warn(String s) {
        logger.warn(s);
    }
}