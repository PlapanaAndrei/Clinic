package org.example.clinic.utils;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String resource, Object id){
        super(resource + " not found: " + id);
    }
}
