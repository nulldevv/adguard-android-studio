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
/* JADX INFO: loaded from: classes2.dex */
public abstract class CacheStrategy {

    /* JADX INFO: renamed from: l */
    public static final Charset f15329l = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: e */
    public SentryOptions f15330e;

    /* JADX INFO: renamed from: i */
    public final LazyEvaluator<ISerializer> f15331i = new LazyEvaluator<>(new LazyEvaluator.a() { // from class: io.sentry.cache.a
        @Override // io.sentry.util.LazyEvaluator.a
        /* JADX INFO: renamed from: a */
        public final Object mo16045a() {
            return this.f15328a.m17383k();
        }
    });

    /* JADX INFO: renamed from: j */
    public final File f15332j;

    /* JADX INFO: renamed from: k */
    public final int f15333k;

    public CacheStrategy(SentryOptions sentryOptions, String str, int i9) {
        Objects.m18574c(str, "Directory is required.");
        this.f15330e = (SentryOptions) Objects.m18574c(sentryOptions, "SentryOptions is required.");
        this.f15332j = new File(str);
        this.f15333k = i9;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ int m17376l(File file, File file2) {
        return Long.compare(file.lastModified(), file2.lastModified());
    }

    /* JADX INFO: renamed from: c */
    public final SentryEnvelope m17377c(SentryEnvelope sentryEnvelope, SentryEnvelopeItem sentryEnvelopeItem) {
        ArrayList arrayList = new ArrayList();
        Iterator<SentryEnvelopeItem> it = sentryEnvelope.m15866c().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add(sentryEnvelopeItem);
        return new SentryEnvelope(sentryEnvelope.m15865b(), arrayList);
    }

    /* JADX INFO: renamed from: d */
    public final Session m17378d(SentryEnvelope sentryEnvelope) {
        for (SentryEnvelopeItem sentryEnvelopeItem : sentryEnvelope.m15866c()) {
            if (m17380g(sentryEnvelopeItem)) {
                return m17386q(sentryEnvelopeItem);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m17379e() {
        if (this.f15332j.isDirectory() && this.f15332j.canWrite() && this.f15332j.canRead()) {
            return true;
        }
        this.f15330e.getLogger().mo15857c(SentryLevel.ERROR, "The directory for caching files is inaccessible.: %s", this.f15332j.getAbsolutePath());
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m17380g(SentryEnvelopeItem sentryEnvelopeItem) {
        if (sentryEnvelopeItem == null) {
            return false;
        }
        return sentryEnvelopeItem.m16377F().m16389b().equals(SentryItemType.Session);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m17381h(SentryEnvelope sentryEnvelope) {
        return sentryEnvelope.m15866c().iterator().hasNext();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m17382j(Session session) {
        return session.m15990l().equals(Session.b.Ok) && session.m15988j() != null;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ISerializer m17383k() {
        return this.f15330e.getSerializer();
    }

    /* JADX INFO: renamed from: n */
    public final void m17384n(File file, File[] fileArr) {
        Boolean boolM15985g;
        SentryEnvelopeItem sentryEnvelopeItemM16326C;
        Session sessionM17386q;
        SentryEnvelope sentryEnvelopeM17385p = m17385p(file);
        if (sentryEnvelopeM17385p == null || !m17381h(sentryEnvelopeM17385p)) {
            return;
        }
        this.f15330e.getClientReportRecorder().mo17446b(DiscardReason.CACHE_OVERFLOW, sentryEnvelopeM17385p);
        Session sessionM17378d = m17378d(sentryEnvelopeM17385p);
        if (sessionM17378d == null || !m17382j(sessionM17378d) || (boolM15985g = sessionM17378d.m15985g()) == null || !boolM15985g.booleanValue()) {
            return;
        }
        for (File file2 : fileArr) {
            SentryEnvelope sentryEnvelopeM17385p2 = m17385p(file2);
            if (sentryEnvelopeM17385p2 != null && m17381h(sentryEnvelopeM17385p2)) {
                Iterator<SentryEnvelopeItem> it = sentryEnvelopeM17385p2.m15866c().iterator();
                while (true) {
                    sentryEnvelopeItemM16326C = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    SentryEnvelopeItem next = it.next();
                    if (m17380g(next) && (sessionM17386q = m17386q(next)) != null && m17382j(sessionM17386q)) {
                        Boolean boolM15985g2 = sessionM17386q.m15985g();
                        if (boolM15985g2 != null && boolM15985g2.booleanValue()) {
                            this.f15330e.getLogger().mo15857c(SentryLevel.ERROR, "Session %s has 2 times the init flag.", sessionM17378d.m15988j());
                            return;
                        }
                        if (sessionM17378d.m15988j() != null && sessionM17378d.m15988j().equals(sessionM17386q.m15988j())) {
                            sessionM17386q.m15992n();
                            try {
                                sentryEnvelopeItemM16326C = SentryEnvelopeItem.m16326C(this.f15331i.m18562a(), sessionM17386q);
                                it.remove();
                                break;
                            } catch (IOException e9) {
                                this.f15330e.getLogger().mo15855a(SentryLevel.ERROR, e9, "Failed to create new envelope item for the session %s", sessionM17378d.m15988j());
                                break;
                            }
                        }
                    }
                }
                if (sentryEnvelopeItemM16326C != null) {
                    SentryEnvelope sentryEnvelopeM17377c = m17377c(sentryEnvelopeM17385p2, sentryEnvelopeItemM16326C);
                    long jLastModified = file2.lastModified();
                    if (!file2.delete()) {
                        this.f15330e.getLogger().mo15857c(SentryLevel.WARNING, "File can't be deleted: %s", file2.getAbsolutePath());
                    }
                    m17388s(sentryEnvelopeM17377c, file2, jLastModified);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final SentryEnvelope m17385p(File file) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                SentryEnvelope sentryEnvelopeMo16002d = this.f15331i.m18562a().mo16002d(bufferedInputStream);
                bufferedInputStream.close();
                return sentryEnvelopeMo16002d;
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e9) {
            this.f15330e.getLogger().mo15856b(SentryLevel.ERROR, "Failed to deserialize the envelope.", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public final Session m17386q(SentryEnvelopeItem sentryEnvelopeItem) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(sentryEnvelopeItem.m16376E()), f15329l));
            try {
                Session session = (Session) this.f15331i.m18562a().mo16001c(bufferedReader, Session.class);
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
            this.f15330e.getLogger().mo15856b(SentryLevel.ERROR, "Failed to deserialize the session.", th3);
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    public void m17387r(File[] fileArr) {
        int length = fileArr.length;
        if (length >= this.f15333k) {
            this.f15330e.getLogger().mo15857c(SentryLevel.WARNING, "Cache folder if full (respecting maxSize). Rotating files", new Object[0]);
            int i9 = (length - this.f15333k) + 1;
            m17389t(fileArr);
            File[] fileArr2 = (File[]) Arrays.copyOfRange(fileArr, i9, length);
            for (int i10 = 0; i10 < i9; i10++) {
                File file = fileArr[i10];
                m17384n(file, fileArr2);
                if (!file.delete()) {
                    this.f15330e.getLogger().mo15857c(SentryLevel.WARNING, "File can't be deleted: %s", file.getAbsolutePath());
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m17388s(SentryEnvelope sentryEnvelope, File file, long j9) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                this.f15331i.m18562a().mo16000b(sentryEnvelope, fileOutputStream);
                file.setLastModified(j9);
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
            this.f15330e.getLogger().mo15856b(SentryLevel.ERROR, "Failed to serialize the new envelope to the disk.", th3);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m17389t(File[] fileArr) {
        if (fileArr.length > 1) {
            Arrays.sort(fileArr, new Comparator() { // from class: io.sentry.cache.b
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return CacheStrategy.m17376l((File) obj, (File) obj2);
                }
            });
        }
    }
}
