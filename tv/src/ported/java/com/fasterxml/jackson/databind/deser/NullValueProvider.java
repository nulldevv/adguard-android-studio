package com.fasterxml.jackson.databind.deser;

/** NullValueProvider.java */
public interface NullValueProvider {
    com.fasterxml.jackson.databind.util.AccessPattern getNullAccessPattern();

    Object getNullValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext);
}
