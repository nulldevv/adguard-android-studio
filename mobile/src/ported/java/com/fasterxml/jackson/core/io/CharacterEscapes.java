package com.fasterxml.jackson.core.io;

/** CharacterEscapes.java */
public abstract class CharacterEscapes implements java.io.Serializable {
    public static final int ESCAPE_CUSTOM = -2;
    public static final int ESCAPE_NONE = 0;
    public static final int ESCAPE_STANDARD = -1;

    public CharacterEscapes() {}

    public static int[] standardAsciiEscapesForJSON() {
        int[] array = com.fasterxml.jackson.core.io.CharTypes.get7BitOutputEscapes();
        int length = array.length;
        return java.util.Arrays.copyOf(array, length);
    }

    public abstract int[] getEscapeCodesForAscii();

    public abstract com.fasterxml.jackson.core.SerializableString getEscapeSequence(int value);
}
