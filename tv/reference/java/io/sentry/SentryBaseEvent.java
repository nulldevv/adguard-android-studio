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
/* JADX INFO: loaded from: classes2.dex */
public abstract class SentryBaseEvent {

    /* JADX INFO: renamed from: e */
    public SentryId f15995e;

    /* JADX INFO: renamed from: i */
    public final Contexts f15996i;

    /* JADX INFO: renamed from: j */
    public SdkVersion f15997j;

    /* JADX INFO: renamed from: k */
    public Request f15998k;

    /* JADX INFO: renamed from: l */
    public Map<String, String> f15999l;

    /* JADX INFO: renamed from: m */
    public String f16000m;

    /* JADX INFO: renamed from: n */
    public String f16001n;

    /* JADX INFO: renamed from: o */
    public String f16002o;

    /* JADX INFO: renamed from: p */
    public User f16003p;

    /* JADX INFO: renamed from: q */
    public transient Throwable f16004q;

    /* JADX INFO: renamed from: r */
    public String f16005r;

    /* JADX INFO: renamed from: s */
    public String f16006s;

    /* JADX INFO: renamed from: t */
    public List<Breadcrumb> f16007t;

    /* JADX INFO: renamed from: u */
    public DebugMeta f16008u;

    /* JADX INFO: renamed from: v */
    public Map<String, Object> f16009v;

