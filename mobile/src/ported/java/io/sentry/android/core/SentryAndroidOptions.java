package io.sentry.android.core;

/** SentryAndroidOptions.java */
public final class SentryAndroidOptions extends io.sentry.q2 {
    private boolean anrEnabled;
    private boolean anrReportInDebug;
    private long anrTimeoutIntervalMillis;
    private boolean attachAnrThreadDump;
    private boolean attachScreenshot;
    private boolean attachViewHierarchy;
    private io.sentry.android.core.SentryAndroidOptions$a beforeScreenshotCaptureCallback;
    private io.sentry.android.core.SentryAndroidOptions$a beforeViewHierarchyCaptureCallback;
    private boolean collectAdditionalContext;
    private io.sentry.android.core.e0 debugImagesLoader;
    private boolean enableActivityLifecycleBreadcrumbs;
    private boolean enableActivityLifecycleTracingAutoFinish;
    private boolean enableAppComponentBreadcrumbs;
    private boolean enableAppLifecycleBreadcrumbs;
    private boolean enableAutoActivityLifecycleTracing;
    private boolean enableFramesTracking;
    private boolean enableNdk;
    private boolean enableNetworkEventBreadcrumbs;
    private boolean enablePerformanceV2;
    private boolean enableRootCheck;
    private boolean enableScopeSync;
    private boolean enableSystemEventBreadcrumbs;
    private io.sentry.android.core.internal.util.t frameMetricsCollector;
    private String nativeSdkName;
    private boolean reportHistoricalAnrs;
    private final long startupCrashDurationThresholdMillis;
    private long startupCrashFlushTimeoutMillis;

    public SentryAndroidOptions() {
        super();
        this.anrEnabled = true;
        this.anrTimeoutIntervalMillis = 5000L;
        this.anrReportInDebug = false;
        this.enableActivityLifecycleBreadcrumbs = true;
        this.enableAppLifecycleBreadcrumbs = true;
        this.enableSystemEventBreadcrumbs = true;
        this.enableAppComponentBreadcrumbs = true;
        this.enableNetworkEventBreadcrumbs = true;
        this.enableAutoActivityLifecycleTracing = true;
        this.enableActivityLifecycleTracingAutoFinish = true;
        io.sentry.android.core.m0 item = io.sentry.android.core.m0.a();
        this.debugImagesLoader = item;
        this.collectAdditionalContext = true;
        this.startupCrashFlushTimeoutMillis = 5000L;
        this.startupCrashDurationThresholdMillis = 2000L;
        this.enableFramesTracking = true;
        this.nativeSdkName = null;
        this.enableRootCheck = true;
        this.enableNdk = true;
        this.enableScopeSync = true;
        this.reportHistoricalAnrs = false;
        this.attachAnrThreadDump = false;
        this.enablePerformanceV2 = false;
        this.setSentryClientName("sentry.java.android/7.18.0");
        io.sentry.protocol.p item2 = this.createSdkVersion();
        this.setSdkVersion(item2);
        this.setAttachServerName(false);
    }

    private io.sentry.protocol.p createSdkVersion() {
        io.sentry.protocol.p item = this.getSdkVersion();
        io.sentry.protocol.p item2 = io.sentry.protocol.p.k(item, "sentry.java.android", "7.18.0");
        item2.c("maven:io.sentry:sentry-android-core", "7.18.0");
        return item2;
    }

    public void enableAllAutoBreadcrumbs(boolean flag) {
        this.enableActivityLifecycleBreadcrumbs = flag;
        this.enableAppComponentBreadcrumbs = flag;
        this.enableSystemEventBreadcrumbs = flag;
        this.enableAppLifecycleBreadcrumbs = flag;
        this.enableNetworkEventBreadcrumbs = flag;
        this.setEnableUserInteractionBreadcrumbs(flag);
    }

    public long getAnrTimeoutIntervalMillis() {
        return this.anrTimeoutIntervalMillis;
    }

