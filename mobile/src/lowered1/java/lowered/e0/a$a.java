package lowered.e0;

/** e0.a$a */
public final class a$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.e0.a$a) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.e0.a$a) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)Le0/a; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i2 = 0, i4 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = "view";
                    api.kotlin.jvm.internal.p.g(o0, o1);
                    o1 = api.L.c.PortRanges;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o2 = api.e0.a$a$a.e;
                    o1 = ((api.c4.a) o0).m(o1, o2);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = api.f7.q.i0(o1);
                    o4 = o1;
                    block = 3; continue;
                case 2:
                    i4 = 0;
                    o4 = null;
                case 3:
                    o1 = api.L.c.RemovedHtmlLogEnabled;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o5 = ((api.c4.a) o0).g(o1);
                    o1 = api.L.c.ScriptletsDebuggingEnabled;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o6 = ((api.c4.a) o0).g(o1);
                    o1 = api.L.c.ExcludedPackagesAndUids;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o7 = ((api.c4.a) o0).p(o1);
                    o1 = api.L.c.ExcludedIPv4Routes;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o8 = ((api.c4.a) o0).p(o1);
                    o1 = api.L.c.ExcludedIPv6Routes;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o9 = ((api.c4.a) o0).p(o1);
                    o1 = api.L.c.IPv6FilteringEnabled;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o10 = ((api.c4.a) o0).g(o1);
                    o1 = api.L.c.ReconfigureAutoProxyOnNetworkChange;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o11 = ((api.c4.a) o0).g(o1);
                    o1 = api.L.c.ProxyPort;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o12 = ((api.c4.a) o0).b(o1);
                    o1 = api.L.c.RoutingMode;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o1 = ((api.c4.a) o0).p(o1);
                    if (o1 == null) { block = 11; continue; }
                case 4:
                    o3 = api.com.adguard.android.storage.RoutingMode.values();
                    i13 = java.lang.reflect.Array.getLength(o3);
                    i14 = 0;
                    o14 = null;
                case 5:
                    if (i14 >= i13) { block = 9; continue; }
                case 6:
                    o15 = ((Object[]) o3)[i14];
                    o2 = ((api.java.lang.Enum) o15).name();
                    i2 = api.kotlin.jvm.internal.p.b(o2, o1);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = o15;
                    block = 10; continue;
                case 8:
                    i14 = i14 + 1;
                    block = 5; continue;
                case 9:
                    i2 = 0;
                    o2 = null;
                case 10:
                    o13 = o2;
                    block = 12; continue;
                case 11:
                    i13 = 0;
                    o13 = null;
                case 12:
                    o1 = api.L.c.VpnRevocationRecoveryDelay;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o14 = ((api.c4.a) o0).a(o1);
                    o1 = api.L.c.VpnRevocationRecoveryRescheduleDelay;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o15 = ((api.c4.a) o0).a(o1);
                    o1 = api.L.c.QuicBypassPackages;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o16 = ((api.c4.a) o0).p(o1);
                    o1 = api.L.c.TcpKeepAliveProbes;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o17 = ((api.c4.a) o0).g(o1);
                    o1 = api.L.c.TcpKeepAliveIdleTimeSeconds;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o18 = ((api.c4.a) o0).b(o1);
                    o1 = api.L.c.TcpKeepAliveTimeoutSeconds;
                    o1 = ((api.L.c) o1).getIdentifier();
                    o19 = ((api.c4.a) o0).b(o1);
                    o0 = api.e0.a.$allocate();
                    o3 = o0;
                    ((api.e0.a) o3).$init(o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19);
                    return o0;
            }
        }
    }

    /** c()Le0/a; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        o17 = api.e0.a.$allocate();
        o0 = o17;
        i15 = 0;
        o15 = null;
        i16 = 0;
        o16 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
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
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        i11 = 0;
        o11 = null;
        i12 = 0;
        o12 = null;
        i13 = 0;
        o13 = null;
        i14 = 0;
        o14 = null;
        ((api.e0.a) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16);
        return o17;
    }
}
