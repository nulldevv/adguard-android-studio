package lowered.com.google.android.material.color;

/** ColorResourcesTableCreator.java (com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) */
public final class ColorResourcesTableCreator$TypeSpecChunk {
    public static final short HEADER_SIZE = 16;
    public static final int SPEC_PUBLIC = 1073741824;
    public int entryCount;
    /** [I */
    public int[] entryFlags;
    /** Lcom/google/android/material/color/ColorResourcesTableCreator$ResChunkHeader; */
    public Object header;
    /** Lcom/google/android/material/color/ColorResourcesTableCreator$TypeChunk; */
    public Object typeChunk;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = ((api.java.util.List) arg1).size();
                    i0 = i0 + -1;
                    o0 = ((api.java.util.List) arg1).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.color.ColorResourcesTableCreator$ColorResource.class);
                    i0 = api.com.google.android.material.color.ColorResourcesTableCreator$ColorResource.access$000(o0);
                    i0 = i0 + 1;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) self).entryCount = i0;
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    o1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.color.ColorResourcesTableCreator$ColorResource.class);
                    i2 = api.com.google.android.material.color.ColorResourcesTableCreator$ColorResource.access$000(o2);
                    o2 = api.java.lang.Short.valueOf(i2);
                    ((api.java.util.Set) o0).add(o2);
                    block = 1; continue;
                case 3:
                    i1 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) self).entryCount;
                    o1 = new int[i1];
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) self).entryFlags = o1;
                    i1 = 0;
                    o1 = null;
                case 4:
                    i2 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) self).entryCount;
                    if (i1 >= i2) { block = 8; continue; }
                case 5:
                    o2 = api.java.lang.Short.valueOf(i1);
                    i2 = ((api.java.util.Set) o0).contains(o2);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) self).entryFlags;
                    i3 = 0x40000000;
                    ((int[]) o2)[i1] = i3;
                case 7:
                    i1 = i1 + 1;
                    i1 = (short) i1;
                    block = 4; continue;
                case 8:
                    o1 = api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader.$allocate();
                    i2 = 16;
                    i3 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) self).getChunkSize();
                    i4 = 514;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader) o1).$init(i4, i2, i3);
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) self).header = o1;
                    o1 = api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk.$allocate();
                    i2 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) self).entryCount;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) o1).$init(arg1, o0, i2);
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) self).typeChunk = o1;
                    return;
            }
        }
    }

    /** getChunkSize()I */
    public static int getChunkSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) self).entryCount;
        i0 = i0 * 4;
        i0 = i0 + 16;
        return i0;
    }

    /** getChunkSizeWithTypeChunk()I */
    public static int getChunkSizeWithTypeChunk(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) self).getChunkSize();
        o1 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) self).typeChunk;
        i1 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) o1).getChunkSize();
        i0 = i0 + i1;
        return i0;
    }

    /** writeTo(Ljava/io/ByteArrayOutputStream;)V */
    public static void writeTo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) self).header;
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
                    i2 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) self).entryCount;
                    o2 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i2);
                    ((api.java.io.OutputStream) arg1).write(o2);
                    o2 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) self).entryFlags;
                    i3 = java.lang.reflect.Array.getLength(o2);
                case 1:
                    if (i1 >= i3) { block = 3; continue; }
                case 2:
                    i4 = ((int[]) o2)[i1];
                    o4 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i4);
                    ((api.java.io.OutputStream) arg1).write(o4);
                    i1 = i1 + i0;
                    block = 1; continue;
                case 3:
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) self).typeChunk;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeChunk) o0).writeTo(arg1);
                    return;
            }
        }
    }
}
