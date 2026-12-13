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
/* JADX INFO: loaded from: classes3.dex */
public final class SentryThread implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public Long f35642e;

    /* JADX INFO: renamed from: i */
    public Integer f35643i;

    /* JADX INFO: renamed from: j */
    public String f35644j;

    /* JADX INFO: renamed from: k */
    public String f35645k;

    /* JADX INFO: renamed from: l */
    public Boolean f35646l;

    /* JADX INFO: renamed from: m */
    public Boolean f35647m;

    /* JADX INFO: renamed from: n */
    public Boolean f35648n;

    /* JADX INFO: renamed from: o */
    public Boolean f35649o;

    /* JADX INFO: renamed from: p */
    public SentryStackTrace f35650p;

    /* JADX INFO: renamed from: q */
    public Map<String, SentryLockReason> f35651q;

    /* JADX INFO: renamed from: r */
    public Map<String, Object> f35652r;

    /* JADX INFO: renamed from: io.sentry.protocol.x$a */
    /* JADX INFO: compiled from: SentryThread.java */
    public static final class a implements JsonDeserializer2<SentryThread> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryThread mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            SentryThread sentryThread = new SentryThread();
            objectReader2.mo30292m();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "daemon":
                        sentryThread.f35648n = objectReader2.mo30290h0();
                        break;
                    case "priority":
                        sentryThread.f35643i = objectReader2.mo30298z();
                        break;
                    case "held_locks":
                        Map mapMo30283S = objectReader2.mo30283S(iLogger, new SentryLockReason.a());
                        if (mapMo30283S == null) {
                            break;
                        } else {
                            sentryThread.f35651q = new HashMap(mapMo30283S);
                            break;
                        }
                        break;
                    case "id":
                        sentryThread.f35642e = objectReader2.mo30277F();
                        break;
                    case "main":
                        sentryThread.f35649o = objectReader2.mo30290h0();
                        break;
                    case "name":
                        sentryThread.f35644j = objectReader2.mo30282P();
                        break;
                    case "state":
                        sentryThread.f35645k = objectReader2.mo30282P();
                        break;
                    case "crashed":
                        sentryThread.f35646l = objectReader2.mo30290h0();
                        break;
                    case "current":
                        sentryThread.f35647m = objectReader2.mo30290h0();
                        break;
                    case "stacktrace":
                        sentryThread.f35650p = (SentryStackTrace) objectReader2.mo30294q0(iLogger, new SentryStackTrace.a());
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            sentryThread.m32259A(concurrentHashMap);
            objectReader2.mo30291k();
            return sentryThread;
        }
    }

    /* JADX INFO: renamed from: A */
    public void m32259A(Map<String, Object> map) {
        this.f35652r = map;
    }

    /* JADX INFO: renamed from: k */
    public Map<String, SentryLockReason> m32260k() {
        return this.f35651q;
    }

    /* JADX INFO: renamed from: l */
    public Long m32261l() {
        return this.f35642e;
    }

    /* JADX INFO: renamed from: m */
    public String m32262m() {
        return this.f35644j;
    }

    /* JADX INFO: renamed from: n */
    public SentryStackTrace m32263n() {
        return this.f35650p;
    }

    /* JADX INFO: renamed from: o */
    public Boolean m32264o() {
        return this.f35647m;
    }

    /* JADX INFO: renamed from: p */
    public Boolean m32265p() {
        return this.f35649o;
    }

    /* JADX INFO: renamed from: q */
    public void m32266q(Boolean bool) {
        this.f35646l = bool;
    }

    /* JADX INFO: renamed from: r */
    public void m32267r(Boolean bool) {
        this.f35647m = bool;
    }

    /* JADX INFO: renamed from: s */
    public void m32268s(Boolean bool) {
        this.f35648n = bool;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35642e != null) {
            objectWriter2.mo30313n("id").mo30305f(this.f35642e);
        }
        if (this.f35643i != null) {
            objectWriter2.mo30313n("priority").mo30305f(this.f35643i);
        }
        if (this.f35644j != null) {
            objectWriter2.mo30313n(Action.NAME_ATTRIBUTE).mo30302c(this.f35644j);
        }
        if (this.f35645k != null) {
            objectWriter2.mo30313n("state").mo30302c(this.f35645k);
        }
        if (this.f35646l != null) {
            objectWriter2.mo30313n("crashed").mo30308i(this.f35646l);
        }
        if (this.f35647m != null) {
            objectWriter2.mo30313n("current").mo30308i(this.f35647m);
        }
        if (this.f35648n != null) {
            objectWriter2.mo30313n("daemon").mo30308i(this.f35648n);
        }
        if (this.f35649o != null) {
            objectWriter2.mo30313n("main").mo30308i(this.f35649o);
        }
        if (this.f35650p != null) {
            objectWriter2.mo30313n("stacktrace").mo30306g(iLogger, this.f35650p);
        }
        if (this.f35651q != null) {
            objectWriter2.mo30313n("held_locks").mo30306g(iLogger, this.f35651q);
        }
        Map<String, Object> map = this.f35652r;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35652r.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    /* JADX INFO: renamed from: t */
    public void m32269t(Map<String, SentryLockReason> map) {
        this.f35651q = map;
    }

    /* JADX INFO: renamed from: u */
    public void m32270u(Long l10) {
        this.f35642e = l10;
    }

    /* JADX INFO: renamed from: v */
    public void m32271v(Boolean bool) {
        this.f35649o = bool;
    }

    /* JADX INFO: renamed from: w */
    public void m32272w(String str) {
        this.f35644j = str;
    }

    /* JADX INFO: renamed from: x */
    public void m32273x(Integer num) {
        this.f35643i = num;
    }

    /* JADX INFO: renamed from: y */
    public void m32274y(SentryStackTrace sentryStackTrace) {
        this.f35650p = sentryStackTrace;
    }

    /* JADX INFO: renamed from: z */
    public void m32275z(String str) {
        this.f35645k = str;
    }
}
