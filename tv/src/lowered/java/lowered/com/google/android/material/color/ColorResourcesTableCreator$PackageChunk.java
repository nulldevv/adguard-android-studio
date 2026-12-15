package lowered.com.google.android.material.color;

/** ColorResourcesTableCreator.java (com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) */
public final class ColorResourcesTableCreator$PackageChunk {
    public static final short HEADER_SIZE = 288;
    public static final int PACKAGE_NAME_MAX_LENGTH = 128;
    /** Lcom/google/android/material/color/ColorResourcesTableCreator$ResChunkHeader; */
    public Object header;
    /** Lcom/google/android/material/color/ColorResourcesTableCreator$StringPoolChunk; */
    public Object keyStrings;
    /** Lcom/google/android/material/color/ColorResourcesTableCreator$PackageInfo; */
    public Object packageInfo;
    /** Lcom/google/android/material/color/ColorResourcesTableCreator$TypeSpecChunk; */
    public Object typeSpecChunk;
    /** Lcom/google/android/material/color/ColorResourcesTableCreator$StringPoolChunk; */
    public Object typeStrings;

    /** <init>(Lcom/google/android/material/color/ColorResourcesTableCreator$PackageInfo;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) self).packageInfo = arg1;
                    arg1 = api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk.$allocate();
                    o4 = "?5";
                    o5 = "color";
                    o0 = "?1";
                    o1 = "?2";
                    o2 = "?3";
                    o3 = "?4";
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5};
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) arg1).$init(i1, o0);
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) self).typeStrings = arg1;
                    iA1 = ((api.java.util.List) arg2).size();
                    arg1 = new api.java.lang.String[iA1];
                case 1:
                    i0 = ((api.java.util.List) arg2).size();
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.List) arg2).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.color.ColorResourcesTableCreator$ColorResource.class);
                    o0 = api.com.google.android.material.color.ColorResourcesTableCreator$ColorResource.access$100(o0);
                    ((Object[]) arg1)[i1] = o0;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    o0 = api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk.$allocate();
                    i1 = 1;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) o0).$init(i1, arg1);
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) self).keyStrings = o0;
                    arg1 = api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk.$allocate();
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) arg1).$init(arg2);
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) self).typeSpecChunk = arg1;
                    arg1 = api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader.$allocate();
                    iA2 = 288;
                    i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) self).getChunkSize();
                    i1 = 512;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader) arg1).$init(i1, iA2, i0);
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) self).header = arg1;
                    return;
            }
        }
    }

    /** getChunkSize()I */
    public static int getChunkSize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) self).typeStrings;
        i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) o0).getChunkSize();
        i0 = i0 + 288;
        o1 = ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) self).keyStrings;
        i1 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) o1).getChunkSize();
        i0 = i0 + i1;
        o1 = ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) self).typeSpecChunk;
        i1 = ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) o1).getChunkSizeWithTypeChunk();
        i0 = i0 + i1;
        return i0;
    }

    /** writeTo(Ljava/io/ByteArrayOutputStream;)V */
    public static void writeTo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) self).header;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader) o0).writeTo(arg1);
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) self).packageInfo;
                    i0 = api.com.google.android.material.color.ColorResourcesTableCreator$PackageInfo.access$1000(o0);
                    o0 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i0);
                    ((api.java.io.OutputStream) arg1).write(o0);
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) self).packageInfo;
                    o0 = api.com.google.android.material.color.ColorResourcesTableCreator$PackageInfo.access$1100(o0);
                    o0 = ((api.java.lang.String) o0).toCharArray();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = 128;
                    if (i2 >= i3) { block = 6; continue; }
                case 2:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    if (i2 >= i3) { block = 4; continue; }
                case 3:
                    i3 = ((char[]) o0)[i2];
                    o3 = api.com.google.android.material.color.ColorResourcesTableCreator.access$1200(i3);
                    ((api.java.io.OutputStream) arg1).write(o3);
                    block = 5; continue;
                case 4:
                    o3 = api.com.google.android.material.color.ColorResourcesTableCreator.access$1200(i1);
                    ((api.java.io.OutputStream) arg1).write(o3);
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    i0 = 288;
                    o2 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i0);
                    ((api.java.io.OutputStream) arg1).write(o2);
                    o2 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i1);
                    ((api.java.io.OutputStream) arg1).write(o2);
                    o2 = ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) self).typeStrings;
                    i2 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) o2).getChunkSize();
                    i2 = i2 + i0;
                    o0 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i2);
                    ((api.java.io.OutputStream) arg1).write(o0);
                    o0 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i1);
                    ((api.java.io.OutputStream) arg1).write(o0);
                    o0 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i1);
                    ((api.java.io.OutputStream) arg1).write(o0);
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) self).typeStrings;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) o0).writeTo(arg1);
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) self).keyStrings;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) o0).writeTo(arg1);
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageChunk) self).typeSpecChunk;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$TypeSpecChunk) o0).writeTo(arg1);
                    return;
            }
        }
    }
}
