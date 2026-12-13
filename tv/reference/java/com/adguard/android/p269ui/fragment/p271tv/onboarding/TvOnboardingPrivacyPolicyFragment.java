package com.adguard.android.p269ui.fragment.p271tv.onboarding;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p516lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p516lifecycle.LifecycleOwner;
import androidx.p516lifecycle.Observer;
import androidx.p516lifecycle.ViewModelProvider;
import androidx.p516lifecycle.ViewModelStore;
import androidx.p516lifecycle.ViewModelStoreOwner;
import androidx.p516lifecycle.viewmodel.CreationExtras;
import com.adguard.mobile.multikit.common.p274ui.extension.TvExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import p016B6.InterfaceC0107a;
import p123N5.AbstractMarkwonPlugin;
import p123N5.Markwon;
import p132O5.MarkwonTheme;
import p202W3.NavigationFragment;
import p251b2.TvOnboardingPrivacyPolicyViewModel;
import p263c4.RealTimeLiveData;
import p284d4.Animation;
import p289e.C5310e;
import p289e.C5311f;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Unit;
import p492y2.ViewModelFactory;
import p522kotlin.Function;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionAdapter;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvOnboardingPrivacyPolicyFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010!¨\u0006#"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment;", "LW3/e;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lb2/B;", "j", "Lm6/g;", "n", "()Lb2/B;", "vm", "k", "Landroid/view/View;", "topShadow", "l", "bottomShadow", "Landroid/widget/ScrollView;", "m", "Landroid/widget/ScrollView;", "scrollView", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "privacyPolicySummary", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvOnboardingPrivacyPolicyFragment extends NavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public View topShadow;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public View bottomShadow;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public ScrollView scrollView;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public TextView privacyPolicySummary;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$a */
    /* JADX INFO: compiled from: TvOnboardingPrivacyPolicyFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "privacyPolicy", "Lm6/E;", "a", "(Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3996a extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AnimationView f10361i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$a$a */
        /* JADX INFO: compiled from: TvOnboardingPrivacyPolicyFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"com/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment$a$a", "LN5/a;", "LO5/c$a;", "builder", "Lm6/E;", "g", "(LO5/c$a;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a extends AbstractMarkwonPlugin {
            @Override // p123N5.AbstractMarkwonPlugin, p123N5.MarkwonPlugin
            /* JADX INFO: renamed from: g */
            public void mo4575g(MarkwonTheme.a builder) {
                Intrinsics.m19859f(builder, "builder");
                builder.m4827D(new float[]{1.5f, 1.17f, 1.0f, 0.83f, 0.67f, 0.5f});
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3996a(AnimationView animationView) {
            super(1);
            this.f10361i = animationView;
        }

        /* JADX INFO: renamed from: a */
        public final void m11556a(String str) {
            TextView textView;
            FragmentActivity activity = TvOnboardingPrivacyPolicyFragment.this.getActivity();
            if (activity == null) {
                return;
            }
            Markwon markwonBuild = Markwon.m4582a(activity).mo4585a(new a()).build();
            TvOnboardingPrivacyPolicyFragment tvOnboardingPrivacyPolicyFragment = TvOnboardingPrivacyPolicyFragment.this;
            AnimationView animationView = this.f10361i;
            if (str != null && (textView = tvOnboardingPrivacyPolicyFragment.privacyPolicySummary) != null) {
                textView.setText(markwonBuild.mo4584c(markwonBuild.mo4583b(str)));
            }
            TextView textView2 = tvOnboardingPrivacyPolicyFragment.privacyPolicySummary;
            if (textView2 != null) {
                Animation.m14339o(Animation.f12118a, animationView, textView2, null, 4, null);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m11556a(str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$b */
    /* JADX INFO: compiled from: TvOnboardingPrivacyPolicyFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C3997b implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f10362a;

        public C3997b(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f10362a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10362a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f10362a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$c */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3998c extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10363e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3998c(String str) {
            super(0);
            this.f10363e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10363e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$d */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3999d extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10364e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3999d(Fragment fragment) {
            super(0);
            this.f10364e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f10364e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$e */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4000e extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10365e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4000e(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f10365e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f10365e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$f */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4001f extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f10366e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4001f(Lazy5 lazy5) {
            super(0);
            this.f10366e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f10366e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4002g extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10367e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f10368i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4002g(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f10367e = interfaceC0107a;
            this.f10368i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f10367e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f10368i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvOnboardingPrivacyPolicyFragment() {
        C3998c c3998c = new C3998c(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C4000e(new C3999d(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvOnboardingPrivacyPolicyViewModel.class), new C4001f(lazy5M21606b), new C4002g(null, lazy5M21606b), c3998c);
    }

    /* JADX INFO: renamed from: n */
    public final TvOnboardingPrivacyPolicyViewModel m11555n() {
        return (TvOnboardingPrivacyPolicyViewModel) this.vm.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12417Y, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.topShadow = view.findViewById(C5310e.f12253G1);
        this.bottomShadow = view.findViewById(C5310e.f12266L);
        this.scrollView = (ScrollView) view.findViewById(C5310e.f12362q1);
        this.privacyPolicySummary = (TextView) view.findViewById(C5310e.f12389z1);
        View viewFindViewById = view.findViewById(C5310e.f12326e1);
        Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
        AnimationView animationView = (AnimationView) viewFindViewById;
        ScrollView scrollView = this.scrollView;
        if (scrollView != null) {
            TvExtensions.m12069k(scrollView, this.topShadow, this.bottomShadow);
        }
        ScrollView scrollView2 = this.scrollView;
        if (scrollView2 != null) {
            TvExtensions.m12064f(scrollView2, 22, 21);
        }
        RealTimeLiveData<String> realTimeLiveDataM9635c = m11555n().m9635c();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9635c.observe(viewLifecycleOwner, new C3997b(new C3996a(animationView)));
        m11555n().m9636d();
    }
}
