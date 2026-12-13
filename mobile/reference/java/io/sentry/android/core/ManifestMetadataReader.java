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
/* JADX INFO: loaded from: classes3.dex */
public final class ManifestMetadataReader {
    /* JADX INFO: renamed from: a */
    public static void m31040a(Context context, SentryAndroidOptions sentryAndroidOptions, BuildInfoProvider buildInfoProvider) {
        Objects.m32754c(context, "The application context is required.");
        Objects.m32754c(sentryAndroidOptions, "The options object is required.");
        try {
            Bundle bundleM31041b = m31041b(context, sentryAndroidOptions.getLogger(), buildInfoProvider);
            ILogger logger = sentryAndroidOptions.getLogger();
            if (bundleM31041b != null) {
                sentryAndroidOptions.setDebug(m31043d(bundleM31041b, logger, "io.sentry.debug", sentryAndroidOptions.isDebug()));
                if (sentryAndroidOptions.isDebug()) {
                    String strName = sentryAndroidOptions.getDiagnosticLevel().name();
                    Locale locale = Locale.ROOT;
                    String strM31048i = m31048i(bundleM31041b, logger, "io.sentry.debug.level", strName.toLowerCase(locale));
                    if (strM31048i != null) {
                        sentryAndroidOptions.setDiagnosticLevel(SentryLevel.valueOf(strM31048i.toUpperCase(locale)));
                    }
                }
                sentryAndroidOptions.setAnrEnabled(m31043d(bundleM31041b, logger, "io.sentry.anr.enable", sentryAndroidOptions.isAnrEnabled()));
                sentryAndroidOptions.setEnableAutoSessionTracking(m31043d(bundleM31041b, logger, "io.sentry.auto-session-tracking.enable", m31043d(bundleM31041b, logger, "io.sentry.session-tracking.enable", sentryAndroidOptions.isEnableAutoSessionTracking())));
                if (sentryAndroidOptions.getSampleRate() == null) {
                    Double dM31045f = m31045f(bundleM31041b, logger, "io.sentry.sample-rate");
                    if (dM31045f.doubleValue() != -1.0d) {
                        sentryAndroidOptions.setSampleRate(dM31045f);
                    }
                }
                sentryAndroidOptions.setAnrReportInDebug(m31043d(bundleM31041b, logger, "io.sentry.anr.report-debug", sentryAndroidOptions.isAnrReportInDebug()));
                sentryAndroidOptions.setAnrTimeoutIntervalMillis(m31047h(bundleM31041b, logger, "io.sentry.anr.timeout-interval-millis", sentryAndroidOptions.getAnrTimeoutIntervalMillis()));
                sentryAndroidOptions.setAttachAnrThreadDump(m31043d(bundleM31041b, logger, "io.sentry.anr.attach-thread-dumps", sentryAndroidOptions.isAttachAnrThreadDump()));
                String strM31048i2 = m31048i(bundleM31041b, logger, "io.sentry.dsn", sentryAndroidOptions.getDsn());
                boolean zM31043d = m31043d(bundleM31041b, logger, "io.sentry.enabled", sentryAndroidOptions.isEnabled());
                if (!zM31043d || (strM31048i2 != null && strM31048i2.isEmpty())) {
                    sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "Sentry enabled flag set to false or DSN is empty: disabling sentry-android", new Object[0]);
                } else if (strM31048i2 == null) {
                    sentryAndroidOptions.getLogger().mo30037c(SentryLevel.FATAL, "DSN is required. Use empty string to disable SDK.", new Object[0]);
                }
                sentryAndroidOptions.setEnabled(zM31043d);
                sentryAndroidOptions.setDsn(strM31048i2);
                sentryAndroidOptions.setEnableNdk(m31043d(bundleM31041b, logger, "io.sentry.ndk.enable", sentryAndroidOptions.isEnableNdk()));
                sentryAndroidOptions.setEnableScopeSync(m31043d(bundleM31041b, logger, "io.sentry.ndk.scope-sync.enable", sentryAndroidOptions.isEnableScopeSync()));
                sentryAndroidOptions.setRelease(m31048i(bundleM31041b, logger, "io.sentry.release", sentryAndroidOptions.getRelease()));
                sentryAndroidOptions.setEnvironment(m31048i(bundleM31041b, logger, "io.sentry.environment", sentryAndroidOptions.getEnvironment()));
                sentryAndroidOptions.setSessionTrackingIntervalMillis(m31047h(bundleM31041b, logger, "io.sentry.session-tracking.timeout-interval-millis", sentryAndroidOptions.getSessionTrackingIntervalMillis()));
                sentryAndroidOptions.setMaxBreadcrumbs((int) m31047h(bundleM31041b, logger, "io.sentry.max-breadcrumbs", sentryAndroidOptions.getMaxBreadcrumbs()));
                sentryAndroidOptions.setEnableActivityLifecycleBreadcrumbs(m31043d(bundleM31041b, logger, "io.sentry.breadcrumbs.activity-lifecycle", sentryAndroidOptions.isEnableActivityLifecycleBreadcrumbs()));
                sentryAndroidOptions.setEnableAppLifecycleBreadcrumbs(m31043d(bundleM31041b, logger, "io.sentry.breadcrumbs.app-lifecycle", sentryAndroidOptions.isEnableAppLifecycleBreadcrumbs()));
                sentryAndroidOptions.setEnableSystemEventBreadcrumbs(m31043d(bundleM31041b, logger, "io.sentry.breadcrumbs.system-events", sentryAndroidOptions.isEnableSystemEventBreadcrumbs()));
                sentryAndroidOptions.setEnableAppComponentBreadcrumbs(m31043d(bundleM31041b, logger, "io.sentry.breadcrumbs.app-components", sentryAndroidOptions.isEnableAppComponentBreadcrumbs()));
                sentryAndroidOptions.setEnableUserInteractionBreadcrumbs(m31043d(bundleM31041b, logger, "io.sentry.breadcrumbs.user-interaction", sentryAndroidOptions.isEnableUserInteractionBreadcrumbs()));
                sentryAndroidOptions.setEnableNetworkEventBreadcrumbs(m31043d(bundleM31041b, logger, "io.sentry.breadcrumbs.network-events", sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()));
                sentryAndroidOptions.setEnableUncaughtExceptionHandler(m31043d(bundleM31041b, logger, "io.sentry.uncaught-exception-handler.enable", sentryAndroidOptions.isEnableUncaughtExceptionHandler()));
                sentryAndroidOptions.setAttachThreads(m31043d(bundleM31041b, logger, "io.sentry.attach-threads", sentryAndroidOptions.isAttachThreads()));
                sentryAndroidOptions.setAttachScreenshot(m31043d(bundleM31041b, logger, "io.sentry.attach-screenshot", sentryAndroidOptions.isAttachScreenshot()));
                sentryAndroidOptions.setAttachViewHierarchy(m31043d(bundleM31041b, logger, "io.sentry.attach-view-hierarchy", sentryAndroidOptions.isAttachViewHierarchy()));
                sentryAndroidOptions.setSendClientReports(m31043d(bundleM31041b, logger, "io.sentry.send-client-reports", sentryAndroidOptions.isSendClientReports()));
                sentryAndroidOptions.setCollectAdditionalContext(m31043d(bundleM31041b, logger, "io.sentry.additional-context", sentryAndroidOptions.isCollectAdditionalContext()));
                if (sentryAndroidOptions.getEnableTracing() == null) {
                    sentryAndroidOptions.setEnableTracing(m31044e(bundleM31041b, logger, "io.sentry.traces.enable", null));
                }
                if (sentryAndroidOptions.getTracesSampleRate() == null) {
                    Double dM31045f2 = m31045f(bundleM31041b, logger, "io.sentry.traces.sample-rate");
                    if (dM31045f2.doubleValue() != -1.0d) {
                        sentryAndroidOptions.setTracesSampleRate(dM31045f2);
                    }
                }
                sentryAndroidOptions.setTraceSampling(m31043d(bundleM31041b, logger, "io.sentry.traces.trace-sampling", sentryAndroidOptions.isTraceSampling()));
                sentryAndroidOptions.setEnableAutoActivityLifecycleTracing(m31043d(bundleM31041b, logger, "io.sentry.traces.activity.enable", sentryAndroidOptions.isEnableAutoActivityLifecycleTracing()));
                sentryAndroidOptions.setEnableActivityLifecycleTracingAutoFinish(m31043d(bundleM31041b, logger, "io.sentry.traces.activity.auto-finish.enable", sentryAndroidOptions.isEnableActivityLifecycleTracingAutoFinish()));
                sentryAndroidOptions.setProfilingEnabled(m31043d(bundleM31041b, logger, "io.sentry.traces.profiling.enable", sentryAndroidOptions.isProfilingEnabled()));
                if (sentryAndroidOptions.getProfilesSampleRate() == null) {
                    Double dM31045f3 = m31045f(bundleM31041b, logger, "io.sentry.traces.profiling.sample-rate");
                    if (dM31045f3.doubleValue() != -1.0d) {
                        sentryAndroidOptions.setProfilesSampleRate(dM31045f3);
                    }
                }
                sentryAndroidOptions.setEnableUserInteractionTracing(m31043d(bundleM31041b, logger, "io.sentry.traces.user-interaction.enable", sentryAndroidOptions.isEnableUserInteractionTracing()));
                sentryAndroidOptions.setEnableTimeToFullDisplayTracing(m31043d(bundleM31041b, logger, "io.sentry.traces.time-to-full-display.enable", sentryAndroidOptions.isEnableTimeToFullDisplayTracing()));
                long jM31047h = m31047h(bundleM31041b, logger, "io.sentry.traces.idle-timeout", -1L);
                if (jM31047h != -1) {
                    sentryAndroidOptions.setIdleTimeout(Long.valueOf(jM31047h));
                }
                List<String> listM31046g = m31046g(bundleM31041b, logger, "io.sentry.traces.trace-propagation-targets");
                if (!bundleM31041b.containsKey("io.sentry.traces.trace-propagation-targets") && (listM31046g == null || listM31046g.isEmpty())) {
                    listM31046g = m31046g(bundleM31041b, logger, "io.sentry.traces.tracing-origins");
                }
                if ((bundleM31041b.containsKey("io.sentry.traces.trace-propagation-targets") || bundleM31041b.containsKey("io.sentry.traces.tracing-origins")) && listM31046g == null) {
                    sentryAndroidOptions.setTracePropagationTargets(Collections.emptyList());
                } else if (listM31046g != null) {
                    sentryAndroidOptions.setTracePropagationTargets(listM31046g);
                }
                sentryAndroidOptions.setEnableFramesTracking(m31043d(bundleM31041b, logger, "io.sentry.traces.frames-tracking", true));
                sentryAndroidOptions.setProguardUuid(m31048i(bundleM31041b, logger, "io.sentry.proguard-uuid", sentryAndroidOptions.getProguardUuid()));
                SdkVersion sdkVersion = sentryAndroidOptions.getSdkVersion();
                if (sdkVersion == null) {
                    sdkVersion = new SdkVersion("", "");
                }
                sdkVersion.m32166h(m31049j(bundleM31041b, logger, "io.sentry.sdk.name", sdkVersion.m32163e()));
                sdkVersion.m32168j(m31049j(bundleM31041b, logger, "io.sentry.sdk.version", sdkVersion.m32165g()));
                sentryAndroidOptions.setSdkVersion(sdkVersion);
                sentryAndroidOptions.setSendDefaultPii(m31043d(bundleM31041b, logger, "io.sentry.send-default-pii", sentryAndroidOptions.isSendDefaultPii()));
                List<String> listM31046g2 = m31046g(bundleM31041b, logger, "io.sentry.gradle-plugin-integrations");
                if (listM31046g2 != null) {
                    Iterator<String> it = listM31046g2.iterator();
                    while (it.hasNext()) {
                        SentryIntegrationPackageStorage.m31731c().m31732a(it.next());
                    }
                }
                sentryAndroidOptions.setEnableRootCheck(m31043d(bundleM31041b, logger, "io.sentry.enable-root-check", sentryAndroidOptions.isEnableRootCheck()));
                sentryAndroidOptions.setSendModules(m31043d(bundleM31041b, logger, "io.sentry.send-modules", sentryAndroidOptions.isSendModules()));
                sentryAndroidOptions.setEnablePerformanceV2(m31043d(bundleM31041b, logger, "io.sentry.performance-v2.enable", sentryAndroidOptions.isEnablePerformanceV2()));
                sentryAndroidOptions.setEnableAppStartProfiling(m31043d(bundleM31041b, logger, "io.sentry.profiling.enable-app-start", sentryAndroidOptions.isEnableAppStartProfiling()));
                sentryAndroidOptions.setEnableScopePersistence(m31043d(bundleM31041b, logger, "io.sentry.enable-scope-persistence", sentryAndroidOptions.isEnableScopePersistence()));
                sentryAndroidOptions.setEnableMetrics(m31043d(bundleM31041b, logger, "io.sentry.enable-metrics", sentryAndroidOptions.isEnableMetrics()));
                if (sentryAndroidOptions.getExperimental().m32916a().m32523j() == null) {
                    Double dM31045f4 = m31045f(bundleM31041b, logger, "io.sentry.session-replay.session-sample-rate");
                    if (dM31045f4.doubleValue() != -1.0d) {
                        sentryAndroidOptions.getExperimental().m32916a().m32532s(dM31045f4);
                    }
                }
                if (sentryAndroidOptions.getExperimental().m32916a().m32520g() == null) {
                    Double dM31045f5 = m31045f(bundleM31041b, logger, "io.sentry.session-replay.on-error-sample-rate");
                    if (dM31045f5.doubleValue() != -1.0d) {
                        sentryAndroidOptions.getExperimental().m32916a().m32531r(dM31045f5);
                    }
                }
                sentryAndroidOptions.getExperimental().m32916a().m32530q(m31043d(bundleM31041b, logger, "io.sentry.session-replay.mask-all-text", true));
                sentryAndroidOptions.getExperimental().m32916a().m32529p(m31043d(bundleM31041b, logger, "io.sentry.session-replay.mask-all-images", true));
            }
            sentryAndroidOptions.getLogger().mo30037c(SentryLevel.INFO, "Retrieving configuration from AndroidManifest.xml", new Object[0]);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30036b(SentryLevel.ERROR, "Failed to read configuration from android manifest metadata.", th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static Bundle m31041b(Context context, ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        if (buildInfoProvider == null) {
            buildInfoProvider = new BuildInfoProvider(iLogger);
        }
        return ContextUtils2.m30825b(context, 128L, buildInfoProvider).metaData;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m31042c(Context context, ILogger iLogger) {
        Objects.m32754c(context, "The application context is required.");
        try {
            Bundle bundleM31041b = m31041b(context, iLogger, null);
            if (bundleM31041b != null) {
                return m31043d(bundleM31041b, iLogger, "io.sentry.auto-init", true);
            }
            return true;
        } catch (Throwable th) {
            iLogger.mo30036b(SentryLevel.ERROR, "Failed to read auto-init from android manifest metadata.", th);
            return true;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m31043d(Bundle bundle, ILogger iLogger, String str, boolean z9) {
        boolean z10 = bundle.getBoolean(str, z9);
        iLogger.mo30037c(SentryLevel.DEBUG, str + " read: " + z10, new Object[0]);
        return z10;
    }

    /* JADX INFO: renamed from: e */
    public static Boolean m31044e(Bundle bundle, ILogger iLogger, String str, Boolean bool) {
        if (bundle.getSerializable(str) == null) {
            iLogger.mo30037c(SentryLevel.DEBUG, str + " used default " + bool, new Object[0]);
            return bool;
        }
        boolean z9 = bundle.getBoolean(str, bool != null);
        iLogger.mo30037c(SentryLevel.DEBUG, str + " read: " + z9, new Object[0]);
        return Boolean.valueOf(z9);
    }

    /* JADX INFO: renamed from: f */
    public static Double m31045f(Bundle bundle, ILogger iLogger, String str) {
        Double dValueOf = Double.valueOf(Float.valueOf(bundle.getFloat(str, bundle.getInt(str, -1))).doubleValue());
        iLogger.mo30037c(SentryLevel.DEBUG, str + " read: " + dValueOf, new Object[0]);
        return dValueOf;
    }

    /* JADX INFO: renamed from: g */
    public static List<String> m31046g(Bundle bundle, ILogger iLogger, String str) {
        String string = bundle.getString(str);
        iLogger.mo30037c(SentryLevel.DEBUG, str + " read: " + string, new Object[0]);
        if (string != null) {
            return Arrays.asList(string.split(",", -1));
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static long m31047h(Bundle bundle, ILogger iLogger, String str, long j10) {
        long j11 = bundle.getInt(str, (int) j10);
        iLogger.mo30037c(SentryLevel.DEBUG, str + " read: " + j11, new Object[0]);
        return j11;
    }

    /* JADX INFO: renamed from: i */
    public static String m31048i(Bundle bundle, ILogger iLogger, String str, String str2) {
        String string = bundle.getString(str, str2);
        iLogger.mo30037c(SentryLevel.DEBUG, str + " read: " + string, new Object[0]);
        return string;
    }

    /* JADX INFO: renamed from: j */
    public static String m31049j(Bundle bundle, ILogger iLogger, String str, String str2) {
        String string = bundle.getString(str, str2);
        iLogger.mo30037c(SentryLevel.DEBUG, str + " read: " + string, new Object[0]);
        return string;
    }
}
