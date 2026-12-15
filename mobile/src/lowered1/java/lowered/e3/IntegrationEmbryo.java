package lowered.e3;

/** IntegrationEmbryo.kt (e3.b) */
public abstract class IntegrationEmbryo {
    /** Le3/b$b; */
    public static Object l;
    /** LC3/n; */
    public static Object m;
    /** Landroid/content/Context; */
    public Object context;
    /** Lm3/e; */
    public Object bus;
    public String anotherAppPackage;
    public String prefixForSingleThread;
    public String nameOfObjectToLog;
    /** Lt7/a; */
    public Object getCachedIntegrationState;
    /** Lm3/N; */
    public Object threading;
    /** Lm3/L; */
    public Object singleThread;
    /** Lcom/adguard/kit/integration/b; */
    public Object connection;

    /** C7(BLandroid/os/Bundle;)V */
    public abstract void C7(byte query, Object bundle);

    /** fa(B)V */
    public abstract void fa(byte query);

    /** o7()V */
    public abstract void o7();

    /** wb(B)Landroid/os/Bundle; */
    public abstract Object wb(byte query);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.e3.IntegrationEmbryo$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.e3.IntegrationEmbryo$b) o0).$init(o1);
        api.e3.IntegrationEmbryo.l = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.e3.IntegrationEmbryo.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.e3.IntegrationEmbryo.m = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lm3/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lt7/a;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object bus, Object anotherAppPackage, Object prefixForSingleThread, Object nameOfObjectToLog, Object getCachedIntegrationState, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "anotherAppPackage";
        api.kotlin.jvm.internal.Intrinsics.g(anotherAppPackage, o0);
        o0 = "prefixForSingleThread";
        api.kotlin.jvm.internal.Intrinsics.g(prefixForSingleThread, o0);
        o0 = "nameOfObjectToLog";
        api.kotlin.jvm.internal.Intrinsics.g(nameOfObjectToLog, o0);
        o0 = "getCachedIntegrationState";
        api.kotlin.jvm.internal.Intrinsics.g(getCachedIntegrationState, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.e3.IntegrationEmbryo) self).context = context;
        ((api.e3.IntegrationEmbryo) self).bus = bus;
        ((api.e3.IntegrationEmbryo) self).anotherAppPackage = anotherAppPackage;
        ((api.e3.IntegrationEmbryo) self).prefixForSingleThread = prefixForSingleThread;
        ((api.e3.IntegrationEmbryo) self).nameOfObjectToLog = nameOfObjectToLog;
        ((api.e3.IntegrationEmbryo) self).getCachedIntegrationState = getCachedIntegrationState;
        ((api.e3.IntegrationEmbryo) self).threading = threading;
        anotherAppPackage = ((api.m3.Threading) threading).b(prefixForSingleThread);
        ((api.e3.IntegrationEmbryo) self).singleThread = anotherAppPackage;
        prefixForSingleThread = api.com.adguard.kit.integration.MegazordConnection.$allocate();
        getCachedIntegrationState = api.e3.IntegrationEmbryo$c.$allocate();
        ((api.e3.IntegrationEmbryo$c) getCachedIntegrationState).$init(self);
        ((api.com.adguard.kit.integration.MegazordConnection) prefixForSingleThread).$init(context, bus, getCachedIntegrationState, threading);
        ((api.e3.IntegrationEmbryo) self).connection = prefixForSingleThread;
        context = api.e3.IntegrationEmbryo.m;
        bus = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) bus).$init();
        ((api.java.lang.StringBuilder) bus).append(nameOfObjectToLog);
        prefixForSingleThread = " is preparing to initialize...";
        ((api.java.lang.StringBuilder) bus).append(prefixForSingleThread);
        bus = ((api.java.lang.StringBuilder) bus).$toString();
        ((api.C3.Logger) context).info(bus);
        context = api.e3.IntegrationEmbryo$a.$allocate();
        ((api.e3.IntegrationEmbryo$a) context).$init(self);
        ((api.m3.WorkExecutor$P) anotherAppPackage).d(context);
        return;
    }

    /** D()LC3/n; */
    public static Object D() throws Throwable {
        Object o0 = null;
        o0 = api.e3.IntegrationEmbryo.m;
        return o0;
    }

    /** R0(Le3/b;)Ljava/lang/String; */
    public static Object R0(Object arg1) throws Throwable {
        arg1 = ((api.e3.IntegrationEmbryo) arg1).nameOfObjectToLog;
        return arg1;
    }

    /** s6()LC3/n; */
    public static Object s6() throws Throwable {
        Object o0 = null;
        o0 = api.e3.IntegrationEmbryo.l;
        o0 = ((api.e3.IntegrationEmbryo$b) o0).a();
        return o0;
    }

    /** z(Le3/b;)Ljava/lang/String; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.e3.IntegrationEmbryo) arg1).anotherAppPackage;
        return arg1;
    }

    /** A5(Ljava/lang/String;)Ljava/lang/Integer; */
    public static Object A5(Object self, Object packageName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packageName";
                    api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
                    o0 = api.e3.IntegrationEmbryo.m;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = ((api.e3.IntegrationEmbryo) self).context;
                        o2 = ((api.android.content.Context) o2).getPackageManager();
                        i3 = 128;
                        o2 = ((api.android.content.pm.PackageManager) o2).getApplicationInfo(packageName, i3);
                        o2 = ((api.android.content.pm.ApplicationInfo) o2).metaData;
                        o3 = "com.adguard.integration.version";
                        i4 = -1;
                        i2 = ((api.android.os.BaseBundle) o2).getInt(o3, i4);
                        o2 = api.java.lang.Integer.valueOf(i2);
                        iA1 = ((api.java.lang.Number) o2).intValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (iA1 != i4) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o1 = o2;
                    block = 6; continue;
                case 5:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The error occurred while getting the integration version for \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(packageName);
                    packageName = "\'";
                    ((api.java.lang.StringBuilder) o2).append(packageName);
                    packageName = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).error(packageName);
                case 6:
                    return o1;
            }
        }
    }

    /** K1()Lcom/adguard/kit/integration/a; */
    public static Object K1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.com.adguard.kit.integration.Listener.$allocate();
        o1 = ((api.e3.IntegrationEmbryo) self).prefixForSingleThread;
        o2 = api.e3.IntegrationEmbryo$d.$allocate();
        ((api.e3.IntegrationEmbryo$d) o2).$init(self);
        o3 = api.e3.IntegrationEmbryo$e.$allocate();
        ((api.e3.IntegrationEmbryo$e) o3).$init(self);
        o4 = api.e3.IntegrationEmbryo$f.$allocate();
        ((api.e3.IntegrationEmbryo$f) o4).$init(self);
        o5 = ((api.e3.IntegrationEmbryo) self).threading;
        o0 = o6;
        ((api.com.adguard.kit.integration.Listener) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** N6()Lm3/L; */
    public static Object getSingleThread(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e3.IntegrationEmbryo) self).singleThread;
        return o0;
    }

    /** O2()Lcom/adguard/kit/integration/b; */
    public static Object getConnection(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e3.IntegrationEmbryo) self).connection;
        return o0;
    }

    /** S2()Le3/c; */
    public static Object S2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T3.PackageManagerWrapper.a;
                    o1 = ((api.e3.IntegrationEmbryo) self).context;
                    o2 = ((api.e3.IntegrationEmbryo) self).anotherAppPackage;
                    i0 = ((api.T3.PackageManagerWrapper) o0).j(o1, o2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.e3.IntegrationExistence$a.b;
                    return o0;
                case 2:
                    o0 = ((api.e3.IntegrationEmbryo) self).anotherAppPackage;
                    o0 = ((api.e3.IntegrationEmbryo) self).A5(o0);
                    if (o0 != null) { block = 6; continue; }
                case 3:
                    i0 = ((api.e3.IntegrationEmbryo) self).c2();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.e3.IntegrationExistence$e.b;
                    return o0;
                case 5:
                    o0 = api.e3.IntegrationExistence$b.b;
                    return o0;
                case 6:
                    o1 = ((api.e3.IntegrationEmbryo) self).context;
                    o1 = ((api.android.content.Context) o1).getPackageName();
                    o2 = "getPackageName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = ((api.e3.IntegrationEmbryo) self).A5(o1);
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o0 = api.e3.IntegrationEmbryo.m;
                    o1 = api.e3.IntegrationExistence$c.b;
                    o2 = ((api.e3.IntegrationExistence) o1).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Integration version for our app is not found, very strange, let\'s answer \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = "\'";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o0).error(o2);
                    return o1;
                case 8:
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.e3.IntegrationExistence$d.b;
                    block = 13; continue;
                case 10:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    if (i1 <= i0) { block = 12; continue; }
                case 11:
                    o0 = api.e3.IntegrationExistence$e.b;
                    block = 13; continue;
                case 12:
                    o0 = api.e3.IntegrationExistence$f.b;
                case 13:
                    return o0;
            }
        }
    }

    /** T9(Ljava/lang/String;ZLjava/lang/String;)V */
    public static void T9(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "action";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = api.e3.IntegrationEmbryo.m;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Request \'react to package event\' received, packageName: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        o2 = "; appReplaced: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(arg2);
        o2 = "; action: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg3);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.Logger) o0).info(o1);
        o0 = ((api.e3.IntegrationEmbryo) self).singleThread;
        o1 = api.e3.IntegrationEmbryo$g.$allocate();
        ((api.e3.IntegrationEmbryo$g) o1).$init(arg1, self, arg2, arg3);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** U0(Lcom/adguard/kit/integration/Megazord;)Le3/g; */
    public static Object U0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.e3.MegazordWrapper.$allocate();
        ((api.e3.MegazordWrapper) o0).$init(arg1);
        return o0;
    }

    /** c2()Z */
    public static int c2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.e3.IntegrationEmbryo.m;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = "IntegrationReceiver";
                        o3 = ((api.e3.IntegrationEmbryo) self).context;
                        o3 = ((api.android.content.Context) o3).getPackageManager();
                        o4 = ((api.e3.IntegrationEmbryo) self).anotherAppPackage;
                        i5 = 2;
                        o3 = ((api.android.content.pm.PackageManager) o3).getPackageInfo(o4, i5);
                        if (o3 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 2:
                    try {
                        o3 = ((api.android.content.pm.PackageInfo) o3).receivers;
                        if (o3 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 3:
                    try {
                        i4 = java.lang.reflect.Array.getLength(o3);
                        i5 = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 4:
                    try {
                        i6 = 1;
                        if (i5 >= i4) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 5:
                    try {
                        o7 = ((Object[]) o3)[i5];
                        o7 = ((api.android.content.pm.ActivityInfo) o7).name;
                        o8 = "name";
                        api.kotlin.jvm.internal.Intrinsics.f(o7, o8);
                        i6 = api.N8.o.v(o7, o2, i6);
                        if (i6 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        o3 = api.e3.IntegrationEmbryo.m;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        o2 = " not found in AdGuard, it can\'t support integration";
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.C3.Logger) o3).info(o2);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        i5 = i5 + 1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        o3 = api.e3.IntegrationEmbryo.m;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        o2 = " found in AdGuard, so it supports integration";
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.C3.Logger) o3).info(o2);
                        return i6;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        o2 = "No receivers in the AdGuard application";
                        ((api.C3.Logger) o0).info(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    return i1;
                case 11:
                    o2 = "The error occurred while checking AdGuard supports integration or not";
                    ((api.C3.Logger) o0).error(o2);
                    return i1;
            }
        }
    }

    /** d5()Le3/d; */
    public static Object d5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.e3.IntegrationEmbryo.m;
        o1 = "Request \'synchronize integration state\' received";
        ((api.C3.Logger) o0).info(o1);
        o0 = ((api.e3.IntegrationEmbryo) self).singleThread;
        o1 = api.e3.IntegrationEmbryo$h.$allocate();
        ((api.e3.IntegrationEmbryo$h) o1).$init(self);
        o0 = api.m3.KitReportingExecution.a(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.e3.IntegrationInfo.class);
        return o0;
    }

    /** e2()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e3.IntegrationEmbryo) self).bus;
        return o0;
    }

    /** xb()Le3/d; */
    public static Object xb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.e3.IntegrationEmbryo.m;
                    o1 = "Request \'synchronize integration state internal\' received, let\'s do it";
                    ((api.C3.Logger) o0).info(o1);
                    o1 = ((api.e3.IntegrationEmbryo) self).S2();
                    i2 = (o1 instanceof api.e3.IntegrationExistence$d ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    i2 = 0;
                    o2 = null;
                    block = 12; continue;
                case 2:
                    i2 = (o1 instanceof api.e3.IntegrationExistence$f ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = api.e3.IntegrationInfo$i.b;
                    block = 12; continue;
                case 4:
                    i2 = (o1 instanceof api.e3.IntegrationExistence$e ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = api.e3.IntegrationInfo$h.b;
                    block = 12; continue;
                case 6:
                    i2 = (o1 instanceof api.e3.IntegrationExistence$c ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = api.e3.IntegrationInfo$f.b;
                    block = 12; continue;
                case 8:
                    i2 = (o1 instanceof api.e3.IntegrationExistence$b ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = api.e3.IntegrationInfo$e.b;
                    block = 12; continue;
                case 10:
                    i2 = (o1 instanceof api.e3.IntegrationExistence$a ? 1 : 0);
                    if (i2 == 0) { block = 30; continue; }
                case 11:
                    o2 = api.e3.IntegrationInfo$a.b;
                case 12:
                    if (o2 == null) { block = 14; continue; }
                case 13:
                    o1 = ((api.e3.IntegrationExistence) o1).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "\'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = "\', do nothing";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o0).info(o1);
                    return o2;
                case 14:
                    o1 = ((api.e3.IntegrationEmbryo) self).connection;
                    o1 = ((api.com.adguard.kit.integration.MegazordConnection) o1).m();
                    if (o1 == null) { block = 29; continue; }
                case 15:
                    o1 = ((api.e3.IntegrationEmbryo) self).U0(o1);
                    if (o1 != null) { block = 17; continue; }
                case 16:
                    block = 29; continue;
                case 17:
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.e3.MegazordWrapper) o1).a(i2);
                    o2 = api.e3.BundleKey.IntegrationEnabled;
                    o2 = ((api.e3.BundleKey) o2).getKey();
                    o1 = api.x3.BundleExtensions.b(o1, o2);
                    if (o1 != null) { block = 23; continue; }
                case 18:
                    o1 = ((api.e3.IntegrationEmbryo) self).getCachedIntegrationState;
                    o1 = ((api.t7.Functions$a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    o2 = api.java.lang.Boolean.TRUE;
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i2 == 0) { block = 20; continue; }
                case 19:
                    o1 = api.e3.IntegrationInfo$d.b;
                    block = 27; continue;
                case 20:
                    o2 = api.java.lang.Boolean.FALSE;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    o1 = api.e3.IntegrationInfo$c.b;
                    block = 27; continue;
                case 22:
                    o1 = api.e3.IntegrationInfo$g.b;
                    o2 = "Cached state doesn\'t contain info about the integration state";
                    ((api.C3.Logger) o0).warn(o2);
                    block = 27; continue;
                case 23:
                    o2 = api.java.lang.Boolean.TRUE;
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i2 == 0) { block = 25; continue; }
                case 24:
                    o1 = api.e3.IntegrationInfo$d.b;
                    block = 27; continue;
                case 25:
                    o2 = api.java.lang.Boolean.FALSE;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i1 == 0) { block = 28; continue; }
                case 26:
                    o1 = api.e3.IntegrationInfo$c.b;
                case 27:
                    o2 = "Integration state synchronization is finished";
                    ((api.C3.Logger) o0).info(o2);
                    return o1;
                case 28:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 29:
                    o1 = api.e3.IntegrationInfo$b.$allocate();
                    o2 = "Megazord not found, do nothing";
                    ((api.e3.IntegrationInfo$b) o1).$init(o2);
                    o2 = ((api.e3.IntegrationInfo) o1).a();
                    ((api.C3.Logger) o0).warn(o2);
                    return o1;
                case 30:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }
}
