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
/* JADX INFO: loaded from: classes2.dex */
public final class EnvelopeFileObserver extends FileObserver {

    /* JADX INFO: renamed from: a */
    public final String f14619a;

    /* JADX INFO: renamed from: b */
    public final IEnvelopeSender f14620b;

    /* JADX INFO: renamed from: c */
    public final ILogger f14621c;

    /* JADX INFO: renamed from: d */
    public final long f14622d;

    /* JADX INFO: renamed from: io.sentry.android.core.c0$a */
    /* JADX INFO: compiled from: EnvelopeFileObserver.java */
    public static final class a implements Cached, Retryable, SubmissionResult, Flushable, ApplyScopeData, Resettable {

        /* JADX INFO: renamed from: a */
        public boolean f14623a;

        /* JADX INFO: renamed from: b */
        public boolean f14624b;

        /* JADX INFO: renamed from: c */
        public CountDownLatch f14625c;

        /* JADX INFO: renamed from: d */
        public final long f14626d;

        /* JADX INFO: renamed from: e */
        public final ILogger f14627e;

        public a(long j9, ILogger iLogger) {
            reset();
            this.f14626d = j9;
            this.f14627e = (ILogger) Objects.m18574c(iLogger, "ILogger is required.");
        }

        @Override // io.sentry.hints.Retryable
        /* JADX INFO: renamed from: a */
        public boolean mo16709a() {
            return this.f14623a;
        }

        @Override // io.sentry.hints.SubmissionResult
        /* JADX INFO: renamed from: b */
        public void mo16710b(boolean z9) {
            this.f14624b = z9;
            this.f14625c.countDown();
        }

        @Override // io.sentry.hints.Retryable
        /* JADX INFO: renamed from: c */
        public void mo16711c(boolean z9) {
            this.f14623a = z9;
        }

        @Override // io.sentry.hints.Flushable
        /* JADX INFO: renamed from: e */
        public boolean mo16712e() {
            try {
                return this.f14625c.await(this.f14626d, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e9) {
                Thread.currentThread().interrupt();
                this.f14627e.mo15856b(SentryLevel.ERROR, "Exception while awaiting on lock.", e9);
                return false;
            }
        }

        @Override // io.sentry.hints.SubmissionResult
        /* JADX INFO: renamed from: f */
        public boolean mo16713f() {
            return this.f14624b;
        }

        @Override // io.sentry.hints.Resettable
        public void reset() {
            this.f14625c = new CountDownLatch(1);
            this.f14623a = false;
            this.f14624b = false;
        }
    }

    public EnvelopeFileObserver(String str, IEnvelopeSender iEnvelopeSender, ILogger iLogger, long j9) {
        super(str);
        this.f14619a = str;
        this.f14620b = (IEnvelopeSender) Objects.m18574c(iEnvelopeSender, "Envelope sender is required.");
        this.f14621c = (ILogger) Objects.m18574c(iLogger, "Logger is required.");
        this.f14622d = j9;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i9, String str) {
        if (str == null || i9 != 8) {
            return;
        }
        this.f14621c.mo15857c(SentryLevel.DEBUG, "onEvent fired for EnvelopeFileObserver with event type %d on path: %s for file %s.", Integer.valueOf(i9), this.f14619a, str);
        Hint hintM18541e = HintUtils.m18541e(new a(this.f14622d, this.f14621c));
        this.f14620b.mo16119a(this.f14619a + File.separator + str, hintM18541e);
    }
}
