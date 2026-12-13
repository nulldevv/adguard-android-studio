package io.sentry;

import io.sentry.protocol.SentryRuntime;
import io.sentry.protocol.SentryTransaction;

/* JADX INFO: renamed from: io.sentry.t2, reason: use source file name */
/* JADX INFO: compiled from: SentryRuntimeEventProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryRuntimeEventProcessor implements EventProcessor {

    /* JADX INFO: renamed from: e */
    public final String f35790e;

    /* JADX INFO: renamed from: i */
    public final String f35791i;

    public SentryRuntimeEventProcessor(String str, String str2) {
        this.f35790e = str;
        this.f35791i = str2;
    }

    /* JADX INFO: renamed from: a */
    public final <T extends SentryBaseEvent> T m32553a(T t10) {
        if (t10.m32670C().m31983d() == null) {
            t10.m32670C().m31991l(new SentryRuntime());
        }
        SentryRuntime sentryRuntimeM31983d = t10.m32670C().m31983d();
        if (sentryRuntimeM31983d != null && sentryRuntimeM31983d.m32196d() == null && sentryRuntimeM31983d.m32197e() == null) {
            sentryRuntimeM31983d.m32198f(this.f35791i);
            sentryRuntimeM31983d.m32200h(this.f35790e);
        }
        return t10;
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: i */
    public SentryEvent mo30744i(SentryEvent sentryEvent, Hint hint) {
        return (SentryEvent) m32553a(sentryEvent);
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: n */
    public SentryTransaction mo30749n(SentryTransaction sentryTransaction, Hint hint) {
        return (SentryTransaction) m32553a(sentryTransaction);
    }

    public SentryRuntimeEventProcessor() {
        this(System.getProperty("java.version"), System.getProperty("java.vendor"));
    }
}
