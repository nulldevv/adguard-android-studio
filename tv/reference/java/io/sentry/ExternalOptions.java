package io.sentry;

import com.adguard.dnslibs.BuildConfig;
import io.sentry.config.PropertiesProvider;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: io.sentry.A, reason: use source file name */
/* JADX INFO: compiled from: ExternalOptions.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ExternalOptions {

    /* JADX INFO: renamed from: A */
    public List<String> f14034A;

    /* JADX INFO: renamed from: B */
    public Boolean f14035B;

    /* JADX INFO: renamed from: C */
    public Boolean f14036C;

    /* JADX INFO: renamed from: D */
    public SentryOptions.g f14037D;

    /* JADX INFO: renamed from: a */
    public String f14038a;

    /* JADX INFO: renamed from: b */
    public String f14039b;

    /* JADX INFO: renamed from: c */
    public String f14040c;

    /* JADX INFO: renamed from: d */
    public String f14041d;

    /* JADX INFO: renamed from: e */
    public String f14042e;

    /* JADX INFO: renamed from: f */
    public Boolean f14043f;

    /* JADX INFO: renamed from: g */
    public Boolean f14044g;

    /* JADX INFO: renamed from: h */
    public Boolean f14045h;

    /* JADX INFO: renamed from: i */
    public Boolean f14046i;

    /* JADX INFO: renamed from: j */
    public Double f14047j;

    /* JADX INFO: renamed from: k */
    public Double f14048k;

    /* JADX INFO: renamed from: l */
    public SentryOptions.j f14049l;

    /* JADX INFO: renamed from: n */
    public SentryOptions.i f14051n;

    /* JADX INFO: renamed from: s */
    public String f14056s;

    /* JADX INFO: renamed from: t */
    public Long f14057t;

    /* JADX INFO: renamed from: v */
    public Boolean f14059v;

    /* JADX INFO: renamed from: w */
    public Boolean f14060w;

    /* JADX INFO: renamed from: y */
    public Boolean f14062y;

    /* JADX INFO: renamed from: z */
    public Boolean f14063z;

    /* JADX INFO: renamed from: m */
    public final Map<String, String> f14050m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: o */
    public final List<String> f14052o = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: p */
    public final List<String> f14053p = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: q */
    public List<String> f14054q = null;

    /* JADX INFO: renamed from: r */
    public final List<String> f14055r = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: u */
    public final Set<Class<? extends Throwable>> f14058u = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: x */
    public Set<String> f14061x = new CopyOnWriteArraySet();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static ExternalOptions m15794g(PropertiesProvider propertiesProvider, ILogger iLogger) {
        ExternalOptions externalOptions = new ExternalOptions();
        externalOptions.m15808N(propertiesProvider.getProperty("dsn"));
        externalOptions.m15815U(propertiesProvider.getProperty("environment"));
        externalOptions.m15826c0(propertiesProvider.getProperty(BuildConfig.BUILD_TYPE));
        externalOptions.m15807M(propertiesProvider.getProperty("dist"));
        externalOptions.m15832f0(propertiesProvider.getProperty("servername"));
        externalOptions.m15813S(propertiesProvider.m17464b("uncaught.handler.enabled"));
        externalOptions.m15819Y(propertiesProvider.m17464b("uncaught.handler.print-stacktrace"));
        externalOptions.m15812R(propertiesProvider.m17464b("enable-tracing"));
        externalOptions.m15835h0(propertiesProvider.m17466d("traces-sample-rate"));
        externalOptions.m15820Z(propertiesProvider.m17466d("profiles-sample-rate"));
        externalOptions.m15806L(propertiesProvider.m17464b("debug"));
        externalOptions.m15810P(propertiesProvider.m17464b("enable-deduplication"));
        externalOptions.m15828d0(propertiesProvider.m17464b("send-client-reports"));
        String property = propertiesProvider.getProperty("max-request-body-size");
        if (property != null) {
            externalOptions.m15818X(SentryOptions.j.valueOf(property.toUpperCase(Locale.ROOT)));
        }
        for (Map.Entry<String, String> entry : propertiesProvider.mo17460a("tags").entrySet()) {
            externalOptions.m15833g0(entry.getKey(), entry.getValue());
        }
        String property2 = propertiesProvider.getProperty("proxy.host");
        String property3 = propertiesProvider.getProperty("proxy.user");
        String property4 = propertiesProvider.getProperty("proxy.pass");
        String strM17467e = propertiesProvider.m17467e("proxy.port", "80");
        if (property2 != null) {
            externalOptions.m15824b0(new SentryOptions.i(property2, strM17467e, property3, property4));
        }
        Iterator<String> it = propertiesProvider.m17468f("in-app-includes").iterator();
        while (it.hasNext()) {
            externalOptions.m15829e(it.next());
        }
        Iterator<String> it2 = propertiesProvider.m17468f("in-app-excludes").iterator();
        while (it2.hasNext()) {
            externalOptions.m15827d(it2.next());
        }
        List<String> listM17468f = propertiesProvider.getProperty("trace-propagation-targets") != null ? propertiesProvider.m17468f("trace-propagation-targets") : null;
        if (listM17468f == null && propertiesProvider.getProperty("tracing-origins") != null) {
            listM17468f = propertiesProvider.m17468f("tracing-origins");
        }
        if (listM17468f != null) {
            Iterator<String> it3 = listM17468f.iterator();
            while (it3.hasNext()) {
                externalOptions.m15831f(it3.next());
            }
        }
        Iterator<String> it4 = propertiesProvider.m17468f("context-tags").iterator();
        while (it4.hasNext()) {
            externalOptions.m15823b(it4.next());
        }
        externalOptions.m15822a0(propertiesProvider.getProperty("proguard-uuid"));
        Iterator<String> it5 = propertiesProvider.m17468f("bundle-ids").iterator();
        while (it5.hasNext()) {
            externalOptions.m15821a(it5.next());
        }
        externalOptions.m15816V(propertiesProvider.m17465c("idle-timeout"));
        externalOptions.m15814T(propertiesProvider.m17464b("enabled"));
        externalOptions.m15811Q(propertiesProvider.m17464b("enable-pretty-serialization-output"));
        externalOptions.m15830e0(propertiesProvider.m17464b("send-modules"));
        externalOptions.m15817W(propertiesProvider.m17468f("ignored-checkins"));
        externalOptions.m15809O(propertiesProvider.m17464b("enable-backpressure-handling"));
        for (String str : propertiesProvider.m17468f("ignored-exceptions-for-type")) {
            try {
                Class<?> cls = Class.forName(str);
                if (Throwable.class.isAssignableFrom(cls)) {
                    externalOptions.m15825c(cls);
                } else {
                    iLogger.mo15857c(SentryLevel.WARNING, "Skipping setting %s as ignored-exception-for-type. Reason: %s does not extend Throwable", str, str);
                }
            } catch (ClassNotFoundException unused) {
                iLogger.mo15857c(SentryLevel.WARNING, "Skipping setting %s as ignored-exception-for-type. Reason: %s class is not found", str, str);
            }
        }
        Long lM17465c = propertiesProvider.m17465c("cron.default-checkin-margin");
        Long lM17465c2 = propertiesProvider.m17465c("cron.default-max-runtime");
        String property5 = propertiesProvider.getProperty("cron.default-timezone");
        Long lM17465c3 = propertiesProvider.m17465c("cron.default-failure-issue-threshold");
        Long lM17465c4 = propertiesProvider.m17465c("cron.default-recovery-threshold");
        if (lM17465c != null || lM17465c2 != null || property5 != null || lM17465c3 != null || lM17465c4 != null) {
            SentryOptions.g gVar = new SentryOptions.g();
            gVar.m18129f(lM17465c);
            gVar.m18131h(lM17465c2);
            gVar.m18133j(property5);
            gVar.m18130g(lM17465c3);
            gVar.m18132i(lM17465c4);
            externalOptions.m15805K(gVar);
        }
        return externalOptions;
    }

    /* JADX INFO: renamed from: A */
    public String m15795A() {
        return this.f14040c;
    }

    /* JADX INFO: renamed from: B */
    public Boolean m15796B() {
        return this.f14060w;
    }

    /* JADX INFO: renamed from: C */
    public String m15797C() {
        return this.f14042e;
    }

    /* JADX INFO: renamed from: D */
    public Map<String, String> m15798D() {
        return this.f14050m;
    }

    /* JADX INFO: renamed from: E */
    public List<String> m15799E() {
        return this.f14054q;
    }

    /* JADX INFO: renamed from: F */
    public Double m15800F() {
        return this.f14047j;
    }

    /* JADX INFO: renamed from: G */
    public Boolean m15801G() {
        return this.f14036C;
    }

    /* JADX INFO: renamed from: H */
    public Boolean m15802H() {
        return this.f14063z;
    }

    /* JADX INFO: renamed from: I */
    public Boolean m15803I() {
        return this.f14062y;
    }

    /* JADX INFO: renamed from: J */
    public Boolean m15804J() {
        return this.f14035B;
    }

    /* JADX INFO: renamed from: K */
    public void m15805K(SentryOptions.g gVar) {
        this.f14037D = gVar;
    }

    /* JADX INFO: renamed from: L */
    public void m15806L(Boolean bool) {
        this.f14044g = bool;
    }

    /* JADX INFO: renamed from: M */
    public void m15807M(String str) {
        this.f14041d = str;
    }

    /* JADX INFO: renamed from: N */
    public void m15808N(String str) {
        this.f14038a = str;
    }

    /* JADX INFO: renamed from: O */
    public void m15809O(Boolean bool) {
        this.f14036C = bool;
    }

    /* JADX INFO: renamed from: P */
    public void m15810P(Boolean bool) {
        this.f14045h = bool;
    }

    /* JADX INFO: renamed from: Q */
    public void m15811Q(Boolean bool) {
        this.f14063z = bool;
    }

    /* JADX INFO: renamed from: R */
    public void m15812R(Boolean bool) {
        this.f14046i = bool;
    }

    /* JADX INFO: renamed from: S */
    public void m15813S(Boolean bool) {
        this.f14043f = bool;
    }

    /* JADX INFO: renamed from: T */
    public void m15814T(Boolean bool) {
        this.f14062y = bool;
    }

    /* JADX INFO: renamed from: U */
    public void m15815U(String str) {
        this.f14039b = str;
    }

    /* JADX INFO: renamed from: V */
    public void m15816V(Long l9) {
        this.f14057t = l9;
    }

    /* JADX INFO: renamed from: W */
    public void m15817W(List<String> list) {
        this.f14034A = list;
    }

    /* JADX INFO: renamed from: X */
    public void m15818X(SentryOptions.j jVar) {
        this.f14049l = jVar;
    }

    /* JADX INFO: renamed from: Y */
    public void m15819Y(Boolean bool) {
        this.f14059v = bool;
    }

    /* JADX INFO: renamed from: Z */
    public void m15820Z(Double d9) {
        this.f14048k = d9;
    }

    /* JADX INFO: renamed from: a */
    public void m15821a(String str) {
        this.f14061x.add(str);
    }

    /* JADX INFO: renamed from: a0 */
    public void m15822a0(String str) {
        this.f14056s = str;
    }

    /* JADX INFO: renamed from: b */
    public void m15823b(String str) {
        this.f14055r.add(str);
    }

    /* JADX INFO: renamed from: b0 */
    public void m15824b0(SentryOptions.i iVar) {
        this.f14051n = iVar;
    }

    /* JADX INFO: renamed from: c */
    public void m15825c(Class<? extends Throwable> cls) {
        this.f14058u.add(cls);
    }

    /* JADX INFO: renamed from: c0 */
    public void m15826c0(String str) {
        this.f14040c = str;
    }

    /* JADX INFO: renamed from: d */
    public void m15827d(String str) {
        this.f14052o.add(str);
    }

    /* JADX INFO: renamed from: d0 */
    public void m15828d0(Boolean bool) {
        this.f14060w = bool;
    }

    /* JADX INFO: renamed from: e */
    public void m15829e(String str) {
        this.f14053p.add(str);
    }

    /* JADX INFO: renamed from: e0 */
    public void m15830e0(Boolean bool) {
        this.f14035B = bool;
    }

    /* JADX INFO: renamed from: f */
    public void m15831f(String str) {
        if (this.f14054q == null) {
            this.f14054q = new CopyOnWriteArrayList();
        }
        if (str.isEmpty()) {
            return;
        }
        this.f14054q.add(str);
    }

    /* JADX INFO: renamed from: f0 */
    public void m15832f0(String str) {
        this.f14042e = str;
    }

    /* JADX INFO: renamed from: g0 */
    public void m15833g0(String str, String str2) {
        this.f14050m.put(str, str2);
    }

    /* JADX INFO: renamed from: h */
    public Set<String> m15834h() {
        return this.f14061x;
    }

    /* JADX INFO: renamed from: h0 */
    public void m15835h0(Double d9) {
        this.f14047j = d9;
    }

    /* JADX INFO: renamed from: i */
    public List<String> m15836i() {
        return this.f14055r;
    }

    /* JADX INFO: renamed from: j */
    public SentryOptions.g m15837j() {
        return this.f14037D;
    }

    /* JADX INFO: renamed from: k */
    public Boolean m15838k() {
        return this.f14044g;
    }

    /* JADX INFO: renamed from: l */
    public String m15839l() {
        return this.f14041d;
    }

    /* JADX INFO: renamed from: m */
    public String m15840m() {
        return this.f14038a;
    }

    /* JADX INFO: renamed from: n */
    public Boolean m15841n() {
        return this.f14045h;
    }

    /* JADX INFO: renamed from: o */
    public Boolean m15842o() {
        return this.f14046i;
    }

    /* JADX INFO: renamed from: p */
    public Boolean m15843p() {
        return this.f14043f;
    }

    /* JADX INFO: renamed from: q */
    public String m15844q() {
        return this.f14039b;
    }

    /* JADX INFO: renamed from: r */
    public Long m15845r() {
        return this.f14057t;
    }

    /* JADX INFO: renamed from: s */
    public List<String> m15846s() {
        return this.f14034A;
    }

    /* JADX INFO: renamed from: t */
    public Set<Class<? extends Throwable>> m15847t() {
        return this.f14058u;
    }

    /* JADX INFO: renamed from: u */
    public List<String> m15848u() {
        return this.f14052o;
    }

    /* JADX INFO: renamed from: v */
    public List<String> m15849v() {
        return this.f14053p;
    }

    /* JADX INFO: renamed from: w */
    public Boolean m15850w() {
        return this.f14059v;
    }

    /* JADX INFO: renamed from: x */
    public Double m15851x() {
        return this.f14048k;
    }

    /* JADX INFO: renamed from: y */
    public String m15852y() {
        return this.f14056s;
    }

    /* JADX INFO: renamed from: z */
    public SentryOptions.i m15853z() {
        return this.f14051n;
    }
}
