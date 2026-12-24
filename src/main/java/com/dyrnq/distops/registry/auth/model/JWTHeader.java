package com.dyrnq.distops.registry.auth.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

public class JWTHeader {
    @JsonProperty("typ")
    private String type;

    @JsonProperty("alg")
    private String algorithm;

    @JsonProperty("kid")
    private String keyId;

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAlgorithm() {
        return this.algorithm;
    }

    public void setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
    }

    public String getKeyId() {
        return this.keyId;
    }

    public void setKeyId(String keyId) {
        this.keyId = keyId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof JWTHeader)) {
            return false;
        }
        JWTHeader other = (JWTHeader) o;
        return Objects.equals(this.type, other.type)
                && Objects.equals(this.algorithm, other.algorithm)
                && Objects.equals(this.keyId, other.keyId);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.type);
        result = 31 * result + Objects.hashCode(this.algorithm);
        result = 31 * result + Objects.hashCode(this.keyId);
        return result;
    }

    @Override
    public String toString() {
        return "JWTHeader(" + "type=" + this.type + ", algorithm=" + this.algorithm + ", keyId=" + this.keyId + ")";
    }

    public JWTHeader() {}

    public JWTHeader(String type, String algorithm, String keyId) {
        this.type = type;
        this.algorithm = algorithm;
        this.keyId = keyId;
    }

    public static JWTHeaderBuilder builder() {
        return new JWTHeaderBuilder();
    }

    public static class JWTHeaderBuilder {
        JWTHeaderBuilder() {}

        private String type;
        private String algorithm;
        private String keyId;

        public JWTHeaderBuilder type(String type) {
            this.type = type;
            return this;
        }

        public JWTHeaderBuilder algorithm(String algorithm) {
            this.algorithm = algorithm;
            return this;
        }

        public JWTHeaderBuilder keyId(String keyId) {
            this.keyId = keyId;
            return this;
        }

        public JWTHeader build() {
            return new JWTHeader(this.type, this.algorithm, this.keyId);
        }

        @Override
        public String toString() {
            return "JWTHeader.JWTHeaderBuilder(" + "type=" + this.type + ", algorithm=" + this.algorithm + ", keyId="
                    + this.keyId + ")";
        }
    }
}
