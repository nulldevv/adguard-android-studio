package io.sentry;

import io.sentry.util.CollectionUtils;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.e, reason: use source file name */
/* JADX INFO: compiled from: Breadcrumb.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Breadcrumb implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public final Long f15391e;

    /* JADX INFO: renamed from: i */
    public Date f15392i;

    /* JADX INFO: renamed from: j */
    public String f15393j;

    /* JADX INFO: renamed from: k */
    public String f15394k;

    /* JADX INFO: renamed from: l */
    public Map<String, Object> f15395l;

    /* JADX INFO: renamed from: m */
    public String f15396m;

    /* JADX INFO: renamed from: n */
    public String f15397n;

    /* JADX INFO: renamed from: o */
    public SentryLevel f15398o;

    /* JADX INFO: renamed from: p */
    public Map<String, Object> f15399p;

    /* JADX INFO: renamed from: io.sentry.e$a */
    /* JADX INFO: compiled from: Breadcrumb.java */
    public static final class a implements JsonDeserializer2<Breadcrumb> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Breadcrumb mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            Date dateM17631c = DateUtils.m17631c();
            Map concurrentHashMap = new ConcurrentHashMap();
            String strMo16100P = null;
            String strMo16100P2 = null;
            String strMo16100P3 = null;
            String strMo16100P4 = null;
            SentryLevel sentryLevelMo15893a = null;
            ConcurrentHashMap concurrentHashMap2 = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "origin":
                        strMo16100P4 = objectReader2.mo16100P();
                        break;
                    case "data":
                        Map mapM18526d = CollectionUtils.m18526d((Map) objectReader2.mo16115w0());
                        if (mapM18526d == null) {
                            break;
                        } else {
                            concurrentHashMap = mapM18526d;
                            break;
                        }
                        break;
                    case "type":
                        strMo16100P2 = objectReader2.mo16100P();
                        break;
                    case "category":
                        strMo16100P3 = objectReader2.mo16100P();
                        break;
                    case "timestamp":
                        Date dateMo16105d0 = objectReader2.mo16105d0(iLogger);
                        if (dateMo16105d0 == null) {
                            break;
                        } else {
                            dateM17631c = dateMo16105d0;
                            break;
                        }
                        break;
                    case "level":
                        try {
                            sentryLevelMo15893a = new SentryLevel.a().mo15893a(objectReader2, iLogger);
                            break;
                        } catch (Exception e9) {
                            iLogger.mo15855a(SentryLevel.ERROR, e9, "Error when deserializing SentryLevel", new Object[0]);
                            break;
                        }
                        break;
                    case "message":
                        strMo16100P = objectReader2.mo16100P();
                        break;
                    default:
                        if (concurrentHashMap2 == null) {
                            concurrentHashMap2 = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap2, strMo16104Z);
                        break;
                }
            }
            Breadcrumb breadcrumb = new Breadcrumb(dateM17631c);
            breadcrumb.f15393j = strMo16100P;
            breadcrumb.f15394k = strMo16100P2;
            breadcrumb.f15395l = concurrentHashMap;
            breadcrumb.f15396m = strMo16100P3;
            breadcrumb.f15397n = strMo16100P4;
            breadcrumb.f15398o = sentryLevelMo15893a;
            breadcrumb.m17526r(concurrentHashMap2);
            objectReader2.mo16109j();
            return breadcrumb;
        }
    }

    public Breadcrumb(Date date) {
        this.f15395l = new ConcurrentHashMap();
        this.f15392i = date;
        this.f15391e = null;
    }

    /* JADX INFO: renamed from: s */
    public static Breadcrumb m17514s(String str, String str2, String str3, String str4, Map<String, Object> map) {
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.m17525q("user");
        breadcrumb.m17521m("ui." + str);
        if (str2 != null) {
            breadcrumb.m17522n("view.id", str2);
        }
        if (str3 != null) {
            breadcrumb.m17522n("view.class", str3);
        }
        if (str4 != null) {
            breadcrumb.m17522n("view.tag", str4);
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            breadcrumb.m17516h().put(entry.getKey(), entry.getValue());
        }
        breadcrumb.m17523o(SentryLevel.INFO);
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
        return m17519k().getTime() == breadcrumb.m17519k().getTime() && Objects.m18572a(this.f15393j, breadcrumb.f15393j) && Objects.m18572a(this.f15394k, breadcrumb.f15394k) && Objects.m18572a(this.f15396m, breadcrumb.f15396m) && Objects.m18572a(this.f15397n, breadcrumb.f15397n) && this.f15398o == breadcrumb.f15398o;
    }

    /* JADX INFO: renamed from: g */
    public String m17515g() {
        return this.f15396m;
    }

    /* JADX INFO: renamed from: h */
    public Map<String, Object> m17516h() {
        return this.f15395l;
    }

    public int hashCode() {
        return Objects.m18573b(this.f15392i, this.f15393j, this.f15394k, this.f15396m, this.f15397n, this.f15398o);
    }

    /* JADX INFO: renamed from: i */
    public SentryLevel m17517i() {
        return this.f15398o;
    }

    /* JADX INFO: renamed from: j */
    public String m17518j() {
        return this.f15393j;
    }

    /* JADX INFO: renamed from: k */
    public Date m17519k() {
        Date date = this.f15392i;
        if (date != null) {
            return (Date) date.clone();
        }
        Long l9 = this.f15391e;
        if (l9 == null) {
            throw new IllegalStateException("No timestamp set for breadcrumb");
        }
        Date dateM17632d = DateUtils.m17632d(l9.longValue());
        this.f15392i = dateM17632d;
        return dateM17632d;
    }

    /* JADX INFO: renamed from: l */
    public String m17520l() {
        return this.f15394k;
    }

    /* JADX INFO: renamed from: m */
    public void m17521m(String str) {
        this.f15396m = str;
    }

    /* JADX INFO: renamed from: n */
    public void m17522n(String str, Object obj) {
        this.f15395l.put(str, obj);
    }

    /* JADX INFO: renamed from: o */
    public void m17523o(SentryLevel sentryLevel) {
        this.f15398o = sentryLevel;
    }

    /* JADX INFO: renamed from: p */
    public void m17524p(String str) {
        this.f15393j = str;
    }

    /* JADX INFO: renamed from: q */
    public void m17525q(String str) {
        this.f15394k = str;
    }

    /* JADX INFO: renamed from: r */
    public void m17526r(Map<String, Object> map) {
        this.f15399p = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        objectWriter2.mo16133n("timestamp").mo16126g(iLogger, m17519k());
        if (this.f15393j != null) {
            objectWriter2.mo16133n("message").mo16122c(this.f15393j);
        }
        if (this.f15394k != null) {
            objectWriter2.mo16133n("type").mo16122c(this.f15394k);
        }
        objectWriter2.mo16133n("data").mo16126g(iLogger, this.f15395l);
        if (this.f15396m != null) {
            objectWriter2.mo16133n("category").mo16122c(this.f15396m);
        }
        if (this.f15397n != null) {
            objectWriter2.mo16133n("origin").mo16122c(this.f15397n);
        }
        if (this.f15398o != null) {
            objectWriter2.mo16133n("level").mo16126g(iLogger, this.f15398o);
        }
        Map<String, Object> map = this.f15399p;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f15399p.get(str);
                objectWriter2.mo16133n(str);
                objectWriter2.mo16126g(iLogger, obj);
            }
        }
        objectWriter2.mo16129j();
    }

    public Breadcrumb(long j9) {
        this.f15395l = new ConcurrentHashMap();
        this.f15391e = Long.valueOf(j9);
        this.f15392i = null;
    }

    public Breadcrumb(Breadcrumb breadcrumb) {
        this.f15395l = new ConcurrentHashMap();
        this.f15392i = breadcrumb.f15392i;
        this.f15391e = breadcrumb.f15391e;
        this.f15393j = breadcrumb.f15393j;
        this.f15394k = breadcrumb.f15394k;
        this.f15396m = breadcrumb.f15396m;
        this.f15397n = breadcrumb.f15397n;
        Map<String, Object> mapM18526d = CollectionUtils.m18526d(breadcrumb.f15395l);
        if (mapM18526d != null) {
            this.f15395l = mapM18526d;
        }
        this.f15399p = CollectionUtils.m18526d(breadcrumb.f15399p);
        this.f15398o = breadcrumb.f15398o;
    }

    public Breadcrumb() {
        this(System.currentTimeMillis());
    }
}
