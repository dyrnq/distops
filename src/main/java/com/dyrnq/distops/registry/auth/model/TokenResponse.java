package com.dyrnq.distops.registry.auth.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;
import org.noear.snack4.annotation.ONodeAttr;

public class TokenResponse {
    @JsonProperty("access_token")
    @ONodeAttr(name = "access_token")
    private String accessToken;

    @JsonProperty("token")
    @ONodeAttr(name = "token")
    private String token;

    @JsonProperty("expires_in")
    @ONodeAttr(name = "expires_in")
    private Integer expiresIn;

    @JsonProperty("issued_at")
    @ONodeAttr(name = "issued_at")
    private String issuedAt;

    @JsonProperty("refresh_token")
    @ONodeAttr(name = "refresh_token")
    private String refreshToken;

    public String getAccessToken() {
        return this.accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Integer getExpiresIn() {
        return this.expiresIn;
    }

    public void setExpiresIn(Integer expiresIn) {
        this.expiresIn = expiresIn;
    }

    public String getIssuedAt() {
        return this.issuedAt;
    }

    public void setIssuedAt(String issuedAt) {
        this.issuedAt = issuedAt;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TokenResponse)) {
            return false;
        }
        TokenResponse other = (TokenResponse) o;
        return Objects.equals(this.accessToken, other.accessToken)
                && Objects.equals(this.token, other.token)
                && Objects.equals(this.expiresIn, other.expiresIn)
                && Objects.equals(this.issuedAt, other.issuedAt)
                && Objects.equals(this.refreshToken, other.refreshToken);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.accessToken);
        result = 31 * result + Objects.hashCode(this.token);
        result = 31 * result + Objects.hashCode(this.expiresIn);
        result = 31 * result + Objects.hashCode(this.issuedAt);
        result = 31 * result + Objects.hashCode(this.refreshToken);
        return result;
    }

    @Override
    public String toString() {
        return "TokenResponse(" + "accessToken=" + this.accessToken + ", token=" + this.token + ", expiresIn="
                + this.expiresIn + ", issuedAt=" + this.issuedAt + ", refreshToken=" + this.refreshToken + ")";
    }

    public TokenResponse() {}

    public TokenResponse(String accessToken, String token, Integer expiresIn, String issuedAt, String refreshToken) {
        this.accessToken = accessToken;
        this.token = token;
        this.expiresIn = expiresIn;
        this.issuedAt = issuedAt;
        this.refreshToken = refreshToken;
    }

    public static TokenResponseBuilder builder() {
        return new TokenResponseBuilder();
    }

    public static class TokenResponseBuilder {
        TokenResponseBuilder() {}

        private String accessToken;
        private String token;
        private Integer expiresIn;
        private String issuedAt;
        private String refreshToken;

        public TokenResponseBuilder accessToken(String accessToken) {
            this.accessToken = accessToken;
            return this;
        }

        public TokenResponseBuilder token(String token) {
            this.token = token;
            return this;
        }

        public TokenResponseBuilder expiresIn(Integer expiresIn) {
            this.expiresIn = expiresIn;
            return this;
        }

        public TokenResponseBuilder issuedAt(String issuedAt) {
            this.issuedAt = issuedAt;
            return this;
        }

        public TokenResponseBuilder refreshToken(String refreshToken) {
            this.refreshToken = refreshToken;
            return this;
        }

        public TokenResponse build() {
            return new TokenResponse(this.accessToken, this.token, this.expiresIn, this.issuedAt, this.refreshToken);
        }

        @Override
        public String toString() {
            return "TokenResponse.TokenResponseBuilder(" + "accessToken=" + this.accessToken + ", token=" + this.token
                    + ", expiresIn=" + this.expiresIn + ", issuedAt=" + this.issuedAt + ", refreshToken="
                    + this.refreshToken + ")";
        }
    }
}
