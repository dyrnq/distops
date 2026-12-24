package com.dyrnq.distops.model;

import java.io.Serializable;
import java.util.Objects;
import org.noear.wood.annotation.*;

// import io.swagger.v3.oas.annotations.media.Schema;

@Table("artifact")
// artifact表
// @Schema(name = "Artifact", description = "artifact表")
public class Artifact implements Serializable {

    private static final long serialVersionUID = 1L;
    public static final String TABLE_NAME = "artifact";

    @PrimaryKey
    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("id")
    // @Schema(description = "主键 ID")
    // 主键 ID
    // BIGINT
    // 19
    public Long id;

    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("inst_id")
    // @Schema(description = "实例 ID")
    // 实例 ID
    // BIGINT
    // 19
    public Long instId;

    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("repo_id")
    // @Schema(description = "仓库 ID")
    // 仓库 ID
    // BIGINT
    // 19
    public Long repoId;

    @Column("repo_name")
    // @Schema(description = "仓库名字,冗余字段")
    // 仓库名字,冗余字段
    // VARCHAR
    // 2,000
    public String repoName;

    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("manifest_id")
    // @Schema(description = "关联的 manifest ID")
    // 关联的 manifest ID
    // BIGINT
    // 19
    public Long manifestId;

    @Column("tag_name")
    // @Schema(description = "tag 名称")
    // tag 名称
    // VARCHAR
    // 500
    public String tagName;

    @Column("full_name")
    // @Schema(description = "完整名称 (repo:tag)")
    // 完整名称 (repo:tag)
    // VARCHAR
    // 2,500
    public String fullName;

    @Column("created")
    // @Schema(description = "创建时间")
    // 创建时间
    // DATETIME
    // 26
    public java.time.LocalDateTime created;

    @Column("last_pushed")
    // @Schema(description = "最后推送时间")
    // 最后推送时间
    // DATETIME
    // 26
    public java.time.LocalDateTime lastPushed;

    @Column("last_pulled")
    // @Schema(description = "最后pull时间")
    // 最后pull时间
    // DATETIME
    // 26
    public java.time.LocalDateTime lastPulled;

    @Column("updated_at")
    // 更新时间
    // DATETIME
    // 26
    public java.time.LocalDateTime updatedAt;

    public static final String ID = "id";
    public static final String INST_ID = "inst_id";
    public static final String REPO_ID = "repo_id";
    public static final String REPO_NAME = "repo_name";
    public static final String MANIFEST_ID = "manifest_id";
    public static final String TAG_NAME = "tag_name";
    public static final String FULL_NAME = "full_name";
    public static final String CREATED = "created";
    public static final String LAST_PUSHED = "last_pushed";
    public static final String LAST_PULLED = "last_pulled";
    public static final String UPDATED_AT = "updated_at";

    /** GEN layui column
     * , {field: 'id', title: 'id'}
     * , {field: 'instId', title: 'instId'}
     * , {field: 'repoId', title: 'repoId'}
     * , {field: 'repoName', title: 'repoName'}
     * , {field: 'manifestId', title: 'manifestId'}
     * , {field: 'tagName', title: 'tagName'}
     * , {field: 'fullName', title: 'fullName'}
     * , {field: 'created', title: 'created'}
     * , {field: 'lastPushed', title: 'lastPushed'}
     * , {field: 'lastPulled', title: 'lastPulled'}
     **/

    // Customize BEGIN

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

    public Long getRepoId() {
        return this.repoId;
    }

    public void setRepoId(Long repoId) {
        this.repoId = repoId;
    }

    public String getRepoName() {
        return this.repoName;
    }

    public void setRepoName(String repoName) {
        this.repoName = repoName;
    }

    public Long getManifestId() {
        return this.manifestId;
    }

    public void setManifestId(Long manifestId) {
        this.manifestId = manifestId;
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

    public java.time.LocalDateTime getCreated() {
        return this.created;
    }

    public void setCreated(java.time.LocalDateTime created) {
        this.created = created;
    }

    public java.time.LocalDateTime getLastPushed() {
        return this.lastPushed;
    }

    public void setLastPushed(java.time.LocalDateTime lastPushed) {
        this.lastPushed = lastPushed;
    }

    public java.time.LocalDateTime getLastPulled() {
        return this.lastPulled;
    }

    public void setLastPulled(java.time.LocalDateTime lastPulled) {
        this.lastPulled = lastPulled;
    }

    public java.time.LocalDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public void setUpdatedAt(java.time.LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Artifact)) {
            return false;
        }
        Artifact other = (Artifact) o;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.instId, other.instId)
                && Objects.equals(this.repoId, other.repoId)
                && Objects.equals(this.repoName, other.repoName)
                && Objects.equals(this.manifestId, other.manifestId)
                && Objects.equals(this.tagName, other.tagName)
                && Objects.equals(this.fullName, other.fullName)
                && Objects.equals(this.created, other.created)
                && Objects.equals(this.lastPushed, other.lastPushed)
                && Objects.equals(this.lastPulled, other.lastPulled)
                && Objects.equals(this.updatedAt, other.updatedAt);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.id);
        result = 31 * result + Objects.hashCode(this.instId);
        result = 31 * result + Objects.hashCode(this.repoId);
        result = 31 * result + Objects.hashCode(this.repoName);
        result = 31 * result + Objects.hashCode(this.manifestId);
        result = 31 * result + Objects.hashCode(this.tagName);
        result = 31 * result + Objects.hashCode(this.fullName);
        result = 31 * result + Objects.hashCode(this.created);
        result = 31 * result + Objects.hashCode(this.lastPushed);
        result = 31 * result + Objects.hashCode(this.lastPulled);
        result = 31 * result + Objects.hashCode(this.updatedAt);
        return result;
    }

    @Override
    public String toString() {
        return "Artifact(" + "id=" + this.id + ", instId=" + this.instId + ", repoId=" + this.repoId + ", repoName="
                + this.repoName + ", manifestId=" + this.manifestId + ", tagName=" + this.tagName + ", fullName="
                + this.fullName + ", created=" + this.created + ", lastPushed=" + this.lastPushed + ", lastPulled="
                + this.lastPulled + ", updatedAt=" + this.updatedAt + ")";
    }

    public Artifact() {}
}
