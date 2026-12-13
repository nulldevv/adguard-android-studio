package p056F5;

import android.content.Context;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Logger2;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p334f7.Collections4;
import p334f7.MutableCollections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: F5.g, reason: use source file name */
/* JADX INFO: compiled from: LocalizationExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\n*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\"\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m34209d2 = {"LF5/f;", "", "languageCode", "", DateTokenConverter.CONVERTER_KEY, "(LF5/f;Ljava/lang/String;)Z", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LC3/n;", "LOG", "", "a", "(LF5/f;Landroid/content/Context;LC3/n;)Ljava/util/Collection;", "Ljava/util/Locale;", "locale", "c", "(Ljava/util/Locale;)Ljava/lang/String;", "", "b", "()Ljava/util/List;", "asianLocales", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class LocalizationExtensions {
    /* JADX INFO: renamed from: a */
    public static final Collection<String> m3189a(Localization localization, Context context, Logger2 LOG) {
        Intrinsics3.m34267g(localization, "<this>");
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(LOG, "LOG");
        LOG.info("Request 'get all input languages' received");
        HashSet hashSet = new HashSet();
        try {
            Object systemService = context.getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager == null) {
                return Collections4.m28624m();
            }
            List<InputMethodInfo> enabledInputMethodList = inputMethodManager.getEnabledInputMethodList();
            Intrinsics3.m34266f(enabledInputMethodList, "getEnabledInputMethodList(...)");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = enabledInputMethodList.iterator();
            while (it.hasNext()) {
                List<InputMethodSubtype> enabledInputMethodSubtypeList = inputMethodManager.getEnabledInputMethodSubtypeList((InputMethodInfo) it.next(), true);
                Intrinsics3.m34266f(enabledInputMethodSubtypeList, "getEnabledInputMethodSubtypeList(...)");
                MutableCollections.m28640C(arrayList, enabledInputMethodSubtypeList);
            }
            ArrayList<InputMethodSubtype> arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (Intrinsics3.m34262b("keyboard", ((InputMethodSubtype) obj).getMode())) {
                    arrayList2.add(obj);
                }
            }
            LOG.debug("Input subtypes size: " + arrayList2.size());
            for (InputMethodSubtype inputMethodSubtype : arrayList2) {
                String languageTag = inputMethodSubtype.getLanguageTag();
                Intrinsics3.m34266f(languageTag, "getLanguageTag(...)");
                LOG.debug("Input subtype: mode=" + inputMethodSubtype.getMode() + ", locale=" + languageTag);
                String strM3191c = m3191c(new Locale(languageTag));
                if (!StringsJVM.m8997y(strM3191c)) {
                    hashSet.add(strM3191c);
                }
            }
            Locale locale = Locale.getDefault();
            Intrinsics3.m34266f(locale, "getDefault(...)");
            hashSet.add(m3191c(locale));
            return hashSet;
        } catch (Exception e10) {
            LOG.error("The error occurred while getting input languages", e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final List<String> m3190b() {
        return Collections4.m28627p("ko-KO", "ko", "zh-rCN", "zh-rTW", "zh-rHK", "zh", "ja");
    }

    /* JADX INFO: renamed from: c */
    public static final String m3191c(Locale locale) {
        String language = locale.getLanguage();
        Intrinsics3.m34266f(language, "getLanguage(...)");
        String lowerCase = Strings2.m9035X0(Strings2.m9035X0(language, CoreConstants.DASH_CHAR, null, 2, null), '_', null, 2, null).toLowerCase(locale);
        Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m3192d(Localization localization, String languageCode) {
        Intrinsics3.m34267g(localization, "<this>");
        Intrinsics3.m34267g(languageCode, "languageCode");
        return Strings2.m9018P(languageCode, "zh", false, 2, null);
    }
}
