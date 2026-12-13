package io.sentry;

import io.sentry.util.CollectionUtils;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.e, reason: use source file name */
/* JADX INFO: compiled from: Breadcrumb.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Breadcrumb implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final Long f35243e;

    /* JADX INFO: renamed from: i */
    public Date f35244i;

    /* JADX INFO: renamed from: j */
    public String f35245j;

    /* JADX INFO: renamed from: k */
    public String f35246k;

    /* JADX INFO: renamed from: l */
    public Map<String, Object> f35247l;

    /* JADX INFO: renamed from: m */
    public String f35248m;

    /* JADX INFO: renamed from: n */
    public String f35249n;

    /* JADX INFO: renamed from: o */
    public SentryLevel f35250o;

    /* JADX INFO: renamed from: p */
    public Map<String, Object> f35251p;

    /* JADX INFO: renamed from: io.sentry.e$a */
    /* JADX INFO: compiled from: Breadcrumb.java */
    public static final class a implements JsonDeserializer2<Breadcrumb> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Breadcrumb mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            Date dateM31811c = DateUtils2.m31811c();
            Map concurrentHashMap = new ConcurrentHashMap();
            String strMo30282P = null;
            String strMo30282P2 = null;
            String strMo30282P3 = null;
            String strMo30282P4 = null;
            SentryLevel sentryLevelMo30073a = null;
            ConcurrentHashMap concurrentHashMap2 = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "origin":
                        strMo30282P4 = objectReader2.mo30282P();
                        break;
                    case "data":
                        Map mapM32706d = CollectionUtils.m32706d((Map) objectReader2.mo30297y0());
                        if (mapM32706d == null) {
                            break;
                        } else {
                            concurrentHashMap = mapM32706d;
                            break;
                        }
                        break;
                    case "type":
                        strMo30282P2 = objectReader2.mo30282P();
                        break;
                    case "category":
                        strMo30282P3 = objectReader2.mo30282P();
                        break;
                    case "timestamp":
                        Date dateMo30287d0 = objectReader2.mo30287d0(iLogger);
                        if (dateMo30287d0 == null) {
                            break;
                        } else {
                            dateM31811c = dateMo30287d0;
                            break;
                        }
                        break;
                    case "level":
                        try {
                            sentryLevelMo30073a = new SentryLevel.a().mo30073a(objectReader2, iLogger);
                            break;
                        } catch (Exception e10) {
                            iLogger.mo30035a(SentryLevel.ERROR, e10, "Error when deserializing SentryLevel", new Object[0]);
                            break;
                        }
                        break;
                    case "message":
                        strMo30282P = objectReader2.mo30282P();
                        break;
                    default:
                        if (concurrentHashMap2 == null) {
                            concurrentHashMap2 = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap2, strMo30286a0);
                        break;
                }
            }
            Breadcrumb breadcrumb = new Breadcrumb(dateM31811c);
            breadcrumb.f35245j = strMo30282P;
            breadcrumb.f35246k = strMo30282P2;
            breadcrumb.f35247l = concurrentHashMap;
            breadcrumb.f35248m = strMo30282P3;
            breadcrumb.f35249n = strMo30282P4;
            breadcrumb.f35250o = sentryLevelMo30073a;
            breadcrumb.m31706r(concurrentHashMap2);
            objectReader2.mo30291k();
            return breadcrumb;
        }
    }

    public Breadcrumb(Date date) {
        this.f35247l = new ConcurrentHashMap();
        this.f35244i = date;
        this.f35243e = null;
    }

    /* JADX INFO: renamed from: s */
    public static Breadcrumb m31694s(String str, String str2, String str3, String str4, Map<String, Object> map) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.m31705q("user");
        breadcrumb.m31701m("ui." + str);
        if (str2 != null) {
            breadcrumb.m31702n("view.id", str2);
        }
        if (str3 != null) {
            breadcrumb.m31702n("view.class", str3);
        }
        if (str4 != null) {
            breadcrumb.m31702n("view.tag", str4);
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            breadcrumb.m31696h().put(entry.getKey(), entry.getValue());
        }
        breadcrumb.m31703o(SentryLevel.INFO);
        return breadcrumb;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Breadcrumb.class != obj.getClass()) {
            return false;
        }
        Breadcrumb breadcrumb = (Breadcrumb) obj;
        return m31699k().getTime() == breadcrumb.m31699k().getTime() && Objects.m32752a(this.f35245j, breadcrumb.f35245j) && Objects.m32752a(this.f35246k, breadcrumb.f35246k) && Objects.m32752a(this.f35248m, breadcrumb.f35248m) && Objects.m32752a(this.f35249n, breadcrumb.f35249n) && this.f35250o == breadcrumb.f35250o;
    }

    /* JADX INFO: renamed from: g */
    public String m31695g() {
        return this.f35248m;
    }

    /* JADX INFO: renamed from: h */
    public Map<String, Object> m31696h() {
        return this.f35247l;
    }

    public int hashCode() {
        return Objects.m32753b(this.f35244i, this.f35245j, this.f35246k, this.f35248m, this.f35249n, this.f35250o);
    }

    /* JADX INFO: renamed from: i */
    public SentryLevel m31697i() {
        return this.f35250o;
    }

    /* JADX INFO: renamed from: j */
    public String m31698j() {
        return this.f35245j;
    }

    /* JADX INFO: renamed from: k */
    public Date m31699k() {
        Date date = this.f35244i;
        if (date != null) {
            return (Date) date.clone();
        }
        Long l10 = this.f35243e;
        if (l10 == null) {
            throw new IllegalStateException("No timestamp set for breadcrumb");
        }
        Date dateM31812d = DateUtils2.m31812d(l10.longValue());
        this.f35244i = dateM31812d;
        return dateM31812d;
    }

    /* JADX INFO: renamed from: l */
    public String m31700l() {
        return this.f35246k;
    }

    /* JADX INFO: renamed from: m */
    public void m31701m(String str) {
        this.f35248m = str;
    }

    /* JADX INFO: renamed from: n */
    public void m31702n(String str, Object obj) {
        this.f35247l.put(str, obj);
    }

    /* JADX INFO: renamed from: o */
    public void m31703o(SentryLevel sentryLevel) {
        this.f35250o = sentryLevel;
    }

    /* JADX INFO: renamed from: p */
    public void m31704p(String str) {
        this.f35245j = str;
    }

    /* JADX INFO: renamed from: q */
    public void m31705q(String str) {
        this.f35246k = str;
    }

    /* JADX INFO: renamed from: r */
    public void m31706r(Map<String, Object> map) {
        this.f35251p = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        objectWriter2.mo30313n("timestamp").mo30306g(iLogger, m31699k());
        if (this.f35245j != null) {
            objectWriter2.mo30313n("message").mo30302c(this.f35245j);
        }
        if (this.f35246k != null) {
            objectWriter2.mo30313n("type").mo30302c(this.f35246k);
        }
        objectWriter2.mo30313n("data").mo30306g(iLogger, this.f35247l);
        if (this.f35248m != null) {
            objectWriter2.mo30313n("category").mo30302c(this.f35248m);
        }
        if (this.f35249n != null) {
            objectWriter2.mo30313n("origin").mo30302c(this.f35249n);
        }
        if (this.f35250o != null) {
            objectWriter2.mo30313n("level").mo30306g(iLogger, this.f35250o);
        }
        Map<String, Object> map = this.f35251p;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f35251p.get(str);
                objectWriter2.mo30313n(str);
                objectWriter2.mo30306g(iLogger, obj);
            }
        }
        objectWriter2.mo30310k();
    }

    public Breadcrumb(long j10) {
        this.f35247l = new ConcurrentHashMap();
        this.f35243e = Long.valueOf(j10);
        this.f35244i = null;
    }

    public Breadcrumb(Breadcrumb breadcrumb) {
        this.f35247l = new ConcurrentHashMap();
        this.f35244i = breadcrumb.f35244i;
        this.f35243e = breadcrumb.f35243e;
        this.f35245j = breadcrumb.f35245j;
        this.f35246k = breadcrumb.f35246k;
        this.f35248m = breadcrumb.f35248m;
        this.f35249n = breadcrumb.f35249n;
        Map<String, Object> mapM32706d = CollectionUtils.m32706d(breadcrumb.f35247l);
        if (mapM32706d != null) {
            this.f35247l = mapM32706d;
        }
        this.f35251p = CollectionUtils.m32706d(breadcrumb.f35251p);
        this.f35250o = breadcrumb.f35250o;
    }

    public Breadcrumb() {
        this(System.currentTimeMillis());
    }
}
