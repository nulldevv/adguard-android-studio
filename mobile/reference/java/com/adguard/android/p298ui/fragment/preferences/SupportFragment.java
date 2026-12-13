package com.adguard.android.p298ui.fragment.preferences;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.ArrayList;
import java.util.List;
import p026C5.OptionalHolder;
import p152P1.BackButtonTelemetryTrackingFragment;
import p315e.C7990f;
import p315e.C7991g;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p488t7.InterfaceC10177a;
import p506v3.ViewModelFactory;
import p544z.EventRefererPage;
import p554I2.SupportViewModel;
import p557N4.AbstractC1350S;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAssistant;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p570o2.CatalogRow;
import p570o2.EntityAdapter;
import p570o2.FragmentSettingHost;

/* JADX INFO: compiled from: SupportFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/SupportFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lz/e;", "F", "()Lz/e;", "Lo2/u;", "m", "Lo2/u;", "catalogHost", "LI2/Y;", "n", "Le7/g;", "G", "()LI2/Y;", "vm", "LN4/Q;", "o", "LN4/Q;", "assistant", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SupportFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final FragmentSettingHost catalogHost = new FragmentSettingHost(this, null, null, new C5377a(this), 6, null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public RecyclerAssistant assistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.SupportFragment$a */
    /* JADX INFO: compiled from: SupportFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5377a extends FunctionReferenceImpl implements Function2<Integer, Bundle, Unit> {
        public C5377a(Object obj) {
            super(2, obj, SupportFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m19531b(int i10, Bundle bundle) {
            ((SupportFragment) this.receiver).m14045o(i10, bundle);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Integer num, Bundle bundle) {
            m19531b(num.intValue(), bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.SupportFragment$b */
    /* JADX INFO: compiled from: SupportFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"LC5/b;", "", "Lo2/k;", "rowsHolder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5378b extends Lambda implements Function1<OptionalHolder<List<? extends CatalogRow>>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f18921i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AnimationView f18922j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ CollapsingView f18923k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.SupportFragment$b$a */
        /* JADX INFO: compiled from: SupportFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<List<CatalogRow>> f18924e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SupportFragment f18925i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.SupportFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SupportFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11236a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ OptionalHolder<List<CatalogRow>> f18926e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ SupportFragment f18927i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11236a(OptionalHolder<List<CatalogRow>> optionalHolder, SupportFragment supportFragment) {
                    super(1);
                    this.f18926e = optionalHolder;
                    this.f18927i = supportFragment;
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                    invoke2(list);
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(List<AbstractC1350S<?>> entities) {
                    Intrinsics3.m34267g(entities, "$this$entities");
                    List<CatalogRow> listM1363a = this.f18926e.m1363a();
                    if (listM1363a == null) {
                        return;
                    }
                    SupportFragment supportFragment = this.f18927i;
                    ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM1363a, 10));
                    for (CatalogRow catalogRow : listM1363a) {
                        arrayList.add(EntityAdapter.m36059a(catalogRow.getDescriptor(), supportFragment.catalogHost, catalogRow.getSnapshot()));
                    }
                    entities.addAll(arrayList);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.SupportFragment$b$a$b */
            /* JADX INFO: compiled from: SupportFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f18928e = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m19534a(DividerHandlers divider) {
                    Intrinsics3.m34267g(divider, "$this$divider");
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                    m19534a(dividerHandlers);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<List<CatalogRow>> optionalHolder, SupportFragment supportFragment) {
                super(1);
                this.f18924e = optionalHolder;
                this.f18925i = supportFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19533a(LinearRecyclerPackager linearRecycler) {
                Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
                linearRecycler.m8719r(new C11236a(this.f18924e, this.f18925i));
                linearRecycler.m8718q(b.f18928e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
                m19533a(linearRecyclerPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5378b(RecyclerView recyclerView, AnimationView animationView, CollapsingView collapsingView) {
            super(1);
            this.f18921i = recyclerView;
            this.f18922j = animationView;
            this.f18923k = collapsingView;
        }

        /* JADX INFO: renamed from: a */
        public final void m19532a(OptionalHolder<List<CatalogRow>> rowsHolder) {
            Intrinsics3.m34267g(rowsHolder, "rowsHolder");
            RecyclerAssistant recyclerAssistant = SupportFragment.this.assistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            SupportFragment supportFragment = SupportFragment.this;
            RecyclerView recyclerView = this.f18921i;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            supportFragment.assistant = LinearRecyclerPackager2.m8586d(recyclerView, null, new a(rowsHolder, SupportFragment.this), 2, null);
            Animation animation = Animation.f32811a;
            AnimationView preloader = this.f18922j;
            Intrinsics3.m34266f(preloader, "$preloader");
            Animation.m29564q(animation, preloader, new View[]{this.f18921i, this.f18923k}, null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<List<? extends CatalogRow>> optionalHolder) {
            m19532a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.SupportFragment$c */
    /* JADX INFO: compiled from: SupportFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5379c implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f18929a;

        public C5379c(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f18929a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f18929a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f18929a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.SupportFragment$d */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5380d extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18930e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5380d(String str) {
            super(0);
            this.f18930e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f18930e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.SupportFragment$e */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5381e extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f18931e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5381e(Fragment fragment) {
            super(0);
            this.f18931e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f18931e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.SupportFragment$f */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5382f extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18932e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5382f(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f18932e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f18932e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.SupportFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5383g extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f18933e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5383g(Lazy5 lazy5) {
            super(0);
            this.f18933e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f18933e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.SupportFragment$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5384h extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18934e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f18935i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5384h(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f18934e = interfaceC10177a;
            this.f18935i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f18934e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f18935i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public SupportFragment() {
        C5380d c5380d = new C5380d(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5382f(new C5381e(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(SupportViewModel.class), new C5383g(lazy5M27661a), new C5384h(null, lazy5M27661a), c5380d);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.SupportScreen;
    }

    /* JADX INFO: renamed from: G */
    public final SupportViewModel m19530G() {
        return (SupportViewModel) this.vm.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28224O1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.assistant = null;
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f28133z9)))));
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28076u7);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        RealTimeLiveData<OptionalHolder<List<CatalogRow>>> realTimeLiveDataM6015c = m19530G().m6015c();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM6015c.observe(viewLifecycleOwner, new C5379c(new C5378b(recyclerView, animationView, collapsingView)));
        m19530G().m6017f();
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m19530G(), null, 1, null);
    }
}
