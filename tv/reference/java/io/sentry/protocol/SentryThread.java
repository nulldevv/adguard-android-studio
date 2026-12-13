package io.sentry.protocol;

import ch.qos.logback.core.joran.action.Action;
import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.SentryLockReason;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.x, reason: use source file name */
/* JADX INFO: compiled from: SentryThread.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryThread implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public Long f15790e;

    /* JADX INFO: renamed from: i */
    public Integer f15791i;

    /* JADX INFO: renamed from: j */
    public String f15792j;

    /* JADX INFO: renamed from: k */
    public String f15793k;

    /* JADX INFO: renamed from: l */
    public Boolean f15794l;

    /* JADX INFO: renamed from: m */
    public Boolean f15795m;

    /* JADX INFO: renamed from: n */
    public Boolean f15796n;

    /* JADX INFO: renamed from: o */
    public Boolean f15797o;

    /* JADX INFO: renamed from: p */
    public SentryStackTrace f15798p;

    /* JADX INFO: renamed from: q */
    public Map<String, SentryLockReason> f15799q;

    /* JADX INFO: renamed from: r */
    public Map<String, Object> f15800r;

    /* JADX INFO: renamed from: io.sentry.protocol.x$a */
    /* JADX INFO: compiled from: SentryThread.java */
    public static final class a implements JsonDeserializer2<SentryThread> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryThread mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            SentryThread sentryThread = new SentryThread();
            objectReader2.mo16110l();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "daemon":
                        sentryThread.f15796n = objectReader2.mo16108i0();
                        break;
                    case "priority":
                        sentryThread.f15791i = objectReader2.mo16117y();
                        break;
                    case "held_locks":
                        Map mapMo16101U = objectReader2.mo16101U(iLogger, new SentryLockReason.a());
                        if (mapMo16101U == null) {
                            break;
                        } else {
                            sentryThread.f15799q = new HashMap(mapMo16101U);
                            break;
                        }
                        break;
                    case "id":
                        sentryThread.f15790e = objectReader2.mo16096D();
                        break;
                    case "main":
                        sentryThread.f15797o = objectReader2.mo16108i0();
                        break;
                    case "name":
                        sentryThread.f15792j = objectReader2.mo16100P();
                        break;
                    case "state":
                        sentryThread.f15793k = objectReader2.mo16100P();
                        break;
                    case "crashed":
                        sentryThread.f15794l = objectReader2.mo16108i0();
                        break;
                    case "current":
                        sentryThread.f15795m = objectReader2.mo16108i0();
                        break;
                    case "stacktrace":
                        sentryThread.f15798p = (SentryStackTrace) objectReader2.mo16112p0(iLogger, new SentryStackTrace.a());
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            sentryThread.m18079A(concurrentHashMap);
            objectReader2.mo16109j();
            return sentryThread;
        }
    }

    /* JADX INFO: renamed from: A */
    public void m18079A(Map<String, Object> map) {
        this.f15800r = map;
    }

    /* JADX INFO: renamed from: k */
    public Map<String, SentryLockReason> m18080k() {
        return this.f15799q;
    }

    /* JADX INFO: renamed from: l */
    public Long m18081l() {
        return this.f15790e;
    }

    /* JADX INFO: renamed from: m */
    public String m18082m() {
        return this.f15792j;
    }

    /* JADX INFO: renamed from: n */
    public SentryStackTrace m18083n() {
        return this.f15798p;
    }

    /* JADX INFO: renamed from: o */
    public Boolean m18084o() {
        return this.f15795m;
    }

    /* JADX INFO: renamed from: p */
    public Boolean m18085p() {
        return this.f15797o;
    }

    /* JADX INFO: renamed from: q */
    public void m18086q(Boolean bool) {
        this.f15794l = bool;
    }

    /* JADX INFO: renamed from: r */
    public void m18087r(Boolean bool) {
        this.f15795m = bool;
    }

    /* JADX INFO: renamed from: s */
    public void m18088s(Boolean bool) {
        this.f15796n = bool;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15790e != null) {
            objectWriter2.mo16133n("id").mo16125f(this.f15790e);
        }
        if (this.f15791i != null) {
            objectWriter2.mo16133n("priority").mo16125f(this.f15791i);
        }
        if (this.f15792j != null) {
            objectWriter2.mo16133n(Action.NAME_ATTRIBUTE).mo16122c(this.f15792j);
        }
        if (this.f15793k != null) {
            objectWriter2.mo16133n("state").mo16122c(this.f15793k);
        }
        if (this.f15794l != null) {
            objectWriter2.mo16133n("crashed").mo16128i(this.f15794l);
        }
        if (this.f15795m != null) {
            objectWriter2.mo16133n("current").mo16128i(this.f15795m);
        }
        if (this.f15796n != null) {
            objectWriter2.mo16133n("daemon").mo16128i(this.f15796n);
        }
        if (this.f15797o != null) {
            objectWriter2.mo16133n("main").mo16128i(this.f15797o);
        }
        if (this.f15798p != null) {
            objectWriter2.mo16133n("stacktrace").mo16126g(iLogger, this.f15798p);
        }
        if (this.f15799q != null) {
            objectWriter2.mo16133n("held_locks").mo16126g(iLogger, this.f15799q);
        }
        Map<String, Object> map = this.f15800r;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15800r.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    /* JADX INFO: renamed from: t */
    public void m18089t(Map<String, SentryLockReason> map) {
        this.f15799q = map;
    }

    /* JADX INFO: renamed from: u */
    public void m18090u(Long l9) {
        this.f15790e = l9;
    }

    /* JADX INFO: renamed from: v */
    public void m18091v(Boolean bool) {
        this.f15797o = bool;
    }

    /* JADX INFO: renamed from: w */
    public void m18092w(String str) {
        this.f15792j = str;
    }

    /* JADX INFO: renamed from: x */
    public void m18093x(Integer num) {
        this.f15791i = num;
    }

    /* JADX INFO: renamed from: y */
    public void m18094y(SentryStackTrace sentryStackTrace) {
        this.f15798p = sentryStackTrace;
    }

    /* JADX INFO: renamed from: z */
    public void m18095z(String str) {
        this.f15793k = str;
    }
}
