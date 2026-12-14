package com.fasterxml.jackson.module.paramnames;

/** ParameterExtractor.java */
class ParameterExtractor implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    public ParameterExtractor() {}

    public java.lang.reflect.Parameter[] getParameters(java.lang.reflect.Executable executable) {
        return executable.getParameters();
    }
}
