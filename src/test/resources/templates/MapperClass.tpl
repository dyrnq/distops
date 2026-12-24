package ${mapper_pkg};

import org.noear.wood.DbContext;
import org.noear.wood.mapper.BaseMapperWrap;
<#list imports as item>
import ${item};
</#list>
import ${full_domain};
import ${package_name}.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.*;

@Component
public class ${domain}Mapper extends BaseMapperWrap<${domain}> {

    private static final Logger log = LoggerFactory.getLogger(${domain}Mapper.class);

    public ${domain}Mapper() {
        super(null, ${domain}.class, ${domain}.TABLE_NAME);
    }

${autowired!}
DbContext dbContext;
public DbContext db() {
  return this.dbContext;
}



${customize_begin!}
${customize_content!}
${customize_end!}
}
