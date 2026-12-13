package com.adguard.android.p298ui.fragment.onboarding;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.adguard.android.p298ui.activity.HttpsCaInstallationActivity;
import com.adguard.android.p298ui.fragment.onboarding.OnboardingHttpsFragment;
import com.adguard.android.p298ui.viewmodel.onboarding.OnboardingDisplayStrategy;
import p202U1.AnimationOnboardingFragment;
import p255Z4.NavigationFragment;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7995k;
import p323e7.Unit;
import p343g5.Navigation2;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: OnboardingHttpsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0003¨\u0006\u0016"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;", "LU1/a;", "<init>", "()V", "Le7/E;", "N", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "s", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class OnboardingHttpsFragment extends AnimationOnboardingFragment {

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingHttpsFragment$b */
    /* JADX INFO: compiled from: OnboardingHttpsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4966b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingHttpsFragment$b$a */
        /* JADX INFO: compiled from: OnboardingHttpsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f17443a;

            static {
                int[] iArr = new int[OnboardingDisplayStrategy.values().length];
                try {
                    iArr[OnboardingDisplayStrategy.Full.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f17443a = iArr;
            }
        }

        public C4966b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (a.f17443a[OnboardingHttpsFragment.this.m11738H().getStrategy().ordinal()] == 1) {
                NavigationFragment.m14040p(OnboardingHttpsFragment.this, C7990f.f27813X, null, 2, null);
            } else {
                OnboardingHttpsFragment.this.m11734D();
            }
        }
    }

    public OnboardingHttpsFragment() {
        super(C7991g.f28324e1);
    }

    /* JADX INFO: renamed from: N */
    private final void m18389N() {
        m11739I(new C4966b());
    }

    /* JADX INFO: renamed from: O */
    public static final void m18390O(OnboardingHttpsFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Navigation2.f32346a.m29056y(this$0, HttpsCaInstallationActivity.class, 148);
    }

    /* JADX INFO: renamed from: P */
    public static final void m18391P(OnboardingHttpsFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m18389N();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 148) {
            m18389N();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        m11740J(C7995k.f28519b);
        super.onResume();
    }

    @Override // p202U1.AnimationOnboardingFragment, p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Button positiveButton = getPositiveButton();
        if (positiveButton != null) {
            positiveButton.setOnClickListener(new View.OnClickListener() { // from class: U1.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    OnboardingHttpsFragment.m18390O(this.f10288e, view2);
                }
            });
        }
        Button negativeButton = getNegativeButton();
        if (negativeButton != null) {
            negativeButton.setOnClickListener(new View.OnClickListener() { // from class: U1.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    OnboardingHttpsFragment.m18391P(this.f10289e, view2);
                }
            });
        }
    }
}
