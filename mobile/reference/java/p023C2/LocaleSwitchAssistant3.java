package p023C2;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Locale;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p032D1.Configurations;
import p043E2.PerAppLanguageManager;
import p056F5.Localization;
import p139N8.Strings2;
import p262a1.SettingsManager;
import p320e4.StorageChanged;
import p320e4.StorageKey;
import p323e7.Unit;
import p348h.LocalizedContextProvider;
import p385k3.AndroidVersion;
import p407m3.Bus;
import p493u1.SystemLocaleChangeReceiver;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: C2.c, reason: use source file name */
/* JADX INFO: compiled from: LocaleSwitchAssistant.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u001fB7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0011¢\u0006\u0004\b!\u0010\u0013J!\u0010$\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00152\b\u0010#\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u0015H\u0002¢\u0006\u0004\b'\u0010\u0018J\u0019\u0010(\u001a\u00020\u00112\b\u0010&\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b(\u0010\u0018J\u0019\u0010)\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b)\u0010\u0018J\u0015\u0010*\u001a\u0004\u0018\u00010\u0015*\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0011H\u0002¢\u0006\u0004\b,\u0010\u0013J\u0017\u0010/\u001a\u00020\u00112\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00112\u0006\u0010.\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J\u0013\u00104\u001a\u00020\u0015*\u00020\u0015H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0015H\u0002¢\u0006\u0004\b6\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00107R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00108R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00109R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006>"}, m34209d2 = {"LC2/c;", "LC2/a;", "Lh/f;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "La1/a;", "settingsManager", "LD1/a;", "configurations", "LF5/f;", "localization", "LE2/b;", "perAppLanguageManager", "Lm3/e;", "bus", "<init>", "(Landroid/content/Context;La1/a;LD1/a;LF5/f;LE2/b;Lm3/e;)V", "Le7/E;", "p", "()V", "b", "", "languageCode", "f", "(Ljava/lang/String;)V", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/content/Context;)Landroid/content/Context;", "base", "language", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Context;", "c", "()Ljava/lang/String;", "q", "perAppCode", "storedCode", "r", "(Ljava/lang/String;Ljava/lang/String;)V", "agreedCode", "j", "k", "m", "g", "(La1/a;)Ljava/lang/String;", "s", "Le4/b;", NotificationCompat.CATEGORY_EVENT, "n", "(Le4/b;)V", "Lu1/f$b;", "o", "(Lu1/f$b;)V", "h", "(Ljava/lang/String;)Ljava/lang/String;", "l", "Landroid/content/Context;", "La1/a;", "LD1/a;", DateTokenConverter.CONVERTER_KEY, "LF5/f;", "e", "LE2/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LocaleSwitchAssistant3 implements LocaleSwitchAssistant, LocalizedContextProvider {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g */
    public static final AsyncLoggerDecorator f686g = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(LocaleSwitchAssistant3.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final PerAppLanguageManager perAppLanguageManager;

    /* JADX INFO: renamed from: C2.c$a */
    /* JADX INFO: compiled from: LocaleSwitchAssistant.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<SystemLocaleChangeReceiver.SystemLocaleChangedEvent, Unit> {
        public a(Object obj) {
            super(1, obj, LocaleSwitchAssistant3.class, "onSystemLocaleChangedEvent", "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m1104b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((LocaleSwitchAssistant3) this.receiver).m1099o(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SystemLocaleChangeReceiver.SystemLocaleChangedEvent systemLocaleChangedEvent) {
            m1104b(systemLocaleChangedEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: C2.c$b */
    /* JADX INFO: compiled from: LocaleSwitchAssistant.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public b(Object obj) {
            super(1, obj, LocaleSwitchAssistant3.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m1105b(StorageChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((LocaleSwitchAssistant3) this.receiver).m1098n(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m1105b(storageChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: C2.c$c, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocaleSwitchAssistant.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"LC2/c$c;", "", "<init>", "()V", "", "storedCode", "agreedCode", "LC2/b;", "b", "(Ljava/lang/String;Ljava/lang/String;)LC2/b;", "languageCode", "Ljava/util/Locale;", "a", "(Ljava/lang/String;)Ljava/util/Locale;", "LC3/a;", "LOG", "LC3/a;", "SYSTEM_LANGUAGE_CODE", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Locale m1106a(String languageCode) {
            Intrinsics3.m34267g(languageCode, "languageCode");
            String strM9031V0 = Strings2.m9031V0(languageCode, CoreConstants.DASH_CHAR, languageCode);
            String strM9015N0 = Strings2.m9015N0(languageCode, CoreConstants.DASH_CHAR, "");
            return strM9015N0.length() == 0 ? new Locale(strM9031V0) : new Locale(strM9031V0, strM9015N0, "");
        }

        /* JADX INFO: renamed from: b */
        public final LocaleSwitchAssistant2 m1107b(String storedCode, String agreedCode) {
            if (storedCode == null || Intrinsics3.m34262b(storedCode, "system")) {
                return LocaleSwitchAssistant2.c.f684a;
            }
            return Intrinsics3.m34262b(storedCode, agreedCode) ? new LocaleSwitchAssistant2.ClearedToSystem(storedCode) : new LocaleSwitchAssistant2.StoredLanguage(storedCode);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: C2.c$d */
    /* JADX INFO: compiled from: LocaleSwitchAssistant.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f692a;

        static {
            int[] iArr = new int[StorageKey2.values().length];
            try {
                iArr[StorageKey2.LanguageCode.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f692a = iArr;
        }
    }

    public LocaleSwitchAssistant3(Context context, SettingsManager settingsManager, Configurations configurations, Localization localization, PerAppLanguageManager perAppLanguageManager, Bus bus) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(configurations, "configurations");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(perAppLanguageManager, "perAppLanguageManager");
        Intrinsics3.m34267g(bus, "bus");
        this.context = context;
        this.settingsManager = settingsManager;
        this.configurations = configurations;
        this.localization = localization;
        this.perAppLanguageManager = perAppLanguageManager;
        bus.mo35002b(Reflection.m34216b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent.class), true, false, true, new a(this));
        bus.mo35002b(Reflection.m34216b(StorageChanged.class), true, false, true, new b(this));
    }

    @Override // p348h.LocalizedContextProvider
    /* JADX INFO: renamed from: a */
    public Context mo1088a(Context base, String language) {
        Context contextCreateConfigurationContext;
        Configuration configuration;
        Intrinsics3.m34267g(base, "base");
        Intrinsics3.m34267g(language, "language");
        Locale localeM1106a = INSTANCE.m1106a(language);
        Resources resources = base.getResources();
        if (resources == null || (configuration = resources.getConfiguration()) == null) {
            contextCreateConfigurationContext = null;
        } else {
            configuration.setLocale(localeM1106a);
            configuration.setLayoutDirection(localeM1106a);
            contextCreateConfigurationContext = base.createConfigurationContext(configuration);
        }
        return contextCreateConfigurationContext == null ? base : contextCreateConfigurationContext;
    }

    @Override // p023C2.LocaleSwitchAssistant
    /* JADX INFO: renamed from: b */
    public void mo1083b() {
        String strM3194b = this.perAppLanguageManager.m3194b();
        String strM1091g = m1091g(this.settingsManager);
        if (Intrinsics3.m34262b(strM3194b, strM1091g)) {
            return;
        }
        f686g.debug("Writing settingsCode=" + strM1091g + " to per-app (was " + strM3194b + ")");
        m1097m(strM1091g);
    }

    @Override // p348h.LocalizedContextProvider
    /* JADX INFO: renamed from: c */
    public String mo1089c() {
        return m1092h(this.settingsManager.mo14239C2());
    }

    /* JADX INFO: renamed from: f */
    public final void m1090f(String languageCode) {
        if (languageCode == null) {
            this.settingsManager.mo14281k6();
        } else {
            this.settingsManager.mo14284l3(languageCode);
        }
        m1097m(languageCode);
    }

    /* JADX INFO: renamed from: g */
    public final String m1091g(SettingsManager settingsManager) {
        String strMo14239C2 = settingsManager.mo14239C2();
        if (!Intrinsics3.m34262b(strMo14239C2, "system")) {
            return strMo14239C2;
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final String m1092h(String str) {
        return Intrinsics3.m34262b(str, "system") ? m1096l() : str;
    }

    /* JADX INFO: renamed from: i */
    public final Context m1093i(Context context) {
        Intrinsics3.m34267g(context, "context");
        return mo1088a(context, mo1089c());
    }

    /* JADX INFO: renamed from: j */
    public final void m1094j(String agreedCode) {
        f686g.info("The language '" + agreedCode + "' has been cleared through the system settings, following it");
        this.settingsManager.mo14281k6();
        this.settingsManager.mo14246I0(null);
    }

    /* JADX INFO: renamed from: k */
    public final void m1095k(String agreedCode) {
        if (agreedCode == null) {
            return;
        }
        f686g.debug("Both sides are on the system language, dropping the agreement on '" + agreedCode + "'");
        this.settingsManager.mo14246I0(null);
    }

    /* JADX INFO: renamed from: l */
    public final String m1096l() {
        String language = this.localization.m3188b().getLanguage();
        String strM3185c = this.localization.m3188b().m3185c();
        for (String str : this.configurations.mo1606q().keySet()) {
            if (Intrinsics3.m34262b(str, strM3185c) || Intrinsics3.m34262b(str, language)) {
                return str;
            }
        }
        return this.configurations.getDefaultAppLanguage();
    }

    /* JADX INFO: renamed from: m */
    public final void m1097m(String languageCode) {
        this.perAppLanguageManager.m3196e(languageCode);
        m1103s();
    }

    /* JADX INFO: renamed from: n */
    public final void m1098n(StorageChanged event) {
        StorageKey storageKey = event.getStorageKey();
        StorageKey2 storageKey2 = storageKey instanceof StorageKey2 ? (StorageKey2) storageKey : null;
        if (storageKey2 != null && d.f692a[storageKey2.ordinal()] == 1) {
            m1103s();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m1099o(SystemLocaleChangeReceiver.SystemLocaleChangedEvent event) {
        m1101q();
        m1103s();
    }

    /* JADX INFO: renamed from: p */
    public final void m1100p() {
        m1101q();
        m1103s();
    }

    /* JADX INFO: renamed from: q */
    public final void m1101q() {
        String strM3194b = this.perAppLanguageManager.m3194b();
        String strM1091g = m1091g(this.settingsManager);
        String strMo14300y2 = this.settingsManager.mo14300y2();
        AsyncLoggerDecorator asyncLoggerDecorator = f686g;
        asyncLoggerDecorator.debug("Sync locale with per-app: perAppCode=" + strM3194b + ", stored=" + strM1091g + ", agreed=" + strMo14300y2);
        if (strM3194b == null && this.perAppLanguageManager.m2865g()) {
            asyncLoggerDecorator.warn("The per-app language does not match any supported one, leaving the language alone");
            return;
        }
        if (strM3194b != null && !Intrinsics3.m34262b(strM3194b, strMo14300y2)) {
            m1102r(strM3194b, strM1091g);
            return;
        }
        if (strM3194b != null) {
            if (Intrinsics3.m34262b(strM1091g, strM3194b)) {
                return;
            }
            asyncLoggerDecorator.info("Handing the language '" + strM1091g + "' over to the per-app language API");
            m1097m(strM1091g);
            return;
        }
        LocaleSwitchAssistant2 localeSwitchAssistant2M1107b = INSTANCE.m1107b(strM1091g, strMo14300y2);
        if (Intrinsics3.m34262b(localeSwitchAssistant2M1107b, LocaleSwitchAssistant2.c.f684a)) {
            m1095k(strMo14300y2);
        } else if (localeSwitchAssistant2M1107b instanceof LocaleSwitchAssistant2.ClearedToSystem) {
            m1094j(((LocaleSwitchAssistant2.ClearedToSystem) localeSwitchAssistant2M1107b).getCode());
        } else if (localeSwitchAssistant2M1107b instanceof LocaleSwitchAssistant2.StoredLanguage) {
            m1097m(((LocaleSwitchAssistant2.StoredLanguage) localeSwitchAssistant2M1107b).getCode());
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m1102r(String perAppCode, String storedCode) {
        f686g.info("Taking the language '" + perAppCode + "' the system holds");
        if (!Intrinsics3.m34262b(storedCode, perAppCode)) {
            this.settingsManager.mo14284l3(perAppCode);
        }
        this.settingsManager.mo14246I0(perAppCode);
    }

    /* JADX INFO: renamed from: s */
    public final void m1103s() {
        if (AndroidVersion.f36465a.m33752i()) {
            return;
        }
        Locale localeM1106a = INSTANCE.m1106a(m1092h(this.settingsManager.mo14239C2()));
        Locale.setDefault(localeM1106a);
        Context applicationContext = this.context.getApplicationContext();
        Configuration configuration = applicationContext.getResources().getConfiguration();
        configuration.setLocale(localeM1106a);
        applicationContext.getResources().updateConfiguration(configuration, applicationContext.getResources().getDisplayMetrics());
    }
}
