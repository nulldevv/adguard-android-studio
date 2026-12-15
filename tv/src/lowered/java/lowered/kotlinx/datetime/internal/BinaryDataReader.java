package lowered.kotlinx.datetime.internal;

/** BinaryDataReader.kt (kotlinx.datetime.internal.BinaryDataReader) */
public final class BinaryDataReader {
    /** [B */
    public byte[] bytes;
    public int position;

    /** <init>([BI)V */
    public static void initialize(Object self, Object bytes, int position) throws Throwable {
        Object o0 = null;
        o0 = "bytes";
        api.kotlin.jvm.internal.Intrinsics.f(bytes, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.BinaryDataReader) self).bytes = bytes;
        ((api.kotlinx.datetime.internal.BinaryDataReader) self).position = position;
        return;
    }

    /** <init>([BIILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA2 = null;
                case 2:
                    ((api.kotlinx.datetime.internal.BinaryDataReader) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** readAsciiChar()C */
    public static int readAsciiChar(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.kotlinx.datetime.internal.BinaryDataReader) self).readByte();
        i0 = (char) i0;
        return i0;
    }

    /** readByte()B */
    public static int readByte(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = ((api.kotlinx.datetime.internal.BinaryDataReader) self).bytes;
        i1 = ((api.kotlinx.datetime.internal.BinaryDataReader) self).position;
        i2 = i1 + 1;
        ((api.kotlinx.datetime.internal.BinaryDataReader) self).position = i2;
        i0 = ((byte[]) o0)[i1];
        return i0;
    }

    /** readInt()I */
    public static int readInt(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.kotlinx.datetime.internal.BinaryDataReader) self).bytes;
        i1 = ((api.kotlinx.datetime.internal.BinaryDataReader) self).position;
        i2 = ((byte[]) o0)[i1];
        i2 = i2 & 255;
        i2 = i2 << 24;
        i3 = i1 + 1;
        i3 = ((byte[]) o0)[i3];
        i3 = i3 & 255;
        i3 = i3 << 16;
        i2 = i2 | i3;
        i3 = i1 + 2;
        i3 = ((byte[]) o0)[i3];
        i3 = i3 & 255;
        i3 = i3 << 8;
        i2 = i2 | i3;
        i3 = i1 + 3;
        i0 = ((byte[]) o0)[i3];
        i0 = i0 & 255;
        i1 = i1 + 4;
        ((api.kotlinx.datetime.internal.BinaryDataReader) self).position = i1;
        o1 = api.m6.Unit.a;
        i0 = i0 | i2;
        return i0;
    }

    /** readLong()J */
    public static long readLong(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, i8 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        o0 = ((api.kotlinx.datetime.internal.BinaryDataReader) self).bytes;
        i1 = ((api.kotlinx.datetime.internal.BinaryDataReader) self).position;
        i2 = ((byte[]) o0)[i1];
        l2 = (long) i2;
        l4 = 255L;
        l2 = l2 & l4;
        i6 = 56;
        l2 = l2 << i6;
        i6 = i1 + 1;
        i6 = ((byte[]) o0)[i6];
        l6 = (long) i6;
        l6 = l6 & l4;
        i8 = 48;
        l6 = l6 << i8;
        l2 = l2 | l6;
        i6 = i1 + 2;
        i6 = ((byte[]) o0)[i6];
        l6 = (long) i6;
        l6 = l6 & l4;
        i8 = 40;
        l6 = l6 << i8;
        l2 = l2 | l6;
        i6 = i1 + 3;
        i6 = ((byte[]) o0)[i6];
        l6 = (long) i6;
        l6 = l6 & l4;
        i8 = 32;
        l6 = l6 << i8;
        l2 = l2 | l6;
        i6 = i1 + 4;
        i6 = ((byte[]) o0)[i6];
        l6 = (long) i6;
        l6 = l6 & l4;
        i8 = 24;
        l6 = l6 << i8;
        l2 = l2 | l6;
        i6 = i1 + 5;
        i6 = ((byte[]) o0)[i6];
        l6 = (long) i6;
        l6 = l6 & l4;
        i8 = 16;
        l6 = l6 << i8;
        l2 = l2 | l6;
        i6 = i1 + 6;
        i6 = ((byte[]) o0)[i6];
        l6 = (long) i6;
        l6 = l6 & l4;
        i8 = 8;
        l6 = l6 << i8;
        l2 = l2 | l6;
        i6 = i1 + 7;
        i0 = ((byte[]) o0)[i6];
        l6 = (long) i0;
        l4 = l4 & l6;
        i1 = i1 + i8;
        ((api.kotlinx.datetime.internal.BinaryDataReader) self).position = i1;
        o0 = api.m6.Unit.a;
        l0 = l2 | l4;
        return l0;
    }

    /** readNullTerminatedUtf8String(I)Ljava/lang/String; */
    public static Object readNullTerminatedUtf8String(Object self, int fieldSize) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i2 = ((api.kotlinx.datetime.internal.BinaryDataReader) self).position;
                    i1 = i2 + i0;
                    o3 = ((api.kotlinx.datetime.internal.BinaryDataReader) self).bytes;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    if (i1 >= i4) { block = 5; continue; }
                case 2:
                    i1 = i2 + i0;
                    i1 = ((byte[]) o3)[i1];
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    if (i0 >= fieldSize) { block = 5; continue; }
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    i0 = i0 + i2;
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = o3;
                    i3 = i0;
                    o0 = api.V7.o.t(o1, i2, i3, i4, i5, o6);
                    i1 = ((api.kotlinx.datetime.internal.BinaryDataReader) self).position;
                    i1 = i1 + fieldSize;
                    ((api.kotlinx.datetime.internal.BinaryDataReader) self).position = i1;
                    return o0;
            }
        }
    }

    /** readUnsignedByte-w2LRezQ()B */
    public static int readUnsignedByte(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.kotlinx.datetime.internal.BinaryDataReader) self).readByte();
        i0 = api.m6.UByte.e(i0);
        return i0;
    }

    /** readUtf8String(I)Ljava/lang/String; */
    public static Object readUtf8String(Object self, int exactLength) throws Throwable {
        Object o0 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = ((api.kotlinx.datetime.internal.BinaryDataReader) self).bytes;
        i1 = ((api.kotlinx.datetime.internal.BinaryDataReader) self).position;
        i2 = i1 + exactLength;
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o0 = api.V7.o.t(o0, i1, i2, i3, i4, o5);
        i1 = ((api.kotlinx.datetime.internal.BinaryDataReader) self).position;
        i1 = i1 + exactLength;
        ((api.kotlinx.datetime.internal.BinaryDataReader) self).position = i1;
        return o0;
    }

    /** skip(I)V */
    public static void skip(Object self, int length) throws Throwable {
        int i0 = 0;
        i0 = ((api.kotlinx.datetime.internal.BinaryDataReader) self).position;
        i0 = i0 + length;
        ((api.kotlinx.datetime.internal.BinaryDataReader) self).position = i0;
        return;
    }
}
