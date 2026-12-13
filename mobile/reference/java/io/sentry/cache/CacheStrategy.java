package io.sentry.cache;

import io.sentry.ISerializer;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEnvelopeItem;
import io.sentry.SentryItemType;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.clientreport.DiscardReason;
import io.sentry.util.LazyEvaluator;
import io.sentry.util.Objects;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: renamed from: io.sentry.cache.c, reason: use source file name */
/* JADX INFO: compiled from: CacheStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class CacheStrategy {

    /* JADX INFO: renamed from: l */
    public static final Charset f35181l = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: e */
    public SentryOptions f35182e;

    /* JADX INFO: renamed from: i */
    public final LazyEvaluator<ISerializer> f35183i = new LazyEvaluator<>(new LazyEvaluator.a() { // from class: io.sentry.cache.a
        @Override // io.sentry.util.LazyEvaluator.a
        /* JADX INFO: renamed from: a */
        public final Object mo30225a() {
            return this.f35180a.m31563k();
        }
    });

    /* JADX INFO: renamed from: j */
    public final File f35184j;

    /* JADX INFO: renamed from: k */
    public final int f35185k;

    public CacheStrategy(SentryOptions sentryOptions, String str, int i10) {
        Objects.m32754c(str, "Directory is required.");
        this.f35182e = (SentryOptions) Objects.m32754c(sentryOptions, "SentryOptions is required.");
        this.f35184j = new File(str);
        this.f35185k = i10;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ int m31556l(File file, File file2) {
        return Long.compare(file.lastModified(), file2.lastModified());
    }

    /* JADX INFO: renamed from: c */
    public final SentryEnvelope m31557c(SentryEnvelope sentryEnvelope, SentryEnvelopeItem sentryEnvelopeItem) {
        ArrayList arrayList = new ArrayList();
        Iterator<SentryEnvelopeItem> it = sentryEnvelope.m30046c().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add(sentryEnvelopeItem);
        return new SentryEnvelope(sentryEnvelope.m30045b(), arrayList);
    }

    /* JADX INFO: renamed from: d */
    public final Session m31558d(SentryEnvelope sentryEnvelope) {
        for (SentryEnvelopeItem sentryEnvelopeItem : sentryEnvelope.m30046c()) {
            if (m31560g(sentryEnvelopeItem)) {
                return m31566q(sentryEnvelopeItem);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m31559e() {
        if (this.f35184j.isDirectory() && this.f35184j.canWrite() && this.f35184j.canRead()) {
            return true;
        }
        this.f35182e.getLogger().mo30037c(SentryLevel.ERROR, "The directory for caching files is inaccessible.: %s", this.f35184j.getAbsolutePath());
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m31560g(SentryEnvelopeItem sentryEnvelopeItem) {
        if (sentryEnvelopeItem == null) {
            return false;
        }
        return sentryEnvelopeItem.m30557F().m30569b().equals(SentryItemType.Session);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m31561h(SentryEnvelope sentryEnvelope) {
        return sentryEnvelope.m30046c().iterator().hasNext();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m31562j(Session session) {
        return session.m30170l().equals(Session.b.Ok) && session.m30168j() != null;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ISerializer m31563k() {
        return this.f35182e.getSerializer();
    }

    /* JADX INFO: renamed from: m */
    public final void m31564m(File file, File[] fileArr) {
        Boolean boolM30165g;
        SentryEnvelopeItem sentryEnvelopeItemM30506C;
        Session sessionM31566q;
        SentryEnvelope sentryEnvelopeM31565o = m31565o(file);
        if (sentryEnvelopeM31565o == null || !m31561h(sentryEnvelopeM31565o)) {
            return;
        }
        this.f35182e.getClientReportRecorder().mo31626b(DiscardReason.CACHE_OVERFLOW, sentryEnvelopeM31565o);
        Session sessionM31558d = m31558d(sentryEnvelopeM31565o);
        if (sessionM31558d == null || !m31562j(sessionM31558d) || (boolM30165g = sessionM31558d.m30165g()) == null || !boolM30165g.booleanValue()) {
            return;
        }
        for (File file2 : fileArr) {
            SentryEnvelope sentryEnvelopeM31565o2 = m31565o(file2);
            if (sentryEnvelopeM31565o2 != null && m31561h(sentryEnvelopeM31565o2)) {
                Iterator<SentryEnvelopeItem> it = sentryEnvelopeM31565o2.m30046c().iterator();
                while (true) {
                    sentryEnvelopeItemM30506C = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    SentryEnvelopeItem next = it.next();
                    if (m31560g(next) && (sessionM31566q = m31566q(next)) != null && m31562j(sessionM31566q)) {
                        Boolean boolM30165g2 = sessionM31566q.m30165g();
                        if (boolM30165g2 != null && boolM30165g2.booleanValue()) {
                            this.f35182e.getLogger().mo30037c(SentryLevel.ERROR, "Session %s has 2 times the init flag.", sessionM31558d.m30168j());
                            return;
                        }
                        if (sessionM31558d.m30168j() != null && sessionM31558d.m30168j().equals(sessionM31566q.m30168j())) {
                            sessionM31566q.m30172n();
                            try {
                                sentryEnvelopeItemM30506C = SentryEnvelopeItem.m30506C(this.f35183i.m32742a(), sessionM31566q);
                                it.remove();
                                break;
                            } catch (IOException e10) {
                                this.f35182e.getLogger().mo30035a(SentryLevel.ERROR, e10, "Failed to create new envelope item for the session %s", sessionM31558d.m30168j());
                                break;
                            }
                        }
                    }
                }
                if (sentryEnvelopeItemM30506C != null) {
                    SentryEnvelope sentryEnvelopeM31557c = m31557c(sentryEnvelopeM31565o2, sentryEnvelopeItemM30506C);
                    long jLastModified = file2.lastModified();
                    if (!file2.delete()) {
                        this.f35182e.getLogger().mo30037c(SentryLevel.WARNING, "File can't be deleted: %s", file2.getAbsolutePath());
                    }
                    m31568s(sentryEnvelopeM31557c, file2, jLastModified);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final SentryEnvelope m31565o(File file) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                SentryEnvelope sentryEnvelopeMo30182d = this.f35183i.m32742a().mo30182d(bufferedInputStream);
                bufferedInputStream.close();
                return sentryEnvelopeMo30182d;
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e10) {
            this.f35182e.getLogger().mo30036b(SentryLevel.ERROR, "Failed to deserialize the envelope.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public final Session m31566q(SentryEnvelopeItem sentryEnvelopeItem) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(sentryEnvelopeItem.m30556E()), f35181l));
            try {
                Session session = (Session) this.f35183i.m32742a().mo30181c(bufferedReader, Session.class);
                bufferedReader.close();
                return session;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            this.f35182e.getLogger().mo30036b(SentryLevel.ERROR, "Failed to deserialize the session.", th3);
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    public void m31567r(File[] fileArr) {
        int length = fileArr.length;
        if (length >= this.f35185k) {
            this.f35182e.getLogger().mo30037c(SentryLevel.WARNING, "Cache folder if full (respecting maxSize). Rotating files", new Object[0]);
            int i10 = (length - this.f35185k) + 1;
            m31569t(fileArr);
            File[] fileArr2 = (File[]) Arrays.copyOfRange(fileArr, i10, length);
            for (int i11 = 0; i11 < i10; i11++) {
                File file = fileArr[i11];
                m31564m(file, fileArr2);
                if (!file.delete()) {
                    this.f35182e.getLogger().mo30037c(SentryLevel.WARNING, "File can't be deleted: %s", file.getAbsolutePath());
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m31568s(SentryEnvelope sentryEnvelope, File file, long j10) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                this.f35183i.m32742a().mo30180b(sentryEnvelope, fileOutputStream);
                file.setLastModified(j10);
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
            this.f35182e.getLogger().mo30036b(SentryLevel.ERROR, "Failed to serialize the new envelope to the disk.", th3);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m31569t(File[] fileArr) {
        if (fileArr.length > 1) {
            Arrays.sort(fileArr, new Comparator() { // from class: io.sentry.cache.b
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return CacheStrategy.m31556l((File) obj, (File) obj2);
                }
            });
        }
    }
}
