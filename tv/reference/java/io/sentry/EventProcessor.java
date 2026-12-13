package io.sentry;

import io.sentry.protocol.SentryTransaction;

/* JADX INFO: renamed from: io.sentry.y, reason: use source file name */
/* JADX INFO: compiled from: EventProcessor.java */
/* JADX INFO: loaded from: classes2.dex */
public interface EventProcessor {
    /* JADX INFO: renamed from: f */
    default SentryReplayEvent mo16675f(SentryReplayEvent sentryReplayEvent, Hint hint) {
        return sentryReplayEvent;
    }

    /* JADX INFO: renamed from: i */
    default SentryEvent mo16564i(SentryEvent sentryEvent, Hint hint) {
        return sentryEvent;
    }

    /* JADX INFO: renamed from: m */
    default SentryTransaction mo16568m(SentryTransaction sentryTransaction, Hint hint) {
        return sentryTransaction;
    }
}
