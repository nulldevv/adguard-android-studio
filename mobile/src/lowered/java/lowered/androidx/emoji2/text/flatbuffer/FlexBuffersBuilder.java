package lowered.androidx.emoji2.text.flatbuffer;

/** FlexBuffersBuilder.java (androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) */
public final class FlexBuffersBuilder {
    public static final boolean $assertionsDisabled = false;
    public static final int BUILDER_FLAG_NONE = 0;
    public static final int BUILDER_FLAG_SHARE_ALL = 7;
    public static final int BUILDER_FLAG_SHARE_KEYS = 1;
    public static final int BUILDER_FLAG_SHARE_KEYS_AND_STRINGS = 3;
    public static final int BUILDER_FLAG_SHARE_KEY_VECTORS = 4;
    public static final int BUILDER_FLAG_SHARE_STRINGS = 2;
    public static final int WIDTH_16 = 1;
    public static final int WIDTH_32 = 2;
    public static final int WIDTH_64 = 3;
    public static int WIDTH_8;
    /** Landroidx/emoji2/text/flatbuffer/ReadWriteBuf; */
    public Object bb;
    public boolean finished;
    public int flags;
    /** Ljava/util/Comparator; */
    public Object keyComparator;
    /** Ljava/util/HashMap; */
    public Object keyPool;
    /** Ljava/util/ArrayList; */
    public Object stack;
    /** Ljava/util/HashMap; */
    public Object stringPool;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 256;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).$init(i0);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf.$allocate();
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) o0).$init(arg1);
        arg1 = 1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).$init(o0, arg1);
        return;
    }

    /** <init>(Landroidx/emoji2/text/flatbuffer/ReadWriteBuf;I)V */
    public static void initialize$3(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).keyPool = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stringPool = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).finished = i0;
        o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$1.$allocate();
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$1) o0).$init(self);
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).keyComparator = o0;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb = arg1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).flags = arg2;
        return;
    }

    /** <init>(Ljava/nio/ByteBuffer;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).$init$2(arg1, i0);
        return;
    }

    /** <init>(Ljava/nio/ByteBuffer;I)V */
    public static void initialize$5(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf.$allocate();
        arg1 = ((api.java.nio.ByteBuffer) arg1).array();
        ((api.androidx.emoji2.text.flatbuffer.ArrayReadWriteBuf) o0).$init(arg1);
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).$init(o0, arg2);
        return;
    }

    /** access$000(Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder;)Landroidx/emoji2/text/flatbuffer/ReadWriteBuf; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) arg1).bb;
        return arg1;
    }

    /** align(I)I */
    public static int align(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    arg1 = i0 << arg1;
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o0).writePosition();
                    i0 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.access$100(i0, arg1);
                case 1:
                    i1 = i0 + -1;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o0).put(i2);
                    i0 = i1;
                    block = 1; continue;
                case 3:
                    return arg1;
            }
        }
    }

    /** createKeyVector(II)Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value; */
    public static Object createKeyVector(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o8 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i12 = 0;
        long l0 = 0L, l3 = 0L, l7 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = (long) arg2;
                    arg2 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder.widthUInBits(l0);
                    i2 = 0;
                    o2 = null;
                    arg2 = api.java.lang.Math.max(i2, arg2);
                    i6 = arg2;
                    arg2 = arg1;
                case 1:
                    o3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    i3 = ((api.java.util.ArrayList) o3).size();
                    if (arg2 >= i3) { block = 3; continue; }
                case 2:
                    o3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    o3 = ((api.java.util.ArrayList) o3).get(arg2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.class);
                    i3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o3).key;
                    l9 = (long) i3;
                    o3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
                    i11 = ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o3).writePosition();
                    arg2 = arg2 + 1;
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i12 = arg2;
                    i3 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.access$500(i7, i8, l9, i11, i12);
                    i6 = api.java.lang.Math.max(i6, i3);
                    block = 1; continue;
                case 3:
                    arg2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).align(i6);
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).writeInt(l0, arg2);
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o0).writePosition();
                case 4:
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (arg1 >= i1) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    o1 = ((api.java.util.ArrayList) o1).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.class);
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o1).key;
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    o1 = ((api.java.util.ArrayList) o1).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.class);
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o1).key;
                    l3 = (long) i1;
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).writeOffset(l3, arg2);
                    arg1 = arg1 + 1;
                    block = 4; continue;
                case 6:
                    oA1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.$allocate();
                    arg2 = 4;
                    i5 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.toTypedVector(arg2, i2);
                    l7 = (long) i0;
                    i4 = -1;
                    o3 = oA1;
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o3).$init(i4, i5, i6, l7);
                    return oA1;
            }
        }
    }

    /** createVector(IIIZZLandroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value;)Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value; */
    public static Object createVector(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        long l3 = 0L, l10 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg6;
                    i2 = arg3;
                    l3 = (long) i2;
                    i5 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder.widthUInBits(l3);
                    i6 = 0;
                    o6 = null;
                    i5 = api.java.lang.Math.max(i6, i5);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o7 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) o0).bb;
                    i7 = ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o7).writePosition();
                    i7 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.access$200(o1, i7, i6);
                    i5 = api.java.lang.Math.max(i5, i7);
                    i7 = 3;
                    block = 3; continue;
                case 2:
                    i7 = 1;
                case 3:
                    i8 = 4;
                    i12 = i5;
                    i5 = arg2;
                case 4:
                    o9 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) o0).stack;
                    i9 = ((api.java.util.ArrayList) o9).size();
                    if (i5 >= i9) { block = 11; continue; }
                case 5:
                    o9 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) o0).stack;
                    o9 = ((api.java.util.ArrayList) o9).get(i5);
                    o9 = bridge.Runtime.cast(o9, api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.class);
                    o10 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) o0).bb;
                    i10 = ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o10).writePosition();
                    i11 = i5 + i7;
                    i9 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.access$200(o9, i10, i11);
                    i12 = api.java.lang.Math.max(i12, i9);
                    i9 = arg2;
                    if (arg4 == 0) { block = 10; continue; }
                case 6:
                    if (i5 != i9) { block = 10; continue; }
                case 7:
                    o8 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) o0).stack;
                    o8 = ((api.java.util.ArrayList) o8).get(i5);
                    o8 = bridge.Runtime.cast(o8, api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.class);
                    i8 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o8).type;
                    i10 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.isTypedVectorElementType(i8);
                    if (i10 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$FlexBufferException.$allocate();
                    o2 = "TypedVector does not support this element type";
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$FlexBufferException) o1).$init(o2);
                    throw (Throwable) o1;
                case 10:
                    i5 = i5 + 1;
                    block = 4; continue;
                case 11:
                    i9 = arg2;
                    i5 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).align(i12);
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    l10 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o1).iValue;
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).writeOffset(l10, i5);
                    l10 = 1L;
                    i7 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o1).minBitWidth;
                    l10 = l10 << i7;
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).writeInt(l10, i5);
                case 13:
                    if (arg5 != 0) { block = 15; continue; }
                case 14:
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).writeInt(l3, i5);
                case 15:
                    o3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) o0).bb;
                    i3 = ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o3).writePosition();
                    i4 = i9;
                case 16:
                    o7 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) o0).stack;
                    i7 = ((api.java.util.ArrayList) o7).size();
                    if (i4 >= i7) { block = 18; continue; }
                case 17:
                    o7 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) o0).stack;
                    o7 = ((api.java.util.ArrayList) o7).get(i4);
                    o7 = bridge.Runtime.cast(o7, api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.class);
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).writeAny(o7, i5);
                    i4 = i4 + 1;
                    block = 16; continue;
                case 18:
                    if (arg4 != 0) { block = 21; continue; }
                case 19:
                    o4 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) o0).stack;
                    i4 = ((api.java.util.ArrayList) o4).size();
                    if (i9 >= i4) { block = 21; continue; }
                case 20:
                    o4 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) o0).bb;
                    o5 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) o0).stack;
                    o5 = ((api.java.util.ArrayList) o5).get(i9);
                    o5 = bridge.Runtime.cast(o5, api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.class);
                    i5 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.access$400(o5, i12);
                    ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o4).put(i5);
                    i9 = i9 + 1;
                    block = 19; continue;
                case 21:
                    o4 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.$allocate();
                    if (o1 == null) { block = 24; continue; }
                case 22:
                    i1 = 9;
                case 23:
                    i11 = i1;
                    block = 30; continue;
                case 24:
                    if (arg4 == 0) { block = 29; continue; }
                case 25:
                    if (arg5 == 0) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    i2 = i6;
                case 28:
                    i1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.toTypedVector(i8, i2);
                    block = 23; continue;
                case 29:
                    i1 = 10;
                    block = 23; continue;
                case 30:
                    l13 = (long) i3;
                    o9 = o4;
                    i10 = arg1;
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) o9).$init(i10, i11, i12, l13);
                    return o4;
            }
        }
    }

    /** putKey(Ljava/lang/String;)I */
    public static int putKey(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o0).writePosition();
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).flags;
                    i1 = i1 & 1;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).keyPool;
                    o1 = ((api.java.util.HashMap) o1).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    o1 = api.java.nio.charset.StandardCharsets.UTF_8;
                    o1 = ((api.java.lang.String) arg1).getBytes(o1);
                    o3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
                    i4 = java.lang.reflect.Array.getLength(o1);
                    ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o3).put(o1, i2, i4);
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
                    ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o1).put(i2);
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).keyPool;
                    o2 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.HashMap) o1).put(arg1, o2);
                    block = 7; continue;
                case 5:
                    i0 = ((api.java.lang.Integer) o1).intValue();
                    block = 7; continue;
                case 6:
                    o1 = api.java.nio.charset.StandardCharsets.UTF_8;
                    o1 = ((api.java.lang.String) arg1).getBytes(o1);
                    o3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
                    i4 = java.lang.reflect.Array.getLength(o1);
                    ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o3).put(o1, i2, i4);
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
                    ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o1).put(i2);
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).keyPool;
                    o2 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.HashMap) o1).put(arg1, o2);
                case 7:
                    return i0;
            }
        }
    }

    /** putUInt(Ljava/lang/String;J)V */
    public static void putUInt(Object self, Object arg1, long arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putKey(arg1);
                    i0 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder.widthUInBits(arg2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA2 = (int) arg2;
                    arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.uInt8(iA1, iA2);
                    block = 7; continue;
                case 2:
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    iA2 = (int) arg2;
                    arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.uInt16(iA1, iA2);
                    block = 7; continue;
                case 4:
                    i1 = 2;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    iA2 = (int) arg2;
                    arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.uInt32(iA1, iA2);
                    block = 7; continue;
                case 6:
                    arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.uInt64(iA1, arg2);
                case 7:
                    oA2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    ((api.java.util.ArrayList) oA2).add(arg1);
                    return;
            }
        }
    }

    /** putUInt64(Ljava/lang/String;J)V */
    public static void putUInt64(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
        iA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putKey(arg1);
        arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.uInt64(iA1, arg2);
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** widthUInBits(J)I */
    public static int widthUInBits(long arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Unsigned.byteToUnsignedInt(i0);
                    l1 = (long) i1;
                    i1 = Long.compare(arg1, l1);
                    if (i1 > 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    oA0 = null;
                    return iA0;
                case 2:
                    i1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Unsigned.shortToUnsignedInt(i0);
                    l1 = (long) i1;
                    i1 = Long.compare(arg1, l1);
                    if (i1 > 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    l0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Unsigned.intToUnsignedLong(i0);
                    iA0 = Long.compare(arg1, l0);
                    if (iA0 > 0) { block = 6; continue; }
                case 5:
                    iA0 = 2;
                    return iA0;
                case 6:
                    iA0 = 3;
                    return iA0;
            }
        }
    }

    /** writeAny(Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value;I)V */
    public static void writeAny(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) arg1).type;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 2;
                    if (i0 == i1) { block = 7; continue; }
                case 3:
                    i1 = 3;
                    if (i0 == i1) { block = 6; continue; }
                case 4:
                    i1 = 26;
                    if (i0 == i1) { block = 7; continue; }
                case 5:
                    l0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) arg1).iValue;
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).writeOffset(l0, arg2);
                    block = 8; continue;
                case 6:
                    l0 = Double.doubleToRawLongBits(((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) arg1).dValue);
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).writeDouble(Double.longBitsToDouble(l0), arg2);
                    block = 8; continue;
                case 7:
                    l0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) arg1).iValue;
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).writeInt(l0, arg2);
                case 8:
                    return;
            }
        }
    }

    /** writeBlob(I[BIZ)Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value; */
    public static Object writeBlob(Object self, int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    l0 = (long) i0;
                    i0 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder.widthUInBits(l0);
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).align(i0);
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    l2 = (long) i2;
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).writeInt(l2, i1);
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o1).writePosition();
                    o2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
                    i3 = java.lang.reflect.Array.getLength(arg2);
                    i4 = 0;
                    o4 = null;
                    ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o2).put(arg2, i4, i3);
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
                    ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) arg2).put(i4);
                case 2:
                    oA1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.blob(arg1, i1, arg3, i0);
                    return oA1;
            }
        }
    }

    /** writeDouble(DI)V */
    public static void writeDouble(Object self, double arg1, int arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object oA3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    oA3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
                    iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(bits1));
                    ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) oA3).putFloat(Float.intBitsToFloat(iA1));
                    block = 4; continue;
                case 2:
                    i0 = 8;
                    if (arg2 != i0) { block = 4; continue; }
                case 3:
                    oA3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
                    ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) oA3).putDouble(Double.longBitsToDouble(bits1));
                case 4:
                    return;
            }
        }
    }

    /** writeInt(JI)V */
    public static void writeInt(Object self, long arg1, int arg2) throws Throwable {
        Object oA3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg2 == i0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    if (arg2 == i0) { block = 7; continue; }
                case 2:
                    i0 = 4;
                    if (arg2 == i0) { block = 6; continue; }
                case 3:
                    i0 = 8;
                    if (arg2 == i0) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    oA3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
                    ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) oA3).putLong(arg1);
                    block = 9; continue;
                case 6:
                    oA3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
                    iA1 = (int) arg1;
                    ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) oA3).putInt(iA1);
                    block = 9; continue;
                case 7:
                    oA3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
                    iA1 = (int) arg1;
                    iA1 = (short) iA1;
                    ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) oA3).putShort(iA1);
                    block = 9; continue;
                case 8:
                    oA3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
                    iA1 = (int) arg1;
                    iA1 = (byte) iA1;
                    ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) oA3).put(iA1);
                case 9:
                    return;
            }
        }
    }

    /** writeOffset(JI)V */
    public static void writeOffset(Object self, long arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
        i0 = ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o0).writePosition();
        l0 = (long) i0;
        l0 = l0 - arg1;
        iA1 = (int) l0;
        arg1 = (long) iA1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).writeInt(arg1, arg2);
        return;
    }

    /** writeString(ILjava/lang/String;)Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value; */
    public static Object writeString(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.java.nio.charset.StandardCharsets.UTF_8;
        arg2 = ((api.java.lang.String) arg2).getBytes(o0);
        i0 = 5;
        i1 = 1;
        oA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).writeBlob(arg1, arg2, i0, i1);
        return oA1;
    }

    /** endMap(Ljava/lang/String;I)I */
    public static int endMap(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o4 = null, o5 = null, o6 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putKey(arg1);
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    i0 = ((api.java.util.ArrayList) arg1).size();
                    arg1 = ((api.java.util.ArrayList) arg1).subList(arg2, i0);
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).keyComparator;
                    api.java.util.Collections.sort(arg1, o0);
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    iA1 = ((api.java.util.ArrayList) arg1).size();
                    iA1 = iA1 - arg2;
                    o6 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).createKeyVector(arg2, iA1);
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    iA1 = ((api.java.util.ArrayList) arg1).size();
                    i3 = iA1 - arg2;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    i2 = arg2;
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) o0).createVector(i1, i2, i3, i4, i5, o6);
                case 1:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 <= arg2) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    i1 = ((api.java.util.ArrayList) o0).size();
                    i1 = i1 + -1;
                    ((api.java.util.ArrayList) o0).remove(i1);
                    block = 1; continue;
                case 3:
                    oA2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    ((api.java.util.ArrayList) oA2).add(arg1);
                    lA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) arg1).iValue;
                    iA1 = (int) lA1;
                    return iA1;
            }
        }
    }

    /** endVector(Ljava/lang/String;IZZ)I */
    public static int endVector(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o6 = null, oA2 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putKey(arg1);
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    iA1 = ((api.java.util.ArrayList) arg1).size();
                    i3 = iA1 - arg2;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    i2 = arg2;
                    i4 = arg3;
                    i5 = arg4;
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) o0).createVector(i1, i2, i3, i4, i5, o6);
                case 1:
                    oA3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    arg3 = ((api.java.util.ArrayList) oA3).size();
                    if (arg3 <= arg2) { block = 3; continue; }
                case 2:
                    oA3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    arg4 = ((api.java.util.ArrayList) oA3).size();
                    arg4 = arg4 + -1;
                    ((api.java.util.ArrayList) oA3).remove(arg4);
                    block = 1; continue;
                case 3:
                    oA2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    ((api.java.util.ArrayList) oA2).add(arg1);
                    lA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) arg1).iValue;
                    iA1 = (int) lA1;
                    return iA1;
            }
        }
    }

    /** finish()Ljava/nio/ByteBuffer; */
    public static Object finish(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
        i1 = 0;
        o1 = null;
        o0 = ((api.java.util.ArrayList) o0).get(i1);
        o0 = bridge.Runtime.cast(o0, api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.class);
        o2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
        i2 = ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o2).writePosition();
        i0 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.access$200(o0, i2, i1);
        i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).align(i0);
        o2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
        o2 = ((api.java.util.ArrayList) o2).get(i1);
        o2 = bridge.Runtime.cast(o2, api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.class);
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).writeAny(o2, i0);
        o2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
        o3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
        o3 = ((api.java.util.ArrayList) o3).get(i1);
        o3 = bridge.Runtime.cast(o3, api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.class);
        i3 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.access$300(o3);
        ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o2).put(i3);
        o2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
        i0 = (byte) i0;
        ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o2).put(i0);
        i0 = 1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).finished = i0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) o0).data();
        o2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
        i2 = ((api.androidx.emoji2.text.flatbuffer.ReadWriteBuf) o2).writePosition();
        o0 = api.java.nio.ByteBuffer.wrap(o0, i1, i2);
        return o0;
    }

    /** getBuffer()Landroidx/emoji2/text/flatbuffer/ReadWriteBuf; */
    public static Object getBuffer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).bb;
        return o0;
    }

    /** putBlob(Ljava/lang/String;[B)I */
    public static int putBlob(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long lA1 = 0L;
        iA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putKey(arg1);
        i0 = 25;
        i1 = 0;
        o1 = null;
        arg1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).writeBlob(iA1, arg2, i0, i1);
        arg2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
        ((api.java.util.ArrayList) arg2).add(arg1);
        lA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) arg1).iValue;
        iA1 = (int) lA1;
        return iA1;
    }

    /** putBlob([B)I */
    public static int putBlob$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        iA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putBlob(o0, arg1);
        return iA1;
    }

    /** putBoolean(Ljava/lang/String;Z)V */
    public static void putBoolean(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
        iA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putKey(arg1);
        arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.bool(iA1, arg2);
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** putBoolean(Z)V */
    public static void putBoolean$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putBoolean(o0, arg1);
        return;
    }

    /** putFloat(D)V */
    public static void putFloat(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putFloat(o0, Double.longBitsToDouble(bits1));
        return;
    }

    /** putFloat(F)V */
    public static void putFloat$2(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putFloat(o0, Float.intBitsToFloat(bits1));
        return;
    }

    /** putFloat(Ljava/lang/String;D)V */
    public static void putFloat$3(Object self, Object arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
        iA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putKey(arg1);
        arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.float64(iA1, Double.longBitsToDouble(bits2));
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** putFloat(Ljava/lang/String;F)V */
    public static void putFloat$4(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
        iA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putKey(arg1);
        arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.float32(iA1, Float.intBitsToFloat(bits2));
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** putInt(I)V */
    public static void putInt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putInt(o0, arg1);
        return;
    }

    /** putInt(J)V */
    public static void putInt$2(Object self, long arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putInt(o0, arg1);
        return;
    }

    /** putInt(Ljava/lang/String;I)V */
    public static void putInt$3(Object self, Object arg1, int arg2) throws Throwable {
        long l0 = 0L;
        l0 = (long) arg2;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putInt(arg1, l0);
        return;
    }

    /** putInt(Ljava/lang/String;J)V */
    public static void putInt$4(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putKey(arg1);
                    l0 = -128L;
                    i0 = Long.compare(l0, arg2);
                    if (i0 > 0) { block = 3; continue; }
                case 1:
                    l0 = 127L;
                    i0 = Long.compare(arg2, l0);
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    iA2 = (int) arg2;
                    arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.int8(iA1, iA2);
                    ((api.java.util.ArrayList) o0).add(arg1);
                    block = 10; continue;
                case 3:
                    l0 = -32768L;
                    i0 = Long.compare(l0, arg2);
                    if (i0 > 0) { block = 6; continue; }
                case 4:
                    l0 = 32767L;
                    i0 = Long.compare(arg2, l0);
                    if (i0 > 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    iA2 = (int) arg2;
                    arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.int16(iA1, iA2);
                    ((api.java.util.ArrayList) o0).add(arg1);
                    block = 10; continue;
                case 6:
                    l0 = -2147483648L;
                    i0 = Long.compare(l0, arg2);
                    if (i0 > 0) { block = 9; continue; }
                case 7:
                    l0 = 2147483647L;
                    i0 = Long.compare(arg2, l0);
                    if (i0 > 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    iA2 = (int) arg2;
                    arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.int32(iA1, iA2);
                    ((api.java.util.ArrayList) o0).add(arg1);
                    block = 10; continue;
                case 9:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.int64(iA1, arg2);
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 10:
                    return;
            }
        }
    }

    /** putString(Ljava/lang/String;)I */
    public static int putString(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        iA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putString(o0, arg1);
        return iA1;
    }

    /** putString(Ljava/lang/String;Ljava/lang/String;)I */
    public static int putString$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        long l1 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putKey(arg1);
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).flags;
                    i0 = i0 & 2;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stringPool;
                    o0 = ((api.java.util.HashMap) o0).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).writeString(iA1, arg2);
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stringPool;
                    l1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) arg1).iValue;
                    i1 = (int) l1;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.HashMap) o0).put(arg2, o1);
                    arg2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    ((api.java.util.ArrayList) arg2).add(arg1);
                    lA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) arg1).iValue;
                    iA1 = (int) lA1;
                    return iA1;
                case 3:
                    iA2 = ((api.java.lang.String) arg2).length();
                    l1 = (long) iA2;
                    iA2 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder.widthUInBits(l1);
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    i2 = ((api.java.lang.Integer) o0).intValue();
                    i3 = 5;
                    arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.blob(iA1, i2, i3, iA2);
                    ((api.java.util.ArrayList) o1).add(arg1);
                    iA1 = ((api.java.lang.Integer) o0).intValue();
                    return iA1;
                case 4:
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).writeString(iA1, arg2);
                    arg2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
                    ((api.java.util.ArrayList) arg2).add(arg1);
                    lA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) arg1).iValue;
                    iA1 = (int) lA1;
                    return iA1;
            }
        }
    }

    /** putUInt(I)V */
    public static void putUInt$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l1 = 0L;
        i0 = 0;
        o0 = null;
        l1 = (long) arg1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putUInt(o0, l1);
        return;
    }

    /** putUInt(J)V */
    public static void putUInt$3(Object self, long arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putUInt(o0, arg1);
        return;
    }

    /** putUInt64(Ljava/math/BigInteger;)V */
    public static void putUInt64$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l1 = 0L;
        i0 = 0;
        o0 = null;
        l1 = ((api.java.math.BigInteger) arg1).longValue();
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).putUInt64(o0, l1);
        return;
    }

    /** startMap()I */
    public static int startMap(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
        i0 = ((api.java.util.ArrayList) o0).size();
        return i0;
    }

    /** startVector()I */
    public static int startVector(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder) self).stack;
        i0 = ((api.java.util.ArrayList) o0).size();
        return i0;
    }
}
