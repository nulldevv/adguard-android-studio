package io.sentry.android.core;

import android.content.Context;
import android.os.Bundle;
import io.sentry.ILogger;
import io.sentry.SentryIntegrationPackageStorage;
import io.sentry.SentryLevel;
import io.sentry.protocol.SdkVersion;
import io.sentry.util.Objects;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: io.sentry.android.core.j0, reason: use source file name */
/* JADX INFO: compiled from: ManifestMetadataReader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ManifestMetadataReader {
    /* JADX INFO: renamed from: a */
    public static void m16861a(Context context, SentryAndroidOptions sentryAndroidOptions, BuildInfoProvider buildInfoProvider) {
        Objects.m18574c(context, "The application context is required.");
        Objects.m18574c(sentryAndroidOptions, "The options object is required.");
        try {
            Bundle bundleM16862b = m16862b(context, sentryAndroidOptions.getLogger(), buildInfoProvider);
            ILogger logger = sentryAndroidOptions.getLogger();
            if (bundleM16862b != null) {
                sentryAndroidOptions.setDebug(m16864d(bundleM16862b, logger, "io.sentry.debug", sentryAndroidOptions.isDebug()));
                if (sentryAndroidOptions.isDebug()) {
                    String strName = sentryAndroidOptions.getDiagnosticLevel().name();
                    Locale locale = Locale.ROOT;
                    String strM16869i = m16869i(bundleM16862b, logger, "io.sentry.debug.level", strName.toLowerCase(locale));
                    if (strM16869i != null) {
                        sentryAndroidOptions.setDiagnosticLevel(SentryLevel.valueOf(strM16869i.toUpperCase(locale)));
                    }
                }
                sentryAndroidOptions.setAnrEnabled(m16864d(bundleM16862b, logger, "io.sentry.anr.enable", sentryAndroidOptions.isAnrEnabled()));
                sentryAndroidOptions.setEnableAutoSessionTracking(m16864d(bundleM16862b, logger, "io.sentry.auto-session-tracking.enable", m16864d(bundleM16862b, logger, "io.sentry.session-tracking.enable", sentryAndroidOptions.isEnableAutoSessionTracking())));
                if (sentryAndroidOptions.getSampleRate() == null) {
                    Double dM16866f = m16866f(bundleM16862b, logger, "io.sentry.sample-rate");
                    if (dM16866f.doubleValue() != -1.0d) {
                        sentryAndroidOptions.setSampleRate(dM16866f);
                    }
                }
                sentryAndroidOptions.setAnrReportInDebug(m16864d(bundleM16862b, logger, "io.sentry.anr.report-debug", sentryAndroidOptions.isAnrReportInDebug()));
                sentryAndroidOptions.setAnrTimeoutIntervalMillis(m16868h(bundleM16862b, logger, "io.sentry.anr.timeout-interval-millis", sentryAndroidOptions.getAnrTimeoutIntervalMillis()));
                sentryAndroidOptions.setAttachAnrThreadDump(m16864d(bundleM16862b, logger, "io.sentry.anr.attach-thread-dumps", sentryAndroidOptions.isAttachAnrThreadDump()));
                String strM16869i2 = m16869i(bundleM16862b, logger, "io.sentry.dsn", sentryAndroidOptions.getDsn());
                boolean zM16864d = m16864d(bundleM16862b, logger, "io.sentry.enabled", sentryAndroidOptions.isEnabled());
                if (!zM16864d || (strM16869i2 != null && strM16869i2.isEmpty())) {
                    sentryAndroidOptions.getLogger().mo15857c(SentryLevel.DEBUG, "Sentry enabled flag set to false or DSN is empty: disabling sentry-android", new Object[0]);
                } else if (strM16869i2 == null) {
                    sentryAndroidOptions.getLogger().mo15857c(SentryLevel.FATAL, "DSN is required. Use empty string to disable SDK.", new Object[0]);
                }
                sentryAndroidOptions.setEnabled(zM16864d);
                sentryAndroidOptions.setDsn(strM16869i2);
                sentryAndroidOptions.setEnableNdk(m16864d(bundleM16862b, logger, "io.sentry.ndk.enable", sentryAndroidOptions.isEnableNdk()));
                sentryAndroidOptions.setEnableScopeSync(m16864d(bundleM16862b, logger, "io.sentry.ndk.scope-sync.enable", sentryAndroidOptions.isEnableScopeSync()));
                sentryAndroidOptions.setRelease(m16869i(bundleM16862b, logger, "io.sentry.release", sentryAndroidOptions.getRelease()));
                sentryAndroidOptions.setEnvironment(m16869i(bundleM16862b, logger, "io.sentry.environment", sentryAndroidOptions.getEnvironment()));
                sentryAndroidOptions.setSessionTrackingIntervalMillis(m16868h(bundleM16862b, logger, "io.sentry.session-tracking.timeout-interval-millis", sentryAndroidOptions.getSessionTrackingIntervalMillis()));
                sentryAndroidOptions.setMaxBreadcrumbs((int) m16868h(bundleM16862b, logger, "io.sentry.max-breadcrumbs", sentryAndroidOptions.getMaxBreadcrumbs()));
                sentryAndroidOptions.setEnableActivityLifecycleBreadcrumbs(m16864d(bundleM16862b, logger, "io.sentry.breadcrumbs.activity-lifecycle", sentryAndroidOptions.isEnableActivityLifecycleBreadcrumbs()));
                sentryAndroidOptions.setEnableAppLifecycleBreadcrumbs(m16864d(bundleM16862b, logger, "io.sentry.breadcrumbs.app-lifecycle", sentryAndroidOptions.isEnableAppLifecycleBreadcrumbs()));
                sentryAndroidOptions.setEnableSystemEventBreadcrumbs(m16864d(bundleM16862b, logger, "io.sentry.breadcrumbs.system-events", sentryAndroidOptions.isEnableSystemEventBreadcrumbs()));
                sentryAndroidOptions.setEnableAppComponentBreadcrumbs(m16864d(bundleM16862b, logger, "io.sentry.breadcrumbs.app-components", sentryAndroidOptions.isEnableAppComponentBreadcrumbs()));
                sentryAndroidOptions.setEnableUserInteractionBreadcrumbs(m16864d(bundleM16862b, logger, "io.sentry.breadcrumbs.user-interaction", sentryAndroidOptions.isEnableUserInteractionBreadcrumbs()));
                sentryAndroidOptions.setEnableNetworkEventBreadcrumbs(m16864d(bundleM16862b, logger, "io.sentry.breadcrumbs.network-events", sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()));
                sentryAndroidOptions.setEnableUncaughtExceptionHandler(m16864d(bundleM16862b, logger, "io.sentry.uncaught-exception-handler.enable", sentryAndroidOptions.isEnableUncaughtExceptionHandler()));
                sentryAndroidOptions.setAttachThreads(m16864d(bundleM16862b, logger, "io.sentry.attach-threads", sentryAndroidOptions.isAttachThreads()));
                sentryAndroidOptions.setAttachScreenshot(m16864d(bundleM16862b, logger, "io.sentry.attach-screenshot", sentryAndroidOptions.isAttachScreenshot()));
                sentryAndroidOptions.setAttachViewHierarchy(m16864d(bundleM16862b, logger, "io.sentry.attach-view-hierarchy", sentryAndroidOptions.isAttachViewHierarchy()));
                sentryAndroidOptions.setSendClientReports(m16864d(bundleM16862b, logger, "io.sentry.send-client-reports", sentryAndroidOptions.isSendClientReports()));
                sentryAndroidOptions.setCollectAdditionalContext(m16864d(bundleM16862b, logger, "io.sentry.additional-context", sentryAndroidOptions.isCollectAdditionalContext()));
                if (sentryAndroidOptions.getEnableTracing() == null) {
                    sentryAndroidOptions.setEnableTracing(m16865e(bundleM16862b, logger, "io.sentry.traces.enable", null));
                }
                if (sentryAndroidOptions.getTracesSampleRate() == null) {
                    Double dM16866f2 = m16866f(bundleM16862b, logger, "io.sentry.traces.sample-rate");
                    if (dM16866f2.doubleValue() != -1.0d) {
                        sentryAndroidOptions.setTracesSampleRate(dM16866f2);
                    }
                }
                sentryAndroidOptions.setTraceSampling(m16864d(bundleM16862b, logger, "io.sentry.traces.trace-sampling", sentryAndroidOptions.isTraceSampling()));
                sentryAndroidOptions.setEnableAutoActivityLifecycleTracing(m16864d(bundleM16862b, logger, "io.sentry.traces.activity.enable", sentryAndroidOptions.isEnableAutoActivityLifecycleTracing()));
                sentryAndroidOptions.setEnableActivityLifecycleTracingAutoFinish(m16864d(bundleM16862b, logger, "io.sentry.traces.activity.auto-finish.enable", sentryAndroidOptions.isEnableActivityLifecycleTracingAutoFinish()));
                sentryAndroidOptions.setProfilingEnabled(m16864d(bundleM16862b, logger, "io.sentry.traces.profiling.enable", sentryAndroidOptions.isProfilingEnabled()));
                if (sentryAndroidOptions.getProfilesSampleRate() == null) {
                    Double dM16866f3 = m16866f(bundleM16862b, logger, "io.sentry.traces.profiling.sample-rate");
                    if (dM16866f3.doubleValue() != -1.0d) {
                        sentryAndroidOptions.setProfilesSampleRate(dM16866f3);
                    }
                }
                sentryAndroidOptions.setEnableUserInteractionTracing(m16864d(bundleM16862b, logger, "io.sentry.traces.user-interaction.enable", sentryAndroidOptions.isEnableUserInteractionTracing()));
                sentryAndroidOptions.setEnableTimeToFullDisplayTracing(m16864d(bundleM16862b, logger, "io.sentry.traces.time-to-full-display.enable", sentryAndroidOptions.isEnableTimeToFullDisplayTracing()));
                long jM16868h = m16868h(bundleM16862b, logger, "io.sentry.traces.idle-timeout", -1L);
                if (jM16868h != -1) {
                    sentryAndroidOptions.setIdleTimeout(Long.valueOf(jM16868h));
                }
                List<String> listM16867g = m16867g(bundleM16862b, logger, "io.sentry.traces.trace-propagation-targets");
                if (!bundleM16862b.containsKey("io.sentry.traces.trace-propagation-targets") && (listM16867g == null || listM16867g.isEmpty())) {
                    listM16867g = m16867g(bundleM16862b, logger, "io.sentry.traces.tracing-origins");
                }
                if ((bundleM16862b.containsKey("io.sentry.traces.trace-propagation-targets") || bundleM16862b.containsKey("io.sentry.traces.tracing-origins")) && listM16867g == null) {
                    sentryAndroidOptions.setTracePropagationTargets(Collections.emptyList());
                } else if (listM16867g != null) {
                    sentryAndroidOptions.setTracePropagationTargets(listM16867g);
                }
                sentryAndroidOptions.setEnableFramesTracking(m16864d(bundleM16862b, logger, "io.sentry.traces.frames-tracking", true));
                sentryAndroidOptions.setProguardUuid(m16869i(bundleM16862b, logger, "io.sentry.proguard-uuid", sentryAndroidOptions.getProguardUuid()));
                SdkVersion sdkVersion = sentryAndroidOptions.getSdkVersion();
                if (sdkVersion == null) {
                    sdkVersion = new SdkVersion("", "");
                }
                sdkVersion.m17986h(m16870j(bundleM16862b, logger, "io.sentry.sdk.name", sdkVersion.m17983e()));
                sdkVersion.m17988j(m16870j(bundleM16862b, logger, "io.sentry.sdk.version", sdkVersion.m17985g()));
                sentryAndroidOptions.setSdkVersion(sdkVersion);
                sentryAndroidOptions.setSendDefaultPii(m16864d(bundleM16862b, logger, "io.sentry.send-default-pii", sentryAndroidOptions.isSendDefaultPii()));
                List<String> listM16867g2 = m16867g(bundleM16862b, logger, "io.sentry.gradle-plugin-integrations");
                if (listM16867g2 != null) {
                    Iterator<String> it = listM16867g2.iterator();
                    while (it.hasNext()) {
                        SentryIntegrationPackageStorage.m17551c().m17552a(it.next());
                    }
                }
                sentryAndroidOptions.setEnableRootCheck(m16864d(bundleM16862b, logger, "io.sentry.enable-root-check", sentryAndroidOptions.isEnableRootCheck()));
                sentryAndroidOptions.setSendModules(m16864d(bundleM16862b, logger, "io.sentry.send-modules", sentryAndroidOptions.isSendModules()));
                sentryAndroidOptions.setEnablePerformanceV2(m16864d(bundleM16862b, logger, "io.sentry.performance-v2.enable", sentryAndroidOptions.isEnablePerformanceV2()));
                sentryAndroidOptions.setEnableAppStartProfiling(m16864d(bundleM16862b, logger, "io.sentry.profiling.enable-app-start", sentryAndroidOptions.isEnableAppStartProfiling()));
                sentryAndroidOptions.setEnableScopePersistence(m16864d(bundleM16862b, logger, "io.sentry.enable-scope-persistence", sentryAndroidOptions.isEnableScopePersistence()));
                sentryAndroidOptions.setEnableMetrics(m16864d(bundleM16862b, logger, "io.sentry.enable-metrics", sentryAndroidOptions.isEnableMetrics()));
                if (sentryAndroidOptions.getExperimental().m18736a().m18343j() == null) {
                    Double dM16866f4 = m16866f(bundleM16862b, logger, "io.sentry.session-replay.session-sample-rate");
                    if (dM16866f4.doubleValue() != -1.0d) {
                        sentryAndroidOptions.getExperimental().m18736a().m18352s(dM16866f4);
                    }
                }
                if (sentryAndroidOptions.getExperimental().m18736a().m18340g() == null) {
                    Double dM16866f5 = m16866f(bundleM16862b, logger, "io.sentry.session-replay.on-error-sample-rate");
                    if (dM16866f5.doubleValue() != -1.0d) {
                        sentryAndroidOptions.getExperimental().m18736a().m18351r(dM16866f5);
                    }
                }
                sentryAndroidOptions.getExperimental().m18736a().m18350q(m16864d(bundleM16862b, logger, "io.sentry.session-replay.mask-all-text", true));
                sentryAndroidOptions.getExperimental().m18736a().m18349p(m16864d(bundleM16862b, logger, "io.sentry.session-replay.mask-all-images", true));
            }
            sentryAndroidOptions.getLogger().mo15857c(SentryLevel.INFO, "Retrieving configuration from AndroidManifest.xml", new Object[0]);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo15856b(SentryLevel.ERROR, "Failed to read configuration from android manifest metadata.", th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static Bundle m16862b(Context context, ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        if (buildInfoProvider == null) {
            buildInfoProvider = new BuildInfoProvider(iLogger);
        }
        return ContextUtils2.m16645b(context, 128L, buildInfoProvider).metaData;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m16863c(Context context, ILogger iLogger) {
        Objects.m18574c(context, "The application context is required.");
        try {
            Bundle bundleM16862b = m16862b(context, iLogger, null);
            if (bundleM16862b != null) {
                return m16864d(bundleM16862b, iLogger, "io.sentry.auto-init", true);
            }
            return true;
        } catch (Throwable th) {
            iLogger.mo15856b(SentryLevel.ERROR, "Failed to read auto-init from android manifest metadata.", th);
            return true;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m16864d(Bundle bundle, ILogger iLogger, String str, boolean z9) {
        boolean z10 = bundle.getBoolean(str, z9);
        iLogger.mo15857c(SentryLevel.DEBUG, str + " read: " + z10, new Object[0]);
        return z10;
    }

    /* JADX INFO: renamed from: e */
    public static Boolean m16865e(Bundle bundle, ILogger iLogger, String str, Boolean bool) {
        if (bundle.getSerializable(str) == null) {
            iLogger.mo15857c(SentryLevel.DEBUG, str + " used default " + bool, new Object[0]);
            return bool;
        }
        boolean z9 = bundle.getBoolean(str, bool != null);
        iLogger.mo15857c(SentryLevel.DEBUG, str + " read: " + z9, new Object[0]);
        return Boolean.valueOf(z9);
    }

    /* JADX INFO: renamed from: f */
    public static Double m16866f(Bundle bundle, ILogger iLogger, String str) {
        Double dValueOf = Double.valueOf(Float.valueOf(bundle.getFloat(str, bundle.getInt(str, -1))).doubleValue());
        iLogger.mo15857c(SentryLevel.DEBUG, str + " read: " + dValueOf, new Object[0]);
        return dValueOf;
    }

    /* JADX INFO: renamed from: g */
    public static List<String> m16867g(Bundle bundle, ILogger iLogger, String str) {
        String string = bundle.getString(str);
        iLogger.mo15857c(SentryLevel.DEBUG, str + " read: " + string, new Object[0]);
        if (string != null) {
            return Arrays.asList(string.split(",", -1));
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static long m16868h(Bundle bundle, ILogger iLogger, String str, long j9) {
        long j10 = bundle.getInt(str, (int) j9);
        iLogger.mo15857c(SentryLevel.DEBUG, str + " read: " + j10, new Object[0]);
        return j10;
    }

    /* JADX INFO: renamed from: i */
    public static String m16869i(Bundle bundle, ILogger iLogger, String str, String str2) {
        String string = bundle.getString(str, str2);
        iLogger.mo15857c(SentryLevel.DEBUG, str + " read: " + string, new Object[0]);
        return string;
    }

    /* JADX INFO: renamed from: j */
    public static String m16870j(Bundle bundle, ILogger iLogger, String str, String str2) {
        String string = bundle.getString(str, str2);
        iLogger.mo15857c(SentryLevel.DEBUG, str + " read: " + string, new Object[0]);
        return string;
    }
}
