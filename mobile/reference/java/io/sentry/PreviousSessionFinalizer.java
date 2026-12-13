package io.sentry;

import io.sentry.cache.EnvelopeCache;
import io.sentry.cache.IEnvelopeCache;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Date;

/* JADX INFO: renamed from: io.sentry.T0, reason: use source file name */
/* JADX INFO: compiled from: PreviousSessionFinalizer.java */
/* JADX INFO: loaded from: classes3.dex */
public final class PreviousSessionFinalizer implements Runnable {

    /* JADX INFO: renamed from: j */
    public static final Charset f34096j = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: e */
    public final SentryOptions f34097e;

    /* JADX INFO: renamed from: i */
    public final IHub f34098i;

    public PreviousSessionFinalizer(SentryOptions sentryOptions, IHub iHub) {
        this.f34097e = sentryOptions;
        this.f34098i = iHub;
    }

    /* JADX INFO: renamed from: a */
    public final Date m30374a(File file) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), f34096j));
            try {
                String line = bufferedReader.readLine();
                this.f34097e.getLogger().mo30037c(SentryLevel.DEBUG, "Crash marker file has %s timestamp.", line);
                Date dateM31813e = DateUtils2.m31813e(line);
                bufferedReader.close();
                return dateM31813e;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e10) {
            this.f34097e.getLogger().mo30036b(SentryLevel.ERROR, "Error reading the crash marker file.", e10);
            return null;
        } catch (IllegalArgumentException e11) {
            this.f34097e.getLogger().mo30035a(SentryLevel.ERROR, e11, "Error converting the crash timestamp.", new Object[0]);
            return null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        String cacheDirPath = this.f34097e.getCacheDirPath();
        if (cacheDirPath == null) {
            this.f34097e.getLogger().mo30037c(SentryLevel.INFO, "Cache dir is not set, not finalizing the previous session.", new Object[0]);
            return;
        }
        if (!this.f34097e.isEnableAutoSessionTracking()) {
            this.f34097e.getLogger().mo30037c(SentryLevel.DEBUG, "Session tracking is disabled, bailing from previous session finalizer.", new Object[0]);
            return;
        }
        IEnvelopeCache envelopeDiskCache = this.f34097e.getEnvelopeDiskCache();
        if ((envelopeDiskCache instanceof EnvelopeCache) && !((EnvelopeCache) envelopeDiskCache).m31582G()) {
            this.f34097e.getLogger().mo30037c(SentryLevel.WARNING, "Timed out waiting to flush previous session to its own file in session finalizer.", new Object[0]);
            return;
        }
        File fileM31574B = EnvelopeCache.m31574B(cacheDirPath);
        ISerializer serializer = this.f34097e.getSerializer();
        if (fileM31574B.exists()) {
            this.f34097e.getLogger().mo30037c(SentryLevel.WARNING, "Current session is not ended, we'd need to end it.", new Object[0]);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(fileM31574B), f34096j));
                try {
                    Session session = (Session) serializer.mo30181c(bufferedReader, Session.class);
                    if (session == null) {
                        this.f34097e.getLogger().mo30037c(SentryLevel.ERROR, "Stream from path %s resulted in a null envelope.", fileM31574B.getAbsolutePath());
                    } else {
                        File file = new File(this.f34097e.getCacheDirPath(), ".sentry-native/last_crash");
                        Date date = null;
                        if (file.exists()) {
                            this.f34097e.getLogger().mo30037c(SentryLevel.INFO, "Crash marker file exists, last Session is gonna be Crashed.", new Object[0]);
                            Date dateM30374a = m30374a(file);
                            if (!file.delete()) {
                                this.f34097e.getLogger().mo30037c(SentryLevel.ERROR, "Failed to delete the crash marker file. %s.", file.getAbsolutePath());
                            }
                            session.m30174p(Session.b.Crashed, null, true);
                            date = dateM30374a;
                        }
                        if (session.m30164f() == null) {
                            session.m30162d(date);
                        }
                        this.f34098i.m30316o(SentryEnvelope.m30044a(serializer, session, this.f34097e.getSdkVersion()));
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
                this.f34097e.getLogger().mo30036b(SentryLevel.ERROR, "Error processing previous session.", th3);
            }
            if (fileM31574B.delete()) {
                return;
            }
            this.f34097e.getLogger().mo30037c(SentryLevel.WARNING, "Failed to delete the previous session file.", new Object[0]);
        }
    }
}
