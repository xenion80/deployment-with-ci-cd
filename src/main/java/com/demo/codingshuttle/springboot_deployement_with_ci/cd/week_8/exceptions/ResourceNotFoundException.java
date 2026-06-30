package com.demo.codingshuttle.springboot_deployement_with_ci.cd.week_8.exceptions;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message){super(message);}

    public ResourceNotFoundException(String message, Throwable cause){super(message,cause);}
}
