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
/* JADX INFO: loaded from: classes3.dex */
public final class ExternalOptions {

    /* JADX INFO: renamed from: A */
    public List<String> f33886A;

    /* JADX INFO: renamed from: B */
    public Boolean f33887B;

    /* JADX INFO: renamed from: C */
    public Boolean f33888C;

    /* JADX INFO: renamed from: D */
    public SentryOptions.g f33889D;

    /* JADX INFO: renamed from: a */
    public String f33890a;

    /* JADX INFO: renamed from: b */
    public String f33891b;

    /* JADX INFO: renamed from: c */
    public String f33892c;

    /* JADX INFO: renamed from: d */
    public String f33893d;

    /* JADX INFO: renamed from: e */
    public String f33894e;

    /* JADX INFO: renamed from: f */
    public Boolean f33895f;

    /* JADX INFO: renamed from: g */
    public Boolean f33896g;

    /* JADX INFO: renamed from: h */
    public Boolean f33897h;

    /* JADX INFO: renamed from: i */
    public Boolean f33898i;

    /* JADX INFO: renamed from: j */
    public Double f33899j;

    /* JADX INFO: renamed from: k */
    public Double f33900k;

    /* JADX INFO: renamed from: l */
    public SentryOptions.j f33901l;

    /* JADX INFO: renamed from: n */
    public SentryOptions.i f33903n;

    /* JADX INFO: renamed from: s */
    public String f33908s;

    /* JADX INFO: renamed from: t */
    public Long f33909t;

    /* JADX INFO: renamed from: v */
    public Boolean f33911v;

    /* JADX INFO: renamed from: w */
    public Boolean f33912w;

    /* JADX INFO: renamed from: y */
    public Boolean f33914y;

    /* JADX INFO: renamed from: z */
    public Boolean f33915z;

    /* JADX INFO: renamed from: m */
    public final Map<String, String> f33902m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: o */
    public final List<String> f33904o = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: p */
    public final List<String> f33905p = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: q */
    public List<String> f33906q = null;

    /* JADX INFO: renamed from: r */
    public final List<String> f33907r = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: u */
    public final Set<Class<? extends Throwable>> f33910u = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: x */
    public Set<String> f33913x = new CopyOnWriteArraySet();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static ExternalOptions m29974g(PropertiesProvider propertiesProvider, ILogger iLogger) {
        ExternalOptions externalOptions = new ExternalOptions();
        externalOptions.m29988N(propertiesProvider.getProperty("dsn"));
        externalOptions.m29995U(propertiesProvider.getProperty("environment"));
        externalOptions.m30006c0(propertiesProvider.getProperty(BuildConfig.BUILD_TYPE));
        externalOptions.m29987M(propertiesProvider.getProperty("dist"));
        externalOptions.m30012f0(propertiesProvider.getProperty("servername"));
        externalOptions.m29993S(propertiesProvider.m31644b("uncaught.handler.enabled"));
        externalOptions.m29999Y(propertiesProvider.m31644b("uncaught.handler.print-stacktrace"));
        externalOptions.m29992R(propertiesProvider.m31644b("enable-tracing"));
        externalOptions.m30015h0(propertiesProvider.m31646d("traces-sample-rate"));
        externalOptions.m30000Z(propertiesProvider.m31646d("profiles-sample-rate"));
        externalOptions.m29986L(propertiesProvider.m31644b("debug"));
        externalOptions.m29990P(propertiesProvider.m31644b("enable-deduplication"));
        externalOptions.m30008d0(propertiesProvider.m31644b("send-client-reports"));
        String property = propertiesProvider.getProperty("max-request-body-size");
        if (property != null) {
            externalOptions.m29998X(SentryOptions.j.valueOf(property.toUpperCase(Locale.ROOT)));
        }
        for (Map.Entry<String, String> entry : propertiesProvider.mo31640a("tags").entrySet()) {
            externalOptions.m30013g0(entry.getKey(), entry.getValue());
        }
        String property2 = propertiesProvider.getProperty("proxy.host");
        String property3 = propertiesProvider.getProperty("proxy.user");
        String property4 = propertiesProvider.getProperty("proxy.pass");
        String strM31647e = propertiesProvider.m31647e("proxy.port", "80");
        if (property2 != null) {
            externalOptions.m30004b0(new SentryOptions.i(property2, strM31647e, property3, property4));
        }
        Iterator<String> it = propertiesProvider.m31648f("in-app-includes").iterator();
        while (it.hasNext()) {
            externalOptions.m30009e(it.next());
        }
        Iterator<String> it2 = propertiesProvider.m31648f("in-app-excludes").iterator();
        while (it2.hasNext()) {
            externalOptions.m30007d(it2.next());
        }
        List<String> listM31648f = propertiesProvider.getProperty("trace-propagation-targets") != null ? propertiesProvider.m31648f("trace-propagation-targets") : null;
        if (listM31648f == null && propertiesProvider.getProperty("tracing-origins") != null) {
            listM31648f = propertiesProvider.m31648f("tracing-origins");
        }
        if (listM31648f != null) {
            Iterator<String> it3 = listM31648f.iterator();
            while (it3.hasNext()) {
                externalOptions.m30011f(it3.next());
            }
        }
        Iterator<String> it4 = propertiesProvider.m31648f("context-tags").iterator();
        while (it4.hasNext()) {
            externalOptions.m30003b(it4.next());
        }
        externalOptions.m30002a0(propertiesProvider.getProperty("proguard-uuid"));
        Iterator<String> it5 = propertiesProvider.m31648f("bundle-ids").iterator();
        while (it5.hasNext()) {
            externalOptions.m30001a(it5.next());
        }
        externalOptions.m29996V(propertiesProvider.m31645c("idle-timeout"));
        externalOptions.m29994T(propertiesProvider.m31644b("enabled"));
        externalOptions.m29991Q(propertiesProvider.m31644b("enable-pretty-serialization-output"));
        externalOptions.m30010e0(propertiesProvider.m31644b("send-modules"));
        externalOptions.m29997W(propertiesProvider.m31648f("ignored-checkins"));
        externalOptions.m29989O(propertiesProvider.m31644b("enable-backpressure-handling"));
        for (String str : propertiesProvider.m31648f("ignored-exceptions-for-type")) {
            try {
                Class<?> cls = Class.forName(str);
                if (Throwable.class.isAssignableFrom(cls)) {
                    externalOptions.m30005c(cls);
                } else {
                    iLogger.mo30037c(SentryLevel.WARNING, "Skipping setting %s as ignored-exception-for-type. Reason: %s does not extend Throwable", str, str);
                }
            } catch (ClassNotFoundException unused) {
                iLogger.mo30037c(SentryLevel.WARNING, "Skipping setting %s as ignored-exception-for-type. Reason: %s class is not found", str, str);
            }
        }
        Long lM31645c = propertiesProvider.m31645c("cron.default-checkin-margin");
        Long lM31645c2 = propertiesProvider.m31645c("cron.default-max-runtime");
        String property5 = propertiesProvider.getProperty("cron.default-timezone");
        Long lM31645c3 = propertiesProvider.m31645c("cron.default-failure-issue-threshold");
        Long lM31645c4 = propertiesProvider.m31645c("cron.default-recovery-threshold");
        if (lM31645c != null || lM31645c2 != null || property5 != null || lM31645c3 != null || lM31645c4 != null) {
            SentryOptions.g gVar = new SentryOptions.g();
            gVar.m32309f(lM31645c);
            gVar.m32311h(lM31645c2);
            gVar.m32313j(property5);
            gVar.m32310g(lM31645c3);
            gVar.m32312i(lM31645c4);
            externalOptions.m29985K(gVar);
        }
        return externalOptions;
    }

