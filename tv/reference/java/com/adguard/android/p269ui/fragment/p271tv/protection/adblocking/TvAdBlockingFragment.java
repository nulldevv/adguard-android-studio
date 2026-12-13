package com.adguard.android.p269ui.fragment.p271tv.protection.adblocking;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p516lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p516lifecycle.Lifecycle;
import androidx.p516lifecycle.LifecycleOwner;
import androidx.p516lifecycle.Observer;
import androidx.p516lifecycle.ViewModelProvider;
import androidx.p516lifecycle.ViewModelStore;
import androidx.p516lifecycle.ViewModelStoreOwner;
import androidx.p516lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p269ui.fragment.p271tv.protection.adblocking.TvAdBlockingFragment;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TvConstructITS;
import p016B6.InterfaceC0107a;
import p058G3.TvDialog3;
import p184U3.ViewColorStrategyExtensions;
import p202W3.NavigationFragment;
import p251b2.TvAdBlockingViewModel;
import p261c2.UserFilterType;
import p263c4.RealTimeLiveData;
import p284d4.Animation;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5312g;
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

/* JADX INFO: compiled from: TvAdBlockingFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment;", "LW3/e;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lb2/b;", "j", "Lm6/g;", "o", "()Lb2/b;", "vm", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvAdBlockingFragment extends NavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$a */
    /* JADX INFO: compiled from: TvAdBlockingFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lb2/b$a;", "it", "Lm6/E;", "b", "(Lb2/b$a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4046a extends Lambda implements Function1<TvAdBlockingViewModel.Configuration, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AnimationView f10460e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ScrollView f10461i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TvConstructITS f10462j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ TvConstructITS f10463k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ TvConstructITS f10464l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ TvConstructITS f10465m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ ConstructITI f10466n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ TvAdBlockingFragment f10467o;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$a$a */
        /* JADX INFO: compiled from: TvAdBlockingFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvAdBlockingFragment f10468e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TvConstructITS f10469i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ TvConstructITS f10470j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ TvConstructITS f10471k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TvAdBlockingFragment tvAdBlockingFragment, TvConstructITS tvConstructITS, TvConstructITS tvConstructITS2, TvConstructITS tvConstructITS3) {
                super(1);
                this.f10468e = tvAdBlockingFragment;
                this.f10469i = tvConstructITS;
                this.f10470j = tvConstructITS2;
                this.f10471k = tvConstructITS3;
            }

            /* JADX INFO: renamed from: a */
            public final void m11637a(boolean z9) {
                this.f10468e.m11633o().m9722d(z9);
                TvConstructITS basicProtectionSwitch = this.f10469i;
                Intrinsics.m19858e(basicProtectionSwitch, "$basicProtectionSwitch");
                ViewColorStrategyExtensions.m6517b(basicProtectionSwitch, ViewColorStrategyExtensions.m6519d(z9));
                TvConstructITS allowListSwitch = this.f10470j;
                Intrinsics.m19858e(allowListSwitch, "$allowListSwitch");
                ViewColorStrategyExtensions.m6517b(allowListSwitch, ViewColorStrategyExtensions.m6519d(z9));
                TvConstructITS userRulesSwitch = this.f10471k;
                Intrinsics.m19858e(userRulesSwitch, "$userRulesSwitch");
                ViewColorStrategyExtensions.m6517b(userRulesSwitch, ViewColorStrategyExtensions.m6519d(z9));
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m11637a(bool.booleanValue());
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$a$b */
        /* JADX INFO: compiled from: TvAdBlockingFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvAdBlockingFragment f10472e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(TvAdBlockingFragment tvAdBlockingFragment) {
                super(1);
                this.f10472e = tvAdBlockingFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m11638a(boolean z9) {
                this.f10472e.m11633o().m9724f(z9);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m11638a(bool.booleanValue());
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$a$c */
        /* JADX INFO: compiled from: TvAdBlockingFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvAdBlockingFragment f10473e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(TvAdBlockingFragment tvAdBlockingFragment) {
                super(1);
                this.f10473e = tvAdBlockingFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m11639a(boolean z9) {
                this.f10473e.m11633o().m9723e(z9);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m11639a(bool.booleanValue());
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$a$d */
        /* JADX INFO: compiled from: TvAdBlockingFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvAdBlockingFragment f10474e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(TvAdBlockingFragment tvAdBlockingFragment) {
                super(1);
                this.f10474e = tvAdBlockingFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m11640a(boolean z9) {
                this.f10474e.m11633o().m9725g(z9);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m11640a(bool.booleanValue());
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4046a(AnimationView animationView, ScrollView scrollView, TvConstructITS tvConstructITS, TvConstructITS tvConstructITS2, TvConstructITS tvConstructITS3, TvConstructITS tvConstructITS4, ConstructITI constructITI, TvAdBlockingFragment tvAdBlockingFragment) {
            super(1);
            this.f10460e = animationView;
            this.f10461i = scrollView;
            this.f10462j = tvConstructITS;
            this.f10463k = tvConstructITS2;
            this.f10464l = tvConstructITS3;
            this.f10465m = tvConstructITS4;
            this.f10466n = constructITI;
            this.f10467o = tvAdBlockingFragment;
        }

        /* JADX INFO: renamed from: c */
        public static final void m11635c(TvAdBlockingFragment this$0, View view) {
            Intrinsics.m19859f(this$0, "this$0");
            FragmentActivity activity = this$0.getActivity();
            if (activity == null) {
                return;
            }
            Lifecycle lifecycle = this$0.getLifecycle();
            Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
            TvDialog3.m1732d("Edit allowlist", activity, lifecycle, C5312g.f12484g, 0, null, view, 48, null);
        }

        /* JADX INFO: renamed from: b */
        public final void m11636b(TvAdBlockingViewModel.Configuration it) {
            Intrinsics.m19859f(it, "it");
            Animation animation = Animation.f12118a;
            AnimationView progress = this.f10460e;
            Intrinsics.m19858e(progress, "$progress");
            ScrollView scrollView = this.f10461i;
            Intrinsics.m19858e(scrollView, "$scrollView");
            Animation.m14339o(animation, progress, scrollView, null, 4, null);
            this.f10462j.m12305k(it.getAdBlockingEnabled(), new a(this.f10467o, this.f10463k, this.f10464l, this.f10465m));
            TvConstructITS tvConstructITS = this.f10463k;
            TvAdBlockingFragment tvAdBlockingFragment = this.f10467o;
            Intrinsics.m19856c(tvConstructITS);
            ViewColorStrategyExtensions.m6518c(tvConstructITS, it.getBasicProtectionEnabled(), it.getAdBlockingEnabled(), new b(tvAdBlockingFragment));
            TvConstructITS tvConstructITS2 = this.f10464l;
            TvAdBlockingFragment tvAdBlockingFragment2 = this.f10467o;
            Intrinsics.m19856c(tvConstructITS2);
            ViewColorStrategyExtensions.m6518c(tvConstructITS2, it.getAllowListEnabled(), it.getAdBlockingEnabled(), new c(tvAdBlockingFragment2));
            TvConstructITS tvConstructITS3 = this.f10465m;
            TvAdBlockingFragment tvAdBlockingFragment3 = this.f10467o;
            Intrinsics.m19856c(tvConstructITS3);
            ViewColorStrategyExtensions.m6518c(tvConstructITS3, it.getUserRulesEnabled(), it.getAdBlockingEnabled(), new d(tvAdBlockingFragment3));
            ConstructITI constructITI = this.f10466n;
            final TvAdBlockingFragment tvAdBlockingFragment4 = this.f10467o;
            constructITI.setOnClickListener(new View.OnClickListener() { // from class: L1.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TvAdBlockingFragment.C4046a.m11635c(tvAdBlockingFragment4, view);
                }
            });
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TvAdBlockingViewModel.Configuration configuration) {
            m11636b(configuration);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$b */
    /* JADX INFO: compiled from: TvAdBlockingFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C4047b implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f10475a;

        public C4047b(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f10475a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10475a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f10475a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$c */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4048c extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10476e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4048c(String str) {
            super(0);
            this.f10476e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10476e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$d */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4049d extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10477e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4049d(Fragment fragment) {
            super(0);
            this.f10477e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f10477e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$e */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4050e extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10478e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4050e(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f10478e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f10478e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$f */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4051f extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f10479e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4051f(Lazy5 lazy5) {
            super(0);
            this.f10479e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f10479e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvAdBlockingFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4052g extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10480e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f10481i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4052g(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f10480e = interfaceC0107a;
            this.f10481i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f10480e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f10481i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvAdBlockingFragment() {
        C4048c c4048c = new C4048c(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C4050e(new C4049d(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvAdBlockingViewModel.class), new C4051f(lazy5M21606b), new C4052g(null, lazy5M21606b), c4048c);
    }

    /* JADX INFO: renamed from: p */
    public static final void m11632p(TvAdBlockingFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity == null) {
            return;
        }
        Lifecycle lifecycle = this$0.getLifecycle();
        Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
        int i9 = C5312g.f12477G;
        Bundle bundle = new Bundle();
        bundle.putSerializable("tv_user_filter_mode", UserFilterType.HttpsFilter);
        Unit unit = Unit.f18551a;
        TvDialog3.m1732d("User rules", activity, lifecycle, i9, 0, bundle, view, 16, null);
    }

    /* JADX INFO: renamed from: o */
    public final TvAdBlockingViewModel m11633o() {
        return (TvAdBlockingViewModel) this.vm.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12400H, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ScrollView scrollView = (ScrollView) view.findViewById(C5310e.f12362q1);
        AnimationView animationView = (AnimationView) view.findViewById(C5310e.f12326e1);
        TvConstructITS tvConstructITS = (TvConstructITS) view.findViewById(C5310e.f12378w);
        TvConstructITS tvConstructITS2 = (TvConstructITS) view.findViewById(C5310e.f12260J);
        TvConstructITS tvConstructITS3 = (TvConstructITS) view.findViewById(C5310e.f12239C);
        TvConstructITS tvConstructITS4 = (TvConstructITS) view.findViewById(C5310e.f12310Z1);
        ConstructITI constructITI = (ConstructITI) view.findViewById(C5310e.f12364r0);
        ((ConstructITI) view.findViewById(C5310e.f12370t0)).setOnClickListener(new View.OnClickListener() { // from class: L1.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TvAdBlockingFragment.m11632p(this.f2828e, view2);
            }
        });
        RealTimeLiveData<TvAdBlockingViewModel.Configuration> realTimeLiveDataM9720b = m11633o().m9720b();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9720b.observe(viewLifecycleOwner, new C4047b(new C4046a(animationView, scrollView, tvConstructITS, tvConstructITS2, tvConstructITS3, tvConstructITS4, constructITI, this)));
        m11633o().m9721c();
    }
}
