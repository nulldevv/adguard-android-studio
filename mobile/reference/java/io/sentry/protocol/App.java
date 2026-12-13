package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.util.CollectionUtils;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.a, reason: use source file name */
/* JADX INFO: compiled from: App.java */
/* JADX INFO: loaded from: classes3.dex */
public final class App implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f35465e;

    /* JADX INFO: renamed from: i */
    public Date f35466i;

    /* JADX INFO: renamed from: j */
    public String f35467j;

    /* JADX INFO: renamed from: k */
    public String f35468k;

    /* JADX INFO: renamed from: l */
    public String f35469l;

    /* JADX INFO: renamed from: m */
    public String f35470m;

    /* JADX INFO: renamed from: n */
    public String f35471n;

    /* JADX INFO: renamed from: o */
    public Map<String, String> f35472o;

    /* JADX INFO: renamed from: p */
    public List<String> f35473p;

    /* JADX INFO: renamed from: q */
    public String f35474q;

    /* JADX INFO: renamed from: r */
    public Boolean f35475r;

    /* JADX INFO: renamed from: s */
    public Map<String, Object> f35476s;

    /* JADX INFO: renamed from: io.sentry.protocol.a$a */
    /* JADX INFO: compiled from: App.java */
    public static final class a implements JsonDeserializer2<App> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public App mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            App app = new App();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "device_app_hash":
                        app.f35467j = objectReader2.mo30282P();
                        break;
                    case "start_type":
                        app.f35474q = objectReader2.mo30282P();
                        break;
                    case "view_names":
                        List<String> list = (List) objectReader2.mo30297y0();
                        if (list == null) {
                            break;
                        } else {
                            app.m31974u(list);
                            break;
                        }
                        break;
                    case "app_version":
                        app.f35470m = objectReader2.mo30282P();
                        break;
                    case "in_foreground":
                        app.f35475r = objectReader2.mo30290h0();
                        break;
                    case "build_type":
                        app.f35468k = objectReader2.mo30282P();
                        break;
                    case "app_identifier":
                        app.f35465e = objectReader2.mo30282P();
                        break;
                    case "app_start_time":
                        app.f35466i = objectReader2.mo30287d0(iLogger);
                        break;
                    case "permissions":
                        app.f35472o = CollectionUtils.m32706d((Map) objectReader2.mo30297y0());
                        break;
                    case "app_name":
                        app.f35469l = objectReader2.mo30282P();
                        break;
                    case "app_build":
                        app.f35471n = objectReader2.mo30282P();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            app.m31973t(concurrentHashMap);
            objectReader2.mo30291k();
            return app;
        }
    }

    public App() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || App.class != obj.getClass()) {
            return false;
        }
        App app = (App) obj;
        return Objects.m32752a(this.f35465e, app.f35465e) && Objects.m32752a(this.f35466i, app.f35466i) && Objects.m32752a(this.f35467j, app.f35467j) && Objects.m32752a(this.f35468k, app.f35468k) && Objects.m32752a(this.f35469l, app.f35469l) && Objects.m32752a(this.f35470m, app.f35470m) && Objects.m32752a(this.f35471n, app.f35471n) && Objects.m32752a(this.f35472o, app.f35472o) && Objects.m32752a(this.f35475r, app.f35475r) && Objects.m32752a(this.f35473p, app.f35473p) && Objects.m32752a(this.f35474q, app.f35474q);
    }

    public int hashCode() {
        return Objects.m32753b(this.f35465e, this.f35466i, this.f35467j, this.f35468k, this.f35469l, this.f35470m, this.f35471n, this.f35472o, this.f35475r, this.f35473p, this.f35474q);
    }

    /* JADX INFO: renamed from: k */
    public Boolean m31964k() {
        return this.f35475r;
    }

    /* JADX INFO: renamed from: l */
    public void m31965l(String str) {
        this.f35471n = str;
    }

    /* JADX INFO: renamed from: m */
    public void m31966m(String str) {
        this.f35465e = str;
    }

    /* JADX INFO: renamed from: n */
    public void m31967n(String str) {
        this.f35469l = str;
    }

    /* JADX INFO: renamed from: o */
    public void m31968o(Date date) {
        this.f35466i = date;
    }

    /* JADX INFO: renamed from: p */
    public void m31969p(String str) {
        this.f35470m = str;
    }

    /* JADX INFO: renamed from: q */
    public void m31970q(Boolean bool) {
        this.f35475r = bool;
    }

    /* JADX INFO: renamed from: r */
    public void m31971r(Map<String, String> map) {
        this.f35472o = map;
    }

    /* JADX INFO: renamed from: s */
    public void m31972s(String str) {
        this.f35474q = str;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35465e != null) {
            objectWriter2.mo30313n("app_identifier").mo30302c(this.f35465e);
        }
        if (this.f35466i != null) {
            objectWriter2.mo30313n("app_start_time").mo30306g(iLogger, this.f35466i);
        }
        if (this.f35467j != null) {
            objectWriter2.mo30313n("device_app_hash").mo30302c(this.f35467j);
        }
        if (this.f35468k != null) {
            objectWriter2.mo30313n("build_type").mo30302c(this.f35468k);
        }
        if (this.f35469l != null) {
            objectWriter2.mo30313n("app_name").mo30302c(this.f35469l);
        }
        if (this.f35470m != null) {
            objectWriter2.mo30313n("app_version").mo30302c(this.f35470m);
        }
        if (this.f35471n != null) {
            objectWriter2.mo30313n("app_build").mo30302c(this.f35471n);
        }
        Map<String, String> map = this.f35472o;
        if (map != null && !map.isEmpty()) {
            objectWriter2.mo30313n("permissions").mo30306g(iLogger, this.f35472o);
        }
        if (this.f35475r != null) {
            objectWriter2.mo30313n("in_foreground").mo30308i(this.f35475r);
        }
        if (this.f35473p != null) {
            objectWriter2.mo30313n("view_names").mo30306g(iLogger, this.f35473p);
        }
        if (this.f35474q != null) {
            objectWriter2.mo30313n("start_type").mo30302c(this.f35474q);
        }
        Map<String, Object> map2 = this.f35476s;
        if (map2 != null) {
            for (String str : map2.keySet()) {
                objectWriter2.mo30313n(str).mo30306g(iLogger, this.f35476s.get(str));
            }
        }
        objectWriter2.mo30310k();
    }

    /* JADX INFO: renamed from: t */
    public void m31973t(Map<String, Object> map) {
        this.f35476s = map;
    }

    /* JADX INFO: renamed from: u */
    public void m31974u(List<String> list) {
        this.f35473p = list;
    }

    public App(App app) {
        this.f35471n = app.f35471n;
        this.f35465e = app.f35465e;
        this.f35469l = app.f35469l;
        this.f35466i = app.f35466i;
        this.f35470m = app.f35470m;
        this.f35468k = app.f35468k;
        this.f35467j = app.f35467j;
        this.f35472o = CollectionUtils.m32706d(app.f35472o);
        this.f35475r = app.f35475r;
        this.f35473p = CollectionUtils.m32705c(app.f35473p);
        this.f35474q = app.f35474q;
        this.f35476s = CollectionUtils.m32706d(app.f35476s);
    }
}
