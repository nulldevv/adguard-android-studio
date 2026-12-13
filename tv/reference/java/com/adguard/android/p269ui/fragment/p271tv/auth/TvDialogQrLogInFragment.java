package com.adguard.android.p269ui.fragment.p271tv.auth;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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
import java.io.Serializable;
import p016B6.InterfaceC0107a;
import p058G3.TvDialogFragment;
import p137P1.LoginStrategy;
import p251b2.TvDialogQrLogInViewModel;
import p263c4.QRCodeGenerator;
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

/* JADX INFO: compiled from: TvDialogQrLogInFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/auth/TvDialogQrLogInFragment;", "LG3/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "m", "()Landroid/view/View;", "Lb2/q;", "j", "Lm6/g;", "s", "()Lb2/q;", "vm", "k", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogQrLogInFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$b */
    /* JADX INFO: compiled from: TvDialogQrLogInFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lb2/q$b;", "it", "Lm6/E;", "a", "(Lb2/q$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3952b extends Lambda implements Function1<TvDialogQrLogInViewModel.Configuration, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ImageView f10263e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvDialogQrLogInFragment f10264i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AnimationView f10265j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3952b(ImageView imageView, TvDialogQrLogInFragment tvDialogQrLogInFragment, AnimationView animationView) {
            super(1);
            this.f10263e = imageView;
            this.f10264i = tvDialogQrLogInFragment;
            this.f10265j = animationView;
        }

        /* JADX INFO: renamed from: a */
        public final void m11505a(TvDialogQrLogInViewModel.Configuration it) {
            Intrinsics.m19859f(it, "it");
            QRCodeGenerator qRCodeGenerator = QRCodeGenerator.f8519a;
            ImageView qrCode = this.f10263e;
            Intrinsics.m19858e(qrCode, "$qrCode");
            QRCodeGenerator.m10274d(qRCodeGenerator, qrCode, it.getActivateLicenseUrl(), 0, 4, null);
            if (it.getProcessed()) {
                this.f10264i.dismiss();
            } else {
                Animation.m14340p(Animation.f12118a, new View[]{this.f10265j}, false, new View[]{this.f10263e}, false, null, 26, null);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TvDialogQrLogInViewModel.Configuration configuration) {
            m11505a(configuration);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$c */
    /* JADX INFO: compiled from: TvDialogQrLogInFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C3953c implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f10266a;

        public C3953c(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f10266a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10266a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f10266a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$d */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3954d extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10267e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3954d(String str) {
            super(0);
            this.f10267e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10267e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$e */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3955e extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10268e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3955e(Fragment fragment) {
            super(0);
            this.f10268e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f10268e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$f */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3956f extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10269e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3956f(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f10269e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f10269e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3957g extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f10270e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3957g(Lazy5 lazy5) {
            super(0);
            this.f10270e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f10270e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvDialogQrLogInFragment$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3958h extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10271e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f10272i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3958h(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f10271e = interfaceC0107a;
            this.f10272i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f10271e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f10272i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvDialogQrLogInFragment() {
        C3954d c3954d = new C3954d(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C3956f(new C3955e(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvDialogQrLogInViewModel.class), new C3957g(lazy5M21606b), new C3958h(null, lazy5M21606b), c3954d);
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m */
    public View getDisable() {
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12392B, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        m11504s().m9878h();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        TvDialogQrLogInViewModel tvDialogQrLogInViewModelM11504s = m11504s();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("STRATEGY_KEY") : null;
        LoginStrategy loginStrategy = serializable instanceof LoginStrategy ? (LoginStrategy) serializable : null;
        if (loginStrategy == null) {
            loginStrategy = LoginStrategy.All;
        }
        tvDialogQrLogInViewModelM11504s.m9881k(loginStrategy);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AnimationView animationView = (AnimationView) view.findViewById(C5310e.f12326e1);
        ImageView imageView = (ImageView) view.findViewById(C5310e.f12338i1);
        RealTimeLiveData<TvDialogQrLogInViewModel.Configuration> realTimeLiveDataM9880j = m11504s().m9880j();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9880j.observe(viewLifecycleOwner, new C3953c(new C3952b(imageView, this, animationView)));
    }

    /* JADX INFO: renamed from: s */
    public final TvDialogQrLogInViewModel m11504s() {
        return (TvDialogQrLogInViewModel) this.vm.getValue();
    }
}
