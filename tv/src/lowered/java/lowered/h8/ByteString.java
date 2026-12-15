package lowered.h8;

/** ByteString.kt (h8.e) */
public final class ByteString {
    /** Lh8/e$a; */
    public static Object k;
    /** Lh8/e; */
    public static Object l;
    /** [B */
    public byte[] data;
    public transient int i;
    public transient String j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.h8.ByteString$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.h8.ByteString$a) o0).$init(o1);
        api.h8.ByteString.k = o0;
        o0 = api.h8.ByteString.$allocate();
        i1 = 0;
        o1 = null;
        o1 = new byte[i1];
        ((api.h8.ByteString) o0).$init(o1);
        api.h8.ByteString.l = o0;
        return;
    }

    /** <init>([B)V */
    public static void initialize(Object self, Object data) throws Throwable {
        Object o0 = null;
        o0 = "data";
        api.kotlin.jvm.internal.Intrinsics.f(data, o0);
        ((api.java.lang.Object) self).$init();
        ((api.h8.ByteString) self).data = data;
        return;
    }

    /** f(Ljava/lang/String;)Lh8/e; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.h8.ByteString.k;
        arg1 = ((api.h8.ByteString$a) o0).a(arg1);
        return arg1;
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.h8.ByteString.class);
        iA1 = ((api.h8.ByteString) self).d(arg1);
        return iA1;
    }

    /** d(Lh8/e;)I */
    public static int d(Object self, Object other) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.f(other, o0);
                    i0 = ((api.h8.ByteString) self).getSize();
                    i1 = ((api.h8.ByteString) other).getSize();
                    i2 = api.java.lang.Math.min(i0, i1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = -1;
                    i6 = 1;
                    if (i4 >= i2) { block = 7; continue; }
                case 2:
                    i7 = ((api.h8.ByteString) self).g(i4);
                    i7 = i7 & 255;
                    i8 = ((api.h8.ByteString) other).g(i4);
                    i8 = i8 & 255;
                    if (i7 != i8) { block = 4; continue; }
                case 3:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 4:
                    if (i7 >= i8) { block = 6; continue; }
                case 5:
                    i3 = i5;
                    block = 11; continue;
                case 6:
                    i3 = i6;
                    block = 11; continue;
                case 7:
                    if (i0 != i1) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    if (i0 >= i1) { block = 6; continue; }
                case 10:
                    block = 5; continue;
                case 11:
                    return i3;
            }
        }
    }

    /** e(I[BII)V */
    public static void e(Object self, int offset, Object target, int targetOffset, int byteCount) throws Throwable {
        Object o0 = null;
        o0 = "target";
        api.kotlin.jvm.internal.Intrinsics.f(target, o0);
        o0 = ((api.h8.ByteString) self).getData();
        byteCount = byteCount + offset;
        api.n6.i.g(o0, target, targetOffset, offset, byteCount);
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (other != self) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    i1 = (other instanceof api.h8.ByteString ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    other = bridge.Runtime.cast(other, api.h8.ByteString.class);
                    i1 = ((api.h8.ByteString) other).getSize();
                    o3 = ((api.h8.ByteString) self).getData();
                    i3 = java.lang.reflect.Array.getLength(o3);
                    if (i1 != i3) { block = 6; continue; }
                case 4:
                    o1 = ((api.h8.ByteString) self).getData();
                    o3 = ((api.h8.ByteString) self).getData();
                    i3 = java.lang.reflect.Array.getLength(o3);
                    iA1 = ((api.h8.ByteString) other).r(i2, o1, i2, i3);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = i2;
                case 7:
                    return i0;
            }
        }
    }

    /** g(I)B */
    public static int g(Object self, int index) throws Throwable {
        index = ((api.h8.ByteString) self).p(index);
        return index;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.h8.ByteString) self).getHashCode();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = ((api.h8.ByteString) self).getData();
                    i0 = api.java.util.Arrays.$hashCode$4(o0);
                    ((api.h8.ByteString) self).setHashCode(i0);
                case 3:
                    return i0;
            }
        }
    }

    /** i()[B */
    public static Object getData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h8.ByteString) self).data;
        return o0;
    }

    /** j()I */
    public static int getHashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.h8.ByteString) self).i;
        return i0;
    }

    /** k()I */
    public static int k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.h8.ByteString) self).getData();
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }

    /** l()Ljava/lang/String; */
    public static Object getUtf8(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h8.ByteString) self).utf8;
        return o0;
    }

    /** m()Ljava/lang/String; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h8.ByteString) self).getData();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i0 = i0 * 2;
                    o0 = new char[i0];
                    o1 = ((api.h8.ByteString) self).getData();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    i5 = ((byte[]) o1)[i3];
                    i6 = i4 + 1;
                    o7 = api.i8.ByteString.getHEX_DIGIT_CHARS();
                    i8 = i5 >> 4;
                    i8 = i8 & 15;
                    i7 = ((char[]) o7)[i8];
                    ((char[]) o0)[i4] = (char) i7;
                    i4 = i4 + 2;
                    o7 = api.i8.ByteString.getHEX_DIGIT_CHARS();
                    i5 = i5 & 15;
                    i5 = ((char[]) o7)[i5];
                    ((char[]) o0)[i6] = (char) i5;
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    o0 = api.V7.o.q(o0);
                    return o0;
            }
        }
    }

    /** o()[B */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h8.ByteString) self).getData();
        return o0;
    }

    /** p(I)B */
    public static int p(Object self, int pos) throws Throwable {
        Object o0 = null;
        o0 = ((api.h8.ByteString) self).getData();
        pos = ((byte[]) o0)[pos];
        return pos;
    }

    /** q(ILh8/e;II)Z */
    public static int q(Object self, int offset, Object other, int otherOffset, int byteCount) throws Throwable {
        Object o0 = null;
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.f(other, o0);
        o0 = ((api.h8.ByteString) self).getData();
        offset = ((api.h8.ByteString) other).r(otherOffset, o0, offset, byteCount);
        return offset;
    }

    /** r(I[BII)Z */
    public static int r(Object self, int offset, Object other, int otherOffset, int byteCount) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.f(other, o0);
                    if (offset < 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.h8.ByteString) self).getData();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i0 = i0 - byteCount;
                    if (offset > i0) { block = 6; continue; }
                case 2:
                    if (otherOffset < 0) { block = 6; continue; }
                case 3:
                    i0 = java.lang.reflect.Array.getLength(other);
                    i0 = i0 - byteCount;
                    if (otherOffset > i0) { block = 6; continue; }
                case 4:
                    o0 = ((api.h8.ByteString) self).getData();
                    offset = api.h8.Util.a(o0, offset, other, otherOffset, byteCount);
                    if (offset == 0) { block = 6; continue; }
                case 5:
                    offset = 1;
                    block = 7; continue;
                case 6:
                    offset = 0;
                    oA1 = null;
                case 7:
                    return offset;
            }
        }
    }

    /** s(I)V */
    public static void setHashCode(Object self, int arg1) throws Throwable {
        ((api.h8.ByteString) self).i = arg1;
        return;
    }

    /** t(Ljava/lang/String;)V */
    public static void setUtf8(Object self, Object arg1) throws Throwable {
        ((api.h8.ByteString) self).utf8 = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i10 = 0, i11 = 0, i12 = 0, i16 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h8.ByteString) self).getData();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = "[size=0]";
                case 2:
                    o2 = self;
                    block = 17; continue;
                case 3:
                    o0 = ((api.h8.ByteString) self).getData();
                    i1 = 64;
                    i0 = api.i8.ByteString.a(o0, i1);
                    i2 = -1;
                    o3 = "\u2026]";
                    i4 = 0;
                    o4 = null;
                    o5 = "[size=";
                    i6 = 93;
                    if (i0 != i2) { block = 14; continue; }
                case 4:
                    o0 = ((api.h8.ByteString) self).getData();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 > i1) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "[hex=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.h8.ByteString) self).m();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(i6);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 2; continue;
                case 6:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    o2 = ((api.h8.ByteString) self).getData();
                    i2 = java.lang.reflect.Array.getLength(o2);
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    o2 = " hex=";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = self;
                    i1 = api.h8.Util.c(o2, i1);
                    o5 = ((api.h8.ByteString) self).getData();
                    i5 = java.lang.reflect.Array.getLength(o5);
                    if (i1 > i5) { block = 13; continue; }
                case 7:
                    if (i1 < 0) { block = 12; continue; }
                case 8:
                    o5 = ((api.h8.ByteString) self).getData();
                    i5 = java.lang.reflect.Array.getLength(o5);
                    if (i1 != i5) { block = 10; continue; }
                case 9:
                    o5 = o2;
                    block = 11; continue;
                case 10:
                    o5 = api.h8.ByteString.$allocate();
                    o6 = ((api.h8.ByteString) self).getData();
                    o1 = api.n6.i.k(o6, i4, i1);
                    ((api.h8.ByteString) o5).$init(o1);
                case 11:
                    o1 = ((api.h8.ByteString) o5).m();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 17; continue;
                case 12:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "endIndex < beginIndex";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 13:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "endIndex > length(";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.h8.ByteString) self).getData();
                    i1 = java.lang.reflect.Array.getLength(o1);
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    i1 = 41;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                    throw (Throwable) o1;
                case 14:
                    o2 = self;
                    o1 = ((api.h8.ByteString) self).w();
                    o7 = ((api.java.lang.String) o1).substring(i4, i0);
                    o4 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o4);
                    i11 = 4;
                    i12 = 0;
                    o12 = null;
                    o8 = "\\";
                    o9 = "\\\\";
                    i10 = 0;
                    o10 = null;
                    o13 = api.V7.o.E(o7, o8, o9, i10, i11, o12);
                    i17 = 4;
                    i18 = 0;
                    o18 = null;
                    o14 = "\n";
                    o15 = "\\n";
                    i16 = 0;
                    o16 = null;
                    o7 = api.V7.o.E(o13, o14, o15, i16, i17, o18);
                    o8 = "\r";
                    o9 = "\\r";
                    o4 = api.V7.o.E(o7, o8, o9, i10, i11, o12);
                    i1 = ((api.java.lang.String) o1).length();
                    if (i0 >= i1) { block = 16; continue; }
                case 15:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    o1 = ((api.h8.ByteString) self).getData();
                    i1 = java.lang.reflect.Array.getLength(o1);
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = " text=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 17; continue;
                case 16:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "[text=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    ((api.java.lang.StringBuilder) o0).append$2(i6);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 17:
                    return o0;
            }
        }
    }

    /** u()I */
    public static int getSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.h8.ByteString) self).k();
        return i0;
    }

    /** v(Lh8/e;)Z */
    public static int v(Object self, Object prefix) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = "prefix";
        api.kotlin.jvm.internal.Intrinsics.f(prefix, o0);
        i0 = ((api.h8.ByteString) prefix).getSize();
        i1 = 0;
        o1 = null;
        iA1 = ((api.h8.ByteString) self).q(i1, prefix, i1, i0);
        return iA1;
    }

    /** w()Ljava/lang/String; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h8.ByteString) self).getUtf8();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.h8.ByteString) self).o();
                    o0 = api.h8.v.b(o0);
                    ((api.h8.ByteString) self).setUtf8(o0);
                case 2:
                    return o0;
            }
        }
    }

    /** x(Lh8/b;II)V */
    public static void x(Object self, Object buffer, int offset, int byteCount) throws Throwable {
        Object o0 = null;
        o0 = "buffer";
        api.kotlin.jvm.internal.Intrinsics.f(buffer, o0);
        api.i8.ByteString.c(self, buffer, offset, byteCount);
        return;
    }
}
