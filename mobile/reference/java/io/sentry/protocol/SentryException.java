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
/* JADX INFO: loaded from: classes3.dex */
public final class SentryException implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f35590e;

    /* JADX INFO: renamed from: i */
    public String f35591i;

    /* JADX INFO: renamed from: j */
    public String f35592j;

    /* JADX INFO: renamed from: k */
    public Long f35593k;

    /* JADX INFO: renamed from: l */
    public SentryStackTrace f35594l;

    /* JADX INFO: renamed from: m */
    public Mechanism f35595m;

    /* JADX INFO: renamed from: n */
    public Map<String, Object> f35596n;

    /* JADX INFO: renamed from: io.sentry.protocol.q$a */
    /* JADX INFO: compiled from: SentryException.java */
    public static final class a implements JsonDeserializer2<SentryException> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryException mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            SentryException sentryException = new SentryException();
            objectReader2.mo30292m();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "thread_id":
                        sentryException.f35593k = objectReader2.mo30277F();
                        break;
                    case "module":
                        sentryException.f35592j = objectReader2.mo30282P();
                        break;
                    case "type":
                        sentryException.f35590e = objectReader2.mo30282P();
                        break;
                    case "value":
                        sentryException.f35591i = objectReader2.mo30282P();
                        break;
                    case "mechanism":
                        sentryException.f35595m = (Mechanism) objectReader2.mo30294q0(iLogger, new Mechanism.a());
                        break;
                    case "stacktrace":
                        sentryException.f35594l = (SentryStackTrace) objectReader2.mo30294q0(iLogger, new SentryStackTrace.a());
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
            sentryException.m32186q(map);
            return sentryException;
        }
    }

    /* JADX INFO: renamed from: g */
    public Mechanism m32176g() {
        return this.f35595m;
    }

    /* JADX INFO: renamed from: h */
    public String m32177h() {
        return this.f35592j;
    }

    /* JADX INFO: renamed from: i */
    public SentryStackTrace m32178i() {
        return this.f35594l;
    }

    /* JADX INFO: renamed from: j */
    public Long m32179j() {
        return this.f35593k;
    }

    /* JADX INFO: renamed from: k */
    public String m32180k() {
        return this.f35590e;
    }

    /* JADX INFO: renamed from: l */
    public void m32181l(Mechanism mechanism) {
        this.f35595m = mechanism;
    }

    /* JADX INFO: renamed from: m */
    public void m32182m(String str) {
        this.f35592j = str;
    }

    /* JADX INFO: renamed from: n */
    public void m32183n(SentryStackTrace sentryStackTrace) {
        this.f35594l = sentryStackTrace;
    }

    /* JADX INFO: renamed from: o */
    public void m32184o(Long l10) {
        this.f35593k = l10;
    }

    /* JADX INFO: renamed from: p */
    public void m32185p(String str) {
        this.f35590e = str;
    }

    /* JADX INFO: renamed from: q */
    public void m32186q(Map<String, Object> map) {
        this.f35596n = map;
    }

    /* JADX INFO: renamed from: r */
    public void m32187r(String str) {
        this.f35591i = str;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35590e != null) {
            objectWriter2.mo30313n("type").mo30302c(this.f35590e);
        }
        if (this.f35591i != null) {
            objectWriter2.mo30313n("value").mo30302c(this.f35591i);
        }
        if (this.f35592j != null) {
            objectWriter2.mo30313n("module").mo30302c(this.f35592j);
        }
        if (this.f35593k != null) {
            objectWriter2.mo30313n("thread_id").mo30305f(this.f35593k);
        }
        if (this.f35594l != null) {
            objectWriter2.mo30313n("stacktrace").mo30306g(iLogger, this.f35594l);
        }
        if (this.f35595m != null) {
            objectWriter2.mo30313n("mechanism").mo30306g(iLogger, this.f35595m);
        }
        Map<String, Object> map = this.f35596n;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo30313n(str).mo30306g(iLogger, this.f35596n.get(str));
            }
        }
        objectWriter2.mo30310k();
    }
}
