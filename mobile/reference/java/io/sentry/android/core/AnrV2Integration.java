package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import androidx.work.impl.utils.C4068b;
import io.sentry.Attachment;
import io.sentry.DateUtils2;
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

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"NewApi"})
public class AnrV2Integration implements Integration, Closeable {

    /* JADX INFO: renamed from: k */
    public static final long f34250k = TimeUnit.DAYS.toMillis(91);

    /* JADX INFO: renamed from: e */
    public final Context f34251e;

    /* JADX INFO: renamed from: i */
    public final ICurrentDateProvider f34252i;

    /* JADX INFO: renamed from: j */
    public SentryAndroidOptions f34253j;

    /* JADX INFO: renamed from: io.sentry.android.core.AnrV2Integration$a */
    public static class RunnableC8652a implements Runnable {

        /* JADX INFO: renamed from: e */
        public final Context f34254e;

        /* JADX INFO: renamed from: i */
        public final IHub f34255i;

        /* JADX INFO: renamed from: j */
        public final SentryAndroidOptions f34256j;

        /* JADX INFO: renamed from: k */
        public final long f34257k;

        public RunnableC8652a(Context context, IHub iHub, SentryAndroidOptions sentryAndroidOptions, ICurrentDateProvider iCurrentDateProvider) {
            this.f34254e = context;
            this.f34255i = iHub;
            this.f34256j = sentryAndroidOptions;
            this.f34257k = iCurrentDateProvider.mo30862a() - AnrV2Integration.f34250k;
        }

