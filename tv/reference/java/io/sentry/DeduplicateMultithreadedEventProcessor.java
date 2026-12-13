package io.sentry;

import io.sentry.hints.EventDropReason;
import io.sentry.protocol.SentryException;
import io.sentry.util.HintUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.k, reason: use source file name */
/* JADX INFO: compiled from: DeduplicateMultithreadedEventProcessor.java */
/* JADX INFO: loaded from: classes2.dex */
public final class DeduplicateMultithreadedEventProcessor implements EventProcessor {

    /* JADX INFO: renamed from: e */
    public final Map<String, Long> f15515e = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: i */
    public final SentryOptions f15516i;

    public DeduplicateMultithreadedEventProcessor(SentryOptions sentryOptions) {
        this.f15516i = sentryOptions;
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: i */
    public SentryEvent mo16564i(SentryEvent sentryEvent, Hint hint) {
        SentryException sentryExceptionM16423w0;
        String strM18000k;
        Long lM17999j;
        if (!HintUtils.m18544h(hint, UncaughtExceptionHandlerIntegration.C5708a.class) || (sentryExceptionM16423w0 = sentryEvent.m16423w0()) == null || (strM18000k = sentryExceptionM16423w0.m18000k()) == null || (lM17999j = sentryExceptionM16423w0.m17999j()) == null) {
            return sentryEvent;
        }
        Long l9 = this.f15515e.get(strM18000k);
        if (l9 == null || l9.equals(lM17999j)) {
            this.f15515e.put(strM18000k, lM17999j);
            return sentryEvent;
        }
        this.f15516i.getLogger().mo15857c(SentryLevel.INFO, "Event %s has been dropped due to multi-threaded deduplication", sentryEvent.m18494G());
        HintUtils.m18554r(hint, EventDropReason.MULTITHREADED_DEDUPLICATION);
        return null;
    }
}
