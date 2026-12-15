package lowered.i;

/** ApplicationUpdateManager.kt (i.d) */
public final class ApplicationUpdateManager {
    /** Li/d$c; */
    public static Object t;
    /** LC3/n; */
    public static Object u;
    /** Lj3/b$a; */
    public static Object v;
    /** Landroid/content/Context; */
    public Object context;
    /** LD1/h; */
    public Object links;
    /** La1/a; */
    public Object settingsManager;
    /** LG0/c; */
    public Object notificationManager;
    /** LD1/a; */
    public Object configurations;
    /** LF5/f; */
    public Object localization;
    /** LQ3/a; */
    public Object httpClient;
    /** LX3/c; */
    public Object jsonSerializer;
    /** Lm3/N; */
    public Object threading;
    /** Ln3/c; */
    public Object downloadApkButler;
    public volatile int q;
    /** Li/b; */
    public Object apkStorage;
    /** Lj3/a; */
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
        o0 = api.C3.LoggerFactory.a;
        o1 = api.i.ApplicationUpdateManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.i.ApplicationUpdateManager.u = o0;
        o0 = api.j3.CacheExpire$a.$allocate();
        l1 = 1800000L;
        ((api.j3.CacheExpire$a) o0).$init(l1);
        api.i.ApplicationUpdateManager.v = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LD1/h;La1/a;LG0/c;LD1/a;LF5/f;Lm3/e;LQ3/a;LX3/c;Lm3/N;)V */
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
        api.kotlin.jvm.internal.Intrinsics.g(o1, o10);
        o10 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(o2, o10);
        o10 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(o3, o10);
        o10 = "notificationManager";
        api.kotlin.jvm.internal.Intrinsics.g(o4, o10);
        o10 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.g(o5, o10);
        o10 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(o6, o10);
        o10 = "bus";
        o11 = bus;
        api.kotlin.jvm.internal.Intrinsics.g(o11, o10);
        o10 = "httpClient";
        api.kotlin.jvm.internal.Intrinsics.g(o7, o10);
        o10 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(o8, o10);
        o10 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(o9, o10);
        o10 = "application";
        ((api.M3.BaseUpdatableModule) o0).$init(o10, o9);
        ((api.i.ApplicationUpdateManager) o0).context = o1;
        ((api.i.ApplicationUpdateManager) o0).links = o2;
        ((api.i.ApplicationUpdateManager) o0).settingsManager = o3;
        ((api.i.ApplicationUpdateManager) o0).notificationManager = o4;
        ((api.i.ApplicationUpdateManager) o0).configurations = o5;
        ((api.i.ApplicationUpdateManager) o0).localization = o6;
        ((api.i.ApplicationUpdateManager) o0).httpClient = o7;
        ((api.i.ApplicationUpdateManager) o0).jsonSerializer = o8;
        ((api.i.ApplicationUpdateManager) o0).threading = o9;
        o2 = api.n3.Butler.$allocate();
        o3 = api.j3.CacheBox.$allocate();
        o13 = api.j3.CacheExpire$d.b;
        o16 = api.i.ApplicationUpdateManager$h.e;
        i17 = 6;
        i18 = 0;
        o18 = null;
        i14 = 0;
        o14 = null;
        i15 = 0;
        o15 = null;
        o12 = o3;
        ((api.j3.CacheBox) o12).$init(o13, i14, i15, o16, i17, o18);
        o4 = api.n3.BusType.WithReceivedLastEvent;
        ((api.n3.Butler) o2).$init(o3, o9, o4);
        ((api.i.ApplicationUpdateManager) o0).downloadApkButler = o2;
        o2 = api.i.ApkStorage.$allocate();
        o13 = api.i.ApplicationUpdateManager$e.$allocate();
        ((api.i.ApplicationUpdateManager$e) o13).$init(o0);
        o14 = ((api.D1.Configurations) configurations).l();
        o15 = ((api.D1.Configurations) configurations).r();
        i3 = ((api.D1.Configurations) configurations).e();
        l3 = (long) i3;
        o1 = ((api.android.content.Context) context).getPackageManager();
        o5 = "getPackageManager(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o5);
        o12 = o2;
        l16 = l3;
        o18 = o1;
        ((api.i.ApkStorage) o12).$init(o13, o14, o15, l16, o18);
        ((api.i.ApplicationUpdateManager) o0).apkStorage = o2;
        o1 = api.j3.CacheBox.$allocate();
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
        ((api.j3.CacheBox) o16).$init(o17, i18, i19, o20, i21, o22);
        ((api.i.ApplicationUpdateManager) o0).backendUpdateInfoCacheBox = o1;
        o1 = api.i.ApplicationUpdateManager$a.$allocate();
        ((api.i.ApplicationUpdateManager$a) o1).$init(o0);
        o2 = api.e4.StorageChanged.class;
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
        ((api.m3.Bus$e) context).b(links, iA3, iA4, iA5, localization);
        return;
    }

    /** A5(Li/d;)Li/b; */
    public static Object A5(Object arg1) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).apkStorage;
        return arg1;
    }

    /** C7(Li/d;)LD1/h; */
    public static Object C7(Object arg1) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).links;
        return arg1;
    }

    /** N6(Li/d;)LD1/a; */
    public static Object N6(Object arg1) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).configurations;
        return arg1;
    }

    /** O2(Li/d;Ln3/d;Ljava/lang/String;Ljava/lang/String;)V */
    public static void O2(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.i.ApplicationUpdateManager) arg1).Db(arg2, arg3, arg4);
        return;
    }

    /** S2(Li/d;)LQ3/l; */
    public static Object S2(Object arg1) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).Eb();
        return arg1;
    }

    /** T9(Li/d;)LF5/f; */
    public static Object T9(Object arg1) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).localization;
        return arg1;
    }

    /** U0()LC3/n; */
    public static Object U0() throws Throwable {
        Object o0 = null;
        o0 = api.i.ApplicationUpdateManager.u;
        return o0;
    }

    /** e2(Li/d;Ljava/io/File;Ljava/lang/String;)Li/a; */
    public static Object e2(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).Bb(arg2, arg3);
        return arg1;
    }

    /** fa(Li/d;)La1/a; */
    public static Object fa(Object arg1) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).settingsManager;
        return arg1;
    }

    /** o7(Li/d;)LX3/c; */
    public static Object o7(Object arg1) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).jsonSerializer;
        return arg1;
    }

    /** s6(Li/d;)Lj3/a; */
    public static Object s6(Object arg1) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).backendUpdateInfoCacheBox;
        return arg1;
    }

    /** wb(Li/d;Le4/b;)V */
    public static void wb(Object arg1, Object arg2) throws Throwable {
        ((api.i.ApplicationUpdateManager) arg1).Ib(arg2);
        return;
    }

    /** xb(Li/d;)Ljava/util/List; */
    public static Object xb(Object arg1) throws Throwable {
        arg1 = ((api.i.ApplicationUpdateManager) arg1).Lb();
        return arg1;
    }

    /** Ab()V */
    public static void Ab(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i.ApplicationUpdateManager) self).settingsManager;
                    i0 = ((api.a1.SettingsManager) o0).getUpdateBadgeActive();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.i.ApplicationUpdateManager) self).zb();
                case 2:
                    return;
            }
        }
    }

    /** Bb(Ljava/io/File;Ljava/lang/String;)Li/a; */
    public static Object Bb(Object self, Object arg1, Object arg2) throws Throwable {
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
                    i0 = api.N8.o.y(arg2);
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
                    ((api.C3.Logger) o0).info(arg2);
                    ((api.java.io.File) arg1).delete();
                    arg1 = api.i.ApkDownloadingProgress$b.$allocate();
                    arg2 = api.i.ApkDownloadingProgress$b$a.InvalidApk;
                    ((api.i.ApkDownloadingProgress$b) arg1).$init(arg2);
                    return arg1;
                case 7:
                    arg2 = ((api.i.ApplicationUpdateManager) self).apkStorage;
                    ((api.i.ApkStorage) arg2).o(arg1);
                    arg2 = ((api.i.ApplicationUpdateManager) self).context;
                    arg1 = ((api.i.ApplicationUpdateManager) self).Fb(arg2, arg1);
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

    /** Cb(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V */
    public static void Cb(Object self, Object url, Object version, int onUiThread, Object processProgress) throws Throwable {
        Object o0 = null, oA3 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = "processProgress";
        api.kotlin.jvm.internal.Intrinsics.g(processProgress, o0);
        o0 = ((api.i.ApplicationUpdateManager) self).downloadApkButler;
        oA3 = ((api.n3.Butler) o0).i(processProgress, onUiThread);
        processProgress = api.i.ApplicationUpdateManager$g.$allocate();
        ((api.i.ApplicationUpdateManager$g) processProgress).$init(self, url, version);
        ((api.n3.SimpleButler) oA3).h(processProgress);
        return;
    }

    /** Db(Ln3/d;Ljava/lang/String;Ljava/lang/String;)V */
    public static void Db(Object self, Object butler, Object url, Object version) throws Throwable {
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
                    o1 = ((api.i.ApplicationUpdateManager) self).Fb(o1, o0);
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
                    ((api.C3.Logger) url).info(version);
                    url = api.i.ApkDownloadingProgress$a.$allocate();
                    ((api.i.ApkDownloadingProgress$a) url).$init(o1);
                    ((api.n3.SimpleButler) butler).g(url);
                    ((api.n3.SimpleButler) butler).c();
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
                    ((api.C3.Logger) o1).warn(o0);
                case 4:
                    o0 = ((api.i.ApplicationUpdateManager) self).apkStorage;
                    o0 = ((api.i.ApkStorage) o0).q(version);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    url = api.i.ApplicationUpdateManager.u;
                    version = "APK downloading error, the file path is empty";
                    ((api.C3.Logger) url).info(version);
                    url = api.i.ApkDownloadingProgress$b.$allocate();
                    version = api.i.ApkDownloadingProgress$b$a.EmptyFilePath;
                    ((api.i.ApkDownloadingProgress$b) url).$init(version);
                    ((api.n3.SimpleButler) butler).g(url);
                    ((api.n3.SimpleButler) butler).c();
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
                    ((api.C3.Logger) url).info(version);
                    url = api.i.ApkDownloadingProgress$b.$allocate();
                    version = api.i.ApkDownloadingProgress$b$a.FileNotDeleted;
                    ((api.i.ApkDownloadingProgress$b) url).$init(version);
                    ((api.n3.SimpleButler) butler).g(url);
                    ((api.n3.SimpleButler) butler).c();
                    return;
                case 9:
                    o1 = api.java.util.concurrent.CountDownLatch.$allocate();
                    i2 = 1;
                    ((api.java.util.concurrent.CountDownLatch) o1).$init(i2);
                case 10:
                    try {
                        o2 = api.D3.a.a;
                        version = ((api.i.ApplicationUpdateManager) self).Hb(butler, o0, version, o1);
                        iA2 = ((api.D3.a) o2).f(o0, url, version);
                        ((api.i.ApplicationUpdateManager) self).downloadApkId = iA2;
                        ((api.java.util.concurrent.CountDownLatch) o1).await();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    ((api.java.io.File) o0).delete();
                    ((api.n3.SimpleButler) butler).c();
                    return;
                case 12:
                    butler = caughtError;
                    ((api.java.io.File) o0).delete();
                    throw (Throwable) butler;
            }
        }
    }

    /** Eb()LQ3/l; */
    public static Object Eb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.i.ApplicationUpdateManager.u;
                    o1 = "Requesting app updates";
                    ((api.C3.Logger) o0).info(o1);
                    o0 = ((api.i.ApplicationUpdateManager) self).httpClient;
                    o1 = ((api.i.ApplicationUpdateManager) self).links;
                    o1 = ((api.D1.Links) o1).g();
                    o2 = api.i.ApplicationUpdateManager$i.$allocate();
                    ((api.i.ApplicationUpdateManager$i) o2).$init(self);
                    o0 = ((api.Q3.HttpClient) o0).d(o1, o2);
                    i1 = ((api.Q3.HttpResponse) o0).c();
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

    /** Fb(Landroid/content/Context;Ljava/io/File;)Landroid/net/Uri; */
    public static Object Fb(Object self, Object context, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i.ApplicationUpdateManager) self).configurations;
                    o0 = ((api.D1.Configurations) o0).r();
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
                    ((api.C3.Logger) context).warn(arg2);
                    iA1 = 0;
                    context = null;
                case 4:
                    return context;
            }
        }
    }

    /** Gb(Landroid/app/Activity;Landroid/net/Uri;)V */
    public static void Gb(Object self, Object activity, Object uri) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        o0 = "uri";
        api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
        ((api.i.ApplicationUpdateManager) self).zb();
        o0 = api.x5.Android.a;
        ((api.x5.Android) o0).c(activity, uri);
        return;
    }

    /** Hb(Ln3/d;Ljava/io/File;Ljava/lang/String;Ljava/util/concurrent/CountDownLatch;)Li/d$l; */
    public static Object Hb(Object self, Object butler, Object arg2, Object version, Object synchronizer) throws Throwable {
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

    /** Ib(Le4/b;)V */
    public static void Ib(Object self, Object event) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    event = ((api.e4.StorageChanged) event).a();
                    o0 = api.z1.StorageKey.UpdateChannel;
                    if (event != o0) { block = 2; continue; }
                case 1:
                    event = ((api.i.ApplicationUpdateManager) self).backendUpdateInfoCacheBox;
                    ((api.j3.CacheBox) event).g();
                case 2:
                    return;
            }
        }
    }

    /** Jb(I)V */
    public static void Jb(Object self, int notificationId) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G0.NotificationManager$e.b;
                    i0 = ((api.S4.NotificationId) o0).a();
                    if (notificationId != i0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.i.ApplicationUpdateManager) self).settingsManager;
                    i0 = 0;
                    o0 = null;
                    ((api.a1.SettingsManager) oA1).setUpdateBadgeActive(i0);
                case 2:
                    return;
            }
        }
    }

    /** Kb()V */
    public static void Kb(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.i.ApplicationUpdateManager) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.i.ApplicationUpdateManager$m.$allocate();
        ((api.i.ApplicationUpdateManager$m) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** Lb()Ljava/util/List; */
    public static Object Lb(Object self) throws Throwable {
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
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    ((api.i.ApkStorage$b) o1).$init(o3, i2);
                    ((api.java.util.Collection) o0).add(o1);
                    return o0;
            }
        }
    }

    /** yb()V */
    public static void yb(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.D3.a.a;
        i1 = ((api.i.ApplicationUpdateManager) self).downloadApkId;
        ((api.D3.a) o0).e(i1);
        return;
    }

    /** z()Ljava/util/List; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.i.ApplicationUpdateManager$k.$allocate();
        ((api.i.ApplicationUpdateManager$k) o0).$init(self);
        i1 = 2;
        o1 = new api.t7.Functions$a[i1];
        o2 = api.i.ApplicationUpdateManager$j.e;
        i3 = 0;
        o3 = null;
        ((Object[]) o1)[i3] = o2;
        i2 = 1;
        ((Object[]) o1)[i2] = o0;
        o0 = api.f7.q.p(o1);
        return o0;
    }

    /** zb()V */
    public static void zb(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.i.ApplicationUpdateManager) self).notificationManager;
        o1 = api.G0.NotificationManager$e.b;
        ((api.S4.BaseNotificationManager) o0).k(o1);
        o0 = ((api.i.ApplicationUpdateManager) self).settingsManager;
        i1 = 0;
        o1 = null;
        ((api.a1.SettingsManager) o0).setUpdateNotificationShowsCount(i1);
        o0 = ((api.i.ApplicationUpdateManager) self).settingsManager;
        ((api.a1.SettingsManager) o0).setUpdateBadgeActive(i1);
        return;
    }
}
