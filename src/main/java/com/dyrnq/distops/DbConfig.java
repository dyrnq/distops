package com.dyrnq.distops;

import cn.hutool.json.JSONUtil;
import javax.sql.DataSource;
import org.noear.solon.annotation.Bean;
import org.noear.solon.annotation.Configuration;
import org.noear.wood.DbContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Configuration
public class DbConfig {
    private static final Logger log = LoggerFactory.getLogger(DbConfig.class);

    @Bean(autoInject = true)
    public DbContext dbContext(DataSource dataSource) {
        log.debug(JSONUtil.toJsonPrettyStr(dataSource));
        return new DbContext(dataSource);
    }
}
