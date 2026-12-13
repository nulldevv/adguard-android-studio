package p093J2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.Theme;
import java.util.Map;
import p032D1.Configurations;
import p056F5.Localization;
import p094J3.EventsManager;
import p126M5.UiStateViewModel;
import p139N8.StringsJVM;
import p262a1.SettingsManager;
import p323e7.Unit;
import p407m3.Threading;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: J2.a, reason: use source file name */
/* JADX INFO: compiled from: AppLanguageViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001%B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\u00020\u00132\b\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, m34209d2 = {"LJ2/a;", "LM5/b;", "LJ2/a$a;", "LF5/f;", "localization", "La1/a;", "settingsManager", "LD1/a;", "configurations", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LF5/f;La1/a;LD1/a;LJ3/t;Lm3/N;)V", "k", "()LJ2/a$a;", "previousConfiguration", "configuration", "Le7/E;", "l", "(LJ2/a$a;LJ2/a$a;)V", "o", "()V", "", "n", "()Ljava/lang/Integer;", "", "languageCode", "p", "(Ljava/lang/String;)V", "e", "LF5/f;", "f", "La1/a;", "g", "LD1/a;", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AppLanguageViewModel extends UiStateViewModel<Configuration> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: J2.a$a, reason: from toString */
    /* JADX INFO: compiled from: AppLanguageViewModel.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010\u000f\"\u0004\b#\u0010$R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\"\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b&\u0010$R.\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010'\u001a\u0004\b%\u0010(\"\u0004\b)\u0010*¨\u0006+"}, m34209d2 = {"LJ2/a$a;", "LM5/b$a;", "Lcom/adguard/android/storage/Theme;", "theme", "", "highContrastTheme", "", "languageCode", "defaultLanguageCode", "", "", "supportedLanguages", "<init>", "(Lcom/adguard/android/storage/Theme;ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adguard/android/storage/Theme;", "e", "()Lcom/adguard/android/storage/Theme;", "j", "(Lcom/adguard/android/storage/Theme;)V", "b", "Z", "()Z", "g", "(Z)V", "c", "Ljava/lang/String;", "h", "(Ljava/lang/String;)V", DateTokenConverter.CONVERTER_KEY, "f", "Ljava/util/Map;", "()Ljava/util/Map;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/Map;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration implements UiStateViewModel.a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public Theme theme;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public boolean highContrastTheme;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public String languageCode;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public String defaultLanguageCode;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public Map<String, Integer> supportedLanguages;

        public Configuration(Theme theme, boolean z9, String languageCode, String defaultLanguageCode, Map<String, Integer> supportedLanguages) {
            Intrinsics3.m34267g(theme, "theme");
            Intrinsics3.m34267g(languageCode, "languageCode");
            Intrinsics3.m34267g(defaultLanguageCode, "defaultLanguageCode");
            Intrinsics3.m34267g(supportedLanguages, "supportedLanguages");
            this.theme = theme;
            this.highContrastTheme = z9;
            this.languageCode = languageCode;
            this.defaultLanguageCode = defaultLanguageCode;
            this.supportedLanguages = supportedLanguages;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDefaultLanguageCode() {
            return this.defaultLanguageCode;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getHighContrastTheme() {
            return this.highContrastTheme;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getLanguageCode() {
            return this.languageCode;
        }

        /* JADX INFO: renamed from: d */
        public final Map<String, Integer> m6736d() {
            return this.supportedLanguages;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Theme getTheme() {
            return this.theme;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.theme == configuration.theme && this.highContrastTheme == configuration.highContrastTheme && Intrinsics3.m34262b(this.languageCode, configuration.languageCode) && Intrinsics3.m34262b(this.defaultLanguageCode, configuration.defaultLanguageCode) && Intrinsics3.m34262b(this.supportedLanguages, configuration.supportedLanguages);
        }

        /* JADX INFO: renamed from: f */
        public final void m6738f(String str) {
            Intrinsics3.m34267g(str, "<set-?>");
            this.defaultLanguageCode = str;
        }

        /* JADX INFO: renamed from: g */
        public final void m6739g(boolean z9) {
            this.highContrastTheme = z9;
        }

        /* JADX INFO: renamed from: h */
        public final void m6740h(String str) {
            Intrinsics3.m34267g(str, "<set-?>");
            this.languageCode = str;
        }

        public int hashCode() {
            return (((((((this.theme.hashCode() * 31) + Boolean.hashCode(this.highContrastTheme)) * 31) + this.languageCode.hashCode()) * 31) + this.defaultLanguageCode.hashCode()) * 31) + this.supportedLanguages.hashCode();
        }

        /* JADX INFO: renamed from: i */
        public final void m6741i(Map<String, Integer> map) {
            Intrinsics3.m34267g(map, "<set-?>");
            this.supportedLanguages = map;
        }

        /* JADX INFO: renamed from: j */
        public final void m6742j(Theme theme) {
            Intrinsics3.m34267g(theme, "<set-?>");
            this.theme = theme;
        }

        public String toString() {
            return "Configuration(theme=" + this.theme + ", highContrastTheme=" + this.highContrastTheme + ", languageCode=" + this.languageCode + ", defaultLanguageCode=" + this.defaultLanguageCode + ", supportedLanguages=" + this.supportedLanguages + ")";
        }
    }

    /* JADX INFO: renamed from: J2.a$b */
    /* JADX INFO: compiled from: AppLanguageViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LJ2/a$a;", "configuration", "a", "(LJ2/a$a;)LJ2/a$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Configuration, Configuration> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f5721i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(1);
            this.f5721i = str;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Configuration invoke(Configuration configuration) {
            Intrinsics3.m34267g(configuration, "configuration");
            AppLanguageViewModel.this.settingsManager.mo14284l3(this.f5721i);
            configuration.m6740h(this.f5721i);
            return configuration;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLanguageViewModel(Localization localization, SettingsManager settingsManager, Configurations configurations, EventsManager eventsManager, Threading threading) {
        super(eventsManager, "app-language", threading);
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(configurations, "configurations");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.localization = localization;
        this.settingsManager = settingsManager;
        this.configurations = configurations;
    }

    @Override // p126M5.UiStateViewModel
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Configuration mo5657d() {
        Map<String, Integer> mapMo1606q = this.configurations.mo1606q();
        return new Configuration(this.settingsManager.mo14271e(), this.settingsManager.mo14249J3(), this.settingsManager.mo14239C2(), this.configurations.getDefaultLanguageCode(), mapMo1606q);
    }

    @Override // p126M5.UiStateViewModel
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void mo5658e(Configuration previousConfiguration, Configuration configuration) {
        Intrinsics3.m34267g(configuration, "configuration");
        configuration.m6741i(this.configurations.mo1606q());
        configuration.m6742j(this.settingsManager.mo14271e());
        configuration.m6739g(this.settingsManager.mo14249J3());
        configuration.m6738f(this.configurations.getDefaultLanguageCode());
        configuration.m6740h(this.settingsManager.mo14239C2());
    }

    /* JADX INFO: renamed from: n */
    public final Integer m6730n() {
        String language = this.localization.m3188b().getLanguage();
        String strM3185c = this.localization.m3188b().m3185c();
        for (String str : this.configurations.mo1606q().keySet()) {
            if (StringsJVM.m8996x(str, strM3185c, true) || StringsJVM.m8996x(str, language, true)) {
                return this.configurations.mo1606q().get(str);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public final void m6731o() {
        Configuration configurationM34994a = m7883f().m13805b().m34994a();
        Unit unit = null;
        if (configurationM34994a != null) {
            if (!Intrinsics3.m34262b(configurationM34994a.getLanguageCode(), this.settingsManager.mo14239C2())) {
                configurationM34994a = null;
            }
            if (configurationM34994a != null) {
                m7883f().m13808e(configurationM34994a);
                unit = Unit.f31232a;
            }
        }
        if (unit == null) {
            m7887j();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m6732p(String languageCode) {
        Intrinsics3.m34267g(languageCode, "languageCode");
        m7884g().m28164d(new b(languageCode));
    }
}
