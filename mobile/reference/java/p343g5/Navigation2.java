package p343g5;

import android.app.Activity;
import android.app.PendingIntent;
import android.app.role.RoleManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.service.quicksettings.TileService;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.appcompat.C2886R;
import androidx.browser.customtabs.CustomTabColorSchemeParams;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.core.app.ActivityCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.fragment.app.Fragment;
import androidx.p561activity.ComponentActivity;
import androidx.p561activity.result.ActivityResultLauncher;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p139N8.Strings2;
import p266a5.Snack;
import p323e7.Tuples;
import p323e7.Unit;
import p363i3.C8494a;
import p363i3.C8501h;
import p385k3.AndroidVersion;
import p385k3.DeviceName;
import p488t7.InterfaceC10177a;
import p528x3.PendingIntentExtensions;
import p538y3.ColorExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: g5.k, reason: use source file name */
/* JADX INFO: compiled from: Navigation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJU\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&JG\u0010+\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\f\b\u0001\u0010(\u001a\u00020'\"\u00020\u00152\b\b\u0001\u0010)\u001a\u00020\u00152\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b+\u0010,J)\u00100\u001a\u00020\n2\u0006\u0010.\u001a\u00020-2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010/\u001a\u00020\u0015¢\u0006\u0004\b0\u00101JS\u00102\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b2\u00103J3\u00104\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b4\u0010\u001fJ\u0015\u00105\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b5\u00106J'\u00108\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u000207¢\u0006\u0004\b8\u00109J\u0019\u0010:\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b:\u0010;J\u001d\u0010<\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b<\u0010=J#\u0010@\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0>¢\u0006\u0004\b@\u0010AJ3\u0010C\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0>2\u000e\b\u0002\u0010B\u001a\b\u0012\u0004\u0012\u00020\n0>¢\u0006\u0004\bC\u0010DJ3\u0010E\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0>2\u000e\b\u0002\u0010B\u001a\b\u0012\u0004\u0012\u00020\n0>¢\u0006\u0004\bE\u0010DJ3\u0010F\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0>2\u000e\b\u0002\u0010B\u001a\b\u0012\u0004\u0012\u00020\n0>¢\u0006\u0004\bF\u0010DJ#\u0010G\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0>¢\u0006\u0004\bG\u0010AJO\u0010K\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042*\u0010J\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060I0H\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060I2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0>¢\u0006\u0004\bK\u0010LJ#\u0010M\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0>¢\u0006\u0004\bM\u0010AJ\r\u0010N\u001a\u00020\u0011¢\u0006\u0004\bN\u0010OJ#\u0010P\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0>¢\u0006\u0004\bP\u0010AJ3\u0010U\u001a\u00020\n2\u0006\u0010R\u001a\u00020Q2\u000e\u0010T\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010S2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0>¢\u0006\u0004\bU\u0010VJ#\u0010W\u001a\u00020\n2\u0006\u0010R\u001a\u00020#2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0>¢\u0006\u0004\bW\u0010XJ\u0015\u0010Y\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\bY\u0010ZR\u0014\u0010]\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\\¨\u0006^"}, m34209d2 = {"Lg5/k;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "packageName", "Lg5/d$c;", "fallback", "Le7/E;", "f", "(Landroid/content/Context;Ljava/lang/String;Lg5/d$c;)V", "Ljava/lang/Class;", "activityClass", "Landroid/os/Bundle;", "bundle", "Landroid/content/Intent;", "intent", "Landroid/net/Uri;", "data", "", "flags", "b", "(Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;I)Landroid/content/Intent;", "url", "Landroid/view/View;", "rootView", "", "noHistory", "G", "(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;Z)V", "uri", DateTokenConverter.CONVERTER_KEY, "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "Landroid/app/Activity;", "from", "v", "(Landroid/app/Activity;)V", "", "intermediateWaypoints", "destination", "args", "A", "(Landroid/content/Context;Ljava/lang/Class;[IILandroid/os/Bundle;)V", "Landroidx/fragment/app/Fragment;", "fragment", "requestCode", "y", "(Landroidx/fragment/app/Fragment;Ljava/lang/Class;I)V", "w", "(Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;I)V", "E", "z", "(Landroid/content/Context;)V", "Lg5/d;", "C", "(Landroid/content/Context;Ljava/lang/String;Lg5/d;)V", "a", "(Landroid/content/Intent;Landroid/content/Context;)Landroid/content/Intent;", "r", "(Landroid/content/Context;Ljava/lang/String;)V", "Lkotlin/Function0;", "fallbackBehavior", "q", "(Landroid/content/Context;Lt7/a;)V", "defaultBehavior", "s", "(Landroid/content/Context;Lt7/a;Lt7/a;)V", "h", "m", "p", "", "Le7/n;", "extras", "o", "(Landroid/content/Context;[Le7/n;Lt7/a;)V", "u", "e", "()Landroid/content/Intent;", "j", "Landroidx/activity/ComponentActivity;", "activity", "Landroidx/activity/result/ActivityResultLauncher;", "backgroundResultLauncher", "k", "(Landroidx/activity/ComponentActivity;Landroidx/activity/result/ActivityResultLauncher;Lt7/a;)V", "l", "(Landroid/app/Activity;Lt7/a;)V", "g", "(Landroid/content/Context;)Z", "LC3/a;", "LC3/a;", "LOG", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Navigation2 {

    /* JADX INFO: renamed from: a */
    public static final Navigation2 f32346a = new Navigation2();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final AsyncLoggerDecorator LOG = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(Navigation2.class)));

    /* JADX INFO: renamed from: g5.k$a */
    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f32348e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* JADX INFO: renamed from: g5.k$b */
    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Activity f32349e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Intent f32350i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Activity activity, Intent intent) {
            super(0);
            this.f32349e = activity;
            this.f32350i = intent;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f32349e.startActivity(this.f32350i);
        }
    }

    /* JADX INFO: renamed from: g5.k$c */
    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final c f32351e = new c();

        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* JADX INFO: renamed from: g5.k$d */
    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final d f32352e = new d();

        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m29025B(Navigation2 navigation2, Context context, Class cls, int[] iArr, int i10, Bundle bundle, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            bundle = null;
        }
        navigation2.m29033A(context, cls, iArr, i10, bundle);
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m29026D(Navigation2 navigation2, Context context, String str, MarketRedirectFallback marketRedirectFallback, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            marketRedirectFallback = new MarketRedirectFallback.WebStore(null, 1, null);
        }
        navigation2.m29034C(context, str, marketRedirectFallback);
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ void m29027F(Navigation2 navigation2, Context context, String str, View view, boolean z9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            view = null;
        }
        if ((i10 & 8) != 0) {
            z9 = false;
        }
        navigation2.m29035E(context, str, view, z9);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Intent m29028c(Navigation2 navigation2, Context context, Class cls, Bundle bundle, Intent intent, Uri uri, int i10, int i11, Object obj) {
        return navigation2.m29038b(context, cls, (i11 & 4) != 0 ? null : bundle, (i11 & 8) != 0 ? null : intent, (i11 & 16) != 0 ? null : uri, (i11 & 32) != 0 ? 131072 : i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m29029i(Navigation2 navigation2, Context context, InterfaceC10177a interfaceC10177a, InterfaceC10177a interfaceC10177a2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            interfaceC10177a2 = a.f32348e;
        }
        navigation2.m29043h(context, interfaceC10177a, interfaceC10177a2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m29030n(Navigation2 navigation2, Context context, InterfaceC10177a interfaceC10177a, InterfaceC10177a interfaceC10177a2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            interfaceC10177a2 = c.f32351e;
        }
        navigation2.m29047m(context, interfaceC10177a, interfaceC10177a2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m29031t(Navigation2 navigation2, Context context, InterfaceC10177a interfaceC10177a, InterfaceC10177a interfaceC10177a2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            interfaceC10177a2 = d.f32352e;
        }
        navigation2.m29052s(context, interfaceC10177a, interfaceC10177a2);
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m29032x(Navigation2 navigation2, Context context, Class cls, Bundle bundle, Intent intent, Uri uri, int i10, int i11, Object obj) {
        navigation2.m29055w(context, cls, (i11 & 4) != 0 ? null : bundle, (i11 & 8) != 0 ? null : intent, (i11 & 16) != 0 ? null : uri, (i11 & 32) != 0 ? 131072 : i10);
    }

    /* JADX INFO: renamed from: A */
    public final void m29033A(Context context, Class<?> activityClass, @IdRes int[] intermediateWaypoints, @IdRes int destination, Bundle args) {
        Intrinsics3.m34267g(activityClass, "activityClass");
        Intrinsics3.m34267g(intermediateWaypoints, "intermediateWaypoints");
        if (args == null) {
            args = new Bundle();
        }
        Bundle bundle = args;
        bundle.putIntArray("intermediate way points", intermediateWaypoints);
        bundle.putInt("destination extra", destination);
        m29032x(this, context, activityClass, bundle, null, null, 0, 48, null);
    }

    /* JADX INFO: renamed from: C */
    public final void m29034C(Context context, String packageName, MarketRedirectFallback fallback) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(packageName, "packageName");
        Intrinsics3.m34267g(fallback, "fallback");
        Intent intentM29039d = m29039d(context, "market://details?id=" + packageName);
        try {
            if (intentM29039d.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intentM29039d);
                return;
            }
        } catch (Throwable th) {
            LOG.error("Failed to start market activity for packageName: " + packageName, th);
        }
        try {
            if (fallback instanceof MarketRedirectFallback.WebStore) {
                m29041f(context, packageName, (MarketRedirectFallback.WebStore) fallback);
            } else if (fallback instanceof MarketRedirectFallback.Direct) {
                ((MarketRedirectFallback.Direct) fallback).m29017a().invoke();
            } else if (fallback instanceof MarketRedirectFallback.CustomTab) {
                m29035E(context, ((MarketRedirectFallback.CustomTab) fallback).getUrl(), ((MarketRedirectFallback.CustomTab) fallback).getRootView(), ((MarketRedirectFallback.CustomTab) fallback).getNoHistory());
            }
        } catch (Throwable th2) {
            LOG.error("Failed to execute fallback for 'redirect to market', packageName: " + packageName, th2);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m29035E(Context from, String url, View rootView, boolean noHistory) {
        Intrinsics3.m34267g(from, "from");
        Intrinsics3.m34267g(url, "url");
        m29036G(from, url, rootView, noHistory);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: G */
    public final void m29036G(Context context, String url, View rootView, boolean noHistory) {
        try {
            Uri uri = Uri.parse(url);
            CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
            CustomTabColorSchemeParams customTabColorSchemeParamsBuild = new CustomTabColorSchemeParams.Builder().setToolbarColor(ColorExtensions.m40365a(context, C2886R.attr.colorPrimaryDark)).build();
            Intrinsics3.m34266f(customTabColorSchemeParamsBuild, "build(...)");
            CustomTabsIntent customTabsIntentBuild = builder.setDefaultColorSchemeParams(customTabColorSchemeParamsBuild).build();
            Intrinsics3.m34266f(customTabsIntentBuild, "with(...)");
            customTabsIntentBuild.intent.addFlags(!(context instanceof Activity) ? 268435456 : AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
            if (noHistory) {
                customTabsIntentBuild.intent.addFlags(BasicMeasure.EXACTLY);
            }
            customTabsIntentBuild.launchUrl(context, uri);
        } catch (Exception e10) {
            LOG.error("Error while launching an URL: " + url, e10);
            if (rootView != null) {
                ((Snack) ((Snack) new Snack(rootView).m14362r(C8501h.f33304d)).m14356k(-1)).m14369y();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final Intent m29037a(Intent intent, Context context) {
        Intrinsics3.m34267g(intent, "<this>");
        Intrinsics3.m34267g(context, "context");
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        return intent;
    }

    /* JADX INFO: renamed from: b */
    public final Intent m29038b(Context context, Class<?> activityClass, Bundle bundle, Intent intent, Uri data, int flags) {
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

    /* JADX INFO: renamed from: d */
    public final Intent m29039d(Context context, String uri) {
        return m29037a(new Intent("android.intent.action.VIEW", Uri.parse(uri)), context);
    }

    /* JADX INFO: renamed from: e */
    public final Intent m29040e() {
        if (DeviceName.INSTANCE.m33756b()) {
            Intent flags = new Intent().setComponent(new ComponentName("com.android.settings", "com.android.settings.Settings$ConnectedDeviceDashboardActivity")).setFlags(268435456);
            Intrinsics3.m34264d(flags);
            return flags;
        }
        Intent flags2 = new Intent("android.settings.WIRELESS_SETTINGS").setFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        Intrinsics3.m34264d(flags2);
        return flags2;
    }

    /* JADX INFO: renamed from: f */
    public final void m29041f(Context context, String packageName, MarketRedirectFallback.WebStore fallback) {
        String packageName2;
        Intent intentM29039d = m29039d(context, "https://play.google.com/store/apps/details?id=" + packageName);
        ComponentName componentNameResolveActivity = intentM29039d.resolveActivity(context.getPackageManager());
        if (componentNameResolveActivity != null && (packageName2 = componentNameResolveActivity.getPackageName()) != null && !Strings2.m9018P(packageName2, "com.android.tv.frameworkpackagestubs", false, 2, null)) {
            context.startActivity(intentM29039d);
            return;
        }
        InterfaceC10177a<Unit> interfaceC10177aM29018a = fallback.m29018a();
        if (interfaceC10177aM29018a != null) {
            interfaceC10177aM29018a.invoke();
        }
        LOG.error("No activity found to handle either market or web intent for packageName: " + packageName);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m29042g(Context context) {
        ActivityInfo activityInfo;
        Intrinsics3.m34267g(context, "context");
        ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://")), 65536);
        return Intrinsics3.m34262b((resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) ? null : activityInfo.packageName, context.getPackageName());
    }

    /* JADX INFO: renamed from: h */
    public final void m29043h(Context context, InterfaceC10177a<Unit> fallbackBehavior, InterfaceC10177a<Unit> defaultBehavior) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(fallbackBehavior, "fallbackBehavior");
        Intrinsics3.m34267g(defaultBehavior, "defaultBehavior");
        String packageName = context.getPackageName();
        try {
            Intent intentAddFlags = new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM", Uri.parse("package:" + packageName)).addFlags(268435456);
            Intrinsics3.m34266f(intentAddFlags, "addFlags(...)");
            context.startActivity(intentAddFlags);
            defaultBehavior.invoke();
        } catch (ActivityNotFoundException e10) {
            LOG.warn("No Activity found for ACTION_REQUEST_SCHEDULE_EXACT_ALARM for package:" + packageName, e10);
            fallbackBehavior.invoke();
        } catch (Throwable th) {
            LOG.error("Failed to execute the 'startActivity' function during the processing of 'open alarm settings'", th);
            fallbackBehavior.invoke();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m29044j(Context context, InterfaceC10177a<Unit> fallbackBehavior) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(fallbackBehavior, "fallbackBehavior");
        Intent flags = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", Uri.parse("package:" + context.getPackageName())).setFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        Intrinsics3.m34266f(flags, "setFlags(...)");
        try {
            context.startActivity(flags);
        } catch (Throwable th) {
            LOG.error("Failed to execute the 'startActivity' function during the processing of 'open battery optimization settings'", th);
            fallbackBehavior.invoke();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m29045k(ComponentActivity activity, ActivityResultLauncher<Intent> backgroundResultLauncher, InterfaceC10177a<Unit> fallbackBehavior) {
        Unit unit;
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(fallbackBehavior, "fallbackBehavior");
        try {
            Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", Uri.parse("package:" + activity.getPackageName()));
            if (backgroundResultLauncher != null) {
                backgroundResultLauncher.launch(intent);
                unit = Unit.f31232a;
            } else {
                unit = null;
            }
            if (unit == null) {
                fallbackBehavior.invoke();
            }
        } catch (Throwable unused) {
            fallbackBehavior.invoke();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m29046l(Activity activity, InterfaceC10177a<Unit> fallbackBehavior) {
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(fallbackBehavior, "fallbackBehavior");
        try {
            Intent intent = new Intent("android.settings.MANAGE_DEFAULT_APPS_SETTINGS");
            intent.addFlags(268435456);
            b bVar = new b(activity, intent);
            if (!AndroidVersion.f36465a.m33748e()) {
                bVar.invoke();
                return;
            }
            Object systemService = activity.getSystemService("role");
            RoleManager roleManagerM29021a = C8317f.m29020a(systemService) ? C8318g.m29021a(systemService) : null;
            if (roleManagerM29021a != null) {
                if (!roleManagerM29021a.isRoleAvailable("android.app.role.BROWSER") || roleManagerM29021a.isRoleHeld("android.app.role.BROWSER")) {
                    roleManagerM29021a = null;
                }
                if (roleManagerM29021a != null) {
                    ActivityCompat.startActivityForResult(activity, roleManagerM29021a.createRequestRoleIntent("android.app.role.BROWSER"), 69, null);
                    return;
                }
            }
            bVar.invoke();
        } catch (Throwable th) {
            LOG.error("Failed to execute the 'startActivity' function during the processing of 'open default browser dialog'", th);
            fallbackBehavior.invoke();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m29047m(Context context, InterfaceC10177a<Unit> fallbackBehavior, InterfaceC10177a<Unit> defaultBehavior) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(fallbackBehavior, "fallbackBehavior");
        Intrinsics3.m34267g(defaultBehavior, "defaultBehavior");
        try {
            Intent intentAddFlags = new Intent("android.settings.USAGE_ACCESS_SETTINGS").addFlags(268435456);
            Intrinsics3.m34266f(intentAddFlags, "addFlags(...)");
            context.startActivity(intentAddFlags);
            defaultBehavior.invoke();
        } catch (ActivityNotFoundException e10) {
            LOG.warn("No Activity found for ACTION_USAGE_ACCESS_SETTINGS", e10);
            fallbackBehavior.invoke();
        } catch (Throwable th) {
            LOG.error("Failed to execute the 'startActivity' function during the processing of 'open general usage access settings'", th);
            fallbackBehavior.invoke();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m29048o(Context context, Tuples<String, String>[] extras, InterfaceC10177a<Unit> fallbackBehavior) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(extras, "extras");
        Intrinsics3.m34267g(fallbackBehavior, "fallbackBehavior");
        try {
            Intent intentPutExtra = new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
            Intrinsics3.m34266f(intentPutExtra, "putExtra(...)");
            for (Tuples<String, String> tuples : extras) {
                intentPutExtra.putExtra(tuples.m27664a(), tuples.m27665b());
            }
            if (intentPutExtra.resolveActivity(context.getPackageManager()) == null) {
                LOG.debug("No activity found for ACTION_APP_NOTIFICATION_SETTINGS. Opening ACTION_SETTINGS");
                m29050q(context, fallbackBehavior);
            } else {
                intentPutExtra.setFlags(268435456);
                context.startActivity(intentPutExtra);
            }
        } catch (ActivityNotFoundException unused) {
            LOG.warn("No Activity found for ACTION_APP_NOTIFICATION_SETTINGS");
            fallbackBehavior.invoke();
        } catch (Throwable th) {
            LOG.error("Failed to execute the 'startActivity' function during the processing of 'open notifications settings'", th);
            fallbackBehavior.invoke();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m29049p(Context context, InterfaceC10177a<Unit> fallbackBehavior) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(fallbackBehavior, "fallbackBehavior");
        try {
            Intent intent = new Intent("android.settings.SECURITY_SETTINGS");
            if (intent.resolveActivity(context.getPackageManager()) == null) {
                LOG.debug("No activity found for ACTION_SECURITY_SETTINGS. Opening ACTION_SETTINGS");
                m29050q(context, fallbackBehavior);
            } else {
                intent.setFlags(268435456);
                context.startActivity(intent);
            }
        } catch (ActivityNotFoundException unused) {
            LOG.warn("No Activity found for ACTION_SECURITY_SETTINGS");
            fallbackBehavior.invoke();
        } catch (Throwable th) {
            LOG.error("Failed to execute the 'startActivity' function during the processing of 'open security settings'", th);
            fallbackBehavior.invoke();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m29050q(Context context, InterfaceC10177a<Unit> fallbackBehavior) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(fallbackBehavior, "fallbackBehavior");
        try {
            Intent intent = new Intent("android.settings.SETTINGS");
            intent.setFlags(268435456);
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            LOG.warn("No Activity found for ACTION_SETTINGS");
            fallbackBehavior.invoke();
        } catch (Throwable th) {
            LOG.error("Failed to execute the 'startActivity' function during the processing of 'open settings'", th);
            fallbackBehavior.invoke();
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m29051r(Context from, String url) {
        Intrinsics3.m34267g(from, "from");
        Intrinsics3.m34267g(url, "url");
        try {
            Intent intentAddFlags = new Intent("android.intent.action.VIEW").setData(Uri.parse(url)).addFlags(268435456);
            Intrinsics3.m34266f(intentAddFlags, "addFlags(...)");
            from.startActivity(intentAddFlags);
        } catch (ActivityNotFoundException unused) {
            LOG.warn("Tried to open an url, but it seems like there is no application to open the url, url: " + url);
        } catch (Throwable th) {
            LOG.error("Failed to execute the 'startActivity' function during the processing of 'open url', url: " + url, th);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m29052s(Context context, InterfaceC10177a<Unit> fallbackBehavior, InterfaceC10177a<Unit> defaultBehavior) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(fallbackBehavior, "fallbackBehavior");
        Intrinsics3.m34267g(defaultBehavior, "defaultBehavior");
        String packageName = context.getPackageName();
        try {
            Intent intentAddFlags = new Intent("android.settings.USAGE_ACCESS_SETTINGS").addFlags(268435456);
            Intrinsics3.m34266f(intentAddFlags, "addFlags(...)");
            intentAddFlags.setData(Uri.parse("package:" + packageName));
            context.startActivity(intentAddFlags);
            defaultBehavior.invoke();
        } catch (ActivityNotFoundException e10) {
            LOG.warn("No Activity found for ACTION_USAGE_ACCESS_SETTINGS for package:" + packageName, e10);
            m29030n(this, context, fallbackBehavior, null, 4, null);
        } catch (Throwable th) {
            LOG.error("Failed to execute the 'startActivity' function during the processing of 'open AdGuard usage access settings'", th);
            fallbackBehavior.invoke();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m29053u(Context context, InterfaceC10177a<Unit> fallbackBehavior) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(fallbackBehavior, "fallbackBehavior");
        try {
            context.startActivity(m29040e());
        } catch (ActivityNotFoundException unused) {
            LOG.warn("No Activity found for ACTION_WIRELESS_SETTINGS");
            fallbackBehavior.invoke();
        } catch (Throwable th) {
            LOG.error("Failed to execute the 'startActivity' function during the processing of 'open wireless settings'", th);
            fallbackBehavior.invoke();
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m29054v(Activity from) {
        from.overridePendingTransition(C8494a.f33054a, C8494a.f33055b);
    }

    /* JADX INFO: renamed from: w */
    public final void m29055w(Context context, Class<?> activityClass, Bundle bundle, Intent intent, Uri data, int flags) {
        Intrinsics3.m34267g(activityClass, "activityClass");
        if (context == null) {
            return;
        }
        try {
            if (AndroidVersion.f36465a.m33753j() && (context instanceof TileService)) {
                ((TileService) context).startActivityAndCollapse(PendingIntent.getActivity(context, 0, m29038b(context, activityClass, bundle, intent, data, flags), PendingIntentExtensions.m39833a(134217728)));
            } else {
                context.startActivity(m29038b(context, activityClass, bundle, intent, data, flags));
            }
        } catch (Throwable th) {
            LOG.error("Failed to execute the 'startActivity' function during the processing of 'redirect to activity', activity: " + activityClass, th);
        }
        if (context instanceof Activity) {
            m29054v((Activity) context);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m29056y(Fragment fragment, Class<?> activityClass, int requestCode) {
        Intrinsics3.m34267g(fragment, "fragment");
        Intrinsics3.m34267g(activityClass, "activityClass");
        Context context = fragment.getContext();
        if (context == null) {
            return;
        }
        try {
            Intent intentM29028c = m29028c(this, context, activityClass, null, null, null, 0, 60, null);
            if (intentM29028c == null) {
                return;
            } else {
                fragment.startActivityForResult(intentM29028c, requestCode);
            }
        } catch (Throwable th) {
            LOG.error("Failed to execute the 'startActivityForResult' function during the processing of 'redirect to activity for result', activity: " + activityClass, th);
        }
        if (context instanceof Activity) {
            m29054v((Activity) context);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m29057z(Context context) {
        Intrinsics3.m34267g(context, "context");
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setData(Uri.parse("package:" + context.getPackageName()));
        f32346a.m29037a(intent, context);
        try {
            context.startActivity(intent);
        } catch (Throwable th) {
            LOG.error("Failed to execute the 'startActivity' function during the processing of 'redirect to application settings'", th);
        }
    }
}
