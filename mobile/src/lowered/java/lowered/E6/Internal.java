package lowered.E6;

/** Internal.kt (E6.f) */
public final class Internal {

    /** a(Ljava/util/List;Lcom/squareup/wire/q;)Ljava/util/List; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "adapter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = ((api.com.squareup.wire.q) arg2).redact(o1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object oneOfName) throws Throwable {
        Object o0 = null;
        o0 = "oneOfName";
        api.kotlin.jvm.internal.Intrinsics.g(oneOfName, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(oneOfName);
        oneOfName = "_keys";
        ((api.java.lang.StringBuilder) o0).append(oneOfName);
        oneOfName = ((api.java.lang.StringBuilder) o0).$toString();
        o0 = api.java.util.Locale.ROOT;
        oneOfName = ((api.java.lang.String) oneOfName).toUpperCase(o0);
        o0 = "toUpperCase(...)";
        api.kotlin.jvm.internal.Intrinsics.f(oneOfName, o0);
        return oneOfName;
    }

    /** c(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)I */
    public static int c(Object arg1, Object arg2, Object arg3, Object arg4, Object rest) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rest";
                    api.kotlin.jvm.internal.Intrinsics.g(rest, o0);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = i0;
                case 3:
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    iA0 = iA0 + 1;
                case 5:
                    if (arg3 == null) { block = 7; continue; }
                case 6:
                    iA0 = iA0 + 1;
                case 7:
                    if (arg4 == null) { block = 9; continue; }
                case 8:
                    iA0 = iA0 + 1;
                case 9:
                    iA1 = java.lang.reflect.Array.getLength(rest);
                case 10:
                    if (i0 >= iA1) { block = 14; continue; }
                case 11:
                    arg3 = ((Object[]) rest)[i0];
                    if (arg3 == null) { block = 13; continue; }
                case 12:
                    iA0 = iA0 + 1;
                case 13:
                    i0 = i0 + 1;
                    block = 10; continue;
                case 14:
                    return iA0;
            }
        }
    }

    /** d(Ljava/lang/String;Ljava/util/List;)Ljava/util/List; */
    public static Object d(Object name, Object list) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(name, o0);
                    o0 = "list";
                    api.kotlin.jvm.internal.Intrinsics.g(list, o0);
                    i0 = (list instanceof api.E6.MutableOnWriteList ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    list = bridge.Runtime.cast(list, api.E6.MutableOnWriteList.class);
                    list = ((api.E6.MutableOnWriteList) list).getMutableList();
                case 2:
                    o0 = api.f7.q.m();
                    if (list == o0) { block = 8; continue; }
                case 3:
                    i0 = (list instanceof api.E6.ImmutableList ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    o0 = api.E6.ImmutableList.$allocate();
                    ((api.E6.ImmutableList) o0).$init(list);
                    iA1 = 0;
                    list = null;
                    iA1 = ((api.f7.AbstractCollection) o0).contains(list);
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    return o0;
                case 7:
                    list = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) list).$init();
                    ((api.java.lang.StringBuilder) list).append(name);
                    name = ".contains(null)";
                    ((api.java.lang.StringBuilder) list).append(name);
                    name = ((api.java.lang.StringBuilder) list).$toString();
                    list = api.java.lang.IllegalArgumentException.$allocate();
                    name = ((api.java.lang.Object) name).$toString();
                    ((api.java.lang.IllegalArgumentException) list).$init(name);
                    throw (Throwable) list;
                case 8:
                    return list;
            }
        }
    }

    /** e(Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object value) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(value, o0);
                    i0 = ((api.java.lang.String) value).length();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init(i0);
                    i0 = 0;
                    o0 = null;
                    i2 = i0;
                case 1:
                    i3 = ((api.java.lang.CharSequence) value).length();
                    if (i2 >= i3) { block = 5; continue; }
                case 2:
                    i3 = ((api.java.lang.CharSequence) value).charAt(i2);
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    o6 = ",[]{}\\";
                    i4 = api.N8.o.O(o6, i3, i0, i4, o5);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    i4 = 92;
                    ((api.java.lang.StringBuilder) o1).append$3(i4);
                case 4:
                    ((api.java.lang.StringBuilder) o1).append$3(i3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    value = ((api.java.lang.StringBuilder) o1).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(value, o0);
                    return value;
            }
        }
    }

    /** f(Ljava/util/List;)Ljava/lang/String; */
    public static Object f(Object values) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        o0 = "values";
        api.kotlin.jvm.internal.Intrinsics.g(values, o0);
        o7 = api.E6.Internal$a.e;
        i8 = 25;
        i9 = 0;
        o9 = null;
        i2 = 0;
        o2 = null;
        o3 = "[";
        o4 = "]";
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o1 = values;
        values = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
        return values;
    }
}
