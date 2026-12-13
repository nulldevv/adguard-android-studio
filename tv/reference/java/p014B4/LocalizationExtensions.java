package p014B4;

import android.content.Context;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p386n6.Collections5;
import p386n6.MutableCollections;
import p509F2.Logger2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B4.g, reason: use source file name */
/* JADX INFO: compiled from: LocalizationExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\u001a'\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\"\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m19802d2 = {"LB4/f;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LF2/n;", "LOG", "", "", "a", "(LB4/f;Landroid/content/Context;LF2/n;)Ljava/util/Collection;", "Ljava/util/Locale;", "locale", "c", "(Ljava/util/Locale;)Ljava/lang/String;", "", "b", "()Ljava/util/List;", "asianLocales", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class LocalizationExtensions {
    /* JADX INFO: renamed from: a */
    public static final Collection<String> m371a(Localization localization, Context context, Logger2 LOG) {
        Intrinsics.m19859f(localization, "<this>");
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(LOG, "LOG");
        LOG.info("Request 'get all input languages' received");
        HashSet hashSet = new HashSet();
        try {
            Object systemService = context.getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager == null) {
                return Collections5.m22325m();
            }
            List<InputMethodInfo> enabledInputMethodList = inputMethodManager.getEnabledInputMethodList();
            Intrinsics.m19858e(enabledInputMethodList, "getEnabledInputMethodList(...)");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = enabledInputMethodList.iterator();
            while (it.hasNext()) {
                List<InputMethodSubtype> enabledInputMethodSubtypeList = inputMethodManager.getEnabledInputMethodSubtypeList((InputMethodInfo) it.next(), true);
                Intrinsics.m19858e(enabledInputMethodSubtypeList, "getEnabledInputMethodSubtypeList(...)");
                MutableCollections.m22341C(arrayList, enabledInputMethodSubtypeList);
            }
            ArrayList<InputMethodSubtype> arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (Intrinsics.m19854a("keyboard", ((InputMethodSubtype) obj).getMode())) {
                    arrayList2.add(obj);
                }
            }
            LOG.debug("Input subtypes size: " + arrayList2.size());
            for (InputMethodSubtype inputMethodSubtype : arrayList2) {
                String languageTag = inputMethodSubtype.getLanguageTag();
                Intrinsics.m19858e(languageTag, "getLanguageTag(...)");
                LOG.debug("Input subtype: mode=" + inputMethodSubtype.getMode() + ", locale=" + languageTag);
                String strM373c = m373c(new Locale(languageTag));
                if (!StringsJVM.m7143y(strM373c)) {
                    hashSet.add(strM373c);
                }
            }
            Locale locale = Locale.getDefault();
            Intrinsics.m19858e(locale, "getDefault(...)");
            hashSet.add(m373c(locale));
            return hashSet;
        } catch (Exception e9) {
            LOG.error("The error occurred while getting input languages", e9);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final List<String> m372b() {
        return Collections5.m22328p("ko-KO", "ko", "zh-rCN", "zh-rTW", "zh-rHK", "zh", "ja");
    }

    /* JADX INFO: renamed from: c */
    public static final String m373c(Locale locale) {
        String language = locale.getLanguage();
        Intrinsics.m19858e(language, "getLanguage(...)");
        String lowerCase = Strings2.m7181X0(Strings2.m7181X0(language, CoreConstants.DASH_CHAR, null, 2, null), '_', null, 2, null).toLowerCase(locale);
        Intrinsics.m19858e(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
