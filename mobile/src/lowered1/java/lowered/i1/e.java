package lowered.i1;

/** i1.e */
public final class e {
    /** Li1/i; */
    public Object a;
    /** LC3/n; */
    public Object b;
    /** Lq4/a; */
    public Object c;
    /** Lt7/a; */
    public Object d;
    /** Lkotlin/jvm/functions/Function1; */
    public Object e;
    /** Lj3/a; */
    public Object f;

    /** <init>(Li1/i;LC3/n;Lq4/a;Lt7/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        o0 = "kit";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "log";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "initSocketBinaryFilePath";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "runCommand";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        ((api.java.lang.Object) self).$init();
        ((api.i1.e) self).a = arg1;
        ((api.i1.e) self).b = arg2;
        ((api.i1.e) self).c = arg3;
        ((api.i1.e) self).d = arg4;
        ((api.i1.e) self).e = arg5;
        arg1 = api.j3.a.$allocate();
        o2 = api.j3.b$b.b;
        o5 = api.i1.e$b.$allocate();
        ((api.i1.e$b) o5).$init(self);
        i6 = 6;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = arg1;
        ((api.j3.a) o1).$init(o2, i3, i4, o5, i6, o7);
        ((api.i1.e) self).f = arg1;
        return;
    }

    /** a(Li1/e;ILjava/lang/String;Ljava/lang/String;)V */
    public static void a(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        api.i1.e.m(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(Li1/e;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.i1.e) arg1).n();
        return arg1;
    }

