package io.sentry.android.core;

import io.sentry.SentryOptions;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.protocol.SdkVersion;

/* JADX INFO: loaded from: classes3.dex */
public final class SentryAndroidOptions extends SentryOptions {
    private boolean attachScreenshot;
    private boolean attachViewHierarchy;
    private InterfaceC8681a beforeScreenshotCaptureCallback;
    private InterfaceC8681a beforeViewHierarchyCaptureCallback;
    private SentryFrameMetricsCollector frameMetricsCollector;
    private boolean anrEnabled = true;
    private long anrTimeoutIntervalMillis = 5000;
    private boolean anrReportInDebug = false;
    private boolean enableActivityLifecycleBreadcrumbs = true;
    private boolean enableAppLifecycleBreadcrumbs = true;
    private boolean enableSystemEventBreadcrumbs = true;
    private boolean enableAppComponentBreadcrumbs = true;
    private boolean enableNetworkEventBreadcrumbs = true;
    private boolean enableAutoActivityLifecycleTracing = true;
    private boolean enableActivityLifecycleTracingAutoFinish = true;
    private IDebugImagesLoader debugImagesLoader = NoOpDebugImagesLoader.m31051a();
    private boolean collectAdditionalContext = true;
    private long startupCrashFlushTimeoutMillis = 5000;
    private final long startupCrashDurationThresholdMillis = 2000;
    private boolean enableFramesTracking = true;
    private String nativeSdkName = null;
    private boolean enableRootCheck = true;
    private boolean enableNdk = true;
    private boolean enableScopeSync = true;
    private boolean reportHistoricalAnrs = false;
    private boolean attachAnrThreadDump = false;
    private boolean enablePerformanceV2 = false;

    /* JADX INFO: renamed from: io.sentry.android.core.SentryAndroidOptions$a */
    public interface InterfaceC8681a {
    }

    public SentryAndroidOptions() {
        setSentryClientName("sentry.java.android/7.18.0");
        setSdkVersion(createSdkVersion());
        setAttachServerName(false);
    }

    private SdkVersion createSdkVersion() {
        SdkVersion sdkVersionM32160k = SdkVersion.m32160k(getSdkVersion(), "sentry.java.android", "7.18.0");
        sdkVersionM32160k.m32161c("maven:io.sentry:sentry-android-core", "7.18.0");
        return sdkVersionM32160k;
    }

    public void enableAllAutoBreadcrumbs(boolean z9) {
        this.enableActivityLifecycleBreadcrumbs = z9;
        this.enableAppComponentBreadcrumbs = z9;
        this.enableSystemEventBreadcrumbs = z9;
        this.enableAppLifecycleBreadcrumbs = z9;
        this.enableNetworkEventBreadcrumbs = z9;
        setEnableUserInteractionBreadcrumbs(z9);
    }

    public long getAnrTimeoutIntervalMillis() {
        return this.anrTimeoutIntervalMillis;
    }

    public InterfaceC8681a getBeforeScreenshotCaptureCallback() {
        return null;
    }

    public InterfaceC8681a getBeforeViewHierarchyCaptureCallback() {
        return null;
    }

    public IDebugImagesLoader getDebugImagesLoader() {
        return this.debugImagesLoader;
    }

    public SentryFrameMetricsCollector getFrameMetricsCollector() {
        return this.frameMetricsCollector;
    }

    public String getNativeSdkName() {
        return this.nativeSdkName;
    }

    @Deprecated
    public int getProfilingTracesIntervalMillis() {
        return 0;
    }

    public long getStartupCrashDurationThresholdMillis() {
        return 2000L;
    }

    public long getStartupCrashFlushTimeoutMillis() {
        return this.startupCrashFlushTimeoutMillis;
    }

    public boolean isAnrEnabled() {
        return this.anrEnabled;
    }

    public boolean isAnrReportInDebug() {
        return this.anrReportInDebug;
    }

    public boolean isAttachAnrThreadDump() {
        return this.attachAnrThreadDump;
    }

    public boolean isAttachScreenshot() {
        return this.attachScreenshot;
    }

    public boolean isAttachViewHierarchy() {
        return this.attachViewHierarchy;
    }

    public boolean isCollectAdditionalContext() {
        return this.collectAdditionalContext;
    }

    public boolean isEnableActivityLifecycleBreadcrumbs() {
        return this.enableActivityLifecycleBreadcrumbs;
    }

    public boolean isEnableActivityLifecycleTracingAutoFinish() {
        return this.enableActivityLifecycleTracingAutoFinish;
    }

