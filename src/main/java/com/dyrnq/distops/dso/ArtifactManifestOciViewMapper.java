package com.dyrnq.distops.dso;

import com.dyrnq.distops.model.*;
import com.dyrnq.distops.model.ArtifactManifestOciView;
import java.util.*;
import org.noear.solon.annotation.Component;
import org.noear.solon.annotation.Inject;
import org.noear.wood.DbContext;
import org.noear.wood.mapper.BaseMapperWrap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class ArtifactManifestOciViewMapper extends BaseMapperWrap<ArtifactManifestOciView> {
    private static final Logger log = LoggerFactory.getLogger(ArtifactManifestOciViewMapper.class);

    public ArtifactManifestOciViewMapper() {
        super(null, ArtifactManifestOciView.class, ArtifactManifestOciView.TABLE_NAME);
    }

    @Inject
    DbContext dbContext;

    public DbContext db() {
        return this.dbContext;
    }

    // Customize BEGIN

    // Customize END
}
