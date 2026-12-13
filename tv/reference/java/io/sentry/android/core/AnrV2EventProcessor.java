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
/* JADX INFO: loaded from: classes2.dex */
@WorkerThread
public final class AnrV2EventProcessor implements BackfillingEventProcessor {

    /* JADX INFO: renamed from: e */
    public final Context f14484e;

    /* JADX INFO: renamed from: i */
    public final SentryAndroidOptions f14485i;

    /* JADX INFO: renamed from: j */
    public final BuildInfoProvider f14486j;

    /* JADX INFO: renamed from: k */
    public final SentryExceptionFactory f14487k;

    public AnrV2EventProcessor(Context context, SentryAndroidOptions sentryAndroidOptions, BuildInfoProvider buildInfoProvider) {
        this.f14484e = ContextUtils2.m16644a(context);
        this.f14485i = sentryAndroidOptions;
        this.f14486j = buildInfoProvider;
        this.f14487k = new SentryExceptionFactory(new SentryStackTraceFactory(sentryAndroidOptions));
    }

    /* JADX INFO: renamed from: A */
    public final void m16546A(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m18496I() == null) {
            sentryBaseEvent.m18512Y("java");
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m16547B(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m18497J() == null) {
            sentryBaseEvent.m18513Z((String) PersistingOptionsObserver.m17409b(this.f14485i, "release.json", String.class));
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m16548C(SentryEvent sentryEvent) {
        String str = (String) PersistingScopeObserver.m17413B(this.f14485i, "replay.json", String.class);
        if (!new File(this.f14485i.getCacheDirPath(), "replay_" + str).exists()) {
            if (!m16569n(sentryEvent)) {
                return;
            }
            File[] fileArrListFiles = new File(this.f14485i.getCacheDirPath()).listFiles();
            String strSubstring = null;
            if (fileArrListFiles != null) {
                long jLastModified = Long.MIN_VALUE;
                for (File file : fileArrListFiles) {
                    if (file.isDirectory() && file.getName().startsWith("replay_") && file.lastModified() > jLastModified && file.lastModified() <= sentryEvent.m16421u0().getTime()) {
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
        PersistingScopeObserver.m17415E(this.f14485i, str, "replay.json");
        sentryEvent.m18490C().put("replay_id", str);
    }

    /* JADX INFO: renamed from: D */
    public final void m16549D(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m18498K() == null) {
            sentryBaseEvent.m18514a0((Request) PersistingScopeObserver.m17413B(this.f14485i, "request.json", Request.class));
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m16550E(SentryBaseEvent sentryBaseEvent) {
        Map map = (Map) PersistingScopeObserver.m17413B(this.f14485i, "tags.json", Map.class);
        if (map == null) {
            return;
        }
        if (sentryBaseEvent.m18501N() == null) {
            sentryBaseEvent.m18518e0(new HashMap(map));
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!sentryBaseEvent.m18501N().containsKey(entry.getKey())) {
                sentryBaseEvent.m18517d0((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m16551F(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m18499L() == null) {
            sentryBaseEvent.m18515b0((SdkVersion) PersistingOptionsObserver.m17409b(this.f14485i, "sdk-version.json", SdkVersion.class));
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m16552G(SentryBaseEvent sentryBaseEvent) {
        try {
            ContextUtils2.a aVarM16660q = ContextUtils2.m16660q(this.f14484e, this.f14485i.getLogger(), this.f14486j);
            if (aVarM16660q != null) {
                for (Map.Entry<String, String> entry : aVarM16660q.m16662a().entrySet()) {
                    sentryBaseEvent.m18517d0(entry.getKey(), entry.getValue());
                }
            }
        } catch (Throwable th) {
            this.f14485i.getLogger().mo15856b(SentryLevel.ERROR, "Error getting side loaded info.", th);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m16553H(SentryEvent sentryEvent) {
        m16567l(sentryEvent);
        m16552G(sentryEvent);
    }

    /* JADX INFO: renamed from: I */
    public final void m16554I(SentryEvent sentryEvent) {
        SpanContext spanContext = (SpanContext) PersistingScopeObserver.m17413B(this.f14485i, "trace.json", SpanContext.class);
        if (sentryEvent.m18490C().m17804e() != null || spanContext == null || spanContext.m16083h() == null || spanContext.m16086k() == null) {
            return;
        }
        sentryEvent.m18490C().m17812m(spanContext);
    }

    /* JADX INFO: renamed from: J */
    public final void m16555J(SentryEvent sentryEvent) {
        String str = (String) PersistingScopeObserver.m17413B(this.f14485i, "transaction.json", String.class);
        if (sentryEvent.m16422v0() == null) {
            sentryEvent.m16414G0(str);
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m16556K(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m18504Q() == null) {
            sentryBaseEvent.m18519f0((User) PersistingScopeObserver.m17413B(this.f14485i, "user.json", User.class));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m16557a(SentryEvent sentryEvent, Object obj) {
        m16547B(sentryEvent);
        m16576u(sentryEvent);
        m16575t(sentryEvent);
        m16573r(sentryEvent);
        m16551F(sentryEvent);
        m16570o(sentryEvent, obj);
        m16581z(sentryEvent);
    }

    /* JADX INFO: renamed from: b */
    public final void m16558b(SentryEvent sentryEvent, Object obj) {
        m16549D(sentryEvent);
        m16556K(sentryEvent);
        m16550E(sentryEvent);
        m16571p(sentryEvent);
        m16578w(sentryEvent);
        m16572q(sentryEvent);
        m16555J(sentryEvent);
        m16579x(sentryEvent, obj);
        m16580y(sentryEvent);
        m16554I(sentryEvent);
        m16548C(sentryEvent);
    }

    /* JADX INFO: renamed from: c */
    public final SentryThread m16559c(List<SentryThread> list) {
        if (list == null) {
            return null;
        }
        for (SentryThread sentryThread : list) {
            String strM18082m = sentryThread.m18082m();
            if (strM18082m != null && strM18082m.equals("main")) {
                return sentryThread;
            }
        }
        return null;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: d */
    public final Device m16560d() {
        Device device = new Device();
        if (this.f14485i.isSendDefaultPii()) {
            device.m17879g0(ContextUtils2.m16648e(this.f14484e));
        }
        device.m17875c0(Build.MANUFACTURER);
        device.m17863Q(Build.BRAND);
        device.m17868V(ContextUtils2.m16650g(this.f14485i.getLogger()));
        device.m17877e0(Build.MODEL);
        device.m17878f0(Build.ID);
        device.m17859M(ContextUtils2.m16647d(this.f14486j));
        ActivityManager.MemoryInfo memoryInfoM16652i = ContextUtils2.m16652i(this.f14484e, this.f14485i.getLogger());
        if (memoryInfoM16652i != null) {
            device.m17876d0(m16562g(memoryInfoM16652i));
        }
        device.m17888p0(this.f14486j.m16630f());
        DisplayMetrics displayMetricsM16649f = ContextUtils2.m16649f(this.f14484e, this.f14485i.getLogger());
        if (displayMetricsM16649f != null) {
            device.m17887o0(Integer.valueOf(displayMetricsM16649f.widthPixels));
            device.m17886n0(Integer.valueOf(displayMetricsM16649f.heightPixels));
            device.m17884l0(Float.valueOf(displayMetricsM16649f.density));
            device.m17885m0(Integer.valueOf(displayMetricsM16649f.densityDpi));
        }
        if (device.m17856J() == null) {
            device.m17871Y(m16561e());
        }
        List<Integer> listM16820c = CpuInfoUtils.m16818a().m16820c();
        if (!listM16820c.isEmpty()) {
            device.m17883k0(Double.valueOf(((Integer) Collections.max(listM16820c)).doubleValue()));
            device.m17882j0(Integer.valueOf(listM16820c.size()));
        }
        return device;
    }

    /* JADX INFO: renamed from: e */
    public final String m16561e() {
        try {
            return Installation.m16721a(this.f14484e);
        } catch (Throwable th) {
            this.f14485i.getLogger().mo15856b(SentryLevel.ERROR, "Error getting installationId.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final Long m16562g(ActivityManager.MemoryInfo memoryInfo) {
        return Long.valueOf(memoryInfo.totalMem);
    }

    /* JADX INFO: renamed from: h */
    public final OperatingSystem m16563h() {
        OperatingSystem operatingSystem = new OperatingSystem();
        operatingSystem.m17946j("Android");
        operatingSystem.m17949m(Build.VERSION.RELEASE);
        operatingSystem.m17944h(Build.DISPLAY);
        try {
            operatingSystem.m17945i(ContextUtils2.m16651h(this.f14485i.getLogger()));
        } catch (Throwable th) {
            this.f14485i.getLogger().mo15856b(SentryLevel.ERROR, "Error getting OperatingSystem.", th);
        }
        return operatingSystem;
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: i */
    public SentryEvent mo16564i(SentryEvent sentryEvent, Hint hint) {
        Object objM18543g = HintUtils.m18543g(hint);
        if (!(objM18543g instanceof Backfillable)) {
            this.f14485i.getLogger().mo15857c(SentryLevel.WARNING, "The event is not Backfillable, but has been passed to BackfillingEventProcessor, skipping.", new Object[0]);
            return sentryEvent;
        }
        m16577v(sentryEvent, objM18543g);
        m16546A(sentryEvent);
        m16566k(sentryEvent);
        m16574s(sentryEvent);
        if (!((Backfillable) objM18543g).mo16501a()) {
            this.f14485i.getLogger().mo15857c(SentryLevel.DEBUG, "The event is Backfillable, but should not be enriched, skipping.", new Object[0]);
            return sentryEvent;
        }
        m16558b(sentryEvent, objM18543g);
        m16557a(sentryEvent, objM18543g);
        m16553H(sentryEvent);
        return sentryEvent;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m16565j(Object obj) {
        if (obj instanceof AbnormalExit) {
            return "anr_background".equals(((AbnormalExit) obj).mo16496g());
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final void m16566k(SentryBaseEvent sentryBaseEvent) {
        String str;
        OperatingSystem operatingSystemM17802c = sentryBaseEvent.m18490C().m17802c();
        sentryBaseEvent.m18490C().m17809j(m16563h());
        if (operatingSystemM17802c != null) {
            String strM17943g = operatingSystemM17802c.m17943g();
            if (strM17943g == null || strM17943g.isEmpty()) {
                str = "os_1";
            } else {
                str = "os_" + strM17943g.trim().toLowerCase(Locale.ROOT);
            }
            sentryBaseEvent.m18490C().put(str, operatingSystemM17802c);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m16567l(SentryBaseEvent sentryBaseEvent) {
        User userM18504Q = sentryBaseEvent.m18504Q();
        if (userM18504Q == null) {
            userM18504Q = new User();
            sentryBaseEvent.m18519f0(userM18504Q);
        }
        if (userM18504Q.m17742k() == null) {
            userM18504Q.m17745n(m16561e());
        }
        if (userM18504Q.m17743l() == null) {
            userM18504Q.m17746o("{{auto}}");
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m16569n(SentryEvent sentryEvent) {
        String str = (String) PersistingOptionsObserver.m17409b(this.f14485i, "replay-error-sample-rate.json", String.class);
        if (str == null) {
            return false;
        }
        try {
            if (Double.parseDouble(str) >= SentryRandom.m18594a().m18583c()) {
                return true;
            }
            this.f14485i.getLogger().mo15857c(SentryLevel.DEBUG, "Not capturing replay for ANR %s due to not being sampled.", sentryEvent.m18494G());
            return false;
        } catch (Throwable th) {
            this.f14485i.getLogger().mo15856b(SentryLevel.ERROR, "Error parsing replay sample rate.", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m16570o(SentryBaseEvent sentryBaseEvent, Object obj) {
        App appM17800a = sentryBaseEvent.m18490C().m17800a();
        if (appM17800a == null) {
            appM17800a = new App();
        }
        appM17800a.m17787n(ContextUtils2.m16646c(this.f14484e, this.f14485i.getLogger()));
        appM17800a.m17790q(Boolean.valueOf(!m16565j(obj)));
        PackageInfo packageInfoM16654k = ContextUtils2.m16654k(this.f14484e, this.f14485i.getLogger(), this.f14486j);
        if (packageInfoM16654k != null) {
            appM17800a.m17786m(packageInfoM16654k.packageName);
        }
        String strM18497J = sentryBaseEvent.m18497J() != null ? sentryBaseEvent.m18497J() : (String) PersistingOptionsObserver.m17409b(this.f14485i, "release.json", String.class);
        if (strM18497J != null) {
            try {
                String strSubstring = strM18497J.substring(strM18497J.indexOf(64) + 1, strM18497J.indexOf(43));
                String strSubstring2 = strM18497J.substring(strM18497J.indexOf(43) + 1);
                appM17800a.m17789p(strSubstring);
                appM17800a.m17785l(strSubstring2);
            } catch (Throwable unused) {
                this.f14485i.getLogger().mo15857c(SentryLevel.WARNING, "Failed to parse release from scope cache: %s", strM18497J);
            }
        }
        sentryBaseEvent.m18490C().m17805f(appM17800a);
    }

    /* JADX INFO: renamed from: p */
    public final void m16571p(SentryBaseEvent sentryBaseEvent) {
        List list = (List) PersistingScopeObserver.m17414C(this.f14485i, "breadcrumbs.json", List.class, new Breadcrumb.a());
        if (list == null) {
            return;
        }
        if (sentryBaseEvent.m18489B() == null) {
            sentryBaseEvent.m18505R(new ArrayList(list));
        } else {
            sentryBaseEvent.m18489B().addAll(list);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m16572q(SentryBaseEvent sentryBaseEvent) {
        Contexts contexts = (Contexts) PersistingScopeObserver.m17413B(this.f14485i, "contexts.json", Contexts.class);
        if (contexts == null) {
            return;
        }
        Contexts contextsM18490C = sentryBaseEvent.m18490C();
        for (Map.Entry<String, Object> entry : new Contexts(contexts).entrySet()) {
            Object value = entry.getValue();
            if (!"trace".equals(entry.getKey()) || !(value instanceof SpanContext)) {
                if (!contextsM18490C.containsKey(entry.getKey())) {
                    contextsM18490C.put(entry.getKey(), value);
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m16573r(SentryBaseEvent sentryBaseEvent) {
        DebugMeta debugMetaM18491D = sentryBaseEvent.m18491D();
        if (debugMetaM18491D == null) {
            debugMetaM18491D = new DebugMeta();
        }
        if (debugMetaM18491D.m17817c() == null) {
            debugMetaM18491D.m17818d(new ArrayList());
        }
        List<DebugImage> listM17817c = debugMetaM18491D.m17817c();
        if (listM17817c != null) {
            String str = (String) PersistingOptionsObserver.m17409b(this.f14485i, "proguard-uuid.json", String.class);
            if (str != null) {
                DebugImage debugImage = new DebugImage();
                debugImage.setType(DebugImage.PROGUARD);
                debugImage.setUuid(str);
                listM17817c.add(debugImage);
            }
            sentryBaseEvent.m18506S(debugMetaM18491D);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m16574s(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m18490C().m17801b() == null) {
            sentryBaseEvent.m18490C().m17807h(m16560d());
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m16575t(SentryBaseEvent sentryBaseEvent) {
        String str;
        if (sentryBaseEvent.m18492E() == null) {
            sentryBaseEvent.m18507T((String) PersistingOptionsObserver.m17409b(this.f14485i, "dist.json", String.class));
        }
        if (sentryBaseEvent.m18492E() != null || (str = (String) PersistingOptionsObserver.m17409b(this.f14485i, "release.json", String.class)) == null) {
            return;
        }
        try {
            sentryBaseEvent.m18507T(str.substring(str.indexOf(43) + 1));
        } catch (Throwable unused) {
            this.f14485i.getLogger().mo15857c(SentryLevel.WARNING, "Failed to parse release from scope cache: %s", str);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m16576u(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.m18493F() == null) {
            String environment = (String) PersistingOptionsObserver.m17409b(this.f14485i, "environment.json", String.class);
            if (environment == null) {
                environment = this.f14485i.getEnvironment();
            }
            sentryBaseEvent.m18508U(environment);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m16577v(SentryEvent sentryEvent, Object obj) {
        Mechanism mechanism = new Mechanism();
        if (((Backfillable) obj).mo16501a()) {
            mechanism.m17921j("AppExitInfo");
        } else {
            mechanism.m17921j("HistoricalAppExitInfo");
        }
        String str = "ANR";
        if (m16565j(obj)) {
            str = "Background ANR";
        }
        ApplicationNotResponding applicationNotResponding = new ApplicationNotResponding(str, Thread.currentThread());
        SentryThread sentryThreadM16559c = m16559c(sentryEvent.m16420t0());
        if (sentryThreadM16559c == null) {
            sentryThreadM16559c = new SentryThread();
            sentryThreadM16559c.m18094y(new SentryStackTrace());
        }
        sentryEvent.m16426z0(this.f14487k.m17364e(sentryThreadM16559c, mechanism, applicationNotResponding));
    }

    /* JADX INFO: renamed from: w */
    public final void m16578w(SentryBaseEvent sentryBaseEvent) {
        Map map = (Map) PersistingScopeObserver.m17413B(this.f14485i, "extras.json", Map.class);
        if (map == null) {
            return;
        }
        if (sentryBaseEvent.m18495H() == null) {
            sentryBaseEvent.m18511X(new HashMap(map));
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!sentryBaseEvent.m18495H().containsKey(entry.getKey())) {
                sentryBaseEvent.m18495H().put((String) entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m16579x(SentryEvent sentryEvent, Object obj) {
        List<String> list = (List) PersistingScopeObserver.m17413B(this.f14485i, "fingerprint.json", List.class);
        if (sentryEvent.m16417q0() == null) {
            sentryEvent.m16408A0(list);
        }
        boolean zM16565j = m16565j(obj);
        if (sentryEvent.m16417q0() == null) {
            sentryEvent.m16408A0(Arrays.asList("{{ default }}", zM16565j ? "background-anr" : "foreground-anr"));
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m16580y(SentryEvent sentryEvent) {
        SentryLevel sentryLevel = (SentryLevel) PersistingScopeObserver.m17413B(this.f14485i, "level.json", SentryLevel.class);
        if (sentryEvent.m16418r0() == null) {
            sentryEvent.m16409B0(sentryLevel);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m16581z(SentryBaseEvent sentryBaseEvent) {
        Map map = (Map) PersistingOptionsObserver.m17409b(this.f14485i, "tags.json", Map.class);
        if (map == null) {
            return;
        }
        if (sentryBaseEvent.m18501N() == null) {
            sentryBaseEvent.m18518e0(new HashMap(map));
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!sentryBaseEvent.m18501N().containsKey(entry.getKey())) {
                sentryBaseEvent.m18517d0((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    @Override // io.sentry.EventProcessor
    /* JADX INFO: renamed from: m */
    public SentryTransaction mo16568m(SentryTransaction sentryTransaction, Hint hint) {
        return sentryTransaction;
    }
}
