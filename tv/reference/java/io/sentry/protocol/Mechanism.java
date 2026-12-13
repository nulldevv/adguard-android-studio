package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.util.CollectionUtils;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.protocol.i, reason: use source file name */
/* JADX INFO: compiled from: Mechanism.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Mechanism implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final transient Thread f15684e;

    /* JADX INFO: renamed from: i */
    public String f15685i;

    /* JADX INFO: renamed from: j */
    public String f15686j;

    /* JADX INFO: renamed from: k */
    public String f15687k;

    /* JADX INFO: renamed from: l */
    public Boolean f15688l;

    /* JADX INFO: renamed from: m */
    public Map<String, Object> f15689m;

    /* JADX INFO: renamed from: n */
    public Map<String, Object> f15690n;

    /* JADX INFO: renamed from: o */
    public Boolean f15691o;

    /* JADX INFO: renamed from: p */
    public Map<String, Object> f15692p;

    /* JADX INFO: renamed from: io.sentry.protocol.i$a */
    /* JADX INFO: compiled from: Mechanism.java */
    public static final class a implements JsonDeserializer2<Mechanism> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Mechanism mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            Mechanism mechanism = new Mechanism();
            objectReader2.mo16110l();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "description":
                        mechanism.f15686j = objectReader2.mo16100P();
                        break;
                    case "data":
                        mechanism.f15690n = CollectionUtils.m18526d((Map) objectReader2.mo16115w0());
                        break;
                    case "meta":
                        mechanism.f15689m = CollectionUtils.m18526d((Map) objectReader2.mo16115w0());
                        break;
                    case "type":
                        mechanism.f15685i = objectReader2.mo16100P();
                        break;
                    case "handled":
                        mechanism.f15688l = objectReader2.mo16108i0();
                        break;
                    case "synthetic":
                        mechanism.f15691o = objectReader2.mo16108i0();
                        break;
                    case "help_link":
                        mechanism.f15687k = objectReader2.mo16100P();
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
            mechanism.m17922k(map);
            return mechanism;
        }
    }

    public Mechanism() {
        this(null);
    }

    /* JADX INFO: renamed from: h */
    public Boolean m17919h() {
        return this.f15688l;
    }

    /* JADX INFO: renamed from: i */
    public void m17920i(Boolean bool) {
        this.f15688l = bool;
    }

    /* JADX INFO: renamed from: j */
    public void m17921j(String str) {
        this.f15685i = str;
    }

    /* JADX INFO: renamed from: k */
    public void m17922k(Map<String, Object> map) {
        this.f15692p = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15685i != null) {
            objectWriter2.mo16133n("type").mo16122c(this.f15685i);
        }
        if (this.f15686j != null) {
            objectWriter2.mo16133n("description").mo16122c(this.f15686j);
        }
        if (this.f15687k != null) {
            objectWriter2.mo16133n("help_link").mo16122c(this.f15687k);
        }
        if (this.f15688l != null) {
            objectWriter2.mo16133n("handled").mo16128i(this.f15688l);
        }
        if (this.f15689m != null) {
            objectWriter2.mo16133n("meta").mo16126g(iLogger, this.f15689m);
        }
        if (this.f15690n != null) {
            objectWriter2.mo16133n("data").mo16126g(iLogger, this.f15690n);
        }
        if (this.f15691o != null) {
            objectWriter2.mo16133n("synthetic").mo16128i(this.f15691o);
        }
        Map<String, Object> map = this.f15692p;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo16133n(str).mo16126g(iLogger, this.f15692p.get(str));
            }
        }
        objectWriter2.mo16129j();
    }

    public Mechanism(Thread thread) {
        this.f15684e = thread;
    }
}
