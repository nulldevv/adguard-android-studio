package io.sentry.clientreport;

import ch.qos.logback.core.CoreConstants;
import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.SentryLevel;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.clientreport.g, reason: use source file name */
/* JADX INFO: compiled from: DiscardedEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public final class DiscardedEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final String f15364e;

    /* JADX INFO: renamed from: i */
    public final String f15365i;

    /* JADX INFO: renamed from: j */
    public final Long f15366j;

    /* JADX INFO: renamed from: k */
    public Map<String, Object> f15367k;

    /* JADX INFO: renamed from: io.sentry.clientreport.g$a */
    /* JADX INFO: compiled from: DiscardedEvent.java */
    public static final class a implements JsonDeserializer2<DiscardedEvent> {
        /* JADX INFO: renamed from: c */
        private Exception m17458c(String str, ILogger iLogger) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            iLogger.mo15856b(SentryLevel.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DiscardedEvent mo15893a(ObjectReader2 objectReader2, ILogger iLogger) throws Exception {
            objectReader2.mo16110l();
            String strMo16100P = null;
            String strMo16100P2 = null;
            Long lMo16096D = null;
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "quantity":
                        lMo16096D = objectReader2.mo16096D();
                        break;
                    case "reason":
                        strMo16100P = objectReader2.mo16100P();
                        break;
                    case "category":
                        strMo16100P2 = objectReader2.mo16100P();
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        objectReader2.mo16102V(iLogger, map, strMo16104Z);
                        break;
                }
            }
            objectReader2.mo16109j();
            if (strMo16100P == null) {
                throw m17458c("reason", iLogger);
            }
            if (strMo16100P2 == null) {
                throw m17458c("category", iLogger);
            }
            if (lMo16096D == null) {
                throw m17458c("quantity", iLogger);
            }
            DiscardedEvent discardedEvent = new DiscardedEvent(strMo16100P, strMo16100P2, lMo16096D);
            discardedEvent.m17457d(map);
            return discardedEvent;
        }
    }

    public DiscardedEvent(String str, String str2, Long l9) {
        this.f15364e = str;
        this.f15365i = str2;
        this.f15366j = l9;
    }

    /* JADX INFO: renamed from: a */
    public String m17454a() {
        return this.f15365i;
    }

    /* JADX INFO: renamed from: b */
    public Long m17455b() {
        return this.f15366j;
    }

    /* JADX INFO: renamed from: c */
    public String m17456c() {
        return this.f15364e;
    }

    /* JADX INFO: renamed from: d */
    public void m17457d(Map<String, Object> map) {
        this.f15367k = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("reason").mo16122c(this.f15364e);
        objectWriter2.mo16133n("category").mo16122c(this.f15365i);
        objectWriter2.mo16133n("quantity").mo16125f(this.f15366j);
        Map<String, Object> map = this.f15367k;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo16133n(str).mo16126g(iLogger, this.f15367k.get(str));
            }
        }
        objectWriter2.mo16129j();
    }

    public String toString() {
        return "DiscardedEvent{reason='" + this.f15364e + CoreConstants.SINGLE_QUOTE_CHAR + ", category='" + this.f15365i + CoreConstants.SINGLE_QUOTE_CHAR + ", quantity=" + this.f15366j + CoreConstants.CURLY_RIGHT;
    }
}
