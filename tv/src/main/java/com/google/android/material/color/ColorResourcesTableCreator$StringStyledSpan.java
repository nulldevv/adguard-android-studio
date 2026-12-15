package com.google.android.material.color;

import java.io.ByteArrayOutputStream;

/** ColorResourcesTableCreator.java */
class ColorResourcesTableCreator$StringStyledSpan {
    private int firstCharacterIndex;
    private int lastCharacterIndex;
    private int nameReference;
    private byte[] styleString;

    private ColorResourcesTableCreator$StringStyledSpan() {
    }

    public static byte[] access$700(ColorResourcesTableCreator$StringStyledSpan stringStyledSpan) {
        return stringStyledSpan.styleString;
    }

    public void writeTo(ByteArrayOutputStream byteArrayOutputStream) throws java.io.IOException {
        byteArrayOutputStream.write(ColorResourcesTableCreator.access$500(this.nameReference));
        byteArrayOutputStream.write(ColorResourcesTableCreator.access$500(this.firstCharacterIndex));
        byteArrayOutputStream.write(ColorResourcesTableCreator.access$500(this.lastCharacterIndex));
    }
}
