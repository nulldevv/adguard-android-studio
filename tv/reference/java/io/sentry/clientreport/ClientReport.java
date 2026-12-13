package io.sentry.clientreport;

import io.sentry.DateUtils;
import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.SentryLevel;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.clientreport.c, reason: use source file name */
/* JADX INFO: compiled from: ClientReport.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ClientReport implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final Date f15357e;

    /* JADX INFO: renamed from: i */
    public final List<DiscardedEvent> f15358i;

    /* JADX INFO: renamed from: j */
    public Map<String, Object> f15359j;

    /* JADX INFO: renamed from: io.sentry.clientreport.c$a */
    /* JADX INFO: compiled from: ClientReport.java */
    public static final class a implements JsonDeserializer2<ClientReport> {
        /* JADX INFO: renamed from: c */
        private Exception m17441c(String str, ILogger iLogger) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            iLogger.mo15856b(SentryLevel.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClientReport mo15893a(ObjectReader2 objectReader2, ILogger iLogger) throws Exception {
            ArrayList arrayList = new ArrayList();
            objectReader2.mo16110l();
            Date dateMo16105d0 = null;
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                if (strMo16104Z.equals("discarded_events")) {
                    arrayList.addAll(objectReader2.mo16095C0(iLogger, new DiscardedEvent.a()));
                } else if (strMo16104Z.equals("timestamp")) {
                    dateMo16105d0 = objectReader2.mo16105d0(iLogger);
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo16102V(iLogger, map, strMo16104Z);
                }
            }
            objectReader2.mo16109j();
            if (dateMo16105d0 == null) {
                throw m17441c("timestamp", iLogger);
            }
            if (arrayList.isEmpty()) {
                throw m17441c("discarded_events", iLogger);
            }
            ClientReport clientReport = new ClientReport(dateMo16105d0, arrayList);
            clientReport.m17440b(map);
            return clientReport;
        }
    }

    public ClientReport(Date date, List<DiscardedEvent> list) {
        this.f15357e = date;
        this.f15358i = list;
    }

    /* JADX INFO: renamed from: a */
    public List<DiscardedEvent> m17439a() {
        return this.f15358i;
    }

    /* JADX INFO: renamed from: b */
    public void m17440b(Map<String, Object> map) {
        this.f15359j = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("timestamp").mo16122c(DateUtils.m17635g(this.f15357e));
        objectWriter2.mo16133n("discarded_events").mo16126g(iLogger, this.f15358i);
        Map<String, Object> map = this.f15359j;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo16133n(str).mo16126g(iLogger, this.f15359j.get(str));
            }
        }
        objectWriter2.mo16129j();
    }
}
