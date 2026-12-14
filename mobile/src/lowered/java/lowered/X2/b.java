package lowered.X2;

/** X2.b */
public final class b {
    /** LD1/h; */
    public Object a;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object b;
    /** Ly/c; */
    public Object c;
    /** LI0/d; */
    public Object d;
    /** Lw3/f; */
    public Object e;
    /** LY0/c; */
    public Object f;
    /** Lm3/e; */
    public Object g;
    /** Lg5/l; */
    public Object h;
    /** LX2/a; */
    public Object i;
    /** Lm3/L; */
    public Object j;
    /** Ljava/util/ArrayList; */
    public Object k;

    /** <init>(LD1/h;Lcom/adguard/android/management/filtering/a;Ly/c;LI0/d;Lw3/f;LY0/c;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        int iA4 = 0, iA5 = 0, iA6 = 0;
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.X2.b) self).a = arg1;
        ((api.X2.b) self).b = arg2;
        ((api.X2.b) self).c = arg3;
        ((api.X2.b) self).d = arg4;
        ((api.X2.b) self).e = arg5;
        ((api.X2.b) self).f = arg6;
        ((api.X2.b) self).g = arg7;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.X2.b) self).h = arg1;
        arg1 = "user-rules-editor-view-model";
        arg1 = ((api.m3.N) arg8).b(arg1);
        ((api.X2.b) self).j = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.X2.b) self).k = arg1;
        arg8 = api.X2.b$a.$allocate();
        ((api.X2.b$a) arg8).$init(self);
        arg2 = api.w3.e.class;
        arg3 = api.kotlin.jvm.internal.H.b(arg2);
        iA4 = 0;
        arg4 = null;
        iA5 = 0;
        arg5 = null;
        iA6 = 1;
        arg2 = arg7;
        arg7 = arg8;
        arg2 = ((api.m3.e) arg2).b(arg3, iA4, iA5, iA6, arg7);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }

    /** a(LX2/b;)Ly/c; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.X2.b) arg1).c;
        return arg1;
    }

    /** b(LX2/b;)Lcom/adguard/android/management/filtering/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.X2.b) arg1).b;
        return arg1;
    }

    /** c(LX2/b;)LX2/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.X2.b) arg1).i;
        return arg1;
    }

    /** d(LX2/b;Ljava/lang/String;)Z */
    public static int d(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.X2.b) arg1).h(arg2);
        return iA0;
    }

    /** e(LX2/b;Lw3/e;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.X2.b) arg1).i(arg2);
        return;
    }

    /** f(LX2/b;LX2/a;Lw3/c;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.X2.b) arg1).k(arg2, arg3);
        return;
    }

    /** h(Ljava/lang/String;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        i0 = 2;
        i1 = 0;
        o1 = null;
        o2 = "!";
        i3 = 0;
        o3 = null;
        iA1 = api.N8.o.K(arg1, o2, i3, i0, o1);
        return iA1;
    }

    /** i(Lw3/e;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.b) self).j;
        o1 = api.X2.b$d.$allocate();
        ((api.X2.b$d) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** l(LX2/b;LX2/a;Lw3/c;ILjava/lang/Object;)V */
    public static void l(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    ((api.X2.b) arg1).k(arg2, arg3);
                    return;
            }
        }
    }

    /** g()Lg5/l; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X2.b) self).h;
        return o0;
    }

    /** j(LX2/a;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.X2.b) self).j;
        o1 = api.X2.b$e.$allocate();
        ((api.X2.b$e) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** k(LX2/a;Lw3/c;)V */
    public static void k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.X2.b) self).i = arg1;
                    o0 = api.X2.b$c.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 26; continue; }
                case 1:
                    i1 = 2;
                    if (iA1 != i1) { block = 25; continue; }
                case 2:
                    arg1 = ((api.X2.b) self).d;
                    arg1 = ((api.I0.d) arg1).h5();
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 7; continue; }
                case 3:
                    arg1 = ((api.I0.c) arg1).h();
                    if (arg1 == null) { block = 7; continue; }
                case 4:
                    iA1 = ((api.I0.c$a) arg1).e();
                    if (iA1 != i0) { block = 7; continue; }
                case 5:
                    arg1 = ((api.X2.b) self).d;
                    iA1 = ((api.I0.d) arg1).f0();
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    iA1 = i0;
                    block = 8; continue;
                case 7:
                    iA1 = i1;
                case 8:
                    o2 = ((api.X2.b) self).f;
                    o2 = ((api.Y0.c) o2).w3();
                    o3 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (o2 != o3) { block = 10; continue; }
                case 9:
                    i2 = i0;
                    block = 11; continue;
                case 10:
                    i2 = i1;
                case 11:
                    o3 = ((api.X2.b) self).c;
                    i3 = ((api.y.c) o3).d2();
                    if (arg2 != null) { block = 13; continue; }
                case 12:
                    arg2 = ((api.X2.b) self).e;
                    i4 = 0;
                    o4 = null;
                    arg2 = api.w3.f$a.a(arg2, i1, i0, o4);
                case 13:
                    i4 = (arg2 instanceof api.w3.c$c ? 1 : 0);
                    if (i4 == 0) { block = 15; continue; }
                case 14:
                    iA2 = i1;
                    block = 17; continue;
                case 15:
                    iA2 = (arg2 instanceof api.w3.c$b ? 1 : 0);
                    if (iA2 == 0) { block = 24; continue; }
                case 16:
                    iA2 = i0;
                case 17:
                    o11 = api.X2.b$b.$allocate();
                    i5 = api.e.l.B5;
                    i6 = api.e.l.A5;
                    o4 = ((api.X2.b) self).a;
                    o7 = ((api.D1.h) o4).T();
                    o4 = ((api.X2.b) self).c;
                    o8 = ((api.y.c) o4).a();
                    o9 = api.X2.b$g.$allocate();
                    ((api.X2.b$g) o9).$init(self);
                    if (iA1 != 0) { block = 22; continue; }
                case 18:
                    if (i2 != 0) { block = 22; continue; }
                case 19:
                    if (iA2 != 0) { block = 22; continue; }
                case 20:
                    if (i3 == 0) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    i0 = i1;
                case 23:
                    o10 = api.X4.b.j(i0);
                    o4 = o11;
                    ((api.X2.b$b) o4).$init(i5, i6, o7, o8, o9, o10);
                    block = 27; continue;
                case 24:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 25:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 26:
                    arg1 = ((api.X2.b) self).b;
                    iA1 = ((api.com.adguard.android.management.filtering.a) arg1).d();
                    o11 = api.X2.b$b.$allocate();
                    i1 = api.e.l.wF;
                    i2 = api.e.l.vF;
                    arg2 = ((api.X2.b) self).a;
                    o3 = ((api.D1.h) arg2).c();
                    arg2 = ((api.X2.b) self).b;
                    o4 = ((api.com.adguard.android.management.filtering.a) arg2).a();
                    o5 = api.X2.b$f.$allocate();
                    ((api.X2.b$f) o5).$init(self);
                    o6 = api.X4.b.j(iA1);
                    o0 = o11;
                    ((api.X2.b$b) o0).$init(i1, i2, o3, o4, o5, o6);
                case 27:
                    arg1 = ((api.X2.b) self).h;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o11);
                    return;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.X2.b) self).g;
        o1 = ((api.X2.b) self).k;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        return;
    }
}
