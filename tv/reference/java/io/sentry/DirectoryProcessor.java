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
/* JADX INFO: loaded from: classes2.dex */
public abstract class DirectoryProcessor {

    /* JADX INFO: renamed from: a */
    public final IHub f15569a;

    /* JADX INFO: renamed from: b */
    public final ILogger f15570b;

    /* JADX INFO: renamed from: c */
    public final long f15571c;

    /* JADX INFO: renamed from: d */
    public final Queue<String> f15572d;

    /* JADX INFO: renamed from: io.sentry.p$a */
    /* JADX INFO: compiled from: DirectoryProcessor.java */
    public static final class a implements Cached, Retryable, SubmissionResult, Flushable, Enqueable {

        /* JADX INFO: renamed from: a */
        public boolean f15573a = false;

        /* JADX INFO: renamed from: b */
        public boolean f15574b = false;

        /* JADX INFO: renamed from: c */
        public final CountDownLatch f15575c = new CountDownLatch(1);

        /* JADX INFO: renamed from: d */
        public final long f15576d;

        /* JADX INFO: renamed from: e */
        public final ILogger f15577e;

        /* JADX INFO: renamed from: f */
        public final String f15578f;

        /* JADX INFO: renamed from: g */
        public final Queue<String> f15579g;

        public a(long j9, ILogger iLogger, String str, Queue<String> queue) {
            this.f15576d = j9;
            this.f15578f = str;
            this.f15579g = queue;
            this.f15577e = iLogger;
        }

        @Override // io.sentry.hints.Retryable
        /* JADX INFO: renamed from: a */
        public boolean mo16709a() {
            return this.f15573a;
        }

        @Override // io.sentry.hints.SubmissionResult
        /* JADX INFO: renamed from: b */
        public void mo16710b(boolean z9) {
            this.f15574b = z9;
            this.f15575c.countDown();
        }

        @Override // io.sentry.hints.Retryable
        /* JADX INFO: renamed from: c */
        public void mo16711c(boolean z9) {
            this.f15573a = z9;
        }

        @Override // io.sentry.hints.Enqueable
        /* JADX INFO: renamed from: d */
        public void mo17562d() {
            this.f15579g.add(this.f15578f);
        }

        @Override // io.sentry.hints.Flushable
        /* JADX INFO: renamed from: e */
        public boolean mo16712e() {
            try {
                return this.f15575c.await(this.f15576d, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e9) {
                Thread.currentThread().interrupt();
                this.f15577e.mo15856b(SentryLevel.ERROR, "Exception while awaiting on lock.", e9);
                return false;
            }
        }

        @Override // io.sentry.hints.SubmissionResult
        /* JADX INFO: renamed from: f */
        public boolean mo16713f() {
            return this.f15574b;
        }
    }

    public DirectoryProcessor(IHub iHub, ILogger iLogger, long j9, int i9) {
        this.f15569a = iHub;
        this.f15570b = iLogger;
        this.f15571c = j9;
        this.f15572d = SynchronizedQueue.m16195c(new CircularFifoQueue(i9));
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo16156c(String str);

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean m17709d(File file, String str) {
        return mo16156c(str);
    }

    /* JADX INFO: renamed from: e */
    public void mo16157e(File file) {
        try {
            ILogger iLogger = this.f15570b;
            SentryLevel sentryLevel = SentryLevel.DEBUG;
            iLogger.mo15857c(sentryLevel, "Processing dir. %s", file.getAbsolutePath());
            if (!file.exists()) {
                this.f15570b.mo15857c(SentryLevel.WARNING, "Directory '%s' doesn't exist. No cached events to send.", file.getAbsolutePath());
                return;
            }
            if (!file.isDirectory()) {
                this.f15570b.mo15857c(SentryLevel.ERROR, "Cache dir %s is not a directory.", file.getAbsolutePath());
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                this.f15570b.mo15857c(SentryLevel.ERROR, "Cache dir %s is null.", file.getAbsolutePath());
                return;
            }
            File[] fileArrListFiles2 = file.listFiles(new FilenameFilter() { // from class: io.sentry.o
                @Override // java.io.FilenameFilter
                public final boolean accept(File file2, String str) {
                    return this.f15565a.m17709d(file2, str);
                }
            });
            this.f15570b.mo15857c(sentryLevel, "Processing %d items from cache dir %s", Integer.valueOf(fileArrListFiles2 != null ? fileArrListFiles2.length : 0), file.getAbsolutePath());
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    String absolutePath = file2.getAbsolutePath();
                    if (this.f15572d.contains(absolutePath)) {
                        this.f15570b.mo15857c(SentryLevel.DEBUG, "File '%s' has already been processed so it will not be processed again.", absolutePath);
                    } else {
                        RateLimiter rateLimiterMo16021d = this.f15569a.mo16021d();
                        if (rateLimiterMo16021d != null && rateLimiterMo16021d.m18455N(DataCategory.All)) {
                            this.f15570b.mo15857c(SentryLevel.INFO, "DirectoryProcessor, rate limiting active.", new Object[0]);
                            return;
                        } else {
                            this.f15570b.mo15857c(SentryLevel.DEBUG, "Processing file: %s", absolutePath);
                            mo16158f(file2, HintUtils.m18541e(new a(this.f15571c, this.f15570b, absolutePath, this.f15572d)));
                            Thread.sleep(100L);
                        }
                    }
                } else {
                    this.f15570b.mo15857c(SentryLevel.DEBUG, "File %s is not a File.", file2.getAbsolutePath());
                }
            }
        } catch (Throwable th) {
            this.f15570b.mo15855a(SentryLevel.ERROR, th, "Failed processing '%s'", file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo16158f(File file, Hint hint);
}
