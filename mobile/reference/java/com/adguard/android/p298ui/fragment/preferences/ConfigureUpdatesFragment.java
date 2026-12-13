package com.adguard.android.p298ui.fragment.preferences;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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
import com.adguard.android.p298ui.fragment.preferences.ConfigureUpdatesFragment;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import java.util.ArrayList;
import java.util.List;
import p026C5.OptionalHolder;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p152P1.BackButtonTelemetryTrackingFragment;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7992h;
import p315e.C7996l;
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
import p547z2.SerialSnackBundle;
import p547z2.SerialSnackHandler;
import p554I2.ConfigureUpdatesViewModel;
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

/* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J-\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0003R\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/View;", "option", "Le7/E;", "L", "(Landroid/view/View;)V", "view", "LC5/b;", "LI2/q$b;", "holder", "N", "(Landroid/view/View;LC5/b;)V", "K", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "Lo2/u;", "m", "Lo2/u;", "catalogHost", "LI2/q;", "n", "Le7/g;", "J", "()LI2/q;", "vm", "LN4/Q;", "o", "LN4/Q;", "assistant", "Lz2/b;", "p", "Lz2/b;", "serialSnackHandler", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConfigureUpdatesFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final FragmentSettingHost catalogHost = new FragmentSettingHost(this, null, null, new C5141a(this), 6, null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public RecyclerAssistant assistant;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public SerialSnackHandler serialSnackHandler;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$a */
    /* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5141a extends FunctionReferenceImpl implements Function2<Integer, Bundle, Unit> {
        public C5141a(Object obj) {
            super(2, obj, ConfigureUpdatesFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m19066b(int i10, Bundle bundle) {
            ((ConfigureUpdatesFragment) this.receiver).m14045o(i10, bundle);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Integer num, Bundle bundle) {
            m19066b(num.intValue(), bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$b */
    /* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/q$b;", "holder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5142b extends Lambda implements Function1<OptionalHolder<ConfigureUpdatesViewModel.b>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ImageView f18299e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConfigureUpdatesFragment f18300i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f18301j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ RecyclerView f18302k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ View f18303l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ CollapsingView f18304m;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$b$a */
        /* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<ConfigureUpdatesViewModel.b> f18305e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ConfigureUpdatesFragment f18306i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11207a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ OptionalHolder<ConfigureUpdatesViewModel.b> f18307e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ConfigureUpdatesFragment f18308i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11207a(OptionalHolder<ConfigureUpdatesViewModel.b> optionalHolder, ConfigureUpdatesFragment configureUpdatesFragment) {
                    super(1);
                    this.f18307e = optionalHolder;
                    this.f18308i = configureUpdatesFragment;
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                    invoke2(list);
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(List<AbstractC1350S<?>> entities) {
                    Intrinsics3.m34267g(entities, "$this$entities");
                    ConfigureUpdatesViewModel.b bVarM1363a = this.f18307e.m1363a();
                    if (bVarM1363a == null) {
                        return;
                    }
                    List<CatalogRow> listM6024b = bVarM1363a.m6024b();
                    ConfigureUpdatesFragment configureUpdatesFragment = this.f18308i;
                    ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM6024b, 10));
                    for (CatalogRow catalogRow : listM6024b) {
                        arrayList.add(EntityAdapter.m36059a(catalogRow.getDescriptor(), configureUpdatesFragment.catalogHost, catalogRow.getSnapshot()));
                    }
                    entities.addAll(arrayList);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$b$a$b */
            /* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f18309e = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m19069a(DividerHandlers divider) {
                    Intrinsics3.m34267g(divider, "$this$divider");
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                    m19069a(dividerHandlers);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<ConfigureUpdatesViewModel.b> optionalHolder, ConfigureUpdatesFragment configureUpdatesFragment) {
                super(1);
                this.f18305e = optionalHolder;
                this.f18306i = configureUpdatesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19068a(LinearRecyclerPackager linearRecycler) {
                Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
                linearRecycler.m8719r(new C11207a(this.f18305e, this.f18306i));
                linearRecycler.m8718q(b.f18309e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
                m19068a(linearRecyclerPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5142b(ImageView imageView, ConfigureUpdatesFragment configureUpdatesFragment, View view, RecyclerView recyclerView, View view2, CollapsingView collapsingView) {
            super(1);
            this.f18299e = imageView;
            this.f18300i = configureUpdatesFragment;
            this.f18301j = view;
            this.f18302k = recyclerView;
            this.f18303l = view2;
            this.f18304m = collapsingView;
        }

        /* JADX INFO: renamed from: a */
        public final void m19067a(OptionalHolder<ConfigureUpdatesViewModel.b> holder) {
            Intrinsics3.m34267g(holder, "holder");
            ConfigureUpdatesViewModel.b bVarM1363a = holder.m1363a();
            if (bVarM1363a == null) {
                return;
            }
            ImageView icon = this.f18299e;
            Intrinsics3.m34266f(icon, "$icon");
            ViewColorStrategyExtensions.m13526g(icon, bVarM1363a.getColorStrategy());
            this.f18300i.m19064N(this.f18301j, holder);
            RecyclerAssistant recyclerAssistant = this.f18300i.assistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            ConfigureUpdatesFragment configureUpdatesFragment = this.f18300i;
            RecyclerView recyclerView = this.f18302k;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            configureUpdatesFragment.assistant = LinearRecyclerPackager2.m8586d(recyclerView, null, new a(holder, this.f18300i), 2, null);
            Animation animation = Animation.f32811a;
            View preloader = this.f18303l;
            Intrinsics3.m34266f(preloader, "$preloader");
            Animation.m29564q(animation, preloader, new View[]{this.f18304m, this.f18302k}, null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<ConfigureUpdatesViewModel.b> optionalHolder) {
            m19067a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$c */
    /* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5143c implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f18310a;

        public C5143c(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f18310a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f18310a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f18310a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$d */
    /* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5144d extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$d$a */
        /* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ConfigureUpdatesFragment f18312e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11208a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConfigureUpdatesFragment f18313e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11208a(ConfigureUpdatesFragment configureUpdatesFragment) {
                    super(0);
                    this.f18313e = configureUpdatesFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f18313e.m19061K();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ConfigureUpdatesFragment configureUpdatesFragment) {
                super(1);
                this.f18312e = configureUpdatesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19071a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new C11208a(this.f18312e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m19071a(popupItem);
                return Unit.f31232a;
            }
        }

        public C5144d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m19070a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            popup.m7708c(C7990f.f28043r7, new a(ConfigureUpdatesFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m19070a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$e */
    /* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5145e extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<ConfigureUpdatesViewModel.b> f18314e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5145e(OptionalHolder<ConfigureUpdatesViewModel.b> optionalHolder) {
            super(0);
            this.f18314e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            ConfigureUpdatesViewModel.b bVarM1363a = this.f18314e.m1363a();
            boolean z9 = false;
            if (bVarM1363a != null && bVarM1363a.getIsNeedShowDisableShowFixAutoUpdatesSnack()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$f */
    /* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5146f extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
        public C5146f(Object obj) {
            super(0, obj, ConfigureUpdatesFragment.class, "navigateToPermissionAutoUpdateFilter", "navigateToPermissionAutoUpdateFilter()V", 0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((ConfigureUpdatesFragment) this.receiver).m19061K();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$g */
    /* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5147g extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
        public C5147g(Object obj) {
            super(0, obj, ConfigureUpdatesFragment.class, "navigateToPermissionAutoUpdateFilter", "navigateToPermissionAutoUpdateFilter()V", 0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((ConfigureUpdatesFragment) this.receiver).m19061K();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$h */
    /* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5148h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final C5148h f18315e = new C5148h();

        public C5148h() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$i */
    /* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5149i extends Lambda implements InterfaceC10177a<Unit> {
        public C5149i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ConfigureUpdatesFragment.this.m19065J().m6022j(true);
            ConfigureUpdatesFragment.this.m19065J().m6017f();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$j */
    /* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5150j extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<ConfigureUpdatesViewModel.b> f18317e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5150j(OptionalHolder<ConfigureUpdatesViewModel.b> optionalHolder) {
            super(0);
            this.f18317e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            ConfigureUpdatesViewModel.b bVarM1363a = this.f18317e.m1363a();
            boolean z9 = false;
            if (bVarM1363a != null && bVarM1363a.getIsNeedShowFixAutoUpdatesSnack()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$k */
    /* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5151k extends Lambda implements InterfaceC10177a<Unit> {
        public C5151k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ConfigureUpdatesFragment.this.m19065J().m6021i();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$l */
    /* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5152l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final C5152l f18319e = new C5152l();

        public C5152l() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$m */
    /* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5153m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final C5153m f18320e = new C5153m();

        public C5153m() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$n */
    /* JADX INFO: compiled from: ConfigureUpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5154n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final C5154n f18321e = new C5154n();

        public C5154n() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$o */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5155o extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18322e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5155o(String str) {
            super(0);
            this.f18322e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f18322e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$p */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5156p extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f18323e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5156p(Fragment fragment) {
            super(0);
            this.f18323e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f18323e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5157q extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18324e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5157q(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f18324e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f18324e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$r */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5158r extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f18325e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5158r(Lazy5 lazy5) {
            super(0);
            this.f18325e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f18325e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ConfigureUpdatesFragment$s */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5159s extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18326e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f18327i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5159s(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f18326e = interfaceC10177a;
            this.f18327i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f18326e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f18327i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public ConfigureUpdatesFragment() {
        C5155o c5155o = new C5155o(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5157q(new C5156p(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(ConfigureUpdatesViewModel.class), new C5158r(lazy5M27661a), new C5159s(null, lazy5M27661a), c5155o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final void m19061K() {
        NavigationFragment.m14040p(this, C7990f.f27936i, null, 2, null);
    }

    /* JADX INFO: renamed from: L */
    private final void m19062L(View option) {
        final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(option, C7992h.f28498w, new C5144d());
        option.setOnClickListener(new View.OnClickListener() { // from class: W1.X
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConfigureUpdatesFragment.m19063M(popupInterface2M7711a, view);
            }
        });
    }

    /* JADX INFO: renamed from: M */
    public static final void m19063M(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final void m19064N(View view, OptionalHolder<ConfigureUpdatesViewModel.b> holder) {
        List listM28627p = Collections4.m28627p(new SerialSnackBundle(view.getContext().getText(C7996l.f29051M4), view.getContext().getText(C7996l.f29009L4), new C5147g(this), new C5146f(this), C5148h.f18315e, new C5149i(), null, new C5150j(holder), 64, null), new SerialSnackBundle(view.getContext().getText(C7996l.f29135O4), view.getContext().getText(C7996l.f29093N4), new C5151k(), C5152l.f18319e, C5153m.f18320e, C5154n.f18321e, null, new C5145e(holder), 64, null));
        if (this.serialSnackHandler == null) {
            this.serialSnackHandler = new SerialSnackHandler(view, listM28627p);
        }
        SerialSnackHandler serialSnackHandler = this.serialSnackHandler;
        if (serialSnackHandler != null) {
            serialSnackHandler.m40712d();
        }
    }

    /* JADX INFO: renamed from: J */
    public final ConfigureUpdatesViewModel m19065J() {
        return (ConfigureUpdatesViewModel) this.vm.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28442v0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        SerialSnackHandler serialSnackHandler = this.serialSnackHandler;
        if (serialSnackHandler != null) {
            serialSnackHandler.m40710b();
        }
        this.serialSnackHandler = null;
        this.assistant = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m19065J().m6022j(false);
        m19065J().m6017f();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(C7990f.f27944i7);
        Intrinsics3.m34264d(viewFindViewById);
        m19062L(viewFindViewById);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        collapsingView.setExpanded(true);
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f28133z9)))));
        View viewFindViewById2 = view.findViewById(C7990f.f28076u7);
        ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        RealTimeLiveData<OptionalHolder<ConfigureUpdatesViewModel.b>> realTimeLiveDataM6020h = m19065J().m6020h();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM6020h.observe(viewLifecycleOwner, new C5143c(new C5142b(imageView, this, view, recyclerView, viewFindViewById2, collapsingView)));
    }
}