    public io.sentry.android.core.SentryAndroidOptions$a getBeforeScreenshotCaptureCallback() {
        return null;
    }

    public io.sentry.android.core.SentryAndroidOptions$a getBeforeViewHierarchyCaptureCallback() {
        return null;
    }

    public io.sentry.android.core.e0 getDebugImagesLoader() {
        return this.debugImagesLoader;
    }

    public io.sentry.android.core.internal.util.t getFrameMetricsCollector() {
        return this.frameMetricsCollector;
    }

    public String getNativeSdkName() {
        return this.nativeSdkName;
    }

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

    public void setAnrEnabled(boolean flag) {
        this.anrEnabled = flag;
    }

    public void setAnrReportInDebug(boolean flag) {
        this.anrReportInDebug = flag;
    }

    public void setAnrTimeoutIntervalMillis(long value) {
        this.anrTimeoutIntervalMillis = value;
    }

    public void setAttachAnrThreadDump(boolean flag) {
        this.attachAnrThreadDump = flag;
    }

    public void setAttachScreenshot(boolean flag) {
        this.attachScreenshot = flag;
    }

    public void setAttachViewHierarchy(boolean flag) {
        this.attachViewHierarchy = flag;
    }

    public void setBeforeScreenshotCaptureCallback(io.sentry.android.core.SentryAndroidOptions$a item) {

    }

    public void setBeforeViewHierarchyCaptureCallback(io.sentry.android.core.SentryAndroidOptions$a item) {

    }

    public void setCollectAdditionalContext(boolean flag) {
        this.collectAdditionalContext = flag;
    }

    public void setDebugImagesLoader(io.sentry.android.core.e0 item) {
        if (item == null) {
            io.sentry.android.core.m0 item2 = io.sentry.android.core.m0.a();
            this.debugImagesLoader = item2;
            return;
        }
        this.debugImagesLoader = item;
    }

    public void setEnableActivityLifecycleBreadcrumbs(boolean flag) {
        this.enableActivityLifecycleBreadcrumbs = flag;
    }

    public void setEnableActivityLifecycleTracingAutoFinish(boolean flag) {
        this.enableActivityLifecycleTracingAutoFinish = flag;
    }

    public void setEnableAppComponentBreadcrumbs(boolean flag) {
        this.enableAppComponentBreadcrumbs = flag;
    }

    public void setEnableAppLifecycleBreadcrumbs(boolean flag) {
        this.enableAppLifecycleBreadcrumbs = flag;
    }

    public void setEnableAutoActivityLifecycleTracing(boolean flag) {
        this.enableAutoActivityLifecycleTracing = flag;
    }

    public void setEnableFramesTracking(boolean flag) {
        this.enableFramesTracking = flag;
    }

    public void setEnableNdk(boolean flag) {
        this.enableNdk = flag;
    }

    public void setEnableNetworkEventBreadcrumbs(boolean flag) {
        this.enableNetworkEventBreadcrumbs = flag;
    }

    public void setEnablePerformanceV2(boolean flag) {
        this.enablePerformanceV2 = flag;
    }

    public void setEnableRootCheck(boolean flag) {
        this.enableRootCheck = flag;
    }

    public void setEnableScopeSync(boolean flag) {
        this.enableScopeSync = flag;
    }

    public void setEnableSystemEventBreadcrumbs(boolean flag) {
        this.enableSystemEventBreadcrumbs = flag;
    }

    public void setFrameMetricsCollector(io.sentry.android.core.internal.util.t item) {
        this.frameMetricsCollector = item;
    }

    public void setNativeSdkName(String text) {
        this.nativeSdkName = text;
    }

    public void setProfilingTracesIntervalMillis(int value) {

    }

    public void setReportHistoricalAnrs(boolean flag) {
        this.reportHistoricalAnrs = flag;
    }

    public void setStartupCrashFlushTimeoutMillis(long value) {
        this.startupCrashFlushTimeoutMillis = value;
    }
}
