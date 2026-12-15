package lowered.t4;

/** ResponseBodyMasker.kt (t4.s) */
public final class ResponseBodyMasker {
    /** Lt4/s; */
    public static Object a;
    /** Ljava/util/List; */
    public static Object SECRET_SUFFIXES;
    /** Ljava/util/Map; */
    public static Object JSON_ESCAPES;
    public static int calls;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = api.t4.ResponseBodyMasker.$allocate();
        ((api.t4.ResponseBodyMasker) o0).$init();
        api.t4.ResponseBodyMasker.a = o0;
        o5 = "password";
        o6 = "secret";
        o1 = "license_key_owner";
        o2 = "license_key";
        o3 = "token";
        o4 = "email";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6};
        o0 = api.n6.q.p(o0);
        api.t4.ResponseBodyMasker.SECRET_SUFFIXES = o0;
        i0 = 34;
        o0 = api.java.lang.Character.valueOf(i0);
        o1 = api.m6.Tuples$t.a(o0, o0);
        i0 = 92;
        o0 = api.java.lang.Character.valueOf(i0);
        o2 = api.m6.Tuples$t.a(o0, o0);
        i0 = 47;
        o0 = api.java.lang.Character.valueOf(i0);
        o3 = api.m6.Tuples$t.a(o0, o0);
        i0 = 98;
        o0 = api.java.lang.Character.valueOf(i0);
        i4 = 8;
        o4 = api.java.lang.Character.valueOf(i4);
        o4 = api.m6.Tuples$t.a(o0, o4);
        i0 = 102;
        o0 = api.java.lang.Character.valueOf(i0);
        i5 = 12;
        o5 = api.java.lang.Character.valueOf(i5);
        o5 = api.m6.Tuples$t.a(o0, o5);
        i0 = 110;
        o0 = api.java.lang.Character.valueOf(i0);
        i6 = 10;
        o6 = api.java.lang.Character.valueOf(i6);
        o6 = api.m6.Tuples$t.a(o0, o6);
        i0 = 114;
        o0 = api.java.lang.Character.valueOf(i0);
        i7 = 13;
        o7 = api.java.lang.Character.valueOf(i7);
        o7 = api.m6.Tuples$t.a(o0, o7);
        i0 = 116;
        o0 = api.java.lang.Character.valueOf(i0);
        i8 = 9;
        o8 = api.java.lang.Character.valueOf(i8);
        o8 = api.m6.Tuples$t.a(o0, o8);
        o0 = new api.m6.Tuples$n[] {(api.m6.Tuples$n) o1, (api.m6.Tuples$n) o2, (api.m6.Tuples$n) o3, (api.m6.Tuples$n) o4, (api.m6.Tuples$n) o5, (api.m6.Tuples$n) o6, (api.m6.Tuples$n) o7, (api.m6.Tuples$n) o8};
        o0 = api.n6.L.k(o0);
        api.t4.ResponseBodyMasker.JSON_ESCAPES = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;I)I */
    public static int a(Object self, Object body, int start) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.lang.String) body).length();
                    if (start >= i1) { block = 16; continue; }
                case 2:
                    i1 = ((api.java.lang.String) body).charAt(start);
                    i2 = 34;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    start = ((api.t4.ResponseBodyMasker) self).t(body, start);
                    block = 1; continue;
                case 4:
                    i2 = 92;
                    i3 = 1;
                    if (i1 != i2) { block = 6; continue; }
                case 5:
                    i1 = ((api.t4.ResponseBodyMasker) self).l(body, start);
                    i1 = api.java.lang.Math.max(i3, i1);
                    start = start + i1;
                    block = 1; continue;
                case 6:
                    i2 = 123;
                    if (i1 != i2) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = 91;
                    if (i1 != i2) { block = 10; continue; }
                case 9:
                    i0 = i0 + 1;
                    block = 15; continue;
                case 10:
                    i2 = 125;
                    if (i1 != i2) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i2 = 93;
                    if (i1 != i2) { block = 15; continue; }
                case 13:
                    i0 = i0 + -1;
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    start = start + i3;
                    return start;
                case 15:
                    start = start + 1;
                    block = 1; continue;
                case 16:
                    iA1 = ((api.java.lang.String) body).length();
                    return iA1;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object self, Object raw) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i4 = 6;
                    i5 = 0;
                    o5 = null;
                    i1 = 92;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = raw;
                    i0 = api.V7.o.b0(o0, i1, i2, i3, i4, o5);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    return raw;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = ((api.java.lang.String) raw).length();
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = ((api.java.lang.String) raw).length();
                    if (i1 >= i2) { block = 10; continue; }
                case 4:
                    i2 = ((api.t4.ResponseBodyMasker) self).l(raw, i1);
                    i3 = 2;
                    if (i2 == i3) { block = 8; continue; }
                case 5:
                    i3 = 6;
                    if (i2 == i3) { block = 7; continue; }
                case 6:
                    i3 = ((api.java.lang.String) raw).charAt(i1);
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                    block = 9; continue;
                case 7:
                    i3 = i1 + 2;
                    i4 = i1 + i2;
                    o3 = ((api.java.lang.String) raw).substring(i3, i4);
                    o4 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    i4 = 16;
                    i4 = api.V7.a.a(i4);
                    i3 = api.java.lang.Integer.parseInt(o3, i4);
                    i3 = (char) i3;
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                    block = 9; continue;
                case 8:
                    o3 = api.t4.ResponseBodyMasker.JSON_ESCAPES;
                    i4 = i1 + 1;
                    i4 = ((api.java.lang.String) raw).charAt(i4);
                    o4 = api.java.lang.Character.valueOf(i4);
                    o3 = api.n6.L.i(o3, o4);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Character.class);
                    i3 = ((api.java.lang.Character) o3).charValue();
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                case 9:
                    i3 = 1;
                    i2 = api.java.lang.Math.max(i3, i2);
                    i1 = i1 + i2;
                    block = 3; continue;
                case 10:
                    raw = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(raw, o0);
                    return raw;
            }
        }
    }

    /** c(Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object self, Object raw) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i4 = 6;
                    i5 = 0;
                    o5 = null;
                    i1 = 37;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = raw;
                    i0 = api.V7.o.b0(o0, i1, i2, i3, i4, o5);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    return raw;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = ((api.java.lang.String) raw).length();
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = ((api.java.lang.String) raw).length();
                    if (i1 >= i2) { block = 7; continue; }
                case 4:
                    i2 = ((api.t4.ResponseBodyMasker) self).r(raw, i1);
                    if (i2 <= 0) { block = 6; continue; }
                case 5:
                    i2 = i1 + 1;
                    i1 = i1 + 3;
                    o2 = ((api.java.lang.String) raw).substring(i2, i1);
                    o3 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    i3 = 16;
                    i3 = api.V7.a.a(i3);
                    i2 = api.java.lang.Integer.parseInt(o2, i3);
                    i2 = (char) i2;
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    block = 3; continue;
                case 6:
                    i2 = ((api.java.lang.String) raw).charAt(i1);
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    raw = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(raw, o0);
                    return raw;
            }
        }
    }

    /** d(Ljava/lang/String;I)I */
    public static int d(Object self, Object text, int from) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = ((api.java.lang.String) text).length();
                    if (from >= i3) { block = 19; continue; }
                case 2:
                    i3 = ((api.java.lang.String) text).charAt(from);
                    i3 = ((api.t4.ResponseBodyMasker) self).e(i3);
                    if (i3 == 0) { block = 19; continue; }
                case 3:
                    i3 = 1;
                    i4 = from;
                    i5 = i3;
                case 4:
                    i6 = ((api.java.lang.String) text).length();
                    if (i4 >= i6) { block = 14; continue; }
                case 5:
                    i6 = ((api.java.lang.String) text).charAt(i4);
                    i6 = ((api.t4.ResponseBodyMasker) self).g(i6);
                    if (i6 == 0) { block = 14; continue; }
                case 6:
                    if (i5 == 0) { block = 9; continue; }
                case 7:
                    i5 = ((api.java.lang.String) text).charAt(i4);
                    i5 = ((api.t4.ResponseBodyMasker) self).h(i5);
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    i5 = i3;
                    block = 10; continue;
                case 9:
                    i5 = i1;
                case 10:
                    i4 = i4 + 1;
                    if (i2 <= 0) { block = 4; continue; }
                case 11:
                    if (i5 == 0) { block = 4; continue; }
                case 12:
                    i6 = i4 - from;
                    i7 = 2;
                    if (i6 < i7) { block = 4; continue; }
                case 13:
                    i0 = i4;
                    block = 4; continue;
                case 14:
                    from = i4 + -1;
                    from = ((api.java.lang.String) text).charAt(from);
                    i3 = 45;
                    if (from == i3) { block = 19; continue; }
                case 15:
                    from = ((api.java.lang.String) text).length();
                    if (i4 >= from) { block = 19; continue; }
                case 16:
                    from = ((api.java.lang.String) text).charAt(i4);
                    i3 = 46;
                    if (from == i3) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i2 = i2 + 1;
                    from = i4 + 1;
                    block = 1; continue;
                case 19:
                    return i0;
            }
        }
    }

    /** e(C)Z */
    public static int e(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.t4.ResponseBodyMasker) self).h(arg1);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = 48;
                    if (i0 > arg1) { block = 4; continue; }
                case 2:
                    i0 = 58;
                    if (arg1 >= i0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    block = 6; continue;
                case 5:
                    arg1 = 1;
                case 6:
                    return arg1;
            }
        }
    }

    /** f(C)Z */
    public static int f(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 48;
                    if (i0 > arg1) { block = 3; continue; }
                case 1:
                    i0 = 58;
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    i0 = 97;
                    if (i0 > arg1) { block = 6; continue; }
                case 4:
                    i0 = 103;
                    if (arg1 >= i0) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    i0 = 65;
                    if (i0 > arg1) { block = 9; continue; }
                case 7:
                    i0 = 71;
                    if (arg1 >= i0) { block = 9; continue; }
                case 8:
                    arg1 = 1;
                    block = 10; continue;
                case 9:
                    arg1 = 0;
                    oA1 = null;
                case 10:
                    return arg1;
            }
        }
    }

    /** g(C)Z */
    public static int g(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.t4.ResponseBodyMasker) self).e(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = 45;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    block = 5; continue;
                case 4:
                    arg1 = 1;
                case 5:
                    return arg1;
            }
        }
    }

    /** h(C)Z */
    public static int h(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 97;
                    if (i0 > arg1) { block = 3; continue; }
                case 1:
                    i0 = 123;
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    i0 = 65;
                    if (i0 > arg1) { block = 6; continue; }
                case 4:
                    i0 = 91;
                    if (arg1 >= i0) { block = 6; continue; }
                case 5:
                    arg1 = 1;
                    block = 7; continue;
                case 6:
                    arg1 = 0;
                    oA1 = null;
                case 7:
                    return arg1;
            }
        }
    }

    /** i(C)Z */
    public static int i(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.t4.ResponseBodyMasker) self).e(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    o2 = "._+-";
                    i3 = 0;
                    o3 = null;
                    arg1 = api.V7.o.O(o2, arg1, i3, i0, o1);
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    i3 = 1;
                case 3:
                    return i3;
            }
        }
    }

    /** j(Ljava/lang/String;)Z */
    public static int j(Object self, Object name) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Locale.ROOT;
                    name = ((api.java.lang.String) name).toLowerCase(o0);
                    o0 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(name, o0);
                    o0 = api.t4.ResponseBodyMasker.SECRET_SUFFIXES;
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i1 = api.V7.o.w(name, o1, i2, i3, o4);
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** k(Ljava/lang/String;I)Z */
    public static int k(Object self, Object text, int index) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = index + 6;
                    i1 = ((api.java.lang.String) text).length();
                    if (i0 > i1) { block = 9; continue; }
                case 1:
                    index = index + 2;
                    oA2 = api.H6.l.o(index, i0);
                    i0 = (oA2 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = oA2;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    oA2 = ((api.java.lang.Iterable) oA2).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    o0 = oA2;
                    o0 = bridge.Runtime.cast(o0, api.n6.PrimitiveIterators$I.class);
                    i0 = ((api.n6.PrimitiveIterators$I) o0).nextInt();
                    o1 = api.t4.ResponseBodyMasker.a;
                    i0 = ((api.java.lang.String) text).charAt(i0);
                    i0 = ((api.t4.ResponseBodyMasker) o1).f(i0);
                    if (i0 != 0) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    iA1 = 1;
                    block = 10; continue;
                case 9:
                    iA1 = 0;
                    text = null;
                case 10:
                    return iA1;
            }
        }
    }

    /** l(Ljava/lang/String;I)I */
    public static int l(Object self, Object text, int index) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) text).charAt(index);
                    i1 = 92;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 8; continue; }
                case 1:
                    i0 = index + 1;
                    i1 = ((api.java.lang.String) text).length();
                    if (i0 < i1) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o1 = api.t4.ResponseBodyMasker.JSON_ESCAPES;
                    i3 = ((api.java.lang.String) text).charAt(i0);
                    o3 = api.java.lang.Character.valueOf(i3);
                    i1 = ((api.java.util.Map) o1).containsKey(o3);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i2 = 2;
                    block = 8; continue;
                case 5:
                    i0 = ((api.java.lang.String) text).charAt(i0);
                    i1 = 117;
                    if (i0 != i1) { block = 8; continue; }
                case 6:
                    iA1 = ((api.t4.ResponseBodyMasker) self).k(text, index);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    i2 = 6;
                case 8:
                    return i2;
            }
        }
    }

    /** m(Ljava/lang/String;)Ljava/lang/String; */
    public static Object m(Object self, Object body) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "body";
                    api.kotlin.jvm.internal.Intrinsics.f(body, o0);
                    i0 = api.t4.ResponseBodyMasker.calls;
                    i0 = i0 + 1;
                    api.t4.ResponseBodyMasker.calls = i0;
                    i0 = ((api.java.lang.CharSequence) body).length();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return body;
                case 2:
                    body = ((api.t4.ResponseBodyMasker) self).o(body);
                    body = ((api.t4.ResponseBodyMasker) self).p(body);
                    body = ((api.t4.ResponseBodyMasker) self).n(body);
                    return body;
            }
        }
    }

    /** n(Ljava/lang/String;)Ljava/lang/String; */
    public static Object n(Object self, Object text) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i4 = 6;
                    i5 = 0;
                    o5 = null;
                    i1 = 64;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = text;
                    i0 = api.V7.o.b0(o0, i1, i2, i3, i4, o5);
                    if (i0 >= 0) { block = 3; continue; }
                case 1:
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    o2 = "%40";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = text;
                    i0 = api.V7.o.c0(o1, o2, i3, i4, i5, o6);
                    if (i0 >= 0) { block = 3; continue; }
                case 2:
                    return text;
                case 3:
                    o0 = ((api.t4.ResponseBodyMasker) self).u(text);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i2 = ((api.java.lang.String) text).length();
                    ((api.java.lang.StringBuilder) o1).$init(i2);
                    i2 = 0;
                    o2 = null;
                    i9 = i2;
                case 4:
                    i10 = i9;
                case 5:
                    i3 = ((api.java.lang.String) text).length();
                    if (i9 >= i3) { block = 23; continue; }
                case 6:
                    i3 = ((api.java.lang.String) text).charAt(i9);
                    i4 = 64;
                    if (i3 != i4) { block = 8; continue; }
                case 7:
                    i3 = 1;
                    block = 12; continue;
                case 8:
                    i3 = ((byte[]) o0)[i9];
                    i11 = 3;
                    if (i3 != i11) { block = 11; continue; }
                case 9:
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    o4 = "%40";
                    i6 = 0;
                    o6 = null;
                    o3 = text;
                    i5 = i9;
                    i3 = api.V7.o.J(o3, o4, i5, i6, i7, o8);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    i3 = i11;
                    block = 12; continue;
                case 11:
                    i3 = i2;
                case 12:
                    if (i3 != 0) { block = 14; continue; }
                case 13:
                    i9 = i9 + 1;
                    block = 5; continue;
                case 14:
                    i4 = i9;
                case 15:
                    if (i4 <= i10) { block = 19; continue; }
                case 16:
                    i5 = i4 + -1;
                    i6 = ((byte[]) o0)[i5];
                    if (i6 != 0) { block = 19; continue; }
                case 17:
                    i5 = ((api.java.lang.String) text).charAt(i5);
                    i5 = ((api.t4.ResponseBodyMasker) self).i(i5);
                    if (i5 == 0) { block = 19; continue; }
                case 18:
                    i4 = i4 + -1;
                    block = 15; continue;
                case 19:
                    i3 = i3 + i9;
                    i5 = ((api.t4.ResponseBodyMasker) self).d(text, i3);
                    if (i4 >= i9) { block = 22; continue; }
                case 20:
                    if (i5 <= 0) { block = 22; continue; }
                case 21:
                    ((api.java.lang.StringBuilder) o1).append$2(text, i10, i4);
                    o3 = "stripped";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    i9 = i5;
                    block = 4; continue;
                case 22:
                    i9 = i3;
                    block = 5; continue;
                case 23:
                    i0 = ((api.java.lang.String) text).length();
                    ((api.java.lang.StringBuilder) o1).append$2(text, i10, i0);
                    text = ((api.java.lang.StringBuilder) o1).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(text, o0);
                    return text;
            }
        }
    }

    /** o(Ljava/lang/String;)Ljava/lang/String; */
    public static Object o(Object self, Object body) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i4 = 6;
                    i5 = 0;
                    o5 = null;
                    i1 = 34;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = body;
                    i0 = api.V7.o.b0(o0, i1, i2, i3, i4, o5);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    return body;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = ((api.java.lang.String) body).length();
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = ((api.java.lang.String) body).length();
                    if (i1 >= i2) { block = 16; continue; }
                case 4:
                    i2 = ((api.t4.ResponseBodyMasker) self).l(body, i1);
                    if (i2 <= 0) { block = 7; continue; }
                case 5:
                    i2 = i2 + i1;
                    ((api.java.lang.StringBuilder) o0).append$2(body, i1, i2);
                case 6:
                    i1 = i2;
                    block = 3; continue;
                case 7:
                    i2 = ((api.java.lang.String) body).charAt(i1);
                    i3 = 34;
                    if (i2 == i3) { block = 9; continue; }
                case 8:
                    i2 = ((api.java.lang.String) body).charAt(i1);
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 9:
                    i2 = ((api.t4.ResponseBodyMasker) self).t(body, i1);
                    ((api.java.lang.StringBuilder) o0).append$2(body, i1, i2);
                    i4 = ((api.t4.ResponseBodyMasker) self).s(body, i2);
                    i5 = ((api.java.lang.String) body).length();
                    if (i4 >= i5) { block = 6; continue; }
                case 10:
                    i5 = ((api.java.lang.String) body).charAt(i4);
                    i6 = 58;
                    if (i5 != i6) { block = 6; continue; }
                case 11:
                    i1 = i1 + 1;
                    i5 = i2 + -1;
                    o1 = ((api.java.lang.String) body).substring(i1, i5);
                    o5 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o5);
                    o1 = ((api.t4.ResponseBodyMasker) self).b(o1);
                    i1 = ((api.t4.ResponseBodyMasker) self).j(o1);
                    if (i1 != 0) { block = 13; continue; }
                case 12:
                    block = 6; continue;
                case 13:
                    i4 = i4 + 1;
                    i1 = ((api.t4.ResponseBodyMasker) self).s(body, i4);
                    i4 = ((api.t4.ResponseBodyMasker) self).v(body, i1);
                    if (i4 != i1) { block = 15; continue; }
                case 14:
                    block = 6; continue;
                case 15:
                    ((api.java.lang.StringBuilder) o0).append$2(body, i2, i1);
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                    o1 = "stripped";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                    i1 = i4;
                    block = 3; continue;
                case 16:
                    body = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(body, o0);
                    return body;
            }
        }
    }

    /** p(Ljava/lang/String;)Ljava/lang/String; */
    public static Object p(Object self, Object text) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i4 = 6;
                    i5 = 0;
                    o5 = null;
                    i1 = 61;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = text;
                    i0 = api.V7.o.b0(o0, i1, i2, i3, i4, o5);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    return text;
                case 2:
                    o1 = ((api.t4.ResponseBodyMasker) self).u(text);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    i3 = ((api.java.lang.String) text).length();
                    ((api.java.lang.StringBuilder) o2).$init(i3);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 3:
                    if (i0 < 0) { block = 16; continue; }
                case 4:
                    i5 = ((api.t4.ResponseBodyMasker) self).q(text, o1, i0, i4);
                    if (i5 == i0) { block = 15; continue; }
                case 5:
                    o5 = ((api.java.lang.String) text).substring(i5, i0);
                    o6 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o6);
                    o5 = ((api.t4.ResponseBodyMasker) self).c(o5);
                    i5 = ((api.t4.ResponseBodyMasker) self).j(o5);
                    if (i5 != 0) { block = 7; continue; }
                case 6:
                    block = 15; continue;
                case 7:
                    i0 = i0 + 1;
                    i7 = i0;
                case 8:
                    i5 = ((api.java.lang.String) text).length();
                    if (i7 >= i5) { block = 12; continue; }
                case 9:
                    i5 = ((api.java.lang.String) text).charAt(i7);
                    i6 = 2;
                    i8 = 0;
                    o8 = null;
                    o9 = "&\"\\";
                    i5 = api.V7.o.O(o9, i5, i3, i6, o8);
                    if (i5 != 0) { block = 12; continue; }
                case 10:
                    i5 = ((api.java.lang.String) text).charAt(i7);
                    i5 = api.V7.a.c(i5);
                    if (i5 != 0) { block = 12; continue; }
                case 11:
                    i7 = i7 + 1;
                    block = 8; continue;
                case 12:
                    if (i7 <= i0) { block = 14; continue; }
                case 13:
                    ((api.java.lang.StringBuilder) o2).append$2(text, i4, i0);
                    o0 = "stripped";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    i4 = i7;
                case 14:
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i6 = 61;
                    i8 = 0;
                    o8 = null;
                    o5 = text;
                    i0 = api.V7.o.b0(o5, i6, i7, i8, i9, o10);
                    block = 3; continue;
                case 15:
                    i7 = i0 + 1;
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i6 = 61;
                    i8 = 0;
                    o8 = null;
                    o5 = text;
                    i0 = api.V7.o.b0(o5, i6, i7, i8, i9, o10);
                    block = 3; continue;
                case 16:
                    i0 = ((api.java.lang.String) text).length();
                    ((api.java.lang.StringBuilder) o2).append$2(text, i4, i0);
                    text = ((api.java.lang.StringBuilder) o2).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(text, o0);
                    return text;
            }
        }
    }

    /** q(Ljava/lang/String;[BII)I */
    public static int q(Object self, Object text, Object tokens, int equals, int limit) throws Throwable {
        Object o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (equals <= limit) { block = 9; continue; }
                case 1:
                    i0 = equals + -1;
                    i1 = ((byte[]) tokens)[i0];
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    i1 = ((api.java.lang.String) text).charAt(i0);
                    i1 = ((api.t4.ResponseBodyMasker) self).e(i1);
                    if (i1 != 0) { block = 8; continue; }
                case 3:
                    i0 = ((api.java.lang.String) text).charAt(i0);
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    o3 = "_.-";
                    i4 = 0;
                    o4 = null;
                    i0 = api.V7.o.O(o3, i0, i4, i1, o2);
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    i0 = 3;
                    if (i1 != i0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = 4;
                    if (i1 != i0) { block = 9; continue; }
                case 8:
                    equals = equals + -1;
                    block = 0; continue;
                case 9:
                    return equals;
            }
        }
    }

    /** r(Ljava/lang/String;I)I */
    public static int r(Object self, Object text, int index) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) text).charAt(index);
                    i1 = 37;
                    if (i0 != i1) { block = 5; continue; }
                case 1:
                    i0 = index + 2;
                    i1 = ((api.java.lang.String) text).length();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    index = index + 1;
                    index = ((api.java.lang.String) text).charAt(index);
                    index = ((api.t4.ResponseBodyMasker) self).f(index);
                    if (index == 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.java.lang.String) text).charAt(i0);
                    iA1 = ((api.t4.ResponseBodyMasker) self).f(iA1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 3;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    text = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** s(Ljava/lang/String;I)I */
    public static int s(Object self, Object body, int start) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) body).length();
                    if (start >= i0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.String) body).charAt(start);
                    i0 = api.V7.a.c(i0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    start = start + 1;
                    block = 0; continue;
                case 3:
                    return start;
            }
        }
    }

    /** t(Ljava/lang/String;I)I */
    public static int t(Object self, Object body, int start) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    start = start + i0;
                case 1:
                    i1 = ((api.java.lang.String) body).length();
                    if (start >= i1) { block = 7; continue; }
                case 2:
                    i1 = ((api.java.lang.String) body).charAt(start);
                    i2 = 34;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    start = start + i0;
                    return start;
                case 4:
                    i2 = 92;
                    if (i1 != i2) { block = 6; continue; }
                case 5:
                    i1 = ((api.t4.ResponseBodyMasker) self).l(body, start);
                    i1 = api.java.lang.Math.max(i0, i1);
                    start = start + i1;
                    block = 1; continue;
                case 6:
                    start = start + 1;
                    block = 1; continue;
                case 7:
                    iA1 = ((api.java.lang.String) body).length();
                    return iA1;
            }
        }
    }

    /** u(Ljava/lang/String;)[B */
    public static Object u(Object self, Object text) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) text).length();
                    o0 = new byte[i0];
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = ((api.java.lang.String) text).length();
                    if (i2 >= i3) { block = 19; continue; }
                case 2:
                    i3 = ((api.java.lang.String) text).charAt(i2);
                    i4 = 92;
                    i5 = 1;
                    if (i3 != i4) { block = 4; continue; }
                case 3:
                    i3 = i5;
                    block = 5; continue;
                case 4:
                    i3 = i1;
                case 5:
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    i4 = ((api.t4.ResponseBodyMasker) self).l(text, i2);
                    block = 8; continue;
                case 7:
                    i4 = ((api.t4.ResponseBodyMasker) self).r(text, i2);
                case 8:
                    if (i4 != 0) { block = 10; continue; }
                case 9:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 10:
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i5 = 3;
                case 13:
                    ((byte[]) o0)[i2] = (byte) i5;
                    if (i3 == 0) { block = 15; continue; }
                case 14:
                    i3 = 2;
                    block = 16; continue;
                case 15:
                    i3 = 4;
                case 16:
                    i5 = i2 + 1;
                    i2 = i2 + i4;
                case 17:
                    if (i5 >= i2) { block = 1; continue; }
                case 18:
                    ((byte[]) o0)[i5] = (byte) i3;
                    i5 = i5 + 1;
                    block = 17; continue;
                case 19:
                    return o0;
            }
        }
    }

    /** v(Ljava/lang/String;I)I */
    public static int v(Object self, Object body, int start) throws Throwable {
        Object o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) body).length();
                    if (start < i0) { block = 2; continue; }
                case 1:
                    return start;
                case 2:
                    i0 = ((api.java.lang.String) body).charAt(start);
                    i1 = 34;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    iA1 = ((api.t4.ResponseBodyMasker) self).t(body, start);
                    block = 12; continue;
                case 4:
                    i1 = 123;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = 91;
                    if (i0 != i1) { block = 8; continue; }
                case 7:
                    iA1 = ((api.t4.ResponseBodyMasker) self).a(body, start);
                    block = 12; continue;
                case 8:
                    i0 = ((api.java.lang.String) body).length();
                    if (start >= i0) { block = 11; continue; }
                case 9:
                    i0 = ((api.java.lang.String) body).charAt(start);
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    o3 = ",}] \t\r\n";
                    i4 = 0;
                    o4 = null;
                    i0 = api.V7.o.O(o3, i0, i4, i1, o2);
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    start = start + 1;
                    block = 8; continue;
                case 11:
                    iA1 = start;
                case 12:
                    return iA1;
            }
        }
    }
}
