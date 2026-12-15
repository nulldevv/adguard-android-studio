package lowered.o2;

/** GeneralSettingsCatalog.kt (o2.z) */
public final class GeneralSettingsCatalog {
    /** La1/a; */
    public Object settingsManager;
    /** LJ3/t; */
    public Object eventsManager;
    /** Lm3/e; */
    public Object bus;
    /** LD1/a; */
    public Object configurations;
    /** LF5/f; */
    public Object localization;
    /** Lm3/N; */
    public Object threading;

    /** <init>(La1/a;LJ3/t;Lm3/e;LD1/a;LF5/f;Lm3/N;)V */
    public static void initialize(Object self, Object settingsManager, Object eventsManager, Object bus, Object configurations, Object localization, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.g(configurations, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(localization, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.GeneralSettingsCatalog) self).settingsManager = settingsManager;
        ((api.o2.GeneralSettingsCatalog) self).eventsManager = eventsManager;
        ((api.o2.GeneralSettingsCatalog) self).bus = bus;
        ((api.o2.GeneralSettingsCatalog) self).configurations = configurations;
        ((api.o2.GeneralSettingsCatalog) self).localization = localization;
        ((api.o2.GeneralSettingsCatalog) self).threading = threading;
        return;
    }

    /** c(Lo2/z;)Lm3/e; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.o2.GeneralSettingsCatalog) arg1).bus;
        return arg1;
    }

    /** d(Lo2/z;)LD1/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.o2.GeneralSettingsCatalog) arg1).configurations;
        return arg1;
    }

    /** e(Lo2/z;)LJ3/t; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.o2.GeneralSettingsCatalog) arg1).eventsManager;
        return arg1;
    }

    /** f(Lo2/z;)LF5/f; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.o2.GeneralSettingsCatalog) arg1).localization;
        return arg1;
    }

    /** g(Lo2/z;)La1/a; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.o2.GeneralSettingsCatalog) arg1).settingsManager;
        return arg1;
    }

    /** h(Lo2/z;)Lm3/N; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.o2.GeneralSettingsCatalog) arg1).threading;
        return arg1;
    }

    /** i(Lo2/z;Ljava/lang/String;LD1/a;LF5/f;)Lo2/F0; */
    public static Object i(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.o2.GeneralSettingsCatalog) arg1).j(arg2, arg3, arg4);
        return arg1;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null, o47 = null, o48 = null, o49 = null, o50 = null, o51 = null, o52 = null, o53 = null, o55 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0, i36 = 0, i37 = 0, i38 = 0, i39 = 0, i40 = 0, i41 = 0, i42 = 0, i43 = 0, i44 = 0, i45 = 0, i47 = 0, i48 = 0, i49 = 0, i50 = 0, i52 = 0, i53 = 0, i54 = 0, i55 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o14 = api.o2.SettingDescriptor.$allocate();
                    o2 = api.o2.SettingKey$d.$allocate();
                    o1 = api.o2.StaticSettingId.GeneralAutostart;
                    ((api.o2.SettingKey$d) o2).$init(o1);
                    o15 = api.o2.SettingCategories.a;
                    o3 = ((api.o2.SettingCategories) o15).getGeneral();
                    o4 = api.o2.SettingText$g.$allocate();
                    i1 = api.e.l.jb;
                    i13 = 0;
                    o13 = null;
                    i12 = 2;
                    ((api.o2.SettingText$g) o4).$init(i1, o13, i12, o13);
                    i1 = api.e.e.y2;
                    o7 = api.java.lang.Integer.valueOf(i1);
                    i1 = api.e.e.x2;
                    o8 = api.java.lang.Integer.valueOf(i1);
                    o1 = api.o2.GeneralSettingsCatalog$h.$allocate();
                    ((api.o2.GeneralSettingsCatalog$h) o1).$init(o0);
                    o5 = api.o2.GeneralSettingsCatalog$i.$allocate();
                    ((api.o2.GeneralSettingsCatalog$i) o5).$init(o0);
                    o9 = api.o2.ToggleBehaviors.b(o1, o5);
                    o10 = api.o2.RowDynamic.$allocate();
                    o19 = api.o2.GeneralSettingsCatalog$j.e;
                    o1 = api.z1.StorageKey.AutoStart;
                    o23 = api.f7.V.c(o1);
                    i25 = 187;
                    i26 = 0;
                    o26 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    i22 = 0;
                    o22 = null;
                    i24 = 0;
                    o24 = null;
                    o16 = o10;
                    ((api.o2.RowDynamic) o16).$init(o17, o18, o19, o20, o21, o22, o23, o24, i25, o26);
                    i16 = 536;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i11 = 0;
                    o11 = null;
                    o1 = o14;
                    i12 = i16;
                    o16 = o14;
                    o14 = o13;
                    o13 = o17;
                    ((api.o2.SettingDescriptor) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10, i11, i12, o13);
                    o2 = api.o2.SettingDescriptor.$allocate();
                    o1 = api.o2.SettingKey$d.$allocate();
                    o3 = api.o2.StaticSettingId.GeneralColorTheme;
                    ((api.o2.SettingKey$d) o1).$init(o3);
                    o30 = ((api.o2.SettingCategories) o15).getGeneral();
                    o3 = api.o2.SettingText$g.$allocate();
                    i4 = api.e.l.lb;
                    i5 = 2;
                    ((api.o2.SettingText$g) o3).$init(i4, o14, i5, o14);
                    i4 = api.e.e.T1;
                    o34 = api.java.lang.Integer.valueOf(i4);
                    o4 = api.o2.SettingBehavior$a.$allocate();
                    o6 = api.o2.SettingBehavior$c.$allocate();
                    o7 = api.o2.GeneralSettingsCatalog$k.$allocate();
                    ((api.o2.GeneralSettingsCatalog$k) o7).$init(o0);
                    ((api.o2.SettingBehavior$c) o6).$init(o7);
                    ((api.o2.SettingBehavior$a) o4).$init(o6);
                    o37 = api.o2.RowDynamic.$allocate();
                    o6 = api.o2.GeneralSettingsCatalog$l.$allocate();
                    ((api.o2.GeneralSettingsCatalog$l) o6).$init(o0);
                    o7 = api.z1.StorageKey.Theme;
                    o24 = api.f7.V.c(o7);
                    i26 = 190;
                    i27 = 0;
                    o27 = null;
                    i19 = 0;
                    o19 = null;
                    i23 = 0;
                    o23 = null;
                    i25 = 0;
                    o25 = null;
                    o17 = o37;
                    o18 = o6;
                    ((api.o2.RowDynamic) o17).$init(o18, o19, o20, o21, o22, o23, o24, o25, i26, o27);
                    i39 = 600;
                    i40 = 0;
                    o40 = null;
                    i32 = 0;
                    o32 = null;
                    i33 = 0;
                    o33 = null;
                    i35 = 0;
                    o35 = null;
                    i38 = 0;
                    o38 = null;
                    o28 = o2;
                    o29 = o1;
                    o31 = o3;
                    o36 = o4;
                    ((api.o2.SettingDescriptor) o28).$init(o29, o30, o31, o32, o33, o34, o35, o36, o37, i38, i39, o40);
                    o3 = api.o2.SettingDescriptor.$allocate();
                    o1 = api.o2.SettingKey$d.$allocate();
                    o4 = api.o2.StaticSettingId.GeneralHighContrastTheme;
                    ((api.o2.SettingKey$d) o1).$init(o4);
                    o19 = ((api.o2.SettingCategories) o15).getGeneral();
                    o4 = api.o2.SettingText$g.$allocate();
                    i6 = api.e.l.ob;
                    ((api.o2.SettingText$g) o4).$init(i6, o14, i5, o14);
                    i6 = api.e.e.j1;
                    o23 = api.java.lang.Integer.valueOf(i6);
                    i6 = api.e.e.i1;
                    o24 = api.java.lang.Integer.valueOf(i6);
                    o6 = api.o2.SettingBehavior$g.$allocate();
                    o7 = api.o2.SettingBehavior$f.$allocate();
                    o8 = api.o2.GeneralSettingsCatalog$m.$allocate();
                    ((api.o2.GeneralSettingsCatalog$m) o8).$init(o0);
                    o9 = api.o2.GeneralSettingsCatalog$n.$allocate();
                    ((api.o2.GeneralSettingsCatalog$n) o9).$init(o0);
                    ((api.o2.SettingBehavior$f) o7).$init(o8, o9);
                    ((api.o2.SettingBehavior$g) o6).$init(o7);
                    o7 = api.o2.RowDynamic.$allocate();
                    o28 = api.o2.GeneralSettingsCatalog$o.e;
                    o8 = api.z1.StorageKey.HighContrastTheme;
                    o32 = api.f7.V.c(o8);
                    i34 = 187;
                    i26 = 0;
                    o26 = null;
                    i29 = 0;
                    o29 = null;
                    i30 = 0;
                    o30 = null;
                    i31 = 0;
                    o31 = null;
                    o25 = o7;
                    ((api.o2.RowDynamic) o25).$init(o26, o27, o28, o29, o30, o31, o32, o33, i34, o35);
                    i28 = 536;
                    i27 = 0;
                    o27 = null;
                    o17 = o3;
                    o18 = o1;
                    o20 = o4;
                    o25 = o6;
                    o26 = o7;
                    ((api.o2.SettingDescriptor) o17).$init(o18, o19, o20, o21, o22, o23, o24, o25, o26, i27, i28, o29);
                    o4 = api.o2.SettingDescriptor.$allocate();
                    o1 = api.o2.SettingKey$d.$allocate();
                    o6 = api.o2.StaticSettingId.GeneralLanguage;
                    ((api.o2.SettingKey$d) o1).$init(o6);
                    o32 = ((api.o2.SettingCategories) o15).getGeneral();
                    o6 = api.o2.SettingText$g.$allocate();
                    i7 = api.e.l.pb;
                    ((api.o2.SettingText$g) o6).$init(i7, o14, i5, o14);
                    i7 = api.e.e.z1;
                    o36 = api.java.lang.Integer.valueOf(i7);
                    o7 = api.o2.SettingBehavior$d.$allocate();
                    o8 = api.o2.SettingRoute.$allocate();
                    i9 = api.e.f.i4;
                    ((api.o2.SettingRoute) o8).$init(i9, o14, i5, o14);
                    ((api.o2.SettingBehavior$d) o7).$init(o8);
                    o39 = api.o2.RowDynamic.$allocate();
                    o8 = api.o2.GeneralSettingsCatalog$p.$allocate();
                    ((api.o2.GeneralSettingsCatalog$p) o8).$init(o0);
                    o9 = api.z1.StorageKey.LanguageCode;
                    o24 = api.f7.V.c(o9);
                    i26 = 190;
                    i27 = 0;
                    o27 = null;
                    i19 = 0;
                    o19 = null;
                    i20 = 0;
                    o20 = null;
                    i23 = 0;
                    o23 = null;
                    i25 = 0;
                    o25 = null;
                    o17 = o39;
                    o18 = o8;
                    ((api.o2.RowDynamic) o17).$init(o18, o19, o20, o21, o22, o23, o24, o25, i26, o27);
                    i41 = 600;
                    i42 = 0;
                    o42 = null;
                    i34 = 0;
                    o34 = null;
                    i37 = 0;
                    o37 = null;
                    i40 = 0;
                    o40 = null;
                    o30 = o4;
                    o31 = o1;
                    o33 = o6;
                    o38 = o7;
                    ((api.o2.SettingDescriptor) o30).$init(o31, o32, o33, o34, o35, o36, o37, o38, o39, i40, i41, o42);
                    o6 = api.o2.SettingDescriptor.$allocate();
                    o1 = api.o2.SettingKey$d.$allocate();
                    o7 = api.o2.StaticSettingId.GeneralUpdates;
                    ((api.o2.SettingKey$d) o1).$init(o7);
                    o19 = ((api.o2.SettingCategories) o15).getGeneral();
                    o7 = api.o2.SettingText$g.$allocate();
                    i8 = api.e.l.ub;
                    ((api.o2.SettingText$g) o7).$init(i8, o14, i5, o14);
                    i8 = api.e.e.b3;
                    o23 = api.java.lang.Integer.valueOf(i8);
                    o8 = api.o2.SettingBehavior$d.$allocate();
                    o9 = api.o2.SettingRoutes.a;
                    o10 = ((api.o2.SettingRoutes) o9).getUpdates();
                    ((api.o2.SettingBehavior$d) o8).$init(o10);
                    i28 = 856;
                    i24 = 0;
                    o24 = null;
                    i26 = 0;
                    o26 = null;
                    i27 = 0;
                    o27 = null;
                    o17 = o6;
                    o18 = o1;
                    o20 = o7;
                    o25 = o8;
                    ((api.o2.SettingDescriptor) o17).$init(o18, o19, o20, o21, o22, o23, o24, o25, o26, i27, i28, o29);
                    o7 = api.o2.SettingDescriptor.$allocate();
                    o1 = api.o2.SettingKey$d.$allocate();
                    o8 = api.o2.StaticSettingId.GeneralNotifications;
                    ((api.o2.SettingKey$d) o1).$init(o8);
                    o32 = ((api.o2.SettingCategories) o15).getGeneral();
                    o8 = api.o2.SettingText$g.$allocate();
                    i10 = api.e.l.qb;
                    ((api.o2.SettingText$g) o8).$init(i10, o14, i5, o14);
                    i10 = api.e.e.o0;
                    o36 = api.java.lang.Integer.valueOf(i10);
                    o10 = api.o2.SettingBehavior$a.$allocate();
                    o11 = api.o2.SettingBehavior$c.$allocate();
                    o12 = api.o2.GeneralSettingsCatalog$a.e;
                    ((api.o2.SettingBehavior$c) o11).$init(o12);
                    ((api.o2.SettingBehavior$a) o10).$init(o11);
                    i41 = 856;
                    i39 = 0;
                    o39 = null;
                    o30 = o7;
                    o31 = o1;
                    o33 = o8;
                    o38 = o10;
                    ((api.o2.SettingDescriptor) o30).$init(o31, o32, o33, o34, o35, o36, o37, o38, o39, i40, i41, o42);
                    o8 = api.o2.SettingDescriptor.$allocate();
                    o1 = api.o2.SettingKey$d.$allocate();
                    o10 = api.o2.StaticSettingId.GeneralTechnicalAndInteractionData;
                    ((api.o2.SettingKey$d) o1).$init(o10);
                    o19 = ((api.o2.SettingCategories) o15).getGeneral();
                    o10 = api.o2.SettingText$g.$allocate();
                    i11 = api.e.l.sb;
                    ((api.o2.SettingText$g) o10).$init(i11, o14, i5, o14);
                    i11 = api.e.e.L1;
                    o23 = api.java.lang.Integer.valueOf(i11);
                    i11 = api.e.e.M1;
                    o24 = api.java.lang.Integer.valueOf(i11);
                    o11 = api.o2.SettingRoute.$allocate();
                    i12 = api.e.f.p5;
                    ((api.o2.SettingRoute) o11).$init(i12, o14, i5, o14);
                    o12 = api.o2.GeneralSettingsCatalog$b.$allocate();
                    ((api.o2.GeneralSettingsCatalog$b) o12).$init(o0);
                    o13 = api.o2.GeneralSettingsCatalog$c.$allocate();
                    ((api.o2.GeneralSettingsCatalog$c) o13).$init(o0);
                    o25 = api.o2.ToggleBehaviors.a(o11, o12, o13);
                    o11 = api.o2.RowDynamic.$allocate();
                    o29 = api.o2.GeneralSettingsCatalog$d.e;
                    o12 = api.z1.StorageKey.TechnicalAndInteractionData;
                    o33 = api.f7.V.c(o12);
                    i35 = 187;
                    i36 = 0;
                    o36 = null;
                    i27 = 0;
                    o27 = null;
                    i28 = 0;
                    o28 = null;
                    i30 = 0;
                    o30 = null;
                    i31 = 0;
                    o31 = null;
                    i32 = 0;
                    o32 = null;
                    o26 = o11;
                    ((api.o2.RowDynamic) o26).$init(o27, o28, o29, o30, o31, o32, o33, o34, i35, o36);
                    i28 = 536;
                    i29 = 0;
                    o29 = null;
                    i27 = 0;
                    o27 = null;
                    o17 = o8;
                    o18 = o1;
                    o20 = o10;
                    ((api.o2.SettingDescriptor) o17).$init(o18, o19, o20, o21, o22, o23, o24, o25, o26, i27, i28, o29);
                    o10 = api.o2.SettingDescriptor.$allocate();
                    o1 = api.o2.SettingKey$d.$allocate();
                    o11 = api.o2.StaticSettingId.GeneralCrashReporting;
                    ((api.o2.SettingKey$d) o1).$init(o11);
                    o32 = ((api.o2.SettingCategories) o15).getGeneral();
                    o11 = api.o2.SettingText$g.$allocate();
                    i12 = api.e.l.mb;
                    ((api.o2.SettingText$g) o11).$init(i12, o14, i5, o14);
                    i12 = api.e.e.q0;
                    o36 = api.java.lang.Integer.valueOf(i12);
                    i12 = api.e.e.r0;
                    o37 = api.java.lang.Integer.valueOf(i12);
                    o12 = api.o2.SettingRoute.$allocate();
                    i13 = api.e.f.o4;
                    ((api.o2.SettingRoute) o12).$init(i13, o14, i5, o14);
                    o13 = api.o2.GeneralSettingsCatalog$e.$allocate();
                    ((api.o2.GeneralSettingsCatalog$e) o13).$init(o0);
                    o5 = api.o2.GeneralSettingsCatalog$f.$allocate();
                    ((api.o2.GeneralSettingsCatalog$f) o5).$init(o0);
                    o38 = api.o2.ToggleBehaviors.a(o12, o13, o5);
                    o5 = api.o2.RowDynamic.$allocate();
                    o42 = api.o2.GeneralSettingsCatalog$g.e;
                    o12 = api.z1.StorageKey.AutomaticCrashReporting;
                    o46 = api.f7.V.c(o12);
                    i48 = 187;
                    i49 = 0;
                    o49 = null;
                    i40 = 0;
                    o40 = null;
                    i41 = 0;
                    o41 = null;
                    i43 = 0;
                    o43 = null;
                    i44 = 0;
                    o44 = null;
                    i45 = 0;
                    o45 = null;
                    i47 = 0;
                    o47 = null;
                    o39 = o5;
                    ((api.o2.RowDynamic) o39).$init(o40, o41, o42, o43, o44, o45, o46, o47, i48, o49);
                    i41 = 536;
                    i42 = 0;
                    o42 = null;
                    i35 = 0;
                    o35 = null;
                    i40 = 0;
                    o40 = null;
                    o30 = o10;
                    o31 = o1;
                    o33 = o11;
                    ((api.o2.SettingDescriptor) o30).$init(o31, o32, o33, o34, o35, o36, o37, o38, o39, i40, i41, o42);
                    o11 = api.o2.SettingDescriptor.$allocate();
                    o1 = api.o2.SettingKey$d.$allocate();
                    o5 = api.o2.StaticSettingId.GeneralAdvanced;
                    ((api.o2.SettingKey$d) o1).$init(o5);
                    o45 = ((api.o2.SettingCategories) o15).getGeneral();
                    o5 = api.o2.SettingText$g.$allocate();
                    i12 = api.e.l.kb;
                    i13 = 2;
                    ((api.o2.SettingText$g) o5).$init(i12, o14, i13, o14);
                    i12 = api.e.e.E2;
                    o49 = api.java.lang.Integer.valueOf(i12);
                    o12 = api.o2.SettingBehavior$d.$allocate();
                    o9 = ((api.o2.SettingRoutes) o9).getAdvanced();
                    ((api.o2.SettingBehavior$d) o12).$init(o9);
                    i54 = 856;
                    i55 = 0;
                    o55 = null;
                    i48 = 0;
                    o48 = null;
                    i50 = 0;
                    o50 = null;
                    i52 = 0;
                    o52 = null;
                    i53 = 0;
                    o53 = null;
                    o43 = o11;
                    o44 = o1;
                    o46 = o5;
                    o51 = o12;
                    ((api.o2.SettingDescriptor) o43).$init(o44, o45, o46, o47, o48, o49, o50, o51, o52, i53, i54, o55);
                    o1 = o16;
                    o5 = o6;
                    o6 = o7;
                    o7 = o8;
                    o8 = o10;
                    o9 = o11;
                    o1 = new api.o2.SettingDescriptor[] {(api.o2.SettingDescriptor) o1, (api.o2.SettingDescriptor) o2, (api.o2.SettingDescriptor) o3, (api.o2.SettingDescriptor) o4, (api.o2.SettingDescriptor) o5, (api.o2.SettingDescriptor) o6, (api.o2.SettingDescriptor) o7, (api.o2.SettingDescriptor) o8, (api.o2.SettingDescriptor) o9};
                    o1 = api.f7.q.p(o1);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.o2.SettingDescriptor.class);
                    o4 = ((api.o2.SettingDescriptor) o4).getKey();
                    o5 = api.o2.SettingKey$d.$allocate();
                    o6 = api.o2.StaticSettingId.GeneralLanguage;
                    ((api.o2.SettingKey$d) o5).$init(o6);
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o4, o5);
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    o4 = ((api.o2.GeneralSettingsCatalog) o0).configurations;
                    o4 = ((api.D1.Configurations) o4).q();
                    o5 = ((api.o2.GeneralSettingsCatalog) o0).settingsManager;
                    o5 = ((api.a1.SettingsManager) o5).getLanguageCode();
                    i4 = ((api.java.util.Map) o4).containsKey(o5);
                    if (i4 != 0) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 6:
                    return o2;
            }
        }
    }

    /** b(Lo2/l;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = api.o2.SettingsCatalog$a.a(self, arg1);
        return arg1;
    }

    /** j(Ljava/lang/String;LD1/a;LF5/f;)Lo2/F0; */
    public static Object j(Object self, Object languageCode, Object configurations, Object localization) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D1.Configurations) configurations).q();
                    o0 = ((api.java.util.Map) o0).get(languageCode);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    o2 = ((api.D1.Configurations) configurations).o();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(languageCode, o2);
                    i2 = 2;
                    if (iA1 == 0) { block = 6; continue; }
                case 2:
                    languageCode = ((api.o2.GeneralSettingsCatalog) self).k(localization, configurations);
                    if (languageCode == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Number) languageCode).intValue();
                    configurations = api.o2.SettingText$g.$allocate();
                    ((api.o2.SettingText$g) configurations).$init(iA1, o1, i2, o1);
                    block = 5; continue;
                case 4:
                    languageCode = ((api.F5.Localization) localization).b();
                    languageCode = ((api.F5.LocaleInfo) languageCode).b();
                    languageCode = ((api.F5.Locale) languageCode).a();
                    languageCode = ((api.java.util.Locale) languageCode).getDisplayLanguage(languageCode);
                    configurations = "let(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(languageCode, configurations);
                    languageCode = api.g.StringExtenstions.d(languageCode);
                    configurations = api.o2.SettingText$f.$allocate();
                    ((api.o2.SettingText$f) configurations).$init(languageCode, o1);
                case 5:
                    languageCode = api.o2.SettingText$g.$allocate();
                    iA3 = api.e.l.nb;
                    o0 = api.o2.SettingText$g.$allocate();
                    i1 = api.e.l.V1;
                    configurations = api.f7.q.e(configurations);
                    ((api.o2.SettingText$g) o0).$init(i1, configurations);
                    configurations = api.f7.q.e(o0);
                    ((api.o2.SettingText$g) languageCode).$init(iA3, configurations);
                    block = 7; continue;
                case 6:
                    languageCode = api.o2.SettingText$g.$allocate();
                    iA2 = api.e.l.nb;
                    localization = api.o2.SettingText$g.$allocate();
                    ((api.o2.SettingText$g) localization).$init(i0, o1, i2, o1);
                    localization = api.f7.q.e(localization);
                    ((api.o2.SettingText$g) languageCode).$init(iA2, localization);
                case 7:
                    return languageCode;
                case 8:
                    languageCode = api.o2.SettingText$f.$allocate();
                    configurations = "";
                    ((api.o2.SettingText$f) languageCode).$init(configurations, o1);
                    return languageCode;
            }
        }
    }

    /** k(LF5/f;LD1/a;)Ljava/lang/Integer; */
    public static Object k(Object self, Object localization, Object configurations) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "localization";
                    api.kotlin.jvm.internal.Intrinsics.g(localization, o0);
                    o0 = "configurations";
                    api.kotlin.jvm.internal.Intrinsics.g(configurations, o0);
                    o0 = ((api.F5.Localization) localization).b();
                    o0 = ((api.F5.LocaleInfo) o0).a();
                    localization = ((api.F5.Localization) localization).b();
                    localization = ((api.F5.LocaleInfo) localization).c();
                    o1 = ((api.D1.Configurations) configurations).q();
                    o1 = ((api.java.util.Map) o1).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i3 = 1;
                    i4 = api.N8.o.x(o2, localization, i3);
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    i3 = api.N8.o.x(o2, o0, i3);
                    if (i3 == 0) { block = 1; continue; }
                case 4:
                    localization = ((api.D1.Configurations) configurations).q();
                    localization = ((api.java.util.Map) localization).get(o2);
                    localization = bridge.Runtime.cast(localization, api.java.lang.Integer.class);
                    return localization;
                case 5:
                    iA1 = 0;
                    localization = null;
                    return localization;
            }
        }
    }
}
