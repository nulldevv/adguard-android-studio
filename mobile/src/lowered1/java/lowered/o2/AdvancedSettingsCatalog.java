package lowered.o2;

/** AdvancedSettingsCatalog.kt (o2.c) */
public final class AdvancedSettingsCatalog {
    /** Lm/b; */
    public Object automationManager;
    /** La1/a; */
    public Object settingsManager;
    /** Lo/a; */
    public Object androidPermissionManager;
    /** Lh/g; */
    public Object logLevelManager;
    /** Lm3/N; */
    public Object threading;

    /** <init>(Lm/b;La1/a;Lo/a;Lh/g;Lm3/N;)V */
    public static void initialize(Object self, Object automationManager, Object settingsManager, Object androidPermissionManager, Object logLevelManager, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "automationManager";
        api.kotlin.jvm.internal.Intrinsics.g(automationManager, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "androidPermissionManager";
        api.kotlin.jvm.internal.Intrinsics.g(androidPermissionManager, o0);
        o0 = "logLevelManager";
        api.kotlin.jvm.internal.Intrinsics.g(logLevelManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.AdvancedSettingsCatalog) self).automationManager = automationManager;
        ((api.o2.AdvancedSettingsCatalog) self).settingsManager = settingsManager;
        ((api.o2.AdvancedSettingsCatalog) self).androidPermissionManager = androidPermissionManager;
        ((api.o2.AdvancedSettingsCatalog) self).logLevelManager = logLevelManager;
        ((api.o2.AdvancedSettingsCatalog) self).threading = threading;
        return;
    }

