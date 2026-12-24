package com.dyrnq.distops.service.dto;

import java.util.Objects;

public class InstQuery {
    private String instName;

    public String getInstName() {
        return this.instName;
    }

    public void setInstName(String instName) {
        this.instName = instName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InstQuery)) {
            return false;
        }
        InstQuery other = (InstQuery) o;
        return Objects.equals(this.instName, other.instName);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.instName);
        return result;
    }

    @Override
    public String toString() {
        return "InstQuery(" + "instName=" + this.instName + ")";
    }

    public InstQuery() {}
}
