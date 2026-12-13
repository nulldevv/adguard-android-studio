package com.adguard.android.p298ui.fragment.statistics;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.navigation.fragment.Fragment3;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.statistics.FilterRequestsFragment;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructHybridCheckBox;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructCTI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructHTI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.google.android.material.C7204R;
import com.google.android.material.color.MaterialColors;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.OptionalHolder;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p046E5.Icon;
import p060G.FilterEventType;
import p060G.FilterRequestOrigin;
import p060G.FilterRequestType;
import p139N8.Strings2;
import p152P1.BackButtonTelemetryTrackingFragment;
import p213V2.ConnectionGroupSelection;
import p213V2.FilterRequestsViewModel2;
import p213V2.FilterRequestsViewModel3;
import p225W4.ShadowExtensions2;
import p308d3.ResourceType;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p348h.AppsProvider;
import p354h5.Animation;
import p367i7.Comparisons;
import p411m7.EnumEntries;
import p442p5.EndImage;
import p442p5.StartImage;
import p461r2.SearchQueryNormalization;
import p482t1.Company;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p530x5.MemCache;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p557N4.AbstractC1350S;
import p557N4.C1377o;
import p557N4.C1378p;
import p557N4.C1384v;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.PlaceholderHandler;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.SearchHandlers;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: FilterRequestsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002LMB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u0018*\u00020\u001bH\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010 \u001a\u00020\u001f*\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0013\u0010#\u001a\u00020\u001f*\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000eH\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u000eH\u0002¢\u0006\u0004\b&\u0010\u0003R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R'\u00103\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010)\u001a\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00109\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\"\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0;0:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R(\u0010B\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u000e0?0:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010=R(\u0010D\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u000e0?0:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010=R\"\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0;0:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010=R2\u0010K\u001a \u0012\u0004\u0012\u00020H\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u000e0?0:0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006N"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LN4/Q;", "X", "(Landroidx/recyclerview/widget/RecyclerView;)LN4/Q;", "LG/g;", "", "T", "(LG/g;)I", "LG/f;", "S", "(LG/f;)I", "LV2/i;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "a0", "(LV2/i;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "LV2/o;", "b0", "(LV2/o;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "Y", "Z", "LV2/k;", "m", "Le7/g;", "U", "()LV2/k;", "vm", "Lx5/n;", "", "LE5/b;", "n", "R", "()Lx5/n;", "iconCache", "o", "LN4/Q;", "recyclerAssistant", "p", "Landroid/view/View;", "resetButton", "LC5/b;", "Lkotlin/Function0;", "q", "LC5/b;", "connectionGroupStateHolder", "Lkotlin/Function1;", "", "r", "firewallSubItemCheckedHolder", "s", "connectionSubItemCheckedHolder", "t", "webRequestGroupStateHolder", "", "Ld3/a;", "u", "Ljava/util/Map;", "resourceTypeCheckedHolders", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilterRequestsFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 iconCache;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public View resetButton;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public OptionalHolder<InterfaceC10177a<Unit>> connectionGroupStateHolder;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public OptionalHolder<Function1<Boolean, Unit>> firewallSubItemCheckedHolder;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public OptionalHolder<Function1<Boolean, Unit>> connectionSubItemCheckedHolder;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public OptionalHolder<InterfaceC10177a<Unit>> webRequestGroupStateHolder;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Map<ResourceType, OptionalHolder<Function1<Boolean, Unit>>> resourceTypeCheckedHolders;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$a */
    /* JADX INFO: compiled from: FilterRequestsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$a;", "LN4/p;", "Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6471a extends C1378p<C6471a> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$a$a */
        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructHTI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterRequestsFragment f23877e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilterRequestsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "<anonymous parameter 0>", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11500a extends Lambda implements Function1<ConstructHybridCheckBox.EnumC6925c, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FilterRequestsFragment f23878e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ConstructHTI f23879i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11500a(FilterRequestsFragment filterRequestsFragment, ConstructHTI constructHTI) {
                    super(1);
                    this.f23878e = filterRequestsFragment;
                    this.f23879i = constructHTI;
                }

                /* JADX INFO: renamed from: a */
                public final void m22792a(ConstructHybridCheckBox.EnumC6925c enumC6925c) {
                    Intrinsics3.m34267g(enumC6925c, "<anonymous parameter 0>");
                    this.f23878e.m22785U().m12425z();
                    ConstructHTI constructHTI = this.f23879i;
                    FilterRequestsFragment filterRequestsFragment = this.f23878e;
                    constructHTI.setStateQuietly(filterRequestsFragment.m22789a0(filterRequestsFragment.m22785U().m12403d()));
                    Function1 function1 = (Function1) this.f23878e.firewallSubItemCheckedHolder.m1363a();
                    if (function1 != null) {
                        function1.invoke(Boolean.valueOf(this.f23878e.m22785U().m12406g().contains(FilterEventType.Firewall)));
                    }
                    Function1 function2 = (Function1) this.f23878e.connectionSubItemCheckedHolder.m1363a();
                    if (function2 != null) {
                        function2.invoke(Boolean.valueOf(this.f23878e.m22785U().m12406g().contains(FilterEventType.Connection)));
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ConstructHybridCheckBox.EnumC6925c enumC6925c) {
                    m22792a(enumC6925c);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$a$a$b */
            /* JADX INFO: compiled from: FilterRequestsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructHTI f23880e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FilterRequestsFragment f23881i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(ConstructHTI constructHTI, FilterRequestsFragment filterRequestsFragment) {
                    super(0);
                    this.f23880e = constructHTI;
                    this.f23881i = filterRequestsFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ConstructHTI constructHTI = this.f23880e;
                    FilterRequestsFragment filterRequestsFragment = this.f23881i;
                    constructHTI.setStateQuietly(filterRequestsFragment.m22789a0(filterRequestsFragment.m22785U().m12403d()));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FilterRequestsFragment filterRequestsFragment) {
                super(3);
                this.f23877e = filterRequestsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m22791a(UniversalViewHolder.a aVar, ConstructHTI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f28715E7);
                view.setCompoundButtonTalkback(C7996l.f28715E7);
                FilterRequestsFragment filterRequestsFragment = this.f23877e;
                view.m24269t(filterRequestsFragment.m22789a0(filterRequestsFragment.m22785U().m12403d()), new C11500a(this.f23877e, view));
                this.f23877e.connectionGroupStateHolder.m1367e(new b(view, this.f23877e));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructHTI constructHTI, RecyclerAdapter.b bVar) {
                m22791a(aVar, constructHTI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$a$b */
        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$a;", "Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6471a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23882e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6471a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6471a() {
            super(new a(FilterRequestsFragment.this), null, b.f23882e, null, false, 26, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$b */
    /* JADX INFO: compiled from: FilterRequestsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$b;", "LN4/p;", "Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6472b extends C1378p<C6472b> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$b$a */
        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructHTI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterRequestsFragment f23884e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilterRequestsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "<anonymous parameter 0>", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11501a extends Lambda implements Function1<ConstructHybridCheckBox.EnumC6925c, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FilterRequestsFragment f23885e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ConstructHTI f23886i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11501a(FilterRequestsFragment filterRequestsFragment, ConstructHTI constructHTI) {
                    super(1);
                    this.f23885e = filterRequestsFragment;
                    this.f23886i = constructHTI;
                }

                /* JADX INFO: renamed from: a */
                public final void m22795a(ConstructHybridCheckBox.EnumC6925c enumC6925c) {
                    Function1 function1;
                    Intrinsics3.m34267g(enumC6925c, "<anonymous parameter 0>");
                    this.f23885e.m22785U().m12400A();
                    ConstructHTI constructHTI = this.f23886i;
                    FilterRequestsFragment filterRequestsFragment = this.f23885e;
                    constructHTI.setStateQuietly(filterRequestsFragment.m22790b0(filterRequestsFragment.m22785U().m12414o()));
                    Set<ResourceType> setM12426a = FilterRequestsViewModel2.INSTANCE.m12426a();
                    FilterRequestsFragment filterRequestsFragment2 = this.f23885e;
                    for (ResourceType resourceType : setM12426a) {
                        OptionalHolder optionalHolder = (OptionalHolder) filterRequestsFragment2.resourceTypeCheckedHolders.get(resourceType);
                        if (optionalHolder != null && (function1 = (Function1) optionalHolder.m1363a()) != null) {
                            function1.invoke(Boolean.valueOf(filterRequestsFragment2.m22785U().m12409j().contains(resourceType)));
                        }
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ConstructHybridCheckBox.EnumC6925c enumC6925c) {
                    m22795a(enumC6925c);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$b$a$b */
            /* JADX INFO: compiled from: FilterRequestsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructHTI f23887e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FilterRequestsFragment f23888i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(ConstructHTI constructHTI, FilterRequestsFragment filterRequestsFragment) {
                    super(0);
                    this.f23887e = constructHTI;
                    this.f23888i = filterRequestsFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ConstructHTI constructHTI = this.f23887e;
                    FilterRequestsFragment filterRequestsFragment = this.f23888i;
                    constructHTI.setStateQuietly(filterRequestsFragment.m22790b0(filterRequestsFragment.m22785U().m12414o()));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FilterRequestsFragment filterRequestsFragment) {
                super(3);
                this.f23884e = filterRequestsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m22794a(UniversalViewHolder.a aVar, ConstructHTI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f29012L7);
                view.setCompoundButtonTalkback(C7996l.f29012L7);
                FilterRequestsFragment filterRequestsFragment = this.f23884e;
                view.m24269t(filterRequestsFragment.m22790b0(filterRequestsFragment.m22785U().m12414o()), new C11501a(this.f23884e, view));
                this.f23884e.webRequestGroupStateHolder.m1367e(new b(view, this.f23884e));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructHTI constructHTI, RecyclerAdapter.b bVar) {
                m22794a(aVar, constructHTI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$b$b */
        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$b;", "Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6472b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23889e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6472b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6472b() {
            super(new a(FilterRequestsFragment.this), null, b.f23889e, null, false, 26, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$c */
    /* JADX INFO: compiled from: FilterRequestsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6473c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f23890a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f23891b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f23892c;

        static {
            int[] iArr = new int[FilterRequestType.values().length];
            try {
                iArr[FilterRequestType.Regular.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FilterRequestType.Blocked.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FilterRequestType.Failed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FilterRequestType.Modified.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FilterRequestType.Whitelisted.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FilterRequestType.Bypassed.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FilterRequestType.MetaModified.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f23890a = iArr;
            int[] iArr2 = new int[FilterRequestOrigin.values().length];
            try {
                iArr2[FilterRequestOrigin.FirstParty.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[FilterRequestOrigin.ThirdParty.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            f23891b = iArr2;
            int[] iArr3 = new int[FilterRequestsViewModel3.values().length];
            try {
                iArr3[FilterRequestsViewModel3.All.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[FilterRequestsViewModel3.None.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[FilterRequestsViewModel3.Partial.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            f23892c = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$d */
    /* JADX INFO: compiled from: FilterRequestsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6474d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f23893e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6474d(View view) {
            super(0);
            this.f23893e = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f23893e.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e */
    /* JADX INFO: compiled from: FilterRequestsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6475e extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a */
        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterRequestsFragment f23895e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilterRequestsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11502a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FilterRequestsFragment f23896e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11502a(FilterRequestsFragment filterRequestsFragment) {
                    super(0);
                    this.f23896e = filterRequestsFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f23896e.m22787Y();
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$a$b */
            /* JADX INFO: compiled from: FilterRequestsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FilterRequestsFragment f23897e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(FilterRequestsFragment filterRequestsFragment) {
                    super(0);
                    this.f23897e = filterRequestsFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f23897e.m22788Z();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FilterRequestsFragment filterRequestsFragment) {
                super(1);
                this.f23895e = filterRequestsFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                entities.add(new l(C7996l.f30113l7));
                entities.add(new c(C7996l.f30027j7, new C11502a(this.f23895e)));
                List<AppsProvider.d> listM12411l = this.f23895e.m22785U().m12411l();
                FilterRequestsFragment filterRequestsFragment = this.f23895e;
                Iterator<T> it = listM12411l.iterator();
                while (it.hasNext()) {
                    entities.add(new h(filterRequestsFragment, (AppsProvider.d) it.next()));
                }
                entities.add(new l(C7996l.f30156m7));
                entities.add(new c(C7996l.f30070k7, new b(this.f23895e)));
                List<Company> listM12412m = this.f23895e.m22785U().m12412m();
                FilterRequestsFragment filterRequestsFragment2 = this.f23895e;
                Iterator<T> it2 = listM12412m.iterator();
                while (it2.hasNext()) {
                    entities.add(new i(filterRequestsFragment2, (Company) it2.next()));
                }
                entities.add(new l(C7996l.f29222Q7));
                EnumEntries<FilterRequestType> entries = FilterRequestType.getEntries();
                FilterRequestsFragment filterRequestsFragment3 = this.f23895e;
                for (FilterRequestType filterRequestType : entries) {
                    entities.add(new f(filterRequestsFragment3, filterRequestType, filterRequestsFragment3.m22784T(filterRequestType)));
                }
                entities.add(new l(C7996l.f28672D7));
                entities.add(new d(this.f23895e, FilterEventType.DNS, C7996l.f28844H7));
                entities.add(this.f23895e.new C6472b());
                entities.add(new g(this.f23895e, ResourceType.DOCUMENT, C7996l.f30500u7));
                entities.add(new g(this.f23895e, ResourceType.STYLESHEET, C7996l.f30414s7));
                entities.add(new g(this.f23895e, ResourceType.XML_HTTP_REQUEST, C7996l.f30371r7));
                entities.add(new g(this.f23895e, ResourceType.IMAGE, C7996l.f30543v7));
                entities.add(new g(this.f23895e, ResourceType.MEDIA, C7996l.f30586w7));
                entities.add(new g(this.f23895e, ResourceType.FONT, C7996l.f30457t7));
                entities.add(new g(this.f23895e, ResourceType.OBJECT, C7996l.f30629x7));
                entities.add(new g(this.f23895e, ResourceType.PING, C7996l.f30715z7));
                entities.add(new g(this.f23895e, ResourceType.SCRIPT, C7996l.f28543A7));
                entities.add(new g(this.f23895e, ResourceType.SUBDOCUMENT, C7996l.f28586B7));
                entities.add(new g(this.f23895e, ResourceType.WEBSOCKET, C7996l.f28629C7));
                entities.add(new g(this.f23895e, ResourceType.OTHER, C7996l.f30672y7));
                entities.add(this.f23895e.new C6471a());
                entities.add(new k(this.f23895e, FilterEventType.Firewall, C7996l.f28886I7));
                entities.add(new k(this.f23895e, FilterEventType.Connection, C7996l.f28758F7));
                entities.add(new d(this.f23895e, FilterEventType.HttpsTunnel, C7996l.f28928J7));
                entities.add(new d(this.f23895e, FilterEventType.CookieModified, C7996l.f28801G7));
                entities.add(new d(this.f23895e, FilterEventType.RemovedHtmlElement, C7996l.f28970K7));
                entities.add(new l(C7996l.f29096N7));
                EnumEntries<FilterRequestOrigin> entries2 = FilterRequestOrigin.getEntries();
                FilterRequestsFragment filterRequestsFragment4 = this.f23895e;
                for (FilterRequestOrigin filterRequestOrigin : entries2) {
                    entities.add(new e(filterRequestsFragment4, filterRequestOrigin, filterRequestsFragment4.m22783S(filterRequestOrigin)));
                }
                entities.add(new l(C7996l.f29054M7));
                entities.add(new j(this.f23895e));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$b */
        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f23898e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m22798a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8577d().m8766g(Collections4.m28627p(Reflection.m34216b(l.class), Reflection.m34216b(c.class)));
                divider.m8576c().m8766g(Collections4.m28627p(Reflection.m34216b(l.class), Reflection.m34216b(c.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m22798a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$c */
        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"com/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$c", "LN4/S;", "", "titleId", "Lkotlin/Function0;", "Le7/E;", "onClick", "<init>", "(ILt7/a;)V", "g", "I", "getTitleId", "()I", "h", "Lt7/a;", "getOnClick", "()Lt7/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends AbstractC1350S<c> {

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final int titleId;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            public final InterfaceC10177a<Unit> onClick;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$c$a */
            /* JADX INFO: compiled from: FilterRequestsFragment.kt */
            @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f23901e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ InterfaceC10177a<Unit> f23902i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(int i10, InterfaceC10177a<Unit> interfaceC10177a) {
                    super(3);
                    this.f23901e = i10;
                    this.f23902i = interfaceC10177a;
                }

                /* JADX INFO: renamed from: c */
                public static final void m22800c(InterfaceC10177a onClick, View view) {
                    Intrinsics3.m34267g(onClick, "$onClick");
                    onClick.invoke();
                }

                /* JADX INFO: renamed from: b */
                public final void m22801b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                    Intrinsics3.m34267g(aVar, "$this$null");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                    TextView textView = view instanceof TextView ? (TextView) view : null;
                    if (textView != null) {
                        int i10 = this.f23901e;
                        final InterfaceC10177a<Unit> interfaceC10177a = this.f23902i;
                        textView.setText(i10);
                        textView.setTextColor(MaterialColors.getColor(textView, C7204R.attr.colorPrimary));
                        textView.setOnClickListener(new View.OnClickListener() { // from class: l2.P
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                FilterRequestsFragment.C6475e.c.a.m22800c(interfaceC10177a, view2);
                            }
                        });
                    }
                }

                @Override // p488t7.InterfaceC10191o
                public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                    m22801b(aVar, view, bVar);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@StringRes int i10, InterfaceC10177a<Unit> onClick) {
                super(C7991g.f28417r3, new a(i10, onClick), null, null, null, false, 60, null);
                Intrinsics3.m34267g(onClick, "onClick");
                this.titleId = i10;
                this.onClick = onClick;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$d */
        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"com/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$d", "LN4/o;", "LG/e;", "type", "", "titleId", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/e;I)V", "g", "LG/e;", "getType", "()LG/e;", "h", "I", "getTitleId", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d extends C1377o<d> {

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final FilterEventType type;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            public final int titleId;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$d$a */
            /* JADX INFO: compiled from: FilterRequestsFragment.kt */
            @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructCTI, RecyclerAdapter.b, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f23905e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FilterRequestsFragment f23906i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ FilterEventType f23907j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$d$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11503a extends Lambda implements Function1<Boolean, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ FilterRequestsFragment f23908e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ FilterEventType f23909i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11503a(FilterRequestsFragment filterRequestsFragment, FilterEventType filterEventType) {
                        super(1);
                        this.f23908e = filterRequestsFragment;
                        this.f23909i = filterEventType;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22803a(boolean z9) {
                        this.f23908e.m22785U().m12419t(this.f23909i, z9);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        m22803a(bool.booleanValue());
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(int i10, FilterRequestsFragment filterRequestsFragment, FilterEventType filterEventType) {
                    super(3);
                    this.f23905e = i10;
                    this.f23906i = filterRequestsFragment;
                    this.f23907j = filterEventType;
                }

                /* JADX INFO: renamed from: a */
                public final void m22802a(UniversalViewHolder.a aVar, ConstructCTI view, RecyclerAdapter.b bVar) {
                    Intrinsics3.m34267g(aVar, "$this$null");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                    view.setMiddleTitle(this.f23905e);
                    view.m24260t(this.f23906i.m22785U().m12406g().contains(this.f23907j), new C11503a(this.f23906i, this.f23907j));
                    view.setCompoundButtonTalkback(this.f23905e);
                }

                @Override // p488t7.InterfaceC10191o
                public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructCTI constructCTI, RecyclerAdapter.b bVar) {
                    m22802a(aVar, constructCTI, bVar);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(FilterRequestsFragment this$0, FilterEventType type, @StringRes int i10) {
                super(new a(i10, this$0, type), null, null, null, false, 30, null);
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(type, "type");
                this.type = type;
                this.titleId = i10;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$e */
        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"com/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$e", "LN4/o;", "LG/f;", "type", "", "titleId", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/f;I)V", "g", "LG/f;", "getType", "()LG/f;", "h", "I", "getTitleId", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class e extends C1377o<e> {

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final FilterRequestOrigin type;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            public final int titleId;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$e$a */
            /* JADX INFO: compiled from: FilterRequestsFragment.kt */
            @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructCTI, RecyclerAdapter.b, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f23912e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FilterRequestsFragment f23913i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ FilterRequestOrigin f23914j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$e$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11504a extends Lambda implements Function1<Boolean, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ FilterRequestsFragment f23915e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ FilterRequestOrigin f23916i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11504a(FilterRequestsFragment filterRequestsFragment, FilterRequestOrigin filterRequestOrigin) {
                        super(1);
                        this.f23915e = filterRequestsFragment;
                        this.f23916i = filterRequestOrigin;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22805a(boolean z9) {
                        this.f23915e.m22785U().m12420u(this.f23916i, z9);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        m22805a(bool.booleanValue());
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(int i10, FilterRequestsFragment filterRequestsFragment, FilterRequestOrigin filterRequestOrigin) {
                    super(3);
                    this.f23912e = i10;
                    this.f23913i = filterRequestsFragment;
                    this.f23914j = filterRequestOrigin;
                }

                /* JADX INFO: renamed from: a */
                public final void m22804a(UniversalViewHolder.a aVar, ConstructCTI view, RecyclerAdapter.b bVar) {
                    Intrinsics3.m34267g(aVar, "$this$null");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                    view.setMiddleTitle(this.f23912e);
                    view.m24260t(this.f23913i.m22785U().m12407h().contains(this.f23914j), new C11504a(this.f23913i, this.f23914j));
                    view.setCompoundButtonTalkback(this.f23912e);
                }

                @Override // p488t7.InterfaceC10191o
                public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructCTI constructCTI, RecyclerAdapter.b bVar) {
                    m22804a(aVar, constructCTI, bVar);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(FilterRequestsFragment this$0, FilterRequestOrigin type, @StringRes int i10) {
                super(new a(i10, this$0, type), null, null, null, false, 30, null);
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(type, "type");
                this.type = type;
                this.titleId = i10;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$f */
        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"com/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$f", "LN4/o;", "LG/g;", "type", "", "titleId", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/g;I)V", "g", "LG/g;", "getType", "()LG/g;", "h", "I", "getTitleId", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class f extends C1377o<f> {

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final FilterRequestType type;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            public final int titleId;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$f$a */
            /* JADX INFO: compiled from: FilterRequestsFragment.kt */
            @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructCTI, RecyclerAdapter.b, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f23919e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FilterRequestsFragment f23920i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ FilterRequestType f23921j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$f$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11505a extends Lambda implements Function1<Boolean, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ FilterRequestsFragment f23922e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ FilterRequestType f23923i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11505a(FilterRequestsFragment filterRequestsFragment, FilterRequestType filterRequestType) {
                        super(1);
                        this.f23922e = filterRequestsFragment;
                        this.f23923i = filterRequestType;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22807a(boolean z9) {
                        this.f23922e.m22785U().m12421v(this.f23923i, z9);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        m22807a(bool.booleanValue());
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(int i10, FilterRequestsFragment filterRequestsFragment, FilterRequestType filterRequestType) {
                    super(3);
                    this.f23919e = i10;
                    this.f23920i = filterRequestsFragment;
                    this.f23921j = filterRequestType;
                }

                /* JADX INFO: renamed from: a */
                public final void m22806a(UniversalViewHolder.a aVar, ConstructCTI view, RecyclerAdapter.b bVar) {
                    Intrinsics3.m34267g(aVar, "$this$null");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                    view.setMiddleTitle(this.f23919e);
                    view.m24260t(this.f23920i.m22785U().m12408i().contains(this.f23921j), new C11505a(this.f23920i, this.f23921j));
                    view.setCompoundButtonTalkback(this.f23919e);
                }

                @Override // p488t7.InterfaceC10191o
                public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructCTI constructCTI, RecyclerAdapter.b bVar) {
                    m22806a(aVar, constructCTI, bVar);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(FilterRequestsFragment this$0, FilterRequestType type, @StringRes int i10) {
                super(new a(i10, this$0, type), null, null, null, false, 30, null);
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(type, "type");
                this.type = type;
                this.titleId = i10;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g */
        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"com/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$g", "LN4/S;", "Ld3/a;", "type", "", "titleId", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ld3/a;I)V", "g", "Ld3/a;", "getType", "()Ld3/a;", "h", "I", "getTitleId", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class g extends AbstractC1350S<g> {

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final ResourceType type;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            public final int titleId;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g$a */
            /* JADX INFO: compiled from: FilterRequestsFragment.kt */
            @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f23926e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FilterRequestsFragment f23927i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ ResourceType f23928j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "isChecked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11506a extends Lambda implements Function1<Boolean, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ FilterRequestsFragment f23929e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ ResourceType f23930i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11506a(FilterRequestsFragment filterRequestsFragment, ResourceType resourceType) {
                        super(1);
                        this.f23929e = filterRequestsFragment;
                        this.f23930i = resourceType;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22809a(boolean z9) {
                        this.f23929e.m22785U().m12422w(this.f23930i, z9);
                        InterfaceC10177a interfaceC10177a = (InterfaceC10177a) this.f23929e.webRequestGroupStateHolder.m1363a();
                        if (interfaceC10177a != null) {
                            interfaceC10177a.invoke();
                        }
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        m22809a(bool.booleanValue());
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$g$a$b */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<Boolean, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ConstructCTI f23931e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(ConstructCTI constructCTI) {
                        super(1);
                        this.f23931e = constructCTI;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22810a(boolean z9) {
                        this.f23931e.setCheckedQuietly(z9);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        m22810a(bool.booleanValue());
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(int i10, FilterRequestsFragment filterRequestsFragment, ResourceType resourceType) {
                    super(3);
                    this.f23926e = i10;
                    this.f23927i = filterRequestsFragment;
                    this.f23928j = resourceType;
                }

                /* JADX INFO: renamed from: a */
                public final void m22808a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                    Intrinsics3.m34267g(aVar, "$this$null");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                    ConstructCTI constructCTI = view instanceof ConstructCTI ? (ConstructCTI) view : null;
                    if (constructCTI != null) {
                        int i10 = this.f23926e;
                        FilterRequestsFragment filterRequestsFragment = this.f23927i;
                        ResourceType resourceType = this.f23928j;
                        constructCTI.setMiddleTitle(i10);
                        constructCTI.m24260t(filterRequestsFragment.m22785U().m12409j().contains(resourceType), new C11506a(filterRequestsFragment, resourceType));
                        constructCTI.setCompoundButtonTalkback(i10);
                        Map map = filterRequestsFragment.resourceTypeCheckedHolders;
                        Object optionalHolder = map.get(resourceType);
                        if (optionalHolder == null) {
                            optionalHolder = new OptionalHolder(null, 1, null);
                            map.put(resourceType, optionalHolder);
                        }
                        ((OptionalHolder) optionalHolder).m1367e(new b(constructCTI));
                    }
                }

                @Override // p488t7.InterfaceC10191o
                public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                    m22808a(aVar, view, bVar);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(FilterRequestsFragment this$0, ResourceType type, @StringRes int i10) {
                super(C7991g.f28431t3, new a(i10, this$0, type), null, null, null, false, 60, null);
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(type, "type");
                this.type = type;
                this.titleId = i10;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$h */
        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"com/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$h", "LN4/v;", "Lh/d$d;", "app", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Lh/d$d;)V", "g", "Lh/d$d;", "getApp", "()Lh/d$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class h extends C1384v<h> {

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final AppsProvider.d app;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$h$a */
            /* JADX INFO: compiled from: FilterRequestsFragment.kt */
            @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FilterRequestsFragment f23933e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AppsProvider.d f23934i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$h$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11507a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ FilterRequestsFragment f23935e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ AppsProvider.d f23936i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11507a(FilterRequestsFragment filterRequestsFragment, AppsProvider.d dVar) {
                        super(0);
                        this.f23935e = filterRequestsFragment;
                        this.f23936i = dVar;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        this.f23935e.m22785U().m12417r(this.f23936i.getPackageName(), false);
                        RecyclerAssistant recyclerAssistant = this.f23935e.recyclerAssistant;
                        if (recyclerAssistant != null) {
                            recyclerAssistant.m8658a();
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(FilterRequestsFragment filterRequestsFragment, AppsProvider.d dVar) {
                    super(3);
                    this.f23933e = filterRequestsFragment;
                    this.f23934i = dVar;
                }

                /* JADX INFO: renamed from: a */
                public final void m22811a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                    Intrinsics3.m34267g(aVar, "$this$null");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                    Icon icon = (Icon) this.f23933e.m22780R().m39907i(this.f23934i.getPackageName());
                    StartImage.a.m37261b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                    view.setMiddleTitle(this.f23934i.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String());
                    EndImage.a.m37252a(view, C7989e.f27407U0, false, 2, null);
                    view.setEndIconClickListener(new C11507a(this.f23933e, this.f23934i));
                }

                @Override // p488t7.InterfaceC10191o
                public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                    m22811a(aVar, constructITI, bVar);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(FilterRequestsFragment this$0, AppsProvider.d app) {
                super(new a(this$0, app), null, null, null, false, 30, null);
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(app, "app");
                this.app = app;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$i */
        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"com/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$i", "LN4/v;", "Lt1/c;", "company", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Lt1/c;)V", "g", "Lt1/c;", "getCompany", "()Lt1/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class i extends C1384v<i> {

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final Company company;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$i$a */
            /* JADX INFO: compiled from: FilterRequestsFragment.kt */
            @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Company f23938e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FilterRequestsFragment f23939i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$i$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11508a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ FilterRequestsFragment f23940e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Company f23941i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11508a(FilterRequestsFragment filterRequestsFragment, Company company) {
                        super(0);
                        this.f23940e = filterRequestsFragment;
                        this.f23941i = company;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        this.f23940e.m22785U().m12418s(this.f23941i.getName(), false);
                        RecyclerAssistant recyclerAssistant = this.f23940e.recyclerAssistant;
                        if (recyclerAssistant != null) {
                            recyclerAssistant.m8658a();
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Company company, FilterRequestsFragment filterRequestsFragment) {
                    super(3);
                    this.f23938e = company;
                    this.f23939i = filterRequestsFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m22812a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                    Intrinsics3.m34267g(aVar, "$this$null");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                    view.setMiddleTitle(this.f23938e.getDisplayName());
                    EndImage.a.m37252a(view, C7989e.f27407U0, false, 2, null);
                    view.setEndIconClickListener(new C11508a(this.f23939i, this.f23938e));
                }

                @Override // p488t7.InterfaceC10191o
                public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                    m22812a(aVar, constructITI, bVar);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(FilterRequestsFragment this$0, Company company) {
                super(new a(company, this$0), null, null, null, false, 30, null);
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(company, "company");
                this.company = company;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$j */
        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"com/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$j", "LN4/o;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class j extends C1377o<j> {

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$j$a */
            /* JADX INFO: compiled from: FilterRequestsFragment.kt */
            @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructCTI, RecyclerAdapter.b, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FilterRequestsFragment f23942e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$j$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11509a extends Lambda implements Function1<Boolean, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ FilterRequestsFragment f23943e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11509a(FilterRequestsFragment filterRequestsFragment) {
                        super(1);
                        this.f23943e = filterRequestsFragment;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22814a(boolean z9) {
                        this.f23943e.m22785U().m12424y(z9);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        m22814a(bool.booleanValue());
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(FilterRequestsFragment filterRequestsFragment) {
                    super(3);
                    this.f23942e = filterRequestsFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m22813a(UniversalViewHolder.a aVar, ConstructCTI view, RecyclerAdapter.b bVar) {
                    Intrinsics3.m34267g(aVar, "$this$null");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                    view.setMiddleTitle(C7996l.f29558Y7);
                    view.m24260t(this.f23942e.m22785U().m12413n(), new C11509a(this.f23942e));
                    view.setCompoundButtonTalkback(C7996l.f29558Y7);
                }

                @Override // p488t7.InterfaceC10191o
                public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructCTI constructCTI, RecyclerAdapter.b bVar) {
                    m22813a(aVar, constructCTI, bVar);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(FilterRequestsFragment this$0) {
                super(new a(this$0), null, null, null, false, 30, null);
                Intrinsics3.m34267g(this$0, "this$0");
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k */
        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"com/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$k", "LN4/S;", "LG/e;", "type", "", "titleId", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/e;I)V", "g", "LG/e;", "getType", "()LG/e;", "h", "I", "getTitleId", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class k extends AbstractC1350S<k> {

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final FilterEventType type;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            public final int titleId;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a */
            /* JADX INFO: compiled from: FilterRequestsFragment.kt */
            @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f23946e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FilterRequestsFragment f23947i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ FilterEventType f23948j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "isChecked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11510a extends Lambda implements Function1<Boolean, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ FilterRequestsFragment f23949e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ FilterEventType f23950i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11510a(FilterRequestsFragment filterRequestsFragment, FilterEventType filterEventType) {
                        super(1);
                        this.f23949e = filterRequestsFragment;
                        this.f23950i = filterEventType;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22816a(boolean z9) {
                        this.f23949e.m22785U().m12419t(this.f23950i, z9);
                        InterfaceC10177a interfaceC10177a = (InterfaceC10177a) this.f23949e.connectionGroupStateHolder.m1363a();
                        if (interfaceC10177a != null) {
                            interfaceC10177a.invoke();
                        }
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        m22816a(bool.booleanValue());
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a$b */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<Boolean, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ConstructCTI f23951e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(ConstructCTI constructCTI) {
                        super(1);
                        this.f23951e = constructCTI;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22817a(boolean z9) {
                        this.f23951e.setCheckedQuietly(z9);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        m22817a(bool.booleanValue());
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a$c */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class c extends Lambda implements Function1<Boolean, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ConstructCTI f23952e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public c(ConstructCTI constructCTI) {
                        super(1);
                        this.f23952e = constructCTI;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22818a(boolean z9) {
                        this.f23952e.setCheckedQuietly(z9);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        m22818a(bool.booleanValue());
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$k$a$d */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                public /* synthetic */ class d {

                    /* JADX INFO: renamed from: a */
                    public static final /* synthetic */ int[] f23953a;

                    static {
                        int[] iArr = new int[FilterEventType.values().length];
                        try {
                            iArr[FilterEventType.Firewall.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[FilterEventType.Connection.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        f23953a = iArr;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(int i10, FilterRequestsFragment filterRequestsFragment, FilterEventType filterEventType) {
                    super(3);
                    this.f23946e = i10;
                    this.f23947i = filterRequestsFragment;
                    this.f23948j = filterEventType;
                }

                /* JADX INFO: renamed from: a */
                public final void m22815a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                    Intrinsics3.m34267g(aVar, "$this$null");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                    ConstructCTI constructCTI = view instanceof ConstructCTI ? (ConstructCTI) view : null;
                    if (constructCTI != null) {
                        int i10 = this.f23946e;
                        FilterRequestsFragment filterRequestsFragment = this.f23947i;
                        FilterEventType filterEventType = this.f23948j;
                        constructCTI.setMiddleTitle(i10);
                        constructCTI.m24260t(filterRequestsFragment.m22785U().m12406g().contains(filterEventType), new C11510a(filterRequestsFragment, filterEventType));
                        constructCTI.setCompoundButtonTalkback(i10);
                        int i11 = d.f23953a[filterEventType.ordinal()];
                        if (i11 == 1) {
                            filterRequestsFragment.firewallSubItemCheckedHolder.m1367e(new b(constructCTI));
                        } else {
                            if (i11 != 2) {
                                return;
                            }
                            filterRequestsFragment.connectionSubItemCheckedHolder.m1367e(new c(constructCTI));
                        }
                    }
                }

                @Override // p488t7.InterfaceC10191o
                public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                    m22815a(aVar, view, bVar);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(FilterRequestsFragment this$0, FilterEventType type, @StringRes int i10) {
                super(C7991g.f28431t3, new a(i10, this$0, type), null, null, null, false, 60, null);
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(type, "type");
                this.type = type;
                this.titleId = i10;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$l */
        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"com/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$l", "LN4/S;", "", "titleId", "<init>", "(I)V", "g", "I", "getTitleId", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class l extends AbstractC1350S<l> {

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final int titleId;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$l$a */
            /* JADX INFO: compiled from: FilterRequestsFragment.kt */
            @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f23955e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(int i10) {
                    super(3);
                    this.f23955e = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m22819a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                    Intrinsics3.m34267g(aVar, "$this$null");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                    TextView textView = view instanceof TextView ? (TextView) view : null;
                    if (textView != null) {
                        textView.setText(this.f23955e);
                    }
                }

                @Override // p488t7.InterfaceC10191o
                public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                    m22819a(aVar, view, bVar);
                    return Unit.f31232a;
                }
            }

            public l(@StringRes int i10) {
                super(C7991g.f28238Q3, new a(i10), null, null, null, false, 60, null);
                this.titleId = i10;
            }
        }

        public C6475e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m22797a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(FilterRequestsFragment.this));
            linearRecycler.m8718q(b.f23898e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m22797a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f */
    /* JADX INFO: compiled from: FilterRequestsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6476f extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<AppsProvider.d> f23956e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterRequestsFragment f23957i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a */
        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<AppsProvider.d> f23958e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterRequestsFragment f23959i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilterRequestsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11511a extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructLEIT f23960e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ List<AppsProvider.d> f23961i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ FilterRequestsFragment f23962j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Dialog f23963k;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11512a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ List<AppsProvider.d> f23964e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ FilterRequestsFragment f23965i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Dialog f23966j;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: Comparisons.kt */
                    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11513a<T> implements Comparator {
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t10, T t11) {
                            return Comparisons.m29845d(((AppsProvider.d) t10).getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), ((AppsProvider.d) t11).getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String());
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11512a(List<AppsProvider.d> list, FilterRequestsFragment filterRequestsFragment, Dialog dialog) {
                        super(1);
                        this.f23964e = list;
                        this.f23965i = filterRequestsFragment;
                        this.f23966j = dialog;
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                        invoke2(list);
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(List<AbstractC1350S<?>> entities) {
                        Intrinsics3.m34267g(entities, "$this$entities");
                        List listM28185S0 = _Collections.m28185S0(this.f23964e, new C11513a());
                        FilterRequestsFragment filterRequestsFragment = this.f23965i;
                        Dialog dialog = this.f23966j;
                        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28185S0, 10));
                        Iterator it = listM28185S0.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new c(filterRequestsFragment, dialog, (AppsProvider.d) it.next()));
                        }
                        entities.addAll(arrayList);
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$b */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/U;", "Le7/E;", "a", "(LN4/U;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<SearchHandlers, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final b f23967e = new b();

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$b$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "query", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11514a extends Lambda implements Function2<AbstractC1350S<?>, String, Boolean> {

                        /* JADX INFO: renamed from: e */
                        public static final C11514a f23968e = new C11514a();

                        public C11514a() {
                            super(2);
                        }

                        @Override // p568kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final Boolean mo40893invoke(AbstractC1350S<?> filterWithNormalizedQuery, String query) {
                            Intrinsics3.m34267g(filterWithNormalizedQuery, "$this$filterWithNormalizedQuery");
                            Intrinsics3.m34267g(query, "query");
                            boolean z9 = false;
                            if (filterWithNormalizedQuery instanceof c) {
                                c cVar = (c) filterWithNormalizedQuery;
                                if (Strings2.m9014N(cVar.getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), query, true) || Strings2.m9014N(cVar.getApp().getPackageName(), query, true)) {
                                    z9 = true;
                                }
                            }
                            return Boolean.valueOf(z9);
                        }
                    }

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$b$b, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/L;", "Le7/E;", "a", "(LN4/L;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11515b extends Lambda implements Function1<PlaceholderHandler, Unit> {

                        /* JADX INFO: renamed from: e */
                        public static final C11515b f23969e = new C11515b();

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$b$b$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LN4/S;", "list", "", "a", "(Ljava/util/List;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11516a extends Lambda implements Function1<List<? extends AbstractC1350S<?>>, Boolean> {

                            /* JADX INFO: renamed from: e */
                            public static final C11516a f23970e = new C11516a();

                            public C11516a() {
                                super(1);
                            }

                            @Override // p568kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(List<? extends AbstractC1350S<?>> list) {
                                Intrinsics3.m34267g(list, "list");
                                return Boolean.valueOf(list.isEmpty());
                            }
                        }

                        public C11515b() {
                            super(1);
                        }

                        /* JADX INFO: renamed from: a */
                        public final void m22829a(PlaceholderHandler placeholder) {
                            Intrinsics3.m34267g(placeholder, "$this$placeholder");
                            placeholder.m8589c(C11516a.f23970e);
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(PlaceholderHandler placeholderHandler) {
                            m22829a(placeholderHandler);
                            return Unit.f31232a;
                        }
                    }

                    public b() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22827a(SearchHandlers search) {
                        Intrinsics3.m34267g(search, "$this$search");
                        SearchQueryNormalization.m37725a(search, C11514a.f23968e);
                        search.m8672h(new d(), C11515b.f23969e);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SearchHandlers searchHandlers) {
                        m22827a(searchHandlers);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$c */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"com/adguard/android/ui/fragment/statistics/FilterRequestsFragment$f$a$a$c", "LN4/v;", "Lh/d$d;", "app", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ly4/b;Lh/d$d;)V", "g", "Lh/d$d;", IntegerTokenConverter.CONVERTER_KEY, "()Lh/d$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
                public static final class c extends C1384v<c> {

                    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                    public final AppsProvider.d app;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$c$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11517a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ FilterRequestsFragment f23972e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ AppsProvider.d f23973i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ Dialog f23974j;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11517a(FilterRequestsFragment filterRequestsFragment, AppsProvider.d dVar, Dialog dialog) {
                            super(3);
                            this.f23972e = filterRequestsFragment;
                            this.f23973i = dVar;
                            this.f23974j = dialog;
                        }

                        /* JADX INFO: renamed from: c */
                        public static final void m22833c(FilterRequestsFragment this$0, AppsProvider.d app, Dialog dialog, View view) {
                            Intrinsics3.m34267g(this$0, "this$0");
                            Intrinsics3.m34267g(app, "$app");
                            Intrinsics3.m34267g(dialog, "$dialog");
                            this$0.m22785U().m12417r(app.getPackageName(), true);
                            dialog.dismiss();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m22834b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                            Intrinsics3.m34267g(aVar, "$this$null");
                            Intrinsics3.m34267g(view, "view");
                            Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                            Icon icon = (Icon) this.f23972e.m22780R().m39907i(this.f23973i.getPackageName());
                            StartImage.a.m37261b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                            view.setMiddleTitle(this.f23973i.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String());
                            final FilterRequestsFragment filterRequestsFragment = this.f23972e;
                            final AppsProvider.d dVar = this.f23973i;
                            final Dialog dialog = this.f23974j;
                            view.setOnClickListener(new View.OnClickListener() { // from class: l2.T
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    FilterRequestsFragment.C6476f.a.C11511a.c.C11517a.m22833c(filterRequestsFragment, dVar, dialog, view2);
                                }
                            });
                        }

                        @Override // p488t7.InterfaceC10191o
                        public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                            m22834b(aVar, constructITI, bVar);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public c(FilterRequestsFragment this$0, Dialog dialog, AppsProvider.d app) {
                        super(new C11517a(this$0, app, dialog), null, null, null, false, 30, null);
                        Intrinsics3.m34267g(this$0, "this$0");
                        Intrinsics3.m34267g(dialog, "$dialog");
                        Intrinsics3.m34267g(app, "app");
                        this.app = app;
                    }

                    /* JADX INFO: renamed from: i, reason: from getter */
                    public final AppsProvider.d getApp() {
                        return this.app;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$d */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"com/adguard/android/ui/fragment/statistics/FilterRequestsFragment$f$a$a$d", "LN4/S;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
                public static final class d extends AbstractC1350S<d> {

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$d$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11518a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

                        /* JADX INFO: renamed from: e */
                        public static final C11518a f23975e = new C11518a();

                        public C11518a() {
                            super(3);
                        }

                        /* JADX INFO: renamed from: a */
                        public final void m22835a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                            Intrinsics3.m34267g(aVar, "$this$null");
                            Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                            Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                        }

                        @Override // p488t7.InterfaceC10191o
                        public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                            m22835a(aVar, view, bVar);
                            return Unit.f31232a;
                        }
                    }

                    public d() {
                        super(C7991g.f28383m4, C11518a.f23975e, null, null, null, false, 60, null);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11511a(ConstructLEIT constructLEIT, List<AppsProvider.d> list, FilterRequestsFragment filterRequestsFragment, Dialog dialog) {
                    super(1);
                    this.f23960e = constructLEIT;
                    this.f23961i = list;
                    this.f23962j = filterRequestsFragment;
                    this.f23963k = dialog;
                }

                /* JADX INFO: renamed from: a */
                public final void m22826a(LinearRecyclerPackager linearRecycler) {
                    Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
                    linearRecycler.m8719r(new C11512a(this.f23961i, this.f23962j, this.f23963k));
                    ConstructLEIT searchView = this.f23960e;
                    Intrinsics3.m34266f(searchView, "$searchView");
                    linearRecycler.m8727z(searchView, b.f23967e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
                    m22826a(linearRecyclerPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<AppsProvider.d> list, FilterRequestsFragment filterRequestsFragment) {
                super(1);
                this.f23958e = list;
                this.f23959i = filterRequestsFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22824c(List apps, FilterRequestsFragment this$0, View view, Dialog dialog) {
                Intrinsics3.m34267g(apps, "$apps");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "dialog");
                ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f28132z8);
                RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
                if (recyclerView == null) {
                    return;
                }
                LinearRecyclerPackager2.m8586d(recyclerView, null, new C11511a(constructLEIT, apps, this$0, dialog), 2, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m22825b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                customView.m1808c(true);
                final List<AppsProvider.d> list = this.f23958e;
                final FilterRequestsFragment filterRequestsFragment = this.f23959i;
                customView.m1806a(new ViewConfiguration() { // from class: l2.S
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        FilterRequestsFragment.C6476f.a.m22824c(list, filterRequestsFragment, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m22825b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6476f(List<AppsProvider.d> list, FilterRequestsFragment filterRequestsFragment) {
            super(1);
            this.f23956e = list;
            this.f23957i = filterRequestsFragment;
        }

        /* JADX INFO: renamed from: c */
        public static final void m22821c(FilterRequestsFragment this$0, Dialog it) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(it, "it");
            RecyclerAssistant recyclerAssistant = this$0.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m22822b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f30242o7);
            defaultDialog.m1281o().m1315g(C7996l.f30199n7);
            defaultDialog.m1298C(C7991g.f28405p5, new a(this.f23956e, this.f23957i));
            final FilterRequestsFragment filterRequestsFragment = this.f23957i;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: l2.Q
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    FilterRequestsFragment.C6476f.m22821c(filterRequestsFragment, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m22822b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g */
    /* JADX INFO: compiled from: FilterRequestsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6477g extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<Company> f23976e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterRequestsFragment f23977i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a */
        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<Company> f23978e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterRequestsFragment f23979i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilterRequestsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11519a extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructLEIT f23980e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ List<Company> f23981i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ FilterRequestsFragment f23982j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Dialog f23983k;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11520a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ List<Company> f23984e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ FilterRequestsFragment f23985i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Dialog f23986j;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: Comparisons.kt */
                    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11521a<T> implements Comparator {
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t10, T t11) {
                            return Comparisons.m29845d(((Company) t10).getDisplayName(), ((Company) t11).getDisplayName());
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11520a(List<Company> list, FilterRequestsFragment filterRequestsFragment, Dialog dialog) {
                        super(1);
                        this.f23984e = list;
                        this.f23985i = filterRequestsFragment;
                        this.f23986j = dialog;
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                        invoke2(list);
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(List<AbstractC1350S<?>> entities) {
                        Intrinsics3.m34267g(entities, "$this$entities");
                        List listM28185S0 = _Collections.m28185S0(this.f23984e, new C11521a());
                        FilterRequestsFragment filterRequestsFragment = this.f23985i;
                        Dialog dialog = this.f23986j;
                        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28185S0, 10));
                        Iterator it = listM28185S0.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new c(filterRequestsFragment, dialog, (Company) it.next()));
                        }
                        entities.addAll(arrayList);
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a$a$b */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/U;", "Le7/E;", "a", "(LN4/U;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<SearchHandlers, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final b f23987e = new b();

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a$a$b$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "query", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11522a extends Lambda implements Function2<AbstractC1350S<?>, String, Boolean> {

                        /* JADX INFO: renamed from: e */
                        public static final C11522a f23988e = new C11522a();

                        public C11522a() {
                            super(2);
                        }

                        @Override // p568kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final Boolean mo40893invoke(AbstractC1350S<?> filterWithNormalizedQuery, String query) {
                            Intrinsics3.m34267g(filterWithNormalizedQuery, "$this$filterWithNormalizedQuery");
                            Intrinsics3.m34267g(query, "query");
                            boolean z9 = false;
                            if (filterWithNormalizedQuery instanceof c) {
                                c cVar = (c) filterWithNormalizedQuery;
                                if (Strings2.m9014N(cVar.getCompany().getDisplayName(), query, true) || Strings2.m9014N(cVar.getCompany().getName(), query, true)) {
                                    z9 = true;
                                }
                            }
                            return Boolean.valueOf(z9);
                        }
                    }

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a$a$b$b, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/L;", "Le7/E;", "a", "(LN4/L;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11523b extends Lambda implements Function1<PlaceholderHandler, Unit> {

                        /* JADX INFO: renamed from: e */
                        public static final C11523b f23989e = new C11523b();

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a$a$b$b$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LN4/S;", "list", "", "a", "(Ljava/util/List;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11524a extends Lambda implements Function1<List<? extends AbstractC1350S<?>>, Boolean> {

                            /* JADX INFO: renamed from: e */
                            public static final C11524a f23990e = new C11524a();

                            public C11524a() {
                                super(1);
                            }

                            @Override // p568kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(List<? extends AbstractC1350S<?>> list) {
                                Intrinsics3.m34267g(list, "list");
                                return Boolean.valueOf(list.isEmpty());
                            }
                        }

                        public C11523b() {
                            super(1);
                        }

                        /* JADX INFO: renamed from: a */
                        public final void m22845a(PlaceholderHandler placeholder) {
                            Intrinsics3.m34267g(placeholder, "$this$placeholder");
                            placeholder.m8589c(C11524a.f23990e);
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(PlaceholderHandler placeholderHandler) {
                            m22845a(placeholderHandler);
                            return Unit.f31232a;
                        }
                    }

                    public b() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22843a(SearchHandlers search) {
                        Intrinsics3.m34267g(search, "$this$search");
                        SearchQueryNormalization.m37725a(search, C11522a.f23988e);
                        search.m8672h(new d(), C11523b.f23989e);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SearchHandlers searchHandlers) {
                        m22843a(searchHandlers);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a$a$c */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"com/adguard/android/ui/fragment/statistics/FilterRequestsFragment$g$a$a$c", "LN4/v;", "Lt1/c;", "company", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Ly4/b;Lt1/c;)V", "g", "Lt1/c;", IntegerTokenConverter.CONVERTER_KEY, "()Lt1/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
                public static final class c extends C1384v<c> {

                    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                    public final Company company;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a$a$c$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11525a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Company f23992e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ FilterRequestsFragment f23993i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ Dialog f23994j;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11525a(Company company, FilterRequestsFragment filterRequestsFragment, Dialog dialog) {
                            super(3);
                            this.f23992e = company;
                            this.f23993i = filterRequestsFragment;
                            this.f23994j = dialog;
                        }

                        /* JADX INFO: renamed from: c */
                        public static final void m22849c(FilterRequestsFragment this$0, Company company, Dialog dialog, View view) {
                            Intrinsics3.m34267g(this$0, "this$0");
                            Intrinsics3.m34267g(company, "$company");
                            Intrinsics3.m34267g(dialog, "$dialog");
                            this$0.m22785U().m12418s(company.getName(), true);
                            dialog.dismiss();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m22850b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                            Intrinsics3.m34267g(aVar, "$this$null");
                            Intrinsics3.m34267g(view, "view");
                            Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                            view.setMiddleTitle(this.f23992e.getDisplayName());
                            final FilterRequestsFragment filterRequestsFragment = this.f23993i;
                            final Company company = this.f23992e;
                            final Dialog dialog = this.f23994j;
                            view.setOnClickListener(new View.OnClickListener() { // from class: l2.W
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    FilterRequestsFragment.C6477g.a.C11519a.c.C11525a.m22849c(filterRequestsFragment, company, dialog, view2);
                                }
                            });
                        }

                        @Override // p488t7.InterfaceC10191o
                        public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                            m22850b(aVar, constructITI, bVar);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public c(FilterRequestsFragment this$0, Dialog dialog, Company company) {
                        super(new C11525a(company, this$0, dialog), null, null, null, false, 30, null);
                        Intrinsics3.m34267g(this$0, "this$0");
                        Intrinsics3.m34267g(dialog, "$dialog");
                        Intrinsics3.m34267g(company, "company");
                        this.company = company;
                    }

                    /* JADX INFO: renamed from: i, reason: from getter */
                    public final Company getCompany() {
                        return this.company;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a$a$d */
                /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"com/adguard/android/ui/fragment/statistics/FilterRequestsFragment$g$a$a$d", "LN4/S;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
                public static final class d extends AbstractC1350S<d> {

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$g$a$a$d$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: FilterRequestsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11526a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

                        /* JADX INFO: renamed from: e */
                        public static final C11526a f23995e = new C11526a();

                        public C11526a() {
                            super(3);
                        }

                        /* JADX INFO: renamed from: a */
                        public final void m22851a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                            Intrinsics3.m34267g(aVar, "$this$null");
                            Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                            Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                        }

                        @Override // p488t7.InterfaceC10191o
                        public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                            m22851a(aVar, view, bVar);
                            return Unit.f31232a;
                        }
                    }

                    public d() {
                        super(C7991g.f28383m4, C11526a.f23995e, null, null, null, false, 60, null);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11519a(ConstructLEIT constructLEIT, List<Company> list, FilterRequestsFragment filterRequestsFragment, Dialog dialog) {
                    super(1);
                    this.f23980e = constructLEIT;
                    this.f23981i = list;
                    this.f23982j = filterRequestsFragment;
                    this.f23983k = dialog;
                }

                /* JADX INFO: renamed from: a */
                public final void m22842a(LinearRecyclerPackager linearRecycler) {
                    Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
                    linearRecycler.m8719r(new C11520a(this.f23981i, this.f23982j, this.f23983k));
                    ConstructLEIT searchView = this.f23980e;
                    Intrinsics3.m34266f(searchView, "$searchView");
                    linearRecycler.m8727z(searchView, b.f23987e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
                    m22842a(linearRecyclerPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<Company> list, FilterRequestsFragment filterRequestsFragment) {
                super(1);
                this.f23978e = list;
                this.f23979i = filterRequestsFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m22840c(List companies, FilterRequestsFragment this$0, View view, Dialog dialog) {
                Intrinsics3.m34267g(companies, "$companies");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "dialog");
                ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f28132z8);
                RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
                if (recyclerView == null) {
                    return;
                }
                LinearRecyclerPackager2.m8586d(recyclerView, null, new C11519a(constructLEIT, companies, this$0, dialog), 2, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m22841b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                customView.m1808c(true);
                final List<Company> list = this.f23978e;
                final FilterRequestsFragment filterRequestsFragment = this.f23979i;
                customView.m1806a(new ViewConfiguration() { // from class: l2.V
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        FilterRequestsFragment.C6477g.a.m22840c(list, filterRequestsFragment, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m22841b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6477g(List<Company> list, FilterRequestsFragment filterRequestsFragment) {
            super(1);
            this.f23976e = list;
            this.f23977i = filterRequestsFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m22837c(FilterRequestsFragment this$0, Dialog it) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(it, "it");
            RecyclerAssistant recyclerAssistant = this$0.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m22838b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f30328q7);
            defaultDialog.m1281o().m1315g(C7996l.f30285p7);
            defaultDialog.m1298C(C7991g.f28405p5, new a(this.f23976e, this.f23977i));
            final FilterRequestsFragment filterRequestsFragment = this.f23977i;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: l2.U
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    FilterRequestsFragment.C6477g.m22837c(filterRequestsFragment, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m22838b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$h */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6478h extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23996e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6478h(String str) {
            super(0);
            this.f23996e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f23996e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$i */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6479i extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23997e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6479i(String str) {
            super(0);
            this.f23997e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f23997e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6480j extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f23998e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6480j(Fragment fragment) {
            super(0);
            this.f23998e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f23998e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6481k extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f23999e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6481k(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f23999e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f23999e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$l */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6482l extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f24000e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6482l(Lazy5 lazy5) {
            super(0);
            this.f24000e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f24000e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$m */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6483m extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f24001e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f24002i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6483m(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f24001e = interfaceC10177a;
            this.f24002i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f24001e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f24002i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public FilterRequestsFragment() {
        C6479i c6479i = new C6479i(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6481k(new C6480j(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(FilterRequestsViewModel2.class), new C6482l(lazy5M27661a), new C6483m(null, lazy5M27661a), c6479i);
        DI di = DI.f41138a;
        this.iconCache = LazyJVM.m27662b(new C6478h(null));
        this.connectionGroupStateHolder = new OptionalHolder<>(null, 1, null);
        this.firewallSubItemCheckedHolder = new OptionalHolder<>(null, 1, null);
        this.connectionSubItemCheckedHolder = new OptionalHolder<>(null, 1, null);
        this.webRequestGroupStateHolder = new OptionalHolder<>(null, 1, null);
        this.resourceTypeCheckedHolders = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final MemCache<String, Icon> m22780R() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: renamed from: V */
    public static final void m22781V(FilterRequestsFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m22785U().m12401b();
        Fragment3.findNavController(this$0).popBackStack();
    }

    /* JADX INFO: renamed from: W */
    public static final void m22782W(FilterRequestsFragment this$0, View view, View view2) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m22785U().m12416q();
        RecyclerAssistant recyclerAssistant = this$0.recyclerAssistant;
        if (recyclerAssistant != null) {
            recyclerAssistant.m8658a();
        }
        Animation.m29562l(Animation.f32811a, new View[]{view}, true, 0L, new C6474d(view), 4, null);
    }

    @StringRes
    /* JADX INFO: renamed from: S */
    public final int m22783S(FilterRequestOrigin filterRequestOrigin) {
        int i10 = C6473c.f23891b[filterRequestOrigin.ordinal()];
        if (i10 == 1) {
            return C7996l.f29138O7;
        }
        if (i10 == 2) {
            return C7996l.f29180P7;
        }
        throw new NoWhenBranchMatchedException();
    }

    @StringRes
    /* JADX INFO: renamed from: T */
    public final int m22784T(FilterRequestType filterRequestType) {
        switch (C6473c.f23890a[filterRequestType.ordinal()]) {
            case 1:
                return C7996l.f29474W7;
            case 2:
                return C7996l.f29264R7;
            case 3:
                return C7996l.f29348T7;
            case 4:
                return C7996l.f29432V7;
            case 5:
                return C7996l.f29516X7;
            case 6:
                return C7996l.f29306S7;
            case 7:
                return C7996l.f29390U7;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: U */
    public final FilterRequestsViewModel2 m22785U() {
        return (FilterRequestsViewModel2) this.vm.getValue();
    }

    /* JADX INFO: renamed from: X */
    public final RecyclerAssistant m22786X(RecyclerView recyclerView) {
        RecyclerAssistant recyclerAssistantM8586d = LinearRecyclerPackager2.m8586d(recyclerView, null, new C6475e(), 2, null);
        this.recyclerAssistant = recyclerAssistantM8586d;
        return recyclerAssistantM8586d;
    }

    /* JADX INFO: renamed from: Y */
    public final void m22787Y() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Add app to RecentActivity filter", null, null, new C6476f(m22785U().m12410k(), this), 4, null);
    }

    /* JADX INFO: renamed from: Z */
    public final void m22788Z() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Add company to RecentActivity filter", null, null, new C6477g(m22785U().m12402c(), this), 4, null);
    }

    /* JADX INFO: renamed from: a0 */
    public final ConstructHybridCheckBox.EnumC6925c m22789a0(ConnectionGroupSelection connectionGroupSelection) {
        if (connectionGroupSelection.getIsFirewallSelected() && connectionGroupSelection.getIsConnectionSelected()) {
            return ConstructHybridCheckBox.EnumC6925c.Checked;
        }
        return (connectionGroupSelection.getIsFirewallSelected() || connectionGroupSelection.getIsConnectionSelected()) ? ConstructHybridCheckBox.EnumC6925c.Indeterminate : ConstructHybridCheckBox.EnumC6925c.Unchecked;
    }

    /* JADX INFO: renamed from: b0 */
    public final ConstructHybridCheckBox.EnumC6925c m22790b0(FilterRequestsViewModel3 filterRequestsViewModel3) {
        int i10 = C6473c.f23892c[filterRequestsViewModel3.ordinal()];
        if (i10 == 1) {
            return ConstructHybridCheckBox.EnumC6925c.Checked;
        }
        if (i10 == 2) {
            return ConstructHybridCheckBox.EnumC6925c.Unchecked;
        }
        if (i10 == 3) {
            return ConstructHybridCheckBox.EnumC6925c.Indeterminate;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28199K0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.recyclerAssistant = null;
        this.resetButton = null;
        this.connectionGroupStateHolder.m1366d();
        this.firewallSubItemCheckedHolder.m1366d();
        this.connectionSubItemCheckedHolder.m1366d();
        this.webRequestGroupStateHolder.m1366d();
        this.resourceTypeCheckedHolders.clear();
        super.onDestroyView();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        final View viewFindViewById = view.findViewById(C7990f.f27912f8);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        if (recyclerView != null) {
            m22786X(recyclerView);
            View viewFindViewById2 = view.findViewById(C7990f.f27650I1);
            Intrinsics3.m34264d(viewFindViewById2);
            ShadowExtensions2.m13023f(recyclerView, new View[]{viewFindViewById2}, null, 2, null);
        }
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        if (collapsingView != null) {
            CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
            collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f28133z9)))));
        }
        this.resetButton = viewFindViewById;
        if (m22785U().m12415p()) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById3 = view.findViewById(C7990f.f27938i1);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: l2.N
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FilterRequestsFragment.m22781V(this.f36824e, view2);
                }
            });
        }
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: l2.O
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FilterRequestsFragment.m22782W(this.f36825e, viewFindViewById, view2);
                }
            });
        }
    }
}
