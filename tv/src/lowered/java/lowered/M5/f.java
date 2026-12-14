package lowered.M5;

/** M5.f */
public final class f {

    /** a(Ljava/util/List;Lcom/squareup/wire/q;)Ljava/util/List; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "adapter";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg1, i1);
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
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "oneOfName";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = "_keys";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        o0 = api.java.util.Locale.ROOT;
        arg1 = ((api.java.lang.String) arg1).toUpperCase(o0);
        o0 = "toUpperCase(...)";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        return arg1;
    }

    /** c(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)I */
    public static int c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rest";
                    api.kotlin.jvm.internal.p.f(arg5, o0);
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
                    iA1 = java.lang.reflect.Array.getLength(arg5);
                case 10:
                    if (i0 >= iA1) { block = 14; continue; }
                case 11:
                    arg3 = ((Object[]) arg5)[i0];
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
    public static Object d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "list";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = (arg2 instanceof api.M5.h ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.M5.h.class);
                    arg2 = ((api.M5.h) arg2).c();
                case 2:
                    o0 = api.n6.q.m();
                    if (arg2 == o0) { block = 8; continue; }
                case 3:
                    i0 = (arg2 instanceof api.M5.c ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    o0 = api.M5.c.$allocate();
                    ((api.M5.c) o0).$init(arg2);
                    iA1 = 0;
                    arg2 = null;
                    iA1 = ((api.n6.a) o0).contains(arg2);
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    return o0;
                case 7:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ".contains(null)";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 8:
                    return arg2;
            }
        }
    }

    /** e(Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.java.lang.String) arg1).length();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init(i0);
                    i0 = 0;
                    o0 = null;
                    i2 = i0;
                case 1:
                    i3 = ((api.java.lang.CharSequence) arg1).length();
                    if (i2 >= i3) { block = 5; continue; }
                case 2:
                    i3 = ((api.java.lang.CharSequence) arg1).charAt(i2);
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    o6 = ",[]{}\\";
                    i4 = api.V7.o.O(o6, i3, i0, i4, o5);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    i4 = 92;
                    ((api.java.lang.StringBuilder) o1).append$2(i4);
                case 4:
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    return arg1;
            }
        }
    }

    /** f(Ljava/util/List;)Ljava/lang/String; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        o0 = "values";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o7 = api.M5.f$a.e;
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
        o1 = arg1;
        arg1 = api.n6.q.v0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
        return arg1;
    }
}
