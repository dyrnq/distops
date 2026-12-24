package com.dyrnq.distops.model;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;
import org.noear.wood.annotation.Column;
import org.noear.wood.annotation.PrimaryKey;
import org.noear.wood.annotation.Table;

/** JTI blacklist entry for revoked refresh tokens. */
@Table("refresh_token_revocation")
public class RefreshTokenRevocation implements Serializable {

    private static final long serialVersionUID = 1L;
    public static final String TABLE_NAME = "refresh_token_revocation";

    @PrimaryKey
    @Column("jti")
    public String jti;

    @PrimaryKey
    @Column("inst_id")
    public Long instId;

    @Column("username")
    public String username;

    @Column("revoked_at")
    public Date revokedAt;

    @Column("expires_at")
    public Date expiresAt;

    public String getJti() {
        return this.jti;
    }

    public void setJti(String jti) {
        this.jti = jti;
    }

    public Long getInstId() {
        return this.instId;
    }

    public void setInstId(Long instId) {
        this.instId = instId;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Date getRevokedAt() {
        return this.revokedAt;
    }

    public void setRevokedAt(Date revokedAt) {
        this.revokedAt = revokedAt;
    }

    public Date getExpiresAt() {
        return this.expiresAt;
    }

    public void setExpiresAt(Date expiresAt) {
        this.expiresAt = expiresAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RefreshTokenRevocation)) {
            return false;
        }
        RefreshTokenRevocation other = (RefreshTokenRevocation) o;
        return Objects.equals(this.jti, other.jti)
                && Objects.equals(this.instId, other.instId)
                && Objects.equals(this.username, other.username)
                && Objects.equals(this.revokedAt, other.revokedAt)
                && Objects.equals(this.expiresAt, other.expiresAt);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.jti);
        result = 31 * result + Objects.hashCode(this.instId);
        result = 31 * result + Objects.hashCode(this.username);
        result = 31 * result + Objects.hashCode(this.revokedAt);
        result = 31 * result + Objects.hashCode(this.expiresAt);
        return result;
    }

    @Override
    public String toString() {
        return "RefreshTokenRevocation(" + "jti=" + this.jti + ", instId=" + this.instId + ", username=" + this.username
                + ", revokedAt=" + this.revokedAt + ", expiresAt=" + this.expiresAt + ")";
    }

    public RefreshTokenRevocation() {}
}