    /* JADX INFO: renamed from: A */
    public String m29975A() {
        return this.f33892c;
    }

    /* JADX INFO: renamed from: B */
    public Boolean m29976B() {
        return this.f33912w;
    }

    /* JADX INFO: renamed from: C */
    public String m29977C() {
        return this.f33894e;
    }

    /* JADX INFO: renamed from: D */
    public Map<String, String> m29978D() {
        return this.f33902m;
    }

    /* JADX INFO: renamed from: E */
    public List<String> m29979E() {
        return this.f33906q;
    }

    /* JADX INFO: renamed from: F */
    public Double m29980F() {
        return this.f33899j;
    }

    /* JADX INFO: renamed from: G */
    public Boolean m29981G() {
        return this.f33888C;
    }

    /* JADX INFO: renamed from: H */
    public Boolean m29982H() {
        return this.f33915z;
    }

    /* JADX INFO: renamed from: I */
    public Boolean m29983I() {
        return this.f33914y;
    }

    /* JADX INFO: renamed from: J */
    public Boolean m29984J() {
        return this.f33887B;
    }

    /* JADX INFO: renamed from: K */
    public void m29985K(SentryOptions.g gVar) {
        this.f33889D = gVar;
    }

    /* JADX INFO: renamed from: L */
    public void m29986L(Boolean bool) {
        this.f33896g = bool;
    }

    /* JADX INFO: renamed from: M */
    public void m29987M(String str) {
        this.f33893d = str;
    }

    /* JADX INFO: renamed from: N */
    public void m29988N(String str) {
        this.f33890a = str;
    }

    /* JADX INFO: renamed from: O */
    public void m29989O(Boolean bool) {
        this.f33888C = bool;
    }

    /* JADX INFO: renamed from: P */
    public void m29990P(Boolean bool) {
        this.f33897h = bool;
    }

    /* JADX INFO: renamed from: Q */
    public void m29991Q(Boolean bool) {
        this.f33915z = bool;
    }

    /* JADX INFO: renamed from: R */
    public void m29992R(Boolean bool) {
        this.f33898i = bool;
    }

    /* JADX INFO: renamed from: S */
    public void m29993S(Boolean bool) {
        this.f33895f = bool;
    }

