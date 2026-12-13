package com.adguard.android.p269ui.fragment.p271tv.protection;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p516lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p516lifecycle.LifecycleOwner;
import androidx.p516lifecycle.Observer;
import androidx.p516lifecycle.ViewModelProvider;
import androidx.p516lifecycle.ViewModelStore;
import androidx.p516lifecycle.ViewModelStoreOwner;
import androidx.p516lifecycle.viewmodel.CreationExtras;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TvConstructITS;
import p016B6.InterfaceC0107a;
import p202W3.NavigationFragment;
import p251b2.TvTrackingProtectionViewModel;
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

/* JADX INFO: compiled from: TvTrackingProtectionFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/protection/TvTrackingProtectionFragment;", "LW3/e;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lb2/F;", "j", "Lm6/g;", "n", "()Lb2/F;", "vm", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvTrackingProtectionFragment extends NavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$a */
    /* JADX INFO: compiled from: TvTrackingProtectionFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lb2/F$a;", "it", "Lm6/E;", "a", "(Lb2/F$a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4039a extends Lambda implements Function1<TvTrackingProtectionViewModel.Configuration, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AnimationView f10447e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstraintLayout f10448i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TvConstructITS f10449j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ TvTrackingProtectionFragment f10450k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$a$a */
        /* JADX INFO: compiled from: TvTrackingProtectionFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvTrackingProtectionFragment f10451e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TvTrackingProtectionFragment tvTrackingProtectionFragment) {
                super(1);
                this.f10451e = tvTrackingProtectionFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m11629a(boolean z9) {
                this.f10451e.m11627n().m9659d(z9);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m11629a(bool.booleanValue());
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4039a(AnimationView animationView, ConstraintLayout constraintLayout, TvConstructITS tvConstructITS, TvTrackingProtectionFragment tvTrackingProtectionFragment) {
            super(1);
            this.f10447e = animationView;
            this.f10448i = constraintLayout;
            this.f10449j = tvConstructITS;
            this.f10450k = tvTrackingProtectionFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m11628a(TvTrackingProtectionViewModel.Configuration it) {
            Intrinsics.m19859f(it, "it");
            Animation animation = Animation.f12118a;
            AnimationView progress = this.f10447e;
            Intrinsics.m19858e(progress, "$progress");
            ConstraintLayout container = this.f10448i;
            Intrinsics.m19858e(container, "$container");
            Animation.m14339o(animation, progress, container, null, 4, null);
            this.f10449j.m12305k(it.getTrackingProtectionEnabled(), new a(this.f10450k));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TvTrackingProtectionViewModel.Configuration configuration) {
            m11628a(configuration);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$b */
    /* JADX INFO: compiled from: TvTrackingProtectionFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C4040b implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f10452a;

        public C4040b(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f10452a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10452a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f10452a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$c */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4041c extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10453e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4041c(String str) {
            super(0);
            this.f10453e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10453e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$d */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4042d extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10454e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4042d(Fragment fragment) {
            super(0);
            this.f10454e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f10454e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$e */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4043e extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10455e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4043e(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f10455e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f10455e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$f */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4044f extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f10456e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4044f(Lazy5 lazy5) {
            super(0);
            this.f10456e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f10456e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvTrackingProtectionFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4045g extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10457e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f10458i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4045g(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f10457e = interfaceC0107a;
            this.f10458i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f10457e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f10458i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvTrackingProtectionFragment() {
        C4041c c4041c = new C4041c(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C4043e(new C4042d(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvTrackingProtectionViewModel.class), new C4044f(lazy5M21606b), new C4045g(null, lazy5M21606b), c4041c);
    }

    /* JADX INFO: renamed from: n */
    public final TvTrackingProtectionViewModel m11627n() {
        return (TvTrackingProtectionViewModel) this.vm.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12438j0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(C5310e.f12305Y);
        AnimationView animationView = (AnimationView) view.findViewById(C5310e.f12326e1);
        TvConstructITS tvConstructITS = (TvConstructITS) view.findViewById(C5310e.f12262J1);
        RealTimeLiveData<TvTrackingProtectionViewModel.Configuration> realTimeLiveDataM9657b = m11627n().m9657b();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9657b.observe(viewLifecycleOwner, new C4040b(new C4039a(animationView, constraintLayout, tvConstructITS, this)));
        m11627n().m9658c();
    }
}
