package com.adguard.android.p298ui.fragment.onboarding;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.adguard.android.p298ui.fragment.onboarding.OnboardingSearchAdsFragment;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import p202U1.AnimationOnboardingFragment;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7995k;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p528x3.BundleExtensions;
import p544z.EventName2;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: OnboardingSearchAdsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;", "LU1/a;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "O", "()Lz/e;", "onResume", "", "filterSearchAds", "R", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class OnboardingSearchAdsFragment extends AnimationOnboardingFragment {

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingSearchAdsFragment$a */
    /* JADX INFO: compiled from: OnboardingSearchAdsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4972a extends Lambda implements InterfaceC10177a<Unit> {
        public C4972a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OnboardingSearchAdsFragment.this.m14045o(C7990f.f27835Z, BundleExtensions.m39803i(new Bundle(), OnboardingSearchAdsFragment.this.mo9433c()));
        }
    }

    public OnboardingSearchAdsFragment() {
        super(C7991g.f28338g1);
    }

    /* JADX INFO: renamed from: P */
    public static final void m18427P(OnboardingSearchAdsFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m18430R(true);
    }

    /* JADX INFO: renamed from: Q */
    public static final void m18428Q(OnboardingSearchAdsFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m18430R(false);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.TuneAppAdBlockingScreen;
    }

    /* JADX INFO: renamed from: R */
    public final void m18430R(boolean filterSearchAds) {
        m11738H().m23642M(filterSearchAds);
        m11738H().m7880a(filterSearchAds ? EventName2.EnableAdBlockingClick : EventName2.SkipAdBlockingClick, mo9433c());
        m11739I(new C4972a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        m11740J(C7995k.f28529l);
        super.onResume();
    }

    @Override // p202U1.AnimationOnboardingFragment, p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Button positiveButton = getPositiveButton();
        if (positiveButton != null) {
            positiveButton.setOnClickListener(new View.OnClickListener() { // from class: U1.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    OnboardingSearchAdsFragment.m18427P(this.f10295e, view2);
                }
            });
        }
        Button negativeButton = getNegativeButton();
        if (negativeButton != null) {
            negativeButton.setOnClickListener(new View.OnClickListener() { // from class: U1.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    OnboardingSearchAdsFragment.m18428Q(this.f10296e, view2);
                }
            });
        }
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m11738H(), null, 1, null);
    }
}
