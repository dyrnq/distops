package com.dyrnq.distops.dso;

import com.dyrnq.distops.model.*;
import com.dyrnq.distops.model.GlobalConfig;
import java.util.*;
import org.noear.solon.annotation.Component;
import org.noear.solon.annotation.Inject;
import org.noear.wood.DbContext;
import org.noear.wood.mapper.BaseMapperWrap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class GlobalConfigMapper extends BaseMapperWrap<GlobalConfig> {
    private static final Logger log = LoggerFactory.getLogger(GlobalConfigMapper.class);

    public GlobalConfigMapper() {
        super(null, GlobalConfig.class, GlobalConfig.TABLE_NAME);
    }

    @Inject
    DbContext dbContext;

    public DbContext db() {
        return this.dbContext;
    }

    // Customize BEGIN
    public GlobalConfig findByName(String name) {
        return this.selectItem(c -> {
            c.whereEq(GlobalConfig.NAME, name);
        });
    }

    public boolean existsByName(String name) {
        Long config = this.selectCount(c -> {
            c.whereEq(GlobalConfig.NAME, name);
        });
        return config != null && config > 0;
    }
    // Customize END
}
