package io.sentry;

import com.adguard.dnslibs.BuildConfig;
import io.sentry.protocol.SentryId;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.V2, reason: use source file name */
/* JADX INFO: compiled from: TraceContext.java */
/* JADX INFO: loaded from: classes3.dex */
public final class TraceContext implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final SentryId f34137e;

    /* JADX INFO: renamed from: i */
    public final String f34138i;

    /* JADX INFO: renamed from: j */
    public final String f34139j;

    /* JADX INFO: renamed from: k */
    public final String f34140k;

    /* JADX INFO: renamed from: l */
    public final String f34141l;

    /* JADX INFO: renamed from: m */
    public final String f34142m;

    /* JADX INFO: renamed from: n */
    public final String f34143n;

    /* JADX INFO: renamed from: o */
    public final String f34144o;

    /* JADX INFO: renamed from: p */
    public final String f34145p;

    /* JADX INFO: renamed from: q */
    public final SentryId f34146q;

    /* JADX INFO: renamed from: r */
    public Map<String, Object> f34147r;

    /* JADX INFO: renamed from: io.sentry.V2$b */
    /* JADX INFO: compiled from: TraceContext.java */
    public static final class b implements JsonDeserializer2<TraceContext> {
        /* JADX INFO: renamed from: c */
        private Exception m30449c(String str, ILogger iLogger) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            iLogger.mo30036b(SentryLevel.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        /* JADX WARN: Code duplicated, block: B:77:0x013d A[PHI: r4
  0x013d: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v4 java.lang.String) binds: [B:72:0x012c, B:75:0x0134] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TraceContext mo30073a(ObjectReader2 objectReader2, ILogger iLogger) throws Exception {
            String str;
            String strM30452b;
            objectReader2.mo30292m();
            c cVar = null;
            String strM30451a = null;
            SentryId sentryIdMo30073a = null;
            String strMo30282P = null;
            String strMo30295s = null;
            String strMo30282P2 = null;
            String strMo30282P3 = null;
            String strMo30282P4 = null;
            String strMo30282P5 = null;
            String strMo30282P6 = null;
            SentryId sentryIdMo30073a2 = null;
            ConcurrentHashMap concurrentHashMap = null;
            while (true) {
                SentryId sentryId = sentryIdMo30073a2;
                String str2 = strMo30282P6;
                if (objectReader2.peek() != JsonToken2.NAME) {
                    if (sentryIdMo30073a == null) {
                        throw m30449c("trace_id", iLogger);
                    }
                    if (strMo30295s == null) {
                        throw m30449c("public_key", iLogger);
                    }
                    if (cVar == null) {
                        str = strM30451a;
                        strM30452b = strMo30282P;
                    } else {
                        if (strM30451a == null) {
                            strM30451a = cVar.m30451a();
                        }
                        if (strMo30282P == null) {
                            strM30452b = cVar.m30452b();
                            str = strM30451a;
                        } else {
                            str = strM30451a;
                            strM30452b = strMo30282P;
                        }
                    }
                    TraceContext traceContext = new TraceContext(sentryIdMo30073a, strMo30295s, strMo30282P2, strMo30282P3, str, strM30452b, strMo30282P4, strMo30282P5, str2, sentryId);
                    traceContext.m30448b(concurrentHashMap);
                    objectReader2.mo30291k();
                    return traceContext;
                }
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "user_segment":
                        strMo30282P = objectReader2.mo30282P();
                        sentryIdMo30073a2 = sentryId;
                        strMo30282P6 = str2;
                        break;
                    case "replay_id":
                        sentryIdMo30073a2 = new SentryId.a().mo30073a(objectReader2, iLogger);
                        strMo30282P6 = str2;
                        break;
                    case "user_id":
                        strM30451a = objectReader2.mo30282P();
                        sentryIdMo30073a2 = sentryId;
                        strMo30282P6 = str2;
                        break;
                    case "environment":
                        strMo30282P3 = objectReader2.mo30282P();
                        sentryIdMo30073a2 = sentryId;
                        strMo30282P6 = str2;
                        break;
                    case "user":
                        cVar = (c) objectReader2.mo30294q0(iLogger, new c.a());
                        sentryIdMo30073a2 = sentryId;
                        strMo30282P6 = str2;
                        break;
                    case "sample_rate":
                        strMo30282P5 = objectReader2.mo30282P();
                        sentryIdMo30073a2 = sentryId;
                        strMo30282P6 = str2;
                        break;
                    case "release":
                        strMo30282P2 = objectReader2.mo30282P();
                        sentryIdMo30073a2 = sentryId;
                        strMo30282P6 = str2;
                        break;
                    case "trace_id":
                        sentryIdMo30073a = new SentryId.a().mo30073a(objectReader2, iLogger);
                        sentryIdMo30073a2 = sentryId;
                        strMo30282P6 = str2;
                        break;
                    case "sampled":
                        strMo30282P6 = objectReader2.mo30282P();
                        sentryIdMo30073a2 = sentryId;
                        break;
                    case "public_key":
                        strMo30295s = objectReader2.mo30295s();
                        sentryIdMo30073a2 = sentryId;
                        strMo30282P6 = str2;
                        break;
                    case "transaction":
                        strMo30282P4 = objectReader2.mo30282P();
                        sentryIdMo30073a2 = sentryId;
                        strMo30282P6 = str2;
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        sentryIdMo30073a2 = sentryId;
                        strMo30282P6 = str2;
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.V2$c */
    /* JADX INFO: compiled from: TraceContext.java */
    @Deprecated
    public static final class c {

        /* JADX INFO: renamed from: a */
        public String f34148a;

        /* JADX INFO: renamed from: b */
        public String f34149b;

        /* JADX INFO: renamed from: c */
        public Map<String, Object> f34150c;

        /* JADX INFO: renamed from: io.sentry.V2$c$a */
        /* JADX INFO: compiled from: TraceContext.java */
        public static final class a implements JsonDeserializer2<c> {
            @Override // io.sentry.JsonDeserializer2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
                objectReader2.mo30292m();
                String strMo30282P = null;
                String strMo30282P2 = null;
                ConcurrentHashMap concurrentHashMap = null;
                while (objectReader2.peek() == JsonToken2.NAME) {
                    String strMo30286a0 = objectReader2.mo30286a0();
                    strMo30286a0.hashCode();
                    if (strMo30286a0.equals("id")) {
                        strMo30282P = objectReader2.mo30282P();
                    } else if (strMo30286a0.equals("segment")) {
                        strMo30282P2 = objectReader2.mo30282P();
                    } else {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                    }
                }
                c cVar = new c(strMo30282P, strMo30282P2);
                cVar.m30453c(concurrentHashMap);
                objectReader2.mo30291k();
                return cVar;
            }
        }

        /* JADX INFO: renamed from: a */
        public String m30451a() {
            return this.f34148a;
        }

        @Deprecated
        /* JADX INFO: renamed from: b */
        public String m30452b() {
            return this.f34149b;
        }

        /* JADX INFO: renamed from: c */
        public void m30453c(Map<String, Object> map) {
            this.f34150c = map;
        }

        public c(String str, String str2) {
            this.f34148a = str;
            this.f34149b = str2;
        }
    }

    public TraceContext(SentryId sentryId, String str) {
        this(sentryId, str, null, null, null, null, null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public String m30447a() {
        return this.f34144o;
    }

    /* JADX INFO: renamed from: b */
    public void m30448b(Map<String, Object> map) {
        this.f34147r = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("trace_id").mo30306g(iLogger, this.f34137e);
        objectWriter2.mo30313n("public_key").mo30302c(this.f34138i);
        if (this.f34139j != null) {
            objectWriter2.mo30313n(BuildConfig.BUILD_TYPE).mo30302c(this.f34139j);
        }
        if (this.f34140k != null) {
            objectWriter2.mo30313n("environment").mo30302c(this.f34140k);
        }
        if (this.f34141l != null) {
            objectWriter2.mo30313n("user_id").mo30302c(this.f34141l);
        }
        if (this.f34142m != null) {
            objectWriter2.mo30313n("user_segment").mo30302c(this.f34142m);
        }
        if (this.f34143n != null) {
            objectWriter2.mo30313n("transaction").mo30302c(this.f34143n);
        }
        if (this.f34144o != null) {
            objectWriter2.mo30313n("sample_rate").mo30302c(this.f34144o);
        }
        if (this.f34145p != null) {
            objectWriter2.mo30313n("sampled").mo30302c(this.f34145p);
        }
        if (this.f34146q != null) {
            objectWriter2.mo30313n("replay_id").mo30306g(iLogger, this.f34146q);
        }
        Map<String, Object> map = this.f34147r;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f34147r.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public TraceContext(SentryId sentryId, String str, String str2, String str3, String str4, String str5, String str6, String str7, SentryId sentryId2) {
        this(sentryId, str, str2, str3, str4, null, str5, str6, str7, sentryId2);
    }

    @Deprecated
    public TraceContext(SentryId sentryId, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, SentryId sentryId2) {
        this.f34137e = sentryId;
        this.f34138i = str;
        this.f34139j = str2;
        this.f34140k = str3;
        this.f34141l = str4;
        this.f34142m = str5;
        this.f34143n = str6;
        this.f34144o = str7;
        this.f34145p = str8;
        this.f34146q = sentryId2;
    }
}
