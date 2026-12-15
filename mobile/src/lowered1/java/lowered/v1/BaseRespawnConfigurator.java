package lowered.v1;

/** BaseRespawnConfigurator.kt (v1.d) */
public final class BaseRespawnConfigurator {

    /** <init>(Landroid/content/Context;Lm3/N;Ljava/lang/String;)V */
    public static void initialize(Object self, Object context, Object threading, Object name) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = api.v3.DIRequisite.$allocate();
        o1 = "base";
        ((api.v3.DIRequisite) o0).$init(o1, context);
        ((api.W3.AndroidRespawnConfigurator) self).$init(name, o0, threading);
        context = api.v3.d.a;
        threading = api.l3.KitDIRuntime.a();
        ((api.v3.d) context).i(threading);
        return;
    }

    /** <init>(Landroid/content/Context;Lm3/N;Ljava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = "base";
                case 2:
                    ((api.v1.BaseRespawnConfigurator) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** A(Lv1/d;Lv3/e;Lv3/g;)Ll4/c; */
    public static Object A(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.W3.AndroidRespawnConfigurator) arg1).j(arg2, arg3);
        return arg1;
    }

    /** B(Lv1/d;)LC3/f; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.W3.AndroidRespawnConfigurator) arg1).k();
        return arg1;
    }

    /** C(Lv1/d;Lv3/e;Lv3/g;)Lo4/b; */
    public static Object C(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.W3.AndroidRespawnConfigurator) arg1).r(arg2, arg3);
        return arg1;
    }

    /** D(Lv1/d;Lv3/e;Ljava/lang/String;)Lo4/b; */
    public static Object D(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.v1.BaseRespawnConfigurator) arg1).H(arg2, arg3);
        return arg1;
    }

    /** E(Lv1/d;Lv3/e;Lv3/g;)Lq4/a; */
    public static Object E(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.W3.AndroidRespawnConfigurator) arg1).t(arg2, arg3);
        return arg1;
    }

    /** F(Lv1/d;Landroid/content/Context;)Lf3/f; */
    public static Object F(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.v1.BaseRespawnConfigurator) arg1).I(arg2);
        return arg1;
    }

    /** G(Lv1/d;Lcom/adguard/corelibs/CoreLibs$Versions;)Ljava/lang/String; */
    public static Object G(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.v1.BaseRespawnConfigurator) arg1).N(arg2);
        return arg1;
    }

    /** H(Lv3/e;Ljava/lang/String;)Lo4/b; */
    public static Object H(Object self, Object bundle, Object prefsName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        o0 = api.m3.Bus$e.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        i1 = 0;
        o1 = null;
        o0 = ((api.v3.DIDependencyBundle) bundle).b(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        o2 = api.o4.EncryptedPreferencesAdapter.$allocate();
        o3 = ((api.W3.CommonRespawnConfigurator) self).getRequisite();
        o3 = ((api.v3.DIRequisite) o3).a();
        o4 = api.v1.BaseRespawnConfigurator$d.$allocate();
        ((api.v1.BaseRespawnConfigurator$d) o4).$init(o0);
        ((api.o4.EncryptedPreferencesAdapter) o2).$init(o3, prefsName, o4);
        prefsName = api.g4.PreferencesAdapterBootstrapDecorator.$allocate();
        o0 = api.f4.StorageBootstrapper.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        o0 = ((api.v3.DIDependencyBundle) bundle).b(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.f4.StorageBootstrapper.class);
        o3 = api.m3.Threading.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        bundle = ((api.v3.DIDependencyBundle) bundle).b(o3, o1);
        bundle = bridge.Runtime.cast(bundle, api.m3.Threading.class);
        ((api.g4.PreferencesAdapterBootstrapDecorator) prefsName).$init(o2, o0, bundle);
        return prefsName;
    }

    /** I(Landroid/content/Context;)Lf3/f; */
    public static Object I(Object self, Object context) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f3.AndroidFlmPlatformEnvironment.$allocate();
                    ((api.f3.AndroidFlmPlatformEnvironment) o0).$init(context);
                    context = ((api.f3.AndroidFlmPlatformEnvironment) o0).getAppVersion();
                    iA1 = ((api.java.lang.CharSequence) context).length();
                    if (iA1 <= 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    context = api.v1.BaseRespawnConfigurator$e.$allocate();
                    ((api.v1.BaseRespawnConfigurator$e) context).$init(o0);
                    o0 = context;
                case 3:
                    return o0;
            }
        }
    }

    /** J(Landroid/content/Context;LD1/a;Lx5/c;LC3/n;)V */
    public static void J(Object self, Object context, Object configurations, Object buildAuthenticity, Object log) throws Throwable {
        Object o0 = null;
        o0 = api.v1.BaseRespawnConfigurator$f.$allocate();
        ((api.v1.BaseRespawnConfigurator$f) o0).$init(log);
        log = api.v1.BaseRespawnConfigurator$g.$allocate();
        ((api.v1.BaseRespawnConfigurator$g) log).$init(configurations, self, context, buildAuthenticity);
        api.U3.ListPrinterPackager$b.a(o0, log);
        return;
    }

    /** K(Landroid/content/Context;)V */
    public static void K(Object self, Object context) throws Throwable {
        ((api.v1.BaseRespawnConfigurator) self).L(context);
        return;
    }

    /** L(Landroid/content/Context;)V */
    public static void L(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i4 = 0, i6 = 0, i8 = 0;
        o0 = api.u1.PackageReceiver.$allocate();
        o1 = api.v3.d.a;
        o2 = api.m3.Bus$e.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o2);
        i4 = 0;
        o4 = null;
        o3 = ((api.v3.d) o1).f(o3, o4);
        o3 = bridge.Runtime.cast(o3, api.m3.Bus$e.class);
        o5 = api.m3.Threading.class;
        o6 = api.kotlin.jvm.internal.Reflection.b(o5);
        o6 = ((api.v3.d) o1).f(o6, o4);
        o6 = bridge.Runtime.cast(o6, api.m3.Threading.class);
        ((api.u1.PackageReceiver) o0).$init(o3, o6);
        o3 = api.android.content.IntentFilter.$allocate();
        ((api.android.content.IntentFilter) o3).$init();
        o6 = "android.intent.action.PACKAGE_ADDED";
        ((api.android.content.IntentFilter) o3).addAction(o6);
        o6 = "android.intent.action.PACKAGE_REMOVED";
        ((api.android.content.IntentFilter) o3).addAction(o6);
        o6 = "android.intent.action.PACKAGE_FULLY_REMOVED";
        ((api.android.content.IntentFilter) o3).addAction(o6);
        o6 = "package";
        ((api.android.content.IntentFilter) o3).addDataScheme(o6);
        o6 = api.e7.Unit.a;
        i6 = 1;
        api.y3.ReceiverExtensions.a(context, o0, o3, i6);
        o0 = api.u1.NotificationCancelledReceiver.$allocate();
        o3 = api.G0.NotificationManager.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o3 = ((api.v3.d) o1).f(o3, o4);
        o8 = o3;
        o8 = bridge.Runtime.cast(o8, api.G0.NotificationManager.class);
        o3 = api.H.FirewallManager.class;
        o7 = api.kotlin.jvm.internal.Reflection.b(o3);
        o7 = ((api.v3.d) o1).f(o7, o4);
        o9 = o7;
        o9 = bridge.Runtime.cast(o9, api.H.FirewallManager.class);
        o7 = api.K0.PlusManager.class;
        o7 = api.kotlin.jvm.internal.Reflection.b(o7);
        o7 = ((api.v3.d) o1).f(o7, o4);
        o10 = o7;
        o10 = bridge.Runtime.cast(o10, api.K0.PlusManager.class);
        o7 = api.i.ApplicationUpdateManager.class;
        o7 = api.kotlin.jvm.internal.Reflection.b(o7);
        o7 = ((api.v3.d) o1).f(o7, o4);
        o11 = o7;
        o11 = bridge.Runtime.cast(o11, api.i.ApplicationUpdateManager.class);
        o7 = api.kotlin.jvm.internal.Reflection.b(o5);
        o7 = ((api.v3.d) o1).f(o7, o4);
        o12 = o7;
        o12 = bridge.Runtime.cast(o12, api.m3.Threading.class);
        o7 = o0;
        ((api.u1.NotificationCancelledReceiver) o7).$init(o8, o9, o10, o11, o12);
        o7 = api.android.content.IntentFilter.$allocate();
        ((api.android.content.IntentFilter) o7).$init();
        o8 = "com.adguard.android.manager.notification.NOTIFICATION_CANCELLED";
        ((api.android.content.IntentFilter) o7).addAction(o8);
        i8 = 0;
        o8 = null;
        api.y3.ReceiverExtensions.a(context, o0, o7, i8);
        o0 = api.u1.FirewallNotificationReceiver.$allocate();
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o3 = ((api.v3.d) o1).f(o3, o4);
        o3 = bridge.Runtime.cast(o3, api.H.FirewallManager.class);
        o7 = api.kotlin.jvm.internal.Reflection.b(o5);
        o7 = ((api.v3.d) o1).f(o7, o4);
        o7 = bridge.Runtime.cast(o7, api.m3.Threading.class);
        ((api.u1.FirewallNotificationReceiver) o0).$init(o3, o7);
        o3 = api.android.content.IntentFilter.$allocate();
        ((api.android.content.IntentFilter) o3).$init();
        o7 = "Allow app temporary";
        ((api.android.content.IntentFilter) o3).addAction(o7);
        o7 = "Mute app";
        ((api.android.content.IntentFilter) o3).addAction(o7);
        api.y3.ReceiverExtensions.a(context, o0, o3, i8);
        o0 = api.V3.ScreenStateReceiver.$allocate();
        o3 = api.kotlin.jvm.internal.Reflection.b(o2);
        o3 = ((api.v3.d) o1).f(o3, o4);
        o3 = bridge.Runtime.cast(o3, api.m3.Bus$e.class);
        ((api.V3.ScreenStateReceiver) o0).$init(o3);
        o3 = api.android.content.IntentFilter.$allocate();
        ((api.android.content.IntentFilter) o3).$init();
        o7 = "android.intent.action.SCREEN_ON";
        ((api.android.content.IntentFilter) o3).addAction(o7);
        o7 = "android.intent.action.SCREEN_OFF";
        ((api.android.content.IntentFilter) o3).addAction(o7);
        api.y3.ReceiverExtensions.a(context, o0, o3, i6);
        o0 = api.u1.SlowDownNotificationReceiver.$allocate();
        o3 = api.G0.SlowDownNotificationManager.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o3 = ((api.v3.d) o1).f(o3, o4);
        o3 = bridge.Runtime.cast(o3, api.G0.SlowDownNotificationManager.class);
        o7 = api.kotlin.jvm.internal.Reflection.b(o2);
        o7 = ((api.v3.d) o1).f(o7, o4);
        o7 = bridge.Runtime.cast(o7, api.m3.Bus$e.class);
        ((api.u1.SlowDownNotificationReceiver) o0).$init(o3, o7);
        o3 = api.android.content.IntentFilter.$allocate();
        ((api.android.content.IntentFilter) o3).$init();
        o7 = "com.adguard.android.manager.notification.SLOW_DOWN_NOTIFICATION_TAP";
        ((api.android.content.IntentFilter) o3).addAction(o7);
        api.y3.ReceiverExtensions.a(context, o0, o3, i8);
        o0 = api.u1.SystemLocaleChangeReceiver.$allocate();
        o3 = api.D1.Configurations.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o3 = ((api.v3.d) o1).f(o3, o4);
        o3 = bridge.Runtime.cast(o3, api.D1.Configurations.class);
        o7 = api.kotlin.jvm.internal.Reflection.b(o2);
        o7 = ((api.v3.d) o1).f(o7, o4);
        o7 = bridge.Runtime.cast(o7, api.m3.Bus$e.class);
        ((api.u1.SystemLocaleChangeReceiver) o0).$init(o3, o7);
        o3 = api.android.content.IntentFilter.$allocate();
        ((api.android.content.IntentFilter) o3).$init();
        o7 = "android.intent.action.LOCALE_CHANGED";
        ((api.android.content.IntentFilter) o3).addAction(o7);
        api.y3.ReceiverExtensions.a(context, o0, o3, i6);
        o0 = api.e3.IntegrationReceiver.$allocate();
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o2 = ((api.v3.d) o1).f(o2, o4);
        o2 = bridge.Runtime.cast(o2, api.m3.Bus$e.class);
        o3 = api.kotlin.jvm.internal.Reflection.b(o5);
        o1 = ((api.v3.d) o1).f(o3, o4);
        o1 = bridge.Runtime.cast(o1, api.m3.Threading.class);
        ((api.e3.IntegrationReceiver) o0).$init$2(o2, o1);
        o1 = api.android.content.IntentFilter.$allocate();
        ((api.android.content.IntentFilter) o1).$init();
        o2 = "synchronize";
        ((api.android.content.IntentFilter) o1).addAction(o2);
        api.y3.ReceiverExtensions.a(context, o0, o1, i6);
        return;
    }

    /** M()V */
    public static void M(Object self) throws Throwable {
        return;
    }

    /** N(Lcom/adguard/corelibs/CoreLibs$Versions;)Ljava/lang/String; */
    public static Object N(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = ((api.com.adguard.corelibs.CoreLibs$Versions) arg1).core;
        o1 = ((api.com.adguard.corelibs.CoreLibs$Versions) arg1).contentScript;
        o2 = ((api.com.adguard.corelibs.CoreLibs$Versions) arg1).scriptletsLibrary;
        o3 = ((api.com.adguard.corelibs.CoreLibs$Versions) arg1).stealthScript;
        arg1 = ((api.com.adguard.corelibs.CoreLibs$Versions) arg1).userScriptWrapper;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "[core=";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = " contentScript=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(o1);
        o0 = " scriptletsLibrary=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(o2);
        o0 = " stealthScript=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(o3);
        o0 = " userScriptWrapper=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(arg1);
        arg1 = "]";
        ((api.java.lang.StringBuilder) o4).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o4).$toString();
        return arg1;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.W3.CommonRespawnConfigurator) self).$parent$a();
                    o0 = api.v3.d.a;
                    o1 = api.u.CrashReportingManager.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i2 = 0;
                    o2 = null;
                    ((api.v3.d) o0).f(o1, o2);
                    o1 = api.com.adguard.android.management.filtering.FilteringManager.class;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o1);
                    ((api.v3.d) o0).f(o3, o2);
                    o3 = api.p.BatteryManager.class;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    ((api.v3.d) o0).f(o3, o2);
                    o3 = api.n0.IntegrationManager.class;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    ((api.v3.d) o0).f(o3, o2);
                    o3 = api.com.adguard.android.management.ApplicationLifecycleManager.class;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    ((api.v3.d) o0).f(o3, o2);
                    o3 = api.com.adguard.android.service.protectionstate.ProtectionStateServiceSupporter.class;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    ((api.v3.d) o0).f(o3, o2);
                    o3 = api.F3.ConnectivityManager.class;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    ((api.v3.d) o0).f(o3, o2);
                    o3 = api.h4.DatabaseAdapter.class;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    ((api.v3.d) o0).f(o3, o2);
                    o3 = api.G3.DeviceScreenStateAssistant.class;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    ((api.v3.d) o0).f(o3, o2);
                    o3 = api.J3.EventsManager.class;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o3);
                    ((api.v3.d) o0).f(o4, o2);
                    o4 = api.com.adguard.android.service.WatchdogService$a.class;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    ((api.v3.d) o0).f(o4, o2);
                    o4 = api.w3.PrivateDnsWatcher$l.class;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    o4 = ((api.v3.d) o0).f(o4, o2);
                    o4 = bridge.Runtime.cast(o4, api.w3.PrivateDnsWatcher$l.class);
                    ((api.w3.PrivateDnsWatcher$l) o4).start();
                    o4 = api.w3.PrivateDnsConflictManager.class;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    ((api.v3.d) o0).f(o4, o2);
                    o4 = api.G0.SlowDownNotificationManager.class;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    ((api.v3.d) o0).f(o4, o2);
                    o4 = api.G0.NotificationManager.class;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    ((api.v3.d) o0).f(o4, o2);
                    o4 = api.h.AppsProvider.class;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    ((api.v3.d) o0).f(o4, o2);
                    o4 = api.com.adguard.android.service.SamsungPayService$a.class;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    ((api.v3.d) o0).f(o4, o2);
                    o4 = api.u1.CloseSystemDialogsReceiver$a.class;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    ((api.v3.d) o0).f(o4, o2);
                    o4 = api.H.FirewallManager.class;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    ((api.v3.d) o0).f(o4, o2);
                    o4 = api.s.ConflictCaseManager.class;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    ((api.v3.d) o0).f(o4, o2);
                    o4 = api.k1.a.class;
                    o5 = api.kotlin.jvm.internal.Reflection.b(o4);
                    o5 = ((api.v3.d) o0).f(o5, o2);
                    o5 = bridge.Runtime.cast(o5, api.k1.a.class);
                    o6 = api.v1.BaseRespawnConfigurator$h.e;
                    ((api.k1.a) o5).setOnDnsFiltersUpdated(o6);
                    o5 = api.kotlin.jvm.internal.Reflection.b(o4);
                    o5 = ((api.v3.d) o0).f(o5, o2);
                    o5 = bridge.Runtime.cast(o5, api.k1.a.class);
                    o6 = api.v1.BaseRespawnConfigurator$i.e;
                    ((api.k1.a) o5).setOnStandardFiltersUpdated(o6);
                    o5 = api.Y0.ProtectionSettingsManager.class;
                    o5 = api.kotlin.jvm.internal.Reflection.b(o5);
                    ((api.v3.d) o0).f(o5, o2);
                    o5 = api.m.UpdatesAutomatableModule.class;
                    o5 = api.kotlin.jvm.internal.Reflection.b(o5);
                    ((api.v3.d) o0).f(o5, o2);
                    o5 = api.k1.UpdateManager.class;
                    o5 = api.kotlin.jvm.internal.Reflection.b(o5);
                    o5 = ((api.v3.d) o0).f(o5, o2);
                    o5 = bridge.Runtime.cast(o5, api.k1.UpdateManager.class);
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    o4 = ((api.v3.d) o0).f(o4, o2);
                    o4 = bridge.Runtime.cast(o4, api.k1.a.class);
                    o6 = api.i.ApplicationUpdateManager.class;
                    o6 = api.kotlin.jvm.internal.Reflection.b(o6);
                    o6 = ((api.v3.d) o0).f(o6, o2);
                    o6 = bridge.Runtime.cast(o6, api.i.ApplicationUpdateManager.class);
                    ((api.i.ApplicationUpdateManager) o6).Kb();
                    o7 = api.C.d.class;
                    o7 = api.kotlin.jvm.internal.Reflection.b(o7);
                    o7 = ((api.v3.d) o0).f(o7, o2);
                    o7 = bridge.Runtime.cast(o7, api.C.d.class);
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o1 = ((api.v3.d) o0).f(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.android.management.filtering.FilteringManager.class);
                    o8 = api.h.CRLiteManager.class;
                    o8 = api.kotlin.jvm.internal.Reflection.b(o8);
                    o8 = ((api.v3.d) o0).f(o8, o2);
                    o8 = bridge.Runtime.cast(o8, api.h.CRLiteManager.class);
                    o9 = api.a1.SettingsManager.class;
                    o9 = api.kotlin.jvm.internal.Reflection.b(o9);
                    o9 = ((api.v3.d) o0).f(o9, o2);
                    o9 = bridge.Runtime.cast(o9, api.a1.SettingsManager.class);
                    o10 = api.K0.PlusManager.class;
                    o10 = api.kotlin.jvm.internal.Reflection.b(o10);
                    o10 = ((api.v3.d) o0).f(o10, o2);
                    o10 = bridge.Runtime.cast(o10, api.K0.PlusManager.class);
                    ((api.K0.PlusManager) o10).x9(o9);
                    o10 = ((api.k1.a) o4).getUpdatableFiltersWithLocalesModule();
                    o11 = "filters-with-locales";
                    ((api.M3.UpdateManager) o5).b(o11, o10);
                    o10 = "dns-filters-with-locales";
                    o11 = ((api.k1.a) o4).getUpdatableDnsFiltersWithLocalesModule();
                    ((api.M3.UpdateManager) o5).b(o10, o11);
                    o10 = "filters-forced-with-locales";
                    o11 = ((api.k1.a) o4).getUpdatableForcedFiltersWithLocalesModule();
                    ((api.M3.UpdateManager) o5).b(o10, o11);
                    o10 = "dns-filters-forced-with-locales";
                    o11 = ((api.k1.a) o4).getUpdatableForcedDnsFiltersWithLocalesModule();
                    ((api.M3.UpdateManager) o5).b(o10, o11);
                    o10 = ((api.k1.a) o4).getUpdatableFiltersModule();
                    o11 = "filters";
                    ((api.M3.UpdateManager) o5).b(o11, o10);
                    o4 = ((api.k1.a) o4).getUpdatableDnsFiltersModule();
                    o10 = "dns-filters";
                    ((api.M3.UpdateManager) o5).b(o10, o4);
                    o4 = "application";
                    ((api.M3.UpdateManager) o5).b(o4, o6);
                    o4 = "userscripts";
                    ((api.M3.UpdateManager) o5).b(o4, o7);
                    o4 = "safebrowsing";
                    ((api.M3.UpdateManager) o5).b(o4, o1);
                    o1 = "crlite";
                    ((api.M3.UpdateManager) o5).b(o1, o8);
                    i1 = ((api.a1.SettingsManager) o9).getAutoUpdateEnabled();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.m3.Bus$e.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o1 = ((api.v3.d) o0).f(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.m3.Bus$e.class);
                    o4 = api.f.UpdateModulesOnAppInitializedEvent.$allocate();
                    o5 = new api.java.lang.String[] {(api.java.lang.String) o11, (api.java.lang.String) o10};
                    o5 = api.f7.q.p(o5);
                    ((api.f.UpdateModulesOnAppInitializedEvent) o4).$init(o5);
                    o5 = api.f.UpdateModulesOnAppInitializedEvent.class;
                    o5 = api.kotlin.jvm.internal.Reflection.b(o5);
                    ((api.m3.Bus$e) o1).a(o5, o4);
                case 2:
                    o1 = api.D.InitialSafeBrowsingUpdateAssistant.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    ((api.v3.d) o0).f(o1, o2);
                    o1 = api.h.CRLiteManager$e.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    ((api.v3.d) o0).f(o1, o2);
                    o1 = api.J0.PeriodicUpdatesManager.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o1 = ((api.v3.d) o0).f(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.J0.PeriodicUpdatesManager.class);
                    o4 = api.J0.PeriodicUpdateJobId.getEntries();
                    i5 = 0;
                    o5 = null;
                    o5 = new api.J0.PeriodicUpdateJobId[i5];
                    o4 = ((api.java.util.Collection) o4).toArray(o5);
                    o4 = bridge.Runtime.cast(o4, api.J0.PeriodicUpdateJobId[].class);
                    i5 = java.lang.reflect.Array.getLength(o4);
                    o4 = api.java.util.Arrays.copyOf(o4, i5);
                    o4 = bridge.Runtime.cast(o4, api.L3.JobId[].class);
                    ((api.L3.PeriodicJobManager) o1).b(o4);
                    o4 = api.J0.PeriodicUpdatesManager.g;
                    o5 = ((api.J0.PeriodicUpdatesManager$b) o4).b();
                    i6 = java.lang.reflect.Array.getLength(o5);
                    o5 = api.java.util.Arrays.copyOf(o5, i6);
                    o5 = bridge.Runtime.cast(o5, api.L3.JobId[].class);
                    ((api.L3.PeriodicJobManager) o1).g(o5);
                    i5 = ((api.a1.SettingsManager) o9).getAutoUpdateEnabled();
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    o4 = ((api.J0.PeriodicUpdatesManager$b) o4).a();
                    i5 = java.lang.reflect.Array.getLength(o4);
                    o4 = api.java.util.Arrays.copyOf(o4, i5);
                    o4 = bridge.Runtime.cast(o4, api.L3.JobId[].class);
                    ((api.L3.PeriodicJobManager) o1).g(o4);
                case 4:
                    o1 = api.e1.PeriodicStatisticsMergeManager.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o1 = ((api.v3.d) o0).f(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.e1.PeriodicStatisticsMergeManager.class);
                    ((api.e1.PeriodicStatisticsMergeManager) o1).h();
                    ((api.e1.PeriodicStatisticsMergeManager) o1).i();
                    o1 = api.kotlin.jvm.internal.Reflection.b(o3);
                    o1 = ((api.v3.d) o0).f(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.J3.EventsManager.class);
                    ((api.J3.EventsManager) o1).a();
                    o1 = api.C2.LocaleSwitchAssistant$c.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o0 = ((api.v3.d) o0).f(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.C2.LocaleSwitchAssistant$c.class);
                    ((api.C2.LocaleSwitchAssistant$c) o0).p();
                    o0 = ((api.W3.CommonRespawnConfigurator) self).getRequisite();
                    o0 = ((api.v3.DIRequisite) o0).a();
                    ((api.v1.BaseRespawnConfigurator) self).K(o0);
                    ((api.v1.BaseRespawnConfigurator) self).M();
                    return;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        ((api.W3.AndroidRespawnConfigurator) self).$parent$b();
        o0 = api.v3.d.a;
        o1 = ((api.W3.CommonRespawnConfigurator) self).getRequisite();
        o4 = api.v1.BaseRespawnConfigurator$b.$allocate();
        ((api.v1.BaseRespawnConfigurator$b) o4).$init(self);
        i5 = 2;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 1;
        api.v3.d.h(o0, o1, o2, i3, o4, i5, o6);
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        ((api.W3.CommonRespawnConfigurator) self).$parent$c();
        api.com.adguard.corelibs.CoreLibs.checkCoreLibs();
        return;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        ((api.W3.AndroidRespawnConfigurator) self).$parent$d();
        o0 = api.v3.d.a;
        o1 = ((api.W3.CommonRespawnConfigurator) self).getRequisite();
        o4 = api.v1.BaseRespawnConfigurator$c.$allocate();
        ((api.v1.BaseRespawnConfigurator$c) o4).$init(self);
        i5 = 2;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 1;
        api.v3.d.h(o0, o1, o2, i3, o4, i5, o6);
        return;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.W3.AndroidRespawnConfigurator) self).$parent$e();
                    o0 = api.v3.d.a;
                    o1 = api.n4.MigrationManager.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.v3.d) o0).f(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.n4.MigrationManager.class);
                    ((api.n4.MigrationManager) o1).a();
                    o1 = api.a1.SettingsManager.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o1 = ((api.v3.d) o0).f(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.a1.SettingsManager.class);
                    o1 = ((api.a1.SettingsManager) o1).getLogLevel();
                    o3 = api.h.LoggerConfigurator.class;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    o3 = ((api.v3.d) o0).f(o3, o2);
                    o3 = bridge.Runtime.cast(o3, api.h.LoggerConfigurator.class);
                    ((api.h.LoggerConfigurator) o3).f(o1);
                    o1 = api.D1.Configurations.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o1 = ((api.v3.d) o0).f(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.D1.Configurations.class);
                    o3 = ((api.W3.CommonRespawnConfigurator) self).getRequisite();
                    o3 = ((api.v3.DIRequisite) o3).a();
                    o4 = api.x5.BuildAuthenticity$c.class;
                    o4 = api.kotlin.jvm.internal.Reflection.b(o4);
                    o0 = ((api.v3.d) o0).f(o4, o2);
                    o0 = bridge.Runtime.cast(o0, api.x5.BuildAuthenticity$c.class);
                    o2 = api.C3.LoggerFactory.a;
                    o4 = "BaseRespawnConfigurator";
                    o2 = ((api.C3.LoggerFactory) o2).a(o4);
                    o4 = ((api.D1.Configurations) o1).p();
                    o5 = api.v1.BaseRespawnConfigurator$a.a;
                    i4 = ((api.java.lang.Enum) o4).ordinal();
                    i4 = ((int[]) o5)[i4];
                    i5 = 1;
                    if (i4 == i5) { block = 7; continue; }
                case 1:
                    i5 = 2;
                    if (i4 == i5) { block = 6; continue; }
                case 2:
                    i5 = 3;
                    if (i4 != i5) { block = 5; continue; }
                case 3:
                    o4 = api.com.adguard.corelibs.CoreLibsConfig$AppUpdateChannel.NIGHTLY;
                case 4:
                    o9 = o4;
                    block = 8; continue;
                case 5:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 6:
                    o4 = api.com.adguard.corelibs.CoreLibsConfig$AppUpdateChannel.BETA;
                    block = 4; continue;
                case 7:
                    o4 = api.com.adguard.corelibs.CoreLibsConfig$AppUpdateChannel.RELEASE;
                    block = 4; continue;
                case 8:
                    o4 = api.com.adguard.corelibs.CoreLibsConfig.$allocate();
                    o5 = api.java.io.File.$allocate();
                    o6 = ((api.android.content.Context) o3).getFilesDir();
                    o7 = "adguard-core";
                    ((api.java.io.File) o5).$init(o6, o7);
                    o6 = ((api.java.io.File) o5).$toString();
                    o7 = ((api.D1.Configurations) o1).d();
                    o8 = ((api.D1.Configurations) o1).b();
                    i10 = 1;
                    i11 = 1;
                    o5 = o4;
                    ((api.com.adguard.corelibs.CoreLibsConfig) o5).$init(o6, o7, o8, o9, i10, i11);
                    api.com.adguard.corelibs.CoreLibs.init(o3, o4);
                    ((api.v1.BaseRespawnConfigurator) self).J(o3, o1, o0, o2);
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidUOrNewer();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    api.v1.c.a();
                case 10:
                    return;
            }
        }
    }

    /** g(Lv3/e;Lv3/g;)LJ3/s; */
    public static Object g(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.g(bundle, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.g(requisite, o0);
        requisite = api.z.AdGuardEventsDataSource.$allocate();
        o0 = api.a1.SettingsManager.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        i1 = 0;
        o1 = null;
        o0 = ((api.v3.DIDependencyBundle) bundle).b(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.a1.SettingsManager.class);
        o2 = api.F5.Localization.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o2 = ((api.v3.DIDependencyBundle) bundle).b(o2, o1);
        o2 = bridge.Runtime.cast(o2, api.F5.Localization.class);
        o3 = api.D1.Configurations.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        bundle = ((api.v3.DIDependencyBundle) bundle).b(o3, o1);
        bundle = bridge.Runtime.cast(bundle, api.D1.Configurations.class);
        ((api.z.AdGuardEventsDataSource) requisite).$init(o0, o2, bundle);
        return requisite;
    }

    /** h(Lv3/e;Lv3/g;)LJ3/v; */
    public static Object h(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.g(bundle, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.g(requisite, o0);
        requisite = api.z.AdGuardEventsPropertiesProvider.$allocate();
        o0 = api.x5.BuildAuthenticity$c.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        i1 = 0;
        o1 = null;
        o0 = ((api.v3.DIDependencyBundle) bundle).b(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.x5.BuildAuthenticity$c.class);
        o2 = api.E1.GeneralSettingsStorage.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o2 = ((api.v3.DIDependencyBundle) bundle).b(o2, o1);
        o2 = bridge.Runtime.cast(o2, api.E1.GeneralSettingsStorage.class);
        o3 = api.E1.PlusSettingsStorage.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o3 = ((api.v3.DIDependencyBundle) bundle).b(o3, o1);
        o3 = bridge.Runtime.cast(o3, api.E1.PlusSettingsStorage.class);
        o4 = api.m3.Bus$e.class;
        o4 = api.kotlin.jvm.internal.Reflection.b(o4);
        bundle = ((api.v3.DIDependencyBundle) bundle).b(o4, o1);
        bundle = bridge.Runtime.cast(bundle, api.m3.Bus$e.class);
        ((api.z.AdGuardEventsPropertiesProvider) requisite).$init(o0, o2, o3, bundle);
        return requisite;
    }

    /** i(Lv3/e;Lv3/g;)LJ3/x; */
    public static Object i(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.g(bundle, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.g(requisite, o0);
        requisite = api.z.AdGuardEventsSender.$allocate();
        o0 = api.E1.DevSettingsStorage.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        i1 = 0;
        o1 = null;
        o0 = ((api.v3.DIDependencyBundle) bundle).b(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.E1.DevSettingsStorage.class);
        o2 = api.D1.Links.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o2 = ((api.v3.DIDependencyBundle) bundle).b(o2, o1);
        o2 = bridge.Runtime.cast(o2, api.D1.Links.class);
        o3 = api.Q3.HttpClient.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o3 = ((api.v3.DIDependencyBundle) bundle).b(o3, o1);
        o3 = bridge.Runtime.cast(o3, api.Q3.HttpClient.class);
        o4 = api.X3.JsonSerializer.class;
        o4 = api.kotlin.jvm.internal.Reflection.b(o4);
        bundle = ((api.v3.DIDependencyBundle) bundle).b(o4, o1);
        bundle = bridge.Runtime.cast(bundle, api.X3.JsonSerializer.class);
        ((api.z.AdGuardEventsSender) requisite).$init(o0, o2, o3, bundle);
        return requisite;
    }

    /** p(Lv3/e;Lv3/g;)Ln4/h; */
    public static Object p(Object self, Object bundle, Object requisite) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0;
        o0 = "bundle";
        api.kotlin.jvm.internal.Intrinsics.g(bundle, o0);
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.g(requisite, o0);
        o0 = api.r0.AppMigrationAdapterFactory.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        i1 = 0;
        o1 = null;
        o0 = ((api.v3.DIDependencyBundle) bundle).b(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.r0.AppMigrationAdapterFactory.class);
        o2 = api.r0.AppTimelineProvider.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o2 = ((api.v3.DIDependencyBundle) bundle).b(o2, o1);
        o2 = bridge.Runtime.cast(o2, api.r0.AppTimelineProvider.class);
        o11 = api.n4.MigrationManagerImpl.$allocate();
        o3 = api.m3.Bus$e.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o3 = ((api.v3.DIDependencyBundle) bundle).b(o3, o1);
        o4 = o3;
        o4 = bridge.Runtime.cast(o4, api.m3.Bus$e.class);
        o3 = api.m4.IpcLocker.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o3 = ((api.v3.DIDependencyBundle) bundle).b(o3, o1);
        o5 = o3;
        o5 = bridge.Runtime.cast(o5, api.m4.IpcLocker.class);
        o3 = api.n4.MigrationRequisite.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o3 = ((api.v3.DIDependencyBundle) bundle).b(o3, o1);
        o6 = o3;
        o6 = bridge.Runtime.cast(o6, api.n4.MigrationRequisite.class);
        o7 = ((api.r0.AppTimelineProvider) o2).a(o0);
        o8 = ((api.r0.AppTimelineProvider) o2).b(o0);
        o9 = api.n4.AndroidCleanSlateExecutor.$allocate();
        requisite = ((api.v3.DIRequisite) requisite).a();
        i0 = 2;
        ((api.n4.AndroidCleanSlateExecutor) o9).$init(requisite, o1, i0, o1);
        requisite = api.m3.Threading.class;
        requisite = api.kotlin.jvm.internal.Reflection.b(requisite);
        requisite = ((api.v3.DIDependencyBundle) bundle).b(requisite, o1);
        o10 = requisite;
        o10 = bridge.Runtime.cast(o10, api.m3.Threading.class);
        o3 = o11;
        ((api.n4.MigrationManagerImpl) o3).$init$2(o4, o5, o6, o7, o8, o9, o10);
        requisite = api.r0.OutcomeRecordingMigrationManager.$allocate();
        o0 = api.r0.MigrationOutcomeKeeper.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        bundle = ((api.v3.DIDependencyBundle) bundle).b(o0, o1);
        bundle = bridge.Runtime.cast(bundle, api.r0.MigrationOutcomeKeeper.class);
        ((api.r0.OutcomeRecordingMigrationManager) requisite).$init(o11, bundle);
        return requisite;
    }
}
