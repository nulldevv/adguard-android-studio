package io.sentry;

import androidx.core.app.NotificationCompat;
import com.adguard.dnslibs.BuildConfig;
import io.sentry.protocol.User;
import io.sentry.util.StringUtils;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.sentry.F2, reason: use source file name */
/* JADX INFO: compiled from: Session.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Session implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final Date f33984e;

    /* JADX INFO: renamed from: i */
    public Date f33985i;

    /* JADX INFO: renamed from: j */
    public final AtomicInteger f33986j;

    /* JADX INFO: renamed from: k */
    public final String f33987k;

    /* JADX INFO: renamed from: l */
    public final UUID f33988l;

    /* JADX INFO: renamed from: m */
    public Boolean f33989m;

    /* JADX INFO: renamed from: n */
    public b f33990n;

    /* JADX INFO: renamed from: o */
    public Long f33991o;

    /* JADX INFO: renamed from: p */
    public Double f33992p;

    /* JADX INFO: renamed from: q */
    public final String f33993q;

    /* JADX INFO: renamed from: r */
    public String f33994r;

    /* JADX INFO: renamed from: s */
    public final String f33995s;

    /* JADX INFO: renamed from: t */
    public final String f33996t;

    /* JADX INFO: renamed from: u */
    public String f33997u;

    /* JADX INFO: renamed from: v */
    public final Object f33998v;

    /* JADX INFO: renamed from: w */
    public Map<String, Object> f33999w;

    /* JADX INFO: renamed from: io.sentry.F2$a */
    /* JADX INFO: compiled from: Session.java */
    public static final class a implements JsonDeserializer2<Session> {
        /* JADX INFO: renamed from: c */
        private Exception m30176c(String str, ILogger iLogger) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            iLogger.mo30036b(SentryLevel.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Session mo30073a(ObjectReader2 objectReader2, ILogger iLogger) throws Exception {
            String strMo30282P;
            objectReader2.mo30292m();
            Integer numMo30298z = null;
            b bVarValueOf = null;
            Date dateMo30287d0 = null;
            Date dateMo30287d1 = null;
            ConcurrentHashMap concurrentHashMap = null;
            String strMo30282P2 = null;
            UUID uuidFromString = null;
            Boolean boolMo30290h0 = null;
            Long lMo30277F = null;
            Double dMo30285Y = null;
            String strMo30282P3 = null;
            String strMo30282P4 = null;
            String str = null;
            String strMo30282P5 = null;
            String strMo30282P6 = null;
            while (true) {
                String strMo30282P7 = str;
                String str2 = strMo30282P4;
                String str3 = strMo30282P3;
                Double d10 = dMo30285Y;
                if (objectReader2.peek() != JsonToken2.NAME) {
                    if (bVarValueOf == null) {
                        throw m30176c(NotificationCompat.CATEGORY_STATUS, iLogger);
                    }
                    if (dateMo30287d0 == null) {
                        throw m30176c("started", iLogger);
                    }
                    if (numMo30298z == null) {
                        throw m30176c("errors", iLogger);
                    }
                    if (strMo30282P5 == null) {
                        throw m30176c(BuildConfig.BUILD_TYPE, iLogger);
                    }
                    Session session = new Session(bVarValueOf, dateMo30287d0, dateMo30287d1, numMo30298z.intValue(), strMo30282P2, uuidFromString, boolMo30290h0, lMo30277F, d10, str3, str2, strMo30282P7, strMo30282P5, strMo30282P6);
                    session.m30173o(concurrentHashMap);
                    objectReader2.mo30291k();
                    return session;
                }
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "duration":
                        dMo30285Y = objectReader2.mo30285Y();
                        str = strMo30282P7;
                        strMo30282P4 = str2;
                        strMo30282P3 = str3;
                        break;
                    case "started":
                        dateMo30287d0 = objectReader2.mo30287d0(iLogger);
                        str = strMo30282P7;
                        strMo30282P4 = str2;
                        strMo30282P3 = str3;
                        dMo30285Y = d10;
                        break;
                    case "errors":
                        numMo30298z = objectReader2.mo30298z();
                        str = strMo30282P7;
                        strMo30282P4 = str2;
                        strMo30282P3 = str3;
                        dMo30285Y = d10;
                        break;
                    case "status":
                        String strM32779d = StringUtils.m32779d(objectReader2.mo30282P());
                        if (strM32779d != null) {
                            bVarValueOf = b.valueOf(strM32779d);
                        }
                        str = strMo30282P7;
                        strMo30282P4 = str2;
                        strMo30282P3 = str3;
                        dMo30285Y = d10;
                        break;
                    case "did":
                        strMo30282P2 = objectReader2.mo30282P();
                        str = strMo30282P7;
                        strMo30282P4 = str2;
                        strMo30282P3 = str3;
                        dMo30285Y = d10;
                        break;
                    case "seq":
                        lMo30277F = objectReader2.mo30277F();
                        str = strMo30282P7;
                        strMo30282P4 = str2;
                        strMo30282P3 = str3;
                        dMo30285Y = d10;
                        break;
                    case "sid":
                        try {
                            strMo30282P = objectReader2.mo30282P();
                            try {
                                uuidFromString = UUID.fromString(strMo30282P);
                            } catch (IllegalArgumentException unused) {
                                iLogger.mo30037c(SentryLevel.ERROR, "%s sid is not valid.", strMo30282P);
                            }
                            break;
                        } catch (IllegalArgumentException unused2) {
                            strMo30282P = null;
                        }
                        str = strMo30282P7;
                        strMo30282P4 = str2;
                        strMo30282P3 = str3;
                        dMo30285Y = d10;
                        break;
                    case "init":
                        boolMo30290h0 = objectReader2.mo30290h0();
                        str = strMo30282P7;
                        strMo30282P4 = str2;
                        strMo30282P3 = str3;
                        dMo30285Y = d10;
                        break;
                    case "timestamp":
                        dateMo30287d1 = objectReader2.mo30287d0(iLogger);
                        str = strMo30282P7;
                        strMo30282P4 = str2;
                        strMo30282P3 = str3;
                        dMo30285Y = d10;
                        break;
                    case "attrs":
                        objectReader2.mo30292m();
                        strMo30282P4 = str2;
                        strMo30282P3 = str3;
                        while (objectReader2.peek() == JsonToken2.NAME) {
                            String strMo30286a1 = objectReader2.mo30286a0();
                            strMo30286a1.hashCode();
                            switch (strMo30286a1) {
                                case "environment":
                                    strMo30282P7 = objectReader2.mo30282P();
                                    break;
                                case "release":
                                    strMo30282P5 = objectReader2.mo30282P();
                                    break;
                                case "ip_address":
                                    strMo30282P3 = objectReader2.mo30282P();
                                    break;
                                case "user_agent":
                                    strMo30282P4 = objectReader2.mo30282P();
                                    break;
                                default:
                                    objectReader2.mo30296x();
                                    break;
                            }
                        }
                        objectReader2.mo30291k();
                        str = strMo30282P7;
                        dMo30285Y = d10;
                        break;
                    case "abnormal_mechanism":
                        strMo30282P6 = objectReader2.mo30282P();
                        str = strMo30282P7;
                        strMo30282P4 = str2;
                        strMo30282P3 = str3;
                        dMo30285Y = d10;
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        str = strMo30282P7;
                        strMo30282P4 = str2;
                        strMo30282P3 = str3;
                        dMo30285Y = d10;
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.F2$b */
    /* JADX INFO: compiled from: Session.java */
    public enum b {
        Ok,
        Exited,
        Crashed,
        Abnormal
    }

    public Session(b bVar, Date date, Date date2, int i10, String str, UUID uuid, Boolean bool, Long l10, Double d10, String str2, String str3, String str4, String str5, String str6) {
        this.f33998v = new Object();
        this.f33990n = bVar;
        this.f33984e = date;
        this.f33985i = date2;
        this.f33986j = new AtomicInteger(i10);
        this.f33987k = str;
        this.f33988l = uuid;
        this.f33989m = bool;
        this.f33991o = l10;
        this.f33992p = d10;
        this.f33993q = str2;
        this.f33994r = str3;
        this.f33995s = str4;
        this.f33996t = str5;
        this.f33997u = str6;
    }

    /* JADX INFO: renamed from: a */
    public final double m30159a(Date date) {
        return Math.abs(date.getTime() - this.f33984e.getTime()) / 1000.0d;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Session clone() {
        return new Session(this.f33990n, this.f33984e, this.f33985i, this.f33986j.get(), this.f33987k, this.f33988l, this.f33989m, this.f33991o, this.f33992p, this.f33993q, this.f33994r, this.f33995s, this.f33996t, this.f33997u);
    }

    /* JADX INFO: renamed from: c */
    public void m30161c() {
        m30162d(DateUtils2.m31811c());
    }

    /* JADX INFO: renamed from: d */
    public void m30162d(Date date) {
        synchronized (this.f33998v) {
            try {
                this.f33989m = null;
                if (this.f33990n == b.Ok) {
                    this.f33990n = b.Exited;
                }
                if (date != null) {
                    this.f33985i = date;
                } else {
                    this.f33985i = DateUtils2.m31811c();
                }
                Date date2 = this.f33985i;
                if (date2 != null) {
                    this.f33992p = Double.valueOf(m30159a(date2));
                    this.f33991o = Long.valueOf(m30167i(this.f33985i));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public int m30163e() {
        return this.f33986j.get();
    }

    /* JADX INFO: renamed from: f */
    public String m30164f() {
        return this.f33997u;
    }

    /* JADX INFO: renamed from: g */
    public Boolean m30165g() {
        return this.f33989m;
    }

    /* JADX INFO: renamed from: h */
    public String m30166h() {
        return this.f33996t;
    }

    /* JADX INFO: renamed from: i */
    public final long m30167i(Date date) {
        long time = date.getTime();
        return time < 0 ? Math.abs(time) : time;
    }

    /* JADX INFO: renamed from: j */
    public UUID m30168j() {
        return this.f33988l;
    }

    /* JADX INFO: renamed from: k */
    public Date m30169k() {
        Date date = this.f33984e;
        if (date == null) {
            return null;
        }
        return (Date) date.clone();
    }

    /* JADX INFO: renamed from: l */
    public b m30170l() {
        return this.f33990n;
    }

    /* JADX INFO: renamed from: m */
    public boolean m30171m() {
        return this.f33990n != b.Ok;
    }

    /* JADX INFO: renamed from: n */
    public void m30172n() {
        this.f33989m = Boolean.TRUE;
    }

    /* JADX INFO: renamed from: o */
    public void m30173o(Map<String, Object> map) {
        this.f33999w = map;
    }

    /* JADX INFO: renamed from: p */
    public boolean m30174p(b bVar, String str, boolean z9) {
        return m30175q(bVar, str, z9, null);
    }

    /* JADX INFO: renamed from: q */
    public boolean m30175q(b bVar, String str, boolean z9, String str2) {
        boolean z10;
        boolean z11;
        synchronized (this.f33998v) {
            z10 = true;
            if (bVar != null) {
                try {
                    this.f33990n = bVar;
                    z11 = true;
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                z11 = false;
            }
            if (str != null) {
                this.f33994r = str;
                z11 = true;
            }
            if (z9) {
                this.f33986j.addAndGet(1);
                z11 = true;
            }
            if (str2 != null) {
                this.f33997u = str2;
            } else {
                z10 = z11;
            }
            if (z10) {
                this.f33989m = null;
                Date dateM31811c = DateUtils2.m31811c();
                this.f33985i = dateM31811c;
                if (dateM31811c != null) {
                    this.f33991o = Long.valueOf(m30167i(dateM31811c));
                }
            }
        }
        return z10;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f33988l != null) {
            objectWriter2.mo30313n("sid").mo30302c(this.f33988l.toString());
        }
        if (this.f33987k != null) {
            objectWriter2.mo30313n("did").mo30302c(this.f33987k);
        }
        if (this.f33989m != null) {
            objectWriter2.mo30313n("init").mo30308i(this.f33989m);
        }
        objectWriter2.mo30313n("started").mo30306g(iLogger, this.f33984e);
        objectWriter2.mo30313n(NotificationCompat.CATEGORY_STATUS).mo30306g(iLogger, this.f33990n.name().toLowerCase(Locale.ROOT));
        if (this.f33991o != null) {
            objectWriter2.mo30313n("seq").mo30305f(this.f33991o);
        }
        objectWriter2.mo30313n("errors").mo30300a(this.f33986j.intValue());
        if (this.f33992p != null) {
            objectWriter2.mo30313n("duration").mo30305f(this.f33992p);
        }
        if (this.f33985i != null) {
            objectWriter2.mo30313n("timestamp").mo30306g(iLogger, this.f33985i);
        }
        if (this.f33997u != null) {
            objectWriter2.mo30313n("abnormal_mechanism").mo30306g(iLogger, this.f33997u);
        }
        objectWriter2.mo30313n("attrs");
        objectWriter2.mo30312m();
        objectWriter2.mo30313n(BuildConfig.BUILD_TYPE).mo30306g(iLogger, this.f33996t);
        if (this.f33995s != null) {
            objectWriter2.mo30313n("environment").mo30306g(iLogger, this.f33995s);
        }
        if (this.f33993q != null) {
            objectWriter2.mo30313n("ip_address").mo30306g(iLogger, this.f33993q);
        }
        if (this.f33994r != null) {
            objectWriter2.mo30313n("user_agent").mo30306g(iLogger, this.f33994r);
        }
        objectWriter2.mo30310k();
        Map<String, Object> map = this.f33999w;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f33999w.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public Session(String str, User user, String str2, String str3) {
        this(b.Ok, DateUtils2.m31811c(), DateUtils2.m31811c(), 0, str, UUID.randomUUID(), Boolean.TRUE, null, null, user != null ? user.m31923l() : null, null, str2, str3, null);
    }
}
