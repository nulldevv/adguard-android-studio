package com.adguard.android.p298ui.fragment.protection.private_browser;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p298ui.activity.PrivateBrowserActivity;
import com.adguard.android.p298ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import p152P1.BackButtonTelemetryTrackingFragment;
import p225W4.VisibilityExtensions;
import p255Z4.NavigationFragment;
import p315e.C7990f;
import p315e.C7991g;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Unit;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p488t7.InterfaceC10177a;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p544z.EventRefererPage;
import p554I2.PrivateBrowserSettingsViewModel;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: PrivateBrowserSettingsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/private_browser/PrivateBrowserSettingsFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "D", "()Lz/e;", "onResume", "", "v", "()Z", "LI2/S;", "m", "Le7/g;", "E", "()LI2/S;", "vm", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PrivateBrowserSettingsFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$a */
    /* JADX INFO: compiled from: PrivateBrowserSettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/S$a;", "it", "Le7/E;", "a", "(LI2/S$a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6261a extends Lambda implements Function1<PrivateBrowserSettingsViewModel.Configuration, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructITI f22817e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructITS f22818i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f22819j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ View f22820k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ PrivateBrowserSettingsFragment f22821l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$a$a */
        /* JADX INFO: compiled from: PrivateBrowserSettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "enabled", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PrivateBrowserSettingsFragment f22822e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PrivateBrowserSettingsFragment privateBrowserSettingsFragment) {
                super(1);
                this.f22822e = privateBrowserSettingsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m22120a(boolean z9) {
                this.f22822e.m22118E().m5186h(z9);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m22120a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$a$b */
        /* JADX INFO: compiled from: PrivateBrowserSettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f22823e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(View view) {
                super(0);
                this.f22823e = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                View content = this.f22823e;
                Intrinsics3.m34266f(content, "$content");
                VisibilityExtensions.m13036c(content);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6261a(ConstructITI constructITI, ConstructITS constructITS, View view, View view2, PrivateBrowserSettingsFragment privateBrowserSettingsFragment) {
            super(1);
            this.f22817e = constructITI;
            this.f22818i = constructITS;
            this.f22819j = view;
            this.f22820k = view2;
            this.f22821l = privateBrowserSettingsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m22119a(PrivateBrowserSettingsViewModel.Configuration it) {
            Intrinsics3.m34267g(it, "it");
            this.f22817e.setMiddleSummary(it.getSelectedEngine().name());
            this.f22818i.m24350w(it.getSearchSuggestionsEnabled(), new a(this.f22821l));
            Animation animation = Animation.f32811a;
            View preloader = this.f22819j;
            Intrinsics3.m34266f(preloader, "$preloader");
            View content = this.f22820k;
            Intrinsics3.m34266f(content, "$content");
            animation.m29572m(preloader, content, new b(this.f22820k));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PrivateBrowserSettingsViewModel.Configuration configuration) {
            m22119a(configuration);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$b */
    /* JADX INFO: compiled from: PrivateBrowserSettingsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6262b implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f22824a;

        public C6262b(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f22824a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f22824a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f22824a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$c */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6263c extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f22825e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6263c(String str) {
            super(0);
            this.f22825e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f22825e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$d */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6264d extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f22826e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6264d(Fragment fragment) {
            super(0);
            this.f22826e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f22826e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$e */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6265e extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22827e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6265e(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f22827e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f22827e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$f */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6266f extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f22828e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6266f(Lazy5 lazy5) {
            super(0);
            this.f22828e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f22828e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6267g extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22829e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f22830i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6267g(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f22829e = interfaceC10177a;
            this.f22830i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f22829e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f22830i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public PrivateBrowserSettingsFragment() {
        C6263c c6263c = new C6263c(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6265e(new C6264d(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(PrivateBrowserSettingsViewModel.class), new C6266f(lazy5M27661a), new C6267g(null, lazy5M27661a), c6263c);
    }

    /* JADX INFO: renamed from: F */
    public static final void m22116F(PrivateBrowserSettingsFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Navigation2.m29032x(Navigation2.f32346a, this$0.getActivity(), PrivateBrowserActivity.class, BundleExtensions.m39803i(new Bundle(), this$0.mo9433c()), null, null, 524288, 24, null);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.PrivateBrowserSettingsScreen;
    }

    /* JADX INFO: renamed from: E */
    public final PrivateBrowserSettingsViewModel m22118E() {
        return (PrivateBrowserSettingsViewModel) this.vm.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28260U1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m22118E().m5185f();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(C7990f.f28076u7);
        View viewFindViewById2 = view.findViewById(C7990f.f28071u2);
        ConstructITS constructITS = (ConstructITS) view.findViewById(C7990f.f27580B8);
        ConstructITI constructITI = (ConstructITI) NavigationFragment.m14038m(this, view, C7990f.f27673K2, C7990f.f27937i0, null, null, 12, null);
        NavigationFragment.m14038m(this, view, C7990f.f27596D2, C7990f.f27926h0, null, null, 12, null);
        ((ConstructITI) view.findViewById(C7990f.f27911f7)).setOnClickListener(new View.OnClickListener() { // from class: j2.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PrivateBrowserSettingsFragment.m22116F(this.f36019e, view2);
            }
        });
        RealTimeLiveData<PrivateBrowserSettingsViewModel.Configuration> realTimeLiveDataM5184e = m22118E().m5184e();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5184e.observe(viewLifecycleOwner, new C6262b(new C6261a(constructITI, constructITS, viewFindViewById, viewFindViewById2, this)));
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m22118E(), null, 1, null);
    }

    @Override // p255Z4.NavigationFragment
    /* JADX INFO: renamed from: v */
    public boolean mo14048v() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("navigate to private browser settings")) {
            return super.mo14048v();
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return super.mo14048v();
        }
        Navigation2.m29032x(Navigation2.f32346a, activity, PrivateBrowserActivity.class, BundleExtensions.m39803i(new Bundle(), mo9433c()), null, null, 524288, 24, null);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.remove("navigate to private browser settings");
        }
        return true;
    }
}
