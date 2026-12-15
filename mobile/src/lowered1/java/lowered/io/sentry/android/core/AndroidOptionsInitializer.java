package lowered.io.sentry.android.core;

/** AndroidOptionsInitializer.java (io.sentry.android.core.z) */
public final class AndroidOptionsInitializer {

    /** a(Lio/sentry/android/core/SentryAndroidOptions;)Ljava/lang/String; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = api.io.sentry.android.core.AndroidOptionsInitializer.j(arg1);
        return arg1;
    }

    /** b(Lio/sentry/android/core/SentryAndroidOptions;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = api.io.sentry.android.core.AndroidOptionsInitializer.i(arg1);
        return arg1;
    }

    /** c(Lio/sentry/android/core/SentryAndroidOptions;)Ljava/lang/Boolean; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = api.io.sentry.android.core.AndroidOptionsInitializer.h(arg1);
        return arg1;
    }

    /** d(Landroid/content/Context;)Ljava/io/File; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.io.File.$allocate();
        arg1 = ((api.android.content.Context) arg1).getCacheDir();
        o1 = "sentry";
        ((api.java.io.File) o0).$init(arg1, o1);
        return o0;
    }

    /** e(Landroid/content/pm/PackageInfo;Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.android.content.pm.PackageInfo) arg1).packageName;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "@";
        ((api.java.lang.StringBuilder) o0).append(o1);
        arg1 = ((api.android.content.pm.PackageInfo) arg1).versionName;
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = "+";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** f(Lio/sentry/android/core/SentryAndroidOptions;Landroid/content/Context;Lio/sentry/android/core/T;Lio/sentry/android/core/h0;Lio/sentry/android/core/h;)V */
    public static void f(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0, iA4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) arg1).getCacheDirPath();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.SentryOptions) arg1).getEnvelopeDiskCache();
                    i0 = (o0 instanceof api.io.sentry.transport.NoOpEnvelopeCache ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.io.sentry.android.core.cache.AndroidEnvelopeCache.$allocate();
                    ((api.io.sentry.android.core.cache.AndroidEnvelopeCache) o0).$init(arg1);
                    ((api.io.sentry.SentryOptions) arg1).setEnvelopeDiskCache(o0);
                case 3:
                    o0 = ((api.io.sentry.SentryOptions) arg1).getConnectionStatusProvider();
                    i0 = (o0 instanceof api.io.sentry.NoOpConnectionStatusProvider ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider.$allocate();
                    o1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) o0).$init(arg2, o1, arg3);
                    ((api.io.sentry.SentryOptions) arg1).setConnectionStatusProvider(o0);
                case 5:
                    o0 = api.io.sentry.DeduplicateMultithreadedEventProcessor.$allocate();
                    ((api.io.sentry.DeduplicateMultithreadedEventProcessor) o0).$init(arg1);
                    ((api.io.sentry.SentryOptions) arg1).addEventProcessor(o0);
                    o0 = api.io.sentry.android.core.DefaultAndroidEventProcessor.$allocate();
                    ((api.io.sentry.android.core.DefaultAndroidEventProcessor) o0).$init(arg2, arg3, arg1);
                    ((api.io.sentry.SentryOptions) arg1).addEventProcessor(o0);
                    o0 = api.io.sentry.android.core.PerformanceAndroidEventProcessor.$allocate();
                    ((api.io.sentry.android.core.PerformanceAndroidEventProcessor) o0).$init(arg1, arg5);
                    ((api.io.sentry.SentryOptions) arg1).addEventProcessor(o0);
                    arg5 = api.io.sentry.android.core.ScreenshotEventProcessor.$allocate();
                    ((api.io.sentry.android.core.ScreenshotEventProcessor) arg5).$init(arg1, arg3);
                    ((api.io.sentry.SentryOptions) arg1).addEventProcessor(arg5);
                    arg5 = api.io.sentry.android.core.ViewHierarchyEventProcessor.$allocate();
                    ((api.io.sentry.android.core.ViewHierarchyEventProcessor) arg5).$init(arg1);
                    ((api.io.sentry.SentryOptions) arg1).addEventProcessor(arg5);
                    arg5 = api.io.sentry.android.core.AnrV2EventProcessor.$allocate();
                    ((api.io.sentry.android.core.AnrV2EventProcessor) arg5).$init(arg2, arg1, arg3);
                    ((api.io.sentry.SentryOptions) arg1).addEventProcessor(arg5);
                    arg5 = api.io.sentry.android.core.AndroidTransportGate.$allocate();
                    ((api.io.sentry.android.core.AndroidTransportGate) arg5).$init(arg1);
                    ((api.io.sentry.SentryOptions) arg1).setTransportGate(arg5);
                    arg5 = api.io.sentry.android.core.performance.AppStartMetrics.n();
                    bridge.Runtime.lock(arg5);
                case 6:
                    try {
                        o0 = api.io.sentry.android.core.performance.AppStartMetrics.n();
                        o0 = ((api.io.sentry.android.core.performance.AppStartMetrics) o0).f();
                        if (o0 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        ((api.io.sentry.SentryOptions) arg1).setTransactionProfiler(o0);
                        o0 = api.io.sentry.android.core.performance.AppStartMetrics.n();
                        i1 = 0;
                        o1 = null;
                        ((api.io.sentry.android.core.performance.AppStartMetrics) o0).s(o1);
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o0 = api.io.sentry.android.core.AndroidTransactionProfiler.$allocate();
                        o1 = ((api.io.sentry.android.core.SentryAndroidOptions) arg1).getFrameMetricsCollector();
                        o2 = "options.getFrameMetricsCollector is required";
                        o1 = api.io.sentry.util.Objects.c(o1, o2);
                        o1 = bridge.Runtime.cast(o1, api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector.class);
                        ((api.io.sentry.android.core.AndroidTransactionProfiler) o0).$init(arg2, arg1, arg3, o1);
                        ((api.io.sentry.SentryOptions) arg1).setTransactionProfiler(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(arg5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    arg5 = api.io.sentry.android.core.internal.modules.AssetsModulesLoader.$allocate();
                    o0 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    ((api.io.sentry.android.core.internal.modules.AssetsModulesLoader) arg5).$init(arg2, o0);
                    ((api.io.sentry.SentryOptions) arg1).setModulesLoader(arg5);
                    arg5 = api.io.sentry.android.core.internal.debugmeta.AssetsDebugMetaLoader.$allocate();
                    o0 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    ((api.io.sentry.android.core.internal.debugmeta.AssetsDebugMetaLoader) arg5).$init(arg2, o0);
                    ((api.io.sentry.SentryOptions) arg1).setDebugMetaLoader(arg5);
                    arg2 = "androidx.core.view.ScrollingView";
                    iA1 = ((api.io.sentry.android.core.LoadClass) arg4).b(arg2, arg1);
                    arg5 = "androidx.compose.ui.node.Owner";
                    iA4 = ((api.io.sentry.android.core.LoadClass) arg4).b(arg5, arg1);
                    o0 = ((api.io.sentry.SentryOptions) arg1).getGestureTargetLocators();
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 16; continue; }
                case 12:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 2;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = api.io.sentry.android.core.internal.gestures.AndroidViewGestureTargetLocator.$allocate();
                    ((api.io.sentry.android.core.internal.gestures.AndroidViewGestureTargetLocator) o1).$init(iA1);
                    ((api.java.util.List) o0).add(o1);
                    if (iA4 == 0) { block = 15; continue; }
                case 13:
                    arg2 = "io.sentry.compose.gestures.ComposeGestureTargetLocator";
                    iA1 = ((api.io.sentry.android.core.LoadClass) arg4).b(arg2, arg1);
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    arg2 = api.io.sentry.compose.gestures.ComposeGestureTargetLocator.$allocate();
                    o1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    ((api.io.sentry.compose.gestures.ComposeGestureTargetLocator) arg2).$init(o1);
                    ((api.java.util.List) o0).add(arg2);
                case 15:
                    ((api.io.sentry.SentryOptions) arg1).setGestureTargetLocators(o0);
                case 16:
                    arg2 = ((api.io.sentry.SentryOptions) arg1).getViewHierarchyExporters();
                    iA1 = ((api.java.util.List) arg2).isEmpty();
                    if (iA1 == 0) { block = 20; continue; }
                case 17:
                    if (iA4 == 0) { block = 20; continue; }
                case 18:
                    arg2 = "io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter";
                    iA1 = ((api.io.sentry.android.core.LoadClass) arg4).b(arg2, arg1);
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    arg2 = api.java.util.ArrayList.$allocate();
                    iA3 = 1;
                    ((api.java.util.ArrayList) arg2).$init(iA3);
                    arg4 = api.io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter.$allocate();
                    arg5 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    ((api.io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter) arg4).$init(arg5);
                    ((api.java.util.List) arg2).add(arg4);
                    ((api.io.sentry.SentryOptions) arg1).setViewHierarchyExporters(arg2);
                case 20:
                    arg2 = api.io.sentry.android.core.internal.util.AndroidMainThreadChecker.b();
                    ((api.io.sentry.SentryOptions) arg1).setMainThreadChecker(arg2);
                    arg2 = ((api.io.sentry.SentryOptions) arg1).getPerformanceCollectors();
                    iA1 = ((api.java.util.List) arg2).isEmpty();
                    if (iA1 == 0) { block = 23; continue; }
                case 21:
                    arg2 = api.io.sentry.android.core.AndroidMemoryCollector.$allocate();
                    ((api.io.sentry.android.core.AndroidMemoryCollector) arg2).$init();
                    ((api.io.sentry.SentryOptions) arg1).addPerformanceCollector(arg2);
                    arg2 = api.io.sentry.android.core.AndroidCpuCollector.$allocate();
                    arg4 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    ((api.io.sentry.android.core.AndroidCpuCollector) arg2).$init(arg4, arg3);
                    ((api.io.sentry.SentryOptions) arg1).addPerformanceCollector(arg2);
                    iA1 = ((api.io.sentry.android.core.SentryAndroidOptions) arg1).isEnablePerformanceV2();
                    if (iA1 == 0) { block = 23; continue; }
                case 22:
                    arg2 = api.io.sentry.android.core.SpanFrameMetricsCollector.$allocate();
                    arg3 = ((api.io.sentry.android.core.SentryAndroidOptions) arg1).getFrameMetricsCollector();
                    arg4 = "options.getFrameMetricsCollector is required";
                    arg3 = api.io.sentry.util.Objects.c(arg3, arg4);
                    arg3 = bridge.Runtime.cast(arg3, api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector.class);
                    ((api.io.sentry.android.core.SpanFrameMetricsCollector) arg2).$init(arg1, arg3);
                    ((api.io.sentry.SentryOptions) arg1).addPerformanceCollector(arg2);
                case 23:
                    arg2 = api.io.sentry.DefaultTransactionPerformanceCollector.$allocate();
                    ((api.io.sentry.DefaultTransactionPerformanceCollector) arg2).$init(arg1);
                    ((api.io.sentry.SentryOptions) arg1).setTransactionPerformanceCollector(arg2);
                    arg2 = ((api.io.sentry.SentryOptions) arg1).getCacheDirPath();
                    if (arg2 == null) { block = 27; continue; }
                case 24:
                    iA1 = ((api.io.sentry.SentryOptions) arg1).isEnableScopePersistence();
                    if (iA1 == 0) { block = 26; continue; }
                case 25:
                    arg2 = api.io.sentry.cache.PersistingScopeObserver.$allocate();
                    ((api.io.sentry.cache.PersistingScopeObserver) arg2).$init(arg1);
                    ((api.io.sentry.SentryOptions) arg1).addScopeObserver(arg2);
                case 26:
                    arg2 = api.io.sentry.cache.PersistingOptionsObserver.$allocate();
                    ((api.io.sentry.cache.PersistingOptionsObserver) arg2).$init(arg1);
                    ((api.io.sentry.SentryOptions) arg1).addOptionsObserver(arg2);
                case 27:
                    return;
                case 28:
                    try {
                        bridge.Runtime.unlock(arg5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 29:
                    throw (Throwable) arg1;
            }
        }
    }

    /** g(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/T;Lio/sentry/android/core/h0;Lio/sentry/android/core/h;ZZZ)V */
    public static void g(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, int arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA5 = null;
        int i0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.util.LazyEvaluator.$allocate();
                    o1 = api.io.sentry.android.core.w.$allocate();
                    ((api.io.sentry.android.core.w) o1).$init(arg2);
                    ((api.io.sentry.util.LazyEvaluator) o0).$init(o1);
                    o1 = api.io.sentry.android.core.SendCachedEnvelopeIntegration.$allocate();
                    o2 = api.io.sentry.SendFireAndForgetEnvelopeSender.$allocate();
                    o3 = api.io.sentry.android.core.x.$allocate();
                    ((api.io.sentry.android.core.x) o3).$init(arg2);
                    ((api.io.sentry.SendFireAndForgetEnvelopeSender) o2).$init(o3);
                    ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) o1).$init(o2, o0);
                    ((api.io.sentry.SentryOptions) arg2).addIntegration(o1);
                    o1 = "io.sentry.android.ndk.SentryNdk";
                    o2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o1 = ((api.io.sentry.android.core.LoadClass) arg4).c(o1, o2);
                    o2 = api.io.sentry.android.core.NdkIntegration.$allocate();
                    ((api.io.sentry.android.core.NdkIntegration) o2).$init(o1);
                    ((api.io.sentry.SentryOptions) arg2).addIntegration(o2);
                    o1 = api.io.sentry.android.core.EnvelopeFileObserverIntegration.i();
                    ((api.io.sentry.SentryOptions) arg2).addIntegration(o1);
                    o1 = api.io.sentry.android.core.SendCachedEnvelopeIntegration.$allocate();
                    o2 = api.io.sentry.SendFireAndForgetOutboxSender.$allocate();
                    o3 = api.io.sentry.android.core.y.$allocate();
                    ((api.io.sentry.android.core.y) o3).$init(arg2);
                    ((api.io.sentry.SendFireAndForgetOutboxSender) o2).$init(o3);
                    ((api.io.sentry.android.core.SendCachedEnvelopeIntegration) o1).$init(o2, o0);
                    ((api.io.sentry.SentryOptions) arg2).addIntegration(o1);
                    o0 = api.io.sentry.android.core.AppLifecycleIntegration.$allocate();
                    ((api.io.sentry.android.core.AppLifecycleIntegration) o0).$init();
                    ((api.io.sentry.SentryOptions) arg2).addIntegration(o0);
                    o0 = api.io.sentry.android.core.AnrIntegrationFactory.a(arg1, arg3);
                    ((api.io.sentry.SentryOptions) arg2).addIntegration(o0);
                    i0 = (arg1 instanceof api.android.app.Application ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.io.sentry.android.core.ActivityLifecycleIntegration.$allocate();
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.android.app.Application.class);
                    ((api.io.sentry.android.core.ActivityLifecycleIntegration) o0).$init(o1, arg3, arg5);
                    ((api.io.sentry.SentryOptions) arg2).addIntegration(o0);
                    arg5 = api.io.sentry.android.core.ActivityBreadcrumbsIntegration.$allocate();
                    ((api.io.sentry.android.core.ActivityBreadcrumbsIntegration) arg5).$init(o1);
                    ((api.io.sentry.SentryOptions) arg2).addIntegration(arg5);
                    arg5 = api.io.sentry.android.core.CurrentActivityIntegration.$allocate();
                    ((api.io.sentry.android.core.CurrentActivityIntegration) arg5).$init(o1);
                    ((api.io.sentry.SentryOptions) arg2).addIntegration(arg5);
                    arg5 = api.io.sentry.android.core.UserInteractionIntegration.$allocate();
                    ((api.io.sentry.android.core.UserInteractionIntegration) arg5).$init(o1, arg4);
                    ((api.io.sentry.SentryOptions) arg2).addIntegration(arg5);
                    if (arg6 == 0) { block = 4; continue; }
                case 2:
                    arg4 = api.io.sentry.android.fragment.FragmentLifecycleIntegration.$allocate();
                    iA4 = 1;
                    ((api.io.sentry.android.fragment.FragmentLifecycleIntegration) arg4).$init(o1, iA4, iA4);
                    ((api.io.sentry.SentryOptions) arg2).addIntegration(arg4);
                    block = 4; continue;
                case 3:
                    arg4 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    arg5 = api.io.sentry.SentryLevel.WARNING;
                    arg6 = 0;
                    oA5 = null;
                    oA5 = new api.java.lang.Object[arg6];
                    o0 = "ActivityLifecycle, FragmentLifecycle and UserInteraction Integrations need an Application class to be installed.";
                    ((api.io.sentry.ILogger) arg4).c(arg5, o0, oA5);
                case 4:
                    if (arg7 == 0) { block = 6; continue; }
                case 5:
                    arg4 = api.io.sentry.android.timber.SentryTimberIntegration.$allocate();
                    ((api.io.sentry.android.timber.SentryTimberIntegration) arg4).$init();
                    ((api.io.sentry.SentryOptions) arg2).addIntegration(arg4);
                case 6:
                    arg4 = api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration.$allocate();
                    ((api.io.sentry.android.core.AppComponentsBreadcrumbsIntegration) arg4).$init(arg1);
                    ((api.io.sentry.SentryOptions) arg2).addIntegration(arg4);
                    arg4 = api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration.$allocate();
                    ((api.io.sentry.android.core.SystemEventsBreadcrumbsIntegration) arg4).$init(arg1);
                    ((api.io.sentry.SentryOptions) arg2).addIntegration(arg4);
                    arg4 = api.io.sentry.android.core.NetworkBreadcrumbsIntegration.$allocate();
                    arg5 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    ((api.io.sentry.android.core.NetworkBreadcrumbsIntegration) arg4).$init(arg1, arg3, arg5);
                    ((api.io.sentry.SentryOptions) arg2).addIntegration(arg4);
                    arg3 = api.io.sentry.android.core.TempSensorBreadcrumbsIntegration.$allocate();
                    ((api.io.sentry.android.core.TempSensorBreadcrumbsIntegration) arg3).$init(arg1);
                    ((api.io.sentry.SentryOptions) arg2).addIntegration(arg3);
                    arg3 = api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration.$allocate();
                    ((api.io.sentry.android.core.PhoneStateBreadcrumbsIntegration) arg3).$init(arg1);
                    ((api.io.sentry.SentryOptions) arg2).addIntegration(arg3);
                    if (arg8 == 0) { block = 8; continue; }
                case 7:
                    arg3 = api.io.sentry.android.replay.ReplayIntegration.$allocate();
                    arg4 = api.io.sentry.transport.CurrentDateProvider.b();
                    ((api.io.sentry.android.replay.ReplayIntegration) arg3).$init(arg1, arg4);
                    arg1 = api.io.sentry.android.replay.DefaultReplayBreadcrumbConverter.$allocate();
                    ((api.io.sentry.android.replay.DefaultReplayBreadcrumbConverter) arg1).$init();
                    ((api.io.sentry.android.replay.ReplayIntegration) arg3).T0(arg1);
                    ((api.io.sentry.SentryOptions) arg2).addIntegration(arg3);
                    ((api.io.sentry.SentryOptions) arg2).setReplayController(arg3);
                case 8:
                    return;
            }
        }
    }

    /** h(Lio/sentry/android/core/SentryAndroidOptions;)Ljava/lang/Boolean; */
    public static Object h(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.io.sentry.android.core.cache.AndroidEnvelopeCache.L(arg1);
        arg1 = api.java.lang.Boolean.valueOf(iA0);
        return arg1;
    }

    /** i(Lio/sentry/android/core/SentryAndroidOptions;)Ljava/lang/String; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.SentryOptions) arg1).getCacheDirPath();
        return arg1;
    }

    /** j(Lio/sentry/android/core/SentryAndroidOptions;)Ljava/lang/String; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.SentryOptions) arg1).getOutboxPath();
        return arg1;
    }

    /** k(Lio/sentry/android/core/SentryAndroidOptions;Landroid/content/Context;Lio/sentry/ILogger;Lio/sentry/android/core/T;)V */
    public static void k(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "The context is required.";
        api.io.sentry.util.Objects.c(arg2, o0);
        arg2 = api.io.sentry.android.core.ContextUtils.a(arg2);
        o0 = "The options object is required.";
        api.io.sentry.util.Objects.c(arg1, o0);
        o0 = "The ILogger object is required.";
        api.io.sentry.util.Objects.c(arg3, o0);
        ((api.io.sentry.SentryOptions) arg1).setLogger(arg3);
        o0 = api.io.sentry.android.core.SentryAndroidDateProvider.$allocate();
        ((api.io.sentry.android.core.SentryAndroidDateProvider) o0).$init();
        ((api.io.sentry.SentryOptions) arg1).setDateProvider(o0);
        l0 = 4000L;
        ((api.io.sentry.SentryOptions) arg1).setFlushTimeoutMillis(l0);
        o0 = api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector.$allocate();
        ((api.io.sentry.android.core.internal.util.SentryFrameMetricsCollector) o0).$init(arg2, arg3, arg4);
        ((api.io.sentry.android.core.SentryAndroidOptions) arg1).setFrameMetricsCollector(o0);
        api.io.sentry.android.core.ManifestMetadataReader.a(arg2, arg1, arg4);
        arg3 = api.io.sentry.android.core.AndroidOptionsInitializer.d(arg2);
        arg3 = ((api.java.io.File) arg3).getAbsolutePath();
        ((api.io.sentry.SentryOptions) arg1).setCacheDirPath(arg3);
        api.io.sentry.android.core.AndroidOptionsInitializer.l(arg1, arg2, arg4);
        return;
    }

    /** l(Lio/sentry/android/core/SentryAndroidOptions;Landroid/content/Context;Lio/sentry/android/core/T;)V */
    public static void l(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.android.core.ContextUtils.k(arg2, o0, arg3);
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o1 = ((api.io.sentry.SentryOptions) arg1).getRelease();
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    arg3 = api.io.sentry.android.core.ContextUtils.l(o0, arg3);
                    arg3 = api.io.sentry.android.core.AndroidOptionsInitializer.e(o0, arg3);
                    ((api.io.sentry.SentryOptions) arg1).setRelease(arg3);
                case 3:
                    arg3 = ((api.android.content.pm.PackageInfo) o0).packageName;
                    if (arg3 == null) { block = 6; continue; }
                case 4:
                    o0 = "android.";
                    i0 = ((api.java.lang.String) arg3).startsWith(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    ((api.io.sentry.SentryOptions) arg1).addInAppInclude(arg3);
                case 6:
                    arg3 = ((api.io.sentry.SentryOptions) arg1).getDistinctId();
                    if (arg3 != null) { block = 10; continue; }
                case 7:
                    try {
                        arg2 = api.io.sentry.android.core.Installation.a(arg2);
                        ((api.io.sentry.SentryOptions) arg1).setDistinctId(arg2);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    arg2 = caughtError;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg3 = api.io.sentry.SentryLevel.ERROR;
                    o0 = "Could not generate distinct Id.";
                    ((api.io.sentry.ILogger) arg1).b(arg3, o0, arg2);
                case 10:
                    return;
            }
        }
    }
}
