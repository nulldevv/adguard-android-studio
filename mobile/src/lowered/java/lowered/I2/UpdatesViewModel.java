package lowered.I2;

/** UpdatesViewModel.kt (I2.d0) */
public final class UpdatesViewModel {
    /** LI2/d0$c; */
    public static Object G;
    /** Ljava/lang/Object; */
    public Object sync;
    /** Ljava/util/Set; */
    public Object pendingChecks;
    public long checkStartTime;
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object buttonReEnableTaskId;
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object appUpdateDelayTaskId;
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object extensionsUpdateDelayTaskId;
    /** Landroid/content/Context; */
    public Object context;
    /** Li/d; */
    public Object applicationUpdateManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** LC/d; */
    public Object extensionsManager;
    /** Lp0/a; */
    public Object localizationManager;
    /** Lk1/d; */
    public Object updateManager;
    /** Lj1/c; */
    public Object uiSettingsManager;
    /** LK0/a; */
    public Object plusManager;
    /** La1/a; */
    public Object settingsManager;
    /** Lo/a; */
    public Object androidPermissionManager;
    /** Lx/a; */
    public Object distributionManager;
    /** Lm3/N; */
    public Object threading;
    /** Lg5/l; */
    public Object appUpdateLiveData;
    /** Lg5/l; */
    public Object filtersLiveData;
    /** Lg5/l; */
    public Object safebrowsingLiveData;
    /** Lg5/l; */
    public Object dnsFiltersLiveData;
    /** Lg5/l; */
    public Object extensionsLiveData;
    /** Lg5/l; */
    public Object apkDownloadingLiveData;
    /** Lg5/l; */
    public Object snackLiveData;
    /** Lg5/l; */
    public Object buttonsStateLiveData;
    public boolean isFixAutoUpdatesSnackShown;
    /** LC5/b; */
    public Object snackConfigurationHolder;
    /** Lm3/L; */
    public Object singleThreadForSnack;
    /** LC5/a; */
    public Object buttonsStateHolder;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.UpdatesViewModel$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.UpdatesViewModel$c) o0).$init(o1);
        api.I2.UpdatesViewModel.G = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Li/d;Lcom/adguard/android/management/filtering/a;Ly/c;LC/d;Lp0/a;Lk1/d;Lj1/c;LK0/a;La1/a;Lo/a;Lx/a;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object applicationUpdateManager, Object filteringManager, Object dnsFilteringManager, Object extensionsManager, Object localizationManager, Object updateManager, Object uiSettingsManager, Object plusManager, Object settingsManager, Object androidPermissionManager, Object distributionManager, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0, iA4 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "applicationUpdateManager";
        api.kotlin.jvm.internal.Intrinsics.g(applicationUpdateManager, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsFilteringManager, o0);
        o0 = "extensionsManager";
        api.kotlin.jvm.internal.Intrinsics.g(extensionsManager, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.Intrinsics.g(localizationManager, o0);
        o0 = "updateManager";
        api.kotlin.jvm.internal.Intrinsics.g(updateManager, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(uiSettingsManager, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(plusManager, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "androidPermissionManager";
        api.kotlin.jvm.internal.Intrinsics.g(androidPermissionManager, o0);
        o0 = "distributionManager";
        api.kotlin.jvm.internal.Intrinsics.g(distributionManager, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.I2.UpdatesViewModel) self).context = context;
        ((api.I2.UpdatesViewModel) self).applicationUpdateManager = applicationUpdateManager;
        ((api.I2.UpdatesViewModel) self).filteringManager = filteringManager;
        ((api.I2.UpdatesViewModel) self).dnsFilteringManager = dnsFilteringManager;
        ((api.I2.UpdatesViewModel) self).extensionsManager = extensionsManager;
        ((api.I2.UpdatesViewModel) self).localizationManager = localizationManager;
        ((api.I2.UpdatesViewModel) self).updateManager = updateManager;
        ((api.I2.UpdatesViewModel) self).uiSettingsManager = uiSettingsManager;
        ((api.I2.UpdatesViewModel) self).plusManager = plusManager;
        ((api.I2.UpdatesViewModel) self).settingsManager = settingsManager;
        ((api.I2.UpdatesViewModel) self).androidPermissionManager = androidPermissionManager;
        ((api.I2.UpdatesViewModel) self).distributionManager = distributionManager;
        ((api.I2.UpdatesViewModel) self).threading = threading;
        context = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) context).$init();
        ((api.I2.UpdatesViewModel) self).appUpdateLiveData = context;
        context = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) context).$init();
        ((api.I2.UpdatesViewModel) self).filtersLiveData = context;
        context = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) context).$init();
        ((api.I2.UpdatesViewModel) self).safebrowsingLiveData = context;
        context = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) context).$init();
        ((api.I2.UpdatesViewModel) self).dnsFiltersLiveData = context;
        context = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) context).$init();
        ((api.I2.UpdatesViewModel) self).extensionsLiveData = context;
        context = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) context).$init();
        ((api.I2.UpdatesViewModel) self).apkDownloadingLiveData = context;
        context = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) context).$init();
        ((api.I2.UpdatesViewModel) self).snackLiveData = context;
        context = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) context).$init();
        ((api.I2.UpdatesViewModel) self).buttonsStateLiveData = context;
        context = api.C5.OptionalHolder.$allocate();
        iA2 = 1;
        iA3 = 0;
        filteringManager = null;
        ((api.C5.OptionalHolder) context).$init(filteringManager, iA2, filteringManager);
        ((api.I2.UpdatesViewModel) self).snackConfigurationHolder = context;
        context = "update-snack";
        context = ((api.m3.Threading) threading).b(context);
        ((api.I2.UpdatesViewModel) self).singleThreadForSnack = context;
        context = api.C5.Holder.$allocate();
        applicationUpdateManager = api.I2.UpdatesViewModel$b.$allocate();
        iA4 = 0;
        dnsFilteringManager = null;
        ((api.I2.UpdatesViewModel$b) applicationUpdateManager).$init(iA4, iA4);
        ((api.C5.Holder) context).$init(applicationUpdateManager);
        ((api.I2.UpdatesViewModel) self).buttonsStateHolder = context;
        context = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) context).$init();
        ((api.I2.UpdatesViewModel) self).sync = context;
        context = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) context).$init();
        ((api.I2.UpdatesViewModel) self).pendingChecks = context;
        context = api.java.util.concurrent.atomic.AtomicReference.$allocate();
        ((api.java.util.concurrent.atomic.AtomicReference) context).$init(filteringManager);
        ((api.I2.UpdatesViewModel) self).buttonReEnableTaskId = context;
        context = api.java.util.concurrent.atomic.AtomicReference.$allocate();
        ((api.java.util.concurrent.atomic.AtomicReference) context).$init(filteringManager);
        ((api.I2.UpdatesViewModel) self).appUpdateDelayTaskId = context;
        context = api.java.util.concurrent.atomic.AtomicReference.$allocate();
        ((api.java.util.concurrent.atomic.AtomicReference) context).$init(filteringManager);
        ((api.I2.UpdatesViewModel) self).extensionsUpdateDelayTaskId = context;
        return;
    }

    /** W(LI2/d0;Ljava/lang/Boolean;Ljava/lang/Boolean;ILjava/lang/Object;)V */
    public static void W(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = o0;
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = o0;
                case 4:
                    ((api.I2.UpdatesViewModel) arg1).V(arg2, arg3);
                    return;
            }
        }
    }

    /** c(LI2/d0;)Ljava/util/concurrent/atomic/AtomicReference; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.UpdatesViewModel) arg1).appUpdateDelayTaskId;
        return arg1;
    }

    /** d(LI2/d0;)Ljava/util/concurrent/atomic/AtomicReference; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.UpdatesViewModel) arg1).buttonReEnableTaskId;
        return arg1;
    }

    /** e(LI2/d0;)Ljava/util/concurrent/atomic/AtomicReference; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.UpdatesViewModel) arg1).extensionsUpdateDelayTaskId;
        return arg1;
    }

    /** f(LI2/d0;I)Ljava/lang/String; */
    public static Object f(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.I2.UpdatesViewModel) arg1).y(arg2);
        return arg1;
    }

    /** g(LI2/d0;)Ljava/util/Set; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.UpdatesViewModel) arg1).pendingChecks;
        return arg1;
    }

    /** h(LI2/d0;)LC5/b; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.I2.UpdatesViewModel) arg1).snackConfigurationHolder;
        return arg1;
    }

    /** i(LI2/d0;)Ljava/lang/Object; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.I2.UpdatesViewModel) arg1).sync;
        return arg1;
    }

    /** j(LI2/d0;LI2/d0$i;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        ((api.I2.UpdatesViewModel) arg1).G(arg2);
        return;
    }

    /** k(LI2/d0;LI2/d0$i;)V */
    public static void k(Object arg1, Object arg2) throws Throwable {
        ((api.I2.UpdatesViewModel) arg1).I(arg2);
        return;
    }

    /** l(LI2/d0;JLjava/util/concurrent/atomic/AtomicReference;Lt7/a;)V */
    public static void l(Object arg1, long arg2, Object arg3, Object arg4) throws Throwable {
        ((api.I2.UpdatesViewModel) arg1).Q(arg2, arg3, arg4);
        return;
    }

    /** A()Ljava/util/Set; */
    public static Object getProcessedFiltersUpdatesProblemsSnacks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.UpdatesViewModel) self).uiSettingsManager;
        o0 = ((api.j1.UiSettingsManager) o0).X2();
        return o0;
    }

    /** B()Lg5/l; */
    public static Object getSafebrowsingLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.UpdatesViewModel) self).safebrowsingLiveData;
        return o0;
    }

    /** C()Lg5/l; */
    public static Object getSnackLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.UpdatesViewModel) self).snackLiveData;
        return o0;
    }

    /** D()Lk1/d; */
    public static Object getUpdateManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.UpdatesViewModel) self).updateManager;
        return o0;
    }

    /** E(Landroid/app/Activity;Landroid/net/Uri;)V */
    public static void E(Object self, Object activity, Object uri) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        o0 = "uri";
        api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
        o0 = ((api.I2.UpdatesViewModel) self).applicationUpdateManager;
        ((api.i.ApplicationUpdateManager) o0).Gb(activity, uri);
        return;
    }

    /** F()Z */
    public static int isFixAutoUpdatesSnackShown(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.UpdatesViewModel) self).isFixAutoUpdatesSnackShown;
        return i0;
    }

    /** G(LI2/d0$i;)V */
    public static void G(Object self, Object updateType) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.UpdatesViewModel) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.I2.UpdatesViewModel) self).pendingChecks;
                        ((api.java.util.Set) o1).remove(updateType);
                        updateType = ((api.I2.UpdatesViewModel) self).pendingChecks;
                        iA1 = ((api.java.util.Set) updateType).isEmpty();
                        if (iA1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.I2.UpdatesViewModel) self).P();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        updateType = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        updateType = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) updateType;
            }
        }
    }

    /** H()V */
    public static void H(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.UpdatesViewModel) self).singleThreadForSnack;
        o1 = api.I2.UpdatesViewModel$j.$allocate();
        ((api.I2.UpdatesViewModel$j) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** I(LI2/d0$i;)V */
    public static void I(Object self, Object updateType) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.UpdatesViewModel) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.I2.UpdatesViewModel) self).pendingChecks;
                        i1 = ((api.java.util.Set) o1).contains(updateType);
                        if (i1 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.I2.UpdatesViewModel) self).pendingChecks;
                        i1 = ((api.java.util.Set) o1).isEmpty();
                        o2 = ((api.I2.UpdatesViewModel) self).pendingChecks;
                        ((api.java.util.Set) o2).add(updateType);
                        if (i1 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        updateType = ((api.I2.UpdatesViewModel) self).buttonReEnableTaskId;
                        i1 = 0;
                        o1 = null;
                        updateType = ((api.java.util.concurrent.atomic.AtomicReference) updateType).getAndSet(o1);
                        updateType = bridge.Runtime.cast(updateType, api.m3.ScheduledWork.class);
                        if (updateType == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.m3.ScheduledWork) updateType).cancel();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        updateType = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        l2 = api.java.lang.System.currentTimeMillis();
                        ((api.I2.UpdatesViewModel) self).checkStartTime = l2;
                        updateType = api.java.lang.Boolean.FALSE;
                        i2 = 2;
                        api.I2.UpdatesViewModel.W(self, updateType, o1, i2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        updateType = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(o0);
                    return;
                case 9:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) updateType;
            }
        }
    }

    /** J()V */
    public static void J(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.UpdatesViewModel) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.I2.UpdatesViewModel$k.$allocate();
        ((api.I2.UpdatesViewModel$k) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** K()V */
    public static void K(Object self) throws Throwable {
        ((api.I2.UpdatesViewModel) self).J();
        ((api.I2.UpdatesViewModel) self).M();
        ((api.I2.UpdatesViewModel) self).N();
        ((api.I2.UpdatesViewModel) self).L();
        ((api.I2.UpdatesViewModel) self).O();
        return;
    }

    /** L()V */
    public static void L(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.UpdatesViewModel) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.I2.UpdatesViewModel$l.$allocate();
        ((api.I2.UpdatesViewModel$l) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** M()V */
    public static void M(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.UpdatesViewModel) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.I2.UpdatesViewModel$m.$allocate();
        ((api.I2.UpdatesViewModel$m) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** N()V */
    public static void N(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.UpdatesViewModel) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.I2.UpdatesViewModel$n.$allocate();
        ((api.I2.UpdatesViewModel$n) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** O()V */
    public static void O(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.UpdatesViewModel) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.I2.UpdatesViewModel$o.$allocate();
        ((api.I2.UpdatesViewModel$o) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** P()V */
    public static void P(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.java.lang.System.currentTimeMillis();
                    l2 = ((api.I2.UpdatesViewModel) self).checkStartTime;
                    l0 = l0 - l2;
                    l2 = 2000L;
                    l2 = l2 - l0;
                    l0 = 0L;
                    i0 = Long.compare(l2, l0);
                    if (i0 <= 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.I2.UpdatesViewModel) self).buttonReEnableTaskId;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.m3.ScheduledWork.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.m3.ScheduledWork) o0).cancel();
                case 3:
                    o0 = ((api.I2.UpdatesViewModel) self).threading;
                    o0 = ((api.m3.Threading) o0).getBackground();
                    o1 = api.I2.UpdatesViewModel$p.$allocate();
                    ((api.I2.UpdatesViewModel$p) o1).$init(self);
                    o0 = ((api.m3.WorkExecutor$P) o0).a(l2, o1);
                    o1 = ((api.I2.UpdatesViewModel) self).buttonReEnableTaskId;
                    ((api.java.util.concurrent.atomic.AtomicReference) o1).set(o0);
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.Boolean.TRUE;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    api.I2.UpdatesViewModel.W(self, o0, o2, i1, o2);
                    o0 = ((api.I2.UpdatesViewModel) self).buttonReEnableTaskId;
                    ((api.java.util.concurrent.atomic.AtomicReference) o0).set(o2);
                case 5:
                    return;
            }
        }
    }

    /** Q(JLjava/util/concurrent/atomic/AtomicReference;Lt7/a;)V */
    public static void Q(Object self, long startTimeMs, Object taskId, Object action) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.java.lang.System.currentTimeMillis();
                    l0 = l0 - startTimeMs;
                    startTimeMs = 1000L;
                    startTimeMs = startTimeMs - l0;
                    l0 = 0L;
                    i0 = Long.compare(startTimeMs, l0);
                    if (i0 <= 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) taskId).get();
                    o0 = bridge.Runtime.cast(o0, api.m3.ScheduledWork.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.m3.ScheduledWork) o0).cancel();
                case 3:
                    o0 = ((api.I2.UpdatesViewModel) self).threading;
                    o0 = ((api.m3.Threading) o0).getBackground();
                    o1 = api.I2.UpdatesViewModel$q.$allocate();
                    ((api.I2.UpdatesViewModel$q) o1).$init(action, taskId);
                    oA1 = ((api.m3.WorkExecutor$P) o0).a(startTimeMs, o1);
                    ((api.java.util.concurrent.atomic.AtomicReference) taskId).set(oA1);
                    block = 5; continue;
                case 4:
                    ((api.t7.Functions$a) action).invoke();
                    iA1 = 0;
                    oA1 = null;
                    ((api.java.util.concurrent.atomic.AtomicReference) taskId).set(oA1);
                case 5:
                    return;
            }
        }
    }

    /** R(Z)V */
    public static void setIsFixAutoUpdatesSnackShown(Object self, int arg1) throws Throwable {
        ((api.I2.UpdatesViewModel) self).isFixAutoUpdatesSnackShown = arg1;
        return;
    }

    /** S(Ljava/util/Set;)V */
    public static void setProcessedFiltersUpdatesProblemsSnacks(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.I2.UpdatesViewModel) self).uiSettingsManager;
        ((api.j1.UiSettingsManager) o0).q1(arg1);
        return;
    }

    /** T(Ljava/lang/String;Ljava/lang/String;)V */
    public static void T(Object self, Object url, Object version) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = ((api.I2.UpdatesViewModel) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.I2.UpdatesViewModel$r.$allocate();
        ((api.I2.UpdatesViewModel$r) o1).$init(self, url, version);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** U()V */
    public static void U(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.UpdatesViewModel) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.I2.UpdatesViewModel$s.$allocate();
        ((api.I2.UpdatesViewModel$s) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** V(Ljava/lang/Boolean;Ljava/lang/Boolean;)V */
    public static void V(Object self, Object checkUpdatesEnabled, Object updateAppEnabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.UpdatesViewModel) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.I2.UpdatesViewModel) self).buttonsStateHolder;
                        o1 = ((api.C5.Holder) o1).a();
                        o1 = bridge.Runtime.cast(o1, api.I2.UpdatesViewModel$b.class);
                        o2 = ((api.I2.UpdatesViewModel) self).buttonsStateHolder;
                        if (checkUpdatesEnabled == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        iA1 = ((api.java.lang.Boolean) checkUpdatesEnabled).booleanValue();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        checkUpdatesEnabled = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        iA1 = ((api.I2.UpdatesViewModel$b) o1).b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        if (updateAppEnabled == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        iA2 = ((api.java.lang.Boolean) updateAppEnabled).booleanValue();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        iA2 = ((api.I2.UpdatesViewModel$b) o1).c();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        checkUpdatesEnabled = ((api.I2.UpdatesViewModel$b) o1).a(iA1, iA2);
                        ((api.C5.Holder) o2).b(checkUpdatesEnabled);
                        checkUpdatesEnabled = ((api.I2.UpdatesViewModel) self).buttonsStateLiveData;
                        updateAppEnabled = ((api.I2.UpdatesViewModel) self).buttonsStateHolder;
                        ((api.androidx.lifecycle.MutableLiveData) checkUpdatesEnabled).postValue(updateAppEnabled);
                        checkUpdatesEnabled = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(o0);
                    return;
                case 10:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) checkUpdatesEnabled;
            }
        }
    }

    /** m()Lo/a; */
    public static Object getAndroidPermissionManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.UpdatesViewModel) self).androidPermissionManager;
        return o0;
    }

    /** n()Lg5/l; */
    public static Object getApkDownloadingLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.UpdatesViewModel) self).apkDownloadingLiveData;
        return o0;
    }

    /** o()Lg5/l; */
    public static Object getAppUpdateLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.UpdatesViewModel) self).appUpdateLiveData;
        return o0;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.M5.ViewModel) self).onCleared();
                    o0 = ((api.I2.UpdatesViewModel) self).buttonReEnableTaskId;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).getAndSet(o1);
                    o0 = bridge.Runtime.cast(o0, api.m3.ScheduledWork.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.m3.ScheduledWork) o0).cancel();
                case 2:
                    o0 = ((api.I2.UpdatesViewModel) self).appUpdateDelayTaskId;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).getAndSet(o1);
                    o0 = bridge.Runtime.cast(o0, api.m3.ScheduledWork.class);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.m3.ScheduledWork) o0).cancel();
                case 4:
                    o0 = ((api.I2.UpdatesViewModel) self).extensionsUpdateDelayTaskId;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).getAndSet(o1);
                    o0 = bridge.Runtime.cast(o0, api.m3.ScheduledWork.class);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.m3.ScheduledWork) o0).cancel();
                case 6:
                    return;
            }
        }
    }

    /** p()Li/d; */
    public static Object getApplicationUpdateManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.UpdatesViewModel) self).applicationUpdateManager;
        return o0;
    }

    /** q()Lg5/l; */
    public static Object getButtonsStateLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.UpdatesViewModel) self).buttonsStateLiveData;
        return o0;
    }

    /** r()Lx/a; */
    public static Object getDistributionManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.UpdatesViewModel) self).distributionManager;
        return o0;
    }

    /** s()Ly/c; */
    public static Object getDnsFilteringManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.UpdatesViewModel) self).dnsFilteringManager;
        return o0;
    }

    /** t()Lg5/l; */
    public static Object getDnsFiltersLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.UpdatesViewModel) self).dnsFiltersLiveData;
        return o0;
    }

    /** u()Lg5/l; */
    public static Object getExtensionsLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.UpdatesViewModel) self).extensionsLiveData;
        return o0;
    }

    /** v()LC/d; */
    public static Object getExtensionsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.UpdatesViewModel) self).extensionsManager;
        return o0;
    }

    /** w()Lcom/adguard/android/management/filtering/a; */
    public static Object getFilteringManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.UpdatesViewModel) self).filteringManager;
        return o0;
    }

    /** x()Lg5/l; */
    public static Object getFiltersLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.UpdatesViewModel) self).filtersLiveData;
        return o0;
    }

    /** y(I)Ljava/lang/String; */
    public static Object y(Object self, int id) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.UpdatesViewModel) self).localizationManager;
                    oA1 = ((api.p0.LocalizationManager) o0).P0(id);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.q1.LocalizationInfo) oA1).b();
                    block = 3; continue;
                case 2:
                    id = 0;
                    oA1 = null;
                case 3:
                    return oA1;
            }
        }
    }

    /** z()LK0/a; */
    public static Object getPlusManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.UpdatesViewModel) self).plusManager;
        return o0;
    }
}