    public boolean isEnableAppComponentBreadcrumbs() {
        return this.enableAppComponentBreadcrumbs;
    }

    public boolean isEnableAppLifecycleBreadcrumbs() {
        return this.enableAppLifecycleBreadcrumbs;
    }

    public boolean isEnableAutoActivityLifecycleTracing() {
        return this.enableAutoActivityLifecycleTracing;
    }

    public boolean isEnableFramesTracking() {
        return this.enableFramesTracking;
    }

    public boolean isEnableNdk() {
        return this.enableNdk;
    }

    public boolean isEnableNetworkEventBreadcrumbs() {
        return this.enableNetworkEventBreadcrumbs;
    }

    public boolean isEnablePerformanceV2() {
        return this.enablePerformanceV2;
    }

    public boolean isEnableRootCheck() {
        return this.enableRootCheck;
    }

    public boolean isEnableScopeSync() {
        return this.enableScopeSync;
    }

    public boolean isEnableSystemEventBreadcrumbs() {
        return this.enableSystemEventBreadcrumbs;
    }

    public boolean isReportHistoricalAnrs() {
        return this.reportHistoricalAnrs;
    }

    public void setAnrEnabled(boolean z9) {
        this.anrEnabled = z9;
    }

    public void setAnrReportInDebug(boolean z9) {
        this.anrReportInDebug = z9;
    }

    public void setAnrTimeoutIntervalMillis(long j10) {
        this.anrTimeoutIntervalMillis = j10;
    }

    public void setAttachAnrThreadDump(boolean z9) {
        this.attachAnrThreadDump = z9;
    }

    public void setAttachScreenshot(boolean z9) {
        this.attachScreenshot = z9;
    }

    public void setAttachViewHierarchy(boolean z9) {
        this.attachViewHierarchy = z9;
    }

    public void setCollectAdditionalContext(boolean z9) {
        this.collectAdditionalContext = z9;
    }

    public void setDebugImagesLoader(IDebugImagesLoader iDebugImagesLoader) {
        if (iDebugImagesLoader == null) {
            iDebugImagesLoader = NoOpDebugImagesLoader.m31051a();
        }
        this.debugImagesLoader = iDebugImagesLoader;
    }

    public void setEnableActivityLifecycleBreadcrumbs(boolean z9) {
        this.enableActivityLifecycleBreadcrumbs = z9;
    }

    public void setEnableActivityLifecycleTracingAutoFinish(boolean z9) {
        this.enableActivityLifecycleTracingAutoFinish = z9;
    }

    public void setEnableAppComponentBreadcrumbs(boolean z9) {
        this.enableAppComponentBreadcrumbs = z9;
    }

    public void setEnableAppLifecycleBreadcrumbs(boolean z9) {
        this.enableAppLifecycleBreadcrumbs = z9;
    }

    public void setEnableAutoActivityLifecycleTracing(boolean z9) {
        this.enableAutoActivityLifecycleTracing = z9;
    }

    public void setEnableFramesTracking(boolean z9) {
        this.enableFramesTracking = z9;
    }

    public void setEnableNdk(boolean z9) {
        this.enableNdk = z9;
    }

    public void setEnableNetworkEventBreadcrumbs(boolean z9) {
        this.enableNetworkEventBreadcrumbs = z9;
    }

    public void setEnablePerformanceV2(boolean z9) {
        this.enablePerformanceV2 = z9;
    }

    public void setEnableRootCheck(boolean z9) {
        this.enableRootCheck = z9;
    }

    public void setEnableScopeSync(boolean z9) {
        this.enableScopeSync = z9;
    }

    public void setEnableSystemEventBreadcrumbs(boolean z9) {
        this.enableSystemEventBreadcrumbs = z9;
    }

    public void setFrameMetricsCollector(SentryFrameMetricsCollector sentryFrameMetricsCollector) {
        this.frameMetricsCollector = sentryFrameMetricsCollector;
    }

    public void setNativeSdkName(String str) {
        this.nativeSdkName = str;
    }

    public void setReportHistoricalAnrs(boolean z9) {
        this.reportHistoricalAnrs = z9;
    }

    public void setStartupCrashFlushTimeoutMillis(long j10) {
        this.startupCrashFlushTimeoutMillis = j10;
    }

    public void setBeforeScreenshotCaptureCallback(InterfaceC8681a interfaceC8681a) {
    }

    public void setBeforeViewHierarchyCaptureCallback(InterfaceC8681a interfaceC8681a) {
    }

    @Deprecated
    public void setProfilingTracesIntervalMillis(int i10) {
    }
}
