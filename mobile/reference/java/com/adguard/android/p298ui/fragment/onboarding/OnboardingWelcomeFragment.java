package com.adguard.android.p298ui.fragment.onboarding;

import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import com.adguard.android.extension.CharSequenceExtensions;
import com.adguard.android.p298ui.activity.MainActivity;
import com.adguard.android.p298ui.fragment.onboarding.OnboardingWelcomeFragment;
import com.adguard.android.p298ui.viewmodel.onboarding.OnboardingDisplayStrategy;
import com.adguard.android.p298ui.viewmodel.onboarding.OnboardingViewModel;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructCTI;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.Arrays;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p225W4.ShadowExtensions2;
import p255Z4.NavigationTelemetryTrackingFragment;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p376j5.CustomizableLinkMovementMethod;
import p385k3.AndroidVersion;
import p488t7.InterfaceC10177a;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p544z.EventRefererPage;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: OnboardingWelcomeFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00142\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001c\u001a\n \u0015*\u0004\u0018\u00010\u001b0\u001b2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\n \u0015*\u0004\u0018\u00010\u001b0\u001b2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\n \u0015*\u0004\u0018\u00010\u001b0\u001b2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010#R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;", "LZ4/m;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "F", "()Lz/e;", "Landroid/widget/Button;", "kotlin.jvm.PlatformType", "H", "(Landroid/view/View;)Landroid/widget/Button;", "continueButton", "", "navigatedFromGeneralSettings", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;", "L", "(Landroid/view/View;Landroid/widget/Button;Z)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;", "J", "(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;", "M", "sourceView", "P", "(Landroid/view/View;)V", "O", "Lcom/adguard/android/ui/viewmodel/onboarding/a;", "k", "Le7/g;", "G", "()Lcom/adguard/android/ui/viewmodel/onboarding/a;", "vm", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "l", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "progress", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class OnboardingWelcomeFragment extends NavigationTelemetryTrackingFragment {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(OnboardingViewModel.class), new C4994j(this), new C4995k(null, this), new C4993i(null));

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public AnimationView progress;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$a */
    /* JADX INFO: compiled from: OnboardingWelcomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/onboarding/a$b;", "it", "Le7/E;", "a", "(Lcom/adguard/android/ui/viewmodel/onboarding/a$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4985a extends Lambda implements Function1<OnboardingViewModel.b, Unit> {
        public C4985a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18488a(OnboardingViewModel.b bVar) {
            if (bVar == null) {
                return;
            }
            if (OnboardingWelcomeFragment.this.m18474G().m23664x()) {
                OnboardingWelcomeFragment onboardingWelcomeFragment = OnboardingWelcomeFragment.this;
                TelemetryTrackingAssistant.DefaultImpls.m23792c(onboardingWelcomeFragment, onboardingWelcomeFragment.m18474G(), null, 1, null);
            }
            if (!bVar.getVpnPrepared() && bVar.getVpnMode()) {
                OnboardingWelcomeFragment.this.m14045o(C7990f.f27904f0, BundleExtensions.m39803i(new Bundle(), OnboardingWelcomeFragment.this.mo9433c()));
            } else if (!bVar.getHttpsCaInstalled() && !AndroidVersion.f36465a.m33750g()) {
                OnboardingWelcomeFragment.this.m14045o(C7990f.f27882d0, BundleExtensions.m39803i(new Bundle(), OnboardingWelcomeFragment.this.mo9433c()));
            } else if (OnboardingWelcomeFragment.this.m18474G().getStrategy() == OnboardingDisplayStrategy.Base) {
                OnboardingWelcomeFragment.this.m18474G().m23638I();
                Navigation2 navigation2 = Navigation2.f32346a;
                FragmentActivity activity = OnboardingWelcomeFragment.this.getActivity();
                Bundle bundle = new Bundle();
                bundle.putBoolean("start_protection", bVar.getVpnPrepared());
                Unit unit = Unit.f31232a;
                Navigation2.m29032x(navigation2, activity, MainActivity.class, bundle, null, null, 0, 56, null);
                FragmentActivity activity2 = OnboardingWelcomeFragment.this.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
            } else {
                OnboardingWelcomeFragment.this.m14045o(C7990f.f27893e0, BundleExtensions.m39803i(new Bundle(), OnboardingWelcomeFragment.this.mo9433c()));
            }
            OnboardingWelcomeFragment.this.m18474G().m23636G();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OnboardingViewModel.b bVar) {
            m18488a(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$b */
    /* JADX INFO: compiled from: OnboardingWelcomeFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4986b implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f17476a;

        public C4986b(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f17476a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f17476a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f17476a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$c */
    /* JADX INFO: compiled from: OnboardingWelcomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4987c extends Lambda implements InterfaceC10177a<Unit> {
        public C4987c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView animationView = OnboardingWelcomeFragment.this.progress;
            if (animationView == null) {
                Intrinsics3.m34284x("progress");
                animationView = null;
            }
            animationView.m24170d();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$d */
    /* JADX INFO: compiled from: OnboardingWelcomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4988d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructCTI f17479i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4988d(ConstructCTI constructCTI) {
            super(0);
            this.f17479i = constructCTI;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OnboardingWelcomeFragment onboardingWelcomeFragment = OnboardingWelcomeFragment.this;
            ConstructCTI this_apply = this.f17479i;
            Intrinsics3.m34266f(this_apply, "$this_apply");
            onboardingWelcomeFragment.m18486O(this_apply);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$e */
    /* JADX INFO: compiled from: OnboardingWelcomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4989e extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Button f17480e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OnboardingWelcomeFragment f17481i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4989e(Button button, OnboardingWelcomeFragment onboardingWelcomeFragment) {
            super(1);
            this.f17480e = button;
            this.f17481i = onboardingWelcomeFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m18489a(boolean z9) {
            this.f17480e.setEnabled(z9);
            this.f17481i.m18474G().m23645P(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m18489a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$f */
    /* JADX INFO: compiled from: OnboardingWelcomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4990f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructCTI f17483i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4990f(ConstructCTI constructCTI) {
            super(0);
            this.f17483i = constructCTI;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OnboardingWelcomeFragment onboardingWelcomeFragment = OnboardingWelcomeFragment.this;
            ConstructCTI this_apply = this.f17483i;
            Intrinsics3.m34266f(this_apply, "$this_apply");
            onboardingWelcomeFragment.m18487P(this_apply);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$g */
    /* JADX INFO: compiled from: OnboardingWelcomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4991g extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$g$a */
        /* JADX INFO: compiled from: OnboardingWelcomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OnboardingWelcomeFragment f17485e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OnboardingWelcomeFragment onboardingWelcomeFragment) {
                super(1);
                this.f17485e = onboardingWelcomeFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m18492c(OnboardingWelcomeFragment this$0, View view, Dialog dialog) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                TextView textView = (TextView) view.findViewById(C7990f.f28067t9);
                Context context = textView.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                int i10 = C7996l.f28858Hg;
                Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{this$0.m18474G().getPrivacyPolicyLink()}, 1)), 63);
                textView.setText(spannedFromHtml != null ? CharSequenceExtensions.m16438a(spannedFromHtml) : null);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }

            /* JADX INFO: renamed from: b */
            public final void m18493b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final OnboardingWelcomeFragment onboardingWelcomeFragment = this.f17485e;
                customView.m1806a(new ViewConfiguration() { // from class: U1.v
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        OnboardingWelcomeFragment.C4991g.a.m18492c(onboardingWelcomeFragment, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m18493b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$g$b */
        /* JADX INFO: compiled from: OnboardingWelcomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f17486e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$g$b$a */
            /* JADX INFO: compiled from: OnboardingWelcomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "a", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f17487e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m18495a(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f30627x5);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m18495a(buttons2);
                    return Unit.f31232a;
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m18494a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(a.f17487e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m18494a(buttons3);
                return Unit.f31232a;
            }
        }

        public C4991g() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18490a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f28900Ig);
            defaultDialog.m1298C(C7991g.f28300a5, new a(OnboardingWelcomeFragment.this));
            defaultDialog.m1296A(b.f17486e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m18490a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$h */
    /* JADX INFO: compiled from: OnboardingWelcomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4992h extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$h$a */
        /* JADX INFO: compiled from: OnboardingWelcomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OnboardingWelcomeFragment f17489e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OnboardingWelcomeFragment onboardingWelcomeFragment) {
                super(1);
                this.f17489e = onboardingWelcomeFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m18498c(OnboardingWelcomeFragment this$0, View view, Dialog dialog) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                TextView textView = (TextView) view.findViewById(C7990f.f28067t9);
                Context context = textView.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                int i10 = C7996l.f28942Jg;
                Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{this$0.m18474G().getPrivacyPolicyLink()}, 1)), 63);
                textView.setText(spannedFromHtml != null ? CharSequenceExtensions.m16438a(spannedFromHtml) : null);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }

            /* JADX INFO: renamed from: b */
            public final void m18499b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final OnboardingWelcomeFragment onboardingWelcomeFragment = this.f17489e;
                customView.m1806a(new ViewConfiguration() { // from class: U1.w
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        OnboardingWelcomeFragment.C4992h.a.m18498c(onboardingWelcomeFragment, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m18499b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$h$b */
        /* JADX INFO: compiled from: OnboardingWelcomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f17490e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$h$b$a */
            /* JADX INFO: compiled from: OnboardingWelcomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "a", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f17491e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m18501a(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f30627x5);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m18501a(buttons2);
                    return Unit.f31232a;
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m18500a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(a.f17491e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m18500a(buttons3);
                return Unit.f31232a;
            }
        }

        public C4992h() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18496a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f28984Kg);
            defaultDialog.m1298C(C7991g.f28356i5, new a(OnboardingWelcomeFragment.this));
            defaultDialog.m1296A(b.f17490e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m18496a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$i */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4993i extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17492e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4993i(String str) {
            super(0);
            this.f17492e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f17492e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4994j extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f17493e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4994j(Fragment fragment) {
            super(0);
            this.f17493e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.f17493e.requireActivity().getViewModelStore();
            Intrinsics3.m34266f(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4995k extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17494e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Fragment f17495i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4995k(InterfaceC10177a interfaceC10177a, Fragment fragment) {
            super(0);
            this.f17494e = interfaceC10177a;
            this.f17495i = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f17494e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            CreationExtras defaultViewModelCreationExtras = this.f17495i.requireActivity().getDefaultViewModelCreationExtras();
            Intrinsics3.m34266f(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final OnboardingViewModel m18474G() {
        return (OnboardingViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: I */
    public static final void m18475I(OnboardingWelcomeFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34264d(view);
        Animation.m29561k(view, true, 0L, 0L, null, 28, null);
        AnimationView animationView = this$0.progress;
        if (animationView == null) {
            Intrinsics3.m34284x("progress");
            animationView = null;
        }
        Animation.m29558g(animationView, false, 0L, 0L, this$0.new C4987c(), 14, null);
        OnboardingViewModel onboardingViewModelM18474G = this$0.m18474G();
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        onboardingViewModelM18474G.m23634E(context);
    }

    /* JADX INFO: renamed from: K */
    public static final void m18476K(OnboardingWelcomeFragment this$0, CompoundButton compoundButton, boolean z9) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(compoundButton, "<anonymous parameter 0>");
        this$0.m18474G().m23641L(z9);
    }

    /* JADX INFO: renamed from: N */
    public static final void m18477N(OnboardingWelcomeFragment this$0, CompoundButton compoundButton, boolean z9) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(compoundButton, "<anonymous parameter 0>");
        this$0.m18474G().m23647R(z9);
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.EulaScreen;
    }

    /* JADX INFO: renamed from: H */
    public final Button m18482H(View view) {
        Button button = (Button) view.findViewById(C7990f.f27617F1);
        button.setEnabled(m18474G().m23660t());
        button.setOnClickListener(new View.OnClickListener() { // from class: U1.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OnboardingWelcomeFragment.m18475I(this.f10308e, view2);
            }
        });
        return button;
    }

    /* JADX INFO: renamed from: J */
    public final ConstructCTI m18483J(View view) {
        ConstructCTI constructCTI = (ConstructCTI) view.findViewById(C7990f.f27585C2);
        Context context = constructCTI.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i10 = C7996l.f28601Bg;
        constructCTI.setMiddleTitle(i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{"showDialog"}, 1)), 63));
        Intrinsics3.m34264d(constructCTI);
        constructCTI.setMiddleTitleMovementMethod(new CustomizableLinkMovementMethod(constructCTI, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[]{Tuples3.m27680a("showDialog", new C4988d(constructCTI))}));
        constructCTI.setCompoundButtonTalkback(C7996l.f28644Cg);
        constructCTI.setChecked(m18474G().m23654n());
        constructCTI.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: U1.t
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
                OnboardingWelcomeFragment.m18476K(this.f10307a, compoundButton, z9);
            }
        });
        return constructCTI;
    }

    /* JADX INFO: renamed from: L */
    public final ConstructCTI m18484L(View view, Button continueButton, boolean navigatedFromGeneralSettings) {
        ConstructCTI constructCTI = (ConstructCTI) view.findViewById(C7990f.f28116y3);
        constructCTI.m24260t(m18474G().m23660t(), new C4989e(continueButton, this));
        if (navigatedFromGeneralSettings) {
            constructCTI.setChecked(m18474G().m23660t());
        }
        Context context = constructCTI.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i10 = C7996l.f28687Dg;
        constructCTI.setMiddleTitle(i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{m18474G().getEulaLink(), m18474G().getPrivacyPolicyLink()}, 2)), 63));
        Intrinsics3.m34264d(constructCTI);
        constructCTI.setMiddleTitleMovementMethod(new CustomizableLinkMovementMethod(constructCTI, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[0]));
        constructCTI.setCompoundButtonTalkback(C7996l.f28730Eg);
        return constructCTI;
    }

    /* JADX INFO: renamed from: M */
    public final ConstructCTI m18485M(View view) {
        ConstructCTI constructCTI = (ConstructCTI) view.findViewById(C7990f.f28045r9);
        Context context = constructCTI.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i10 = C7996l.f28773Fg;
        constructCTI.setMiddleTitle(i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{"showDialog"}, 1)), 63));
        Intrinsics3.m34264d(constructCTI);
        constructCTI.setMiddleTitleMovementMethod(new CustomizableLinkMovementMethod(constructCTI, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[]{Tuples3.m27680a("showDialog", new C4990f(constructCTI))}));
        constructCTI.setCompoundButtonTalkback(C7996l.f28816Gg);
        constructCTI.setChecked(m18474G().m23664x());
        constructCTI.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: U1.s
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
                OnboardingWelcomeFragment.m18477N(this.f10306a, compoundButton, z9);
            }
        });
        return constructCTI;
    }

    /* JADX INFO: renamed from: O */
    public final void m18486O(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Crash reports", null, sourceView, new C4991g(), 4, null);
    }

    /* JADX INFO: renamed from: P */
    public final void m18487P(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Technical and interaction data", null, sourceView, new C4992h(), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28366k1, container, false);
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Button buttonM18482H = m18482H(view);
        Intrinsics3.m34264d(buttonM18482H);
        m18484L(view, buttonM18482H, m18474G().getNavigatedFromGeneralSettings());
        m18483J(view);
        m18485M(view);
        View viewFindViewById = view.findViewById(C7990f.f28076u7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        this.progress = (AnimationView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(C7990f.f28093w2);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        ShadowExtensions2.m13023f(viewFindViewById2, new View[0], null, 2, null);
        RealTimeLiveData<OnboardingViewModel.b> realTimeLiveDataM23666z = m18474G().m23666z();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM23666z.observe(viewLifecycleOwner, new C4986b(new C4985a()));
    }
}
