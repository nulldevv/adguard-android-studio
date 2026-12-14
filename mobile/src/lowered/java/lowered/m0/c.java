package lowered.m0;

/** m0.c */
public final class c {
    /** Lm0/c$a; */
    public static Object k;
    /** LC3/n; */
    public static Object l;
    /** Ly/c; */
    public Object a;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object b;
    /** LC/d; */
    public Object c;
    /** LY0/c; */
    public Object d;
    /** LJ/i; */
    public Object e;
    /** LK0/a; */
    public Object f;
    /** LD1/a; */
    public Object g;
    /** Lx/a; */
    public Object h;
    /** Lm3/N; */
    public Object i;
    /** Lm3/L; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.m0.c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m0.c$a) o0).$init(o1);
        api.m0.c.k = o0;
        o0 = api.C3.q.a;
        o1 = api.m0.b.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.m0.c.l = o0;
        return;
    }

    /** <init>(Ly/c;Lcom/adguard/android/management/filtering/a;LC/d;LY0/c;LJ/i;LK0/a;LD1/a;Lx/a;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "extensionManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "distributionManager";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        ((api.java.lang.Object) self).$init();
        ((api.m0.c) self).a = arg1;
        ((api.m0.c) self).b = arg2;
        ((api.m0.c) self).c = arg3;
        ((api.m0.c) self).d = arg4;
        ((api.m0.c) self).e = arg5;
        ((api.m0.c) self).f = arg6;
        ((api.m0.c) self).g = arg7;
        ((api.m0.c) self).h = arg8;
        ((api.m0.c) self).i = arg9;
        arg1 = "imp-ex-settings-by-link";
        arg1 = ((api.m3.N) arg9).b(arg1);
        ((api.m0.c) self).j = arg1;
        return;
    }

    /** e()LC3/n; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.m0.c.l;
        return o0;
    }

    /** f(Lm0/c;)Lm3/N; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.m0.c) arg1).i;
        return arg1;
    }

    /** a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "baseLink";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "onLink";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.m0.c) self).j;
        o1 = api.m0.c$c.$allocate();
        ((api.m0.c$c) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** b(Ljava/util/Map;)Lm0/a; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.m0.a.$allocate();
                    ((api.m0.a) o0).$init();
                    ((api.m0.c) self).i(o0, arg1);
                    ((api.m0.c) self).m(o0, arg1);
                    ((api.m0.c) self).k(o0, arg1);
                    ((api.m0.c) self).r(o0, arg1);
                    ((api.m0.c) self).t(o0, arg1);
                    ((api.m0.c) self).w(o0, arg1);
                    ((api.m0.c) self).o(o0, arg1);
                    arg1 = ((api.m0.c) self).h;
                    iA1 = ((api.x.a) arg1).a();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.m0.a) o0).c();
                    i1 = 0;
                    o1 = null;
                    ((api.D.h) arg1).D(o1);
                case 2:
                    return o0;
            }
        }
    }

    /** c(Lm0/a;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "dataToImport";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.m0.c) self).a;
        o1 = ((api.m0.a) arg1).a();
        ((api.y.c) o0).oa(o1);
        o0 = ((api.m0.c) self).b;
        o1 = ((api.m0.a) arg1).c();
        ((api.com.adguard.android.management.filtering.a) o0).Fa(o1);
        o0 = ((api.m0.c) self).c;
        o1 = ((api.m0.a) arg1).b();
        ((api.C.d) o0).Aa(o1);
        o0 = ((api.m0.c) self).d;
        o1 = ((api.m0.a) arg1).e();
        ((api.Y0.c) o0).ma(o1);
        o0 = ((api.m0.c) self).e;
        arg1 = ((api.m0.a) arg1).d();
        ((api.J.i) o0).b6(arg1);
        return;
    }

    /** d(Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "baseLink";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.m0.c) self).h(o0);
        arg1 = ((api.m0.c) self).s(arg1);
        arg1 = ((api.m0.c) self).j(arg1);
        arg1 = ((api.m0.c) self).l(arg1);
        arg1 = ((api.m0.c) self).u(arg1);
        arg1 = ((api.m0.c) self).n(arg1);
        arg1 = ((api.m0.c) self).q(arg1);
        arg1 = ((api.m0.c) self).p(arg1);
        ((api.m0.c) self).v(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        o0 = "toString(...)";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return arg1;
    }

    /** g(Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.android.net.Uri.encode(arg1);
        o0 = "encode(...)";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return arg1;
    }

    /** h(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m0.c) self).a;
                    i0 = ((api.y.c) o0).d2();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&dns.enabled=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.m0.c) self).a;
                    o0 = ((api.y.c) o0).D7();
                    if (o0 == null) { block = 9; continue; }
                case 3:
                    o0 = ((api.I3.b) o0).d();
                    if (o0 == null) { block = 9; continue; }
                case 4:
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o2 = ((api.m0.c) self).g(o2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 5; continue;
                case 7:
                    i8 = 62;
                    i9 = 0;
                    o9 = null;
                    o2 = ",";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o0 = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o0 = "System";
                case 10:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&dns.servers=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.m0.c) self).a;
                    i0 = ((api.y.c) o0).i3();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&dns.filters_enabled=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    if (i0 == 0) { block = 23; continue; }
                case 11:
                    o0 = ((api.m0.c) self).a;
                    o0 = ((api.y.c) o0).V5();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 12:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 21; continue; }
                case 13:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.o1.b.class);
                    o3 = ((api.o1.b) o2).a();
                    o3 = ((api.p1.a) o3).k();
                    i4 = 0;
                    o4 = null;
                    if (o3 == null) { block = 19; continue; }
                case 14:
                    o2 = ((api.o1.b) o2).c();
                    i2 = ((api.o1.a) o2).a();
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    o3 = o4;
                case 17:
                    if (o3 == null) { block = 19; continue; }
                case 18:
                    o4 = ((api.m0.c) self).g(o3);
                case 19:
                    if (o4 == null) { block = 12; continue; }
                case 20:
                    ((api.java.util.Collection) o1).add(o4);
                    block = 12; continue;
                case 21:
                    o0 = api.x3.g.b(o1);
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    if (o1 == null) { block = 23; continue; }
                case 22:
                    i8 = 62;
                    i9 = 0;
                    o9 = null;
                    o2 = ",";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o0 = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&dns.filters=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 23:
                    o0 = ((api.m0.c) self).a;
                    l0 = ((api.y.c) o0).t();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "&dns.timeout=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(l0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.m0.c) self).a;
                    o0 = ((api.y.c) o0).J0();
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    i1 = 1;
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 26; continue; }
                case 24:
                    o0 = ((api.m0.c) self).a;
                    o0 = ((api.y.c) o0).X1();
                    o2 = api.com.adguard.android.storage.DnsFallbackUpstreamsType.None;
                    if (o0 == o2) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    i1 = 0;
                    o1 = null;
                case 27:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "&dns.fallback_enabled=";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    return arg1;
            }
        }
    }

    /** i(Lm0/a;Ljava/util/Map;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m0.a) arg1).a();
                    o1 = "dns.enabled";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = api.java.lang.Boolean.parseBoolean(o1);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    block = 3; continue;
                case 2:
                    o1 = o2;
                case 3:
                    ((api.y.g) o0).i(o1);
                    o0 = ((api.m0.a) arg1).a();
                    o1 = "dns.servers";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.y.g) o0).j(o1);
                    o0 = ((api.m0.a) arg1).a();
                    o1 = "dns.filters_enabled";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i1 = api.java.lang.Boolean.parseBoolean(o1);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    block = 6; continue;
                case 5:
                    o1 = o2;
                case 6:
                    ((api.y.g) o0).g(o1);
                    o0 = ((api.m0.a) arg1).a();
                    o1 = "dns.timeout";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    l3 = api.java.lang.Long.parseLong(o1);
                    o1 = api.java.lang.Long.valueOf(l3);
                    block = 9; continue;
                case 8:
                    o1 = o2;
                case 9:
                    ((api.y.g) o0).k(o1);
                    o0 = ((api.m0.a) arg1).a();
                    o1 = "dns.fallback_enabled";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 12; continue; }
                case 10:
                    i1 = api.java.lang.Boolean.parseBoolean(o1);
                    i3 = 1;
                    if (i1 != i3) { block = 12; continue; }
                case 11:
                    o1 = api.com.adguard.android.storage.DnsFallbackUpstreamsType.Automatic;
                    block = 13; continue;
                case 12:
                    o1 = o2;
                case 13:
                    ((api.y.g) o0).l(o1);
                    arg1 = ((api.m0.a) arg1).a();
                    o0 = "dns.filters";
                    arg2 = ((api.java.util.Map) arg2).get(o0);
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    if (o3 == null) { block = 23; continue; }
                case 14:
                    arg2 = ",";
                    o4 = new api.java.lang.String[] {(api.java.lang.String) arg2};
                    i7 = 6;
                    i8 = 0;
                    o8 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    arg2 = api.N8.o.D0(o3, o4, i5, i6, i7, o8);
                    if (arg2 == null) { block = 23; continue; }
                case 15:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 16:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 19; continue; }
                case 17:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i2 = ((api.m0.c) self).x(o2);
                    if (i2 == 0) { block = 16; continue; }
                case 18:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 16; continue;
                case 19:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    arg2 = ((api.java.lang.Iterable) o0).iterator();
                case 20:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 23; continue; }
                case 21:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = ((api.m0.c) self).a;
                    o0 = ((api.y.c) o1).ib(o0);
                    if (o0 == null) { block = 20; continue; }
                case 22:
                    ((api.java.util.Collection) o2).add(o0);
                    block = 20; continue;
                case 23:
                    ((api.y.g) arg1).h(o2);
                    return;
            }
        }
    }

    /** j(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m0.c) self).c;
                    i0 = ((api.C.d) o0).V0();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.m0.c) self).c;
                    o0 = ((api.C.d) o0).U8();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.C.a.class);
                    i3 = ((api.C.a) o3).b();
                    if (i3 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 6:
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.C.a.class);
                    o2 = ((api.C.a) o2).d();
                    ((api.java.util.Collection) o0).add(o2);
                    block = 7; continue;
                case 9:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 19; continue; }
                case 11:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.C.c.class);
                    o3 = ((api.C.c) o2).m();
                    i4 = 0;
                    o4 = null;
                    if (o3 == null) { block = 14; continue; }
                case 12:
                    o2 = ((api.C.c) o2).m();
                    if (o2 == null) { block = 17; continue; }
                case 13:
                    o4 = ((api.m0.c) self).g(o2);
                    block = 17; continue;
                case 14:
                    o3 = ((api.C.c) o2).j();
                    if (o3 == null) { block = 17; continue; }
                case 15:
                    o3 = ((api.C.c) o2).n();
                    if (o3 == null) { block = 17; continue; }
                case 16:
                    o3 = ((api.C.c) o2).j();
                    o2 = ((api.C.c) o2).n();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = "_v";
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = "(local)";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o5 = ((api.java.lang.StringBuilder) o4).$toString();
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    o6 = " ";
                    o7 = "_";
                    i8 = 0;
                    o8 = null;
                    o4 = api.N8.o.E(o5, o6, o7, i8, i9, o10);
                case 17:
                    if (o4 == null) { block = 10; continue; }
                case 18:
                    ((api.java.util.Collection) o1).add(o4);
                    block = 10; continue;
                case 19:
                    o0 = api.x3.g.b(o1);
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    if (o1 == null) { block = 21; continue; }
                case 20:
                    i8 = 62;
                    i9 = 0;
                    o9 = null;
                    o2 = ",";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o0 = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&userscripts=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 21:
                    return arg1;
            }
        }
    }

    /** k(Lm0/a;Ljava/util/Map;)V */
    public static void k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "userscripts";
                    arg2 = ((api.java.util.Map) arg2).get(o0);
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    iA2 = 0;
                    arg2 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ",";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    i4 = 6;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = api.N8.o.D0(o0, o1, i2, i3, i4, o5);
                    block = 3; continue;
                case 2:
                    o0 = arg2;
                case 3:
                    o1 = ((api.m0.a) arg1).b();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    iA2 = api.x3.g.a(o0);
                    arg2 = api.java.lang.Boolean.valueOf(iA2);
                case 5:
                    ((api.C.i) o1).d(arg2);
                    arg2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg2).$init();
                    if (o0 == null) { block = 10; continue; }
                case 6:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.m0.c) self).c;
                    o1 = ((api.C.d) o2).y9(o1);
                    i2 = (o1 instanceof api.C.d$a$c ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 9:
                    o1 = bridge.Runtime.cast(o1, api.C.d$a$c.class);
                    o1 = ((api.C.d$a$c) o1).a();
                    ((api.java.util.List) arg2).add(o1);
                    block = 7; continue;
                case 10:
                    arg1 = ((api.m0.a) arg1).b();
                    ((api.C.i) arg1).c(arg2);
                    return;
            }
        }
    }

    /** l(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m0.c) self).b;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).G0();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&android.method=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.m0.c) self).b;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).j3();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&browsing_security.enabled=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.m0.c) self).b;
                    o1 = ((api.m0.c) self).f;
                    o1 = ((api.K0.a) o1).cb();
                    i1 = api.M0.a.a(o1);
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).va(i1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.p1.d.class);
                    o3 = ((api.p1.d) o3).c();
                    i3 = ((api.p1.b) o3).a();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.p1.d.class);
                    o4 = ((api.p1.d) o4).a();
                    o4 = ((api.p1.a) o4).c();
                    o5 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (o4 == o5) { block = 8; continue; }
                case 7:
                    ((api.java.util.ArrayList) o0).add(o3);
                    block = 5; continue;
                case 8:
                    ((api.java.util.ArrayList) o2).add(o3);
                    block = 5; continue;
                case 9:
                    o1 = api.e7.n.$allocate();
                    ((api.e7.n) o1).$init(o0, o2);
                    o0 = ((api.e7.n) o1).a();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o1 = ((api.e7.n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i4 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.p1.d.class);
                    i4 = ((api.p1.d) o4).b();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 10; continue;
                case 12:
                    o0 = api.x3.g.b(o2);
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    if (o4 == null) { block = 14; continue; }
                case 13:
                    i11 = 62;
                    i12 = 0;
                    o12 = null;
                    o5 = ".";
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o0 = api.f7.q.u0(o4, o5, o6, o7, i8, o9, o10, i11, o12);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o4 = "&filters=";
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 14:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 15:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 18; continue; }
                case 16:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.p1.d.class);
                    o2 = ((api.p1.d) o2).a();
                    o2 = ((api.p1.a) o2).k();
                    if (o2 == null) { block = 15; continue; }
                case 17:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 15; continue;
                case 18:
                    o0 = api.x3.g.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 23; continue; }
                case 19:
                    o4 = api.java.util.ArrayList.$allocate();
                    i1 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o4).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 20:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o1 = ((api.m0.c) self).g(o1);
                    ((api.java.util.Collection) o4).add(o1);
                    block = 20; continue;
                case 22:
                    i11 = 62;
                    i12 = 0;
                    o12 = null;
                    o5 = ",";
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o0 = api.f7.q.u0(o4, o5, o6, o7, i8, o9, o10, i11, o12);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&custom_filters=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 23:
                    return arg1;
            }
        }
    }

    /** m(Lm0/a;Ljava/util/Map;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "android.method";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = api.com.adguard.android.storage.FilteringQuality.Full;
                    o3 = ((api.com.adguard.android.storage.FilteringQuality) o2).$toString();
                    i3 = api.kotlin.jvm.internal.p.b(o1, o3);
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    o2 = api.com.adguard.android.storage.FilteringQuality.Simple;
                    o3 = ((api.com.adguard.android.storage.FilteringQuality) o2).$toString();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o2 = o4;
                case 5:
                    ((api.D.h) o0).K(o2);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "browsing_security.enabled";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i1 = api.java.lang.Boolean.parseBoolean(o1);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.D.h) o0).D(o1);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "filters";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o5 = o1;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    if (o5 == null) { block = 11; continue; }
                case 6:
                    o1 = ".";
                    o6 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    i9 = 6;
                    i10 = 0;
                    o10 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o1 = api.N8.o.D0(o5, o6, i7, i8, i9, o10);
                    if (o1 == null) { block = 11; continue; }
                case 7:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 12; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o5 = ((api.m0.c) self).b;
                    i3 = api.java.lang.Integer.parseInt(o3);
                    o3 = ((api.com.adguard.android.management.filtering.a) o5).L3(i3);
                    if (o3 == null) { block = 8; continue; }
                case 10:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 8; continue;
                case 11:
                    o2 = o4;
                case 12:
                    ((api.D.h) o0).L(o2);
                    arg1 = ((api.m0.a) arg1).c();
                    o0 = "custom_filters";
                    arg2 = ((api.java.util.Map) arg2).get(o0);
                    o5 = arg2;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    if (o5 == null) { block = 18; continue; }
                case 13:
                    arg2 = ",";
                    o6 = new api.java.lang.String[] {(api.java.lang.String) arg2};
                    i9 = 6;
                    i10 = 0;
                    o10 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    arg2 = api.N8.o.D0(o5, o6, i7, i8, i9, o10);
                    if (arg2 == null) { block = 18; continue; }
                case 14:
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 15:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 18; continue; }
                case 16:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = ((api.m0.c) self).b;
                    o0 = ((api.com.adguard.android.management.filtering.a) o1).g7(o0);
                    if (o0 == null) { block = 15; continue; }
                case 17:
                    ((api.java.util.Collection) o4).add(o0);
                    block = 15; continue;
                case 18:
                    ((api.D.h) arg1).E(o4);
                    return;
            }
        }
    }

    /** n(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m0.c) self).e;
                    o0 = ((api.J.i) o0).B4();
                    i1 = ((api.J.l) o0).f();
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.J.l) o0).e();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&https.filtering=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    return arg1;
            }
        }
    }

    /** o(Lm0/a;Ljava/util/Map;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.m0.a) arg1).d();
                    o0 = "https.filtering";
                    arg2 = ((api.java.util.Map) arg2).get(o0);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    iA2 = api.java.lang.Boolean.parseBoolean(arg2);
                    arg2 = api.java.lang.Boolean.valueOf(iA2);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    ((api.J.k) arg1).b(arg2);
                    return;
            }
        }
    }

    /** p(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m0.c) self).f;
                    o0 = ((api.K0.a) o0).cb();
                    i0 = api.M0.a.c(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "paid";
                    block = 3; continue;
                case 2:
                    o0 = "free";
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&license_type=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    return arg1;
            }
        }
    }

    /** q(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m0.c) self).d;
                    o0 = ((api.Y0.c) o0).w3();
                    o1 = api.m0.c$b.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    o2 = "&android.mode=proxy";
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    o0 = "&android.proxy_mode=auto";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    block = 7; continue;
                case 5:
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    o0 = "&android.proxy_mode=manual";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.m0.c) self).d;
                    i0 = ((api.Y0.c) o0).y0();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&android.proxy_port=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    block = 7; continue;
                case 6:
                    o0 = "&android.mode=VPN";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 7:
                    return arg1;
            }
        }
    }

    /** r(Lm0/a;Ljava/util/Map;)V */
    public static void r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "android.mode";
                    o0 = ((api.java.util.Map) arg2).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = "VPN";
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.m0.a) arg1).e();
                    arg2 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
                    ((api.Y0.b) arg1).d(arg2);
                    block = 10; continue;
                case 2:
                    o1 = "proxy";
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 10; continue; }
                case 3:
                    o0 = "android.proxy_mode";
                    o1 = ((api.java.util.Map) arg2).get(o0);
                    o2 = "manual";
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i1 == 0) { block = 8; continue; }
                case 4:
                    arg1 = ((api.m0.a) arg1).e();
                    o0 = "android.proxy_port";
                    arg2 = ((api.java.util.Map) arg2).get(o0);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    iA2 = api.java.lang.Integer.parseInt(arg2);
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    block = 7; continue;
                case 6:
                    iA2 = 0;
                    arg2 = null;
                case 7:
                    ((api.Y0.b) arg1).c(arg2);
                    block = 10; continue;
                case 8:
                    arg2 = ((api.java.util.Map) arg2).get(o0);
                    o0 = "auto";
                    iA2 = api.kotlin.jvm.internal.p.b(arg2, o0);
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.m0.a) arg1).e();
                    arg2 = api.com.adguard.android.storage.RoutingMode.AutoProxy;
                    ((api.Y0.b) arg1).d(arg2);
                case 10:
                    return;
            }
        }
    }

    /** s(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m0.c) self).b;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).I2();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&stealth.enabled=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.m0.c) self).b;
                    i1 = 3;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).L3(i1);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.p1.d) o0).c();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.p1.b) o0).a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&stealth.block_trackers=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 5:
                    o0 = ((api.m0.c) self).b;
                    i1 = 17;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).L3(i1);
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    o0 = ((api.p1.d) o0).c();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i0 = ((api.p1.b) o0).a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&stealth.strip_url=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 8:
                    o0 = ((api.m0.c) self).b;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).g1();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&stealth.dpi=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.m0.c) self).b;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).o();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&stealth.hide_search_queries=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.m0.c) self).b;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).H1();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&stealth.DNT=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.m0.c) self).b;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).B2();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&stealth.x_client=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.m0.c) self).b;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).i0();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&stealth.block_third_party_auth=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.m0.c) self).b;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).X0();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&stealth.first_party_cookies=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.m0.c) self).b;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).G3();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&stealth.disable_third_party_cache=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.m0.c) self).b;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).H();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&stealth.third_party_cookies=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.m0.c) self).b;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).A();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&stealth.webrtc=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.m0.c) self).b;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).m2();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&stealth.push=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.m0.c) self).b;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).y1();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&stealth.location=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.m0.c) self).b;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).A3();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&stealth.ext_hide_referrer=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.m0.c) self).b;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).k0();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&stealth.referrer=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 10:
                    o0 = ((api.m0.c) self).b;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).V2();
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    o0 = ((api.m0.c) self).b;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).t3();
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 <= 0) { block = 13; continue; }
                case 12:
                    o0 = ((api.m0.c) self).b;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).t3();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&stealth.user_agent=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 13:
                    o0 = ((api.m0.c) self).b;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).h();
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o0 = ((api.m0.c) self).b;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).t2();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "&stealth.ip=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 15:
                    return arg1;
            }
        }
    }

    /** t(Lm0/a;Ljava/util/Map;)V */
    public static void t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "stealth.enabled";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = api.java.lang.Boolean.parseBoolean(o1);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    block = 3; continue;
                case 2:
                    o1 = o2;
                case 3:
                    ((api.D.h) o0).W(o1);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "stealth.block_trackers";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i1 = api.java.lang.Boolean.parseBoolean(o1);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    block = 6; continue;
                case 5:
                    o1 = o2;
                case 6:
                    ((api.D.h) o0).B(o1);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "stealth.strip_url";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    i1 = api.java.lang.Boolean.parseBoolean(o1);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    block = 9; continue;
                case 8:
                    o1 = o2;
                case 9:
                    ((api.D.h) o0).X(o1);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "stealth.dpi";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    i1 = api.java.lang.Boolean.parseBoolean(o1);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    block = 12; continue;
                case 11:
                    o1 = o2;
                case 12:
                    ((api.D.h) o0).R(o1);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "stealth.hide_search_queries";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    i1 = api.java.lang.Boolean.parseBoolean(o1);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    block = 15; continue;
                case 14:
                    o1 = o2;
                case 15:
                    ((api.D.h) o0).P(o1);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "stealth.DNT";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 17; continue; }
                case 16:
                    i1 = api.java.lang.Boolean.parseBoolean(o1);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    block = 18; continue;
                case 17:
                    o1 = o2;
                case 18:
                    ((api.D.h) o0).V(o1);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "stealth.x_client";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 20; continue; }
                case 19:
                    i1 = api.java.lang.Boolean.parseBoolean(o1);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    block = 21; continue;
                case 20:
                    o1 = o2;
                case 21:
                    ((api.D.h) o0).S(o1);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "stealth.block_third_party_auth";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 23; continue; }
                case 22:
                    i1 = api.java.lang.Boolean.parseBoolean(o1);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    block = 24; continue;
                case 23:
                    o1 = o2;
                case 24:
                    ((api.D.h) o0).J(o1);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "stealth.first_party_cookies";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 26; continue; }
                case 25:
                    i1 = api.java.lang.Integer.parseInt(o1);
                    o1 = api.java.lang.Integer.valueOf(i1);
                    block = 27; continue;
                case 26:
                    o1 = o2;
                case 27:
                    ((api.D.h) o0).M(o1);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "stealth.disable_third_party_cache";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 29; continue; }
                case 28:
                    i1 = api.java.lang.Boolean.parseBoolean(o1);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    block = 30; continue;
                case 29:
                    o1 = o2;
                case 30:
                    ((api.D.h) o0).I(o1);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "stealth.third_party_cookies";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 32; continue; }
                case 31:
                    i1 = api.java.lang.Integer.parseInt(o1);
                    o1 = api.java.lang.Integer.valueOf(i1);
                    block = 33; continue;
                case 32:
                    o1 = o2;
                case 33:
                    ((api.D.h) o0).Y(o1);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "stealth.webrtc";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 35; continue; }
                case 34:
                    i1 = api.java.lang.Boolean.parseBoolean(o1);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    block = 36; continue;
                case 35:
                    o1 = o2;
                case 36:
                    ((api.D.h) o0).C(o1);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "stealth.push";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 38; continue; }
                case 37:
                    i1 = api.java.lang.Boolean.parseBoolean(o1);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    block = 39; continue;
                case 38:
                    o1 = o2;
                case 39:
                    ((api.D.h) o0).A(o1);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "stealth.location";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 41; continue; }
                case 40:
                    i1 = api.java.lang.Boolean.parseBoolean(o1);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    block = 42; continue;
                case 41:
                    o1 = o2;
                case 42:
                    ((api.D.h) o0).z(o1);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "stealth.ext_hide_referrer";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 44; continue; }
                case 43:
                    i1 = api.java.lang.Boolean.parseBoolean(o1);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    block = 45; continue;
                case 44:
                    o1 = o2;
                case 45:
                    ((api.D.h) o0).O(o1);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "stealth.referrer";
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o3 = "";
                    if (o1 != null) { block = 47; continue; }
                case 46:
                    o1 = o3;
                case 47:
                    ((api.D.h) o0).G(o1);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "stealth.user_agent";
                    o4 = ((api.java.util.Map) arg2).get(o1);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    if (o4 == null) { block = 49; continue; }
                case 48:
                    i4 = api.java.lang.Boolean.parseBoolean(o4);
                    o4 = api.java.lang.Boolean.valueOf(i4);
                    block = 50; continue;
                case 49:
                    o4 = o2;
                case 50:
                    ((api.D.h) o0).Q(o4);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = ((api.java.util.Map) arg2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 != null) { block = 52; continue; }
                case 51:
                    o1 = o3;
                case 52:
                    ((api.D.h) o0).H(o1);
                    o0 = ((api.m0.a) arg1).c();
                    o1 = "stealth.ip";
                    o4 = ((api.java.util.Map) arg2).get(o1);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    if (o4 == null) { block = 54; continue; }
                case 53:
                    i2 = api.java.lang.Boolean.parseBoolean(o4);
                    o2 = api.java.lang.Boolean.valueOf(i2);
                case 54:
                    ((api.D.h) o0).N(o2);
                    arg1 = ((api.m0.a) arg1).c();
                    arg2 = ((api.java.util.Map) arg2).get(o1);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    if (arg2 != null) { block = 56; continue; }
                case 55:
                    block = 57; continue;
                case 56:
                    o3 = arg2;
                case 57:
                    ((api.D.h) arg1).F(o3);
                    return;
            }
        }
    }

    /** u(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = "&product_type=And";
        ((api.java.lang.StringBuilder) arg1).append(o0);
        o0 = ((api.m0.c) self).g;
        o0 = ((api.D1.a) o0).c();
        o0 = ((api.m0.c) self).g(o0);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "&product_version=";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.StringBuilder) arg1).append(o0);
        o0 = api.I5.c.a;
        o0 = ((api.I5.c) o0).f();
        o1 = api.I5.b$a.a;
        i0 = api.kotlin.jvm.internal.p.b(o0, o1);
        i0 = i0 ^ 1;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "&android.system_root=";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(i0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.StringBuilder) arg1).append(o0);
        o0 = api.android.os.Build$VERSION.RELEASE;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "&system_version=Android ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.StringBuilder) arg1).append(o0);
        return arg1;
    }

    /** v(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = ((api.m0.c) self).b;
        i0 = ((api.com.adguard.android.management.filtering.a) o0).C();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "&is_third_party_cookies=";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(i0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.StringBuilder) arg1).append(o0);
        o0 = ((api.m0.c) self).b;
        i0 = ((api.com.adguard.android.management.filtering.a) o0).O0();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "&is_first_party_cookies=";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(i0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.StringBuilder) arg1).append(o0);
        return arg1;
    }

    /** w(Lm0/a;Ljava/util/Map;)V */
    public static void w(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = ((api.m0.a) arg1).c();
        o1 = "is_third_party_cookies";
        o1 = ((api.java.util.Map) arg2).get(o1);
        o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
        i1 = api.java.lang.Boolean.parseBoolean(o1);
        o1 = api.java.lang.Boolean.valueOf(i1);
        ((api.D.h) o0).U(o1);
        arg1 = ((api.m0.a) arg1).c();
        o0 = "is_first_party_cookies";
        arg2 = ((api.java.util.Map) arg2).get(o0);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
        iA2 = api.java.lang.Boolean.parseBoolean(arg2);
        arg2 = api.java.lang.Boolean.valueOf(iA2);
        ((api.D.h) arg1).T(arg2);
        return;
    }

    /** x(Ljava/lang/String;)Z */
    public static int x(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.android.util.Patterns.WEB_URL;
        arg1 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
        iA1 = ((api.java.util.regex.Matcher) arg1).matches();
        return iA1;
    }
}
