package lowered.m;

/** m.d */
public final class d {
    /** Landroid/content/Context; */
    public Object a;
    /** Lk1/d; */
    public Object b;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object c;
    /** Lm/b; */
    public Object d;
    /** Ly/c; */
    public Object e;
    /** LC/d; */
    public Object f;

    /** <init>(Landroid/content/Context;Lk1/d;Lcom/adguard/android/management/filtering/a;Lm/b;Ly/c;LC/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "updateManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "automationManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "extensionsManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        ((api.java.lang.Object) self).$init();
        ((api.m.d) self).a = arg1;
        ((api.m.d) self).b = arg2;
        ((api.m.d) self).c = arg3;
        ((api.m.d) self).d = arg4;
        ((api.m.d) self).e = arg5;
        ((api.m.d) self).f = arg6;
        arg1 = "update";
        ((api.m.b) arg4).K9(arg1, self);
        return;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m.d) self).b;
                    o1 = "dns-filters";
                    i0 = ((api.M3.c) o0).a(o1);
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.m.d) self).e;
                    i0 = ((api.y.c) o0).i3();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.m.d) self).e;
                    i0 = ((api.y.c) o0).d2();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    o0 = ((api.m.d) self).b;
                    o3 = "filters";
                    i0 = ((api.M3.c) o0).a(o3);
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    o0 = ((api.m.d) self).c;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).f8();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o3 = o2;
                case 9:
                    o0 = ((api.m.d) self).b;
                    o4 = "userscripts";
                    i0 = ((api.M3.c) o0).a(o4);
                    if (i0 == 0) { block = 13; continue; }
                case 10:
                    o0 = ((api.m.d) self).f;
                    i0 = ((api.C.d) o0).V0();
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    o0 = ((api.m.d) self).f;
                    o0 = ((api.C.d) o0).z5();
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o4 = o2;
                case 14:
                    o0 = ((api.m.d) self).b;
                    o5 = "safebrowsing";
                    i0 = ((api.M3.c) o0).a(o5);
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    o0 = ((api.m.d) self).c;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).j3();
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o5 = o2;
                case 18:
                    o0 = ((api.m.d) self).b;
                    o6 = "application";
                    i0 = ((api.M3.c) o0).a(o6);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o2 = o6;
                case 20:
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o2};
                    o0 = api.f7.q.r(o0);
                    o1 = ((api.java.lang.Iterable) o0).iterator();
                case 21:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 23; continue; }
                case 22:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.m.d) self).d(o2);
                    block = 21; continue;
                case 23:
                    i0 = ((api.java.util.List) o0).size();
                    o1 = ((api.m.d) self).a;
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    i0 = api.e.l.W3;
                    block = 26; continue;
                case 25:
                    i0 = api.e.l.N3;
                case 26:
                    o0 = ((api.android.content.Context) o1).getString(i0);
                    o1 = "getString(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    return o0;
            }
        }
    }

    /** d(Ljava/lang/String;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.java.util.concurrent.CountDownLatch.$allocate();
        i1 = 1;
        ((api.java.util.concurrent.CountDownLatch) o0).$init(i1);
        o1 = ((api.m.d) self).b;
        o2 = api.m.d$a.$allocate();
        ((api.m.d$a) o2).$init(o0);
        ((api.M3.c) o1).c(arg1, o2);
        ((api.java.util.concurrent.CountDownLatch) o0).await();
        return;
    }
}
