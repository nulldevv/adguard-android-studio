package com.adguard.mobile.multikit.common.p274ui.dsl.dialog.p275tv;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.annotation.IdRes;
import androidx.navigation.Activity;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import androidx.navigation.NavInflater;
import androidx.p515activity.OnBackPressedCallback;
import androidx.p515activity.OnBackPressedDispatcher;
import androidx.p515activity.OnBackPressedDispatcher4;
import p016B6.InterfaceC0107a;
import p058G3.TvDialog;
import p067H3.TvDialogCloseEvent;
import p067H3.TvDialogCreatedEvent;
import p067H3.TvDialogOpenAnimationFinishedEvent;
import p148Q3.SymbioticActivity;
import p175T3.ListenerExtensions;
import p284d4.Animation;
import p362l2.C6502b;
import p362l2.C6505e;
import p362l2.C6506f;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p402p2.Bus;
import p492y2.DI;
import p503z3.DialogLaunchGuard;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvDialogActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004JY\u0010 \u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001d2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!JY\u0010\"\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001d2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\"\u0010!J+\u0010$\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001aH\u0002¢\u0006\u0004\b$\u0010%J+\u0010&\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001aH\u0002¢\u0006\u0004\b&\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010:\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u00108R\u0016\u0010<\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010 ¨\u0006>"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity;", "LQ3/d;", "LG3/a;", "<init>", "()V", "Lm6/E;", "G", "", "I", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "k", "(Landroid/os/Bundle;)V", "", "id", "bundle", "b", "(ILandroid/os/Bundle;)V", "a", "dismiss", "onDestroy", "H", "Landroid/view/View;", "view", "enableView", "", "duration", "startDelay", "Lkotlin/Function0;", "doOnStart", "doOnEnd", "J", "(Landroid/view/View;ZJJLB6/a;LB6/a;)V", "L", "Landroid/animation/Animator;", "E", "(Landroid/view/View;JJ)Landroid/animation/Animator;", "F", "Lp2/e;", "q", "Lm6/g;", "u", "()Lp2/e;", "bus", "Lz3/d;", "r", "D", "()Lz3/d;", "dialogLaunchGuard", "Landroidx/navigation/NavController;", "s", "Landroidx/navigation/NavController;", "navController", "Landroid/view/ViewGroup;", "t", "Landroid/view/ViewGroup;", "dialogContainer", "hostContainer", "v", "code", "w", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogActivity extends SymbioticActivity implements TvDialog {

    /* JADX INFO: renamed from: x */
    public static final AsyncLoggerDecorator f10880x = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(TvDialogActivity.class)));

    /* JADX INFO: renamed from: y */
    @AttrRes
    public static final int f10881y = C6502b.f16944Z;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy5 dialogLaunchGuard;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public NavController navController;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public ViewGroup dialogContainer;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public ViewGroup hostContainer;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public long code;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$b */
    /* JADX INFO: compiled from: TvDialogActivity.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroidx/activity/OnBackPressedCallback;", "Lm6/E;", "a", "(Landroidx/activity/OnBackPressedCallback;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4254b extends Lambda implements Function1<OnBackPressedCallback, Unit> {
        public C4254b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11995a(OnBackPressedCallback addCallback) {
            Intrinsics.m19859f(addCallback, "$this$addCallback");
            TvDialogActivity.this.mo1722a();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OnBackPressedCallback onBackPressedCallback) {
            m11995a(onBackPressedCallback);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$c */
    /* JADX INFO: compiled from: TvDialogActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/view/ViewGroup;", "it", "Lm6/E;", "a", "(Landroid/view/ViewGroup;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4255c extends Lambda implements Function1<ViewGroup, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f10890i;

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$c$a */
        /* JADX INFO: compiled from: TvDialogActivity.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvDialogActivity f10891e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ long f10892i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TvDialogActivity tvDialogActivity, long j9) {
                super(0);
                this.f10891e = tvDialogActivity;
                this.f10892i = j9;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Animation.m14335h(Animation.f12118a, new View[]{this.f10891e.hostContainer}, false, 0L, 6, null);
                this.f10891e.m11989u().mo23020b(Reflection.m19809b(TvDialogOpenAnimationFinishedEvent.class), new TvDialogOpenAnimationFinishedEvent(this.f10892i));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4255c(long j9) {
            super(1);
            this.f10890i = j9;
        }

        /* JADX INFO: renamed from: a */
        public final void m11996a(ViewGroup it) {
            Intrinsics.m19859f(it, "it");
            TvDialogActivity tvDialogActivity = TvDialogActivity.this;
            TvDialogActivity.m11987K(tvDialogActivity, it, false, 0L, 0L, null, new a(tvDialogActivity, this.f10890i), 30, null);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ViewGroup viewGroup) {
            m11996a(viewGroup);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$d */
    /* JADX INFO: compiled from: TvDialogActivity.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4256d extends FunctionReferenceImpl implements InterfaceC0107a<Unit> {
        public C4256d(Object obj) {
            super(0, obj, TvDialogActivity.class, "dismiss", "dismiss()V", 0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((TvDialogActivity) this.receiver).dismiss();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$e */
    /* JADX INFO: compiled from: TvDialogActivity.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4257e extends Lambda implements InterfaceC0107a<Unit> {
        public C4257e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDialogActivity.this.m11992H();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$j */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4262j extends Lambda implements InterfaceC0107a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10898e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4262j(String str) {
            super(0);
            this.f10898e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.e] */
        @Override // p016B6.InterfaceC0107a
        public final Bus invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Bus.class), this.f10898e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$k */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4263k extends Lambda implements InterfaceC0107a<DialogLaunchGuard> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10899e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4263k(String str) {
            super(0);
            this.f10899e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, z3.d] */
        @Override // p016B6.InterfaceC0107a
        public final DialogLaunchGuard invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(DialogLaunchGuard.class), this.f10899e);
        }
    }

    public TvDialogActivity() {
        DI di = DI.f21784a;
        this.bus = LazyJVM.m21605a(new C4262j(null));
        this.dialogLaunchGuard = LazyJVM.m21605a(new C4263k(null));
    }

    /* JADX INFO: renamed from: D */
    private final DialogLaunchGuard m11984D() {
        return (DialogLaunchGuard) this.dialogLaunchGuard.getValue();
    }

    /* JADX INFO: renamed from: G */
    private final void m11985G() {
        if (getIntent().hasExtra("dialog_source_view_hash")) {
            m11984D().m26344b(Integer.valueOf(getIntent().getIntExtra("dialog_source_view_hash", 0)));
            getIntent().removeExtra("dialog_source_view_hash");
        }
    }

    /* JADX INFO: renamed from: I */
    private final boolean m11986I() {
        TypedValue typedValue = new TypedValue();
        Resources.Theme theme = getApplicationContext().getTheme();
        int i9 = f10881y;
        if (theme.resolveAttribute(i9, typedValue, true)) {
            setTheme(typedValue.data);
            return true;
        }
        f10880x.warn("Can't resolve the " + i9 + " attribute, finish and return");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    public static /* synthetic */ void m11987K(TvDialogActivity tvDialogActivity, View view, boolean z9, long j9, long j10, InterfaceC0107a interfaceC0107a, InterfaceC0107a interfaceC0107a2, int i9, Object obj) {
        tvDialogActivity.m11993J(view, (i9 & 2) != 0 ? false : z9, (i9 & 4) != 0 ? 250L : j9, (i9 & 8) != 0 ? 0L : j10, (i9 & 16) != 0 ? null : interfaceC0107a, (i9 & 32) == 0 ? interfaceC0107a2 : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M */
    public static /* synthetic */ void m11988M(TvDialogActivity tvDialogActivity, View view, boolean z9, long j9, long j10, InterfaceC0107a interfaceC0107a, InterfaceC0107a interfaceC0107a2, int i9, Object obj) {
        tvDialogActivity.m11994L(view, (i9 & 2) != 0 ? false : z9, (i9 & 4) != 0 ? 250L : j9, (i9 & 8) != 0 ? 0L : j10, (i9 & 16) != 0 ? null : interfaceC0107a, (i9 & 32) == 0 ? interfaceC0107a2 : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public final Bus m11989u() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: E */
    public final Animator m11990E(View view, long duration, long startDelay) {
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "translationX", view.getWidth(), 0.0f).setDuration(duration);
        duration2.setStartDelay(startDelay);
        Intrinsics.m19858e(duration2, "apply(...)");
        return duration2;
    }

    /* JADX INFO: renamed from: F */
    public final Animator m11991F(View view, long duration, long startDelay) {
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "translationX", 0.0f, view.getWidth()).setDuration(duration);
        duration2.setStartDelay(startDelay);
        Intrinsics.m19858e(duration2, "apply(...)");
        return duration2;
    }

    /* JADX INFO: renamed from: H */
    public final void m11992H() {
        m11985G();
        finish();
    }

    /* JADX INFO: renamed from: J */
    public final void m11993J(View view, boolean enableView, long duration, long startDelay, InterfaceC0107a<Unit> doOnStart, InterfaceC0107a<Unit> doOnEnd) {
        if (enableView) {
            view.setEnabled(true);
        }
        Animator animatorM11990E = m11990E(view, duration, startDelay);
        animatorM11990E.addListener(new C4258f(doOnStart));
        animatorM11990E.addListener(new C4259g(doOnEnd));
        animatorM11990E.start();
    }

    /* JADX INFO: renamed from: L */
    public final void m11994L(View view, boolean enableView, long duration, long startDelay, InterfaceC0107a<Unit> doOnStart, InterfaceC0107a<Unit> doOnEnd) {
        if (enableView) {
            view.setEnabled(true);
        }
        Animator animatorM11991F = m11991F(view, duration, startDelay);
        animatorM11991F.addListener(new C4260h(doOnStart));
        animatorM11991F.addListener(new C4261i(doOnEnd));
        animatorM11991F.start();
    }

    @Override // p058G3.TvDialog
    /* JADX INFO: renamed from: a */
    public void mo1722a() {
        NavController navController = this.navController;
        if (navController == null || !navController.popBackStack()) {
            dismiss();
        }
    }

    @Override // p058G3.TvDialog
    /* JADX INFO: renamed from: b */
    public void mo1723b(@IdRes int id, Bundle bundle) {
        NavController navController = this.navController;
        if (navController != null) {
            navController.navigate(id, bundle);
        }
    }

    @Override // p503z3.DialogInterface
    public void dismiss() {
        Unit unit;
        m11989u().mo23020b(Reflection.m19809b(TvDialogCloseEvent.class), new TvDialogCloseEvent(this.code));
        Animation.m14338l(Animation.f12118a, new View[]{this.hostContainer}, false, 0L, null, 14, null);
        ViewGroup viewGroup = this.dialogContainer;
        if (viewGroup != null) {
            m11988M(this, viewGroup, false, 0L, 0L, null, new C4257e(), 30, null);
            unit = Unit.f18551a;
        } else {
            unit = null;
        }
        if (unit == null) {
            m11992H();
        }
    }

    @Override // p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: k */
    public void mo5421k(Bundle savedInstanceState) {
        NavInflater navInflater;
        NavGraph navGraphInflate;
        super.mo5421k(savedInstanceState);
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        Intrinsics.m19858e(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
        OnBackPressedDispatcher4.addCallback$default(onBackPressedDispatcher, this, false, new C4254b(), 2, null);
        if (!m11986I()) {
            finish();
            return;
        }
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        setContentView(C6506f.f17081i);
        int intExtra = getIntent().getIntExtra("graph", 0);
        long longExtra = getIntent().getLongExtra("timestamp", -1L);
        this.code = longExtra;
        Bundle bundleExtra = getIntent().getBundleExtra("start_destination_args");
        int intExtra2 = getIntent().getIntExtra("start_destination_id", 0);
        if (intExtra == 0) {
            finish();
            return;
        }
        this.dialogContainer = (ViewGroup) findViewById(C6505e.f17043i);
        this.hostContainer = (ViewGroup) findViewById(C6505e.f17055u);
        NavController navControllerFindNavController = Activity.findNavController(this, C6505e.f17017M);
        this.navController = navControllerFindNavController;
        if (navControllerFindNavController == null || (navInflater = navControllerFindNavController.getNavInflater()) == null || (navGraphInflate = navInflater.inflate(intExtra)) == null) {
            finish();
            return;
        }
        if (intExtra2 != 0) {
            navGraphInflate.setStartDestination(intExtra2);
        }
        NavController navController = this.navController;
        if (navController != null) {
            navController.setGraph(navGraphInflate, bundleExtra);
        }
        ViewGroup viewGroup = this.dialogContainer;
        if (viewGroup != null) {
            ListenerExtensions.m6314b(viewGroup, new C4255c(longExtra));
        }
        m11989u().mo23020b(Reflection.m19809b(TvDialogCreatedEvent.class), new TvDialogCreatedEvent(new C4256d(this), longExtra));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (isFinishing()) {
            m11985G();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$f */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m19802d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lm6/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnStart$$inlined$addListener$default$1", "core-ktx_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C4258f implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC0107a f10894a;

        public C4258f(InterfaceC0107a interfaceC0107a) {
            this.f10894a = interfaceC0107a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            InterfaceC0107a interfaceC0107a = this.f10894a;
            if (interfaceC0107a != null) {
                interfaceC0107a.invoke();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$g */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m19802d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lm6/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnEnd$$inlined$addListener$default$1", "core-ktx_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C4259g implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC0107a f10895a;

        public C4259g(InterfaceC0107a interfaceC0107a) {
            this.f10895a = interfaceC0107a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            InterfaceC0107a interfaceC0107a = this.f10895a;
            if (interfaceC0107a != null) {
                interfaceC0107a.invoke();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$h */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m19802d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lm6/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnStart$$inlined$addListener$default$1", "core-ktx_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C4260h implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC0107a f10896a;

        public C4260h(InterfaceC0107a interfaceC0107a) {
            this.f10896a = interfaceC0107a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            InterfaceC0107a interfaceC0107a = this.f10896a;
            if (interfaceC0107a != null) {
                interfaceC0107a.invoke();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$i */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m19802d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lm6/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnEnd$$inlined$addListener$default$1", "core-ktx_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C4261i implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC0107a f10897a;

        public C4261i(InterfaceC0107a interfaceC0107a) {
            this.f10897a = interfaceC0107a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            InterfaceC0107a interfaceC0107a = this.f10897a;
            if (interfaceC0107a != null) {
                interfaceC0107a.invoke();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
