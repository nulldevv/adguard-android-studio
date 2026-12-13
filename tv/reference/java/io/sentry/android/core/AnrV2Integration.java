package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import androidx.work.impl.utils.C3347b;
import io.sentry.Attachment;
import io.sentry.DateUtils;
import io.sentry.Hint;
import io.sentry.IHub;
import io.sentry.ILogger;
import io.sentry.Integration;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.cache.AndroidEnvelopeCache;
import io.sentry.android.core.internal.threaddump.Lines;
import io.sentry.android.core.internal.threaddump.ThreadDumpParser;
import io.sentry.cache.EnvelopeCache;
import io.sentry.cache.IEnvelopeCache;
import io.sentry.hints.AbnormalExit;
import io.sentry.hints.Backfillable;
import io.sentry.hints.BlockingFlushHint;
import io.sentry.protocol.Message3;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryThread;
import io.sentry.transport.CurrentDateProvider;
import io.sentry.transport.ICurrentDateProvider;
import io.sentry.util.HintUtils;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"NewApi"})
public class AnrV2Integration implements Integration, Closeable {

    /* JADX INFO: renamed from: k */
    public static final long f14398k = TimeUnit.DAYS.toMillis(91);

    /* JADX INFO: renamed from: e */
    public final Context f14399e;

    /* JADX INFO: renamed from: i */
    public final ICurrentDateProvider f14400i;

    /* JADX INFO: renamed from: j */
    public SentryAndroidOptions f14401j;

    /* JADX INFO: renamed from: io.sentry.android.core.AnrV2Integration$a */
    public static class RunnableC5737a implements Runnable {

        /* JADX INFO: renamed from: e */
        public final Context f14402e;

        /* JADX INFO: renamed from: i */
        public final IHub f14403i;

        /* JADX INFO: renamed from: j */
        public final SentryAndroidOptions f14404j;

        /* JADX INFO: renamed from: k */
        public final long f14405k;

        public RunnableC5737a(Context context, IHub iHub, SentryAndroidOptions sentryAndroidOptions, ICurrentDateProvider iCurrentDateProvider) {
            this.f14402e = context;
            this.f14403i = iHub;
            this.f14404j = sentryAndroidOptions;
            this.f14405k = iCurrentDateProvider.mo16682a() - AnrV2Integration.f14398k;
        }

