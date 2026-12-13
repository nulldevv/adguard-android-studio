package com.adguard.android.p269ui.fragment.p271tv;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.accessibility.AccessibilityEventCompat;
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
import com.adguard.android.p269ui.activity.p270tv.TvMainActivity;
import com.adguard.android.p269ui.fragment.p271tv.TvDialogPurchaseFragment;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p274ui.view.p277tv.TvProgressButton;
import p016B6.InterfaceC0107a;
import p058G3.TvDialogFragment;
import p211X3.Snack;
import p211X3.SnackMessageBuilder;
import p211X3.WidthStrategy;
import p220Y3.DefaultSnackbarWrapper;
import p251b2.TvDialogPurchaseViewModel;
import p263c4.Navigation2;
import p263c4.QRCodeGenerator;
import p263c4.RealTimeLiveData;
import p284d4.Animation;
import p289e.C5309d;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5315j;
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

/* JADX INFO: compiled from: TvDialogPurchaseFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;", "LG3/b;", "<init>", "()V", "Lm6/E;", "z", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroy", "m", "()Landroid/view/View;", "A", "C", "", "purchaseUrl", "D", "(Ljava/lang/String;)V", "Lb2/p;", "j", "Lm6/g;", "y", "()Lb2/p;", "vm", "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;", "k", "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;", "checkLicenseButton", "LY3/a;", "l", "LY3/a;", "snack", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "qrCode", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "n", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "qrCodeLoader", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogPurchaseFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public TvProgressButton checkLicenseButton;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public DefaultSnackbarWrapper snack;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public ImageView qrCode;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public AnimationView qrCodeLoader;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$a */
    /* JADX INFO: compiled from: TvDialogPurchaseFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lb2/p$b;", "it", "Lm6/E;", "a", "(Lb2/p$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3863a extends Lambda implements Function1<TvDialogPurchaseViewModel.b, Unit> {
        public C3863a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11352a(TvDialogPurchaseViewModel.b it) {
            Intrinsics.m19859f(it, "it");
            TvProgressButton tvProgressButton = TvDialogPurchaseFragment.this.checkLicenseButton;
            if (tvProgressButton != null) {
                tvProgressButton.m12476m();
            }
            DefaultSnackbarWrapper defaultSnackbarWrapper = TvDialogPurchaseFragment.this.snack;
            if (defaultSnackbarWrapper != null) {
                defaultSnackbarWrapper.m8105a();
            }
            if (it instanceof TvDialogPurchaseViewModel.b.PurchaseAllowed) {
                TvDialogPurchaseFragment.this.m11350D(((TvDialogPurchaseViewModel.b.PurchaseAllowed) it).getPurchaseUrl());
                return;
            }
            if (Intrinsics.m19854a(it, TvDialogPurchaseViewModel.b.d.f8105a)) {
                TvDialogPurchaseFragment.this.dismiss();
                TvDialogPurchaseFragment.this.m11347z();
            } else if (!Intrinsics.m19854a(it, TvDialogPurchaseViewModel.b.a.f8102a)) {
                if (Intrinsics.m19854a(it, TvDialogPurchaseViewModel.b.C7760b.f8103a)) {
                    TvDialogPurchaseFragment.this.m11349C();
                }
            } else {
                TvProgressButton tvProgressButton2 = TvDialogPurchaseFragment.this.checkLicenseButton;
                if (tvProgressButton2 != null) {
                    tvProgressButton2.m12475k();
                }
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TvDialogPurchaseViewModel.b bVar) {
            m11352a(bVar);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$b */
    /* JADX INFO: compiled from: TvDialogPurchaseFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C3864b implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f10025a;

        public C3864b(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f10025a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10025a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f10025a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$c */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3865c extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10026e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3865c(String str) {
            super(0);
            this.f10026e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10026e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$d */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3866d extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10027e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3866d(Fragment fragment) {
            super(0);
            this.f10027e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f10027e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$e */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3867e extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10028e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3867e(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f10028e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f10028e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$f */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3868f extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f10029e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3868f(Lazy5 lazy5) {
            super(0);
            this.f10029e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f10029e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogPurchaseFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3869g extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10030e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f10031i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3869g(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f10030e = interfaceC0107a;
            this.f10031i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f10030e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f10031i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvDialogPurchaseFragment() {
        C3865c c3865c = new C3865c(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C3867e(new C3866d(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvDialogPurchaseViewModel.class), new C3868f(lazy5M21606b), new C3869g(null, lazy5M21606b), c3865c);
    }

    /* JADX INFO: renamed from: B */
    public static final void m11339B(TvDialogPurchaseFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.m11351y().m9866f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final void m11347z() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Navigation2 navigation2 = Navigation2.f8517a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("navigate to tv about license", true);
        Unit unit = Unit.f18551a;
        Navigation2.m10260i(navigation2, activity, TvMainActivity.class, bundle, null, null, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL, 24, null);
    }

    /* JADX INFO: renamed from: A */
    public final void m11348A() {
        RealTimeLiveData<TvDialogPurchaseViewModel.b> realTimeLiveDataM9867g = m11351y().m9867g();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9867g.observe(viewLifecycleOwner, new C3864b(new C3863a()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: C */
    public final void m11349C() {
        View view = getView();
        if (view == null) {
            return;
        }
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.snack;
        if (defaultSnackbarWrapper != null) {
            defaultSnackbarWrapper.m8105a();
        }
        DefaultSnackbarWrapper defaultSnackbarWrapper2 = null;
        DefaultSnackbarWrapper defaultSnackbarWrapperM7517h = ((Snack) ((Snack) ((Snack) SnackMessageBuilder.a.m7543a((SnackMessageBuilder) new Snack(view).m7525q(C5315j.f12682d2), C5309d.f12218l, false, 2, null)).m7523o(48)).m7529u(WidthStrategy.c.f6287a)).m7517h();
        if (defaultSnackbarWrapperM7517h != null) {
            defaultSnackbarWrapperM7517h.m8106b();
            defaultSnackbarWrapper2 = defaultSnackbarWrapperM7517h;
        }
        this.snack = defaultSnackbarWrapper2;
    }

    /* JADX INFO: renamed from: D */
    public final void m11350D(String purchaseUrl) {
        ImageView imageView = this.qrCode;
        if (imageView == null) {
            return;
        }
        QRCodeGenerator.m10274d(QRCodeGenerator.f8519a, imageView, purchaseUrl, 0, 4, null);
        Animation.m14340p(Animation.f12118a, new View[]{this.qrCodeLoader}, false, new View[]{imageView}, false, null, 26, null);
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m */
    public View getDisable() {
        return this.checkLicenseButton;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12390A, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.snack;
        if (defaultSnackbarWrapper != null) {
            defaultSnackbarWrapper.m8105a();
        }
        this.snack = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.qrCode = (ImageView) view.findViewById(C5310e.f12338i1);
        this.qrCodeLoader = (AnimationView) view.findViewById(C5310e.f12320c1);
        m11348A();
        TvProgressButton tvProgressButton = (TvProgressButton) view.findViewById(C5310e.f12287S);
        this.checkLicenseButton = tvProgressButton;
        if (tvProgressButton != null) {
            tvProgressButton.setOnClickListener(new View.OnClickListener() { // from class: G1.z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvDialogPurchaseFragment.m11339B(this.f1434e, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: y */
    public final TvDialogPurchaseViewModel m11351y() {
        return (TvDialogPurchaseViewModel) this.vm.getValue();
    }
}
