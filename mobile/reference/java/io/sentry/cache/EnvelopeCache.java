package io.sentry.cache;

import io.sentry.DateUtils2;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.SentryCrashLastRunState;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEnvelopeItem;
import io.sentry.SentryItemType;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.UncaughtExceptionHandlerIntegration;
import io.sentry.hints.AbnormalExit;
import io.sentry.hints.SessionEnd;
import io.sentry.hints.SessionStart;
import io.sentry.transport.NoOpEnvelopeCache;
import io.sentry.util.HintUtils;
import io.sentry.util.Objects;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.cache.f, reason: use source file name */
/* JADX INFO: compiled from: EnvelopeCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class EnvelopeCache extends CacheStrategy implements IEnvelopeCache {

    /* JADX INFO: renamed from: m */
    public final CountDownLatch f35187m;

    /* JADX INFO: renamed from: n */
    public final Map<SentryEnvelope, String> f35188n;

    public EnvelopeCache(SentryOptions sentryOptions, String str, int i10) {
        super(sentryOptions, str, i10);
        this.f35188n = new WeakHashMap();
        this.f35187m = new CountDownLatch(1);
    }

    /* JADX INFO: renamed from: B */
    public static File m31574B(String str) {
        return new File(str, "previous_session.json");
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ boolean m31575C(File file, String str) {
        return str.endsWith(".envelope");
    }

    /* JADX INFO: renamed from: x */
    public static IEnvelopeCache m31577x(SentryOptions sentryOptions) {
        String cacheDirPath = sentryOptions.getCacheDirPath();
        int maxCacheItems = sentryOptions.getMaxCacheItems();
        if (cacheDirPath != null) {
            return new EnvelopeCache(sentryOptions, cacheDirPath, maxCacheItems);
        }
        sentryOptions.getLogger().mo30037c(SentryLevel.WARNING, "cacheDirPath is null, returning NoOpEnvelopeCache", new Object[0]);
        return NoOpEnvelopeCache.m32619a();
    }

    /* JADX INFO: renamed from: z */
    public static File m31578z(String str) {
        return new File(str, "session.json");
    }

    /* JADX INFO: renamed from: A */
    public final synchronized File m31579A(SentryEnvelope sentryEnvelope) {
        String str;
        try {
            if (this.f35188n.containsKey(sentryEnvelope)) {
                str = this.f35188n.get(sentryEnvelope);
            } else {
                String str2 = UUID.randomUUID() + ".envelope";
                this.f35188n.put(sentryEnvelope, str2);
                str = str2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return new File(this.f35184j.getAbsolutePath(), str);
    }

    /* JADX INFO: renamed from: E */
    public final void m31580E(Hint hint) {
        Date dateM31812d;
        Object objM32723g = HintUtils.m32723g(hint);
        if (objM32723g instanceof AbnormalExit) {
            File fileM31574B = m31574B(this.f35184j.getAbsolutePath());
            if (!fileM31574B.exists()) {
                this.f35182e.getLogger().mo30037c(SentryLevel.DEBUG, "No previous session file to end.", new Object[0]);
                return;
            }
            ILogger logger = this.f35182e.getLogger();
            SentryLevel sentryLevel = SentryLevel.WARNING;
            logger.mo30037c(sentryLevel, "Previous session is not ended, we'd need to end it.", new Object[0]);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(fileM31574B), CacheStrategy.f35181l));
                try {
                    Session session = (Session) this.f35183i.m32742a().mo30181c(bufferedReader, Session.class);
                    if (session != null) {
                        AbnormalExit abnormalExit = (AbnormalExit) objM32723g;
                        Long lMo30674c = abnormalExit.mo30674c();
                        if (lMo30674c != null) {
                            dateM31812d = DateUtils2.m31812d(lMo30674c.longValue());
                            Date dateM30169k = session.m30169k();
                            if (dateM30169k != null) {
                                if (dateM31812d.before(dateM30169k)) {
                                }
                            }
                            this.f35182e.getLogger().mo30037c(sentryLevel, "Abnormal exit happened before previous session start, not ending the session.", new Object[0]);
                            bufferedReader.close();
                            return;
                        }
                        dateM31812d = null;
                        session.m30175q(Session.b.Abnormal, null, true, abnormalExit.mo30676g());
                        session.m30162d(dateM31812d);
                        m31585J(fileM31574B, session);
                    }
                    bufferedReader.close();
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                this.f35182e.getLogger().mo30036b(SentryLevel.ERROR, "Error processing previous session.", th3);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m31581F(File file, SentryEnvelope sentryEnvelope) {
        Iterable<SentryEnvelopeItem> iterableM30046c = sentryEnvelope.m30046c();
        if (!iterableM30046c.iterator().hasNext()) {
            this.f35182e.getLogger().mo30037c(SentryLevel.INFO, "Current envelope %s is empty", file.getAbsolutePath());
            return;
        }
        SentryEnvelopeItem next = iterableM30046c.iterator().next();
        if (!SentryItemType.Session.equals(next.m30557F().m30569b())) {
            this.f35182e.getLogger().mo30037c(SentryLevel.INFO, "Current envelope has a different envelope type %s", next.m30557F().m30569b());
            return;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(next.m30556E()), CacheStrategy.f35181l));
            try {
                Session session = (Session) this.f35183i.m32742a().mo30181c(bufferedReader, Session.class);
                if (session == null) {
                    this.f35182e.getLogger().mo30037c(SentryLevel.ERROR, "Item of type %s returned null by the parser.", next.m30557F().m30569b());
                } else {
                    m31585J(file, session);
                }
                bufferedReader.close();
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            this.f35182e.getLogger().mo30036b(SentryLevel.ERROR, "Item failed to process.", th3);
        }
    }

    /* JADX INFO: renamed from: G */
    public boolean m31582G() {
        try {
            return this.f35187m.await(this.f35182e.getSessionFlushTimeoutMillis(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            this.f35182e.getLogger().mo30037c(SentryLevel.DEBUG, "Timed out waiting for previous session to flush.", new Object[0]);
            return false;
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m31583H() {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(this.f35182e.getCacheDirPath(), "last_crash"));
            try {
                fileOutputStream.write(DateUtils2.m31815g(DateUtils2.m31811c()).getBytes(CacheStrategy.f35181l));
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
            this.f35182e.getLogger().mo30036b(SentryLevel.ERROR, "Error writing the crash marker file to the disk", th3);
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m31584I(File file, SentryEnvelope sentryEnvelope) {
        if (file.exists()) {
            this.f35182e.getLogger().mo30037c(SentryLevel.DEBUG, "Overwriting envelope to offline storage: %s", file.getAbsolutePath());
            if (!file.delete()) {
                this.f35182e.getLogger().mo30037c(SentryLevel.ERROR, "Failed to delete: %s", file.getAbsolutePath());
            }
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                this.f35183i.m32742a().mo30180b(sentryEnvelope, fileOutputStream);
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
            this.f35182e.getLogger().mo30035a(SentryLevel.ERROR, th3, "Error writing Envelope %s to offline storage", file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m31585J(File file, Session session) {
        if (file.exists()) {
            this.f35182e.getLogger().mo30037c(SentryLevel.DEBUG, "Overwriting session to offline storage: %s", session.m30168j());
            if (!file.delete()) {
                this.f35182e.getLogger().mo30037c(SentryLevel.ERROR, "Failed to delete: %s", file.getAbsolutePath());
            }
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, CacheStrategy.f35181l));
                try {
                    this.f35183i.m32742a().mo30179a(session, bufferedWriter);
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
        } catch (Throwable th5) {
            this.f35182e.getLogger().mo30035a(SentryLevel.ERROR, th5, "Error writing Session to offline storage: %s", session.m30168j());
        }
    }

    /* JADX INFO: renamed from: R */
    public void mo30900R(SentryEnvelope sentryEnvelope, Hint hint) {
        Objects.m32754c(sentryEnvelope, "Envelope is required.");
        m31567r(m31587w());
        File fileM31578z = m31578z(this.f35184j.getAbsolutePath());
        File fileM31574B = m31574B(this.f35184j.getAbsolutePath());
        if (HintUtils.m32724h(hint, SessionEnd.class) && !fileM31578z.delete()) {
            this.f35182e.getLogger().mo30037c(SentryLevel.WARNING, "Current envelope doesn't exist.", new Object[0]);
        }
        if (HintUtils.m32724h(hint, AbnormalExit.class)) {
            m31580E(hint);
        }
        if (HintUtils.m32724h(hint, SessionStart.class)) {
            if (fileM31578z.exists()) {
                this.f35182e.getLogger().mo30037c(SentryLevel.WARNING, "Current session is not ended, we'd need to end it.", new Object[0]);
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(fileM31578z), CacheStrategy.f35181l));
                    try {
                        Session session = (Session) this.f35183i.m32742a().mo30181c(bufferedReader, Session.class);
                        if (session != null) {
                            m31585J(fileM31574B, session);
                        }
                        bufferedReader.close();
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    this.f35182e.getLogger().mo30036b(SentryLevel.ERROR, "Error processing session.", th3);
                }
            }
            m31581F(fileM31578z, sentryEnvelope);
            boolean zExists = new File(this.f35182e.getCacheDirPath(), ".sentry-native/last_crash").exists();
            if (!zExists) {
                File file = new File(this.f35182e.getCacheDirPath(), "last_crash");
                if (file.exists()) {
                    this.f35182e.getLogger().mo30037c(SentryLevel.INFO, "Crash marker file exists, crashedLastRun will return true.", new Object[0]);
                    if (!file.delete()) {
                        this.f35182e.getLogger().mo30037c(SentryLevel.ERROR, "Failed to delete the crash marker file. %s.", file.getAbsolutePath());
                    }
                    zExists = true;
                }
            }
            SentryCrashLastRunState.m32914a().m32915b(zExists);
            m31588y();
        }
        File fileM31579A = m31579A(sentryEnvelope);
        if (fileM31579A.exists()) {
            this.f35182e.getLogger().mo30037c(SentryLevel.WARNING, "Not adding Envelope to offline storage because it already exists: %s", fileM31579A.getAbsolutePath());
            return;
        }
        this.f35182e.getLogger().mo30037c(SentryLevel.DEBUG, "Adding Envelope to offline storage: %s", fileM31579A.getAbsolutePath());
        m31584I(fileM31579A, sentryEnvelope);
        if (HintUtils.m32724h(hint, UncaughtExceptionHandlerIntegration.C8623a.class)) {
            m31583H();
        }
    }

    @Override // java.lang.Iterable
    public Iterator<SentryEnvelope> iterator() {
        File[] fileArrM31587w = m31587w();
        ArrayList arrayList = new ArrayList(fileArrM31587w.length);
        for (File file : fileArrM31587w) {
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    arrayList.add(this.f35183i.m32742a().mo30182d(bufferedInputStream));
                    bufferedInputStream.close();
                } catch (Throwable th) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused) {
                this.f35182e.getLogger().mo30037c(SentryLevel.DEBUG, "Envelope file '%s' disappeared while converting all cached files to envelopes.", file.getAbsolutePath());
            } catch (IOException e10) {
                this.f35182e.getLogger().mo30036b(SentryLevel.ERROR, String.format("Error while reading cached envelope from file %s", file.getAbsolutePath()), e10);
            }
        }
        return arrayList.iterator();
    }

    @Override // io.sentry.cache.IEnvelopeCache
    /* JADX INFO: renamed from: p */
    public void mo31586p(SentryEnvelope sentryEnvelope) {
        Objects.m32754c(sentryEnvelope, "Envelope is required.");
        File fileM31579A = m31579A(sentryEnvelope);
        if (!fileM31579A.exists()) {
            this.f35182e.getLogger().mo30037c(SentryLevel.DEBUG, "Envelope was not cached: %s", fileM31579A.getAbsolutePath());
            return;
        }
        this.f35182e.getLogger().mo30037c(SentryLevel.DEBUG, "Discarding envelope from cache: %s", fileM31579A.getAbsolutePath());
        if (fileM31579A.delete()) {
            return;
        }
        this.f35182e.getLogger().mo30037c(SentryLevel.ERROR, "Failed to delete envelope: %s", fileM31579A.getAbsolutePath());
    }

    /* JADX INFO: renamed from: w */
    public final File[] m31587w() {
        File[] fileArrListFiles;
        return (!m31559e() || (fileArrListFiles = this.f35184j.listFiles(new FilenameFilter() { // from class: io.sentry.cache.e
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return EnvelopeCache.m31575C(file, str);
            }
        })) == null) ? new File[0] : fileArrListFiles;
    }

    /* JADX INFO: renamed from: y */
    public void m31588y() {
        this.f35187m.countDown();
    }
}
