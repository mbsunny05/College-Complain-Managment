package com.example.collegeonlinecomplaintapp;

public class MyComplaint {
    String name,myclass,dept,batch,des,location,imageurl;

    public MyComplaint() {
    }

    public MyComplaint(String name, String myclass, String dept, String batch, String des, String location, String imageurl) {
        this.name = name;
        this.myclass = myclass;
        this.dept = dept;
        this.batch = batch;
        this.des = des;
        this.location = location;
        this.imageurl = imageurl;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMyclass() {
        return myclass;
    }

    public void setMyclass(String myclass) {
        this.myclass = myclass;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public String getDes() {
        return des;
    }

    public void setDes(String des) {
        this.des = des;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getImageurl() {
        return imageurl;
    }

    public void setImageurl(String imageurl) {
        this.imageurl = imageurl;
    }
}
