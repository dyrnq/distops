package com.dyrnq.distops.dso;

import com.dyrnq.distops.model.*;
import com.dyrnq.distops.model.ArtifactManifestView;
import java.util.*;
import org.noear.solon.annotation.Component;
import org.noear.solon.annotation.Inject;
import org.noear.wood.DbContext;
import org.noear.wood.mapper.BaseMapperWrap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class ArtifactManifestViewMapper extends BaseMapperWrap<ArtifactManifestView> {
    private static final Logger log = LoggerFactory.getLogger(ArtifactManifestViewMapper.class);

    public ArtifactManifestViewMapper() {
        super(null, ArtifactManifestView.class, ArtifactManifestView.TABLE_NAME);
    }

    @Inject
    DbContext dbContext;

    public DbContext db() {
        return this.dbContext;
    }

    // Customize BEGIN

    // Customize END
}
