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
/* JADX INFO: loaded from: classes2.dex */
public final class PreviousSessionFinalizer implements Runnable {

    /* JADX INFO: renamed from: j */
    public static final Charset f14244j = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: e */
    public final SentryOptions f14245e;

    /* JADX INFO: renamed from: i */
    public final IHub f14246i;

    public PreviousSessionFinalizer(SentryOptions sentryOptions, IHub iHub) {
        this.f14245e = sentryOptions;
        this.f14246i = iHub;
    }

    /* JADX INFO: renamed from: a */
    public final Date m16194a(File file) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), f14244j));
            try {
                String line = bufferedReader.readLine();
                this.f14245e.getLogger().mo15857c(SentryLevel.DEBUG, "Crash marker file has %s timestamp.", line);
                Date dateM17633e = DateUtils.m17633e(line);
                bufferedReader.close();
                return dateM17633e;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e9) {
            this.f14245e.getLogger().mo15856b(SentryLevel.ERROR, "Error reading the crash marker file.", e9);
            return null;
        } catch (IllegalArgumentException e10) {
            this.f14245e.getLogger().mo15855a(SentryLevel.ERROR, e10, "Error converting the crash timestamp.", new Object[0]);
            return null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        String cacheDirPath = this.f14245e.getCacheDirPath();
        if (cacheDirPath == null) {
            this.f14245e.getLogger().mo15857c(SentryLevel.INFO, "Cache dir is not set, not finalizing the previous session.", new Object[0]);
            return;
        }
        if (!this.f14245e.isEnableAutoSessionTracking()) {
            this.f14245e.getLogger().mo15857c(SentryLevel.DEBUG, "Session tracking is disabled, bailing from previous session finalizer.", new Object[0]);
            return;
        }
        IEnvelopeCache envelopeDiskCache = this.f14245e.getEnvelopeDiskCache();
        if ((envelopeDiskCache instanceof EnvelopeCache) && !((EnvelopeCache) envelopeDiskCache).m17402G()) {
            this.f14245e.getLogger().mo15857c(SentryLevel.WARNING, "Timed out waiting to flush previous session to its own file in session finalizer.", new Object[0]);
            return;
        }
        File fileM17394C = EnvelopeCache.m17394C(cacheDirPath);
        ISerializer serializer = this.f14245e.getSerializer();
        if (fileM17394C.exists()) {
            this.f14245e.getLogger().mo15857c(SentryLevel.WARNING, "Current session is not ended, we'd need to end it.", new Object[0]);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(fileM17394C), f14244j));
                try {
                    Session session = (Session) serializer.mo16001c(bufferedReader, Session.class);
                    if (session == null) {
                        this.f14245e.getLogger().mo15857c(SentryLevel.ERROR, "Stream from path %s resulted in a null envelope.", fileM17394C.getAbsolutePath());
                    } else {
                        File file = new File(this.f14245e.getCacheDirPath(), ".sentry-native/last_crash");
                        Date date = null;
                        if (file.exists()) {
                            this.f14245e.getLogger().mo15857c(SentryLevel.INFO, "Crash marker file exists, last Session is gonna be Crashed.", new Object[0]);
                            Date dateM16194a = m16194a(file);
                            if (!file.delete()) {
                                this.f14245e.getLogger().mo15857c(SentryLevel.ERROR, "Failed to delete the crash marker file. %s.", file.getAbsolutePath());
                            }
                            session.m15994p(Session.b.Crashed, null, true);
                            date = dateM16194a;
                        }
                        if (session.m15984f() == null) {
                            session.m15982d(date);
                        }
                        this.f14246i.m16136o(SentryEnvelope.m15864a(serializer, session, this.f14245e.getSdkVersion()));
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
                this.f14245e.getLogger().mo15856b(SentryLevel.ERROR, "Error processing previous session.", th3);
            }
            if (fileM17394C.delete()) {
                return;
            }
            this.f14245e.getLogger().mo15857c(SentryLevel.WARNING, "Failed to delete the previous session file.", new Object[0]);
        }
    }
}
