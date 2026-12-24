package com.dyrnq.distops.model;

import java.io.Serializable;
import java.util.Objects;
import org.noear.wood.annotation.*;

// import io.swagger.v3.oas.annotations.media.Schema;

@Table("artifact_manifest_oci_view")
// VIEW
// @Schema(name = "ArtifactManifestOciView", description = "VIEW")
public class ArtifactManifestOciView implements Serializable {

    private static final long serialVersionUID = 1L;
    public static final String TABLE_NAME = "artifact_manifest_oci_view";

    @PrimaryKey
    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("id")
    // @Schema(description = "主键 ID")
    // 主键 ID
    // BIGINT
    // 19
    public Long id;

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
    @Column("inst_id")
    // @Schema(description = "实例 ID")
    // 实例 ID
    // BIGINT
    // 19
    public Long instId;

    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("manifest_list_id")
    // @Schema(description = "主键 ID")
    // 主键 ID
    // BIGINT
    // 19
    public Long manifestListId;

    @Column("manifest_list_digest")
    // @Schema(description = "manifest digest (sha256:xxx)")
    // manifest digest (sha256:xxx)
    // VARCHAR
    // 255
    public String manifestListDigest;

    @Column("parent_media_type")
    // @Schema(description = "MIME 类型")
    // MIME 类型
    // VARCHAR
    // 500
    public String parentMediaType;

    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("manifest_list_size")
    // @Schema(description = "字节大小")
    // 字节大小
    // BIGINT
    // 19
    public Long manifestListSize;

    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("manifest_list_compressed_size")
    // 镜像所有layer压缩后的总大小
    // BIGINT
    // 19
    public Long manifestListCompressedSize;

    @Column("manifest_list_created")
    // @Schema(description = "镜像创建时间")
    // 镜像创建时间
    // DATETIME
    // 26
    public java.time.LocalDateTime manifestListCreated;

    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("child_manifest_id")
    // @Schema(description = "主键 ID")
    // 主键 ID
    // BIGINT
    // 19
    public Long childManifestId;

    @Column("child_digest")
    // @Schema(description = "manifest digest (sha256:xxx)")
    // manifest digest (sha256:xxx)
    // VARCHAR
    // 255
    public String childDigest;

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

    @Column("variant")
    // @Schema(description = "架构变体 (v5, v6, v7, v8)")
    // 架构变体 (v5, v6, v7, v8)
    // VARCHAR
    // 50
    public String variant;

    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("child_size")
    // @Schema(description = "字节大小")
    // 字节大小
    // BIGINT
    // 19
    public Long childSize;

    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("child_compressed_size")
    // 镜像压缩总大小 (config + layers)
    // BIGINT
    // 19
    public Long childCompressedSize;

    @Column("child_media_type")
    // @Schema(description = "MIME 类型")
    // MIME 类型
    // VARCHAR
    // 500
    public String childMediaType;

    @Column("os_version")
    // @Schema(description = "操作系统版本")
    // 操作系统版本
    // VARCHAR
    // 50
    public String osVersion;

    @Column("features")
    // @Schema(description = "CPU 特性列表")
    // CPU 特性列表
    // VARCHAR
    // 500
    public String features;

    @Column("child_created")
    // @Schema(description = "镜像创建时间")
    // 镜像创建时间
    // DATETIME
    // 26
    public java.time.LocalDateTime childCreated;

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

    public static final String ID = "id";
    public static final String TAG_NAME = "tag_name";
    public static final String FULL_NAME = "full_name";
    public static final String REPO_ID = "repo_id";
    public static final String REPO_NAME = "repo_name";
    public static final String INST_ID = "inst_id";
    public static final String MANIFEST_LIST_ID = "manifest_list_id";
    public static final String MANIFEST_LIST_DIGEST = "manifest_list_digest";
    public static final String PARENT_MEDIA_TYPE = "parent_media_type";
    public static final String MANIFEST_LIST_SIZE = "manifest_list_size";
    public static final String MANIFEST_LIST_COMPRESSED_SIZE = "manifest_list_compressed_size";
    public static final String MANIFEST_LIST_CREATED = "manifest_list_created";
    public static final String CHILD_MANIFEST_ID = "child_manifest_id";
    public static final String CHILD_DIGEST = "child_digest";
    public static final String OS_ARCH = "os_arch";
    public static final String OS = "os";
    public static final String VARIANT = "variant";
    public static final String CHILD_SIZE = "child_size";
    public static final String CHILD_COMPRESSED_SIZE = "child_compressed_size";
    public static final String CHILD_MEDIA_TYPE = "child_media_type";
    public static final String OS_VERSION = "os_version";
    public static final String FEATURES = "features";
    public static final String CHILD_CREATED = "child_created";
    public static final String ANNOTATIONS = "annotations";
    public static final String CONFIG_DIGEST = "config_digest";

