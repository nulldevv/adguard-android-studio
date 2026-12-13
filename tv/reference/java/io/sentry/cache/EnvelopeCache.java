package io.sentry.cache;

import io.sentry.DateUtils;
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
/* JADX INFO: loaded from: classes2.dex */
public class EnvelopeCache extends CacheStrategy implements IEnvelopeCache {

    /* JADX INFO: renamed from: m */
    public final CountDownLatch f15335m;

    /* JADX INFO: renamed from: n */
    public final Map<SentryEnvelope, String> f15336n;

    public EnvelopeCache(SentryOptions sentryOptions, String str, int i9) {
        super(sentryOptions, str, i9);
        this.f15336n = new WeakHashMap();
        this.f15335m = new CountDownLatch(1);
    }

    /* JADX INFO: renamed from: C */
    public static File m17394C(String str) {
        return new File(str, "previous_session.json");
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ boolean m17395D(File file, String str) {
        return str.endsWith(".envelope");
    }

    /* JADX INFO: renamed from: x */
    public static IEnvelopeCache m17397x(SentryOptions sentryOptions) {
        String cacheDirPath = sentryOptions.getCacheDirPath();
        int maxCacheItems = sentryOptions.getMaxCacheItems();
        if (cacheDirPath != null) {
            return new EnvelopeCache(sentryOptions, cacheDirPath, maxCacheItems);
        }
        sentryOptions.getLogger().mo15857c(SentryLevel.WARNING, "cacheDirPath is null, returning NoOpEnvelopeCache", new Object[0]);
        return NoOpEnvelopeCache.m18439a();
    }

    /* JADX INFO: renamed from: z */
    public static File m17398z(String str) {
        return new File(str, "session.json");
    }

    /* JADX INFO: renamed from: A */
    public final synchronized File m17399A(SentryEnvelope sentryEnvelope) {
        String str;
        try {
            if (this.f15336n.containsKey(sentryEnvelope)) {
                str = this.f15336n.get(sentryEnvelope);
            } else {
                String str2 = UUID.randomUUID() + ".envelope";
                this.f15336n.put(sentryEnvelope, str2);
                str = str2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return new File(this.f15332j.getAbsolutePath(), str);
    }

    /* JADX INFO: renamed from: E */
    public final void m17400E(Hint hint) {
        Date dateM17632d;
        Object objM18543g = HintUtils.m18543g(hint);
        if (objM18543g instanceof AbnormalExit) {
            File fileM17394C = m17394C(this.f15332j.getAbsolutePath());
            if (!fileM17394C.exists()) {
                this.f15330e.getLogger().mo15857c(SentryLevel.DEBUG, "No previous session file to end.", new Object[0]);
                return;
            }
            ILogger logger = this.f15330e.getLogger();
            SentryLevel sentryLevel = SentryLevel.WARNING;
            logger.mo15857c(sentryLevel, "Previous session is not ended, we'd need to end it.", new Object[0]);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(fileM17394C), CacheStrategy.f15329l));
                try {
                    Session session = (Session) this.f15331i.m18562a().mo16001c(bufferedReader, Session.class);
                    if (session != null) {
                        AbnormalExit abnormalExit = (AbnormalExit) objM18543g;
                        Long lMo16494c = abnormalExit.mo16494c();
                        if (lMo16494c != null) {
                            dateM17632d = DateUtils.m17632d(lMo16494c.longValue());
                            Date dateM15989k = session.m15989k();
                            if (dateM15989k != null) {
                                if (dateM17632d.before(dateM15989k)) {
                                }
                            }
                            this.f15330e.getLogger().mo15857c(sentryLevel, "Abnormal exit happened before previous session start, not ending the session.", new Object[0]);
                            bufferedReader.close();
                            return;
                        }
                        dateM17632d = null;
                        session.m15995q(Session.b.Abnormal, null, true, abnormalExit.mo16496g());
                        session.m15982d(dateM17632d);
                        m17405J(fileM17394C, session);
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
                this.f15330e.getLogger().mo15856b(SentryLevel.ERROR, "Error processing previous session.", th3);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m17401F(File file, SentryEnvelope sentryEnvelope) {
        Iterable<SentryEnvelopeItem> iterableM15866c = sentryEnvelope.m15866c();
        if (!iterableM15866c.iterator().hasNext()) {
            this.f15330e.getLogger().mo15857c(SentryLevel.INFO, "Current envelope %s is empty", file.getAbsolutePath());
            return;
        }
        SentryEnvelopeItem next = iterableM15866c.iterator().next();
        if (!SentryItemType.Session.equals(next.m16377F().m16389b())) {
            this.f15330e.getLogger().mo15857c(SentryLevel.INFO, "Current envelope has a different envelope type %s", next.m16377F().m16389b());
            return;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(next.m16376E()), CacheStrategy.f15329l));
            try {
                Session session = (Session) this.f15331i.m18562a().mo16001c(bufferedReader, Session.class);
                if (session == null) {
                    this.f15330e.getLogger().mo15857c(SentryLevel.ERROR, "Item of type %s returned null by the parser.", next.m16377F().m16389b());
                } else {
                    m17405J(file, session);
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
            this.f15330e.getLogger().mo15856b(SentryLevel.ERROR, "Item failed to process.", th3);
        }
    }

    /* JADX INFO: renamed from: G */
    public boolean m17402G() {
        try {
            return this.f15335m.await(this.f15330e.getSessionFlushTimeoutMillis(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            this.f15330e.getLogger().mo15857c(SentryLevel.DEBUG, "Timed out waiting for previous session to flush.", new Object[0]);
            return false;
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m17403H() {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(this.f15330e.getCacheDirPath(), "last_crash"));
            try {
                fileOutputStream.write(DateUtils.m17635g(DateUtils.m17631c()).getBytes(CacheStrategy.f15329l));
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
            this.f15330e.getLogger().mo15856b(SentryLevel.ERROR, "Error writing the crash marker file to the disk", th3);
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m17404I(File file, SentryEnvelope sentryEnvelope) {
        if (file.exists()) {
            this.f15330e.getLogger().mo15857c(SentryLevel.DEBUG, "Overwriting envelope to offline storage: %s", file.getAbsolutePath());
            if (!file.delete()) {
                this.f15330e.getLogger().mo15857c(SentryLevel.ERROR, "Failed to delete: %s", file.getAbsolutePath());
            }
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                this.f15331i.m18562a().mo16000b(sentryEnvelope, fileOutputStream);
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
            this.f15330e.getLogger().mo15855a(SentryLevel.ERROR, th3, "Error writing Envelope %s to offline storage", file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m17405J(File file, Session session) {
        if (file.exists()) {
            this.f15330e.getLogger().mo15857c(SentryLevel.DEBUG, "Overwriting session to offline storage: %s", session.m15988j());
            if (!file.delete()) {
                this.f15330e.getLogger().mo15857c(SentryLevel.ERROR, "Failed to delete: %s", file.getAbsolutePath());
            }
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, CacheStrategy.f15329l));
                try {
                    this.f15331i.m18562a().mo15999a(session, bufferedWriter);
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
            this.f15330e.getLogger().mo15855a(SentryLevel.ERROR, th5, "Error writing Session to offline storage: %s", session.m15988j());
        }
    }

    /* JADX INFO: renamed from: S */
    public void mo16720S(SentryEnvelope sentryEnvelope, Hint hint) {
        Objects.m18574c(sentryEnvelope, "Envelope is required.");
        m17387r(m17407w());
        File fileM17398z = m17398z(this.f15332j.getAbsolutePath());
        File fileM17394C = m17394C(this.f15332j.getAbsolutePath());
        if (HintUtils.m18544h(hint, SessionEnd.class) && !fileM17398z.delete()) {
            this.f15330e.getLogger().mo15857c(SentryLevel.WARNING, "Current envelope doesn't exist.", new Object[0]);
        }
        if (HintUtils.m18544h(hint, AbnormalExit.class)) {
            m17400E(hint);
        }
        if (HintUtils.m18544h(hint, SessionStart.class)) {
            if (fileM17398z.exists()) {
                this.f15330e.getLogger().mo15857c(SentryLevel.WARNING, "Current session is not ended, we'd need to end it.", new Object[0]);
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(fileM17398z), CacheStrategy.f15329l));
                    try {
                        Session session = (Session) this.f15331i.m18562a().mo16001c(bufferedReader, Session.class);
                        if (session != null) {
                            m17405J(fileM17394C, session);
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
                    this.f15330e.getLogger().mo15856b(SentryLevel.ERROR, "Error processing session.", th3);
                }
            }
            m17401F(fileM17398z, sentryEnvelope);
            boolean zExists = new File(this.f15330e.getCacheDirPath(), ".sentry-native/last_crash").exists();
            if (!zExists) {
                File file = new File(this.f15330e.getCacheDirPath(), "last_crash");
                if (file.exists()) {
                    this.f15330e.getLogger().mo15857c(SentryLevel.INFO, "Crash marker file exists, crashedLastRun will return true.", new Object[0]);
                    if (!file.delete()) {
                        this.f15330e.getLogger().mo15857c(SentryLevel.ERROR, "Failed to delete the crash marker file. %s.", file.getAbsolutePath());
                    }
                    zExists = true;
                }
            }
            SentryCrashLastRunState.m18734a().m18735b(zExists);
            m17408y();
        }
        File fileM17399A = m17399A(sentryEnvelope);
        if (fileM17399A.exists()) {
            this.f15330e.getLogger().mo15857c(SentryLevel.WARNING, "Not adding Envelope to offline storage because it already exists: %s", fileM17399A.getAbsolutePath());
            return;
        }
        this.f15330e.getLogger().mo15857c(SentryLevel.DEBUG, "Adding Envelope to offline storage: %s", fileM17399A.getAbsolutePath());
        m17404I(fileM17399A, sentryEnvelope);
        if (HintUtils.m18544h(hint, UncaughtExceptionHandlerIntegration.C5708a.class)) {
            m17403H();
        }
    }

    @Override // java.lang.Iterable
    public Iterator<SentryEnvelope> iterator() {
        File[] fileArrM17407w = m17407w();
        ArrayList arrayList = new ArrayList(fileArrM17407w.length);
        for (File file : fileArrM17407w) {
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    arrayList.add(this.f15331i.m18562a().mo16002d(bufferedInputStream));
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
                this.f15330e.getLogger().mo15857c(SentryLevel.DEBUG, "Envelope file '%s' disappeared while converting all cached files to envelopes.", file.getAbsolutePath());
            } catch (IOException e9) {
                this.f15330e.getLogger().mo15856b(SentryLevel.ERROR, String.format("Error while reading cached envelope from file %s", file.getAbsolutePath()), e9);
            }
        }
        return arrayList.iterator();
    }

    @Override // io.sentry.cache.IEnvelopeCache
    /* JADX INFO: renamed from: o */
    public void mo17406o(SentryEnvelope sentryEnvelope) {
        Objects.m18574c(sentryEnvelope, "Envelope is required.");
        File fileM17399A = m17399A(sentryEnvelope);
        if (!fileM17399A.exists()) {
            this.f15330e.getLogger().mo15857c(SentryLevel.DEBUG, "Envelope was not cached: %s", fileM17399A.getAbsolutePath());
            return;
        }
        this.f15330e.getLogger().mo15857c(SentryLevel.DEBUG, "Discarding envelope from cache: %s", fileM17399A.getAbsolutePath());
        if (fileM17399A.delete()) {
            return;
        }
        this.f15330e.getLogger().mo15857c(SentryLevel.ERROR, "Failed to delete envelope: %s", fileM17399A.getAbsolutePath());
    }

    /* JADX INFO: renamed from: w */
    public final File[] m17407w() {
        File[] fileArrListFiles;
        return (!m17379e() || (fileArrListFiles = this.f15332j.listFiles(new FilenameFilter() { // from class: io.sentry.cache.e
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return EnvelopeCache.m17395D(file, str);
            }
        })) == null) ? new File[0] : fileArrListFiles;
    }

    /* JADX INFO: renamed from: y */
    public void m17408y() {
        this.f15335m.countDown();
    }
}
