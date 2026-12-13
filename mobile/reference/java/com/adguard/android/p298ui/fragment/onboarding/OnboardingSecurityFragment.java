package com.adguard.android.p298ui.fragment.onboarding;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import com.adguard.android.p298ui.activity.PromoActivity;
import com.adguard.android.p298ui.fragment.onboarding.OnboardingSecurityFragment;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.Arrays;
import p202U1.AnimationOnboardingFragment;
import p225W4.VisibilityExtensions;
import p315e.C7986b;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7995k;
import p315e.C7996l;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p376j5.CustomizableLinkMovementMethod;
import p488t7.InterfaceC10177a;
import p528x3.BundleExtensions;
import p538y3.ColorExtensions;
import p544z.EventName2;
import p544z.EventRefererPage;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: OnboardingSecurityFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J!\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u001b\u0010\u0017\u001a\u00020\u0006*\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;", "LU1/a;", "<init>", "()V", "", "functionalityAvailable", "Le7/E;", "U", "(Z)V", "R", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "Q", "()Lz/e;", "onResume", "browsingSecurity", "T", "Landroid/widget/TextView;", "W", "(Landroid/widget/TextView;Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class OnboardingSecurityFragment extends AnimationOnboardingFragment {

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment$a */
    /* JADX INFO: compiled from: OnboardingSecurityFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "functionalityAvailable", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4973a extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TextView f17456i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment$a$a */
        /* JADX INFO: compiled from: OnboardingSecurityFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
            public a(Object obj) {
                super(0, obj, OnboardingSecurityFragment.class, "navigateToPromo", "navigateToPromo()V", 0);
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((OnboardingSecurityFragment) this.receiver).m18436R();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4973a(TextView textView) {
            super(1);
            this.f17456i = textView;
        }

        /* JADX INFO: renamed from: a */
        public final void m18443a(boolean z9) {
            OnboardingSecurityFragment.this.m18438U(z9);
            OnboardingSecurityFragment onboardingSecurityFragment = OnboardingSecurityFragment.this;
            TextView note = this.f17456i;
            Intrinsics3.m34266f(note, "$note");
            onboardingSecurityFragment.m18442W(note, z9);
            TextView textView = this.f17456i;
            TextView note2 = this.f17456i;
            Intrinsics3.m34266f(note2, "$note");
            textView.setMovementMethod(new CustomizableLinkMovementMethod(note2, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[]{Tuples3.m27680a("showPromoActivity", new a(OnboardingSecurityFragment.this))}));
            TextView textView2 = this.f17456i;
            Context context = textView2.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            textView2.setLinkTextColor(ColorExtensions.m40365a(context, C7986b.f27271E));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m18443a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment$b */
    /* JADX INFO: compiled from: OnboardingSecurityFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4974b implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f17457a;

        public C4974b(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f17457a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f17457a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f17457a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment$c */
    /* JADX INFO: compiled from: OnboardingSecurityFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4975c extends Lambda implements InterfaceC10177a<Unit> {
        public C4975c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (!OnboardingSecurityFragment.this.m11738H().m23662v()) {
                FragmentActivity activity = OnboardingSecurityFragment.this.getActivity();
                if (activity == null) {
                    return;
                }
                Navigation2 navigation2 = Navigation2.f32346a;
                Bundle bundle = new Bundle();
                OnboardingSecurityFragment onboardingSecurityFragment = OnboardingSecurityFragment.this;
                bundle.putBoolean("promo_shown", true);
                BundleExtensions.m39803i(bundle, onboardingSecurityFragment.mo9433c());
                Unit unit = Unit.f31232a;
                Navigation2.m29032x(navigation2, activity, PromoActivity.class, bundle, null, null, 0, 56, null);
            }
            FragmentActivity activity2 = OnboardingSecurityFragment.this.getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        }
    }

    public OnboardingSecurityFragment() {
        super(C7991g.f28345h1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final void m18436R() {
        Navigation2.m29032x(Navigation2.f32346a, getContext(), PromoActivity.class, BundleExtensions.m39803i(new Bundle(), mo9433c()), null, null, 0, 56, null);
    }

    /* JADX INFO: renamed from: S */
    public static final void m18437S(OnboardingSecurityFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m11738H().m7880a(EventName2.SkipDangerousWebsitesBlockingClick, this$0.mo9433c());
        this$0.m18441T(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public final void m18438U(final boolean functionalityAvailable) {
        Button positiveButton = getPositiveButton();
        if (positiveButton != null) {
            positiveButton.setOnClickListener(new View.OnClickListener() { // from class: U1.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OnboardingSecurityFragment.m18439V(this.f10298e, functionalityAvailable, view);
                }
            });
            positiveButton.setText(C7996l.f30730zg);
        }
    }

    /* JADX INFO: renamed from: V */
    public static final void m18439V(OnboardingSecurityFragment this$0, boolean z9, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m11738H().m7880a(EventName2.EnableDangerousWebsitesBlockingClick, this$0.mo9433c());
        if (z9) {
            this$0.m18441T(true);
        } else {
            this$0.m18436R();
        }
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.TuneAppDangerousWebsitesBlockingScreen;
    }

    /* JADX INFO: renamed from: T */
    public final void m18441T(boolean browsingSecurity) {
        m11738H().m23640K(browsingSecurity);
        m11738H().m23650j();
        m11739I(new C4975c());
    }

    /* JADX INFO: renamed from: W */
    public final void m18442W(TextView textView, boolean z9) {
        Context context = textView.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i10 = C7996l.f28558Ag;
        textView.setText(i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{"showPromoActivity"}, 1)), 63));
        if (z9) {
            VisibilityExtensions.m13034a(textView, true);
        } else {
            VisibilityExtensions.m13036c(textView);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        m11740J(C7995k.f28530m);
        super.onResume();
        m11738H().m23632C();
    }

    @Override // p202U1.AnimationOnboardingFragment, p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        TextView textView = (TextView) view.findViewById(C7990f.f27820X6);
        m18438U(m11738H().getFunctionalityAvailable());
        Button negativeButton = getNegativeButton();
        if (negativeButton != null) {
            negativeButton.setOnClickListener(new View.OnClickListener() { // from class: U1.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    OnboardingSecurityFragment.m18437S(this.f10297e, view2);
                }
            });
        }
        RealTimeLiveData<Boolean> realTimeLiveDataM23658r = m11738H().m23658r();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM23658r.observe(viewLifecycleOwner, new C4974b(new C4973a(textView)));
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m11738H(), null, 1, null);
    }
}
