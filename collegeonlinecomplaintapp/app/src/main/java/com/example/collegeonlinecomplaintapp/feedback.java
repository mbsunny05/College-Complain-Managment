package com.example.collegeonlinecomplaintapp;

public class feedback {

    String sname, myclass, dept, enterfeedback, hodname, teachername;

    public feedback() {
    }

    public feedback(String sname, String myclass, String dept, String enterfeedback, String hodname, String teachername) {
        this.sname = sname;
        this.myclass = myclass;
        this.dept = dept;
        this.enterfeedback = enterfeedback;
        this.hodname = hodname;
        this.teachername = teachername;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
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

    public String getEnterfeedback() {
        return enterfeedback;
    }

    public void setEnterfeedback(String enterfeedback) {
        this.enterfeedback = enterfeedback;
    }

    public String getHodname() {
        return hodname;
    }

    public void setHodname(String hodname) {
        this.hodname = hodname;
    }

    public String getTeachername() {
        return teachername;
    }

    public void setTeachername(String teachername) {
        this.teachername = teachername;
    }
}























