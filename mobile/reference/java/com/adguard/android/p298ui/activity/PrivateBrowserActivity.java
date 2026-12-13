package com.adguard.android.p298ui.activity;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.core.os.Bundle2;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.p561activity.ComponentActivity;
import androidx.p561activity.OnBackPressedCallback;
import androidx.p561activity.OnBackPressedDispatcher;
import androidx.p561activity.OnBackPressedDispatcher4;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelLazy;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p298ui.activity.PrivateBrowserActivity;
import com.adguard.android.p298ui.viewmodel.browser.BrowserNavigationStrategy;
import com.adguard.android.p298ui.viewmodel.browser.BrowserViewModel;
import com.adguard.android.storage.Theme;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import com.google.android.material.color.DynamicColors;
import com.google.android.material.color.DynamicColorsOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p023C2.SymbioticConfiguration;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.OptionalHolder;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p094J3.EventRefPage;
import p126M5.TelemetryViewModel;
import p195T4.SymbioticActivity;
import p255Z4.NavigationFragment;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p315e.C7997m;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples3;
import p323e7.Unit;
import p329f2.BrowserHomeFragment;
import p329f2.BrowserSplashFragment;
import p329f2.CreateShortcutsFragment;
import p329f2.OpenedTabsFragment;
import p329f2.TabFragment;
import p334f7._Collections;
import p343g5.ThemeAssistant;
import p363i3.C8499f;
import p385k3.AndroidVersion;
import p407m3.Bus;
import p483t2.WebViewAvailabilityChecker;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.DialogThemeStrategy;
import p544z.EventName2;
import p544z.EventRefererPage;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: PrivateBrowserActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000 o2\u00020\u00012\u00020\u0002:\u0001pB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0007H\u0002¢\u0006\u0004\b,\u0010\u0004J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0007H\u0002¢\u0006\u0004\b1\u0010\u0004J'\u00106\u001a\u00020\u00072\u0006\u00103\u001a\u0002022\u000e\b\u0002\u00105\u001a\b\u0012\u0004\u0012\u00020\u000704H\u0002¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\u00072\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u0013\u0010=\u001a\u00020<*\u000208H\u0002¢\u0006\u0004\b=\u0010>J\u0013\u0010@\u001a\u00020\u0007*\u00020?H\u0002¢\u0006\u0004\b@\u0010AJ\u0019\u0010D\u001a\u00020\u00072\b\u0010C\u001a\u0004\u0018\u00010BH\u0014¢\u0006\u0004\bD\u0010EJ\u000f\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0007H\u0016¢\u0006\u0004\bI\u0010\u0004J\u0019\u0010L\u001a\u00020\u00072\b\u0010K\u001a\u0004\u0018\u00010JH\u0014¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0007H\u0014¢\u0006\u0004\bN\u0010\u0004J\u0019\u0010O\u001a\u00020\u00072\b\u0010K\u001a\u0004\u0018\u00010JH\u0014¢\u0006\u0004\bO\u0010MR\u001a\u0010U\u001a\u00020P8\u0014X\u0094\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u001a\u0010Z\u001a\u00020V8\u0014X\u0094\u0004¢\u0006\f\n\u0004\bD\u0010W\u001a\u0004\bX\u0010YR\u001b\u0010_\u001a\u00020[8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bL\u0010\\\u001a\u0004\b]\u0010^R\u001b\u0010d\u001a\u00020`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010\\\u001a\u0004\bb\u0010cR\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010k\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010n\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010m¨\u0006q"}, m34209d2 = {"Lcom/adguard/android/ui/activity/PrivateBrowserActivity;", "LT4/d;", "Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;", "<init>", "()V", "Lcom/adguard/android/ui/viewmodel/browser/a;", "configuration", "Le7/E;", "p0", "(Lcom/adguard/android/ui/viewmodel/browser/a;)V", "e0", "h0", "Lcom/adguard/android/ui/viewmodel/browser/a$l;", "r0", "(Lcom/adguard/android/ui/viewmodel/browser/a$l;)V", "Lcom/adguard/android/ui/viewmodel/browser/a$e;", "f0", "(Lcom/adguard/android/ui/viewmodel/browser/a$e;)V", "Lcom/adguard/android/ui/viewmodel/browser/a$m;", "s0", "(Lcom/adguard/android/ui/viewmodel/browser/a$m;)V", "Lcom/adguard/android/ui/viewmodel/browser/a$f;", "u0", "(Lcom/adguard/android/ui/viewmodel/browser/a$f;)V", "Landroidx/fragment/app/FragmentTransaction;", "transaction", "q0", "(Landroidx/fragment/app/FragmentTransaction;)V", "Lcom/adguard/android/ui/viewmodel/browser/a$i;", "j0", "(Lcom/adguard/android/ui/viewmodel/browser/a$i;)V", "Lcom/adguard/android/ui/viewmodel/browser/a$j;", "k0", "(Lcom/adguard/android/ui/viewmodel/browser/a$j;)V", "Lcom/adguard/android/ui/viewmodel/browser/a$h;", "m0", "(Lcom/adguard/android/ui/viewmodel/browser/a$h;)V", "Lcom/adguard/android/ui/viewmodel/browser/a$k;", "n0", "(Lcom/adguard/android/ui/viewmodel/browser/a$k;)V", "Lcom/adguard/android/ui/viewmodel/browser/a$b;", "Z", "(Lcom/adguard/android/ui/viewmodel/browser/a$b;)V", "t0", "i0", "", "startTime", "l0", "(J)V", "a0", "", "clearCookies", "Lkotlin/Function0;", "onCookiesCleared", "V", "(ZLt7/a;)V", "Lcom/adguard/android/storage/Theme;", "appTheme", "T", "(Lcom/adguard/android/storage/Theme;)V", "", "v0", "(Lcom/adguard/android/storage/Theme;)I", "Ly4/b;", "g0", "(Ly4/b;)V", "Landroid/os/Bundle;", "savedInstanceState", "r", "(Landroid/os/Bundle;)V", "Lz/e;", "b0", "()Lz/e;", "z", "Landroid/content/Intent;", "intent", "s", "(Landroid/content/Intent;)V", "onDestroy", "o0", "LC2/g;", "q", "LC2/g;", "c0", "()LC2/g;", "symbioticConfiguration", "LT4/d$a;", "LT4/d$a;", "C", "()LT4/d$a;", "edgeToEdgeParams", "Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;", "Le7/g;", "d0", "()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;", "vm", "Lm3/e;", "t", "B", "()Lm3/e;", "bus", "Landroid/os/HandlerThread;", "u", "Landroid/os/HandlerThread;", "cookieCleanerThread", "v", "Ly4/b;", "dialog", "w", "Lcom/adguard/android/ui/viewmodel/browser/a;", "lastProcessedStrategy", "x", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public class PrivateBrowserActivity extends SymbioticActivity implements TelemetryTrackingAssistant {

    /* JADX INFO: renamed from: y */
    public static final AsyncLoggerDecorator f16240y = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(PrivateBrowserActivity.class)));

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final SymbioticConfiguration symbioticConfiguration = new SymbioticConfiguration(false, false, false, 6, null);

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final SymbioticActivity.EdgeToEdgeParams edgeToEdgeParams = new SymbioticActivity.EdgeToEdgeParams(false, false, false, false, false, false, 61, null);

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy5 vm = new ViewModelLazy(Reflection.m34216b(BrowserViewModel.class), new C4602m(this), new C4601l(null), new C4603n(null, this));

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final HandlerThread cookieCleanerThread;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public Dialog dialog;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public BrowserNavigationStrategy lastProcessedStrategy;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.PrivateBrowserActivity$b */
    /* JADX INFO: compiled from: PrivateBrowserActivity.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4591b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16248a;

        static {
            int[] iArr = new int[Theme.values().length];
            try {
                iArr[Theme.Light.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Theme.Dark.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Theme.System.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Theme.SystemDynamic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f16248a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.PrivateBrowserActivity$c */
    /* JADX INFO: compiled from: PrivateBrowserActivity.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroidx/activity/OnBackPressedCallback;", "Le7/E;", "a", "(Landroidx/activity/OnBackPressedCallback;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4592c extends Lambda implements Function1<OnBackPressedCallback, Unit> {
        public C4592c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m17353a(OnBackPressedCallback addCallback) {
            Intrinsics3.m34267g(addCallback, "$this$addCallback");
            PrivateBrowserActivity.this.m17328e0();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OnBackPressedCallback onBackPressedCallback) {
            m17353a(onBackPressedCallback);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.PrivateBrowserActivity$d */
    /* JADX INFO: compiled from: PrivateBrowserActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "Lcom/adguard/android/ui/viewmodel/browser/a;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4593d extends Lambda implements Function1<OptionalHolder<BrowserNavigationStrategy>, Unit> {
        public C4593d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m17354a(OptionalHolder<BrowserNavigationStrategy> it) {
            Intrinsics3.m34267g(it, "it");
            BrowserNavigationStrategy browserNavigationStrategyM1363a = it.m1363a();
            PrivateBrowserActivity.f16240y.debug("Received configuration: " + browserNavigationStrategyM1363a);
            if (browserNavigationStrategyM1363a == PrivateBrowserActivity.this.lastProcessedStrategy) {
                return;
            }
            PrivateBrowserActivity.this.lastProcessedStrategy = browserNavigationStrategyM1363a;
            PrivateBrowserActivity.this.m17347p0(browserNavigationStrategyM1363a);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<BrowserNavigationStrategy> optionalHolder) {
            m17354a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.PrivateBrowserActivity$e */
    /* JADX INFO: compiled from: PrivateBrowserActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4594e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final C4594e f16251e = new C4594e();

        public C4594e() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.PrivateBrowserActivity$f */
    /* JADX INFO: compiled from: PrivateBrowserActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4595f extends Lambda implements InterfaceC10177a<Unit> {
        public C4595f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Dialog dialog = PrivateBrowserActivity.this.dialog;
            if (dialog != null) {
                dialog.dismiss();
            }
            PrivateBrowserActivity.this.dialog = null;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.PrivateBrowserActivity$g */
    /* JADX INFO: compiled from: View.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m34209d2 = {"Le7/E;", "run", "()V", "androidx/core/view/ViewKt$doOnPreDraw$1", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class RunnableC4596g implements Runnable {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16253e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f16254i;

        public RunnableC4596g(View view, View view2) {
            this.f16253e = view;
            this.f16254i = view2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View viewFindViewById = this.f16254i.findViewById(C8499f.f33243w);
            if (viewFindViewById != null) {
                viewFindViewById.setImportantForAccessibility(2);
            }
            this.f16254i.sendAccessibilityEvent(32);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.PrivateBrowserActivity$h */
    /* JADX INFO: compiled from: PrivateBrowserActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4597h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f16256i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4597h(long j10) {
            super(0);
            this.f16256i = j10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PrivateBrowserActivity.f16240y.debug("Splash: cookies cleared callback invoked");
            PrivateBrowserActivity.this.m17337d0().m23564a0(this.f16256i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.PrivateBrowserActivity$i */
    /* JADX INFO: compiled from: PrivateBrowserActivity.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4598i implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f16257a;

        public C4598i(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f16257a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f16257a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f16257a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.PrivateBrowserActivity$j */
    /* JADX INFO: compiled from: PrivateBrowserActivity.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "c", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4599j extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.PrivateBrowserActivity$j$a */
        /* JADX INFO: compiled from: PrivateBrowserActivity.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PrivateBrowserActivity f16259e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ EventRefererPage f16260i;

            /* JADX INFO: renamed from: com.adguard.android.ui.activity.PrivateBrowserActivity$j$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PrivateBrowserActivity.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11105a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ PrivateBrowserActivity f16261e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ EventRefererPage f16262i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11105a(PrivateBrowserActivity privateBrowserActivity, EventRefererPage eventRefererPage) {
                    super(1);
                    this.f16261e = privateBrowserActivity;
                    this.f16262i = eventRefererPage;
                }

                /* JADX INFO: renamed from: c */
                public static final void m17362c(PrivateBrowserActivity this$0, EventRefererPage privateBrowserClearDataScreenPage, Dialog dialog, DialogProgressAnimation progress) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(privateBrowserClearDataScreenPage, "$privateBrowserClearDataScreenPage");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(progress, "progress");
                    this$0.dialog = dialog;
                    progress.start();
                    this$0.m17337d0().m7880a(EventName2.BrowserClearDataClick, privateBrowserClearDataScreenPage);
                    this$0.m17337d0().m23552U();
                }

                /* JADX INFO: renamed from: b */
                public final void m17363b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f29087Mz);
                    negative.getProgressText().m29804h(C7996l.f29129Nz);
                    final PrivateBrowserActivity privateBrowserActivity = this.f16261e;
                    final EventRefererPage eventRefererPage = this.f16262i;
                    negative.m1757e(new DialogInterface.b() { // from class: N1.s
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            PrivateBrowserActivity.C4599j.a.C11105a.m17362c(privateBrowserActivity, eventRefererPage, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m17363b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PrivateBrowserActivity privateBrowserActivity, EventRefererPage eventRefererPage) {
                super(1);
                this.f16259e = privateBrowserActivity;
                this.f16260i = eventRefererPage;
            }

            /* JADX INFO: renamed from: a */
            public final void m17360a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1769m(new C11105a(this.f16259e, this.f16260i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m17360a(buttons3);
                return Unit.f31232a;
            }
        }

        public C4599j() {
            super(1);
        }

        /* JADX INFO: renamed from: d */
        public static final void m17357d(PrivateBrowserActivity this$0, EventRefererPage privateBrowserClearDataScreenPage, Dialog dialog) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(privateBrowserClearDataScreenPage, "$privateBrowserClearDataScreenPage");
            Intrinsics3.m34267g(dialog, "dialog");
            this$0.m17337d0().m7881b(privateBrowserClearDataScreenPage, EventRefererPage.PrivateBrowserScreen);
            this$0.m17339g0(dialog);
        }

        /* JADX INFO: renamed from: e */
        public static final void m17358e(PrivateBrowserActivity this$0, Dialog it) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(it, "it");
            if (this$0.lastProcessedStrategy == BrowserNavigationStrategy.n.f24921a) {
                this$0.lastProcessedStrategy = null;
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m17359c(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            final EventRefererPage eventRefererPage = EventRefererPage.PrivateBrowserClearDataScreen;
            DefaultDialogPackager.m1295E(defaultDialog, C7991g.f28198K, null, 2, null);
            defaultDialog.getTitle().m29804h(C7996l.f29213Pz);
            defaultDialog.m1281o().m1315g(C7996l.f29171Oz);
            defaultDialog.m1296A(new a(PrivateBrowserActivity.this, eventRefererPage));
            final PrivateBrowserActivity privateBrowserActivity = PrivateBrowserActivity.this;
            defaultDialog.m1290x(new DialogInterface.f() { // from class: N1.q
                @Override // p539y4.DialogInterface.f
                /* JADX INFO: renamed from: a */
                public final void mo700a(DialogInterface dialogInterface) {
                    PrivateBrowserActivity.C4599j.m17357d(privateBrowserActivity, eventRefererPage, (Dialog) dialogInterface);
                }
            });
            final PrivateBrowserActivity privateBrowserActivity2 = PrivateBrowserActivity.this;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: N1.r
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    PrivateBrowserActivity.C4599j.m17358e(privateBrowserActivity2, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m17359c(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.PrivateBrowserActivity$k */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4600k extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16263e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4600k(String str) {
            super(0);
            this.f16263e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f16263e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.PrivateBrowserActivity$l */
    /* JADX INFO: compiled from: ActivityExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/c", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4601l extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16264e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4601l(String str) {
            super(0);
            this.f16264e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f16264e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.PrivateBrowserActivity$m */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/a", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4602m extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ComponentActivity f16265e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4602m(ComponentActivity componentActivity) {
            super(0);
            this.f16265e = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return this.f16265e.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.PrivateBrowserActivity$n */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/b", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4603n extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f16266e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ComponentActivity f16267i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4603n(InterfaceC10177a interfaceC10177a, ComponentActivity componentActivity) {
            super(0);
            this.f16266e = interfaceC10177a;
            this.f16267i = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f16266e;
            return (interfaceC10177a == null || (creationExtras = (CreationExtras) interfaceC10177a.invoke()) == null) ? this.f16267i.getDefaultViewModelCreationExtras() : creationExtras;
        }
    }

    public PrivateBrowserActivity() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C4600k(null));
        this.cookieCleanerThread = new HandlerThread("CookieCleanerThread");
    }

    /* JADX INFO: renamed from: B */
    private final Bus m17312B() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: U */
    public static final WindowInsetsCompat m17324U(View view, WindowInsetsCompat windowInsets) {
        Intrinsics3.m34267g(view, "view");
        Intrinsics3.m34267g(windowInsets, "windowInsets");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), windowInsets.getInsets(WindowInsetsCompat.Type.systemBars()).bottom);
        return windowInsets;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: W */
    public static /* synthetic */ void m17325W(PrivateBrowserActivity privateBrowserActivity, boolean z9, InterfaceC10177a interfaceC10177a, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearWebViews");
        }
        if ((i10 & 2) != 0) {
            interfaceC10177a = C4594e.f16251e;
        }
        privateBrowserActivity.m17332V(z9, interfaceC10177a);
    }

    /* JADX INFO: renamed from: X */
    public static final void m17326X(final InterfaceC10177a onCookiesCleared) {
        Intrinsics3.m34267g(onCookiesCleared, "$onCookiesCleared");
        final CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.flush();
        cookieManager.removeAllCookies(new ValueCallback() { // from class: N1.p
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                PrivateBrowserActivity.m17327Y(cookieManager, onCookiesCleared, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: Y */
    public static final void m17327Y(CookieManager cookieManager, InterfaceC10177a onCookiesCleared, Boolean bool) {
        Intrinsics3.m34267g(onCookiesCleared, "$onCookiesCleared");
        cookieManager.flush();
        onCookiesCleared.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public final void m17328e0() {
        Object next;
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics3.m34266f(fragments, "getFragments(...)");
        Iterator<T> it = fragments.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Fragment fragment = (Fragment) next;
            if (fragment.isVisible() && fragment.isAdded()) {
                break;
            }
        }
        Fragment fragment2 = (Fragment) next;
        if (fragment2 == null) {
            m17329h0();
            Unit unit = Unit.f31232a;
            f16240y.warn("Unable to find current fragment");
        } else {
            if ((fragment2 instanceof NavigationFragment) && ((NavigationFragment) fragment2).mo14048v()) {
                return;
            }
            m17329h0();
        }
    }

    /* JADX INFO: renamed from: h0 */
    private final void m17329h0() {
        if (getSupportFragmentManager().getBackStackEntryCount() <= 0 || getSupportFragmentManager().isStateSaved()) {
            finishAndRemoveTask();
        } else {
            getSupportFragmentManager().popBackStack();
        }
    }

    /* JADX INFO: renamed from: t0 */
    private final void m17330t0() {
        DefaultDialogPackager2.m1301a(this, "Clear all data", DialogThemeStrategy.FollowParent, null, new C4599j());
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: C, reason: from getter */
    public SymbioticActivity.EdgeToEdgeParams getEdgeToEdgeParams() {
        return this.edgeToEdgeParams;
    }

    /* JADX INFO: renamed from: T */
    public final void m17331T(Theme appTheme) {
        int i10;
        int i11 = C4591b.f16248a[appTheme.ordinal()];
        if (i11 == 1) {
            i10 = C7997m.f30751b;
        } else if (i11 == 2) {
            i10 = C7997m.f30750a;
        } else {
            if (i11 != 3 && i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            i10 = ThemeAssistant.f32390a.m29094a() ? C7997m.f30750a : C7997m.f30751b;
        }
        getTheme().applyStyle(i10, true);
    }

    /* JADX INFO: renamed from: V */
    public final void m17332V(boolean clearCookies, final InterfaceC10177a<Unit> onCookiesCleared) {
        WebView webView = new WebView(this);
        webView.clearMatches();
        webView.clearSslPreferences();
        webView.clearFormData();
        webView.clearHistory();
        webView.clearCache(true);
        if (clearCookies) {
            if (!this.cookieCleanerThread.isAlive()) {
                this.cookieCleanerThread.start();
            }
            new Handler(this.cookieCleanerThread.getLooper()).post(new Runnable() { // from class: N1.n
                @Override // java.lang.Runnable
                public final void run() {
                    PrivateBrowserActivity.m17326X(onCookiesCleared);
                }
            });
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m17333Z(BrowserNavigationStrategy.CloseAllTabsAndOpenHomeScreen configuration) {
        String str = configuration.getClearWebViews() ? "close all tabs, clear WebViews and open home screen" : "close all tabs and open home screen";
        f16240y.debug("Request '" + str + "' received");
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics3.m34266f(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics3.m34266f(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            f16240y.debug("Removing fragment " + fragment);
            fragmentTransactionBeginTransaction.remove(fragment);
        }
        BrowserHomeFragment browserHomeFragment = new BrowserHomeFragment();
        if (configuration.getClearWebViews()) {
            browserHomeFragment.setArguments(Bundle2.bundleOf(Tuples3.m27680a("flag_show_data_cleared_snack", Boolean.TRUE)));
        }
        AsyncLoggerDecorator asyncLoggerDecorator = f16240y;
        asyncLoggerDecorator.debug("Adding fragment " + browserHomeFragment);
        fragmentTransactionBeginTransaction.add(C7990f.f27828Y3, browserHomeFragment).commit();
        if (configuration.getClearWebViews()) {
            m17332V(true, new C4595f());
        }
        asyncLoggerDecorator.debug("Request '" + str + "' processed");
    }

    /* JADX INFO: renamed from: a0 */
    public final void m17334a0() {
        f16240y.debug("Request 'close splash screen and open home tab' received");
        BrowserHomeFragment browserHomeFragment = new BrowserHomeFragment();
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics3.m34266f(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics3.m34266f(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            f16240y.debug("Removing fragment: " + fragment);
            fragmentTransactionBeginTransaction.remove(fragment);
        }
        AsyncLoggerDecorator asyncLoggerDecorator = f16240y;
        asyncLoggerDecorator.debug("Adding fragment: " + browserHomeFragment);
        fragmentTransactionBeginTransaction.add(C7990f.f27828Y3, browserHomeFragment).commit();
        asyncLoggerDecorator.debug("Request 'close splash screen' processed");
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: b */
    public void mo9432b(LifecycleOwner lifecycleOwner, Bus bus, EventRefPage eventRefPage) {
        TelemetryTrackingAssistant.DefaultImpls.m23793d(this, lifecycleOwner, bus, eventRefPage);
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.PrivateBrowserScreen;
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: c0, reason: from getter */
    public SymbioticConfiguration getSymbioticConfiguration() {
        return this.symbioticConfiguration;
    }

    /* JADX INFO: renamed from: d0 */
    public final BrowserViewModel m17337d0() {
        return (BrowserViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: f0 */
    public final void m17338f0(BrowserNavigationStrategy.HideTabAndOpenHomeScreen configuration) {
        f16240y.debug("Request 'hide tab and open home screen for configuration " + configuration + "' received");
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics3.m34266f(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        m17348q0(fragmentTransactionBeginTransaction);
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics3.m34266f(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof TabFragment) {
                TabFragment tabFragment = (TabFragment) fragment;
                if (Intrinsics3.m34262b(tabFragment.getSessionId(), configuration.getSessionId())) {
                    f16240y.debug("Hiding fragment for session id " + tabFragment.getSessionId() + " (pending delete)");
                    tabFragment.m27904w1();
                    fragmentTransactionBeginTransaction.hide(fragment);
                }
            }
            if (fragment instanceof OpenedTabsFragment) {
                f16240y.debug("Dismissing snack and hiding fragment " + fragment);
                ((OpenedTabsFragment) fragment).m28127H();
                fragmentTransactionBeginTransaction.hide(fragment);
            } else if (fragment.isVisible()) {
                f16240y.debug("Hiding fragment " + fragment);
                fragmentTransactionBeginTransaction.hide(fragment);
            }
        }
        BrowserHomeFragment browserHomeFragment = new BrowserHomeFragment();
        browserHomeFragment.setArguments(Bundle2.bundleOf(Tuples3.m27680a("flag_show_tab_closed_snack", Boolean.TRUE), Tuples3.m27680a("extra_closed_tab_session_id", configuration.getSessionId())));
        AsyncLoggerDecorator asyncLoggerDecorator = f16240y;
        asyncLoggerDecorator.debug("Adding fragment " + browserHomeFragment);
        fragmentTransactionBeginTransaction.add(C7990f.f27828Y3, browserHomeFragment).commit();
        asyncLoggerDecorator.debug("Request 'hide tab and open home screen for configuration " + configuration + "' processed");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g0 */
    public final void m17339g0(Dialog dialog) {
        Window window;
        View decorView = null;
        Activity activity = dialog instanceof Activity ? (Activity) dialog : null;
        if (activity != null && (window = activity.getWindow()) != null) {
            decorView = window.getDecorView();
        }
        if (decorView == null) {
            getWindow().getDecorView().sendAccessibilityEvent(32);
        } else {
            OneShotPreDrawListener.add(decorView, new RunnableC4596g(decorView, decorView));
        }
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: i */
    public void mo9434i(TelemetryViewModel telemetryViewModel, EventRefPage eventRefPage) {
        TelemetryTrackingAssistant.DefaultImpls.m23791b(this, telemetryViewModel, eventRefPage);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m17340i0() {
        f16240y.debug("Request 'open create shortcut screen' received");
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics3.m34266f(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics3.m34266f(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof OpenedTabsFragment) {
                f16240y.debug("Removing fragment " + fragment);
                fragmentTransactionBeginTransaction.remove(fragment);
            } else if (fragment instanceof BrowserHomeFragment) {
                f16240y.debug("Removing fragment " + fragment);
                fragmentTransactionBeginTransaction.remove(fragment);
            } else if (fragment instanceof CreateShortcutsFragment) {
                f16240y.debug("Removing fragment " + fragment);
                fragmentTransactionBeginTransaction.remove(fragment);
            } else if (fragment.isVisible()) {
                f16240y.debug("Hiding fragment " + fragment);
                fragmentTransactionBeginTransaction.hide(fragment);
            }
        }
        CreateShortcutsFragment createShortcutsFragment = new CreateShortcutsFragment();
        f16240y.debug("Adding fragment " + createShortcutsFragment);
        fragmentTransactionBeginTransaction.add(C7990f.f27828Y3, createShortcutsFragment).commit();
    }

    /* JADX INFO: renamed from: j0 */
    public final void m17341j0(BrowserNavigationStrategy.OpenHomeScreenAndCloseAnotherTabIfNecessary configuration) {
        f16240y.debug("Request 'open home screen for configuration " + configuration + "' received");
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics3.m34266f(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        m17348q0(fragmentTransactionBeginTransaction);
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics3.m34266f(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof TabFragment) {
                TabFragment tabFragment = (TabFragment) fragment;
                if (Intrinsics3.m34262b(tabFragment.getSessionId(), configuration.getSessionIdToBeClosed())) {
                    f16240y.debug("Removing fragment for session id " + tabFragment.getSessionId());
                    fragmentTransactionBeginTransaction.remove(fragment);
                }
            }
            if (fragment.isVisible()) {
                f16240y.debug("Hiding fragment " + fragment);
                fragmentTransactionBeginTransaction.hide(fragment);
            }
        }
        BrowserHomeFragment browserHomeFragment = new BrowserHomeFragment();
        AsyncLoggerDecorator asyncLoggerDecorator = f16240y;
        asyncLoggerDecorator.debug("Adding fragment " + browserHomeFragment);
        fragmentTransactionBeginTransaction.add(C7990f.f27828Y3, browserHomeFragment).commit();
        asyncLoggerDecorator.debug("Request 'open home screen for configuration " + configuration + "' processed");
    }

    /* JADX INFO: renamed from: k0 */
    public final void m17342k0(BrowserNavigationStrategy.OpenNewTab configuration) {
        f16240y.debug("Request 'open new tab for configuration " + configuration + "' received");
        TabFragment tabFragment = new TabFragment();
        tabFragment.setArguments(Bundle2.bundleOf(Tuples3.m27680a("SESSION_ID", configuration.getSessionId()), Tuples3.m27680a("INITIAL_INPUT", configuration.getInput()), Tuples3.m27680a("OPENED_FROM_EXTERNAL_LINK", Boolean.valueOf(configuration.getExternalLink()))));
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics3.m34266f(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        m17348q0(fragmentTransactionBeginTransaction);
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics3.m34266f(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof OpenedTabsFragment) {
                f16240y.debug("Removing fragment " + fragment);
                fragmentTransactionBeginTransaction.remove(fragment);
            } else if (fragment instanceof BrowserHomeFragment) {
                f16240y.debug("Removing fragment " + fragment);
                fragmentTransactionBeginTransaction.remove(fragment);
            } else if (fragment.isVisible()) {
                f16240y.debug("Hiding fragment " + fragment);
                fragmentTransactionBeginTransaction.hide(fragment);
            }
        }
        AsyncLoggerDecorator asyncLoggerDecorator = f16240y;
        asyncLoggerDecorator.debug("Adding fragment for session " + tabFragment.getSessionId());
        fragmentTransactionBeginTransaction.add(C7990f.f27828Y3, tabFragment).commit();
        asyncLoggerDecorator.debug("Request 'open new tab for configuration " + configuration + "' processed");
    }

    /* JADX INFO: renamed from: l0 */
    public final void m17343l0(long startTime) {
        AsyncLoggerDecorator asyncLoggerDecorator = f16240y;
        asyncLoggerDecorator.debug("Request 'open splash screen' received");
        BrowserSplashFragment browserSplashFragment = new BrowserSplashFragment();
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics3.m34266f(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        asyncLoggerDecorator.debug("Adding fragment: " + browserSplashFragment);
        fragmentTransactionBeginTransaction.add(C7990f.f27828Y3, browserSplashFragment).commit();
        m17332V(true, new C4597h(startTime));
        asyncLoggerDecorator.debug("Request 'open splash screen' processed");
    }

    /* JADX INFO: renamed from: m0 */
    public final void m17344m0(BrowserNavigationStrategy.OpenExistingTabAndCloseAnotherTabIfNecessary configuration) {
        Object obj;
        f16240y.debug("Request 'open tab for configuration " + configuration + "' received");
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics3.m34266f(fragments, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : fragments) {
            if (obj2 instanceof TabFragment) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            TabFragment tabFragment = (TabFragment) next;
            if (!Intrinsics3.m34262b(tabFragment.getSessionId(), configuration.getSessionId())) {
                Bundle arguments = tabFragment.getArguments();
                if (Intrinsics3.m34262b(arguments != null ? arguments.getString("SESSION_ID") : null, configuration.getSessionId())) {
                }
            }
            obj = next;
            break;
        }
        TabFragment tabFragment2 = (TabFragment) obj;
        if (tabFragment2 == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics3.m34266f(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        m17348q0(fragmentTransactionBeginTransaction);
        List<Fragment> fragments2 = getSupportFragmentManager().getFragments();
        Intrinsics3.m34266f(fragments2, "getFragments(...)");
        for (Fragment fragment : fragments2) {
            if (fragment instanceof TabFragment) {
                TabFragment tabFragment3 = (TabFragment) fragment;
                if (Intrinsics3.m34262b(tabFragment3.getSessionId(), configuration.getSessionIdToBeClosed())) {
                    f16240y.debug("Closing tab for session " + tabFragment3.getSessionId());
                    fragmentTransactionBeginTransaction.remove(fragment);
                }
            }
            if (fragment instanceof OpenedTabsFragment) {
                f16240y.debug("Removing fragment " + fragment);
                fragmentTransactionBeginTransaction.remove(fragment);
            } else if (fragment instanceof BrowserHomeFragment) {
                f16240y.debug("Removing fragment " + fragment);
                fragmentTransactionBeginTransaction.remove(fragment);
            } else if (fragment.isVisible()) {
                f16240y.debug("Hiding fragment " + fragment);
                fragmentTransactionBeginTransaction.hide(fragment);
            }
        }
        if (tabFragment2.isAdded()) {
            f16240y.debug("Showing fragment for session " + tabFragment2.getSessionId());
            fragmentTransactionBeginTransaction.show(tabFragment2);
            tabFragment2.m27859C1();
            tabFragment2.m27906y1();
        } else {
            f16240y.debug("Adding fragment for session " + tabFragment2.getSessionId());
            fragmentTransactionBeginTransaction.add(C7990f.f27828Y3, tabFragment2);
        }
        fragmentTransactionBeginTransaction.commit();
        f16240y.debug("Request 'open tab for configuration " + configuration + "' processed");
    }

    /* JADX INFO: renamed from: n0 */
    public final void m17345n0(BrowserNavigationStrategy.k configuration) {
        f16240y.debug("Request 'open tabs screen for configuration " + configuration + "' received");
        OpenedTabsFragment openedTabsFragment = new OpenedTabsFragment();
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics3.m34266f(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        m17348q0(fragmentTransactionBeginTransaction);
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics3.m34266f(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof OpenedTabsFragment) {
                f16240y.debug("Removing fragment " + fragment);
                fragmentTransactionBeginTransaction.remove(fragment);
            } else if (fragment instanceof BrowserHomeFragment) {
                f16240y.debug("Removing fragment " + fragment);
                fragmentTransactionBeginTransaction.remove(fragment);
            } else if (fragment.isVisible()) {
                f16240y.debug("Hiding fragment " + fragment);
                fragmentTransactionBeginTransaction.hide(fragment);
            }
        }
        AsyncLoggerDecorator asyncLoggerDecorator = f16240y;
        asyncLoggerDecorator.debug("Adding fragment " + openedTabsFragment);
        fragmentTransactionBeginTransaction.add(C7990f.f27828Y3, openedTabsFragment).commit();
        asyncLoggerDecorator.debug("Request 'open tabs screen for configuration " + configuration + "' processed");
    }

    /* JADX INFO: renamed from: o0 */
    public void mo17346o0(Intent intent) {
        String stringExtra;
        if (intent != null && (stringExtra = intent.getStringExtra("browser_url")) != null) {
            m17337d0().m23542N0(stringExtra, true);
            return;
        }
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics3.m34266f(fragments, "getFragments(...)");
        if (!fragments.isEmpty()) {
            return;
        }
        m17337d0().m23554V();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.cookieCleanerThread.quitSafely();
    }

    /* JADX INFO: renamed from: p0 */
    public final void m17347p0(BrowserNavigationStrategy configuration) {
        if (configuration instanceof BrowserNavigationStrategy.ClearCookiesAndOpenSplashScreen) {
            m17343l0(((BrowserNavigationStrategy.ClearCookiesAndOpenSplashScreen) configuration).getStartTime());
            return;
        }
        if (configuration instanceof BrowserNavigationStrategy.d) {
            m17334a0();
            return;
        }
        if (configuration instanceof BrowserNavigationStrategy.OpenHomeScreenAndCloseAnotherTabIfNecessary) {
            m17341j0((BrowserNavigationStrategy.OpenHomeScreenAndCloseAnotherTabIfNecessary) configuration);
            return;
        }
        if (configuration instanceof BrowserNavigationStrategy.OpenNewTab) {
            m17342k0((BrowserNavigationStrategy.OpenNewTab) configuration);
            return;
        }
        if (configuration instanceof BrowserNavigationStrategy.OpenExistingTabAndCloseAnotherTabIfNecessary) {
            m17344m0((BrowserNavigationStrategy.OpenExistingTabAndCloseAnotherTabIfNecessary) configuration);
            return;
        }
        if (configuration instanceof BrowserNavigationStrategy.k) {
            m17345n0((BrowserNavigationStrategy.k) configuration);
            return;
        }
        if (configuration instanceof BrowserNavigationStrategy.RemoveTab) {
            m17349r0((BrowserNavigationStrategy.RemoveTab) configuration);
            return;
        }
        if (configuration instanceof BrowserNavigationStrategy.HideTabAndOpenHomeScreen) {
            m17338f0((BrowserNavigationStrategy.HideTabAndOpenHomeScreen) configuration);
            return;
        }
        if (configuration instanceof BrowserNavigationStrategy.MarkTabPendingDeleteAndProvideOpenedTabs) {
            m17351u0((BrowserNavigationStrategy.MarkTabPendingDeleteAndProvideOpenedTabs) configuration);
            return;
        }
        if (configuration instanceof BrowserNavigationStrategy.RestoreTab) {
            m17350s0((BrowserNavigationStrategy.RestoreTab) configuration);
            return;
        }
        if (configuration instanceof BrowserNavigationStrategy.c) {
            finishAndRemoveTask();
            return;
        }
        if (configuration instanceof BrowserNavigationStrategy.CloseAllTabsAndOpenHomeScreen) {
            m17333Z((BrowserNavigationStrategy.CloseAllTabsAndOpenHomeScreen) configuration);
        } else if (configuration instanceof BrowserNavigationStrategy.n) {
            m17330t0();
        } else if (configuration instanceof BrowserNavigationStrategy.g) {
            m17340i0();
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final void m17348q0(FragmentTransaction transaction) {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics3.m34266f(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof TabFragment) {
                TabFragment tabFragment = (TabFragment) fragment;
                if (tabFragment.isHidden() && m17337d0().m23590n0(tabFragment.getSessionId()) == null) {
                    f16240y.debug("Removing closed hidden fragment for session " + tabFragment.getSessionId());
                    transaction.remove(fragment);
                }
            }
        }
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: r */
    public void mo11517r(Bundle savedInstanceState) {
        setTheme(C7997m.f30755f);
        TelemetryTrackingAssistant.DefaultImpls.m23794e(this, this, m17312B(), null, 2, null);
        if (WebViewAvailabilityChecker.f39851a.m38050a(f16240y, this)) {
            finishAndRemoveTask();
            return;
        }
        Theme themeM23594p0 = m17337d0().m23594p0();
        m17331T(themeM23594p0);
        int iM17352v0 = m17352v0(themeM23594p0);
        if (iM17352v0 != 0 && DynamicColors.isDynamicColorAvailable()) {
            DynamicColors.applyToActivityIfAvailable(this, new DynamicColorsOptions.Builder().setThemeOverlay(iM17352v0).build());
        }
        super.mo11517r(savedInstanceState);
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        Intrinsics3.m34266f(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
        OnBackPressedDispatcher4.addCallback$default(onBackPressedDispatcher, this, false, new C4592c(), 2, null);
        setContentView(C7991g.f28329f);
        if (getSupportFragmentManager().getFragments().isEmpty()) {
            m17325W(this, false, null, 2, null);
            mo17346o0(getIntent());
            m17337d0().m23595q0();
        } else if (m17337d0().m23592o0() > 0) {
            m17337d0().m23537I0();
        }
        m17337d0().m23580i0().observe(this, new C4598i(new C4593d()));
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m17337d0(), null, 1, null);
    }

    /* JADX INFO: renamed from: r0 */
    public final void m17349r0(BrowserNavigationStrategy.RemoveTab configuration) {
        f16240y.debug("Request 'remove tab for configuration " + configuration + "' received");
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics3.m34266f(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics3.m34266f(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof TabFragment) {
                TabFragment tabFragment = (TabFragment) fragment;
                if (Intrinsics3.m34262b(tabFragment.getSessionId(), configuration.getSessionId())) {
                    f16240y.debug("Removing fragment for session id " + tabFragment.getSessionId());
                    fragmentTransactionBeginTransaction.remove(fragment);
                }
            }
        }
        fragmentTransactionBeginTransaction.commit();
        f16240y.debug("Request 'remove tab for configuration " + configuration + "' processed");
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: s */
    public void mo11518s(Intent intent) {
        super.mo11518s(intent);
        mo17346o0(intent);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m17350s0(BrowserNavigationStrategy.RestoreTab configuration) {
        Object obj;
        f16240y.debug("Request 'restore tab for configuration " + configuration + "' received");
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics3.m34266f(fragments, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : fragments) {
            if (obj2 instanceof TabFragment) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            TabFragment tabFragment = (TabFragment) next;
            if (!Intrinsics3.m34262b(tabFragment.getSessionId(), configuration.getSessionId())) {
                Bundle arguments = tabFragment.getArguments();
                if (Intrinsics3.m34262b(arguments != null ? arguments.getString("SESSION_ID") : null, configuration.getSessionId())) {
                }
            }
            obj = next;
            break;
        }
        TabFragment tabFragment2 = (TabFragment) obj;
        if (tabFragment2 == null) {
            f16240y.warn("Cannot find fragment for session " + configuration.getSessionId());
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics3.m34266f(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        List<Fragment> fragments2 = getSupportFragmentManager().getFragments();
        Intrinsics3.m34266f(fragments2, "getFragments(...)");
        for (Fragment fragment : fragments2) {
            if (fragment instanceof BrowserHomeFragment) {
                f16240y.debug("Removing fragment " + fragment);
                fragmentTransactionBeginTransaction.remove(fragment);
            } else if (fragment.isVisible()) {
                f16240y.debug("Hiding fragment " + fragment);
                fragmentTransactionBeginTransaction.hide(fragment);
            }
        }
        AsyncLoggerDecorator asyncLoggerDecorator = f16240y;
        asyncLoggerDecorator.debug("Showing fragment for session " + tabFragment2.getSessionId());
        fragmentTransactionBeginTransaction.show(tabFragment2);
        tabFragment2.m27859C1();
        tabFragment2.m27906y1();
        fragmentTransactionBeginTransaction.commit();
        asyncLoggerDecorator.debug("Request 'restore tab for configuration " + configuration + "' processed");
    }

    /* JADX INFO: renamed from: u0 */
    public final void m17351u0(BrowserNavigationStrategy.MarkTabPendingDeleteAndProvideOpenedTabs configuration) {
        Object next;
        f16240y.debug("Request 'show tab closed snack in opened tabs for configuration " + configuration + "' received");
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics3.m34266f(fragments, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : fragments) {
            if (obj instanceof TabFragment) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics3.m34262b(((TabFragment) next).getSessionId(), configuration.getSessionId()));
        TabFragment tabFragment = (TabFragment) next;
        if (tabFragment != null) {
            tabFragment.m27904w1();
        }
        List<Fragment> fragments2 = getSupportFragmentManager().getFragments();
        Intrinsics3.m34266f(fragments2, "getFragments(...)");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : fragments2) {
            if (obj2 instanceof OpenedTabsFragment) {
                arrayList2.add(obj2);
            }
        }
        OpenedTabsFragment openedTabsFragment = (OpenedTabsFragment) _Collections.m28216n0(arrayList2);
        if (openedTabsFragment == null) {
            f16240y.warn("Cannot find OpenedTabsFragment to show snackbar");
            return;
        }
        openedTabsFragment.m28129N(configuration.getSessionId());
        f16240y.debug("Request 'show tab closed snack in opened tabs for configuration " + configuration + "' processed");
    }

    /* JADX INFO: renamed from: v0 */
    public final int m17352v0(Theme theme) {
        int i10 = C4591b.f16248a[theme.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return 0;
        }
        if (i10 == 4) {
            return C7997m.f30753d;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: z */
    public void mo11523z() {
        super.mo11523z();
        if (AndroidVersion.f36465a.m33754k()) {
            ViewGroup viewGroup = (ViewGroup) findViewById(R.id.content);
            View childAt = viewGroup != null ? viewGroup.getChildAt(0) : null;
            if (childAt == null) {
                return;
            }
            ViewCompat.setOnApplyWindowInsetsListener(childAt, new OnApplyWindowInsetsListener() { // from class: N1.o
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return PrivateBrowserActivity.m17324U(view, windowInsetsCompat);
                }
            });
        }
    }
}
