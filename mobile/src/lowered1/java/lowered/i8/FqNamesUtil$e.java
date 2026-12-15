package lowered.i8;

/** FqNamesUtil.kt (i8.e) */
public final class FqNamesUtil$e {

    /** a(Li8/c;Ljava/util/Map;)Ljava/lang/Object; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "values";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    arg2 = ((api.java.util.Map) arg2).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.i8.FqName.class);
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o2);
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    i2 = api.i8.FqNamesUtil$e.b(arg1, o2);
                    if (i2 == 0) { block = 1; continue; }
                case 4:
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    ((api.java.util.Map) o0).put(o2, o1);
                    block = 1; continue;
                case 5:
                    iA1 = ((api.java.util.Map) o0).isEmpty();
                    iA1 = iA1 ^ 1;
                    i1 = 0;
                    o1 = null;
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = o1;
                case 8:
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    return o1;
                case 10:
                    arg2 = ((api.java.util.Map) o0).entrySet();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    o0 = o1;
                    block = 18; continue;
                case 12:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    i2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i2 != 0) { block = 14; continue; }
                case 13:
                    block = 18; continue;
                case 14:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = bridge.Runtime.cast(o2, api.i8.FqName.class);
                    o2 = api.i8.FqNamesUtil$e.g(o2, arg1);
                    o2 = ((api.i8.FqName) o2).b();
                    i2 = ((api.java.lang.String) o2).length();
                case 15:
                    o3 = ((api.java.util.Iterator) arg2).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o4).getKey();
                    o4 = bridge.Runtime.cast(o4, api.i8.FqName.class);
                    o4 = api.i8.FqNamesUtil$e.g(o4, arg1);
                    o4 = ((api.i8.FqName) o4).b();
                    i4 = ((api.java.lang.String) o4).length();
                    if (i2 <= i4) { block = 17; continue; }
                case 16:
                    o0 = o3;
                    i2 = i4;
                case 17:
                    i3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i3 != 0) { block = 15; continue; }
                case 18:
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    o1 = ((api.java.util.Map$Entry) o0).getValue();
                case 20:
                    return o1;
            }
        }
    }

    /** b(Li8/c;Li8/c;)Z */
    public static int b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg1 = api.i8.FqNamesUtil$e.f(arg1);
        iA0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, arg2);
        return iA0;
    }

    /** c(Li8/c;Li8/c;)Z */
    public static int c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "packageName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, arg2);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    i0 = ((api.i8.FqName) arg2).d();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = ((api.i8.FqName) arg1).b();
                    o0 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg2 = ((api.i8.FqName) arg2).b();
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i1 = api.i8.FqNamesUtil$e.d(arg1, arg2);
                case 5:
                    return i1;
            }
        }
    }

    /** d(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int d(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i0 = api.N8.o.K(arg1, arg2, i2, i0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.java.lang.String) arg2).length();
                    iA0 = ((api.java.lang.String) arg1).charAt(iA1);
                    iA1 = 46;
                    if (iA0 != iA1) { block = 3; continue; }
                case 2:
                    i2 = 1;
                case 3:
                    return i2;
            }
        }
    }

    /** e(Ljava/lang/String;)Z */
    public static int e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = api.i8.FqNamesUtil$k.BEGINNING;
                    i2 = i0;
                case 3:
                    i3 = ((api.java.lang.String) arg1).length();
                    i4 = 1;
                    if (i2 >= i3) { block = 16; continue; }
                case 4:
                    i3 = ((api.java.lang.String) arg1).charAt(i2);
                    o5 = api.i8.FqNamesUtil$a.a;
                    i6 = ((api.java.lang.Enum) o1).ordinal();
                    i5 = ((int[]) o5)[i6];
                    if (i5 == i4) { block = 12; continue; }
                case 5:
                    i4 = 2;
                    if (i5 == i4) { block = 12; continue; }
                case 6:
                    i4 = 3;
                    if (i5 == i4) { block = 8; continue; }
                case 7:
                    block = 15; continue;
                case 8:
                    i4 = 46;
                    if (i3 != i4) { block = 10; continue; }
                case 9:
                    o1 = api.i8.FqNamesUtil$k.AFTER_DOT;
                    block = 15; continue;
                case 10:
                    i3 = api.java.lang.Character.isJavaIdentifierPart(i3);
                    if (i3 != 0) { block = 15; continue; }
                case 11:
                    return i0;
                case 12:
                    i1 = api.java.lang.Character.isJavaIdentifierStart(i3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i0;
                case 14:
                    o1 = api.i8.FqNamesUtil$k.MIDDLE;
                case 15:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 16:
                    arg1 = api.i8.FqNamesUtil$k.AFTER_DOT;
                    if (o1 == arg1) { block = 18; continue; }
                case 17:
                    i0 = i4;
                case 18:
                    return i0;
            }
        }
    }

    /** f(Li8/c;)Li8/c; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.i8.FqName) arg1).d();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.i8.FqName) arg1).e();
                case 3:
                    return arg1;
            }
        }
    }

    /** g(Li8/c;Li8/c;)Li8/c; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "prefix";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = api.i8.FqNamesUtil$e.c(arg1, arg2);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.i8.FqName) arg2).d();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, arg2);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.i8.FqName.c;
                    arg2 = "ROOT";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    block = 6; continue;
                case 5:
                    o0 = api.i8.FqName.$allocate();
                    arg1 = ((api.i8.FqName) arg1).b();
                    o1 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    arg2 = ((api.i8.FqName) arg2).b();
                    iA1 = ((api.java.lang.String) arg2).length();
                    iA1 = iA1 + 1;
                    arg1 = ((api.java.lang.String) arg1).substring(iA1);
                    arg2 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    ((api.i8.FqName) o0).$init(arg1);
                    arg1 = o0;
                case 6:
                    return arg1;
            }
        }
    }
}
