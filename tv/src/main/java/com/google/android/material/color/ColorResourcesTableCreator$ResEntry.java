package com.google.android.material.color;

import java.io.ByteArrayOutputStream;

/** ColorResourcesTableCreator.java */
class ColorResourcesTableCreator$ResEntry {
    private static final byte DATA_TYPE_AARRGGBB = 28;
    private static final short ENTRY_SIZE = 8;
    private static final short FLAG_PUBLIC = 2;
    private static final int SIZE = 16;
    private static final short VALUE_SIZE = 8;
    private final int data;
    private final int keyStringIndex;

    public ColorResourcesTableCreator$ResEntry(int keyStringIndex, int data) {
        this.keyStringIndex = keyStringIndex;
        this.data = data;
    }

    public void writeTo(ByteArrayOutputStream byteArrayOutputStream) throws java.io.IOException {
        byteArrayOutputStream.write(ColorResourcesTableCreator.access$600((short)8));
        byteArrayOutputStream.write(ColorResourcesTableCreator.access$600((short)2));
        byteArrayOutputStream.write(ColorResourcesTableCreator.access$500(this.keyStringIndex));
        byteArrayOutputStream.write(ColorResourcesTableCreator.access$600((short)8));
        byteArrayOutputStream.write(new byte[]{0, 28});
        byteArrayOutputStream.write(ColorResourcesTableCreator.access$500(this.data));
    }
}
