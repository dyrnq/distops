package com.dyrnq.distops;

import java.util.Objects;

public class HomeDir {
    private String homeAbsolutePath;
    private String tmpAbsolutePath;

    public String getHomeAbsolutePath() {
        return this.homeAbsolutePath;
    }

    public void setHomeAbsolutePath(String homeAbsolutePath) {
        this.homeAbsolutePath = homeAbsolutePath;
    }

    public String getTmpAbsolutePath() {
        return this.tmpAbsolutePath;
    }

    public void setTmpAbsolutePath(String tmpAbsolutePath) {
        this.tmpAbsolutePath = tmpAbsolutePath;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof HomeDir)) {
            return false;
        }
        HomeDir other = (HomeDir) o;
        return Objects.equals(this.homeAbsolutePath, other.homeAbsolutePath)
                && Objects.equals(this.tmpAbsolutePath, other.tmpAbsolutePath);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.homeAbsolutePath);
        result = 31 * result + Objects.hashCode(this.tmpAbsolutePath);
        return result;
    }

    @Override
    public String toString() {
        return "HomeDir(" + "homeAbsolutePath=" + this.homeAbsolutePath + ", tmpAbsolutePath=" + this.tmpAbsolutePath
                + ")";
    }

    public HomeDir() {}

    public HomeDir(String homeAbsolutePath, String tmpAbsolutePath) {
        this.homeAbsolutePath = homeAbsolutePath;
        this.tmpAbsolutePath = tmpAbsolutePath;
    }
}
