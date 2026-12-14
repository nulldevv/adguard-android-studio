package lowered.com.google.android.material.color;

/** com.google.android.material.color.ColorResourcesTableCreator$TypeChunk */
public final class ColorResourcesTableCreator$TypeChunk {
    public static final byte CONFIG_SIZE = 64;
    public static final short HEADER_SIZE = 84;
    public static final int OFFSET_NO_ENTRY = -1;
    /** [B */
    public byte[] config;
    public int entryCount;
    /** Lcom/google/android/material/color/ColorResourcesTableCreator$ResChunkHeader; */
    public Object header;
    /** [I */
    public int[] offsetTable;
    /** [Lcom/google/android/material/color/ColorResourcesTableCreator$ResEntry; */
    public Object[] resEntries;

    /** <init>(Ljava/util/List;Ljava/util/Set;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 64;
                    o1 = new byte[i0];
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) self).config = o1;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) self).entryCount = arg3;
                    i2 = 0;
                    o2 = null;
                    ((byte[]) o1)[i2] = (byte) i0;
                    i0 = ((api.java.util.List) arg1).size();
                    o0 = new api.com.google.android.material.color.ColorResourcesTableCreator$ResEntry[i0];
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) self).resEntries = o0;
                    i0 = i2;
                case 1:
                    i1 = ((api.java.util.List) arg1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.List) arg1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.color.ColorResourcesTableCreator$ColorResource.class);
                    o3 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) self).resEntries;
                    o4 = api.com.google.android.material.color.ColorResourcesTableCreator$ResEntry.$allocate();
                    i1 = api.com.google.android.material.color.ColorResourcesTableCreator$ColorResource.access$1400(o1);
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$ResEntry) o4).$init(i0, i1);
                    ((Object[]) o3)[i0] = o4;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = new int[arg3];
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) self).offsetTable = arg1;
                    iA1 = i2;
                case 4:
                    if (i2 >= arg3) { block = 9; continue; }
                case 5:
                    o0 = api.java.lang.Short.valueOf(i2);
                    i0 = ((api.java.util.Set) arg2).contains(o0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) self).offsetTable;
                    ((int[]) o0)[i2] = iA1;
                    iA1 = iA1 + 16;
                    block = 8; continue;
                case 7:
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) self).offsetTable;
                    i1 = -1;
                    ((int[]) o0)[i2] = i1;
                case 8:
                    i2 = i2 + 1;
                    i2 = (short) i2;
                    block = 4; continue;
                case 9:
                    arg1 = api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader.$allocate();
                    iA2 = 84;
                    arg3 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) self).getChunkSize();
                    i0 = 513;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader) arg1).$init(i0, iA2, arg3);
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) self).header = arg1;
                    return;
            }
        }
    }

    /** getEntryStart()I */
    public static int getEntryStart(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) self).getOffsetTableSize();
        i0 = i0 + 84;
        return i0;
    }

    /** getOffsetTableSize()I */
    public static int getOffsetTableSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) self).offsetTable;
        i0 = java.lang.reflect.Array.getLength(o0);
        i0 = i0 * 4;
        return i0;
    }

    /** getChunkSize()I */
    public static int getChunkSize(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) self).getEntryStart();
        o1 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) self).resEntries;
        i1 = java.lang.reflect.Array.getLength(o1);
        i1 = i1 * 16;
        i0 = i0 + i1;
        return i0;
    }

    /** writeTo(Ljava/io/ByteArrayOutputStream;)V */
    public static void writeTo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) self).header;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader) o0).writeTo(arg1);
                    i0 = api.com.google.android.material.color.ColorResourcesTableCreator.access$1300();
                    i1 = 0;
                    o1 = null;
                    i2 = 4;
                    o2 = new byte[i2];
                    ((byte[]) o2)[i1] = (byte) i0;
                    i0 = 1;
                    ((byte[]) o2)[i0] = (byte) i1;
                    i3 = 2;
                    ((byte[]) o2)[i3] = (byte) i1;
                    i3 = 3;
                    ((byte[]) o2)[i3] = (byte) i1;
                    ((api.java.io.OutputStream) arg1).write(o2);
                    i2 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) self).entryCount;
                    o2 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i2);
                    ((api.java.io.OutputStream) arg1).write(o2);
                    i2 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) self).getEntryStart();
                    o2 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i2);
                    ((api.java.io.OutputStream) arg1).write(o2);
                    o2 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) self).config;
                    ((api.java.io.OutputStream) arg1).write(o2);
                    o2 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) self).offsetTable;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i4 = i1;
                case 1:
                    if (i4 >= i3) { block = 3; continue; }
                case 2:
                    i5 = ((int[]) o2)[i4];
                    o5 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i5);
                    ((api.java.io.OutputStream) arg1).write(o5);
                    i4 = i4 + i0;
                    block = 1; continue;
                case 3:
                    o2 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) self).resEntries;
                    i3 = java.lang.reflect.Array.getLength(o2);
                case 4:
                    if (i1 >= i3) { block = 6; continue; }
                case 5:
                    o4 = ((Object[]) o2)[i1];
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$ResEntry) o4).writeTo(arg1);
                    i1 = i1 + i0;
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }
}
