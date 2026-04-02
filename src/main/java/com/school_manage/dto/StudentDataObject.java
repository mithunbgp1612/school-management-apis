package com.school_manage.dto;

public class StudentDataObject {

    private String message;


//    public StudentDataObject(String message) {
//        this.message = message;
//    }
    public StudentDataObject() {

    }

    public StudentDataObject(String message, Student savedStudent) {
        this.message = message;
    }


    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
