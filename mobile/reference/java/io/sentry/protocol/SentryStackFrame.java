package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.SentryLockReason;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.v, reason: use source file name */
/* JADX INFO: compiled from: SentryStackFrame.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryStackFrame implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f35620e;

    /* JADX INFO: renamed from: i */
    public String f35621i;

    /* JADX INFO: renamed from: j */
    public String f35622j;

    /* JADX INFO: renamed from: k */
    public Integer f35623k;

    /* JADX INFO: renamed from: l */
    public Integer f35624l;

    /* JADX INFO: renamed from: m */
    public String f35625m;

    /* JADX INFO: renamed from: n */
    public String f35626n;

    /* JADX INFO: renamed from: o */
    public Boolean f35627o;

    /* JADX INFO: renamed from: p */
    public String f35628p;

    /* JADX INFO: renamed from: q */
    public Boolean f35629q;

    /* JADX INFO: renamed from: r */
    public String f35630r;

    /* JADX INFO: renamed from: s */
    public String f35631s;

    /* JADX INFO: renamed from: t */
    public String f35632t;

    /* JADX INFO: renamed from: u */
    public String f35633u;

    /* JADX INFO: renamed from: v */
    public String f35634v;

    /* JADX INFO: renamed from: w */
    public Map<String, Object> f35635w;

    /* JADX INFO: renamed from: x */
    public String f35636x;

    /* JADX INFO: renamed from: y */
    public SentryLockReason f35637y;

    /* JADX INFO: renamed from: io.sentry.protocol.v$a */
    /* JADX INFO: compiled from: SentryStackFrame.java */
    public static final class a implements JsonDeserializer2<SentryStackFrame> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryStackFrame mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            SentryStackFrame sentryStackFrame = new SentryStackFrame();
            objectReader2.mo30292m();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "image_addr":
                        sentryStackFrame.f35631s = objectReader2.mo30282P();
                        break;
                    case "in_app":
                        sentryStackFrame.f35627o = objectReader2.mo30290h0();
                        break;
                    case "raw_function":
                        sentryStackFrame.f35636x = objectReader2.mo30282P();
                        break;
                    case "lineno":
                        sentryStackFrame.f35623k = objectReader2.mo30298z();
                        break;
                    case "module":
                        sentryStackFrame.f35622j = objectReader2.mo30282P();
                        break;
                    case "native":
                        sentryStackFrame.f35629q = objectReader2.mo30290h0();
                        break;
                    case "symbol":
                        sentryStackFrame.f35634v = objectReader2.mo30282P();
                        break;
                    case "package":
                        sentryStackFrame.f35628p = objectReader2.mo30282P();
                        break;
                    case "filename":
                        sentryStackFrame.f35620e = objectReader2.mo30282P();
                        break;
                    case "symbol_addr":
                        sentryStackFrame.f35632t = objectReader2.mo30282P();
                        break;
                    case "lock":
                        sentryStackFrame.f35637y = (SentryLockReason) objectReader2.mo30294q0(iLogger, new SentryLockReason.a());
                        break;
                    case "colno":
                        sentryStackFrame.f35624l = objectReader2.mo30298z();
                        break;
                    case "instruction_addr":
                        sentryStackFrame.f35633u = objectReader2.mo30282P();
                        break;
                    case "context_line":
                        sentryStackFrame.f35626n = objectReader2.mo30282P();
                        break;
                    case "function":
                        sentryStackFrame.f35621i = objectReader2.mo30282P();
                        break;
                    case "abs_path":
                        sentryStackFrame.f35625m = objectReader2.mo30282P();
                        break;
                    case "platform":
                        sentryStackFrame.f35630r = objectReader2.mo30282P();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            sentryStackFrame.m32231B(concurrentHashMap);
            objectReader2.mo30291k();
            return sentryStackFrame;
        }
    }

    /* JADX INFO: renamed from: A */
    public void m32230A(String str) {
        this.f35628p = str;
    }

    /* JADX INFO: renamed from: B */
    public void m32231B(Map<String, Object> map) {
        this.f35635w = map;
    }

    /* JADX INFO: renamed from: r */
    public String m32232r() {
        return this.f35622j;
    }

    /* JADX INFO: renamed from: s */
    public Boolean m32233s() {
        return this.f35627o;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35620e != null) {
            objectWriter2.mo30313n("filename").mo30302c(this.f35620e);
        }
        if (this.f35621i != null) {
            objectWriter2.mo30313n("function").mo30302c(this.f35621i);
        }
        if (this.f35622j != null) {
            objectWriter2.mo30313n("module").mo30302c(this.f35622j);
        }
        if (this.f35623k != null) {
            objectWriter2.mo30313n("lineno").mo30305f(this.f35623k);
        }
        if (this.f35624l != null) {
            objectWriter2.mo30313n("colno").mo30305f(this.f35624l);
        }
        if (this.f35625m != null) {
            objectWriter2.mo30313n("abs_path").mo30302c(this.f35625m);
        }
        if (this.f35626n != null) {
            objectWriter2.mo30313n("context_line").mo30302c(this.f35626n);
        }
        if (this.f35627o != null) {
            objectWriter2.mo30313n("in_app").mo30308i(this.f35627o);
        }
        if (this.f35628p != null) {
            objectWriter2.mo30313n("package").mo30302c(this.f35628p);
        }
        if (this.f35629q != null) {
            objectWriter2.mo30313n("native").mo30308i(this.f35629q);
        }
        if (this.f35630r != null) {
            objectWriter2.mo30313n("platform").mo30302c(this.f35630r);
        }
        if (this.f35631s != null) {
            objectWriter2.mo30313n("image_addr").mo30302c(this.f35631s);
        }
        if (this.f35632t != null) {
            objectWriter2.mo30313n("symbol_addr").mo30302c(this.f35632t);
        }
        if (this.f35633u != null) {
            objectWriter2.mo30313n("instruction_addr").mo30302c(this.f35633u);
        }
        if (this.f35636x != null) {
            objectWriter2.mo30313n("raw_function").mo30302c(this.f35636x);
        }
        if (this.f35634v != null) {
            objectWriter2.mo30313n("symbol").mo30302c(this.f35634v);
        }
        if (this.f35637y != null) {
            objectWriter2.mo30313n("lock").mo30306g(iLogger, this.f35637y);
        }
        Map<String, Object> map = this.f35635w;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35635w.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    /* JADX INFO: renamed from: t */
    public void m32234t(String str) {
        this.f35620e = str;
    }

    /* JADX INFO: renamed from: u */
    public void m32235u(String str) {
        this.f35621i = str;
    }

    /* JADX INFO: renamed from: v */
    public void m32236v(Boolean bool) {
        this.f35627o = bool;
    }

    /* JADX INFO: renamed from: w */
    public void m32237w(Integer num) {
        this.f35623k = num;
    }

    /* JADX INFO: renamed from: x */
    public void m32238x(SentryLockReason sentryLockReason) {
        this.f35637y = sentryLockReason;
    }

    /* JADX INFO: renamed from: y */
    public void m32239y(String str) {
        this.f35622j = str;
    }

    /* JADX INFO: renamed from: z */
    public void m32240z(Boolean bool) {
        this.f35629q = bool;
    }
}
