package lowered.b2;

/** b2.t */
public final class t {
    /** Le1/d; */
    public Object a;
    /** Li/d; */
    public Object b;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object c;
    /** LE0/a; */
    public Object d;
    /** Lw/b; */
    public Object e;
    /** Lc4/h; */
    public Object f;
    /** Lc4/h; */
    public Object g;
    /** Ly4/b; */
    public Object h;
    /** Lp2/K; */
    public Object i;

    /** <init>(Le1/d;Li/d;Lcom/adguard/android/management/filtering/a;LE0/a;Lw/b;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "updateManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "applicationUpdateManager";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.t) self).a = arg1;
        ((api.b2.t) self).b = arg2;
        ((api.b2.t) self).c = arg3;
        ((api.b2.t) self).d = arg4;
        ((api.b2.t) self).e = arg5;
        arg1 = api.c4.h.$allocate();
        ((api.c4.h) arg1).$init();
        ((api.b2.t) self).f = arg1;
        arg1 = api.c4.h.$allocate();
        ((api.c4.h) arg1).$init();
        ((api.b2.t) self).g = arg1;
        arg1 = api.y4.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.y4.b) arg1).$init(arg2, iA3, arg2);
        ((api.b2.t) self).h = arg1;
        arg1 = "tv-updates-view-model";
        arg1 = ((api.p2.M) arg6).b(arg1);
        ((api.b2.t) self).i = arg1;
        return;
    }

    /** a(Lb2/t;)Li/d; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.b2.t) arg1).b;
        return arg1;
    }

    /** b(Lb2/t;)Ly4/b; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.b2.t) arg1).h;
        return arg1;
    }

    /** c(Lb2/t;)Lb2/t$a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.b2.t) arg1).k();
        return arg1;
    }

    /** d(Lb2/t;)Lb2/t$b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.b2.t) arg1).l();
        return arg1;
    }

    /** e(Lb2/t;)Lb2/t$c; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.b2.t) arg1).m();
        return arg1;
    }

    /** f(Lb2/t;)Lb2/t$d; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.b2.t) arg1).n();
        return arg1;
    }

    /** g()Lc4/h; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.t) self).g;
        return o0;
    }

    /** h()Lc4/h; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.t) self).f;
        return o0;
    }

    /** i(Landroid/app/Activity;Landroid/net/Uri;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "uri";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.b2.t) self).b;
        ((api.i.d) o0).n2(arg1, arg2);
        return;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.t) self).i;
        o1 = api.b2.t$f.$allocate();
        ((api.b2.t$f) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** k()Lb2/t$a; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        o0 = api.java.util.concurrent.CountDownLatch.$allocate();
        i1 = 1;
        ((api.java.util.concurrent.CountDownLatch) o0).$init(i1);
        o1 = api.kotlin.jvm.internal.F.$allocate();
        ((api.kotlin.jvm.internal.F) o1).$init();
        o2 = ((api.b2.t) self).a;
        o3 = api.b2.t$g.$allocate();
        ((api.b2.t$g) o3).$init(o1, o0);
        o4 = "application";
        ((api.P2.c) o2).c(o4, o3);
        ((api.java.util.concurrent.CountDownLatch) o0).await();
        o0 = ((api.kotlin.jvm.internal.F) o1).e;
        o0 = bridge.Runtime.cast(o0, api.b2.t$a.class);
        return o0;
    }

    /** l()Lb2/t$b; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.concurrent.CountDownLatch.$allocate();
                    i1 = 1;
                    ((api.java.util.concurrent.CountDownLatch) o0).$init(i1);
                    o1 = api.kotlin.jvm.internal.F.$allocate();
                    ((api.kotlin.jvm.internal.F) o1).$init();
                    o2 = ((api.b2.t) self).e;
                    i2 = ((api.w.b) o2).R();
                    if (i2 == 0) { block = 7; continue; }
                case 1:
                    o2 = ((api.b2.t) self).e;
                    o2 = ((api.w.b) o2).M0();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.g1.b.class);
                    o4 = ((api.g1.b) o4).c();
                    i4 = ((api.g1.a) o4).a();
                    if (i4 == 0) { block = 2; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i3 = 0;
                    o3 = null;
                case 6:
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    o2 = api.b2.t$b$a.a;
                    ((api.kotlin.jvm.internal.F) o1).e = o2;
                    ((api.java.util.concurrent.CountDownLatch) o0).countDown();
                case 8:
                    o2 = api.b2.t$b$c.a;
                    ((api.kotlin.jvm.internal.F) o1).e = o2;
                    o2 = ((api.b2.t) self).a;
                    o3 = api.b2.t$h.$allocate();
                    ((api.b2.t$h) o3).$init(o1, o0);
                    o4 = "dns-filters-with-locales";
                    ((api.P2.c) o2).c(o4, o3);
                    ((api.java.util.concurrent.CountDownLatch) o0).await();
                    o0 = ((api.kotlin.jvm.internal.F) o1).e;
                    o0 = bridge.Runtime.cast(o0, api.b2.t$b.class);
                    return o0;
            }
        }
    }

    /** m()Lb2/t$c; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.concurrent.CountDownLatch.$allocate();
                    i1 = 1;
                    ((api.java.util.concurrent.CountDownLatch) o0).$init(i1);
                    o1 = api.kotlin.jvm.internal.F.$allocate();
                    ((api.kotlin.jvm.internal.F) o1).$init();
                    o2 = ((api.b2.t) self).c;
                    i2 = ((api.com.adguard.android.management.filtering.a) o2).p1();
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    o2 = api.b2.t$c$b.a;
                    ((api.kotlin.jvm.internal.F) o1).e = o2;
                    ((api.java.util.concurrent.CountDownLatch) o0).countDown();
                case 2:
                    o2 = api.b2.t$c$c.a;
                    ((api.kotlin.jvm.internal.F) o1).e = o2;
                    o2 = ((api.b2.t) self).a;
                    o3 = api.b2.t$i.$allocate();
                    ((api.b2.t$i) o3).$init(o1, o0);
                    o4 = "filters-with-locales";
                    ((api.P2.c) o2).c(o4, o3);
                    ((api.java.util.concurrent.CountDownLatch) o0).await();
                    o0 = ((api.kotlin.jvm.internal.F) o1).e;
                    o0 = bridge.Runtime.cast(o0, api.b2.t$c.class);
                    return o0;
            }
        }
    }

    /** n()Lb2/t$d; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.concurrent.CountDownLatch.$allocate();
                    i1 = 1;
                    ((api.java.util.concurrent.CountDownLatch) o0).$init(i1);
                    o1 = api.kotlin.jvm.internal.F.$allocate();
                    ((api.kotlin.jvm.internal.F) o1).$init();
                    o2 = ((api.b2.t) self).d;
                    i3 = 0;
                    o3 = null;
                    i4 = 3;
                    o2 = api.E0.a$b.a(o2, o3, o3, i4, o3);
                    i2 = api.G0.a.a(o2);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.b2.t) self).c;
                    i2 = ((api.com.adguard.android.management.filtering.a) o2).m0();
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    o2 = api.b2.t$d$c.a;
                    ((api.kotlin.jvm.internal.F) o1).e = o2;
                    ((api.java.util.concurrent.CountDownLatch) o0).countDown();
                case 3:
                    o2 = ((api.b2.t) self).a;
                    o3 = api.b2.t$j.$allocate();
                    ((api.b2.t$j) o3).$init(o1, o0);
                    o4 = "safebrowsing";
                    ((api.P2.c) o2).c(o4, o3);
                    ((api.java.util.concurrent.CountDownLatch) o0).await();
                    o0 = ((api.kotlin.jvm.internal.F) o1).e;
                    o0 = bridge.Runtime.cast(o0, api.b2.t$d.class);
                    return o0;
            }
        }
    }

    /** o(Ljava/lang/String;Ljava/lang/String;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.b2.t) self).i;
        o1 = api.b2.t$k.$allocate();
        ((api.b2.t$k) o1).$init(self, arg1, arg2);
        ((api.p2.O) o0).a(o1);
        return;
    }
}