    /** m(Li1/e;ILjava/lang/String;Ljava/lang/String;)V */
    public static void m(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "$transparentSocketPath";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "output";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    arg1 = ((api.i1.e) arg1).b;
                case 1:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "Output ::: ";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(arg4);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.C3.n) arg1).info(o0);
                        o0 = "Waiting for";
                        i1 = 2;
                        i2 = 0;
                        o2 = null;
                        i3 = 0;
                        o3 = null;
                        iA3 = api.N8.o.P(arg4, o0, i3, i1, o2);
                        if (iA3 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        api.com.adguard.android.util.Native.sendFdToSocket(arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    oA1 = caughtError;
                    arg3 = "The error occurred while making socket transparent";
                    ((api.C3.n) arg1).error(arg3, oA1);
                case 5:
                    return;
            }
        }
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
                    o1 = ((api.i1.e) self).e;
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
                    o1 = ((api.i1.e) self).e;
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
                    o1 = ((api.i1.e) self).e;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o3 = " -t mangle -A ADGUARD_OUTPUT -m owner --uid-owner ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o3 = " -j RETURN";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.i1.e) self).e;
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
                    o3 = ((api.i1.e) self).e;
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
                    o1 = ((api.i1.e) self).e;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o3 = " -t mangle -A ADGUARD_OUTPUT -d ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = " -j RETURN";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    block = 1; continue;
                case 3:
                    arg2 = ((api.i1.e) self).e;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " -t mangle -A ADGUARD_OUTPUT -d ::1 -j RETURN";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    return;
            }
        }
    }

    /** h(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z */
    public static int h(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "excludedUidsWithPackageNames";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "dnsRedirectRules";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "networksToExclude";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "excludedForQuicUidsWithPackageNames";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    o0 = "quicPorts";
                    api.kotlin.jvm.internal.p.g(arg5, o0);
                    o0 = "redirectPorts";
                    api.kotlin.jvm.internal.p.g(arg6, o0);
                    o0 = "suitableRedirectRulesExceptDns";
                    api.kotlin.jvm.internal.p.g(arg7, o0);
                    o0 = ((api.i1.e) self).b;
                    o1 = "Request \'configure system IPv6 routes using transparent proxy\' received";
                    ((api.C3.n) o0).info(o1);
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = api.C5.a.$allocate();
                    i2 = 0;
                    o2 = null;
                    o3 = api.java.lang.Integer.valueOf(i2);
                    ((api.C5.a) o1).$init(o3);
                    o3 = ((api.i1.e) self).a;
                    o3 = ((api.i1.i) o3).d();
                    o3 = ((api.j3.a) o3).b();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.i1.e) self).b;
                    arg2 = "The \'ip6tables\' file is not found, can\'t configure routes";
                    ((api.C3.n) arg1).error(arg2);
                    return i2;
                case 2:
                    o4 = ((api.i1.e) self).a;
                    o4 = ((api.i1.i) o4).f();
                    o4 = ((api.j3.a) o4).b();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.i1.e) self).b;
                    arg2 = "The \'iproute\' file is not found, can\'t configure routes";
                    ((api.C3.n) arg1).error(arg2);
                    return i2;
                case 4:
                    o5 = ((api.i1.e) self).f;
                    o5 = ((api.j3.a) o5).b();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    if (o5 != null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.i1.e) self).b;
                    arg2 = "The executable file to initialize transparent socket is not found, can\'t configure routes";
                    ((api.C3.n) arg1).error(arg2);
                    return i2;
                case 6:
                    ((api.i1.e) self).j(o3);
                    ((api.i1.e) self).e(o3, arg1);
                    arg1 = ((api.i1.e) self).e;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o5 = " -t mangle -A ADGUARD_OUTPUT -p tcp -s fe80::/10 -j RETURN";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(o2);
                    arg1 = ((api.i1.e) self).e;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o5 = " -t mangle -A ADGUARD_PREROUTING -p tcp -m socket -j RETURN";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(o2);
                    ((api.i1.e) self).o(arg2, o3, o0, o1);
                    ((api.i1.e) self).g(o3, arg3);
                    ((api.i1.e) self).f(o3, arg4, arg5);
                    ((api.i1.e) self).c(o3, arg5);
                    ((api.i1.e) self).d(o3, arg6);
                    ((api.i1.e) self).o(arg7, o3, o0, o1);
                    arg1 = ((api.C5.a) o1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    ((api.i1.e) self).i(o4, iA1);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** i(Ljava/lang/String;I)V */
    public static void i(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= arg2) { block = 3; continue; }
                case 2:
                    i1 = i0 + 8000;
                    i2 = i0 + 26;
                    o3 = ((api.i1.e) self).e;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(arg1);
                    o5 = " -6 rule add prio ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i1);
                    o1 = " from all fwmark ";
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(i2);
                    o1 = " lookup 800";
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    oA2 = ((api.i1.e) self).e;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " -6 route add local default dev lo table 800";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.kotlin.jvm.functions.Function1) oA2).invoke(arg1);
                    return;
            }
        }
    }

    /** j(Ljava/lang/String;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.i1.e) self).e;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        o2 = " -t mangle -N ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.i1.e) self).e;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        o2 = " -t mangle -A OUTPUT -j ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.i1.e) self).e;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        o2 = " -N ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.i1.e) self).e;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        o2 = " -I OUTPUT -j ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.i1.e) self).e;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        o2 = " -t mangle -N ADGUARD_PREROUTING";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.i1.e) self).e;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        o2 = " -t mangle -A PREROUTING -j ADGUARD_PREROUTING";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.i1.e) self).e;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        o2 = " -N ADGUARD_INPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.i1.e) self).e;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = " -I INPUT -j ADGUARD_INPUT";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
        return;
    }

    /** k(LC5/a;)I */
    public static int k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C5.a) arg1).a();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = 8;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o1 = ((api.i1.e) self).b;
                    o2 = "Offset for fwmark and iproute rules is more than 8, it\'s dangerous! Contact developers or support.";
                    ((api.C3.n) o1).warn(o2);
                case 2:
                    o1 = ((api.C5.a) arg1).a();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    i1 = i1 + 1;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.C5.a) arg1).b(o1);
                    return i0;
            }
        }
    }

    /** l(ILt7/a;)Z */
    public static int l(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "processBeforeMakeSocketTransparent";
                        api.kotlin.jvm.internal.p.g(arg2, o0);
                        o0 = ((api.i1.e) self).f;
                        o0 = ((api.j3.a) o0).b();
                        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.i1.e) self).b;
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "The executable file to initialize transparent socket is not found, can\'t make the \'";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(arg1);
                        oA1 = "\' socket transparent";
                        ((api.java.lang.StringBuilder) o0).append(oA1);
                        oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.C3.n) arg2).error(oA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 4:
                    oA1 = caughtError;
                    block = 7; continue;
                case 5:
                    try {
                        ((api.t7.a) arg2).invoke();
                        arg2 = ((api.i1.e) self).c;
                        arg2 = ((api.l4.c) arg2).s();
                        arg2 = ((api.l4.e) arg2).a();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        ((api.java.lang.StringBuilder) o1).append(arg2);
                        arg2 = "/ipv6_proxy_init.sock";
                        ((api.java.lang.StringBuilder) o1).append(arg2);
                        arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = " ";
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        ((api.java.lang.StringBuilder) o1).append(arg2);
                        o0 = ((api.java.lang.StringBuilder) o1).$toString();
                        o1 = ((api.i1.e) self).b;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Running the \'";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        o3 = "\' command synchronously";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.n) o1).info(o2);
                        o1 = api.I5.c.a;
                        o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
                        o2 = api.i1.d.$allocate();
                        ((api.i1.d) o2).$init(self, arg1, arg2);
                        ((api.I5.c) o1).d(o0, o2);
                        arg1 = api.com.adguard.android.util.Native.isSocketTransparent0(arg1);
                        arg2 = ((api.i1.e) self).b;
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "The socket transparent make is finished, isOk=";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append$2(arg1);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.C3.n) arg2).info(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** n()Ljava/lang/String; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i1.e) self).d;
                    o0 = ((api.t7.a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = api.java.io.File.$allocate();
                    ((api.java.io.File) o2).$init(o0);
                    i2 = ((api.java.io.File) o2).exists();
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o1 = ((api.i1.e) self).e;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "chmod 0755 ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    return o0;
            }
        }
    }

    /** o(Ljava/util/List;Ljava/lang/String;Ljava/util/Map;LC5/a;)V */
    public static void o(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.T0.b.class);
                    o1 = ((api.T0.b) o0).f();
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    i1 = ((api.java.net.InetSocketAddress) o1).getPort();
                    o2 = api.java.lang.Integer.valueOf(i1);
                    o3 = ((api.java.util.Map) arg3).get(o2);
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    i3 = ((api.i1.e) self).k(arg4);
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Map) arg3).put(o2, o3);
                case 5:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o3).intValue();
                    i2 = i2 + 26;
                    o3 = ((api.T0.b) o0).c();
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    o3 = "::0/0";
                case 7:
                    o4 = ((api.T0.b) o0).d();
                    o4 = api.g.l.a(o4);
                    o0 = ((api.T0.b) o0).e();
                    o5 = api.i1.e$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o5)[i0];
                    i5 = 1;
                    if (i0 != i5) { block = 1; continue; }
                case 8:
                    o0 = ((api.i1.e) self).e;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(arg2);
                    o6 = " -A ADGUARD_INPUT -m mark --mark ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(i2);
                    o6 = " -p tcp -d ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o6 = " --dport ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o7 = " -j ACCEPT";
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o5);
                    o0 = ((api.i1.e) self).e;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(arg2);
                    o7 = " -t mangle -A ADGUARD_OUTPUT -p tcp -d ";
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o3 = " -j MARK --set-mark ";
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    ((api.java.lang.StringBuilder) o5).append(i2);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o3);
                    o0 = ((api.i1.e) self).e;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    o4 = " -t mangle -A ADGUARD_PREROUTING -p tcp -m mark --mark ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = " -j TPROXY --on-port ";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(i1);
                    o1 = " --on-ip ::1";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }
}
