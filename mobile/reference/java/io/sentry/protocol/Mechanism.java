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
/* JADX INFO: loaded from: classes3.dex */
public final class Mechanism implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final transient Thread f35536e;

    /* JADX INFO: renamed from: i */
    public String f35537i;

    /* JADX INFO: renamed from: j */
    public String f35538j;

    /* JADX INFO: renamed from: k */
    public String f35539k;

    /* JADX INFO: renamed from: l */
    public Boolean f35540l;

    /* JADX INFO: renamed from: m */
    public Map<String, Object> f35541m;

    /* JADX INFO: renamed from: n */
    public Map<String, Object> f35542n;

    /* JADX INFO: renamed from: o */
    public Boolean f35543o;

    /* JADX INFO: renamed from: p */
    public Map<String, Object> f35544p;

    /* JADX INFO: renamed from: io.sentry.protocol.i$a */
    /* JADX INFO: compiled from: Mechanism.java */
    public static final class a implements JsonDeserializer2<Mechanism> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Mechanism mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            Mechanism mechanism = new Mechanism();
            objectReader2.mo30292m();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "description":
                        mechanism.f35538j = objectReader2.mo30282P();
                        break;
                    case "data":
                        mechanism.f35542n = CollectionUtils.m32706d((Map) objectReader2.mo30297y0());
                        break;
                    case "meta":
                        mechanism.f35541m = CollectionUtils.m32706d((Map) objectReader2.mo30297y0());
                        break;
                    case "type":
                        mechanism.f35537i = objectReader2.mo30282P();
                        break;
                    case "handled":
                        mechanism.f35540l = objectReader2.mo30290h0();
                        break;
                    case "synthetic":
                        mechanism.f35543o = objectReader2.mo30290h0();
                        break;
                    case "help_link":
                        mechanism.f35539k = objectReader2.mo30282P();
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
            mechanism.m32102k(map);
            return mechanism;
        }
    }

    public Mechanism() {
        this(null);
    }

    /* JADX INFO: renamed from: h */
    public Boolean m32099h() {
        return this.f35540l;
    }

    /* JADX INFO: renamed from: i */
    public void m32100i(Boolean bool) {
        this.f35540l = bool;
    }

    /* JADX INFO: renamed from: j */
    public void m32101j(String str) {
        this.f35537i = str;
    }

    /* JADX INFO: renamed from: k */
    public void m32102k(Map<String, Object> map) {
        this.f35544p = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35537i != null) {
            objectWriter2.mo30313n("type").mo30302c(this.f35537i);
        }
        if (this.f35538j != null) {
            objectWriter2.mo30313n("description").mo30302c(this.f35538j);
        }
        if (this.f35539k != null) {
            objectWriter2.mo30313n("help_link").mo30302c(this.f35539k);
        }
        if (this.f35540l != null) {
            objectWriter2.mo30313n("handled").mo30308i(this.f35540l);
        }
        if (this.f35541m != null) {
            objectWriter2.mo30313n("meta").mo30306g(iLogger, this.f35541m);
        }
        if (this.f35542n != null) {
            objectWriter2.mo30313n("data").mo30306g(iLogger, this.f35542n);
        }
        if (this.f35543o != null) {
            objectWriter2.mo30313n("synthetic").mo30308i(this.f35543o);
        }
        Map<String, Object> map = this.f35544p;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo30313n(str).mo30306g(iLogger, this.f35544p.get(str));
            }
        }
        objectWriter2.mo30310k();
    }

    public Mechanism(Thread thread) {
        this.f35536e = thread;
    }
}
