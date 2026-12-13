package io.sentry;

import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.C1, reason: use source file name */
/* JADX INFO: compiled from: SentryEnvelopeHeader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryEnvelopeHeader implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final SentryId f14081e;

    /* JADX INFO: renamed from: i */
    public final SdkVersion f14082i;

    /* JADX INFO: renamed from: j */
    public final TraceContext f14083j;

    /* JADX INFO: renamed from: k */
    public Date f14084k;

    /* JADX INFO: renamed from: l */
    public Map<String, Object> f14085l;

    /* JADX INFO: renamed from: io.sentry.C1$a */
    /* JADX INFO: compiled from: SentryEnvelopeHeader.java */
    public static final class a implements JsonDeserializer2<SentryEnvelopeHeader> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryEnvelopeHeader mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            SentryId sentryId = null;
            SdkVersion sdkVersion = null;
            TraceContext traceContext = null;
            Date dateMo16105d0 = null;
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "sdk":
                        sdkVersion = (SdkVersion) objectReader2.mo16112p0(iLogger, new SdkVersion.a());
                        break;
                    case "trace":
                        traceContext = (TraceContext) objectReader2.mo16112p0(iLogger, new TraceContext.b());
                        break;
                    case "event_id":
                        sentryId = (SentryId) objectReader2.mo16112p0(iLogger, new SentryId.a());
                        break;
                    case "sent_at":
                        dateMo16105d0 = objectReader2.mo16105d0(iLogger);
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        objectReader2.mo16102V(iLogger, map, strMo16104Z);
                        break;
                }
            }
            SentryEnvelopeHeader sentryEnvelopeHeader = new SentryEnvelopeHeader(sentryId, sdkVersion, traceContext);
            sentryEnvelopeHeader.m15891d(dateMo16105d0);
            sentryEnvelopeHeader.m15892e(map);
            objectReader2.mo16109j();
            return sentryEnvelopeHeader;
        }
    }

    public SentryEnvelopeHeader(SentryId sentryId, SdkVersion sdkVersion) {
        this(sentryId, sdkVersion, null);
    }

    /* JADX INFO: renamed from: a */
    public SentryId m15888a() {
        return this.f14081e;
    }

    /* JADX INFO: renamed from: b */
    public SdkVersion m15889b() {
        return this.f14082i;
    }

    /* JADX INFO: renamed from: c */
    public TraceContext m15890c() {
        return this.f14083j;
    }

    /* JADX INFO: renamed from: d */
    public void m15891d(Date date) {
        this.f14084k = date;
    }

    /* JADX INFO: renamed from: e */
    public void m15892e(Map<String, Object> map) {
        this.f14085l = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f14081e != null) {
            objectWriter2.mo16133n("event_id").mo16126g(iLogger, this.f14081e);
        }
        if (this.f14082i != null) {
            objectWriter2.mo16133n("sdk").mo16126g(iLogger, this.f14082i);
        }
        if (this.f14083j != null) {
            objectWriter2.mo16133n("trace").mo16126g(iLogger, this.f14083j);
        }
        if (this.f14084k != null) {
            objectWriter2.mo16133n("sent_at").mo16126g(iLogger, DateUtils.m17635g(this.f14084k));
        }
        Map<String, Object> map = this.f14085l;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f14085l.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public SentryEnvelopeHeader(SentryId sentryId, SdkVersion sdkVersion, TraceContext traceContext) {
        this.f14081e = sentryId;
        this.f14082i = sdkVersion;
        this.f14083j = traceContext;
    }

    public SentryEnvelopeHeader(SentryId sentryId) {
        this(sentryId, null);
    }

    public SentryEnvelopeHeader() {
        this(new SentryId());
    }
}