    /** c(Lo2/c;)Lo/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.o2.AdvancedSettingsCatalog) arg1).androidPermissionManager;
        return arg1;
    }

    /** d(Lo2/c;)Lm/b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.o2.AdvancedSettingsCatalog) arg1).automationManager;
        return arg1;
    }

    /** e(Lo2/c;)Lh/g; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.o2.AdvancedSettingsCatalog) arg1).logLevelManager;
        return arg1;
    }

    /** f(Lo2/c;)La1/a; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.o2.AdvancedSettingsCatalog) arg1).settingsManager;
        return arg1;
    }

    /** g(Lo2/c;)Lm3/N; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.o2.AdvancedSettingsCatalog) arg1).threading;
        return arg1;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null, o47 = null, o48 = null, o49 = null, o50 = null, o51 = null, o53 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i24 = 0, i25 = 0, i26 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0, i35 = 0, i36 = 0, i37 = 0, i38 = 0, i39 = 0, i40 = 0, i41 = 0, i45 = 0, i46 = 0, i47 = 0, i48 = 0, i50 = 0, i51 = 0, i52 = 0, i53 = 0;
        o0 = self;
        o2 = api.o2.SettingKey$d.$allocate();
        o1 = api.o2.StaticSettingId.AdvancedAutomation;
        ((api.o2.SettingKey$d) o2).$init(o1);
        o14 = api.o2.SettingCategories.a;
        o3 = ((api.o2.SettingCategories) o14).getAdvanced();
        o4 = api.o2.SettingText$g.$allocate();
        i1 = api.e.l.fh;
        i15 = 0;
        o15 = null;
        i13 = 2;
        ((api.o2.SettingText$g) o4).$init(i1, o15, i13, o15);
        o5 = api.o2.SettingText$g.$allocate();
        i1 = api.e.l.eh;
        ((api.o2.SettingText$g) o5).$init(i1, o15, i13, o15);
        o10 = api.o2.RowDynamic.$allocate();
        o1 = api.o2.SettingKey$d.$allocate();
        o6 = api.o2.StaticSettingId.AutomationEnabled;
        ((api.o2.SettingKey$d) o1).$init(o6);
        o22 = api.f7.V.c(o1);
        o1 = api.z1.StorageKey.AutomationEnabled;
        o23 = api.f7.V.c(o1);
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
        o16 = api.o2.SettingRoutes.a;
        o1 = ((api.o2.SettingRoutes) o16).getAutomation();
        o6 = api.o2.AdvancedSettingsCatalog$a.$allocate();
        ((api.o2.AdvancedSettingsCatalog$a) o6).$init(o0);
        o7 = api.o2.AdvancedSettingsCatalog$b.$allocate();
        ((api.o2.AdvancedSettingsCatalog$b) o7).$init(o0);
        o9 = api.o2.ToggleBehaviors.a(o1, o6, o7);
        o12 = api.o2.SettingDescriptor.$allocate();
        i17 = 624;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i11 = 0;
        o11 = null;
        o1 = o12;
        o27 = o12;
        i12 = i17;
        i0 = i13;
        o13 = o18;
        ((api.o2.SettingDescriptor) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10, i11, i12, o13);
        o1 = api.o2.SettingKey$d.$allocate();
        o2 = api.o2.StaticSettingId.AdvancedWatchdog;
        ((api.o2.SettingKey$d) o1).$init(o2);
        o30 = ((api.o2.SettingCategories) o14).getAdvanced();
        o2 = api.o2.SettingText$g.$allocate();
        i3 = api.e.l.zh;
        ((api.o2.SettingText$g) o2).$init(i3, o15, i0, o15);
        o3 = api.o2.SettingText$g.$allocate();
        i4 = api.e.l.yh;
        ((api.o2.SettingText$g) o3).$init(i4, o15, i0, o15);
        o4 = api.o2.RowDynamic.$allocate();
        o5 = api.o2.AdvancedSettingsCatalog$c.$allocate();
        o6 = self;
        ((api.o2.AdvancedSettingsCatalog$c) o5).$init(o6);
        o7 = api.z1.StorageKey.WatchdogEnabled;
        o38 = api.f7.V.c(o7);
        i40 = 189;
        i41 = 0;
        o41 = null;
        i32 = 0;
        o32 = null;
        i34 = 0;
        o34 = null;
        i35 = 0;
        o35 = null;
        i36 = 0;
        o36 = null;
        i37 = 0;
        o37 = null;
        i39 = 0;
        o39 = null;
        o31 = o4;
        o33 = o5;
        ((api.o2.RowDynamic) o31).$init(o32, o33, o34, o35, o36, o37, o38, o39, i40, o41);
        o5 = api.o2.SettingBehavior$e.$allocate();
        o7 = ((api.o2.SettingRoutes) o16).getWatchdog();
        o8 = api.o2.SettingBehavior$f.$allocate();
        o9 = api.o2.AdvancedSettingsCatalog$d.$allocate();
        ((api.o2.AdvancedSettingsCatalog$d) o9).$init(o6);
        o10 = api.o2.AdvancedSettingsCatalog$e.$allocate();
        ((api.o2.AdvancedSettingsCatalog$e) o10).$init(o6);
        ((api.o2.SettingBehavior$f) o8).$init(o9, o10);
        ((api.o2.SettingBehavior$e) o5).$init(o7, o8);
        o7 = api.o2.SettingDescriptor.$allocate();
        i39 = 624;
        i40 = 0;
        o40 = null;
        i33 = 0;
        o33 = null;
        i38 = 0;
        o38 = null;
        o28 = o7;
        o29 = o1;
        o31 = o2;
        o32 = o3;
        o36 = o5;
        o37 = o4;
        ((api.o2.SettingDescriptor) o28).$init(o29, o30, o31, o32, o33, o34, o35, o36, o37, i38, i39, o40);
        o1 = api.o2.SettingKey$d.$allocate();
        o2 = api.o2.StaticSettingId.AdvancedLoggingLevel;
        ((api.o2.SettingKey$d) o1).$init(o2);
        o43 = ((api.o2.SettingCategories) o14).getAdvanced();
        o2 = api.o2.SettingText$g.$allocate();
        i3 = api.e.l.th;
        ((api.o2.SettingText$g) o2).$init(i3, o15, i0, o15);
        o50 = api.o2.RowDynamic.$allocate();
        o3 = api.o2.AdvancedSettingsCatalog$f.$allocate();
        ((api.o2.AdvancedSettingsCatalog$f) o3).$init(o6);
        o4 = api.z1.StorageKey.LogLevel;
        o35 = api.f7.V.c(o4);
        i37 = 190;
        i38 = 0;
        o38 = null;
        i30 = 0;
        o30 = null;
        i31 = 0;
        o31 = null;
        i32 = 0;
        o32 = null;
        i36 = 0;
        o36 = null;
        o28 = o50;
        o29 = o3;
        ((api.o2.RowDynamic) o28).$init(o29, o30, o31, o32, o33, o34, o35, o36, i37, o38);
        o3 = api.o2.SettingBehavior$a.$allocate();
        o4 = api.o2.SettingBehavior$c.$allocate();
        o5 = api.o2.AdvancedSettingsCatalog$g.$allocate();
        ((api.o2.AdvancedSettingsCatalog$g) o5).$init(o6);
        ((api.o2.SettingBehavior$c) o4).$init(o5);
        ((api.o2.SettingBehavior$a) o3).$init(o4);
        o4 = api.o2.SettingDescriptor.$allocate();
        i52 = 632;
        i53 = 0;
        o53 = null;
        i45 = 0;
        o45 = null;
        i46 = 0;
        o46 = null;
        i47 = 0;
        o47 = null;
        i48 = 0;
        o48 = null;
        i51 = 0;
        o51 = null;
        o41 = o4;
        o42 = o1;
        o44 = o2;
        o49 = o3;
        ((api.o2.SettingDescriptor) o41).$init(o42, o43, o44, o45, o46, o47, o48, o49, o50, i51, i52, o53);
        o1 = api.o2.SettingDescriptor.$allocate();
        o2 = api.o2.SettingKey$d.$allocate();
        o3 = api.o2.StaticSettingId.AdvancedExportLogs;
        ((api.o2.SettingKey$d) o2).$init(o3);
        o30 = ((api.o2.SettingCategories) o14).getAdvanced();
        o3 = api.o2.SettingText$g.$allocate();
        i5 = api.e.l.mh;
        ((api.o2.SettingText$g) o3).$init(i5, o15, i0, o15);
        o5 = api.o2.SettingBehavior$a.$allocate();
        o8 = api.o2.SettingBehavior$c.$allocate();
        o9 = api.o2.AdvancedSettingsCatalog$h.e;
        ((api.o2.SettingBehavior$c) o8).$init(o9);
        ((api.o2.SettingBehavior$a) o5).$init(o8);
        i39 = 888;
        i35 = 0;
        o35 = null;
        i37 = 0;
        o37 = null;
        i38 = 0;
        o38 = null;
        o28 = o1;
        o29 = o2;
        o31 = o3;
        o36 = o5;
        ((api.o2.SettingDescriptor) o28).$init(o29, o30, o31, o32, o33, o34, o35, o36, o37, i38, i39, o40);
        o2 = api.o2.SettingDescriptor.$allocate();
        o3 = api.o2.SettingKey$d.$allocate();
        o5 = api.o2.StaticSettingId.AdvancedLowLevel;
        ((api.o2.SettingKey$d) o3).$init(o5);
        o43 = ((api.o2.SettingCategories) o14).getAdvanced();
        o5 = api.o2.SettingText$g.$allocate();
        i8 = api.e.l.vh;
        ((api.o2.SettingText$g) o5).$init(i8, o15, i0, o15);
        o8 = api.o2.SettingText$g.$allocate();
        i9 = api.e.l.uh;
        ((api.o2.SettingText$g) o8).$init(i9, o15, i0, o15);
        o0 = api.o2.SettingBehavior$d.$allocate();
        o9 = ((api.o2.SettingRoutes) o16).getLowLevel();
        ((api.o2.SettingBehavior$d) o0).$init(o9);
        i52 = 880;
        i50 = 0;
        o50 = null;
        o41 = o2;
        o42 = o3;
        o44 = o5;
        o45 = o8;
        o49 = o0;
        ((api.o2.SettingDescriptor) o41).$init(o42, o43, o44, o45, o46, o47, o48, o49, o50, i51, i52, o53);
        o0 = o27;
        o0 = new api.o2.SettingDescriptor[] {(api.o2.SettingDescriptor) o0, (api.o2.SettingDescriptor) o7, (api.o2.SettingDescriptor) o4, (api.o2.SettingDescriptor) o1, (api.o2.SettingDescriptor) o2};
        o0 = api.f7.q.p(o0);
        return o0;
    }

    /** b(Lo2/l;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = api.o2.SettingsCatalog$a.a(self, arg1);
        return arg1;
    }
}
