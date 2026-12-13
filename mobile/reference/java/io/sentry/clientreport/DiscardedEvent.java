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
/* JADX INFO: loaded from: classes3.dex */
public final class DiscardedEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final String f35216e;

    /* JADX INFO: renamed from: i */
    public final String f35217i;

    /* JADX INFO: renamed from: j */
    public final Long f35218j;

    /* JADX INFO: renamed from: k */
    public Map<String, Object> f35219k;

    /* JADX INFO: renamed from: io.sentry.clientreport.g$a */
    /* JADX INFO: compiled from: DiscardedEvent.java */
    public static final class a implements JsonDeserializer2<DiscardedEvent> {
        /* JADX INFO: renamed from: c */
        private Exception m31638c(String str, ILogger iLogger) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            iLogger.mo30036b(SentryLevel.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DiscardedEvent mo30073a(ObjectReader2 objectReader2, ILogger iLogger) throws Exception {
            objectReader2.mo30292m();
            String strMo30282P = null;
            String strMo30282P2 = null;
            Long lMo30277F = null;
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "quantity":
                        lMo30277F = objectReader2.mo30277F();
                        break;
                    case "reason":
                        strMo30282P = objectReader2.mo30282P();
                        break;
                    case "category":
                        strMo30282P2 = objectReader2.mo30282P();
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        objectReader2.mo30284T(iLogger, map, strMo30286a0);
                        break;
                }
            }
            objectReader2.mo30291k();
            if (strMo30282P == null) {
                throw m31638c("reason", iLogger);
            }
            if (strMo30282P2 == null) {
                throw m31638c("category", iLogger);
            }
            if (lMo30277F == null) {
                throw m31638c("quantity", iLogger);
            }
            DiscardedEvent discardedEvent = new DiscardedEvent(strMo30282P, strMo30282P2, lMo30277F);
            discardedEvent.m31637d(map);
            return discardedEvent;
        }
    }

    public DiscardedEvent(String str, String str2, Long l10) {
        this.f35216e = str;
        this.f35217i = str2;
        this.f35218j = l10;
    }

    /* JADX INFO: renamed from: a */
    public String m31634a() {
        return this.f35217i;
    }

    /* JADX INFO: renamed from: b */
    public Long m31635b() {
        return this.f35218j;
    }

    /* JADX INFO: renamed from: c */
    public String m31636c() {
        return this.f35216e;
    }

    /* JADX INFO: renamed from: d */
    public void m31637d(Map<String, Object> map) {
        this.f35219k = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("reason").mo30302c(this.f35216e);
        objectWriter2.mo30313n("category").mo30302c(this.f35217i);
        objectWriter2.mo30313n("quantity").mo30305f(this.f35218j);
        Map<String, Object> map = this.f35219k;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo30313n(str).mo30306g(iLogger, this.f35219k.get(str));
            }
        }
        objectWriter2.mo30310k();
    }

    public String toString() {
        return "DiscardedEvent{reason='" + this.f35216e + CoreConstants.SINGLE_QUOTE_CHAR + ", category='" + this.f35217i + CoreConstants.SINGLE_QUOTE_CHAR + ", quantity=" + this.f35218j + CoreConstants.CURLY_RIGHT;
    }
}
