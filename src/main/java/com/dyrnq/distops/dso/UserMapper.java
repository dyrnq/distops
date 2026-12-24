package com.dyrnq.distops.dso;

import com.dyrnq.distops.model.*;
import com.dyrnq.distops.model.User;
import java.util.*;
import org.noear.solon.annotation.Component;
import org.noear.solon.annotation.Inject;
import org.noear.wood.DbContext;
import org.noear.wood.mapper.BaseMapperWrap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class UserMapper extends BaseMapperWrap<User> {
    private static final Logger log = LoggerFactory.getLogger(UserMapper.class);

    public UserMapper() {
        super(null, User.class, User.TABLE_NAME);
    }

    @Inject
    DbContext dbContext;

    public DbContext db() {
        return this.dbContext;
    }

    // Customize BEGIN
    public User findByName(String name) {
        return this.selectItem(c -> {
            c.whereEq("name", name);
        });
    }
    // Customize END
}
