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
/* JADX INFO: loaded from: classes2.dex */
public final class Session implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final Date f14132e;

    /* JADX INFO: renamed from: i */
    public Date f14133i;

    /* JADX INFO: renamed from: j */
    public final AtomicInteger f14134j;

    /* JADX INFO: renamed from: k */
    public final String f14135k;

    /* JADX INFO: renamed from: l */
    public final UUID f14136l;

    /* JADX INFO: renamed from: m */
    public Boolean f14137m;

    /* JADX INFO: renamed from: n */
    public b f14138n;

    /* JADX INFO: renamed from: o */
    public Long f14139o;

    /* JADX INFO: renamed from: p */
    public Double f14140p;

    /* JADX INFO: renamed from: q */
    public final String f14141q;

    /* JADX INFO: renamed from: r */
    public String f14142r;

    /* JADX INFO: renamed from: s */
    public final String f14143s;

    /* JADX INFO: renamed from: t */
    public final String f14144t;

    /* JADX INFO: renamed from: u */
    public String f14145u;

    /* JADX INFO: renamed from: v */
    public final Object f14146v;

    /* JADX INFO: renamed from: w */
    public Map<String, Object> f14147w;

    /* JADX INFO: renamed from: io.sentry.F2$a */
    /* JADX INFO: compiled from: Session.java */
    public static final class a implements JsonDeserializer2<Session> {
        /* JADX INFO: renamed from: c */
        private Exception m15996c(String str, ILogger iLogger) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            iLogger.mo15856b(SentryLevel.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Session mo15893a(ObjectReader2 objectReader2, ILogger iLogger) throws Exception {
            String strMo16100P;
            objectReader2.mo16110l();
            Integer numMo16117y = null;
            b bVarValueOf = null;
            Date dateMo16105d0 = null;
            Date dateMo16105d1 = null;
            ConcurrentHashMap concurrentHashMap = null;
            String strMo16100P2 = null;
            UUID uuidFromString = null;
            Boolean boolMo16108i0 = null;
            Long lMo16096D = null;
            Double dMo16103Y = null;
            String strMo16100P3 = null;
            String strMo16100P4 = null;
            String str = null;
            String strMo16100P5 = null;
            String strMo16100P6 = null;
            while (true) {
                String strMo16100P7 = str;
                String str2 = strMo16100P4;
                String str3 = strMo16100P3;
                Double d9 = dMo16103Y;
                if (objectReader2.peek() != JsonToken2.NAME) {
                    if (bVarValueOf == null) {
                        throw m15996c(NotificationCompat.CATEGORY_STATUS, iLogger);
                    }
                    if (dateMo16105d0 == null) {
                        throw m15996c("started", iLogger);
                    }
                    if (numMo16117y == null) {
                        throw m15996c("errors", iLogger);
                    }
                    if (strMo16100P5 == null) {
                        throw m15996c(BuildConfig.BUILD_TYPE, iLogger);
                    }
                    Session session = new Session(bVarValueOf, dateMo16105d0, dateMo16105d1, numMo16117y.intValue(), strMo16100P2, uuidFromString, boolMo16108i0, lMo16096D, d9, str3, str2, strMo16100P7, strMo16100P5, strMo16100P6);
                    session.m15993o(concurrentHashMap);
                    objectReader2.mo16109j();
                    return session;
                }
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "duration":
                        dMo16103Y = objectReader2.mo16103Y();
                        str = strMo16100P7;
                        strMo16100P4 = str2;
                        strMo16100P3 = str3;
                        break;
                    case "started":
                        dateMo16105d0 = objectReader2.mo16105d0(iLogger);
                        str = strMo16100P7;
                        strMo16100P4 = str2;
                        strMo16100P3 = str3;
                        dMo16103Y = d9;
                        break;
                    case "errors":
                        numMo16117y = objectReader2.mo16117y();
                        str = strMo16100P7;
                        strMo16100P4 = str2;
                        strMo16100P3 = str3;
                        dMo16103Y = d9;
                        break;
                    case "status":
                        String strM18599d = StringUtils.m18599d(objectReader2.mo16100P());
                        if (strM18599d != null) {
                            bVarValueOf = b.valueOf(strM18599d);
                        }
                        str = strMo16100P7;
                        strMo16100P4 = str2;
                        strMo16100P3 = str3;
                        dMo16103Y = d9;
                        break;
                    case "did":
                        strMo16100P2 = objectReader2.mo16100P();
                        str = strMo16100P7;
                        strMo16100P4 = str2;
                        strMo16100P3 = str3;
                        dMo16103Y = d9;
                        break;
                    case "seq":
                        lMo16096D = objectReader2.mo16096D();
                        str = strMo16100P7;
                        strMo16100P4 = str2;
                        strMo16100P3 = str3;
                        dMo16103Y = d9;
                        break;
                    case "sid":
                        try {
                            strMo16100P = objectReader2.mo16100P();
                            try {
                                uuidFromString = UUID.fromString(strMo16100P);
                            } catch (IllegalArgumentException unused) {
                                iLogger.mo15857c(SentryLevel.ERROR, "%s sid is not valid.", strMo16100P);
                            }
                            break;
                        } catch (IllegalArgumentException unused2) {
                            strMo16100P = null;
                        }
                        str = strMo16100P7;
                        strMo16100P4 = str2;
                        strMo16100P3 = str3;
                        dMo16103Y = d9;
                        break;
                    case "init":
                        boolMo16108i0 = objectReader2.mo16108i0();
                        str = strMo16100P7;
                        strMo16100P4 = str2;
                        strMo16100P3 = str3;
                        dMo16103Y = d9;
                        break;
                    case "timestamp":
                        dateMo16105d1 = objectReader2.mo16105d0(iLogger);
                        str = strMo16100P7;
                        strMo16100P4 = str2;
                        strMo16100P3 = str3;
                        dMo16103Y = d9;
                        break;
                    case "attrs":
                        objectReader2.mo16110l();
                        strMo16100P4 = str2;
                        strMo16100P3 = str3;
                        while (objectReader2.peek() == JsonToken2.NAME) {
                            String strMo16104Z2 = objectReader2.mo16104Z();
                            strMo16104Z2.hashCode();
                            switch (strMo16104Z2) {
                                case "environment":
                                    strMo16100P7 = objectReader2.mo16100P();
                                    break;
                                case "release":
                                    strMo16100P5 = objectReader2.mo16100P();
                                    break;
                                case "ip_address":
                                    strMo16100P3 = objectReader2.mo16100P();
                                    break;
                                case "user_agent":
                                    strMo16100P4 = objectReader2.mo16100P();
                                    break;
                                default:
                                    objectReader2.mo16114w();
                                    break;
                            }
                        }
                        objectReader2.mo16109j();
                        str = strMo16100P7;
                        dMo16103Y = d9;
                        break;
                    case "abnormal_mechanism":
                        strMo16100P6 = objectReader2.mo16100P();
                        str = strMo16100P7;
                        strMo16100P4 = str2;
                        strMo16100P3 = str3;
                        dMo16103Y = d9;
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        str = strMo16100P7;
                        strMo16100P4 = str2;
                        strMo16100P3 = str3;
                        dMo16103Y = d9;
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

    public Session(b bVar, Date date, Date date2, int i9, String str, UUID uuid, Boolean bool, Long l9, Double d9, String str2, String str3, String str4, String str5, String str6) {
        this.f14146v = new Object();
        this.f14138n = bVar;
        this.f14132e = date;
        this.f14133i = date2;
        this.f14134j = new AtomicInteger(i9);
        this.f14135k = str;
        this.f14136l = uuid;
        this.f14137m = bool;
        this.f14139o = l9;
        this.f14140p = d9;
        this.f14141q = str2;
        this.f14142r = str3;
        this.f14143s = str4;
        this.f14144t = str5;
        this.f14145u = str6;
    }

    /* JADX INFO: renamed from: a */
    public final double m15979a(Date date) {
        return Math.abs(date.getTime() - this.f14132e.getTime()) / 1000.0d;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Session clone() {
        return new Session(this.f14138n, this.f14132e, this.f14133i, this.f14134j.get(), this.f14135k, this.f14136l, this.f14137m, this.f14139o, this.f14140p, this.f14141q, this.f14142r, this.f14143s, this.f14144t, this.f14145u);
    }

    /* JADX INFO: renamed from: c */
    public void m15981c() {
        m15982d(DateUtils.m17631c());
    }

    /* JADX INFO: renamed from: d */
    public void m15982d(Date date) {
        synchronized (this.f14146v) {
            try {
                this.f14137m = null;
                if (this.f14138n == b.Ok) {
                    this.f14138n = b.Exited;
                }
                if (date != null) {
                    this.f14133i = date;
                } else {
                    this.f14133i = DateUtils.m17631c();
                }
                Date date2 = this.f14133i;
                if (date2 != null) {
                    this.f14140p = Double.valueOf(m15979a(date2));
                    this.f14139o = Long.valueOf(m15987i(this.f14133i));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public int m15983e() {
        return this.f14134j.get();
    }

    /* JADX INFO: renamed from: f */
    public String m15984f() {
        return this.f14145u;
    }

    /* JADX INFO: renamed from: g */
    public Boolean m15985g() {
        return this.f14137m;
    }

    /* JADX INFO: renamed from: h */
    public String m15986h() {
        return this.f14144t;
    }

    /* JADX INFO: renamed from: i */
    public final long m15987i(Date date) {
        long time = date.getTime();
        return time < 0 ? Math.abs(time) : time;
    }

    /* JADX INFO: renamed from: j */
    public UUID m15988j() {
        return this.f14136l;
    }

    /* JADX INFO: renamed from: k */
    public Date m15989k() {
        Date date = this.f14132e;
        if (date == null) {
            return null;
        }
        return (Date) date.clone();
    }

    /* JADX INFO: renamed from: l */
    public b m15990l() {
        return this.f14138n;
    }

    /* JADX INFO: renamed from: m */
    public boolean m15991m() {
        return this.f14138n != b.Ok;
    }

    /* JADX INFO: renamed from: n */
    public void m15992n() {
        this.f14137m = Boolean.TRUE;
    }

    /* JADX INFO: renamed from: o */
    public void m15993o(Map<String, Object> map) {
        this.f14147w = map;
    }

    /* JADX INFO: renamed from: p */
    public boolean m15994p(b bVar, String str, boolean z9) {
        return m15995q(bVar, str, z9, null);
    }

    /* JADX INFO: renamed from: q */
    public boolean m15995q(b bVar, String str, boolean z9, String str2) {
        boolean z10;
        boolean z11;
        synchronized (this.f14146v) {
            z10 = true;
            if (bVar != null) {
                try {
                    this.f14138n = bVar;
                    z11 = true;
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                z11 = false;
            }
            if (str != null) {
                this.f14142r = str;
                z11 = true;
            }
            if (z9) {
                this.f14134j.addAndGet(1);
                z11 = true;
            }
            if (str2 != null) {
                this.f14145u = str2;
            } else {
                z10 = z11;
            }
            if (z10) {
                this.f14137m = null;
                Date dateM17631c = DateUtils.m17631c();
                this.f14133i = dateM17631c;
                if (dateM17631c != null) {
                    this.f14139o = Long.valueOf(m15987i(dateM17631c));
                }
            }
        }
        return z10;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f14136l != null) {
            objectWriter2.mo16133n("sid").mo16122c(this.f14136l.toString());
        }
        if (this.f14135k != null) {
            objectWriter2.mo16133n("did").mo16122c(this.f14135k);
        }
        if (this.f14137m != null) {
            objectWriter2.mo16133n("init").mo16128i(this.f14137m);
        }
        objectWriter2.mo16133n("started").mo16126g(iLogger, this.f14132e);
        objectWriter2.mo16133n(NotificationCompat.CATEGORY_STATUS).mo16126g(iLogger, this.f14138n.name().toLowerCase(Locale.ROOT));
        if (this.f14139o != null) {
            objectWriter2.mo16133n("seq").mo16125f(this.f14139o);
        }
        objectWriter2.mo16133n("errors").mo16120a(this.f14134j.intValue());
        if (this.f14140p != null) {
            objectWriter2.mo16133n("duration").mo16125f(this.f14140p);
        }
        if (this.f14133i != null) {
            objectWriter2.mo16133n("timestamp").mo16126g(iLogger, this.f14133i);
        }
        if (this.f14145u != null) {
            objectWriter2.mo16133n("abnormal_mechanism").mo16126g(iLogger, this.f14145u);
        }
        objectWriter2.mo16133n("attrs");
        objectWriter2.mo16131l();
        objectWriter2.mo16133n(BuildConfig.BUILD_TYPE).mo16126g(iLogger, this.f14144t);
        if (this.f14143s != null) {
            objectWriter2.mo16133n("environment").mo16126g(iLogger, this.f14143s);
        }
        if (this.f14141q != null) {
            objectWriter2.mo16133n("ip_address").mo16126g(iLogger, this.f14141q);
        }
        if (this.f14142r != null) {
            objectWriter2.mo16133n("user_agent").mo16126g(iLogger, this.f14142r);
        }
        objectWriter2.mo16129j();
        Map<String, Object> map = this.f14147w;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f14147w.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public Session(String str, User user, String str2, String str3) {
        this(b.Ok, DateUtils.m17631c(), DateUtils.m17631c(), 0, str, UUID.randomUUID(), Boolean.TRUE, null, null, user != null ? user.m17743l() : null, null, str2, str3, null);
    }
}
