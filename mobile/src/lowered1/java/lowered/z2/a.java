package lowered.z2;

/** z2.a */
public final class a {
    /** Ljava/lang/CharSequence; */
    public Object a;
    /** Ljava/lang/CharSequence; */
    public Object b;
    /** Lt7/a; */
    public Object c;
    /** Lt7/a; */
    public Object d;
    /** Lt7/a; */
    public Object e;
    /** Lt7/a; */
    public Object f;
    /** Lt7/a; */
    public Object g;
    /** Lt7/a; */
    public Object h;

    /** <init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        o0 = "snackAction";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "onDismissSwipe";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "onDismiss";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "shouldShowSnack";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        ((api.java.lang.Object) self).$init();
        ((api.z2.a) self).a = arg1;
        ((api.z2.a) self).b = arg2;
        ((api.z2.a) self).c = arg3;
        ((api.z2.a) self).d = arg4;
        ((api.z2.a) self).e = arg5;
        ((api.z2.a) self).f = arg6;
        ((api.z2.a) self).g = arg7;
        ((api.z2.a) self).h = arg8;
        return;
    }

    /** <init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, int arg9, Object arg10) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg9 & 8;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o6 = o1;
                    block = 3; continue;
                case 2:
                    o6 = arg4;
                case 3:
                    i0 = arg9 & 64;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o9 = o1;
                    block = 6; continue;
                case 5:
                    o9 = arg7;
                case 6:
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o7 = arg5;
                    o8 = arg6;
                    o10 = arg8;
                    ((api.z2.a) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10);
                    return;
            }
        }
    }

    /** a()Lt7/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z2.a) self).f;
        return o0;
    }

    /** b()Lt7/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z2.a) self).e;
        return o0;
    }

    /** c()Lt7/a; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z2.a) self).g;
        return o0;
    }

    /** d()Lt7/a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z2.a) self).h;
        return o0;
    }

    /** e()Lt7/a; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z2.a) self).c;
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
                    i1 = (arg1 instanceof api.z2.a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.z2.a.class);
                    o1 = ((api.z2.a) self).a;
                    o3 = ((api.z2.a) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.z2.a) self).b;
                    o3 = ((api.z2.a) arg1).b;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.z2.a) self).c;
                    o3 = ((api.z2.a) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.z2.a) self).d;
                    o3 = ((api.z2.a) arg1).d;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.z2.a) self).e;
                    o3 = ((api.z2.a) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.z2.a) self).f;
                    o3 = ((api.z2.a) arg1).f;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.z2.a) self).g;
                    o3 = ((api.z2.a) arg1).g;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.z2.a) self).h;
                    arg1 = ((api.z2.a) arg1).h;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/CharSequence; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z2.a) self).b;
        return o0;
    }

    /** g()Ljava/lang/CharSequence; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z2.a) self).a;
        return o0;
    }

    /** h()Lt7/a; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z2.a) self).d;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.z2.a) self).a;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.z2.a) self).b;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.z2.a) self).c;
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.z2.a) self).d;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.z2.a) self).e;
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.z2.a) self).f;
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.z2.a) self).g;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.z2.a) self).h;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        o0 = ((api.z2.a) self).a;
        o1 = ((api.z2.a) self).b;
        o2 = ((api.z2.a) self).c;
        o3 = ((api.z2.a) self).d;
        o4 = ((api.z2.a) self).e;
        o5 = ((api.z2.a) self).f;
        o6 = ((api.z2.a) self).g;
        o7 = ((api.z2.a) self).h;
        o8 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o8).$init();
        o9 = "SerialSnackBundle(snackMessage=";
        ((api.java.lang.StringBuilder) o8).append(o9);
        ((api.java.lang.StringBuilder) o8).append$2(o0);
        o0 = ", snackActionText=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o1);
        o0 = ", snackAction=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o2);
        o0 = ", snackMessageAction=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o3);
        o0 = ", onDismissSwipe=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o4);
        o0 = ", onDismiss=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o5);
        o0 = ", onShow=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o6);
        o0 = ", shouldShowSnack=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o7);
        o0 = ")";
        ((api.java.lang.StringBuilder) o8).append(o0);
        o0 = ((api.java.lang.StringBuilder) o8).$toString();
        return o0;
    }
}
