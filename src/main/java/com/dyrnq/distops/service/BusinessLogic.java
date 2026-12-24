package com.dyrnq.distops.service;

import cn.hutool.core.codec.Base64;
import com.dyrnq.distops.dso.UserMapper;
import com.dyrnq.distops.model.User;
import com.dyrnq.utils.BCryptPasswordEncoder;
import org.noear.solon.annotation.Component;
import org.noear.solon.annotation.Inject;
import org.noear.solon.i18n.I18nUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class BusinessLogic {
    private static final Logger log = LoggerFactory.getLogger(BusinessLogic.class);

    @Inject
    UserMapper userMapper;

    public void changePass(String id, String base64Pass) {
        String pass = Base64.decodeStr(Base64.decodeStr(base64Pass));
        User user = new User();
        user.setId(id);
        BCryptPasswordEncoder encoder = BCryptPasswordEncoder.DEFAULT;
        user.setPass(encoder.encode(pass));
        userMapper.updateById(user, true);
    }

    public User findByName(String name) {
        return userMapper.findByName(name);
    }

    public User login(String base64Name, String base64Pass) {
        String name = Base64.decodeStr(Base64.decodeStr(base64Name));
        String pass = Base64.decodeStr(Base64.decodeStr(base64Pass));
        User user = userMapper.findByName(name);
        BCryptPasswordEncoder encoder = BCryptPasswordEncoder.DEFAULT;

        // Constant-time: always run BCrypt even when user doesn't exist,
        // so the timing side-channel cannot distinguish "user not found"
        // from "wrong password". Use a dummy hash as the work factor anchor.
        String candidateHash = (user != null) ? user.getPass() : BCryptPasswordEncoder.DUMMY_HASH;
        boolean ok = encoder.matches(pass, candidateHash) && user != null;

        if (ok) {
            return user;
        }
        // Same error for "user not found" and "wrong password" so an attacker
        // cannot enumerate accounts. The message key intentionally matches the
        // historical "credentials invalid" copy.
        throw new RuntimeException(I18nUtil.getMessage("loginStr.backError2"));
    }
}
