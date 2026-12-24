package com.dyrnq.distops.controller;

import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.json.JSONUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.noear.solon.annotation.Controller;
import org.noear.solon.annotation.Mapping;
import org.noear.solon.annotation.Param;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Controller
public class TestController {
    private static final Logger log = LoggerFactory.getLogger(TestController.class);

    @Mapping("test/?")
    public String test(@Param List<String> scope) {
        log.info("test");
        return JSONUtil.toJsonPrettyStr(scope);
    }

    @Mapping("hang/?")
    public Map<String, Object> hang() {
        try {
            long time = 1 * 1000 * 9;
            ThreadUtil.sleep(time);
        } catch (Exception ex) {

        }
        Map map = new HashMap();
        map.put("hello", "world");
        return map;
    }
}
