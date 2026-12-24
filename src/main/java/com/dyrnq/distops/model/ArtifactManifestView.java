package com.dyrnq.distops.model;

import java.io.Serializable;
import java.util.Objects;
import org.noear.wood.annotation.*;

// import io.swagger.v3.oas.annotations.media.Schema;

@Table("artifact_manifest_view")
// VIEW
// @Schema(name = "ArtifactManifestView", description = "VIEW")
public class ArtifactManifestView implements Serializable {

    private static final long serialVersionUID = 1L;
    public static final String TABLE_NAME = "artifact_manifest_view";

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

    @Column("artifact_created")
    // @Schema(description = "创建时间")
    // 创建时间
    // DATETIME
    // 26
    public java.time.LocalDateTime artifactCreated;

    @Column("artifact_last_pushed")
    // @Schema(description = "最后推送时间")
    // 最后推送时间
    // DATETIME
    // 26
    public java.time.LocalDateTime artifactLastPushed;

    @Column("last_pulled")
    // @Schema(description = "最后pull时间")
    // 最后pull时间
    // DATETIME
    // 26
    public java.time.LocalDateTime lastPulled;

    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("manifest_id")
    // @Schema(description = "主键 ID")
    // 主键 ID
    // BIGINT
    // 19
    public Long manifestId;

    @Column("digest")
    // @Schema(description = "manifest digest (sha256:xxx)")
    // manifest digest (sha256:xxx)
    // VARCHAR
    // 255
    public String digest;

    @Column("media_type")
    // @Schema(description = "MIME 类型")
    // MIME 类型
    // VARCHAR
    // 500
    public String mediaType;

    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("size")
    // @Schema(description = "字节大小")
    // 字节大小
    // BIGINT
    // 19
    public Long size;

    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("compressed_size")
    // 镜像压缩总大小 (config + layers)
    // BIGINT
    // 19
    public Long compressedSize;

    @Column("os_arch")
    // @Schema(description = "CPU 架构 (amd64, arm64, etc)")
    // CPU 架构 (amd64, arm64, etc)
    // VARCHAR
    // 100
    public String osArch;

    @Column("os")
    // @Schema(description = "操作系统 (linux, windows)")
    // 操作系统 (linux, windows)
    // VARCHAR
    // 50
    public String os;

    @Column("os_version")
    // @Schema(description = "操作系统版本")
    // 操作系统版本
    // VARCHAR
    // 50
    public String osVersion;

    @Column("variant")
    // @Schema(description = "架构变体 (v5, v6, v7, v8)")
    // 架构变体 (v5, v6, v7, v8)
    // VARCHAR
    // 50
    public String variant;

    @Column("features")
    // @Schema(description = "CPU 特性列表")
    // CPU 特性列表
    // VARCHAR
    // 500
    public String features;

    @Column("parent_digest")
    // @Schema(description = "父 manifest digest")
    // 父 manifest digest
    // VARCHAR
    // 255
    public String parentDigest;

    @Column("manifest_created")
    // @Schema(description = "镜像创建时间")
    // 镜像创建时间
    // DATETIME
    // 26
    public java.time.LocalDateTime manifestCreated;

    @Column("manifest_last_pushed")
    // @Schema(description = "最后推送时间")
    // 最后推送时间
    // DATETIME
    // 26
    public java.time.LocalDateTime manifestLastPushed;

    @Column("annotations")
    // @Schema(description = "OCI annotations")
    // OCI annotations
    // JSON
    // 1,073,741,824
    public String annotations;

    @Column("config_digest")
    // @Schema(description = "config layer digest")
    // config layer digest
    // VARCHAR
    // 255
    public String configDigest;

    @Column("pushed_by")
    // @Schema(description = "推送者用户名")
    // 推送者用户名
    // VARCHAR
    // 255
    public String pushedBy;

    @Column("push_count")
    // @Schema(description = "被推送/引用次数")
    // 被推送/引用次数
    // INT
    // 10
    public Integer pushCount;

    public static final String ID = "id";
    public static final String INST_ID = "inst_id";
    public static final String REPO_ID = "repo_id";
    public static final String REPO_NAME = "repo_name";
    public static final String TAG_NAME = "tag_name";
    public static final String FULL_NAME = "full_name";
    public static final String ARTIFACT_CREATED = "artifact_created";
    public static final String ARTIFACT_LAST_PUSHED = "artifact_last_pushed";
    public static final String LAST_PULLED = "last_pulled";
    public static final String MANIFEST_ID = "manifest_id";
    public static final String DIGEST = "digest";
    public static final String MEDIA_TYPE = "media_type";
    public static final String SIZE = "size";
    public static final String COMPRESSED_SIZE = "compressed_size";
    public static final String OS_ARCH = "os_arch";
    public static final String OS = "os";
    public static final String OS_VERSION = "os_version";
    public static final String VARIANT = "variant";
    public static final String FEATURES = "features";
    public static final String PARENT_DIGEST = "parent_digest";
    public static final String MANIFEST_CREATED = "manifest_created";
    public static final String MANIFEST_LAST_PUSHED = "manifest_last_pushed";
    public static final String ANNOTATIONS = "annotations";
    public static final String CONFIG_DIGEST = "config_digest";
    public static final String PUSHED_BY = "pushed_by";
    public static final String PUSH_COUNT = "push_count";

