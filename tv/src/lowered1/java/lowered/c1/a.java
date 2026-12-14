package lowered.c1;

/** c1.a */
public final class a {
    /** LF2/n; */
    public Object a;
    /** LB6/a; */
    public Object b;
    /** Lkotlin/jvm/functions/Function1; */
    public Object c;
    /** Lc1/i; */
    public Object d;
    /** Lm2/a; */
    public Object e;

    /** <init>(LF2/n;LB6/a;LB6/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        o0 = "log";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "iptablesExecutableFileCode";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "ip6tablesExecutableFileCode";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "runCommand";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.c1.a) self).a = arg1;
        ((api.c1.a) self).b = arg2;
        ((api.c1.a) self).c = arg4;
        arg2 = api.c1.i.$allocate();
        ((api.c1.i) arg2).$init(arg1, arg3);
        ((api.c1.a) self).d = arg2;
        arg1 = api.m2.a.$allocate();
        o1 = api.m2.b$b.b;
        o4 = api.c1.a$b.$allocate();
        ((api.c1.a$b) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = arg1;
        ((api.m2.a) o0).$init(o1, i2, i3, o4, i5, o6);
        ((api.c1.a) self).e = arg1;
        return;
    }

    /** a(Lc1/a;)LB6/a; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.c1.a) arg1).b;
        return arg1;
    }

    /** b(Lc1/a;)Lc1/i; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.c1.a) arg1).d;
        return arg1;
    }

    /** c(Ljava/lang/String;Ljava/util/List;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.c1.a) self).c;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o3 = " -A ADGUARD_OUTPUT -p udp --dport ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o0 = " -j REJECT";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** d(Ljava/lang/String;Ljava/util/List;)V */
    public static void d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.c1.a) self).c;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o3 = " -A ADGUARD_INPUT -p tcp --dport ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o0 = " \'!\' -i lo -j REJECT --reject-with tcp-reset";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** e(Ljava/lang/String;Ljava/util/Map;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.util.Map) arg2).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) o0).getKey();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.c1.a) self).c;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o3 = " -t nat -A ADGUARD_OUTPUT -m owner --uid-owner ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o3 = " -j RETURN";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.c1.a) self).c;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o4 = " -A ADGUARD_OUTPUT -m owner --uid-owner ";
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** f(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V */
    public static void f(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.util.Map) arg2).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) o0).getKey();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.java.lang.Iterable) arg3).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 1; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o3 = ((api.c1.a) self).c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(arg1);
                    o5 = " -A ADGUARD_OUTPUT -p udp -m owner --uid-owner ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i0);
                    o5 = " --dport ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i2);
                    o2 = " -j RETURN";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o2);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** g(Ljava/lang/String;Ljava/util/List;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = ((api.c1.a) self).c;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o3 = " -t nat -A ADGUARD_OUTPUT -d ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = " -j RETURN";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    block = 1; continue;
                case 3:
                    arg2 = ((api.c1.a) self).c;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " -t nat -A ADGUARD_OUTPUT -d 127.0.0.1 -j RETURN";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    return;
            }
        }
    }

    /** h(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z */
    public static int h(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "excludedUidsWithPackageNames";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "dnsRedirectRules";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "networksToExclude";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = "excludedForQuicUidsWithPackageNames";
                    api.kotlin.jvm.internal.p.f(arg4, o0);
                    o0 = "quicPorts";
                    api.kotlin.jvm.internal.p.f(arg5, o0);
                    o0 = "redirectPorts";
                    api.kotlin.jvm.internal.p.f(arg6, o0);
                    o0 = "suitableRedirectRulesExceptDns";
                    api.kotlin.jvm.internal.p.f(arg7, o0);
                    o0 = ((api.c1.a) self).a;
                    o1 = "Request \'configure system IPv4 routes\' received";
                    ((api.F2.n) o0).info(o1);
                    o0 = ((api.c1.a) self).e;
                    o0 = ((api.m2.a) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.c1.a) self).a;
                    arg2 = "The \'iptables\' file is not found, can\'t configure";
                    ((api.F2.n) arg1).warn(arg2);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    ((api.c1.a) self).i(o0);
                    ((api.c1.a) self).e(o0, arg1);
                    ((api.c1.a) self).j(o0, arg2);
                    ((api.c1.a) self).g(o0, arg3);
                    ((api.c1.a) self).f(o0, arg4, arg5);
                    ((api.c1.a) self).c(o0, arg5);
                    ((api.c1.a) self).d(o0, arg6);
                    ((api.c1.a) self).j(o0, arg7);
                    arg1 = ((api.c1.a) self).a;
                    arg2 = "System IPv4 routes have been configured successfully";
                    ((api.F2.n) arg1).info(arg2);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** i(Ljava/lang/String;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.c1.a) self).c;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        o2 = " -t nat -N ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.c1.a) self).c;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        o2 = " -t nat -I OUTPUT -j ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.c1.a) self).c;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        o2 = " -N ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.c1.a) self).c;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        o2 = " -I OUTPUT -j ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.c1.a) self).c;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        o2 = " -N ADGUARD_INPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.c1.a) self).c;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = " -I INPUT -j ADGUARD_INPUT";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
        return;
    }

    /** j(Ljava/lang/String;Ljava/util/List;)V */
    public static void j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.N0.b.class);
                    o1 = ((api.N0.b) o0).f();
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    i1 = ((api.java.net.InetSocketAddress) o1).getPort();
                    o2 = ((api.N0.b) o0).c();
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    o2 = "0.0.0.0/0";
                case 5:
                    o3 = ((api.N0.b) o0).d();
                    o3 = api.g.f.a(o3);
                    o0 = ((api.N0.b) o0).e();
                    o4 = api.c1.a$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o4)[i0];
                    i4 = 1;
                    o5 = " -j REDIRECT --to ";
                    o6 = " --dport ";
                    if (i0 == i4) { block = 9; continue; }
                case 6:
                    i4 = 2;
                    if (i0 == i4) { block = 8; continue; }
                case 7:
                    block = 1; continue;
                case 8:
                    o0 = ((api.c1.a) self).c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(arg1);
                    o7 = " -t nat -A ADGUARD_OUTPUT -p udp -d ";
                    ((api.java.lang.StringBuilder) o4).append(o7);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o6);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i1);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    block = 1; continue;
                case 9:
                    o0 = ((api.c1.a) self).c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(arg1);
                    o7 = " -t nat -A ADGUARD_OUTPUT -p tcp -d ";
                    ((api.java.lang.StringBuilder) o4).append(o7);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o6);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i1);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    block = 1; continue;
                case 10:
                    return;
            }
        }
    }

    /** k()Z */
    public static int k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c1.a) self).a;
                    o1 = "Request \'reset system IPv4 routes\' received";
                    ((api.F2.n) o0).info(o1);
                    o0 = ((api.c1.a) self).e;
                    o0 = ((api.m2.a) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.c1.a) self).a;
                    o1 = "The \'iptables\' file is not found, can\'t reset";
                    ((api.F2.n) o0).warn(o1);
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    o1 = ((api.c1.a) self).c;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o3 = " -t nat -D OUTPUT -j ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.c1.a) self).c;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o3 = " -t nat -F ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.c1.a) self).c;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o3 = " -t nat -X ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.c1.a) self).c;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o3 = " -D OUTPUT -j ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.c1.a) self).c;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o3 = " -F ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.c1.a) self).c;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o3 = " -X ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.c1.a) self).c;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o3 = " -D INPUT -j ADGUARD_INPUT";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.c1.a) self).c;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o3 = " -F ADGUARD_INPUT";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.c1.a) self).c;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = " -X ADGUARD_INPUT";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    o0 = ((api.c1.a) self).a;
                    o1 = "System IPv4 routes have been reset successfully";
                    ((api.F2.n) o0).info(o1);
                    i0 = 1;
                    return i0;
            }
        }
    }
}
