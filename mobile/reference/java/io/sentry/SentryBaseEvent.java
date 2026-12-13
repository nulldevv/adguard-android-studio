package io.sentry;

import com.adguard.dnslibs.BuildConfig;
import io.sentry.exception.ExceptionMechanismException;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.Request;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.util.CollectionUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.u1, reason: use source file name */
/* JADX INFO: compiled from: SentryBaseEvent.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class SentryBaseEvent {

    /* JADX INFO: renamed from: e */
    public SentryId f35847e;

    /* JADX INFO: renamed from: i */
    public final Contexts f35848i;

    /* JADX INFO: renamed from: j */
    public SdkVersion f35849j;

    /* JADX INFO: renamed from: k */
    public Request f35850k;

    /* JADX INFO: renamed from: l */
    public Map<String, String> f35851l;

    /* JADX INFO: renamed from: m */
    public String f35852m;

    /* JADX INFO: renamed from: n */
    public String f35853n;

    /* JADX INFO: renamed from: o */
    public String f35854o;

    /* JADX INFO: renamed from: p */
    public User f35855p;

    /* JADX INFO: renamed from: q */
    public transient Throwable f35856q;

    /* JADX INFO: renamed from: r */
    public String f35857r;

    /* JADX INFO: renamed from: s */
    public String f35858s;

    /* JADX INFO: renamed from: t */
    public List<Breadcrumb> f35859t;

    /* JADX INFO: renamed from: u */
    public DebugMeta f35860u;

    /* JADX INFO: renamed from: v */
    public Map<String, Object> f35861v;

    /* JADX INFO: renamed from: io.sentry.u1$a */
    /* JADX INFO: compiled from: SentryBaseEvent.java */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public boolean m32700a(SentryBaseEvent sentryBaseEvent, String str, ObjectReader2 objectReader2, ILogger iLogger) {
            str.hashCode();
            switch (str) {
                case "debug_meta":
                    sentryBaseEvent.f35860u = (DebugMeta) objectReader2.mo30294q0(iLogger, new DebugMeta.a());
                    return true;
                case "server_name":
                    sentryBaseEvent.f35857r = objectReader2.mo30282P();
                    return true;
                case "contexts":
                    sentryBaseEvent.f35848i.putAll(new Contexts.a().mo30073a(objectReader2, iLogger));
                    return true;
                case "environment":
                    sentryBaseEvent.f35853n = objectReader2.mo30282P();
                    return true;
                case "breadcrumbs":
                    sentryBaseEvent.f35859t = objectReader2.mo30278H0(iLogger, new Breadcrumb.a());
                    return true;
                case "sdk":
                    sentryBaseEvent.f35849j = (SdkVersion) objectReader2.mo30294q0(iLogger, new SdkVersion.a());
                    return true;
                case "dist":
                    sentryBaseEvent.f35858s = objectReader2.mo30282P();
                    return true;
                case "tags":
                    sentryBaseEvent.f35851l = CollectionUtils.m32706d((Map) objectReader2.mo30297y0());
                    return true;
                case "user":
                    sentryBaseEvent.f35855p = (User) objectReader2.mo30294q0(iLogger, new User.a());
                    return true;
                case "extra":
                    sentryBaseEvent.f35861v = CollectionUtils.m32706d((Map) objectReader2.mo30297y0());
                    return true;
                case "event_id":
                    sentryBaseEvent.f35847e = (SentryId) objectReader2.mo30294q0(iLogger, new SentryId.a());
                    return true;
                case "release":
                    sentryBaseEvent.f35852m = objectReader2.mo30282P();
                    return true;
                case "request":
                    sentryBaseEvent.f35850k = (Request) objectReader2.mo30294q0(iLogger, new Request.a());
                    return true;
                case "platform":
                    sentryBaseEvent.f35854o = objectReader2.mo30282P();
                    return true;
                default:
                    return false;
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.u1$b */
    /* JADX INFO: compiled from: SentryBaseEvent.java */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public void m32701a(SentryBaseEvent sentryBaseEvent, ObjectWriter2 objectWriter2, ILogger iLogger) {
            if (sentryBaseEvent.f35847e != null) {
                objectWriter2.mo30313n("event_id").mo30306g(iLogger, sentryBaseEvent.f35847e);
            }
            objectWriter2.mo30313n("contexts").mo30306g(iLogger, sentryBaseEvent.f35848i);
            if (sentryBaseEvent.f35849j != null) {
                objectWriter2.mo30313n("sdk").mo30306g(iLogger, sentryBaseEvent.f35849j);
            }
            if (sentryBaseEvent.f35850k != null) {
                objectWriter2.mo30313n("request").mo30306g(iLogger, sentryBaseEvent.f35850k);
            }
            if (sentryBaseEvent.f35851l != null && !sentryBaseEvent.f35851l.isEmpty()) {
                objectWriter2.mo30313n("tags").mo30306g(iLogger, sentryBaseEvent.f35851l);
            }
            if (sentryBaseEvent.f35852m != null) {
                objectWriter2.mo30313n(BuildConfig.BUILD_TYPE).mo30302c(sentryBaseEvent.f35852m);
            }
            if (sentryBaseEvent.f35853n != null) {
                objectWriter2.mo30313n("environment").mo30302c(sentryBaseEvent.f35853n);
            }
            if (sentryBaseEvent.f35854o != null) {
                objectWriter2.mo30313n("platform").mo30302c(sentryBaseEvent.f35854o);
            }
            if (sentryBaseEvent.f35855p != null) {
                objectWriter2.mo30313n("user").mo30306g(iLogger, sentryBaseEvent.f35855p);
            }
            if (sentryBaseEvent.f35857r != null) {
                objectWriter2.mo30313n("server_name").mo30302c(sentryBaseEvent.f35857r);
            }
            if (sentryBaseEvent.f35858s != null) {
                objectWriter2.mo30313n("dist").mo30302c(sentryBaseEvent.f35858s);
            }
            if (sentryBaseEvent.f35859t != null && !sentryBaseEvent.f35859t.isEmpty()) {
                objectWriter2.mo30313n("breadcrumbs").mo30306g(iLogger, sentryBaseEvent.f35859t);
            }
            if (sentryBaseEvent.f35860u != null) {
                objectWriter2.mo30313n("debug_meta").mo30306g(iLogger, sentryBaseEvent.f35860u);
            }
            if (sentryBaseEvent.f35861v == null || sentryBaseEvent.f35861v.isEmpty()) {
                return;
            }
            objectWriter2.mo30313n("extra").mo30306g(iLogger, sentryBaseEvent.f35861v);
        }
    }

    public SentryBaseEvent(SentryId sentryId) {
        this.f35848i = new Contexts();
        this.f35847e = sentryId;
    }

    /* JADX INFO: renamed from: B */
    public List<Breadcrumb> m32669B() {
        return this.f35859t;
    }

    /* JADX INFO: renamed from: C */
    public Contexts m32670C() {
        return this.f35848i;
    }

    /* JADX INFO: renamed from: D */
    public DebugMeta m32671D() {
        return this.f35860u;
    }

    /* JADX INFO: renamed from: E */
    public String m32672E() {
        return this.f35858s;
    }

    /* JADX INFO: renamed from: F */
    public String m32673F() {
        return this.f35853n;
    }

    /* JADX INFO: renamed from: G */
    public SentryId m32674G() {
        return this.f35847e;
    }

    /* JADX INFO: renamed from: H */
    public Map<String, Object> m32675H() {
        return this.f35861v;
    }

    /* JADX INFO: renamed from: I */
    public String m32676I() {
        return this.f35854o;
    }

    /* JADX INFO: renamed from: J */
    public String m32677J() {
        return this.f35852m;
    }

    /* JADX INFO: renamed from: K */
    public Request m32678K() {
        return this.f35850k;
    }

    /* JADX INFO: renamed from: L */
    public SdkVersion m32679L() {
        return this.f35849j;
    }

    /* JADX INFO: renamed from: M */
    public String m32680M() {
        return this.f35857r;
    }

    /* JADX INFO: renamed from: N */
    public Map<String, String> m32681N() {
        return this.f35851l;
    }

    /* JADX INFO: renamed from: O */
    public Throwable m32682O() {
        Throwable th = this.f35856q;
        return th instanceof ExceptionMechanismException ? ((ExceptionMechanismException) th).m31717c() : th;
    }

    /* JADX INFO: renamed from: P */
    public Throwable m32683P() {
        return this.f35856q;
    }

    /* JADX INFO: renamed from: Q */
    public User m32684Q() {
        return this.f35855p;
    }

    /* JADX INFO: renamed from: R */
    public void m32685R(List<Breadcrumb> list) {
        this.f35859t = CollectionUtils.m32705c(list);
    }

    /* JADX INFO: renamed from: S */
    public void m32686S(DebugMeta debugMeta) {
        this.f35860u = debugMeta;
    }

    /* JADX INFO: renamed from: T */
    public void m32687T(String str) {
        this.f35858s = str;
    }

    /* JADX INFO: renamed from: U */
    public void m32688U(String str) {
        this.f35853n = str;
    }

    /* JADX INFO: renamed from: V */
    public void m32689V(SentryId sentryId) {
        this.f35847e = sentryId;
    }

    /* JADX INFO: renamed from: W */
    public void m32690W(String str, Object obj) {
        if (this.f35861v == null) {
            this.f35861v = new HashMap();
        }
        this.f35861v.put(str, obj);
    }

    /* JADX INFO: renamed from: X */
    public void m32691X(Map<String, Object> map) {
        this.f35861v = CollectionUtils.m32707e(map);
    }

    /* JADX INFO: renamed from: Y */
    public void m32692Y(String str) {
        this.f35854o = str;
    }

    /* JADX INFO: renamed from: Z */
    public void m32693Z(String str) {
        this.f35852m = str;
    }

    /* JADX INFO: renamed from: a0 */
    public void m32694a0(Request request) {
        this.f35850k = request;
    }

    /* JADX INFO: renamed from: b0 */
    public void m32695b0(SdkVersion sdkVersion) {
        this.f35849j = sdkVersion;
    }

    /* JADX INFO: renamed from: c0 */
    public void m32696c0(String str) {
        this.f35857r = str;
    }

    /* JADX INFO: renamed from: d0 */
    public void m32697d0(String str, String str2) {
        if (this.f35851l == null) {
            this.f35851l = new HashMap();
        }
        this.f35851l.put(str, str2);
    }

    /* JADX INFO: renamed from: e0 */
    public void m32698e0(Map<String, String> map) {
        this.f35851l = CollectionUtils.m32707e(map);
    }

    /* JADX INFO: renamed from: f0 */
    public void m32699f0(User user) {
        this.f35855p = user;
    }

    public SentryBaseEvent() {
        this(new SentryId());
    }
}
