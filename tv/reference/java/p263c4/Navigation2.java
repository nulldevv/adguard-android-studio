package p263c4;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.service.quicksettings.TileService;
import android.view.View;
import androidx.appcompat.C2165R;
import androidx.browser.customtabs.CustomTabColorSchemeParams;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p003A2.PendingIntentExtensions;
import p012B2.ColorExtensions;
import p016B6.InterfaceC0107a;
import p197V7.Strings2;
import p211X3.Snack;
import p362l2.C6501a;
import p362l2.C6507g;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p382n2.DeviceName;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: c4.f, reason: use source file name */
/* JADX INFO: compiled from: Navigation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJU\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J7\u0010(\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010'\u001a\u00020\u001c2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b(\u0010)JS\u0010*\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b*\u0010+J3\u0010,\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b,\u0010\u001fJ'\u0010.\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0011¢\u0006\u0004\b2\u00103R\u0014\u00106\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00105¨\u00067"}, m19802d2 = {"Lc4/f;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "packageName", "Lc4/d$c;", "fallback", "Lm6/E;", "e", "(Landroid/content/Context;Ljava/lang/String;Lc4/d$c;)V", "Ljava/lang/Class;", "activityClass", "Landroid/os/Bundle;", "bundle", "Landroid/content/Intent;", "intent", "Landroid/net/Uri;", "data", "", "flags", "b", "(Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;I)Landroid/content/Intent;", "url", "Landroid/view/View;", "rootView", "", "noHistory", "n", "(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;Z)V", "uri", "c", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "Landroid/app/Activity;", "from", "f", "(Landroid/app/Activity;)V", "clearTask", "h", "(Landroid/content/Context;Ljava/lang/Class;ZLandroid/os/Bundle;)V", "g", "(Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;I)V", "l", "Lc4/d;", "k", "(Landroid/content/Context;Ljava/lang/String;Lc4/d;)V", "a", "(Landroid/content/Intent;Landroid/content/Context;)Landroid/content/Intent;", DateTokenConverter.CONVERTER_KEY, "()Landroid/content/Intent;", "LF2/a;", "LF2/a;", "LOG", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Navigation2 {

    /* JADX INFO: renamed from: a */
    public static final Navigation2 f8517a = new Navigation2();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final AsyncLoggerDecorator LOG = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(Navigation2.class)));

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m10260i(Navigation2 navigation2, Context context, Class cls, Bundle bundle, Intent intent, Uri uri, int i9, int i10, Object obj) {
        navigation2.m10269g(context, cls, (i10 & 4) != 0 ? null : bundle, (i10 & 8) != 0 ? null : intent, (i10 & 16) != 0 ? null : uri, (i10 & 32) != 0 ? 131072 : i9);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m10261j(Navigation2 navigation2, Context context, Class cls, boolean z9, Bundle bundle, int i9, Object obj) {
        if ((i9 & 8) != 0) {
            bundle = null;
        }
        navigation2.m10270h(context, cls, z9, bundle);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m10262m(Navigation2 navigation2, Context context, String str, View view, boolean z9, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            view = null;
        }
        if ((i9 & 8) != 0) {
            z9 = false;
        }
        navigation2.m10272l(context, str, view, z9);
    }

    /* JADX INFO: renamed from: a */
    public final Intent m10263a(Intent intent, Context context) {
        Intrinsics.m19859f(intent, "<this>");
        Intrinsics.m19859f(context, "context");
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        return intent;
    }

    /* JADX INFO: renamed from: b */
    public final Intent m10264b(Context context, Class<?> activityClass, Bundle bundle, Intent intent, Uri data, int flags) {
        if (context == null) {
            return null;
        }
        if ((flags & 268435456) <= 0 && ((32768 & flags) > 0 || !(context instanceof Activity))) {
            flags |= 268435456;
        }
        Intent flags2 = new Intent(context, activityClass).setFlags(flags);
        if (bundle != null) {
            flags2.putExtras(bundle);
        }
        if (intent != null) {
            flags2.putExtras(intent);
        }
        if (data != null) {
            flags2.setData(data);
        }
        return flags2;
    }

    /* JADX INFO: renamed from: c */
    public final Intent m10265c(Context context, String uri) {
        return m10263a(new Intent("android.intent.action.VIEW", Uri.parse(uri)), context);
    }

    /* JADX INFO: renamed from: d */
    public final Intent m10266d() {
        if (DeviceName.INSTANCE.m21840b()) {
            Intent flags = new Intent().setComponent(new ComponentName("com.android.settings", "com.android.settings.Settings$ConnectedDeviceDashboardActivity")).setFlags(268435456);
            Intrinsics.m19856c(flags);
            return flags;
        }
        Intent flags2 = new Intent("android.settings.WIRELESS_SETTINGS").setFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        Intrinsics.m19856c(flags2);
        return flags2;
    }

    /* JADX INFO: renamed from: e */
    public final void m10267e(Context context, String packageName, MarketRedirectFallback.WebStore fallback) {
        String packageName2;
        Intent intentM10265c = m10265c(context, "https://play.google.com/store/apps/details?id=" + packageName);
        ComponentName componentNameResolveActivity = intentM10265c.resolveActivity(context.getPackageManager());
        if (componentNameResolveActivity != null && (packageName2 = componentNameResolveActivity.getPackageName()) != null && !Strings2.m7164P(packageName2, "com.android.tv.frameworkpackagestubs", false, 2, null)) {
            context.startActivity(intentM10265c);
            return;
        }
        InterfaceC0107a<Unit> interfaceC0107aM10258a = fallback.m10258a();
        if (interfaceC0107aM10258a != null) {
            interfaceC0107aM10258a.invoke();
        }
        LOG.error("No activity found to handle either market or web intent for packageName: " + packageName);
    }

    /* JADX INFO: renamed from: f */
    public final void m10268f(Activity from) {
        from.overridePendingTransition(C6501a.f16915a, C6501a.f16916b);
    }

    /* JADX INFO: renamed from: g */
    public final void m10269g(Context context, Class<?> activityClass, Bundle bundle, Intent intent, Uri data, int flags) {
        Intrinsics.m19859f(activityClass, "activityClass");
        if (context == null) {
            return;
        }
        try {
            if (AndroidVersion.f18740a.m21837j() && (context instanceof TileService)) {
                ((TileService) context).startActivityAndCollapse(PendingIntent.getActivity(context, 0, m10264b(context, activityClass, bundle, intent, data, flags), PendingIntentExtensions.m102a(134217728)));
            } else {
                context.startActivity(m10264b(context, activityClass, bundle, intent, data, flags));
            }
        } catch (Throwable th) {
            LOG.error("Failed to execute the 'startActivity' function during the processing of 'redirect to activity', activity: " + activityClass, th);
        }
        if (context instanceof Activity) {
            m10268f((Activity) context);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m10270h(Context context, Class<?> activityClass, boolean clearTask, Bundle bundle) {
        Intrinsics.m19859f(activityClass, "activityClass");
        m10260i(this, context, activityClass, bundle, null, null, clearTask ? 32768 : 131072, 24, null);
    }

    /* JADX INFO: renamed from: k */
    public final void m10271k(Context context, String packageName, MarketRedirectFallback fallback) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(packageName, "packageName");
        Intrinsics.m19859f(fallback, "fallback");
        Intent intentM10265c = m10265c(context, "market://details?id=" + packageName);
        try {
            if (intentM10265c.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intentM10265c);
                return;
            }
        } catch (Throwable th) {
            LOG.error("Failed to start market activity for packageName: " + packageName, th);
        }
        try {
            if (fallback instanceof MarketRedirectFallback.WebStore) {
                m10267e(context, packageName, (MarketRedirectFallback.WebStore) fallback);
            } else if (fallback instanceof MarketRedirectFallback.Direct) {
                ((MarketRedirectFallback.Direct) fallback).m10257a().invoke();
            } else if (fallback instanceof MarketRedirectFallback.CustomTab) {
                m10272l(context, ((MarketRedirectFallback.CustomTab) fallback).getUrl(), ((MarketRedirectFallback.CustomTab) fallback).getRootView(), ((MarketRedirectFallback.CustomTab) fallback).getNoHistory());
            }
        } catch (Throwable th2) {
            LOG.error("Failed to execute fallback for 'redirect to market', packageName: " + packageName, th2);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m10272l(Context from, String url, View rootView, boolean noHistory) {
        Intrinsics.m19859f(from, "from");
        Intrinsics.m19859f(url, "url");
        m10273n(from, url, rootView, noHistory);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public final void m10273n(Context context, String url, View rootView, boolean noHistory) {
        try {
            Uri uri = Uri.parse(url);
            CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
            CustomTabColorSchemeParams customTabColorSchemeParamsBuild = new CustomTabColorSchemeParams.Builder().setToolbarColor(ColorExtensions.m275a(context, C2165R.attr.colorPrimaryDark)).build();
            Intrinsics.m19858e(customTabColorSchemeParamsBuild, "build(...)");
            CustomTabsIntent customTabsIntentBuild = builder.setDefaultColorSchemeParams(customTabColorSchemeParamsBuild).build();
            Intrinsics.m19858e(customTabsIntentBuild, "with(...)");
            customTabsIntentBuild.intent.addFlags(!(context instanceof Activity) ? 268435456 : AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
            if (noHistory) {
                customTabsIntentBuild.intent.addFlags(BasicMeasure.EXACTLY);
            }
            customTabsIntentBuild.launchUrl(context, uri);
        } catch (Exception e9) {
            LOG.error("Error while launching an URL: " + url, e9);
            if (rootView != null) {
                ((Snack) ((Snack) new Snack(rootView).m7525q(C6507g.f17100b)).m7518i(-1)).m7528t();
            }
        }
    }
}
