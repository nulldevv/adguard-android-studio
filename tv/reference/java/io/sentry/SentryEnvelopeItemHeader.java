package io.sentry;

import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: io.sentry.Z1, reason: use source file name */
/* JADX INFO: compiled from: SentryEnvelopeItemHeader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryEnvelopeItemHeader implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final String f14337e;

    /* JADX INFO: renamed from: i */
    public final String f14338i;

    /* JADX INFO: renamed from: j */
    public final SentryItemType f14339j;

    /* JADX INFO: renamed from: k */
    public final int f14340k;

    /* JADX INFO: renamed from: l */
    public final Callable<Integer> f14341l;

    /* JADX INFO: renamed from: m */
    public final String f14342m;

    /* JADX INFO: renamed from: n */
    public Map<String, Object> f14343n;

    /* JADX INFO: renamed from: io.sentry.Z1$a */
    /* JADX INFO: compiled from: SentryEnvelopeItemHeader.java */
    public static final class a implements JsonDeserializer2<SentryEnvelopeItemHeader> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryEnvelopeItemHeader mo15893a(ObjectReader2 objectReader2, ILogger iLogger) throws Exception {
            objectReader2.mo16110l();
            HashMap map = null;
            SentryItemType sentryItemType = null;
            String strMo16100P = null;
            String strMo16100P2 = null;
            String strMo16100P3 = null;
            int iMo16106e0 = 0;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "length":
                        iMo16106e0 = objectReader2.mo16106e0();
                        break;
                    case "filename":
                        strMo16100P2 = objectReader2.mo16100P();
                        break;
                    case "attachment_type":
                        strMo16100P3 = objectReader2.mo16100P();
                        break;
                    case "type":
                        sentryItemType = (SentryItemType) objectReader2.mo16112p0(iLogger, new SentryItemType.a());
                        break;
                    case "content_type":
                        strMo16100P = objectReader2.mo16100P();
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        objectReader2.mo16102V(iLogger, map, strMo16104Z);
                        break;
                }
            }
            if (sentryItemType == null) {
                throw m16392c("type", iLogger);
            }
            SentryEnvelopeItemHeader sentryEnvelopeItemHeader = new SentryEnvelopeItemHeader(sentryItemType, iMo16106e0, strMo16100P, strMo16100P2, strMo16100P3);
            sentryEnvelopeItemHeader.m16390c(map);
            objectReader2.mo16109j();
            return sentryEnvelopeItemHeader;
        }

        /* JADX INFO: renamed from: c */
        public final Exception m16392c(String str, ILogger iLogger) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            iLogger.mo15856b(SentryLevel.ERROR, str2, illegalStateException);
            return illegalStateException;
        }
    }

    public SentryEnvelopeItemHeader(SentryItemType sentryItemType, int i9, String str, String str2, String str3) {
        this.f14339j = (SentryItemType) Objects.m18574c(sentryItemType, "type is required");
        this.f14337e = str;
        this.f14340k = i9;
        this.f14338i = str2;
        this.f14341l = null;
        this.f14342m = str3;
    }

    /* JADX INFO: renamed from: a */
    public int m16388a() {
        Callable<Integer> callable = this.f14341l;
        if (callable == null) {
            return this.f14340k;
        }
        try {
            return callable.call().intValue();
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: b */
    public SentryItemType m16389b() {
        return this.f14339j;
    }

    /* JADX INFO: renamed from: c */
    public void m16390c(Map<String, Object> map) {
        this.f14343n = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f14337e != null) {
            objectWriter2.mo16133n("content_type").mo16122c(this.f14337e);
        }
        if (this.f14338i != null) {
            objectWriter2.mo16133n("filename").mo16122c(this.f14338i);
        }
        objectWriter2.mo16133n("type").mo16126g(iLogger, this.f14339j);
        if (this.f14342m != null) {
            objectWriter2.mo16133n("attachment_type").mo16122c(this.f14342m);
        }
        objectWriter2.mo16133n("length").mo16120a(m16388a());
        Map<String, Object> map = this.f14343n;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f14343n.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public SentryEnvelopeItemHeader(SentryItemType sentryItemType, Callable<Integer> callable, String str, String str2, String str3) {
        this.f14339j = (SentryItemType) Objects.m18574c(sentryItemType, "type is required");
        this.f14337e = str;
        this.f14340k = -1;
        this.f14338i = str2;
        this.f14341l = callable;
        this.f14342m = str3;
    }

    public SentryEnvelopeItemHeader(SentryItemType sentryItemType, Callable<Integer> callable, String str, String str2) {
        this(sentryItemType, callable, str, str2, (String) null);
    }
}
