package io.sentry;

import io.sentry.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: io.sentry.s, reason: use source file name */
/* JADX INFO: compiled from: DuplicateEventDetectionEventProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
public final class DuplicateEventDetectionEventProcessor implements EventProcessor {

    /* JADX INFO: renamed from: e */
    public final Map<Throwable, Object> f35759e = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: i */
    public final SentryOptions f35760i;

    public DuplicateEventDetectionEventProcessor(SentryOptions sentryOptions) {
        this.f35760i = (SentryOptions) Objects.m32754c(sentryOptions, "options are required");
    }

    /* JADX INFO: renamed from: a */
    public static List<Throwable> m32501a(Throwable th) {
        ArrayList arrayList = new ArrayList();
        while (th.getCause() != null) {
            arrayList.add(th.getCause());
            th = th.getCause();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static <T> boolean m32502b(Map<T, Object> map, List<T> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (map.containsKey(it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: i */
    public SentryEvent mo30744i(SentryEvent sentryEvent, Hint hint) {
        if (this.f35760i.isEnableDeduplication()) {
            Throwable thM32682O = sentryEvent.m32682O();
            if (thM32682O != null) {
                if (this.f35759e.containsKey(thM32682O) || m32502b(this.f35759e, m32501a(thM32682O))) {
                    this.f35760i.getLogger().mo30037c(SentryLevel.DEBUG, "Duplicate Exception detected. Event %s will be discarded.", sentryEvent.m32674G());
                    return null;
                }
                this.f35759e.put(thM32682O, null);
            }
        } else {
            this.f35760i.getLogger().mo30037c(SentryLevel.DEBUG, "Event deduplication is disabled.", new Object[0]);
        }
        return sentryEvent;
    }
}
