package io.sentry.clientreport;

import io.sentry.DataCategory;
import io.sentry.util.LazyEvaluator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: io.sentry.clientreport.b, reason: use source file name */
/* JADX INFO: compiled from: AtomicClientReportStorage.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AtomicClientReportStorage implements IClientReportStorage {

    /* JADX INFO: renamed from: a */
    public final LazyEvaluator<Map<ClientReportKey, AtomicLong>> f15356a = new LazyEvaluator<>(new LazyEvaluator.a() { // from class: io.sentry.clientreport.a
        @Override // io.sentry.util.LazyEvaluator.a
        /* JADX INFO: renamed from: a */
        public final Object mo16045a() {
            return AtomicClientReportStorage.m17436d();
        }
    });

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Map m17436d() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (DiscardReason discardReason : DiscardReason.values()) {
            for (DataCategory dataCategory : DataCategory.values()) {
                concurrentHashMap.put(new ClientReportKey(discardReason.getReason(), dataCategory.getCategory()), new AtomicLong(0L));
            }
        }
        return Collections.unmodifiableMap(concurrentHashMap);
    }

    @Override // io.sentry.clientreport.IClientReportStorage
    /* JADX INFO: renamed from: a */
    public List<DiscardedEvent> mo17437a() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<ClientReportKey, AtomicLong> entry : this.f15356a.m18562a().entrySet()) {
            long andSet = entry.getValue().getAndSet(0L);
            Long lValueOf = Long.valueOf(andSet);
            if (andSet > 0) {
                arrayList.add(new DiscardedEvent(entry.getKey().m17444b(), entry.getKey().m17443a(), lValueOf));
            }
        }
        return arrayList;
    }

    @Override // io.sentry.clientreport.IClientReportStorage
    /* JADX INFO: renamed from: b */
    public void mo17438b(ClientReportKey clientReportKey, Long l9) {
        AtomicLong atomicLong = this.f15356a.m18562a().get(clientReportKey);
        if (atomicLong != null) {
            atomicLong.addAndGet(l9.longValue());
        }
    }
}
