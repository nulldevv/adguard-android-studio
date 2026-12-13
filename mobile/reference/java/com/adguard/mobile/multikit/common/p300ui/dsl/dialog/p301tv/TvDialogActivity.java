package com.adguard.mobile.multikit.common.p300ui.dsl.dialog.p301tv;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.navigation.Activity;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import androidx.navigation.NavInflater;
import androidx.p561activity.OnBackPressedCallback;
import androidx.p561activity.OnBackPressedDispatcher;
import androidx.p561activity.OnBackPressedDispatcher4;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p075H4.TvDialogCloseEvent;
import p075H4.TvDialogCreatedEvent;
import p075H4.TvDialogOpenAnimationFinishedEvent;
import p195T4.SymbioticActivity;
import p225W4.ListenerExtensions;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p354h5.Animation;
import p363i3.C8495b;
import p363i3.C8499f;
import p363i3.C8500g;
import p407m3.Bus;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p539y4.DialogInterface;
import p539y4.DialogLaunchGuard;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvDialogActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 92\u00020\u00012\u00020\u0002:\u0001\u000eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004JY\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00182\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJY\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00182\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ+\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 J+\u0010!\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b!\u0010 R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010+\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0016\u00108\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006:"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogActivity;", "LT4/d;", "", "<init>", "()V", "Le7/E;", "O", "", "Q", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "r", "(Landroid/os/Bundle;)V", "a", "dismiss", "onDestroy", "P", "Landroid/view/View;", "view", "enableView", "", "duration", "startDelay", "Lkotlin/Function0;", "doOnStart", "doOnEnd", "R", "(Landroid/view/View;ZJJLt7/a;Lt7/a;)V", "T", "Landroid/animation/Animator;", "M", "(Landroid/view/View;JJ)Landroid/animation/Animator;", "N", "Lm3/e;", "q", "Le7/g;", "B", "()Lm3/e;", "bus", "Ly4/e;", "L", "()Ly4/e;", "dialogLaunchGuard", "Landroidx/navigation/NavController;", "s", "Landroidx/navigation/NavController;", "navController", "Landroid/view/ViewGroup;", "t", "Landroid/view/ViewGroup;", "dialogContainer", "u", "hostContainer", "v", "J", "code", "w", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TvDialogActivity extends SymbioticActivity implements DialogInterface {

    /* JADX INFO: renamed from: x */
    public static final AsyncLoggerDecorator f25199x = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(TvDialogActivity.class)));

    /* JADX INFO: renamed from: y */
    @AttrRes
    public static final int f25200y = C8495b.f33136j0;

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
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroidx/activity/OnBackPressedCallback;", "Le7/E;", "a", "(Landroidx/activity/OnBackPressedCallback;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6844b extends Lambda implements Function1<OnBackPressedCallback, Unit> {
        public C6844b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m23930a(OnBackPressedCallback addCallback) {
            Intrinsics3.m34267g(addCallback, "$this$addCallback");
            TvDialogActivity.this.m23929a();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OnBackPressedCallback onBackPressedCallback) {
            m23930a(onBackPressedCallback);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$c */
    /* JADX INFO: compiled from: TvDialogActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/ViewGroup;", "it", "Le7/E;", "a", "(Landroid/view/ViewGroup;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6845c extends Lambda implements Function1<ViewGroup, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f25209i;

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$c$a */
        /* JADX INFO: compiled from: TvDialogActivity.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvDialogActivity f25210e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ long f25211i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TvDialogActivity tvDialogActivity, long j10) {
                super(0);
                this.f25210e = tvDialogActivity;
                this.f25211i = j10;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Animation.m29559h(Animation.f32811a, new View[]{this.f25210e.hostContainer}, false, 0L, 6, null);
                this.f25210e.m23915B().mo35001a(Reflection.m34216b(TvDialogOpenAnimationFinishedEvent.class), new TvDialogOpenAnimationFinishedEvent(this.f25211i));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6845c(long j10) {
            super(1);
            this.f25209i = j10;
        }

        /* JADX INFO: renamed from: a */
        public final void m23931a(ViewGroup it) {
            Intrinsics3.m34267g(it, "it");
            TvDialogActivity tvDialogActivity = TvDialogActivity.this;
            TvDialogActivity.m23922S(tvDialogActivity, it, false, 0L, 0L, null, new a(tvDialogActivity, this.f25209i), 30, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ViewGroup viewGroup) {
            m23931a(viewGroup);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$d */
    /* JADX INFO: compiled from: TvDialogActivity.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6846d extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
        public C6846d(Object obj) {
            super(0, obj, TvDialogActivity.class, "dismiss", "dismiss()V", 0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((TvDialogActivity) this.receiver).dismiss();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$e */
    /* JADX INFO: compiled from: TvDialogActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6847e extends Lambda implements InterfaceC10177a<Unit> {
        public C6847e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvDialogActivity.this.m23926P();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$j */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6852j extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f25217e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6852j(String str) {
            super(0);
            this.f25217e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f25217e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$k */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6853k extends Lambda implements InterfaceC10177a<DialogLaunchGuard> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f25218e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6853k(String str) {
            super(0);
            this.f25218e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, y4.e] */
        @Override // p488t7.InterfaceC10177a
        public final DialogLaunchGuard invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(DialogLaunchGuard.class), this.f25218e);
        }
    }

    public TvDialogActivity() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C6852j(null));
        this.dialogLaunchGuard = LazyJVM.m27662b(new C6853k(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public final Bus m23915B() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: L */
    private final DialogLaunchGuard m23919L() {
        return (DialogLaunchGuard) this.dialogLaunchGuard.getValue();
    }

    /* JADX INFO: renamed from: O */
    private final void m23920O() {
        if (getIntent().hasExtra("dialog_source_view_hash")) {
            m23919L().m40398b(Integer.valueOf(getIntent().getIntExtra("dialog_source_view_hash", 0)));
            getIntent().removeExtra("dialog_source_view_hash");
        }
    }

    /* JADX INFO: renamed from: Q */
    private final boolean m23921Q() {
        TypedValue typedValue = new TypedValue();
        Resources.Theme theme = getApplicationContext().getTheme();
        int i10 = f25200y;
        if (theme.resolveAttribute(i10, typedValue, true)) {
            setTheme(typedValue.data);
            return true;
        }
        f25199x.warn("Can't resolve the " + i10 + " attribute, finish and return");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S */
    public static /* synthetic */ void m23922S(TvDialogActivity tvDialogActivity, View view, boolean z9, long j10, long j11, InterfaceC10177a interfaceC10177a, InterfaceC10177a interfaceC10177a2, int i10, Object obj) {
        tvDialogActivity.m23927R(view, (i10 & 2) != 0 ? false : z9, (i10 & 4) != 0 ? 250L : j10, (i10 & 8) != 0 ? 0L : j11, (i10 & 16) != 0 ? null : interfaceC10177a, (i10 & 32) == 0 ? interfaceC10177a2 : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: U */
    public static /* synthetic */ void m23923U(TvDialogActivity tvDialogActivity, View view, boolean z9, long j10, long j11, InterfaceC10177a interfaceC10177a, InterfaceC10177a interfaceC10177a2, int i10, Object obj) {
        tvDialogActivity.m23928T(view, (i10 & 2) != 0 ? false : z9, (i10 & 4) != 0 ? 250L : j10, (i10 & 8) != 0 ? 0L : j11, (i10 & 16) != 0 ? null : interfaceC10177a, (i10 & 32) == 0 ? interfaceC10177a2 : null);
    }

    /* JADX INFO: renamed from: M */
    public final Animator m23924M(View view, long duration, long startDelay) {
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "translationX", view.getWidth(), 0.0f).setDuration(duration);
        duration2.setStartDelay(startDelay);
        Intrinsics3.m34266f(duration2, "apply(...)");
        return duration2;
    }

    /* JADX INFO: renamed from: N */
    public final Animator m23925N(View view, long duration, long startDelay) {
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "translationX", 0.0f, view.getWidth()).setDuration(duration);
        duration2.setStartDelay(startDelay);
        Intrinsics3.m34266f(duration2, "apply(...)");
        return duration2;
    }

    /* JADX INFO: renamed from: P */
    public final void m23926P() {
        m23920O();
        finish();
    }

    /* JADX INFO: renamed from: R */
    public final void m23927R(View view, boolean enableView, long duration, long startDelay, InterfaceC10177a<Unit> doOnStart, InterfaceC10177a<Unit> doOnEnd) {
        if (enableView) {
            view.setEnabled(true);
        }
        Animator animatorM23924M = m23924M(view, duration, startDelay);
        animatorM23924M.addListener(new C6848f(doOnStart));
        animatorM23924M.addListener(new C6849g(doOnEnd));
        animatorM23924M.start();
    }

    /* JADX INFO: renamed from: T */
    public final void m23928T(View view, boolean enableView, long duration, long startDelay, InterfaceC10177a<Unit> doOnStart, InterfaceC10177a<Unit> doOnEnd) {
        if (enableView) {
            view.setEnabled(true);
        }
        Animator animatorM23925N = m23925N(view, duration, startDelay);
        animatorM23925N.addListener(new C6850h(doOnStart));
        animatorM23925N.addListener(new C6851i(doOnEnd));
        animatorM23925N.start();
    }

    /* JADX INFO: renamed from: a */
    public void m23929a() {
        NavController navController = this.navController;
        if (navController == null || !navController.popBackStack()) {
            dismiss();
        }
    }

    @Override // p539y4.DialogInterface
    public void dismiss() {
        Unit unit;
        m23915B().mo35001a(Reflection.m34216b(TvDialogCloseEvent.class), new TvDialogCloseEvent(this.code));
        Animation.m29562l(Animation.f32811a, new View[]{this.hostContainer}, false, 0L, null, 14, null);
        ViewGroup viewGroup = this.dialogContainer;
        if (viewGroup != null) {
            m23923U(this, viewGroup, false, 0L, 0L, null, new C6847e(), 30, null);
            unit = Unit.f31232a;
        } else {
            unit = null;
        }
        if (unit == null) {
            m23926P();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (isFinishing()) {
            m23920O();
        }
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: r */
    public void mo11517r(Bundle savedInstanceState) {
        NavInflater navInflater;
        NavGraph navGraphInflate;
        super.mo11517r(savedInstanceState);
        OnBackPressedDispatcher onBackPressedDispatcher = getOnBackPressedDispatcher();
        Intrinsics3.m34266f(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
        OnBackPressedDispatcher4.addCallback$default(onBackPressedDispatcher, this, false, new C6844b(), 2, null);
        if (!m23921Q()) {
            finish();
            return;
        }
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        setContentView(C8500g.f33248B);
        int intExtra = getIntent().getIntExtra("graph", 0);
        long longExtra = getIntent().getLongExtra("timestamp", -1L);
        this.code = longExtra;
        Bundle bundleExtra = getIntent().getBundleExtra("start_destination_args");
        int intExtra2 = getIntent().getIntExtra("start_destination_id", 0);
        if (intExtra == 0) {
            finish();
            return;
        }
        this.dialogContainer = (ViewGroup) findViewById(C8499f.f33228h);
        this.hostContainer = (ViewGroup) findViewById(C8499f.f33241u);
        NavController navControllerFindNavController = Activity.findNavController(this, C8499f.f33200K);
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
            ListenerExtensions.m13000b(viewGroup, new C6845c(longExtra));
        }
        m23915B().mo35001a(Reflection.m34216b(TvDialogCreatedEvent.class), new TvDialogCreatedEvent(new C6846d(this), longExtra));
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogActivity$f */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m34209d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Le7/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnStart$$inlined$addListener$default$1", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6848f implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC10177a f25213a;

        public C6848f(InterfaceC10177a interfaceC10177a) {
            this.f25213a = interfaceC10177a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            InterfaceC10177a interfaceC10177a = this.f25213a;
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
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
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m34209d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Le7/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnEnd$$inlined$addListener$default$1", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6849g implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC10177a f25214a;

        public C6849g(InterfaceC10177a interfaceC10177a) {
            this.f25214a = interfaceC10177a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            InterfaceC10177a interfaceC10177a = this.f25214a;
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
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
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m34209d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Le7/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnStart$$inlined$addListener$default$1", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6850h implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC10177a f25215a;

        public C6850h(InterfaceC10177a interfaceC10177a) {
            this.f25215a = interfaceC10177a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            InterfaceC10177a interfaceC10177a = this.f25215a;
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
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
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m34209d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Le7/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnEnd$$inlined$addListener$default$1", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6851i implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC10177a f25216a;

        public C6851i(InterfaceC10177a interfaceC10177a) {
            this.f25216a = interfaceC10177a;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            InterfaceC10177a interfaceC10177a = this.f25216a;
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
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
