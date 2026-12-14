package lowered.V2;

/** V2.n$a */
public final class n$a {
    /** LV2/n$d; */
    public Object a;
    /** Ljava/util/HashMap; */
    public Object b;
    /** Ljava/util/HashMap; */
    public Object c;
    /** Ljava/util/HashMap; */
    public Object d;
    /** LV2/n$b; */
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
        o7 = api.V2.n$d.$allocate();
        l3 = 0L;
        l5 = 0L;
        l1 = 0L;
        o0 = o7;
        ((api.V2.n$d) o0).$init(l1, l3, l5);
        ((api.V2.n$a) self).a = o7;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.n$a) self).b = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.n$a) self).c = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.n$a) self).d = o0;
        o0 = api.V2.n$b.$allocate();
        l4 = 0L;
        l6 = 0L;
        l2 = 0L;
        o1 = o0;
        ((api.V2.n$b) o1).$init(l2, l4, l6);
        ((api.V2.n$a) self).e = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.n$a) self).f = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.n$a) self).g = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.n$a) self).h = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.V2.n$a) self).i = o0;
        return;
    }

    /** a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/storage/DatePeriod;Lz7/k;)LV2/n$f; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i3 = 0, i10 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg5;
                    o2 = "companyName";
                    o4 = arg1;
                    api.kotlin.jvm.internal.p.g(o4, o2);
                    o2 = "domain";
                    o5 = arg2;
                    api.kotlin.jvm.internal.p.g(o5, o2);
                    o2 = "subdomain";
                    o6 = arg3;
                    api.kotlin.jvm.internal.p.g(o6, o2);
                    o2 = "selectedDatePeriod";
                    o7 = arg4;
                    api.kotlin.jvm.internal.p.g(o7, o2);
                    o2 = "chartTimeRangeForRequests";
                    api.kotlin.jvm.internal.p.g(o1, o2);
                    o2 = api.V2.n$f.$allocate();
                    o8 = ((api.V2.n$a) o0).a;
                    o9 = api.V2.n$e.$allocate();
                    o3 = ((api.V2.n$a) o0).b;
                    o3 = ((api.java.util.HashMap) o3).values();
                    o10 = "<get-values>(...)";
                    api.kotlin.jvm.internal.p.f(o3, o10);
                    o11 = ((api.V2.n$a) o0).c;
                    o11 = ((api.java.util.HashMap) o11).values();
                    api.kotlin.jvm.internal.p.f(o11, o10);
                    o12 = ((api.V2.n$a) o0).d;
                    o12 = ((api.java.util.HashMap) o12).values();
                    api.kotlin.jvm.internal.p.f(o12, o10);
                    ((api.V2.n$e) o9).$init(o3, o11, o12, o1);
                    o11 = ((api.V2.n$a) o0).e;
                    o12 = api.V2.n$c.$allocate();
                    o3 = ((api.V2.n$a) o0).f;
                    o3 = ((api.java.util.HashMap) o3).values();
                    api.kotlin.jvm.internal.p.f(o3, o10);
                    o13 = ((api.V2.n$a) o0).g;
                    o13 = ((api.java.util.HashMap) o13).values();
                    api.kotlin.jvm.internal.p.f(o13, o10);
                    o14 = ((api.V2.n$a) o0).h;
                    o14 = ((api.java.util.HashMap) o14).values();
                    api.kotlin.jvm.internal.p.f(o14, o10);
                    ((api.V2.n$c) o12).$init(o3, o13, o14, o1);
                    o1 = ((api.V2.n$a) self).b();
                    o3 = ((api.V2.n$a) o0).i;
                    i3 = ((api.java.util.HashMap) o3).size();
                    i10 = 3;
                    if (i3 <= i10) { block = 3; continue; }
                case 1:
                    i3 = 1;
                case 2:
                    i13 = i3;
                    block = 4; continue;
                case 3:
                    i3 = 0;
                    o3 = null;
                    block = 2; continue;
                case 4:
                    o3 = o2;
                    o4 = arg1;
                    o5 = arg2;
                    o6 = arg3;
                    o7 = arg4;
                    o10 = o11;
                    o11 = o12;
                    o12 = o1;
                    ((api.V2.n$f) o3).$init(o4, o5, o6, o7, o8, o9, o10, o11, o12, i13);
                    return o2;
            }
        }
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.V2.n$a) self).i;
        o0 = ((api.java.util.HashMap) o0).values();
        o1 = "<get-values>(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o1 = api.V2.n$a$a.$allocate();
        ((api.V2.n$a$a) o1).$init();
        o0 = api.f7.q.S0(o0, o1);
        i1 = 3;
        o0 = api.f7.q.U0(o0, i1);
        return o0;
    }

    /** c()Ljava/util/HashMap; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.n$a) self).i;
        return o0;
    }

    /** d()LV2/n$b; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.n$a) self).e;
        return o0;
    }

    /** e()LV2/n$d; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.n$a) self).a;
        return o0;
    }

    /** f()Ljava/util/HashMap; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.n$a) self).h;
        return o0;
    }

    /** g()Ljava/util/HashMap; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.n$a) self).f;
        return o0;
    }

    /** h()Ljava/util/HashMap; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.n$a) self).g;
        return o0;
    }

    /** i()Ljava/util/HashMap; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.n$a) self).b;
        return o0;
    }

    /** j()Ljava/util/HashMap; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.n$a) self).c;
        return o0;
    }

    /** k()Ljava/util/HashMap; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.n$a) self).d;
        return o0;
    }
}
