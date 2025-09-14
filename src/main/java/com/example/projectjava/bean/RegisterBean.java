package com.example.projectjava.bean;

public class RegisterBean {
    private String username;
    private String pwd;
    private String sure_pwd;
    private String birthday;
    private String phone;

    public String getUsername() {
        return username;
    }

    public String getPwd() {
        return pwd;
    }

    public String getSure_pwd() {
        return sure_pwd;
    }

    public String getBirthday() {
        return birthday;
    }

    public String getPhone() {
        return phone;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public void setSure_pwd(String sure_pwd) {
        this.sure_pwd = sure_pwd;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
