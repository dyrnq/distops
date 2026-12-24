package com.dyrnq.distops.registry.auth.model;

import java.util.List;
import java.util.Objects;

public class AuthRequest {
    private String user;
    private String password;
    private String account;
    private String service;
    private String remoteAddr;
    private List<Scope> scopes;

    public static class Scope {
        private String type;
        private String classType;
        private String name;
        private List<String> actions;

        public String getType() {
            return this.type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getClassType() {
            return this.classType;
        }

        public void setClassType(String classType) {
            this.classType = classType;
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
            if (!(o instanceof Scope)) {
                return false;
            }
            Scope other = (Scope) o;
            return Objects.equals(this.type, other.type)
                    && Objects.equals(this.classType, other.classType)
                    && Objects.equals(this.name, other.name)
                    && Objects.equals(this.actions, other.actions);
        }

        @Override
        public int hashCode() {
            int result = 1;
            result = 31 * result + Objects.hashCode(this.type);
            result = 31 * result + Objects.hashCode(this.classType);
            result = 31 * result + Objects.hashCode(this.name);
            result = 31 * result + Objects.hashCode(this.actions);
            return result;
        }

        @Override
        public String toString() {
            return "Scope(" + "type=" + this.type + ", classType=" + this.classType + ", name=" + this.name
                    + ", actions=" + this.actions + ")";
        }

        public Scope() {}

        public Scope(String type, String classType, String name, List<String> actions) {
            this.type = type;
            this.classType = classType;
            this.name = name;
            this.actions = actions;
        }

        public static ScopeBuilder builder() {
            return new ScopeBuilder();
        }

        public static class ScopeBuilder {
            ScopeBuilder() {}

            private String type;
            private String classType;
            private String name;
            private List<String> actions;

            public ScopeBuilder type(String type) {
                this.type = type;
                return this;
            }

            public ScopeBuilder classType(String classType) {
                this.classType = classType;
                return this;
            }

            public ScopeBuilder name(String name) {
                this.name = name;
                return this;
            }

            public ScopeBuilder actions(List<String> actions) {
                this.actions = actions;
                return this;
            }

            public Scope build() {
                return new Scope(this.type, this.classType, this.name, this.actions);
            }

            @Override
            public String toString() {
                return "Scope.ScopeBuilder(" + "type=" + this.type + ", classType=" + this.classType + ", name="
                        + this.name + ", actions=" + this.actions + ")";
            }
        }
    }

    public String getUser() {
        return this.user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAccount() {
        return this.account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getService() {
        return this.service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getRemoteAddr() {
        return this.remoteAddr;
    }

    public void setRemoteAddr(String remoteAddr) {
        this.remoteAddr = remoteAddr;
    }

    public List<Scope> getScopes() {
        return this.scopes;
    }

    public void setScopes(List<Scope> scopes) {
        this.scopes = scopes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AuthRequest)) {
            return false;
        }
        AuthRequest other = (AuthRequest) o;
        return Objects.equals(this.user, other.user)
                && Objects.equals(this.password, other.password)
                && Objects.equals(this.account, other.account)
                && Objects.equals(this.service, other.service)
                && Objects.equals(this.remoteAddr, other.remoteAddr)
                && Objects.equals(this.scopes, other.scopes);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.user);
        result = 31 * result + Objects.hashCode(this.password);
        result = 31 * result + Objects.hashCode(this.account);
        result = 31 * result + Objects.hashCode(this.service);
        result = 31 * result + Objects.hashCode(this.remoteAddr);
        result = 31 * result + Objects.hashCode(this.scopes);
        return result;
    }

    @Override
    public String toString() {
        return "AuthRequest(" + "user=" + this.user + ", password=" + this.password + ", account=" + this.account
                + ", service=" + this.service + ", remoteAddr=" + this.remoteAddr + ", scopes=" + this.scopes + ")";
    }

    public AuthRequest() {}

    public AuthRequest(
            String user, String password, String account, String service, String remoteAddr, List<Scope> scopes) {
        this.user = user;
        this.password = password;
        this.account = account;
        this.service = service;
        this.remoteAddr = remoteAddr;
        this.scopes = scopes;
    }

    public static AuthRequestBuilder builder() {
        return new AuthRequestBuilder();
    }

    public static class AuthRequestBuilder {
        AuthRequestBuilder() {}

        private String user;
        private String password;
        private String account;
        private String service;
        private String remoteAddr;
        private List<Scope> scopes;

        public AuthRequestBuilder user(String user) {
            this.user = user;
            return this;
        }

        public AuthRequestBuilder password(String password) {
            this.password = password;
            return this;
        }

        public AuthRequestBuilder account(String account) {
            this.account = account;
            return this;
        }

        public AuthRequestBuilder service(String service) {
            this.service = service;
            return this;
        }

        public AuthRequestBuilder remoteAddr(String remoteAddr) {
            this.remoteAddr = remoteAddr;
            return this;
        }

        public AuthRequestBuilder scopes(List<Scope> scopes) {
            this.scopes = scopes;
            return this;
        }

        public AuthRequest build() {
            return new AuthRequest(this.user, this.password, this.account, this.service, this.remoteAddr, this.scopes);
        }

        @Override
        public String toString() {
            return "AuthRequest.AuthRequestBuilder(" + "user=" + this.user + ", password=" + this.password
                    + ", account=" + this.account + ", service=" + this.service + ", remoteAddr=" + this.remoteAddr
                    + ", scopes=" + this.scopes + ")";
        }
    }
}