    /** GEN layui column
     * , {field: 'id', title: 'id'}
     * , {field: 'instId', title: 'instId'}
     * , {field: 'repoId', title: 'repoId'}
     * , {field: 'repoName', title: 'repoName'}
     * , {field: 'tagName', title: 'tagName'}
     * , {field: 'fullName', title: 'fullName'}
     * , {field: 'artifactCreated', title: 'artifactCreated'}
     * , {field: 'artifactLastPushed', title: 'artifactLastPushed'}
     * , {field: 'lastPulled', title: 'lastPulled'}
     * , {field: 'manifestId', title: 'manifestId'}
     * , {field: 'digest', title: 'digest'}
     * , {field: 'mediaType', title: 'mediaType'}
     * , {field: 'size', title: 'size'}
     * , {field: 'osArch', title: 'osArch'}
     * , {field: 'os', title: 'os'}
     * , {field: 'osVersion', title: 'osVersion'}
     * , {field: 'variant', title: 'variant'}
     * , {field: 'features', title: 'features'}
     * , {field: 'parentDigest', title: 'parentDigest'}
     * , {field: 'manifestCreated', title: 'manifestCreated'}
     * , {field: 'manifestLastPushed', title: 'manifestLastPushed'}
     * , {field: 'annotations', title: 'annotations'}
     * , {field: 'configDigest', title: 'configDigest'}
     * , {field: 'pushedBy', title: 'pushedBy'}
     * , {field: 'pushCount', title: 'pushCount'}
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

    public java.time.LocalDateTime getArtifactCreated() {
        return this.artifactCreated;
    }

    public void setArtifactCreated(java.time.LocalDateTime artifactCreated) {
        this.artifactCreated = artifactCreated;
    }

    public java.time.LocalDateTime getArtifactLastPushed() {
        return this.artifactLastPushed;
    }

    public void setArtifactLastPushed(java.time.LocalDateTime artifactLastPushed) {
        this.artifactLastPushed = artifactLastPushed;
    }

    public java.time.LocalDateTime getLastPulled() {
        return this.lastPulled;
    }

    public void setLastPulled(java.time.LocalDateTime lastPulled) {
        this.lastPulled = lastPulled;
    }

    public Long getManifestId() {
        return this.manifestId;
    }

    public void setManifestId(Long manifestId) {
        this.manifestId = manifestId;
    }

    public String getDigest() {
        return this.digest;
    }

    public void setDigest(String digest) {
        this.digest = digest;
    }

    public String getMediaType() {
        return this.mediaType;
    }

    public void setMediaType(String mediaType) {
        this.mediaType = mediaType;
    }

    public Long getSize() {
        return this.size;
    }

    public void setSize(Long size) {
        this.size = size;
    }

    public Long getCompressedSize() {
        return this.compressedSize;
    }

    public void setCompressedSize(Long compressedSize) {
        this.compressedSize = compressedSize;
    }

    public String getOsArch() {
        return this.osArch;
    }

    public void setOsArch(String osArch) {
        this.osArch = osArch;
    }

    public String getOs() {
        return this.os;
    }

    public void setOs(String os) {
        this.os = os;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public void setOsVersion(String osVersion) {
        this.osVersion = osVersion;
    }

    public String getVariant() {
        return this.variant;
    }

    public void setVariant(String variant) {
        this.variant = variant;
    }

    public String getFeatures() {
        return this.features;
    }

    public void setFeatures(String features) {
        this.features = features;
    }

    public String getParentDigest() {
        return this.parentDigest;
    }

    public void setParentDigest(String parentDigest) {
        this.parentDigest = parentDigest;
    }

    public java.time.LocalDateTime getManifestCreated() {
        return this.manifestCreated;
    }

    public void setManifestCreated(java.time.LocalDateTime manifestCreated) {
        this.manifestCreated = manifestCreated;
    }

    public java.time.LocalDateTime getManifestLastPushed() {
        return this.manifestLastPushed;
    }

    public void setManifestLastPushed(java.time.LocalDateTime manifestLastPushed) {
        this.manifestLastPushed = manifestLastPushed;
    }

    public String getAnnotations() {
        return this.annotations;
    }

    public void setAnnotations(String annotations) {
        this.annotations = annotations;
    }

    public String getConfigDigest() {
        return this.configDigest;
    }

    public void setConfigDigest(String configDigest) {
        this.configDigest = configDigest;
    }

    public String getPushedBy() {
        return this.pushedBy;
    }

    public void setPushedBy(String pushedBy) {
        this.pushedBy = pushedBy;
    }

    public Integer getPushCount() {
        return this.pushCount;
    }

    public void setPushCount(Integer pushCount) {
        this.pushCount = pushCount;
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
        if (!(o instanceof ArtifactManifestView)) {
            return false;
        }
        ArtifactManifestView other = (ArtifactManifestView) o;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.instId, other.instId)
                && Objects.equals(this.repoId, other.repoId)
                && Objects.equals(this.repoName, other.repoName)
                && Objects.equals(this.tagName, other.tagName)
                && Objects.equals(this.fullName, other.fullName)
                && Objects.equals(this.artifactCreated, other.artifactCreated)
                && Objects.equals(this.artifactLastPushed, other.artifactLastPushed)
                && Objects.equals(this.lastPulled, other.lastPulled)
                && Objects.equals(this.manifestId, other.manifestId)
                && Objects.equals(this.digest, other.digest)
                && Objects.equals(this.mediaType, other.mediaType)
                && Objects.equals(this.size, other.size)
                && Objects.equals(this.compressedSize, other.compressedSize)
                && Objects.equals(this.osArch, other.osArch)
                && Objects.equals(this.os, other.os)
                && Objects.equals(this.osVersion, other.osVersion)
                && Objects.equals(this.variant, other.variant)
                && Objects.equals(this.features, other.features)
                && Objects.equals(this.parentDigest, other.parentDigest)
                && Objects.equals(this.manifestCreated, other.manifestCreated)
                && Objects.equals(this.manifestLastPushed, other.manifestLastPushed)
                && Objects.equals(this.annotations, other.annotations)
                && Objects.equals(this.configDigest, other.configDigest)
                && Objects.equals(this.pushedBy, other.pushedBy)
                && Objects.equals(this.pushCount, other.pushCount)
                && Objects.equals(this.instName, other.instName);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.id);
        result = 31 * result + Objects.hashCode(this.instId);
        result = 31 * result + Objects.hashCode(this.repoId);
        result = 31 * result + Objects.hashCode(this.repoName);
        result = 31 * result + Objects.hashCode(this.tagName);
        result = 31 * result + Objects.hashCode(this.fullName);
        result = 31 * result + Objects.hashCode(this.artifactCreated);
        result = 31 * result + Objects.hashCode(this.artifactLastPushed);
        result = 31 * result + Objects.hashCode(this.lastPulled);
        result = 31 * result + Objects.hashCode(this.manifestId);
        result = 31 * result + Objects.hashCode(this.digest);
        result = 31 * result + Objects.hashCode(this.mediaType);
        result = 31 * result + Objects.hashCode(this.size);
        result = 31 * result + Objects.hashCode(this.compressedSize);
        result = 31 * result + Objects.hashCode(this.osArch);
        result = 31 * result + Objects.hashCode(this.os);
        result = 31 * result + Objects.hashCode(this.osVersion);
        result = 31 * result + Objects.hashCode(this.variant);
        result = 31 * result + Objects.hashCode(this.features);
        result = 31 * result + Objects.hashCode(this.parentDigest);
        result = 31 * result + Objects.hashCode(this.manifestCreated);
        result = 31 * result + Objects.hashCode(this.manifestLastPushed);
        result = 31 * result + Objects.hashCode(this.annotations);
        result = 31 * result + Objects.hashCode(this.configDigest);
        result = 31 * result + Objects.hashCode(this.pushedBy);
        result = 31 * result + Objects.hashCode(this.pushCount);
        result = 31 * result + Objects.hashCode(this.instName);
        return result;
    }

    @Override
    public String toString() {
        return "ArtifactManifestView(" + "id=" + this.id + ", instId=" + this.instId + ", repoId=" + this.repoId
                + ", repoName=" + this.repoName + ", tagName=" + this.tagName + ", fullName=" + this.fullName
                + ", artifactCreated=" + this.artifactCreated + ", artifactLastPushed=" + this.artifactLastPushed
                + ", lastPulled=" + this.lastPulled + ", manifestId=" + this.manifestId + ", digest=" + this.digest
                + ", mediaType=" + this.mediaType + ", size=" + this.size + ", compressedSize=" + this.compressedSize
                + ", osArch=" + this.osArch + ", os=" + this.os + ", osVersion=" + this.osVersion + ", variant="
                + this.variant + ", features=" + this.features + ", parentDigest=" + this.parentDigest
                + ", manifestCreated=" + this.manifestCreated + ", manifestLastPushed=" + this.manifestLastPushed
                + ", annotations=" + this.annotations + ", configDigest=" + this.configDigest + ", pushedBy="
                + this.pushedBy + ", pushCount=" + this.pushCount + ", instName=" + this.instName + ")";
    }

    public ArtifactManifestView() {}
}
