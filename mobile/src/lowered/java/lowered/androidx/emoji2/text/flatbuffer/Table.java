package lowered.androidx.emoji2.text.flatbuffer;

/** Table.java (androidx.emoji2.text.flatbuffer.Table) */
public final class Table {
    /** Ljava/nio/ByteBuffer; */
    public Object bb;
    public int bb_pos;
    /** Landroidx/emoji2/text/flatbuffer/Utf8; */
    public Object utf8;
    public int vtable_size;
    public int vtable_start;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.emoji2.text.flatbuffer.Utf8.getDefault();
        ((api.androidx.emoji2.text.flatbuffer.Table) self).utf8 = o0;
        return;
    }

    /** __has_identifier(Ljava/nio/ByteBuffer;Ljava/lang/String;)Z */
    public static int __has_identifier(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg2).length();
                    i1 = 4;
                    if (i0 != i1) { block = 7; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i2 = i0;
                case 2:
                    if (i2 >= i1) { block = 6; continue; }
                case 3:
                    i3 = ((api.java.lang.String) arg2).charAt(i2);
                    i4 = ((api.java.nio.Buffer) arg1).position();
                    i4 = i4 + i1;
                    i4 = i4 + i2;
                    i4 = ((api.java.nio.ByteBuffer) arg1).get(i4);
                    i4 = (char) i4;
                    if (i3 == i4) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 6:
                    iA0 = 1;
                    return iA0;
                case 7:
                    arg1 = api.java.lang.AssertionError.$allocate();
                    arg2 = "FlatBuffers: file identifier must be length 4";
                    ((api.java.lang.AssertionError) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** __indirect(ILjava/nio/ByteBuffer;)I */
    public static int __indirect(int arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.nio.ByteBuffer) arg2).getInt(arg1);
        arg1 = arg1 + iA1;
        return arg1;
    }

    /** __offset(IILjava/nio/ByteBuffer;)I */
    public static int __offset(int arg1, int arg2, Object arg3) throws Throwable {
        int i0 = 0;
        i0 = ((api.java.nio.Buffer) arg3).capacity();
        i0 = i0 - arg2;
        arg1 = arg1 + i0;
        arg2 = ((api.java.nio.ByteBuffer) arg3).getInt(i0);
        arg1 = arg1 - arg2;
        arg1 = ((api.java.nio.ByteBuffer) arg3).getShort(arg1);
        arg1 = arg1 + i0;
        return arg1;
    }

    /** __string(ILjava/nio/ByteBuffer;Landroidx/emoji2/text/flatbuffer/Utf8;)Ljava/lang/String; */
    public static Object __string(int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        i0 = ((api.java.nio.ByteBuffer) arg2).getInt(arg1);
        arg1 = arg1 + i0;
        i0 = ((api.java.nio.ByteBuffer) arg2).getInt(arg1);
        arg1 = arg1 + 4;
        oA0 = ((api.androidx.emoji2.text.flatbuffer.Utf8) arg3).decodeUtf8(arg2, arg1, i0);
        return oA0;
    }

    /** __union(Landroidx/emoji2/text/flatbuffer/Table;ILjava/nio/ByteBuffer;)Landroidx/emoji2/text/flatbuffer/Table; */
    public static Object __union(Object arg1, int arg2, Object arg3) throws Throwable {
        arg2 = api.androidx.emoji2.text.flatbuffer.Table.__indirect(arg2, arg3);
        ((api.androidx.emoji2.text.flatbuffer.Table) arg1).__reset(arg2, arg3);
        return arg1;
    }

    /** compareStrings(IILjava/nio/ByteBuffer;)I */
    public static int compareStrings(int arg1, int arg2, Object arg3) throws Throwable {
        Object o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.nio.ByteBuffer) arg3).getInt(arg1);
                    arg1 = arg1 + i0;
                    i0 = ((api.java.nio.ByteBuffer) arg3).getInt(arg2);
                    arg2 = arg2 + i0;
                    i0 = ((api.java.nio.ByteBuffer) arg3).getInt(arg1);
                    i1 = ((api.java.nio.ByteBuffer) arg3).getInt(arg2);
                    arg1 = arg1 + 4;
                    arg2 = arg2 + 4;
                    i2 = api.java.lang.Math.min(i0, i1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 5; continue; }
                case 2:
                    i4 = i3 + arg1;
                    i5 = ((api.java.nio.ByteBuffer) arg3).get(i4);
                    i6 = i3 + arg2;
                    i7 = ((api.java.nio.ByteBuffer) arg3).get(i6);
                    if (i5 == i7) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.nio.ByteBuffer) arg3).get(i4);
                    arg2 = ((api.java.nio.ByteBuffer) arg3).get(i6);
                    arg1 = arg1 - arg2;
                    return arg1;
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    i0 = i0 - i1;
                    return i0;
            }
        }
    }

    /** compareStrings(I[BLjava/nio/ByteBuffer;)I */
    public static int compareStrings$2(int arg1, Object arg2, Object arg3) throws Throwable {
        Object o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.nio.ByteBuffer) arg3).getInt(arg1);
                    arg1 = arg1 + i0;
                    i0 = ((api.java.nio.ByteBuffer) arg3).getInt(arg1);
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    arg1 = arg1 + 4;
                    i2 = api.java.lang.Math.min(i0, i1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 5; continue; }
                case 2:
                    i4 = i3 + arg1;
                    i5 = ((api.java.nio.ByteBuffer) arg3).get(i4);
                    i6 = ((byte[]) arg2)[i3];
                    if (i5 == i6) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.nio.ByteBuffer) arg3).get(i4);
                    iA1 = ((byte[]) arg2)[i3];
                    arg1 = arg1 - iA1;
                    return arg1;
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    i0 = i0 - i1;
                    return i0;
            }
        }
    }

    /** __indirect(I)I */
    public static int __indirect$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
        i0 = ((api.java.nio.ByteBuffer) o0).getInt(arg1);
        arg1 = arg1 + i0;
        return arg1;
    }

    /** __offset(I)I */
    public static int __offset$2(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).vtable_size;
                    if (arg1 >= i0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.Table) self).vtable_start;
                    i1 = i1 + arg1;
                    arg1 = ((api.java.nio.ByteBuffer) o0).getShort(i1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** __reset()V */
    public static void __reset(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.text.flatbuffer.Table) self).__reset(i0, o1);
        return;
    }

    /** __reset(ILjava/nio/ByteBuffer;)V */
    public static void __reset$2(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.emoji2.text.flatbuffer.Table) self).bb = arg2;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.emoji2.text.flatbuffer.Table) self).bb_pos = arg1;
                    iA2 = ((api.java.nio.ByteBuffer) arg2).getInt(arg1);
                    arg1 = arg1 - iA2;
                    ((api.androidx.emoji2.text.flatbuffer.Table) self).vtable_start = arg1;
                    arg2 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
                    arg1 = ((api.java.nio.ByteBuffer) arg2).getShort(arg1);
                    ((api.androidx.emoji2.text.flatbuffer.Table) self).vtable_size = arg1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.emoji2.text.flatbuffer.Table) self).bb_pos = arg1;
                    ((api.androidx.emoji2.text.flatbuffer.Table) self).vtable_start = arg1;
                    ((api.androidx.emoji2.text.flatbuffer.Table) self).vtable_size = arg1;
                case 3:
                    return;
            }
        }
    }

    /** __string(I)Ljava/lang/String; */
    public static Object __string$2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
        o1 = ((api.androidx.emoji2.text.flatbuffer.Table) self).utf8;
        oA1 = api.androidx.emoji2.text.flatbuffer.Table.__string(arg1, o0, o1);
        return oA1;
    }

    /** __union(Landroidx/emoji2/text/flatbuffer/Table;I)Landroidx/emoji2/text/flatbuffer/Table; */
    public static Object __union$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
        arg1 = api.androidx.emoji2.text.flatbuffer.Table.__union(arg1, arg2, o0);
        return arg1;
    }

    /** __vector(I)I */
    public static int __vector(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb_pos;
        arg1 = arg1 + i0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
        i0 = ((api.java.nio.ByteBuffer) o0).getInt(arg1);
        arg1 = arg1 + i0;
        arg1 = arg1 + 4;
        return arg1;
    }

    /** __vector_as_bytebuffer(II)Ljava/nio/ByteBuffer; */
    public static Object __vector_as_bytebuffer(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__offset(arg1);
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
                    o0 = ((api.java.nio.ByteBuffer) o0).duplicate();
                    o1 = api.java.nio.ByteOrder.LITTLE_ENDIAN;
                    o0 = ((api.java.nio.ByteBuffer) o0).order(o1);
                    i1 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__vector(arg1);
                    ((api.java.nio.ByteBuffer) o0).position(i1);
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__vector_len(arg1);
                    arg1 = arg1 * arg2;
                    i1 = i1 + arg1;
                    ((api.java.nio.ByteBuffer) o0).limit(i1);
                    return o0;
            }
        }
    }

    /** __vector_in_bytebuffer(Ljava/nio/ByteBuffer;II)Ljava/nio/ByteBuffer; */
    public static Object __vector_in_bytebuffer(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__offset(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__vector(arg2);
                    ((api.java.nio.ByteBuffer) arg1).rewind();
                    arg2 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__vector_len(arg2);
                    arg2 = arg2 * arg3;
                    arg2 = arg2 + i0;
                    ((api.java.nio.ByteBuffer) arg1).limit(arg2);
                    ((api.java.nio.ByteBuffer) arg1).position(i0);
                    return arg1;
            }
        }
    }

    /** __vector_len(I)I */
    public static int __vector_len(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb_pos;
        arg1 = arg1 + i0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
        i0 = ((api.java.nio.ByteBuffer) o0).getInt(arg1);
        arg1 = arg1 + i0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
        arg1 = ((api.java.nio.ByteBuffer) o0).getInt(arg1);
        return arg1;
    }

    /** getByteBuffer()Ljava/nio/ByteBuffer; */
    public static Object getByteBuffer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
        return o0;
    }

    /** keysCompare(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/nio/ByteBuffer;)I */
    public static int keysCompare(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** sortTables([ILjava/nio/ByteBuffer;)V */
    public static void sortTables(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new api.java.lang.Integer[i0];
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i2 >= i3) { block = 3; continue; }
                case 2:
                    i3 = ((int[]) arg1)[i2];
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((Object[]) o0)[i2] = o3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    o2 = api.androidx.emoji2.text.flatbuffer.Table$1.$allocate();
                    ((api.androidx.emoji2.text.flatbuffer.Table$1) o2).$init(self, arg2);
                    api.java.util.Arrays.sort(o0, o2);
                case 4:
                    iA2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= iA2) { block = 6; continue; }
                case 5:
                    arg2 = ((Object[]) o0)[i1];
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    ((int[]) arg1)[i1] = iA2;
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }
}
