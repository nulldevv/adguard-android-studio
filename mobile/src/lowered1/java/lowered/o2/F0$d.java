package lowered.o2;

/** o2.F0$d */
public final class F0$d {
    public int a;
    public int b;
    /** Ljava/util/List; */
    public Object c;
    /** Ljava/lang/Integer; */
    public Object d;

    /** <init>(IILjava/util/List;Ljava/lang/Integer;)V */
    public static void initialize(Object self, int arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        i0 = 0;
        o0 = null;
        ((api.o2.F0) self).$init(o0);
        ((api.o2.F0$d) self).a = arg1;
        ((api.o2.F0$d) self).b = arg2;
        ((api.o2.F0$d) self).c = arg3;
        ((api.o2.F0$d) self).d = arg4;
        return;
    }

    /** <init>(IILjava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, int arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA4 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.f7.q.m();
                case 2:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    iA4 = 0;
                    arg4 = null;
                case 4:
                    ((api.o2.F0$d) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** e()Ljava/util/List; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.F0$d) self).c;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.o2.F0$d ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.o2.F0$d.class);
                    i1 = ((api.o2.F0$d) self).a;
                    i3 = ((api.o2.F0$d) arg1).a;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.o2.F0$d) self).b;
                    i3 = ((api.o2.F0$d) arg1).b;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.o2.F0$d) self).c;
                    o3 = ((api.o2.F0$d) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.o2.F0$d) self).d;
                    arg1 = ((api.o2.F0$d) arg1).d;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    return i0;
            }
        }
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o2.F0$d) self).b;
        return i0;
    }

    /** g()I */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o2.F0$d) self).a;
        return i0;
    }

    /** h()Ljava/lang/Integer; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.F0$d) self).d;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o2.F0$d) self).a;
                    i0 = api.java.lang.Integer.$hashCode(i0);
                    i0 = i0 * 31;
                    i1 = ((api.o2.F0$d) self).b;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.F0$d) self).c;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.F0$d) self).d;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.o2.F0$d) self).a;
        i1 = ((api.o2.F0$d) self).b;
        o2 = ((api.o2.F0$d) self).c;
        o3 = ((api.o2.F0$d) self).d;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "Plural(pluralResId=";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append(i0);
        o0 = ", count=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(i1);
        o0 = ", args=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o2);
        o0 = ", zeroResId=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o3);
        o0 = ")";
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = ((api.java.lang.StringBuilder) o4).$toString();
        return o0;
    }
}
