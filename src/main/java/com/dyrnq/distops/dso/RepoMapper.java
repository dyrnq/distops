package com.dyrnq.distops.dso;

import com.dyrnq.distops.model.*;
import com.dyrnq.distops.model.Repo;
import java.util.*;
import org.noear.solon.annotation.Component;
import org.noear.solon.annotation.Inject;
import org.noear.wood.DbContext;
import org.noear.wood.mapper.BaseMapperWrap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class RepoMapper extends BaseMapperWrap<Repo> {
    private static final Logger log = LoggerFactory.getLogger(RepoMapper.class);

    public RepoMapper() {
        super(null, Repo.class, Repo.TABLE_NAME);
    }

    @Inject
    DbContext dbContext;

    public DbContext db() {
        return this.dbContext;
    }

    // Customize BEGIN
    /**
     * Find repo by inst_id and repo_name
     */
    public Repo findByInstIdAndRepoName(Long instId, String repoName) {
        return this.selectItem(c -> {
            c.whereEq(Repo.INST_ID, instId).andEq(Repo.REPO_NAME, repoName);
        });
    }
    // Customize END
}
