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
/* JADX INFO: loaded from: classes3.dex */
public final class SentryEvent extends SentryBaseEvent implements JsonSerializable3 {

    /* JADX INFO: renamed from: A */
    public SentryValues<SentryException> f34201A;

    /* JADX INFO: renamed from: B */
    public SentryLevel f34202B;

    /* JADX INFO: renamed from: C */
    public String f34203C;

    /* JADX INFO: renamed from: D */
    public List<String> f34204D;

    /* JADX INFO: renamed from: E */
    public Map<String, Object> f34205E;

    /* JADX INFO: renamed from: F */
    public Map<String, String> f34206F;

    /* JADX INFO: renamed from: w */
    public Date f34207w;

    /* JADX INFO: renamed from: x */
    public Message3 f34208x;

    /* JADX INFO: renamed from: y */
    public String f34209y;

    /* JADX INFO: renamed from: z */
    public SentryValues<SentryThread> f34210z;

    /* JADX INFO: renamed from: io.sentry.a2$a */
    /* JADX INFO: compiled from: SentryEvent.java */
    public static final class a implements JsonDeserializer2<SentryEvent> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryEvent mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            SentryEvent sentryEvent = new SentryEvent();
            SentryBaseEvent.a aVar = new SentryBaseEvent.a();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "fingerprint":
                        List list = (List) objectReader2.mo30297y0();
                        if (list == null) {
                            break;
                        } else {
                            sentryEvent.f34204D = list;
                            break;
                        }
                        break;
                    case "threads":
                        objectReader2.mo30292m();
                        objectReader2.mo30286a0();
                        sentryEvent.f34210z = new SentryValues(objectReader2.mo30278H0(iLogger, new SentryThread.a()));
                        objectReader2.mo30291k();
                        break;
                    case "logger":
                        sentryEvent.f34209y = objectReader2.mo30282P();
                        break;
                    case "timestamp":
                        Date dateMo30287d0 = objectReader2.mo30287d0(iLogger);
                        if (dateMo30287d0 == null) {
                            break;
                        } else {
                            sentryEvent.f34207w = dateMo30287d0;
                            break;
                        }
                        break;
                    case "level":
                        sentryEvent.f34202B = (SentryLevel) objectReader2.mo30294q0(iLogger, new SentryLevel.a());
                        break;
                    case "message":
                        sentryEvent.f34208x = (Message3) objectReader2.mo30294q0(iLogger, new Message3.a());
                        break;
                    case "modules":
                        sentryEvent.f34206F = CollectionUtils.m32706d((Map) objectReader2.mo30297y0());
                        break;
                    case "exception":
                        objectReader2.mo30292m();
                        objectReader2.mo30286a0();
                        sentryEvent.f34201A = new SentryValues(objectReader2.mo30278H0(iLogger, new SentryException.a()));
                        objectReader2.mo30291k();
                        break;
                    case "transaction":
                        sentryEvent.f34203C = objectReader2.mo30282P();
                        break;
                    default:
                        if (!aVar.m32700a(sentryEvent, strMo30286a0, objectReader2, iLogger)) {
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                            break;
                        } else {
                            break;
                        }
                        break;
                }
            }
            sentryEvent.m30595H0(concurrentHashMap);
            objectReader2.mo30291k();
            return sentryEvent;
        }
    }

    public SentryEvent(SentryId sentryId, Date date) {
        super(sentryId);
        this.f34207w = date;
    }

    /* JADX INFO: renamed from: A0 */
    public void m30588A0(List<String> list) {
        this.f34204D = list != null ? new ArrayList(list) : null;
    }

    /* JADX INFO: renamed from: B0 */
    public void m30589B0(SentryLevel sentryLevel) {
        this.f34202B = sentryLevel;
    }

    /* JADX INFO: renamed from: C0 */
    public void m30590C0(Message3 message3) {
        this.f34208x = message3;
    }

    /* JADX INFO: renamed from: D0 */
    public void m30591D0(Map<String, String> map) {
        this.f34206F = CollectionUtils.m32707e(map);
    }

    /* JADX INFO: renamed from: E0 */
    public void m30592E0(List<SentryThread> list) {
        this.f34210z = new SentryValues<>(list);
    }

    /* JADX INFO: renamed from: F0 */
    public void m30593F0(Date date) {
        this.f34207w = date;
    }

    /* JADX INFO: renamed from: G0 */
    public void m30594G0(String str) {
        this.f34203C = str;
    }

    /* JADX INFO: renamed from: H0 */
    public void m30595H0(Map<String, Object> map) {
        this.f34205E = map;
    }

    /* JADX INFO: renamed from: p0 */
    public List<SentryException> m30596p0() {
        SentryValues<SentryException> sentryValues = this.f34201A;
        if (sentryValues == null) {
            return null;
        }
        return sentryValues.m30142a();
    }

    /* JADX INFO: renamed from: q0 */
    public List<String> m30597q0() {
        return this.f34204D;
    }

    /* JADX INFO: renamed from: r0 */
    public SentryLevel m30598r0() {
        return this.f34202B;
    }

    /* JADX INFO: renamed from: s0 */
    public Map<String, String> m30599s0() {
        return this.f34206F;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("timestamp").mo30306g(iLogger, this.f34207w);
        if (this.f34208x != null) {
            objectWriter2.mo30313n("message").mo30306g(iLogger, this.f34208x);
        }
        if (this.f34209y != null) {
            objectWriter2.mo30313n("logger").mo30302c(this.f34209y);
        }
        SentryValues<SentryThread> sentryValues = this.f34210z;
        if (sentryValues != null && !sentryValues.m30142a().isEmpty()) {
            objectWriter2.mo30313n("threads");
            objectWriter2.mo30312m();
            objectWriter2.mo30313n("values").mo30306g(iLogger, this.f34210z.m30142a());
            objectWriter2.mo30310k();
        }
        SentryValues<SentryException> sentryValues2 = this.f34201A;
        if (sentryValues2 != null && !sentryValues2.m30142a().isEmpty()) {
            objectWriter2.mo30313n("exception");
            objectWriter2.mo30312m();
            objectWriter2.mo30313n("values").mo30306g(iLogger, this.f34201A.m30142a());
            objectWriter2.mo30310k();
        }
        if (this.f34202B != null) {
            objectWriter2.mo30313n("level").mo30306g(iLogger, this.f34202B);
        }
        if (this.f34203C != null) {
            objectWriter2.mo30313n("transaction").mo30302c(this.f34203C);
        }
        if (this.f34204D != null) {
            objectWriter2.mo30313n("fingerprint").mo30306g(iLogger, this.f34204D);
        }
        if (this.f34206F != null) {
            objectWriter2.mo30313n("modules").mo30306g(iLogger, this.f34206F);
        }
        new SentryBaseEvent.b().m32701a(this, objectWriter2, iLogger);
        Map<String, Object> map = this.f34205E;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f34205E.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    /* JADX INFO: renamed from: t0 */
    public List<SentryThread> m30600t0() {
        SentryValues<SentryThread> sentryValues = this.f34210z;
        if (sentryValues != null) {
            return sentryValues.m30142a();
        }
        return null;
    }

    /* JADX INFO: renamed from: u0 */
    public Date m30601u0() {
        return (Date) this.f34207w.clone();
    }

    /* JADX INFO: renamed from: v0 */
    public String m30602v0() {
        return this.f34203C;
    }

    /* JADX INFO: renamed from: w0 */
    public SentryException m30603w0() {
        SentryValues<SentryException> sentryValues = this.f34201A;
        if (sentryValues == null) {
            return null;
        }
        for (SentryException sentryException : sentryValues.m30142a()) {
            if (sentryException.m32176g() != null && sentryException.m32176g().m32099h() != null && !sentryException.m32176g().m32099h().booleanValue()) {
                return sentryException;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: x0 */
    public boolean m30604x0() {
        return m30603w0() != null;
    }

    /* JADX INFO: renamed from: y0 */
    public boolean m30605y0() {
        SentryValues<SentryException> sentryValues = this.f34201A;
        return (sentryValues == null || sentryValues.m30142a().isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: z0 */
    public void m30606z0(List<SentryException> list) {
        this.f34201A = new SentryValues<>(list);
    }

    public SentryEvent(Throwable th) {
        this();
        this.f35856q = th;
    }

    public SentryEvent() {
        this(new SentryId(), DateUtils2.m31811c());
    }
}
