package io.sentry.android.core;

import android.os.FileObserver;
import io.sentry.Hint;
import io.sentry.IEnvelopeSender;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.hints.ApplyScopeData;
import io.sentry.hints.Cached;
import io.sentry.hints.Flushable;
import io.sentry.hints.Resettable;
import io.sentry.hints.Retryable;
import io.sentry.hints.SubmissionResult;
import io.sentry.util.HintUtils;
import io.sentry.util.Objects;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.android.core.c0, reason: use source file name */
/* JADX INFO: compiled from: EnvelopeFileObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public final class EnvelopeFileObserver extends FileObserver {

    /* JADX INFO: renamed from: a */
    public final String f34471a;

    /* JADX INFO: renamed from: b */
    public final IEnvelopeSender f34472b;

    /* JADX INFO: renamed from: c */
    public final ILogger f34473c;

    /* JADX INFO: renamed from: d */
    public final long f34474d;

    /* JADX INFO: renamed from: io.sentry.android.core.c0$a */
    /* JADX INFO: compiled from: EnvelopeFileObserver.java */
    public static final class a implements Cached, Retryable, SubmissionResult, Flushable, ApplyScopeData, Resettable {

        /* JADX INFO: renamed from: a */
        public boolean f34475a;

        /* JADX INFO: renamed from: b */
        public boolean f34476b;

        /* JADX INFO: renamed from: c */
        public CountDownLatch f34477c;

        /* JADX INFO: renamed from: d */
        public final long f34478d;

        /* JADX INFO: renamed from: e */
        public final ILogger f34479e;

        public a(long j10, ILogger iLogger) {
            reset();
            this.f34478d = j10;
            this.f34479e = (ILogger) Objects.m32754c(iLogger, "ILogger is required.");
        }

        @Override // io.sentry.hints.Retryable
        /* JADX INFO: renamed from: a */
        public boolean mo30889a() {
            return this.f34475a;
        }

        @Override // io.sentry.hints.SubmissionResult
        /* JADX INFO: renamed from: b */
        public void mo30890b(boolean z9) {
            this.f34476b = z9;
            this.f34477c.countDown();
        }

        @Override // io.sentry.hints.Retryable
        /* JADX INFO: renamed from: c */
        public void mo30891c(boolean z9) {
            this.f34475a = z9;
        }

        @Override // io.sentry.hints.Flushable
        /* JADX INFO: renamed from: e */
        public boolean mo30892e() {
            try {
                return this.f34477c.await(this.f34478d, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                this.f34479e.mo30036b(SentryLevel.ERROR, "Exception while awaiting on lock.", e10);
                return false;
            }
        }

        @Override // io.sentry.hints.SubmissionResult
        /* JADX INFO: renamed from: f */
        public boolean mo30893f() {
            return this.f34476b;
        }

        @Override // io.sentry.hints.Resettable
        public void reset() {
            this.f34477c = new CountDownLatch(1);
            this.f34475a = false;
            this.f34476b = false;
        }
    }

    public EnvelopeFileObserver(String str, IEnvelopeSender iEnvelopeSender, ILogger iLogger, long j10) {
        super(str);
        this.f34471a = str;
        this.f34472b = (IEnvelopeSender) Objects.m32754c(iEnvelopeSender, "Envelope sender is required.");
        this.f34473c = (ILogger) Objects.m32754c(iLogger, "Logger is required.");
        this.f34474d = j10;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i10, String str) {
        if (str == null || i10 != 8) {
            return;
        }
        this.f34473c.mo30037c(SentryLevel.DEBUG, "onEvent fired for EnvelopeFileObserver with event type %d on path: %s for file %s.", Integer.valueOf(i10), this.f34471a, str);
        Hint hintM32721e = HintUtils.m32721e(new a(this.f34474d, this.f34473c));
        this.f34472b.mo30299a(this.f34471a + File.separator + str, hintM32721e);
    }
}
