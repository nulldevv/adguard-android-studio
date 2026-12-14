package com.fasterxml.jackson.databind;

/** KeyDeserializer.java */
public abstract class KeyDeserializer {
    public KeyDeserializer() {}

    public abstract Object deserializeKey(String text, com.fasterxml.jackson.databind.DeserializationContext deserializationContext);
}
