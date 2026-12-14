package com.fasterxml.jackson.databind.util;

/** Converter.java */
public interface Converter {
    Object convert(Object object);

    com.fasterxml.jackson.databind.JavaType getInputType(com.fasterxml.jackson.databind.type.TypeFactory typeFactory);

    com.fasterxml.jackson.databind.JavaType getOutputType(com.fasterxml.jackson.databind.type.TypeFactory typeFactory);
}
