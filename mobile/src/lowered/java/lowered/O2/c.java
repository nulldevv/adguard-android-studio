package lowered.O2;

/** O2.c */
public final class c {
    /** Landroid/net/Uri; */
    public Object a;
    /** Lj0/e; */
    public Object b;
    /** LO2/o; */
    public Object c;
    /** Ljava/util/List; */
    public Object d;

    /** <init>(Landroid/net/Uri;Lj0/e;LO2/o;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "uri";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "themeSnapshot";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "selectedCategories";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.O2.c) self).a = arg1;
        ((api.O2.c) self).b = arg2;
        ((api.O2.c) self).c = arg3;
        ((api.O2.c) self).d = arg4;
        return;
    }

    /** b(LO2/c;Landroid/net/Uri;Lj0/e;LO2/o;Ljava/util/List;ILjava/lang/Object;)LO2/c; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        int iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 1;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.O2.c) arg1).a;
                case 2:
                    iA6 = arg6 & 2;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.O2.c) arg1).b;
                case 4:
                    iA6 = arg6 & 4;
                    if (iA6 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.O2.c) arg1).c;
                case 6:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.O2.c) arg1).d;
                case 8:
                    arg1 = ((api.O2.c) arg1).a(arg2, arg3, arg4, arg5);
                    return arg1;
            }
        }
    }

    /** a(Landroid/net/Uri;Lj0/e;LO2/o;Ljava/util/List;)LO2/c; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "uri";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "themeSnapshot";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "selectedCategories";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = api.O2.c.$allocate();
        ((api.O2.c) o0).$init(arg1, arg2, arg3, arg4);
        return o0;
    }

    /** c()Lj0/e; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O2.c) self).b;
        return o0;
    }

    /** d()Ljava/util/List; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O2.c) self).d;
        return o0;
    }

    /** e()LO2/o; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O2.c) self).c;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.O2.c ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.O2.c.class);
                    o1 = ((api.O2.c) self).a;
                    o3 = ((api.O2.c) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.O2.c) self).b;
                    o3 = ((api.O2.c) arg1).b;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.O2.c) self).c;
                    o3 = ((api.O2.c) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.O2.c) self).d;
                    arg1 = ((api.O2.c) arg1).d;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    return i0;
            }
        }
    }

    /** f()Landroid/net/Uri; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O2.c) self).a;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.O2.c) self).a;
        i0 = ((api.android.net.Uri) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.O2.c) self).b;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.O2.c) self).c;
        i1 = ((api.O2.o) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.O2.c) self).d;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = ((api.O2.c) self).a;
        o1 = ((api.O2.c) self).b;
        o2 = ((api.O2.c) self).c;
        o3 = ((api.O2.c) self).d;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "DataForImport(uri=";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append$2(o0);
        o0 = ", requisite=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o1);
        o0 = ", themeSnapshot=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o2);
        o0 = ", selectedCategories=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o3);
        o0 = ")";
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = ((api.java.lang.StringBuilder) o4).$toString();
        return o0;
    }
}
