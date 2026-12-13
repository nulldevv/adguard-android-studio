package com.adguard.android.p298ui.fragment.onboarding;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import com.adguard.android.p298ui.fragment.onboarding.OnboardingAnnoyancesFragment;
import com.adguard.android.p298ui.viewmodel.onboarding.OnboardingViewModel;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.List;
import p026C5.C0280c;
import p202U1.AnimationOnboardingFragment;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7995k;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p437p0.LocalizationManager;
import p438p1.FilterWithMeta;
import p488t7.InterfaceC10177a;
import p494u2.RelatedToAnnoyanceFiltersConsent;
import p494u2.RelatedToAnnoyanceFiltersConsentExtensions4;
import p506v3.DI;
import p528x3.BundleExtensions;
import p544z.EventName2;
import p544z.EventRefererPage;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: OnboardingAnnoyancesFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;", "LU1/a;", "Lu2/f;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "P", "()Lz/e;", "onResume", "", "blockAnnoyances", "S", "(Z)V", "Lp0/a;", "s", "Le7/g;", "Q", "()Lp0/a;", "localizationManager", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class OnboardingAnnoyancesFragment extends AnimationOnboardingFragment implements RelatedToAnnoyanceFiltersConsent {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy5 localizationManager;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$a */
    /* JADX INFO: compiled from: OnboardingAnnoyancesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4960a extends Lambda implements Function1<Boolean, Unit> {
        public C4960a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18383a(boolean z9) {
            OnboardingAnnoyancesFragment.this.m18382S(true);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m18383a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b */
    /* JADX INFO: compiled from: OnboardingAnnoyancesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/onboarding/a$a;", "config", "Le7/E;", "b", "(Lcom/adguard/android/ui/viewmodel/onboarding/a$a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4961b extends Lambda implements Function1<OnboardingViewModel.a, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b$a */
        /* JADX INFO: compiled from: OnboardingAnnoyancesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OnboardingAnnoyancesFragment f17436e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OnboardingAnnoyancesFragment onboardingAnnoyancesFragment) {
                super(0);
                this.f17436e = onboardingAnnoyancesFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f17436e.m11738H().m23639J(false);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b$b */
        /* JADX INFO: compiled from: OnboardingAnnoyancesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OnboardingAnnoyancesFragment f17437e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(OnboardingAnnoyancesFragment onboardingAnnoyancesFragment) {
                super(0);
                this.f17437e = onboardingAnnoyancesFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f17437e.m11738H().m7880a(EventName2.EnableAnnoyanceFilterClick, this.f17437e.mo9433c());
                this.f17437e.m11738H().m23649i();
                this.f17437e.m11738H().m23632C();
            }
        }

        public C4961b() {
            super(1);
        }

        /* JADX INFO: renamed from: c */
        public static final void m18385c(OnboardingAnnoyancesFragment this$0, OnboardingViewModel.a config, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(config, "$config");
            this$0.m11738H().m7880a(EventName2.EnableAnnoyanceBlockingClick, this$0.mo9433c());
            if (config.m23668b().isEmpty()) {
                this$0.m11738H().m23632C();
                return;
            }
            C0280c c0280c = new C0280c(this$0.getActivity());
            List<FilterWithMeta> listM23668b = config.m23668b();
            String filterPolicy = config.getFilterPolicy();
            LocalizationManager localizationManagerM18381Q = this$0.m18381Q();
            Intrinsics3.m34264d(view);
            RelatedToAnnoyanceFiltersConsentExtensions4.m38293e(this$0, c0280c, listM23668b, filterPolicy, localizationManagerM18381Q, view, (64 & 32) != 0 ? RelatedToAnnoyanceFiltersConsentExtensions4.a.f40148e : new a(this$0), (64 & 64) != 0 ? RelatedToAnnoyanceFiltersConsentExtensions4.b.f40149e : null, new b(this$0));
        }

        /* JADX INFO: renamed from: b */
        public final void m18386b(final OnboardingViewModel.a config) {
            Intrinsics3.m34267g(config, "config");
            Button positiveButton = OnboardingAnnoyancesFragment.this.getPositiveButton();
            if (positiveButton != null) {
                final OnboardingAnnoyancesFragment onboardingAnnoyancesFragment = OnboardingAnnoyancesFragment.this;
                positiveButton.setOnClickListener(new View.OnClickListener() { // from class: U1.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        OnboardingAnnoyancesFragment.C4961b.m18385c(onboardingAnnoyancesFragment, config, view);
                    }
                });
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OnboardingViewModel.a aVar) {
            m18386b(aVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$c */
    /* JADX INFO: compiled from: OnboardingAnnoyancesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4962c implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f17438a;

        public C4962c(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f17438a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f17438a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f17438a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$d */
    /* JADX INFO: compiled from: OnboardingAnnoyancesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4963d extends Lambda implements InterfaceC10177a<Unit> {
        public C4963d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OnboardingAnnoyancesFragment.this.m14045o(!OnboardingAnnoyancesFragment.this.m11738H().getDisableYoutubePlayer() ? C7990f.f27802W : C7990f.f27791V, BundleExtensions.m39803i(new Bundle(), OnboardingAnnoyancesFragment.this.mo9433c()));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4964e extends Lambda implements InterfaceC10177a<LocalizationManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17440e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4964e(String str) {
            super(0);
            this.f17440e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p0.a] */
        @Override // p488t7.InterfaceC10177a
        public final LocalizationManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(LocalizationManager.class), this.f17440e);
        }
    }

    public OnboardingAnnoyancesFragment() {
        super(C7991g.f28317d1);
        DI di = DI.f41138a;
        this.localizationManager = LazyJVM.m27662b(new C4964e(null));
    }

    /* JADX INFO: renamed from: R */
    public static final void m18379R(OnboardingAnnoyancesFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m11738H().m7880a(EventName2.SkipAnnoyanceBlockingClick, this$0.mo9433c());
        this$0.m18382S(false);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.TuneAppAnnoyanceBlockingScreen;
    }

    /* JADX INFO: renamed from: Q */
    public final LocalizationManager m18381Q() {
        return (LocalizationManager) this.localizationManager.getValue();
    }

    /* JADX INFO: renamed from: S */
    public final void m18382S(boolean blockAnnoyances) {
        m11738H().m23639J(blockAnnoyances);
        m11739I(new C4963d());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        m11740J(C7995k.f28518a);
        super.onResume();
    }

    @Override // p202U1.AnimationOnboardingFragment, p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Button negativeButton = getNegativeButton();
        if (negativeButton != null) {
            negativeButton.setOnClickListener(new View.OnClickListener() { // from class: U1.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    OnboardingAnnoyancesFragment.m18379R(this.f10285e, view2);
                }
            });
        }
        m11738H().m23631B();
        RealTimeLiveData<Boolean> realTimeLiveDataM23658r = m11738H().m23658r();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM23658r.observe(viewLifecycleOwner, new C4962c(new C4960a()));
        RealTimeLiveData<OnboardingViewModel.a> realTimeLiveDataM23653m = m11738H().m23653m();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        realTimeLiveDataM23653m.observe(viewLifecycleOwner2, new C4962c(new C4961b()));
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m11738H(), null, 1, null);
    }
}
