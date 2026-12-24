package com.dyrnq.distops.registry;

import java.util.Objects;

public class RegistryProxy {
    private String remoteurl;
    private String username;
    private String password;
    private String ttl;

    public String getRemoteurl() {
        return this.remoteurl;
    }

    public void setRemoteurl(String remoteurl) {
        this.remoteurl = remoteurl;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getTtl() {
        return this.ttl;
    }

    public void setTtl(String ttl) {
        this.ttl = ttl;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RegistryProxy)) {
            return false;
        }
        RegistryProxy other = (RegistryProxy) o;
        return Objects.equals(this.remoteurl, other.remoteurl)
                && Objects.equals(this.username, other.username)
                && Objects.equals(this.password, other.password)
                && Objects.equals(this.ttl, other.ttl);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.remoteurl);
        result = 31 * result + Objects.hashCode(this.username);
        result = 31 * result + Objects.hashCode(this.password);
        result = 31 * result + Objects.hashCode(this.ttl);
        return result;
    }

    @Override
    public String toString() {
        return "RegistryProxy(" + "remoteurl=" + this.remoteurl + ", username=" + this.username + ", password="
                + this.password + ", ttl=" + this.ttl + ")";
    }

    public RegistryProxy() {}
}
