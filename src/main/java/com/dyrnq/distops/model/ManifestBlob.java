package com.dyrnq.distops.model;

import java.io.Serializable;
import java.util.Objects;
import org.noear.wood.annotation.Column;
import org.noear.wood.annotation.PrimaryKey;
import org.noear.wood.annotation.Table;

@Table("manifest_blob")
public class ManifestBlob implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final String TABLE_NAME = "manifest_blob";

    @PrimaryKey
    @Column("id")
    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    public Long id;

    @Column("manifest_id")
    public Long manifestId;

    @Column("blob_id")
    public Long blobId;

    public static final String ID = "id";
    public static final String MANIFEST_ID = "manifest_id";
    public static final String BLOB_ID = "blob_id";

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getManifestId() {
        return this.manifestId;
    }

    public void setManifestId(Long manifestId) {
        this.manifestId = manifestId;
    }

    public Long getBlobId() {
        return this.blobId;
    }

    public void setBlobId(Long blobId) {
        this.blobId = blobId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ManifestBlob)) {
            return false;
        }
        ManifestBlob other = (ManifestBlob) o;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.manifestId, other.manifestId)
                && Objects.equals(this.blobId, other.blobId);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.id);
        result = 31 * result + Objects.hashCode(this.manifestId);
        result = 31 * result + Objects.hashCode(this.blobId);
        return result;
    }

    @Override
    public String toString() {
        return "ManifestBlob(" + "id=" + this.id + ", manifestId=" + this.manifestId + ", blobId=" + this.blobId + ")";
    }

    public ManifestBlob() {}
}
