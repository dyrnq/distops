package com.dyrnq.distops.model;

import java.io.Serializable;
import java.util.Objects;
import org.noear.wood.annotation.*;

// import io.swagger.v3.oas.annotations.media.Schema;

@Table("inst")
// inst
// @Schema(name = "Inst", description = "inst")
public class Inst implements Serializable {

    private static final long serialVersionUID = 1L;
    public static final String TABLE_NAME = "inst";

    @PrimaryKey
    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("id")
    // @Schema(description = "")
    //
    // BIGINT
    // 19
    public Long id;

    @Column("name")
    // @Schema(description = "")
    //
    // VARCHAR
    // 256
    public String name;

    @Column("port")
    // @Schema(description = "")
    //
    // INT
    // 10
    public Integer port;

    @Column("log_level")
    // @Schema(description = "")
    //
    // VARCHAR
    // 256
    public String logLevel;

    @Column("os_arch")
    // @Schema(description = "")
    //
    // VARCHAR
    // 256
    public String osArch;

    @Column("extra_yaml")
    // @Schema(description = "")
    //
    // VARCHAR
    // 5,000
    public String extraYaml;

    @Column("autostart")
    // @Schema(description = "")
    //
    // INT
    // 10
    public Integer autostart;

    @Column("autorestart")
    // @Schema(description = "")
    //
    // INT
    // 10
    public Integer autorestart;

    @Column("enabled")
    // @Schema(description = "")
    //
    // INT
    // 10
    public Integer enabled;

    @com.fasterxml.jackson.databind.annotation.JsonSerialize(
            using = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.class)
    @Column("pid")
    // @Schema(description = "")
    //
    // BIGINT
    // 19
    public Long pid;

    @Column("auth")
    // @Schema(description = "/silly/token/htpasswd/None")
    // /silly/token/htpasswd/None
    // VARCHAR
    // 20
    public String auth;

    @Column("auth_realm")
    // @Schema(description = "")
    //
    // VARCHAR
    // 512
    public String authRealm;

    @Column("auth_service")
    // @Schema(description = "")
    //
    // VARCHAR
    // 512
    public String authService;

    @Column("auth_issuer")
    // @Schema(description = "")
    //
    // VARCHAR
    // 512
    public String authIssuer;

    @Column("auth_private_key")
    // @Schema(description = "Private key for token signing (PEM format)")
    // Private key for token signing (PEM format)
    // TEXT
    // 65,535
    public String authPrivateKey;

    @Column("auth_public_key")
    // @Schema(description = "Public key for token verification (PEM format)")
    // Public key for token verification (PEM format)
    // TEXT
    // 65,535
    public String authPublicKey;

    @Column("auth_jwks_json")
    // @Schema(description = "JWKS JSON content for token verification")
    // JWKS JSON content for token verification
    // TEXT
    // 65,535
    public String authJwksJson;

    @Column("auth_key_type")
    // @Schema(description = "Key type: EC or RSA")
    // Key type: EC or RSA
    // VARCHAR
    // 20
    public String authKeyType;

    @Column("auth_key_alg")
    // @Schema(description = "Key algorithm: ES256, ES384, ES512, RS256, RS384, RS512")
    // Key algorithm: ES256, ES384, ES512, RS256, RS384, RS512
    // VARCHAR
    // 20
    public String authKeyAlg;

    @Column("proxy_username")
    // @Schema(description = "")
    //
    // VARCHAR
    // 256
    public String proxyUsername;

    @Column("proxy_password")
    // @Schema(description = "")
    //
    // VARCHAR
    // 256
    public String proxyPassword;

    @Column("proxy_ttl")
    // @Schema(description = "")
    //
    // VARCHAR
    // 256
    public String proxyTtl;

    @Column("proxy_remoteurl")
    // @Schema(description = "")
    //
    // VARCHAR
    // 512
    public String proxyRemoteurl;

    @Column("env")
    // @Schema(description = "")
    //
    // VARCHAR
    // 512
    public String env;

    @Column("updated_at")
    // 更新时间
    // DATETIME
    // 26
    public java.time.LocalDateTime updatedAt;

    public static final String ID = "id";
    public static final String NAME = "name";
    public static final String PORT = "port";
    public static final String LOG_LEVEL = "log_level";
    public static final String OS_ARCH = "os_arch";
    public static final String EXTRA_YAML = "extra_yaml";
    public static final String AUTOSTART = "autostart";
    public static final String AUTORESTART = "autorestart";
    public static final String ENABLED = "enabled";
    public static final String PID = "pid";
    public static final String AUTH = "auth";
    public static final String AUTH_REALM = "auth_realm";
    public static final String AUTH_SERVICE = "auth_service";
    public static final String AUTH_ISSUER = "auth_issuer";
    public static final String AUTH_PRIVATE_KEY = "auth_private_key";
    public static final String AUTH_PUBLIC_KEY = "auth_public_key";
    public static final String AUTH_JWKS_JSON = "auth_jwks_json";
    public static final String AUTH_KEY_TYPE = "auth_key_type";
    public static final String AUTH_KEY_ALG = "auth_key_alg";
    public static final String PROXY_USERNAME = "proxy_username";
    public static final String PROXY_PASSWORD = "proxy_password";
    public static final String PROXY_TTL = "proxy_ttl";
    public static final String PROXY_REMOTEURL = "proxy_remoteurl";
    public static final String ENV = "env";
    public static final String UPDATED_AT = "updated_at";

