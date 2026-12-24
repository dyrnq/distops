package com.dyrnq.distops.service.dto;

import java.util.Objects;

public class RepoQuery {
    private String repoName;
    private String instName;

    public String getRepoName() {
        return this.repoName;
    }

    public void setRepoName(String repoName) {
        this.repoName = repoName;
    }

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
        if (!(o instanceof RepoQuery)) {
            return false;
        }
        RepoQuery other = (RepoQuery) o;
        return Objects.equals(this.repoName, other.repoName) && Objects.equals(this.instName, other.instName);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.repoName);
        result = 31 * result + Objects.hashCode(this.instName);
        return result;
    }

    @Override
    public String toString() {
        return "RepoQuery(" + "repoName=" + this.repoName + ", instName=" + this.instName + ")";
    }

    public RepoQuery() {}
}
