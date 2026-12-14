package lowered.O2;

/** O2.j */
public final class j {
    /** LO2/c; */
    public Object a;
    /** LO2/k; */
    public Object b;
    /** Ljava/util/Set; */
    public Object c;
    /** LO2/m; */
    public Object d;
    public boolean e;

    /** <init>(LO2/c;LO2/k;Ljava/util/Set;LO2/m;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null;
        o0 = "ui";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "skippedSettings";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.O2.j) self).a = arg1;
        ((api.O2.j) self).b = arg2;
        ((api.O2.j) self).c = arg3;
        ((api.O2.j) self).d = arg4;
        ((api.O2.j) self).e = arg5;
        return;
    }

    /** <init>(LO2/c;LO2/k;Ljava/util/Set;LO2/m;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA5 = null;
        int i5 = 0, iA3 = 0, iA4 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg6 & 4;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.f7.V.d();
                case 2:
                    o3 = arg3;
                    iA3 = arg6 & 8;
                    if (iA3 == 0) { block = 4; continue; }
                case 3:
                    iA4 = 0;
                    arg4 = null;
                case 4:
                    o4 = arg4;
                    iA3 = arg6 & 16;
                    if (iA3 == 0) { block = 6; continue; }
                case 5:
                    arg5 = 0;
                    oA5 = null;
                case 6:
                    i5 = arg5;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    ((api.O2.j) o0).$init(o1, o2, o3, o4, i5);
                    return;
            }
        }
    }

    /** a()LO2/c; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O2.j) self).a;
        return o0;
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.O2.j) self).e;
        return i0;
    }

    /** c()LO2/m; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O2.j) self).d;
        return o0;
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O2.j) self).c;
        return o0;
    }

    /** e()LO2/k; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O2.j) self).b;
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
                    i1 = (arg1 instanceof api.O2.j ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.O2.j.class);
                    o1 = ((api.O2.j) self).a;
                    o3 = ((api.O2.j) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.O2.j) self).b;
                    o3 = ((api.O2.j) arg1).b;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.O2.j) self).c;
                    o3 = ((api.O2.j) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.O2.j) self).d;
                    o3 = ((api.O2.j) arg1).d;
                    if (o1 == o3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i1 = ((api.O2.j) self).e;
                    iA1 = ((api.O2.j) arg1).e;
                    if (i1 == iA1) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    return i0;
            }
        }
    }

    /** f(LO2/c;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        ((api.O2.j) self).a = arg1;
        return;
    }

    /** g(Z)V */
    public static void g(Object self, int arg1) throws Throwable {
        ((api.O2.j) self).e = arg1;
        return;
    }

    /** h(LO2/m;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        ((api.O2.j) self).d = arg1;
        return;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.j) self).a;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.O2.c) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.O2.j) self).b;
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.O2.j) self).c;
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.O2.j) self).d;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.O2.j) self).e;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i(Ljava/util/Set;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.O2.j) self).c = arg1;
        return;
    }

    /** j(LO2/k;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.O2.j) self).b = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i4 = 0;
        o0 = ((api.O2.j) self).a;
        o1 = ((api.O2.j) self).b;
        o2 = ((api.O2.j) self).c;
        o3 = ((api.O2.j) self).d;
        i4 = ((api.O2.j) self).e;
        o5 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o5).$init();
        o6 = "ImportState(dataForImport=";
        ((api.java.lang.StringBuilder) o5).append(o6);
        ((api.java.lang.StringBuilder) o5).append$2(o0);
        o0 = ", ui=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o1);
        o0 = ", skippedSettings=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o2);
        o0 = ", pendingSettingsCheck=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o3);
        o0 = ", needsDialogResume=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(i4);
        o0 = ")";
        ((api.java.lang.StringBuilder) o5).append(o0);
        o0 = ((api.java.lang.StringBuilder) o5).$toString();
        return o0;
    }
}