    /** GEN layui column
     * , {field: 'id', title: 'id'}
     * , {field: 'name', title: 'name'}
     * , {field: 'port', title: 'port'}
     * , {field: 'logLevel', title: 'logLevel'}
     * , {field: 'osArch', title: 'osArch'}
     * , {field: 'extraYaml', title: 'extraYaml'}
     * , {field: 'autostart', title: 'autostart'}
     * , {field: 'autorestart', title: 'autorestart'}
     * , {field: 'enabled', title: 'enabled'}
     * , {field: 'pid', title: 'pid'}
     * , {field: 'auth', title: 'auth'}
     * , {field: 'authRealm', title: 'authRealm'}
     * , {field: 'authService', title: 'authService'}
     * , {field: 'authIssuer', title: 'authIssuer'}
     * , {field: 'authPrivateKey', title: 'authPrivateKey'}
     * , {field: 'authPublicKey', title: 'authPublicKey'}
     * , {field: 'authJwksJson', title: 'authJwksJson'}
     * , {field: 'authKeyType', title: 'authKeyType'}
     * , {field: 'authKeyAlg', title: 'authKeyAlg'}
     * , {field: 'proxyUsername', title: 'proxyUsername'}
     * , {field: 'proxyPassword', title: 'proxyPassword'}
     * , {field: 'proxyTtl', title: 'proxyTtl'}
     * , {field: 'proxyRemoteurl', title: 'proxyRemoteurl'}
     * , {field: 'env', title: 'env'}
     **/

    // Customize BEGIN

    // Customize END

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getPort() {
        return this.port;
    }

    public void setPort(Integer port) {
        this.port = port;
    }

    public String getLogLevel() {
        return this.logLevel;
    }

    public void setLogLevel(String logLevel) {
        this.logLevel = logLevel;
    }

    public String getOsArch() {
        return this.osArch;
    }

    public void setOsArch(String osArch) {
        this.osArch = osArch;
    }

    public String getExtraYaml() {
        return this.extraYaml;
    }

    public void setExtraYaml(String extraYaml) {
        this.extraYaml = extraYaml;
    }

    public Integer getAutostart() {
        return this.autostart;
    }

    public void setAutostart(Integer autostart) {
        this.autostart = autostart;
    }

    public Integer getAutorestart() {
        return this.autorestart;
    }

    public void setAutorestart(Integer autorestart) {
        this.autorestart = autorestart;
    }

    public Integer getEnabled() {
        return this.enabled;
    }

    public void setEnabled(Integer enabled) {
        this.enabled = enabled;
    }

    public Long getPid() {
        return this.pid;
    }

    public void setPid(Long pid) {
        this.pid = pid;
    }

    public String getAuth() {
        return this.auth;
    }

    public void setAuth(String auth) {
        this.auth = auth;
    }

    public String getAuthRealm() {
        return this.authRealm;
    }

    public void setAuthRealm(String authRealm) {
        this.authRealm = authRealm;
    }

    public String getAuthService() {
        return this.authService;
    }

    public void setAuthService(String authService) {
        this.authService = authService;
    }

    public String getAuthIssuer() {
        return this.authIssuer;
    }

    public void setAuthIssuer(String authIssuer) {
        this.authIssuer = authIssuer;
    }

    public String getAuthPrivateKey() {
        return this.authPrivateKey;
    }

    public void setAuthPrivateKey(String authPrivateKey) {
        this.authPrivateKey = authPrivateKey;
    }

    public String getAuthPublicKey() {
        return this.authPublicKey;
    }

    public void setAuthPublicKey(String authPublicKey) {
        this.authPublicKey = authPublicKey;
    }

    public String getAuthJwksJson() {
        return this.authJwksJson;
    }

    public void setAuthJwksJson(String authJwksJson) {
        this.authJwksJson = authJwksJson;
    }

    public String getAuthKeyType() {
        return this.authKeyType;
    }

    public void setAuthKeyType(String authKeyType) {
        this.authKeyType = authKeyType;
    }

    public String getAuthKeyAlg() {
        return this.authKeyAlg;
    }

    public void setAuthKeyAlg(String authKeyAlg) {
        this.authKeyAlg = authKeyAlg;
    }

    public String getProxyUsername() {
        return this.proxyUsername;
    }

    public void setProxyUsername(String proxyUsername) {
        this.proxyUsername = proxyUsername;
    }

    public String getProxyPassword() {
        return this.proxyPassword;
    }

