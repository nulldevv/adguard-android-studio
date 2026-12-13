package com.adguard.android.p269ui.fragment.p271tv.auth;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewGroup2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.p516lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p516lifecycle.LifecycleOwner;
import androidx.p516lifecycle.Observer;
import androidx.p516lifecycle.ViewModelProvider;
import androidx.p516lifecycle.ViewModelStore;
import androidx.p516lifecycle.ViewModelStoreOwner;
import androidx.p516lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p269ui.activity.p270tv.TvSuccessLicenseOrTrialActivationActivity;
import com.adguard.android.p269ui.fragment.p271tv.auth.TvLogInTabFragment;
import com.adguard.mobile.multikit.common.p274ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.p277tv.TvNavigationTabView;
import p012B2.StringExtensions2;
import p016B6.InterfaceC0107a;
import p056G1.TvFocusableNavigationFragment;
import p175T3.NavigationExtensions;
import p188U7.Sequence2;
import p188U7._Sequences;
import p251b2.TvLogInViewModel;
import p263c4.Navigation2;
import p263c4.QRCodeGenerator;
import p263c4.RealTimeLiveData;
import p284d4.Animation;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5312g;
import p289e.C5313h;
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

/* JADX INFO: compiled from: TvLogInTabFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;", "LG1/J;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "m", "()Landroid/view/View;", "", "l", "()Z", "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;", "j", "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;", "tabNavigation", "Lb2/y;", "k", "Lm6/g;", "q", "()Lb2/y;", "vm", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvLogInTabFragment extends TvFocusableNavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public TvNavigationTabView tabNavigation;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$b */
    /* JADX INFO: compiled from: TvLogInTabFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(I)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3960b extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ImageView f10276e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TextView f10277i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f10278j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ TvLogInTabFragment f10279k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3960b(ImageView imageView, TextView textView, View view, TvLogInTabFragment tvLogInTabFragment) {
            super(1);
            this.f10276e = imageView;
            this.f10277i = textView;
            this.f10278j = view;
            this.f10279k = tvLogInTabFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m11515a(int i9) {
            this.f10276e.setAlpha(0.0f);
            this.f10277i.setAlpha(0.0f);
            this.f10278j.setAlpha(1.0f);
            TvLogInViewModel.m10004n(this.f10279k.m11514q(), null, 1, null);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m11515a(num.intValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$c */
    /* JADX INFO: compiled from: TvLogInTabFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lb2/y$c;", "it", "Lm6/E;", "a", "(Lb2/y$c;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3961c extends Lambda implements Function1<TvLogInViewModel.c, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ NavController f10280e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImageView f10281i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TextView f10282j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ View f10283k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ TvLogInTabFragment f10284l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3961c(NavController navController, ImageView imageView, TextView textView, View view, TvLogInTabFragment tvLogInTabFragment) {
            super(1);
            this.f10280e = navController;
            this.f10281i = imageView;
            this.f10282j = textView;
            this.f10283k = view;
            this.f10284l = tvLogInTabFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m11516a(TvLogInViewModel.c it) {
            NavDestination destination;
            Intrinsics.m19859f(it, "it");
            NavBackStackEntry currentBackStackEntry = this.f10280e.getCurrentBackStackEntry();
            Integer numValueOf = (currentBackStackEntry == null || (destination = currentBackStackEntry.getDestination()) == null) ? null : Integer.valueOf(destination.getId());
            int i9 = C5310e.f12283Q1;
            if (numValueOf != null && numValueOf.intValue() == i9) {
                QRCodeGenerator qRCodeGenerator = QRCodeGenerator.f8519a;
                ImageView qrCode = this.f10281i;
                Intrinsics.m19858e(qrCode, "$qrCode");
                QRCodeGenerator.m10274d(qRCodeGenerator, qrCode, it.getLinks().getActivateTrialUrl(), 0, 4, null);
                TextView textView = this.f10282j;
                Context context = textView.getContext();
                Intrinsics.m19858e(context, "getContext(...)");
                textView.setText(StringExtensions2.m293b(context, C5313h.f12506c, it.getTrialDays(), C5315j.f12714i4, Integer.valueOf(it.getTrialDays())));
                Animation.m14340p(Animation.f12118a, new View[]{this.f10283k}, false, new View[]{this.f10281i, this.f10282j}, false, null, 26, null);
            } else {
                int i10 = C5310e.f12280P1;
                if (numValueOf != null && numValueOf.intValue() == i10) {
                    QRCodeGenerator qRCodeGenerator2 = QRCodeGenerator.f8519a;
                    ImageView qrCode2 = this.f10281i;
                    Intrinsics.m19858e(qrCode2, "$qrCode");
                    QRCodeGenerator.m10274d(qRCodeGenerator2, qrCode2, it.getLinks().getBuyLicenseUrl(), 0, 4, null);
                    this.f10282j.setText(C5315j.f12708h4);
                    Animation.m14340p(Animation.f12118a, new View[]{this.f10283k}, false, new View[]{this.f10281i, this.f10282j}, false, null, 26, null);
                } else {
                    int i11 = C5310e.f12286R1;
                    if (numValueOf != null && numValueOf.intValue() == i11) {
                        TvNavigationTabView tvNavigationTabView = this.f10284l.tabNavigation;
                        View viewFindFocus = tvNavigationTabView != null ? tvNavigationTabView.findFocus() : null;
                        if (viewFindFocus != null) {
                            viewFindFocus.setNextFocusDownId(C5310e.f12282Q0);
                        }
                        Animation.m14338l(Animation.f12118a, new View[]{this.f10283k, this.f10281i, this.f10282j}, false, 0L, null, 14, null);
                    }
                }
            }
            if (!(it instanceof TvLogInViewModel.c.a)) {
                boolean z9 = it instanceof TvLogInViewModel.c.b;
                return;
            }
            Navigation2 navigation2 = Navigation2.f8517a;
            FragmentActivity activity = this.f10284l.getActivity();
            Bundle bundle = new Bundle();
            bundle.putSerializable("activation_type_key", ((TvLogInViewModel.c.a) it).getStrategy());
            Unit unit = Unit.f18551a;
            Navigation2.m10260i(navigation2, activity, TvSuccessLicenseOrTrialActivationActivity.class, bundle, null, null, 0, 56, null);
            FragmentActivity activity2 = this.f10284l.getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TvLogInViewModel.c cVar) {
            m11516a(cVar);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$d */
    /* JADX INFO: compiled from: TvLogInTabFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C3962d implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f10285a;

        public C3962d(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f10285a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10285a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f10285a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$e */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3963e extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10286e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3963e(String str) {
            super(0);
            this.f10286e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10286e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$f */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3964f extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10287e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3964f(Fragment fragment) {
            super(0);
            this.f10287e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f10287e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3965g extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10288e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3965g(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f10288e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f10288e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3966h extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f10289e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3966h(Lazy5 lazy5) {
            super(0);
            this.f10289e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f10289e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.auth.TvLogInTabFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3967i extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10290e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f10291i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3967i(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f10290e = interfaceC0107a;
            this.f10291i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f10290e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f10291i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvLogInTabFragment() {
        C3963e c3963e = new C3963e(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C3965g(new C3964f(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvLogInViewModel.class), new C3966h(lazy5M21606b), new C3967i(null, lazy5M21606b), c3963e);
    }

    /* JADX INFO: renamed from: r */
    public static final void m11513r(View view, boolean z9) {
        Sequence2<View> children;
        View view2;
        if (z9) {
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null || (children = ViewGroup2.getChildren(viewGroup)) == null || (view2 = (View) _Sequences.m6920r(children)) == null) {
                return;
            }
            view2.requestFocus();
        }
    }

    @Override // p202W3.NavigationFragment
    /* JADX INFO: renamed from: l */
    public boolean mo7336l() {
        TvNavigationTabView tvNavigationTabView = this.tabNavigation;
        return tvNavigationTabView != null && tvNavigationTabView.m12458y();
    }

    @Override // p056G1.TvFocusableNavigationFragment
    /* JADX INFO: renamed from: m */
    public View getPrivacyPolicy() {
        return this.tabNavigation;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12470z0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        m11514q().m10006i();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        TvLogInViewModel.m10004n(m11514q(), null, 1, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        TvNavigationTabView tvNavigationTabView;
        NavDestination destination;
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(C5310e.f12306Y0);
        Integer numValueOf = null;
        if (viewFindViewById == null) {
            FragmentExtensions.m12048c(this, false, null, 3, null);
            return;
        }
        NavController navControllerM6318a = NavigationExtensions.m6318a(viewFindViewById);
        if (navControllerM6318a == null) {
            FragmentExtensions.m12048c(this, false, null, 3, null);
            return;
        }
        if (navControllerM6318a.getCurrentBackStackEntry() == null) {
            navControllerM6318a.setGraph(C5312g.f12502y);
        }
        ImageView imageView = (ImageView) view.findViewById(C5310e.f12338i1);
        TextView textView = (TextView) view.findViewById(C5310e.f12344k1);
        View viewFindViewById2 = view.findViewById(C5310e.f12326e1);
        viewFindViewById.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: H1.c
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z9) {
                TvLogInTabFragment.m11513r(view2, z9);
            }
        });
        TvNavigationTabView tvNavigationTabView2 = (TvNavigationTabView) view.findViewById(C5310e.f12241C1);
        this.tabNavigation = tvNavigationTabView2;
        if (tvNavigationTabView2 != null) {
            tvNavigationTabView2.m12457x(navControllerM6318a);
        }
        TvNavigationTabView tvNavigationTabView3 = this.tabNavigation;
        if (tvNavigationTabView3 != null) {
            tvNavigationTabView3.requestFocus();
        }
        TvNavigationTabView tvNavigationTabView4 = this.tabNavigation;
        if (tvNavigationTabView4 != null) {
            tvNavigationTabView4.m12452s(new C3960b(imageView, textView, viewFindViewById2, this));
        }
        if (navControllerM6318a.getCurrentBackStackEntry() != null) {
            NavBackStackEntry currentBackStackEntry = navControllerM6318a.getCurrentBackStackEntry();
            if (currentBackStackEntry != null && (destination = currentBackStackEntry.getDestination()) != null) {
                numValueOf = Integer.valueOf(destination.getId());
            }
            int i9 = C5310e.f12283Q1;
            if (numValueOf != null && numValueOf.intValue() == i9) {
                TvNavigationTabView tvNavigationTabView5 = this.tabNavigation;
                if (tvNavigationTabView5 != null) {
                    tvNavigationTabView5.m12458y();
                }
            } else {
                int i10 = C5310e.f12280P1;
                if (numValueOf != null && numValueOf.intValue() == i10) {
                    TvNavigationTabView tvNavigationTabView6 = this.tabNavigation;
                    if (tvNavigationTabView6 != null) {
                        tvNavigationTabView6.m12459z(1);
                    }
                } else {
                    int i11 = C5310e.f12286R1;
                    if (numValueOf != null && numValueOf.intValue() == i11 && (tvNavigationTabView = this.tabNavigation) != null) {
                        tvNavigationTabView.m12459z(2);
                    }
                }
            }
        }
        RealTimeLiveData<TvLogInViewModel.c> realTimeLiveDataM10007k = m11514q().m10007k();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM10007k.observe(viewLifecycleOwner, new C3962d(new C3961c(navControllerM6318a, imageView, textView, viewFindViewById2, this)));
    }

    /* JADX INFO: renamed from: q */
    public final TvLogInViewModel m11514q() {
        return (TvLogInViewModel) this.vm.getValue();
    }
}
