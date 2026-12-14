package lowered.V2;

/** V2.e$b */
public final class e$b {
    /** LV2/e$e; */
    public Object a;
    /** Ljava/util/HashMap; */
    public Object b;
    /** Ljava/util/HashMap; */
    public Object c;
    /** Ljava/util/HashMap; */
    public Object d;
    /** LV2/e$c; */
    public Object e;
    /** Ljava/util/HashMap; */
    public Object f;
    /** Ljava/util/HashMap; */
    public Object g;
    /** Ljava/util/HashMap; */
    public Object h;
    /** Ljava/util/HashMap; */
    public Object i;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o7 = null;
        long l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L;
        ((api.java.lang.Object) self).$init();
        o7 = api.V2.e$e.$allocate();
        l3 = 0L;
        l5 = 0L;
        l1 = 0L;
        o0 = o7;
        ((api.V2.e$e) o0).$init(l1, l3, l5);
        ((api.V2.e$b) self).a = o7;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.e$b) self).b = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.e$b) self).c = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.e$b) self).d = o0;
        o0 = api.V2.e$c.$allocate();
        l4 = 0L;
        l6 = 0L;
        l2 = 0L;
        o1 = o0;
        ((api.V2.e$c) o1).$init(l2, l4, l6);
        ((api.V2.e$b) self).e = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.e$b) self).f = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.e$b) self).g = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.e$b) self).h = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.e$b) self).i = o0;
        return;
    }

    /** a(Landroid/content/Context;Ljava/lang/String;Lh/d$d;Lcom/adguard/android/storage/DatePeriod;Lz7/k;LV2/e$a;)LV2/e$h; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i3 = 0, i7 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg5;
                    o2 = "context";
                    o3 = arg1;
                    api.kotlin.jvm.internal.p.g(o3, o2);
                    o2 = "packageName";
                    o4 = arg2;
                    api.kotlin.jvm.internal.p.g(o4, o2);
                    o2 = "selectedApp";
                    o5 = arg3;
                    api.kotlin.jvm.internal.p.g(o5, o2);
                    o2 = "selectedDatePeriod";
                    o8 = arg4;
                    api.kotlin.jvm.internal.p.g(o8, o2);
                    o2 = "chartTimeRangeForRequests";
                    api.kotlin.jvm.internal.p.g(o1, o2);
                    o2 = "appManagementSettings";
                    o15 = arg6;
                    api.kotlin.jvm.internal.p.g(o15, o2);
                    o2 = api.V2.e$h.$allocate();
                    o5 = ((api.h.d$d) arg3).a();
                    o6 = ((api.V2.e$b) self).l(arg1, arg2);
                    o9 = ((api.V2.e$b) o0).a;
                    o10 = api.V2.e$f.$allocate();
                    o3 = ((api.V2.e$b) o0).b;
                    o3 = ((api.java.util.HashMap) o3).values();
                    o7 = "<get-values>(...)";
                    api.kotlin.jvm.internal.p.f(o3, o7);
                    o11 = ((api.V2.e$b) o0).c;
                    o11 = ((api.java.util.HashMap) o11).values();
                    api.kotlin.jvm.internal.p.f(o11, o7);
                    o12 = ((api.V2.e$b) o0).d;
                    o12 = ((api.java.util.HashMap) o12).values();
                    api.kotlin.jvm.internal.p.f(o12, o7);
                    ((api.V2.e$f) o10).$init(o3, o11, o12, o1);
                    o11 = ((api.V2.e$b) o0).e;
                    o12 = api.V2.e$d.$allocate();
                    o3 = ((api.V2.e$b) o0).f;
                    o3 = ((api.java.util.HashMap) o3).values();
                    api.kotlin.jvm.internal.p.f(o3, o7);
                    o13 = ((api.V2.e$b) o0).g;
                    o13 = ((api.java.util.HashMap) o13).values();
                    api.kotlin.jvm.internal.p.f(o13, o7);
                    o14 = ((api.V2.e$b) o0).h;
                    o14 = ((api.java.util.HashMap) o14).values();
                    api.kotlin.jvm.internal.p.f(o14, o7);
                    ((api.V2.e$d) o12).$init(o3, o13, o14, o1);
                    o13 = ((api.V2.e$b) self).k();
                    o1 = ((api.V2.e$b) o0).i;
                    i1 = ((api.java.util.HashMap) o1).size();
                    i3 = 3;
                    if (i1 <= i3) { block = 3; continue; }
                case 1:
                    i1 = 1;
                case 2:
                    i14 = i1;
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                    block = 2; continue;
                case 4:
                    i7 = 0;
                    o7 = null;
                    o3 = o2;
                    o4 = arg2;
                    o8 = arg4;
                    o15 = arg6;
                    ((api.V2.e$h) o3).$init(o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, i14, o15);
                    return o2;
            }
        }
    }

    /** b()Ljava/util/HashMap; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.e$b) self).i;
        return o0;
    }

    /** c()LV2/e$c; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.e$b) self).e;
        return o0;
    }

    /** d()LV2/e$e; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.e$b) self).a;
        return o0;
    }

    /** e()Ljava/util/HashMap; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.e$b) self).h;
        return o0;
    }

    /** f()Ljava/util/HashMap; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.e$b) self).f;
        return o0;
    }

    /** g()Ljava/util/HashMap; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.e$b) self).g;
        return o0;
    }

    /** h()Ljava/util/HashMap; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.e$b) self).b;
        return o0;
    }

    /** i()Ljava/util/HashMap; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.e$b) self).c;
        return o0;
    }

    /** j()Ljava/util/HashMap; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.e$b) self).d;
        return o0;
    }

    /** k()Ljava/util/List; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.e$b) self).i;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.Map) o0).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.c1.e.class);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = api.V2.e$b$a.$allocate();
                    ((api.V2.e$b$a) o0).$init();
                    o0 = api.f7.q.S0(o1, o0);
                    i1 = 3;
                    o0 = api.f7.q.U0(o0, i1);
                    return o0;
            }
        }
    }

    /** l(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Integer; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.V2.e.e();
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getPackageManager();
                        i2 = 0;
                        o2 = null;
                        arg1 = ((api.android.content.pm.PackageManager) arg1).getPackageInfo(arg2, i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to get package info for package name: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o0).error(arg2, arg1);
                    arg1 = o1;
                case 4:
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    arg1 = ((api.android.content.pm.PackageInfo) arg1).applicationInfo;
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    iA1 = ((api.android.content.pm.ApplicationInfo) arg1).uid;
                    o1 = api.java.lang.Integer.valueOf(iA1);
                case 8:
                    return o1;
            }
        }
    }
}
