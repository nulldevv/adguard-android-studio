package lowered.io.sentry;

/** SentryOptions.java (io.sentry.q2) */
public final class SentryOptions {
    /** Lio/sentry/h2; */
    public static Object DEFAULT_DIAGNOSTIC_LEVEL;
    public static final String DEFAULT_ENVIRONMENT = "production";
    public static final String DEFAULT_PROPAGATION_TARGETS = ".*";
    public boolean attachServerName;
    public boolean attachStacktrace;
    public boolean attachThreads;
    /** Lio/sentry/backpressure/b; */
    public Object backpressureMonitor;
    /** Lio/sentry/q2$a; */
    public Object beforeBreadcrumb;
    /** Lio/sentry/q2$b; */
    public Object beforeEmitMetricCallback;
    /** Lio/sentry/q2$c; */
    public Object beforeEnvelopeCallback;
    /** Lio/sentry/q2$d; */
    public Object beforeSend;
    /** Lio/sentry/q2$e; */
    public Object beforeSendReplay;
    /** Lio/sentry/q2$f; */
    public Object beforeSendTransaction;
    /** Ljava/util/Set; */
    public Object bundleIds;
    public String cacheDirPath;
    /** Lio/sentry/clientreport/h; */
    public Object clientReportRecorder;
    /** Lio/sentry/L; */
    public Object connectionStatusProvider;
    public int connectionTimeoutMillis;
    /** Ljava/util/List; */
    public Object contextTags;
    /** Lio/sentry/q2$g; */
    public Object cron;
    /** Lio/sentry/util/m; */
    public Object dateProvider;
    public boolean debug;
    /** Lio/sentry/internal/debugmeta/a; */
    public Object debugMetaLoader;
    /** Ljava/util/List; */
    public Object defaultTracePropagationTargets;
    /** Lio/sentry/h2; */
    public Object diagnosticLevel;
    public String dist;
    public String distinctId;
    public String dsn;
    public String dsnHash;
    public boolean enableAppStartProfiling;
    public boolean enableAutoSessionTracking;
    public boolean enableBackpressureHandling;
    public boolean enableDeduplication;
    public boolean enableDefaultTagsForMetrics;
    public boolean enableExternalConfiguration;
    public boolean enableMetrics;
    public boolean enablePrettySerializationOutput;
    public boolean enableScopePersistence;
    public boolean enableScreenTracking;
    public boolean enableShutdownHook;
    public boolean enableSpanLocalMetricAggregation;
    public boolean enableSpotlight;
    public boolean enableTimeToFullDisplayTracing;
    /** Ljava/lang/Boolean; */
    public Object enableTracing;
    public boolean enableUncaughtExceptionHandler;
    public boolean enableUserInteractionBreadcrumbs;
    public boolean enableUserInteractionTracing;
    public boolean enabled;
    /** Lio/sentry/cache/g; */
    public Object envelopeDiskCache;
    /** Lio/sentry/util/m; */
    public Object envelopeReader;
    public String environment;
    /** Ljava/util/List; */
    public Object eventProcessors;
    /** Lio/sentry/Y; */
    public Object executorService;
    /** Lio/sentry/z; */
    public Object experimental;
    public long flushTimeoutMillis;
    /** Lio/sentry/B; */
    public Object fullyDisplayedReporter;
    /** Ljava/util/List; */
    public Object gestureTargetLocators;
    /** Ljava/lang/Long; */
    public Object idleTimeout;
    /** Ljava/util/List; */
    public Object ignoredCheckIns;
    /** Ljava/util/Set; */
    public Object ignoredExceptionsForType;
    /** Ljava/util/List; */
    public Object inAppExcludes;
    /** Ljava/util/List; */
    public Object inAppIncludes;
    /** Lio/sentry/e0; */
    public Object instrumenter;
    /** Ljava/util/List; */
    public Object integrations;
    /** Lio/sentry/ILogger; */
    public Object logger;
    /** Lio/sentry/util/thread/a; */
    public Object mainThreadChecker;
    public long maxAttachmentSize;
    public int maxBreadcrumbs;
    public int maxCacheItems;
    public int maxDepth;
    public int maxQueueSize;
    /** Lio/sentry/q2$j; */
    public Object maxRequestBodySize;
    public int maxSpans;
    public long maxTraceFileSize;
    /** Lio/sentry/internal/modules/b; */
    public Object modulesLoader;
    /** Ljava/util/List; */
    public Object observers;
    /** Ljava/util/List; */
    public Object optionsObservers;
    /** Lio/sentry/util/m; */
    public Object parsedDsn;
    /** Ljava/util/List; */
    public Object performanceCollectors;
    public boolean printUncaughtStackTrace;
    /** Ljava/lang/Double; */
    public Object profilesSampleRate;
    /** Lio/sentry/q2$h; */
    public Object profilesSampler;
    public int profilingTracesHz;
    public String proguardUuid;
    /** Lio/sentry/q2$i; */
    public Object proxy;
    public int readTimeoutMillis;
    public String release;
    /** Lio/sentry/Z0; */
    public Object replayController;
    /** Ljava/lang/Double; */
    public Object sampleRate;
    /** Lio/sentry/protocol/p; */
    public Object sdkVersion;
    public boolean sendClientReports;
    public boolean sendDefaultPii;
    public boolean sendModules;
    public String sentryClientName;
    /** Lio/sentry/util/m; */
    public Object serializer;
    public String serverName;
    public long sessionFlushTimeoutMillis;
    public long sessionTrackingIntervalMillis;
    public long shutdownTimeoutMillis;
    public String spotlightConnectionUrl;
    /** Ljavax/net/ssl/SSLSocketFactory; */
    public Object sslSocketFactory;
    /** Ljava/util/Map; */
    public Object tags;
    public boolean traceOptionsRequests;
    /** Ljava/util/List; */
    public Object tracePropagationTargets;
    public boolean traceSampling;
    /** Ljava/lang/Double; */
    public Object tracesSampleRate;
    /** Lio/sentry/q2$k; */
    public Object tracesSampler;
    /** Lio/sentry/b3; */
    public Object transactionPerformanceCollector;
    /** Lio/sentry/c0; */
    public Object transactionProfiler;
    /** Lio/sentry/d0; */
    public Object transportFactory;
    /** Lio/sentry/transport/r; */
    public Object transportGate;
    /** Ljava/util/List; */
    public Object viewHierarchyExporters;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.SentryLevel.DEBUG;
        api.io.sentry.SentryOptions.DEFAULT_DIAGNOSTIC_LEVEL = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.SentryOptions) self).$init(i0);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA1 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
                    ((api.io.sentry.SentryOptions) self).eventProcessors = o0;
                    o1 = api.java.util.concurrent.CopyOnWriteArraySet.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArraySet) o1).$init();
                    ((api.io.sentry.SentryOptions) self).ignoredExceptionsForType = o1;
                    o1 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o1).$init();
                    ((api.io.sentry.SentryOptions) self).integrations = o1;
                    o2 = api.java.util.concurrent.CopyOnWriteArraySet.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArraySet) o2).$init();
                    ((api.io.sentry.SentryOptions) self).bundleIds = o2;
                    o2 = api.io.sentry.util.LazyEvaluator.$allocate();
                    o3 = api.io.sentry.m2.$allocate();
                    ((api.io.sentry.m2) o3).$init(self);
                    ((api.io.sentry.util.LazyEvaluator) o2).$init(o3);
                    ((api.io.sentry.SentryOptions) self).parsedDsn = o2;
                    l2 = 2000L;
                    ((api.io.sentry.SentryOptions) self).shutdownTimeoutMillis = l2;
                    l2 = 15000L;
                    ((api.io.sentry.SentryOptions) self).flushTimeoutMillis = l2;
                    ((api.io.sentry.SentryOptions) self).sessionFlushTimeoutMillis = l2;
                    o2 = api.io.sentry.NoOpLogger.e();
                    ((api.io.sentry.SentryOptions) self).logger = o2;
                    o2 = api.io.sentry.SentryOptions.DEFAULT_DIAGNOSTIC_LEVEL;
                    ((api.io.sentry.SentryOptions) self).diagnosticLevel = o2;
                    o2 = api.io.sentry.util.LazyEvaluator.$allocate();
                    o3 = api.io.sentry.n2.$allocate();
                    ((api.io.sentry.n2) o3).$init(self);
                    ((api.io.sentry.util.LazyEvaluator) o2).$init(o3);
                    ((api.io.sentry.SentryOptions) self).serializer = o2;
                    o2 = api.io.sentry.util.LazyEvaluator.$allocate();
                    o3 = api.io.sentry.o2.$allocate();
                    ((api.io.sentry.o2) o3).$init(self);
                    ((api.io.sentry.util.LazyEvaluator) o2).$init(o3);
                    ((api.io.sentry.SentryOptions) self).envelopeReader = o2;
                    i2 = 100;
                    ((api.io.sentry.SentryOptions) self).maxDepth = i2;
                    i3 = 30;
                    ((api.io.sentry.SentryOptions) self).maxCacheItems = i3;
                    ((api.io.sentry.SentryOptions) self).maxQueueSize = i3;
                    ((api.io.sentry.SentryOptions) self).maxBreadcrumbs = i2;
                    o2 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o2).$init();
                    ((api.io.sentry.SentryOptions) self).inAppExcludes = o2;
                    o2 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o2).$init();
                    ((api.io.sentry.SentryOptions) self).inAppIncludes = o2;
                    o2 = api.io.sentry.NoOpTransportFactory.b();
                    ((api.io.sentry.SentryOptions) self).transportFactory = o2;
                    o2 = api.io.sentry.transport.NoOpTransportGate.b();
                    ((api.io.sentry.SentryOptions) self).transportGate = o2;
                    i2 = 1;
                    ((api.io.sentry.SentryOptions) self).attachStacktrace = i2;
                    ((api.io.sentry.SentryOptions) self).enableAutoSessionTracking = i2;
                    l3 = 30000L;
                    ((api.io.sentry.SentryOptions) self).sessionTrackingIntervalMillis = l3;
                    ((api.io.sentry.SentryOptions) self).attachServerName = i2;
                    ((api.io.sentry.SentryOptions) self).enableUncaughtExceptionHandler = i2;
                    i3 = 0;
                    o3 = null;
                    ((api.io.sentry.SentryOptions) self).printUncaughtStackTrace = i3;
                    o4 = api.io.sentry.NoOpSentryExecutorService.e();
                    ((api.io.sentry.SentryOptions) self).executorService = o4;
                    i4 = 5000;
                    ((api.io.sentry.SentryOptions) self).connectionTimeoutMillis = i4;
                    ((api.io.sentry.SentryOptions) self).readTimeoutMillis = i4;
                    o4 = api.io.sentry.transport.NoOpEnvelopeCache.a();
                    ((api.io.sentry.SentryOptions) self).envelopeDiskCache = o4;
                    ((api.io.sentry.SentryOptions) self).sendDefaultPii = i3;
                    o4 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o4).$init();
                    ((api.io.sentry.SentryOptions) self).observers = o4;
                    o4 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o4).$init();
                    ((api.io.sentry.SentryOptions) self).optionsObservers = o4;
                    o4 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o4).$init();
                    ((api.io.sentry.SentryOptions) self).tags = o4;
                    l4 = 20971520L;
                    ((api.io.sentry.SentryOptions) self).maxAttachmentSize = l4;
                    ((api.io.sentry.SentryOptions) self).enableDeduplication = i2;
                    i4 = 1000;
                    ((api.io.sentry.SentryOptions) self).maxSpans = i4;
                    ((api.io.sentry.SentryOptions) self).enableShutdownHook = i2;
                    o4 = api.io.sentry.SentryOptions$j.NONE;
                    ((api.io.sentry.SentryOptions) self).maxRequestBodySize = o4;
                    ((api.io.sentry.SentryOptions) self).traceSampling = i2;
                    l4 = 5242880L;
                    ((api.io.sentry.SentryOptions) self).maxTraceFileSize = l4;
                    o4 = api.io.sentry.NoOpTransactionProfiler.c();
                    ((api.io.sentry.SentryOptions) self).transactionProfiler = o4;
                    i4 = 0;
                    o4 = null;
                    ((api.io.sentry.SentryOptions) self).tracePropagationTargets = o4;
                    o5 = ".*";
                    o5 = api.java.util.Collections.singletonList(o5);
                    ((api.io.sentry.SentryOptions) self).defaultTracePropagationTargets = o5;
                    l5 = 3000L;
                    o5 = api.java.lang.Long.valueOf(l5);
                    ((api.io.sentry.SentryOptions) self).idleTimeout = o5;
                    o5 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o5).$init();
                    ((api.io.sentry.SentryOptions) self).contextTags = o5;
                    ((api.io.sentry.SentryOptions) self).sendClientReports = i2;
                    o5 = api.io.sentry.clientreport.ClientReportRecorder.$allocate();
                    ((api.io.sentry.clientreport.ClientReportRecorder) o5).$init(self);
                    ((api.io.sentry.SentryOptions) self).clientReportRecorder = o5;
                    o5 = api.io.sentry.internal.modules.NoOpModulesLoader.b();
                    ((api.io.sentry.SentryOptions) self).modulesLoader = o5;
                    o5 = api.io.sentry.internal.debugmeta.NoOpDebugMetaLoader.b();
                    ((api.io.sentry.SentryOptions) self).debugMetaLoader = o5;
                    ((api.io.sentry.SentryOptions) self).enableUserInteractionTracing = i3;
                    ((api.io.sentry.SentryOptions) self).enableUserInteractionBreadcrumbs = i2;
                    o5 = api.io.sentry.Instrumenter.SENTRY;
                    ((api.io.sentry.SentryOptions) self).instrumenter = o5;
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    ((api.io.sentry.SentryOptions) self).gestureTargetLocators = o5;
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    ((api.io.sentry.SentryOptions) self).viewHierarchyExporters = o5;
                    o5 = api.io.sentry.util.thread.NoOpMainThreadChecker.b();
                    ((api.io.sentry.SentryOptions) self).mainThreadChecker = o5;
                    ((api.io.sentry.SentryOptions) self).traceOptionsRequests = i2;
                    o5 = api.io.sentry.util.LazyEvaluator.$allocate();
                    o6 = api.io.sentry.p2.$allocate();
                    ((api.io.sentry.p2) o6).$init();
                    ((api.io.sentry.util.LazyEvaluator) o5).$init(o6);
                    ((api.io.sentry.SentryOptions) self).dateProvider = o5;
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    ((api.io.sentry.SentryOptions) self).performanceCollectors = o5;
                    o5 = api.io.sentry.NoOpTransactionPerformanceCollector.e();
                    ((api.io.sentry.SentryOptions) self).transactionPerformanceCollector = o5;
                    ((api.io.sentry.SentryOptions) self).enableTimeToFullDisplayTracing = i3;
                    o5 = api.io.sentry.FullyDisplayedReporter.a();
                    ((api.io.sentry.SentryOptions) self).fullyDisplayedReporter = o5;
                    o5 = api.io.sentry.NoOpConnectionStatusProvider.$allocate();
                    ((api.io.sentry.NoOpConnectionStatusProvider) o5).$init();
                    ((api.io.sentry.SentryOptions) self).connectionStatusProvider = o5;
                    ((api.io.sentry.SentryOptions) self).enabled = i2;
                    ((api.io.sentry.SentryOptions) self).enablePrettySerializationOutput = i2;
                    ((api.io.sentry.SentryOptions) self).sendModules = i2;
                    ((api.io.sentry.SentryOptions) self).enableSpotlight = i3;
                    ((api.io.sentry.SentryOptions) self).enableScopePersistence = i2;
                    ((api.io.sentry.SentryOptions) self).ignoredCheckIns = o4;
                    o5 = api.io.sentry.backpressure.NoOpBackpressureMonitor.b();
                    ((api.io.sentry.SentryOptions) self).backpressureMonitor = o5;
                    ((api.io.sentry.SentryOptions) self).enableBackpressureHandling = i2;
                    ((api.io.sentry.SentryOptions) self).enableAppStartProfiling = i3;
                    ((api.io.sentry.SentryOptions) self).enableMetrics = i3;
                    ((api.io.sentry.SentryOptions) self).enableDefaultTagsForMetrics = i2;
                    ((api.io.sentry.SentryOptions) self).enableSpanLocalMetricAggregation = i2;
                    i3 = 101;
                    ((api.io.sentry.SentryOptions) self).profilingTracesHz = i3;
                    ((api.io.sentry.SentryOptions) self).cron = o4;
                    o3 = api.io.sentry.NoOpReplayController.b();
                    ((api.io.sentry.SentryOptions) self).replayController = o3;
                    ((api.io.sentry.SentryOptions) self).enableScreenTracking = i2;
                    o2 = api.io.sentry.ExperimentalOptions.$allocate();
                    ((api.io.sentry.ExperimentalOptions) o2).$init(arg1);
                    ((api.io.sentry.SentryOptions) self).experimental = o2;
                    if (arg1 != 0) { block = 4; continue; }
                case 1:
                    oA1 = api.io.sentry.SentryExecutorService.$allocate();
                    ((api.io.sentry.SentryExecutorService) oA1).$init();
                    ((api.io.sentry.SentryOptions) self).executorService = oA1;
                    oA1 = api.io.sentry.UncaughtExceptionHandlerIntegration.$allocate();
                    ((api.io.sentry.UncaughtExceptionHandlerIntegration) oA1).$init();
                    ((api.java.util.List) o1).add(oA1);
                    oA1 = api.io.sentry.ShutdownHookIntegration.$allocate();
                    ((api.io.sentry.ShutdownHookIntegration) oA1).$init();
                    ((api.java.util.List) o1).add(oA1);
                    oA1 = api.io.sentry.SpotlightIntegration.$allocate();
                    ((api.io.sentry.SpotlightIntegration) oA1).$init();
                    ((api.java.util.List) o1).add(oA1);
                    oA1 = api.io.sentry.MainEventProcessor.$allocate();
                    ((api.io.sentry.MainEventProcessor) oA1).$init(self);
                    ((api.java.util.List) o0).add(oA1);
                    oA1 = api.io.sentry.DuplicateEventDetectionEventProcessor.$allocate();
                    ((api.io.sentry.DuplicateEventDetectionEventProcessor) oA1).$init(self);
                    ((api.java.util.List) o0).add(oA1);
                    arg1 = api.io.sentry.util.Platform.c();
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    oA1 = api.io.sentry.SentryRuntimeEventProcessor.$allocate();
                    ((api.io.sentry.SentryRuntimeEventProcessor) oA1).$init();
                    ((api.java.util.List) o0).add(oA1);
                case 3:
                    oA1 = "sentry.java/7.18.0";
                    ((api.io.sentry.SentryOptions) self).setSentryClientName(oA1);
                    oA1 = ((api.io.sentry.SentryOptions) self).createSdkVersion();
                    ((api.io.sentry.SentryOptions) self).setSdkVersion(oA1);
                    ((api.io.sentry.SentryOptions) self).addPackageInfo();
                case 4:
                    return;
            }
        }
    }

    /** a()Lio/sentry/A1; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.SentryOptions.lambda$new$3();
        return o0;
    }

    /** addPackageInfo()V */
    public static void addPackageInfo(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.io.sentry.SentryIntegrationPackageStorage.c();
        o1 = "maven:io.sentry:sentry";
        o2 = "7.18.0";
        ((api.io.sentry.SentryIntegrationPackageStorage) o0).b(o1, o2);
        return;
    }

    /** b(Lio/sentry/q2;)Lio/sentry/r; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.SentryOptions) arg1).lambda$new$0();
        return arg1;
    }

    /** c(Lio/sentry/q2;)Lio/sentry/M; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.SentryOptions) arg1).lambda$new$2();
        return arg1;
    }

    /** createSdkVersion()Lio/sentry/protocol/p; */
    public static Object createSdkVersion(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.io.sentry.protocol.SdkVersion.$allocate();
        o1 = "sentry.java";
        o2 = "7.18.0";
        ((api.io.sentry.protocol.SdkVersion) o0).$init(o1, o2);
        ((api.io.sentry.protocol.SdkVersion) o0).j(o2);
        return o0;
    }

    /** d(Lio/sentry/q2;)Lio/sentry/Z; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.SentryOptions) arg1).lambda$new$1();
        return arg1;
    }

    /** empty()Lio/sentry/q2; */
    public static Object empty() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.io.sentry.SentryOptions.$allocate();
        i1 = 1;
        ((api.io.sentry.SentryOptions) o0).$init(i1);
        return o0;
    }

    /** lambda$new$0()Lio/sentry/r; */
    public static Object lambda$new$0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.io.sentry.Dsn.$allocate();
        o1 = ((api.io.sentry.SentryOptions) self).dsn;
        ((api.io.sentry.Dsn) o0).$init(o1);
        return o0;
    }

    /** lambda$new$1()Lio/sentry/Z; */
    public static Object lambda$new$1(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.JsonSerializer.$allocate();
        ((api.io.sentry.JsonSerializer) o0).$init(self);
        return o0;
    }

    /** lambda$new$2()Lio/sentry/M; */
    public static Object lambda$new$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.io.sentry.EnvelopeReader.$allocate();
        o1 = ((api.io.sentry.SentryOptions) self).serializer;
        o1 = ((api.io.sentry.util.LazyEvaluator) o1).a();
        o1 = bridge.Runtime.cast(o1, api.io.sentry.ISerializer.class);
        ((api.io.sentry.EnvelopeReader) o0).$init(o1);
        return o0;
    }

    /** lambda$new$3()Lio/sentry/A1; */
    public static Object lambda$new$3() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.SentryAutoDateProvider.$allocate();
        ((api.io.sentry.SentryAutoDateProvider) o0).$init();
        return o0;
    }

    /** addBundleId(Ljava/lang/String;)V */
    public static void addBundleId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.io.sentry.SentryOptions) self).bundleIds;
                    ((api.java.util.Set) o0).add(arg1);
                case 3:
                    return;
            }
        }
    }

    /** addContextTag(Ljava/lang/String;)V */
    public static void addContextTag(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).contextTags;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** addEventProcessor(Lio/sentry/y;)V */
    public static void addEventProcessor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).eventProcessors;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** addIgnoredExceptionForType(Ljava/lang/Class;)V */
    public static void addIgnoredExceptionForType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).ignoredExceptionsForType;
        ((api.java.util.Set) o0).add(arg1);
        return;
    }

    /** addInAppExclude(Ljava/lang/String;)V */
    public static void addInAppExclude(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).inAppExcludes;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** addInAppInclude(Ljava/lang/String;)V */
    public static void addInAppInclude(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).inAppIncludes;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** addIntegration(Lio/sentry/f0;)V */
    public static void addIntegration(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).integrations;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** addOptionsObserver(Lio/sentry/Q;)V */
    public static void addOptionsObserver(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).optionsObservers;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** addPerformanceCollector(Lio/sentry/S;)V */
    public static void addPerformanceCollector(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).performanceCollectors;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** addScopeObserver(Lio/sentry/W;)V */
    public static void addScopeObserver(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).observers;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** addTracingOrigin(Ljava/lang/String;)V */
    public static void addTracingOrigin(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) self).tracePropagationTargets;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
                    ((api.io.sentry.SentryOptions) self).tracePropagationTargets = o0;
                case 2:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.SentryOptions) self).tracePropagationTargets;
                    ((api.java.util.List) o0).add(arg1);
                case 4:
                    return;
            }
        }
    }

    /** containsIgnoredExceptionForType(Ljava/lang/Throwable;)Z */
    public static int containsIgnoredExceptionForType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.io.sentry.SentryOptions) self).ignoredExceptionsForType;
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        iA1 = ((api.java.util.Set) o0).contains(arg1);
        return iA1;
    }

    /** getBackpressureMonitor()Lio/sentry/backpressure/b; */
    public static Object getBackpressureMonitor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).backpressureMonitor;
        return o0;
    }

    /** getBeforeBreadcrumb()Lio/sentry/q2$a; */
    public static Object getBeforeBreadcrumb(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getBeforeEmitMetricCallback()Lio/sentry/q2$b; */
    public static Object getBeforeEmitMetricCallback(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getBeforeEnvelopeCallback()Lio/sentry/q2$c; */
    public static Object getBeforeEnvelopeCallback(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).beforeEnvelopeCallback;
        return o0;
    }

    /** getBeforeSend()Lio/sentry/q2$d; */
    public static Object getBeforeSend(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).beforeSend;
        return o0;
    }

    /** getBeforeSendReplay()Lio/sentry/q2$e; */
    public static Object getBeforeSendReplay(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getBeforeSendTransaction()Lio/sentry/q2$f; */
    public static Object getBeforeSendTransaction(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getBundleIds()Ljava/util/Set; */
    public static Object getBundleIds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).bundleIds;
        return o0;
    }

    /** getCacheDirPath()Ljava/lang/String; */
    public static Object getCacheDirPath(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) self).cacheDirPath;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    i0 = ((api.java.lang.String) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.io.sentry.SentryOptions) self).dsnHash;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.io.sentry.SentryOptions) self).cacheDirPath;
                    o2 = ((api.io.sentry.SentryOptions) self).dsnHash;
                    ((api.java.io.File) o0).$init$2(o1, o2);
                    o0 = ((api.java.io.File) o0).getAbsolutePath();
                    block = 6; continue;
                case 5:
                    o0 = ((api.io.sentry.SentryOptions) self).cacheDirPath;
                case 6:
                    return o0;
                case 7:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getCacheDirPathWithoutDsn()Ljava/lang/String; */
    public static Object getCacheDirPathWithoutDsn(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) self).cacheDirPath;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.lang.String) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.io.sentry.SentryOptions) self).cacheDirPath;
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getClientReportRecorder()Lio/sentry/clientreport/h; */
    public static Object getClientReportRecorder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).clientReportRecorder;
        return o0;
    }

    /** getConnectionStatusProvider()Lio/sentry/L; */
    public static Object getConnectionStatusProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).connectionStatusProvider;
        return o0;
    }

    /** getConnectionTimeoutMillis()I */
    public static int getConnectionTimeoutMillis(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).connectionTimeoutMillis;
        return i0;
    }

    /** getContextTags()Ljava/util/List; */
    public static Object getContextTags(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).contextTags;
        return o0;
    }

    /** getCron()Lio/sentry/q2$g; */
    public static Object getCron(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).cron;
        return o0;
    }

    /** getDateProvider()Lio/sentry/A1; */
    public static Object getDateProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).dateProvider;
        o0 = ((api.io.sentry.util.LazyEvaluator) o0).a();
        o0 = bridge.Runtime.cast(o0, api.io.sentry.SentryDateProvider.class);
        return o0;
    }

    /** getDebugMetaLoader()Lio/sentry/internal/debugmeta/a; */
    public static Object getDebugMetaLoader(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).debugMetaLoader;
        return o0;
    }

    /** getDiagnosticLevel()Lio/sentry/h2; */
    public static Object getDiagnosticLevel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).diagnosticLevel;
        return o0;
    }

    /** getDist()Ljava/lang/String; */
    public static Object getDist(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).dist;
        return o0;
    }

    /** getDistinctId()Ljava/lang/String; */
    public static Object getDistinctId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).distinctId;
        return o0;
    }

    /** getDsn()Ljava/lang/String; */
    public static Object getDsn(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).dsn;
        return o0;
    }

    /** getEnableTracing()Ljava/lang/Boolean; */
    public static Object getEnableTracing(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).enableTracing;
        return o0;
    }

    /** getEnvelopeDiskCache()Lio/sentry/cache/g; */
    public static Object getEnvelopeDiskCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).envelopeDiskCache;
        return o0;
    }

    /** getEnvelopeReader()Lio/sentry/M; */
    public static Object getEnvelopeReader(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).envelopeReader;
        o0 = ((api.io.sentry.util.LazyEvaluator) o0).a();
        o0 = bridge.Runtime.cast(o0, api.io.sentry.IEnvelopeReader.class);
        return o0;
    }

    /** getEnvironment()Ljava/lang/String; */
    public static Object getEnvironment(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) self).environment;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = "production";
                case 3:
                    return o0;
            }
        }
    }

    /** getEventProcessors()Ljava/util/List; */
    public static Object getEventProcessors(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).eventProcessors;
        return o0;
    }

    /** getExecutorService()Lio/sentry/Y; */
    public static Object getExecutorService(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).executorService;
        return o0;
    }

    /** getExperimental()Lio/sentry/z; */
    public static Object getExperimental(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).experimental;
        return o0;
    }

    /** getFlushTimeoutMillis()J */
    public static long getFlushTimeoutMillis(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.io.sentry.SentryOptions) self).flushTimeoutMillis;
        return l0;
    }

    /** getFullyDisplayedReporter()Lio/sentry/B; */
    public static Object getFullyDisplayedReporter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).fullyDisplayedReporter;
        return o0;
    }

    /** getGestureTargetLocators()Ljava/util/List; */
    public static Object getGestureTargetLocators(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).gestureTargetLocators;
        return o0;
    }

    /** getIdleTimeout()Ljava/lang/Long; */
    public static Object getIdleTimeout(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).idleTimeout;
        return o0;
    }

    /** getIgnoredCheckIns()Ljava/util/List; */
    public static Object getIgnoredCheckIns(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).ignoredCheckIns;
        return o0;
    }

    /** getIgnoredExceptionsForType()Ljava/util/Set; */
    public static Object getIgnoredExceptionsForType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).ignoredExceptionsForType;
        return o0;
    }

    /** getInAppExcludes()Ljava/util/List; */
    public static Object getInAppExcludes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).inAppExcludes;
        return o0;
    }

    /** getInAppIncludes()Ljava/util/List; */
    public static Object getInAppIncludes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).inAppIncludes;
        return o0;
    }

    /** getInstrumenter()Lio/sentry/e0; */
    public static Object getInstrumenter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).instrumenter;
        return o0;
    }

    /** getIntegrations()Ljava/util/List; */
    public static Object getIntegrations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).integrations;
        return o0;
    }

    /** getLogger()Lio/sentry/ILogger; */
    public static Object getLogger(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).logger;
        return o0;
    }

    /** getMainThreadChecker()Lio/sentry/util/thread/a; */
    public static Object getMainThreadChecker(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).mainThreadChecker;
        return o0;
    }

    /** getMaxAttachmentSize()J */
    public static long getMaxAttachmentSize(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.io.sentry.SentryOptions) self).maxAttachmentSize;
        return l0;
    }

    /** getMaxBreadcrumbs()I */
    public static int getMaxBreadcrumbs(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).maxBreadcrumbs;
        return i0;
    }

    /** getMaxCacheItems()I */
    public static int getMaxCacheItems(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).maxCacheItems;
        return i0;
    }

    /** getMaxDepth()I */
    public static int getMaxDepth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).maxDepth;
        return i0;
    }

    /** getMaxQueueSize()I */
    public static int getMaxQueueSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).maxQueueSize;
        return i0;
    }

    /** getMaxRequestBodySize()Lio/sentry/q2$j; */
    public static Object getMaxRequestBodySize(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).maxRequestBodySize;
        return o0;
    }

    /** getMaxSpans()I */
    public static int getMaxSpans(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).maxSpans;
        return i0;
    }

    /** getMaxTraceFileSize()J */
    public static long getMaxTraceFileSize(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.io.sentry.SentryOptions) self).maxTraceFileSize;
        return l0;
    }

    /** getModulesLoader()Lio/sentry/internal/modules/b; */
    public static Object getModulesLoader(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).modulesLoader;
        return o0;
    }

    /** getOptionsObservers()Ljava/util/List; */
    public static Object getOptionsObservers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).optionsObservers;
        return o0;
    }

    /** getOutboxPath()Ljava/lang/String; */
    public static Object getOutboxPath(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) self).getCacheDirPath();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = api.java.io.File.$allocate();
                    o2 = "outbox";
                    ((api.java.io.File) o1).$init$2(o0, o2);
                    o0 = ((api.java.io.File) o1).getAbsolutePath();
                    return o0;
            }
        }
    }

    /** getPerformanceCollectors()Ljava/util/List; */
    public static Object getPerformanceCollectors(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).performanceCollectors;
        return o0;
    }

    /** getProfilesSampleRate()Ljava/lang/Double; */
    public static Object getProfilesSampleRate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).profilesSampleRate;
        return o0;
    }

    /** getProfilesSampler()Lio/sentry/q2$h; */
    public static Object getProfilesSampler(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getProfilingTracesDirPath()Ljava/lang/String; */
    public static Object getProfilingTracesDirPath(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) self).getCacheDirPath();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = api.java.io.File.$allocate();
                    o2 = "profiling_traces";
                    ((api.java.io.File) o1).$init$2(o0, o2);
                    o0 = ((api.java.io.File) o1).getAbsolutePath();
                    return o0;
            }
        }
    }

    /** getProfilingTracesHz()I */
    public static int getProfilingTracesHz(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).profilingTracesHz;
        return i0;
    }

    /** getProguardUuid()Ljava/lang/String; */
    public static Object getProguardUuid(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).proguardUuid;
        return o0;
    }

    /** getProxy()Lio/sentry/q2$i; */
    public static Object getProxy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).proxy;
        return o0;
    }

    /** getReadTimeoutMillis()I */
    public static int getReadTimeoutMillis(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).readTimeoutMillis;
        return i0;
    }

    /** getRelease()Ljava/lang/String; */
    public static Object getRelease(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).release;
        return o0;
    }

    /** getReplayController()Lio/sentry/Z0; */
    public static Object getReplayController(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).replayController;
        return o0;
    }

    /** getSampleRate()Ljava/lang/Double; */
    public static Object getSampleRate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).sampleRate;
        return o0;
    }

    /** getScopeObservers()Ljava/util/List; */
    public static Object getScopeObservers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).observers;
        return o0;
    }

    /** getSdkVersion()Lio/sentry/protocol/p; */
    public static Object getSdkVersion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).sdkVersion;
        return o0;
    }

    /** getSentryClientName()Ljava/lang/String; */
    public static Object getSentryClientName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).sentryClientName;
        return o0;
    }

    /** getSerializer()Lio/sentry/Z; */
    public static Object getSerializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).serializer;
        o0 = ((api.io.sentry.util.LazyEvaluator) o0).a();
        o0 = bridge.Runtime.cast(o0, api.io.sentry.ISerializer.class);
        return o0;
    }

    /** getServerName()Ljava/lang/String; */
    public static Object getServerName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).serverName;
        return o0;
    }

    /** getSessionFlushTimeoutMillis()J */
    public static long getSessionFlushTimeoutMillis(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.io.sentry.SentryOptions) self).sessionFlushTimeoutMillis;
        return l0;
    }

    /** getSessionTrackingIntervalMillis()J */
    public static long getSessionTrackingIntervalMillis(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.io.sentry.SentryOptions) self).sessionTrackingIntervalMillis;
        return l0;
    }

    /** getShutdownTimeout()J */
    public static long getShutdownTimeout(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.io.sentry.SentryOptions) self).shutdownTimeoutMillis;
        return l0;
    }

    /** getShutdownTimeoutMillis()J */
    public static long getShutdownTimeoutMillis(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.io.sentry.SentryOptions) self).shutdownTimeoutMillis;
        return l0;
    }

    /** getSpotlightConnectionUrl()Ljava/lang/String; */
    public static Object getSpotlightConnectionUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).spotlightConnectionUrl;
        return o0;
    }

    /** getSslSocketFactory()Ljavax/net/ssl/SSLSocketFactory; */
    public static Object getSslSocketFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).sslSocketFactory;
        return o0;
    }

    /** getTags()Ljava/util/Map; */
    public static Object getTags(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).tags;
        return o0;
    }

    /** getTracePropagationTargets()Ljava/util/List; */
    public static Object getTracePropagationTargets(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) self).tracePropagationTargets;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.SentryOptions) self).defaultTracePropagationTargets;
                case 2:
                    return o0;
            }
        }
    }

    /** getTracesSampleRate()Ljava/lang/Double; */
    public static Object getTracesSampleRate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).tracesSampleRate;
        return o0;
    }

    /** getTracesSampler()Lio/sentry/q2$k; */
    public static Object getTracesSampler(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getTracingOrigins()Ljava/util/List; */
    public static Object getTracingOrigins(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).getTracePropagationTargets();
        return o0;
    }

    /** getTransactionPerformanceCollector()Lio/sentry/b3; */
    public static Object getTransactionPerformanceCollector(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).transactionPerformanceCollector;
        return o0;
    }

    /** getTransactionProfiler()Lio/sentry/c0; */
    public static Object getTransactionProfiler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).transactionProfiler;
        return o0;
    }

    /** getTransportFactory()Lio/sentry/d0; */
    public static Object getTransportFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).transportFactory;
        return o0;
    }

    /** getTransportGate()Lio/sentry/transport/r; */
    public static Object getTransportGate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).transportGate;
        return o0;
    }

    /** getViewHierarchyExporters()Ljava/util/List; */
    public static Object getViewHierarchyExporters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).viewHierarchyExporters;
        return o0;
    }

    /** isAttachServerName()Z */
    public static int isAttachServerName(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).attachServerName;
        return i0;
    }

    /** isAttachStacktrace()Z */
    public static int isAttachStacktrace(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).attachStacktrace;
        return i0;
    }

    /** isAttachThreads()Z */
    public static int isAttachThreads(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).attachThreads;
        return i0;
    }

    /** isDebug()Z */
    public static int isDebug(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).debug;
        return i0;
    }

    /** isEnableAppStartProfiling()Z */
    public static int isEnableAppStartProfiling(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.SentryOptions) self).isProfilingEnabled();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.io.sentry.SentryOptions) self).enableAppStartProfiling;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isEnableAutoSessionTracking()Z */
    public static int isEnableAutoSessionTracking(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).enableAutoSessionTracking;
        return i0;
    }

    /** isEnableBackpressureHandling()Z */
    public static int isEnableBackpressureHandling(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).enableBackpressureHandling;
        return i0;
    }

    /** isEnableDeduplication()Z */
    public static int isEnableDeduplication(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).enableDeduplication;
        return i0;
    }

    /** isEnableDefaultTagsForMetrics()Z */
    public static int isEnableDefaultTagsForMetrics(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.SentryOptions) self).isEnableMetrics();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.io.sentry.SentryOptions) self).enableDefaultTagsForMetrics;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isEnableExternalConfiguration()Z */
    public static int isEnableExternalConfiguration(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).enableExternalConfiguration;
        return i0;
    }

    /** isEnableMetrics()Z */
    public static int isEnableMetrics(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).enableMetrics;
        return i0;
    }

    /** isEnablePrettySerializationOutput()Z */
    public static int isEnablePrettySerializationOutput(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).enablePrettySerializationOutput;
        return i0;
    }

    /** isEnableScopePersistence()Z */
    public static int isEnableScopePersistence(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).enableScopePersistence;
        return i0;
    }

    /** isEnableScreenTracking()Z */
    public static int isEnableScreenTracking(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).enableScreenTracking;
        return i0;
    }

    /** isEnableShutdownHook()Z */
    public static int isEnableShutdownHook(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).enableShutdownHook;
        return i0;
    }

    /** isEnableSpanLocalMetricAggregation()Z */
    public static int isEnableSpanLocalMetricAggregation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.SentryOptions) self).isEnableMetrics();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.io.sentry.SentryOptions) self).enableSpanLocalMetricAggregation;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isEnableSpotlight()Z */
    public static int isEnableSpotlight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).enableSpotlight;
        return i0;
    }

    /** isEnableTimeToFullDisplayTracing()Z */
    public static int isEnableTimeToFullDisplayTracing(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).enableTimeToFullDisplayTracing;
        return i0;
    }

    /** isEnableUncaughtExceptionHandler()Z */
    public static int isEnableUncaughtExceptionHandler(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).enableUncaughtExceptionHandler;
        return i0;
    }

    /** isEnableUserInteractionBreadcrumbs()Z */
    public static int isEnableUserInteractionBreadcrumbs(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).enableUserInteractionBreadcrumbs;
        return i0;
    }

    /** isEnableUserInteractionTracing()Z */
    public static int isEnableUserInteractionTracing(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).enableUserInteractionTracing;
        return i0;
    }

    /** isEnabled()Z */
    public static int isEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).enabled;
        return i0;
    }

    /** isPrintUncaughtStackTrace()Z */
    public static int isPrintUncaughtStackTrace(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).printUncaughtStackTrace;
        return i0;
    }

    /** isProfilingEnabled()Z */
    public static int isProfilingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) self).getProfilesSampleRate();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.io.sentry.SentryOptions) self).getProfilesSampleRate();
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Double) o0).doubleValue());
                    l2 = 0L;
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    ((api.io.sentry.SentryOptions) self).getProfilesSampler();
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** isSendClientReports()Z */
    public static int isSendClientReports(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).sendClientReports;
        return i0;
    }

    /** isSendDefaultPii()Z */
    public static int isSendDefaultPii(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).sendDefaultPii;
        return i0;
    }

    /** isSendModules()Z */
    public static int isSendModules(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).sendModules;
        return i0;
    }

    /** isTraceOptionsRequests()Z */
    public static int isTraceOptionsRequests(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).traceOptionsRequests;
        return i0;
    }

    /** isTraceSampling()Z */
    public static int isTraceSampling(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryOptions) self).traceSampling;
        return i0;
    }

    /** isTracingEnabled()Z */
    public static int isTracingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) self).enableTracing;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    return i0;
                case 2:
                    o0 = ((api.io.sentry.SentryOptions) self).getTracesSampleRate();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    ((api.io.sentry.SentryOptions) self).getTracesSampler();
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** loadLazyFields()V */
    public static void loadLazyFields(Object self) throws Throwable {
        ((api.io.sentry.SentryOptions) self).getSerializer();
        ((api.io.sentry.SentryOptions) self).retrieveParsedDsn();
        ((api.io.sentry.SentryOptions) self).getEnvelopeReader();
        ((api.io.sentry.SentryOptions) self).getDateProvider();
        return;
    }

    /** merge(Lio/sentry/A;)V */
    public static void merge(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).m();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).m();
                    ((api.io.sentry.SentryOptions) self).setDsn(o0);
                case 2:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).q();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).q();
                    ((api.io.sentry.SentryOptions) self).setEnvironment(o0);
                case 4:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).A();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).A();
                    ((api.io.sentry.SentryOptions) self).setRelease(o0);
                case 6:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).l();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).l();
                    ((api.io.sentry.SentryOptions) self).setDist(o0);
                case 8:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).C();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).C();
                    ((api.io.sentry.SentryOptions) self).setServerName(o0);
                case 10:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).z();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).z();
                    ((api.io.sentry.SentryOptions) self).setProxy(o0);
                case 12:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).p();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).p();
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.io.sentry.SentryOptions) self).setEnableUncaughtExceptionHandler(i0);
                case 14:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).w();
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).w();
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.io.sentry.SentryOptions) self).setPrintUncaughtStackTrace(i0);
                case 16:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).o();
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).o();
                    ((api.io.sentry.SentryOptions) self).setEnableTracing(o0);
                case 18:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).F();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).F();
                    ((api.io.sentry.SentryOptions) self).setTracesSampleRate(o0);
                case 20:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).x();
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).x();
                    ((api.io.sentry.SentryOptions) self).setProfilesSampleRate(o0);
                case 22:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).k();
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).k();
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.io.sentry.SentryOptions) self).setDebug(i0);
                case 24:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).n();
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).n();
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.io.sentry.SentryOptions) self).setEnableDeduplication(i0);
                case 26:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).B();
                    if (o0 == null) { block = 28; continue; }
                case 27:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).B();
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.io.sentry.SentryOptions) self).setSendClientReports(i0);
                case 28:
                    o0 = api.java.util.HashMap.$allocate();
                    o1 = ((api.io.sentry.ExternalOptions) arg1).D();
                    ((api.java.util.HashMap) o0).$init(o1);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 29:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 31; continue; }
                case 30:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.io.sentry.SentryOptions) self).tags;
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 29; continue;
                case 31:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.io.sentry.ExternalOptions) arg1).v();
                    ((api.java.util.ArrayList) o0).$init(o1);
                    o0 = ((api.java.util.List) o0).iterator();
                case 32:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 34; continue; }
                case 33:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.io.sentry.SentryOptions) self).addInAppInclude(o1);
                    block = 32; continue;
                case 34:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.io.sentry.ExternalOptions) arg1).u();
                    ((api.java.util.ArrayList) o0).$init(o1);
                    o0 = ((api.java.util.List) o0).iterator();
                case 35:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 37; continue; }
                case 36:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.io.sentry.SentryOptions) self).addInAppExclude(o1);
                    block = 35; continue;
                case 37:
                    o0 = api.java.util.HashSet.$allocate();
                    o1 = ((api.io.sentry.ExternalOptions) arg1).t();
                    ((api.java.util.HashSet) o0).$init(o1);
                    o0 = ((api.java.util.HashSet) o0).iterator();
                case 38:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 40; continue; }
                case 39:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Class.class);
                    ((api.io.sentry.SentryOptions) self).addIgnoredExceptionForType(o1);
                    block = 38; continue;
                case 40:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).E();
                    if (o0 == null) { block = 42; continue; }
                case 41:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.io.sentry.ExternalOptions) arg1).E();
                    ((api.java.util.ArrayList) o0).$init(o1);
                    ((api.io.sentry.SentryOptions) self).setTracePropagationTargets(o0);
                case 42:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.io.sentry.ExternalOptions) arg1).i();
                    ((api.java.util.ArrayList) o0).$init(o1);
                    o0 = ((api.java.util.List) o0).iterator();
                case 43:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 45; continue; }
                case 44:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.io.sentry.SentryOptions) self).addContextTag(o1);
                    block = 43; continue;
                case 45:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).y();
                    if (o0 == null) { block = 47; continue; }
                case 46:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).y();
                    ((api.io.sentry.SentryOptions) self).setProguardUuid(o0);
                case 47:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).r();
                    if (o0 == null) { block = 49; continue; }
                case 48:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).r();
                    ((api.io.sentry.SentryOptions) self).setIdleTimeout(o0);
                case 49:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).h();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 50:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 52; continue; }
                case 51:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.io.sentry.SentryOptions) self).addBundleId(o1);
                    block = 50; continue;
                case 52:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).I();
                    if (o0 == null) { block = 54; continue; }
                case 53:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).I();
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.io.sentry.SentryOptions) self).setEnabled(i0);
                case 54:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).H();
                    if (o0 == null) { block = 56; continue; }
                case 55:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).H();
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.io.sentry.SentryOptions) self).setEnablePrettySerializationOutput(i0);
                case 56:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).J();
                    if (o0 == null) { block = 58; continue; }
                case 57:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).J();
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.io.sentry.SentryOptions) self).setSendModules(i0);
                case 58:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).s();
                    if (o0 == null) { block = 60; continue; }
                case 59:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.io.sentry.ExternalOptions) arg1).s();
                    ((api.java.util.ArrayList) o0).$init(o1);
                    ((api.io.sentry.SentryOptions) self).setIgnoredCheckIns(o0);
                case 60:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).G();
                    if (o0 == null) { block = 62; continue; }
                case 61:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).G();
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.io.sentry.SentryOptions) self).setEnableBackpressureHandling(i0);
                case 62:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).j();
                    if (o0 == null) { block = 75; continue; }
                case 63:
                    o0 = ((api.io.sentry.SentryOptions) self).getCron();
                    if (o0 != null) { block = 65; continue; }
                case 64:
                    arg1 = ((api.io.sentry.ExternalOptions) arg1).j();
                    ((api.io.sentry.SentryOptions) self).setCron(arg1);
                    block = 75; continue;
                case 65:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).j();
                    o0 = ((api.io.sentry.SentryOptions$g) o0).a();
                    if (o0 == null) { block = 67; continue; }
                case 66:
                    o0 = ((api.io.sentry.SentryOptions) self).getCron();
                    o1 = ((api.io.sentry.ExternalOptions) arg1).j();
                    o1 = ((api.io.sentry.SentryOptions$g) o1).a();
                    ((api.io.sentry.SentryOptions$g) o0).f(o1);
                case 67:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).j();
                    o0 = ((api.io.sentry.SentryOptions$g) o0).c();
                    if (o0 == null) { block = 69; continue; }
                case 68:
                    o0 = ((api.io.sentry.SentryOptions) self).getCron();
                    o1 = ((api.io.sentry.ExternalOptions) arg1).j();
                    o1 = ((api.io.sentry.SentryOptions$g) o1).c();
                    ((api.io.sentry.SentryOptions$g) o0).h(o1);
                case 69:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).j();
                    o0 = ((api.io.sentry.SentryOptions$g) o0).e();
                    if (o0 == null) { block = 71; continue; }
                case 70:
                    o0 = ((api.io.sentry.SentryOptions) self).getCron();
                    o1 = ((api.io.sentry.ExternalOptions) arg1).j();
                    o1 = ((api.io.sentry.SentryOptions$g) o1).e();
                    ((api.io.sentry.SentryOptions$g) o0).j(o1);
                case 71:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).j();
                    o0 = ((api.io.sentry.SentryOptions$g) o0).b();
                    if (o0 == null) { block = 73; continue; }
                case 72:
                    o0 = ((api.io.sentry.SentryOptions) self).getCron();
                    o1 = ((api.io.sentry.ExternalOptions) arg1).j();
                    o1 = ((api.io.sentry.SentryOptions$g) o1).b();
                    ((api.io.sentry.SentryOptions$g) o0).g(o1);
                case 73:
                    o0 = ((api.io.sentry.ExternalOptions) arg1).j();
                    o0 = ((api.io.sentry.SentryOptions$g) o0).d();
                    if (o0 == null) { block = 75; continue; }
                case 74:
                    o0 = ((api.io.sentry.SentryOptions) self).getCron();
                    arg1 = ((api.io.sentry.ExternalOptions) arg1).j();
                    arg1 = ((api.io.sentry.SentryOptions$g) arg1).d();
                    ((api.io.sentry.SentryOptions$g) o0).i(arg1);
                case 75:
                    return;
            }
        }
    }

    /** retrieveParsedDsn()Lio/sentry/r; */
    public static Object retrieveParsedDsn(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).parsedDsn;
        o0 = ((api.io.sentry.util.LazyEvaluator) o0).a();
        o0 = bridge.Runtime.cast(o0, api.io.sentry.Dsn.class);
        return o0;
    }

    /** setAttachServerName(Z)V */
    public static void setAttachServerName(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).attachServerName = arg1;
        return;
    }

    /** setAttachStacktrace(Z)V */
    public static void setAttachStacktrace(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).attachStacktrace = arg1;
        return;
    }

    /** setAttachThreads(Z)V */
    public static void setAttachThreads(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).attachThreads = arg1;
        return;
    }

    /** setBackpressureMonitor(Lio/sentry/backpressure/b;)V */
    public static void setBackpressureMonitor(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).backpressureMonitor = arg1;
        return;
    }

    /** setBeforeBreadcrumb(Lio/sentry/q2$a;)V */
    public static void setBeforeBreadcrumb(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setBeforeEmitMetricCallback(Lio/sentry/q2$b;)V */
    public static void setBeforeEmitMetricCallback(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setBeforeEnvelopeCallback(Lio/sentry/q2$c;)V */
    public static void setBeforeEnvelopeCallback(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).beforeEnvelopeCallback = arg1;
        return;
    }

    /** setBeforeSend(Lio/sentry/q2$d;)V */
    public static void setBeforeSend(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).beforeSend = arg1;
        return;
    }

    /** setBeforeSendReplay(Lio/sentry/q2$e;)V */
    public static void setBeforeSendReplay(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setBeforeSendTransaction(Lio/sentry/q2$f;)V */
    public static void setBeforeSendTransaction(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setCacheDirPath(Ljava/lang/String;)V */
    public static void setCacheDirPath(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).cacheDirPath = arg1;
        return;
    }

    /** setConnectionStatusProvider(Lio/sentry/L;)V */
    public static void setConnectionStatusProvider(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).connectionStatusProvider = arg1;
        return;
    }

    /** setConnectionTimeoutMillis(I)V */
    public static void setConnectionTimeoutMillis(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).connectionTimeoutMillis = arg1;
        return;
    }

    /** setCron(Lio/sentry/q2$g;)V */
    public static void setCron(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).cron = arg1;
        return;
    }

    /** setDateProvider(Lio/sentry/A1;)V */
    public static void setDateProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).dateProvider;
        ((api.io.sentry.util.LazyEvaluator) o0).c(arg1);
        return;
    }

    /** setDebug(Z)V */
    public static void setDebug(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).debug = arg1;
        return;
    }

    /** setDebugMetaLoader(Lio/sentry/internal/debugmeta/a;)V */
    public static void setDebugMetaLoader(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = api.io.sentry.internal.debugmeta.NoOpDebugMetaLoader.b();
                case 3:
                    ((api.io.sentry.SentryOptions) self).debugMetaLoader = arg1;
                    return;
            }
        }
    }

    /** setDiagnosticLevel(Lio/sentry/h2;)V */
    public static void setDiagnosticLevel(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = api.io.sentry.SentryOptions.DEFAULT_DIAGNOSTIC_LEVEL;
                case 3:
                    ((api.io.sentry.SentryOptions) self).diagnosticLevel = arg1;
                    return;
            }
        }
    }

    /** setDist(Ljava/lang/String;)V */
    public static void setDist(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).dist = arg1;
        return;
    }

    /** setDistinctId(Ljava/lang/String;)V */
    public static void setDistinctId(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).distinctId = arg1;
        return;
    }

    /** setDsn(Ljava/lang/String;)V */
    public static void setDsn(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.io.sentry.SentryOptions) self).dsn = arg1;
        arg1 = ((api.io.sentry.SentryOptions) self).parsedDsn;
        ((api.io.sentry.util.LazyEvaluator) arg1).b();
        arg1 = ((api.io.sentry.SentryOptions) self).dsn;
        o0 = ((api.io.sentry.SentryOptions) self).logger;
        arg1 = api.io.sentry.util.StringUtils.b(arg1, o0);
        ((api.io.sentry.SentryOptions) self).dsnHash = arg1;
        return;
    }

    /** setEnableAppStartProfiling(Z)V */
    public static void setEnableAppStartProfiling(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).enableAppStartProfiling = arg1;
        return;
    }

    /** setEnableAutoSessionTracking(Z)V */
    public static void setEnableAutoSessionTracking(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).enableAutoSessionTracking = arg1;
        return;
    }

    /** setEnableBackpressureHandling(Z)V */
    public static void setEnableBackpressureHandling(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).enableBackpressureHandling = arg1;
        return;
    }

    /** setEnableDeduplication(Z)V */
    public static void setEnableDeduplication(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).enableDeduplication = arg1;
        return;
    }

    /** setEnableDefaultTagsForMetrics(Z)V */
    public static void setEnableDefaultTagsForMetrics(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).enableDefaultTagsForMetrics = arg1;
        return;
    }

    /** setEnableExternalConfiguration(Z)V */
    public static void setEnableExternalConfiguration(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).enableExternalConfiguration = arg1;
        return;
    }

    /** setEnableMetrics(Z)V */
    public static void setEnableMetrics(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).enableMetrics = arg1;
        return;
    }

    /** setEnablePrettySerializationOutput(Z)V */
    public static void setEnablePrettySerializationOutput(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).enablePrettySerializationOutput = arg1;
        return;
    }

    /** setEnableScopePersistence(Z)V */
    public static void setEnableScopePersistence(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).enableScopePersistence = arg1;
        return;
    }

    /** setEnableScreenTracking(Z)V */
    public static void setEnableScreenTracking(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).enableScreenTracking = arg1;
        return;
    }

    /** setEnableShutdownHook(Z)V */
    public static void setEnableShutdownHook(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).enableShutdownHook = arg1;
        return;
    }

    /** setEnableSpanLocalMetricAggregation(Z)V */
    public static void setEnableSpanLocalMetricAggregation(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).enableSpanLocalMetricAggregation = arg1;
        return;
    }

    /** setEnableSpotlight(Z)V */
    public static void setEnableSpotlight(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).enableSpotlight = arg1;
        return;
    }

    /** setEnableTimeToFullDisplayTracing(Z)V */
    public static void setEnableTimeToFullDisplayTracing(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).enableTimeToFullDisplayTracing = arg1;
        return;
    }

    /** setEnableTracing(Ljava/lang/Boolean;)V */
    public static void setEnableTracing(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).enableTracing = arg1;
        return;
    }

    /** setEnableUncaughtExceptionHandler(Z)V */
    public static void setEnableUncaughtExceptionHandler(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).enableUncaughtExceptionHandler = arg1;
        return;
    }

    /** setEnableUserInteractionBreadcrumbs(Z)V */
    public static void setEnableUserInteractionBreadcrumbs(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).enableUserInteractionBreadcrumbs = arg1;
        return;
    }

    /** setEnableUserInteractionTracing(Z)V */
    public static void setEnableUserInteractionTracing(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).enableUserInteractionTracing = arg1;
        return;
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).enabled = arg1;
        return;
    }

    /** setEnvelopeDiskCache(Lio/sentry/cache/g;)V */
    public static void setEnvelopeDiskCache(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = api.io.sentry.transport.NoOpEnvelopeCache.a();
                case 3:
                    ((api.io.sentry.SentryOptions) self).envelopeDiskCache = arg1;
                    return;
            }
        }
    }

    /** setEnvelopeReader(Lio/sentry/M;)V */
    public static void setEnvelopeReader(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) self).envelopeReader;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = api.io.sentry.NoOpEnvelopeReader.b();
                case 3:
                    ((api.io.sentry.util.LazyEvaluator) o0).c(arg1);
                    return;
            }
        }
    }

    /** setEnvironment(Ljava/lang/String;)V */
    public static void setEnvironment(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).environment = arg1;
        return;
    }

    /** setExecutorService(Lio/sentry/Y;)V */
    public static void setExecutorService(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.SentryOptions) self).executorService = arg1;
                case 2:
                    return;
            }
        }
    }

    /** setFlushTimeoutMillis(J)V */
    public static void setFlushTimeoutMillis(Object self, long arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).flushTimeoutMillis = arg1;
        return;
    }

    /** setFullyDisplayedReporter(Lio/sentry/B;)V */
    public static void setFullyDisplayedReporter(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).fullyDisplayedReporter = arg1;
        return;
    }

    /** setGestureTargetLocators(Ljava/util/List;)V */
    public static void setGestureTargetLocators(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).gestureTargetLocators;
        ((api.java.util.List) o0).clear();
        o0 = ((api.io.sentry.SentryOptions) self).gestureTargetLocators;
        ((api.java.util.List) o0).addAll(arg1);
        return;
    }

    /** setIdleTimeout(Ljava/lang/Long;)V */
    public static void setIdleTimeout(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).idleTimeout = arg1;
        return;
    }

    /** setIgnoredCheckIns(Ljava/util/List;)V */
    public static void setIgnoredCheckIns(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.io.sentry.SentryOptions) self).ignoredCheckIns = arg1;
                    block = 7; continue;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i2 = ((api.java.lang.String) o1).isEmpty();
                    if (i2 != 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.List) o0).add(o1);
                    block = 3; continue;
                case 6:
                    ((api.io.sentry.SentryOptions) self).ignoredCheckIns = o0;
                case 7:
                    return;
            }
        }
    }

    /** setInstrumenter(Lio/sentry/e0;)V */
    public static void setInstrumenter(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).instrumenter = arg1;
        return;
    }

    /** setLogger(Lio/sentry/ILogger;)V */
    public static void setLogger(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.io.sentry.NoOpLogger.e();
                    block = 3; continue;
                case 2:
                    o0 = api.io.sentry.DiagnosticLogger.$allocate();
                    ((api.io.sentry.DiagnosticLogger) o0).$init(self, arg1);
                    arg1 = o0;
                case 3:
                    ((api.io.sentry.SentryOptions) self).logger = arg1;
                    return;
            }
        }
    }

    /** setMainThreadChecker(Lio/sentry/util/thread/a;)V */
    public static void setMainThreadChecker(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).mainThreadChecker = arg1;
        return;
    }

    /** setMaxAttachmentSize(J)V */
    public static void setMaxAttachmentSize(Object self, long arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).maxAttachmentSize = arg1;
        return;
    }

    /** setMaxBreadcrumbs(I)V */
    public static void setMaxBreadcrumbs(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).maxBreadcrumbs = arg1;
        return;
    }

    /** setMaxCacheItems(I)V */
    public static void setMaxCacheItems(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).maxCacheItems = arg1;
        return;
    }

    /** setMaxDepth(I)V */
    public static void setMaxDepth(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).maxDepth = arg1;
        return;
    }

    /** setMaxQueueSize(I)V */
    public static void setMaxQueueSize(Object self, int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 <= 0) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.SentryOptions) self).maxQueueSize = arg1;
                case 2:
                    return;
            }
        }
    }

    /** setMaxRequestBodySize(Lio/sentry/q2$j;)V */
    public static void setMaxRequestBodySize(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).maxRequestBodySize = arg1;
        return;
    }

    /** setMaxSpans(I)V */
    public static void setMaxSpans(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).maxSpans = arg1;
        return;
    }

    /** setMaxTraceFileSize(J)V */
    public static void setMaxTraceFileSize(Object self, long arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).maxTraceFileSize = arg1;
        return;
    }

    /** setModulesLoader(Lio/sentry/internal/modules/b;)V */
    public static void setModulesLoader(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = api.io.sentry.internal.modules.NoOpModulesLoader.b();
                case 3:
                    ((api.io.sentry.SentryOptions) self).modulesLoader = arg1;
                    return;
            }
        }
    }

    /** setPrintUncaughtStackTrace(Z)V */
    public static void setPrintUncaughtStackTrace(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).printUncaughtStackTrace = arg1;
        return;
    }

    /** setProfilesSampleRate(Ljava/lang/Double;)V */
    public static void setProfilesSampleRate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.io.sentry.util.SampleRateUtils.a(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.SentryOptions) self).profilesSampleRate = arg1;
                    return;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The value ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " is not valid. Use null to disable or values between 0.0 and 1.0.";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** setProfilesSampler(Lio/sentry/q2$h;)V */
    public static void setProfilesSampler(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setProfilingEnabled(Z)V */
    public static void setProfilingEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) self).getProfilesSampleRate();
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    l0 = 4607182418800017408L;
                    oA1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    ((api.io.sentry.SentryOptions) self).setProfilesSampleRate(oA1);
                case 5:
                    return;
            }
        }
    }

    /** setProfilingTracesHz(I)V */
    public static void setProfilingTracesHz(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).profilingTracesHz = arg1;
        return;
    }

    /** setProguardUuid(Ljava/lang/String;)V */
    public static void setProguardUuid(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).proguardUuid = arg1;
        return;
    }

    /** setProxy(Lio/sentry/q2$i;)V */
    public static void setProxy(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).proxy = arg1;
        return;
    }

    /** setReadTimeoutMillis(I)V */
    public static void setReadTimeoutMillis(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).readTimeoutMillis = arg1;
        return;
    }

    /** setRelease(Ljava/lang/String;)V */
    public static void setRelease(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).release = arg1;
        return;
    }

    /** setReplayController(Lio/sentry/Z0;)V */
    public static void setReplayController(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = api.io.sentry.NoOpReplayController.b();
                case 3:
                    ((api.io.sentry.SentryOptions) self).replayController = arg1;
                    return;
            }
        }
    }

    /** setSampleRate(Ljava/lang/Double;)V */
    public static void setSampleRate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.io.sentry.util.SampleRateUtils.c(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.SentryOptions) self).sampleRate = arg1;
                    return;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The value ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " is not valid. Use null to disable or values >= 0.0 and <= 1.0.";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** setSdkVersion(Lio/sentry/protocol/p;)V */
    public static void setSdkVersion(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).sdkVersion = arg1;
        return;
    }

    /** setSendClientReports(Z)V */
    public static void setSendClientReports(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.SentryOptions) self).sendClientReports = arg1;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.io.sentry.clientreport.ClientReportRecorder.$allocate();
                    ((api.io.sentry.clientreport.ClientReportRecorder) oA1).$init(self);
                    ((api.io.sentry.SentryOptions) self).clientReportRecorder = oA1;
                    block = 3; continue;
                case 2:
                    oA1 = api.io.sentry.clientreport.NoOpClientReportRecorder.$allocate();
                    ((api.io.sentry.clientreport.NoOpClientReportRecorder) oA1).$init();
                    ((api.io.sentry.SentryOptions) self).clientReportRecorder = oA1;
                case 3:
                    return;
            }
        }
    }

    /** setSendDefaultPii(Z)V */
    public static void setSendDefaultPii(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).sendDefaultPii = arg1;
        return;
    }

    /** setSendModules(Z)V */
    public static void setSendModules(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).sendModules = arg1;
        return;
    }

    /** setSentryClientName(Ljava/lang/String;)V */
    public static void setSentryClientName(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).sentryClientName = arg1;
        return;
    }

    /** setSerializer(Lio/sentry/Z;)V */
    public static void setSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) self).serializer;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = api.io.sentry.NoOpSerializer.g();
                case 3:
                    ((api.io.sentry.util.LazyEvaluator) o0).c(arg1);
                    return;
            }
        }
    }

    /** setServerName(Ljava/lang/String;)V */
    public static void setServerName(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).serverName = arg1;
        return;
    }

    /** setSessionFlushTimeoutMillis(J)V */
    public static void setSessionFlushTimeoutMillis(Object self, long arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).sessionFlushTimeoutMillis = arg1;
        return;
    }

    /** setSessionTrackingIntervalMillis(J)V */
    public static void setSessionTrackingIntervalMillis(Object self, long arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).sessionTrackingIntervalMillis = arg1;
        return;
    }

    /** setShutdownTimeout(J)V */
    public static void setShutdownTimeout(Object self, long arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).shutdownTimeoutMillis = arg1;
        return;
    }

    /** setShutdownTimeoutMillis(J)V */
    public static void setShutdownTimeoutMillis(Object self, long arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).shutdownTimeoutMillis = arg1;
        return;
    }

    /** setSpotlightConnectionUrl(Ljava/lang/String;)V */
    public static void setSpotlightConnectionUrl(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).spotlightConnectionUrl = arg1;
        return;
    }

    /** setSslSocketFactory(Ljavax/net/ssl/SSLSocketFactory;)V */
    public static void setSslSocketFactory(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).sslSocketFactory = arg1;
        return;
    }

    /** setTag(Ljava/lang/String;Ljava/lang/String;)V */
    public static void setTag(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).tags;
        ((api.java.util.Map) o0).put(arg1, arg2);
        return;
    }

    /** setTraceOptionsRequests(Z)V */
    public static void setTraceOptionsRequests(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).traceOptionsRequests = arg1;
        return;
    }

    /** setTracePropagationTargets(Ljava/util/List;)V */
    public static void setTracePropagationTargets(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.io.sentry.SentryOptions) self).tracePropagationTargets = arg1;
                    block = 7; continue;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    i2 = ((api.java.lang.String) o1).isEmpty();
                    if (i2 != 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.List) o0).add(o1);
                    block = 3; continue;
                case 6:
                    ((api.io.sentry.SentryOptions) self).tracePropagationTargets = o0;
                case 7:
                    return;
            }
        }
    }

    /** setTraceSampling(Z)V */
    public static void setTraceSampling(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).traceSampling = arg1;
        return;
    }

    /** setTracesSampleRate(Ljava/lang/Double;)V */
    public static void setTracesSampleRate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.io.sentry.util.SampleRateUtils.d(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.SentryOptions) self).tracesSampleRate = arg1;
                    return;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The value ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " is not valid. Use null to disable or values between 0.0 and 1.0.";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** setTracesSampler(Lio/sentry/q2$k;)V */
    public static void setTracesSampler(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setTracingOrigins(Ljava/util/List;)V */
    public static void setTracingOrigins(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).setTracePropagationTargets(arg1);
        return;
    }

    /** setTransactionPerformanceCollector(Lio/sentry/b3;)V */
    public static void setTransactionPerformanceCollector(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryOptions) self).transactionPerformanceCollector = arg1;
        return;
    }

    /** setTransactionProfiler(Lio/sentry/c0;)V */
    public static void setTransactionProfiler(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryOptions) self).transactionProfiler;
                    o1 = api.io.sentry.NoOpTransactionProfiler.c();
                    if (o0 != o1) { block = 3; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    ((api.io.sentry.SentryOptions) self).transactionProfiler = arg1;
                case 3:
                    return;
            }
        }
    }

    /** setTransportFactory(Lio/sentry/d0;)V */
    public static void setTransportFactory(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = api.io.sentry.NoOpTransportFactory.b();
                case 3:
                    ((api.io.sentry.SentryOptions) self).transportFactory = arg1;
                    return;
            }
        }
    }

    /** setTransportGate(Lio/sentry/transport/r;)V */
    public static void setTransportGate(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = api.io.sentry.transport.NoOpTransportGate.b();
                case 3:
                    ((api.io.sentry.SentryOptions) self).transportGate = arg1;
                    return;
            }
        }
    }

    /** setViewHierarchyExporters(Ljava/util/List;)V */
    public static void setViewHierarchyExporters(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryOptions) self).viewHierarchyExporters;
        ((api.java.util.List) o0).clear();
        o0 = ((api.io.sentry.SentryOptions) self).viewHierarchyExporters;
        ((api.java.util.List) o0).addAll(arg1);
        return;
    }
}
