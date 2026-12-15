package lowered.N3;

/** CidrRange.kt (N3.b) */
public final class CidrRange {
    /** LN3/b$a; */
    public static Object k;
    /** LC3/n; */
    public static Object l;
    /** [B */
    public byte[] address;
    public int prefixLen;
    /** [B */
    public byte[] mask;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.N3.CidrRange$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.N3.CidrRange$a) o0).$init(o1);
        api.N3.CidrRange.k = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.N3.CidrRange.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.N3.CidrRange.l = o0;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object cidrRange) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    o1 = new byte[i0];
                    ((api.N3.CidrRange) self).address = o1;
                    o1 = new byte[i0];
                    ((api.N3.CidrRange) self).mask = o1;
                    cidrRange = api.N8.o.c1(cidrRange);
                    o1 = ((api.java.lang.Object) cidrRange).$toString();
                    cidrRange = "/";
                    o2 = new api.java.lang.String[] {(api.java.lang.String) cidrRange};
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    cidrRange = api.N8.o.D0(o1, o2, i3, i4, i5, o6);
                    o1 = new api.java.lang.String[i0];
                    cidrRange = ((api.java.util.Collection) cidrRange).toArray(o1);
                    cidrRange = bridge.Runtime.cast(cidrRange, api.java.lang.String[].class);
                    i1 = java.lang.reflect.Array.getLength(cidrRange);
                    i2 = 1;
                    if (i1 <= i2) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = i0;
                case 3:
                    o0 = ((Object[]) cidrRange)[i0];
                    o3 = api.N3.CidrRange.k;
                    o0 = api.N3.CidrRange$a.a(o3, o0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    cidrRange = ((Object[]) cidrRange)[i2];
                    iA1 = api.java.lang.Integer.parseInt(cidrRange);
                    block = 6; continue;
                case 5:
                    iA1 = java.lang.reflect.Array.getLength(o0);
                    iA1 = iA1 * 8;
                case 6:
                    ((api.N3.CidrRange) self).j(o0, iA1);
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize$2(Object self, Object address, int prefixLen) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        o1 = new byte[i0];
        ((api.N3.CidrRange) self).address = o1;
        o0 = new byte[i0];
        ((api.N3.CidrRange) self).mask = o0;
        o0 = api.N3.CidrRange.k;
        address = api.N3.CidrRange$a.a(o0, address);
        ((api.N3.CidrRange) self).j(address, prefixLen);
        return;
    }

    /** <init>(Ljava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.N3.CidrRange) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ljava/lang/String;Lkotlin/jvm/internal/h;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.N3.CidrRange) self).$init(arg1);
        return;
    }

    /** <init>([BI)V */
    public static void initialize$5(Object self, Object address, int prefixLen) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        o1 = new byte[i0];
        ((api.N3.CidrRange) self).address = o1;
        o0 = new byte[i0];
        ((api.N3.CidrRange) self).mask = o0;
        ((api.N3.CidrRange) self).j(address, prefixLen);
        return;
    }

    /** c()LC3/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.N3.CidrRange.l;
        return o0;
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.N3.CidrRange.class);
        iA1 = ((api.N3.CidrRange) self).d(arg1);
        return iA1;
    }

    /** d(LN3/b;)I */
    public static int d(Object self, Object range) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "range";
                    api.kotlin.jvm.internal.Intrinsics.g(range, o0);
                    o0 = ((api.N3.CidrRange) self).address;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o2 = ((api.N3.CidrRange) range).address;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i1 == i3) { block = 3; continue; }
                case 1:
                    iA1 = java.lang.reflect.Array.getLength(o0);
                    i0 = java.lang.reflect.Array.getLength(o2);
                case 2:
                    iA1 = iA1 - i0;
                    return iA1;
                case 3:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (i1 >= i0) { block = 8; continue; }
                case 5:
                    o2 = ((api.N3.CidrRange) self).address;
                    i2 = ((byte[]) o2)[i1];
                    o3 = ((api.N3.CidrRange) range).address;
                    i3 = ((byte[]) o3)[i1];
                    if (i2 == i3) { block = 7; continue; }
                case 6:
                    iA1 = i2 & 255;
                    i0 = i3 & 255;
                    block = 2; continue;
                case 7:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 8:
                    i0 = ((api.N3.CidrRange) self).prefixLen;
                    iA1 = ((api.N3.CidrRange) range).prefixLen;
                    i0 = i0 - iA1;
                    return i0;
            }
        }
    }

    /** e(LN3/b;)Z */
    public static int e(Object self, Object range) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "range";
                    api.kotlin.jvm.internal.Intrinsics.g(range, o0);
                    o0 = ((api.N3.CidrRange) range).address;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o1 = ((api.N3.CidrRange) self).address;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                    if (i0 == i2) { block = 2; continue; }
                case 1:
                    return i3;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(o1);
                    i1 = i3;
                case 3:
                    if (i1 >= i0) { block = 9; continue; }
                case 4:
                    o2 = ((api.N3.CidrRange) self).mask;
                    i2 = ((byte[]) o2)[i1];
                    o4 = ((api.N3.CidrRange) range).mask;
                    i4 = ((byte[]) o4)[i1];
                    i4 = i4 & i2;
                    i4 = (byte) i4;
                    if (i2 == i4) { block = 6; continue; }
                case 5:
                    return i3;
                case 6:
                    o4 = ((api.N3.CidrRange) self).address;
                    i4 = ((byte[]) o4)[i1];
                    i4 = i4 & i2;
                    i4 = (byte) i4;
                    o5 = ((api.N3.CidrRange) range).address;
                    i5 = ((byte[]) o5)[i1];
                    i2 = i2 & i5;
                    i2 = (byte) i2;
                    if (i4 == i2) { block = 8; continue; }
                case 7:
                    return i3;
                case 8:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 9:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object range) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (range instanceof api.N3.CidrRange ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    range = bridge.Runtime.cast(range, api.N3.CidrRange.class);
                    o0 = ((api.N3.CidrRange) range).address;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o2 = ((api.N3.CidrRange) self).address;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i0 != i3) { block = 10; continue; }
                case 2:
                    i0 = ((api.N3.CidrRange) range).prefixLen;
                    i3 = ((api.N3.CidrRange) self).prefixLen;
                    if (i0 == i3) { block = 4; continue; }
                case 3:
                    block = 10; continue;
                case 4:
                    i0 = java.lang.reflect.Array.getLength(o2);
                    i2 = i1;
                case 5:
                    if (i2 >= i0) { block = 9; continue; }
                case 6:
                    o3 = ((api.N3.CidrRange) self).address;
                    i3 = ((byte[]) o3)[i2];
                    o4 = ((api.N3.CidrRange) range).address;
                    i4 = ((byte[]) o4)[i2];
                    if (i3 == i4) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    i2 = i2 + 1;
                    block = 5; continue;
                case 9:
                    iA1 = 1;
                    return iA1;
                case 10:
                    return i1;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object getAddressAsString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N3.CidrRange) self).address;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 4;
                    i3 = 0;
                    o3 = null;
                    if (i1 != i2) { block = 5; continue; }
                case 1:
                    o4 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    ((api.java.util.ArrayList) o4).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                case 2:
                    if (i3 >= i1) { block = 4; continue; }
                case 3:
                    i2 = ((byte[]) o0)[i3];
                    i2 = i2 & 255;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o4).add(o2);
                    i3 = i3 + 1;
                    block = 2; continue;
                case 4:
                    i11 = 62;
                    i12 = 0;
                    o12 = null;
                    o5 = ".";
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o0 = api.f7.q.u0(o4, o5, o6, o7, i8, o9, o10, i11, o12);
                    block = 15; continue;
                case 5:
                    try {
                        o1 = api.N3.CidrRange.k;
                        o2 = api.java.util.ArrayList.$allocate();
                        i4 = java.lang.reflect.Array.getLength(o0);
                        ((api.java.util.ArrayList) o2).$init(i4);
                        i4 = java.lang.reflect.Array.getLength(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        if (i3 >= i4) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        i5 = ((byte[]) o0)[i3];
                        o5 = api.java.lang.Integer.valueOf(i5);
                        ((api.java.util.Collection) o2).add(o5);
                        i3 = i3 + 1;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        i0 = 2;
                        o0 = api.f7.q.a0(o2, i0);
                        o2 = api.java.util.ArrayList.$allocate();
                        i3 = 10;
                        i3 = api.f7.q.x(o0, i3);
                        ((api.java.util.ArrayList) o2).$init(i3);
                        o0 = ((api.java.lang.Iterable) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        i3 = ((api.java.util.Iterator) o0).hasNext();
                        if (i3 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o3 = ((api.java.util.Iterator) o0).next();
                        o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                        o4 = api.f7.q.l0(o3);
                        o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                        i4 = ((api.java.lang.Number) o4).intValue();
                        i4 = i4 & 255;
                        i4 = i4 << 8;
                        o3 = api.f7.q.w0(o3);
                        o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                        i3 = ((api.java.lang.Number) o3).intValue();
                        i3 = i3 & 255;
                        i4 = i4 + i3;
                        o3 = api.java.lang.Integer.valueOf(i4);
                        ((api.java.util.Collection) o2).add(o3);
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        o3 = ":";
                        o8 = api.N3.CidrRange$b.e;
                        i9 = 30;
                        i10 = 0;
                        o10 = null;
                        i4 = 0;
                        o4 = null;
                        i5 = 0;
                        o5 = null;
                        i6 = 0;
                        o6 = null;
                        i7 = 0;
                        o7 = null;
                        o0 = api.f7.q.u0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
                        o0 = api.N3.CidrRange$a.b(o1, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    block = 15; continue;
                case 14:
                    o1 = api.N3.CidrRange.l;
                    o2 = "Error occurred while getting address as string";
                    ((api.C3.Logger) o1).error(o2, o0);
                    i0 = 0;
                    o0 = null;
                case 15:
                    return o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.N3.CidrRange) self).address;
        i0 = api.java.util.Arrays.$hashCode$4(o0);
        i0 = i0 * 31;
        o1 = ((api.N3.CidrRange) self).mask;
        i1 = api.java.util.Arrays.$hashCode$4(o1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.N3.CidrRange) self).prefixLen;
        i0 = i0 + i1;
        return i0;
    }

    /** i()I */
    public static int getPrefixLen(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.N3.CidrRange) self).prefixLen;
        return i0;
    }

    /** j([BI)V */
    public static void j(Object self, Object address, int prefixLen) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (prefixLen < 0) { block = 11; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(address);
                    i0 = i0 * 8;
                    if (prefixLen > i0) { block = 11; continue; }
                case 2:
                    i0 = java.lang.reflect.Array.getLength(address);
                    o0 = new byte[i0];
                    ((api.N3.CidrRange) self).address = o0;
                    ((api.N3.CidrRange) self).prefixLen = prefixLen;
                    i0 = java.lang.reflect.Array.getLength(address);
                    o0 = new byte[i0];
                    ((api.N3.CidrRange) self).mask = o0;
                    i0 = prefixLen + -1;
                    i0 = i0 / 8;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 3:
                    if (i2 >= i0) { block = 5; continue; }
                case 4:
                    o3 = ((api.N3.CidrRange) self).mask;
                    i4 = -1;
                    ((byte[]) o3)[i2] = (byte) i4;
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    i2 = 16;
                    if (i0 >= i2) { block = 7; continue; }
                case 6:
                    i2 = i0 * 8;
                    prefixLen = prefixLen - i2;
                    prefixLen = 8 - prefixLen;
                    o2 = ((api.N3.CidrRange) self).mask;
                    i3 = 255;
                    prefixLen = i3 << prefixLen;
                    prefixLen = (byte) prefixLen;
                    ((byte[]) o2)[i0] = (byte) prefixLen;
                case 7:
                    prefixLen = java.lang.reflect.Array.getLength(address);
                case 8:
                    if (i1 >= prefixLen) { block = 10; continue; }
                case 9:
                    o0 = ((api.N3.CidrRange) self).address;
                    i2 = ((byte[]) address)[i1];
                    o3 = ((api.N3.CidrRange) self).mask;
                    i3 = ((byte[]) o3)[i1];
                    i2 = i2 & i3;
                    i2 = (byte) i2;
                    ((byte[]) o0)[i1] = (byte) i2;
                    i1 = i1 + 1;
                    block = 8; continue;
                case 10:
                    return;
                case 11:
                    address = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Invalid prefix length";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) address).$init(oA2);
                    throw (Throwable) address;
            }
        }
    }

    /** k()Ljava/util/List; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N3.CidrRange) self).address;
                    i1 = ((api.N3.CidrRange) self).prefixLen;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i2 = i2 * 8;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                    return o0;
                case 2:
                    i2 = i1 + 1;
                    i3 = java.lang.reflect.Array.getLength(o0);
                    o3 = new byte[i3];
                    i4 = java.lang.reflect.Array.getLength(o0);
                    o4 = new byte[i4];
                    i1 = i1 / 8;
                    i5 = java.lang.reflect.Array.getLength(o0);
                    i6 = 0;
                    o6 = null;
                case 3:
                    if (i6 >= i5) { block = 7; continue; }
                case 4:
                    i7 = ((byte[]) o0)[i6];
                    ((byte[]) o3)[i6] = (byte) i7;
                    i7 = ((byte[]) o0)[i6];
                    ((byte[]) o4)[i6] = (byte) i7;
                    if (i6 != i1) { block = 6; continue; }
                case 5:
                    i8 = i1 * 8;
                    i8 = i2 - i8;
                    i8 = 8 - i8;
                    i9 = 1;
                    i8 = i9 << i8;
                    i8 = (byte) i8;
                    i7 = i7 | i8;
                    i7 = (byte) i7;
                    ((byte[]) o4)[i6] = (byte) i7;
                case 6:
                    i6 = i6 + 1;
                    block = 3; continue;
                case 7:
                    o0 = api.N3.CidrRange.$allocate();
                    ((api.N3.CidrRange) o0).$init$2(o3, i2);
                    o1 = api.N3.CidrRange.$allocate();
                    ((api.N3.CidrRange) o1).$init$2(o4, i2);
                    o0 = new api.N3.CidrRange[] {(api.N3.CidrRange) o0, (api.N3.CidrRange) o1};
                    o0 = api.f7.q.p(o0);
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        o0 = ((api.N3.CidrRange) self).getAddressAsString();
        i1 = ((api.N3.CidrRange) self).prefixLen;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = "/";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append(i1);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