    public void setProxyPassword(String proxyPassword) {
        this.proxyPassword = proxyPassword;
    }

    public String getProxyTtl() {
        return this.proxyTtl;
    }

    public void setProxyTtl(String proxyTtl) {
        this.proxyTtl = proxyTtl;
    }

    public String getProxyRemoteurl() {
        return this.proxyRemoteurl;
    }

    public void setProxyRemoteurl(String proxyRemoteurl) {
        this.proxyRemoteurl = proxyRemoteurl;
    }

    public String getEnv() {
        return this.env;
    }

    public void setEnv(String env) {
        this.env = env;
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
        if (!(o instanceof Inst)) {
            return false;
        }
        Inst other = (Inst) o;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.name, other.name)
                && Objects.equals(this.port, other.port)
                && Objects.equals(this.logLevel, other.logLevel)
                && Objects.equals(this.osArch, other.osArch)
                && Objects.equals(this.extraYaml, other.extraYaml)
                && Objects.equals(this.autostart, other.autostart)
                && Objects.equals(this.autorestart, other.autorestart)
                && Objects.equals(this.enabled, other.enabled)
                && Objects.equals(this.pid, other.pid)
                && Objects.equals(this.auth, other.auth)
                && Objects.equals(this.authRealm, other.authRealm)
                && Objects.equals(this.authService, other.authService)
                && Objects.equals(this.authIssuer, other.authIssuer)
                && Objects.equals(this.authPrivateKey, other.authPrivateKey)
                && Objects.equals(this.authPublicKey, other.authPublicKey)
                && Objects.equals(this.authJwksJson, other.authJwksJson)
                && Objects.equals(this.authKeyType, other.authKeyType)
                && Objects.equals(this.authKeyAlg, other.authKeyAlg)
                && Objects.equals(this.proxyUsername, other.proxyUsername)
                && Objects.equals(this.proxyPassword, other.proxyPassword)
                && Objects.equals(this.proxyTtl, other.proxyTtl)
                && Objects.equals(this.proxyRemoteurl, other.proxyRemoteurl)
                && Objects.equals(this.env, other.env)
                && Objects.equals(this.updatedAt, other.updatedAt);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.id);
        result = 31 * result + Objects.hashCode(this.name);
        result = 31 * result + Objects.hashCode(this.port);
        result = 31 * result + Objects.hashCode(this.logLevel);
        result = 31 * result + Objects.hashCode(this.osArch);
        result = 31 * result + Objects.hashCode(this.extraYaml);
        result = 31 * result + Objects.hashCode(this.autostart);
        result = 31 * result + Objects.hashCode(this.autorestart);
        result = 31 * result + Objects.hashCode(this.enabled);
        result = 31 * result + Objects.hashCode(this.pid);
        result = 31 * result + Objects.hashCode(this.auth);
        result = 31 * result + Objects.hashCode(this.authRealm);
        result = 31 * result + Objects.hashCode(this.authService);
        result = 31 * result + Objects.hashCode(this.authIssuer);
        result = 31 * result + Objects.hashCode(this.authPrivateKey);
        result = 31 * result + Objects.hashCode(this.authPublicKey);
        result = 31 * result + Objects.hashCode(this.authJwksJson);
        result = 31 * result + Objects.hashCode(this.authKeyType);
        result = 31 * result + Objects.hashCode(this.authKeyAlg);
        result = 31 * result + Objects.hashCode(this.proxyUsername);
        result = 31 * result + Objects.hashCode(this.proxyPassword);
        result = 31 * result + Objects.hashCode(this.proxyTtl);
        result = 31 * result + Objects.hashCode(this.proxyRemoteurl);
        result = 31 * result + Objects.hashCode(this.env);
        result = 31 * result + Objects.hashCode(this.updatedAt);
        return result;
    }

    @Override
    public String toString() {
        return "Inst(" + "id=" + this.id + ", name=" + this.name + ", port=" + this.port + ", logLevel=" + this.logLevel
                + ", osArch=" + this.osArch + ", extraYaml=" + this.extraYaml + ", autostart=" + this.autostart
                + ", autorestart=" + this.autorestart + ", enabled=" + this.enabled + ", pid=" + this.pid + ", auth="
                + this.auth + ", authRealm=" + this.authRealm + ", authService=" + this.authService + ", authIssuer="
                + this.authIssuer + ", authPrivateKey=" + this.authPrivateKey + ", authPublicKey=" + this.authPublicKey
                + ", authJwksJson=" + this.authJwksJson + ", authKeyType=" + this.authKeyType + ", authKeyAlg="
                + this.authKeyAlg + ", proxyUsername=" + this.proxyUsername + ", proxyPassword=" + this.proxyPassword
                + ", proxyTtl=" + this.proxyTtl + ", proxyRemoteurl=" + this.proxyRemoteurl + ", env=" + this.env
                + ", updatedAt=" + this.updatedAt + ")";
    }

    public Inst() {}
}
