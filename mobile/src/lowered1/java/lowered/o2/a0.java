package lowered.o2;

/** LowLevelSettingsCatalog.kt (o2.a0) */
public final class a0 {
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** LY0/c; */
    public Object protectionSettingsManager;
    /** Ll1/a; */
    public Object vpnSettingsManager;
    /** Lw3/f; */
    public Object privateDnsConflictManager;
    /** LZ0/a; */
    public Object samsungPayManager;
    /** LQ0/a; */
    public Object processManager;
    /** Lo/a; */
    public Object androidPermissionManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** LJ/i; */
    public Object httpsFilteringManager;
    /** LI0/d; */
    public Object outboundProxyManager;
    /** Lj1/c; */
    public Object uiSettingsManager;
    /** Lx/a; */
    public Object distributionManager;
    /** LD1/h; */
    public Object links;
    /** Lm3/N; */
    public Object threading;
    /** Ljava/util/Set; */
    public Object dnsNoteKeys;

    /** <init>(Ly/c;LY0/c;Ll1/a;Lw3/f;LZ0/a;LQ0/a;Lo/a;Lcom/adguard/android/management/filtering/a;LJ/i;LI0/d;Lj1/c;Lx/a;LD1/h;Lm3/N;)V */
    public static void initialize(Object self, Object dnsFilteringManager, Object protectionSettingsManager, Object vpnSettingsManager, Object privateDnsConflictManager, Object samsungPayManager, Object processManager, Object androidPermissionManager, Object filteringManager, Object httpsFilteringManager, Object outboundProxyManager, Object uiSettingsManager, Object distributionManager, Object links, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsFilteringManager, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(protectionSettingsManager, o0);
        o0 = "vpnSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(vpnSettingsManager, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.Intrinsics.g(privateDnsConflictManager, o0);
        o0 = "samsungPayManager";
        api.kotlin.jvm.internal.Intrinsics.g(samsungPayManager, o0);
        o0 = "processManager";
        api.kotlin.jvm.internal.Intrinsics.g(processManager, o0);
        o0 = "androidPermissionManager";
        api.kotlin.jvm.internal.Intrinsics.g(androidPermissionManager, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(httpsFilteringManager, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.Intrinsics.g(outboundProxyManager, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(uiSettingsManager, o0);
        o0 = "distributionManager";
        api.kotlin.jvm.internal.Intrinsics.g(distributionManager, o0);
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.a0) self).dnsFilteringManager = dnsFilteringManager;
        ((api.o2.a0) self).protectionSettingsManager = protectionSettingsManager;
        ((api.o2.a0) self).vpnSettingsManager = vpnSettingsManager;
        ((api.o2.a0) self).privateDnsConflictManager = privateDnsConflictManager;
        ((api.o2.a0) self).samsungPayManager = samsungPayManager;
        ((api.o2.a0) self).processManager = processManager;
        ((api.o2.a0) self).androidPermissionManager = androidPermissionManager;
        ((api.o2.a0) self).filteringManager = filteringManager;
        ((api.o2.a0) self).httpsFilteringManager = httpsFilteringManager;
        ((api.o2.a0) self).outboundProxyManager = outboundProxyManager;
        ((api.o2.a0) self).uiSettingsManager = uiSettingsManager;
        ((api.o2.a0) self).distributionManager = distributionManager;
        ((api.o2.a0) self).links = links;
        ((api.o2.a0) self).threading = threading;
        dnsFilteringManager = api.z1.StorageKey.DnsEnabled;
        protectionSettingsManager = api.z1.StorageKey.RoutingMode;
        dnsFilteringManager = new api.z1.StorageKey[] {(api.z1.StorageKey) dnsFilteringManager, (api.z1.StorageKey) protectionSettingsManager};
        dnsFilteringManager = api.f7.V.i(dnsFilteringManager);
        ((api.o2.a0) self).dnsNoteKeys = dnsFilteringManager;
        return;
    }

    /** A(Lo2/a0;Lo2/z0;Landroid/content/Context;LY0/c;)Lo2/O$a; */
    public static Object A(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.o2.a0) arg1).a0(arg2, arg3, arg4);
        return arg1;
    }

    /** B(Lo2/a0;Lcom/adguard/android/storage/RoutingMode;)Lo2/F0; */
    public static Object B(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o2.a0) arg1).b0(arg2);
        return arg1;
    }

    /** O(Lo2/a0;Lo2/K0;Lo2/v0;Lo2/O$b;Lt7/o;Lt7/a;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;ILjava/lang/Object;)Lo2/y0; */
    public static Object O(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, int arg11, Object arg12) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg11;
                    i1 = i0 & 32;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o9 = o2;
                    block = 3; continue;
                case 2:
                    o9 = arg7;
                case 3:
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o10 = o2;
                    block = 6; continue;
                case 5:
                    o10 = arg8;
                case 6:
                    i1 = i0 & 128;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = api.f7.V.d();
                    o11 = o1;
                    block = 9; continue;
                case 8:
                    o11 = arg9;
                case 9:
                    i0 = i0 & 256;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = api.f7.V.d();
                    o12 = o0;
                    block = 12; continue;
                case 11:
                    o12 = arg10;
                case 12:
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    o8 = arg6;
                    o0 = ((api.o2.a0) o3).N(o4, o5, o6, o7, o8, o9, o10, o11, o12);
                    return o0;
            }
        }
    }

    /** Q(Lo2/a0;Lo2/K0;Lo2/v0;Lo2/t0;Lo2/p0;Ljava/lang/Integer;ILjava/lang/Object;)Lo2/y0; */
    public static Object Q(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, iA4 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg7 & 8;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    o5 = o0;
                    block = 3; continue;
                case 2:
                    o5 = arg5;
                case 3:
                    iA4 = arg7 & 16;
                    if (iA4 == 0) { block = 5; continue; }
                case 4:
                    o6 = o0;
                    block = 6; continue;
                case 5:
                    o6 = arg6;
                case 6:
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    arg1 = ((api.o2.a0) o1).P(o2, o3, o4, o5, o6);
                    return arg1;
            }
        }
    }

    /** S(Lo2/a0;Lo2/K0;Lo2/v0;Lo2/t0$g;Lo2/p0;Ljava/lang/Integer;ILjava/lang/Object;)Lo2/y0; */
    public static Object S(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, iA4 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg7 & 8;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    o5 = o0;
                    block = 3; continue;
                case 2:
                    o5 = arg5;
                case 3:
                    iA4 = arg7 & 16;
                    if (iA4 == 0) { block = 5; continue; }
                case 4:
                    o6 = o0;
                    block = 6; continue;
                case 5:
                    o6 = arg6;
                case 6:
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    arg1 = ((api.o2.a0) o1).R(o2, o3, o4, o5, o6);
                    return arg1;
            }
        }
    }

    /** U(Lo2/a0;Lo2/K0;Lo2/v0;Lo2/t0;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Ljava/util/Set;Ljava/util/Set;ILjava/lang/Object;)Lo2/y0; */
    public static Object U(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, int arg10, Object arg11) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg10;
                    i1 = i0 & 16;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o8 = o2;
                    block = 3; continue;
                case 2:
                    o8 = arg6;
                case 3:
                    i1 = i0 & 32;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o9 = o2;
                    block = 6; continue;
                case 5:
                    o9 = arg7;
                case 6:
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = api.f7.V.d();
                    o10 = o1;
                    block = 9; continue;
                case 8:
                    o10 = arg8;
                case 9:
                    i0 = i0 & 128;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = api.f7.V.d();
                    o11 = o0;
                    block = 12; continue;
                case 11:
                    o11 = arg9;
                case 12:
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    o0 = ((api.o2.a0) o3).T(o4, o5, o6, o7, o8, o9, o10, o11);
                    return o0;
            }
        }
    }

    /** c(Lo2/a0;Ljava/lang/String;)Lo2/F0; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o2.a0) arg1).C(arg2);
        return arg1;
    }

    /** d(Lo2/a0;Lcom/adguard/android/storage/RoutingMode;)Lo2/F0; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o2.a0) arg1).D(arg2);
        return arg1;
    }

    /** e(Lo2/a0;Landroid/content/Context;Ly/c;LY0/c;Lw3/f;Lt7/a;)Lo2/O$a; */
    public static Object e(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = ((api.o2.a0) arg1).F(arg2, arg3, arg4, arg5, arg6);
        return arg1;
    }

    /** f(Lo2/a0;ZLcom/adguard/android/storage/RoutingMode;Z)Lo2/F0; */
    public static Object f(Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        arg1 = ((api.o2.a0) arg1).G(arg2, arg3, arg4);
        return arg1;
    }

    /** g(Lo2/a0;Ljava/util/List;)Ljava/util/List; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o2.a0) arg1).H(arg2);
        return arg1;
    }

    /** h(Lo2/a0;)Lx/a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).distributionManager;
        return arg1;
    }

    /** i(Lo2/a0;)Ly/c; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).dnsFilteringManager;
        return arg1;
    }

    /** j(Lo2/a0;)Lcom/adguard/android/management/filtering/a; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).filteringManager;
        return arg1;
    }

    /** k(Lo2/a0;)LJ/i; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).httpsFilteringManager;
        return arg1;
    }

    /** l(Lo2/a0;)LI0/d; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).outboundProxyManager;
        return arg1;
    }

    /** m(Lo2/a0;)Lw3/f; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).privateDnsConflictManager;
        return arg1;
    }

    /** n(Lo2/a0;)LY0/c; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).protectionSettingsManager;
        return arg1;
    }

    /** o(Lo2/a0;)Lm3/N; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).threading;
        return arg1;
    }

    /** p(Lo2/a0;)Lj1/c; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).uiSettingsManager;
        return arg1;
    }

    /** q(Lo2/a0;)Ll1/a; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.o2.a0) arg1).vpnSettingsManager;
        return arg1;
    }

    /** r(Lo2/a0;ZZ)Lo2/F0; */
    public static Object r(Object arg1, int arg2, int arg3) throws Throwable {
        arg1 = ((api.o2.a0) arg1).I(arg2, arg3);
        return arg1;
    }

    /** s(Lo2/a0;Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;Ljava/util/List;)Lo2/F0; */
    public static Object s(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.o2.a0) arg1).J(arg2, arg3);
        return arg1;
    }

    /** t(Lo2/a0;Lcom/adguard/android/storage/DnsFallbackUpstreamsType;Ljava/util/List;)Lo2/F0; */
    public static Object t(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.o2.a0) arg1).K(arg2, arg3);
        return arg1;
    }

    /** u(Lo2/a0;Lcom/adguard/android/storage/FilterSecureDnsType;)Lo2/F0; */
    public static Object u(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o2.a0) arg1).L(arg2);
        return arg1;
    }

    /** v(Lo2/a0;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)Lo2/F0; */
    public static Object v(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o2.a0) arg1).M(arg2);
        return arg1;
    }

    /** w(Lo2/a0;Landroid/content/Context;LY0/c;)Lo2/O$a; */
    public static Object w(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.o2.a0) arg1).V(arg2, arg3);
        return arg1;
    }

    /** x(Lo2/a0;Lcom/adguard/android/storage/RoutingMode;)Lo2/F0; */
    public static Object x(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.o2.a0) arg1).W(arg2);
        return arg1;
    }

    /** y(Lo2/a0;ZLcom/adguard/android/storage/RoutingMode;Z)Lo2/F0; */
    public static Object y(Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        arg1 = ((api.o2.a0) arg1).Y(arg2, arg3, arg4);
        return arg1;
    }

    /** z(Lo2/a0;ILo2/F0;)Lo2/F0; */
    public static Object z(Object arg1, int arg2, Object arg3) throws Throwable {
        arg1 = ((api.o2.a0) arg1).Z(arg2, arg3);
        return arg1;
    }

    /** C(Ljava/lang/String;)Lo2/F0; */
    public static Object C(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingText$f.$allocate();
        ((api.o2.SettingText$f) o0).$init(arg1, arg1);
        return o0;
    }

    /** D(Lcom/adguard/android/storage/RoutingMode;)Lo2/F0; */
    public static Object D(Object self, Object routingMode) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o2.LowLevelSettingsCatalog$a.e;
                    iA1 = ((api.java.lang.Enum) routingMode).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (iA1 == i0) { block = 7; continue; }
                case 1:
                    if (iA1 == i1) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    routingMode = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) routingMode).$init();
                    throw (Throwable) routingMode;
                case 5:
                    routingMode = api.o2.SettingText$g.$allocate();
                    i0 = api.e.l.Vp;
                    ((api.o2.SettingText$g) routingMode).$init(i0, o2, i1, o2);
                case 6:
                    o2 = routingMode;
                    block = 8; continue;
                case 7:
                    routingMode = api.o2.SettingText$g.$allocate();
                    i0 = api.e.l.Vp;
                    ((api.o2.SettingText$g) routingMode).$init(i0, o2, i1, o2);
                    block = 6; continue;
                case 8:
                    return o2;
            }
        }
    }

    /** E()Ljava/util/List; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null, o47 = null, o48 = null, o49 = null, o50 = null, o51 = null, o52 = null, o53 = null, o54 = null, o55 = null, o56 = null, o57 = null, o58 = null, o59 = null, o60 = null, o61 = null, o62 = null, o63 = null, o64 = null, o65 = null, o66 = null, o67 = null, o68 = null, o69 = null, o70 = null, o71 = null, o72 = null, o73 = null, o74 = null, o75 = null, o76 = null, o77 = null, o78 = null, o79 = null, o80 = null, o81 = null, o82 = null, o83 = null, o84 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i14 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o12 = self;
                    o13 = api.o2.SettingCategories.a;
                    o14 = ((api.o2.SettingCategories) o13).getLowLevelDnsFiltering();
                    o15 = ((api.o2.SettingCategories) o13).getLowLevelProtection();
                    o16 = ((api.o2.SettingCategories) o13).getLowLevelLocalVpn();
                    o17 = ((api.o2.SettingCategories) o13).getLowLevelMiscellaneous();
                    o11 = api.o2.LowLevelSettingsCatalog$e.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$e) o11).$init(o12);
                    o2 = api.o2.LowLevelSettingsCatalog$l.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$l) o2).$init(o12);
                    o10 = api.o2.LowLevelSettingsCatalog$h.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$h) o10).$init(o12);
                    o9 = api.o2.LowLevelSettingsCatalog$g.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$g) o9).$init(o12);
                    o3 = api.o2.LowLevelSettingsCatalog$k.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$k) o3).$init(o12);
                    o8 = api.o2.LowLevelSettingsCatalog$d.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$d) o8).$init(o12);
                    o7 = api.o2.LowLevelSettingsCatalog$b.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$b) o7).$init(o12);
                    o6 = api.o2.LowLevelSettingsCatalog$j.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$j) o6).$init(o12);
                    o5 = api.o2.LowLevelSettingsCatalog$c.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$c) o5).$init(o12);
                    o4 = api.o2.LowLevelSettingsCatalog$q1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$q1) o4).$init(o12);
                    o0 = api.o2.SettingKey$d.$allocate();
                    o1 = api.o2.StaticSettingId.NetworkRoutingMode;
                    ((api.o2.SettingKey$d) o0).$init(o1);
                    o29 = api.f7.V.c(o0);
                    o0 = api.o2.SettingKey$d.$allocate();
                    o1 = api.o2.StaticSettingId.HttpsFilteringEnabled;
                    ((api.o2.SettingKey$d) o0).$init(o1);
                    o1 = api.o2.SettingKey$d.$allocate();
                    o18 = o4;
                    o4 = api.o2.StaticSettingId.NetworkHttpsFiltering;
                    ((api.o2.SettingKey$d) o1).$init(o4);
                    o0 = new api.o2.SettingKey$d[] {(api.o2.SettingKey$d) o0, (api.o2.SettingKey$d) o1};
                    o30 = api.f7.V.i(o0);
                    o4 = api.o2.LowLevelSettingsCatalog$f.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$f) o4).$init(o12);
                    o1 = api.o2.LowLevelSettingsCatalog$i.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$i) o1).$init(o12);
                    o19 = api.o2.StaticSettingId.LowLevelDnsUseSystemDnsResolver;
                    o0 = api.o2.LowLevelSettingsCatalog$F.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$F) o0).$init(o12);
                    o20 = o1;
                    o1 = api.o2.LowLevelSettingsCatalog$Q.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$Q) o1).$init(o12);
                    o21 = api.o2.ToggleBehaviors.b(o0, o1);
                    o22 = api.o2.RowDynamic.$allocate();
                    o0 = ((api.o2.a0) o12).dnsNoteKeys;
                    o1 = api.z1.StorageKey.DnsUseSystemDnsResolverForAutomaticDns;
                    o23 = api.f7.V.m(o0, o1);
                    i24 = 153;
                    i25 = 0;
                    o25 = null;
                    i1 = 0;
                    o1 = null;
                    i26 = 0;
                    o26 = null;
                    i27 = 0;
                    o27 = null;
                    i28 = 0;
                    o28 = null;
                    o0 = o22;
                    o31 = o20;
                    o32 = o18;
                    o18 = o4;
                    o4 = o26;
                    o33 = o5;
                    o5 = o27;
                    o34 = o6;
                    o6 = o29;
                    o35 = o7;
                    o7 = o23;
                    o20 = o8;
                    o8 = o28;
                    o36 = o9;
                    i9 = i24;
                    o37 = o10;
                    o10 = o25;
                    ((api.o2.RowDynamic) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o1 = o19;
                    o2 = o14;
                    o3 = o21;
                    o4 = o22;
                    o38 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelDnsFallbackUpstreams;
                    o3 = api.o2.SettingBehavior$d.$allocate();
                    o0 = api.o2.SettingRoute.$allocate();
                    i2 = api.e.f.a5;
                    i10 = 0;
                    o10 = null;
                    i9 = 2;
                    ((api.o2.SettingRoute) o0).$init(i2, o10, i9, o10);
                    ((api.o2.SettingBehavior$d) o3).$init(o0);
                    o4 = api.o2.LowLevelSettingsCatalog$b0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$b0) o4).$init(o12);
                    o0 = ((api.o2.a0) o12).dnsNoteKeys;
                    o2 = api.z1.StorageKey.DnsFallbackUpstreamsType;
                    o0 = api.f7.V.m(o0, o2);
                    o2 = api.z1.StorageKey.DnsFallbackUpstreams;
                    o8 = api.f7.V.m(o0, o2);
                    i19 = 16;
                    i21 = 0;
                    o21 = null;
                    o0 = self;
                    o2 = o14;
                    o6 = o11;
                    o7 = o29;
                    i9 = i19;
                    o69 = o15;
                    o15 = o10;
                    o10 = o21;
                    o39 = api.o2.a0.U(o0, o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    o1 = api.o2.StaticSettingId.LowLevelDnsFallbackDomains;
                    o10 = api.o2.LowLevelSettingActions.a;
                    i0 = api.e.l.bn;
                    i2 = api.e.l.QE;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = api.o2.LowLevelSettingsCatalog$m0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$m0) o3).$init(o12);
                    o3 = ((api.o2.LowLevelSettingActions) o10).h(i0, o2, o3);
                    o9 = ((api.o2.a0) o12).dnsNoteKeys;
                    o4 = api.o2.LowLevelSettingsCatalog$x0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$x0) o4).$init(o12);
                    o5 = api.o2.LowLevelSettingsCatalog$I0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$I0) o5).$init(o12);
                    i19 = 32;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    o2 = o14;
                    o7 = o11;
                    o8 = o29;
                    o83 = o10;
                    i10 = i19;
                    o19 = o11;
                    o11 = o21;
                    o40 = api.o2.a0.O(o0, o1, o2, o3, o4, o5, o6, o7, o8, o9, i10, o11);
                    o11 = api.o2.StaticSettingId.LowLevelDnsDetectSearchDomains;
                    o0 = api.o2.LowLevelSettingsCatalog$T0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$T0) o0).$init(o12);
                    o1 = api.o2.LowLevelSettingsCatalog$e1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$e1) o1).$init(o12);
                    o21 = api.o2.ToggleBehaviors.b(o0, o1);
                    o22 = api.o2.RowDynamic.$allocate();
                    o0 = ((api.o2.a0) o12).dnsNoteKeys;
                    o1 = api.z1.StorageKey.DnsDetectSearchDomains;
                    o7 = api.f7.V.m(o0, o1);
                    i9 = 153;
                    i10 = 0;
                    o10 = null;
                    i1 = 0;
                    o1 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = o22;
                    o2 = o19;
                    o3 = o20;
                    o6 = o29;
                    ((api.o2.RowDynamic) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    o1 = o11;
                    o2 = o14;
                    o3 = o21;
                    o4 = o22;
                    o41 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelDnsBootstrapUpstreams;
                    o3 = api.o2.SettingBehavior$d.$allocate();
                    o0 = api.o2.SettingRoute.$allocate();
                    i2 = api.e.f.Z4;
                    i11 = 2;
                    ((api.o2.SettingRoute) o0).$init(i2, o15, i11, o15);
                    ((api.o2.SettingBehavior$d) o3).$init(o0);
                    o4 = api.o2.LowLevelSettingsCatalog$p1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$p1) o4).$init(o12);
                    o0 = ((api.o2.a0) o12).dnsNoteKeys;
                    o2 = api.z1.StorageKey.DnsBootstrapUpstreamsType;
                    o0 = api.f7.V.m(o0, o2);
                    o2 = api.z1.StorageKey.DnsBootstrapUpstreams;
                    o8 = api.f7.V.m(o0, o2);
                    i9 = 16;
                    o0 = self;
                    o2 = o14;
                    o6 = o19;
                    o7 = o29;
                    o42 = api.o2.a0.U(o0, o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    o1 = api.o2.StaticSettingId.LowLevelDnsAdBlockRulesBlockingMode;
                    o3 = api.o2.SettingBehavior$d.$allocate();
                    o0 = api.o2.SettingRoute.$allocate();
                    i2 = api.e.f.Y4;
                    o4 = api.o2.LowLevelSettingsCatalog$v.e;
                    ((api.o2.SettingRoute) o0).$init(i2, o4);
                    ((api.o2.SettingBehavior$d) o3).$init(o0);
                    o4 = api.o2.LowLevelSettingsCatalog$w.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$w) o4).$init(o12);
                    o0 = ((api.o2.a0) o12).dnsNoteKeys;
                    o2 = api.z1.StorageKey.DnsAdBlockingRulesBlockingType;
                    o8 = api.f7.V.m(o0, o2);
                    o0 = self;
                    o2 = o14;
                    o43 = api.o2.a0.U(o0, o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    o1 = api.o2.StaticSettingId.LowLevelDnsHostsRulesBlockingMode;
                    o3 = api.o2.SettingBehavior$d.$allocate();
                    o0 = api.o2.SettingRoute.$allocate();
                    i2 = api.e.f.Y4;
                    o4 = api.o2.LowLevelSettingsCatalog$x.e;
                    ((api.o2.SettingRoute) o0).$init(i2, o4);
                    ((api.o2.SettingBehavior$d) o3).$init(o0);
                    o4 = api.o2.LowLevelSettingsCatalog$y.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$y) o4).$init(o12);
                    o0 = ((api.o2.a0) o12).dnsNoteKeys;
                    o2 = api.z1.StorageKey.DnsHostsRulesBlockingType;
                    o8 = api.f7.V.m(o0, o2);
                    o0 = self;
                    o2 = o14;
                    o44 = api.o2.a0.U(o0, o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    o1 = api.o2.StaticSettingId.LowLevelDnsRequestTimeout;
                    i0 = api.e.l.nn;
                    i2 = api.e.l.jo;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = api.o2.LowLevelSettingsCatalog$z.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$z) o3).$init(o12);
                    o10 = o83;
                    o3 = ((api.o2.LowLevelSettingActions) o10).i(i0, o2, o3);
                    o0 = ((api.o2.a0) o12).dnsNoteKeys;
                    o2 = api.z1.StorageKey.DnsRequestTimeout;
                    o9 = api.f7.V.m(o0, o2);
                    o4 = api.o2.LowLevelSettingsCatalog$A.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$A) o4).$init(o12);
                    o5 = api.o2.LowLevelSettingsCatalog$B.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$B) o5).$init(o12);
                    o6 = api.o2.LowLevelSettingsCatalog$C.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$C) o6).$init(o12);
                    o0 = self;
                    o2 = o14;
                    o7 = o19;
                    o8 = o29;
                    o45 = ((api.o2.a0) o0).N(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    o1 = api.o2.StaticSettingId.LowLevelDnsBlockedResponseTtl;
                    i3 = api.e.l.pn;
                    o5 = api.o2.LowLevelSettingsCatalog$D.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$D) o5).$init(o12);
                    i6 = 2;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = o10;
                    o3 = api.o2.LowLevelSettingActions.j(o2, i3, o4, o5, i6, o7);
                    o0 = ((api.o2.a0) o12).dnsNoteKeys;
                    o2 = api.z1.StorageKey.DnsBlockedResponseTtlSecs;
                    o9 = api.f7.V.m(o0, o2);
                    o4 = api.o2.LowLevelSettingsCatalog$E.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$E) o4).$init(o12);
                    o5 = api.o2.LowLevelSettingsCatalog$G.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$G) o5).$init(o12);
                    o6 = api.o2.LowLevelSettingsCatalog$H.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$H) o6).$init(o12);
                    o0 = self;
                    o2 = o14;
                    o7 = o19;
                    o46 = ((api.o2.a0) o0).N(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    o1 = api.o2.StaticSettingId.LowLevelDnsCacheSize;
                    i3 = api.e.l.Ym;
                    o5 = api.o2.LowLevelSettingsCatalog$I.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$I) o5).$init(o12);
                    i6 = 2;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = o10;
                    o3 = api.o2.LowLevelSettingActions.j(o2, i3, o4, o5, i6, o7);
                    o0 = ((api.o2.a0) o12).dnsNoteKeys;
                    o2 = api.z1.StorageKey.DnsCacheSize;
                    o9 = api.f7.V.m(o0, o2);
                    o4 = api.o2.LowLevelSettingsCatalog$J.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$J) o4).$init(o12);
                    o5 = api.o2.LowLevelSettingsCatalog$K.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$K) o5).$init(o12);
                    o6 = api.o2.LowLevelSettingsCatalog$L.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$L) o6).$init(o12);
                    o0 = self;
                    o2 = o14;
                    o7 = o19;
                    o47 = ((api.o2.a0) o0).N(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    o21 = api.o2.StaticSettingId.LowLevelDnsBlockEch;
                    o0 = api.o2.LowLevelSettingsCatalog$M.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$M) o0).$init(o12);
                    o1 = api.o2.LowLevelSettingsCatalog$N.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$N) o1).$init(o12);
                    o22 = api.o2.ToggleBehaviors.b(o0, o1);
                    o23 = api.o2.RowDynamic.$allocate();
                    o0 = ((api.o2.a0) o12).dnsNoteKeys;
                    o1 = api.z1.StorageKey.DnsBlockEch;
                    o7 = api.f7.V.m(o0, o1);
                    i9 = 145;
                    i24 = 0;
                    o24 = null;
                    i1 = 0;
                    o1 = null;
                    i5 = 0;
                    o5 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = o23;
                    o2 = o19;
                    o3 = o20;
                    o4 = o18;
                    o6 = o29;
                    o84 = o10;
                    o10 = o24;
                    ((api.o2.RowDynamic) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    o1 = o21;
                    o2 = o14;
                    o3 = o22;
                    o4 = o23;
                    o48 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o21 = api.o2.StaticSettingId.LowLevelDnsTryHttp3ForDoH;
                    o0 = api.o2.LowLevelSettingsCatalog$O.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$O) o0).$init(o12);
                    o1 = api.o2.LowLevelSettingsCatalog$P.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$P) o1).$init(o12);
                    o22 = api.o2.ToggleBehaviors.b(o0, o1);
                    o23 = api.o2.RowDynamic.$allocate();
                    o0 = ((api.o2.a0) o12).dnsNoteKeys;
                    o1 = api.z1.StorageKey.TryHttp3ForDoH;
                    o7 = api.f7.V.m(o0, o1);
                    i10 = 0;
                    o10 = null;
                    i1 = 0;
                    o1 = null;
                    o0 = o23;
                    o2 = o19;
                    o3 = o20;
                    o4 = o18;
                    o6 = o29;
                    ((api.o2.RowDynamic) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    o1 = o21;
                    o2 = o14;
                    o3 = o22;
                    o4 = o23;
                    o49 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o21 = api.o2.StaticSettingId.LowLevelDnsServfailOnUpstreamsFailure;
                    o0 = api.o2.LowLevelSettingsCatalog$R.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$R) o0).$init(o12);
                    o1 = api.o2.LowLevelSettingsCatalog$S.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$S) o1).$init(o12);
                    o22 = api.o2.ToggleBehaviors.b(o0, o1);
                    o23 = api.o2.RowDynamic.$allocate();
                    o0 = ((api.o2.a0) o12).dnsNoteKeys;
                    o1 = api.z1.StorageKey.EnableServfailOnUpstreamsFailure;
                    o7 = api.f7.V.m(o0, o1);
                    i1 = 0;
                    o1 = null;
                    o0 = o23;
                    o2 = o19;
                    o3 = o20;
                    o4 = o18;
                    o6 = o29;
                    ((api.o2.RowDynamic) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    o1 = o21;
                    o2 = o14;
                    o3 = o22;
                    o4 = o23;
                    o50 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o21 = api.o2.StaticSettingId.LowLevelDnsFallbackForNonFallbackDomains;
                    o0 = api.o2.LowLevelSettingsCatalog$T.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$T) o0).$init(o12);
                    o1 = api.o2.LowLevelSettingsCatalog$U.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$U) o1).$init(o12);
                    o22 = api.o2.ToggleBehaviors.b(o0, o1);
                    o23 = api.o2.RowDynamic.$allocate();
                    o0 = ((api.o2.a0) o12).dnsNoteKeys;
                    o1 = api.z1.StorageKey.EnableFallbackForNonFallbackDomains;
                    o7 = api.f7.V.m(o0, o1);
                    i1 = 0;
                    o1 = null;
                    o0 = o23;
                    o2 = o19;
                    o3 = o20;
                    o4 = o18;
                    o6 = o29;
                    ((api.o2.RowDynamic) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    o1 = o21;
                    o2 = o14;
                    o3 = o22;
                    o4 = o23;
                    o51 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o21 = api.o2.StaticSettingId.LowLevelDnsUpstreamsValidation;
                    o0 = api.o2.LowLevelSettingsCatalog$V.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$V) o0).$init(o12);
                    o1 = api.o2.LowLevelSettingsCatalog$W.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$W) o1).$init(o12);
                    o22 = api.o2.ToggleBehaviors.b(o0, o1);
                    o23 = api.o2.RowDynamic.$allocate();
                    o0 = ((api.o2.a0) o12).dnsNoteKeys;
                    o1 = api.z1.StorageKey.EnableUpstreamsValidation;
                    o7 = api.f7.V.m(o0, o1);
                    i1 = 0;
                    o1 = null;
                    o0 = o23;
                    o2 = o19;
                    o3 = o20;
                    o4 = o18;
                    o6 = o29;
                    ((api.o2.RowDynamic) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    o1 = o21;
                    o2 = o14;
                    o3 = o22;
                    o4 = o23;
                    o52 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelDnsFilterSecureDns;
                    o0 = api.o2.SettingRoute.$allocate();
                    i2 = api.e.f.d5;
                    ((api.o2.SettingRoute) o0).$init(i2, o15, i11, o15);
                    o2 = api.o2.LowLevelSettingsCatalog$X.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$X) o2).$init(o12);
                    o3 = api.o2.LowLevelSettingsCatalog$Y.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$Y) o3).$init(o12);
                    o3 = api.o2.ToggleBehaviors.a(o0, o2, o3);
                    o4 = api.o2.LowLevelSettingsCatalog$Z.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$Z) o4).$init(o12);
                    o0 = ((api.o2.a0) o12).dnsNoteKeys;
                    o2 = api.z1.StorageKey.FilterSecureDnsEnabled;
                    o0 = api.f7.V.m(o0, o2);
                    o2 = api.z1.StorageKey.FilterSecureDnsType;
                    o8 = api.f7.V.m(o0, o2);
                    o0 = self;
                    o2 = o14;
                    o5 = o20;
                    o6 = o19;
                    o7 = o29;
                    o53 = ((api.o2.a0) o0).T(o1, o2, o3, o4, o5, o6, o7, o8);
                    o21 = api.o2.StaticSettingId.LowLevelDnsPostQuantumCryptography;
                    o0 = api.o2.LowLevelSettingsCatalog$a0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$a0) o0).$init(o12);
                    o1 = api.o2.LowLevelSettingsCatalog$c0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$c0) o1).$init(o12);
                    o22 = api.o2.ToggleBehaviors.b(o0, o1);
                    o23 = api.o2.RowDynamic.$allocate();
                    o0 = ((api.o2.a0) o12).dnsNoteKeys;
                    o1 = api.z1.StorageKey.PostQuantumCryptographyEnabled;
                    o7 = api.f7.V.m(o0, o1);
                    i1 = 0;
                    o1 = null;
                    i5 = 0;
                    o5 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = o23;
                    o2 = o19;
                    o3 = o20;
                    o4 = o18;
                    o6 = o29;
                    ((api.o2.RowDynamic) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    o1 = o21;
                    o2 = o14;
                    o3 = o22;
                    o4 = o23;
                    o54 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelFilteringHarCapture;
                    o2 = ((api.o2.SettingCategories) o13).getLowLevelFiltering();
                    o0 = api.o2.LowLevelSettingsCatalog$d0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$d0) o0).$init(o12);
                    o3 = api.o2.LowLevelSettingsCatalog$e0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$e0) o3).$init(o12);
                    o3 = api.o2.ToggleBehaviors.b(o0, o3);
                    o4 = api.o2.RowDynamic.$allocate();
                    o0 = api.z1.StorageKey.WriteHAR;
                    o25 = api.f7.V.c(o0);
                    i27 = 191;
                    i19 = 0;
                    o19 = null;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    i22 = 0;
                    o22 = null;
                    i23 = 0;
                    o23 = null;
                    o18 = o4;
                    ((api.o2.RowDynamic) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    i0 = api.e.l.jp;
                    o5 = api.java.lang.Integer.valueOf(i0);
                    o0 = self;
                    o55 = ((api.o2.a0) o0).R(o1, o2, o3, o4, o5);
                    o1 = api.o2.StaticSettingId.LowLevelHttpsEnableEch;
                    o2 = ((api.o2.SettingCategories) o13).getLowLevelHttpsFiltering();
                    o0 = api.o2.LowLevelSettingsCatalog$f0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$f0) o0).$init(o12);
                    o3 = api.o2.LowLevelSettingsCatalog$g0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$g0) o3).$init(o12);
                    o3 = api.o2.ToggleBehaviors.b(o0, o3);
                    o4 = api.o2.RowDynamic.$allocate();
                    o8 = api.z1.StorageKey.HttpsFilteringEnabled;
                    o0 = api.z1.StorageKey.EnableECH;
                    o0 = new api.z1.StorageKey[] {(api.z1.StorageKey) o8, (api.z1.StorageKey) o0};
                    o25 = api.f7.V.i(o0);
                    i27 = 145;
                    o18 = o4;
                    o20 = o37;
                    o21 = o36;
                    o22 = o31;
                    o24 = o30;
                    ((api.o2.RowDynamic) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o56 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelHttpsOcspCheck;
                    o2 = ((api.o2.SettingCategories) o13).getLowLevelHttpsFiltering();
                    o0 = api.o2.LowLevelSettingsCatalog$h0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$h0) o0).$init(o12);
                    o3 = api.o2.LowLevelSettingsCatalog$i0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$i0) o3).$init(o12);
                    o3 = api.o2.ToggleBehaviors.b(o0, o3);
                    o4 = api.o2.RowDynamic.$allocate();
                    o0 = api.z1.StorageKey.EnableOSCP;
                    o0 = new api.z1.StorageKey[] {(api.z1.StorageKey) o8, (api.z1.StorageKey) o0};
                    o25 = api.f7.V.i(o0);
                    o18 = o4;
                    ((api.o2.RowDynamic) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    o0 = self;
                    o57 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelHttpsHttp3Filtering;
                    o2 = ((api.o2.SettingCategories) o13).getLowLevelHttpsFiltering();
                    o0 = api.o2.LowLevelSettingsCatalog$j0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$j0) o0).$init(o12);
                    o3 = api.o2.LowLevelSettingsCatalog$k0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$k0) o3).$init(o12);
                    o3 = api.o2.ToggleBehaviors.b(o0, o3);
                    o4 = api.o2.RowDynamic.$allocate();
                    o0 = api.z1.StorageKey.Http3FilteringEnabled;
                    o0 = new api.z1.StorageKey[] {(api.z1.StorageKey) o8, (api.z1.StorageKey) o0};
                    o25 = api.f7.V.i(o0);
                    o18 = o4;
                    ((api.o2.RowDynamic) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    o0 = self;
                    o58 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelProxyFilterDnsRequests;
                    o2 = ((api.o2.SettingCategories) o13).getLowLevelOutboundProxy();
                    o0 = api.o2.LowLevelSettingsCatalog$l0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$l0) o0).$init(o12);
                    o3 = api.o2.LowLevelSettingsCatalog$n0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$n0) o3).$init(o12);
                    o3 = api.o2.ToggleBehaviors.b(o0, o3);
                    o4 = api.o2.RowDynamic.$allocate();
                    o0 = api.z1.StorageKey.OutboundProxyAllowToFilterDnsRequests;
                    o25 = api.f7.V.c(o0);
                    i27 = 191;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    i22 = 0;
                    o22 = null;
                    i24 = 0;
                    o24 = null;
                    o18 = o4;
                    ((api.o2.RowDynamic) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    o0 = self;
                    o59 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelProtectionPortRanges;
                    o0 = ((api.o2.a0) o12).protectionSettingsManager;
                    o13 = o84;
                    o3 = ((api.o2.LowLevelSettingActions) o13).k(o0);
                    o4 = api.o2.LowLevelSettingsCatalog$o0.e;
                    o5 = api.o2.LowLevelSettingsCatalog$p0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$p0) o5).$init(o12);
                    i10 = 480;
                    i14 = 0;
                    o14 = null;
                    i6 = 0;
                    o6 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o0 = self;
                    o2 = o69;
                    o11 = o14;
                    o60 = api.o2.a0.O(o0, o1, o2, o3, o4, o5, o6, o7, o8, o9, i10, o11);
                    o1 = api.o2.StaticSettingId.LowLevelProtectionRemovedHtmlLog;
                    o0 = api.o2.LowLevelSettingsCatalog$q0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$q0) o0).$init(o12);
                    o2 = api.o2.LowLevelSettingsCatalog$r0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$r0) o2).$init(o12);
                    o3 = api.o2.ToggleBehaviors.b(o0, o2);
                    o4 = api.o2.RowDynamic.$allocate();
                    o0 = api.z1.StorageKey.RemovedHtmlLogEnabled;
                    o25 = api.f7.V.c(o0);
                    o18 = o4;
                    ((api.o2.RowDynamic) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    i6 = 16;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o2 = o69;
                    o61 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelProtectionScriptletsDebugging;
                    o0 = api.o2.LowLevelSettingsCatalog$s0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$s0) o0).$init(o12);
                    o2 = api.o2.LowLevelSettingsCatalog$t0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$t0) o2).$init(o12);
                    o3 = api.o2.ToggleBehaviors.b(o0, o2);
                    o4 = api.o2.RowDynamic.$allocate();
                    o0 = api.z1.StorageKey.ScriptletsDebuggingEnabled;
                    o25 = api.f7.V.c(o0);
                    o18 = o4;
                    ((api.o2.RowDynamic) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    o0 = self;
                    o2 = o69;
                    o62 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelProtectionExcludedApps;
                    i0 = api.e.l.Zm;
                    i2 = api.e.l.an;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = api.o2.LowLevelSettingsCatalog$u0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$u0) o3).$init(o12);
                    o3 = ((api.o2.LowLevelSettingActions) o13).h(i0, o2, o3);
                    o14 = api.z1.StorageKey.RoutingMode;
                    o9 = api.f7.V.c(o14);
                    o4 = api.o2.LowLevelSettingsCatalog$v0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$v0) o4).$init(o12);
                    o5 = api.o2.LowLevelSettingsCatalog$w0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$w0) o5).$init(o12);
                    i10 = 32;
                    i11 = 0;
                    o11 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    o2 = o69;
                    o7 = o34;
                    o8 = o29;
                    o63 = api.o2.a0.O(o0, o1, o2, o3, o4, o5, o6, o7, o8, o9, i10, o11);
                    o1 = api.o2.StaticSettingId.LowLevelProtectionBypassQuicPackages;
                    i0 = api.e.l.ln;
                    i2 = api.e.l.mn;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = api.o2.LowLevelSettingsCatalog$y0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$y0) o3).$init(o12);
                    o3 = ((api.o2.LowLevelSettingActions) o13).h(i0, o2, o3);
                    o4 = api.o2.LowLevelSettingsCatalog$z0.e;
                    o5 = api.o2.LowLevelSettingsCatalog$A0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$A0) o5).$init(o12);
                    i10 = 480;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o0 = self;
                    o2 = o69;
                    o64 = api.o2.a0.O(o0, o1, o2, o3, o4, o5, o6, o7, o8, o9, i10, o11);
                    o1 = api.o2.StaticSettingId.LowLevelProtectionReconfigureAutoProxy;
                    o0 = api.o2.LowLevelSettingsCatalog$B0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$B0) o0).$init(o12);
                    o2 = api.o2.LowLevelSettingsCatalog$C0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$C0) o2).$init(o12);
                    o3 = api.o2.ToggleBehaviors.b(o0, o2);
                    o4 = api.o2.RowDynamic.$allocate();
                    o0 = api.z1.StorageKey.ReconfigureAutoProxyOnNetworkChange;
                    o0 = new api.z1.StorageKey[] {(api.z1.StorageKey) o14, (api.z1.StorageKey) o0};
                    o25 = api.f7.V.i(o0);
                    i27 = 153;
                    o18 = o4;
                    o20 = o33;
                    o21 = o35;
                    o24 = o29;
                    ((api.o2.RowDynamic) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    i6 = 16;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o2 = o69;
                    o65 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelProtectionIpv6Filtering;
                    o0 = api.o2.LowLevelSettingsCatalog$D0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$D0) o0).$init(o12);
                    o2 = api.o2.LowLevelSettingsCatalog$E0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$E0) o2).$init(o12);
                    o3 = api.o2.ToggleBehaviors.b(o0, o2);
                    o4 = api.o2.RowDynamic.$allocate();
                    o0 = api.z1.StorageKey.IPv6FilteringEnabled;
                    o25 = api.f7.V.c(o0);
                    i27 = 191;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    i24 = 0;
                    o24 = null;
                    o18 = o4;
                    ((api.o2.RowDynamic) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    o0 = self;
                    o2 = o69;
                    o66 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelProtectionExcludedIpv4Routes;
                    i0 = api.e.l.dn;
                    i2 = api.e.l.fn;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = api.o2.LowLevelSettingsCatalog$F0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$F0) o3).$init(o12);
                    o3 = ((api.o2.LowLevelSettingActions) o13).h(i0, o2, o3);
                    o9 = api.f7.V.c(o14);
                    o4 = api.o2.LowLevelSettingsCatalog$G0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$G0) o4).$init(o12);
                    o5 = api.o2.LowLevelSettingsCatalog$H0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$H0) o5).$init(o12);
                    i10 = 32;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    o2 = o69;
                    o7 = o34;
                    o8 = o29;
                    o67 = api.o2.a0.O(o0, o1, o2, o3, o4, o5, o6, o7, o8, o9, i10, o11);
                    o1 = api.o2.StaticSettingId.LowLevelProtectionExcludedIpv6Routes;
                    i0 = api.e.l.dn;
                    i2 = api.e.l.hn;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = api.o2.LowLevelSettingsCatalog$J0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$J0) o3).$init(o12);
                    o3 = ((api.o2.LowLevelSettingActions) o13).h(i0, o2, o3);
                    o9 = api.f7.V.c(o14);
                    o4 = api.o2.LowLevelSettingsCatalog$K0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$K0) o4).$init(o12);
                    o5 = api.o2.LowLevelSettingsCatalog$L0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$L0) o5).$init(o12);
                    o0 = self;
                    o2 = o69;
                    o68 = api.o2.a0.O(o0, o1, o2, o3, o4, o5, o6, o7, o8, o9, i10, o11);
                    o1 = api.o2.StaticSettingId.LowLevelProtectionTcpKeepAlive;
                    o0 = api.o2.SettingRoute.$allocate();
                    i2 = api.e.f.b5;
                    i3 = 2;
                    ((api.o2.SettingRoute) o0).$init(i2, o15, i3, o15);
                    o2 = api.o2.LowLevelSettingsCatalog$M0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$M0) o2).$init(o12);
                    o3 = api.o2.LowLevelSettingsCatalog$N0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$N0) o3).$init(o12);
                    o3 = api.o2.ToggleBehaviors.a(o0, o2, o3);
                    o4 = api.o2.RowDynamic.$allocate();
                    o0 = api.o2.LowLevelSettingsCatalog$O0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$O0) o0).$init(o12);
                    o2 = api.z1.StorageKey.TcpKeepAliveProbes;
                    o5 = api.z1.StorageKey.TcpKeepAliveIdleTimeSeconds;
                    o6 = api.z1.StorageKey.TcpKeepAliveTimeoutSeconds;
                    o2 = new api.z1.StorageKey[] {(api.z1.StorageKey) o2, (api.z1.StorageKey) o5, (api.z1.StorageKey) o6};
                    o25 = api.f7.V.i(o2);
                    i27 = 190;
                    o18 = o4;
                    o19 = o0;
                    ((api.o2.RowDynamic) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o2 = o69;
                    o69 = api.o2.a0.Q(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelVpnRevocationRecoveryDelay;
                    i3 = api.e.l.Xm;
                    o5 = api.o2.LowLevelSettingsCatalog$P0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$P0) o5).$init(o12);
                    i6 = 2;
                    i4 = 0;
                    o4 = null;
                    o2 = o13;
                    o3 = api.o2.LowLevelSettingActions.j(o2, i3, o4, o5, i6, o7);
                    o0 = api.z1.StorageKey.VpnRevocationRecoveryDelay;
                    o0 = new api.z1.StorageKey[] {(api.z1.StorageKey) o14, (api.z1.StorageKey) o0};
                    o9 = api.f7.V.i(o0);
                    o4 = api.o2.LowLevelSettingsCatalog$Q0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$Q0) o4).$init(o12);
                    o5 = api.o2.LowLevelSettingsCatalog$R0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$R0) o5).$init(o12);
                    o6 = api.o2.LowLevelSettingsCatalog$S0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$S0) o6).$init(o12);
                    o0 = self;
                    o2 = o16;
                    o7 = o32;
                    o70 = ((api.o2.a0) o0).N(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    o1 = api.o2.StaticSettingId.LowLevelVpnRevocationRecoveryRescheduleDelay;
                    i3 = api.e.l.Xm;
                    o5 = api.o2.LowLevelSettingsCatalog$U0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$U0) o5).$init(o12);
                    i6 = 2;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = o13;
                    o3 = api.o2.LowLevelSettingActions.j(o2, i3, o4, o5, i6, o7);
                    o0 = api.z1.StorageKey.VpnRevocationRecoveryRescheduleDelay;
                    o0 = new api.z1.StorageKey[] {(api.z1.StorageKey) o14, (api.z1.StorageKey) o0};
                    o9 = api.f7.V.i(o0);
                    o4 = api.o2.LowLevelSettingsCatalog$V0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$V0) o4).$init(o12);
                    o5 = api.o2.LowLevelSettingsCatalog$W0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$W0) o5).$init(o12);
                    o6 = api.o2.LowLevelSettingsCatalog$X0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$X0) o6).$init(o12);
                    o0 = self;
                    o2 = o16;
                    o7 = o32;
                    o71 = ((api.o2.a0) o0).N(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    o1 = api.o2.StaticSettingId.LowLevelVpnMtu;
                    i0 = api.e.l.in;
                    i2 = api.e.l.lq;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = api.o2.LowLevelSettingsCatalog$Y0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$Y0) o3).$init(o12);
                    o3 = ((api.o2.LowLevelSettingActions) o13).g(i0, o2, o3);
                    o0 = api.z1.StorageKey.Mtu;
                    o0 = new api.z1.StorageKey[] {(api.z1.StorageKey) o14, (api.z1.StorageKey) o0};
                    o9 = api.f7.V.i(o0);
                    o4 = api.o2.LowLevelSettingsCatalog$Z0.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$Z0) o4).$init(o12);
                    o5 = api.o2.LowLevelSettingsCatalog$a1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$a1) o5).$init(o12);
                    o6 = api.o2.LowLevelSettingsCatalog$b1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$b1) o6).$init(o12);
                    o0 = self;
                    o2 = o16;
                    o72 = ((api.o2.a0) o0).N(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    o1 = api.o2.StaticSettingId.LowLevelVpnWritePcap;
                    o0 = api.o2.LowLevelSettingsCatalog$c1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$c1) o0).$init(o12);
                    o2 = api.o2.LowLevelSettingsCatalog$d1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$d1) o2).$init(o12);
                    o3 = api.o2.ToggleBehaviors.b(o0, o2);
                    o4 = api.o2.RowDynamic.$allocate();
                    o0 = api.z1.StorageKey.WritePcap;
                    o0 = new api.z1.StorageKey[] {(api.z1.StorageKey) o14, (api.z1.StorageKey) o0};
                    o25 = api.f7.V.i(o0);
                    i27 = 157;
                    i19 = 0;
                    o19 = null;
                    o18 = o4;
                    o20 = o32;
                    o24 = o29;
                    ((api.o2.RowDynamic) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o2 = o16;
                    o73 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelVpnIncludeGateway;
                    o0 = api.o2.LowLevelSettingsCatalog$f1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$f1) o0).$init(o12);
                    o2 = api.o2.LowLevelSettingsCatalog$g1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$g1) o2).$init(o12);
                    o3 = api.o2.ToggleBehaviors.b(o0, o2);
                    o4 = api.o2.RowDynamic.$allocate();
                    o0 = api.z1.StorageKey.IncludeGateway;
                    o0 = new api.z1.StorageKey[] {(api.z1.StorageKey) o14, (api.z1.StorageKey) o0};
                    o25 = api.f7.V.i(o0);
                    o18 = o4;
                    ((api.o2.RowDynamic) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    o0 = self;
                    o2 = o16;
                    o74 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelVpnIpv4Address;
                    i0 = api.e.l.en;
                    o2 = api.o2.LowLevelSettingsCatalog$h1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$h1) o2).$init(o12);
                    o3 = ((api.o2.LowLevelSettingActions) o13).d(i0, o2);
                    o0 = api.z1.StorageKey.IPv4Address;
                    o0 = new api.z1.StorageKey[] {(api.z1.StorageKey) o14, (api.z1.StorageKey) o0};
                    o9 = api.f7.V.i(o0);
                    o4 = api.o2.LowLevelSettingsCatalog$i1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$i1) o4).$init(o12);
                    o5 = api.o2.LowLevelSettingsCatalog$j1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$j1) o5).$init(o12);
                    o6 = api.o2.LowLevelSettingsCatalog$k1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$k1) o6).$init(o12);
                    o0 = self;
                    o2 = o16;
                    o7 = o32;
                    o75 = ((api.o2.a0) o0).N(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    o1 = api.o2.StaticSettingId.LowLevelVpnForceIpv4DefaultRoute;
                    o0 = api.o2.LowLevelSettingsCatalog$l1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$l1) o0).$init(o12);
                    o2 = api.o2.LowLevelSettingsCatalog$m1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$m1) o2).$init(o12);
                    o3 = api.o2.ToggleBehaviors.b(o0, o2);
                    o4 = api.o2.RowDynamic.$allocate();
                    o0 = api.z1.StorageKey.ForceIPv4DefaultRoute;
                    o0 = new api.z1.StorageKey[] {(api.z1.StorageKey) o14, (api.z1.StorageKey) o0};
                    o25 = api.f7.V.i(o0);
                    o18 = o4;
                    ((api.o2.RowDynamic) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o2 = o16;
                    o76 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelVpnForceIpv4ComplexRoute;
                    o0 = api.o2.LowLevelSettingsCatalog$n1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$n1) o0).$init(o12);
                    o2 = api.o2.LowLevelSettingsCatalog$o1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$o1) o2).$init(o12);
                    o3 = api.o2.ToggleBehaviors.b(o0, o2);
                    o4 = api.o2.RowDynamic.$allocate();
                    o0 = api.z1.StorageKey.ForceIPv4ComplexRoute;
                    o0 = new api.z1.StorageKey[] {(api.z1.StorageKey) o14, (api.z1.StorageKey) o0};
                    o25 = api.f7.V.i(o0);
                    o18 = o4;
                    ((api.o2.RowDynamic) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    o0 = self;
                    o2 = o16;
                    o77 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelVpnIpv6Address;
                    i0 = api.e.l.gn;
                    o2 = api.o2.LowLevelSettingsCatalog$m.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$m) o2).$init(o12);
                    o3 = ((api.o2.LowLevelSettingActions) o13).d(i0, o2);
                    o0 = api.z1.StorageKey.IPv6Address;
                    o0 = new api.z1.StorageKey[] {(api.z1.StorageKey) o14, (api.z1.StorageKey) o0};
                    o9 = api.f7.V.i(o0);
                    o4 = api.o2.LowLevelSettingsCatalog$n.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$n) o4).$init(o12);
                    o5 = api.o2.LowLevelSettingsCatalog$o.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$o) o5).$init(o12);
                    o6 = api.o2.LowLevelSettingsCatalog$p.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$p) o6).$init(o12);
                    o0 = self;
                    o2 = o16;
                    o7 = o32;
                    o78 = ((api.o2.a0) o0).N(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    o1 = api.o2.StaticSettingId.LowLevelMiscDeveloperTools;
                    o0 = api.o2.LowLevelSettingsCatalog$q.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$q) o0).$init(o12);
                    o2 = api.o2.LowLevelSettingsCatalog$r.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$r) o2).$init(o12);
                    o3 = api.o2.ToggleBehaviors.b(o0, o2);
                    o4 = api.o2.RowDynamic.$allocate();
                    o0 = api.z1.StorageKey.ShowDeveloperToolsOnHomeScreen;
                    o25 = api.f7.V.c(o0);
                    i27 = 191;
                    i20 = 0;
                    o20 = null;
                    i24 = 0;
                    o24 = null;
                    o18 = o4;
                    ((api.o2.RowDynamic) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o2 = o17;
                    o79 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelMiscSimplifiedUiMode;
                    o0 = api.o2.LowLevelSettingsCatalog$s.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$s) o0).$init(o12);
                    o2 = api.o2.LowLevelSettingsCatalog$t.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$t) o2).$init(o12);
                    o3 = api.o2.ToggleBehaviors.b(o0, o2);
                    o4 = api.o2.RowDynamic.$allocate();
                    o0 = api.z1.StorageKey.SimplifiedUiMode;
                    o25 = api.f7.V.c(o0);
                    o18 = o4;
                    ((api.o2.RowDynamic) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    o0 = self;
                    o2 = o17;
                    o80 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelMiscSamsungPayDetection;
                    o0 = ((api.o2.a0) o12).samsungPayManager;
                    o2 = ((api.o2.a0) o12).processManager;
                    o3 = ((api.o2.a0) o12).androidPermissionManager;
                    o4 = ((api.o2.a0) o12).links;
                    o5 = "low_level_preferences";
                    o4 = ((api.D1.Links) o4).m(o5);
                    o3 = ((api.o2.a0) o12).X(o0, o2, o3, o4);
                    o4 = api.o2.RowDynamic.$allocate();
                    o0 = api.z1.StorageKey.EnableSamsungPayDetection;
                    o25 = api.f7.V.c(o0);
                    o18 = o4;
                    ((api.o2.RowDynamic) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o2 = o17;
                    o81 = api.o2.a0.S(o0, o1, o2, o3, o4, o5, i6, o7);
                    o1 = api.o2.StaticSettingId.LowLevelMiscExportDatabase;
                    o3 = api.o2.SettingBehavior$a.$allocate();
                    o0 = api.o2.SettingBehavior$c.$allocate();
                    o2 = api.o2.LowLevelSettingsCatalog$u.e;
                    ((api.o2.SettingBehavior$c) o0).$init(o2);
                    ((api.o2.SettingBehavior$a) o3).$init(o0);
                    i6 = 24;
                    i4 = 0;
                    o4 = null;
                    o0 = self;
                    o2 = o17;
                    o82 = api.o2.a0.Q(o0, o1, o2, o3, o4, o5, i6, o7);
                    o0 = new api.o2.SettingDescriptor[] {(api.o2.SettingDescriptor) o38, (api.o2.SettingDescriptor) o39, (api.o2.SettingDescriptor) o40, (api.o2.SettingDescriptor) o41, (api.o2.SettingDescriptor) o42, (api.o2.SettingDescriptor) o43, (api.o2.SettingDescriptor) o44, (api.o2.SettingDescriptor) o45, (api.o2.SettingDescriptor) o46, (api.o2.SettingDescriptor) o47, (api.o2.SettingDescriptor) o48, (api.o2.SettingDescriptor) o49, (api.o2.SettingDescriptor) o50, (api.o2.SettingDescriptor) o51, (api.o2.SettingDescriptor) o52, (api.o2.SettingDescriptor) o53, (api.o2.SettingDescriptor) o54, (api.o2.SettingDescriptor) o55, (api.o2.SettingDescriptor) o56, (api.o2.SettingDescriptor) o57, (api.o2.SettingDescriptor) o58, (api.o2.SettingDescriptor) o59, (api.o2.SettingDescriptor) o60, (api.o2.SettingDescriptor) o61, (api.o2.SettingDescriptor) o62, (api.o2.SettingDescriptor) o63, (api.o2.SettingDescriptor) o64, (api.o2.SettingDescriptor) o65, (api.o2.SettingDescriptor) o66, (api.o2.SettingDescriptor) o67, (api.o2.SettingDescriptor) o68, (api.o2.SettingDescriptor) o69, (api.o2.SettingDescriptor) o70, (api.o2.SettingDescriptor) o71, (api.o2.SettingDescriptor) o72, (api.o2.SettingDescriptor) o73, (api.o2.SettingDescriptor) o74, (api.o2.SettingDescriptor) o75, (api.o2.SettingDescriptor) o76, (api.o2.SettingDescriptor) o77, (api.o2.SettingDescriptor) o78, (api.o2.SettingDescriptor) o79, (api.o2.SettingDescriptor) o80, (api.o2.SettingDescriptor) o81, (api.o2.SettingDescriptor) o82};
                    o0 = api.f7.q.p(o0);
                    o1 = api.k3.AndroidVersion.a;
                    i1 = ((api.k3.AndroidVersion) o1).isAndroidQOrNewer();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.o2.SettingDescriptor.class);
                    o3 = ((api.o2.SettingDescriptor) o3).getKey();
                    o4 = api.o2.SettingKey$d.$allocate();
                    o5 = api.o2.StaticSettingId.LowLevelDnsUseSystemDnsResolver;
                    ((api.o2.SettingKey$d) o4).$init(o5);
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    i3 = i3 ^ 1;
                    if (i3 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 6:
                    o0 = o1;
                case 7:
                    return o0;
            }
        }
    }

    /** F(Landroid/content/Context;Ly/c;LY0/c;Lw3/f;Lt7/a;)Lo2/O$a; */
    public static Object F(Object self, Object context, Object dnsFilteringManager, Object protectionSettingsManager, Object privateDnsConflictManager, Object onValueWritten) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y.DnsFilteringManager) dnsFilteringManager).d2();
                    i1 = 1;
                    i0 = i0 ^ i1;
                    protectionSettingsManager = ((api.Y0.ProtectionSettingsManager) protectionSettingsManager).w3();
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    privateDnsConflictManager = api.w3.PrivateDnsConflictManager$a.a(privateDnsConflictManager, i2, i1, o3);
                    i4 = (privateDnsConflictManager instanceof api.w3.PrivateDnsConflict$c ? 1 : 0);
                    if (i4 == 0) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    iA4 = (privateDnsConflictManager instanceof api.w3.PrivateDnsConflict$b ? 1 : 0);
                    if (iA4 == 0) { block = 20; continue; }
                case 3:
                    iA4 = api.e.b.E;
                    iA4 = api.y3.ColorExtensions.a(context, iA4);
                    privateDnsConflictManager = api.y3.ColorExtensions.c(iA4, i2);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o2 = api.o2.LowLevelSettingsCatalog$r1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$r1) o2).$init(context);
                    block = 10; continue;
                case 5:
                    o2 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (protectionSettingsManager != o2) { block = 7; continue; }
                case 6:
                    o2 = api.o2.LowLevelSettingsCatalog$s1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$s1) o2).$init(context);
                    block = 10; continue;
                case 7:
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o2 = api.o2.LowLevelSettingsCatalog$t1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$t1) o2).$init(context);
                    block = 10; continue;
                case 9:
                    o2 = o3;
                case 10:
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    protectionSettingsManager = api.o2.LowLevelSettingsCatalog$u1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$u1) protectionSettingsManager).$init(context, privateDnsConflictManager);
                    block = 17; continue;
                case 12:
                    privateDnsConflictManager = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (protectionSettingsManager != privateDnsConflictManager) { block = 14; continue; }
                case 13:
                    protectionSettingsManager = api.o2.LowLevelSettingsCatalog$v1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$v1) protectionSettingsManager).$init(context);
                    block = 17; continue;
                case 14:
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    protectionSettingsManager = api.o2.LowLevelSettingsCatalog$w1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$w1) protectionSettingsManager).$init(context);
                    block = 17; continue;
                case 16:
                    protectionSettingsManager = o3;
                case 17:
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    o3 = api.o2.LowLevelSettingsCatalog$x1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$x1) o3).$init(dnsFilteringManager, self, onValueWritten);
                case 19:
                    context = api.o2.LowLevelSettingActions$a.$allocate();
                    ((api.o2.LowLevelSettingActions$a) context).$init(o2, protectionSettingsManager, o3);
                    return context;
                case 20:
                    context = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) context).$init();
                    throw (Throwable) context;
            }
        }
    }

    /** G(ZLcom/adguard/android/storage/RoutingMode;Z)Lo2/F0; */
    public static Object G(Object self, int dnsModuleEnabled, Object routingMode, int privateDnsDetected) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    if (dnsModuleEnabled != 0) { block = 3; continue; }
                case 1:
                    oA1 = api.o2.SettingText$g.$allocate();
                    iA2 = api.e.l.go;
                    ((api.o2.SettingText$g) oA1).$init(iA2, o1, i0, o1);
                case 2:
                    o1 = oA1;
                    block = 7; continue;
                case 3:
                    oA1 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (routingMode != oA1) { block = 5; continue; }
                case 4:
                    oA1 = api.o2.SettingText$g.$allocate();
                    iA2 = api.e.l.Ip;
                    ((api.o2.SettingText$g) oA1).$init(iA2, o1, i0, o1);
                    block = 2; continue;
                case 5:
                    if (privateDnsDetected == 0) { block = 7; continue; }
                case 6:
                    oA1 = api.o2.SettingText$g.$allocate();
                    iA2 = api.e.l.Qp;
                    ((api.o2.SettingText$g) oA1).$init(iA2, o1, i0, o1);
                    block = 2; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** H(Ljava/util/List;)Ljava/util/List; */
    public static Object H(Object self, Object ranges) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(ranges, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    ranges = ((api.java.lang.Iterable) ranges).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) ranges).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) ranges).next();
                    o1 = bridge.Runtime.cast(o1, api.z1.PortRange.class);
                    i2 = ((api.z1.PortRange) o1).b();
                    i1 = ((api.z1.PortRange) o1).c();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = "..";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(i1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** I(ZZ)Lo2/F0; */
    public static Object I(Object self, int httpsFilteringEnabled, int httpsCaInstalled) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    if (httpsFilteringEnabled != 0) { block = 3; continue; }
                case 1:
                    oA1 = api.o2.SettingText$g.$allocate();
                    httpsCaInstalled = api.e.l.hp;
                    ((api.o2.SettingText$g) oA1).$init(httpsCaInstalled, o1, i0, o1);
                case 2:
                    o1 = oA1;
                    block = 5; continue;
                case 3:
                    if (httpsCaInstalled != 0) { block = 5; continue; }
                case 4:
                    oA1 = api.o2.SettingText$g.$allocate();
                    httpsCaInstalled = api.e.l.gp;
                    ((api.o2.SettingText$g) oA1).$init(httpsCaInstalled, o1, i0, o1);
                    block = 2; continue;
                case 5:
                    return o1;
            }
        }
    }

    /** J(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;Ljava/util/List;)Lo2/F0; */
    public static Object J(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o2.LowLevelSettingsCatalog$a.c;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (iA1 == i0) { block = 9; continue; }
                case 1:
                    if (iA1 != i1) { block = 8; continue; }
                case 2:
                    arg1 = api.f7.q.U0(arg2, i1);
                    iA2 = ((api.java.util.Collection) arg1).isEmpty();
                    iA2 = iA2 ^ i0;
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    o3 = arg1;
                    block = 5; continue;
                case 4:
                    o3 = o2;
                case 5:
                    if (o3 == null) { block = 10; continue; }
                case 6:
                    i10 = 62;
                    i11 = 0;
                    o11 = null;
                    o4 = "\n";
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
                    arg1 = api.f7.q.u0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                    if (arg1 == null) { block = 10; continue; }
                case 7:
                    o2 = ((api.o2.a0) self).C(arg1);
                    block = 10; continue;
                case 8:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.o2.SettingText$g.$allocate();
                    iA2 = api.e.l.Rn;
                    ((api.o2.SettingText$g) arg1).$init(iA2, o2, i1, o2);
                    o2 = arg1;
                case 10:
                    return o2;
            }
        }
    }

    /** K(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;Ljava/util/List;)Lo2/F0; */
    public static Object K(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o2.LowLevelSettingsCatalog$a.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (iA1 == i0) { block = 12; continue; }
                case 1:
                    if (iA1 == i1) { block = 10; continue; }
                case 2:
                    i3 = 3;
                    if (iA1 != i3) { block = 9; continue; }
                case 3:
                    arg1 = api.f7.q.U0(arg2, i1);
                    iA2 = ((api.java.util.Collection) arg1).isEmpty();
                    iA2 = iA2 ^ i0;
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    o3 = arg1;
                    block = 6; continue;
                case 5:
                    o3 = o2;
                case 6:
                    if (o3 == null) { block = 13; continue; }
                case 7:
                    i10 = 62;
                    i11 = 0;
                    o11 = null;
                    o4 = "\n";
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
                    arg1 = api.f7.q.u0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                    if (arg1 == null) { block = 13; continue; }
                case 8:
                    o2 = ((api.o2.a0) self).C(arg1);
                    block = 13; continue;
                case 9:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 10:
                    arg1 = api.o2.SettingText$g.$allocate();
                    iA2 = api.e.l.Wn;
                    ((api.o2.SettingText$g) arg1).$init(iA2, o2, i1, o2);
                case 11:
                    o2 = arg1;
                    block = 13; continue;
                case 12:
                    arg1 = api.o2.SettingText$g.$allocate();
                    iA2 = api.e.l.Rn;
                    ((api.o2.SettingText$g) arg1).$init(iA2, o2, i1, o2);
                    block = 11; continue;
                case 13:
                    return o2;
            }
        }
    }

    /** L(Lcom/adguard/android/storage/FilterSecureDnsType;)Lo2/F0; */
    public static Object L(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o2.LowLevelSettingsCatalog$a.d;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    if (iA1 != i1) { block = 3; continue; }
                case 2:
                    arg1 = api.o2.SettingText$g.$allocate();
                    i0 = api.e.l.co;
                    ((api.o2.SettingText$g) arg1).$init(i0, o2, i1, o2);
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.o2.SettingText$g.$allocate();
                    i0 = api.e.l.bo;
                    ((api.o2.SettingText$g) arg1).$init(i0, o2, i1, o2);
                case 5:
                    return arg1;
            }
        }
    }

    /** M(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)Lo2/F0; */
    public static Object M(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o2.LowLevelSettingsCatalog$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (iA1 == i0) { block = 8; continue; }
                case 1:
                    if (iA1 == i1) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    arg1 = api.o2.SettingText$g.$allocate();
                    i0 = api.e.l.Jm;
                    ((api.o2.SettingText$g) arg1).$init(i0, o2, i1, o2);
                    block = 9; continue;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    arg1 = api.o2.SettingText$g.$allocate();
                    i0 = api.e.l.Mm;
                    ((api.o2.SettingText$g) arg1).$init(i0, o2, i1, o2);
                    block = 9; continue;
                case 7:
                    arg1 = api.o2.SettingText$g.$allocate();
                    i0 = api.e.l.Km;
                    ((api.o2.SettingText$g) arg1).$init(i0, o2, i1, o2);
                    block = 9; continue;
                case 8:
                    arg1 = api.o2.SettingText$g.$allocate();
                    i0 = api.e.l.Lm;
                    ((api.o2.SettingText$g) arg1).$init(i0, o2, i1, o2);
                case 9:
                    return arg1;
            }
        }
    }

    /** N(Lo2/K0;Lo2/v0;Lo2/O$b;Lt7/o;Lt7/a;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;)Lo2/y0; */
    public static Object N(Object self, Object id, Object category, Object spec, Object notes, Object input, Object value, Object note, Object deps, Object storageKeys) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o23 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i16 = 0, i17 = 0, i18 = 0, i21 = 0, i22 = 0, i23 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = id;
                    o9 = value;
                    o0 = api.o2.N.a;
                    i10 = ((api.o2.N) o0).a(o8);
                    o2 = api.o2.SettingKey$d.$allocate();
                    ((api.o2.SettingKey$d) o2).$init(o8);
                    o11 = api.o2.SettingBehavior$a.$allocate();
                    o12 = api.o2.SettingBehavior$c.$allocate();
                    o13 = api.o2.LowLevelSettingsCatalog$y1.$allocate();
                    o0 = o13;
                    o1 = id;
                    o3 = notes;
                    o4 = input;
                    o5 = self;
                    o6 = spec;
                    i7 = i10;
                    ((api.o2.LowLevelSettingsCatalog$y1) o0).$init(o1, o2, o3, o4, o5, o6, i7);
                    ((api.o2.SettingBehavior$c) o12).$init(o13);
                    ((api.o2.SettingBehavior$a) o11).$init(o12);
                    if (o9 == null) { block = 3; continue; }
                case 1:
                    o0 = api.o2.LowLevelSettingsCatalog$z1.$allocate();
                    o12 = self;
                    ((api.o2.LowLevelSettingsCatalog$z1) o0).$init(o12, i10, o9);
                case 2:
                    o14 = o0;
                    block = 4; continue;
                case 3:
                    o12 = self;
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o4 = api.o2.RowDynamic.$allocate();
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i21 = 0;
                    o21 = null;
                    i22 = 156;
                    i23 = 0;
                    o23 = null;
                    o13 = o4;
                    o15 = note;
                    o19 = deps;
                    o20 = storageKeys;
                    ((api.o2.RowDynamic) o13).$init(o14, o15, o16, o17, o18, o19, o20, o21, i22, o23);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o1 = id;
                    o2 = category;
                    o3 = o11;
                    o0 = api.o2.a0.Q(o0, o1, o2, o3, o4, o5, i6, o7);
                    return o0;
            }
        }
    }

    /** P(Lo2/K0;Lo2/v0;Lo2/t0;Lo2/p0;Ljava/lang/Integer;)Lo2/y0; */
    public static Object P(Object self, Object id, Object category, Object behavior, Object dynamic, Object note) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null;
        int i0 = 0, i2 = 0, i4 = 0, i8 = 0, i9 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = id;
                    o1 = api.o2.N.a;
                    o1 = ((api.o2.N) o1).b(o0);
                    o3 = api.o2.SettingKey$d.$allocate();
                    ((api.o2.SettingKey$d) o3).$init(o0);
                    o5 = api.o2.SettingText$g.$allocate();
                    i0 = ((api.o2.Z) o1).b();
                    i2 = 0;
                    o2 = null;
                    i4 = 2;
                    ((api.o2.SettingText$g) o5).$init(i0, o2, i4, o2);
                    o0 = ((api.o2.Z) o1).a();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = api.o2.SettingText$g.$allocate();
                    ((api.o2.SettingText$g) o1).$init(i0, o2, i4, o2);
                    o6 = o1;
                    block = 3; continue;
                case 2:
                    o6 = o2;
                case 3:
                    if (note == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.lang.Number) note).intValue();
                    o1 = api.o2.SettingText$g.$allocate();
                    ((api.o2.SettingText$g) o1).$init(i0, o2, i4, o2);
                    o7 = o1;
                    block = 6; continue;
                case 5:
                    o7 = o2;
                case 6:
                    o0 = api.o2.SettingDescriptor.$allocate();
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 608;
                    i14 = 0;
                    o14 = null;
                    o2 = o0;
                    o4 = category;
                    o10 = behavior;
                    o11 = dynamic;
                    ((api.o2.SettingDescriptor) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, o11, i12, i13, o14);
                    return o0;
            }
        }
    }

    /** R(Lo2/K0;Lo2/v0;Lo2/t0$g;Lo2/p0;Ljava/lang/Integer;)Lo2/y0; */
    public static Object R(Object self, Object id, Object category, Object behavior, Object dynamic, Object note) throws Throwable {
        id = ((api.o2.a0) self).P(id, category, behavior, dynamic, note);
        return id;
    }

    /** T(Lo2/K0;Lo2/v0;Lo2/t0;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Ljava/util/Set;Ljava/util/Set;)Lo2/y0; */
    public static Object T(Object self, Object id, Object category, Object behavior, Object value, Object colorStrategy, Object note, Object deps, Object storageKeys) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i12 = 0, i13 = 0;
        o0 = api.o2.N.a;
        o2 = id;
        i0 = ((api.o2.N) o0).a(o2);
        o14 = api.o2.RowDynamic.$allocate();
        o4 = api.o2.LowLevelSettingsCatalog$A1.$allocate();
        o15 = self;
        o1 = value;
        ((api.o2.LowLevelSettingsCatalog$A1) o4).$init(o15, i0, o1);
        i12 = 152;
        i13 = 0;
        o13 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i11 = 0;
        o11 = null;
        o3 = o14;
        o5 = note;
        o6 = colorStrategy;
        o9 = deps;
        o10 = storageKeys;
        ((api.o2.RowDynamic) o3).$init(o4, o5, o6, o7, o8, o9, o10, o11, i12, o13);
        i7 = 16;
        i6 = 0;
        o6 = null;
        o1 = self;
        o3 = category;
        o4 = behavior;
        o5 = o14;
        o0 = api.o2.a0.Q(o1, o2, o3, o4, o5, o6, i7, o8);
        return o0;
    }

    /** V(Landroid/content/Context;LY0/c;)Lo2/O$a; */
    public static Object V(Object self, Object context, Object protectionSettingsManager) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    protectionSettingsManager = ((api.Y0.ProtectionSettingsManager) protectionSettingsManager).w3();
                    o0 = api.o2.LowLevelSettingsCatalog$a.e;
                    iA2 = ((api.java.lang.Enum) protectionSettingsManager).ordinal();
                    iA2 = ((int[]) o0)[iA2];
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (iA2 != i0) { block = 2; continue; }
                case 1:
                    protectionSettingsManager = api.o2.LowLevelSettingsCatalog$B1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$B1) protectionSettingsManager).$init(context);
                    block = 3; continue;
                case 2:
                    protectionSettingsManager = o1;
                case 3:
                    context = api.o2.LowLevelSettingActions$a.$allocate();
                    ((api.o2.LowLevelSettingActions$a) context).$init(protectionSettingsManager, o1, o1);
                    return context;
            }
        }
    }

    /** W(Lcom/adguard/android/storage/RoutingMode;)Lo2/F0; */
    public static Object W(Object self, Object routingMode) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o2.LowLevelSettingsCatalog$a.e;
                    iA1 = ((api.java.lang.Enum) routingMode).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (iA1 == i0) { block = 5; continue; }
                case 1:
                    if (iA1 == i1) { block = 6; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    routingMode = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) routingMode).$init();
                    throw (Throwable) routingMode;
                case 5:
                    routingMode = api.o2.SettingText$g.$allocate();
                    i0 = api.e.l.Ip;
                    ((api.o2.SettingText$g) routingMode).$init(i0, o2, i1, o2);
                    o2 = routingMode;
                case 6:
                    return o2;
            }
        }
    }

    /** X(LZ0/a;LQ0/a;Lo/a;Ljava/lang/String;)Lo2/t0$g; */
    public static Object X(Object self, Object samsungPayManager, Object processManager, Object androidPermissionManager, Object privacyUrl) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.o2.SettingBehavior$g.$allocate();
        o1 = api.o2.SettingBehavior$f.$allocate();
        o2 = api.o2.LowLevelSettingsCatalog$C1.$allocate();
        ((api.o2.LowLevelSettingsCatalog$C1) o2).$init(samsungPayManager);
        o3 = api.o2.LowLevelSettingsCatalog$D1.$allocate();
        ((api.o2.LowLevelSettingsCatalog$D1) o3).$init(processManager, androidPermissionManager, privacyUrl, samsungPayManager);
        ((api.o2.SettingBehavior$f) o1).$init(o2, o3);
        ((api.o2.SettingBehavior$g) o0).$init(o1);
        return o0;
    }

    /** Y(ZLcom/adguard/android/storage/RoutingMode;Z)Lo2/F0; */
    public static Object Y(Object self, int dnsModuleEnabled, Object routingMode, int privateDnsDetected) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    if (dnsModuleEnabled != 0) { block = 2; continue; }
                case 1:
                    oA1 = api.o2.SettingText$g.$allocate();
                    iA2 = api.e.l.go;
                    ((api.o2.SettingText$g) oA1).$init(iA2, o1, i0, o1);
                    block = 7; continue;
                case 2:
                    oA1 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
                    if (routingMode == oA1) { block = 4; continue; }
                case 3:
                    oA1 = api.o2.SettingText$g.$allocate();
                    iA2 = api.e.l.Hp;
                    ((api.o2.SettingText$g) oA1).$init(iA2, o1, i0, o1);
                    block = 7; continue;
                case 4:
                    if (privateDnsDetected == 0) { block = 6; continue; }
                case 5:
                    oA1 = api.o2.SettingText$g.$allocate();
                    iA2 = api.e.l.Qp;
                    ((api.o2.SettingText$g) oA1).$init(iA2, o1, i0, o1);
                    block = 7; continue;
                case 6:
                    oA1 = api.o2.SettingText$g.$allocate();
                    iA2 = api.e.l.oo;
                    ((api.o2.SettingText$g) oA1).$init(iA2, o1, i0, o1);
                case 7:
                    return oA1;
            }
        }
    }

    /** Z(ILo2/F0;)Lo2/F0; */
    public static Object Z(Object self, int description, Object value) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    if (value != null) { block = 2; continue; }
                case 1:
                    value = api.o2.SettingText$g.$allocate();
                    ((api.o2.SettingText$g) value).$init(description, o1, i0, o1);
                    block = 3; continue;
                case 2:
                    o2 = api.o2.SettingText$c.$allocate();
                    o3 = api.o2.SettingText$g.$allocate();
                    ((api.o2.SettingText$g) o3).$init(description, o1, i0, o1);
                    oA1 = new api.o2.SettingText[i0];
                    i4 = 0;
                    o4 = null;
                    ((Object[]) oA1)[i4] = o3;
                    i3 = 1;
                    ((Object[]) oA1)[i3] = value;
                    oA1 = api.f7.q.p(oA1);
                    ((api.o2.SettingText$c) o2).$init(oA1, o1, i0, o1);
                    value = o2;
                case 3:
                    return value;
            }
        }
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.a0) self).E();
        return o0;
    }

    /** a0(Lo2/z0;Landroid/content/Context;LY0/c;)Lo2/O$a; */
    public static Object a0(Object self, Object host, Object context, Object protectionSettingsManager) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.b.E;
                    i0 = api.y3.ColorExtensions.a(context, i0);
                    i1 = 0;
                    o1 = null;
                    o0 = api.y3.ColorExtensions.c(i0, i1);
                    o1 = ((api.Y0.ProtectionSettingsManager) protectionSettingsManager).w3();
                    o2 = api.o2.LowLevelSettingsCatalog$a.e;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    i3 = 0;
                    o3 = null;
                    i4 = 3;
                    i5 = 1;
                    if (i1 == i5) { block = 3; continue; }
                case 1:
                    if (i1 == i4) { block = 3; continue; }
                case 2:
                    o1 = o3;
                    block = 4; continue;
                case 3:
                    o1 = api.o2.LowLevelSettingsCatalog$E1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$E1) o1).$init(context);
                case 4:
                    o6 = ((api.Y0.ProtectionSettingsManager) protectionSettingsManager).w3();
                    i6 = ((api.java.lang.Enum) o6).ordinal();
                    i6 = ((int[]) o2)[i6];
                    if (i6 == i5) { block = 7; continue; }
                case 5:
                    if (i6 == i4) { block = 7; continue; }
                case 6:
                    o6 = o3;
                    block = 8; continue;
                case 7:
                    o6 = api.o2.LowLevelSettingsCatalog$F1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$F1) o6).$init(context, o0);
                case 8:
                    context = ((api.Y0.ProtectionSettingsManager) protectionSettingsManager).w3();
                    iA2 = ((api.java.lang.Enum) context).ordinal();
                    iA2 = ((int[]) o2)[iA2];
                    if (iA2 == i5) { block = 11; continue; }
                case 9:
                    if (iA2 == i4) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o3 = api.o2.LowLevelSettingsCatalog$G1.$allocate();
                    ((api.o2.LowLevelSettingsCatalog$G1) o3).$init(host);
                case 12:
                    host = api.o2.LowLevelSettingActions$a.$allocate();
                    ((api.o2.LowLevelSettingActions$a) host).$init(o1, o6, o3);
                    return host;
            }
        }
    }

    /** b(Lo2/l;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = api.o2.SettingsCatalog$a.a(self, arg1);
        return arg1;
    }

    /** b0(Lcom/adguard/android/storage/RoutingMode;)Lo2/F0; */
    public static Object b0(Object self, Object routingMode) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o2.LowLevelSettingsCatalog$a.e;
                    iA1 = ((api.java.lang.Enum) routingMode).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (iA1 == i0) { block = 5; continue; }
                case 1:
                    if (iA1 == i1) { block = 6; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    routingMode = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) routingMode).$init();
                    throw (Throwable) routingMode;
                case 5:
                    routingMode = api.o2.SettingText$g.$allocate();
                    i0 = api.e.l.Hp;
                    ((api.o2.SettingText$g) routingMode).$init(i0, o2, i1, o2);
                    o2 = routingMode;
                case 6:
                    return o2;
            }
        }
    }
}
