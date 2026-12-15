package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.util.ClassUtil;

public abstract class Java7Handlers {
    private static final Java7Handlers IMPL;

    static {
        Java7Handlers java7Handlers;
        try {
            java7Handlers = (Java7Handlers)ClassUtil.createInstance(Java7HandlersImpl.class, false);
        } finally {
            ;
        }

        IMPL = java7Handlers;
    }

    public static Java7Handlers instance() {
        return IMPL;
    }

    public abstract Class getClassJavaNioFilePath();

    public abstract JsonDeserializer getDeserializerForJavaNioFilePath(Class type);

    public abstract JsonSerializer getSerializerForJavaNioFilePath(Class type);
}
