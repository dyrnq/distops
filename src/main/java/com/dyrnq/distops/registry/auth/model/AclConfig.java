package com.dyrnq.distops.registry.auth.model;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * ACL (Access Control List) Configuration
 * Used for fine-grained access control in Docker Registry
 */
public class AclConfig {

    /**
     * List of ACL rules
     */
    private List<AclRule> rules;

    /**
     * ACL Rule definition
     */
    public static class AclRule {

        /**
         * Match conditions
         */
        private Match match;

        /**
         * Allowed actions (pull, push, delete, *)
         */
        private List<String> actions;

        /**
         * Rule comment/description
         */
        private String comment;

        /**
         * Match condition definition
         */
        public static class Match {

            /**
             * Resource type: repository, registry, namespace
             */
            private String type;

            /**
             * Resource name pattern (supports ${account} variable and glob patterns)
             * Examples:
             * - "${account}/*" - User's own repositories
             * - "library/*" - Library repositories
             * - "*" - All repositories
             */
            private String name;

            /**
             * Account/User pattern (optional, for backwards compatibility)
             */
            private String account;

            /**
             * Resource labels (optional)
             */
            private Map<String, String> labels;

            /**
             * IP address/CIDR pattern (optional)
             */
            private String ip;

            /**
             * Service name (optional)
             */
            private String service;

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

            public String getAccount() {
                return this.account;
            }

            public void setAccount(String account) {
                this.account = account;
            }

            public Map<String, String> getLabels() {
                return this.labels;
            }

            public void setLabels(Map<String, String> labels) {
                this.labels = labels;
            }

            public String getIp() {
                return this.ip;
            }

            public void setIp(String ip) {
                this.ip = ip;
            }

            public String getService() {
                return this.service;
            }

            public void setService(String service) {
                this.service = service;
            }

            @Override
            public boolean equals(Object o) {
                if (this == o) {
                    return true;
                }
                if (!(o instanceof Match)) {
                    return false;
                }
                Match other = (Match) o;
                return Objects.equals(this.type, other.type)
                        && Objects.equals(this.name, other.name)
                        && Objects.equals(this.account, other.account)
                        && Objects.equals(this.labels, other.labels)
                        && Objects.equals(this.ip, other.ip)
                        && Objects.equals(this.service, other.service);
            }

            @Override
            public int hashCode() {
                int result = 1;
                result = 31 * result + Objects.hashCode(this.type);
                result = 31 * result + Objects.hashCode(this.name);
                result = 31 * result + Objects.hashCode(this.account);
                result = 31 * result + Objects.hashCode(this.labels);
                result = 31 * result + Objects.hashCode(this.ip);
                result = 31 * result + Objects.hashCode(this.service);
                return result;
            }

            @Override
            public String toString() {
                return "Match(" + "type=" + this.type + ", name=" + this.name + ", account=" + this.account
                        + ", labels=" + this.labels + ", ip=" + this.ip + ", service=" + this.service + ")";
            }

            public Match() {}
        }

        public Match getMatch() {
            return this.match;
        }

        public void setMatch(Match match) {
            this.match = match;
        }

        public List<String> getActions() {
            return this.actions;
        }

        public void setActions(List<String> actions) {
            this.actions = actions;
        }

        public String getComment() {
            return this.comment;
        }

        public void setComment(String comment) {
            this.comment = comment;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof AclRule)) {
                return false;
            }
            AclRule other = (AclRule) o;
            return Objects.equals(this.match, other.match)
                    && Objects.equals(this.actions, other.actions)
                    && Objects.equals(this.comment, other.comment);
        }

        @Override
        public int hashCode() {
            int result = 1;
            result = 31 * result + Objects.hashCode(this.match);
            result = 31 * result + Objects.hashCode(this.actions);
            result = 31 * result + Objects.hashCode(this.comment);
            return result;
        }

        @Override
        public String toString() {
            return "AclRule(" + "match=" + this.match + ", actions=" + this.actions + ", comment=" + this.comment + ")";
        }

        public AclRule() {}
    }

    public List<AclRule> getRules() {
        return this.rules;
    }

    public void setRules(List<AclRule> rules) {
        this.rules = rules;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AclConfig)) {
            return false;
        }
        AclConfig other = (AclConfig) o;
        return Objects.equals(this.rules, other.rules);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.rules);
        return result;
    }

    @Override
    public String toString() {
        return "AclConfig(" + "rules=" + this.rules + ")";
    }

    public AclConfig() {}
}
