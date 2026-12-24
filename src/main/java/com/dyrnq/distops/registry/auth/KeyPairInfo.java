package com.dyrnq.distops.registry.auth;

import java.util.Objects;

/**
 * Key pair information for token authentication
 */
public class KeyPairInfo {

    /**
     * Key type: EC, RSA or oct (HMAC)
     */
    private String keyType;

    /**
     * Key algorithm: ES256, ES384, ES512, RS256, RS384, RS512, HS256, HS384, HS512
     */
    private String algorithm;

    /**
     * Private key in PEM format (or Base64 secret for HMAC)
     */
    private String privateKeyPem;

    /**
     * Public key in PEM format (or Base64 secret for HMAC)
     */
    private String publicKeyPem;

    /**
     * JWKS JSON content
     */
    private String jwksJson;

    /**
     * Key ID (kid) for JWT header
     */
    private String kid;

    public String getKeyType() {
        return this.keyType;
    }

    public void setKeyType(String keyType) {
        this.keyType = keyType;
    }

    public String getAlgorithm() {
        return this.algorithm;
    }

    public void setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
    }

    public String getPrivateKeyPem() {
        return this.privateKeyPem;
    }

    public void setPrivateKeyPem(String privateKeyPem) {
        this.privateKeyPem = privateKeyPem;
    }

    public String getPublicKeyPem() {
        return this.publicKeyPem;
    }

    public void setPublicKeyPem(String publicKeyPem) {
        this.publicKeyPem = publicKeyPem;
    }

    public String getJwksJson() {
        return this.jwksJson;
    }

    public void setJwksJson(String jwksJson) {
        this.jwksJson = jwksJson;
    }

    public String getKid() {
        return this.kid;
    }

    public void setKid(String kid) {
        this.kid = kid;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof KeyPairInfo)) {
            return false;
        }
        KeyPairInfo other = (KeyPairInfo) o;
        return Objects.equals(this.keyType, other.keyType)
                && Objects.equals(this.algorithm, other.algorithm)
                && Objects.equals(this.privateKeyPem, other.privateKeyPem)
                && Objects.equals(this.publicKeyPem, other.publicKeyPem)
                && Objects.equals(this.jwksJson, other.jwksJson)
                && Objects.equals(this.kid, other.kid);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.keyType);
        result = 31 * result + Objects.hashCode(this.algorithm);
        result = 31 * result + Objects.hashCode(this.privateKeyPem);
        result = 31 * result + Objects.hashCode(this.publicKeyPem);
        result = 31 * result + Objects.hashCode(this.jwksJson);
        result = 31 * result + Objects.hashCode(this.kid);
        return result;
    }

    @Override
    public String toString() {
        return "KeyPairInfo(" + "keyType=" + this.keyType + ", algorithm=" + this.algorithm + ", privateKeyPem="
                + this.privateKeyPem + ", publicKeyPem=" + this.publicKeyPem + ", jwksJson=" + this.jwksJson + ", kid="
                + this.kid + ")";
    }

    public KeyPairInfo() {}

    public KeyPairInfo(
            String keyType, String algorithm, String privateKeyPem, String publicKeyPem, String jwksJson, String kid) {
        this.keyType = keyType;
        this.algorithm = algorithm;
        this.privateKeyPem = privateKeyPem;
        this.publicKeyPem = publicKeyPem;
        this.jwksJson = jwksJson;
        this.kid = kid;
    }

    public static KeyPairInfoBuilder builder() {
        return new KeyPairInfoBuilder();
    }

    public static class KeyPairInfoBuilder {
        KeyPairInfoBuilder() {}

        private String keyType;
        private String algorithm;
        private String privateKeyPem;
        private String publicKeyPem;
        private String jwksJson;
        private String kid;

        public KeyPairInfoBuilder keyType(String keyType) {
            this.keyType = keyType;
            return this;
        }

        public KeyPairInfoBuilder algorithm(String algorithm) {
            this.algorithm = algorithm;
            return this;
        }

        public KeyPairInfoBuilder privateKeyPem(String privateKeyPem) {
            this.privateKeyPem = privateKeyPem;
            return this;
        }

        public KeyPairInfoBuilder publicKeyPem(String publicKeyPem) {
            this.publicKeyPem = publicKeyPem;
            return this;
        }

        public KeyPairInfoBuilder jwksJson(String jwksJson) {
            this.jwksJson = jwksJson;
            return this;
        }

        public KeyPairInfoBuilder kid(String kid) {
            this.kid = kid;
            return this;
        }

        public KeyPairInfo build() {
            return new KeyPairInfo(
                    this.keyType, this.algorithm, this.privateKeyPem, this.publicKeyPem, this.jwksJson, this.kid);
        }

        @Override
        public String toString() {
            return "KeyPairInfo.KeyPairInfoBuilder(" + "keyType=" + this.keyType + ", algorithm=" + this.algorithm
                    + ", privateKeyPem=" + this.privateKeyPem + ", publicKeyPem=" + this.publicKeyPem + ", jwksJson="
                    + this.jwksJson + ", kid=" + this.kid + ")";
        }
    }
}
