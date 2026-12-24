package com.dyrnq.distops.filter;

import java.util.Objects;

public class Message {
    private String key;
    private String value;

    public String getKey() {
        return this.key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Message)) {
            return false;
        }
        Message other = (Message) o;
        return Objects.equals(this.key, other.key) && Objects.equals(this.value, other.value);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.key);
        result = 31 * result + Objects.hashCode(this.value);
        return result;
    }

    @Override
    public String toString() {
        return "Message(" + "key=" + this.key + ", value=" + this.value + ")";
    }

    public Message() {}
}
