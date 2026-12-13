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
/* JADX INFO: loaded from: classes3.dex */
public final class AtomicClientReportStorage implements IClientReportStorage {

    /* JADX INFO: renamed from: a */
    public final LazyEvaluator<Map<ClientReportKey, AtomicLong>> f35208a = new LazyEvaluator<>(new LazyEvaluator.a() { // from class: io.sentry.clientreport.a
        @Override // io.sentry.util.LazyEvaluator.a
        /* JADX INFO: renamed from: a */
        public final Object mo30225a() {
            return AtomicClientReportStorage.m31616d();
        }
    });

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Map m31616d() {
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
    public List<DiscardedEvent> mo31617a() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<ClientReportKey, AtomicLong> entry : this.f35208a.m32742a().entrySet()) {
            long andSet = entry.getValue().getAndSet(0L);
            Long lValueOf = Long.valueOf(andSet);
            if (andSet > 0) {
                arrayList.add(new DiscardedEvent(entry.getKey().m31624b(), entry.getKey().m31623a(), lValueOf));
            }
        }
        return arrayList;
    }

    @Override // io.sentry.clientreport.IClientReportStorage
    /* JADX INFO: renamed from: b */
    public void mo31618b(ClientReportKey clientReportKey, Long l10) {
        AtomicLong atomicLong = this.f35208a.m32742a().get(clientReportKey);
        if (atomicLong != null) {
            atomicLong.addAndGet(l10.longValue());
        }
    }
}
