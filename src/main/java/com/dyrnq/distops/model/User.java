package com.dyrnq.distops.model;

import java.io.Serializable;
import java.util.Objects;
import org.noear.wood.annotation.*;

// import io.swagger.v3.oas.annotations.media.Schema;

@Table("user")
// user
// @Schema(name = "User", description = "user")
public class User implements Serializable {

    private static final long serialVersionUID = 1L;
    public static final String TABLE_NAME = "user";

    @PrimaryKey
    @Column("id")
    // @Schema(description = "")
    //
    // VARCHAR
    // 40
    public String id;

    @Column("name")
    // @Schema(description = "")
    //
    // VARCHAR
    // 40
    public String name;

    @Column("email")
    // @Schema(description = "")
    //
    // VARCHAR
    // 256
    public String email;

    @Column("phone")
    // @Schema(description = "")
    //
    // VARCHAR
    // 256
    public String phone;

    @Column("pass")
    // @Schema(description = "")
    //
    // VARCHAR
    // 512
    public String pass;

    public static final String ID = "id";
    public static final String NAME = "name";
    public static final String EMAIL = "email";
    public static final String PHONE = "phone";
    public static final String PASS = "pass";

    /** GEN layui column
     * , {field: 'id', title: 'id'}
     * , {field: 'name', title: 'name'}
     * , {field: 'email', title: 'email'}
     * , {field: 'phone', title: 'phone'}
     * , {field: 'pass', title: 'pass'}
     **/

    // Customize BEGIN

    // Customize END

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPass() {
        return this.pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof User)) {
            return false;
        }
        User other = (User) o;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.name, other.name)
                && Objects.equals(this.email, other.email)
                && Objects.equals(this.phone, other.phone)
                && Objects.equals(this.pass, other.pass);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Objects.hashCode(this.id);
        result = 31 * result + Objects.hashCode(this.name);
        result = 31 * result + Objects.hashCode(this.email);
        result = 31 * result + Objects.hashCode(this.phone);
        result = 31 * result + Objects.hashCode(this.pass);
        return result;
    }

    @Override
    public String toString() {
        return "User(" + "id=" + this.id + ", name=" + this.name + ", email=" + this.email + ", phone=" + this.phone
                + ", pass=" + this.pass + ")";
    }

    public User() {}
}
