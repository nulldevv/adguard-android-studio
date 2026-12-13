package com.adguard.android.p298ui.fragment.onboarding;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.fragment.app.FragmentActivity;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import com.adguard.android.p298ui.fragment.onboarding.OnboardingVpnFragment;
import com.adguard.android.p298ui.viewmodel.onboarding.OnboardingDisplayStrategy;
import com.adguard.android.p298ui.viewmodel.onboarding.OnboardingViewModel;
import com.adguard.mobile.multikit.common.p300ui.activity.VpnPrepareActivity;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p202U1.AnimationOnboardingFragment;
import p215V4.VpnNotPreparedException;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7995k;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p385k3.AndroidVersion;
import p407m3.Bus;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p528x3.BundleExtensions;
import p544z.EventRefererPage;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: OnboardingVpnFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 #2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;", "LU1/a;", "<init>", "()V", "Le7/E;", "onResume", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "W", "()Lz/e;", "Lcom/adguard/android/ui/viewmodel/onboarding/a$b;", "configuration", "Y", "(Lcom/adguard/android/ui/viewmodel/onboarding/a$b;)V", "U", "Lm3/e;", "s", "Le7/g;", "A", "()Lm3/e;", "bus", "Lm3/N;", "t", "X", "()Lm3/N;", "threading", "", "u", "Z", "createVpnButtonApplied", "v", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class OnboardingVpnFragment extends AnimationOnboardingFragment {

    /* JADX INFO: renamed from: w */
    public static final Logger2 f17461w = LoggerFactory.f756a.m1215b(Reflection.m34216b(OnboardingVpnFragment.class));

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public boolean createVpnButtonApplied;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$b */
    /* JADX INFO: compiled from: OnboardingVpnFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4978b extends Lambda implements InterfaceC10177a<Unit> {
        public C4978b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView positiveButtonPreloader = OnboardingVpnFragment.this.getPositiveButtonPreloader();
            if (positiveButtonPreloader != null) {
                positiveButtonPreloader.m24170d();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$c */
    /* JADX INFO: compiled from: OnboardingVpnFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4979c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OnboardingViewModel.b f17466e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OnboardingVpnFragment f17467i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4979c(OnboardingViewModel.b bVar, OnboardingVpnFragment onboardingVpnFragment) {
            super(0);
            this.f17466e = bVar;
            this.f17467i = onboardingVpnFragment;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (!this.f17466e.getHttpsCaInstalled() && !AndroidVersion.f36465a.m33750g()) {
                this.f17467i.m14045o(C7990f.f27859b0, BundleExtensions.m39803i(new Bundle(), this.f17467i.mo9433c()));
            } else if (this.f17467i.m11738H().getStrategy() == OnboardingDisplayStrategy.Base) {
                this.f17467i.m11734D();
            } else {
                this.f17467i.m14045o(C7990f.f27871c0, BundleExtensions.m39803i(new Bundle(), this.f17467i.mo9433c()));
            }
            this.f17467i.createVpnButtonApplied = false;
            this.f17467i.m11738H().m23635F();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$d */
    /* JADX INFO: compiled from: OnboardingVpnFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/onboarding/a$b;", "it", "Le7/E;", "a", "(Lcom/adguard/android/ui/viewmodel/onboarding/a$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4980d extends Lambda implements Function1<OnboardingViewModel.b, Unit> {
        public C4980d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18468a(OnboardingViewModel.b bVar) {
            if (bVar == null) {
                return;
            }
            OnboardingVpnFragment.this.m18467Y(bVar);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OnboardingViewModel.b bVar) {
            m18468a(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$e */
    /* JADX INFO: compiled from: OnboardingVpnFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4981e extends Lambda implements InterfaceC10177a<Unit> {
        public C4981e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
                VpnPrepareActivity.Companion companion = VpnPrepareActivity.INSTANCE;
                Context context = OnboardingVpnFragment.this.getContext();
                if (context == null) {
                    return;
                }
                companion.m23809a(context, OnboardingVpnFragment.this.m18451A());
            } catch (Exception e10) {
                if (e10 instanceof VpnNotPreparedException) {
                    OnboardingVpnFragment.this.m18465U();
                } else {
                    OnboardingVpnFragment.f17461w.error("Error while creating of VPN", e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$f */
    /* JADX INFO: compiled from: OnboardingVpnFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4982f implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f17470a;

        public C4982f(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f17470a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f17470a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f17470a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4983g extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17471e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4983g(String str) {
            super(0);
            this.f17471e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f17471e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$h */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4984h extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17472e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4984h(String str) {
            super(0);
            this.f17472e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f17472e);
        }
    }

    public OnboardingVpnFragment() {
        super(C7991g.f28359j1);
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C4983g(null));
        this.threading = LazyJVM.m27662b(new C4984h(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public final Bus m18451A() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: V */
    public static final void m18461V(OnboardingVpnFragment this$0, FragmentActivity activity) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(activity, "$activity");
        Animation.f32811a.m29574o(new View[]{this$0.getPositiveButton(), this$0.getNegativeButton()}, true, new View[]{this$0.getPositiveButtonPreloader()}, false, this$0.new C4978b());
        this$0.m11738H().m23633D(activity);
    }

    /* JADX INFO: renamed from: X */
    private final Threading m18462X() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: Z */
    public static final void m18463Z(OnboardingVpnFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m18465U();
    }

    /* JADX INFO: renamed from: a0 */
    public static final void m18464a0(OnboardingVpnFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.createVpnButtonApplied = true;
        this$0.m18462X().getBackground().mo34931d(this$0.new C4981e());
    }

    /* JADX INFO: renamed from: U */
    public final void m18465U() {
        final FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: U1.p
            @Override // java.lang.Runnable
            public final void run() {
                OnboardingVpnFragment.m18461V(this.f10302e, activity);
            }
        });
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.AllowLocalVpn;
    }

    /* JADX INFO: renamed from: Y */
    public final void m18467Y(OnboardingViewModel.b configuration) {
        m11739I(new C4979c(configuration, this));
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        m11740J(C7995k.f28533p);
        super.onResume();
        if (this.createVpnButtonApplied) {
            m18465U();
        }
    }

    @Override // p202U1.AnimationOnboardingFragment, p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RealTimeLiveData<OnboardingViewModel.b> realTimeLiveDataM23665y = m11738H().m23665y();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM23665y.observe(viewLifecycleOwner, new C4982f(new C4980d()));
        Button negativeButton = getNegativeButton();
        if (negativeButton != null) {
            negativeButton.setOnClickListener(new View.OnClickListener() { // from class: U1.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    OnboardingVpnFragment.m18463Z(this.f10304e, view2);
                }
            });
        }
        Button positiveButton = getPositiveButton();
        if (positiveButton != null) {
            positiveButton.setOnClickListener(new View.OnClickListener() { // from class: U1.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    OnboardingVpnFragment.m18464a0(this.f10305e, view2);
                }
            });
        }
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m11738H(), null, 1, null);
    }
}
