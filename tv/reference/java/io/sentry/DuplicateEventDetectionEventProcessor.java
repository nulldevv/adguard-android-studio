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
/* JADX INFO: loaded from: classes2.dex */
public final class DuplicateEventDetectionEventProcessor implements EventProcessor {

    /* JADX INFO: renamed from: e */
    public final Map<Throwable, Object> f15907e = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: i */
    public final SentryOptions f15908i;

    public DuplicateEventDetectionEventProcessor(SentryOptions sentryOptions) {
        this.f15908i = (SentryOptions) Objects.m18574c(sentryOptions, "options are required");
    }

    /* JADX INFO: renamed from: a */
    public static List<Throwable> m18321a(Throwable th) {
        ArrayList arrayList = new ArrayList();
        while (th.getCause() != null) {
            arrayList.add(th.getCause());
            th = th.getCause();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static <T> boolean m18322b(Map<T, Object> map, List<T> list) {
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
    public SentryEvent mo16564i(SentryEvent sentryEvent, Hint hint) {
        if (this.f15908i.isEnableDeduplication()) {
            Throwable thM18502O = sentryEvent.m18502O();
            if (thM18502O != null) {
                if (this.f15907e.containsKey(thM18502O) || m18322b(this.f15907e, m18321a(thM18502O))) {
                    this.f15908i.getLogger().mo15857c(SentryLevel.DEBUG, "Duplicate Exception detected. Event %s will be discarded.", sentryEvent.m18494G());
                    return null;
                }
                this.f15907e.put(thM18502O, null);
            }
        } else {
            this.f15908i.getLogger().mo15857c(SentryLevel.DEBUG, "Event deduplication is disabled.", new Object[0]);
        }
        return sentryEvent;
    }
}