    /* JADX INFO: renamed from: T */
    public void m29994T(Boolean bool) {
        this.f33914y = bool;
    }

    /* JADX INFO: renamed from: U */
    public void m29995U(String str) {
        this.f33891b = str;
    }

    /* JADX INFO: renamed from: V */
    public void m29996V(Long l10) {
        this.f33909t = l10;
    }

    /* JADX INFO: renamed from: W */
    public void m29997W(List<String> list) {
        this.f33886A = list;
    }

    /* JADX INFO: renamed from: X */
    public void m29998X(SentryOptions.j jVar) {
        this.f33901l = jVar;
    }

    /* JADX INFO: renamed from: Y */
    public void m29999Y(Boolean bool) {
        this.f33911v = bool;
    }

    /* JADX INFO: renamed from: Z */
    public void m30000Z(Double d10) {
        this.f33900k = d10;
    }

    /* JADX INFO: renamed from: a */
    public void m30001a(String str) {
        this.f33913x.add(str);
    }

    /* JADX INFO: renamed from: a0 */
    public void m30002a0(String str) {
        this.f33908s = str;
    }

    /* JADX INFO: renamed from: b */
    public void m30003b(String str) {
        this.f33907r.add(str);
    }

    /* JADX INFO: renamed from: b0 */
    public void m30004b0(SentryOptions.i iVar) {
        this.f33903n = iVar;
    }

    /* JADX INFO: renamed from: c */
    public void m30005c(Class<? extends Throwable> cls) {
        this.f33910u.add(cls);
    }

    /* JADX INFO: renamed from: c0 */
    public void m30006c0(String str) {
        this.f33892c = str;
    }

    /* JADX INFO: renamed from: d */
    public void m30007d(String str) {
        this.f33904o.add(str);
    }

    /* JADX INFO: renamed from: d0 */
    public void m30008d0(Boolean bool) {
        this.f33912w = bool;
    }

    /* JADX INFO: renamed from: e */
    public void m30009e(String str) {
        this.f33905p.add(str);
    }

    /* JADX INFO: renamed from: e0 */
    public void m30010e0(Boolean bool) {
        this.f33887B = bool;
    }

    /* JADX INFO: renamed from: f */
    public void m30011f(String str) {
        if (this.f33906q == null) {
            this.f33906q = new CopyOnWriteArrayList();
        }
        if (str.isEmpty()) {
            return;
        }
        this.f33906q.add(str);
    }

    /* JADX INFO: renamed from: f0 */
    public void m30012f0(String str) {
        this.f33894e = str;
    }

    /* JADX INFO: renamed from: g0 */
    public void m30013g0(String str, String str2) {
        this.f33902m.put(str, str2);
    }

    /* JADX INFO: renamed from: h */
    public Set<String> m30014h() {
        return this.f33913x;
    }

    /* JADX INFO: renamed from: h0 */
    public void m30015h0(Double d10) {
        this.f33899j = d10;
    }

    /* JADX INFO: renamed from: i */
    public List<String> m30016i() {
        return this.f33907r;
    }

    /* JADX INFO: renamed from: j */
    public SentryOptions.g m30017j() {
        return this.f33889D;
    }

    /* JADX INFO: renamed from: k */
    public Boolean m30018k() {
        return this.f33896g;
    }

    /* JADX INFO: renamed from: l */
    public String m30019l() {
        return this.f33893d;
    }

    /* JADX INFO: renamed from: m */
    public String m30020m() {
        return this.f33890a;
    }

    /* JADX INFO: renamed from: n */
    public Boolean m30021n() {
        return this.f33897h;
    }

    /* JADX INFO: renamed from: o */
    public Boolean m30022o() {
        return this.f33898i;
    }

    /* JADX INFO: renamed from: p */
    public Boolean m30023p() {
        return this.f33895f;
    }

    /* JADX INFO: renamed from: q */
    public String m30024q() {
        return this.f33891b;
    }

    /* JADX INFO: renamed from: r */
    public Long m30025r() {
        return this.f33909t;
    }

    /* JADX INFO: renamed from: s */
    public List<String> m30026s() {
        return this.f33886A;
    }

    /* JADX INFO: renamed from: t */
    public Set<Class<? extends Throwable>> m30027t() {
        return this.f33910u;
    }

    /* JADX INFO: renamed from: u */
    public List<String> m30028u() {
        return this.f33904o;
    }

    /* JADX INFO: renamed from: v */
    public List<String> m30029v() {
        return this.f33905p;
    }

    /* JADX INFO: renamed from: w */
    public Boolean m30030w() {
        return this.f33911v;
    }

    /* JADX INFO: renamed from: x */
    public Double m30031x() {
        return this.f33900k;
    }

    /* JADX INFO: renamed from: y */
    public String m30032y() {
        return this.f33908s;
    }

    /* JADX INFO: renamed from: z */
    public SentryOptions.i m30033z() {
        return this.f33903n;
    }
}
