package lowered.com.google.android.material.color;

/** com.google.android.material.color.ColorResourcesTableCreator$ResTable */
public final class ColorResourcesTableCreator$ResTable {
    public static final short HEADER_SIZE = 12;
    /** Lcom/google/android/material/color/ColorResourcesTableCreator$ResChunkHeader; */
    public Object header;
    /** Ljava/util/List; */
    public Object packageChunks;
    public int packageCount;
    /** Lcom/google/android/material/color/ColorResourcesTableCreator$StringPoolChunk; */
    public Object stringPool;

    /** <init>(Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$ResTable) self).packageChunks = o0;
                    i0 = ((api.java.util.Map) arg1).size();
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$ResTable) self).packageCount = i0;
                    o0 = api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk.$allocate();
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.String[i1];
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) o0).$init(o1);
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$ResTable) self).stringPool = o0;
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    o2 = api.com.google.android.material.color.ColorResourcesTableCreator.access$400();
                    api.java.util.Collections.sort(o1, o2);
                    o2 = ((api.com.google.android.material.color.ColorResourcesTableCreator$ResTable) self).packageChunks;
                    o3 = api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk.$allocate();
                    o0 = ((api.java.util.Map$Entry) o0).getKey();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.color.ColorResourcesTableCreator$PackageInfo.class);
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) o3).$init(o0, o1);
                    ((api.java.util.List) o2).add(o3);
                    block = 1; continue;
                case 3:
                    arg1 = api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader.$allocate();
                    i0 = 12;
                    i1 = ((api.com.google.android.material.color.ColorResourcesTableCreator$ResTable) self).getOverallSize();
                    i2 = 2;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader) arg1).$init(i2, i0, i1);
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$ResTable) self).header = arg1;
                    return;
            }
        }
    }

    /** getOverallSize()I */
    public static int getOverallSize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$ResTable) self).packageChunks;
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk.class);
                    i2 = ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) o2).getChunkSize();
                    i1 = i1 + i2;
                    block = 1; continue;
                case 3:
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$ResTable) self).stringPool;
                    i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) o0).getChunkSize();
                    i0 = i0 + 12;
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** writeTo(Ljava/io/ByteArrayOutputStream;)V */
    public static void writeTo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$ResTable) self).header;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader) o0).writeTo(arg1);
                    i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$ResTable) self).packageCount;
                    o0 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i0);
                    ((api.java.io.OutputStream) arg1).write(o0);
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$ResTable) self).stringPool;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) o0).writeTo(arg1);
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$ResTable) self).packageChunks;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk.class);
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) o1).writeTo(arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
