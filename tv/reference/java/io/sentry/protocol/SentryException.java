package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.protocol.q, reason: use source file name */
/* JADX INFO: compiled from: SentryException.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryException implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f15738e;

    /* JADX INFO: renamed from: i */
    public String f15739i;

    /* JADX INFO: renamed from: j */
    public String f15740j;

    /* JADX INFO: renamed from: k */
    public Long f15741k;

    /* JADX INFO: renamed from: l */
    public SentryStackTrace f15742l;

    /* JADX INFO: renamed from: m */
    public Mechanism f15743m;

    /* JADX INFO: renamed from: n */
    public Map<String, Object> f15744n;

    /* JADX INFO: renamed from: io.sentry.protocol.q$a */
    /* JADX INFO: compiled from: SentryException.java */
    public static final class a implements JsonDeserializer2<SentryException> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryException mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            SentryException sentryException = new SentryException();
            objectReader2.mo16110l();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "thread_id":
                        sentryException.f15741k = objectReader2.mo16096D();
                        break;
                    case "module":
                        sentryException.f15740j = objectReader2.mo16100P();
                        break;
                    case "type":
                        sentryException.f15738e = objectReader2.mo16100P();
                        break;
                    case "value":
                        sentryException.f15739i = objectReader2.mo16100P();
                        break;
                    case "mechanism":
                        sentryException.f15743m = (Mechanism) objectReader2.mo16112p0(iLogger, new Mechanism.a());
                        break;
                    case "stacktrace":
                        sentryException.f15742l = (SentryStackTrace) objectReader2.mo16112p0(iLogger, new SentryStackTrace.a());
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
            sentryException.m18006q(map);
            return sentryException;
        }
    }

    /* JADX INFO: renamed from: g */
    public Mechanism m17996g() {
        return this.f15743m;
    }

    /* JADX INFO: renamed from: h */
    public String m17997h() {
        return this.f15740j;
    }

    /* JADX INFO: renamed from: i */
    public SentryStackTrace m17998i() {
        return this.f15742l;
    }

    /* JADX INFO: renamed from: j */
    public Long m17999j() {
        return this.f15741k;
    }

    /* JADX INFO: renamed from: k */
    public String m18000k() {
        return this.f15738e;
    }

    /* JADX INFO: renamed from: l */
    public void m18001l(Mechanism mechanism) {
        this.f15743m = mechanism;
    }

    /* JADX INFO: renamed from: m */
    public void m18002m(String str) {
        this.f15740j = str;
    }

    /* JADX INFO: renamed from: n */
    public void m18003n(SentryStackTrace sentryStackTrace) {
        this.f15742l = sentryStackTrace;
    }

    /* JADX INFO: renamed from: o */
    public void m18004o(Long l9) {
        this.f15741k = l9;
    }

    /* JADX INFO: renamed from: p */
    public void m18005p(String str) {
        this.f15738e = str;
    }

    /* JADX INFO: renamed from: q */
    public void m18006q(Map<String, Object> map) {
        this.f15744n = map;
    }

    /* JADX INFO: renamed from: r */
    public void m18007r(String str) {
        this.f15739i = str;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15738e != null) {
            objectWriter2.mo16133n("type").mo16122c(this.f15738e);
        }
        if (this.f15739i != null) {
            objectWriter2.mo16133n("value").mo16122c(this.f15739i);
        }
        if (this.f15740j != null) {
            objectWriter2.mo16133n("module").mo16122c(this.f15740j);
        }
        if (this.f15741k != null) {
            objectWriter2.mo16133n("thread_id").mo16125f(this.f15741k);
        }
        if (this.f15742l != null) {
            objectWriter2.mo16133n("stacktrace").mo16126g(iLogger, this.f15742l);
        }
        if (this.f15743m != null) {
            objectWriter2.mo16133n("mechanism").mo16126g(iLogger, this.f15743m);
        }
        Map<String, Object> map = this.f15744n;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo16133n(str).mo16126g(iLogger, this.f15744n.get(str));
            }
        }
        objectWriter2.mo16129j();
    }
}
