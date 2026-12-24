package com.dyrnq.distops.registry.auth.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Objects;

public class JWTPayload {
    @JsonProperty("iss")
    private String issuer;

    @JsonProperty("sub")
    private String subject;

    @JsonProperty("aud")
    private String audience;

    @JsonProperty("exp")
    private long expiration;

    @JsonProperty("nbf")
    private long notBefore;

    @JsonProperty("iat")
    private long issuedAt;

    @JsonProperty("jti")
    private String jwtId;

    @JsonProperty("access")
    private List<ResourceAccess> access;

    public static class ResourceAccess {
        @JsonProperty("type")
        private String type;

        @JsonProperty("name")
        private String name;

        @JsonProperty("actions")
        private List<String> actions;

        public String getType() {
            return this.type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public List<String> getActions() {
            return this.actions;
        }

        public void setActions(List<String> actions) {
            this.actions = actions;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof ResourceAccess)) {
                return false;
            }
            ResourceAccess other = (ResourceAccess) o;
            return Objects.equals(this.type, other.type)
                    && Objects.equals(this.name, other.name)
                    && Objects.equals(this.actions, other.actions);
        }

        @Override
        public int hashCode() {
            int result = 1;
            result = 31 * result + Objects.hashCode(this.type);
            result = 31 * result + Objects.hashCode(this.name);
            result = 31 * result + Objects.hashCode(this.actions);
            return result;
        }

        @Override
        public String toString() {
            return "ResourceAccess(" + "type=" + this.type + ", name=" + this.name + ", actions=" + this.actions + ")";
        }

        public ResourceAccess() {}

        public ResourceAccess(String type, String name, List<String> actions) {
            this.type = type;
            this.name = name;
            this.actions = actions;
        }

        public static ResourceAccessBuilder builder() {
            return new ResourceAccessBuilder();
        }

        public static class ResourceAccessBuilder {
            ResourceAccessBuilder() {}

            private String type;
            private String name;
            private List<String> actions;

            public ResourceAccessBuilder type(String type) {
                this.type = type;
                return this;
            }

            public ResourceAccessBuilder name(String name) {
                this.name = name;
                return this;
            }

            public ResourceAccessBuilder actions(List<String> actions) {
                this.actions = actions;
                return this;
            }

            public ResourceAccess build() {
                return new ResourceAccess(this.type, this.name, this.actions);
            }

            @Override
            public String toString() {
                return "ResourceAccess.ResourceAccessBuilder(" + "type=" + this.type + ", name=" + this.name
                        + ", actions=" + this.actions + ")";
            }
        }
    }

    public String getIssuer() {
        return this.issuer;
    }

    public void setIssuer(String issuer) {
        this.issuer = issuer;
    }

    public String getSubject() {
        return this.subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getAudience() {
        return this.audience;
    }

    public void setAudience(String audience) {
        this.audience = audience;
    }

    public long getExpiration() {
        return this.expiration;
    }

    public void setExpiration(long expiration) {
        this.expiration = expiration;
    }

    public long getNotBefore() {
        return this.notBefore;
    }

    public void setNotBefore(long notBefore) {
        this.notBefore = notBefore;
    }

    public long getIssuedAt() {
        return this.issuedAt;
    }

    public void setIssuedAt(long issuedAt) {
        this.issuedAt = issuedAt;
    }

    public String getJwtId() {
        return this.jwtId;
    }

    public void setJwtId(String jwtId) {
        this.jwtId = jwtId;
    }

    public List<ResourceAccess> getAccess() {
        return this.access;
    }

    public void setAccess(List<ResourceAccess> access) {
        this.access = access;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof JWTPayload)) {
            return false;
        }
        JWTPayload other = (JWTPayload) o;
        return Objects.equals(this.issuer, other.issuer)
                && Objects.equals(this.subject, other.subject)
                && Objects.equals(this.audience, other.audience)
                && this.expiration == other.expiration
                && this.notBefore == other.notBefore
                && this.issuedAt == other.issuedAt
                && Objects.equals(this.jwtId, other.jwtId)
                && Objects.equals(this.access, other.access);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.issuer);
        result = 31 * result + Objects.hashCode(this.subject);
        result = 31 * result + Objects.hashCode(this.audience);
        result = 31 * result + (int) this.expiration;
        result = 31 * result + (int) this.notBefore;
        result = 31 * result + (int) this.issuedAt;
        result = 31 * result + Objects.hashCode(this.jwtId);
        result = 31 * result + Objects.hashCode(this.access);
        return result;
    }

    @Override
    public String toString() {
        return "JWTPayload(" + "issuer=" + this.issuer + ", subject=" + this.subject + ", audience=" + this.audience
                + ", expiration=" + this.expiration + ", notBefore=" + this.notBefore + ", issuedAt=" + this.issuedAt
                + ", jwtId=" + this.jwtId + ", access=" + this.access + ")";
    }

    public JWTPayload() {}

    public JWTPayload(
            String issuer,
            String subject,
            String audience,
            long expiration,
            long notBefore,
            long issuedAt,
            String jwtId,
            List<ResourceAccess> access) {
        this.issuer = issuer;
        this.subject = subject;
        this.audience = audience;
        this.expiration = expiration;
        this.notBefore = notBefore;
        this.issuedAt = issuedAt;
        this.jwtId = jwtId;
        this.access = access;
    }

    public static JWTPayloadBuilder builder() {
        return new JWTPayloadBuilder();
    }

    public static class JWTPayloadBuilder {
        JWTPayloadBuilder() {}

        private String issuer;
        private String subject;
        private String audience;
        private long expiration;
        private long notBefore;
        private long issuedAt;
        private String jwtId;
        private List<ResourceAccess> access;

        public JWTPayloadBuilder issuer(String issuer) {
            this.issuer = issuer;
            return this;
        }

        public JWTPayloadBuilder subject(String subject) {
            this.subject = subject;
            return this;
        }

        public JWTPayloadBuilder audience(String audience) {
            this.audience = audience;
            return this;
        }

        public JWTPayloadBuilder expiration(long expiration) {
            this.expiration = expiration;
            return this;
        }

        public JWTPayloadBuilder notBefore(long notBefore) {
            this.notBefore = notBefore;
            return this;
        }

        public JWTPayloadBuilder issuedAt(long issuedAt) {
            this.issuedAt = issuedAt;
            return this;
        }

        public JWTPayloadBuilder jwtId(String jwtId) {
            this.jwtId = jwtId;
            return this;
        }

        public JWTPayloadBuilder access(List<ResourceAccess> access) {
            this.access = access;
            return this;
        }

        public JWTPayload build() {
            return new JWTPayload(
                    this.issuer,
                    this.subject,
                    this.audience,
                    this.expiration,
                    this.notBefore,
                    this.issuedAt,
                    this.jwtId,
                    this.access);
        }

        @Override
        public String toString() {
            return "JWTPayload.JWTPayloadBuilder(" + "issuer=" + this.issuer + ", subject=" + this.subject
                    + ", audience=" + this.audience + ", expiration=" + this.expiration + ", notBefore="
                    + this.notBefore + ", issuedAt=" + this.issuedAt + ", jwtId=" + this.jwtId + ", access="
                    + this.access + ")";
        }
    }
}