    /* JADX INFO: renamed from: io.sentry.u1$a */
    /* JADX INFO: compiled from: SentryBaseEvent.java */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public boolean m18520a(SentryBaseEvent sentryBaseEvent, String str, ObjectReader2 objectReader2, ILogger iLogger) {
            str.hashCode();
            switch (str) {
                case "debug_meta":
                    sentryBaseEvent.f16008u = (DebugMeta) objectReader2.mo16112p0(iLogger, new DebugMeta.a());
                    return true;
                case "server_name":
                    sentryBaseEvent.f16005r = objectReader2.mo16100P();
                    return true;
                case "contexts":
                    sentryBaseEvent.f15996i.putAll(new Contexts.a().mo15893a(objectReader2, iLogger));
                    return true;
                case "environment":
                    sentryBaseEvent.f16001n = objectReader2.mo16100P();
                    return true;
                case "breadcrumbs":
                    sentryBaseEvent.f16007t = objectReader2.mo16095C0(iLogger, new Breadcrumb.a());
                    return true;
                case "sdk":
                    sentryBaseEvent.f15997j = (SdkVersion) objectReader2.mo16112p0(iLogger, new SdkVersion.a());
                    return true;
                case "dist":
                    sentryBaseEvent.f16006s = objectReader2.mo16100P();
                    return true;
                case "tags":
                    sentryBaseEvent.f15999l = CollectionUtils.m18526d((Map) objectReader2.mo16115w0());
                    return true;
                case "user":
                    sentryBaseEvent.f16003p = (User) objectReader2.mo16112p0(iLogger, new User.a());
                    return true;
                case "extra":
                    sentryBaseEvent.f16009v = CollectionUtils.m18526d((Map) objectReader2.mo16115w0());
                    return true;
                case "event_id":
                    sentryBaseEvent.f15995e = (SentryId) objectReader2.mo16112p0(iLogger, new SentryId.a());
                    return true;
                case "release":
                    sentryBaseEvent.f16000m = objectReader2.mo16100P();
                    return true;
                case "request":
                    sentryBaseEvent.f15998k = (Request) objectReader2.mo16112p0(iLogger, new Request.a());
                    return true;
                case "platform":
                    sentryBaseEvent.f16002o = objectReader2.mo16100P();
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
        public void m18521a(SentryBaseEvent sentryBaseEvent, ObjectWriter2 objectWriter2, ILogger iLogger) {
            if (sentryBaseEvent.f15995e != null) {
                objectWriter2.mo16133n("event_id").mo16126g(iLogger, sentryBaseEvent.f15995e);
            }
            objectWriter2.mo16133n("contexts").mo16126g(iLogger, sentryBaseEvent.f15996i);
            if (sentryBaseEvent.f15997j != null) {
                objectWriter2.mo16133n("sdk").mo16126g(iLogger, sentryBaseEvent.f15997j);
            }
            if (sentryBaseEvent.f15998k != null) {
                objectWriter2.mo16133n("request").mo16126g(iLogger, sentryBaseEvent.f15998k);
            }
            if (sentryBaseEvent.f15999l != null && !sentryBaseEvent.f15999l.isEmpty()) {
                objectWriter2.mo16133n("tags").mo16126g(iLogger, sentryBaseEvent.f15999l);
            }
            if (sentryBaseEvent.f16000m != null) {
                objectWriter2.mo16133n(BuildConfig.BUILD_TYPE).mo16122c(sentryBaseEvent.f16000m);
            }
            if (sentryBaseEvent.f16001n != null) {
                objectWriter2.mo16133n("environment").mo16122c(sentryBaseEvent.f16001n);
            }
            if (sentryBaseEvent.f16002o != null) {
                objectWriter2.mo16133n("platform").mo16122c(sentryBaseEvent.f16002o);
            }
            if (sentryBaseEvent.f16003p != null) {
                objectWriter2.mo16133n("user").mo16126g(iLogger, sentryBaseEvent.f16003p);
            }
            if (sentryBaseEvent.f16005r != null) {
                objectWriter2.mo16133n("server_name").mo16122c(sentryBaseEvent.f16005r);
            }
            if (sentryBaseEvent.f16006s != null) {
                objectWriter2.mo16133n("dist").mo16122c(sentryBaseEvent.f16006s);
            }
            if (sentryBaseEvent.f16007t != null && !sentryBaseEvent.f16007t.isEmpty()) {
                objectWriter2.mo16133n("breadcrumbs").mo16126g(iLogger, sentryBaseEvent.f16007t);
            }
            if (sentryBaseEvent.f16008u != null) {
                objectWriter2.mo16133n("debug_meta").mo16126g(iLogger, sentryBaseEvent.f16008u);
            }
            if (sentryBaseEvent.f16009v == null || sentryBaseEvent.f16009v.isEmpty()) {
                return;
            }
            objectWriter2.mo16133n("extra").mo16126g(iLogger, sentryBaseEvent.f16009v);
        }
    }

    public SentryBaseEvent(SentryId sentryId) {
        this.f15996i = new Contexts();
        this.f15995e = sentryId;
    }

    /* JADX INFO: renamed from: B */
    public List<Breadcrumb> m18489B() {
        return this.f16007t;
    }

    /* JADX INFO: renamed from: C */
    public Contexts m18490C() {
        return this.f15996i;
    }

    /* JADX INFO: renamed from: D */
    public DebugMeta m18491D() {
        return this.f16008u;
    }

    /* JADX INFO: renamed from: E */
    public String m18492E() {
        return this.f16006s;
    }

    /* JADX INFO: renamed from: F */
    public String m18493F() {
        return this.f16001n;
    }

    /* JADX INFO: renamed from: G */
    public SentryId m18494G() {
        return this.f15995e;
    }

    /* JADX INFO: renamed from: H */
    public Map<String, Object> m18495H() {
        return this.f16009v;
    }

    /* JADX INFO: renamed from: I */
    public String m18496I() {
        return this.f16002o;
    }

    /* JADX INFO: renamed from: J */
    public String m18497J() {
        return this.f16000m;
    }

    /* JADX INFO: renamed from: K */
    public Request m18498K() {
        return this.f15998k;
    }

    /* JADX INFO: renamed from: L */
    public SdkVersion m18499L() {
        return this.f15997j;
    }

    /* JADX INFO: renamed from: M */
    public String m18500M() {
        return this.f16005r;
    }

    /* JADX INFO: renamed from: N */
    public Map<String, String> m18501N() {
        return this.f15999l;
    }

    /* JADX INFO: renamed from: O */
    public Throwable m18502O() {
        Throwable th = this.f16004q;
        return th instanceof ExceptionMechanismException ? ((ExceptionMechanismException) th).m17537c() : th;
    }

    /* JADX INFO: renamed from: P */
    public Throwable m18503P() {
        return this.f16004q;
    }

    /* JADX INFO: renamed from: Q */
    public User m18504Q() {
        return this.f16003p;
    }

    /* JADX INFO: renamed from: R */
    public void m18505R(List<Breadcrumb> list) {
        this.f16007t = CollectionUtils.m18525c(list);
    }

    /* JADX INFO: renamed from: S */
    public void m18506S(DebugMeta debugMeta) {
        this.f16008u = debugMeta;
    }

    /* JADX INFO: renamed from: T */
    public void m18507T(String str) {
        this.f16006s = str;
    }

    /* JADX INFO: renamed from: U */
    public void m18508U(String str) {
        this.f16001n = str;
    }

    /* JADX INFO: renamed from: V */
    public void m18509V(SentryId sentryId) {
        this.f15995e = sentryId;
    }

    /* JADX INFO: renamed from: W */
    public void m18510W(String str, Object obj) {
        if (this.f16009v == null) {
            this.f16009v = new HashMap();
        }
        this.f16009v.put(str, obj);
    }

    /* JADX INFO: renamed from: X */
    public void m18511X(Map<String, Object> map) {
        this.f16009v = CollectionUtils.m18527e(map);
    }

    /* JADX INFO: renamed from: Y */
    public void m18512Y(String str) {
        this.f16002o = str;
    }

    /* JADX INFO: renamed from: Z */
    public void m18513Z(String str) {
        this.f16000m = str;
    }

    /* JADX INFO: renamed from: a0 */
    public void m18514a0(Request request) {
        this.f15998k = request;
    }

    /* JADX INFO: renamed from: b0 */
    public void m18515b0(SdkVersion sdkVersion) {
        this.f15997j = sdkVersion;
    }

    /* JADX INFO: renamed from: c0 */
    public void m18516c0(String str) {
        this.f16005r = str;
    }

    /* JADX INFO: renamed from: d0 */
    public void m18517d0(String str, String str2) {
        if (this.f15999l == null) {
            this.f15999l = new HashMap();
        }
        this.f15999l.put(str, str2);
    }

    /* JADX INFO: renamed from: e0 */
    public void m18518e0(Map<String, String> map) {
        this.f15999l = CollectionUtils.m18527e(map);
    }

    /* JADX INFO: renamed from: f0 */
    public void m18519f0(User user) {
        this.f16003p = user;
    }

    public SentryBaseEvent() {
        this(new SentryId());
    }
}
