package com.dyrnq.distops.model;

import java.io.Serializable;
import java.util.Objects;
import org.noear.wood.annotation.*;

// import io.swagger.v3.oas.annotations.media.Schema;

@Table("repo")
// repo
// @Schema(name = "Repo", description = "repo")
public class Repo implements Serializable {

    private static final long serialVersionUID = 1L;
    public static final String TABLE_NAME = "repo";

    @PrimaryKey
    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("id")
    // @Schema(description = "")
    //
    // BIGINT
    // 19
    public Long id;

    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("inst_id")
    // @Schema(description = "")
    //
    // BIGINT
    // 19
    public Long instId;

    @Column("repo_name")
    // @Schema(description = "")
    //
    // VARCHAR
    // 500
    public String repoName;

    @Column("artifact_count")
    // @Schema(description = "")
    //
    // INT
    // 10
    public Integer artifactCount;

    @Column("last_pushed")
    // @Schema(description = "最后推送时间")
    // 最后推送时间
    // DATETIME
    // 26
    public java.time.LocalDateTime lastPushed;

    @Column("description")
    // @Schema(description = "仓库描述")
    // 仓库描述
    // VARCHAR
    // 1,000
    public String description;

    public static final String ID = "id";
    public static final String INST_ID = "inst_id";
    public static final String REPO_NAME = "repo_name";
    public static final String ARTIFACT_COUNT = "artifact_count";
    public static final String LAST_PUSHED = "last_pushed";
    public static final String DESCRIPTION = "description";
    public static final String UPDATED_AT = "updated_at";

    /** GEN layui column
     * , {field: 'id', title: 'id'}
     * , {field: 'instId', title: 'instId'}
     * , {field: 'repoName', title: 'repoName'}
     * , {field: 'artifactCount', title: 'artifactCount'}
     * , {field: 'lastPushed', title: 'lastPushed'}
     * , {field: 'description', title: 'description'}
     **/

    // Customize BEGIN
    @org.noear.wood.annotation.Column("inst_name")
    public String instName;
    // Customize END

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getInstId() {
        return this.instId;
    }

    public void setInstId(Long instId) {
        this.instId = instId;
    }

    public String getRepoName() {
        return this.repoName;
    }

    public void setRepoName(String repoName) {
        this.repoName = repoName;
    }

    public Integer getArtifactCount() {
        return this.artifactCount;
    }

    public void setArtifactCount(Integer artifactCount) {
        this.artifactCount = artifactCount;
    }

    public java.time.LocalDateTime getLastPushed() {
        return this.lastPushed;
    }

    public void setLastPushed(java.time.LocalDateTime lastPushed) {
        this.lastPushed = lastPushed;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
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
        if (!(o instanceof Repo)) {
            return false;
        }
        Repo other = (Repo) o;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.instId, other.instId)
                && Objects.equals(this.repoName, other.repoName)
                && Objects.equals(this.artifactCount, other.artifactCount)
                && Objects.equals(this.lastPushed, other.lastPushed)
                && Objects.equals(this.description, other.description)
                && Objects.equals(this.instName, other.instName);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.id);
        result = 31 * result + Objects.hashCode(this.instId);
        result = 31 * result + Objects.hashCode(this.repoName);
        result = 31 * result + Objects.hashCode(this.artifactCount);
        result = 31 * result + Objects.hashCode(this.lastPushed);
        result = 31 * result + Objects.hashCode(this.description);
        result = 31 * result + Objects.hashCode(this.instName);
        return result;
    }

    @Override
    public String toString() {
        return "Repo(" + "id=" + this.id + ", instId=" + this.instId + ", repoName=" + this.repoName
                + ", artifactCount=" + this.artifactCount + ", lastPushed=" + this.lastPushed + ", description="
                + this.description + ", instName=" + this.instName + ")";
    }

    public Repo() {}
}
