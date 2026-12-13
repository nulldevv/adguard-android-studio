package io.sentry;

import io.sentry.protocol.Message3;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryThread;
import io.sentry.util.CollectionUtils;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.a2, reason: use source file name */
/* JADX INFO: compiled from: SentryEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryEvent extends SentryBaseEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: A */
    public SentryValues<SentryException> f14349A;

    /* JADX INFO: renamed from: B */
    public SentryLevel f14350B;

    /* JADX INFO: renamed from: C */
    public String f14351C;

    /* JADX INFO: renamed from: D */
    public List<String> f14352D;

    /* JADX INFO: renamed from: E */
    public Map<String, Object> f14353E;

    /* JADX INFO: renamed from: F */
    public Map<String, String> f14354F;

    /* JADX INFO: renamed from: w */
    public Date f14355w;

    /* JADX INFO: renamed from: x */
    public Message3 f14356x;

    /* JADX INFO: renamed from: y */
    public String f14357y;

    /* JADX INFO: renamed from: z */
    public SentryValues<SentryThread> f14358z;

    /* JADX INFO: renamed from: io.sentry.a2$a */
    /* JADX INFO: compiled from: SentryEvent.java */
    public static final class a implements JsonDeserializer2<SentryEvent> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryEvent mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            SentryEvent sentryEvent = new SentryEvent();
            SentryBaseEvent.a aVar = new SentryBaseEvent.a();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "fingerprint":
                        List list = (List) objectReader2.mo16115w0();
                        if (list == null) {
                            break;
                        } else {
                            sentryEvent.f14352D = list;
                            break;
                        }
                        break;
                    case "threads":
                        objectReader2.mo16110l();
                        objectReader2.mo16104Z();
                        sentryEvent.f14358z = new SentryValues(objectReader2.mo16095C0(iLogger, new SentryThread.a()));
                        objectReader2.mo16109j();
                        break;
                    case "logger":
                        sentryEvent.f14357y = objectReader2.mo16100P();
                        break;
                    case "timestamp":
                        Date dateMo16105d0 = objectReader2.mo16105d0(iLogger);
                        if (dateMo16105d0 == null) {
                            break;
                        } else {
                            sentryEvent.f14355w = dateMo16105d0;
                            break;
                        }
                        break;
                    case "level":
                        sentryEvent.f14350B = (SentryLevel) objectReader2.mo16112p0(iLogger, new SentryLevel.a());
                        break;
                    case "message":
                        sentryEvent.f14356x = (Message3) objectReader2.mo16112p0(iLogger, new Message3.a());
                        break;
                    case "modules":
                        sentryEvent.f14354F = CollectionUtils.m18526d((Map) objectReader2.mo16115w0());
                        break;
                    case "exception":
                        objectReader2.mo16110l();
                        objectReader2.mo16104Z();
                        sentryEvent.f14349A = new SentryValues(objectReader2.mo16095C0(iLogger, new SentryException.a()));
                        objectReader2.mo16109j();
                        break;
                    case "transaction":
                        sentryEvent.f14351C = objectReader2.mo16100P();
                        break;
                    default:
                        if (!aVar.m18520a(sentryEvent, strMo16104Z, objectReader2, iLogger)) {
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                            break;
                        } else {
                            break;
                        }
                        break;
                }
            }
            sentryEvent.m16415H0(concurrentHashMap);
            objectReader2.mo16109j();
            return sentryEvent;
        }
    }

    public SentryEvent(SentryId sentryId, Date date) {
        super(sentryId);
        this.f14355w = date;
    }

    /* JADX INFO: renamed from: A0 */
    public void m16408A0(List<String> list) {
        this.f14352D = list != null ? new ArrayList(list) : null;
    }

    /* JADX INFO: renamed from: B0 */
    public void m16409B0(SentryLevel sentryLevel) {
        this.f14350B = sentryLevel;
    }

    /* JADX INFO: renamed from: C0 */
    public void m16410C0(Message3 message3) {
        this.f14356x = message3;
    }

    /* JADX INFO: renamed from: D0 */
    public void m16411D0(Map<String, String> map) {
        this.f14354F = CollectionUtils.m18527e(map);
    }

    /* JADX INFO: renamed from: E0 */
    public void m16412E0(List<SentryThread> list) {
        this.f14358z = new SentryValues<>(list);
    }

    /* JADX INFO: renamed from: F0 */
    public void m16413F0(Date date) {
        this.f14355w = date;
    }

    /* JADX INFO: renamed from: G0 */
    public void m16414G0(String str) {
        this.f14351C = str;
    }

    /* JADX INFO: renamed from: H0 */
    public void m16415H0(Map<String, Object> map) {
        this.f14353E = map;
    }

    /* JADX INFO: renamed from: p0 */
    public List<SentryException> m16416p0() {
        SentryValues<SentryException> sentryValues = this.f14349A;
        if (sentryValues == null) {
            return null;
        }
        return sentryValues.m15962a();
    }

    /* JADX INFO: renamed from: q0 */
    public List<String> m16417q0() {
        return this.f14352D;
    }

    /* JADX INFO: renamed from: r0 */
    public SentryLevel m16418r0() {
        return this.f14350B;
    }

    /* JADX INFO: renamed from: s0 */
    public Map<String, String> m16419s0() {
        return this.f14354F;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("timestamp").mo16126g(iLogger, this.f14355w);
        if (this.f14356x != null) {
            objectWriter2.mo16133n("message").mo16126g(iLogger, this.f14356x);
        }
        if (this.f14357y != null) {
            objectWriter2.mo16133n("logger").mo16122c(this.f14357y);
        }
        SentryValues<SentryThread> sentryValues = this.f14358z;
        if (sentryValues != null && !sentryValues.m15962a().isEmpty()) {
            objectWriter2.mo16133n("threads");
            objectWriter2.mo16131l();
            objectWriter2.mo16133n("values").mo16126g(iLogger, this.f14358z.m15962a());
            objectWriter2.mo16129j();
        }
        SentryValues<SentryException> sentryValues2 = this.f14349A;
        if (sentryValues2 != null && !sentryValues2.m15962a().isEmpty()) {
            objectWriter2.mo16133n("exception");
            objectWriter2.mo16131l();
            objectWriter2.mo16133n("values").mo16126g(iLogger, this.f14349A.m15962a());
            objectWriter2.mo16129j();
        }
        if (this.f14350B != null) {
            objectWriter2.mo16133n("level").mo16126g(iLogger, this.f14350B);
        }
        if (this.f14351C != null) {
            objectWriter2.mo16133n("transaction").mo16122c(this.f14351C);
        }
        if (this.f14352D != null) {
            objectWriter2.mo16133n("fingerprint").mo16126g(iLogger, this.f14352D);
        }
        if (this.f14354F != null) {
            objectWriter2.mo16133n("modules").mo16126g(iLogger, this.f14354F);
        }
        new SentryBaseEvent.b().m18521a(this, objectWriter2, iLogger);
        Map<String, Object> map = this.f14353E;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f14353E.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    /* JADX INFO: renamed from: t0 */
    public List<SentryThread> m16420t0() {
        SentryValues<SentryThread> sentryValues = this.f14358z;
        if (sentryValues != null) {
            return sentryValues.m15962a();
        }
        return null;
    }

    /* JADX INFO: renamed from: u0 */
    public Date m16421u0() {
        return (Date) this.f14355w.clone();
    }

    /* JADX INFO: renamed from: v0 */
    public String m16422v0() {
        return this.f14351C;
    }

    /* JADX INFO: renamed from: w0 */
    public SentryException m16423w0() {
        SentryValues<SentryException> sentryValues = this.f14349A;
        if (sentryValues == null) {
            return null;
        }
        for (SentryException sentryException : sentryValues.m15962a()) {
            if (sentryException.m17996g() != null && sentryException.m17996g().m17919h() != null && !sentryException.m17996g().m17919h().booleanValue()) {
                return sentryException;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: x0 */
    public boolean m16424x0() {
        return m16423w0() != null;
    }

    /* JADX INFO: renamed from: y0 */
    public boolean m16425y0() {
        SentryValues<SentryException> sentryValues = this.f14349A;
        return (sentryValues == null || sentryValues.m15962a().isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: z0 */
    public void m16426z0(List<SentryException> list) {
        this.f14349A = new SentryValues<>(list);
    }

    public SentryEvent(Throwable th) {
        this();
        this.f16004q = th;
    }

    public SentryEvent() {
        this(new SentryId(), DateUtils.m17631c());
    }
}
