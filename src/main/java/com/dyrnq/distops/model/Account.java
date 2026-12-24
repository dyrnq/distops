package com.dyrnq.distops.model;

import java.io.Serializable;
import java.util.Objects;
import org.noear.wood.annotation.*;

// import io.swagger.v3.oas.annotations.media.Schema;

@Table("account")
// User accounts for Docker Registry authentication
// @Schema(name = "Account", description = "User accounts for Docker Registry authentication")
public class Account implements Serializable {

    private static final long serialVersionUID = 1L;
    public static final String TABLE_NAME = "account";

    @PrimaryKey
    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("id")
    // @Schema(description = "Primary key")
    // Primary key
    // BIGINT
    // 19
    public Long id;

    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("inst_id")
    // @Schema(description = "Instance ID")
    // Instance ID
    // BIGINT
    // 19
    public Long instId;

    @Column("username")
    // @Schema(description = "Username")
    // Username
    // VARCHAR
    // 500
    public String username;

    @Column("password")
    // @Schema(description = "Password (plain text, optional)")
    // Password (plain text, optional)
    // VARCHAR
    // 500
    public String password;

    @Column("hashpw")
    // @Schema(description = "BCrypt password hash")
    // BCrypt password hash
    // VARCHAR
    // 500
    public String hashpw;

    @Column("acl")
    // @Schema(description = "ACL (Access Control List) configuration")
    // ACL (Access Control List) configuration
    // JSON
    // 1,073,741,824
    public String acl;

    @Column("enabled")
    // @Schema(description = "Enable status: 1=enabled, 0=disabled")
    // Enable status: 1=enabled, 0=disabled
    // INT
    // 10
    public Integer enabled;

    @Column("created_at")
    // @Schema(description = "Creation timestamp")
    // Creation timestamp
    // DATETIME
    // 19
    public java.time.LocalDateTime createdAt;

    @Column("updated_at")
    // @Schema(description = "Update timestamp")
    // Update timestamp
    // DATETIME
    // 19
    public java.time.LocalDateTime updatedAt;

    public static final String ID = "id";
    public static final String INST_ID = "inst_id";
    public static final String USERNAME = "username";
    public static final String PASSWORD = "password";
    public static final String HASHPW = "hashpw";
    public static final String ACL = "acl";
    public static final String ENABLED = "enabled";
    public static final String CREATED_AT = "created_at";
    public static final String UPDATED_AT = "updated_at";

    /** GEN layui column
     * , {field: 'id', title: 'id'}
     * , {field: 'instId', title: 'instId'}
     * , {field: 'username', title: 'username'}
     * , {field: 'password', title: 'password'}
     * , {field: 'hashpw', title: 'hashpw'}
     * , {field: 'acl', title: 'acl'}
     * , {field: 'enabled', title: 'enabled'}
     * , {field: 'createdAt', title: 'createdAt'}
     * , {field: 'updatedAt', title: 'updatedAt'}
     **/

    // Customize BEGIN
    @Column("inst_name")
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

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getHashpw() {
        return this.hashpw;
    }

    public void setHashpw(String hashpw) {
        this.hashpw = hashpw;
    }

    public String getAcl() {
        return this.acl;
    }

    public void setAcl(String acl) {
        this.acl = acl;
    }

    public Integer getEnabled() {
        return this.enabled;
    }

    public void setEnabled(Integer enabled) {
        this.enabled = enabled;
    }

    public java.time.LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    public void setCreatedAt(java.time.LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public java.time.LocalDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public void setUpdatedAt(java.time.LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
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
        if (!(o instanceof Account)) {
            return false;
        }
        Account other = (Account) o;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.instId, other.instId)
                && Objects.equals(this.username, other.username)
                && Objects.equals(this.password, other.password)
                && Objects.equals(this.hashpw, other.hashpw)
                && Objects.equals(this.acl, other.acl)
                && Objects.equals(this.enabled, other.enabled)
                && Objects.equals(this.createdAt, other.createdAt)
                && Objects.equals(this.updatedAt, other.updatedAt)
                && Objects.equals(this.instName, other.instName);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.id);
        result = 31 * result + Objects.hashCode(this.instId);
        result = 31 * result + Objects.hashCode(this.username);
        result = 31 * result + Objects.hashCode(this.password);
        result = 31 * result + Objects.hashCode(this.hashpw);
        result = 31 * result + Objects.hashCode(this.acl);
        result = 31 * result + Objects.hashCode(this.enabled);
        result = 31 * result + Objects.hashCode(this.createdAt);
        result = 31 * result + Objects.hashCode(this.updatedAt);
        result = 31 * result + Objects.hashCode(this.instName);
        return result;
    }

    @Override
    public String toString() {
        return "Account(" + "id=" + this.id + ", instId=" + this.instId + ", username=" + this.username + ", password="
                + this.password + ", hashpw=" + this.hashpw + ", acl=" + this.acl + ", enabled=" + this.enabled
                + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", instName=" + this.instName
                + ")";
    }

    public Account() {}
}
