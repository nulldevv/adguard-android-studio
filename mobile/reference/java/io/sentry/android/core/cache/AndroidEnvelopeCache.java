package io.sentry.android.core.cache;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.UncaughtExceptionHandlerIntegration;
import io.sentry.android.core.AnrV2Integration;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.internal.util.AndroidCurrentDateProvider;
import io.sentry.android.core.performance.AppStartMetrics;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.cache.CacheStrategy;
import io.sentry.cache.EnvelopeCache;
import io.sentry.transport.ICurrentDateProvider;
import io.sentry.util.FileUtils;
import io.sentry.util.HintUtils;
import io.sentry.util.Objects;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: renamed from: io.sentry.android.core.cache.b, reason: use source file name */
/* JADX INFO: compiled from: AndroidEnvelopeCache.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidEnvelopeCache extends EnvelopeCache {

    /* JADX INFO: renamed from: o */
    public final ICurrentDateProvider f34482o;

    public AndroidEnvelopeCache(SentryAndroidOptions sentryAndroidOptions) {
        this(sentryAndroidOptions, AndroidCurrentDateProvider.m30990b());
    }

    /* JADX INFO: renamed from: L */
    public static boolean m30895L(SentryOptions sentryOptions) {
        String outboxPath = sentryOptions.getOutboxPath();
        if (outboxPath == null) {
            sentryOptions.getLogger().mo30037c(SentryLevel.DEBUG, "Outbox path is null, the startup crash marker file does not exist", new Object[0]);
            return false;
        }
        File file = new File(outboxPath, "startup_crash");
        try {
            boolean zExists = file.exists();
            if (zExists && !file.delete()) {
                sentryOptions.getLogger().mo30037c(SentryLevel.ERROR, "Failed to delete the startup crash marker file. %s.", file.getAbsolutePath());
            }
            return zExists;
        } catch (Throwable th) {
            sentryOptions.getLogger().mo30036b(SentryLevel.ERROR, "Error reading/deleting the startup crash marker file on the disk", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: N */
    public static Long m30896N(SentryOptions sentryOptions) {
        File file = new File((String) Objects.m32754c(sentryOptions.getCacheDirPath(), "Cache dir path should be set for getting ANRs reported"), "last_anr_report");
        try {
            if (!file.exists() || !file.canRead()) {
                sentryOptions.getLogger().mo30037c(SentryLevel.DEBUG, "Last ANR marker does not exist. %s.", file.getAbsolutePath());
                return null;
            }
            String strM32716c = FileUtils.m32716c(file);
            if (strM32716c.equals("null")) {
                return null;
            }
            return Long.valueOf(Long.parseLong(strM32716c.trim()));
        } catch (Throwable th) {
            sentryOptions.getLogger().mo30036b(SentryLevel.ERROR, "Error reading last ANR marker", th);
        }
    }

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ void m30897M(SentryAndroidOptions sentryAndroidOptions, AnrV2Integration.C8653b c8653b) {
        Long lMo30674c = c8653b.mo30674c();
        sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "Writing last reported ANR marker with timestamp %d", lMo30674c);
        m30898O(lMo30674c);
    }

    /* JADX INFO: renamed from: O */
    public final void m30898O(Long l10) {
        String cacheDirPath = this.f35182e.getCacheDirPath();
        if (cacheDirPath == null) {
            this.f35182e.getLogger().mo30037c(SentryLevel.DEBUG, "Cache dir path is null, the ANR marker will not be written", new Object[0]);
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(cacheDirPath, "last_anr_report"));
            try {
                fileOutputStream.write(String.valueOf(l10).getBytes(CacheStrategy.f35181l));
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            this.f35182e.getLogger().mo30036b(SentryLevel.ERROR, "Error writing the ANR marker to the disk", th3);
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m30899P() {
        String outboxPath = this.f35182e.getOutboxPath();
        if (outboxPath == null) {
            this.f35182e.getLogger().mo30037c(SentryLevel.DEBUG, "Outbox path is null, the startup crash marker file will not be written", new Object[0]);
            return;
        }
        try {
            new File(outboxPath, "startup_crash").createNewFile();
        } catch (Throwable th) {
            this.f35182e.getLogger().mo30036b(SentryLevel.ERROR, "Error writing the startup crash marker file to the disk", th);
        }
    }

    @Override // io.sentry.cache.EnvelopeCache, io.sentry.cache.IEnvelopeCache
    /* JADX INFO: renamed from: R */
    public void mo30900R(SentryEnvelope sentryEnvelope, Hint hint) {
        super.mo30900R(sentryEnvelope, hint);
        final SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f35182e;
        TimeSpan timeSpanM31074o = AppStartMetrics.m31062n().m31074o();
        if (HintUtils.m32724h(hint, UncaughtExceptionHandlerIntegration.C8623a.class) && timeSpanM31074o.m31094q()) {
            long jMo30862a = this.f34482o.mo30862a() - timeSpanM31074o.m31091n();
            if (jMo30862a <= sentryAndroidOptions.getStartupCrashDurationThresholdMillis()) {
                sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "Startup Crash detected %d milliseconds after SDK init. Writing a startup crash marker file to disk.", Long.valueOf(jMo30862a));
                m30899P();
            }
        }
        HintUtils.m32731o(hint, AnrV2Integration.C8653b.class, new HintUtils.a() { // from class: io.sentry.android.core.cache.a
            @Override // io.sentry.util.HintUtils.a
            public final void accept(Object obj) {
                this.f34480a.m30897M(sentryAndroidOptions, (AnrV2Integration.C8653b) obj);
            }
        });
    }

    public AndroidEnvelopeCache(SentryAndroidOptions sentryAndroidOptions, ICurrentDateProvider iCurrentDateProvider) {
        super(sentryAndroidOptions, (String) Objects.m32754c(sentryAndroidOptions.getCacheDirPath(), "cacheDirPath must not be null"), sentryAndroidOptions.getMaxCacheItems());
        this.f34482o = iCurrentDateProvider;
    }
}
