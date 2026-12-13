package p056F5;

import android.content.Context;
import android.content.res.Configuration;
import android.icu.util.ULocale;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.LocaleManagerCompat;
import androidx.core.os.LocaleListCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p334f7.Sets2;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: F5.h, reason: use source file name */
/* JADX INFO: compiled from: PerAppLanguageManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00182\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0006*\u00020\rH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00168\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m34209d2 = {"LF5/h;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "b", "()Ljava/lang/String;", "languageCode", "Le7/E;", "e", "(Ljava/lang/String;)V", "Ljava/util/Locale;", "fallback", "a", "(Landroid/content/Context;Ljava/util/Locale;)Landroid/content/Context;", "f", "(Ljava/util/Locale;)Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/util/Locale;", "Landroid/content/Context;", "", "Ljava/util/Set;", "c", "()Ljava/util/Set;", "supportedLanguageCodes", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class PerAppLanguageManager2 {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f2092d = LoggerFactory.f756a.m1215b(Reflection.m34216b(PerAppLanguageManager2.class));

    /* JADX INFO: renamed from: e */
    public static final Map<String, String> f2093e = Maps2.m28281k(Tuples3.m27680a("zh-Hans", "zh-CN"), Tuples3.m27680a("zh-Hant", "zh-TW"));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Set<String> supportedLanguageCodes;

    public PerAppLanguageManager2(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
        this.supportedLanguageCodes = Sets2.m28321d();
    }

    /* JADX INFO: renamed from: a */
    public final Context m3193a(Context context, Locale fallback) {
        Locale locale;
        Intrinsics3.m34267g(context, "context");
        LocaleListCompat applicationLocales = LocaleManagerCompat.getApplicationLocales(context);
        if (!(!applicationLocales.isEmpty())) {
            applicationLocales = null;
        }
        if (applicationLocales != null && (locale = applicationLocales.get(0)) != null) {
            fallback = locale;
        } else if (fallback == null) {
            return context;
        }
        f2092d.debug("Creating localized context with locale: " + fallback);
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(fallback);
        configuration.setLayoutDirection(fallback);
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        Intrinsics3.m34266f(contextCreateConfigurationContext, "createConfigurationContext(...)");
        return contextCreateConfigurationContext;
    }

    /* JADX INFO: renamed from: b */
    public final String m3194b() {
        LocaleListCompat applicationLocales = LocaleManagerCompat.getApplicationLocales(this.context);
        if (!(!applicationLocales.isEmpty())) {
            applicationLocales = null;
        }
        if (applicationLocales == null) {
            f2092d.warn("Per-app locales is empty");
            return null;
        }
        Locale locale = applicationLocales.get(0);
        if (locale != null) {
            return m3197f(locale);
        }
        f2092d.warn("First per-app locale is null");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public Set<String> mo2864c() {
        return this.supportedLanguageCodes;
    }

    @VisibleForTesting(otherwise = 2)
    /* JADX INFO: renamed from: d */
    public final Locale m3195d(String languageCode) {
        Intrinsics3.m34267g(languageCode, "languageCode");
        Set<Map.Entry<String, String>> setEntrySet = f2093e.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Tuples tuplesM27680a = Tuples3.m27680a((String) entry.getValue(), (String) entry.getKey());
            linkedHashMap.put(tuplesM27680a.m27666c(), tuplesM27680a.m27667d());
        }
        String str = (String) linkedHashMap.get(languageCode);
        if (str != null) {
            languageCode = str;
        }
        Locale localeForLanguageTag = Locale.forLanguageTag(languageCode);
        String country = localeForLanguageTag.getCountry();
        Intrinsics3.m34266f(country, "getCountry(...)");
        if (country.length() <= 0) {
            String script = localeForLanguageTag.getScript();
            Intrinsics3.m34266f(script, "getScript(...)");
            if (script.length() <= 0) {
                ULocale uLocaleAddLikelySubtags = ULocale.addLikelySubtags(new ULocale(localeForLanguageTag.getLanguage()));
                String country2 = uLocaleAddLikelySubtags.getCountry();
                Intrinsics3.m34266f(country2, "getCountry(...)");
                if (country2.length() > 0) {
                    return new Locale(uLocaleAddLikelySubtags.getLanguage(), uLocaleAddLikelySubtags.getCountry());
                }
                Intrinsics3.m34264d(localeForLanguageTag);
                return localeForLanguageTag;
            }
        }
        Intrinsics3.m34264d(localeForLanguageTag);
        return localeForLanguageTag;
    }

    /* JADX INFO: renamed from: e */
    public final void m3196e(String languageCode) {
        LocaleListCompat localeListCompatCreate;
        if (languageCode != null) {
            try {
                localeListCompatCreate = LocaleListCompat.create(m3195d(languageCode));
                if (localeListCompatCreate == null) {
                    localeListCompatCreate = LocaleListCompat.getEmptyLocaleList();
                }
            } catch (Throwable th) {
                f2092d.error("Failed to set application locales with language code: " + languageCode, th);
                return;
            }
        } else {
            localeListCompatCreate = LocaleListCompat.getEmptyLocaleList();
        }
        Intrinsics3.m34264d(localeListCompatCreate);
        f2092d.info("Applying " + localeListCompatCreate + " for languageCode=" + languageCode);
        AppCompatDelegate.setApplicationLocales(localeListCompatCreate);
    }

    @VisibleForTesting(otherwise = 2)
    /* JADX INFO: renamed from: f */
    public final String m3197f(Locale locale) {
        Intrinsics3.m34267g(locale, "<this>");
        String languageTag = locale.toLanguageTag();
        Intrinsics3.m34266f(languageTag, "toLanguageTag(...)");
        String strM8981D = StringsJVM.m8981D(languageTag, '_', CoreConstants.DASH_CHAR, false, 4, null);
        String strM9035X0 = Strings2.m9035X0(strM8981D, CoreConstants.DASH_CHAR, null, 2, null);
        if (mo2864c().contains(strM8981D)) {
            return strM8981D;
        }
        String script = locale.getScript();
        Intrinsics3.m34266f(script, "getScript(...)");
        if (script.length() > 0) {
            String str = f2093e.get(strM9035X0 + "-" + locale.getScript());
            if (str != null) {
                if (!mo2864c().contains(str)) {
                    str = null;
                }
                if (str != null) {
                    return str;
                }
            }
        }
        if (mo2864c().contains(strM9035X0)) {
            return strM9035X0;
        }
        f2092d.warn("No match for locale=" + locale + ", tag=" + strM8981D);
        return null;
    }
}
