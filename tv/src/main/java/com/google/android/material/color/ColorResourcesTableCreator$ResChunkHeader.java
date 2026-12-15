package com.google.android.material.color;

import java.io.ByteArrayOutputStream;

/** ColorResourcesTableCreator.java */
class ColorResourcesTableCreator$ResChunkHeader {
    private final int chunkSize;
    private final short headerSize;
    private final short type;

    public ColorResourcesTableCreator$ResChunkHeader(short type, short headerSize, int chunkSize) {
        this.type = type;
        this.headerSize = headerSize;
        this.chunkSize = chunkSize;
    }

    public void writeTo(ByteArrayOutputStream byteArrayOutputStream) throws java.io.IOException {
        byteArrayOutputStream.write(ColorResourcesTableCreator.access$600(this.type));
        byteArrayOutputStream.write(ColorResourcesTableCreator.access$600(this.headerSize));
        byteArrayOutputStream.write(ColorResourcesTableCreator.access$500(this.chunkSize));
    }
}
