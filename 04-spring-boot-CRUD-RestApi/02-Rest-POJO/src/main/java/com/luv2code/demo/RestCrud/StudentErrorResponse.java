package com.luv2code.demo.RestCrud;

public class StudentErrorResponse {

    private int status ;

    private  String message;
    private  long timestamp ;

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public  StudentErrorResponse()
    {
        this.status = status;
        this.message = message;
        this.timestamp = timestamp;
    }


}
