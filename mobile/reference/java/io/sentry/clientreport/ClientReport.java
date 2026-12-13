package io.sentry.clientreport;

import io.sentry.DateUtils2;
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
/* JADX INFO: loaded from: classes3.dex */
public final class ClientReport implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final Date f35209e;

    /* JADX INFO: renamed from: i */
    public final List<DiscardedEvent> f35210i;

    /* JADX INFO: renamed from: j */
    public Map<String, Object> f35211j;

    /* JADX INFO: renamed from: io.sentry.clientreport.c$a */
    /* JADX INFO: compiled from: ClientReport.java */
    public static final class a implements JsonDeserializer2<ClientReport> {
        /* JADX INFO: renamed from: c */
        private Exception m31621c(String str, ILogger iLogger) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            iLogger.mo30036b(SentryLevel.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClientReport mo30073a(ObjectReader2 objectReader2, ILogger iLogger) throws Exception {
            ArrayList arrayList = new ArrayList();
            objectReader2.mo30292m();
            Date dateMo30287d0 = null;
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                if (strMo30286a0.equals("discarded_events")) {
                    arrayList.addAll(objectReader2.mo30278H0(iLogger, new DiscardedEvent.a()));
                } else if (strMo30286a0.equals("timestamp")) {
                    dateMo30287d0 = objectReader2.mo30287d0(iLogger);
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    objectReader2.mo30284T(iLogger, map, strMo30286a0);
                }
            }
            objectReader2.mo30291k();
            if (dateMo30287d0 == null) {
                throw m31621c("timestamp", iLogger);
            }
            if (arrayList.isEmpty()) {
                throw m31621c("discarded_events", iLogger);
            }
            ClientReport clientReport = new ClientReport(dateMo30287d0, arrayList);
            clientReport.m31620b(map);
            return clientReport;
        }
    }

    public ClientReport(Date date, List<DiscardedEvent> list) {
        this.f35209e = date;
        this.f35210i = list;
    }

    /* JADX INFO: renamed from: a */
    public List<DiscardedEvent> m31619a() {
        return this.f35210i;
    }

    /* JADX INFO: renamed from: b */
    public void m31620b(Map<String, Object> map) {
        this.f35211j = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("timestamp").mo30302c(DateUtils2.m31815g(this.f35209e));
        objectWriter2.mo30313n("discarded_events").mo30306g(iLogger, this.f35210i);
        Map<String, Object> map = this.f35211j;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo30313n(str).mo30306g(iLogger, this.f35211j.get(str));
            }
        }
        objectWriter2.mo30310k();
    }
}
