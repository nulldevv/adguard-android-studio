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
/* JADX INFO: loaded from: classes2.dex */
public final class SentryStackFrame implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f15768e;

    /* JADX INFO: renamed from: i */
    public String f15769i;

    /* JADX INFO: renamed from: j */
    public String f15770j;

    /* JADX INFO: renamed from: k */
    public Integer f15771k;

    /* JADX INFO: renamed from: l */
    public Integer f15772l;

    /* JADX INFO: renamed from: m */
    public String f15773m;

    /* JADX INFO: renamed from: n */
    public String f15774n;

    /* JADX INFO: renamed from: o */
    public Boolean f15775o;

    /* JADX INFO: renamed from: p */
    public String f15776p;

    /* JADX INFO: renamed from: q */
    public Boolean f15777q;

    /* JADX INFO: renamed from: r */
    public String f15778r;

    /* JADX INFO: renamed from: s */
    public String f15779s;

    /* JADX INFO: renamed from: t */
    public String f15780t;

    /* JADX INFO: renamed from: u */
    public String f15781u;

    /* JADX INFO: renamed from: v */
    public String f15782v;

    /* JADX INFO: renamed from: w */
    public Map<String, Object> f15783w;

    /* JADX INFO: renamed from: x */
    public String f15784x;

    /* JADX INFO: renamed from: y */
    public SentryLockReason f15785y;

    /* JADX INFO: renamed from: io.sentry.protocol.v$a */
    /* JADX INFO: compiled from: SentryStackFrame.java */
    public static final class a implements JsonDeserializer2<SentryStackFrame> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryStackFrame mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            SentryStackFrame sentryStackFrame = new SentryStackFrame();
            objectReader2.mo16110l();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "image_addr":
                        sentryStackFrame.f15779s = objectReader2.mo16100P();
                        break;
                    case "in_app":
                        sentryStackFrame.f15775o = objectReader2.mo16108i0();
                        break;
                    case "raw_function":
                        sentryStackFrame.f15784x = objectReader2.mo16100P();
                        break;
                    case "lineno":
                        sentryStackFrame.f15771k = objectReader2.mo16117y();
                        break;
                    case "module":
                        sentryStackFrame.f15770j = objectReader2.mo16100P();
                        break;
                    case "native":
                        sentryStackFrame.f15777q = objectReader2.mo16108i0();
                        break;
                    case "symbol":
                        sentryStackFrame.f15782v = objectReader2.mo16100P();
                        break;
                    case "package":
                        sentryStackFrame.f15776p = objectReader2.mo16100P();
                        break;
                    case "filename":
                        sentryStackFrame.f15768e = objectReader2.mo16100P();
                        break;
                    case "symbol_addr":
                        sentryStackFrame.f15780t = objectReader2.mo16100P();
                        break;
                    case "lock":
                        sentryStackFrame.f15785y = (SentryLockReason) objectReader2.mo16112p0(iLogger, new SentryLockReason.a());
                        break;
                    case "colno":
                        sentryStackFrame.f15772l = objectReader2.mo16117y();
                        break;
                    case "instruction_addr":
                        sentryStackFrame.f15781u = objectReader2.mo16100P();
                        break;
                    case "context_line":
                        sentryStackFrame.f15774n = objectReader2.mo16100P();
                        break;
                    case "function":
                        sentryStackFrame.f15769i = objectReader2.mo16100P();
                        break;
                    case "abs_path":
                        sentryStackFrame.f15773m = objectReader2.mo16100P();
                        break;
                    case "platform":
                        sentryStackFrame.f15778r = objectReader2.mo16100P();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            sentryStackFrame.m18051B(concurrentHashMap);
            objectReader2.mo16109j();
            return sentryStackFrame;
        }
    }

    /* JADX INFO: renamed from: A */
    public void m18050A(String str) {
        this.f15776p = str;
    }

    /* JADX INFO: renamed from: B */
    public void m18051B(Map<String, Object> map) {
        this.f15783w = map;
    }

    /* JADX INFO: renamed from: r */
    public String m18052r() {
        return this.f15770j;
    }

    /* JADX INFO: renamed from: s */
    public Boolean m18053s() {
        return this.f15775o;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15768e != null) {
            objectWriter2.mo16133n("filename").mo16122c(this.f15768e);
        }
        if (this.f15769i != null) {
            objectWriter2.mo16133n("function").mo16122c(this.f15769i);
        }
        if (this.f15770j != null) {
            objectWriter2.mo16133n("module").mo16122c(this.f15770j);
        }
        if (this.f15771k != null) {
            objectWriter2.mo16133n("lineno").mo16125f(this.f15771k);
        }
        if (this.f15772l != null) {
            objectWriter2.mo16133n("colno").mo16125f(this.f15772l);
        }
        if (this.f15773m != null) {
            objectWriter2.mo16133n("abs_path").mo16122c(this.f15773m);
        }
        if (this.f15774n != null) {
            objectWriter2.mo16133n("context_line").mo16122c(this.f15774n);
        }
        if (this.f15775o != null) {
            objectWriter2.mo16133n("in_app").mo16128i(this.f15775o);
        }
        if (this.f15776p != null) {
            objectWriter2.mo16133n("package").mo16122c(this.f15776p);
        }
        if (this.f15777q != null) {
            objectWriter2.mo16133n("native").mo16128i(this.f15777q);
        }
        if (this.f15778r != null) {
            objectWriter2.mo16133n("platform").mo16122c(this.f15778r);
        }
        if (this.f15779s != null) {
            objectWriter2.mo16133n("image_addr").mo16122c(this.f15779s);
        }
        if (this.f15780t != null) {
            objectWriter2.mo16133n("symbol_addr").mo16122c(this.f15780t);
        }
        if (this.f15781u != null) {
            objectWriter2.mo16133n("instruction_addr").mo16122c(this.f15781u);
        }
        if (this.f15784x != null) {
            objectWriter2.mo16133n("raw_function").mo16122c(this.f15784x);
        }
        if (this.f15782v != null) {
            objectWriter2.mo16133n("symbol").mo16122c(this.f15782v);
        }
        if (this.f15785y != null) {
            objectWriter2.mo16133n("lock").mo16126g(iLogger, this.f15785y);
        }
        Map<String, Object> map = this.f15783w;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15783w.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    /* JADX INFO: renamed from: t */
    public void m18054t(String str) {
        this.f15768e = str;
    }

    /* JADX INFO: renamed from: u */
    public void m18055u(String str) {
        this.f15769i = str;
    }

    /* JADX INFO: renamed from: v */
    public void m18056v(Boolean bool) {
        this.f15775o = bool;
    }

    /* JADX INFO: renamed from: w */
    public void m18057w(Integer num) {
        this.f15771k = num;
    }

    /* JADX INFO: renamed from: x */
    public void m18058x(SentryLockReason sentryLockReason) {
        this.f15785y = sentryLockReason;
    }

    /* JADX INFO: renamed from: y */
    public void m18059y(String str) {
        this.f15770j = str;
    }

    /* JADX INFO: renamed from: z */
    public void m18060z(Boolean bool) {
        this.f15777q = bool;
    }
}
