package com.fasterxml.jackson.databind;

/** RuntimeJsonMappingException.java */
public class RuntimeJsonMappingException extends RuntimeException {
    public RuntimeJsonMappingException(com.fasterxml.jackson.databind.JsonMappingException jsonMappingException) {
        super((Throwable) jsonMappingException);
    }

    public RuntimeJsonMappingException(String text) {
        super(text);
    }

    public RuntimeJsonMappingException(String text, com.fasterxml.jackson.databind.JsonMappingException jsonMappingException) {
        super(text, (Throwable) jsonMappingException);
    }
}
