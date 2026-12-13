package io.sentry;

import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: io.sentry.Z1, reason: use source file name */
/* JADX INFO: compiled from: SentryEnvelopeItemHeader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryEnvelopeItemHeader implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final String f34189e;

    /* JADX INFO: renamed from: i */
    public final String f34190i;

    /* JADX INFO: renamed from: j */
    public final SentryItemType f34191j;

    /* JADX INFO: renamed from: k */
    public final int f34192k;

    /* JADX INFO: renamed from: l */
    public final Callable<Integer> f34193l;

    /* JADX INFO: renamed from: m */
    public final String f34194m;

    /* JADX INFO: renamed from: n */
    public Map<String, Object> f34195n;

    /* JADX INFO: renamed from: io.sentry.Z1$a */
    /* JADX INFO: compiled from: SentryEnvelopeItemHeader.java */
    public static final class a implements JsonDeserializer2<SentryEnvelopeItemHeader> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryEnvelopeItemHeader mo30073a(ObjectReader2 objectReader2, ILogger iLogger) throws Exception {
            objectReader2.mo30292m();
            HashMap map = null;
            SentryItemType sentryItemType = null;
            String strMo30282P = null;
            String strMo30282P2 = null;
            String strMo30282P3 = null;
            int iMo30288e0 = 0;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "length":
                        iMo30288e0 = objectReader2.mo30288e0();
                        break;
                    case "filename":
                        strMo30282P2 = objectReader2.mo30282P();
                        break;
                    case "attachment_type":
                        strMo30282P3 = objectReader2.mo30282P();
                        break;
                    case "type":
                        sentryItemType = (SentryItemType) objectReader2.mo30294q0(iLogger, new SentryItemType.a());
                        break;
                    case "content_type":
                        strMo30282P = objectReader2.mo30282P();
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        objectReader2.mo30284T(iLogger, map, strMo30286a0);
                        break;
                }
            }
            if (sentryItemType == null) {
                throw m30572c("type", iLogger);
            }
            SentryEnvelopeItemHeader sentryEnvelopeItemHeader = new SentryEnvelopeItemHeader(sentryItemType, iMo30288e0, strMo30282P, strMo30282P2, strMo30282P3);
            sentryEnvelopeItemHeader.m30570c(map);
            objectReader2.mo30291k();
            return sentryEnvelopeItemHeader;
        }

        /* JADX INFO: renamed from: c */
        public final Exception m30572c(String str, ILogger iLogger) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            iLogger.mo30036b(SentryLevel.ERROR, str2, illegalStateException);
            return illegalStateException;
        }
    }

    public SentryEnvelopeItemHeader(SentryItemType sentryItemType, int i10, String str, String str2, String str3) {
        this.f34191j = (SentryItemType) Objects.m32754c(sentryItemType, "type is required");
        this.f34189e = str;
        this.f34192k = i10;
        this.f34190i = str2;
        this.f34193l = null;
        this.f34194m = str3;
    }

    /* JADX INFO: renamed from: a */
    public int m30568a() {
        Callable<Integer> callable = this.f34193l;
        if (callable == null) {
            return this.f34192k;
        }
        try {
            return callable.call().intValue();
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: b */
    public SentryItemType m30569b() {
        return this.f34191j;
    }

    /* JADX INFO: renamed from: c */
    public void m30570c(Map<String, Object> map) {
        this.f34195n = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f34189e != null) {
            objectWriter2.mo30313n("content_type").mo30302c(this.f34189e);
        }
        if (this.f34190i != null) {
            objectWriter2.mo30313n("filename").mo30302c(this.f34190i);
        }
        objectWriter2.mo30313n("type").mo30306g(iLogger, this.f34191j);
        if (this.f34194m != null) {
            objectWriter2.mo30313n("attachment_type").mo30302c(this.f34194m);
        }
        objectWriter2.mo30313n("length").mo30300a(m30568a());
        Map<String, Object> map = this.f34195n;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f34195n.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public SentryEnvelopeItemHeader(SentryItemType sentryItemType, Callable<Integer> callable, String str, String str2, String str3) {
        this.f34191j = (SentryItemType) Objects.m32754c(sentryItemType, "type is required");
        this.f34189e = str;
        this.f34192k = -1;
        this.f34190i = str2;
        this.f34193l = callable;
        this.f34194m = str3;
    }

    public SentryEnvelopeItemHeader(SentryItemType sentryItemType, Callable<Integer> callable, String str, String str2) {
        this(sentryItemType, callable, str, str2, (String) null);
    }
}
