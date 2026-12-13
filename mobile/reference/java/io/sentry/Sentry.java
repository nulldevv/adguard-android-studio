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
/* JADX INFO: loaded from: classes3.dex */
public final class Sentry {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<IHub> f35683a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b */
    public static volatile IHub f35684b = NoOpHub.m32917a();

    /* JADX INFO: renamed from: c */
    public static volatile boolean f35685c = false;

    /* JADX INFO: renamed from: d */
    public static final Charset f35686d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: e */
    public static final long f35687e = System.currentTimeMillis();

    /* JADX INFO: renamed from: io.sentry.r1$a */
    /* JADX INFO: compiled from: Sentry.java */
    public interface a<T extends SentryOptions> {
        /* JADX INFO: renamed from: a */
        void mo31101a(T t10);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m32322A(SentryOptions sentryOptions) {
        for (IOptionsObserver iOptionsObserver : sentryOptions.getOptionsObservers()) {
            iOptionsObserver.mo30332i(sentryOptions.getRelease());
            iOptionsObserver.mo30331h(sentryOptions.getProguardUuid());
            iOptionsObserver.mo30328e(sentryOptions.getSdkVersion());
            iOptionsObserver.mo30329f(sentryOptions.getDist());
            iOptionsObserver.mo30327d(sentryOptions.getEnvironment());
            iOptionsObserver.mo30326c(sentryOptions.getTags());
            iOptionsObserver.mo30330g(sentryOptions.getExperimental().m32916a().m32520g());
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m32323B(final SentryOptions sentryOptions) {
        try {
            sentryOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.q1
                @Override // java.lang.Runnable
                public final void run() {
                    Sentry.m32322A(sentryOptions);
                }
            });
        } catch (Throwable th) {
            sentryOptions.getLogger().mo30036b(SentryLevel.DEBUG, "Failed to notify options observers.", th);
        }
    }

    /* JADX INFO: renamed from: C */
    public static TracesSamplingDecision m32324C(SentryOptions sentryOptions) {
        TransactionContext transactionContext = new TransactionContext("app.launch", "profile");
        transactionContext.m30567w(true);
        return new TracesSampler(sentryOptions).m30479b(new SamplingContext(transactionContext, null));
    }

    /* JADX INFO: renamed from: D */
    public static void m32325D() {
        m32342p().mo30211p();
    }

    /* JADX INFO: renamed from: E */
    public static ITransaction m32326E(TransactionContext transactionContext, TransactionOptions transactionOptions) {
        return m32342p().mo30212q(transactionContext, transactionOptions);
    }

    /* JADX INFO: renamed from: e */
    public static void m32331e(Breadcrumb breadcrumb) {
        m32342p().mo30208l(breadcrumb);
    }

    /* JADX INFO: renamed from: f */
    public static void m32332f(Breadcrumb breadcrumb, Hint hint) {
        m32342p().mo30204h(breadcrumb, hint);
    }

