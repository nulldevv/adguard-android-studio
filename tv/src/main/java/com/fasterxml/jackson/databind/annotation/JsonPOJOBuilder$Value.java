package com.fasterxml.jackson.databind.annotation;

/** JsonPOJOBuilder.java */
public class JsonPOJOBuilder$Value {
    public final String buildMethodName;
    public final String withPrefix;

    public JsonPOJOBuilder$Value(JsonPOJOBuilder jsonPOJOBuilder) {
        this(jsonPOJOBuilder.buildMethodName(), jsonPOJOBuilder.withPrefix());
    }

    public JsonPOJOBuilder$Value(String buildMethodName, String withPrefix) {
        this.buildMethodName = buildMethodName;
        this.withPrefix = withPrefix;
    }
}
