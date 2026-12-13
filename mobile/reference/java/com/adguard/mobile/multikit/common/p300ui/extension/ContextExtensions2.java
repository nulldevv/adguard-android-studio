package com.adguard.mobile.multikit.common.p300ui.extension;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.AttrRes;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.android.material.color.DynamicColors;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.AsyncLoggerDecorator;
import p139N8.Strings2;
import p323e7.Result2;
import p323e7.Result3;
import p334f7.Collections4;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.e, reason: use source file name */
/* JADX INFO: compiled from: ContextExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u000f\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\u000f\u0010\t\"\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012\"\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012¨\u0006\u0015"}, m34209d2 = {"Landroid/content/Context;", "Landroid/view/View;", "view", "Le7/E;", "b", "(Landroid/content/Context;Landroid/view/View;)V", DateTokenConverter.CONVERTER_KEY, "", "c", "(Landroid/content/Context;)Z", "originalContext", "", "overlayThemeId", "e", "(Landroid/content/Context;Landroid/content/Context;I)Landroid/content/Context;", "a", "", "", "Ljava/util/List;", "KNOWN_TV_BRANDS", "TV_PACKAGES", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ContextExtensions2 {

    /* JADX INFO: renamed from: a */
    public static final List<String> f25261a = Collections4.m28627p("ugoos", "x96", "beelink", "mecool", "h96", "tanix", "minix", "himedia");

    /* JADX INFO: renamed from: b */
    public static final List<String> f25262b = Collections4.m28627p("com.google.android.tv", "com.android.tv.settings");

    /* JADX INFO: renamed from: a */
    public static final boolean m23981a(Context context) {
        Intrinsics3.m34267g(context, "<this>");
        Configuration configuration = context.getResources().getConfiguration();
        return configuration.screenHeightDp * 2 < configuration.screenWidthDp;
    }

    /* JADX INFO: renamed from: b */
    public static final void m23982b(Context context, View view) {
        Intrinsics3.m34267g(context, "<this>");
        Intrinsics3.m34267g(view, "view");
        AsyncLoggerDecorator asyncLoggerDecoratorM23975a = Commons.m23975a();
        try {
            Object systemService = context.getSystemService("input_method");
            if (systemService != null) {
                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
            }
        } catch (Throwable th) {
            asyncLoggerDecoratorM23975a.error("The error occurred while hide a soft keyboard", th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX INFO: renamed from: c */
    public static final boolean m23983c(Context context) {
        String lowerCase;
        boolean z9;
        Object objM27668a;
        boolean z10;
        Intrinsics3.m34267g(context, "<this>");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        PackageManager packageManager = context.getPackageManager();
        String str = Build.MANUFACTURER;
        String str2 = "";
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = "";
            }
        } else {
            lowerCase = "";
        }
        String str3 = Build.MODEL;
        if (str3 != null) {
            String lowerCase2 = str3.toLowerCase(Locale.ROOT);
            Intrinsics3.m34266f(lowerCase2, "toLowerCase(...)");
            if (lowerCase2 != null) {
                str2 = lowerCase2;
            }
        }
        List<String> list = f25261a;
        if ((list instanceof Collection) && list.isEmpty()) {
            z9 = false;
        } else {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    String str4 = (String) it.next();
                    if (Strings2.m9018P(lowerCase, str4, false, 2, null) || Strings2.m9018P(str2, str4, false, 2, null)) {
                        z9 = true;
                    }
                } else {
                    z9 = false;
                }
            }
        }
        boolean zHasSystemFeature = packageManager.hasSystemFeature("android.software.leanback");
        boolean zHasSystemFeature2 = packageManager.hasSystemFeature("android.hardware.input.dpad");
        boolean zHasSystemFeature3 = packageManager.hasSystemFeature("android.hardware.touchscreen");
        List<String> list2 = f25262b;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = false;
                    break;
                }
                String str5 = (String) it2.next();
                try {
                    Result2.Companion companion = Result2.INSTANCE;
                    objM27668a = Result2.m27668a(packageManager.getPackageInfo(str5, 0));
                } catch (Throwable th) {
                    Result2.Companion companion2 = Result2.INSTANCE;
                    objM27668a = Result2.m27668a(Result3.m27672a(th));
                }
                if (Result2.m27671d(objM27668a)) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        Object systemService = context.getSystemService("uimode");
        UiModeManager uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
        boolean z11 = uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
        if (z9 || zHasSystemFeature) {
            return true;
        }
        return (zHasSystemFeature2 && !zHasSystemFeature3) || z10 || z11;
    }

    /* JADX INFO: renamed from: d */
    public static final void m23984d(Context context, View view) {
        Intrinsics3.m34267g(context, "<this>");
        Intrinsics3.m34267g(view, "view");
        AsyncLoggerDecorator asyncLoggerDecoratorM23975a = Commons.m23975a();
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(view, 1);
            }
        } catch (Throwable th) {
            asyncLoggerDecoratorM23975a.error("The error occurred while show a soft keyboard", th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final Context m23985e(Context context, Context originalContext, @AttrRes int i10) {
        Intrinsics3.m34267g(context, "<this>");
        Intrinsics3.m34267g(originalContext, "originalContext");
        if (!DynamicColors.isDynamicColorAvailable()) {
            return context;
        }
        Integer numValueOf = Integer.valueOf(ResourceExtensions.m40382a(originalContext, i10));
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return context;
        }
        Context contextWrapContextIfAvailable = DynamicColors.wrapContextIfAvailable(context, numValueOf.intValue());
        Intrinsics3.m34266f(contextWrapContextIfAvailable, "wrapContextIfAvailable(...)");
        return contextWrapContextIfAvailable;
    }
}
