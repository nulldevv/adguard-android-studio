package io.sentry;

import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.C1, reason: use source file name */
/* JADX INFO: compiled from: SentryEnvelopeHeader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryEnvelopeHeader implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final SentryId f33933e;

    /* JADX INFO: renamed from: i */
    public final SdkVersion f33934i;

    /* JADX INFO: renamed from: j */
    public final TraceContext f33935j;

    /* JADX INFO: renamed from: k */
    public Date f33936k;

    /* JADX INFO: renamed from: l */
    public Map<String, Object> f33937l;

    /* JADX INFO: renamed from: io.sentry.C1$a */
    /* JADX INFO: compiled from: SentryEnvelopeHeader.java */
    public static final class a implements JsonDeserializer2<SentryEnvelopeHeader> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryEnvelopeHeader mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            SentryId sentryId = null;
            SdkVersion sdkVersion = null;
            TraceContext traceContext = null;
            Date dateMo30287d0 = null;
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "sdk":
                        sdkVersion = (SdkVersion) objectReader2.mo30294q0(iLogger, new SdkVersion.a());
                        break;
                    case "trace":
                        traceContext = (TraceContext) objectReader2.mo30294q0(iLogger, new TraceContext.b());
                        break;
                    case "event_id":
                        sentryId = (SentryId) objectReader2.mo30294q0(iLogger, new SentryId.a());
                        break;
                    case "sent_at":
                        dateMo30287d0 = objectReader2.mo30287d0(iLogger);
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        objectReader2.mo30284T(iLogger, map, strMo30286a0);
                        break;
                }
            }
            SentryEnvelopeHeader sentryEnvelopeHeader = new SentryEnvelopeHeader(sentryId, sdkVersion, traceContext);
            sentryEnvelopeHeader.m30071d(dateMo30287d0);
            sentryEnvelopeHeader.m30072e(map);
            objectReader2.mo30291k();
            return sentryEnvelopeHeader;
        }
    }

    public SentryEnvelopeHeader(SentryId sentryId, SdkVersion sdkVersion) {
        this(sentryId, sdkVersion, null);
    }

    /* JADX INFO: renamed from: a */
    public SentryId m30068a() {
        return this.f33933e;
    }

    /* JADX INFO: renamed from: b */
    public SdkVersion m30069b() {
        return this.f33934i;
    }

    /* JADX INFO: renamed from: c */
    public TraceContext m30070c() {
        return this.f33935j;
    }

    /* JADX INFO: renamed from: d */
    public void m30071d(Date date) {
        this.f33936k = date;
    }

    /* JADX INFO: renamed from: e */
    public void m30072e(Map<String, Object> map) {
        this.f33937l = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f33933e != null) {
            objectWriter2.mo30313n("event_id").mo30306g(iLogger, this.f33933e);
        }
        if (this.f33934i != null) {
            objectWriter2.mo30313n("sdk").mo30306g(iLogger, this.f33934i);
        }
        if (this.f33935j != null) {
            objectWriter2.mo30313n("trace").mo30306g(iLogger, this.f33935j);
        }
        if (this.f33936k != null) {
            objectWriter2.mo30313n("sent_at").mo30306g(iLogger, DateUtils2.m31815g(this.f33936k));
        }
        Map<String, Object> map = this.f33937l;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f33937l.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public SentryEnvelopeHeader(SentryId sentryId, SdkVersion sdkVersion, TraceContext traceContext) {
        this.f33933e = sentryId;
        this.f33934i = sdkVersion;
        this.f33935j = traceContext;
    }

    public SentryEnvelopeHeader(SentryId sentryId) {
        this(sentryId, null);
    }

    public SentryEnvelopeHeader() {
        this(new SentryId());
    }
}
