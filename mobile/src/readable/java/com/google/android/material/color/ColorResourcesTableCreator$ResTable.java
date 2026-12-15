package com.google.android.material.color;

import com.google.android.material.color.ColorResourcesTableCreator$PackageInfo;
import com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader;
import com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

/** ColorResourcesTableCreator.java */
class ColorResourcesTableCreator$ResTable {
    private static final short HEADER_SIZE = 12;
    private final ColorResourcesTableCreator$ResChunkHeader header;
    private final List packageChunks = new ArrayList();
    private final int packageCount;
    private final ColorResourcesTableCreator$StringPoolChunk stringPool;

    public ColorResourcesTableCreator$ResTable(Map map) {
        this.packageCount = map.size();
        this.stringPool = new ColorResourcesTableCreator$StringPoolChunk(new String[0]);

        for (Object elementOfvar4 : map.entrySet()) {
            Entry entry = (Entry) elementOfvar4;
            List list = (List)entry.getValue();
            Collections.sort(list, ColorResourcesTableCreator.access$400());
            this.packageChunks.add(new ColorResourcesTableCreator$PackageChunk((ColorResourcesTableCreator$PackageInfo)entry.getKey(), list));
        }

        this.header = new ColorResourcesTableCreator$ResChunkHeader((short)2, (short)12, this.getOverallSize());
    }

    private int getOverallSize() {
        Iterator iterator = this.packageChunks.iterator();
        int number = 0;

        while (iterator.hasNext()) {
            number += ((ColorResourcesTableCreator$PackageChunk)iterator.next()).getChunkSize();
        }

        return this.stringPool.getChunkSize() + 12 + number;
    }

    public void writeTo(ByteArrayOutputStream byteArrayOutputStream) throws java.io.IOException {
        this.header.writeTo(byteArrayOutputStream);
        byteArrayOutputStream.write(ColorResourcesTableCreator.access$500(this.packageCount));
        this.stringPool.writeTo(byteArrayOutputStream);
        Iterator iterator = this.packageChunks.iterator();

        while (iterator.hasNext()) {
            ((ColorResourcesTableCreator$PackageChunk)iterator.next()).writeTo(byteArrayOutputStream);
        }
    }
}
