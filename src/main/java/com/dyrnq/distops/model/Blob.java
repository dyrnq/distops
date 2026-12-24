package com.dyrnq.distops.model;

import java.io.Serializable;
import java.util.Objects;
import org.noear.wood.annotation.Column;
import org.noear.wood.annotation.PrimaryKey;
import org.noear.wood.annotation.Table;

@Table("blob")
public class Blob implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final String TABLE_NAME = "blob";

    @PrimaryKey
    @Column("id")
    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    public Long id;

    @Column("inst_id")
    public Long instId;

    @Column("digest")
    public String digest;

    @Column("size")
    public Long size;

    @Column("media_type")
    public String mediaType;

    @Column("created")
    public java.time.LocalDateTime created;

    @Column("status")
    public String status;

    public static final String ID = "id";
    public static final String INST_ID = "inst_id";
    public static final String DIGEST = "digest";
    public static final String SIZE = "size";
    public static final String MEDIA_TYPE = "media_type";
    public static final String CREATED = "created";
    public static final String STATUS = "status";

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

    public String getDigest() {
        return this.digest;
    }

    public void setDigest(String digest) {
        this.digest = digest;
    }

    public Long getSize() {
        return this.size;
    }

    public void setSize(Long size) {
        this.size = size;
    }

    public String getMediaType() {
        return this.mediaType;
    }

    public void setMediaType(String mediaType) {
        this.mediaType = mediaType;
    }

    public java.time.LocalDateTime getCreated() {
        return this.created;
    }

    public void setCreated(java.time.LocalDateTime created) {
        this.created = created;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Blob)) {
            return false;
        }
        Blob other = (Blob) o;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.instId, other.instId)
                && Objects.equals(this.digest, other.digest)
                && Objects.equals(this.size, other.size)
                && Objects.equals(this.mediaType, other.mediaType)
                && Objects.equals(this.created, other.created)
                && Objects.equals(this.status, other.status);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.id);
        result = 31 * result + Objects.hashCode(this.instId);
        result = 31 * result + Objects.hashCode(this.digest);
        result = 31 * result + Objects.hashCode(this.size);
        result = 31 * result + Objects.hashCode(this.mediaType);
        result = 31 * result + Objects.hashCode(this.created);
        result = 31 * result + Objects.hashCode(this.status);
        return result;
    }

    @Override
    public String toString() {
        return "Blob(" + "id=" + this.id + ", instId=" + this.instId + ", digest=" + this.digest + ", size=" + this.size
                + ", mediaType=" + this.mediaType + ", created=" + this.created + ", status=" + this.status + ")";
    }

    public Blob() {}
}
