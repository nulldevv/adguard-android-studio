package lowered.P2;

/** P2.c */
public final class c {
    /** Ly/c; */
    public Object a;
    /** Lw3/f; */
    public Object b;
    /** LY0/c; */
    public Object c;
    /** Lm3/e; */
    public Object d;
    /** LH3/g; */
    public Object e;
    /** Lg5/l; */
    public Object f;
    /** Lg5/l; */
    public Object g;
    /** LC5/b; */
    public Object h;
    /** LC5/b; */
    public Object i;
    /** Lm3/L; */
    public Object j;
    /** Ljava/util/ArrayList; */
    public Object k;

    /** <init>(Ly/c;Lw3/f;LY0/c;Lm3/e;LH3/g;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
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
        o0 = "dnsValidator";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.P2.c) self).a = arg1;
        ((api.P2.c) self).b = arg2;
        ((api.P2.c) self).c = arg3;
        ((api.P2.c) self).d = arg4;
        ((api.P2.c) self).e = arg5;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.P2.c) self).f = arg1;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.P2.c) self).g = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.P2.c) self).h = arg1;
        arg1 = api.C5.b.$allocate();
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.P2.c) self).i = arg1;
        arg1 = "low-level-settings-fallback-upstreams";
        arg1 = ((api.m3.N) arg6).b(arg1);
        ((api.P2.c) self).j = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.P2.c) self).k = arg1;
        o5 = api.P2.c$a.$allocate();
        ((api.P2.c$a) o5).$init(self);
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

    /** a(LP2/c;)Ly/c; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.P2.c) arg1).a;
        return arg1;
    }

    /** b(LP2/c;)LH3/g; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.P2.c) arg1).e;
        return arg1;
    }

    /** c(LP2/c;)LC5/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.P2.c) arg1).i;
        return arg1;
    }

    /** d(LP2/c;Lw3/e;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.P2.c) arg1).j(arg2);
        return;
    }

    /** e(LP2/c;Ljava/lang/String;)Ljava/util/List; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.P2.c) arg1).k(arg2);
        return arg1;
    }

    /** f(LP2/c;Lw3/c;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.P2.c) arg1).m(arg2);
        return;
    }

    /** j(Lw3/e;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.P2.c) self).j;
        o1 = api.P2.c$e.$allocate();
        ((api.P2.c$e) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** m(Lw3/c;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o10 = null;
        int i0 = 0, i2 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P2.c) self).c;
                    o0 = ((api.Y0.c) o0).w3();
                    o1 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i8 = i3;
                    block = 3; continue;
                case 2:
                    i8 = i2;
                case 3:
                    o0 = ((api.P2.c) self).a;
                    i7 = ((api.y.c) o0).d2();
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.P2.c) self).b;
                    i0 = 0;
                    o0 = null;
                    arg1 = api.w3.f$a.a(arg1, i2, i3, o0);
                case 5:
                    i0 = (arg1 instanceof api.w3.c$c ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    i9 = i2;
                    block = 9; continue;
                case 7:
                    iA1 = (arg1 instanceof api.w3.c$b ? 1 : 0);
                    if (iA1 == 0) { block = 14; continue; }
                case 8:
                    i9 = i3;
                case 9:
                    arg1 = api.P2.c$b.$allocate();
                    o0 = ((api.P2.c) self).a;
                    o5 = ((api.y.c) o0).X1();
                    o0 = ((api.P2.c) self).a;
                    o6 = ((api.y.c) o0).J0();
                    if (i7 == 0) { block = 13; continue; }
                case 10:
                    if (i9 != 0) { block = 13; continue; }
                case 11:
                    if (i8 != 0) { block = 13; continue; }
                case 12:
                    i2 = i3;
                case 13:
                    o10 = api.X4.b.j(i2);
                    o4 = arg1;
                    ((api.P2.c$b) o4).$init(o5, o6, i7, i8, i9, o10);
                    o0 = ((api.P2.c) self).h;
                    ((api.C5.b) o0).e(arg1);
                    arg1 = ((api.P2.c) self).f;
                    o0 = ((api.P2.c) self).h;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                    return;
                case 14:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** n(LP2/c;Lw3/c;ILjava/lang/Object;)V */
    public static void n(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    ((api.P2.c) arg1).m(arg2);
                    return;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.P2.c) self).j;
        o1 = api.P2.c$d.$allocate();
        ((api.P2.c$d) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** h()Lg5/l; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P2.c) self).f;
        return o0;
    }

    /** i()Lg5/l; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P2.c) self).g;
        return o0;
    }

    /** k(Ljava/lang/String;)Ljava/util/List; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\n";
                    o2 = new api.java.lang.String[] {(api.java.lang.String) o0};
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    arg1 = api.N8.o.D0(o1, o2, i3, i4, i5, o6);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i2 = api.N8.o.y(o2);
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.P2.c) self).j;
        o1 = api.P2.c$f.$allocate();
        ((api.P2.c$f) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** o(Ljava/lang/String;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.P2.c) self).j;
        o1 = api.P2.c$g.$allocate();
        ((api.P2.c$g) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.P2.c) self).d;
        o1 = ((api.P2.c) self).k;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** p(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "dnsFallbackUpstreamsType";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.P2.c) self).j;
        o1 = api.P2.c$h.$allocate();
        ((api.P2.c$h) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** q(Ljava/lang/String;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.P2.c) self).j;
        o1 = api.P2.c$i.$allocate();
        ((api.P2.c$i) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
