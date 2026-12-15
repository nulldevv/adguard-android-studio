package lowered.N3;

/** CidrRange.kt (N3.b$a) */
public final class CidrRange$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.N3.CidrRange$a) self).$init();
        return;
    }

    /** a(LN3/b$a;Ljava/lang/String;)[B */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.N3.CidrRange$a) arg1).h(arg2);
        return arg1;
    }

    /** b(LN3/b$a;Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.N3.CidrRange$a) arg1).k(arg2);
        return arg1;
    }

    /** c(Ljava/lang/String;)LN3/b; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "cidr";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.N3.CidrRange.$allocate();
                        ((api.N3.CidrRange) o1).$init(arg1, o0);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = o1;
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = api.N3.CidrRange.c();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Error occurred on creating CidrRange with cidr=";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o2).error(arg1, o1);
                case 4:
                    return o0;
            }
        }
    }

    /** d(Ljava/lang/String;I)LN3/b; */
    public static Object d(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "address";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.N3.CidrRange.$allocate();
                        ((api.N3.CidrRange) o1).$init(arg1, arg2, o0);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = o1;
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = api.N3.CidrRange.c();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Error occurred on creating CidrRange with address=";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = " and prefixLen=";
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o2).error(arg1, o1);
                case 4:
                    return o0;
            }
        }
    }

    /** e(LN3/b;Ljava/util/List;)Ljava/util/List; */
    public static Object e(Object self, Object originalRange, Object excludedRanges) throws Throwable {
        Object o0 = null;
        o0 = "originalRange";
        api.kotlin.jvm.internal.Intrinsics.g(originalRange, o0);
        o0 = "excludedRanges";
        api.kotlin.jvm.internal.Intrinsics.g(excludedRanges, o0);
        originalRange = api.f7.q.e(originalRange);
        originalRange = ((api.N3.CidrRange$a) self).f(originalRange, excludedRanges);
        return originalRange;
    }

    /** f(Ljava/util/List;Ljava/util/List;)Ljava/util/List; */
    public static Object f(Object self, Object originalRanges, Object excludedRanges) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "originalRanges";
                    api.kotlin.jvm.internal.Intrinsics.g(originalRanges, o0);
                    o0 = "excludedRanges";
                    api.kotlin.jvm.internal.Intrinsics.g(excludedRanges, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init(originalRanges);
                    api.f7.q.A(o1);
                case 1:
                    iA1 = ((api.java.util.Collection) o1).isEmpty();
                    i2 = 1;
                    iA1 = iA1 ^ i2;
                    if (iA1 == 0) { block = 14; continue; }
                case 2:
                    iA1 = api.f7.q.o(o1);
                    originalRanges = ((api.java.util.ArrayList) o1).remove(iA1);
                    originalRanges = bridge.Runtime.cast(originalRanges, api.N3.CidrRange.class);
                    o3 = ((api.java.util.List) excludedRanges).iterator();
                case 3:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 8; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.N3.CidrRange.class);
                    api.kotlin.jvm.internal.Intrinsics.d(originalRanges);
                    i6 = ((api.N3.CidrRange) o4).e(originalRanges);
                    if (i6 == 0) { block = 6; continue; }
                case 5:
                    i3 = i2;
                    i4 = i5;
                    block = 9; continue;
                case 6:
                    i4 = ((api.N3.CidrRange) originalRanges).e(o4);
                    if (i4 == 0) { block = 3; continue; }
                case 7:
                    i4 = i2;
                    i3 = i5;
                    block = 9; continue;
                case 8:
                    i3 = i5;
                    i4 = i3;
                case 9:
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    block = 1; continue;
                case 11:
                    if (i4 == 0) { block = 13; continue; }
                case 12:
                    originalRanges = ((api.N3.CidrRange) originalRanges).k();
                    o2 = ((api.java.util.List) originalRanges).get(i2);
                    ((api.java.util.ArrayList) o1).add(o2);
                    originalRanges = ((api.java.util.List) originalRanges).get(i5);
                    ((api.java.util.ArrayList) o1).add(originalRanges);
                    block = 1; continue;
                case 13:
                    api.kotlin.jvm.internal.Intrinsics.d(originalRanges);
                    ((api.java.util.List) o0).add(originalRanges);
                    block = 1; continue;
                case 14:
                    return o0;
            }
        }
    }

    /** g(Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object self, Object addressString) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = addressString;
                    i4 = 6;
                    i5 = 0;
                    o5 = null;
                    o1 = "::";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = addressString;
                    i0 = api.N8.o.c0(o0, o1, i2, i3, i4, o5);
                    i1 = -1;
                    i2 = 2;
                    i4 = 1;
                    if (i0 == i1) { block = 11; continue; }
                case 1:
                    i1 = ((api.java.lang.String) addressString).length();
                    i5 = 8;
                    if (i1 != i2) { block = 6; continue; }
                case 2:
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init(i5);
                    i0 = i3;
                case 3:
                    if (i0 >= i5) { block = 5; continue; }
                case 4:
                    o1 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.ArrayList) o6).add(o1);
                    i0 = i0 + 1;
                    block = 3; continue;
                case 5:
                    i13 = 62;
                    i14 = 0;
                    o14 = null;
                    o7 = ":";
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    o0 = api.f7.q.u0(o6, o7, o8, o9, i10, o11, o12, i13, o14);
                    return o0;
                case 6:
                    o1 = ":";
                    i1 = api.x3.StringExtensions.a(o6, o1);
                    o7 = "0:";
                    o8 = "substring(...)";
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    i0 = 9 - i1;
                    o0 = api.N8.o.A(o7, i0);
                    o0 = api.N8.o.i1(o0, i4);
                    o1 = ((api.java.lang.String) o6).substring(i4);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o8);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o5).$toString();
                    block = 12; continue;
                case 8:
                    i9 = ((api.java.lang.String) addressString).length();
                    i9 = i9 - i2;
                    if (i0 != i9) { block = 10; continue; }
                case 9:
                    i1 = 9 - i1;
                    o1 = api.N8.o.A(o7, i1);
                    o1 = api.N8.o.i1(o1, i4);
                    i0 = i0 + i4;
                    o0 = ((api.java.lang.String) o6).substring(i3, i0);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o8);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o5).$toString();
                    block = 12; continue;
                case 10:
                    i5 = i5 - i1;
                    o1 = api.N8.o.A(o7, i5);
                    o1 = api.N8.o.i1(o1, i4);
                    i0 = i0 + i4;
                    o5 = ((api.java.lang.String) o6).substring(i3, i0);
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o8);
                    o0 = ((api.java.lang.String) o6).substring(i0);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o8);
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    ((api.java.lang.StringBuilder) o6).append(o1);
                    ((api.java.lang.StringBuilder) o6).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o6).$toString();
                    block = 12; continue;
                case 11:
                    o0 = o6;
                case 12:
                    o1 = "::";
                    i5 = 0;
                    o5 = null;
                    i1 = api.N8.o.P(o0, o1, i3, i2, o5);
                    i1 = i1 ^ i4;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    return o0;
                case 14:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Can\'t parse IPv6 address: ambiguous short address";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** h(Ljava/lang/String;)[B */
    public static Object h(Object self, Object addressString) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ".";
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i0 = api.N8.o.P(addressString, o0, i1, i2, o3);
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    o0 = ":";
                    i0 = api.N8.o.P(addressString, o0, i1, i2, o3);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    addressString = ((api.N3.CidrRange$a) self).i(addressString);
                    block = 11; continue;
                case 3:
                    i7 = 6;
                    i8 = 0;
                    o8 = null;
                    o4 = ":";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = addressString;
                    i0 = api.N8.o.h0(o3, o4, i5, i6, i7, o8);
                    i0 = i0 + 1;
                    o3 = ((api.java.lang.String) addressString).substring(i0);
                    o4 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o3 = ((api.N3.CidrRange$a) self).i(o3);
                    addressString = ((api.java.lang.String) addressString).substring(i1, i0);
                    api.kotlin.jvm.internal.Intrinsics.f(addressString, o4);
                    o0 = api.java.util.ArrayList.$allocate();
                    i4 = java.lang.reflect.Array.getLength(o3);
                    ((api.java.util.ArrayList) o0).$init(i4);
                    i4 = java.lang.reflect.Array.getLength(o3);
                case 4:
                    if (i1 >= i4) { block = 6; continue; }
                case 5:
                    i5 = ((byte[]) o3)[i1];
                    o5 = api.java.lang.Integer.valueOf(i5);
                    ((api.java.util.Collection) o0).add(o5);
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    o0 = api.f7.q.a0(o0, i2);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o3 = api.f7.q.l0(o2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    i3 = i3 & 255;
                    i3 = i3 << 8;
                    o2 = api.f7.q.w0(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    i2 = i2 & 255;
                    i3 = i3 + i2;
                    o2 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 7; continue;
                case 9:
                    o7 = api.N3.CidrRange$a$a.e;
                    i8 = 30;
                    i9 = 0;
                    o9 = null;
                    o2 = ":";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(addressString);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    addressString = ((api.java.lang.StringBuilder) o1).$toString();
                    addressString = ((api.N3.CidrRange$a) self).j(addressString);
                    block = 11; continue;
                case 10:
                    addressString = ((api.N3.CidrRange$a) self).j(addressString);
                case 11:
                    return addressString;
            }
        }
    }

    /** i(Ljava/lang/String;)[B */
    public static Object i(Object self, Object addressString) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    o1 = new byte[i0];
                    o2 = ".";
                    o4 = new api.java.lang.String[] {(api.java.lang.String) o2};
                    i7 = 6;
                    i8 = 0;
                    o8 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = addressString;
                    o2 = api.N8.o.D0(o3, o4, i5, i6, i7, o8);
                case 1:
                    try {
                        i3 = ((api.java.util.List) o2).size();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    o4 = "Can\'t parse IPv4 address ";
                    if (i3 != i0) { block = 11; continue; }
                case 3:
                    i3 = 0;
                    o3 = null;
                case 4:
                    if (i3 >= i0) { block = 10; continue; }
                case 5:
                    try {
                        o5 = ((api.java.util.List) o2).get(i3);
                        o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                        i5 = api.java.lang.Integer.parseInt(o5);
                        if (i5 < 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        i6 = 255;
                        if (i5 > i6) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        i5 = (byte) i5;
                        ((byte[]) o1)[i3] = (byte) i5;
                        i3 = i3 + 1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        ((api.java.lang.StringBuilder) o0).append(o4);
                        ((api.java.lang.StringBuilder) o0).append(addressString);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        o1 = api.java.lang.IllegalArgumentException.$allocate();
                        o0 = ((api.java.lang.Object) o0).$toString();
                        ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        ((api.java.lang.StringBuilder) o0).append(o4);
                        ((api.java.lang.StringBuilder) o0).append(addressString);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        o1 = api.java.lang.IllegalArgumentException.$allocate();
                        o0 = ((api.java.lang.Object) o0).$toString();
                        ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    o1 = api.N3.CidrRange.c();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Can\'t parse IPv4 address=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(addressString);
                    addressString = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o1).error(addressString, o0);
                    addressString = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Can\'t parse IPv4 address";
                    ((api.java.lang.IllegalArgumentException) addressString).$init(o1, o0);
                    throw (Throwable) addressString;
            }
        }
    }

    /** j(Ljava/lang/String;)[B */
    public static Object j(Object self, Object addressString) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ":";
                    addressString = ((api.N3.CidrRange$a) self).g(addressString);
                    i7 = 16;
                    o8 = new byte[i7];
                case 1:
                    try {
                        i1 = api.x3.StringExtensions.a(addressString, o0);
                        i2 = 7;
                        if (i1 != i2) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o2 = new api.java.lang.String[] {(api.java.lang.String) o0};
                        i5 = 6;
                        i6 = 0;
                        o6 = null;
                        i3 = 0;
                        o3 = null;
                        i4 = 0;
                        o4 = null;
                        o1 = addressString;
                        o0 = api.N8.o.D0(o1, o2, i3, i4, i5, o6);
                        i1 = 0;
                        o1 = null;
                        o2 = new api.java.lang.String[i1];
                        o0 = ((api.java.util.Collection) o0).toArray(o2);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.String[].class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i2 = 8;
                        if (i1 >= i2) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o2 = ((Object[]) o0)[i1];
                        i2 = ((api.java.lang.String) o2).length();
                        i3 = 4;
                        if (i2 > i3) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o2 = ((Object[]) o0)[i1];
                        i3 = api.N8.a.a(i7);
                        i2 = api.java.lang.Integer.parseInt(o2, i3);
                        i3 = i1 * 2;
                        i4 = i2 >> 8;
                        i4 = i4 & 255;
                        i4 = (byte) i4;
                        ((byte[]) o8)[i3] = (byte) i4;
                        i3 = i3 + 1;
                        i2 = i2 & 255;
                        i2 = (byte) i2;
                        ((byte[]) o8)[i3] = (byte) i2;
                        i1 = i1 + 1;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "Can\'t parse IPv6 address ";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append$2(addressString);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        o1 = api.java.lang.IllegalArgumentException.$allocate();
                        o0 = ((api.java.lang.Object) o0).$toString();
                        ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        return o8;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o0 = "Can\'t parse IPv6 address: bad colon count";
                        o1 = api.java.lang.IllegalArgumentException.$allocate();
                        o0 = ((api.java.lang.Object) o0).$toString();
                        ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    o1 = api.N3.CidrRange.c();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Can\'t parse IPv6 address=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(addressString);
                    addressString = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o1).error(addressString, o0);
                    addressString = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Can\'t parse IPv6 address";
                    ((api.java.lang.IllegalArgumentException) addressString).$init(o1, o0);
                    throw (Throwable) addressString;
            }
        }
    }

    /** k(Ljava/lang/String;)Ljava/lang/String; */
    public static Object k(Object self, Object addressString) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N3.CidrRange$a) self).g(addressString);
                    o1 = ":";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    i4 = 6;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = api.N8.o.D0(o0, o1, i2, i3, i4, o5);
                    o0 = api.f7.q.b1(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    o3 = "";
                    i4 = 8;
                    if (i2 >= i4) { block = 3; continue; }
                case 2:
                    o4 = ((api.java.util.List) o0).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.CharSequence.class);
                    o5 = api.N8.Regex$k.$allocate();
                    o6 = "^0+(?!$)";
                    ((api.N8.Regex$k) o5).$init(o6);
                    o3 = ((api.N8.Regex$k) o5).h(o4, o3);
                    ((api.java.util.List) o0).set(i2, o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    i2 = i1;
                case 4:
                    o5 = "0";
                    if (i2 >= i4) { block = 8; continue; }
                case 5:
                    o6 = ((api.java.util.List) o0).get(i2);
                    i6 = api.kotlin.jvm.internal.Intrinsics.b(o6, o5);
                    if (i6 == 0) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    i2 = i2 + 1;
                    block = 4; continue;
                case 8:
                    i2 = i4;
                case 9:
                    i6 = i2 + 1;
                case 10:
                    i7 = 7;
                    if (i6 >= i4) { block = 14; continue; }
                case 11:
                    o8 = ((api.java.util.List) o0).get(i6);
                    i8 = api.kotlin.jvm.internal.Intrinsics.b(o8, o5);
                    if (i8 != 0) { block = 13; continue; }
                case 12:
                    i6 = i6 + -1;
                    block = 15; continue;
                case 13:
                    i6 = i6 + 1;
                    block = 10; continue;
                case 14:
                    i6 = i7;
                case 15:
                    o8 = api.java.util.ArrayList.$allocate();
                    o5 = ((api.java.util.List) o0).subList(i1, i2);
                    ((api.java.util.ArrayList) o8).$init(o5);
                    if (i2 >= i4) { block = 17; continue; }
                case 16:
                    ((api.java.util.ArrayList) o8).add(o3);
                case 17:
                    if (i6 >= i4) { block = 19; continue; }
                case 18:
                    i3 = i6 + 1;
                    o0 = ((api.java.util.List) o0).subList(i3, i4);
                    ((api.java.util.ArrayList) o8).addAll(o0);
                case 19:
                    o0 = api.N3.CidrRange$a$b.e;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = ((api.kotlin.jvm.functions.Function2) o0).invoke(o2, o1);
                    i15 = 62;
                    i16 = 0;
                    o16 = null;
                    o9 = ":";
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    o2 = api.f7.q.u0(o8, o9, o10, o11, i12, o13, o14, i15, o16);
                    o3 = api.java.lang.Integer.valueOf(i6);
                    o4 = api.java.lang.Integer.valueOf(i7);
                    o0 = ((api.kotlin.jvm.functions.Function2) o0).invoke(o3, o4);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    return o0;
            }
        }
    }
}
