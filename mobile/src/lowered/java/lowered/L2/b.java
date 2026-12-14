package lowered.L2;

/** L2.b */
public final class b {
    /** Ly/c; */
    public Object a;
    /** Lw3/f; */
    public Object b;
    /** LY0/c; */
    public Object c;
    /** Lm3/e; */
    public Object d;
    /** Lg5/l; */
    public Object e;
    /** LC5/b; */
    public Object f;
    /** Lm3/L; */
    public Object g;
    /** Ljava/util/ArrayList; */
    public Object h;

    /** <init>(Ly/c;Lw3/f;LY0/c;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA3 = 0;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.L2.b) self).a = arg1;
        ((api.L2.b) self).b = arg2;
        ((api.L2.b) self).c = arg3;
        ((api.L2.b) self).d = arg4;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.L2.b) self).e = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.L2.b) self).f = arg1;
        arg1 = "dns-custom-server-details-vm";
        arg1 = ((api.m3.N) arg5).b(arg1);
        ((api.L2.b) self).g = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.L2.b) self).h = arg1;
        o5 = api.L2.b$a.$allocate();
        ((api.L2.b$a) o5).$init(self);
        arg2 = api.w3.e.class;
        o1 = api.kotlin.jvm.internal.H.b(arg2);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = arg4;
        arg2 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }

    /** a(LL2/b;)LC5/b; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.L2.b) arg1).f;
        return arg1;
    }

    /** b(LL2/b;)Ly/c; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.L2.b) arg1).a;
        return arg1;
    }

    /** c(LL2/b;Lw3/e;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.L2.b) arg1).f(arg2);
        return;
    }

    /** f(Lw3/e;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.b) self).g;
        o1 = api.L2.b$d.$allocate();
        ((api.L2.b$d) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** i(LL2/b;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lw3/c;ILjava/lang/Object;)V */
    public static void i(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg2 = o0;
                case 2:
                    iA6 = arg6 & 2;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = o0;
                case 4:
                    iA6 = arg6 & 4;
                    if (iA6 == 0) { block = 6; continue; }
                case 5:
                    arg4 = o0;
                case 6:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 8; continue; }
                case 7:
                    arg5 = o0;
                case 8:
                    ((api.L2.b) arg1).h(arg2, arg3, arg4, arg5);
                    return;
            }
        }
    }

    /** d(LI3/b;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "server";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.L2.b) self).g;
        o1 = api.L2.b$c.$allocate();
        ((api.L2.b$c) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** e()Lg5/l; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L2.b) self).e;
        return o0;
    }

    /** g(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V */
    public static void g(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.b) self).g;
        o1 = api.L2.b$e.$allocate();
        ((api.L2.b$e) o1).$init(self, arg1, arg2, arg3);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** h(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lw3/c;)V */
    public static void h(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L2.b) self).c;
                    o0 = ((api.Y0.c) o0).w3();
                    o1 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i9 = i3;
                    block = 3; continue;
                case 2:
                    i9 = i2;
                case 3:
                    o0 = ((api.L2.b) self).a;
                    i8 = ((api.y.c) o0).d2();
                    i0 = 0;
                    o0 = null;
                    if (arg4 != null) { block = 5; continue; }
                case 4:
                    arg4 = ((api.L2.b) self).b;
                    arg4 = api.w3.f$a.a(arg4, i2, i3, o0);
                case 5:
                    i1 = (arg4 instanceof api.w3.c$c ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    i10 = i2;
                    block = 9; continue;
                case 7:
                    iA4 = (arg4 instanceof api.w3.c$b ? 1 : 0);
                    if (iA4 == 0) { block = 17; continue; }
                case 8:
                    i10 = i3;
                case 9:
                    if (arg1 == null) { block = 12; continue; }
                case 10:
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    arg4 = ((api.L2.b) self).a;
                    arg1 = ((api.y.c) arg4).R3(iA1);
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    arg2 = api.L2.b$b$b.$allocate();
                    ((api.L2.b$b$b) arg2).$init(arg1, i8, i9, i10);
                    block = 16; continue;
                case 12:
                    if (arg3 == null) { block = 14; continue; }
                case 13:
                    arg1 = api.f7.q.e(arg3);
                    o7 = arg1;
                    block = 15; continue;
                case 14:
                    o7 = o0;
                case 15:
                    arg1 = api.L2.b$b$a.$allocate();
                    i5 = 0;
                    o5 = null;
                    o4 = arg1;
                    o6 = arg2;
                    ((api.L2.b$b$a) o4).$init(i5, o6, o7, i8, i9, i10);
                    arg2 = arg1;
                case 16:
                    arg1 = ((api.L2.b) self).f;
                    ((api.C5.b) arg1).e(arg2);
                    arg1 = ((api.L2.b) self).e;
                    arg2 = ((api.L2.b) self).f;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(arg2);
                    return;
                case 17:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** j(I)V */
    public static void j(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.L2.b) self).g;
        o1 = api.L2.b$f.$allocate();
        ((api.L2.b$f) o1).$init(self, arg1);
        oA1 = api.m3.Q.a(o0, o1);
        ((api.m3.s) oA1).c();
        return;
    }

    /** k(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V */
    public static void k(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.b) self).g;
        o1 = api.L2.b$g.$allocate();
        ((api.L2.b$g) o1).$init(self, arg1, arg2, arg3);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.L2.b) self).d;
        o1 = ((api.L2.b) self).h;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        return;
    }
}
