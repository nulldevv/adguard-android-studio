package lowered.o2;

/** NetworkSettingsCatalog.kt (o2.b0) */
public final class NetworkSettingsCatalog {
    /** LI0/d; */
    public Object outboundProxyManager;
    /** Ln0/b; */
    public Object integrationManager;
    /** LJ/i; */
    public Object httpsFilteringManager;
    /** LY0/c; */
    public Object protectionSettingsManager;

    /** <init>(LI0/d;Ln0/b;LJ/i;LY0/c;)V */
    public static void initialize(Object self, Object outboundProxyManager, Object integrationManager, Object httpsFilteringManager, Object protectionSettingsManager) throws Throwable {
        Object o0 = null;
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.Intrinsics.g(outboundProxyManager, o0);
        o0 = "integrationManager";
        api.kotlin.jvm.internal.Intrinsics.g(integrationManager, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(httpsFilteringManager, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(protectionSettingsManager, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.NetworkSettingsCatalog) self).outboundProxyManager = outboundProxyManager;
        ((api.o2.NetworkSettingsCatalog) self).integrationManager = integrationManager;
        ((api.o2.NetworkSettingsCatalog) self).httpsFilteringManager = httpsFilteringManager;
        ((api.o2.NetworkSettingsCatalog) self).protectionSettingsManager = protectionSettingsManager;
        return;
    }

    /** c(Lo2/b0;)LJ/i; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.o2.NetworkSettingsCatalog) arg1).httpsFilteringManager;
        return arg1;
    }

    /** d(Lo2/b0;)Ln0/b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.o2.NetworkSettingsCatalog) arg1).integrationManager;
        return arg1;
    }

    /** e(Lo2/b0;)LI0/d; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.o2.NetworkSettingsCatalog) arg1).outboundProxyManager;
        return arg1;
    }

    /** f(Lo2/b0;)Lo2/F0; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.o2.NetworkSettingsCatalog) arg1).g();
        return arg1;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null, o47 = null, o48 = null, o49 = null, o50 = null, o51 = null, o53 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i24 = 0, i25 = 0, i26 = 0, i32 = 0, i33 = 0, i35 = 0, i36 = 0, i38 = 0, i39 = 0, i40 = 0, i41 = 0, i45 = 0, i46 = 0, i48 = 0, i51 = 0, i52 = 0, i53 = 0;
        o0 = self;
        o2 = api.o2.SettingKey$d.$allocate();
        o1 = api.o2.StaticSettingId.NetworkHttpsFiltering;
        ((api.o2.SettingKey$d) o2).$init(o1);
        o14 = api.o2.SettingCategories.a;
        o3 = ((api.o2.SettingCategories) o14).getNetwork();
        o4 = api.o2.SettingText$g.$allocate();
        i1 = api.e.l.Aq;
        i15 = 0;
        o15 = null;
        i13 = 2;
        ((api.o2.SettingText$g) o4).$init(i1, o15, i13, o15);
        o5 = api.o2.SettingText$g.$allocate();
        i1 = api.e.l.uq;
        ((api.o2.SettingText$g) o5).$init(i1, o15, i13, o15);
        i1 = api.e.e.H1;
        i6 = api.e.e.I1;
        o10 = api.o2.RowDynamic.$allocate();
        o7 = api.o2.SettingKey$d.$allocate();
        o8 = api.o2.StaticSettingId.HttpsFilteringEnabled;
        ((api.o2.SettingKey$d) o7).$init(o8);
        o22 = api.f7.V.c(o7);
        o7 = api.z1.StorageKey.HttpsFilteringEnabled;
        o23 = api.f7.V.c(o7);
        i25 = 159;
        i26 = 0;
        o26 = null;
        i17 = 0;
        o17 = null;
        i18 = 0;
        o18 = null;
        i19 = 0;
        o19 = null;
        i20 = 0;
        o20 = null;
        i21 = 0;
        o21 = null;
        i24 = 0;
        o24 = null;
        o16 = o10;
        ((api.o2.RowDynamic) o16).$init(o17, o18, o19, o20, o21, o22, o23, o24, i25, o26);
        o9 = api.o2.SettingBehavior$e.$allocate();
        o16 = api.o2.SettingRoutes.a;
        o7 = ((api.o2.SettingRoutes) o16).getHttpsFiltering();
        o8 = api.o2.SettingBehavior$f.$allocate();
        o11 = api.o2.NetworkSettingsCatalog$b.$allocate();
        ((api.o2.NetworkSettingsCatalog$b) o11).$init(o0);
        o12 = api.o2.NetworkSettingsCatalog$c.$allocate();
        ((api.o2.NetworkSettingsCatalog$c) o12).$init(o0);
        ((api.o2.SettingBehavior$f) o8).$init(o11, o12);
        ((api.o2.SettingBehavior$e) o9).$init(o7, o8);
        o12 = api.o2.SettingDescriptor.$allocate();
        o7 = api.java.lang.Integer.valueOf(i1);
        o8 = api.java.lang.Integer.valueOf(i6);
        i17 = 528;
        i6 = 0;
        o6 = null;
        i11 = 0;
        o11 = null;
        o1 = o12;
        o27 = o12;
        i12 = i17;
        i0 = i13;
        o13 = o18;
        ((api.o2.SettingDescriptor) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10, i11, i12, o13);
        o1 = api.o2.SettingKey$d.$allocate();
        o2 = api.o2.StaticSettingId.NetworkProxy;
        ((api.o2.SettingKey$d) o1).$init(o2);
        o30 = ((api.o2.SettingCategories) o14).getNetwork();
        o2 = api.o2.SettingText$g.$allocate();
        i3 = api.e.l.Bq;
        ((api.o2.SettingText$g) o2).$init(i3, o15, i0, o15);
        o3 = api.o2.SettingText$g.$allocate();
        i4 = api.e.l.vq;
        ((api.o2.SettingText$g) o3).$init(i4, o15, i0, o15);
        i4 = api.e.e.l2;
        i5 = api.e.e.m2;
        o6 = api.n0.IntegrationManager$a.class;
        o6 = api.kotlin.jvm.internal.Reflection.b(o6);
        o39 = api.f7.V.c(o6);
        o6 = api.o2.SettingKey$d.$allocate();
        o7 = api.o2.StaticSettingId.ProxyEnabled;
        ((api.o2.SettingKey$d) o6).$init(o7);
        o37 = api.f7.V.c(o6);
        o6 = api.z1.StorageKey.OutboundProxyEnabled;
        o7 = api.z1.StorageKey.IntegrationEnabled;
        o6 = new api.z1.StorageKey[] {(api.z1.StorageKey) o6, (api.z1.StorageKey) o7};
        o38 = api.f7.V.i(o6);
        o6 = api.o2.RowDynamic.$allocate();
        o7 = api.o2.NetworkSettingsCatalog$d.$allocate();
        o8 = self;
        ((api.o2.NetworkSettingsCatalog$d) o7).$init(o8);
        i40 = 27;
        i41 = 0;
        o41 = null;
        i32 = 0;
        o32 = null;
        i33 = 0;
        o33 = null;
        i35 = 0;
        o35 = null;
        i36 = 0;
        o36 = null;
        o31 = o6;
        o34 = o7;
        ((api.o2.RowDynamic) o31).$init(o32, o33, o34, o35, o36, o37, o38, o39, i40, o41);
        o7 = ((api.o2.SettingRoutes) o16).getProxy();
        o9 = api.o2.NetworkSettingsCatalog$e.$allocate();
        ((api.o2.NetworkSettingsCatalog$e) o9).$init(o8);
        o10 = api.o2.NetworkSettingsCatalog$f.$allocate();
        ((api.o2.NetworkSettingsCatalog$f) o10).$init(o8);
        o36 = api.o2.ToggleBehaviors.a(o7, o9, o10);
        o7 = api.o2.SettingDescriptor.$allocate();
        o34 = api.java.lang.Integer.valueOf(i4);
        o35 = api.java.lang.Integer.valueOf(i5);
        i39 = 528;
        i40 = 0;
        o40 = null;
        i38 = 0;
        o38 = null;
        o28 = o7;
        o29 = o1;
        o31 = o2;
        o32 = o3;
        o37 = o6;
        ((api.o2.SettingDescriptor) o28).$init(o29, o30, o31, o32, o33, o34, o35, o36, o37, i38, i39, o40);
        o1 = api.o2.SettingKey$d.$allocate();
        o2 = api.o2.StaticSettingId.NetworkRoutingMode;
        ((api.o2.SettingKey$d) o1).$init(o2);
        o43 = ((api.o2.SettingCategories) o14).getNetwork();
        o2 = api.o2.SettingText$g.$allocate();
        i3 = api.e.l.Cq;
        ((api.o2.SettingText$g) o2).$init(i3, o15, i0, o15);
        i3 = api.e.e.z2;
        o50 = api.o2.RowDynamic.$allocate();
        o4 = api.o2.NetworkSettingsCatalog$g.$allocate();
        ((api.o2.NetworkSettingsCatalog$g) o4).$init(o8);
        o5 = api.z1.StorageKey.RoutingMode;
        o6 = api.z1.StorageKey.ProxyPort;
        o5 = new api.z1.StorageKey[] {(api.z1.StorageKey) o5, (api.z1.StorageKey) o6};
        o23 = api.f7.V.i(o5);
        i25 = 190;
        i22 = 0;
        o22 = null;
        o16 = o50;
        o17 = o4;
        ((api.o2.RowDynamic) o16).$init(o17, o18, o19, o20, o21, o22, o23, o24, i25, o26);
        o4 = api.o2.SettingBehavior$d.$allocate();
        o5 = api.o2.SettingRoute.$allocate();
        i6 = api.e.f.o5;
        ((api.o2.SettingRoute) o5).$init(i6, o15, i0, o15);
        ((api.o2.SettingBehavior$d) o4).$init(o5);
        o0 = api.o2.SettingDescriptor.$allocate();
        o47 = api.java.lang.Integer.valueOf(i3);
        i52 = 600;
        i53 = 0;
        o53 = null;
        i45 = 0;
        o45 = null;
        i46 = 0;
        o46 = null;
        i48 = 0;
        o48 = null;
        i51 = 0;
        o51 = null;
        o41 = o0;
        o42 = o1;
        o44 = o2;
        o49 = o4;
        ((api.o2.SettingDescriptor) o41).$init(o42, o43, o44, o45, o46, o47, o48, o49, o50, i51, i52, o53);
        o1 = o27;
        o0 = new api.o2.SettingDescriptor[] {(api.o2.SettingDescriptor) o1, (api.o2.SettingDescriptor) o7, (api.o2.SettingDescriptor) o0};
        o0 = api.f7.q.p(o0);
        return o0;
    }

    /** b(Lo2/l;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = api.o2.SettingsCatalog$a.a(self, arg1);
        return arg1;
    }

    /** g()Lo2/F0; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.NetworkSettingsCatalog) self).protectionSettingsManager;
                    o0 = ((api.Y0.ProtectionSettingsManager) o0).w3();
                    o1 = api.o2.NetworkSettingsCatalog$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    if (i0 == i2) { block = 5; continue; }
                case 2:
                    i1 = 3;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = api.o2.SettingText$g.$allocate();
                    i1 = api.e.l.yq;
                    ((api.o2.SettingText$g) o0).$init(i1, o3, i2, o3);
                    block = 7; continue;
                case 4:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 5:
                    o0 = api.o2.SettingText$g.$allocate();
                    i1 = api.e.l.xq;
                    o2 = ((api.o2.NetworkSettingsCatalog) self).protectionSettingsManager;
                    i2 = ((api.Y0.ProtectionSettingsManager) o2).y0();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o2 = api.f7.q.e(o2);
                    ((api.o2.SettingText$g) o0).$init(i1, o2);
                    block = 7; continue;
                case 6:
                    o0 = api.o2.SettingText$g.$allocate();
                    i1 = api.e.l.wq;
                    ((api.o2.SettingText$g) o0).$init(i1, o3, i2, o3);
                case 7:
                    return o0;
            }
        }
    }
}
