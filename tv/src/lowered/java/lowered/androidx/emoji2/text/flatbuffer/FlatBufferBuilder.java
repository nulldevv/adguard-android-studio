package lowered.androidx.emoji2.text.flatbuffer;

/** FlatBufferBuilder.java (androidx.emoji2.text.flatbuffer.FlatBufferBuilder) */
public final class FlatBufferBuilder {
    public static boolean $assertionsDisabled;
    /** Ljava/nio/ByteBuffer; */
    public Object bb;
    /** Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder$ByteBufferFactory; */
    public Object bb_factory;
    public boolean finished;
    public boolean force_defaults;
    public int minalign;
    public boolean nested;
    public int num_vtables;
    public int object_start;
    public int space;
    /** Landroidx/emoji2/text/flatbuffer/Utf8; */
    public Object utf8;
    public int vector_num_elems;
    /** [I */
    public int[] vtable;
    public int vtable_in_use;
    /** [I */
    public int[] vtables;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1024;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).$init(i0);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder$HeapByteBufferFactory.INSTANCE;
        i1 = 0;
        o1 = null;
        o2 = api.androidx.emoji2.text.flatbuffer.Utf8.getDefault();
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).$init(arg1, o0, o1, o2);
        return;
    }

    /** <init>(ILandroidx/emoji2/text/flatbuffer/FlatBufferBuilder$ByteBufferFactory;)V */
    public static void initialize$3(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = api.androidx.emoji2.text.flatbuffer.Utf8.getDefault();
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).$init(arg1, arg2, o0, o1);
        return;
    }

    /** <init>(ILandroidx/emoji2/text/flatbuffer/FlatBufferBuilder$ByteBufferFactory;Ljava/nio/ByteBuffer;Landroidx/emoji2/text/flatbuffer/Utf8;)V */
    public static void initialize$4(Object self, int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 1;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).minalign = i0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtable = o1;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtable_in_use = i1;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).nested = i1;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).finished = i1;
                    i2 = 16;
                    o2 = new int[i2];
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtables = o2;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).num_vtables = i1;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vector_num_elems = i1;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).force_defaults = i1;
                    if (arg1 > 0) { block = 2; continue; }
                case 1:
                    arg1 = i0;
                case 2:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb_factory = arg2;
                    if (arg3 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb = arg3;
                    ((api.java.nio.ByteBuffer) arg3).clear();
                    oA1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    arg2 = api.java.nio.ByteOrder.LITTLE_ENDIAN;
                    ((api.java.nio.ByteBuffer) oA1).order(arg2);
                    block = 5; continue;
                case 4:
                    oA1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder$ByteBufferFactory) arg2).newByteBuffer(arg1);
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb = oA1;
                case 5:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).utf8 = arg4;
                    oA1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    arg1 = ((api.java.nio.Buffer) oA1).capacity();
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space = arg1;
                    return;
            }
        }
    }

    /** <init>(Ljava/nio/ByteBuffer;)V */
    public static void initialize$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder$HeapByteBufferFactory.$allocate();
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder$HeapByteBufferFactory) o0).$init();
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).$init(arg1, o0);
        return;
    }

    /** <init>(Ljava/nio/ByteBuffer;Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder$ByteBufferFactory;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        i0 = ((api.java.nio.Buffer) arg1).capacity();
        o1 = api.androidx.emoji2.text.flatbuffer.Utf8.getDefault();
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).$init(i0, arg2, arg1, o1);
        return;
    }

    /** dataStart()I */
    public static int dataStart(Object self) throws Throwable {
        int i0 = 0;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).finished();
        i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
        return i0;
    }

    /** growByteBuffer(Ljava/nio/ByteBuffer;Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder$ByteBufferFactory;)Ljava/nio/ByteBuffer; */
    public static Object growByteBuffer(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.nio.Buffer) arg1).capacity();
                    i1 = -1073741824;
                    i1 = i1 & i0;
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i1 = 1;
                    block = 4; continue;
                case 3:
                    i1 = i0 << 1;
                case 4:
                    i2 = 0;
                    o2 = null;
                    ((api.java.nio.ByteBuffer) arg1).position(i2);
                    arg2 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder$ByteBufferFactory) arg2).newByteBuffer(i1);
                    o1 = ((api.java.nio.ByteBuffer) arg2).clear();
                    i1 = ((api.java.nio.Buffer) o1).capacity();
                    i1 = i1 - i0;
                    ((api.java.nio.ByteBuffer) arg2).position(i1);
                    ((api.java.nio.ByteBuffer) arg2).put$2(arg1);
                    return arg2;
                case 5:
                    arg1 = api.java.lang.AssertionError.$allocate();
                    arg2 = "FlatBuffers: cannot grow buffer beyond 2 gigabytes.";
                    ((api.java.lang.AssertionError) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** isFieldPresent(Landroidx/emoji2/text/flatbuffer/Table;I)Z */
    public static int isFieldPresent(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.androidx.emoji2.text.flatbuffer.Table) arg1).__offset(arg2);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** Nested(I)V */
    public static void Nested(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).offset();
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.java.lang.AssertionError.$allocate();
                    o0 = "FlatBuffers: struct must be serialized inline.";
                    ((api.java.lang.AssertionError) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** addBoolean(IZZ)V */
    public static void addBoolean(Object self, int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).force_defaults;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    if (arg2 == arg3) { block = 3; continue; }
                case 2:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).addBoolean(arg2);
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).slot(arg1);
                case 3:
                    return;
            }
        }
    }

    /** addBoolean(Z)V */
    public static void addBoolean$2(Object self, int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 1;
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).prep(i0, i1);
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).putBoolean(arg1);
        return;
    }

    /** addByte(B)V */
    public static void addByte(Object self, int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 1;
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).prep(i0, i1);
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).putByte(arg1);
        return;
    }

    /** addByte(IBI)V */
    public static void addByte$2(Object self, int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).force_defaults;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    if (arg2 == arg3) { block = 3; continue; }
                case 2:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).addByte(arg2);
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).slot(arg1);
                case 3:
                    return;
            }
        }
    }

    /** addDouble(D)V */
    public static void addDouble(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 8;
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).prep(i0, i1);
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).putDouble(Double.longBitsToDouble(bits1));
        return;
    }

    /** addDouble(IDD)V */
    public static void addDouble$2(Object self, int arg1, double arg2, double arg3) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        long bits3 = Double.doubleToRawLongBits(arg3);
        int i0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).force_defaults;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA4 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits2), Double.longBitsToDouble(bits3));
                    if (iA4 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).addDouble(Double.longBitsToDouble(bits2));
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).slot(arg1);
                case 3:
                    return;
            }
        }
    }

    /** addFloat(F)V */
    public static void addFloat(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 4;
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).prep(i0, i1);
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).putFloat(Float.intBitsToFloat(bits1));
        return;
    }

    /** addFloat(IFD)V */
    public static void addFloat$2(Object self, int arg1, float arg2, double arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        long bits3 = Double.doubleToRawLongBits(arg3);
        int i0 = 0, iA3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).force_defaults;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits2));
                    iA3 = bridge.Runtime.cmpl(Double.longBitsToDouble(l0), Double.longBitsToDouble(bits3));
                    if (iA3 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).addFloat(Float.intBitsToFloat(bits2));
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).slot(arg1);
                case 3:
                    return;
            }
        }
    }

    /** addInt(I)V */
    public static void addInt(Object self, int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 4;
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).prep(i0, i1);
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).putInt(arg1);
        return;
    }

    /** addInt(III)V */
    public static void addInt$2(Object self, int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).force_defaults;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    if (arg2 == arg3) { block = 3; continue; }
                case 2:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).addInt(arg2);
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).slot(arg1);
                case 3:
                    return;
            }
        }
    }

    /** addLong(IJJ)V */
    public static void addLong(Object self, int arg1, long arg2, long arg3) throws Throwable {
        int i0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).force_defaults;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA4 = Long.compare(arg2, arg3);
                    if (iA4 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).addLong(arg2);
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).slot(arg1);
                case 3:
                    return;
            }
        }
    }

    /** addLong(J)V */
    public static void addLong$2(Object self, long arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 8;
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).prep(i0, i1);
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).putLong(arg1);
        return;
    }

    /** addOffset(I)V */
    public static void addOffset(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 4;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).prep(i1, i0);
        i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).offset();
        i0 = i0 - arg1;
        i0 = i0 + i1;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).putInt(i0);
        return;
    }

    /** addOffset(III)V */
    public static void addOffset$2(Object self, int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).force_defaults;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    if (arg2 == arg3) { block = 3; continue; }
                case 2:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).addOffset(arg2);
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).slot(arg1);
                case 3:
                    return;
            }
        }
    }

    /** addShort(ISI)V */
    public static void addShort(Object self, int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).force_defaults;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    if (arg2 == arg3) { block = 3; continue; }
                case 2:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).addShort(arg2);
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).slot(arg1);
                case 3:
                    return;
            }
        }
    }

    /** addShort(S)V */
    public static void addShort$2(Object self, int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 2;
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).prep(i0, i1);
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).putShort(arg1);
        return;
    }

    /** addStruct(III)V */
    public static void addStruct(Object self, int arg1, int arg2, int arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == arg3) { block = 2; continue; }
                case 1:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).Nested(arg2);
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).slot(arg1);
                case 2:
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    i0 = ((api.java.nio.Buffer) o0).capacity();
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space = i0;
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    ((api.java.nio.ByteBuffer) o0).clear();
                    i0 = 1;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).minalign = i0;
                case 1:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtable_in_use;
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtable;
                    i0 = i0 + -1;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtable_in_use = i0;
                    ((int[]) o2)[i0] = i1;
                    block = 1; continue;
                case 3:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtable_in_use = i1;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).nested = i1;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).finished = i1;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).object_start = i1;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).num_vtables = i1;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vector_num_elems = i1;
                    return;
            }
        }
    }

    /** createByteVector(Ljava/nio/ByteBuffer;)I */
    public static int createByteVector(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        i0 = ((api.java.nio.Buffer) arg1).remaining();
        i1 = 1;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).startVector(i1, i0, i1);
        o1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        i2 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
        i2 = i2 - i0;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space = i2;
        ((api.java.nio.ByteBuffer) o1).position(i2);
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        ((api.java.nio.ByteBuffer) o0).put$2(arg1);
        iA1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).endVector();
        return iA1;
    }

    /** createByteVector([B)I */
    public static int createByteVector$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 1;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).startVector(i1, i0, i1);
        o1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        i2 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
        i2 = i2 - i0;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space = i2;
        ((api.java.nio.ByteBuffer) o1).position(i2);
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        ((api.java.nio.ByteBuffer) o0).put(arg1);
        iA1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).endVector();
        return iA1;
    }

    /** createByteVector([BII)I */
    public static int createByteVector$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = 1;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).startVector(i0, arg3, i0);
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        i1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
        i1 = i1 - arg3;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space = i1;
        ((api.java.nio.ByteBuffer) o0).position(i1);
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        ((api.java.nio.ByteBuffer) o0).put(arg1, arg2, arg3);
        iA1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).endVector();
        return iA1;
    }

    /** createSortedVectorOfTables(Landroidx/emoji2/text/flatbuffer/Table;[I)I */
    public static int createSortedVectorOfTables(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        ((api.androidx.emoji2.text.flatbuffer.Table) arg1).sortTables(arg2, o0);
        iA1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).createVectorOfTables(arg2);
        return iA1;
    }

    /** createString(Ljava/lang/CharSequence;)I */
    public static int createString(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).utf8;
        i0 = ((api.androidx.emoji2.text.flatbuffer.Utf8) o0).encodedLength(arg1);
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).addByte(i1);
        i1 = 1;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).startVector(i1, i0, i1);
        o1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        i2 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
        i2 = i2 - i0;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space = i2;
        ((api.java.nio.ByteBuffer) o1).position(i2);
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).utf8;
        o1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        ((api.androidx.emoji2.text.flatbuffer.Utf8) o0).encodeUtf8(arg1, o1);
        iA1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).endVector();
        return iA1;
    }

    /** createString(Ljava/nio/ByteBuffer;)I */
    public static int createString$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        i0 = ((api.java.nio.Buffer) arg1).remaining();
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).addByte(i1);
        i1 = 1;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).startVector(i1, i0, i1);
        o1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        i2 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
        i2 = i2 - i0;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space = i2;
        ((api.java.nio.ByteBuffer) o1).position(i2);
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        ((api.java.nio.ByteBuffer) o0).put$2(arg1);
        iA1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).endVector();
        return iA1;
    }

    /** createUnintializedVector(III)Ljava/nio/ByteBuffer; */
    public static Object createUnintializedVector(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null, oA2 = null;
        int i0 = 0;
        i0 = arg1 * arg2;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).startVector(arg1, arg2, arg3);
        oA1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        arg2 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
        arg2 = arg2 - i0;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space = arg2;
        ((api.java.nio.ByteBuffer) oA1).position(arg2);
        oA1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        oA1 = ((api.java.nio.ByteBuffer) oA1).slice();
        oA2 = api.java.nio.ByteOrder.LITTLE_ENDIAN;
        oA1 = ((api.java.nio.ByteBuffer) oA1).order(oA2);
        ((api.java.nio.ByteBuffer) oA1).limit(i0);
        return oA1;
    }

    /** createVectorOfTables([I)I */
    public static int createVectorOfTables(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).notNested();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 4;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).startVector(i1, i0, i1);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    i1 = ((int[]) arg1)[i0];
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).addOffset(i1);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    iA1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).endVector();
                    return iA1;
            }
        }
    }

    /** dataBuffer()Ljava/nio/ByteBuffer; */
    public static Object dataBuffer(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).finished();
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        return o0;
    }

    /** endTable()I */
    public static int endTable(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtable;
                    if (o0 == null) { block = 29; continue; }
                case 1:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).nested;
                    if (i0 == 0) { block = 29; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).addInt(i0);
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).offset();
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtable_in_use;
                    i2 = i2 + -1;
                case 3:
                    if (i2 < 0) { block = 6; continue; }
                case 4:
                    o3 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtable;
                    i3 = ((int[]) o3)[i2];
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    i2 = i2 + -1;
                    block = 3; continue;
                case 6:
                    i3 = i2;
                case 7:
                    if (i3 < 0) { block = 12; continue; }
                case 8:
                    o4 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtable;
                    i4 = ((int[]) o4)[i3];
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    i4 = i1 - i4;
                    block = 11; continue;
                case 10:
                    i4 = i0;
                case 11:
                    i4 = (short) i4;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).addShort(i4);
                    i3 = i3 + -1;
                    block = 7; continue;
                case 12:
                    i3 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).object_start;
                    i3 = i1 - i3;
                    i3 = (short) i3;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).addShort(i3);
                    i2 = i2 + 3;
                    i3 = 2;
                    i2 = i2 * i3;
                    i2 = (short) i2;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).addShort(i2);
                    i2 = i0;
                case 13:
                    i4 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).num_vtables;
                    if (i2 >= i4) { block = 22; continue; }
                case 14:
                    o4 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    i4 = ((api.java.nio.Buffer) o4).capacity();
                    o5 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtables;
                    i5 = ((int[]) o5)[i2];
                    i4 = i4 - i5;
                    i5 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
                    o6 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    i6 = ((api.java.nio.ByteBuffer) o6).getShort(i4);
                    o7 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    i7 = ((api.java.nio.ByteBuffer) o7).getShort(i5);
                    if (i6 != i7) { block = 21; continue; }
                case 15:
                    i7 = i3;
                case 16:
                    if (i7 >= i6) { block = 20; continue; }
                case 17:
                    o8 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    i9 = i4 + i7;
                    i8 = ((api.java.nio.ByteBuffer) o8).getShort(i9);
                    o9 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    i10 = i5 + i7;
                    i9 = ((api.java.nio.ByteBuffer) o9).getShort(i10);
                    if (i8 == i9) { block = 19; continue; }
                case 18:
                    block = 21; continue;
                case 19:
                    i7 = i7 + 2;
                    block = 16; continue;
                case 20:
                    o4 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtables;
                    i2 = ((int[]) o4)[i2];
                    block = 23; continue;
                case 21:
                    i2 = i2 + 1;
                    block = 13; continue;
                case 22:
                    i2 = i0;
                case 23:
                    if (i2 == 0) { block = 25; continue; }
                case 24:
                    o3 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    i3 = ((api.java.nio.Buffer) o3).capacity();
                    i3 = i3 - i1;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space = i3;
                    o4 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    i2 = i2 - i1;
                    ((api.java.nio.ByteBuffer) o4).putInt(i3, i2);
                    block = 28; continue;
                case 25:
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).num_vtables;
                    o4 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtables;
                    i5 = java.lang.reflect.Array.getLength(o4);
                    if (i2 != i5) { block = 27; continue; }
                case 26:
                    i2 = i2 * i3;
                    o2 = api.java.util.Arrays.copyOf$4(o4, i2);
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtables = o2;
                case 27:
                    o2 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtables;
                    i3 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).num_vtables;
                    i4 = i3 + 1;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).num_vtables = i4;
                    i4 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).offset();
                    ((int[]) o2)[i3] = i4;
                    o2 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    i3 = ((api.java.nio.Buffer) o2).capacity();
                    i3 = i3 - i1;
                    i4 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).offset();
                    i4 = i4 - i1;
                    ((api.java.nio.ByteBuffer) o2).putInt(i3, i4);
                case 28:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).nested = i0;
                    return i1;
                case 29:
                    o0 = api.java.lang.AssertionError.$allocate();
                    o1 = "FlatBuffers: endTable called without startTable";
                    ((api.java.lang.AssertionError) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** endVector()I */
    public static int endVector(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).nested;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).nested = i0;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vector_num_elems;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).putInt(i0);
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).offset();
                    return i0;
                case 2:
                    o0 = api.java.lang.AssertionError.$allocate();
                    o1 = "FlatBuffers: endVector called without startVector";
                    ((api.java.lang.AssertionError) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** finish(I)V */
    public static void finish(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).finish(arg1, i0);
        return;
    }

    /** finish(ILjava/lang/String;)V */
    public static void finish$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).finish(arg1, arg2, i0);
        return;
    }

    /** finish(ILjava/lang/String;Z)V */
    public static void finish$3(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).minalign;
                    i1 = 4;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    i2 = i1;
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    i2 = i2 + 8;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).prep(i0, i2);
                    i0 = ((api.java.lang.String) arg2).length();
                    if (i0 != i1) { block = 8; continue; }
                case 4:
                    i0 = 3;
                case 5:
                    if (i0 < 0) { block = 7; continue; }
                case 6:
                    i1 = ((api.java.lang.String) arg2).charAt(i0);
                    i1 = (byte) i1;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).addByte(i1);
                    i0 = i0 + -1;
                    block = 5; continue;
                case 7:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).finish(arg1, arg3);
                    return;
                case 8:
                    oA1 = api.java.lang.AssertionError.$allocate();
                    arg2 = "FlatBuffers: file identifier must be length 4";
                    ((api.java.lang.AssertionError) oA1).$init(arg2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** finish(IZ)V */
    public static void finish$4(Object self, int arg1, int arg2) throws Throwable {
        Object o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).minalign;
                    i1 = 4;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    i2 = i1;
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    i2 = i2 + i1;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).prep(i0, i2);
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).addOffset(arg1);
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    oA1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    arg1 = ((api.java.nio.Buffer) oA1).capacity();
                    arg2 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
                    arg1 = arg1 - arg2;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).addInt(arg1);
                case 5:
                    oA1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    arg2 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
                    ((api.java.nio.ByteBuffer) oA1).position(arg2);
                    arg1 = 1;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).finished = arg1;
                    return;
            }
        }
    }

    /** finishSizePrefixed(I)V */
    public static void finishSizePrefixed(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).finish(arg1, i0);
        return;
    }

    /** finishSizePrefixed(ILjava/lang/String;)V */
    public static void finishSizePrefixed$2(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).finish(arg1, arg2, i0);
        return;
    }

    /** finished()V */
    public static void finished(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).finished;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.AssertionError.$allocate();
                    o1 = "FlatBuffers: you can only access the serialized buffer after it has been finished by FlatBufferBuilder.finish().";
                    ((api.java.lang.AssertionError) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** forceDefaults(Z)Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder; */
    public static Object forceDefaults(Object self, int arg1) throws Throwable {
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).force_defaults = arg1;
        return self;
    }

    /** init(Ljava/nio/ByteBuffer;Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder$ByteBufferFactory;)Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder; */
    public static Object init(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb_factory = arg2;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb = arg1;
        ((api.java.nio.ByteBuffer) arg1).clear();
        arg1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        arg2 = api.java.nio.ByteOrder.LITTLE_ENDIAN;
        ((api.java.nio.ByteBuffer) arg1).order(arg2);
        iA1 = 1;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).minalign = iA1;
        arg1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        iA1 = ((api.java.nio.Buffer) arg1).capacity();
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtable_in_use = iA1;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).nested = iA1;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).finished = iA1;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).object_start = iA1;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).num_vtables = iA1;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vector_num_elems = iA1;
        return self;
    }

    /** notNested()V */
    public static void notNested(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).nested;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.AssertionError.$allocate();
                    o1 = "FlatBuffers: object serialization must not be nested.";
                    ((api.java.lang.AssertionError) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** offset()I */
    public static int offset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        i0 = ((api.java.nio.Buffer) o0).capacity();
        i1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
        i0 = i0 - i1;
        return i0;
    }

    /** pad(I)V */
    public static void pad(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    if (i1 >= arg1) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    i3 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
                    i3 = i3 + -1;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space = i3;
                    ((api.java.nio.ByteBuffer) o2).put(i3, i0);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** prep(II)V */
    public static void prep(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).minalign;
                    if (arg1 <= i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).minalign = arg1;
                case 2:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    i0 = ((api.java.nio.Buffer) o0).capacity();
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
                    i0 = i0 - i1;
                    i0 = i0 + arg2;
                    i0 = ~i0;
                    i0 = i0 + 1;
                    i1 = arg1 + -1;
                    i0 = i0 & i1;
                case 3:
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
                    i2 = i0 + arg1;
                    i2 = i2 + arg2;
                    if (i1 >= i2) { block = 7; continue; }
                case 4:
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    i1 = ((api.java.nio.Buffer) o1).capacity();
                    o2 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    o3 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb_factory;
                    o3 = api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder.growByteBuffer(o2, o3);
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb = o3;
                    if (o2 == o3) { block = 6; continue; }
                case 5:
                    o3 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb_factory;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder$ByteBufferFactory) o3).releaseByteBuffer(o2);
                case 6:
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
                    o3 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    i3 = ((api.java.nio.Buffer) o3).capacity();
                    i3 = i3 - i1;
                    i2 = i2 + i3;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space = i2;
                    block = 3; continue;
                case 7:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).pad(i0);
                    return;
            }
        }
    }

    /** putBoolean(Z)V */
    public static void putBoolean(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        i1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
        i1 = i1 + -1;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space = i1;
        arg1 = (byte) arg1;
        ((api.java.nio.ByteBuffer) o0).put(i1, arg1);
        return;
    }

    /** putByte(B)V */
    public static void putByte(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        i1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
        i1 = i1 + -1;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space = i1;
        ((api.java.nio.ByteBuffer) o0).put(i1, arg1);
        return;
    }

    /** putDouble(D)V */
    public static void putDouble(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        i1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
        i1 = i1 + -8;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space = i1;
        ((api.java.nio.ByteBuffer) o0).putDouble(i1, Double.longBitsToDouble(bits1));
        return;
    }

    /** putFloat(F)V */
    public static void putFloat(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        i1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
        i1 = i1 + -4;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space = i1;
        ((api.java.nio.ByteBuffer) o0).putFloat(i1, Float.intBitsToFloat(bits1));
        return;
    }

    /** putInt(I)V */
    public static void putInt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        i1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
        i1 = i1 + -4;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space = i1;
        ((api.java.nio.ByteBuffer) o0).putInt(i1, arg1);
        return;
    }

    /** putLong(J)V */
    public static void putLong(Object self, long arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        i1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
        i1 = i1 + -8;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space = i1;
        ((api.java.nio.ByteBuffer) o0).putLong(i1, arg1);
        return;
    }

    /** putShort(S)V */
    public static void putShort(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        i1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
        i1 = i1 + -2;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space = i1;
        ((api.java.nio.ByteBuffer) o0).putShort(i1, arg1);
        return;
    }

    /** required(II)V */
    public static void required(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    i0 = ((api.java.nio.Buffer) o0).capacity();
                    i0 = i0 - arg1;
                    oA1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    arg1 = ((api.java.nio.ByteBuffer) oA1).getInt(i0);
                    i0 = i0 - arg1;
                    oA1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
                    i0 = i0 + arg2;
                    arg1 = ((api.java.nio.ByteBuffer) oA1).getShort(i0);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.java.lang.AssertionError.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "FlatBuffers: field ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA2 = " must be set";
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.AssertionError) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** sizedByteArray()[B */
    public static Object sizedByteArray(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
        o1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        i1 = ((api.java.nio.Buffer) o1).capacity();
        i2 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
        i1 = i1 - i2;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).sizedByteArray(i0, i1);
        return o0;
    }

    /** sizedByteArray(II)[B */
    public static Object sizedByteArray$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).finished();
        oA2 = new byte[arg2];
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        ((api.java.nio.ByteBuffer) o0).position(arg1);
        oA1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        ((api.java.nio.ByteBuffer) oA1).get(oA2);
        return oA2;
    }

    /** sizedInputStream()Ljava/io/InputStream; */
    public static Object sizedInputStream(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).finished();
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        o0 = ((api.java.nio.ByteBuffer) o0).duplicate();
        i1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).space;
        ((api.java.nio.ByteBuffer) o0).position(i1);
        o1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).bb;
        i1 = ((api.java.nio.Buffer) o1).capacity();
        ((api.java.nio.ByteBuffer) o0).limit(i1);
        o1 = api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder$ByteBufferBackedInputStream.$allocate();
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder$ByteBufferBackedInputStream) o1).$init(o0);
        return o1;
    }

    /** slot(I)V */
    public static void slot(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtable;
        i1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).offset();
        ((int[]) o0)[arg1] = i1;
        return;
    }

    /** startTable(I)V */
    public static void startTable(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).notNested();
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 >= arg1) { block = 3; continue; }
                case 2:
                    o0 = new int[arg1];
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtable = o0;
                case 3:
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtable_in_use = arg1;
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vtable;
                    i1 = 0;
                    o1 = null;
                    api.java.util.Arrays.fill$2(o0, i1, arg1, i1);
                    arg1 = 1;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).nested = arg1;
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).offset();
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).object_start = arg1;
                    return;
            }
        }
    }

    /** startVector(III)V */
    public static void startVector(Object self, int arg1, int arg2, int arg3) throws Throwable {
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).notNested();
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).vector_num_elems = arg2;
        arg1 = arg1 * arg2;
        arg2 = 4;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).prep(arg2, arg1);
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).prep(arg3, arg1);
        arg1 = 1;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) self).nested = arg1;
        return;
    }
}
