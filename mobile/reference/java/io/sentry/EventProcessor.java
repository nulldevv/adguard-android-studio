package io.sentry;

import io.sentry.protocol.SentryTransaction;

/* JADX INFO: renamed from: io.sentry.y, reason: use source file name */
/* JADX INFO: compiled from: EventProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface EventProcessor {
    /* JADX INFO: renamed from: f */
    default SentryReplayEvent mo30855f(SentryReplayEvent sentryReplayEvent, Hint hint) {
        return sentryReplayEvent;
    }

    /* JADX INFO: renamed from: i */
    default SentryEvent mo30744i(SentryEvent sentryEvent, Hint hint) {
        return sentryEvent;
    }

    /* JADX INFO: renamed from: n */
    default SentryTransaction mo30749n(SentryTransaction sentryTransaction, Hint hint) {
        return sentryTransaction;
    }
}
