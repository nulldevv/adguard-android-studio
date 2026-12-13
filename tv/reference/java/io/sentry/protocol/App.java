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
/* JADX INFO: loaded from: classes2.dex */
public final class App implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f15613e;

    /* JADX INFO: renamed from: i */
    public Date f15614i;

    /* JADX INFO: renamed from: j */
    public String f15615j;

    /* JADX INFO: renamed from: k */
    public String f15616k;

    /* JADX INFO: renamed from: l */
    public String f15617l;

    /* JADX INFO: renamed from: m */
    public String f15618m;

    /* JADX INFO: renamed from: n */
    public String f15619n;

    /* JADX INFO: renamed from: o */
    public Map<String, String> f15620o;

    /* JADX INFO: renamed from: p */
    public List<String> f15621p;

    /* JADX INFO: renamed from: q */
    public String f15622q;

    /* JADX INFO: renamed from: r */
    public Boolean f15623r;

    /* JADX INFO: renamed from: s */
    public Map<String, Object> f15624s;

    /* JADX INFO: renamed from: io.sentry.protocol.a$a */
    /* JADX INFO: compiled from: App.java */
    public static final class a implements JsonDeserializer2<App> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public App mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            App app = new App();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "device_app_hash":
                        app.f15615j = objectReader2.mo16100P();
                        break;
                    case "start_type":
                        app.f15622q = objectReader2.mo16100P();
                        break;
                    case "view_names":
                        List<String> list = (List) objectReader2.mo16115w0();
                        if (list == null) {
                            break;
                        } else {
                            app.m17794u(list);
                            break;
                        }
                        break;
                    case "app_version":
                        app.f15618m = objectReader2.mo16100P();
                        break;
                    case "in_foreground":
                        app.f15623r = objectReader2.mo16108i0();
                        break;
                    case "build_type":
                        app.f15616k = objectReader2.mo16100P();
                        break;
                    case "app_identifier":
                        app.f15613e = objectReader2.mo16100P();
                        break;
                    case "app_start_time":
                        app.f15614i = objectReader2.mo16105d0(iLogger);
                        break;
                    case "permissions":
                        app.f15620o = CollectionUtils.m18526d((Map) objectReader2.mo16115w0());
                        break;
                    case "app_name":
                        app.f15617l = objectReader2.mo16100P();
                        break;
                    case "app_build":
                        app.f15619n = objectReader2.mo16100P();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            app.m17793t(concurrentHashMap);
            objectReader2.mo16109j();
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
        return Objects.m18572a(this.f15613e, app.f15613e) && Objects.m18572a(this.f15614i, app.f15614i) && Objects.m18572a(this.f15615j, app.f15615j) && Objects.m18572a(this.f15616k, app.f15616k) && Objects.m18572a(this.f15617l, app.f15617l) && Objects.m18572a(this.f15618m, app.f15618m) && Objects.m18572a(this.f15619n, app.f15619n) && Objects.m18572a(this.f15620o, app.f15620o) && Objects.m18572a(this.f15623r, app.f15623r) && Objects.m18572a(this.f15621p, app.f15621p) && Objects.m18572a(this.f15622q, app.f15622q);
    }

    public int hashCode() {
        return Objects.m18573b(this.f15613e, this.f15614i, this.f15615j, this.f15616k, this.f15617l, this.f15618m, this.f15619n, this.f15620o, this.f15623r, this.f15621p, this.f15622q);
    }

    /* JADX INFO: renamed from: k */
    public Boolean m17784k() {
        return this.f15623r;
    }

    /* JADX INFO: renamed from: l */
    public void m17785l(String str) {
        this.f15619n = str;
    }

    /* JADX INFO: renamed from: m */
    public void m17786m(String str) {
        this.f15613e = str;
    }

    /* JADX INFO: renamed from: n */
    public void m17787n(String str) {
        this.f15617l = str;
    }

    /* JADX INFO: renamed from: o */
    public void m17788o(Date date) {
        this.f15614i = date;
    }

    /* JADX INFO: renamed from: p */
    public void m17789p(String str) {
        this.f15618m = str;
    }

    /* JADX INFO: renamed from: q */
    public void m17790q(Boolean bool) {
        this.f15623r = bool;
    }

    /* JADX INFO: renamed from: r */
    public void m17791r(Map<String, String> map) {
        this.f15620o = map;
    }

    /* JADX INFO: renamed from: s */
    public void m17792s(String str) {
        this.f15622q = str;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15613e != null) {
            objectWriter2.mo16133n("app_identifier").mo16122c(this.f15613e);
        }
        if (this.f15614i != null) {
            objectWriter2.mo16133n("app_start_time").mo16126g(iLogger, this.f15614i);
        }
        if (this.f15615j != null) {
            objectWriter2.mo16133n("device_app_hash").mo16122c(this.f15615j);
        }
        if (this.f15616k != null) {
            objectWriter2.mo16133n("build_type").mo16122c(this.f15616k);
        }
        if (this.f15617l != null) {
            objectWriter2.mo16133n("app_name").mo16122c(this.f15617l);
        }
        if (this.f15618m != null) {
            objectWriter2.mo16133n("app_version").mo16122c(this.f15618m);
        }
        if (this.f15619n != null) {
            objectWriter2.mo16133n("app_build").mo16122c(this.f15619n);
        }
        Map<String, String> map = this.f15620o;
        if (map != null && !map.isEmpty()) {
            objectWriter2.mo16133n("permissions").mo16126g(iLogger, this.f15620o);
        }
        if (this.f15623r != null) {
            objectWriter2.mo16133n("in_foreground").mo16128i(this.f15623r);
        }
        if (this.f15621p != null) {
            objectWriter2.mo16133n("view_names").mo16126g(iLogger, this.f15621p);
        }
        if (this.f15622q != null) {
            objectWriter2.mo16133n("start_type").mo16122c(this.f15622q);
        }
        Map<String, Object> map2 = this.f15624s;
        if (map2 != null) {
            for (String str : map2.keySet()) {
                objectWriter2.mo16133n(str).mo16126g(iLogger, this.f15624s.get(str));
            }
        }
        objectWriter2.mo16129j();
    }

    /* JADX INFO: renamed from: t */
    public void m17793t(Map<String, Object> map) {
        this.f15624s = map;
    }

    /* JADX INFO: renamed from: u */
    public void m17794u(List<String> list) {
        this.f15621p = list;
    }

    public App(App app) {
        this.f15619n = app.f15619n;
        this.f15613e = app.f15613e;
        this.f15617l = app.f15617l;
        this.f15614i = app.f15614i;
        this.f15618m = app.f15618m;
        this.f15616k = app.f15616k;
        this.f15615j = app.f15615j;
        this.f15620o = CollectionUtils.m18526d(app.f15620o);
        this.f15623r = app.f15623r;
        this.f15621p = CollectionUtils.m18525c(app.f15621p);
        this.f15622q = app.f15622q;
        this.f15624s = CollectionUtils.m18526d(app.f15624s);
    }
}
