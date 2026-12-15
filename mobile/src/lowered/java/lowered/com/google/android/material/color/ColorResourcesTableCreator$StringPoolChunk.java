package lowered.com.google.android.material.color;

/** ColorResourcesTableCreator.java (com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) */
public final class ColorResourcesTableCreator$StringPoolChunk {
    public static final int FLAG_UTF8 = 256;
    public static final short HEADER_SIZE = 28;
    public static final int STYLED_SPAN_LIST_END = -1;
    public int chunkSize;
    /** Lcom/google/android/material/color/ColorResourcesTableCreator$ResChunkHeader; */
    public Object header;
    public int stringCount;
    /** Ljava/util/List; */
    public Object stringIndex;
    /** Ljava/util/List; */
    public Object strings;
    public int stringsPaddingSize;
    public int stringsStart;
    public int styledSpanCount;
    /** Ljava/util/List; */
    public Object styledSpanIndex;
    /** Ljava/util/List; */
    public Object styledSpans;
    public int styledSpansStart;
    public boolean utf8Encode;

    /** <init>(Z[Ljava/lang/String;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).stringIndex = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).styledSpanIndex = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).strings = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).styledSpans = o0;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).utf8Encode = arg1;
                    arg1 = java.lang.reflect.Array.getLength(arg2);
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                    i2 = i1;
                case 1:
                    if (i1 >= arg1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg2)[i1];
                    o3 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).processString(o3);
                    o4 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).stringIndex;
                    o5 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.List) o4).add(o5);
                    o4 = ((api.android.util.Pair) o3).first;
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, byte[].class);
                    i5 = java.lang.reflect.Array.getLength(o5);
                    i2 = i2 + i5;
                    o5 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).strings;
                    o4 = bridge.Runtime.cast(o4, byte[].class);
                    ((api.java.util.List) o5).add(o4);
                    o4 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).styledSpans;
                    o3 = ((api.android.util.Pair) o3).second;
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    ((api.java.util.List) o4).add(o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    oA1 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).styledSpans;
                    oA1 = ((api.java.util.List) oA1).iterator();
                    i1 = i0;
                case 4:
                    i3 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) oA1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    o4 = ((api.java.util.List) o3).iterator();
                case 6:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.com.google.android.material.color.ColorResourcesTableCreator$StringStyledSpan.class);
                    o6 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).stringIndex;
                    o7 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.List) o6).add(o7);
                    o6 = api.com.google.android.material.color.ColorResourcesTableCreator$StringStyledSpan.access$700(o5);
                    i6 = java.lang.reflect.Array.getLength(o6);
                    i2 = i2 + i6;
                    o6 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).strings;
                    o5 = api.com.google.android.material.color.ColorResourcesTableCreator$StringStyledSpan.access$700(o5);
                    ((api.java.util.List) o6).add(o5);
                    block = 6; continue;
                case 8:
                    o4 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).styledSpanIndex;
                    o5 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.List) o4).add(o5);
                    i3 = ((api.java.util.List) o3).size();
                    i3 = i3 * 12;
                    i3 = i3 + 4;
                    i1 = i1 + i3;
                    block = 4; continue;
                case 9:
                    arg1 = i2 % 4;
                    if (arg1 != 0) { block = 11; continue; }
                case 10:
                    arg1 = i0;
                    block = 12; continue;
                case 11:
                    arg1 = 4 - arg1;
                case 12:
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).stringsPaddingSize = arg1;
                    o3 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).strings;
                    i3 = ((api.java.util.List) o3).size();
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).stringCount = i3;
                    o4 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).strings;
                    i4 = ((api.java.util.List) o4).size();
                    i5 = java.lang.reflect.Array.getLength(arg2);
                    i4 = i4 - i5;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).styledSpanCount = i4;
                    o4 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).strings;
                    i4 = ((api.java.util.List) o4).size();
                    iA2 = java.lang.reflect.Array.getLength(arg2);
                    i4 = i4 - iA2;
                    iA2 = 1;
                    if (i4 <= 0) { block = 14; continue; }
                case 13:
                    i4 = iA2;
                    block = 15; continue;
                case 14:
                    i4 = i0;
                case 15:
                    if (i4 != 0) { block = 17; continue; }
                case 16:
                    o5 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).styledSpanIndex;
                    ((api.java.util.List) o5).clear();
                    o5 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).styledSpans;
                    ((api.java.util.List) o5).clear();
                case 17:
                    i3 = i3 * 4;
                    i5 = 28;
                    i3 = i3 + i5;
                    o6 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).styledSpanIndex;
                    i6 = ((api.java.util.List) o6).size();
                    i6 = i6 * 4;
                    i3 = i3 + i6;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).stringsStart = i3;
                    i2 = i2 + arg1;
                    if (i4 == 0) { block = 19; continue; }
                case 18:
                    arg1 = i3 + i2;
                    block = 20; continue;
                case 19:
                    arg1 = i0;
                case 20:
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).styledSpansStart = arg1;
                    i3 = i3 + i2;
                    if (i4 == 0) { block = 22; continue; }
                case 21:
                    i0 = i1;
                case 22:
                    i3 = i3 + i0;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).chunkSize = i3;
                    oA1 = api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader.$allocate();
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader) oA1).$init(iA2, i5, i3);
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).header = oA1;
                    return;
            }
        }
    }

    /** <init>([Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).$init(i0, arg1);
        return;
    }

    /** processString(Ljava/lang/String;)Landroid/util/Pair; */
    public static Object processString(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.Pair.$allocate();
                    i1 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).utf8Encode;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.google.android.material.color.ColorResourcesTableCreator.access$800(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = api.com.google.android.material.color.ColorResourcesTableCreator.access$900(arg1);
                case 3:
                    o1 = api.java.util.Collections.emptyList();
                    ((api.android.util.Pair) o0).$init(arg1, o1);
                    return o0;
            }
        }
    }

    /** getChunkSize()I */
    public static int getChunkSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).chunkSize;
        return i0;
    }

    /** writeTo(Ljava/io/ByteArrayOutputStream;)V */
    public static void writeTo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).header;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader) o0).writeTo(arg1);
                    i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).stringCount;
                    o0 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i0);
                    ((api.java.io.OutputStream) arg1).write(o0);
                    i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).styledSpanCount;
                    o0 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i0);
                    ((api.java.io.OutputStream) arg1).write(o0);
                    i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).utf8Encode;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 256;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o0 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i0);
                    ((api.java.io.OutputStream) arg1).write(o0);
                    i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).stringsStart;
                    o0 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i0);
                    ((api.java.io.OutputStream) arg1).write(o0);
                    i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).styledSpansStart;
                    o0 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i0);
                    ((api.java.io.OutputStream) arg1).write(o0);
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).stringIndex;
                    o0 = ((api.java.util.List) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o1 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i1);
                    ((api.java.io.OutputStream) arg1).write(o1);
                    block = 4; continue;
                case 6:
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).styledSpanIndex;
                    o0 = ((api.java.util.List) o0).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o1 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i1);
                    ((api.java.io.OutputStream) arg1).write(o1);
                    block = 7; continue;
                case 9:
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).strings;
                    o0 = ((api.java.util.List) o0).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, byte[].class);
                    ((api.java.io.OutputStream) arg1).write(o1);
                    block = 10; continue;
                case 12:
                    i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).stringsPaddingSize;
                    if (i0 <= 0) { block = 14; continue; }
                case 13:
                    o0 = new byte[i0];
                    ((api.java.io.OutputStream) arg1).write(o0);
                case 14:
                    o0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringPoolChunk) self).styledSpans;
                    o0 = ((api.java.util.List) o0).iterator();
                case 15:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 20; continue; }
                case 16:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    o1 = ((api.java.util.List) o1).iterator();
                case 17:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 19; continue; }
                case 18:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.color.ColorResourcesTableCreator$StringStyledSpan.class);
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$StringStyledSpan) o2).writeTo(arg1);
                    block = 17; continue;
                case 19:
                    i1 = -1;
                    o1 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i1);
                    ((api.java.io.OutputStream) arg1).write(o1);
                    block = 15; continue;
                case 20:
                    return;
            }
        }
    }
}
