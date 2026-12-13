package io.sentry;

import com.adguard.dnslibs.BuildConfig;
import io.sentry.protocol.SentryId;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.V2, reason: use source file name */
/* JADX INFO: compiled from: TraceContext.java */
/* JADX INFO: loaded from: classes2.dex */
public final class TraceContext implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final SentryId f14285e;

    /* JADX INFO: renamed from: i */
    public final String f14286i;

    /* JADX INFO: renamed from: j */
    public final String f14287j;

    /* JADX INFO: renamed from: k */
    public final String f14288k;

    /* JADX INFO: renamed from: l */
    public final String f14289l;

    /* JADX INFO: renamed from: m */
    public final String f14290m;

    /* JADX INFO: renamed from: n */
    public final String f14291n;

    /* JADX INFO: renamed from: o */
    public final String f14292o;

    /* JADX INFO: renamed from: p */
    public final String f14293p;

    /* JADX INFO: renamed from: q */
    public final SentryId f14294q;

    /* JADX INFO: renamed from: r */
    public Map<String, Object> f14295r;

    /* JADX INFO: renamed from: io.sentry.V2$b */
    /* JADX INFO: compiled from: TraceContext.java */
    public static final class b implements JsonDeserializer2<TraceContext> {
        /* JADX INFO: renamed from: c */
        private Exception m16269c(String str, ILogger iLogger) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            iLogger.mo15856b(SentryLevel.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        /* JADX WARN: Code duplicated, block: B:77:0x013d A[PHI: r4
  0x013d: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v4 java.lang.String) binds: [B:72:0x012c, B:75:0x0134] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TraceContext mo15893a(ObjectReader2 objectReader2, ILogger iLogger) throws Exception {
            String str;
            String strM16272b;
            objectReader2.mo16110l();
            c cVar = null;
            String strM16271a = null;
            SentryId sentryIdMo15893a = null;
            String strMo16100P = null;
            String strMo16113q = null;
            String strMo16100P2 = null;
            String strMo16100P3 = null;
            String strMo16100P4 = null;
            String strMo16100P5 = null;
            String strMo16100P6 = null;
            SentryId sentryIdMo15893a2 = null;
            ConcurrentHashMap concurrentHashMap = null;
            while (true) {
                SentryId sentryId = sentryIdMo15893a2;
                String str2 = strMo16100P6;
                if (objectReader2.peek() != JsonToken2.NAME) {
                    if (sentryIdMo15893a == null) {
                        throw m16269c("trace_id", iLogger);
                    }
                    if (strMo16113q == null) {
                        throw m16269c("public_key", iLogger);
                    }
                    if (cVar == null) {
                        str = strM16271a;
                        strM16272b = strMo16100P;
                    } else {
                        if (strM16271a == null) {
                            strM16271a = cVar.m16271a();
                        }
                        if (strMo16100P == null) {
                            strM16272b = cVar.m16272b();
                            str = strM16271a;
                        } else {
                            str = strM16271a;
                            strM16272b = strMo16100P;
                        }
                    }
                    TraceContext traceContext = new TraceContext(sentryIdMo15893a, strMo16113q, strMo16100P2, strMo16100P3, str, strM16272b, strMo16100P4, strMo16100P5, str2, sentryId);
                    traceContext.m16268b(concurrentHashMap);
                    objectReader2.mo16109j();
                    return traceContext;
                }
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "user_segment":
                        strMo16100P = objectReader2.mo16100P();
                        sentryIdMo15893a2 = sentryId;
                        strMo16100P6 = str2;
                        break;
                    case "replay_id":
                        sentryIdMo15893a2 = new SentryId.a().mo15893a(objectReader2, iLogger);
                        strMo16100P6 = str2;
                        break;
                    case "user_id":
                        strM16271a = objectReader2.mo16100P();
                        sentryIdMo15893a2 = sentryId;
                        strMo16100P6 = str2;
                        break;
                    case "environment":
                        strMo16100P3 = objectReader2.mo16100P();
                        sentryIdMo15893a2 = sentryId;
                        strMo16100P6 = str2;
                        break;
                    case "user":
                        cVar = (c) objectReader2.mo16112p0(iLogger, new c.a());
                        sentryIdMo15893a2 = sentryId;
                        strMo16100P6 = str2;
                        break;
                    case "sample_rate":
                        strMo16100P5 = objectReader2.mo16100P();
                        sentryIdMo15893a2 = sentryId;
                        strMo16100P6 = str2;
                        break;
                    case "release":
                        strMo16100P2 = objectReader2.mo16100P();
                        sentryIdMo15893a2 = sentryId;
                        strMo16100P6 = str2;
                        break;
                    case "trace_id":
                        sentryIdMo15893a = new SentryId.a().mo15893a(objectReader2, iLogger);
                        sentryIdMo15893a2 = sentryId;
                        strMo16100P6 = str2;
                        break;
                    case "sampled":
                        strMo16100P6 = objectReader2.mo16100P();
                        sentryIdMo15893a2 = sentryId;
                        break;
                    case "public_key":
                        strMo16113q = objectReader2.mo16113q();
                        sentryIdMo15893a2 = sentryId;
                        strMo16100P6 = str2;
                        break;
                    case "transaction":
                        strMo16100P4 = objectReader2.mo16100P();
                        sentryIdMo15893a2 = sentryId;
                        strMo16100P6 = str2;
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        sentryIdMo15893a2 = sentryId;
                        strMo16100P6 = str2;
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
        public String f14296a;

        /* JADX INFO: renamed from: b */
        public String f14297b;

        /* JADX INFO: renamed from: c */
        public Map<String, Object> f14298c;

        /* JADX INFO: renamed from: io.sentry.V2$c$a */
        /* JADX INFO: compiled from: TraceContext.java */
        public static final class a implements JsonDeserializer2<c> {
            @Override // io.sentry.JsonDeserializer2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
                objectReader2.mo16110l();
                String strMo16100P = null;
                String strMo16100P2 = null;
                ConcurrentHashMap concurrentHashMap = null;
                while (objectReader2.peek() == JsonToken2.NAME) {
                    String strMo16104Z = objectReader2.mo16104Z();
                    strMo16104Z.hashCode();
                    if (strMo16104Z.equals("id")) {
                        strMo16100P = objectReader2.mo16100P();
                    } else if (strMo16104Z.equals("segment")) {
                        strMo16100P2 = objectReader2.mo16100P();
                    } else {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                    }
                }
                c cVar = new c(strMo16100P, strMo16100P2);
                cVar.m16273c(concurrentHashMap);
                objectReader2.mo16109j();
                return cVar;
            }
        }

        /* JADX INFO: renamed from: a */
        public String m16271a() {
            return this.f14296a;
        }

        @Deprecated
        /* JADX INFO: renamed from: b */
        public String m16272b() {
            return this.f14297b;
        }

        /* JADX INFO: renamed from: c */
        public void m16273c(Map<String, Object> map) {
            this.f14298c = map;
        }

        public c(String str, String str2) {
            this.f14296a = str;
            this.f14297b = str2;
        }
    }

    public TraceContext(SentryId sentryId, String str) {
        this(sentryId, str, null, null, null, null, null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public String m16267a() {
        return this.f14292o;
    }

    /* JADX INFO: renamed from: b */
    public void m16268b(Map<String, Object> map) {
        this.f14295r = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("trace_id").mo16126g(iLogger, this.f14285e);
        objectWriter2.mo16133n("public_key").mo16122c(this.f14286i);
        if (this.f14287j != null) {
            objectWriter2.mo16133n(BuildConfig.BUILD_TYPE).mo16122c(this.f14287j);
        }
        if (this.f14288k != null) {
            objectWriter2.mo16133n("environment").mo16122c(this.f14288k);
        }
        if (this.f14289l != null) {
            objectWriter2.mo16133n("user_id").mo16122c(this.f14289l);
        }
        if (this.f14290m != null) {
            objectWriter2.mo16133n("user_segment").mo16122c(this.f14290m);
        }
        if (this.f14291n != null) {
            objectWriter2.mo16133n("transaction").mo16122c(this.f14291n);
        }
        if (this.f14292o != null) {
            objectWriter2.mo16133n("sample_rate").mo16122c(this.f14292o);
        }
        if (this.f14293p != null) {
            objectWriter2.mo16133n("sampled").mo16122c(this.f14293p);
        }
        if (this.f14294q != null) {
            objectWriter2.mo16133n("replay_id").mo16126g(iLogger, this.f14294q);
        }
        Map<String, Object> map = this.f14295r;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f14295r.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public TraceContext(SentryId sentryId, String str, String str2, String str3, String str4, String str5, String str6, String str7, SentryId sentryId2) {
        this(sentryId, str, str2, str3, str4, null, str5, str6, str7, sentryId2);
    }

    @Deprecated
    public TraceContext(SentryId sentryId, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, SentryId sentryId2) {
        this.f14285e = sentryId;
        this.f14286i = str;
        this.f14287j = str2;
        this.f14288k = str3;
        this.f14289l = str4;
        this.f14290m = str5;
        this.f14291n = str6;
        this.f14292o = str7;
        this.f14293p = str8;
        this.f14294q = sentryId2;
    }
}
