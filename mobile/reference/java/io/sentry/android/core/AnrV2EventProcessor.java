package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.util.DisplayMetrics;
import androidx.annotation.WorkerThread;
import io.sentry.BackfillingEventProcessor;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import io.sentry.SentryExceptionFactory;
import io.sentry.SentryLevel;
import io.sentry.SentryStackTraceFactory;
import io.sentry.SpanContext;
import io.sentry.android.core.internal.util.CpuInfoUtils;
import io.sentry.cache.PersistingOptionsObserver;
import io.sentry.cache.PersistingScopeObserver;
import io.sentry.hints.AbnormalExit;
import io.sentry.hints.Backfillable;
import io.sentry.protocol.App;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.Device;
import io.sentry.protocol.Mechanism;
import io.sentry.protocol.OperatingSystem;
import io.sentry.protocol.Request;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryStackTrace;
import io.sentry.protocol.SentryThread;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.util.HintUtils;
import io.sentry.util.SentryRandom;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.android.core.I, reason: use source file name */
/* JADX INFO: compiled from: AnrV2EventProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
@WorkerThread
public final class AnrV2EventProcessor implements BackfillingEventProcessor {

    /* JADX INFO: renamed from: e */
    public final Context f34336e;

    /* JADX INFO: renamed from: i */
    public final SentryAndroidOptions f34337i;

    /* JADX INFO: renamed from: j */
    public final BuildInfoProvider f34338j;

    /* JADX INFO: renamed from: k */
    public final SentryExceptionFactory f34339k;

    public AnrV2EventProcessor(Context context, SentryAndroidOptions sentryAndroidOptions, BuildInfoProvider buildInfoProvider) {
        this.f34336e = ContextUtils2.m30824a(context);
        this.f34337i = sentryAndroidOptions;
        this.f34338j = buildInfoProvider;
        this.f34339k = new SentryExceptionFactory(new SentryStackTraceFactory(sentryAndroidOptions));
    }

    /* JADX INFO: renamed from: A */
    public final void m30726A(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m32676I() == null) {
            sentryBaseEvent.m32692Y("java");
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m30727B(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m32677J() == null) {
            sentryBaseEvent.m32693Z((String) PersistingOptionsObserver.m31589b(this.f34337i, "release.json", String.class));
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m30728C(SentryEvent sentryEvent) {
        String str = (String) PersistingScopeObserver.m31593B(this.f34337i, "replay.json", String.class);
        if (!new File(this.f34337i.getCacheDirPath(), "replay_" + str).exists()) {
            if (!m30748m(sentryEvent)) {
                return;
            }
            File[] fileArrListFiles = new File(this.f34337i.getCacheDirPath()).listFiles();
            String strSubstring = null;
            if (fileArrListFiles != null) {
                long jLastModified = Long.MIN_VALUE;
                for (File file : fileArrListFiles) {
                    if (file.isDirectory() && file.getName().startsWith("replay_") && file.lastModified() > jLastModified && file.lastModified() <= sentryEvent.m30601u0().getTime()) {
                        jLastModified = file.lastModified();
                        strSubstring = file.getName().substring(7);
                    }
                }
            }
            str = strSubstring;
        }
        if (str == null) {
            return;
        }
        PersistingScopeObserver.m31595E(this.f34337i, str, "replay.json");
        sentryEvent.m32670C().put("replay_id", str);
    }

    /* JADX INFO: renamed from: D */
    public final void m30729D(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m32678K() == null) {
            sentryBaseEvent.m32694a0((Request) PersistingScopeObserver.m31593B(this.f34337i, "request.json", Request.class));
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m30730E(SentryBaseEvent sentryBaseEvent) {
        Map map = (Map) PersistingScopeObserver.m31593B(this.f34337i, "tags.json", Map.class);
        if (map == null) {
            return;
        }
        if (sentryBaseEvent.m32681N() == null) {
            sentryBaseEvent.m32698e0(new HashMap(map));
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!sentryBaseEvent.m32681N().containsKey(entry.getKey())) {
                sentryBaseEvent.m32697d0((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m30731F(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m32679L() == null) {
            sentryBaseEvent.m32695b0((SdkVersion) PersistingOptionsObserver.m31589b(this.f34337i, "sdk-version.json", SdkVersion.class));
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m30732G(SentryBaseEvent sentryBaseEvent) {
        try {
            ContextUtils2.a aVarM30840q = ContextUtils2.m30840q(this.f34336e, this.f34337i.getLogger(), this.f34338j);
            if (aVarM30840q != null) {
                for (Map.Entry<String, String> entry : aVarM30840q.m30842a().entrySet()) {
                    sentryBaseEvent.m32697d0(entry.getKey(), entry.getValue());
                }
            }
        } catch (Throwable th) {
            this.f34337i.getLogger().mo30036b(SentryLevel.ERROR, "Error getting side loaded info.", th);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m30733H(SentryEvent sentryEvent) {
        m30747l(sentryEvent);
        m30732G(sentryEvent);
    }

    /* JADX INFO: renamed from: I */
    public final void m30734I(SentryEvent sentryEvent) {
        SpanContext spanContext = (SpanContext) PersistingScopeObserver.m31593B(this.f34337i, "trace.json", SpanContext.class);
        if (sentryEvent.m32670C().m31984e() != null || spanContext == null || spanContext.m30263h() == null || spanContext.m30266k() == null) {
            return;
        }
        sentryEvent.m32670C().m31992m(spanContext);
    }

    /* JADX INFO: renamed from: J */
    public final void m30735J(SentryEvent sentryEvent) {
        String str = (String) PersistingScopeObserver.m31593B(this.f34337i, "transaction.json", String.class);
        if (sentryEvent.m30602v0() == null) {
            sentryEvent.m30594G0(str);
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m30736K(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m32684Q() == null) {
            sentryBaseEvent.m32699f0((User) PersistingScopeObserver.m31593B(this.f34337i, "user.json", User.class));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30737a(SentryEvent sentryEvent, Object obj) {
        m30727B(sentryEvent);
        m30756u(sentryEvent);
        m30755t(sentryEvent);
        m30753r(sentryEvent);
        m30731F(sentryEvent);
        m30750o(sentryEvent, obj);
        m30761z(sentryEvent);
    }

    /* JADX INFO: renamed from: b */
    public final void m30738b(SentryEvent sentryEvent, Object obj) {
        m30729D(sentryEvent);
        m30736K(sentryEvent);
        m30730E(sentryEvent);
        m30751p(sentryEvent);
        m30758w(sentryEvent);
        m30752q(sentryEvent);
        m30735J(sentryEvent);
        m30759x(sentryEvent, obj);
        m30760y(sentryEvent);
        m30734I(sentryEvent);
        m30728C(sentryEvent);
    }

    /* JADX INFO: renamed from: c */
    public final SentryThread m30739c(List<SentryThread> list) {
        if (list == null) {
            return null;
        }
        for (SentryThread sentryThread : list) {
            String strM32262m = sentryThread.m32262m();
            if (strM32262m != null && strM32262m.equals("main")) {
                return sentryThread;
            }
        }
        return null;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: d */
    public final Device m30740d() {
        Device device = new Device();
        if (this.f34337i.isSendDefaultPii()) {
            device.m32059g0(ContextUtils2.m30828e(this.f34336e));
        }
        device.m32055c0(Build.MANUFACTURER);
        device.m32043Q(Build.BRAND);
        device.m32048V(ContextUtils2.m30830g(this.f34337i.getLogger()));
        device.m32057e0(Build.MODEL);
        device.m32058f0(Build.ID);
        device.m32039M(ContextUtils2.m30827d(this.f34338j));
        ActivityManager.MemoryInfo memoryInfoM30832i = ContextUtils2.m30832i(this.f34336e, this.f34337i.getLogger());
        if (memoryInfoM30832i != null) {
            device.m32056d0(m30742g(memoryInfoM30832i));
        }
        device.m32068p0(this.f34338j.m30810f());
        DisplayMetrics displayMetricsM30829f = ContextUtils2.m30829f(this.f34336e, this.f34337i.getLogger());
        if (displayMetricsM30829f != null) {
            device.m32067o0(Integer.valueOf(displayMetricsM30829f.widthPixels));
            device.m32066n0(Integer.valueOf(displayMetricsM30829f.heightPixels));
            device.m32064l0(Float.valueOf(displayMetricsM30829f.density));
            device.m32065m0(Integer.valueOf(displayMetricsM30829f.densityDpi));
        }
        if (device.m32036J() == null) {
            device.m32051Y(m30741e());
        }
        List<Integer> listM31000c = CpuInfoUtils.m30998a().m31000c();
        if (!listM31000c.isEmpty()) {
            device.m32063k0(Double.valueOf(((Integer) Collections.max(listM31000c)).doubleValue()));
            device.m32062j0(Integer.valueOf(listM31000c.size()));
        }
        return device;
    }

    /* JADX INFO: renamed from: e */
    public final String m30741e() {
        try {
            return Installation.m30901a(this.f34336e);
        } catch (Throwable th) {
            this.f34337i.getLogger().mo30036b(SentryLevel.ERROR, "Error getting installationId.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final Long m30742g(ActivityManager.MemoryInfo memoryInfo) {
        return Long.valueOf(memoryInfo.totalMem);
    }

    /* JADX INFO: renamed from: h */
    public final OperatingSystem m30743h() {
        OperatingSystem operatingSystem = new OperatingSystem();
        operatingSystem.m32126j("Android");
        operatingSystem.m32129m(Build.VERSION.RELEASE);
        operatingSystem.m32124h(Build.DISPLAY);
        try {
            operatingSystem.m32125i(ContextUtils2.m30831h(this.f34337i.getLogger()));
        } catch (Throwable th) {
            this.f34337i.getLogger().mo30036b(SentryLevel.ERROR, "Error getting OperatingSystem.", th);
        }
        return operatingSystem;
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: i */
    public SentryEvent mo30744i(SentryEvent sentryEvent, Hint hint) {
        Object objM32723g = HintUtils.m32723g(hint);
        if (!(objM32723g instanceof Backfillable)) {
            this.f34337i.getLogger().mo30037c(SentryLevel.WARNING, "The event is not Backfillable, but has been passed to BackfillingEventProcessor, skipping.", new Object[0]);
            return sentryEvent;
        }
        m30757v(sentryEvent, objM32723g);
        m30726A(sentryEvent);
        m30746k(sentryEvent);
        m30754s(sentryEvent);
        if (!((Backfillable) objM32723g).mo30681a()) {
            this.f34337i.getLogger().mo30037c(SentryLevel.DEBUG, "The event is Backfillable, but should not be enriched, skipping.", new Object[0]);
            return sentryEvent;
        }
        m30738b(sentryEvent, objM32723g);
        m30737a(sentryEvent, objM32723g);
        m30733H(sentryEvent);
        return sentryEvent;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m30745j(Object obj) {
        if (obj instanceof AbnormalExit) {
            return "anr_background".equals(((AbnormalExit) obj).mo30676g());
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final void m30746k(SentryBaseEvent sentryBaseEvent) {
        String str;
        OperatingSystem operatingSystemM31982c = sentryBaseEvent.m32670C().m31982c();
        sentryBaseEvent.m32670C().m31989j(m30743h());
        if (operatingSystemM31982c != null) {
            String strM32123g = operatingSystemM31982c.m32123g();
            if (strM32123g == null || strM32123g.isEmpty()) {
                str = "os_1";
            } else {
                str = "os_" + strM32123g.trim().toLowerCase(Locale.ROOT);
            }
            sentryBaseEvent.m32670C().put(str, operatingSystemM31982c);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m30747l(SentryBaseEvent sentryBaseEvent) {
        User userM32684Q = sentryBaseEvent.m32684Q();
        if (userM32684Q == null) {
            userM32684Q = new User();
            sentryBaseEvent.m32699f0(userM32684Q);
        }
        if (userM32684Q.m31922k() == null) {
            userM32684Q.m31925n(m30741e());
        }
        if (userM32684Q.m31923l() == null) {
            userM32684Q.m31926o("{{auto}}");
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m30748m(SentryEvent sentryEvent) {
        String str = (String) PersistingOptionsObserver.m31589b(this.f34337i, "replay-error-sample-rate.json", String.class);
        if (str == null) {
            return false;
        }
        try {
            if (Double.parseDouble(str) >= SentryRandom.m32774a().m32763c()) {
                return true;
            }
            this.f34337i.getLogger().mo30037c(SentryLevel.DEBUG, "Not capturing replay for ANR %s due to not being sampled.", sentryEvent.m32674G());
            return false;
        } catch (Throwable th) {
            this.f34337i.getLogger().mo30036b(SentryLevel.ERROR, "Error parsing replay sample rate.", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m30750o(SentryBaseEvent sentryBaseEvent, Object obj) {
        App appM31980a = sentryBaseEvent.m32670C().m31980a();
        if (appM31980a == null) {
            appM31980a = new App();
        }
        appM31980a.m31967n(ContextUtils2.m30826c(this.f34336e, this.f34337i.getLogger()));
        appM31980a.m31970q(Boolean.valueOf(!m30745j(obj)));
        PackageInfo packageInfoM30834k = ContextUtils2.m30834k(this.f34336e, this.f34337i.getLogger(), this.f34338j);
        if (packageInfoM30834k != null) {
            appM31980a.m31966m(packageInfoM30834k.packageName);
        }
        String strM32677J = sentryBaseEvent.m32677J() != null ? sentryBaseEvent.m32677J() : (String) PersistingOptionsObserver.m31589b(this.f34337i, "release.json", String.class);
        if (strM32677J != null) {
            try {
                String strSubstring = strM32677J.substring(strM32677J.indexOf(64) + 1, strM32677J.indexOf(43));
                String strSubstring2 = strM32677J.substring(strM32677J.indexOf(43) + 1);
                appM31980a.m31969p(strSubstring);
                appM31980a.m31965l(strSubstring2);
            } catch (Throwable unused) {
                this.f34337i.getLogger().mo30037c(SentryLevel.WARNING, "Failed to parse release from scope cache: %s", strM32677J);
            }
        }
        sentryBaseEvent.m32670C().m31985f(appM31980a);
    }

    /* JADX INFO: renamed from: p */
    public final void m30751p(SentryBaseEvent sentryBaseEvent) {
        List list = (List) PersistingScopeObserver.m31594C(this.f34337i, "breadcrumbs.json", List.class, new Breadcrumb.a());
        if (list == null) {
            return;
        }
        if (sentryBaseEvent.m32669B() == null) {
            sentryBaseEvent.m32685R(new ArrayList(list));
        } else {
            sentryBaseEvent.m32669B().addAll(list);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m30752q(SentryBaseEvent sentryBaseEvent) {
        Contexts contexts = (Contexts) PersistingScopeObserver.m31593B(this.f34337i, "contexts.json", Contexts.class);
        if (contexts == null) {
            return;
        }
        Contexts contextsM32670C = sentryBaseEvent.m32670C();
        for (Map.Entry<String, Object> entry : new Contexts(contexts).entrySet()) {
            Object value = entry.getValue();
            if (!"trace".equals(entry.getKey()) || !(value instanceof SpanContext)) {
                if (!contextsM32670C.containsKey(entry.getKey())) {
                    contextsM32670C.put(entry.getKey(), value);
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m30753r(SentryBaseEvent sentryBaseEvent) {
        DebugMeta debugMetaM32671D = sentryBaseEvent.m32671D();
        if (debugMetaM32671D == null) {
            debugMetaM32671D = new DebugMeta();
        }
        if (debugMetaM32671D.m31997c() == null) {
            debugMetaM32671D.m31998d(new ArrayList());
        }
        List<DebugImage> listM31997c = debugMetaM32671D.m31997c();
        if (listM31997c != null) {
            String str = (String) PersistingOptionsObserver.m31589b(this.f34337i, "proguard-uuid.json", String.class);
            if (str != null) {
                DebugImage debugImage = new DebugImage();
                debugImage.setType(DebugImage.PROGUARD);
                debugImage.setUuid(str);
                listM31997c.add(debugImage);
            }
            sentryBaseEvent.m32686S(debugMetaM32671D);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m30754s(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m32670C().m31981b() == null) {
            sentryBaseEvent.m32670C().m31987h(m30740d());
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m30755t(SentryBaseEvent sentryBaseEvent) {
        String str;
        if (sentryBaseEvent.m32672E() == null) {
            sentryBaseEvent.m32687T((String) PersistingOptionsObserver.m31589b(this.f34337i, "dist.json", String.class));
        }
        if (sentryBaseEvent.m32672E() != null || (str = (String) PersistingOptionsObserver.m31589b(this.f34337i, "release.json", String.class)) == null) {
            return;
        }
        try {
            sentryBaseEvent.m32687T(str.substring(str.indexOf(43) + 1));
        } catch (Throwable unused) {
            this.f34337i.getLogger().mo30037c(SentryLevel.WARNING, "Failed to parse release from scope cache: %s", str);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m30756u(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m32673F() == null) {
            String environment = (String) PersistingOptionsObserver.m31589b(this.f34337i, "environment.json", String.class);
            if (environment == null) {
                environment = this.f34337i.getEnvironment();
            }
            sentryBaseEvent.m32688U(environment);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m30757v(SentryEvent sentryEvent, Object obj) {
        Mechanism mechanism = new Mechanism();
        if (((Backfillable) obj).mo30681a()) {
            mechanism.m32101j("AppExitInfo");
        } else {
            mechanism.m32101j("HistoricalAppExitInfo");
        }
        String str = "ANR";
        if (m30745j(obj)) {
            str = "Background ANR";
        }
        ApplicationNotResponding applicationNotResponding = new ApplicationNotResponding(str, Thread.currentThread());
        SentryThread sentryThreadM30739c = m30739c(sentryEvent.m30600t0());
        if (sentryThreadM30739c == null) {
            sentryThreadM30739c = new SentryThread();
            sentryThreadM30739c.m32274y(new SentryStackTrace());
        }
        sentryEvent.m30606z0(this.f34339k.m31544e(sentryThreadM30739c, mechanism, applicationNotResponding));
    }

    /* JADX INFO: renamed from: w */
    public final void m30758w(SentryBaseEvent sentryBaseEvent) {
        Map map = (Map) PersistingScopeObserver.m31593B(this.f34337i, "extras.json", Map.class);
        if (map == null) {
            return;
        }
        if (sentryBaseEvent.m32675H() == null) {
            sentryBaseEvent.m32691X(new HashMap(map));
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!sentryBaseEvent.m32675H().containsKey(entry.getKey())) {
                sentryBaseEvent.m32675H().put((String) entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m30759x(SentryEvent sentryEvent, Object obj) {
        List<String> list = (List) PersistingScopeObserver.m31593B(this.f34337i, "fingerprint.json", List.class);
        if (sentryEvent.m30597q0() == null) {
            sentryEvent.m30588A0(list);
        }
        boolean zM30745j = m30745j(obj);
        if (sentryEvent.m30597q0() == null) {
            sentryEvent.m30588A0(Arrays.asList("{{ default }}", zM30745j ? "background-anr" : "foreground-anr"));
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m30760y(SentryEvent sentryEvent) {
        SentryLevel sentryLevel = (SentryLevel) PersistingScopeObserver.m31593B(this.f34337i, "level.json", SentryLevel.class);
        if (sentryEvent.m30598r0() == null) {
            sentryEvent.m30589B0(sentryLevel);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m30761z(SentryBaseEvent sentryBaseEvent) {
        Map map = (Map) PersistingOptionsObserver.m31589b(this.f34337i, "tags.json", Map.class);
        if (map == null) {
            return;
        }
        if (sentryBaseEvent.m32681N() == null) {
            sentryBaseEvent.m32698e0(new HashMap(map));
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!sentryBaseEvent.m32681N().containsKey(entry.getKey())) {
                sentryBaseEvent.m32697d0((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: n */
    public SentryTransaction mo30749n(SentryTransaction sentryTransaction, Hint hint) {
        return sentryTransaction;
    }
}
