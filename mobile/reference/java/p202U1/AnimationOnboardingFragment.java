package p202U1;

import android.animation.Animator;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.RawRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p298ui.activity.MainActivity;
import com.adguard.android.p298ui.viewmodel.onboarding.OnboardingViewModel;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.animation.LottieAnimationView;
import p152P1.BackButtonTelemetryTrackingFragment;
import p315e.C7990f;
import p323e7.Lazy5;
import p323e7.Unit;
import p343g5.Navigation2;
import p488t7.InterfaceC10177a;
import p506v3.ViewModelFactory;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: U1.a, reason: use source file name */
/* JADX INFO: compiled from: AnimationOnboardingFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0001>B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0013H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00102\b\b\u0001\u0010\u0017\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0010H\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R\u001b\u0010%\u001a\u00020 8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R$\u0010-\u001a\u0004\u0018\u00010&8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00101\u001a\u0004\u0018\u00010&8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b.\u0010(\u001a\u0004\b/\u0010*\"\u0004\b0\u0010,R$\u00109\u001a\u0004\u0018\u0001028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006?"}, m34209d2 = {"LU1/a;", "LP1/j;", "", "fragmentLayoutId", "<init>", "(I)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlin/Function0;", "payload", "I", "(Lt7/a;)V", "animationId", "J", "D", "()V", "", "clickable", "K", "(Z)V", "m", "Lcom/adguard/android/ui/viewmodel/onboarding/a;", "n", "Le7/g;", "H", "()Lcom/adguard/android/ui/viewmodel/onboarding/a;", "sharedVm", "Landroid/widget/Button;", "o", "Landroid/widget/Button;", "E", "()Landroid/widget/Button;", "setNegativeButton", "(Landroid/widget/Button;)V", "negativeButton", "p", "F", "setPositiveButton", "positiveButton", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "q", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "G", "()Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "setPositiveButtonPreloader", "(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V", "positiveButtonPreloader", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;", "r", "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;", "animationView", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AnimationOnboardingFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final int fragmentLayoutId;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 sharedVm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(OnboardingViewModel.class), new d(this), new e(null, this), new c(null));

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Button negativeButton;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Button positiveButton;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public AnimationView positiveButtonPreloader;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public LottieAnimationView animationView;

    /* JADX INFO: renamed from: U1.a$a */
    /* JADX INFO: compiled from: AnimationOnboardingFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"LU1/a$a;", "Landroid/animation/Animator$AnimatorListener;", "Lkotlin/Function0;", "Le7/E;", "payload", "<init>", "(LU1/a;Lt7/a;)V", "Landroid/animation/Animator;", "animator", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationCancel", "onAnimationRepeat", "animation", "onAnimationEnd", "a", "Lt7/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final InterfaceC10177a<Unit> payload;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AnimationOnboardingFragment f10278b;

        public a(AnimationOnboardingFragment animationOnboardingFragment, InterfaceC10177a<Unit> payload) {
            Intrinsics3.m34267g(payload, "payload");
            this.f10278b = animationOnboardingFragment;
            this.payload = payload;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            Intrinsics3.m34267g(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics3.m34267g(animation, "animation");
            this.payload.invoke();
            LottieAnimationView lottieAnimationView = this.f10278b.animationView;
            if (lottieAnimationView != null) {
                lottieAnimationView.m24601v(this);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            Intrinsics3.m34267g(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Intrinsics3.m34267g(animator, "animator");
        }
    }

    /* JADX INFO: renamed from: U1.a$b */
    /* JADX INFO: compiled from: AnimationOnboardingFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC10177a<Unit> f10280i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC10177a<Unit> interfaceC10177a) {
            super(0);
            this.f10280i = interfaceC10177a;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationOnboardingFragment.this.m11741K(true);
            this.f10280i.invoke();
        }
    }

    /* JADX INFO: renamed from: U1.a$c */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10281e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f10281e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10281e, false);
        }
    }

    /* JADX INFO: renamed from: U1.a$d */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10282e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Fragment fragment) {
            super(0);
            this.f10282e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.f10282e.requireActivity().getViewModelStore();
            Intrinsics3.m34266f(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: U1.a$e */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f10283e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Fragment f10284i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC10177a interfaceC10177a, Fragment fragment) {
            super(0);
            this.f10283e = interfaceC10177a;
            this.f10284i = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f10283e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            CreationExtras defaultViewModelCreationExtras = this.f10284i.requireActivity().getDefaultViewModelCreationExtras();
            Intrinsics3.m34266f(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    public AnimationOnboardingFragment(int i10) {
        this.fragmentLayoutId = i10;
    }

    /* JADX INFO: renamed from: D */
    public final void m11734D() {
        Context context = getContext();
        boolean zM23630A = context != null ? m11738H().m23630A(context) : false;
        m11738H().m23638I();
        Navigation2 navigation2 = Navigation2.f32346a;
        FragmentActivity activity = getActivity();
        Bundle bundle = new Bundle();
        bundle.putBoolean("start_protection", zM23630A);
        Unit unit = Unit.f31232a;
        Navigation2.m29032x(navigation2, activity, MainActivity.class, bundle, null, null, 0, 56, null);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final Button getNegativeButton() {
        return this.negativeButton;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final Button getPositiveButton() {
        return this.positiveButton;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final AnimationView getPositiveButtonPreloader() {
        return this.positiveButtonPreloader;
    }

    /* JADX INFO: renamed from: H */
    public final OnboardingViewModel m11738H() {
        return (OnboardingViewModel) this.sharedVm.getValue();
    }

    /* JADX INFO: renamed from: I */
    public final void m11739I(InterfaceC10177a<Unit> payload) {
        Intrinsics3.m34267g(payload, "payload");
        m11741K(false);
        b bVar = new b(payload);
        LottieAnimationView lottieAnimationView = this.animationView;
        if (lottieAnimationView == null) {
            bVar.invoke();
            return;
        }
        if (!((lottieAnimationView != null ? lottieAnimationView.getAnimationStrategy() : null) instanceof LottieAnimationView.AbstractC6932c.a)) {
            bVar.invoke();
        } else {
            lottieAnimationView.m24587g(new a(this, bVar));
            lottieAnimationView.m24201O();
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m11740J(@RawRes int animationId) {
        LottieAnimationView lottieAnimationView = this.animationView;
        if (lottieAnimationView == null) {
            return;
        }
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation(animationId);
        }
        LottieAnimationView lottieAnimationView2 = this.animationView;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.m24196H();
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m11741K(boolean clickable) {
        Button button = this.positiveButton;
        if (button != null) {
            button.setClickable(clickable);
        }
        Button button2 = this.negativeButton;
        if (button2 == null) {
            return;
        }
        button2.setClickable(clickable);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(this.fragmentLayoutId, container, false);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.positiveButton = (Button) view.findViewById(C7990f.f27617F1);
        this.negativeButton = (Button) view.findViewById(C7990f.f27595D1);
        this.positiveButtonPreloader = (AnimationView) view.findViewById(C7990f.f28087v7);
        this.animationView = (LottieAnimationView) view.findViewById(C7990f.f27866b7);
    }
}
