package com.hospital.DO;

public class Doctor {
    private String D_Id;

    private String D_Name;
    private String D_Password;

    public String getD_Id() {
        return D_Id;
    }

    public void setD_Id(String d_Id) {
        this.D_Id = d_Id;
    }

    public String getD_Name() {
        return D_Name;
    }

    public void setD_Name(String d_Name) {
        this.D_Name = d_Name;
    }

    public String getPassword() {
        return D_Password;
    }

    public void setPassword(String password) {
        this.D_Password = password;
    }
}
