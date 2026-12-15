package lowered.o2;

/** FilteringSettingsCatalog.kt (o2.s) */
public final class FilteringSettingsCatalog {
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** LC/d; */
    public Object extensionsManager;
    /** LK0/a; */
    public Object plusManager;

    /** <init>(Lcom/adguard/android/management/filtering/a;LC/d;LK0/a;)V */
    public static void initialize(Object self, Object filteringManager, Object extensionsManager, Object plusManager) throws Throwable {
        Object o0 = null;
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "extensionsManager";
        api.kotlin.jvm.internal.Intrinsics.g(extensionsManager, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(plusManager, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.FilteringSettingsCatalog) self).filteringManager = filteringManager;
        ((api.o2.FilteringSettingsCatalog) self).extensionsManager = extensionsManager;
        ((api.o2.FilteringSettingsCatalog) self).plusManager = plusManager;
        return;
    }

    /** c(Lo2/s;)Lo2/F0; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.o2.FilteringSettingsCatalog) arg1).g();
        return arg1;
    }

    /** d(Lo2/s;)LC/d; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.o2.FilteringSettingsCatalog) arg1).extensionsManager;
        return arg1;
    }

    /** e(Lo2/s;)Lcom/adguard/android/management/filtering/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.o2.FilteringSettingsCatalog) arg1).filteringManager;
        return arg1;
    }

    /** f(Lo2/s;)LK0/a; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.o2.FilteringSettingsCatalog) arg1).plusManager;
        return arg1;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o45 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i35 = 0, i36 = 0, i37 = 0, i38 = 0, i40 = 0, i41 = 0, i42 = 0, i43 = 0, i44 = 0, i45 = 0;
        o0 = self;
        o14 = api.o2.SettingDescriptor.$allocate();
        o2 = api.o2.SettingKey$d.$allocate();
        o1 = api.o2.StaticSettingId.FilteringFilters;
        ((api.o2.SettingKey$d) o2).$init(o1);
        o15 = api.o2.SettingCategories.a;
        o3 = ((api.o2.SettingCategories) o15).getFiltering();
        o4 = api.o2.SettingText$g.$allocate();
        i1 = api.e.l.uk;
        i13 = 0;
        o13 = null;
        i12 = 2;
        ((api.o2.SettingText$g) o4).$init(i1, o13, i12, o13);
        o5 = api.o2.SettingText$g.$allocate();
        i1 = api.e.l.qk;
        ((api.o2.SettingText$g) o5).$init(i1, o13, i12, o13);
        i1 = api.e.e.l1;
        o7 = api.java.lang.Integer.valueOf(i1);
        o9 = api.o2.SettingBehavior$d.$allocate();
        o16 = api.o2.SettingRoutes.a;
        o1 = ((api.o2.SettingRoutes) o16).getFilters();
        ((api.o2.SettingBehavior$d) o9).$init(o1);
        i17 = 848;
        i18 = 0;
        o18 = null;
        i6 = 0;
        o6 = null;
        i8 = 0;
        o8 = null;
        i10 = 0;
        o10 = null;
        i11 = 0;
        o11 = null;
        o1 = o14;
        i12 = i17;
        o17 = o14;
        o14 = o13;
        o13 = o18;
        ((api.o2.SettingDescriptor) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10, i11, i12, o13);
        o1 = api.o2.SettingKey$d.$allocate();
        o2 = api.o2.StaticSettingId.FilteringExtensions;
        ((api.o2.SettingKey$d) o1).$init(o2);
        o22 = ((api.o2.SettingCategories) o15).getFiltering();
        o2 = api.o2.SettingText$g.$allocate();
        i3 = api.e.l.tk;
        i4 = 2;
        ((api.o2.SettingText$g) o2).$init(i3, o14, i4, o14);
        i3 = api.e.e.n2;
        o5 = api.z1.StorageKey.ExtensionsEnabled;
        o6 = api.z1.StorageKey.ExtensionInfos;
        o5 = new api.z1.StorageKey[] {(api.z1.StorageKey) o5, (api.z1.StorageKey) o6};
        o30 = api.f7.V.i(o5);
        o5 = api.o2.RowDynamic.$allocate();
        o6 = api.o2.FilteringSettingsCatalog$c.$allocate();
        ((api.o2.FilteringSettingsCatalog$c) o6).$init(o0);
        o7 = api.o2.FilteringSettingsCatalog$d.$allocate();
        ((api.o2.FilteringSettingsCatalog$d) o7).$init(o0);
        o8 = api.o2.FilteringSettingsCatalog$e.$allocate();
        ((api.o2.FilteringSettingsCatalog$e) o8).$init(o0);
        i32 = 184;
        i33 = 0;
        o33 = null;
        i27 = 0;
        o27 = null;
        i28 = 0;
        o28 = null;
        i29 = 0;
        o29 = null;
        i31 = 0;
        o31 = null;
        o23 = o5;
        o24 = o6;
        o25 = o7;
        o26 = o8;
        ((api.o2.RowDynamic) o23).$init(o24, o25, o26, o27, o28, o29, o30, o31, i32, o33);
        o6 = api.o2.SettingBehavior$d.$allocate();
        o7 = api.o2.SettingRoute.$allocate();
        i8 = api.e.f.F4;
        ((api.o2.SettingRoute) o7).$init(i8, o14, i4, o14);
        ((api.o2.SettingBehavior$d) o6).$init(o7);
        o7 = api.o2.SettingDescriptor.$allocate();
        o26 = api.java.lang.Integer.valueOf(i3);
        i31 = 600;
        i32 = 0;
        o32 = null;
        i24 = 0;
        o24 = null;
        i25 = 0;
        o25 = null;
        i30 = 0;
        o30 = null;
        o20 = o7;
        o21 = o1;
        o23 = o2;
        o28 = o6;
        o29 = o5;
        ((api.o2.SettingDescriptor) o20).$init(o21, o22, o23, o24, o25, o26, o27, o28, o29, i30, i31, o32);
        o1 = api.o2.SettingDescriptor.$allocate();
        o2 = api.o2.SettingKey$d.$allocate();
        o3 = api.o2.StaticSettingId.FilteringNetworkSettings;
        ((api.o2.SettingKey$d) o2).$init(o3);
        o35 = ((api.o2.SettingCategories) o15).getFiltering();
        o3 = api.o2.SettingText$g.$allocate();
        i5 = api.e.l.vk;
        ((api.o2.SettingText$g) o3).$init(i5, o14, i4, o14);
        o5 = api.o2.SettingText$g.$allocate();
        i6 = api.e.l.rk;
        ((api.o2.SettingText$g) o5).$init(i6, o14, i4, o14);
        i6 = api.e.e.h3;
        o39 = api.java.lang.Integer.valueOf(i6);
        o6 = api.o2.SettingBehavior$d.$allocate();
        o8 = ((api.o2.SettingRoutes) o16).getNetwork();
        ((api.o2.SettingBehavior$d) o6).$init(o8);
        i44 = 848;
        i45 = 0;
        o45 = null;
        i38 = 0;
        o38 = null;
        i40 = 0;
        o40 = null;
        i42 = 0;
        o42 = null;
        i43 = 0;
        o43 = null;
        o33 = o1;
        o34 = o2;
        o36 = o3;
        o37 = o5;
        o41 = o6;
        ((api.o2.SettingDescriptor) o33).$init(o34, o35, o36, o37, o38, o39, o40, o41, o42, i43, i44, o45);
        o2 = api.o2.SettingDescriptor.$allocate();
        o3 = api.o2.SettingKey$d.$allocate();
        o5 = api.o2.StaticSettingId.FilteringWebsiteAllowlist;
        ((api.o2.SettingKey$d) o3).$init(o5);
        o20 = ((api.o2.SettingCategories) o15).getFiltering();
        o5 = api.o2.SettingText$g.$allocate();
        i6 = api.e.l.yk;
        ((api.o2.SettingText$g) o5).$init(i6, o14, i4, o14);
        i6 = api.e.e.h3;
        o24 = api.java.lang.Integer.valueOf(i6);
        o6 = api.o2.SettingRoute.$allocate();
        i8 = api.e.f.g4;
        ((api.o2.SettingRoute) o6).$init(i8, o14, i4, o14);
        o8 = api.o2.FilteringSettingsCatalog$f.$allocate();
        ((api.o2.FilteringSettingsCatalog$f) o8).$init(o0);
        o9 = api.o2.FilteringSettingsCatalog$g.$allocate();
        ((api.o2.FilteringSettingsCatalog$g) o9).$init(o0);
        o26 = api.o2.ToggleBehaviors.a(o6, o8, o9);
        o6 = api.o2.RowDynamic.$allocate();
        o8 = api.o2.FilteringSettingsCatalog$h.$allocate();
        ((api.o2.FilteringSettingsCatalog$h) o8).$init(o0);
        o30 = api.o2.FilteringSettingsCatalog$i.e;
        o9 = api.z1.StorageKey.AllowListEnabled;
        o10 = api.z1.StorageKey.AllAllowListRules;
        o9 = new api.z1.StorageKey[] {(api.z1.StorageKey) o9, (api.z1.StorageKey) o10};
        o34 = api.f7.V.i(o9);
        i36 = 186;
        i37 = 0;
        o37 = null;
        i29 = 0;
        o29 = null;
        i31 = 0;
        o31 = null;
        i33 = 0;
        o33 = null;
        i35 = 0;
        o35 = null;
        o27 = o6;
        o28 = o8;
        ((api.o2.RowDynamic) o27).$init(o28, o29, o30, o31, o32, o33, o34, o35, i36, o37);
        i29 = 600;
        i30 = 0;
        o30 = null;
        i22 = 0;
        o22 = null;
        i23 = 0;
        o23 = null;
        i28 = 0;
        o28 = null;
        o18 = o2;
        o19 = o3;
        o21 = o5;
        ((api.o2.SettingDescriptor) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, o27, i28, i29, o30);
        o3 = api.o2.SettingDescriptor.$allocate();
        o5 = api.o2.SettingKey$d.$allocate();
        o6 = api.o2.StaticSettingId.FilteringUserRules;
        ((api.o2.SettingKey$d) o5).$init(o6);
        o33 = ((api.o2.SettingCategories) o15).getFiltering();
        o6 = api.o2.SettingText$g.$allocate();
        i8 = api.e.l.xk;
        ((api.o2.SettingText$g) o6).$init(i8, o14, i4, o14);
        o8 = api.o2.SettingText$g.$allocate();
        i9 = api.e.l.wk;
        ((api.o2.SettingText$g) o8).$init(i9, o14, i4, o14);
        i4 = api.e.e.l1;
        o37 = api.java.lang.Integer.valueOf(i4);
        o4 = api.o2.SettingRoute.$allocate();
        i9 = api.e.f.B5;
        o10 = api.o2.FilteringSettingsCatalog$j.e;
        ((api.o2.SettingRoute) o4).$init(i9, o10);
        o9 = api.o2.FilteringSettingsCatalog$k.$allocate();
        ((api.o2.FilteringSettingsCatalog$k) o9).$init(o0);
        o10 = api.o2.FilteringSettingsCatalog$a.$allocate();
        ((api.o2.FilteringSettingsCatalog$a) o10).$init(o0);
        o39 = api.o2.ToggleBehaviors.a(o4, o9, o10);
        o40 = api.o2.RowDynamic.$allocate();
        o21 = api.o2.FilteringSettingsCatalog$b.e;
        o4 = api.z1.StorageKey.UserFilterEnabled;
        o25 = api.f7.V.c(o4);
        i27 = 187;
        i28 = 0;
        o28 = null;
        i19 = 0;
        o19 = null;
        i20 = 0;
        o20 = null;
        i24 = 0;
        o24 = null;
        i26 = 0;
        o26 = null;
        o18 = o40;
        ((api.o2.RowDynamic) o18).$init(o19, o20, o21, o22, o23, o24, o25, o26, i27, o28);
        i42 = 592;
        i43 = 0;
        o43 = null;
        i36 = 0;
        o36 = null;
        i41 = 0;
        o41 = null;
        o31 = o3;
        o32 = o5;
        o34 = o6;
        o35 = o8;
        ((api.o2.SettingDescriptor) o31).$init(o32, o33, o34, o35, o36, o37, o38, o39, o40, i41, i42, o43);
        o4 = o17;
        o1 = new api.o2.SettingDescriptor[] {(api.o2.SettingDescriptor) o4, (api.o2.SettingDescriptor) o7, (api.o2.SettingDescriptor) o1, (api.o2.SettingDescriptor) o2, (api.o2.SettingDescriptor) o3};
        o1 = api.f7.q.p(o1);
        return o1;
    }

    /** b(Lo2/l;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = api.o2.SettingsCatalog$a.a(self, arg1);
        return arg1;
    }

    /** g()Lo2/F0; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = ((api.o2.FilteringSettingsCatalog) self).filteringManager;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getAllowListRules();
        i1 = 2;
        i2 = 0;
        o2 = null;
        o3 = "\n";
        i4 = 0;
        o4 = null;
        o0 = api.x3.CharSequenceExtensions.e(o0, o3, i4, i1, o2);
        i3 = ((api.java.util.List) o0).size();
        o0 = api.o2.SettingText$d.$allocate();
        i2 = api.e.j.f;
        o1 = api.java.lang.Integer.valueOf(i3);
        o4 = api.f7.q.e(o1);
        i6 = 8;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        o1 = o0;
        ((api.o2.SettingText$d) o1).$init(i2, i3, o4, o5, i6, o7);
        return o0;
    }
}