    /** GEN layui column
     * , {field: 'id', title: 'id'}
     * , {field: 'tagName', title: 'tagName'}
     * , {field: 'fullName', title: 'fullName'}
     * , {field: 'repoId', title: 'repoId'}
     * , {field: 'repoName', title: 'repoName'}
     * , {field: 'instId', title: 'instId'}
     * , {field: 'manifestListId', title: 'manifestListId'}
     * , {field: 'manifestListDigest', title: 'manifestListDigest'}
     * , {field: 'parentMediaType', title: 'parentMediaType'}
     * , {field: 'manifestListSize', title: 'manifestListSize'}
     * , {field: 'manifestListCreated', title: 'manifestListCreated'}
     * , {field: 'childManifestId', title: 'childManifestId'}
     * , {field: 'childDigest', title: 'childDigest'}
     * , {field: 'osArch', title: 'osArch'}
     * , {field: 'os', title: 'os'}
     * , {field: 'variant', title: 'variant'}
     * , {field: 'childSize', title: 'childSize'}
     * , {field: 'childMediaType', title: 'childMediaType'}
     * , {field: 'osVersion', title: 'osVersion'}
     * , {field: 'features', title: 'features'}
     * , {field: 'childCreated', title: 'childCreated'}
     * , {field: 'annotations', title: 'annotations'}
     * , {field: 'configDigest', title: 'configDigest'}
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

    public Long getInstId() {
        return this.instId;
    }

    public void setInstId(Long instId) {
        this.instId = instId;
    }

    public Long getManifestListId() {
        return this.manifestListId;
    }

    public void setManifestListId(Long manifestListId) {
        this.manifestListId = manifestListId;
    }

    public String getManifestListDigest() {
        return this.manifestListDigest;
    }

    public void setManifestListDigest(String manifestListDigest) {
        this.manifestListDigest = manifestListDigest;
    }

    public String getParentMediaType() {
        return this.parentMediaType;
    }

    public void setParentMediaType(String parentMediaType) {
        this.parentMediaType = parentMediaType;
    }

    public Long getManifestListSize() {
        return this.manifestListSize;
    }

    public void setManifestListSize(Long manifestListSize) {
        this.manifestListSize = manifestListSize;
    }

    public Long getManifestListCompressedSize() {
        return this.manifestListCompressedSize;
    }

    public void setManifestListCompressedSize(Long manifestListCompressedSize) {
        this.manifestListCompressedSize = manifestListCompressedSize;
    }

    public java.time.LocalDateTime getManifestListCreated() {
        return this.manifestListCreated;
    }

    public void setManifestListCreated(java.time.LocalDateTime manifestListCreated) {
        this.manifestListCreated = manifestListCreated;
    }

    public Long getChildManifestId() {
        return this.childManifestId;
    }

    public void setChildManifestId(Long childManifestId) {
        this.childManifestId = childManifestId;
    }

    public String getChildDigest() {
        return this.childDigest;
    }

    public void setChildDigest(String childDigest) {
        this.childDigest = childDigest;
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

    public String getVariant() {
        return this.variant;
    }

    public void setVariant(String variant) {
        this.variant = variant;
    }

    public Long getChildSize() {
        return this.childSize;
    }

    public void setChildSize(Long childSize) {
        this.childSize = childSize;
    }

    public Long getChildCompressedSize() {
        return this.childCompressedSize;
    }

    public void setChildCompressedSize(Long childCompressedSize) {
        this.childCompressedSize = childCompressedSize;
    }

    public String getChildMediaType() {
        return this.childMediaType;
    }

    public void setChildMediaType(String childMediaType) {
        this.childMediaType = childMediaType;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public void setOsVersion(String osVersion) {
        this.osVersion = osVersion;
    }

    public String getFeatures() {
        return this.features;
    }

    public void setFeatures(String features) {
        this.features = features;
    }

    public java.time.LocalDateTime getChildCreated() {
        return this.childCreated;
    }

    public void setChildCreated(java.time.LocalDateTime childCreated) {
        this.childCreated = childCreated;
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
        if (!(o instanceof ArtifactManifestOciView)) {
            return false;
        }
        ArtifactManifestOciView other = (ArtifactManifestOciView) o;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.tagName, other.tagName)
                && Objects.equals(this.fullName, other.fullName)
                && Objects.equals(this.repoId, other.repoId)
                && Objects.equals(this.repoName, other.repoName)
                && Objects.equals(this.instId, other.instId)
                && Objects.equals(this.manifestListId, other.manifestListId)
                && Objects.equals(this.manifestListDigest, other.manifestListDigest)
                && Objects.equals(this.parentMediaType, other.parentMediaType)
                && Objects.equals(this.manifestListSize, other.manifestListSize)
                && Objects.equals(this.manifestListCompressedSize, other.manifestListCompressedSize)
                && Objects.equals(this.manifestListCreated, other.manifestListCreated)
                && Objects.equals(this.childManifestId, other.childManifestId)
                && Objects.equals(this.childDigest, other.childDigest)
                && Objects.equals(this.osArch, other.osArch)
                && Objects.equals(this.os, other.os)
                && Objects.equals(this.variant, other.variant)
                && Objects.equals(this.childSize, other.childSize)
                && Objects.equals(this.childCompressedSize, other.childCompressedSize)
                && Objects.equals(this.childMediaType, other.childMediaType)
                && Objects.equals(this.osVersion, other.osVersion)
                && Objects.equals(this.features, other.features)
                && Objects.equals(this.childCreated, other.childCreated)
                && Objects.equals(this.annotations, other.annotations)
                && Objects.equals(this.configDigest, other.configDigest)
                && Objects.equals(this.instName, other.instName);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.id);
        result = 31 * result + Objects.hashCode(this.tagName);
        result = 31 * result + Objects.hashCode(this.fullName);
        result = 31 * result + Objects.hashCode(this.repoId);
        result = 31 * result + Objects.hashCode(this.repoName);
        result = 31 * result + Objects.hashCode(this.instId);
        result = 31 * result + Objects.hashCode(this.manifestListId);
        result = 31 * result + Objects.hashCode(this.manifestListDigest);
        result = 31 * result + Objects.hashCode(this.parentMediaType);
        result = 31 * result + Objects.hashCode(this.manifestListSize);
        result = 31 * result + Objects.hashCode(this.manifestListCompressedSize);
        result = 31 * result + Objects.hashCode(this.manifestListCreated);
        result = 31 * result + Objects.hashCode(this.childManifestId);
        result = 31 * result + Objects.hashCode(this.childDigest);
        result = 31 * result + Objects.hashCode(this.osArch);
        result = 31 * result + Objects.hashCode(this.os);
        result = 31 * result + Objects.hashCode(this.variant);
        result = 31 * result + Objects.hashCode(this.childSize);
        result = 31 * result + Objects.hashCode(this.childCompressedSize);
        result = 31 * result + Objects.hashCode(this.childMediaType);
        result = 31 * result + Objects.hashCode(this.osVersion);
        result = 31 * result + Objects.hashCode(this.features);
        result = 31 * result + Objects.hashCode(this.childCreated);
        result = 31 * result + Objects.hashCode(this.annotations);
        result = 31 * result + Objects.hashCode(this.configDigest);
        result = 31 * result + Objects.hashCode(this.instName);
        return result;
    }

    @Override
    public String toString() {
        return "ArtifactManifestOciView(" + "id=" + this.id + ", tagName=" + this.tagName + ", fullName="
                + this.fullName + ", repoId=" + this.repoId + ", repoName=" + this.repoName + ", instId=" + this.instId
                + ", manifestListId=" + this.manifestListId + ", manifestListDigest=" + this.manifestListDigest
                + ", parentMediaType=" + this.parentMediaType + ", manifestListSize=" + this.manifestListSize
                + ", manifestListCompressedSize=" + this.manifestListCompressedSize + ", manifestListCreated="
                + this.manifestListCreated + ", childManifestId=" + this.childManifestId + ", childDigest="
                + this.childDigest + ", osArch=" + this.osArch + ", os=" + this.os + ", variant=" + this.variant
                + ", childSize=" + this.childSize + ", childCompressedSize=" + this.childCompressedSize
                + ", childMediaType=" + this.childMediaType + ", osVersion=" + this.osVersion + ", features="
                + this.features + ", childCreated=" + this.childCreated + ", annotations=" + this.annotations
                + ", configDigest=" + this.configDigest + ", instName=" + this.instName + ")";
    }

    public ArtifactManifestOciView() {}
}
