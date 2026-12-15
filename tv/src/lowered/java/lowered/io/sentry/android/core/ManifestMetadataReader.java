package lowered.io.sentry.android.core;

/** ManifestMetadataReader.java (io.sentry.android.core.j0) */
public final class ManifestMetadataReader {

    /** a(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/T;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, iA0 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "";
                    o1 = "io.sentry.traces.trace-propagation-targets";
                    o2 = "The application context is required.";
                    api.io.sentry.util.Objects.c(arg1, o2);
                    o2 = "The options object is required.";
                    api.io.sentry.util.Objects.c(arg2, o2);
                case 1:
                    try {
                        o2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                        arg1 = api.io.sentry.android.core.ManifestMetadataReader.b(arg1, o2, arg3);
                        arg3 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                        i2 = 0;
                        o2 = null;
                        if (arg1 == null) { block = 50; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o3 = "io.sentry.debug";
                        i4 = ((api.io.sentry.SentryOptions) arg2).isDebug();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i4);
                        ((api.io.sentry.SentryOptions) arg2).setDebug(i3);
                        i3 = ((api.io.sentry.SentryOptions) arg2).isDebug();
                        if (i3 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o3 = "io.sentry.debug.level";
                        o4 = ((api.io.sentry.SentryOptions) arg2).getDiagnosticLevel();
                        o4 = ((api.java.lang.Enum) o4).name();
                        o5 = api.java.util.Locale.ROOT;
                        o4 = ((api.java.lang.String) o4).toLowerCase(o5);
                        o3 = api.io.sentry.android.core.ManifestMetadataReader.i(arg1, arg3, o3, o4);
                        if (o3 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o3 = ((api.java.lang.String) o3).toUpperCase(o5);
                        o3 = api.io.sentry.SentryLevel.valueOf(o3);
                        ((api.io.sentry.SentryOptions) arg2).setDiagnosticLevel(o3);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 52; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o3 = "io.sentry.anr.enable";
                        i4 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isAnrEnabled();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i4);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setAnrEnabled(i3);
                        o3 = "io.sentry.session-tracking.enable";
                        i4 = ((api.io.sentry.SentryOptions) arg2).isEnableAutoSessionTracking();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i4);
                        o4 = "io.sentry.auto-session-tracking.enable";
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o4, i3);
                        ((api.io.sentry.SentryOptions) arg2).setEnableAutoSessionTracking(i3);
                        o3 = ((api.io.sentry.SentryOptions) arg2).getSampleRate();
                        l4 = -4616189618054758400L;
                        if (o3 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o3 = "io.sentry.sample-rate";
                        o3 = api.io.sentry.android.core.ManifestMetadataReader.f(arg1, arg3, o3);
                        l6 = Double.doubleToRawLongBits(((api.java.lang.Double) o3).doubleValue());
                        i6 = bridge.Runtime.cmpl(Double.longBitsToDouble(l6), Double.longBitsToDouble(l4));
                        if (i6 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        ((api.io.sentry.SentryOptions) arg2).setSampleRate(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        o3 = "io.sentry.anr.report-debug";
                        i6 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isAnrReportInDebug();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setAnrReportInDebug(i3);
                        o3 = "io.sentry.anr.timeout-interval-millis";
                        l6 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).getAnrTimeoutIntervalMillis();
                        l6 = api.io.sentry.android.core.ManifestMetadataReader.h(arg1, arg3, o3, l6);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setAnrTimeoutIntervalMillis(l6);
                        o3 = "io.sentry.anr.attach-thread-dumps";
                        i6 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isAttachAnrThreadDump();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setAttachAnrThreadDump(i3);
                        o3 = "io.sentry.dsn";
                        o6 = ((api.io.sentry.SentryOptions) arg2).getDsn();
                        o3 = api.io.sentry.android.core.ManifestMetadataReader.i(arg1, arg3, o3, o6);
                        o6 = "io.sentry.enabled";
                        i7 = ((api.io.sentry.SentryOptions) arg2).isEnabled();
                        i6 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o6, i7);
                        if (i6 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        if (o3 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        i7 = ((api.java.lang.String) o3).isEmpty();
                        if (i7 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        if (o3 != null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        o7 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                        o8 = api.io.sentry.SentryLevel.FATAL;
                        o9 = "DSN is required. Use empty string to disable SDK.";
                        o10 = new api.java.lang.Object[i2];
                        ((api.io.sentry.ILogger) o7).c(o8, o9, o10);
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 15:
                    try {
                        o7 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                        o8 = api.io.sentry.SentryLevel.DEBUG;
                        o9 = "Sentry enabled flag set to false or DSN is empty: disabling sentry-android";
                        o10 = new api.java.lang.Object[i2];
                        ((api.io.sentry.ILogger) o7).c(o8, o9, o10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 16:
                    try {
                        ((api.io.sentry.SentryOptions) arg2).setEnabled(i6);
                        ((api.io.sentry.SentryOptions) arg2).setDsn(o3);
                        o3 = "io.sentry.ndk.enable";
                        i6 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isEnableNdk();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setEnableNdk(i3);
                        o3 = "io.sentry.ndk.scope-sync.enable";
                        i6 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isEnableScopeSync();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setEnableScopeSync(i3);
                        o3 = "io.sentry.release";
                        o6 = ((api.io.sentry.SentryOptions) arg2).getRelease();
                        o3 = api.io.sentry.android.core.ManifestMetadataReader.i(arg1, arg3, o3, o6);
                        ((api.io.sentry.SentryOptions) arg2).setRelease(o3);
                        o3 = "io.sentry.environment";
                        o6 = ((api.io.sentry.SentryOptions) arg2).getEnvironment();
                        o3 = api.io.sentry.android.core.ManifestMetadataReader.i(arg1, arg3, o3, o6);
                        ((api.io.sentry.SentryOptions) arg2).setEnvironment(o3);
                        o3 = "io.sentry.session-tracking.timeout-interval-millis";
                        l6 = ((api.io.sentry.SentryOptions) arg2).getSessionTrackingIntervalMillis();
                        l6 = api.io.sentry.android.core.ManifestMetadataReader.h(arg1, arg3, o3, l6);
                        ((api.io.sentry.SentryOptions) arg2).setSessionTrackingIntervalMillis(l6);
                        o3 = "io.sentry.max-breadcrumbs";
                        i6 = ((api.io.sentry.SentryOptions) arg2).getMaxBreadcrumbs();
                        l6 = (long) i6;
                        l6 = api.io.sentry.android.core.ManifestMetadataReader.h(arg1, arg3, o3, l6);
                        i3 = (int) l6;
                        ((api.io.sentry.SentryOptions) arg2).setMaxBreadcrumbs(i3);
                        o3 = "io.sentry.breadcrumbs.activity-lifecycle";
                        i6 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isEnableActivityLifecycleBreadcrumbs();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setEnableActivityLifecycleBreadcrumbs(i3);
                        o3 = "io.sentry.breadcrumbs.app-lifecycle";
                        i6 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isEnableAppLifecycleBreadcrumbs();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setEnableAppLifecycleBreadcrumbs(i3);
                        o3 = "io.sentry.breadcrumbs.system-events";
                        i6 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isEnableSystemEventBreadcrumbs();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setEnableSystemEventBreadcrumbs(i3);
                        o3 = "io.sentry.breadcrumbs.app-components";
                        i6 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isEnableAppComponentBreadcrumbs();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setEnableAppComponentBreadcrumbs(i3);
                        o3 = "io.sentry.breadcrumbs.user-interaction";
                        i6 = ((api.io.sentry.SentryOptions) arg2).isEnableUserInteractionBreadcrumbs();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.SentryOptions) arg2).setEnableUserInteractionBreadcrumbs(i3);
                        o3 = "io.sentry.breadcrumbs.network-events";
                        i6 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isEnableNetworkEventBreadcrumbs();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setEnableNetworkEventBreadcrumbs(i3);
                        o3 = "io.sentry.uncaught-exception-handler.enable";
                        i6 = ((api.io.sentry.SentryOptions) arg2).isEnableUncaughtExceptionHandler();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.SentryOptions) arg2).setEnableUncaughtExceptionHandler(i3);
                        o3 = "io.sentry.attach-threads";
                        i6 = ((api.io.sentry.SentryOptions) arg2).isAttachThreads();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.SentryOptions) arg2).setAttachThreads(i3);
                        o3 = "io.sentry.attach-screenshot";
                        i6 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isAttachScreenshot();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setAttachScreenshot(i3);
                        o3 = "io.sentry.attach-view-hierarchy";
                        i6 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isAttachViewHierarchy();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setAttachViewHierarchy(i3);
                        o3 = "io.sentry.send-client-reports";
                        i6 = ((api.io.sentry.SentryOptions) arg2).isSendClientReports();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.SentryOptions) arg2).setSendClientReports(i3);
                        o3 = "io.sentry.additional-context";
                        i6 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isCollectAdditionalContext();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setCollectAdditionalContext(i3);
                        o3 = ((api.io.sentry.SentryOptions) arg2).getEnableTracing();
                        if (o3 != null) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 17:
                    try {
                        o3 = "io.sentry.traces.enable";
                        i6 = 0;
                        o6 = null;
                        o3 = api.io.sentry.android.core.ManifestMetadataReader.e(arg1, arg3, o3, o6);
                        ((api.io.sentry.SentryOptions) arg2).setEnableTracing(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    try {
                        o3 = ((api.io.sentry.SentryOptions) arg2).getTracesSampleRate();
                        if (o3 != null) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 19:
                    try {
                        o3 = "io.sentry.traces.sample-rate";
                        o3 = api.io.sentry.android.core.ManifestMetadataReader.f(arg1, arg3, o3);
                        l6 = Double.doubleToRawLongBits(((api.java.lang.Double) o3).doubleValue());
                        i6 = bridge.Runtime.cmpl(Double.longBitsToDouble(l6), Double.longBitsToDouble(l4));
                        if (i6 == 0) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 20:
                    try {
                        ((api.io.sentry.SentryOptions) arg2).setTracesSampleRate(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 21:
                    try {
                        o3 = "io.sentry.traces.trace-sampling";
                        i6 = ((api.io.sentry.SentryOptions) arg2).isTraceSampling();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.SentryOptions) arg2).setTraceSampling(i3);
                        o3 = "io.sentry.traces.activity.enable";
                        i6 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isEnableAutoActivityLifecycleTracing();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setEnableAutoActivityLifecycleTracing(i3);
                        o3 = "io.sentry.traces.activity.auto-finish.enable";
                        i6 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isEnableActivityLifecycleTracingAutoFinish();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setEnableActivityLifecycleTracingAutoFinish(i3);
                        o3 = "io.sentry.traces.profiling.enable";
                        i6 = ((api.io.sentry.SentryOptions) arg2).isProfilingEnabled();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.SentryOptions) arg2).setProfilingEnabled(i3);
                        o3 = ((api.io.sentry.SentryOptions) arg2).getProfilesSampleRate();
                        if (o3 != null) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 22:
                    try {
                        o3 = "io.sentry.traces.profiling.sample-rate";
                        o3 = api.io.sentry.android.core.ManifestMetadataReader.f(arg1, arg3, o3);
                        l6 = Double.doubleToRawLongBits(((api.java.lang.Double) o3).doubleValue());
                        i6 = bridge.Runtime.cmpl(Double.longBitsToDouble(l6), Double.longBitsToDouble(l4));
                        if (i6 == 0) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 23:
                    try {
                        ((api.io.sentry.SentryOptions) arg2).setProfilesSampleRate(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 24:
                    try {
                        o3 = "io.sentry.traces.user-interaction.enable";
                        i6 = ((api.io.sentry.SentryOptions) arg2).isEnableUserInteractionTracing();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.SentryOptions) arg2).setEnableUserInteractionTracing(i3);
                        o3 = "io.sentry.traces.time-to-full-display.enable";
                        i6 = ((api.io.sentry.SentryOptions) arg2).isEnableTimeToFullDisplayTracing();
                        i3 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o3, i6);
                        ((api.io.sentry.SentryOptions) arg2).setEnableTimeToFullDisplayTracing(i3);
                        o3 = "io.sentry.traces.idle-timeout";
                        l6 = -1L;
                        l8 = api.io.sentry.android.core.ManifestMetadataReader.h(arg1, arg3, o3, l6);
                        i3 = Long.compare(l8, l6);
                        if (i3 == 0) { block = 26; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 25:
                    try {
                        o3 = api.java.lang.Long.valueOf(l8);
                        ((api.io.sentry.SentryOptions) arg2).setIdleTimeout(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 26:
                    try {
                        o3 = api.io.sentry.android.core.ManifestMetadataReader.g(arg1, arg3, o1);
                        i6 = ((api.android.os.BaseBundle) arg1).containsKey(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 27:
                    o7 = "io.sentry.traces.tracing-origins";
                    if (i6 != 0) { block = 31; continue; }
                case 28:
                    if (o3 == null) { block = 30; continue; }
                case 29:
                    try {
                        i6 = ((api.java.util.List) o3).isEmpty();
                        if (i6 == 0) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 30:
                    try {
                        o3 = api.io.sentry.android.core.ManifestMetadataReader.g(arg1, arg3, o7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 31:
                    try {
                        i1 = ((api.android.os.BaseBundle) arg1).containsKey(o1);
                        if (i1 != 0) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 32:
                    try {
                        i1 = ((api.android.os.BaseBundle) arg1).containsKey(o7);
                        if (i1 == 0) { block = 35; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 33:
                    try {
                        if (o3 != null) { block = 35; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 34:
                    try {
                        o1 = api.java.util.Collections.emptyList();
                        ((api.io.sentry.SentryOptions) arg2).setTracePropagationTargets(o1);
                        block = 37; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 35:
                    try {
                        if (o3 == null) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 36:
                    try {
                        ((api.io.sentry.SentryOptions) arg2).setTracePropagationTargets(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 37:
                    try {
                        o1 = "io.sentry.traces.frames-tracking";
                        i3 = 1;
                        i1 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o1, i3);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setEnableFramesTracking(i1);
                        o1 = "io.sentry.proguard-uuid";
                        o6 = ((api.io.sentry.SentryOptions) arg2).getProguardUuid();
                        o1 = api.io.sentry.android.core.ManifestMetadataReader.i(arg1, arg3, o1, o6);
                        ((api.io.sentry.SentryOptions) arg2).setProguardUuid(o1);
                        o1 = ((api.io.sentry.SentryOptions) arg2).getSdkVersion();
                        if (o1 != null) { block = 39; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 38:
                    try {
                        o1 = api.io.sentry.protocol.SdkVersion.$allocate();
                        ((api.io.sentry.protocol.SdkVersion) o1).$init(o0, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 39:
                    try {
                        o0 = "io.sentry.sdk.name";
                        o6 = ((api.io.sentry.protocol.SdkVersion) o1).e();
                        o0 = api.io.sentry.android.core.ManifestMetadataReader.j(arg1, arg3, o0, o6);
                        ((api.io.sentry.protocol.SdkVersion) o1).h(o0);
                        o0 = "io.sentry.sdk.version";
                        o6 = ((api.io.sentry.protocol.SdkVersion) o1).g();
                        o0 = api.io.sentry.android.core.ManifestMetadataReader.j(arg1, arg3, o0, o6);
                        ((api.io.sentry.protocol.SdkVersion) o1).j(o0);
                        ((api.io.sentry.SentryOptions) arg2).setSdkVersion(o1);
                        o0 = "io.sentry.send-default-pii";
                        i1 = ((api.io.sentry.SentryOptions) arg2).isSendDefaultPii();
                        i0 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o0, i1);
                        ((api.io.sentry.SentryOptions) arg2).setSendDefaultPii(i0);
                        o0 = "io.sentry.gradle-plugin-integrations";
                        o0 = api.io.sentry.android.core.ManifestMetadataReader.g(arg1, arg3, o0);
                        if (o0 == null) { block = 43; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 40:
                    try {
                        o0 = ((api.java.util.List) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 41:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 43; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 42:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                        o6 = api.io.sentry.SentryIntegrationPackageStorage.c();
                        ((api.io.sentry.SentryIntegrationPackageStorage) o6).a(o1);
                        block = 41; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 43:
                    try {
                        o0 = "io.sentry.enable-root-check";
                        i1 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isEnableRootCheck();
                        i0 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o0, i1);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setEnableRootCheck(i0);
                        o0 = "io.sentry.send-modules";
                        i1 = ((api.io.sentry.SentryOptions) arg2).isSendModules();
                        i0 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o0, i1);
                        ((api.io.sentry.SentryOptions) arg2).setSendModules(i0);
                        o0 = "io.sentry.performance-v2.enable";
                        i1 = ((api.io.sentry.android.core.SentryAndroidOptions) arg2).isEnablePerformanceV2();
                        i0 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o0, i1);
                        ((api.io.sentry.android.core.SentryAndroidOptions) arg2).setEnablePerformanceV2(i0);
                        o0 = "io.sentry.profiling.enable-app-start";
                        i1 = ((api.io.sentry.SentryOptions) arg2).isEnableAppStartProfiling();
                        i0 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o0, i1);
                        ((api.io.sentry.SentryOptions) arg2).setEnableAppStartProfiling(i0);
                        o0 = "io.sentry.enable-scope-persistence";
                        i1 = ((api.io.sentry.SentryOptions) arg2).isEnableScopePersistence();
                        i0 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o0, i1);
                        ((api.io.sentry.SentryOptions) arg2).setEnableScopePersistence(i0);
                        o0 = "io.sentry.enable-metrics";
                        i1 = ((api.io.sentry.SentryOptions) arg2).isEnableMetrics();
                        i0 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o0, i1);
                        ((api.io.sentry.SentryOptions) arg2).setEnableMetrics(i0);
                        o0 = ((api.io.sentry.SentryOptions) arg2).getExperimental();
                        o0 = ((api.io.sentry.ExperimentalOptions) o0).a();
                        o0 = ((api.io.sentry.SentryReplayOptions) o0).j();
                        if (o0 != null) { block = 46; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 44:
                    try {
                        o0 = "io.sentry.session-replay.session-sample-rate";
                        o0 = api.io.sentry.android.core.ManifestMetadataReader.f(arg1, arg3, o0);
                        l6 = Double.doubleToRawLongBits(((api.java.lang.Double) o0).doubleValue());
                        i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l6), Double.longBitsToDouble(l4));
                        if (i1 == 0) { block = 46; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 45:
                    try {
                        o1 = ((api.io.sentry.SentryOptions) arg2).getExperimental();
                        o1 = ((api.io.sentry.ExperimentalOptions) o1).a();
                        ((api.io.sentry.SentryReplayOptions) o1).s(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 46:
                    try {
                        o0 = ((api.io.sentry.SentryOptions) arg2).getExperimental();
                        o0 = ((api.io.sentry.ExperimentalOptions) o0).a();
                        o0 = ((api.io.sentry.SentryReplayOptions) o0).g();
                        if (o0 != null) { block = 49; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 47:
                    try {
                        o0 = "io.sentry.session-replay.on-error-sample-rate";
                        o0 = api.io.sentry.android.core.ManifestMetadataReader.f(arg1, arg3, o0);
                        l6 = Double.doubleToRawLongBits(((api.java.lang.Double) o0).doubleValue());
                        i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l6), Double.longBitsToDouble(l4));
                        if (i1 == 0) { block = 49; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 48:
                    try {
                        o1 = ((api.io.sentry.SentryOptions) arg2).getExperimental();
                        o1 = ((api.io.sentry.ExperimentalOptions) o1).a();
                        ((api.io.sentry.SentryReplayOptions) o1).r(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 49:
                    try {
                        o0 = ((api.io.sentry.SentryOptions) arg2).getExperimental();
                        o0 = ((api.io.sentry.ExperimentalOptions) o0).a();
                        o1 = "io.sentry.session-replay.mask-all-text";
                        i1 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o1, i3);
                        ((api.io.sentry.SentryReplayOptions) o0).q(i1);
                        o0 = ((api.io.sentry.SentryOptions) arg2).getExperimental();
                        o0 = ((api.io.sentry.ExperimentalOptions) o0).a();
                        o1 = "io.sentry.session-replay.mask-all-images";
                        iA0 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg3, o1, i3);
                        ((api.io.sentry.SentryReplayOptions) o0).p(iA0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 50:
                    try {
                        arg1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                        arg3 = api.io.sentry.SentryLevel.INFO;
                        o0 = "Retrieving configuration from AndroidManifest.xml";
                        o1 = new api.java.lang.Object[i2];
                        ((api.io.sentry.ILogger) arg1).c(arg3, o0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 51:
                    block = 53; continue;
                case 52:
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    arg3 = api.io.sentry.SentryLevel.ERROR;
                    o0 = "Failed to read configuration from android manifest metadata.";
                    ((api.io.sentry.ILogger) arg2).b(arg3, o0, arg1);
                case 53:
                    return;
            }
        }
    }

    /** b(Landroid/content/Context;Lio/sentry/ILogger;Lio/sentry/android/core/T;)Landroid/os/Bundle; */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg3 = api.io.sentry.android.core.BuildInfoProvider.$allocate();
                    ((api.io.sentry.android.core.BuildInfoProvider) arg3).$init(arg2);
                case 3:
                    l0 = 128L;
                    arg1 = api.io.sentry.android.core.ContextUtils.b(arg1, l0, arg3);
                    arg1 = ((api.android.content.pm.ApplicationInfo) arg1).metaData;
                    return arg1;
            }
        }
    }

    /** c(Landroid/content/Context;Lio/sentry/ILogger;)Z */
    public static int c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "The application context is required.";
                    api.io.sentry.util.Objects.c(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                case 1:
                    try {
                        arg1 = api.io.sentry.android.core.ManifestMetadataReader.b(arg1, arg2, o0);
                        if (arg1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = "io.sentry.auto-init";
                        i1 = api.io.sentry.android.core.ManifestMetadataReader.d(arg1, arg2, o0, i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Failed to read auto-init from android manifest metadata.";
                    ((api.io.sentry.ILogger) arg2).b(o0, o2, arg1);
                case 5:
                    return i1;
            }
        }
    }

    /** d(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z */
    public static int d(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0, iA0 = 0;
        iA0 = ((api.android.os.BaseBundle) arg1).getBoolean(arg3, arg4);
        oA3 = api.io.sentry.SentryLevel.DEBUG;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg3);
        arg3 = " read: ";
        ((api.java.lang.StringBuilder) o0).append(arg3);
        ((api.java.lang.StringBuilder) o0).append$3(iA0);
        arg3 = ((api.java.lang.StringBuilder) o0).$toString();
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.Object[i0];
        ((api.io.sentry.ILogger) arg2).c(oA3, arg3, o0);
        return iA0;
    }

    /** e(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object e(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.os.Bundle) arg1).getSerializable(arg3);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    if (arg4 != null) { block = 3; continue; }
                case 2:
                    iA3 = i1;
                    block = 4; continue;
                case 3:
                    iA3 = 1;
                case 4:
                    iA0 = ((api.android.os.BaseBundle) arg1).getBoolean(arg3, iA3);
                    arg4 = api.io.sentry.SentryLevel.DEBUG;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg3 = " read: ";
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    ((api.java.lang.StringBuilder) o0).append$3(iA0);
                    arg3 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg2).c(arg4, arg3, o0);
                    arg1 = api.java.lang.Boolean.valueOf(iA0);
                    return arg1;
                case 5:
                    arg1 = api.io.sentry.SentryLevel.DEBUG;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg3 = " used default ";
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    ((api.java.lang.StringBuilder) o0).append$2(arg4);
                    arg3 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg2).c(arg1, arg3, o0);
                    return arg4;
            }
        }
    }

    /** f(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)Ljava/lang/Double; */
    public static Object f(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        long l0 = 0L;
        i0 = -1;
        i0 = ((api.android.os.BaseBundle) arg1).getInt(arg3, i0);
        i0 = Float.floatToRawIntBits((float) i0);
        iA0 = Float.floatToRawIntBits(((api.android.os.Bundle) arg1).getFloat(arg3, Float.intBitsToFloat(i0)));
        arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA0));
        l0 = Double.doubleToRawLongBits(((api.java.lang.Number) arg1).doubleValue());
        arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
        o0 = api.io.sentry.SentryLevel.DEBUG;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg3);
        arg3 = " read: ";
        ((api.java.lang.StringBuilder) o1).append(arg3);
        ((api.java.lang.StringBuilder) o1).append$2(arg1);
        arg3 = ((api.java.lang.StringBuilder) o1).$toString();
        i1 = 0;
        o1 = null;
        o1 = new api.java.lang.Object[i1];
        ((api.io.sentry.ILogger) arg2).c(o0, arg3, o1);
        return arg1;
    }

    /** g(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)Ljava/util/List; */
    public static Object g(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.os.BaseBundle) arg1).getString(arg3);
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(arg3);
                    arg3 = " read: ";
                    ((api.java.lang.StringBuilder) o1).append(arg3);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg3 = ((api.java.lang.StringBuilder) o1).$toString();
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) arg2).c(o0, arg3, o1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = ",";
                    iA2 = -1;
                    arg1 = ((api.java.lang.String) arg1).split(arg2, iA2);
                    arg1 = api.java.util.Arrays.asList(arg1);
                    return arg1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** h(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;J)J */
    public static long h(Object arg1, Object arg2, Object arg3, long arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA3 = 0;
        iA3 = (int) arg4;
        iA0 = ((api.android.os.BaseBundle) arg1).getInt(arg3, iA3);
        arg4 = (long) iA0;
        arg1 = api.io.sentry.SentryLevel.DEBUG;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg3);
        arg3 = " read: ";
        ((api.java.lang.StringBuilder) o0).append(arg3);
        ((api.java.lang.StringBuilder) o0).append(arg4);
        arg3 = ((api.java.lang.StringBuilder) o0).$toString();
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.Object[i0];
        ((api.io.sentry.ILogger) arg2).c(arg1, arg3, o0);
        return arg4;
    }

    /** i(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object i(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.android.os.BaseBundle) arg1).getString(arg3, arg4);
        arg4 = api.io.sentry.SentryLevel.DEBUG;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg3);
        arg3 = " read: ";
        ((api.java.lang.StringBuilder) o0).append(arg3);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg3 = ((api.java.lang.StringBuilder) o0).$toString();
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.Object[i0];
        ((api.io.sentry.ILogger) arg2).c(arg4, arg3, o0);
        return arg1;
    }

    /** j(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object j(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.android.os.BaseBundle) arg1).getString(arg3, arg4);
        arg4 = api.io.sentry.SentryLevel.DEBUG;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg3);
        arg3 = " read: ";
        ((api.java.lang.StringBuilder) o0).append(arg3);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg3 = ((api.java.lang.StringBuilder) o0).$toString();
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.Object[i0];
        ((api.io.sentry.ILogger) arg2).c(arg4, arg3, o0);
        return arg1;
    }
}
