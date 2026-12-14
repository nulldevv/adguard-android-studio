package lowered.s1;

/** s1.d */
public final class d {
    public String a;
    public String b;
    public String c;
    /** Landroid/graphics/drawable/Drawable; */
    public Object d;
    /** Lv2/k; */
    public Object e;
    public boolean f;
    public boolean g;
    /** LH0/a; */
    public Object h;
    /** Ljava/lang/Integer; */
    public Object i;
    public boolean j;

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lv2/k;ZZLH0/a;Ljava/lang/Integer;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, Object arg8, Object arg9, int arg10) throws Throwable {
        Object o0 = null;
        o0 = "sessionId";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "url";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.s1.d) self).a = arg1;
        ((api.s1.d) self).b = arg2;
        ((api.s1.d) self).c = arg3;
        ((api.s1.d) self).d = arg4;
        ((api.s1.d) self).e = arg5;
        ((api.s1.d) self).f = arg6;
        ((api.s1.d) self).g = arg7;
        ((api.s1.d) self).h = arg8;
        ((api.s1.d) self).i = arg9;
        ((api.s1.d) self).j = arg10;
        return;
    }

    /** a()Ljava/lang/Integer; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s1.d) self).i;
        return o0;
    }

    /** b()LH0/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s1.d) self).h;
        return o0;
    }

    /** c()Lv2/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s1.d) self).e;
        return o0;
    }

    /** d()Landroid/graphics/drawable/Drawable; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s1.d) self).d;
        return o0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s1.d) self).f;
        return i0;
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
                    i1 = (arg1 instanceof api.s1.d ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.s1.d.class);
                    o1 = ((api.s1.d) self).a;
                    o3 = ((api.s1.d) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.s1.d) self).b;
                    o3 = ((api.s1.d) arg1).b;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.s1.d) self).c;
                    o3 = ((api.s1.d) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.s1.d) self).d;
                    o3 = ((api.s1.d) arg1).d;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.s1.d) self).e;
                    o3 = ((api.s1.d) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.s1.d) self).f;
                    i3 = ((api.s1.d) arg1).f;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.s1.d) self).g;
                    i3 = ((api.s1.d) arg1).g;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.s1.d) self).h;
                    o3 = ((api.s1.d) arg1).h;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.s1.d) self).i;
                    o3 = ((api.s1.d) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    i1 = ((api.s1.d) self).j;
                    iA1 = ((api.s1.d) arg1).j;
                    if (i1 == iA1) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    return i0;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s1.d) self).j;
        return i0;
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s1.d) self).a;
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s1.d) self).c;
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
                    o0 = ((api.s1.d) self).a;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.s1.d) self).b;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.s1.d) self).c;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.s1.d) self).d;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.s1.d) self).e;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = i2;
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.s1.d) self).f;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.s1.d) self).g;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.s1.d) self).h;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    i1 = i2;
                    block = 12; continue;
                case 11:
                    i1 = ((api.H0.a) o1).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.s1.d) self).i;
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i1 = ((api.s1.d) self).j;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Ljava/lang/String; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s1.d) self).b;
        return o0;
    }

    /** j(Ljava/lang/Integer;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        ((api.s1.d) self).i = arg1;
        return;
    }

    /** k(LH0/a;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        ((api.s1.d) self).h = arg1;
        return;
    }

    /** l(Lv2/k;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        ((api.s1.d) self).e = arg1;
        return;
    }

    /** m(Landroid/graphics/drawable/Drawable;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        ((api.s1.d) self).d = arg1;
        return;
    }

    /** n(Z)V */
    public static void n(Object self, int arg1) throws Throwable {
        ((api.s1.d) self).j = arg1;
        return;
    }

    /** o(Ljava/lang/String;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        ((api.s1.d) self).c = arg1;
        return;
    }

    /** p(Ljava/lang/String;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.s1.d) self).b = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o10 = null, o11 = null;
        int i5 = 0, i6 = 0, i9 = 0;
        o0 = ((api.s1.d) self).a;
        o1 = ((api.s1.d) self).b;
        o2 = ((api.s1.d) self).c;
        o3 = ((api.s1.d) self).d;
        o4 = ((api.s1.d) self).e;
        i5 = ((api.s1.d) self).f;
        i6 = ((api.s1.d) self).g;
        o7 = ((api.s1.d) self).h;
        o8 = ((api.s1.d) self).i;
        i9 = ((api.s1.d) self).j;
        o10 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o10).$init();
        o11 = "Tab(sessionId=";
        ((api.java.lang.StringBuilder) o10).append(o11);
        ((api.java.lang.StringBuilder) o10).append(o0);
        o0 = ", url=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(o1);
        o0 = ", title=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(o2);
        o0 = ", icon=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o3);
        o0 = ", filteringState=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o4);
        o0 = ", keepEnabled=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(i5);
        o0 = ", sitePermissionExist=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(i6);
        o0 = ", certInfo=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o7);
        o0 = ", blockedCount=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o8);
        o0 = ", pendingDelete=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(i9);
        o0 = ")";
        ((api.java.lang.StringBuilder) o10).append(o0);
        o0 = ((api.java.lang.StringBuilder) o10).$toString();
        return o0;
    }
}
