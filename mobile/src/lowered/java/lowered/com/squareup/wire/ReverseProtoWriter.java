package lowered.com.squareup.wire;

/** ReverseProtoWriter.kt (com.squareup.wire.w) */
public final class ReverseProtoWriter {
    /** Lcom/squareup/wire/w$a; */
    public static Object h;
    /** [B */
    public static byte[] i;
    /** LZ8/b; */
    public Object tail;
    /** LZ8/b; */
    public Object head;
    /** LZ8/b$a; */
    public Object cursor;
    /** [B */
    public byte[] array;
    public int arrayLimit;
    /** Le7/g; */
    public Object forwardBuffer;
    /** Le7/g; */
    public Object forwardWriter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.com.squareup.wire.ReverseProtoWriter$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.squareup.wire.ReverseProtoWriter$a) o0).$init(o1);
        api.com.squareup.wire.ReverseProtoWriter.h = o0;
        i0 = 0;
        o0 = null;
        o0 = new byte[i0];
        api.com.squareup.wire.ReverseProtoWriter.i = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.Z8.Buffer.$allocate();
        ((api.Z8.Buffer) o0).$init();
        ((api.com.squareup.wire.ReverseProtoWriter) self).tail = o0;
        o0 = api.Z8.Buffer.$allocate();
        ((api.Z8.Buffer) o0).$init();
        ((api.com.squareup.wire.ReverseProtoWriter) self).head = o0;
        o0 = api.Z8.Buffer$a.$allocate();
        ((api.Z8.Buffer$a) o0).$init();
        ((api.com.squareup.wire.ReverseProtoWriter) self).cursor = o0;
        o0 = api.com.squareup.wire.ReverseProtoWriter.i;
        ((api.com.squareup.wire.ReverseProtoWriter) self).array = o0;
        o0 = api.e7.Lazy$k.NONE;
        o1 = api.com.squareup.wire.ReverseProtoWriter$b.e;
        o1 = api.e7.h.a(o0, o1);
        ((api.com.squareup.wire.ReverseProtoWriter) self).forwardBuffer = o1;
        o1 = api.com.squareup.wire.ReverseProtoWriter$c.$allocate();
        ((api.com.squareup.wire.ReverseProtoWriter$c) o1).$init(self);
        o0 = api.e7.h.a(o0, o1);
        ((api.com.squareup.wire.ReverseProtoWriter) self).forwardWriter = o0;
        return;
    }

    /** a(Lcom/squareup/wire/w;)LZ8/b; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.com.squareup.wire.ReverseProtoWriter) arg1).getForwardBuffer();
        return arg1;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.squareup.wire.ReverseProtoWriter) self).array;
                    o1 = api.com.squareup.wire.ReverseProtoWriter.i;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.squareup.wire.ReverseProtoWriter) self).cursor;
                    ((api.Z8.Buffer$a) o0).close();
                    o0 = ((api.com.squareup.wire.ReverseProtoWriter) self).head;
                    i2 = ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit;
                    l2 = (long) i2;
                    ((api.Z8.Buffer) o0).skip(l2);
                    o0 = ((api.com.squareup.wire.ReverseProtoWriter) self).head;
                    o2 = ((api.com.squareup.wire.ReverseProtoWriter) self).tail;
                    ((api.Z8.Buffer) o0).A0(o2);
                    o0 = ((api.com.squareup.wire.ReverseProtoWriter) self).tail;
                    o2 = ((api.com.squareup.wire.ReverseProtoWriter) self).head;
                    ((api.com.squareup.wire.ReverseProtoWriter) self).tail = o2;
                    ((api.com.squareup.wire.ReverseProtoWriter) self).head = o0;
                    ((api.com.squareup.wire.ReverseProtoWriter) self).array = o1;
                    i0 = 0;
                    o0 = null;
                    ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit = i0;
                    return;
            }
        }
    }

    /** c()I */
    public static int getByteCount(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L;
        o0 = ((api.com.squareup.wire.ReverseProtoWriter) self).tail;
        l0 = ((api.Z8.Buffer) o0).getSize();
        i0 = (int) l0;
        o1 = ((api.com.squareup.wire.ReverseProtoWriter) self).array;
        i1 = java.lang.reflect.Array.getLength(o1);
        i2 = ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit;
        i1 = i1 - i2;
        i0 = i0 + i1;
        return i0;
    }

    /** d()LZ8/b; */
    public static Object getForwardBuffer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.ReverseProtoWriter) self).forwardBuffer;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.Z8.Buffer.class);
        return o0;
    }

    /** e()Lcom/squareup/wire/u; */
    public static Object getForwardWriter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.ReverseProtoWriter) self).forwardWriter;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.squareup.wire.ProtoWriter.class);
        return o0;
    }

    /** f(I)V */
    public static void f(Object self, int minByteCount) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit;
                    if (i0 < minByteCount) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.squareup.wire.ReverseProtoWriter) self).b();
                    o0 = ((api.com.squareup.wire.ReverseProtoWriter) self).head;
                    o1 = ((api.com.squareup.wire.ReverseProtoWriter) self).cursor;
                    ((api.Z8.Buffer) o0).s0(o1);
                    o0 = ((api.com.squareup.wire.ReverseProtoWriter) self).cursor;
                    ((api.Z8.Buffer$a) o0).f(minByteCount);
                    oA1 = ((api.com.squareup.wire.ReverseProtoWriter) self).cursor;
                    l0 = ((api.Z8.Buffer$a) oA1).k;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.Z8.Buffer$a) oA1).n;
                    oA1 = ((api.Z8.Buffer$a) oA1).l;
                    api.kotlin.jvm.internal.Intrinsics.d(oA1);
                    minByteCount = java.lang.reflect.Array.getLength(oA1);
                    if (i0 != minByteCount) { block = 5; continue; }
                case 4:
                    oA1 = ((api.com.squareup.wire.ReverseProtoWriter) self).cursor;
                    oA1 = ((api.Z8.Buffer$a) oA1).l;
                    api.kotlin.jvm.internal.Intrinsics.d(oA1);
                    ((api.com.squareup.wire.ReverseProtoWriter) self).array = oA1;
                    oA1 = ((api.com.squareup.wire.ReverseProtoWriter) self).cursor;
                    minByteCount = ((api.Z8.Buffer$a) oA1).n;
                    ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit = minByteCount;
                    return;
                case 5:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Check failed.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** g(LZ8/e;)V */
    public static void g(Object self, Object value) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(value, o0);
                    i0 = ((api.Z8.ByteString) value).getSize();
                case 1:
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i1 = 1;
                    ((api.com.squareup.wire.ReverseProtoWriter) self).f(i1);
                    i1 = ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit;
                    i1 = api.java.lang.Math.min(i1, i0);
                    i2 = ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit;
                    i2 = i2 - i1;
                    ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit = i2;
                    i0 = i0 - i1;
                    o3 = ((api.com.squareup.wire.ReverseProtoWriter) self).array;
                    ((api.Z8.ByteString) value).d(i0, o3, i2, i1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** h(I)V */
    public static void h(Object self, int value) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        i0 = 4;
        ((api.com.squareup.wire.ReverseProtoWriter) self).f(i0);
        i0 = ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit;
        i1 = i0 + -4;
        ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit = i1;
        o2 = ((api.com.squareup.wire.ReverseProtoWriter) self).array;
        i3 = i0 + -3;
        i4 = value & 255;
        i4 = (byte) i4;
        ((byte[]) o2)[i1] = (byte) i4;
        i1 = i0 + -2;
        i4 = value >>> 8;
        i4 = i4 & 255;
        i4 = (byte) i4;
        ((byte[]) o2)[i3] = (byte) i4;
        i0 = i0 + -1;
        i3 = value >>> 16;
        i3 = i3 & 255;
        i3 = (byte) i3;
        ((byte[]) o2)[i1] = (byte) i3;
        value = value >>> 24;
        value = value & 255;
        value = (byte) value;
        ((byte[]) o2)[i0] = (byte) value;
        return;
    }

    /** i(J)V */
    public static void i(Object self, long value) throws Throwable {
        Object o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i7 = 0, iA1 = 0;
        long l5 = 0L, l7 = 0L;
        i0 = 8;
        ((api.com.squareup.wire.ReverseProtoWriter) self).f(i0);
        i1 = ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit;
        i2 = i1 + -8;
        ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit = i2;
        o3 = ((api.com.squareup.wire.ReverseProtoWriter) self).array;
        i4 = i1 + -7;
        l5 = 255L;
        l7 = value & l5;
        i7 = (int) l7;
        i7 = (byte) i7;
        ((byte[]) o3)[i2] = (byte) i7;
        i2 = i1 + -6;
        l7 = value >>> i0;
        l7 = l7 & l5;
        i0 = (int) l7;
        i0 = (byte) i0;
        ((byte[]) o3)[i4] = (byte) i0;
        i0 = i1 + -5;
        i4 = 16;
        l7 = value >>> i4;
        l7 = l7 & l5;
        i4 = (int) l7;
        i4 = (byte) i4;
        ((byte[]) o3)[i2] = (byte) i4;
        i2 = i1 + -4;
        i4 = 24;
        l7 = value >>> i4;
        l7 = l7 & l5;
        i4 = (int) l7;
        i4 = (byte) i4;
        ((byte[]) o3)[i0] = (byte) i4;
        i0 = i1 + -3;
        i4 = 32;
        l7 = value >>> i4;
        l7 = l7 & l5;
        i4 = (int) l7;
        i4 = (byte) i4;
        ((byte[]) o3)[i2] = (byte) i4;
        i2 = i1 + -2;
        i4 = 40;
        l7 = value >>> i4;
        l7 = l7 & l5;
        i4 = (int) l7;
        i4 = (byte) i4;
        ((byte[]) o3)[i0] = (byte) i4;
        i1 = i1 + -1;
        i0 = 48;
        l7 = value >>> i0;
        l7 = l7 & l5;
        i0 = (int) l7;
        i0 = (byte) i0;
        ((byte[]) o3)[i2] = (byte) i0;
        i0 = 56;
        value = value >>> i0;
        value = value & l5;
        iA1 = (int) value;
        iA1 = (byte) iA1;
        ((byte[]) o3)[i1] = (byte) iA1;
        return;
    }

    /** j(Lkotlin/jvm/functions/Function1;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.com.squareup.wire.ReverseProtoWriter) self).getForwardWriter();
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        arg1 = ((api.com.squareup.wire.ReverseProtoWriter) self).getForwardBuffer();
        arg1 = ((api.Z8.Buffer) arg1).I0();
        ((api.com.squareup.wire.ReverseProtoWriter) self).g(arg1);
        return;
    }

    /** k(I)V */
    public static void k(Object self, int value) throws Throwable {
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (value < 0) { block = 2; continue; }
                case 1:
                    ((api.com.squareup.wire.ReverseProtoWriter) self).o(value);
                    block = 3; continue;
                case 2:
                    l0 = (long) value;
                    ((api.com.squareup.wire.ReverseProtoWriter) self).p(l0);
                case 3:
                    return;
            }
        }
    }

    /** l(Ljava/lang/String;)V */
    public static void l(Object self, Object value) throws Throwable {
        Object o0 = null, o3 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(value, o0);
                    i0 = ((api.java.lang.String) value).length();
                    i1 = 1;
                    i0 = i0 - i1;
                case 1:
                    if (i0 < 0) { block = 23; continue; }
                case 2:
                    i2 = i0 + -1;
                    i3 = ((api.java.lang.String) value).charAt(i0);
                    i4 = 128;
                    i5 = -1;
                    if (i3 >= i4) { block = 8; continue; }
                case 3:
                    ((api.com.squareup.wire.ReverseProtoWriter) self).f(i1);
                    i0 = ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit;
                    o6 = ((api.com.squareup.wire.ReverseProtoWriter) self).array;
                    i0 = i0 + i5;
                    i3 = (byte) i3;
                    ((byte[]) o6)[i0] = (byte) i3;
                    i3 = i2 - i0;
                    i3 = api.java.lang.Math.max(i5, i3);
                    i9 = i2;
                    i2 = i0;
                    i0 = i9;
                case 4:
                    if (i0 <= i3) { block = 7; continue; }
                case 5:
                    i5 = ((api.java.lang.String) value).charAt(i0);
                    if (i5 >= i4) { block = 7; continue; }
                case 6:
                    i0 = i0 + -1;
                    i2 = i2 + -1;
                    i5 = (byte) i5;
                    ((byte[]) o6)[i2] = (byte) i5;
                    block = 4; continue;
                case 7:
                    ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit = i2;
                    block = 1; continue;
                case 8:
                    i6 = 2048;
                    if (i3 >= i6) { block = 10; continue; }
                case 9:
                    i0 = 2;
                    ((api.com.squareup.wire.ReverseProtoWriter) self).f(i0);
                    o0 = ((api.com.squareup.wire.ReverseProtoWriter) self).array;
                    i5 = ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit;
                    i6 = i5 + -1;
                    i7 = i3 & 63;
                    i4 = i4 | i7;
                    i4 = (byte) i4;
                    ((byte[]) o0)[i6] = (byte) i4;
                    i5 = i5 + -2;
                    ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit = i5;
                    i3 = i3 >> 6;
                    i3 = i3 | 192;
                    i3 = (byte) i3;
                    ((byte[]) o0)[i5] = (byte) i3;
                    block = 22; continue;
                case 10:
                    i6 = 55296;
                    i7 = 63;
                    if (i3 < i6) { block = 21; continue; }
                case 11:
                    i6 = 57343;
                    if (i3 <= i6) { block = 13; continue; }
                case 12:
                    block = 21; continue;
                case 13:
                    if (i2 < 0) { block = 15; continue; }
                case 14:
                    i6 = ((api.java.lang.String) value).charAt(i2);
                    block = 16; continue;
                case 15:
                    i6 = 0x7fffffff;
                case 16:
                    i8 = 56319;
                    if (i6 > i8) { block = 20; continue; }
                case 17:
                    i8 = 56320;
                    if (i8 > i3) { block = 20; continue; }
                case 18:
                    i8 = 57344;
                    if (i3 >= i8) { block = 20; continue; }
                case 19:
                    i0 = i0 + -2;
                    i2 = i6 & 1023;
                    i2 = i2 << 10;
                    i3 = i3 & 1023;
                    i2 = i2 | i3;
                    i3 = 0x10000;
                    i2 = i2 + i3;
                    i3 = 4;
                    ((api.com.squareup.wire.ReverseProtoWriter) self).f(i3);
                    o3 = ((api.com.squareup.wire.ReverseProtoWriter) self).array;
                    i5 = ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit;
                    i6 = i5 + -1;
                    i8 = i2 & 63;
                    i8 = i8 | i4;
                    i8 = (byte) i8;
                    ((byte[]) o3)[i6] = (byte) i8;
                    i6 = i5 + -2;
                    i8 = i2 >> 6;
                    i8 = i8 & i7;
                    i8 = i8 | i4;
                    i8 = (byte) i8;
                    ((byte[]) o3)[i6] = (byte) i8;
                    i6 = i5 + -3;
                    i8 = i2 >> 12;
                    i7 = i7 & i8;
                    i4 = i4 | i7;
                    i4 = (byte) i4;
                    ((byte[]) o3)[i6] = (byte) i4;
                    i5 = i5 + -4;
                    ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit = i5;
                    i2 = i2 >> 18;
                    i2 = i2 | 240;
                    i2 = (byte) i2;
                    ((byte[]) o3)[i5] = (byte) i2;
                    block = 1; continue;
                case 20:
                    ((api.com.squareup.wire.ReverseProtoWriter) self).f(i1);
                    o0 = ((api.com.squareup.wire.ReverseProtoWriter) self).array;
                    i3 = ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit;
                    i3 = i3 + i5;
                    ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit = i3;
                    ((byte[]) o0)[i3] = (byte) i7;
                    block = 22; continue;
                case 21:
                    i0 = 3;
                    ((api.com.squareup.wire.ReverseProtoWriter) self).f(i0);
                    o0 = ((api.com.squareup.wire.ReverseProtoWriter) self).array;
                    i5 = ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit;
                    i6 = i5 + -1;
                    i8 = i3 & 63;
                    i8 = i8 | i4;
                    i8 = (byte) i8;
                    ((byte[]) o0)[i6] = (byte) i8;
                    i6 = i5 + -2;
                    i8 = i3 >> 6;
                    i7 = i7 & i8;
                    i4 = i4 | i7;
                    i4 = (byte) i4;
                    ((byte[]) o0)[i6] = (byte) i4;
                    i5 = i5 + -3;
                    ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit = i5;
                    i3 = i3 >> 12;
                    i3 = i3 | 224;
                    i3 = (byte) i3;
                    ((byte[]) o0)[i5] = (byte) i3;
                case 22:
                    i0 = i2;
                    block = 1; continue;
                case 23:
                    return;
            }
        }
    }

    /** m(ILcom/squareup/wire/d;)V */
    public static void m(Object self, int fieldNumber, Object fieldEncoding) throws Throwable {
        Object o0 = null;
        o0 = "fieldEncoding";
        api.kotlin.jvm.internal.Intrinsics.g(fieldEncoding, o0);
        o0 = api.com.squareup.wire.ProtoWriter.b;
        fieldNumber = ((api.com.squareup.wire.ProtoWriter$a) o0).f(fieldNumber, fieldEncoding);
        ((api.com.squareup.wire.ReverseProtoWriter) self).o(fieldNumber);
        return;
    }

    /** n(LZ8/c;)V */
    public static void n(Object self, Object sink) throws Throwable {
        Object o0 = null;
        o0 = "sink";
        api.kotlin.jvm.internal.Intrinsics.g(sink, o0);
        ((api.com.squareup.wire.ReverseProtoWriter) self).b();
        o0 = ((api.com.squareup.wire.ReverseProtoWriter) self).tail;
        ((api.Z8.BufferedSink) sink).A0(o0);
        return;
    }

    /** o(I)V */
    public static void o(Object self, int value) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.squareup.wire.ProtoWriter.b;
                    i0 = ((api.com.squareup.wire.ProtoWriter$a) o0).h(value);
                    ((api.com.squareup.wire.ReverseProtoWriter) self).f(i0);
                    i1 = ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit;
                    i1 = i1 - i0;
                    ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit = i1;
                case 1:
                    i0 = value & -128;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.squareup.wire.ReverseProtoWriter) self).array;
                    i2 = i1 + 1;
                    i3 = value & 127;
                    i3 = i3 | 128;
                    i3 = (byte) i3;
                    ((byte[]) o0)[i1] = (byte) i3;
                    value = value >>> 7;
                    i1 = i2;
                    block = 1; continue;
                case 3:
                    o0 = ((api.com.squareup.wire.ReverseProtoWriter) self).array;
                    value = (byte) value;
                    ((byte[]) o0)[i1] = (byte) value;
                    return;
            }
        }
    }

    /** p(J)V */
    public static void p(Object self, long value) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.squareup.wire.ProtoWriter.b;
                    i0 = ((api.com.squareup.wire.ProtoWriter$a) o0).i(value);
                    ((api.com.squareup.wire.ReverseProtoWriter) self).f(i0);
                    i1 = ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit;
                    i1 = i1 - i0;
                    ((api.com.squareup.wire.ReverseProtoWriter) self).arrayLimit = i1;
                case 1:
                    l2 = -128L;
                    l2 = l2 & value;
                    l4 = 0L;
                    i0 = Long.compare(l2, l4);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.squareup.wire.ReverseProtoWriter) self).array;
                    i2 = i1 + 1;
                    l3 = 127L;
                    l3 = l3 & value;
                    l5 = 128L;
                    l3 = l3 | l5;
                    i3 = (int) l3;
                    i3 = (byte) i3;
                    ((byte[]) o0)[i1] = (byte) i3;
                    i0 = 7;
                    value = value >>> i0;
                    i1 = i2;
                    block = 1; continue;
                case 3:
                    o0 = ((api.com.squareup.wire.ReverseProtoWriter) self).array;
                    iA1 = (int) value;
                    iA1 = (byte) iA1;
                    ((byte[]) o0)[i1] = (byte) iA1;
                    return;
            }
        }
    }
}
