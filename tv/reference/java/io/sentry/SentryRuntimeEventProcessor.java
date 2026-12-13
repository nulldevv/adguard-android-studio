package io.sentry;

import io.sentry.protocol.SentryRuntime;
import io.sentry.protocol.SentryTransaction;

/* JADX INFO: renamed from: io.sentry.t2, reason: use source file name */
/* JADX INFO: compiled from: SentryRuntimeEventProcessor.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryRuntimeEventProcessor implements EventProcessor {

    /* JADX INFO: renamed from: e */
    public final String f15938e;

    /* JADX INFO: renamed from: i */
    public final String f15939i;

    public SentryRuntimeEventProcessor(String str, String str2) {
        this.f15938e = str;
        this.f15939i = str2;
    }

    /* JADX INFO: renamed from: a */
    public final <T extends SentryBaseEvent> T m18373a(T t9) {
        if (t9.m18490C().m17803d() == null) {
            t9.m18490C().m17811l(new SentryRuntime());
        }
        SentryRuntime sentryRuntimeM17803d = t9.m18490C().m17803d();
        if (sentryRuntimeM17803d != null && sentryRuntimeM17803d.m18016d() == null && sentryRuntimeM17803d.m18017e() == null) {
            sentryRuntimeM17803d.m18018f(this.f15939i);
            sentryRuntimeM17803d.m18020h(this.f15938e);
        }
        return t9;
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: i */
    public SentryEvent mo16564i(SentryEvent sentryEvent, Hint hint) {
        return (SentryEvent) m18373a(sentryEvent);
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: m */
    public SentryTransaction mo16568m(SentryTransaction sentryTransaction, Hint hint) {
        return (SentryTransaction) m18373a(sentryTransaction);
    }

    public SentryRuntimeEventProcessor() {
        this(System.getProperty("java.version"), System.getProperty("java.vendor"));
    }
}
