package p155R1;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Locale;
import p014B4.Localization;
import p173T1.PerAppLanguageManager2;
import p181U0.SettingsManager;
import p197V7.Strings2;
import p319h.LocalizedContextProvider;
import p323h3.StorageChanged;
import p323h3.StorageKey;
import p361l1.SystemLocaleChangeReceiver;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p391o1.StorageKey2;
import p402p2.Bus;
import p431s1.Configurations;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: R1.b, reason: use source file name */
/* JADX INFO: compiled from: LocaleSwitchAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 22\u00020\u00012\u00020\u0002:\u00017B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u0013J!\u0010 \u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b%\u0010$J\u0019\u0010'\u001a\u00020\u00112\b\u0010&\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b'\u0010$J\u0015\u0010(\u001a\u0004\u0018\u00010\u0017*\u00020\u0005H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0011H\u0002¢\u0006\u0004\b*\u0010\u0013J\u0017\u0010-\u001a\u00020\u00112\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00112\u0006\u0010,\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J\u0013\u00102\u001a\u00020\u0017*\u00020\u0017H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0017H\u0002¢\u0006\u0004\b4\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00105R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00106R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010;¨\u0006<"}, m19802d2 = {"LR1/b;", "", "Lh/f;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LU0/a;", "settingsManager", "Ls1/a;", "configurations", "LB4/f;", "localization", "LT1/a;", "perAppLanguageManager", "Lp2/e;", "bus", "<init>", "(Landroid/content/Context;LU0/a;Ls1/a;LB4/f;LT1/a;Lp2/e;)V", "Lm6/E;", "n", "()V", "g", "(Landroid/content/Context;)Landroid/content/Context;", "base", "", "language", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Context;", "b", "()Ljava/lang/String;", "o", "perAppCode", "storedCode", "p", "(Ljava/lang/String;Ljava/lang/String;)V", "agreedCode", "h", "(Ljava/lang/String;)V", IntegerTokenConverter.CONVERTER_KEY, "languageCode", "k", "e", "(LU0/a;)Ljava/lang/String;", "q", "Lh3/b;", NotificationCompat.CATEGORY_EVENT, "l", "(Lh3/b;)V", "Ll1/f$b;", "m", "(Ll1/f$b;)V", "f", "(Ljava/lang/String;)Ljava/lang/String;", "j", "Landroid/content/Context;", "LU0/a;", "c", "Ls1/a;", DateTokenConverter.CONVERTER_KEY, "LB4/f;", "LT1/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LocaleSwitchAssistant2 implements LocalizedContextProvider {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g */
    public static final AsyncLoggerDecorator f5036g = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(LocaleSwitchAssistant2.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final PerAppLanguageManager2 perAppLanguageManager;

    /* JADX INFO: renamed from: R1.b$a */
    /* JADX INFO: compiled from: LocaleSwitchAssistant.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<SystemLocaleChangeReceiver.SystemLocaleChangedEvent, Unit> {
        public a(Object obj) {
            super(1, obj, LocaleSwitchAssistant2.class, "onSystemLocaleChangedEvent", "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SystemLocaleChangeReceiver.SystemLocaleChangedEvent systemLocaleChangedEvent) {
            m5713t(systemLocaleChangedEvent);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m5713t(SystemLocaleChangeReceiver.SystemLocaleChangedEvent p9) {
            Intrinsics.m19859f(p9, "p0");
            ((LocaleSwitchAssistant2) this.receiver).m5708m(p9);
        }
    }

    /* JADX INFO: renamed from: R1.b$b */
    /* JADX INFO: compiled from: LocaleSwitchAssistant.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public b(Object obj) {
            super(1, obj, LocaleSwitchAssistant2.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m5714t(storageChanged);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m5714t(StorageChanged p9) {
            Intrinsics.m19859f(p9, "p0");
            ((LocaleSwitchAssistant2) this.receiver).m5707l(p9);
        }
    }

    /* JADX INFO: renamed from: R1.b$c, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocaleSwitchAssistant.kt */
    @Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"LR1/b$c;", "", "<init>", "()V", "", "storedCode", "agreedCode", "LR1/a;", "b", "(Ljava/lang/String;Ljava/lang/String;)LR1/a;", "languageCode", "Ljava/util/Locale;", "a", "(Ljava/lang/String;)Ljava/util/Locale;", "LF2/a;", "LOG", "LF2/a;", "SYSTEM_LANGUAGE_CODE", "Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Locale m5715a(String languageCode) {
            Intrinsics.m19859f(languageCode, "languageCode");
            String strM7177V0 = Strings2.m7177V0(languageCode, CoreConstants.DASH_CHAR, languageCode);
            String strM7161N0 = Strings2.m7161N0(languageCode, CoreConstants.DASH_CHAR, "");
            return strM7161N0.length() == 0 ? new Locale(strM7177V0) : new Locale(strM7177V0, strM7161N0, "");
        }

        /* JADX INFO: renamed from: b */
        public final LocaleSwitchAssistant m5716b(String storedCode, String agreedCode) {
            if (storedCode == null || Intrinsics.m19854a(storedCode, "system")) {
                return LocaleSwitchAssistant.c.f5034a;
            }
            return Intrinsics.m19854a(storedCode, agreedCode) ? new LocaleSwitchAssistant.ClearedToSystem(storedCode) : new LocaleSwitchAssistant.StoredLanguage(storedCode);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: R1.b$d */
    /* JADX INFO: compiled from: LocaleSwitchAssistant.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5042a;

        static {
            int[] iArr = new int[StorageKey2.values().length];
            try {
                iArr[StorageKey2.LanguageCode.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f5042a = iArr;
        }
    }

    public LocaleSwitchAssistant2(Context context, SettingsManager settingsManager, Configurations configurations, Localization localization, PerAppLanguageManager2 perAppLanguageManager, Bus bus) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(configurations, "configurations");
        Intrinsics.m19859f(localization, "localization");
        Intrinsics.m19859f(perAppLanguageManager, "perAppLanguageManager");
        Intrinsics.m19859f(bus, "bus");
        this.context = context;
        this.settingsManager = settingsManager;
        this.configurations = configurations;
        this.localization = localization;
        this.perAppLanguageManager = perAppLanguageManager;
        bus.mo23021c(Reflection.m19809b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent.class), true, false, true, new a(this));
        bus.mo23021c(Reflection.m19809b(StorageChanged.class), true, false, true, new b(this));
    }

    @Override // p319h.LocalizedContextProvider
    /* JADX INFO: renamed from: a */
    public Context mo5698a(Context base, String language) {
        Context contextCreateConfigurationContext;
        Configuration configuration;
        Intrinsics.m19859f(base, "base");
        Intrinsics.m19859f(language, "language");
        Locale localeM5715a = INSTANCE.m5715a(language);
        Resources resources = base.getResources();
        if (resources == null || (configuration = resources.getConfiguration()) == null) {
            contextCreateConfigurationContext = null;
        } else {
            configuration.setLocale(localeM5715a);
            configuration.setLayoutDirection(localeM5715a);
            contextCreateConfigurationContext = base.createConfigurationContext(configuration);
        }
        return contextCreateConfigurationContext == null ? base : contextCreateConfigurationContext;
    }

    @Override // p319h.LocalizedContextProvider
    /* JADX INFO: renamed from: b */
    public String mo5699b() {
        return m5701f(this.settingsManager.mo6444a0());
    }

    /* JADX INFO: renamed from: e */
    public final String m5700e(SettingsManager settingsManager) {
        String strMo6444a0 = settingsManager.mo6444a0();
        if (!Intrinsics.m19854a(strMo6444a0, "system")) {
            return strMo6444a0;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final String m5701f(String str) {
        return Intrinsics.m19854a(str, "system") ? m5705j() : str;
    }

    /* JADX INFO: renamed from: g */
    public final Context m5702g(Context context) {
        Intrinsics.m19859f(context, "context");
        return mo5698a(context, mo5699b());
    }

    /* JADX INFO: renamed from: h */
    public final void m5703h(String agreedCode) {
        f5036g.info("The language '" + agreedCode + "' has been cleared through the system settings, following it");
        this.settingsManager.mo6436P0();
        this.settingsManager.mo6463x(null);
    }

    /* JADX INFO: renamed from: i */
    public final void m5704i(String agreedCode) {
        if (agreedCode == null) {
            return;
        }
        f5036g.debug("Both sides are on the system language, dropping the agreement on '" + agreedCode + "'");
        this.settingsManager.mo6463x(null);
    }

    /* JADX INFO: renamed from: j */
    public final String m5705j() {
        String language = this.localization.m370b().getLanguage();
        String strM368c = this.localization.m370b().m368c();
        for (String str : this.configurations.mo15048m().keySet()) {
            if (Intrinsics.m19854a(str, strM368c) || Intrinsics.m19854a(str, language)) {
                return str;
            }
        }
        return this.configurations.getDefaultAppLanguage();
    }

    /* JADX INFO: renamed from: k */
    public final void m5706k(String languageCode) {
        this.perAppLanguageManager.m378e(languageCode);
        m5712q();
    }

    /* JADX INFO: renamed from: l */
    public final void m5707l(StorageChanged event) {
        StorageKey storageKey = event.getStorageKey();
        StorageKey2 storageKey2 = storageKey instanceof StorageKey2 ? (StorageKey2) storageKey : null;
        if (storageKey2 != null && d.f5042a[storageKey2.ordinal()] == 1) {
            m5712q();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m5708m(SystemLocaleChangeReceiver.SystemLocaleChangedEvent event) {
        m5710o();
        m5712q();
    }

    /* JADX INFO: renamed from: n */
    public final void m5709n() {
        m5710o();
        m5712q();
    }

    /* JADX INFO: renamed from: o */
    public final void m5710o() {
        String strM375b = this.perAppLanguageManager.m375b();
        String strM5700e = m5700e(this.settingsManager);
        String strMo6443Y = this.settingsManager.mo6443Y();
        AsyncLoggerDecorator asyncLoggerDecorator = f5036g;
        asyncLoggerDecorator.debug("Sync locale with per-app: perAppCode=" + strM375b + ", stored=" + strM5700e + ", agreed=" + strMo6443Y);
        if (strM375b == null && this.perAppLanguageManager.m6219g()) {
            asyncLoggerDecorator.warn("The per-app language does not match any supported one, leaving the language alone");
            return;
        }
        if (strM375b != null && !Intrinsics.m19854a(strM375b, strMo6443Y)) {
            m5711p(strM375b, strM5700e);
            return;
        }
        if (strM375b != null) {
            if (Intrinsics.m19854a(strM5700e, strM375b)) {
                return;
            }
            asyncLoggerDecorator.info("Handing the language '" + strM5700e + "' over to the per-app language API");
            m5706k(strM5700e);
            return;
        }
        LocaleSwitchAssistant localeSwitchAssistantM5716b = INSTANCE.m5716b(strM5700e, strMo6443Y);
        if (Intrinsics.m19854a(localeSwitchAssistantM5716b, LocaleSwitchAssistant.c.f5034a)) {
            m5704i(strMo6443Y);
        } else if (localeSwitchAssistantM5716b instanceof LocaleSwitchAssistant.ClearedToSystem) {
            m5703h(((LocaleSwitchAssistant.ClearedToSystem) localeSwitchAssistantM5716b).getCode());
        } else if (localeSwitchAssistantM5716b instanceof LocaleSwitchAssistant.StoredLanguage) {
            m5706k(((LocaleSwitchAssistant.StoredLanguage) localeSwitchAssistantM5716b).getCode());
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m5711p(String perAppCode, String storedCode) {
        f5036g.info("Taking the language '" + perAppCode + "' the system holds");
        if (!Intrinsics.m19854a(storedCode, perAppCode)) {
            this.settingsManager.mo6456n0(perAppCode);
        }
        this.settingsManager.mo6463x(perAppCode);
    }

    /* JADX INFO: renamed from: q */
    public final void m5712q() {
        if (AndroidVersion.f18740a.m21836i()) {
            return;
        }
        Locale localeM5715a = INSTANCE.m5715a(m5701f(this.settingsManager.mo6444a0()));
        Locale.setDefault(localeM5715a);
        Context applicationContext = this.context.getApplicationContext();
        Configuration configuration = applicationContext.getResources().getConfiguration();
        configuration.setLocale(localeM5715a);
        applicationContext.getResources().updateConfiguration(configuration, applicationContext.getResources().getDisplayMetrics());
    }
}
