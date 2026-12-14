package lowered.v5;

/** v5.o */
public abstract class o {
    /** Ljava/util/regex/Pattern; */
    public static Object a;

    /** d(Ljava/lang/String;)[Z */
    public abstract boolean[] d(String arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "[0-9]+";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.v5.o.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b([ZI[IZ)I */
    public static int b(Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                case 1:
                    if (i2 >= i0) { block = 6; continue; }
                case 2:
                    i4 = ((int[]) arg3)[i2];
                    i5 = i1;
                case 3:
                    if (i5 >= i4) { block = 5; continue; }
                case 4:
                    i6 = arg2 + 1;
                    ((byte[]) arg1)[arg2] = (byte) arg4;
                    i5 = i5 + 1;
                    arg2 = i6;
                    block = 3; continue;
                case 5:
                    i3 = i3 + i4;
                    arg4 = arg4 ^ 1;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return i3;
            }
        }
    }

    /** c(Ljava/lang/String;)V */
    public static void c(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.v5.o.a;
                    arg1 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
                    iA0 = ((api.java.util.regex.Matcher) arg1).matches();
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Input should only contain digits 0-9";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** h([ZIII)Lr5/b; */
    public static Object h(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    arg4 = arg4 + i0;
                    arg2 = api.java.lang.Math.max(arg2, arg4);
                    i1 = 1;
                    arg3 = api.java.lang.Math.max(i1, arg3);
                    arg4 = arg2 / arg4;
                    i1 = i0 * arg4;
                    i1 = arg2 - i1;
                    i1 = i1 / 2;
                    o2 = api.r5.b.$allocate();
                    ((api.r5.b) o2).$init(arg2, arg3);
                    arg2 = 0;
                    oA1 = null;
                    i3 = arg2;
                case 1:
                    if (i3 >= i0) { block = 5; continue; }
                case 2:
                    i4 = ((byte[]) arg1)[i3];
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    ((api.r5.b) o2).h(i1, arg2, arg4, arg3);
                case 4:
                    i3 = i3 + 1;
                    i1 = i1 + arg4;
                    block = 1; continue;
                case 5:
                    return o2;
            }
        }
    }

    /** a(Ljava/lang/String;Lo5/a;IILjava/util/Map;)Lr5/b; */
    public static Object a(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 != 0) { block = 12; continue; }
                case 1:
                    if (arg3 < 0) { block = 11; continue; }
                case 2:
                    if (arg4 < 0) { block = 11; continue; }
                case 3:
                    o0 = ((api.v5.o) self).g();
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    i1 = ((api.java.util.Collection) o0).contains(arg2);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    oA4 = "Can only encode ";
                    ((api.java.lang.StringBuilder) oA3).append(oA4);
                    ((api.java.lang.StringBuilder) oA3).append$2(o0);
                    oA4 = ", but got ";
                    ((api.java.lang.StringBuilder) oA3).append(oA4);
                    ((api.java.lang.StringBuilder) oA3).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 7:
                    iA2 = ((api.v5.o) self).f();
                    if (arg5 == null) { block = 10; continue; }
                case 8:
                    o0 = api.o5.c.MARGIN;
                    i1 = ((api.java.util.Map) arg5).containsKey(o0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    arg2 = ((api.java.util.Map) arg5).get(o0);
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    iA2 = api.java.lang.Integer.parseInt(arg2);
                case 10:
                    arg1 = ((api.v5.o) self).e(arg1, arg5);
                    arg1 = api.v5.o.h(arg1, arg3, arg4, iA2);
                    return arg1;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg5 = "Negative size is not allowed. Input: ";
                    ((api.java.lang.StringBuilder) arg2).append(arg5);
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = 120;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg3);
                    ((api.java.lang.StringBuilder) arg2).append(arg4);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 12:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Found empty contents";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** e(Ljava/lang/String;Ljava/util/Map;)[Z */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.v5.o) self).d(arg1);
        return arg1;
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = 10;
        return i0;
    }

    /** g()Ljava/util/Collection; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }
}
