package com.google.android.material.color;

import com.google.android.material.color.ColorResourcesTableCreator$ColorResource;
import com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader;
import com.google.android.material.color.ColorResourcesTableCreator$ResEntry;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Set;

/** ColorResourcesTableCreator.java */
class ColorResourcesTableCreator$TypeChunk {
    private static final byte CONFIG_SIZE = 64;
    private static final short HEADER_SIZE = 84;
    private static final int OFFSET_NO_ENTRY = -1;
    private final byte[] config;
    private final int entryCount;
    private final ColorResourcesTableCreator$ResChunkHeader header;
    private final int[] offsetTable;
    private final ColorResourcesTableCreator$ResEntry[] resEntries;

    public ColorResourcesTableCreator$TypeChunk(List list, Set set, int entryCount) {
        byte[] bytes = new byte[64];
        this.config = bytes;
        this.entryCount = entryCount;
        short number = 0;
        bytes[0] = 64;
        this.resEntries = new ColorResourcesTableCreator$ResEntry[list.size()];

        for (int index = 0; index < list.size(); index++) {
            ColorResourcesTableCreator$ColorResource colorResource = (ColorResourcesTableCreator$ColorResource)list.get(index);
            this.resEntries[index] = new ColorResourcesTableCreator$ResEntry(index, ColorResourcesTableCreator$ColorResource.access$1400(colorResource));
        }

        this.offsetTable = new int[entryCount];

        for (byte octet = 0; number < entryCount; number++) {
            if (set.contains(number)) {
                this.offsetTable[number] = octet;
                octet += 16;
            } else {
                this.offsetTable[number] = -1;
            }
        }

        this.header = new ColorResourcesTableCreator$ResChunkHeader((short)513, (short)84, this.getChunkSize());
    }

    private int getEntryStart() {
        return this.getOffsetTableSize() + 84;
    }

    private int getOffsetTableSize() {
        return this.offsetTable.length * 4;
    }

    public int getChunkSize() {
        return this.getEntryStart() + this.resEntries.length * 16;
    }

    public void writeTo(ByteArrayOutputStream byteArrayOutputStream) throws java.io.IOException {
        this.header.writeTo(byteArrayOutputStream);
        byte octet = ColorResourcesTableCreator.access$1300();
        byte octet2 = 0;
        byteArrayOutputStream.write(new byte[]{octet, 0, 0, 0});
        byteArrayOutputStream.write(ColorResourcesTableCreator.access$500(this.entryCount));
        byteArrayOutputStream.write(ColorResourcesTableCreator.access$500(this.getEntryStart()));
        byteArrayOutputStream.write(this.config);
        int[] offsetTable = this.offsetTable;
        int number = offsetTable.length;

        for (int index = 0; index < number; index++) {
            byteArrayOutputStream.write(ColorResourcesTableCreator.access$500(offsetTable[index]));
        }

        ColorResourcesTableCreator$ResEntry[] resEntries = this.resEntries;
        number = resEntries.length;

        for (int index2 = octet2; index2 < number; index2++) {
            resEntries[index2].writeTo(byteArrayOutputStream);
        }
    }
}
