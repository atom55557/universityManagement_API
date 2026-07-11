package com.example.umsa.exception;

public class DuplicateRequestException extends RuntimeException{
    public DuplicateRequestException(String message){super(message);}
}
