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
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidEnvelopeCache extends EnvelopeCache {

    /* JADX INFO: renamed from: o */
    public final ICurrentDateProvider f14630o;

    public AndroidEnvelopeCache(SentryAndroidOptions sentryAndroidOptions) {
        this(sentryAndroidOptions, AndroidCurrentDateProvider.m16810b());
    }

    /* JADX INFO: renamed from: L */
    public static boolean m16715L(SentryOptions sentryOptions) {
        String outboxPath = sentryOptions.getOutboxPath();
        if (outboxPath == null) {
            sentryOptions.getLogger().mo15857c(SentryLevel.DEBUG, "Outbox path is null, the startup crash marker file does not exist", new Object[0]);
            return false;
        }
        File file = new File(outboxPath, "startup_crash");
        try {
            boolean zExists = file.exists();
            if (zExists && !file.delete()) {
                sentryOptions.getLogger().mo15857c(SentryLevel.ERROR, "Failed to delete the startup crash marker file. %s.", file.getAbsolutePath());
            }
            return zExists;
        } catch (Throwable th) {
            sentryOptions.getLogger().mo15856b(SentryLevel.ERROR, "Error reading/deleting the startup crash marker file on the disk", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: N */
    public static Long m16716N(SentryOptions sentryOptions) {
        File file = new File((String) Objects.m18574c(sentryOptions.getCacheDirPath(), "Cache dir path should be set for getting ANRs reported"), "last_anr_report");
        try {
            if (!file.exists() || !file.canRead()) {
                sentryOptions.getLogger().mo15857c(SentryLevel.DEBUG, "Last ANR marker does not exist. %s.", file.getAbsolutePath());
                return null;
            }
            String strM18536c = FileUtils.m18536c(file);
            if (strM18536c.equals("null")) {
                return null;
            }
            return Long.valueOf(Long.parseLong(strM18536c.trim()));
        } catch (Throwable th) {
            sentryOptions.getLogger().mo15856b(SentryLevel.ERROR, "Error reading last ANR marker", th);
        }
    }

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ void m16717M(SentryAndroidOptions sentryAndroidOptions, AnrV2Integration.C5738b c5738b) {
        Long lMo16494c = c5738b.mo16494c();
        sentryAndroidOptions.getLogger().mo15857c(SentryLevel.DEBUG, "Writing last reported ANR marker with timestamp %d", lMo16494c);
        m16718O(lMo16494c);
    }

    /* JADX INFO: renamed from: O */
    public final void m16718O(Long l9) {
        String cacheDirPath = this.f15330e.getCacheDirPath();
        if (cacheDirPath == null) {
            this.f15330e.getLogger().mo15857c(SentryLevel.DEBUG, "Cache dir path is null, the ANR marker will not be written", new Object[0]);
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(cacheDirPath, "last_anr_report"));
            try {
                fileOutputStream.write(String.valueOf(l9).getBytes(CacheStrategy.f15329l));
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
            this.f15330e.getLogger().mo15856b(SentryLevel.ERROR, "Error writing the ANR marker to the disk", th3);
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m16719P() {
        String outboxPath = this.f15330e.getOutboxPath();
        if (outboxPath == null) {
            this.f15330e.getLogger().mo15857c(SentryLevel.DEBUG, "Outbox path is null, the startup crash marker file will not be written", new Object[0]);
            return;
        }
        try {
            new File(outboxPath, "startup_crash").createNewFile();
        } catch (Throwable th) {
            this.f15330e.getLogger().mo15856b(SentryLevel.ERROR, "Error writing the startup crash marker file to the disk", th);
        }
    }

    @Override // io.sentry.cache.EnvelopeCache, io.sentry.cache.IEnvelopeCache
    /* JADX INFO: renamed from: S */
    public void mo16720S(SentryEnvelope sentryEnvelope, Hint hint) {
        super.mo16720S(sentryEnvelope, hint);
        final SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f15330e;
        TimeSpan timeSpanM16895o = AppStartMetrics.m16883n().m16895o();
        if (HintUtils.m18544h(hint, UncaughtExceptionHandlerIntegration.C5708a.class) && timeSpanM16895o.m16915q()) {
            long jMo16682a = this.f14630o.mo16682a() - timeSpanM16895o.m16912n();
            if (jMo16682a <= sentryAndroidOptions.getStartupCrashDurationThresholdMillis()) {
                sentryAndroidOptions.getLogger().mo15857c(SentryLevel.DEBUG, "Startup Crash detected %d milliseconds after SDK init. Writing a startup crash marker file to disk.", Long.valueOf(jMo16682a));
                m16719P();
            }
        }
        HintUtils.m18551o(hint, AnrV2Integration.C5738b.class, new HintUtils.a() { // from class: io.sentry.android.core.cache.a
            @Override // io.sentry.util.HintUtils.a
            public final void accept(Object obj) {
                this.f14628a.m16717M(sentryAndroidOptions, (AnrV2Integration.C5738b) obj);
            }
        });
    }

    public AndroidEnvelopeCache(SentryAndroidOptions sentryAndroidOptions, ICurrentDateProvider iCurrentDateProvider) {
        super(sentryAndroidOptions, (String) Objects.m18574c(sentryAndroidOptions.getCacheDirPath(), "cacheDirPath must not be null"), sentryAndroidOptions.getMaxCacheItems());
        this.f14630o = iCurrentDateProvider;
    }
}