    /* JADX INFO: renamed from: g */
    public static <T extends SentryOptions> void m32333g(a<T> aVar, T t10) {
        try {
            aVar.mo31101a(t10);
        } catch (Throwable th) {
            t10.getLogger().mo30036b(SentryLevel.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", th);
        }
    }

    /* JADX INFO: renamed from: h */
    public static SentryId m32334h(SentryEvent sentryEvent, Hint hint) {
        return m32342p().mo30219z(sentryEvent, hint);
    }

    /* JADX INFO: renamed from: i */
    public static SentryId m32335i(Throwable th) {
        return m32342p().m30318w(th);
    }

    /* JADX INFO: renamed from: j */
    public static SentryId m32336j(Throwable th, Hint hint) {
        return m32342p().mo30217x(th, hint);
    }

    /* JADX INFO: renamed from: k */
    public static synchronized void m32337k() {
        IHub iHubM32342p = m32342p();
        f35684b = NoOpHub.m32917a();
        f35683a.remove();
        iHubM32342p.mo30200b(false);
    }

    /* JADX INFO: renamed from: l */
    public static void m32338l(ScopeCallback scopeCallback) {
        m32342p().mo30213s(scopeCallback);
    }

    /* JADX INFO: renamed from: m */
    public static void m32339m() {
        m32342p().mo30210n();
    }

    /* JADX INFO: renamed from: n */
    public static void m32340n(SentryOptions sentryOptions, IHub iHub) {
        try {
            sentryOptions.getExecutorService().submit(new PreviousSessionFinalizer(sentryOptions, iHub));
        } catch (Throwable th) {
            sentryOptions.getLogger().mo30036b(SentryLevel.DEBUG, "Failed to finalize previous session.", th);
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m32341o(long j10) {
        m32342p().mo30203g(j10);
    }

    /* JADX INFO: renamed from: p */
    public static IHub m32342p() {
        if (f35685c) {
            return f35684b;
        }
        ThreadLocal<IHub> threadLocal = f35683a;
        IHub iHub = threadLocal.get();
        if (iHub != null && !(iHub instanceof NoOpHub)) {
            return iHub;
        }
        IHub iHubMo30206j = f35684b.clone();
        threadLocal.set(iHubMo30206j);
        return iHubMo30206j;
    }

    /* JADX INFO: renamed from: q */
    public static ISpan m32343q() {
        return (f35685c && Platform.m32757a()) ? m32342p().mo30207k() : m32342p().mo30205i();
    }

    /* JADX INFO: renamed from: r */
    public static void m32344r(final SentryOptions sentryOptions, ISentryExecutorService iSentryExecutorService) {
        try {
            iSentryExecutorService.submit(new Runnable() { // from class: io.sentry.o1
                @Override // java.lang.Runnable
                public final void run() {
                    Sentry.m32350x(sentryOptions);
                }
            });
        } catch (Throwable th) {
            sentryOptions.getLogger().mo30036b(SentryLevel.ERROR, "Failed to call the executor. App start profiling config will not be changed. Did you call Sentry.close()?", th);
        }
    }

    /* JADX INFO: renamed from: s */
    public static <T extends SentryOptions> void m32345s(OptionsContainer<T> optionsContainer, a<T> aVar, boolean z9) {
        T tM30320b = optionsContainer.m30320b();
        m32333g(aVar, tM30320b);
        m32346t(tM30320b, z9);
    }

    /* JADX INFO: renamed from: t */
    public static synchronized void m32346t(final SentryOptions sentryOptions, boolean z9) {
        try {
            if (m32348v()) {
                sentryOptions.getLogger().mo30037c(SentryLevel.WARNING, "Sentry has been already initialized. Previous configuration will be overwritten.", new Object[0]);
            }
            if (m32347u(sentryOptions)) {
                try {
                    sentryOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.n1
                        @Override // java.lang.Runnable
                        public final void run() {
                            sentryOptions.loadLazyFields();
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    sentryOptions.getLogger().mo30036b(SentryLevel.DEBUG, "Failed to call the executor. Lazy fields will not be loaded. Did you call Sentry.close()?", e10);
                }
                sentryOptions.getLogger().mo30037c(SentryLevel.INFO, "GlobalHubMode: '%s'", String.valueOf(z9));
                f35685c = z9;
                IHub iHubM32342p = m32342p();
                f35684b = new Hub(sentryOptions);
                f35683a.set(f35684b);
                iHubM32342p.mo30200b(true);
                if (sentryOptions.getExecutorService().isClosed()) {
                    sentryOptions.setExecutorService(new SentryExecutorService());
                }
                Iterator<Integration> it = sentryOptions.getIntegrations().iterator();
                while (it.hasNext()) {
                    it.next().mo30364v(HubAdapter.m30226a(), sentryOptions);
                }
                m32323B(sentryOptions);
                m32340n(sentryOptions, HubAdapter.m30226a());
                m32344r(sentryOptions, sentryOptions.getExecutorService());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: u */
    public static boolean m32347u(SentryOptions sentryOptions) {
        if (sentryOptions.isEnableExternalConfiguration()) {
            sentryOptions.merge(ExternalOptions.m29974g(PropertiesProviderFactory.m31649a(), sentryOptions.getLogger()));
        }
        String dsn = sentryOptions.getDsn();
        if (!sentryOptions.isEnabled() || (dsn != null && dsn.isEmpty())) {
            m32337k();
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
        logger.mo30037c(sentryLevel, "Initializing SDK with DSN: '%s'", sentryOptions.getDsn());
        String outboxPath = sentryOptions.getOutboxPath();
        if (outboxPath != null) {
            new File(outboxPath).mkdirs();
        } else {
            logger.mo30037c(sentryLevel, "No outbox dir path is defined in options.", new Object[0]);
        }
        String cacheDirPath = sentryOptions.getCacheDirPath();
        if (cacheDirPath != null) {
            new File(cacheDirPath).mkdirs();
            if (sentryOptions.getEnvelopeDiskCache() instanceof NoOpEnvelopeCache) {
                sentryOptions.setEnvelopeDiskCache(EnvelopeCache.m31577x(sentryOptions));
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
                        Sentry.m32352z(file);
                    }
                });
            } catch (RejectedExecutionException e10) {
                sentryOptions.getLogger().mo30036b(SentryLevel.ERROR, "Failed to call the executor. Old profiles will not be deleted. Did you call Sentry.close()?", e10);
            }
        }
        IModulesLoader modulesLoader = sentryOptions.getModulesLoader();
        if (!sentryOptions.isSendModules()) {
            sentryOptions.setModulesLoader(NoOpModulesLoader.m31807b());
        } else if (modulesLoader instanceof NoOpModulesLoader) {
            sentryOptions.setModulesLoader(new CompositeModulesLoader(Arrays.asList(new ManifestModulesLoader(sentryOptions.getLogger()), new ResourcesModulesLoader(sentryOptions.getLogger())), sentryOptions.getLogger()));
        }
        if (sentryOptions.getDebugMetaLoader() instanceof NoOpDebugMetaLoader) {
            sentryOptions.setDebugMetaLoader(new ResourcesDebugMetaLoader(sentryOptions.getLogger()));
        }
        DebugMetaPropertiesApplier.m32711c(sentryOptions, sentryOptions.getDebugMetaLoader().mo30929a());
        if (sentryOptions.getMainThreadChecker() instanceof NoOpMainThreadChecker) {
            sentryOptions.setMainThreadChecker(MainThreadChecker.m32770b());
        }
        if (sentryOptions.getPerformanceCollectors().isEmpty()) {
            sentryOptions.addPerformanceCollector(new JavaMemoryCollector());
        }
        if (sentryOptions.isEnableBackpressureHandling() && Platform.m32759c()) {
            sentryOptions.setBackpressureMonitor(new BackpressureMonitor(sentryOptions, HubAdapter.m30226a()));
            sentryOptions.getBackpressureMonitor().start();
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    public static boolean m32348v() {
        return m32342p().isEnabled();
    }

    /* JADX INFO: renamed from: w */
    public static boolean m32349w() {
        return m32342p().mo30202e();
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m32350x(SentryOptions sentryOptions) {
        String cacheDirPathWithoutDsn = sentryOptions.getCacheDirPathWithoutDsn();
        if (cacheDirPathWithoutDsn != null) {
            File file = new File(cacheDirPathWithoutDsn, "app_start_profiling_config");
            try {
                FileUtils.m32714a(file);
                if (sentryOptions.isEnableAppStartProfiling()) {
                    if (!sentryOptions.isTracingEnabled()) {
                        sentryOptions.getLogger().mo30037c(SentryLevel.INFO, "Tracing is disabled and app start profiling will not start.", new Object[0]);
                        return;
                    }
                    if (file.createNewFile()) {
                        SentryAppStartProfilingOptions sentryAppStartProfilingOptions = new SentryAppStartProfilingOptions(sentryOptions, m32324C(sentryOptions));
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, f35686d));
                            try {
                                sentryOptions.getSerializer().mo30179a(sentryAppStartProfilingOptions, bufferedWriter);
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
                sentryOptions.getLogger().mo30036b(SentryLevel.ERROR, "Unable to create app start profiling config file. ", th5);
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m32352z(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.lastModified() < f35687e - TimeUnit.MINUTES.toMillis(5L)) {
                FileUtils.m32714a(file2);
            }
        }
    }
}
