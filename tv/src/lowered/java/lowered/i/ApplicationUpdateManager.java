package lowered.i;

/** ApplicationUpdateManager.kt (i.d) */
public final class ApplicationUpdateManager {
    /** Li/d$c; */
    public static Object t;
    /** LF2/n; */
    public static Object u;
    /** Lm2/b$a; */
    public static Object v;
    /** Landroid/content/Context; */
    public Object context;
    /** Ls1/h; */
    public Object links;
    /** LU0/a; */
    public Object settingsManager;
    /** LB0/c; */
    public Object notificationManager;
    /** Ls1/a; */
    public Object configurations;
    /** LB4/f; */
    public Object localization;
    /** LT2/a; */
    public Object httpClient;
    /** La3/c; */
    public Object jsonSerializer;
    /** Lp2/M; */
    public Object threading;
    /** Lq2/c; */
    public Object downloadApkButler;
    public volatile int q;
    /** Li/b; */
    public Object apkStorage;
    /** Lm2/a; */
    public Object backendUpdateInfoCacheBox;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = api.i.ApplicationUpdateManager$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.i.ApplicationUpdateManager$c) o0).$init(o1);
        api.i.ApplicationUpdateManager.t = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.i.ApplicationUpdateManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.i.ApplicationUpdateManager.u = o0;
        o0 = api.m2.CacheExpire$a.$allocate();
        l1 = 1800000L;
        ((api.m2.CacheExpire$a) o0).$init(l1);
        api.i.ApplicationUpdateManager.v = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ls1/h;LU0/a;LB0/c;Ls1/a;LB4/f;Lp2/e;LT2/a;La3/c;Lp2/M;)V */
    public static void initialize(Object self, Object context, Object links, Object settingsManager, Object notificationManager, Object configurations, Object localization, Object bus, Object httpClient, Object jsonSerializer, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o22 = null;
        int i3 = 0, i4 = 0, i5 = 0, i14 = 0, i15 = 0, i17 = 0, i18 = 0, i19 = 0, i21 = 0, i22 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        long l3 = 0L, l16 = 0L;
        o0 = self;
        o1 = context;
        o2 = links;
        o3 = settingsManager;
        o4 = notificationManager;
        o5 = configurations;
        o6 = localization;
        o7 = httpClient;
        o8 = jsonSerializer;
        o9 = threading;
        o10 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o10);
        o10 = "links";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o10);
        o10 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.f(o3, o10);
        o10 = "notificationManager";
        api.kotlin.jvm.internal.Intrinsics.f(o4, o10);
        o10 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.f(o5, o10);
        o10 = "localization";
        api.kotlin.jvm.internal.Intrinsics.f(o6, o10);
        o10 = "bus";
        o11 = bus;
        api.kotlin.jvm.internal.Intrinsics.f(o11, o10);
        o10 = "httpClient";
        api.kotlin.jvm.internal.Intrinsics.f(o7, o10);
        o10 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.f(o8, o10);
        o10 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(o9, o10);
        o10 = "application";
        ((api.P2.BaseUpdatableModule) o0).$init(o10, o9);
        ((api.i.ApplicationUpdateManager) o0).context = o1;
        ((api.i.ApplicationUpdateManager) o0).links = o2;
        ((api.i.ApplicationUpdateManager) o0).settingsManager = o3;
        ((api.i.ApplicationUpdateManager) o0).notificationManager = o4;
        ((api.i.ApplicationUpdateManager) o0).configurations = o5;
        ((api.i.ApplicationUpdateManager) o0).localization = o6;
        ((api.i.ApplicationUpdateManager) o0).httpClient = o7;
        ((api.i.ApplicationUpdateManager) o0).jsonSerializer = o8;
        ((api.i.ApplicationUpdateManager) o0).threading = o9;
        o2 = api.q2.Butler.$allocate();
        o3 = api.m2.CacheBox.$allocate();
        o13 = api.m2.CacheExpire$d.b;
        o16 = api.i.ApplicationUpdateManager$h.e;
        i17 = 6;
        i18 = 0;
        o18 = null;
        i14 = 0;
        o14 = null;
        i15 = 0;
        o15 = null;
        o12 = o3;
        ((api.m2.CacheBox) o12).$init(o13, i14, i15, o16, i17, o18);
        o4 = api.q2.BusType.WithReceivedLastEvent;
        ((api.q2.Butler) o2).$init(o3, o9, o4);
        ((api.i.ApplicationUpdateManager) o0).downloadApkButler = o2;
        o2 = api.i.ApkStorage.$allocate();
        o13 = api.i.ApplicationUpdateManager$e.$allocate();
        ((api.i.ApplicationUpdateManager$e) o13).$init(o0);
        o14 = ((api.s1.Configurations) configurations).k();
        o15 = ((api.s1.Configurations) configurations).n();
        i3 = ((api.s1.Configurations) configurations).e();
        l3 = (long) i3;
        o1 = ((api.android.content.Context) context).getPackageManager();
        o5 = "getPackageManager(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o5);
        o12 = o2;
        l16 = l3;
        o18 = o1;
        ((api.i.ApkStorage) o12).$init(o13, o14, o15, l16, o18);
        ((api.i.ApplicationUpdateManager) o0).apkStorage = o2;
        o1 = api.m2.CacheBox.$allocate();
        o17 = api.i.ApplicationUpdateManager.v;
        o2 = api.i.ApplicationUpdateManager$f.$allocate();
        ((api.i.ApplicationUpdateManager$f) o2).$init(o0);
        i21 = 4;
        i22 = 0;
        o22 = null;
        i18 = 1;
        i19 = 0;
        o19 = null;
        o16 = o1;
        o20 = o2;
        ((api.m2.CacheBox) o16).$init(o17, i18, i19, o20, i21, o22);
        ((api.i.ApplicationUpdateManager) o0).backendUpdateInfoCacheBox = o1;
        o1 = api.i.ApplicationUpdateManager$a.$allocate();
        ((api.i.ApplicationUpdateManager$a) o1).$init(o0);
        o2 = api.h3.StorageChanged.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 1;
        context = bus;
        links = o2;
        iA3 = i3;
        iA4 = i4;
        iA5 = i5;
        localization = o1;
        ((api.p2.Bus) context).c(links, iA3, iA4, iA5, localization);
        return;
    }

    /** S1()LF2/n; */
    public static Object S1() throws Throwable {
        Object o0 = null;
        o0 = api.i.ApplicationUpdateManager.u;
        return o0;
    }

    /** V1(Li/d;Ljava/io/File;Ljava/lang/String;)Li/a; */
    public static Object V1(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).i2(arg2, arg3);
        return arg1;
    }

    /** W1(Li/d;Lq2/d;Ljava/lang/String;Ljava/lang/String;)V */
    public static void W1(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.i.ApplicationUpdateManager) arg1).k2(arg2, arg3, arg4);
        return;
    }

    /** X1(Li/d;)LT2/l; */
    public static Object X1(Object arg1) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).l2();
        return arg1;
    }

    /** Y1(Li/d;)Li/b; */
    public static Object Y1(Object arg1) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).apkStorage;
        return arg1;
    }

    /** Z1(Li/d;)Lm2/a; */
    public static Object Z1(Object arg1) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).backendUpdateInfoCacheBox;
        return arg1;
    }

    /** a2(Li/d;)Ls1/a; */
    public static Object a2(Object arg1) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).configurations;
        return arg1;
    }

    /** b2(Li/d;)La3/c; */
    public static Object b2(Object arg1) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).jsonSerializer;
        return arg1;
    }

    /** c2(Li/d;)Ls1/h; */
    public static Object c2(Object arg1) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).links;
        return arg1;
    }

    /** d2(Li/d;)LB4/f; */
    public static Object d2(Object arg1) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).localization;
        return arg1;
    }

    /** e2(Li/d;)LU0/a; */
    public static Object e2(Object arg1) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).settingsManager;
        return arg1;
    }

    /** f2(Li/d;Lh3/b;)V */
    public static void f2(Object arg1, Object arg2) throws Throwable {
        ((api.i.ApplicationUpdateManager) arg1).p2(arg2);
        return;
    }

    /** g2(Li/d;)Ljava/util/List; */
    public static Object g2(Object arg1) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).s2();
        return arg1;
    }

    /** O0()Ljava/util/List; */
    public static Object O0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.i.ApplicationUpdateManager$k.$allocate();
        ((api.i.ApplicationUpdateManager$k) o0).$init(self);
        i1 = 2;
        o1 = new api.B6.Functions$a[i1];
        o2 = api.i.ApplicationUpdateManager$j.e;
        i3 = 0;
        o3 = null;
        ((Object[]) o1)[i3] = o2;
        i2 = 1;
        ((Object[]) o1)[i2] = o0;
        o0 = api.n6.q.p(o1);
        return o0;
    }

    /** h2()V */
    public static void h2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.i.ApplicationUpdateManager) self).notificationManager;
        o1 = api.B0.NotificationManager$e.b;
        ((api.P3.BaseNotificationManager) o0).k(o1);
        o0 = ((api.i.ApplicationUpdateManager) self).settingsManager;
        i1 = 0;
        o1 = null;
        ((api.U0.SettingsManager) o0).S0(i1);
        o0 = ((api.i.ApplicationUpdateManager) self).settingsManager;
        ((api.U0.SettingsManager) o0).C0(i1);
        return;
    }

    /** i2(Ljava/io/File;Ljava/lang/String;)Li/a; */
    public static Object i2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i.ApplicationUpdateManager) self).apkStorage;
                    arg1 = ((api.i.ApkStorage) o0).a(arg1, arg2);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.i.ApkDownloadingProgress$b.$allocate();
                    arg2 = api.i.ApkDownloadingProgress$b$a.FileOperationFailed;
                    ((api.i.ApkDownloadingProgress$b) arg1).$init(arg2);
                    return arg1;
                case 2:
                    if (arg2 == null) { block = 7; continue; }
                case 3:
                    i0 = api.V7.o.y(arg2);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    o0 = ((api.i.ApplicationUpdateManager) self).apkStorage;
                    i0 = ((api.i.ApkStorage) o0).j(arg1, arg2);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = api.i.ApplicationUpdateManager.u;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The downloaded APK does not belong to version ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) o0).info(arg2);
                    ((api.java.io.File) arg1).delete();
                    arg1 = api.i.ApkDownloadingProgress$b.$allocate();
                    arg2 = api.i.ApkDownloadingProgress$b$a.InvalidApk;
                    ((api.i.ApkDownloadingProgress$b) arg1).$init(arg2);
                    return arg1;
                case 7:
                    arg2 = ((api.i.ApplicationUpdateManager) self).apkStorage;
                    ((api.i.ApkStorage) arg2).o(arg1);
                    arg2 = ((api.i.ApplicationUpdateManager) self).context;
                    arg1 = ((api.i.ApplicationUpdateManager) self).m2(arg2, arg1);
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    arg1 = api.i.ApkDownloadingProgress$b.$allocate();
                    arg2 = api.i.ApkDownloadingProgress$b$a.EmptyFileUri;
                    ((api.i.ApkDownloadingProgress$b) arg1).$init(arg2);
                    return arg1;
                case 9:
                    arg2 = api.i.ApkDownloadingProgress$a.$allocate();
                    ((api.i.ApkDownloadingProgress$a) arg2).$init(arg1);
                    return arg2;
            }
        }
    }

    /** j2(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V */
    public static void j2(Object self, Object url, Object version, int onUiThread, Object processProgress) throws Throwable {
        Object o0 = null, oA3 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.f(url, o0);
        o0 = "processProgress";
        api.kotlin.jvm.internal.Intrinsics.f(processProgress, o0);
        o0 = ((api.i.ApplicationUpdateManager) self).downloadApkButler;
        oA3 = ((api.q2.Butler) o0).i(processProgress, onUiThread);
        processProgress = api.i.ApplicationUpdateManager$g.$allocate();
        ((api.i.ApplicationUpdateManager$g) processProgress).$init(self, url, version);
        ((api.q2.SimpleButler) oA3).h(processProgress);
        return;
    }

    /** k2(Lq2/d;Ljava/lang/String;Ljava/lang/String;)V */
    public static void k2(Object self, Object butler, Object url, Object version) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i.ApplicationUpdateManager) self).apkStorage;
                    o0 = ((api.i.ApkStorage) o0).e(version);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.i.ApplicationUpdateManager) self).context;
                    o1 = ((api.i.ApplicationUpdateManager) self).m2(o1, o0);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    url = api.i.ApplicationUpdateManager.u;
                    version = ((api.java.io.File) o0).getName();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Reusing the stored APK ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(version);
                    version = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.Logger) url).info(version);
                    url = api.i.ApkDownloadingProgress$a.$allocate();
                    ((api.i.ApkDownloadingProgress$a) url).$init(o1);
                    ((api.q2.SimpleButler) butler).g(url);
                    ((api.q2.SimpleButler) butler).c();
                    return;
                case 3:
                    o1 = api.i.ApplicationUpdateManager.u;
                    o0 = ((api.java.io.File) o0).getName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The stored APK ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = " cannot be handed to the installer, downloading the APK again";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).warn(o0);
                case 4:
                    o0 = ((api.i.ApplicationUpdateManager) self).apkStorage;
                    o0 = ((api.i.ApkStorage) o0).q(version);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    url = api.i.ApplicationUpdateManager.u;
                    version = "APK downloading error, the file path is empty";
                    ((api.F2.Logger) url).info(version);
                    url = api.i.ApkDownloadingProgress$b.$allocate();
                    version = api.i.ApkDownloadingProgress$b$a.EmptyFilePath;
                    ((api.i.ApkDownloadingProgress$b) url).$init(version);
                    ((api.q2.SimpleButler) butler).g(url);
                    ((api.q2.SimpleButler) butler).c();
                    return;
                case 6:
                    i1 = ((api.java.io.File) o0).exists();
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    i1 = ((api.java.io.File) o0).delete();
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    url = api.i.ApplicationUpdateManager.u;
                    version = "APK downloading error, the existing file not deleted";
                    ((api.F2.Logger) url).info(version);
                    url = api.i.ApkDownloadingProgress$b.$allocate();
                    version = api.i.ApkDownloadingProgress$b$a.FileNotDeleted;
                    ((api.i.ApkDownloadingProgress$b) url).$init(version);
                    ((api.q2.SimpleButler) butler).g(url);
                    ((api.q2.SimpleButler) butler).c();
                    return;
                case 9:
                    o1 = api.java.util.concurrent.CountDownLatch.$allocate();
                    i2 = 1;
                    ((api.java.util.concurrent.CountDownLatch) o1).$init(i2);
                case 10:
                    try {
                        o2 = api.G2.a.a;
                        version = ((api.i.ApplicationUpdateManager) self).o2(butler, o0, version, o1);
                        iA2 = ((api.G2.a) o2).e(o0, url, version);
                        ((api.i.ApplicationUpdateManager) self).downloadApkId = iA2;
                        ((api.java.util.concurrent.CountDownLatch) o1).await();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    ((api.java.io.File) o0).delete();
                    ((api.q2.SimpleButler) butler).c();
                    return;
                case 12:
                    butler = caughtError;
                    ((api.java.io.File) o0).delete();
                    throw (Throwable) butler;
            }
        }
    }

    /** l2()LT2/l; */
    public static Object l2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.i.ApplicationUpdateManager.u;
                    o1 = "Requesting app updates";
                    ((api.F2.Logger) o0).info(o1);
                    o0 = ((api.i.ApplicationUpdateManager) self).httpClient;
                    o1 = ((api.i.ApplicationUpdateManager) self).links;
                    o1 = ((api.s1.Links) o1).b();
                    o2 = api.i.ApplicationUpdateManager$i.$allocate();
                    ((api.i.ApplicationUpdateManager$i) o2).$init(self);
                    o0 = ((api.T2.HttpClient) o0).d(o1, o2);
                    i1 = ((api.T2.HttpResponse) o0).c();
                    i2 = 200;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** m2(Landroid/content/Context;Ljava/io/File;)Landroid/net/Uri; */
    public static Object m2(Object self, Object context, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i.ApplicationUpdateManager) self).configurations;
                    o0 = ((api.s1.Configurations) o0).n();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ".file.provider";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                case 1:
                    try {
                        context = api.androidx.core.content.FileProvider.getUriForFile(context, o0, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    context = api.i.ApplicationUpdateManager.u;
                    arg2 = ((api.java.io.File) arg2).getPath();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to get uri for file ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.Logger) context).warn(arg2);
                    iA1 = 0;
                    context = null;
                case 4:
                    return context;
            }
        }
    }

    /** n2(Landroid/app/Activity;Landroid/net/Uri;)V */
    public static void n2(Object self, Object activity, Object uri) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
        o0 = "uri";
        api.kotlin.jvm.internal.Intrinsics.f(uri, o0);
        ((api.i.ApplicationUpdateManager) self).h2();
        o0 = api.t4.Android.a;
        ((api.t4.Android) o0).c(activity, uri);
        return;
    }

    /** o2(Lq2/d;Ljava/io/File;Ljava/lang/String;Ljava/util/concurrent/CountDownLatch;)Li/d$l; */
    public static Object o2(Object self, Object butler, Object arg2, Object version, Object synchronizer) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.i.ApplicationUpdateManager$l.$allocate();
        o0 = o6;
        o1 = butler;
        o2 = synchronizer;
        o3 = self;
        o4 = arg2;
        o5 = version;
        ((api.i.ApplicationUpdateManager$l) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** p2(Lh3/b;)V */
    public static void p2(Object self, Object event) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    event = ((api.h3.StorageChanged) event).a();
                    o0 = api.o1.StorageKey.UpdateChannel;
                    if (event != o0) { block = 2; continue; }
                case 1:
                    event = ((api.i.ApplicationUpdateManager) self).backendUpdateInfoCacheBox;
                    ((api.m2.CacheBox) event).g();
                case 2:
                    return;
            }
        }
    }

    /** q2(I)V */
    public static void q2(Object self, int notificationId) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.B0.NotificationManager$e.b;
                    i0 = ((api.P3.NotificationId) o0).a();
                    if (notificationId != i0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.i.ApplicationUpdateManager) self).settingsManager;
                    i0 = 0;
                    o0 = null;
                    ((api.U0.SettingsManager) oA1).C0(i0);
                case 2:
                    return;
            }
        }
    }

    /** r2()V */
    public static void r2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.i.ApplicationUpdateManager) self).threading;
        o0 = ((api.p2.Threading) o0).getBackground();
        o1 = api.i.ApplicationUpdateManager$m.$allocate();
        ((api.i.ApplicationUpdateManager$m) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** s2()Ljava/util/List; */
    public static Object s2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.i.ApplicationUpdateManager) self).context;
                    o1 = ((api.android.content.Context) o1).getExternalCacheDir();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o3 = api.i.ApkStorage$b.$allocate();
                    ((api.i.ApkStorage$b) o3).$init(o1, i2);
                    ((api.java.util.Collection) o0).add(o3);
                case 2:
                    o1 = api.android.os.Environment.DIRECTORY_DOWNLOADS;
                    o1 = api.android.os.Environment.getExternalStoragePublicDirectory(o1);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o3 = api.i.ApkStorage$b.$allocate();
                    i4 = 1;
                    ((api.i.ApkStorage$b) o3).$init(o1, i4);
                    ((api.java.util.Collection) o0).add(o3);
                case 4:
                    o1 = api.i.ApkStorage$b.$allocate();
                    o3 = ((api.i.ApplicationUpdateManager) self).context;
                    o3 = ((api.android.content.Context) o3).getCacheDir();
                    o4 = "getCacheDir(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    ((api.i.ApkStorage$b) o1).$init(o3, i2);
                    ((api.java.util.Collection) o0).add(o1);
                    return o0;
            }
        }
    }
}
