package com.dyrnq.distops.model;

import java.io.Serializable;
import java.util.Objects;
import org.noear.wood.annotation.*;

// import io.swagger.v3.oas.annotations.media.Schema;

@Table("global_config")
// global_config
// @Schema(name = "GlobalConfig", description = "global_config")
public class GlobalConfig implements Serializable {

    private static final long serialVersionUID = 1L;
    public static final String TABLE_NAME = "global_config";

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
    // 500
    public String name;

    @Column("value")
    // @Schema(description = "")
    //
    // VARCHAR
    // 5,000
    public String value;

    public static final String ID = "id";
    public static final String NAME = "name";
    public static final String VALUE = "value";

    /** GEN layui column
     * , {field: 'id', title: 'id'}
     * , {field: 'name', title: 'name'}
     * , {field: 'value', title: 'value'}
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
        if (!(o instanceof GlobalConfig)) {
            return false;
        }
        GlobalConfig other = (GlobalConfig) o;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.name, other.name)
                && Objects.equals(this.value, other.value);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.id);
        result = 31 * result + Objects.hashCode(this.name);
        result = 31 * result + Objects.hashCode(this.value);
        return result;
    }

    @Override
    public String toString() {
        return "GlobalConfig(" + "id=" + this.id + ", name=" + this.name + ", value=" + this.value + ")";
    }

    public GlobalConfig() {}
}
