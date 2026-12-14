package com.fasterxml.jackson.databind.ext;

/** Java7HandlersImpl.java */
public class Java7HandlersImpl extends com.fasterxml.jackson.databind.ext.Java7Handlers {
    private final Class _pathClass;

    public Java7HandlersImpl() {
        super();
        Class type = java.nio.file.Path.class;
        this._pathClass = type;
    }

    public Class getClassJavaNioFilePath() {
        return this._pathClass;
    }

    public com.fasterxml.jackson.databind.JsonDeserializer getDeserializerForJavaNioFilePath(Class type) {
        Class type2 = this._pathClass;
        if (type != type2) {
            return null;
        }
        com.fasterxml.jackson.databind.ext.NioPathDeserializer nioPathDeserializer = new com.fasterxml.jackson.databind.ext.NioPathDeserializer();
        return nioPathDeserializer;
    }

    public com.fasterxml.jackson.databind.JsonSerializer getSerializerForJavaNioFilePath(Class type) {
        Class type2 = this._pathClass;
        boolean flag = type2.isAssignableFrom(type);
        if (!flag) {
            return null;
        }
        com.fasterxml.jackson.databind.ext.NioPathSerializer nioPathSerializer = new com.fasterxml.jackson.databind.ext.NioPathSerializer();
        return nioPathSerializer;
    }
}
