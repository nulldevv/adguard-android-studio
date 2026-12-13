package com.adguard.android.p298ui.fragment.preferences.network.https;

import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.text.HtmlCompat;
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
import java.util.Arrays;
import java.util.List;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p026C5.OptionalHolder;
import p152P1.BackButtonTelemetryTrackingFragment;
import p183S2.HttpsFilteredWebsitesViewModel;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p315e.C7990f;
import p315e.C7991g;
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
import p557N4.AbstractC1350S;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAssistant;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p570o2.CatalogRow;
import p570o2.EntityAdapter;
import p570o2.FragmentSettingHost;
import p570o2.SettingConfirmationRequest;

/* JADX INFO: compiled from: HttpsFilteredWebsitesFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0003R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;", "LP1/j;", "<init>", "()V", "LC5/b;", "LS2/c$a;", "rowsHolder", "Le7/E;", "I", "(LC5/b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "Lo2/u;", "m", "Lo2/u;", "catalogHost", "LS2/c;", "n", "Le7/g;", "H", "()LS2/c;", "vm", "LN4/Q;", "o", "LN4/Q;", "recyclerAssistant", "LA2/b;", "p", "LA2/b;", "transitiveWarningHandler", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HttpsFilteredWebsitesFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final FragmentSettingHost catalogHost = new FragmentSettingHost(this, null, null, new C5541a(this), 6, null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$a */
    /* JADX INFO: compiled from: HttpsFilteredWebsitesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5541a extends FunctionReferenceImpl implements Function2<Integer, Bundle, Unit> {
        public C5541a(Object obj) {
            super(2, obj, HttpsFilteredWebsitesFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m20097b(int i10, Bundle bundle) {
            ((HttpsFilteredWebsitesFragment) this.receiver).m14045o(i10, bundle);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Integer num, Bundle bundle) {
            m20097b(num.intValue(), bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$b */
    /* JADX INFO: compiled from: HttpsFilteredWebsitesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LS2/c$a;", "rowsHolder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5542b extends Lambda implements Function1<OptionalHolder<HttpsFilteredWebsitesViewModel.a>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ImageView f19893e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsFilteredWebsitesFragment f19894i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f19895j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AnimationView f19896k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ CollapsingView f19897l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$b$a */
        /* JADX INFO: compiled from: HttpsFilteredWebsitesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<HttpsFilteredWebsitesViewModel.a> f19898e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HttpsFilteredWebsitesFragment f19899i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteredWebsitesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11286a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ OptionalHolder<HttpsFilteredWebsitesViewModel.a> f19900e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ HttpsFilteredWebsitesFragment f19901i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11286a(OptionalHolder<HttpsFilteredWebsitesViewModel.a> optionalHolder, HttpsFilteredWebsitesFragment httpsFilteredWebsitesFragment) {
                    super(1);
                    this.f19900e = optionalHolder;
                    this.f19901i = httpsFilteredWebsitesFragment;
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                    invoke2(list);
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(List<AbstractC1350S<?>> entities) {
                    Intrinsics3.m34267g(entities, "$this$entities");
                    HttpsFilteredWebsitesViewModel.a aVarM1363a = this.f19900e.m1363a();
                    if (aVarM1363a == null) {
                        return;
                    }
                    List<CatalogRow> listM10650d = aVarM1363a.m10650d();
                    HttpsFilteredWebsitesFragment httpsFilteredWebsitesFragment = this.f19901i;
                    ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM10650d, 10));
                    for (CatalogRow catalogRow : listM10650d) {
                        arrayList.add(EntityAdapter.m36059a(catalogRow.getDescriptor(), httpsFilteredWebsitesFragment.catalogHost, catalogRow.getSnapshot()));
                    }
                    entities.addAll(arrayList);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$b$a$b */
            /* JADX INFO: compiled from: HttpsFilteredWebsitesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f19902e = new b();

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$b$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HttpsFilteredWebsitesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "position", "", "a", "(LN4/S;I)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11287a extends Lambda implements Function2<AbstractC1350S<?>, Integer, Boolean> {

                    /* JADX INFO: renamed from: e */
                    public static final C11287a f19903e = new C11287a();

                    public C11287a() {
                        super(2);
                    }

                    /* JADX INFO: renamed from: a */
                    public final Boolean m20101a(AbstractC1350S<?> hideIf, int i10) {
                        Intrinsics3.m34267g(hideIf, "$this$hideIf");
                        return Boolean.valueOf(i10 == 0);
                    }

                    @Override // p568kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: invoke */
                    public /* bridge */ /* synthetic */ Boolean mo40893invoke(AbstractC1350S<?> abstractC1350S, Integer num) {
                        return m20101a(abstractC1350S, num.intValue());
                    }
                }

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m20100a(DividerHandlers divider) {
                    Intrinsics3.m34267g(divider, "$this$divider");
                    divider.m8578e(C11287a.f19903e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                    m20100a(dividerHandlers);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<HttpsFilteredWebsitesViewModel.a> optionalHolder, HttpsFilteredWebsitesFragment httpsFilteredWebsitesFragment) {
                super(1);
                this.f19898e = optionalHolder;
                this.f19899i = httpsFilteredWebsitesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20099a(LinearRecyclerPackager linearRecycler) {
                Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
                linearRecycler.m8719r(new C11286a(this.f19898e, this.f19899i));
                linearRecycler.m8718q(b.f19902e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
                m20099a(linearRecyclerPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5542b(ImageView imageView, HttpsFilteredWebsitesFragment httpsFilteredWebsitesFragment, RecyclerView recyclerView, AnimationView animationView, CollapsingView collapsingView) {
            super(1);
            this.f19893e = imageView;
            this.f19894i = httpsFilteredWebsitesFragment;
            this.f19895j = recyclerView;
            this.f19896k = animationView;
            this.f19897l = collapsingView;
        }

        /* JADX INFO: renamed from: a */
        public final void m20098a(OptionalHolder<HttpsFilteredWebsitesViewModel.a> rowsHolder) {
            Intrinsics3.m34267g(rowsHolder, "rowsHolder");
            HttpsFilteredWebsitesViewModel.a aVarM1363a = rowsHolder.m1363a();
            if (aVarM1363a == null) {
                return;
            }
            ImageView icon = this.f19893e;
            Intrinsics3.m34266f(icon, "$icon");
            ViewColorStrategyExtensions.m13526g(icon, aVarM1363a.getColorStrategy());
            this.f19894i.m20095I(rowsHolder);
            TransitiveWarningHandler transitiveWarningHandler = this.f19894i.transitiveWarningHandler;
            if (transitiveWarningHandler != null) {
                transitiveWarningHandler.m105c();
            }
            RecyclerAssistant recyclerAssistant = this.f19894i.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            HttpsFilteredWebsitesFragment httpsFilteredWebsitesFragment = this.f19894i;
            RecyclerView recyclerView = this.f19895j;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            httpsFilteredWebsitesFragment.recyclerAssistant = LinearRecyclerPackager2.m8586d(recyclerView, null, new a(rowsHolder, this.f19894i), 2, null);
            Animation animation = Animation.f32811a;
            AnimationView preloader = this.f19896k;
            Intrinsics3.m34266f(preloader, "$preloader");
            Animation.m29564q(animation, preloader, new View[]{this.f19897l, this.f19895j}, null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<HttpsFilteredWebsitesViewModel.a> optionalHolder) {
            m20098a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$c */
    /* JADX INFO: compiled from: HttpsFilteredWebsitesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5543c implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f19904a;

        public C5543c(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f19904a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f19904a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f19904a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$d */
    /* JADX INFO: compiled from: HttpsFilteredWebsitesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5544d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<HttpsFilteredWebsitesViewModel.a> f19906i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5544d(OptionalHolder<HttpsFilteredWebsitesViewModel.a> optionalHolder) {
            super(0);
            this.f19906i = optionalHolder;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HttpsFilteredWebsitesFragment.this.catalogHost.mo36142d(SettingConfirmationRequest.e.f38629a);
            HttpsFilteredWebsitesViewModel.a aVarM1363a = this.f19906i.m1363a();
            if (aVarM1363a == null || aVarM1363a.getHttpsCertificateInstalled()) {
                return;
            }
            HttpsFilteredWebsitesFragment.this.catalogHost.mo36142d(SettingConfirmationRequest.d.f38628a);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$e */
    /* JADX INFO: compiled from: HttpsFilteredWebsitesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5545e extends Lambda implements InterfaceC10177a<Unit> {
        public C5545e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(HttpsFilteredWebsitesFragment.this, C7990f.f27796V4, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$f */
    /* JADX INFO: compiled from: HttpsFilteredWebsitesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5546f extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<HttpsFilteredWebsitesViewModel.a> f19908e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5546f(OptionalHolder<HttpsFilteredWebsitesViewModel.a> optionalHolder) {
            super(0);
            this.f19908e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            HttpsFilteredWebsitesViewModel.a aVarM1363a = this.f19908e.m1363a();
            boolean z9 = false;
            if (aVarM1363a != null && (!aVarM1363a.getHttpsFilteringEnabled() || !aVarM1363a.getHttpsCertificateInstalled())) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$g */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5547g extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19909e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5547g(String str) {
            super(0);
            this.f19909e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f19909e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5548h extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f19910e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5548h(Fragment fragment) {
            super(0);
            this.f19910e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f19910e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5549i extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f19911e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5549i(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f19911e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f19911e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5550j extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f19912e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5550j(Lazy5 lazy5) {
            super(0);
            this.f19912e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f19912e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5551k extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f19913e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f19914i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5551k(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f19913e = interfaceC10177a;
            this.f19914i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f19913e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f19914i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public HttpsFilteredWebsitesFragment() {
        C5547g c5547g = new C5547g(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5549i(new C5548h(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(HttpsFilteredWebsitesViewModel.class), new C5550j(lazy5M27661a), new C5551k(null, lazy5M27661a), c5547g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public final void m20095I(OptionalHolder<HttpsFilteredWebsitesViewModel.a> rowsHolder) {
        Context context;
        if (this.transitiveWarningHandler == null && (context = getContext()) != null) {
            int i10 = C7996l.f29318Se;
            Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63);
            if (spannedFromHtml == null) {
                return;
            }
            List listM28616e = CollectionsJVM.m28616e(new TransitiveWarningBundle((CharSequence) spannedFromHtml, context.getText(C7996l.f29276Re), (InterfaceC10177a) new C5544d(rowsHolder), (InterfaceC10177a) new C5545e(), (InterfaceC10177a) new C5546f(rowsHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null));
            View view = getView();
            this.transitiveWarningHandler = view != null ? new TransitiveWarningHandler(view, listM28616e) : null;
        }
    }

    /* JADX INFO: renamed from: H */
    public final HttpsFilteredWebsitesViewModel m20096H() {
        return (HttpsFilteredWebsitesViewModel) this.vm.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28136A1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m104b();
        }
        this.transitiveWarningHandler = null;
        this.recyclerAssistant = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m20096H().m6017f();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28076u7);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27990m9)))));
        ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        RealTimeLiveData<OptionalHolder<HttpsFilteredWebsitesViewModel.a>> realTimeLiveDataM10646g = m20096H().m10646g();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM10646g.observe(viewLifecycleOwner, new C5543c(new C5542b(imageView, this, recyclerView, animationView, collapsingView)));
    }
}
