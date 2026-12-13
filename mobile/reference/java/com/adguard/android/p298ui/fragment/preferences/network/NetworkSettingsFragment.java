package com.adguard.android.p298ui.fragment.preferences.network;

import android.content.Intent;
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
import java.util.ArrayList;
import java.util.List;
import p026C5.OptionalHolder;
import p152P1.BackButtonTelemetryTrackingFragment;
import p183S2.NetworkSettingsViewModel;
import p278b2.RelatedToHttpsFiltering;
import p278b2.RelatedToHttpsFilteringExtension;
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

/* JADX INFO: compiled from: NetworkSettingsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J)\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;", "LP1/j;", "Lb2/s;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lo2/u;", "m", "Lo2/u;", "catalogHost", "LS2/e;", "n", "Le7/g;", "F", "()LS2/e;", "vm", "LN4/Q;", "o", "LN4/Q;", "recyclerAssistant", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class NetworkSettingsFragment extends BackButtonTelemetryTrackingFragment implements RelatedToHttpsFiltering {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final FragmentSettingHost catalogHost = new FragmentSettingHost(this, null, null, new C5472a(this), 6, null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment$a */
    /* JADX INFO: compiled from: NetworkSettingsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5472a extends FunctionReferenceImpl implements Function2<Integer, Bundle, Unit> {
        public C5472a(Object obj) {
            super(2, obj, NetworkSettingsFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m19791b(int i10, Bundle bundle) {
            ((NetworkSettingsFragment) this.receiver).m14045o(i10, bundle);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Integer num, Bundle bundle) {
            m19791b(num.intValue(), bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment$b */
    /* JADX INFO: compiled from: NetworkSettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"LC5/b;", "", "Lo2/k;", "rowsHolder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5473b extends Lambda implements Function1<OptionalHolder<List<? extends CatalogRow>>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f19367i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AnimationView f19368j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ CollapsingView f19369k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment$b$a */
        /* JADX INFO: compiled from: NetworkSettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<List<CatalogRow>> f19370e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ NetworkSettingsFragment f19371i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: NetworkSettingsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11254a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ OptionalHolder<List<CatalogRow>> f19372e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ NetworkSettingsFragment f19373i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11254a(OptionalHolder<List<CatalogRow>> optionalHolder, NetworkSettingsFragment networkSettingsFragment) {
                    super(1);
                    this.f19372e = optionalHolder;
                    this.f19373i = networkSettingsFragment;
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                    invoke2(list);
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(List<AbstractC1350S<?>> entities) {
                    Intrinsics3.m34267g(entities, "$this$entities");
                    List<CatalogRow> listM1363a = this.f19372e.m1363a();
                    if (listM1363a == null) {
                        return;
                    }
                    NetworkSettingsFragment networkSettingsFragment = this.f19373i;
                    ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM1363a, 10));
                    for (CatalogRow catalogRow : listM1363a) {
                        arrayList.add(EntityAdapter.m36059a(catalogRow.getDescriptor(), networkSettingsFragment.catalogHost, catalogRow.getSnapshot()));
                    }
                    entities.addAll(arrayList);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment$b$a$b */
            /* JADX INFO: compiled from: NetworkSettingsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f19374e = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m19794a(DividerHandlers divider) {
                    Intrinsics3.m34267g(divider, "$this$divider");
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                    m19794a(dividerHandlers);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<List<CatalogRow>> optionalHolder, NetworkSettingsFragment networkSettingsFragment) {
                super(1);
                this.f19370e = optionalHolder;
                this.f19371i = networkSettingsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19793a(LinearRecyclerPackager linearRecycler) {
                Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
                linearRecycler.m8719r(new C11254a(this.f19370e, this.f19371i));
                linearRecycler.m8718q(b.f19374e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
                m19793a(linearRecyclerPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5473b(RecyclerView recyclerView, AnimationView animationView, CollapsingView collapsingView) {
            super(1);
            this.f19367i = recyclerView;
            this.f19368j = animationView;
            this.f19369k = collapsingView;
        }

        /* JADX INFO: renamed from: a */
        public final void m19792a(OptionalHolder<List<CatalogRow>> rowsHolder) {
            Intrinsics3.m34267g(rowsHolder, "rowsHolder");
            RecyclerAssistant recyclerAssistant = NetworkSettingsFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            NetworkSettingsFragment networkSettingsFragment = NetworkSettingsFragment.this;
            RecyclerView recyclerView = this.f19367i;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            networkSettingsFragment.recyclerAssistant = LinearRecyclerPackager2.m8586d(recyclerView, null, new a(rowsHolder, NetworkSettingsFragment.this), 2, null);
            Animation.m29565r(Animation.f32811a, new View[]{this.f19368j}, false, new View[]{this.f19369k, this.f19367i}, false, null, 26, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<List<? extends CatalogRow>> optionalHolder) {
            m19792a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment$c */
    /* JADX INFO: compiled from: NetworkSettingsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5474c implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f19375a;

        public C5474c(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f19375a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f19375a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f19375a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment$d */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5475d extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19376e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5475d(String str) {
            super(0);
            this.f19376e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f19376e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment$e */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5476e extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f19377e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5476e(Fragment fragment) {
            super(0);
            this.f19377e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f19377e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment$f */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5477f extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f19378e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5477f(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f19378e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f19378e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5478g extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f19379e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5478g(Lazy5 lazy5) {
            super(0);
            this.f19379e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f19379e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5479h extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f19380e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f19381i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5479h(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f19380e = interfaceC10177a;
            this.f19381i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f19380e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f19381i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public NetworkSettingsFragment() {
        C5475d c5475d = new C5475d(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5477f(new C5476e(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(NetworkSettingsViewModel.class), new C5478g(lazy5M27661a), new C5479h(null, lazy5M27661a), c5475d);
    }

    /* JADX INFO: renamed from: F */
    public final NetworkSettingsViewModel m19790F() {
        return (NetworkSettingsViewModel) this.vm.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        RelatedToHttpsFilteringExtension.m15318a(this, requestCode, resultCode);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28188I1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.recyclerAssistant = null;
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        collapsingView.setExpanded(true);
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f28133z9)))));
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28076u7);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        RealTimeLiveData<OptionalHolder<List<CatalogRow>>> realTimeLiveDataM6015c = m19790F().m6015c();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM6015c.observe(viewLifecycleOwner, new C5474c(new C5473b(recyclerView, animationView, collapsingView)));
        m19790F().m6017f();
    }
}
