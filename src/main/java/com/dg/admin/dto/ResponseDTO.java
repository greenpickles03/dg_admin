package com.dg.admin.dto;

import org.springframework.http.HttpStatus;

import java.util.Map;

public class ResponseDTO {

    private String message;
    private HttpStatus code;
    private String status;
    private Map<String, Object> data;


    public ResponseDTO() {
    }

    public ResponseDTO(String message, HttpStatus code, String status, Map<String, Object> data) {
        this.message = message;
        this.code = code;
        this.status = status;
        this.data = data;
    }


    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public HttpStatus getCode() {
        return code;
    }

    public void setCode(HttpStatus code) {
        this.code = code;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Map<String, Object> getData() {
        return data;
    }

    public void setData(Map<String, Object> data) {
        this.data = data;
    }
}
