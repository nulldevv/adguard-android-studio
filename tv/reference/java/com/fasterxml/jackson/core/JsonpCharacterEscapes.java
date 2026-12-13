package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.p278io.CharacterEscapes;
import com.fasterxml.jackson.core.p278io.SerializedString;

/* JADX INFO: loaded from: classes2.dex */
public class JsonpCharacterEscapes extends CharacterEscapes {
    private static final int[] asciiEscapes = CharacterEscapes.standardAsciiEscapesForJSON();
    private static final SerializedString escapeFor2028 = new SerializedString("\\u2028");
    private static final SerializedString escapeFor2029 = new SerializedString("\\u2029");
    private static final JsonpCharacterEscapes sInstance = new JsonpCharacterEscapes();
    private static final long serialVersionUID = 1;

    public static JsonpCharacterEscapes instance() {
        return sInstance;
    }

    @Override // com.fasterxml.jackson.core.p278io.CharacterEscapes
    public int[] getEscapeCodesForAscii() {
        return asciiEscapes;
    }

    @Override // com.fasterxml.jackson.core.p278io.CharacterEscapes
    public SerializableString getEscapeSequence(int i9) {
        if (i9 == 8232) {
            return escapeFor2028;
        }
        if (i9 != 8233) {
            return null;
        }
        return escapeFor2029;
    }
}
