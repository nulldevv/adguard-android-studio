package com.adguard.android.p298ui.fragment.onboarding;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.adguard.android.p298ui.fragment.onboarding.OnboardingYoutubeFragment;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import p202U1.AnimationOnboardingFragment;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7995k;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p528x3.BundleExtensions;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: OnboardingYoutubeFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0003¨\u0006\u0010"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/onboarding/OnboardingYoutubeFragment;", "LU1/a;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "N", "()Lz/e;", "onResume", "P", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class OnboardingYoutubeFragment extends AnimationOnboardingFragment {

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingYoutubeFragment$a */
    /* JADX INFO: compiled from: OnboardingYoutubeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4996a extends Lambda implements InterfaceC10177a<Unit> {
        public C4996a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OnboardingYoutubeFragment.this.m14045o(C7990f.f27915g0, BundleExtensions.m39803i(new Bundle(), OnboardingYoutubeFragment.this.mo9433c()));
        }
    }

    public OnboardingYoutubeFragment() {
        super(C7991g.f28373l1);
    }

    /* JADX INFO: renamed from: O */
    public static final void m18504O(OnboardingYoutubeFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m18506P();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.TuneAppYoutubeAdBlockingScreen;
    }

    /* JADX INFO: renamed from: P */
    public final void m18506P() {
        m11739I(new C4996a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        m11740J(C7995k.f28534q);
        super.onResume();
    }

    @Override // p202U1.AnimationOnboardingFragment, p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Button positiveButton = getPositiveButton();
        if (positiveButton != null) {
            positiveButton.setOnClickListener(new View.OnClickListener() { // from class: U1.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    OnboardingYoutubeFragment.m18504O(this.f10311e, view2);
                }
            });
        }
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m11738H(), null, 1, null);
    }
}
