package lowered.o2;

/** HttpsFilteringSettingsCatalog.kt (o2.L) */
public final class HttpsFilteringSettingsCatalog$L {
    /** LJ/i; */
    public Object httpsFilteringManager;
    /** LJ/n; */
    public Object magiskHelper;

    /** <init>(LJ/i;LJ/n;)V */
    public static void initialize(Object self, Object httpsFilteringManager, Object magiskHelper) throws Throwable {
        Object o0 = null;
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(httpsFilteringManager, o0);
        o0 = "magiskHelper";
        api.kotlin.jvm.internal.Intrinsics.g(magiskHelper, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.HttpsFilteringSettingsCatalog$L) self).httpsFilteringManager = httpsFilteringManager;
        ((api.o2.HttpsFilteringSettingsCatalog$L) self).magiskHelper = magiskHelper;
        return;
    }

    /** c(Lo2/L;)LJ/i; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.o2.HttpsFilteringSettingsCatalog$L) arg1).httpsFilteringManager;
        return arg1;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null, o47 = null, o48 = null, o49 = null, o50 = null, o51 = null, o52 = null, o54 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i33 = 0, i34 = 0, i35 = 0, i36 = 0, i37 = 0, i38 = 0, i39 = 0, i40 = 0, i41 = 0, i47 = 0, i48 = 0, i49 = 0, i51 = 0, i52 = 0, i53 = 0, i54 = 0;
        o0 = self;
        o1 = ((api.o2.HttpsFilteringSettingsCatalog$L) o0).httpsFilteringManager;
        o1 = ((api.J.HttpsFilteringManager) o1).B4();
        o2 = api.I5.Scp343.a;
        o2 = ((api.I5.Scp343) o2).f();
        o3 = ((api.o2.HttpsFilteringSettingsCatalog$L) o0).magiskHelper;
        i3 = ((api.J.MagiskHelper) o3).b();
        o1 = api.o2.HttpsFilteringSettingsCatalog$M.a(o1, o2, i3);
        o3 = api.o2.SettingKey$d.$allocate();
        o2 = api.o2.StaticSettingId.HttpsFilteringEnabled;
        ((api.o2.SettingKey$d) o3).$init(o2);
        o15 = api.o2.SettingCategories.a;
        o4 = ((api.o2.SettingCategories) o15).getHttpsFiltering();
        o5 = api.o2.SettingText$g.$allocate();
        i2 = api.e.l.xl;
        i14 = 0;
        o14 = null;
        i13 = 2;
        ((api.o2.SettingText$g) o5).$init(i2, o14, i13, o14);
        i2 = api.e.e.H1;
        i6 = api.e.e.I1;
        o11 = api.o2.RowDynamic.$allocate();
        o7 = api.o2.SettingKey$d.$allocate();
        o8 = api.o2.StaticSettingId.NetworkHttpsFiltering;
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
        o16 = o11;
        ((api.o2.RowDynamic) o16).$init(o17, o18, o19, o20, o21, o22, o23, o24, i25, o26);
        o10 = api.o2.SettingBehavior$g.$allocate();
        o7 = api.o2.SettingBehavior$f.$allocate();
        o8 = api.o2.HttpsFilteringSettingsCatalog$a$L$a.$allocate();
        ((api.o2.HttpsFilteringSettingsCatalog$a$L$a) o8).$init(o0);
        o9 = api.o2.HttpsFilteringSettingsCatalog$b.$allocate();
        ((api.o2.HttpsFilteringSettingsCatalog$b) o9).$init(o0);
        ((api.o2.SettingBehavior$f) o7).$init(o8, o9);
        ((api.o2.SettingBehavior$g) o10).$init(o7);
        o12 = api.o2.SettingDescriptor.$allocate();
        o8 = api.java.lang.Integer.valueOf(i2);
        o9 = api.java.lang.Integer.valueOf(i6);
        i16 = 24;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i18 = 0;
        o18 = null;
        o2 = o12;
        o27 = o12;
        i12 = i18;
        i13 = i16;
        o0 = o14;
        o14 = o17;
        ((api.o2.SettingDescriptor) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, o11, i12, i13, o14);
        o2 = api.o2.SettingDescriptor.$allocate();
        o3 = api.o2.SettingKey$d.$allocate();
        o4 = api.o2.StaticSettingId.HttpsSecurityCertificate;
        ((api.o2.SettingKey$d) o3).$init(o4);
        o31 = ((api.o2.SettingCategories) o15).getHttpsFiltering();
        o4 = api.o2.SettingText$g.$allocate();
        i5 = api.e.l.Al;
        i6 = 2;
        ((api.o2.SettingText$g) o4).$init(i5, o0, i6, o0);
        o5 = api.o2.SettingBehavior$d.$allocate();
        o7 = api.o2.SettingRoute.$allocate();
        i8 = api.e.f.R4;
        ((api.o2.SettingRoute) o7).$init(i8, o0, i6, o0);
        ((api.o2.SettingBehavior$d) o5).$init(o7);
        o38 = api.o2.RowDynamic.$allocate();
        o7 = api.o2.HttpsFilteringSettingsCatalog$c.$allocate();
        ((api.o2.HttpsFilteringSettingsCatalog$c) o7).$init(o1);
        o8 = api.o2.HttpsFilteringSettingsCatalog$d.$allocate();
        ((api.o2.HttpsFilteringSettingsCatalog$d) o8).$init(o1);
        i25 = 252;
        i22 = 0;
        o22 = null;
        i23 = 0;
        o23 = null;
        o16 = o38;
        o17 = o7;
        o18 = o8;
        ((api.o2.RowDynamic) o16).$init(o17, o18, o19, o20, o21, o22, o23, o24, i25, o26);
        i40 = 632;
        i41 = 0;
        o41 = null;
        i33 = 0;
        o33 = null;
        i34 = 0;
        o34 = null;
        i35 = 0;
        o35 = null;
        i36 = 0;
        o36 = null;
        i39 = 0;
        o39 = null;
        o29 = o2;
        o30 = o3;
        o32 = o4;
        o37 = o5;
        ((api.o2.SettingDescriptor) o29).$init(o30, o31, o32, o33, o34, o35, o36, o37, o38, i39, i40, o41);
        o1 = api.o2.SettingDescriptor.$allocate();
        o3 = api.o2.SettingKey$d.$allocate();
        o4 = api.o2.StaticSettingId.HttpsFilteredApps;
        ((api.o2.SettingKey$d) o3).$init(o4);
        o44 = ((api.o2.SettingCategories) o15).getHttpsFiltering();
        o4 = api.o2.SettingText$g.$allocate();
        i5 = api.e.l.yl;
        ((api.o2.SettingText$g) o4).$init(i5, o0, i6, o0);
        o5 = api.o2.SettingText$g.$allocate();
        i7 = api.e.l.vl;
        ((api.o2.SettingText$g) o5).$init(i7, o0, i6, o0);
        o7 = api.o2.SettingBehavior$d.$allocate();
        o8 = api.o2.SettingRoute.$allocate();
        i9 = api.e.f.T4;
        ((api.o2.SettingRoute) o8).$init(i9, o0, i6, o0);
        ((api.o2.SettingBehavior$d) o7).$init(o8);
        i53 = 880;
        i54 = 0;
        o54 = null;
        i47 = 0;
        o47 = null;
        i48 = 0;
        o48 = null;
        i49 = 0;
        o49 = null;
        i51 = 0;
        o51 = null;
        i52 = 0;
        o52 = null;
        o42 = o1;
        o43 = o3;
        o45 = o4;
        o46 = o5;
        o50 = o7;
        ((api.o2.SettingDescriptor) o42).$init(o43, o44, o45, o46, o47, o48, o49, o50, o51, i52, i53, o54);
        o3 = api.o2.SettingDescriptor.$allocate();
        o4 = api.o2.SettingKey$d.$allocate();
        o5 = api.o2.StaticSettingId.HttpsFilteredWebsites;
        ((api.o2.SettingKey$d) o4).$init(o5);
        o30 = ((api.o2.SettingCategories) o15).getHttpsFiltering();
        o5 = api.o2.SettingText$g.$allocate();
        i7 = api.e.l.zl;
        ((api.o2.SettingText$g) o5).$init(i7, o0, i6, o0);
        o7 = api.o2.SettingText$g.$allocate();
        i8 = api.e.l.wl;
        ((api.o2.SettingText$g) o7).$init(i8, o0, i6, o0);
        o8 = api.o2.SettingBehavior$d.$allocate();
        o9 = api.o2.SettingRoute.$allocate();
        i10 = api.e.f.U4;
        ((api.o2.SettingRoute) o9).$init(i10, o0, i6, o0);
        ((api.o2.SettingBehavior$d) o8).$init(o9);
        i39 = 880;
        i40 = 0;
        o40 = null;
        i37 = 0;
        o37 = null;
        i38 = 0;
        o38 = null;
        o28 = o3;
        o29 = o4;
        o31 = o5;
        o32 = o7;
        o36 = o8;
        ((api.o2.SettingDescriptor) o28).$init(o29, o30, o31, o32, o33, o34, o35, o36, o37, i38, i39, o40);
        o0 = o27;
        o0 = new api.o2.SettingDescriptor[] {(api.o2.SettingDescriptor) o0, (api.o2.SettingDescriptor) o2, (api.o2.SettingDescriptor) o1, (api.o2.SettingDescriptor) o3};
        o0 = api.f7.q.p(o0);
        return o0;
    }

    /** b(Lo2/l;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = api.o2.SettingsCatalog$a.a(self, arg1);
        return arg1;
    }
}
