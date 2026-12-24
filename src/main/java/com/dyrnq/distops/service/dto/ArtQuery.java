package com.dyrnq.distops.service.dto;

import java.util.Objects;

public class ArtQuery {
    private String instName;
    private String tagName;
    private String fullName;
    private String repoName;
    private String digest;

    public String getInstName() {
        return this.instName;
    }

    public void setInstName(String instName) {
        this.instName = instName;
    }

    public String getTagName() {
        return this.tagName;
    }

    public void setTagName(String tagName) {
        this.tagName = tagName;
    }

    public String getFullName() {
        return this.fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getRepoName() {
        return this.repoName;
    }

    public void setRepoName(String repoName) {
        this.repoName = repoName;
    }

    public String getDigest() {
        return this.digest;
    }

    public void setDigest(String digest) {
        this.digest = digest;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ArtQuery)) {
            return false;
        }
        ArtQuery other = (ArtQuery) o;
        return Objects.equals(this.instName, other.instName)
                && Objects.equals(this.tagName, other.tagName)
                && Objects.equals(this.fullName, other.fullName)
                && Objects.equals(this.repoName, other.repoName)
                && Objects.equals(this.digest, other.digest);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.instName);
        result = 31 * result + Objects.hashCode(this.tagName);
        result = 31 * result + Objects.hashCode(this.fullName);
        result = 31 * result + Objects.hashCode(this.repoName);
        result = 31 * result + Objects.hashCode(this.digest);
        return result;
    }

    @Override
    public String toString() {
        return "ArtQuery(" + "instName=" + this.instName + ", tagName=" + this.tagName + ", fullName=" + this.fullName
                + ", repoName=" + this.repoName + ", digest=" + this.digest + ")";
    }

    public ArtQuery() {}
}