        /* JADX INFO: renamed from: a */
        public final byte[] m16497a(InputStream inputStream) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i9 = inputStream.read(bArr, 0, 1024);
                    if (i9 == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        return byteArray;
                    }
                    byteArrayOutputStream.write(bArr, 0, i9);
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: b */
        public final C5739c m16498b(ApplicationExitInfo applicationExitInfo, boolean z9) {
            try {
                InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
                try {
                    if (traceInputStream == null) {
                        C5739c c5739c = new C5739c(C5739c.a.NO_DUMP);
                        if (traceInputStream != null) {
                            traceInputStream.close();
                        }
                        return c5739c;
                    }
                    byte[] bArrM16497a = m16497a(traceInputStream);
                    traceInputStream.close();
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArrM16497a)));
                        try {
                            List<SentryThread> listM16801f = new ThreadDumpParser(this.f14404j, z9).m16801f(Lines.m16792c(bufferedReader));
                            if (listM16801f.isEmpty()) {
                                C5739c c5739c2 = new C5739c(C5739c.a.NO_DUMP);
                                bufferedReader.close();
                                return c5739c2;
                            }
                            C5739c c5739c3 = new C5739c(C5739c.a.DUMP, bArrM16497a, listM16801f);
                            bufferedReader.close();
                            return c5739c3;
                        } catch (Throwable th) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        this.f14404j.getLogger().mo15856b(SentryLevel.WARNING, "Failed to parse ANR thread dump", th3);
                        return new C5739c(C5739c.a.ERROR, bArrM16497a);
                    }
                } catch (Throwable th4) {
                    if (traceInputStream != null) {
                        try {
                            traceInputStream.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                    }
                    throw th4;
                }
            } catch (Throwable th6) {
                this.f14404j.getLogger().mo15856b(SentryLevel.WARNING, "Failed to read ANR thread dump", th6);
                return new C5739c(C5739c.a.NO_DUMP);
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m16499c(ApplicationExitInfo applicationExitInfo, boolean z9) {
            byte[] bArr;
            long timestamp = applicationExitInfo.getTimestamp();
            boolean z10 = applicationExitInfo.getImportance() != 100;
            C5739c c5739cM16498b = m16498b(applicationExitInfo, z10);
            if (c5739cM16498b.f14409a == C5739c.a.NO_DUMP) {
                this.f14404j.getLogger().mo15857c(SentryLevel.WARNING, "Not reporting ANR event as there was no thread dump for the ANR %s", applicationExitInfo.toString());
                return;
            }
            C5738b c5738b = new C5738b(this.f14404j.getFlushTimeoutMillis(), this.f14404j.getLogger(), timestamp, z9, z10);
            Hint hintM18541e = HintUtils.m18541e(c5738b);
            SentryEvent sentryEvent = new SentryEvent();
            C5739c.a aVar = c5739cM16498b.f14409a;
            if (aVar == C5739c.a.ERROR) {
                Message3 message3 = new Message3();
                message3.m17927d("Sentry Android SDK failed to parse system thread dump for this ANR. We recommend enabling [SentryOptions.isAttachAnrThreadDump] option to attach the thread dump as plain text and report this issue on GitHub.");
                sentryEvent.m16410C0(message3);
            } else if (aVar == C5739c.a.DUMP) {
                sentryEvent.m16412E0(c5739cM16498b.f14411c);
            }
            sentryEvent.m16409B0(SentryLevel.FATAL);
            sentryEvent.m16413F0(DateUtils.m17632d(timestamp));
            if (this.f14404j.isAttachAnrThreadDump() && (bArr = c5739cM16498b.f14410b) != null) {
                hintM18541e.m15881n(Attachment.m17349b(bArr));
            }
            if (this.f14403i.mo16039z(sentryEvent, hintM18541e).equals(SentryId.f15745i) || c5738b.mo16712e()) {
                return;
            }
            this.f14404j.getLogger().mo15857c(SentryLevel.WARNING, "Timed out waiting to flush ANR event to disk. Event: %s", sentryEvent.m18494G());
        }

        /* JADX INFO: renamed from: d */
        public final void m16500d(List<ApplicationExitInfo> list, Long l9) {
            Collections.reverse(list);
            Iterator<ApplicationExitInfo> it = list.iterator();
            while (it.hasNext()) {
                ApplicationExitInfo applicationExitInfoM9571a = C3347b.m9571a(it.next());
                if (applicationExitInfoM9571a.getReason() == 6) {
                    if (applicationExitInfoM9571a.getTimestamp() < this.f14405k) {
                        this.f14404j.getLogger().mo15857c(SentryLevel.DEBUG, "ANR happened too long ago %s.", applicationExitInfoM9571a);
                    } else if (l9 == null || applicationExitInfoM9571a.getTimestamp() > l9.longValue()) {
                        m16499c(applicationExitInfoM9571a, false);
                    } else {
                        this.f14404j.getLogger().mo15857c(SentryLevel.DEBUG, "ANR has already been reported %s.", applicationExitInfoM9571a);
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        @SuppressLint({"NewApi"})
        public void run() {
            ApplicationExitInfo applicationExitInfo = null;
            List historicalProcessExitReasons = ((ActivityManager) this.f14402e.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
            if (historicalProcessExitReasons.size() == 0) {
                this.f14404j.getLogger().mo15857c(SentryLevel.DEBUG, "No records in historical exit reasons.", new Object[0]);
                return;
            }
            IEnvelopeCache envelopeDiskCache = this.f14404j.getEnvelopeDiskCache();
            if ((envelopeDiskCache instanceof EnvelopeCache) && this.f14404j.isEnableAutoSessionTracking()) {
                EnvelopeCache envelopeCache = (EnvelopeCache) envelopeDiskCache;
                if (!envelopeCache.m17402G()) {
                    this.f14404j.getLogger().mo15857c(SentryLevel.WARNING, "Timed out waiting to flush previous session to its own file.", new Object[0]);
                    envelopeCache.m17408y();
                }
            }
            ArrayList arrayList = new ArrayList(historicalProcessExitReasons);
            Long lM16716N = AndroidEnvelopeCache.m16716N(this.f14404j);
            Iterator<ApplicationExitInfo> it = arrayList.iterator();
            while (it.hasNext()) {
                ApplicationExitInfo applicationExitInfoM9571a = C3347b.m9571a(it.next());
                if (applicationExitInfoM9571a.getReason() == 6) {
                    arrayList.remove(applicationExitInfoM9571a);
                    applicationExitInfo = applicationExitInfoM9571a;
                    break;
                }
            }
            if (applicationExitInfo == null) {
                this.f14404j.getLogger().mo15857c(SentryLevel.DEBUG, "No ANRs have been found in the historical exit reasons list.", new Object[0]);
                return;
            }
            if (applicationExitInfo.getTimestamp() < this.f14405k) {
                this.f14404j.getLogger().mo15857c(SentryLevel.DEBUG, "Latest ANR happened too long ago, returning early.", new Object[0]);
                return;
            }
            if (lM16716N != null && applicationExitInfo.getTimestamp() <= lM16716N.longValue()) {
                this.f14404j.getLogger().mo15857c(SentryLevel.DEBUG, "Latest ANR has already been reported, returning early.", new Object[0]);
                return;
            }
            if (this.f14404j.isReportHistoricalAnrs()) {
                m16500d(arrayList, lM16716N);
            }
            m16499c(applicationExitInfo, true);
        }
    }

    public AnrV2Integration(Context context) {
        this(context, CurrentDateProvider.m18428b());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        SentryAndroidOptions sentryAndroidOptions = this.f14401j;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo15857c(SentryLevel.DEBUG, "AnrV2Integration removed.", new Object[0]);
        }
    }

    @Override // io.sentry.Integration
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: u */
    public void mo16184u(IHub iHub, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.m18574c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f14401j = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().mo15857c(SentryLevel.DEBUG, "AnrIntegration enabled: %s", Boolean.valueOf(this.f14401j.isAnrEnabled()));
        if (this.f14401j.getCacheDirPath() == null) {
            this.f14401j.getLogger().mo15857c(SentryLevel.INFO, "Cache dir is not set, unable to process ANRs", new Object[0]);
            return;
        }
        if (this.f14401j.isAnrEnabled()) {
            try {
                sentryOptions.getExecutorService().submit(new RunnableC5737a(this.f14399e, iHub, this.f14401j, this.f14400i));
            } catch (Throwable th) {
                sentryOptions.getLogger().mo15856b(SentryLevel.DEBUG, "Failed to start AnrProcessor.", th);
            }
            sentryOptions.getLogger().mo15857c(SentryLevel.DEBUG, "AnrV2Integration installed.", new Object[0]);
            IntegrationUtils.m18558a("AnrV2");
        }
    }

    public AnrV2Integration(Context context, ICurrentDateProvider iCurrentDateProvider) {
        this.f14399e = ContextUtils2.m16644a(context);
        this.f14400i = iCurrentDateProvider;
    }

    /* JADX INFO: renamed from: io.sentry.android.core.AnrV2Integration$c */
    public static final class C5739c {

        /* JADX INFO: renamed from: a */
        public final a f14409a;

        /* JADX INFO: renamed from: b */
        public final byte[] f14410b;

        /* JADX INFO: renamed from: c */
        public final List<SentryThread> f14411c;

        /* JADX INFO: renamed from: io.sentry.android.core.AnrV2Integration$c$a */
        public enum a {
            DUMP,
            NO_DUMP,
            ERROR
        }

        public C5739c(a aVar) {
            this.f14409a = aVar;
            this.f14410b = null;
            this.f14411c = null;
        }

        public C5739c(a aVar, byte[] bArr) {
            this.f14409a = aVar;
            this.f14410b = bArr;
            this.f14411c = null;
        }

        public C5739c(a aVar, byte[] bArr, List<SentryThread> list) {
            this.f14409a = aVar;
            this.f14410b = bArr;
            this.f14411c = list;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.AnrV2Integration$b */
    public static final class C5738b extends BlockingFlushHint implements Backfillable, AbnormalExit {

        /* JADX INFO: renamed from: d */
        public final long f14406d;

        /* JADX INFO: renamed from: e */
        public final boolean f14407e;

        /* JADX INFO: renamed from: f */
        public final boolean f14408f;

        public C5738b(long j9, ILogger iLogger, long j10, boolean z9, boolean z10) {
            super(j9, iLogger);
            this.f14406d = j10;
            this.f14407e = z9;
            this.f14408f = z10;
        }

        @Override // io.sentry.hints.Backfillable
        /* JADX INFO: renamed from: a */
        public boolean mo16501a() {
            return this.f14407e;
        }

        @Override // io.sentry.hints.AbnormalExit
        /* JADX INFO: renamed from: c */
        public Long mo16494c() {
            return Long.valueOf(this.f14406d);
        }

        @Override // io.sentry.hints.AbnormalExit
        /* JADX INFO: renamed from: d */
        public boolean mo16495d() {
            return false;
        }

        @Override // io.sentry.hints.DiskFlushNotification
        /* JADX INFO: renamed from: f */
        public boolean mo16201f(SentryId sentryId) {
            return true;
        }

        @Override // io.sentry.hints.AbnormalExit
        /* JADX INFO: renamed from: g */
        public String mo16496g() {
            return this.f14408f ? "anr_background" : "anr_foreground";
        }

        @Override // io.sentry.hints.DiskFlushNotification
        /* JADX INFO: renamed from: h */
        public void mo16202h(SentryId sentryId) {
        }
    }
}
