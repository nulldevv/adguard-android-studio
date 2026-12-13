package io.sentry;

import io.sentry.backpressure.BackpressureMonitor;
import io.sentry.cache.EnvelopeCache;
import io.sentry.config.PropertiesProviderFactory;
import io.sentry.internal.debugmeta.NoOpDebugMetaLoader;
import io.sentry.internal.debugmeta.ResourcesDebugMetaLoader;
import io.sentry.internal.modules.CompositeModulesLoader;
import io.sentry.internal.modules.IModulesLoader;
import io.sentry.internal.modules.ManifestModulesLoader;
import io.sentry.internal.modules.NoOpModulesLoader;
import io.sentry.internal.modules.ResourcesModulesLoader;
import io.sentry.protocol.SentryId;
import io.sentry.transport.NoOpEnvelopeCache;
import io.sentry.util.DebugMetaPropertiesApplier;
import io.sentry.util.FileUtils;
import io.sentry.util.Platform;
import io.sentry.util.thread.MainThreadChecker;
import io.sentry.util.thread.NoOpMainThreadChecker;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.r1, reason: use source file name */
/* JADX INFO: compiled from: Sentry.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Sentry {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<IHub> f15831a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b */
    public static volatile IHub f15832b = NoOpHub.m18737a();

    /* JADX INFO: renamed from: c */
    public static volatile boolean f15833c = false;

    /* JADX INFO: renamed from: d */
    public static final Charset f15834d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: e */
    public static final long f15835e = System.currentTimeMillis();

    /* JADX INFO: renamed from: io.sentry.r1$a */
    /* JADX INFO: compiled from: Sentry.java */
    public interface a<T extends SentryOptions> {
        /* JADX INFO: renamed from: a */
        void mo16922a(T t9);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m18142A(SentryOptions sentryOptions) {
        for (IOptionsObserver iOptionsObserver : sentryOptions.getOptionsObservers()) {
            iOptionsObserver.mo16152i(sentryOptions.getRelease());
            iOptionsObserver.mo16151h(sentryOptions.getProguardUuid());
            iOptionsObserver.mo16148e(sentryOptions.getSdkVersion());
            iOptionsObserver.mo16149f(sentryOptions.getDist());
            iOptionsObserver.mo16147d(sentryOptions.getEnvironment());
            iOptionsObserver.mo16146c(sentryOptions.getTags());
            iOptionsObserver.mo16150g(sentryOptions.getExperimental().m18736a().m18340g());
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m18143B(final SentryOptions sentryOptions) {
        try {
            sentryOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.q1
                @Override // java.lang.Runnable
                public final void run() {
                    Sentry.m18142A(sentryOptions);
                }
            });
        } catch (Throwable th) {
            sentryOptions.getLogger().mo15856b(SentryLevel.DEBUG, "Failed to notify options observers.", th);
        }
    }

    /* JADX INFO: renamed from: C */
    public static TracesSamplingDecision m18144C(SentryOptions sentryOptions) {
        TransactionContext transactionContext = new TransactionContext("app.launch", "profile");
        transactionContext.m16387w(true);
        return new TracesSampler(sentryOptions).m16299b(new SamplingContext(transactionContext, null));
    }

    /* JADX INFO: renamed from: D */
    public static void m18145D() {
        m18162p().mo16031p();
    }

    /* JADX INFO: renamed from: E */
    public static ITransaction m18146E(TransactionContext transactionContext, TransactionOptions transactionOptions) {
        return m18162p().mo16032q(transactionContext, transactionOptions);
    }

    /* JADX INFO: renamed from: e */
    public static void m18151e(Breadcrumb breadcrumb) {
        m18162p().mo16028l(breadcrumb);
    }

    /* JADX INFO: renamed from: f */
    public static void m18152f(Breadcrumb breadcrumb, Hint hint) {
        m18162p().mo16024h(breadcrumb, hint);
    }

    /* JADX INFO: renamed from: g */
    public static <T extends SentryOptions> void m18153g(a<T> aVar, T t9) {
        try {
            aVar.mo16922a(t9);
        } catch (Throwable th) {
            t9.getLogger().mo15856b(SentryLevel.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", th);
        }
    }

    /* JADX INFO: renamed from: h */
    public static SentryId m18154h(SentryEvent sentryEvent, Hint hint) {
        return m18162p().mo16039z(sentryEvent, hint);
    }

    /* JADX INFO: renamed from: i */
    public static SentryId m18155i(Throwable th) {
        return m18162p().m16138w(th);
    }

    /* JADX INFO: renamed from: j */
    public static SentryId m18156j(Throwable th, Hint hint) {
        return m18162p().mo16037x(th, hint);
    }

    /* JADX INFO: renamed from: k */
    public static synchronized void m18157k() {
        IHub iHubM18162p = m18162p();
        f15832b = NoOpHub.m18737a();
        f15831a.remove();
        iHubM18162p.mo16020b(false);
    }

    /* JADX INFO: renamed from: l */
    public static void m18158l(ScopeCallback scopeCallback) {
        m18162p().mo16033s(scopeCallback);
    }

    /* JADX INFO: renamed from: m */
    public static void m18159m() {
        m18162p().mo16030n();
    }

    /* JADX INFO: renamed from: n */
    public static void m18160n(SentryOptions sentryOptions, IHub iHub) {
        try {
            sentryOptions.getExecutorService().submit(new PreviousSessionFinalizer(sentryOptions, iHub));
        } catch (Throwable th) {
            sentryOptions.getLogger().mo15856b(SentryLevel.DEBUG, "Failed to finalize previous session.", th);
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m18161o(long j9) {
        m18162p().mo16023g(j9);
    }

    /* JADX INFO: renamed from: p */
    public static IHub m18162p() {
        if (f15833c) {
            return f15832b;
        }
        ThreadLocal<IHub> threadLocal = f15831a;
        IHub iHub = threadLocal.get();
        if (iHub != null && !(iHub instanceof NoOpHub)) {
            return iHub;
        }
        IHub iHubMo16026j = f15832b.clone();
        threadLocal.set(iHubMo16026j);
        return iHubMo16026j;
    }

    /* JADX INFO: renamed from: q */
    public static ISpan m18163q() {
        return (f15833c && Platform.m18577a()) ? m18162p().mo16027k() : m18162p().mo16025i();
    }

    /* JADX INFO: renamed from: r */
    public static void m18164r(final SentryOptions sentryOptions, ISentryExecutorService iSentryExecutorService) {
        try {
            iSentryExecutorService.submit(new Runnable() { // from class: io.sentry.o1
                @Override // java.lang.Runnable
                public final void run() {
                    Sentry.m18170x(sentryOptions);
                }
            });
        } catch (Throwable th) {
            sentryOptions.getLogger().mo15856b(SentryLevel.ERROR, "Failed to call the executor. App start profiling config will not be changed. Did you call Sentry.close()?", th);
        }
    }

    /* JADX INFO: renamed from: s */
    public static <T extends SentryOptions> void m18165s(OptionsContainer<T> optionsContainer, a<T> aVar, boolean z9) {
        T tM16140b = optionsContainer.m16140b();
        m18153g(aVar, tM16140b);
        m18166t(tM16140b, z9);
    }

    /* JADX INFO: renamed from: t */
    public static synchronized void m18166t(final SentryOptions sentryOptions, boolean z9) {
        try {
            if (m18168v()) {
                sentryOptions.getLogger().mo15857c(SentryLevel.WARNING, "Sentry has been already initialized. Previous configuration will be overwritten.", new Object[0]);
            }
            if (m18167u(sentryOptions)) {
                try {
                    sentryOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.n1
                        @Override // java.lang.Runnable
                        public final void run() {
                            sentryOptions.loadLazyFields();
                        }
                    });
                } catch (RejectedExecutionException e9) {
                    sentryOptions.getLogger().mo15856b(SentryLevel.DEBUG, "Failed to call the executor. Lazy fields will not be loaded. Did you call Sentry.close()?", e9);
                }
                sentryOptions.getLogger().mo15857c(SentryLevel.INFO, "GlobalHubMode: '%s'", String.valueOf(z9));
                f15833c = z9;
                IHub iHubM18162p = m18162p();
                f15832b = new Hub(sentryOptions);
                f15831a.set(f15832b);
                iHubM18162p.mo16020b(true);
                if (sentryOptions.getExecutorService().isClosed()) {
                    sentryOptions.setExecutorService(new SentryExecutorService());
                }
                Iterator<Integration> it = sentryOptions.getIntegrations().iterator();
                while (it.hasNext()) {
                    it.next().mo16184u(HubAdapter.m16046a(), sentryOptions);
                }
                m18143B(sentryOptions);
                m18160n(sentryOptions, HubAdapter.m16046a());
                m18164r(sentryOptions, sentryOptions.getExecutorService());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: u */
    public static boolean m18167u(SentryOptions sentryOptions) {
        if (sentryOptions.isEnableExternalConfiguration()) {
            sentryOptions.merge(ExternalOptions.m15794g(PropertiesProviderFactory.m17469a(), sentryOptions.getLogger()));
        }
        String dsn = sentryOptions.getDsn();
        if (!sentryOptions.isEnabled() || (dsn != null && dsn.isEmpty())) {
            m18157k();
            return false;
        }
        if (dsn == null) {
            throw new IllegalArgumentException("DSN is required. Use empty string or set enabled to false in SentryOptions to disable SDK.");
        }
        sentryOptions.retrieveParsedDsn();
        ILogger logger = sentryOptions.getLogger();
        if (sentryOptions.isDebug() && (logger instanceof NoOpLogger)) {
            sentryOptions.setLogger(new SystemOutLogger());
            logger = sentryOptions.getLogger();
        }
        SentryLevel sentryLevel = SentryLevel.INFO;
        logger.mo15857c(sentryLevel, "Initializing SDK with DSN: '%s'", sentryOptions.getDsn());
        String outboxPath = sentryOptions.getOutboxPath();
        if (outboxPath != null) {
            new File(outboxPath).mkdirs();
        } else {
            logger.mo15857c(sentryLevel, "No outbox dir path is defined in options.", new Object[0]);
        }
        String cacheDirPath = sentryOptions.getCacheDirPath();
        if (cacheDirPath != null) {
            new File(cacheDirPath).mkdirs();
            if (sentryOptions.getEnvelopeDiskCache() instanceof NoOpEnvelopeCache) {
                sentryOptions.setEnvelopeDiskCache(EnvelopeCache.m17397x(sentryOptions));
            }
        }
        String profilingTracesDirPath = sentryOptions.getProfilingTracesDirPath();
        if (sentryOptions.isProfilingEnabled() && profilingTracesDirPath != null) {
            final File file = new File(profilingTracesDirPath);
            file.mkdirs();
            try {
                sentryOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.p1
                    @Override // java.lang.Runnable
                    public final void run() {
                        Sentry.m18172z(file);
                    }
                });
            } catch (RejectedExecutionException e9) {
                sentryOptions.getLogger().mo15856b(SentryLevel.ERROR, "Failed to call the executor. Old profiles will not be deleted. Did you call Sentry.close()?", e9);
            }
        }
        IModulesLoader modulesLoader = sentryOptions.getModulesLoader();
        if (!sentryOptions.isSendModules()) {
            sentryOptions.setModulesLoader(NoOpModulesLoader.m17627b());
        } else if (modulesLoader instanceof NoOpModulesLoader) {
            sentryOptions.setModulesLoader(new CompositeModulesLoader(Arrays.asList(new ManifestModulesLoader(sentryOptions.getLogger()), new ResourcesModulesLoader(sentryOptions.getLogger())), sentryOptions.getLogger()));
        }
        if (sentryOptions.getDebugMetaLoader() instanceof NoOpDebugMetaLoader) {
            sentryOptions.setDebugMetaLoader(new ResourcesDebugMetaLoader(sentryOptions.getLogger()));
        }
        DebugMetaPropertiesApplier.m18531c(sentryOptions, sentryOptions.getDebugMetaLoader().mo16749a());
        if (sentryOptions.getMainThreadChecker() instanceof NoOpMainThreadChecker) {
            sentryOptions.setMainThreadChecker(MainThreadChecker.m18590b());
        }
        if (sentryOptions.getPerformanceCollectors().isEmpty()) {
            sentryOptions.addPerformanceCollector(new JavaMemoryCollector());
        }
        if (sentryOptions.isEnableBackpressureHandling() && Platform.m18579c()) {
            sentryOptions.setBackpressureMonitor(new BackpressureMonitor(sentryOptions, HubAdapter.m16046a()));
            sentryOptions.getBackpressureMonitor().start();
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    public static boolean m18168v() {
        return m18162p().isEnabled();
    }

    /* JADX INFO: renamed from: w */
    public static boolean m18169w() {
        return m18162p().mo16022e();
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m18170x(SentryOptions sentryOptions) {
        String cacheDirPathWithoutDsn = sentryOptions.getCacheDirPathWithoutDsn();
        if (cacheDirPathWithoutDsn != null) {
            File file = new File(cacheDirPathWithoutDsn, "app_start_profiling_config");
            try {
                FileUtils.m18534a(file);
                if (sentryOptions.isEnableAppStartProfiling()) {
                    if (!sentryOptions.isTracingEnabled()) {
                        sentryOptions.getLogger().mo15857c(SentryLevel.INFO, "Tracing is disabled and app start profiling will not start.", new Object[0]);
                        return;
                    }
                    if (file.createNewFile()) {
                        SentryAppStartProfilingOptions sentryAppStartProfilingOptions = new SentryAppStartProfilingOptions(sentryOptions, m18144C(sentryOptions));
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, f15834d));
                            try {
                                sentryOptions.getSerializer().mo15999a(sentryAppStartProfilingOptions, bufferedWriter);
                                bufferedWriter.close();
                                fileOutputStream.close();
                            } catch (Throwable th) {
                                try {
                                    bufferedWriter.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    }
                }
            } catch (Throwable th5) {
                sentryOptions.getLogger().mo15856b(SentryLevel.ERROR, "Unable to create app start profiling config file. ", th5);
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m18172z(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.lastModified() < f15835e - TimeUnit.MINUTES.toMillis(5L)) {
                FileUtils.m18534a(file2);
            }
        }
    }
}