        /* JADX INFO: renamed from: a */
        public final byte[] m30677a(InputStream inputStream) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i10 = inputStream.read(bArr, 0, 1024);
                    if (i10 == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        return byteArray;
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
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
        public final C8654c m30678b(ApplicationExitInfo applicationExitInfo, boolean z9) {
            try {
                InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
                try {
                    if (traceInputStream == null) {
                        C8654c c8654c = new C8654c(C8654c.a.NO_DUMP);
                        if (traceInputStream != null) {
                            traceInputStream.close();
                        }
                        return c8654c;
                    }
                    byte[] bArrM30677a = m30677a(traceInputStream);
                    traceInputStream.close();
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArrM30677a)));
                        try {
                            List<SentryThread> listM30981f = new ThreadDumpParser(this.f34256j, z9).m30981f(Lines.m30972c(bufferedReader));
                            if (listM30981f.isEmpty()) {
                                C8654c c8654c2 = new C8654c(C8654c.a.NO_DUMP);
                                bufferedReader.close();
                                return c8654c2;
                            }
                            C8654c c8654c3 = new C8654c(C8654c.a.DUMP, bArrM30677a, listM30981f);
                            bufferedReader.close();
                            return c8654c3;
                        } catch (Throwable th) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        this.f34256j.getLogger().mo30036b(SentryLevel.WARNING, "Failed to parse ANR thread dump", th3);
                        return new C8654c(C8654c.a.ERROR, bArrM30677a);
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
                this.f34256j.getLogger().mo30036b(SentryLevel.WARNING, "Failed to read ANR thread dump", th6);
                return new C8654c(C8654c.a.NO_DUMP);
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m30679c(ApplicationExitInfo applicationExitInfo, boolean z9) {
            byte[] bArr;
            long timestamp = applicationExitInfo.getTimestamp();
            boolean z10 = applicationExitInfo.getImportance() != 100;
            C8654c c8654cM30678b = m30678b(applicationExitInfo, z10);
            if (c8654cM30678b.f34261a == C8654c.a.NO_DUMP) {
                this.f34256j.getLogger().mo30037c(SentryLevel.WARNING, "Not reporting ANR event as there was no thread dump for the ANR %s", applicationExitInfo.toString());
                return;
            }
            C8653b c8653b = new C8653b(this.f34256j.getFlushTimeoutMillis(), this.f34256j.getLogger(), timestamp, z9, z10);
            Hint hintM32721e = HintUtils.m32721e(c8653b);
            SentryEvent sentryEvent = new SentryEvent();
            C8654c.a aVar = c8654cM30678b.f34261a;
            if (aVar == C8654c.a.ERROR) {
                Message3 message3 = new Message3();
                message3.m32107d("Sentry Android SDK failed to parse system thread dump for this ANR. We recommend enabling [SentryOptions.isAttachAnrThreadDump] option to attach the thread dump as plain text and report this issue on GitHub.");
                sentryEvent.m30590C0(message3);
            } else if (aVar == C8654c.a.DUMP) {
                sentryEvent.m30592E0(c8654cM30678b.f34263c);
            }
            sentryEvent.m30589B0(SentryLevel.FATAL);
            sentryEvent.m30593F0(DateUtils2.m31812d(timestamp));
            if (this.f34256j.isAttachAnrThreadDump() && (bArr = c8654cM30678b.f34262b) != null) {
                hintM32721e.m30061n(Attachment.m31529b(bArr));
            }
            if (this.f34255i.mo30219z(sentryEvent, hintM32721e).equals(SentryId.f35597i) || c8653b.mo30892e()) {
                return;
            }
            this.f34256j.getLogger().mo30037c(SentryLevel.WARNING, "Timed out waiting to flush ANR event to disk. Event: %s", sentryEvent.m32674G());
        }

        /* JADX INFO: renamed from: d */
        public final void m30680d(List<ApplicationExitInfo> list, Long l10) {
            Collections.reverse(list);
            Iterator<ApplicationExitInfo> it = list.iterator();
            while (it.hasNext()) {
                ApplicationExitInfo applicationExitInfoM15221a = C4068b.m15221a(it.next());
                if (applicationExitInfoM15221a.getReason() == 6) {
                    if (applicationExitInfoM15221a.getTimestamp() < this.f34257k) {
                        this.f34256j.getLogger().mo30037c(SentryLevel.DEBUG, "ANR happened too long ago %s.", applicationExitInfoM15221a);
                    } else if (l10 == null || applicationExitInfoM15221a.getTimestamp() > l10.longValue()) {
                        m30679c(applicationExitInfoM15221a, false);
                    } else {
                        this.f34256j.getLogger().mo30037c(SentryLevel.DEBUG, "ANR has already been reported %s.", applicationExitInfoM15221a);
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        @SuppressLint({"NewApi"})
        public void run() {
            ApplicationExitInfo applicationExitInfo = null;
            List historicalProcessExitReasons = ((ActivityManager) this.f34254e.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
            if (historicalProcessExitReasons.size() == 0) {
                this.f34256j.getLogger().mo30037c(SentryLevel.DEBUG, "No records in historical exit reasons.", new Object[0]);
                return;
            }
            IEnvelopeCache envelopeDiskCache = this.f34256j.getEnvelopeDiskCache();
            if ((envelopeDiskCache instanceof EnvelopeCache) && this.f34256j.isEnableAutoSessionTracking()) {
                EnvelopeCache envelopeCache = (EnvelopeCache) envelopeDiskCache;
                if (!envelopeCache.m31582G()) {
                    this.f34256j.getLogger().mo30037c(SentryLevel.WARNING, "Timed out waiting to flush previous session to its own file.", new Object[0]);
                    envelopeCache.m31588y();
                }
            }
            ArrayList arrayList = new ArrayList(historicalProcessExitReasons);
            Long lM30896N = AndroidEnvelopeCache.m30896N(this.f34256j);
            Iterator<ApplicationExitInfo> it = arrayList.iterator();
            while (it.hasNext()) {
                ApplicationExitInfo applicationExitInfoM15221a = C4068b.m15221a(it.next());
                if (applicationExitInfoM15221a.getReason() == 6) {
                    arrayList.remove(applicationExitInfoM15221a);
                    applicationExitInfo = applicationExitInfoM15221a;
                    break;
                }
            }
            if (applicationExitInfo == null) {
                this.f34256j.getLogger().mo30037c(SentryLevel.DEBUG, "No ANRs have been found in the historical exit reasons list.", new Object[0]);
                return;
            }
            if (applicationExitInfo.getTimestamp() < this.f34257k) {
                this.f34256j.getLogger().mo30037c(SentryLevel.DEBUG, "Latest ANR happened too long ago, returning early.", new Object[0]);
                return;
            }
            if (lM30896N != null && applicationExitInfo.getTimestamp() <= lM30896N.longValue()) {
                this.f34256j.getLogger().mo30037c(SentryLevel.DEBUG, "Latest ANR has already been reported, returning early.", new Object[0]);
                return;
            }
            if (this.f34256j.isReportHistoricalAnrs()) {
                m30680d(arrayList, lM30896N);
            }
            m30679c(applicationExitInfo, true);
        }
    }

    public AnrV2Integration(Context context) {
        this(context, CurrentDateProvider.m32608b());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        SentryAndroidOptions sentryAndroidOptions = this.f34253j;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "AnrV2Integration removed.", new Object[0]);
        }
    }

    @Override // io.sentry.Integration
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: v */
    public void mo30364v(IHub iHub, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.m32754c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f34253j = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "AnrIntegration enabled: %s", Boolean.valueOf(this.f34253j.isAnrEnabled()));
        if (this.f34253j.getCacheDirPath() == null) {
            this.f34253j.getLogger().mo30037c(SentryLevel.INFO, "Cache dir is not set, unable to process ANRs", new Object[0]);
            return;
        }
        if (this.f34253j.isAnrEnabled()) {
            try {
                sentryOptions.getExecutorService().submit(new RunnableC8652a(this.f34251e, iHub, this.f34253j, this.f34252i));
            } catch (Throwable th) {
                sentryOptions.getLogger().mo30036b(SentryLevel.DEBUG, "Failed to start AnrProcessor.", th);
            }
            sentryOptions.getLogger().mo30037c(SentryLevel.DEBUG, "AnrV2Integration installed.", new Object[0]);
            IntegrationUtils.m32738a("AnrV2");
        }
    }

    public AnrV2Integration(Context context, ICurrentDateProvider iCurrentDateProvider) {
        this.f34251e = ContextUtils2.m30824a(context);
        this.f34252i = iCurrentDateProvider;
    }

    /* JADX INFO: renamed from: io.sentry.android.core.AnrV2Integration$c */
    public static final class C8654c {

        /* JADX INFO: renamed from: a */
        public final a f34261a;

        /* JADX INFO: renamed from: b */
        public final byte[] f34262b;

        /* JADX INFO: renamed from: c */
        public final List<SentryThread> f34263c;

        /* JADX INFO: renamed from: io.sentry.android.core.AnrV2Integration$c$a */
        public enum a {
            DUMP,
            NO_DUMP,
            ERROR
        }

        public C8654c(a aVar) {
            this.f34261a = aVar;
            this.f34262b = null;
            this.f34263c = null;
        }

        public C8654c(a aVar, byte[] bArr) {
            this.f34261a = aVar;
            this.f34262b = bArr;
            this.f34263c = null;
        }

        public C8654c(a aVar, byte[] bArr, List<SentryThread> list) {
            this.f34261a = aVar;
            this.f34262b = bArr;
            this.f34263c = list;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.AnrV2Integration$b */
    public static final class C8653b extends BlockingFlushHint implements Backfillable, AbnormalExit {

        /* JADX INFO: renamed from: d */
        public final long f34258d;

        /* JADX INFO: renamed from: e */
        public final boolean f34259e;

        /* JADX INFO: renamed from: f */
        public final boolean f34260f;

        public C8653b(long j10, ILogger iLogger, long j11, boolean z9, boolean z10) {
            super(j10, iLogger);
            this.f34258d = j11;
            this.f34259e = z9;
            this.f34260f = z10;
        }

        @Override // io.sentry.hints.Backfillable
        /* JADX INFO: renamed from: a */
        public boolean mo30681a() {
            return this.f34259e;
        }

        @Override // io.sentry.hints.AbnormalExit
        /* JADX INFO: renamed from: c */
        public Long mo30674c() {
            return Long.valueOf(this.f34258d);
        }

        @Override // io.sentry.hints.AbnormalExit
        /* JADX INFO: renamed from: d */
        public boolean mo30675d() {
            return false;
        }

        @Override // io.sentry.hints.DiskFlushNotification
        /* JADX INFO: renamed from: f */
        public boolean mo30381f(SentryId sentryId) {
            return true;
        }

        @Override // io.sentry.hints.AbnormalExit
        /* JADX INFO: renamed from: g */
        public String mo30676g() {
            return this.f34260f ? "anr_background" : "anr_foreground";
        }

        @Override // io.sentry.hints.DiskFlushNotification
        /* JADX INFO: renamed from: h */
        public void mo30382h(SentryId sentryId) {
        }
    }
}
