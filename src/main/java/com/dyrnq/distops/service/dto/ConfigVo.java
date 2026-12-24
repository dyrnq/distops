package com.dyrnq.distops.service.dto;

import java.util.Objects;

public class ConfigVo {
    String path;
    String body;

    public String getPath() {
        return this.path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getBody() {
        return this.body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ConfigVo)) {
            return false;
        }
        ConfigVo other = (ConfigVo) o;
        return Objects.equals(this.path, other.path) && Objects.equals(this.body, other.body);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.path);
        result = 31 * result + Objects.hashCode(this.body);
        return result;
    }

    @Override
    public String toString() {
        return "ConfigVo(" + "path=" + this.path + ", body=" + this.body + ")";
    }

    public ConfigVo() {}
}
