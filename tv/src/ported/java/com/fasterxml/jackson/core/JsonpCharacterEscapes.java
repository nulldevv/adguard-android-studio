package com.fasterxml.jackson.core;

/** JsonpCharacterEscapes.java */
public class JsonpCharacterEscapes extends com.fasterxml.jackson.core.io.CharacterEscapes {
    private static final int[] asciiEscapes;
    private static final com.fasterxml.jackson.core.io.SerializedString escapeFor2028;
    private static final com.fasterxml.jackson.core.io.SerializedString escapeFor2029;
    private static final com.fasterxml.jackson.core.JsonpCharacterEscapes sInstance;
    private static final long serialVersionUID = 1L;

    static {
        int[] array = com.fasterxml.jackson.core.io.CharacterEscapes.standardAsciiEscapesForJSON();
        asciiEscapes = array;
        com.fasterxml.jackson.core.io.SerializedString serializedString = new com.fasterxml.jackson.core.io.SerializedString("\\u2028");
        escapeFor2028 = serializedString;
        com.fasterxml.jackson.core.io.SerializedString serializedString2 = new com.fasterxml.jackson.core.io.SerializedString("\\u2029");
        escapeFor2029 = serializedString2;
        com.fasterxml.jackson.core.JsonpCharacterEscapes jsonpCharacterEscapes = new com.fasterxml.jackson.core.JsonpCharacterEscapes();
        sInstance = jsonpCharacterEscapes;
    }

    public JsonpCharacterEscapes() {
        super();
    }

    public static com.fasterxml.jackson.core.JsonpCharacterEscapes instance() {
        return com.fasterxml.jackson.core.JsonpCharacterEscapes.sInstance;
    }

    public int[] getEscapeCodesForAscii() {
        return com.fasterxml.jackson.core.JsonpCharacterEscapes.asciiEscapes;
    }

    public com.fasterxml.jackson.core.SerializableString getEscapeSequence(int value) {
        if (value == 8232) {
            com.fasterxml.jackson.core.io.SerializedString serializedString = com.fasterxml.jackson.core.JsonpCharacterEscapes.escapeFor2028;
            return serializedString;
        }
        if (value == 8233) {
            com.fasterxml.jackson.core.io.SerializedString serializedString2 = com.fasterxml.jackson.core.JsonpCharacterEscapes.escapeFor2029;
            return serializedString2;
        }
        return null;
    }
}
