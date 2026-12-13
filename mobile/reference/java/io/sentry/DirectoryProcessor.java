package io.sentry;

import io.sentry.hints.Cached;
import io.sentry.hints.Enqueable;
import io.sentry.hints.Flushable;
import io.sentry.hints.Retryable;
import io.sentry.hints.SubmissionResult;
import io.sentry.transport.RateLimiter;
import io.sentry.util.HintUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Queue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.p, reason: use source file name */
/* JADX INFO: compiled from: DirectoryProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DirectoryProcessor {

    /* JADX INFO: renamed from: a */
    public final IHub f35421a;

    /* JADX INFO: renamed from: b */
    public final ILogger f35422b;

    /* JADX INFO: renamed from: c */
    public final long f35423c;

    /* JADX INFO: renamed from: d */
    public final Queue<String> f35424d;

    /* JADX INFO: renamed from: io.sentry.p$a */
    /* JADX INFO: compiled from: DirectoryProcessor.java */
    public static final class a implements Cached, Retryable, SubmissionResult, Flushable, Enqueable {

        /* JADX INFO: renamed from: a */
        public boolean f35425a = false;

        /* JADX INFO: renamed from: b */
        public boolean f35426b = false;

        /* JADX INFO: renamed from: c */
        public final CountDownLatch f35427c = new CountDownLatch(1);

        /* JADX INFO: renamed from: d */
        public final long f35428d;

        /* JADX INFO: renamed from: e */
        public final ILogger f35429e;

        /* JADX INFO: renamed from: f */
        public final String f35430f;

        /* JADX INFO: renamed from: g */
        public final Queue<String> f35431g;

        public a(long j10, ILogger iLogger, String str, Queue<String> queue) {
            this.f35428d = j10;
            this.f35430f = str;
            this.f35431g = queue;
            this.f35429e = iLogger;
        }

        @Override // io.sentry.hints.Retryable
        /* JADX INFO: renamed from: a */
        public boolean mo30889a() {
            return this.f35425a;
        }

        @Override // io.sentry.hints.SubmissionResult
        /* JADX INFO: renamed from: b */
        public void mo30890b(boolean z9) {
            this.f35426b = z9;
            this.f35427c.countDown();
        }

        @Override // io.sentry.hints.Retryable
        /* JADX INFO: renamed from: c */
        public void mo30891c(boolean z9) {
            this.f35425a = z9;
        }

        @Override // io.sentry.hints.Enqueable
        /* JADX INFO: renamed from: d */
        public void mo31742d() {
            this.f35431g.add(this.f35430f);
        }

        @Override // io.sentry.hints.Flushable
        /* JADX INFO: renamed from: e */
        public boolean mo30892e() {
            try {
                return this.f35427c.await(this.f35428d, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                this.f35429e.mo30036b(SentryLevel.ERROR, "Exception while awaiting on lock.", e10);
                return false;
            }
        }

        @Override // io.sentry.hints.SubmissionResult
        /* JADX INFO: renamed from: f */
        public boolean mo30893f() {
            return this.f35426b;
        }
    }

    public DirectoryProcessor(IHub iHub, ILogger iLogger, long j10, int i10) {
        this.f35421a = iHub;
        this.f35422b = iLogger;
        this.f35423c = j10;
        this.f35424d = SynchronizedQueue.m30375c(new CircularFifoQueue(i10));
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo30336c(String str);

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean m31889d(File file, String str) {
        return mo30336c(str);
    }

    /* JADX INFO: renamed from: e */
    public void mo30337e(File file) {
        try {
            ILogger iLogger = this.f35422b;
            SentryLevel sentryLevel = SentryLevel.DEBUG;
            iLogger.mo30037c(sentryLevel, "Processing dir. %s", file.getAbsolutePath());
            if (!file.exists()) {
                this.f35422b.mo30037c(SentryLevel.WARNING, "Directory '%s' doesn't exist. No cached events to send.", file.getAbsolutePath());
                return;
            }
            if (!file.isDirectory()) {
                this.f35422b.mo30037c(SentryLevel.ERROR, "Cache dir %s is not a directory.", file.getAbsolutePath());
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                this.f35422b.mo30037c(SentryLevel.ERROR, "Cache dir %s is null.", file.getAbsolutePath());
                return;
            }
            File[] fileArrListFiles2 = file.listFiles(new FilenameFilter() { // from class: io.sentry.o
                @Override // java.io.FilenameFilter
                public final boolean accept(File file2, String str) {
                    return this.f35417a.m31889d(file2, str);
                }
            });
            this.f35422b.mo30037c(sentryLevel, "Processing %d items from cache dir %s", Integer.valueOf(fileArrListFiles2 != null ? fileArrListFiles2.length : 0), file.getAbsolutePath());
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    String absolutePath = file2.getAbsolutePath();
                    if (this.f35424d.contains(absolutePath)) {
                        this.f35422b.mo30037c(SentryLevel.DEBUG, "File '%s' has already been processed so it will not be processed again.", absolutePath);
                    } else {
                        RateLimiter rateLimiterMo30201d = this.f35421a.mo30201d();
                        if (rateLimiterMo30201d != null && rateLimiterMo30201d.m32635N(DataCategory.All)) {
                            this.f35422b.mo30037c(SentryLevel.INFO, "DirectoryProcessor, rate limiting active.", new Object[0]);
                            return;
                        } else {
                            this.f35422b.mo30037c(SentryLevel.DEBUG, "Processing file: %s", absolutePath);
                            mo30338f(file2, HintUtils.m32721e(new a(this.f35423c, this.f35422b, absolutePath, this.f35424d)));
                            Thread.sleep(100L);
                        }
                    }
                } else {
                    this.f35422b.mo30037c(SentryLevel.DEBUG, "File %s is not a File.", file2.getAbsolutePath());
                }
            }
        } catch (Throwable th) {
            this.f35422b.mo30035a(SentryLevel.ERROR, th, "Failed processing '%s'", file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo30338f(File file, Hint hint);
}
