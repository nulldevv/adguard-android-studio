package io.sentry;

import io.sentry.hints.EventDropReason;
import io.sentry.protocol.SentryException;
import io.sentry.util.HintUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.k, reason: use source file name */
/* JADX INFO: compiled from: DeduplicateMultithreadedEventProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
public final class DeduplicateMultithreadedEventProcessor implements EventProcessor {

    /* JADX INFO: renamed from: e */
    public final Map<String, Long> f35367e = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: i */
    public final SentryOptions f35368i;

    public DeduplicateMultithreadedEventProcessor(SentryOptions sentryOptions) {
        this.f35368i = sentryOptions;
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: i */
    public SentryEvent mo30744i(SentryEvent sentryEvent, Hint hint) {
        SentryException sentryExceptionM30603w0;
        String strM32180k;
        Long lM32179j;
        if (!HintUtils.m32724h(hint, UncaughtExceptionHandlerIntegration.C8623a.class) || (sentryExceptionM30603w0 = sentryEvent.m30603w0()) == null || (strM32180k = sentryExceptionM30603w0.m32180k()) == null || (lM32179j = sentryExceptionM30603w0.m32179j()) == null) {
            return sentryEvent;
        }
        Long l10 = this.f35367e.get(strM32180k);
        if (l10 == null || l10.equals(lM32179j)) {
            this.f35367e.put(strM32180k, lM32179j);
            return sentryEvent;
        }
        this.f35368i.getLogger().mo30037c(SentryLevel.INFO, "Event %s has been dropped due to multi-threaded deduplication", sentryEvent.m32674G());
        HintUtils.m32734r(hint, EventDropReason.MULTITHREADED_DEDUPLICATION);
        return null;
    }
}
