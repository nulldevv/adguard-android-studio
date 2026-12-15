package lowered.b2;

/** TvDialogUpdatesViewModel.kt (b2.t) */
public final class TvDialogUpdatesViewModel {
    /** Le1/d; */
    public Object updateManager;
    /** Li/d; */
    public Object applicationUpdateManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** LE0/a; */
    public Object plusManager;
    /** Lw/b; */
    public Object dnsFilteringManager;
    /** Lc4/h; */
    public Object updateLiveData;
    /** Lc4/h; */
    public Object apkDownloadingLiveData;
    /** Ly4/b; */
    public Object updateConfigurationHolder;
    /** Lp2/K; */
    public Object singleThread;

    /** <init>(Le1/d;Li/d;Lcom/adguard/android/management/filtering/a;LE0/a;Lw/b;Lp2/M;)V */
    public static void initialize(Object self, Object updateManager, Object applicationUpdateManager, Object filteringManager, Object plusManager, Object dnsFilteringManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "updateManager";
        api.kotlin.jvm.internal.Intrinsics.f(updateManager, o0);
        o0 = "applicationUpdateManager";
        api.kotlin.jvm.internal.Intrinsics.f(applicationUpdateManager, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.f(filteringManager, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.f(plusManager, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.f(dnsFilteringManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.TvDialogUpdatesViewModel) self).updateManager = updateManager;
        ((api.b2.TvDialogUpdatesViewModel) self).applicationUpdateManager = applicationUpdateManager;
        ((api.b2.TvDialogUpdatesViewModel) self).filteringManager = filteringManager;
        ((api.b2.TvDialogUpdatesViewModel) self).plusManager = plusManager;
        ((api.b2.TvDialogUpdatesViewModel) self).dnsFilteringManager = dnsFilteringManager;
        updateManager = api.c4.RealTimeLiveData.$allocate();
        ((api.c4.RealTimeLiveData) updateManager).$init();
        ((api.b2.TvDialogUpdatesViewModel) self).updateLiveData = updateManager;
        updateManager = api.c4.RealTimeLiveData.$allocate();
        ((api.c4.RealTimeLiveData) updateManager).$init();
        ((api.b2.TvDialogUpdatesViewModel) self).apkDownloadingLiveData = updateManager;
        updateManager = api.y4.OptionalHolder.$allocate();
        iA2 = 0;
        applicationUpdateManager = null;
        iA3 = 1;
        ((api.y4.OptionalHolder) updateManager).$init(applicationUpdateManager, iA3, applicationUpdateManager);
        ((api.b2.TvDialogUpdatesViewModel) self).updateConfigurationHolder = updateManager;
        updateManager = "tv-updates-view-model";
        updateManager = ((api.p2.Threading) threading).b(updateManager);
        ((api.b2.TvDialogUpdatesViewModel) self).singleThread = updateManager;
        return;
    }

    /** a(Lb2/t;)Li/d; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvDialogUpdatesViewModel) arg1).applicationUpdateManager;
        return arg1;
    }

    /** b(Lb2/t;)Ly4/b; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvDialogUpdatesViewModel) arg1).updateConfigurationHolder;
        return arg1;
    }

    /** c(Lb2/t;)Lb2/t$a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvDialogUpdatesViewModel) arg1).k();
        return arg1;
    }

    /** d(Lb2/t;)Lb2/t$b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvDialogUpdatesViewModel) arg1).l();
        return arg1;
    }

    /** e(Lb2/t;)Lb2/t$c; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvDialogUpdatesViewModel) arg1).m();
        return arg1;
    }

    /** f(Lb2/t;)Lb2/t$d; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvDialogUpdatesViewModel) arg1).n();
        return arg1;
    }

    /** g()Lc4/h; */
    public static Object getApkDownloadingLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvDialogUpdatesViewModel) self).apkDownloadingLiveData;
        return o0;
    }

    /** h()Lc4/h; */
    public static Object getUpdateLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvDialogUpdatesViewModel) self).updateLiveData;
        return o0;
    }

    /** i(Landroid/app/Activity;Landroid/net/Uri;)V */
    public static void i(Object self, Object activity, Object uri) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.f(activity, o0);
        o0 = "uri";
        api.kotlin.jvm.internal.Intrinsics.f(uri, o0);
        o0 = ((api.b2.TvDialogUpdatesViewModel) self).applicationUpdateManager;
        ((api.i.ApplicationUpdateManager) o0).n2(activity, uri);
        return;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvDialogUpdatesViewModel) self).singleThread;
        o1 = api.b2.TvDialogUpdatesViewModel$f.$allocate();
        ((api.b2.TvDialogUpdatesViewModel$f) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** k()Lb2/t$a; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        o0 = api.java.util.concurrent.CountDownLatch.$allocate();
        i1 = 1;
        ((api.java.util.concurrent.CountDownLatch) o0).$init(i1);
        o1 = api.kotlin.jvm.internal.Ref$F.$allocate();
        ((api.kotlin.jvm.internal.Ref$F) o1).$init();
        o2 = ((api.b2.TvDialogUpdatesViewModel) self).updateManager;
        o3 = api.b2.TvDialogUpdatesViewModel$g.$allocate();
        ((api.b2.TvDialogUpdatesViewModel$g) o3).$init(o1, o0);
        o4 = "application";
        ((api.P2.UpdateManager) o2).c(o4, o3);
        ((api.java.util.concurrent.CountDownLatch) o0).await();
        o0 = ((api.kotlin.jvm.internal.Ref$F) o1).e;
        o0 = bridge.Runtime.cast(o0, api.b2.TvDialogUpdatesViewModel$a.class);
        return o0;
    }

    /** l()Lb2/t$b; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.concurrent.CountDownLatch.$allocate();
                    i1 = 1;
                    ((api.java.util.concurrent.CountDownLatch) o0).$init(i1);
                    o1 = api.kotlin.jvm.internal.Ref$F.$allocate();
                    ((api.kotlin.jvm.internal.Ref$F) o1).$init();
                    o2 = ((api.b2.TvDialogUpdatesViewModel) self).dnsFilteringManager;
                    i2 = ((api.w.DnsFilteringManager) o2).R();
                    if (i2 == 0) { block = 7; continue; }
                case 1:
                    o2 = ((api.b2.TvDialogUpdatesViewModel) self).dnsFilteringManager;
                    o2 = ((api.w.DnsFilteringManager) o2).M0();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.g1.DnsFilterWithMeta.class);
                    o4 = ((api.g1.DnsFilterWithMeta) o4).c();
                    i4 = ((api.g1.DnsFilterMeta) o4).a();
                    if (i4 == 0) { block = 2; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i3 = 0;
                    o3 = null;
                case 6:
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    o2 = api.b2.TvDialogUpdatesViewModel$b$a.a;
                    ((api.kotlin.jvm.internal.Ref$F) o1).e = o2;
                    ((api.java.util.concurrent.CountDownLatch) o0).countDown();
                case 8:
                    o2 = api.b2.TvDialogUpdatesViewModel$b$c.a;
                    ((api.kotlin.jvm.internal.Ref$F) o1).e = o2;
                    o2 = ((api.b2.TvDialogUpdatesViewModel) self).updateManager;
                    o3 = api.b2.TvDialogUpdatesViewModel$h.$allocate();
                    ((api.b2.TvDialogUpdatesViewModel$h) o3).$init(o1, o0);
                    o4 = "dns-filters-with-locales";
                    ((api.P2.UpdateManager) o2).c(o4, o3);
                    ((api.java.util.concurrent.CountDownLatch) o0).await();
                    o0 = ((api.kotlin.jvm.internal.Ref$F) o1).e;
                    o0 = bridge.Runtime.cast(o0, api.b2.TvDialogUpdatesViewModel$b.class);
                    return o0;
            }
        }
    }

    /** m()Lb2/t$c; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.concurrent.CountDownLatch.$allocate();
                    i1 = 1;
                    ((api.java.util.concurrent.CountDownLatch) o0).$init(i1);
                    o1 = api.kotlin.jvm.internal.Ref$F.$allocate();
                    ((api.kotlin.jvm.internal.Ref$F) o1).$init();
                    o2 = ((api.b2.TvDialogUpdatesViewModel) self).filteringManager;
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager) o2).p1();
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    o2 = api.b2.TvDialogUpdatesViewModel$c$b.a;
                    ((api.kotlin.jvm.internal.Ref$F) o1).e = o2;
                    ((api.java.util.concurrent.CountDownLatch) o0).countDown();
                case 2:
                    o2 = api.b2.TvDialogUpdatesViewModel$c$c.a;
                    ((api.kotlin.jvm.internal.Ref$F) o1).e = o2;
                    o2 = ((api.b2.TvDialogUpdatesViewModel) self).updateManager;
                    o3 = api.b2.TvDialogUpdatesViewModel$i.$allocate();
                    ((api.b2.TvDialogUpdatesViewModel$i) o3).$init(o1, o0);
                    o4 = "filters-with-locales";
                    ((api.P2.UpdateManager) o2).c(o4, o3);
                    ((api.java.util.concurrent.CountDownLatch) o0).await();
                    o0 = ((api.kotlin.jvm.internal.Ref$F) o1).e;
                    o0 = bridge.Runtime.cast(o0, api.b2.TvDialogUpdatesViewModel$c.class);
                    return o0;
            }
        }
    }

    /** n()Lb2/t$d; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.concurrent.CountDownLatch.$allocate();
                    i1 = 1;
                    ((api.java.util.concurrent.CountDownLatch) o0).$init(i1);
                    o1 = api.kotlin.jvm.internal.Ref$F.$allocate();
                    ((api.kotlin.jvm.internal.Ref$F) o1).$init();
                    o2 = ((api.b2.TvDialogUpdatesViewModel) self).plusManager;
                    i3 = 0;
                    o3 = null;
                    i4 = 3;
                    o2 = api.E0.PlusManager$b.a(o2, o3, o3, i4, o3);
                    i2 = api.G0.PlusStateExtensions.a(o2);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.b2.TvDialogUpdatesViewModel) self).filteringManager;
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager) o2).getBrowsingSecurityEnabled();
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    o2 = api.b2.TvDialogUpdatesViewModel$d$c.a;
                    ((api.kotlin.jvm.internal.Ref$F) o1).e = o2;
                    ((api.java.util.concurrent.CountDownLatch) o0).countDown();
                case 3:
                    o2 = ((api.b2.TvDialogUpdatesViewModel) self).updateManager;
                    o3 = api.b2.TvDialogUpdatesViewModel$j.$allocate();
                    ((api.b2.TvDialogUpdatesViewModel$j) o3).$init(o1, o0);
                    o4 = "safebrowsing";
                    ((api.P2.UpdateManager) o2).c(o4, o3);
                    ((api.java.util.concurrent.CountDownLatch) o0).await();
                    o0 = ((api.kotlin.jvm.internal.Ref$F) o1).e;
                    o0 = bridge.Runtime.cast(o0, api.b2.TvDialogUpdatesViewModel$d.class);
                    return o0;
            }
        }
    }

    /** o(Ljava/lang/String;Ljava/lang/String;)V */
    public static void o(Object self, Object url, Object version) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.f(url, o0);
        o0 = ((api.b2.TvDialogUpdatesViewModel) self).singleThread;
        o1 = api.b2.TvDialogUpdatesViewModel$k.$allocate();
        ((api.b2.TvDialogUpdatesViewModel$k) o1).$init(self, url, version);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }
}
