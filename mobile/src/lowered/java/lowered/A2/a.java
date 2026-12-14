package lowered.A2;

/** A2.a */
public final class a {
    /** Ljava/lang/CharSequence; */
    public Object a;
    /** Ljava/lang/CharSequence; */
    public Object b;
    /** Lkotlin/jvm/functions/Function1; */
    public Object c;
    /** Lkotlin/jvm/functions/Function1; */
    public Object d;
    /** Lt7/a; */
    public Object e;
    /** Lt7/a; */
    public Object f;
    /** Lt7/a; */
    public Object g;
    public int h;
    public boolean i;
    public int j;

    /** <init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Lt7/a;IZI)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, int arg9, int arg10) throws Throwable {
        Object o0 = null;
        o0 = "snackActionWithView";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "transitiveRestriction";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        ((api.java.lang.Object) self).$init();
        ((api.A2.a) self).a = arg1;
        ((api.A2.a) self).b = arg2;
        ((api.A2.a) self).c = arg3;
        ((api.A2.a) self).d = arg4;
        ((api.A2.a) self).e = arg5;
        ((api.A2.a) self).f = arg6;
        ((api.A2.a) self).g = arg7;
        ((api.A2.a) self).h = arg8;
        ((api.A2.a) self).i = arg9;
        ((api.A2.a) self).j = arg10;
        return;
    }

    /** <init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, int arg9, int arg10, int arg11, Object arg12) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg11;
                    i1 = i0 & 32;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o9 = o2;
                    block = 3; continue;
                case 2:
                    o9 = arg6;
                case 3:
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o10 = o2;
                    block = 6; continue;
                case 5:
                    o10 = arg7;
                case 6:
                    i1 = i0 & 128;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i11 = i2;
                    block = 9; continue;
                case 8:
                    i11 = arg8;
                case 9:
                    i1 = i0 & 256;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    i12 = i2;
                    block = 12; continue;
                case 11:
                    i12 = arg9;
                case 12:
                    i0 = i0 & 512;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    i0 = -2;
                    i13 = i0;
                    block = 15; continue;
                case 14:
                    i13 = arg10;
                case 15:
                    o3 = self;
                    o4 = arg1;
                    o5 = arg2;
                    o6 = arg3;
                    o7 = arg4;
                    o8 = arg5;
                    ((api.A2.a) o3).$init(o4, o5, o6, o7, o8, o9, o10, i11, i12, i13);
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZI)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, int arg9, int arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i10 = 0, i11 = 0, i12 = 0;
        o0 = arg4;
        o1 = "snackAction";
        api.kotlin.jvm.internal.p.g(o0, o1);
        o1 = "transitiveRestriction";
        o7 = arg5;
        api.kotlin.jvm.internal.p.g(o7, o1);
        o5 = api.A2.a$a.$allocate();
        o1 = arg3;
        ((api.A2.a$a) o5).$init(o1);
        o6 = api.A2.a$b.$allocate();
        ((api.A2.a$b) o6).$init(o0);
        o2 = self;
        o3 = arg1;
        o4 = arg2;
        o8 = arg6;
        o9 = arg7;
        i10 = arg8;
        i11 = arg9;
        i12 = arg10;
        ((api.A2.a) o2).$init(o3, o4, o5, o6, o7, o8, o9, i10, i11, i12);
        return;
    }

    /** <init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, int arg9, int arg10, int arg11, Object arg12) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg11;
                    i1 = i0 & 32;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o9 = o2;
                    block = 3; continue;
                case 2:
                    o9 = arg6;
                case 3:
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o10 = o2;
                    block = 6; continue;
                case 5:
                    o10 = arg7;
                case 6:
                    i1 = i0 & 128;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i11 = i2;
                    block = 9; continue;
                case 8:
                    i11 = arg8;
                case 9:
                    i1 = i0 & 256;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    i12 = i2;
                    block = 12; continue;
                case 11:
                    i12 = arg9;
                case 12:
                    i0 = i0 & 512;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    i0 = -2;
                    i13 = i0;
                    block = 15; continue;
                case 14:
                    i13 = arg10;
                case 15:
                    o3 = self;
                    o4 = arg1;
                    o5 = arg2;
                    o6 = arg3;
                    o7 = arg4;
                    o8 = arg5;
                    ((api.A2.a) o3).$init$2(o4, o5, o6, o7, o8, o9, o10, i11, i12, i13);
                    return;
            }
        }
    }

    /** a()I */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A2.a) self).j;
        return i0;
    }

    /** b()Lt7/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A2.a) self).f;
        return o0;
    }

    /** c()Lt7/a; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A2.a) self).g;
        return o0;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A2.a) self).i;
        return i0;
    }

    /** e()Ljava/lang/CharSequence; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A2.a) self).b;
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
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o2 = api.A2.a.class;
                    i1 = api.kotlin.jvm.internal.p.b(o2, o1);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    return i2;
                case 7:
                    o1 = "null cannot be cast to non-null type com.adguard.android.ui.support.transitive_warning.TransitiveWarningBundle";
                    api.kotlin.jvm.internal.p.e(arg1, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.A2.a.class);
                    o1 = ((api.A2.a) self).a;
                    o3 = ((api.A2.a) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 == 0) { block = 10; continue; }
                case 8:
                    o1 = ((api.A2.a) self).b;
                    arg1 = ((api.A2.a) arg1).b;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    return i0;
                case 10:
                    return i2;
            }
        }
    }

    /** f()Lkotlin/jvm/functions/Function1; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A2.a) self).d;
        return o0;
    }

    /** g()Lkotlin/jvm/functions/Function1; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A2.a) self).c;
        return o0;
    }

    /** h()Ljava/lang/CharSequence; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A2.a) self).a;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A2.a) self).a;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.A2.a) self).b;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 5:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()I */
    public static int i(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A2.a) self).h;
        return i0;
    }

    /** j()Lt7/a; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A2.a) self).e;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o10 = null, o11 = null;
        int i7 = 0, i8 = 0, i9 = 0;
        o0 = ((api.A2.a) self).a;
        o1 = ((api.A2.a) self).b;
        o2 = ((api.A2.a) self).c;
        o3 = ((api.A2.a) self).d;
        o4 = ((api.A2.a) self).e;
        o5 = ((api.A2.a) self).f;
        o6 = ((api.A2.a) self).g;
        i7 = ((api.A2.a) self).h;
        i8 = ((api.A2.a) self).i;
        i9 = ((api.A2.a) self).j;
        o10 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o10).$init();
        o11 = "TransitiveWarningBundle(snackMessage=";
        ((api.java.lang.StringBuilder) o10).append(o11);
        ((api.java.lang.StringBuilder) o10).append$2(o0);
        o0 = ", snackActionText=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o1);
        o0 = ", snackButtonActionWithView=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o2);
        o0 = ", snackActionWithView=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o3);
        o0 = ", transitiveRestriction=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o4);
        o0 = ", onClose=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o5);
        o0 = ", onShow=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o6);
        o0 = ", startIcon=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(i7);
        o0 = ", showSnackOnlyOnce=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(i8);
        o0 = ", duration=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(i9);
        o0 = ")";
        ((api.java.lang.StringBuilder) o10).append(o0);
        o0 = ((api.java.lang.StringBuilder) o10).$toString();
        return o0;
    }
}
