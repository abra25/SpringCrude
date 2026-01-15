package mascom.SpringCrude.model.entities;

import jakarta.persistence.*;
import mascom.SpringCrude.model.enums.Gender;

@Entity
@Table(name = "Users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userid;
    private String fullName;
    private String address;
    private  int age;
    private Gender gender;
    private String phone;
    private String email;

    public  User(){}

    public User(Long userid, String fullName, String address, int age, Gender gender, String phone, String email) {
        this.userid = userid;
        this.fullName = fullName;
        this.address = address;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
        this.email = email;
    }

    public Long getUserid() {
        return userid;
    }

    public void setUserid(Long userid) {
        this.userid = userid;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
