package com.adguard.android.p298ui.fragment.statistics;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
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
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.statistics.CompanyStatisticsFragment;
import com.adguard.android.p298ui.view.ConstructTTTS;
import com.adguard.android.p298ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;
import com.adguard.android.p298ui.viewmodel.statistics.support.NetworkTypeForUI;
import com.adguard.android.storage.DatePeriod;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.chart.ChartView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p025C4.SingleChoiceDialogPackager;
import p025C4.SingleChoiceDialogPackager2;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p035D4.Recycler3;
import p046E5.Icon;
import p053F2.SelectedItem3;
import p056F5.Localization;
import p213V2.CompanyStatisticsViewModel;
import p223W2.AppStatisticsData;
import p253Z2.DataConverters;
import p255Z4.NavigationFragment;
import p255Z4.NavigationTelemetryTrackingFragment;
import p288c1.DomainRequestsStatisticsData;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p334f7._Arrays;
import p337g.DatePeriodExtensions;
import p337g.NetworkTypeForUIExtensions;
import p337g.StatisticsSortedByExtensions;
import p337g.TupleDoubleDataUnitExtensions;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p406m2.LongRangeExtensions;
import p406m2.RequestsStatsSummaryExtensions;
import p409m5.Points4;
import p442p5.EndImage;
import p442p5.StartImage;
import p461r2.C10057b;
import p482t1.Company;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p518w4.ChartHandler;
import p518w4.ChartPackager;
import p518w4.ChartPackager2;
import p518w4.LegendHandler2;
import p528x3.CollectionExtensions;
import p530x5.MemCache;
import p530x5.Tuple2;
import p538y3.ColorExtensions;
import p539y4.Dialog;
import p540y5.DataConverter;
import p550z5.InformationQuantityConverter;
import p557N4.AbstractC1350S;
import p557N4.C1384v;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 V2\u00020\u0001:\u0011WXYZ[\\]^_`;BGLPSVB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ_\u0010\u001d\u001a\u00020\n*\u00020\r2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\b\u0012\u00060\u0010R\u00020\u00000\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00152\n\u0010\u0019\u001a\u00060\u0017R\u00020\u00182\n\u0010\u001c\u001a\u00060\u001aR\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010%\u001a\u0004\u0018\u00010\b2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J!\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010\u0003J%\u0010/\u001a\u00020.2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00152\u0006\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020\n2\u0006\u00102\u001a\u0002012\u0006\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020\n2\u0006\u00102\u001a\u0002012\u0006\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u00104J\u001f\u00108\u001a\u00020\n2\u0006\u00107\u001a\u0002062\u0006\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u00109R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R'\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020A0@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010<\u001a\u0004\bC\u0010DR\u001b\u0010J\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010<\u001a\u0004\bH\u0010IR\u0016\u0010N\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010R\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010U\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006a"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "LZ4/m;", "<init>", "()V", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "", "company", "Landroid/view/View;", "sourceView", "Le7/E;", "U", "(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Landroid/view/View;)V", "Lcom/adguard/android/ui/view/ConstructTTTS;", "", "LF2/g;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$c;", "itemsWithChartConfiguration", "LC5/a;", "", "openedHolder", "LC5/b;", "selectedHolder", "LN4/P$b;", "LN4/P;", "adapterAssistant", "LN4/e0$a;", "LN4/e0;", "viewHolderAssistant", "R", "(Lcom/adguard/android/ui/view/ConstructTTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "LV2/f$f;", "configurationHolder", "companyName", "LN4/Q;", "S", "(LC5/b;Ljava/lang/String;)LN4/Q;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "selectedSortedBy", "V", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/lang/String;)V", "T", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "selectedNetworkType", "W", "(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Ljava/lang/String;)V", "LV2/f;", "k", "Le7/g;", "O", "()LV2/f;", "vm", "Lx5/n;", "LE5/b;", "l", "M", "()Lx5/n;", "iconCache", "LF5/f;", "m", "N", "()LF5/f;", "localization", "Landroidx/recyclerview/widget/RecyclerView;", "n", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "o", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "progress", "p", "LN4/Q;", "recyclerAssistant", "q", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CompanyStatisticsFragment extends NavigationTelemetryTrackingFragment {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 iconCache;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public RecyclerView recycler;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public AnimationView progress;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$A */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6411A extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23517e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6411A(String str) {
            super(0);
            this.f23517e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f23517e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$B */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6412B extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23518e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6412B(String str) {
            super(0);
            this.f23518e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f23518e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$C */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6413C extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f23519e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6413C(Fragment fragment) {
            super(0);
            this.f23519e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f23519e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$D */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6414D extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f23520e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6414D(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f23520e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f23520e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$E */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6415E extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f23521e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6415E(Lazy5 lazy5) {
            super(0);
            this.f23521e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f23521e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$F */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6416F extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f23522e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f23523i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6416F(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f23522e = interfaceC10177a;
            this.f23523i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f23522e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f23523i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$a */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$a;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "", "packageName", Action.NAME_ATTRIBUTE, "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V", "g", "Ljava/lang/String;", "getPackageName", "()Ljava/lang/String;", "h", "getName", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6417a extends C1384v<C6417a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CompanyStatisticsFragment f23526i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$a$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CompanyStatisticsFragment f23527e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f23528i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23529j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ long f23530k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ long f23531l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ long f23532m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CompanyStatisticsFragment companyStatisticsFragment, String str, String str2, long j10, long j11, long j12) {
                super(3);
                this.f23527e = companyStatisticsFragment;
                this.f23528i = str;
                this.f23529j = str2;
                this.f23530k = j10;
                this.f23531l = j11;
                this.f23532m = j12;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22572c(CompanyStatisticsFragment this$0, String packageName, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(packageName, "$packageName");
                int i10 = C7990f.f27626G;
                Bundle bundle = new Bundle();
                bundle.putString("package_name", packageName);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m22573b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                Icon icon = (Icon) this.f23527e.m22557M().m39907i(this.f23528i);
                StartImage.a.m37261b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                view.setMiddleTitle(this.f23529j);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setMiddleSummary(RequestsStatsSummaryExtensions.m34925a(context, this.f23527e.m22558N(), this.f23530k, this.f23531l, this.f23532m));
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final CompanyStatisticsFragment companyStatisticsFragment = this.f23527e;
                final String str = this.f23528i;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.y
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        CompanyStatisticsFragment.C6417a.a.m22572c(companyStatisticsFragment, str, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m22573b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6417a(CompanyStatisticsFragment companyStatisticsFragment, String packageName, String name, long j10, long j11, long j12) {
            super(new a(companyStatisticsFragment, packageName, name, j10, j11, j12), null, null, null, false, 30, null);
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(name, "name");
            this.f23526i = companyStatisticsFragment;
            this.packageName = packageName;
            this.name = name;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$b */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$b;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6418b extends AbstractC1350S<C6418b> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$b$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f23534e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m22574a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(C7996l.f30669y4);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22574a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$b$b */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$b;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6418b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23535e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6418b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6418b() {
            super(C7991g.f28291Z2, a.f23534e, null, b.f23535e, null, false, 52, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$c */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0082\u0004\u0018\u00002\u00020\u0001B3\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$c;", "", "", "colorAttrRes", "", "Lm5/k;", "points", "Le7/n;", "", "legend", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;ILjava/util/Collection;Le7/n;)V", "a", "I", "()I", "b", "Ljava/util/Collection;", "c", "()Ljava/util/Collection;", "Le7/n;", "()Le7/n;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6419c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int colorAttrRes;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Collection<Points4> points;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Tuples<String, String> legend;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ CompanyStatisticsFragment f23539d;

        public C6419c(@AttrRes CompanyStatisticsFragment companyStatisticsFragment, int i10, Collection<Points4> points, Tuples<String, String> legend) {
            Intrinsics3.m34267g(points, "points");
            Intrinsics3.m34267g(legend, "legend");
            this.f23539d = companyStatisticsFragment;
            this.colorAttrRes = i10;
            this.points = points;
            this.legend = legend;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getColorAttrRes() {
            return this.colorAttrRes;
        }

        /* JADX INFO: renamed from: b */
        public final Tuples<String, String> m22577b() {
            return this.legend;
        }

        /* JADX INFO: renamed from: c */
        public final Collection<Points4> m22578c() {
            return this.points;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$d */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0003R\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0004\u001a\u00060\u0003R\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$d;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$c;", "chartConfiguration", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$c;)V", "g", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6420d extends AbstractC1350S<C6420d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final C6419c chartConfiguration;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ CompanyStatisticsFragment f23541h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$d$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C6419c f23542e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lw4/b;", "", "Lm5/k;", "Le7/E;", "a", "(Lw4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11488a extends Lambda implements Function1<ChartPackager<Long, Long, Points4>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C6419c f23543e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f23544i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$d$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lw4/a;", "", "Lm5/k;", "Le7/E;", "a", "(Lw4/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11489a extends Lambda implements Function1<ChartHandler<Long, Long, Points4>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ View f23545e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ C6419c f23546i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11489a(View view, C6419c c6419c) {
                        super(1);
                        this.f23545e = view;
                        this.f23546i = c6419c;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22582a(ChartHandler<Long, Long, Points4> data) {
                        Intrinsics3.m34267g(data, "$this$data");
                        Context context = ((ChartView) this.f23545e).getContext();
                        Intrinsics3.m34266f(context, "getContext(...)");
                        data.m39531g(Integer.valueOf(ColorExtensions.m40365a(context, this.f23546i.getColorAttrRes())));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ChartHandler<Long, Long, Points4> chartHandler) {
                        m22582a(chartHandler);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$d$a$a$b */
                /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lw4/g;", "Le7/E;", "a", "(Lw4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<LegendHandler2, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ C6419c f23547e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(C6419c c6419c) {
                        super(1);
                        this.f23547e = c6419c;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22583a(LegendHandler2 legend) {
                        Intrinsics3.m34267g(legend, "$this$legend");
                        legend.m39562j(this.f23547e.m22577b().m27666c());
                        legend.m39561i(this.f23547e.m22577b().m27667d());
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LegendHandler2 legendHandler2) {
                        m22583a(legendHandler2);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11488a(C6419c c6419c, View view) {
                    super(1);
                    this.f23543e = c6419c;
                    this.f23544i = view;
                }

                /* JADX INFO: renamed from: a */
                public final void m22581a(ChartPackager<Long, Long, Points4> chart) {
                    Intrinsics3.m34267g(chart, "$this$chart");
                    chart.m39532a(this.f23543e.m22578c(), new C11489a(this.f23544i, this.f23543e));
                    chart.m39534c(new b(this.f23543e));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ChartPackager<Long, Long, Points4> chartPackager) {
                    m22581a(chartPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C6419c c6419c) {
                super(3);
                this.f23542e = c6419c;
            }

            /* JADX INFO: renamed from: a */
            public final void m22580a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                ChartPackager2.m39537b((ChartView) view, null, new C11488a(this.f23542e, view), 2, null);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22580a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$d$b */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$d;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6420d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23548e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6420d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$d$c */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$d;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6420d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C6419c f23549e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C6419c c6419c) {
                super(1);
                this.f23549e = c6419c;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6420d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f23549e, it.chartConfiguration));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6420d(CompanyStatisticsFragment companyStatisticsFragment, C6419c chartConfiguration) {
            super(C7991g.f28267V2, new a(chartConfiguration), null, b.f23548e, new c(chartConfiguration), false, 36, null);
            Intrinsics3.m34267g(chartConfiguration, "chartConfiguration");
            this.f23541h = companyStatisticsFragment;
            this.chartConfiguration = chartConfiguration;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$f */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$f;", "Lr2/b;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "LV2/f$b;", "bundleForDataUsage", "LV2/f$c;", "bundleForDataUsageCharts", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "LC5/a;", "", "openedHolder", "LC5/b;", "LF2/g;", "selectedHolder", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;LV2/f$b;LV2/f$c;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V", "g", "LV2/f$b;", IntegerTokenConverter.CONVERTER_KEY, "()LV2/f$b;", "h", "LV2/f$c;", "j", "()LV2/f$c;", "Lcom/adguard/android/storage/DatePeriod;", "l", "()Lcom/adguard/android/storage/DatePeriod;", "LC5/a;", "k", "()LC5/a;", "LC5/b;", "m", "()LC5/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6422f extends C10057b<C6422f> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final CompanyStatisticsViewModel.BundleForDataUsage bundleForDataUsage;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final CompanyStatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final DatePeriod selectedDatePeriod;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final OptionalHolder<SelectedItem3> selectedHolder;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ CompanyStatisticsFragment f23555l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$f$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/android/ui/view/ConstructTTTS;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/android/ui/view/ConstructTTTS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructTTTS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CompanyStatisticsViewModel.BundleForDataUsageCharts f23556e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DatePeriod f23557i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ CompanyStatisticsFragment f23558j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ CompanyStatisticsViewModel.BundleForDataUsage f23559k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Holder<Boolean> f23560l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f23561m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CompanyStatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts, DatePeriod datePeriod, CompanyStatisticsFragment companyStatisticsFragment, CompanyStatisticsViewModel.BundleForDataUsage bundleForDataUsage, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(3);
                this.f23556e = bundleForDataUsageCharts;
                this.f23557i = datePeriod;
                this.f23558j = companyStatisticsFragment;
                this.f23559k = bundleForDataUsage;
                this.f23560l = holder;
                this.f23561m = optionalHolder;
            }

            /* JADX INFO: renamed from: a */
            public final void m22591a(UniversalViewHolder.a aVar, ConstructTTTS view, RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                Tuples<String, String> tuplesM34911b = LongRangeExtensions.m34911b(this.f23556e.getRange(), this.f23557i, this.f23558j.m22558N());
                Map mapM28281k = Maps2.m28281k(Tuples3.m27680a(SelectedItem3.Start, new C6419c(this.f23558j, C7986b.f27267A, this.f23556e.m12311c(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.Middle, new C6419c(this.f23558j, C7986b.f27270D, this.f23556e.m12312d(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.End, new C6419c(this.f23558j, C7986b.f27305z, this.f23556e.m12310b(), tuplesM34911b)));
                Tuple2 tuple2M40422b = DataConverter.m40422b(new InformationQuantityConverter(), this.f23559k.getSaved(), 0, 2, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setStartTitle(TupleDoubleDataUnitExtensions.m28757a(tuple2M40422b, context));
                String string = view.getContext().getString(C7996l.f30718zA);
                Intrinsics3.m34266f(string, "getString(...)");
                view.setStartSummary(string);
                Tuple2 tuple2M40422b2 = DataConverter.m40422b(new InformationQuantityConverter(), this.f23559k.getSent(), 0, 2, null);
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                view.setMiddleTitle(TupleDoubleDataUnitExtensions.m28757a(tuple2M40422b2, context2));
                String string2 = view.getContext().getString(C7996l.f28546AA);
                Intrinsics3.m34266f(string2, "getString(...)");
                view.setMiddleSummary(string2);
                Tuple2 tuple2M40422b3 = DataConverter.m40422b(new InformationQuantityConverter(), this.f23559k.getReceived(), 0, 2, null);
                Context context3 = view.getContext();
                Intrinsics3.m34266f(context3, "getContext(...)");
                view.setEndTitle(TupleDoubleDataUnitExtensions.m28757a(tuple2M40422b3, context3));
                String string3 = view.getContext().getString(C7996l.f30675yA);
                Intrinsics3.m34266f(string3, "getString(...)");
                view.setEndSummary(string3);
                this.f23558j.m22561R(view, mapM28281k, this.f23560l, this.f23561m, assistant, aVar);
                view.m23453A(this.f23559k.getSaved(), this.f23559k.getSent(), this.f23559k.getReceived());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructTTTS constructTTTS, RecyclerAdapter.b bVar) {
                m22591a(aVar, constructTTTS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$f$b */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$f;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6422f, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23562e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6422f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$f$c */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$f;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6422f, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CompanyStatisticsViewModel.BundleForDataUsage f23563e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CompanyStatisticsViewModel.BundleForDataUsageCharts f23564i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DatePeriod f23565j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Holder<Boolean> f23566k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f23567l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(CompanyStatisticsViewModel.BundleForDataUsage bundleForDataUsage, CompanyStatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts, DatePeriod datePeriod, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(1);
                this.f23563e = bundleForDataUsage;
                this.f23564i = bundleForDataUsageCharts;
                this.f23565j = datePeriod;
                this.f23566k = holder;
                this.f23567l = optionalHolder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6422f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f23563e.getSaved() == it.getBundleForDataUsage().getSaved() && this.f23563e.getReceived() == it.getBundleForDataUsage().getReceived() && this.f23563e.getSent() == it.getBundleForDataUsage().getSent() && Intrinsics3.m34262b(this.f23564i, it.getBundleForDataUsageCharts()) && this.f23565j == it.getSelectedDatePeriod() && this.f23566k.m1361a().booleanValue() == it.m22588k().m1361a().booleanValue() && this.f23567l.m1363a() == it.m22590m().m1363a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6422f(CompanyStatisticsFragment companyStatisticsFragment, CompanyStatisticsViewModel.BundleForDataUsage bundleForDataUsage, CompanyStatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts, DatePeriod selectedDatePeriod, Holder<Boolean> openedHolder, OptionalHolder<SelectedItem3> selectedHolder) {
            super(C7991g.f28273W2, new a(bundleForDataUsageCharts, selectedDatePeriod, companyStatisticsFragment, bundleForDataUsage, openedHolder, selectedHolder), null, b.f23562e, new c(bundleForDataUsage, bundleForDataUsageCharts, selectedDatePeriod, openedHolder, selectedHolder), 4, null);
            Intrinsics3.m34267g(bundleForDataUsage, "bundleForDataUsage");
            Intrinsics3.m34267g(bundleForDataUsageCharts, "bundleForDataUsageCharts");
            Intrinsics3.m34267g(selectedDatePeriod, "selectedDatePeriod");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            Intrinsics3.m34267g(selectedHolder, "selectedHolder");
            this.f23555l = companyStatisticsFragment;
            this.bundleForDataUsage = bundleForDataUsage;
            this.bundleForDataUsageCharts = bundleForDataUsageCharts;
            this.selectedDatePeriod = selectedDatePeriod;
            this.openedHolder = openedHolder;
            this.selectedHolder = selectedHolder;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final CompanyStatisticsViewModel.BundleForDataUsage getBundleForDataUsage() {
            return this.bundleForDataUsage;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final CompanyStatisticsViewModel.BundleForDataUsageCharts getBundleForDataUsageCharts() {
            return this.bundleForDataUsageCharts;
        }

        /* JADX INFO: renamed from: k */
        public final Holder<Boolean> m22588k() {
            return this.openedHolder;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final DatePeriod getSelectedDatePeriod() {
            return this.selectedDatePeriod;
        }

        /* JADX INFO: renamed from: m */
        public final OptionalHolder<SelectedItem3> m22590m() {
            return this.selectedHolder;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$g;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "networkType", "", "companyName", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Ljava/lang/String;)V", "g", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "h", "Ljava/lang/String;", "getCompanyName", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6423g extends AbstractC1350S<C6423g> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final NetworkTypeForUI networkType;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String companyName;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CompanyStatisticsFragment f23570i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ NetworkTypeForUI f23571e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CompanyStatisticsFragment f23572i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23573j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(NetworkTypeForUI networkTypeForUI, CompanyStatisticsFragment companyStatisticsFragment, String str) {
                super(3);
                this.f23571e = networkTypeForUI;
                this.f23572i = companyStatisticsFragment;
                this.f23573j = str;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22596c(CompanyStatisticsFragment this$0, NetworkTypeForUI networkType, String companyName, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(networkType, "$networkType");
                Intrinsics3.m34267g(companyName, "$companyName");
                this$0.m22570W(networkType, companyName);
            }

            /* JADX INFO: renamed from: b */
            public final void m22597b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) aVar.m8778b(C7990f.f27946i9);
                if (textView != null) {
                    textView.setText(C7996l.f29689bB);
                }
                TextView textView2 = (TextView) aVar.m8778b(C7990f.f27635G8);
                if (textView2 != null) {
                    final NetworkTypeForUI networkTypeForUI = this.f23571e;
                    final CompanyStatisticsFragment companyStatisticsFragment = this.f23572i;
                    final String str = this.f23573j;
                    Context context = textView2.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    textView2.setText(NetworkTypeForUIExtensions.m28743a(networkTypeForUI, context));
                    textView2.setOnClickListener(new View.OnClickListener() { // from class: l2.z
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            CompanyStatisticsFragment.C6423g.a.m22596c(companyStatisticsFragment, networkTypeForUI, str, view2);
                        }
                    });
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22597b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g$b */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$g;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6423g, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23574e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6423g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g$c */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$g;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6423g, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ NetworkTypeForUI f23575e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(NetworkTypeForUI networkTypeForUI) {
                super(1);
                this.f23575e = networkTypeForUI;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6423g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f23575e == it.getNetworkType());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6423g(CompanyStatisticsFragment companyStatisticsFragment, NetworkTypeForUI networkType, String companyName) {
            super(C7991g.f28460x4, new a(networkType, companyStatisticsFragment, companyName), null, b.f23574e, new c(networkType), false, 36, null);
            Intrinsics3.m34267g(networkType, "networkType");
            Intrinsics3.m34267g(companyName, "companyName");
            this.f23570i = companyStatisticsFragment;
            this.networkType = networkType;
            this.companyName = companyName;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final NetworkTypeForUI getNetworkType() {
            return this.networkType;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$h */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$h;", "LN4/S;", "", "description", "<init>", "(Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6424h extends AbstractC1350S<C6424h> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$h$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f23576e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(3);
                this.f23576e = str;
            }

            /* JADX INFO: renamed from: a */
            public final void m22600a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView == null) {
                    return;
                }
                textView.setText(this.f23576e);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22600a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6424h(String description) {
            super(C7991g.f28285Y2, new a(description), null, null, null, false, 60, null);
            Intrinsics3.m34267g(description, "description");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$i */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0011\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "", "companyName", "domain", "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V", "g", "Ljava/lang/String;", "getCompanyName", "()Ljava/lang/String;", "h", "k", IntegerTokenConverter.CONVERTER_KEY, "J", "()J", "j", "l", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6425i extends C1384v<C6425i> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String companyName;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String domain;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final long blockedAds;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final long blockedTrackers;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final long totalRequests;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ CompanyStatisticsFragment f23582l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$i$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CompanyStatisticsFragment f23583e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f23584i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23585j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ long f23586k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ long f23587l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ long f23588m;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "iconDrawable", "Le7/E;", "a", "(Landroid/graphics/drawable/Drawable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11490a extends Lambda implements Function1<Drawable, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ WeakReference<ConstructITI> f23589e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11490a(WeakReference<ConstructITI> weakReference) {
                    super(1);
                    this.f23589e = weakReference;
                }

                /* JADX INFO: renamed from: a */
                public final void m22608a(Drawable drawable) {
                    ConstructITI constructITI = this.f23589e.get();
                    if (constructITI != null) {
                        StartImage.a.m37261b(constructITI, drawable, false, 2, null);
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
                    m22608a(drawable);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CompanyStatisticsFragment companyStatisticsFragment, String str, String str2, long j10, long j11, long j12) {
                super(3);
                this.f23583e = companyStatisticsFragment;
                this.f23584i = str;
                this.f23585j = str2;
                this.f23586k = j10;
                this.f23587l = j11;
                this.f23588m = j12;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22606c(CompanyStatisticsFragment this$0, String domain, String companyName, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(domain, "$domain");
                Intrinsics3.m34267g(companyName, "$companyName");
                int i10 = C7990f.f27637H;
                Bundle bundle = new Bundle();
                bundle.putString("domain", domain);
                bundle.putString("company name", companyName);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m22607b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                this.f23583e.m22566O().m12285m(this.f23584i, this.f23585j, new C11490a(new WeakReference(view)));
                view.setMiddleTitle(this.f23585j);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setMiddleSummary(RequestsStatsSummaryExtensions.m34925a(context, this.f23583e.m22558N(), this.f23586k, this.f23587l, this.f23588m));
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final CompanyStatisticsFragment companyStatisticsFragment = this.f23583e;
                final String str = this.f23585j;
                final String str2 = this.f23584i;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.A
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        CompanyStatisticsFragment.C6425i.a.m22606c(companyStatisticsFragment, str, str2, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m22607b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$i$b */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6425i, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f23590e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(1);
                this.f23590e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6425i it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f23590e, it.getDomain()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$i$c */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6425i, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ long f23591e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ long f23592i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ long f23593j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(long j10, long j11, long j12) {
                super(1);
                this.f23591e = j10;
                this.f23592i = j11;
                this.f23593j = j12;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6425i it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f23591e == it.getBlockedAds() && this.f23592i == it.getBlockedTrackers() && this.f23593j == it.getTotalRequests());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6425i(CompanyStatisticsFragment companyStatisticsFragment, String companyName, String domain, long j10, long j11, long j12) {
            super(new a(companyStatisticsFragment, companyName, domain, j10, j11, j12), null, new b(domain), new c(j10, j11, j12), false, 18, null);
            Intrinsics3.m34267g(companyName, "companyName");
            Intrinsics3.m34267g(domain, "domain");
            this.f23582l = companyStatisticsFragment;
            this.companyName = companyName;
            this.domain = domain;
            this.blockedAds = j10;
            this.blockedTrackers = j11;
            this.totalRequests = j12;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final long getBlockedAds() {
            return this.blockedAds;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final long getBlockedTrackers() {
            return this.blockedTrackers;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final long getTotalRequests() {
            return this.totalRequests;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$j */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$j;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6426j extends AbstractC1350S<C6426j> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$j$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f23595e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m22611a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(C7996l.f28540A4);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22611a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$j$b */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$j;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$j;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6426j, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23596e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6426j it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6426j() {
            super(C7991g.f28291Z2, a.f23595e, null, b.f23596e, null, false, 52, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$k */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$k;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "", "company", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6427k extends C1384v<C6427k> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ CompanyStatisticsFragment f23597g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$k$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CompanyStatisticsFragment f23598e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f23599i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CompanyStatisticsFragment companyStatisticsFragment, String str) {
                super(3);
                this.f23598e = companyStatisticsFragment;
                this.f23599i = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m22614c(CompanyStatisticsFragment this$0, String company, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(company, "$company");
                int i10 = C7990f.f27648I;
                Bundle bundle = new Bundle();
                bundle.putString("search query company", company);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m22615b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37260a(view, C7989e.f27369L1, false, 2, null);
                view.setMiddleTitle(C7996l.f29141OA);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final CompanyStatisticsFragment companyStatisticsFragment = this.f23598e;
                final String str = this.f23599i;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.B
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        CompanyStatisticsFragment.C6427k.a.m22614c(companyStatisticsFragment, str, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m22615b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$k$b */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$k;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$k;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6427k, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23600e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6427k it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6427k(CompanyStatisticsFragment companyStatisticsFragment, String company) {
            super(new a(companyStatisticsFragment, company), null, b.f23600e, null, false, 26, null);
            Intrinsics3.m34267g(company, "company");
            this.f23597g = companyStatisticsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$l */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$l;", "Lr2/b;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "LV2/f$d;", "bundleForRequests", "LV2/f$e;", "bundleForRequestsCharts", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "LC5/a;", "", "openedHolder", "LC5/b;", "LF2/g;", "selectedHolder", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;LV2/f$d;LV2/f$e;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V", "g", "LV2/f$d;", IntegerTokenConverter.CONVERTER_KEY, "()LV2/f$d;", "h", "LV2/f$e;", "j", "()LV2/f$e;", "Lcom/adguard/android/storage/DatePeriod;", "l", "()Lcom/adguard/android/storage/DatePeriod;", "LC5/a;", "k", "()LC5/a;", "LC5/b;", "m", "()LC5/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6428l extends C10057b<C6428l> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final CompanyStatisticsViewModel.BundleForRequests bundleForRequests;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final CompanyStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final DatePeriod selectedDatePeriod;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final OptionalHolder<SelectedItem3> selectedHolder;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ CompanyStatisticsFragment f23606l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$l$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/android/ui/view/ConstructTTTS;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/android/ui/view/ConstructTTTS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructTTTS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CompanyStatisticsViewModel.BundleForRequestsCharts f23607e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DatePeriod f23608i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ CompanyStatisticsFragment f23609j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ CompanyStatisticsViewModel.BundleForRequests f23610k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Holder<Boolean> f23611l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f23612m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CompanyStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts, DatePeriod datePeriod, CompanyStatisticsFragment companyStatisticsFragment, CompanyStatisticsViewModel.BundleForRequests bundleForRequests, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(3);
                this.f23607e = bundleForRequestsCharts;
                this.f23608i = datePeriod;
                this.f23609j = companyStatisticsFragment;
                this.f23610k = bundleForRequests;
                this.f23611l = holder;
                this.f23612m = optionalHolder;
            }

            /* JADX INFO: renamed from: a */
            public final void m22622a(UniversalViewHolder.a aVar, ConstructTTTS view, RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                Tuples<String, String> tuplesM34911b = LongRangeExtensions.m34911b(this.f23607e.getRange(), this.f23608i, this.f23609j.m22558N());
                Map mapM28281k = Maps2.m28281k(Tuples3.m27680a(SelectedItem3.Start, new C6419c(this.f23609j, C7986b.f27304y, this.f23607e.m12319a(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.Middle, new C6419c(this.f23609j, C7986b.f27302w, this.f23607e.m12320b(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.End, new C6419c(this.f23609j, C7986b.f27305z, this.f23607e.m12322d(), tuplesM34911b)));
                DataConverters dataConverters = DataConverters.f12628a;
                Tuple2 tuple2M40422b = DataConverter.m40422b(DataConverters.m13956b(dataConverters, this.f23609j.m22558N(), null, 2, null), this.f23610k.getBlockedAds(), 0, 2, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setStartTitle(TupleDoubleDataUnitExtensions.m28758b(tuple2M40422b, context));
                String string = view.getContext().getString(C7996l.f29183PA);
                Intrinsics3.m34266f(string, "getString(...)");
                view.setStartSummary(string);
                Tuple2 tuple2M40422b2 = DataConverter.m40422b(DataConverters.m13956b(dataConverters, this.f23609j.m22558N(), null, 2, null), this.f23610k.getBlockedTrackers(), 0, 2, null);
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                view.setMiddleTitle(TupleDoubleDataUnitExtensions.m28758b(tuple2M40422b2, context2));
                String string2 = view.getContext().getString(C7996l.f29267RA);
                Intrinsics3.m34266f(string2, "getString(...)");
                view.setMiddleSummary(string2);
                Tuple2 tuple2M40422b3 = DataConverter.m40422b(DataConverters.m13956b(dataConverters, this.f23609j.m22558N(), null, 2, null), this.f23610k.getTotalRequests(), 0, 2, null);
                Context context3 = view.getContext();
                Intrinsics3.m34266f(context3, "getContext(...)");
                view.setEndTitle(TupleDoubleDataUnitExtensions.m28758b(tuple2M40422b3, context3));
                String string3 = view.getContext().getString(C7996l.f29225QA);
                Intrinsics3.m34266f(string3, "getString(...)");
                view.setEndSummary(string3);
                this.f23609j.m22561R(view, mapM28281k, this.f23611l, this.f23612m, assistant, aVar);
                view.m23453A(this.f23610k.getBlockedAds(), this.f23610k.getBlockedTrackers(), this.f23610k.getTotalRequests());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructTTTS constructTTTS, RecyclerAdapter.b bVar) {
                m22622a(aVar, constructTTTS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$l$b */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$l;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$l;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6428l, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23613e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6428l it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$l$c */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$l;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$l;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6428l, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CompanyStatisticsViewModel.BundleForRequests f23614e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CompanyStatisticsViewModel.BundleForRequestsCharts f23615i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DatePeriod f23616j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Holder<Boolean> f23617k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f23618l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(CompanyStatisticsViewModel.BundleForRequests bundleForRequests, CompanyStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts, DatePeriod datePeriod, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(1);
                this.f23614e = bundleForRequests;
                this.f23615i = bundleForRequestsCharts;
                this.f23616j = datePeriod;
                this.f23617k = holder;
                this.f23618l = optionalHolder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6428l it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f23614e.getBlockedAds() == it.getBundleForRequests().getBlockedAds() && this.f23614e.getBlockedTrackers() == it.getBundleForRequests().getBlockedTrackers() && this.f23614e.getTotalRequests() == it.getBundleForRequests().getTotalRequests() && Intrinsics3.m34262b(this.f23615i, it.getBundleForRequestsCharts()) && this.f23616j == it.getSelectedDatePeriod() && this.f23617k.m1361a().booleanValue() == it.m22619k().m1361a().booleanValue() && this.f23618l.m1363a() == it.m22621m().m1363a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6428l(CompanyStatisticsFragment companyStatisticsFragment, CompanyStatisticsViewModel.BundleForRequests bundleForRequests, CompanyStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts, DatePeriod selectedDatePeriod, Holder<Boolean> openedHolder, OptionalHolder<SelectedItem3> selectedHolder) {
            super(C7991g.f28279X2, new a(bundleForRequestsCharts, selectedDatePeriod, companyStatisticsFragment, bundleForRequests, openedHolder, selectedHolder), null, b.f23613e, new c(bundleForRequests, bundleForRequestsCharts, selectedDatePeriod, openedHolder, selectedHolder), 4, null);
            Intrinsics3.m34267g(bundleForRequests, "bundleForRequests");
            Intrinsics3.m34267g(bundleForRequestsCharts, "bundleForRequestsCharts");
            Intrinsics3.m34267g(selectedDatePeriod, "selectedDatePeriod");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            Intrinsics3.m34267g(selectedHolder, "selectedHolder");
            this.f23606l = companyStatisticsFragment;
            this.bundleForRequests = bundleForRequests;
            this.bundleForRequestsCharts = bundleForRequestsCharts;
            this.selectedDatePeriod = selectedDatePeriod;
            this.openedHolder = openedHolder;
            this.selectedHolder = selectedHolder;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final CompanyStatisticsViewModel.BundleForRequests getBundleForRequests() {
            return this.bundleForRequests;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final CompanyStatisticsViewModel.BundleForRequestsCharts getBundleForRequestsCharts() {
            return this.bundleForRequestsCharts;
        }

        /* JADX INFO: renamed from: k */
        public final Holder<Boolean> m22619k() {
            return this.openedHolder;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final DatePeriod getSelectedDatePeriod() {
            return this.selectedDatePeriod;
        }

        /* JADX INFO: renamed from: m */
        public final OptionalHolder<SelectedItem3> m22621m() {
            return this.selectedHolder;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$m */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$m;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6429m extends AbstractC1350S<C6429m> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$m$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f23620e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m22625a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(C7996l.f29774dB);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22625a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$m$b */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$m;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$m;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6429m, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23621e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6429m it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6429m() {
            super(C7991g.f28298a3, a.f23620e, null, b.f23621e, null, false, 52, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$n */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$n;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "", "companyName", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6430n extends C1384v<C6430n> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ CompanyStatisticsFragment f23622g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$n$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CompanyStatisticsFragment f23623e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CompanyStatisticsFragment companyStatisticsFragment) {
                super(3);
                this.f23623e = companyStatisticsFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22628c(CompanyStatisticsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                NavigationFragment.m14040p(this$0, C7990f.f27604E, null, 2, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m22629b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37260a(view, C7989e.f27461g0, false, 2, null);
                view.setMiddleTitle(C7996l.f28626C4);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final CompanyStatisticsFragment companyStatisticsFragment = this.f23623e;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.C
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        CompanyStatisticsFragment.C6430n.a.m22628c(companyStatisticsFragment, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m22629b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$n$b */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$n;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$n;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6430n, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23624e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6430n it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6430n(CompanyStatisticsFragment companyStatisticsFragment, String companyName) {
            super(new a(companyStatisticsFragment), null, b.f23624e, null, false, 26, null);
            Intrinsics3.m34267g(companyName, "companyName");
            this.f23622g = companyStatisticsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$o */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$o;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "", "companyName", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6431o extends C1384v<C6431o> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ CompanyStatisticsFragment f23625g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$o$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CompanyStatisticsFragment f23626e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f23627i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CompanyStatisticsFragment companyStatisticsFragment, String str) {
                super(3);
                this.f23626e = companyStatisticsFragment;
                this.f23627i = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m22632c(CompanyStatisticsFragment this$0, String companyName, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(companyName, "$companyName");
                int i10 = C7990f.f27615F;
                Bundle bundle = new Bundle();
                bundle.putString("company name", companyName);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m22633b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37260a(view, C7989e.f27344G1, false, 2, null);
                view.setMiddleTitle(C7996l.f28669D4);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final CompanyStatisticsFragment companyStatisticsFragment = this.f23626e;
                final String str = this.f23627i;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.D
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        CompanyStatisticsFragment.C6431o.a.m22632c(companyStatisticsFragment, str, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m22633b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$o$b */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$o;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$o;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6431o, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23628e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6431o it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6431o(CompanyStatisticsFragment companyStatisticsFragment, String companyName) {
            super(new a(companyStatisticsFragment, companyName), null, b.f23628e, null, false, 26, null);
            Intrinsics3.m34267g(companyName, "companyName");
            this.f23625g = companyStatisticsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$p */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$p;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", "", "companyName", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/lang/String;)V", "g", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "h", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6432p extends AbstractC1350S<C6432p> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final GroupedStatisticsSortedBy sortedBy;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String companyName;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CompanyStatisticsFragment f23631i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$p$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ GroupedStatisticsSortedBy f23632e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CompanyStatisticsFragment f23633i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23634j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(GroupedStatisticsSortedBy groupedStatisticsSortedBy, CompanyStatisticsFragment companyStatisticsFragment, String str) {
                super(3);
                this.f23632e = groupedStatisticsSortedBy;
                this.f23633i = companyStatisticsFragment;
                this.f23634j = str;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22637c(CompanyStatisticsFragment this$0, GroupedStatisticsSortedBy sortedBy, String companyName, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(sortedBy, "$sortedBy");
                Intrinsics3.m34267g(companyName, "$companyName");
                this$0.m22568T(sortedBy, companyName);
            }

            /* JADX INFO: renamed from: b */
            public final void m22638b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) aVar.m8778b(C7990f.f27946i9);
                if (textView != null) {
                    textView.setText(C7996l.f30712z4);
                }
                TextView textView2 = (TextView) aVar.m8778b(C7990f.f27635G8);
                if (textView2 != null) {
                    final GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.f23632e;
                    final CompanyStatisticsFragment companyStatisticsFragment = this.f23633i;
                    final String str = this.f23634j;
                    Context context = textView2.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    textView2.setText(StatisticsSortedByExtensions.m28751a(groupedStatisticsSortedBy, context));
                    textView2.setOnClickListener(new View.OnClickListener() { // from class: l2.E
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            CompanyStatisticsFragment.C6432p.a.m22637c(companyStatisticsFragment, groupedStatisticsSortedBy, str, view2);
                        }
                    });
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22638b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$p$b */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$p;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$p;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6432p, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23635e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6432p it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$p$c */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$p;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$p;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6432p, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ GroupedStatisticsSortedBy f23636e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
                super(1);
                this.f23636e = groupedStatisticsSortedBy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6432p it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f23636e == it.getSortedBy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6432p(CompanyStatisticsFragment companyStatisticsFragment, GroupedStatisticsSortedBy sortedBy, String companyName) {
            super(C7991g.f28460x4, new a(sortedBy, companyStatisticsFragment, companyName), null, b.f23635e, new c(sortedBy), false, 36, null);
            Intrinsics3.m34267g(sortedBy, "sortedBy");
            Intrinsics3.m34267g(companyName, "companyName");
            this.f23631i = companyStatisticsFragment;
            this.sortedBy = sortedBy;
            this.companyName = companyName;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final GroupedStatisticsSortedBy getSortedBy() {
            return this.sortedBy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$q */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$q;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", "", "companyName", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/lang/String;)V", "g", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "h", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6433q extends AbstractC1350S<C6433q> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final GroupedStatisticsSortedBy sortedBy;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String companyName;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CompanyStatisticsFragment f23639i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$q$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ GroupedStatisticsSortedBy f23640e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CompanyStatisticsFragment f23641i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23642j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(GroupedStatisticsSortedBy groupedStatisticsSortedBy, CompanyStatisticsFragment companyStatisticsFragment, String str) {
                super(3);
                this.f23640e = groupedStatisticsSortedBy;
                this.f23641i = companyStatisticsFragment;
                this.f23642j = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m22643c(CompanyStatisticsFragment this$0, GroupedStatisticsSortedBy sortedBy, String companyName, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(sortedBy, "$sortedBy");
                Intrinsics3.m34267g(companyName, "$companyName");
                this$0.m22569V(sortedBy, companyName);
            }

            /* JADX INFO: renamed from: b */
            public final void m22644b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) aVar.m8778b(C7990f.f27946i9);
                if (textView != null) {
                    textView.setText(C7996l.f28583B4);
                }
                TextView textView2 = (TextView) aVar.m8778b(C7990f.f27635G8);
                if (textView2 != null) {
                    final GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.f23640e;
                    final CompanyStatisticsFragment companyStatisticsFragment = this.f23641i;
                    final String str = this.f23642j;
                    Context context = textView2.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    textView2.setText(StatisticsSortedByExtensions.m28751a(groupedStatisticsSortedBy, context));
                    textView2.setOnClickListener(new View.OnClickListener() { // from class: l2.F
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            CompanyStatisticsFragment.C6433q.a.m22643c(companyStatisticsFragment, groupedStatisticsSortedBy, str, view2);
                        }
                    });
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22644b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$q$b */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$q;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$q;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6433q, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23643e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6433q it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$q$c */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$q;", "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$q;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6433q, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ GroupedStatisticsSortedBy f23644e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
                super(1);
                this.f23644e = groupedStatisticsSortedBy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6433q it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f23644e == it.getSortedBy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6433q(CompanyStatisticsFragment companyStatisticsFragment, GroupedStatisticsSortedBy sortedBy, String companyName) {
            super(C7991g.f28460x4, new a(sortedBy, companyStatisticsFragment, companyName), null, b.f23643e, new c(sortedBy), false, 36, null);
            Intrinsics3.m34267g(sortedBy, "sortedBy");
            Intrinsics3.m34267g(companyName, "companyName");
            this.f23639i = companyStatisticsFragment;
            this.sortedBy = sortedBy;
            this.companyName = companyName;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final GroupedStatisticsSortedBy getSortedBy() {
            return this.sortedBy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LV2/f$f;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6434r extends Lambda implements Function1<OptionalHolder<CompanyStatisticsViewModel.f>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TextView f23646i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TextView f23647j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ImageView f23648k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f23649l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ CollapsingView f23650m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ ImageView f23651n;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "iconDrawable", "Le7/E;", "a", "(Landroid/graphics/drawable/Drawable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Drawable, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ WeakReference<ImageView> f23652e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(WeakReference<ImageView> weakReference) {
                super(1);
                this.f23652e = weakReference;
            }

            /* JADX INFO: renamed from: a */
            public final void m22648a(Drawable drawable) {
                ImageView imageView = this.f23652e.get();
                if (imageView != null) {
                    imageView.setImageDrawable(drawable);
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
                m22648a(drawable);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r$b */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImageView f23653e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ImageView imageView) {
                super(0);
                this.f23653e = imageView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f23653e.setEnabled(true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6434r(TextView textView, TextView textView2, ImageView imageView, String str, CollapsingView collapsingView, ImageView imageView2) {
            super(1);
            this.f23646i = textView;
            this.f23647j = textView2;
            this.f23648k = imageView;
            this.f23649l = str;
            this.f23650m = collapsingView;
            this.f23651n = imageView2;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: a */
        public final void m22647a(OptionalHolder<CompanyStatisticsViewModel.f> it) {
            Company company;
            Intrinsics3.m34267g(it, "it");
            CompanyStatisticsViewModel.f fVarM1363a = it.m1363a();
            if (fVarM1363a != null) {
                this.f23651n.setImageResource(LongRangeExtensions.m34910a(fVarM1363a.getDatePeriod()));
            }
            RecyclerAssistant recyclerAssistant = CompanyStatisticsFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            CompanyStatisticsViewModel.f fVarM1363a2 = it.m1363a();
            if (fVarM1363a2 == null || (company = fVarM1363a2.getCompany()) == null) {
                return;
            }
            this.f23646i.setText(company.getDisplayName());
            this.f23647j.setText(company.getDisplayName());
            CompanyStatisticsFragment.this.m22566O().m12283k(company, new a(new WeakReference(this.f23648k)));
            CompanyStatisticsFragment companyStatisticsFragment = CompanyStatisticsFragment.this;
            companyStatisticsFragment.recyclerAssistant = companyStatisticsFragment.m22567S(it, this.f23649l);
            Animation animation = Animation.f32811a;
            AnimationView animationView = CompanyStatisticsFragment.this.progress;
            RecyclerView recyclerView = null;
            if (animationView == null) {
                Intrinsics3.m34284x("progress");
                animationView = null;
            }
            RecyclerView recyclerView2 = CompanyStatisticsFragment.this.recycler;
            if (recyclerView2 == null) {
                Intrinsics3.m34284x("recycler");
            } else {
                recyclerView = recyclerView2;
            }
            CollapsingView collapsingView = this.f23650m;
            ImageView imageView = this.f23651n;
            animation.m29573n(animationView, new View[]{recyclerView, collapsingView, imageView}, new b(imageView));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<CompanyStatisticsViewModel.f> optionalHolder) {
            m22647a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$s */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6435s implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f23654a;

        public C6435s(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f23654a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f23654a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f23654a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$t */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LF2/g;", "item", "Le7/E;", "a", "(LF2/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6436t extends Lambda implements Function1<SelectedItem3, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<SelectedItem3> f23655e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Holder<Boolean> f23656i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerAdapter.b f23657j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ UniversalViewHolder.a f23658k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Map<SelectedItem3, C6419c> f23659l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ CompanyStatisticsFragment f23660m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6436t(OptionalHolder<SelectedItem3> optionalHolder, Holder<Boolean> holder, RecyclerAdapter.b bVar, UniversalViewHolder.a aVar, Map<SelectedItem3, C6419c> map, CompanyStatisticsFragment companyStatisticsFragment) {
            super(1);
            this.f23655e = optionalHolder;
            this.f23656i = holder;
            this.f23657j = bVar;
            this.f23658k = aVar;
            this.f23659l = map;
            this.f23660m = companyStatisticsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m22649a(SelectedItem3 selectedItem3) {
            C6419c c6419c;
            this.f23655e.m1367e(selectedItem3);
            if (selectedItem3 == null && this.f23656i.m1361a().booleanValue()) {
                this.f23656i.m1362b(Boolean.FALSE);
                this.f23657j.m8641n(this.f23658k);
                return;
            }
            if (selectedItem3 == null || this.f23656i.m1361a().booleanValue()) {
                if (selectedItem3 == null || (c6419c = this.f23659l.get(selectedItem3)) == null) {
                    return;
                }
                this.f23657j.m8643p(this.f23658k, new C6420d(this.f23660m, c6419c));
                return;
            }
            C6419c c6419c2 = this.f23659l.get(selectedItem3);
            if (c6419c2 == null) {
                return;
            }
            this.f23656i.m1362b(Boolean.TRUE);
            this.f23657j.m8632e(this.f23658k, new C6420d(this.f23660m, c6419c2));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SelectedItem3 selectedItem3) {
            m22649a(selectedItem3);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6437u extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<CompanyStatisticsViewModel.f> f23661e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CompanyStatisticsFragment f23662i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f23663j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<CompanyStatisticsViewModel.f> f23664e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CompanyStatisticsFragment f23665i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23666j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<CompanyStatisticsViewModel.f> optionalHolder, CompanyStatisticsFragment companyStatisticsFragment, String str) {
                super(1);
                this.f23664e = optionalHolder;
                this.f23665i = companyStatisticsFragment;
                this.f23666j = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Company company;
                a aVar;
                Intrinsics3.m34267g(entities, "$this$entities");
                CompanyStatisticsViewModel.f fVarM1363a = this.f23664e.m1363a();
                if (fVarM1363a == null || (company = fVarM1363a.getCompany()) == null) {
                    return;
                }
                String companyDescription = fVarM1363a.getCompanyDescription();
                if (companyDescription != null) {
                    entities.add(new C6424h(companyDescription));
                }
                entities.add(this.f23665i.new C6429m());
                CompanyStatisticsFragment companyStatisticsFragment = this.f23665i;
                CompanyStatisticsViewModel.BundleForRequests bundleForRequests = fVarM1363a.getBundleForRequests();
                CompanyStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts = fVarM1363a.getBundleForRequestsCharts();
                DatePeriod datePeriod = fVarM1363a.getDatePeriod();
                Boolean bool = Boolean.FALSE;
                entities.add(new C6428l(companyStatisticsFragment, bundleForRequests, bundleForRequestsCharts, datePeriod, new Holder(bool), new OptionalHolder(null, 1, null)));
                entities.add(new C6427k(this.f23665i, company.getName()));
                entities.add(new C6423g(this.f23665i, fVarM1363a.getNetworkTypeForDataUsage(), this.f23666j));
                entities.add(new C6422f(this.f23665i, fVarM1363a.getBundleForDataUsage(), fVarM1363a.getBundleForDataUsageCharts(), fVarM1363a.getDatePeriod(), new Holder(bool), new OptionalHolder(null, 1, null)));
                entities.add(new C6433q(this.f23665i, fVarM1363a.getDomainsSortedBy(), this.f23666j));
                List list = (List) CollectionExtensions.m39815b(fVarM1363a.m12333k());
                if (list != null) {
                    CompanyStatisticsFragment companyStatisticsFragment2 = this.f23665i;
                    String str = this.f23666j;
                    ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        DomainRequestsStatisticsData domainRequestsStatisticsData = (DomainRequestsStatisticsData) it.next();
                        ArrayList arrayList2 = arrayList;
                        arrayList2.add(new C6425i(companyStatisticsFragment2, company.getName(), domainRequestsStatisticsData.getDomain(), domainRequestsStatisticsData.getBlockedAds(), domainRequestsStatisticsData.getBlockedTrackers(), domainRequestsStatisticsData.getTotalRequests()));
                        str = str;
                        companyStatisticsFragment2 = companyStatisticsFragment2;
                        arrayList = arrayList2;
                        it = it;
                        company = company;
                    }
                    CompanyStatisticsFragment companyStatisticsFragment3 = companyStatisticsFragment2;
                    String str2 = str;
                    entities.addAll(arrayList);
                    if (fVarM1363a.getShowSeeAllDomains()) {
                        entities.add(new C6431o(companyStatisticsFragment3, str2));
                    }
                    aVar = this;
                } else {
                    aVar = this;
                    entities.add(aVar.f23665i.new C6426j());
                }
                entities.add(new C6432p(aVar.f23665i, fVarM1363a.getApplicationsSortedBy(), aVar.f23666j));
                List list2 = (List) CollectionExtensions.m39815b(fVarM1363a.m12323a());
                if (list2 == null) {
                    entities.add(this.f23665i.new C6418b());
                    return;
                }
                CompanyStatisticsFragment companyStatisticsFragment4 = aVar.f23665i;
                String str3 = aVar.f23666j;
                ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    AppStatisticsData appStatisticsData = (AppStatisticsData) it2.next();
                    Iterator it3 = it2;
                    ArrayList arrayList4 = arrayList3;
                    arrayList4.add(new C6417a(companyStatisticsFragment4, appStatisticsData.getApp().getPackageName(), appStatisticsData.getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), appStatisticsData.getAds(), appStatisticsData.getTrackers(), appStatisticsData.getRequests()));
                    arrayList3 = arrayList4;
                    it2 = it3;
                }
                entities.addAll(arrayList3);
                if (fVarM1363a.getShowSeeAllApplications()) {
                    entities.add(new C6430n(companyStatisticsFragment4, str3));
                }
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$b */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f23667e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u$b$a */
            /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "it", "", "a", "(LN4/S;I)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, Integer, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f23668e = new a();

                public a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final Boolean m22652a(AbstractC1350S<?> hideIf, int i10) {
                    Intrinsics3.m34267g(hideIf, "$this$hideIf");
                    boolean z9 = false;
                    if (!(hideIf instanceof C6425i) && !(hideIf instanceof C6417a)) {
                        z9 = true;
                    }
                    return Boolean.valueOf(z9);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Boolean mo40893invoke(AbstractC1350S<?> abstractC1350S, Integer num) {
                    return m22652a(abstractC1350S, num.intValue());
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m22651a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.getHideBetweenTypes().m8759g(CollectionsJVM.m28616e(Tuples3.m27680a(Reflection.m34216b(C6425i.class), Reflection.m34216b(C6432p.class))));
                divider.m8578e(a.f23668e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m22651a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6437u(OptionalHolder<CompanyStatisticsViewModel.f> optionalHolder, CompanyStatisticsFragment companyStatisticsFragment, String str) {
            super(1);
            this.f23661e = optionalHolder;
            this.f23662i = companyStatisticsFragment;
            this.f23663j = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m22650a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f23661e, this.f23662i, this.f23663j));
            linearRecycler.m8718q(b.f23667e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m22650a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$v */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6438v extends Lambda implements Function1<SingleChoiceDialogPackager<GroupedStatisticsSortedBy>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ GroupedStatisticsSortedBy f23669e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CompanyStatisticsFragment f23670i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f23671j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$v$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<GroupedStatisticsSortedBy>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ GroupedStatisticsSortedBy f23672e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CompanyStatisticsFragment f23673i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23674j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$v$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "constructRTI", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11491a extends Lambda implements Function2<ConstructRTI, GroupedStatisticsSortedBy, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11491a f23675e = new C11491a();

                public C11491a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m22655a(ConstructRTI constructRTI, GroupedStatisticsSortedBy sortedBy) {
                    Intrinsics3.m34267g(constructRTI, "constructRTI");
                    Intrinsics3.m34267g(sortedBy, "sortedBy");
                    Context context = constructRTI.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    String strM28751a = StatisticsSortedByExtensions.m28751a(sortedBy, context);
                    constructRTI.setMiddleTitle(strM28751a);
                    constructRTI.setCompoundButtonTalkback(strM28751a);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(ConstructRTI constructRTI, GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
                    m22655a(constructRTI, groupedStatisticsSortedBy);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$v$a$b */
            /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<GroupedStatisticsSortedBy, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ GroupedStatisticsSortedBy f23676e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ CompanyStatisticsFragment f23677i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f23678j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(GroupedStatisticsSortedBy groupedStatisticsSortedBy, CompanyStatisticsFragment companyStatisticsFragment, String str) {
                    super(2);
                    this.f23676e = groupedStatisticsSortedBy;
                    this.f23677i = companyStatisticsFragment;
                    this.f23678j = str;
                }

                /* JADX INFO: renamed from: a */
                public final void m22656a(GroupedStatisticsSortedBy sortedBy, Dialog dialog) {
                    Intrinsics3.m34267g(sortedBy, "sortedBy");
                    Intrinsics3.m34267g(dialog, "dialog");
                    if (sortedBy == this.f23676e) {
                        return;
                    }
                    this.f23677i.m22566O().m12288p(sortedBy, this.f23678j);
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(GroupedStatisticsSortedBy groupedStatisticsSortedBy, Dialog dialog) {
                    m22656a(groupedStatisticsSortedBy, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(GroupedStatisticsSortedBy groupedStatisticsSortedBy, CompanyStatisticsFragment companyStatisticsFragment, String str) {
                super(1);
                this.f23672e = groupedStatisticsSortedBy;
                this.f23673i = companyStatisticsFragment;
                this.f23674j = str;
            }

            /* JADX INFO: renamed from: a */
            public final void m22654a(Recycler3<GroupedStatisticsSortedBy> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(_Arrays.m28519y0(GroupedStatisticsSortedBy.values()));
                recycler.m1800e(this.f23672e);
                recycler.m1798c(C11491a.f23675e);
                recycler.m1799d(new b(this.f23672e, this.f23673i, this.f23674j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<GroupedStatisticsSortedBy> recycler3) {
                m22654a(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6438v(GroupedStatisticsSortedBy groupedStatisticsSortedBy, CompanyStatisticsFragment companyStatisticsFragment, String str) {
            super(1);
            this.f23669e = groupedStatisticsSortedBy;
            this.f23670i = companyStatisticsFragment;
            this.f23671j = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m22653a(SingleChoiceDialogPackager<GroupedStatisticsSortedBy> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f28889IA);
            singleChoiceDialog.m1281o().m1315g(C7996l.f28931JA);
            singleChoiceDialog.m1356A(new a(this.f23669e, this.f23670i, this.f23671j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<GroupedStatisticsSortedBy> singleChoiceDialogPackager) {
            m22653a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$w */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/storage/DatePeriod;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6439w extends Lambda implements Function1<SingleChoiceDialogPackager<DatePeriod>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DatePeriod f23679e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CompanyStatisticsFragment f23680i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f23681j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$w$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/storage/DatePeriod;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<DatePeriod>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DatePeriod f23682e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CompanyStatisticsFragment f23683i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23684j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$w$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "constructRTI", "Lcom/adguard/android/storage/DatePeriod;", TypedValues.Cycle.S_WAVE_PERIOD, "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/storage/DatePeriod;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11492a extends Lambda implements Function2<ConstructRTI, DatePeriod, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11492a f23685e = new C11492a();

                public C11492a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m22659a(ConstructRTI constructRTI, DatePeriod period) {
                    Intrinsics3.m34267g(constructRTI, "constructRTI");
                    Intrinsics3.m34267g(period, "period");
                    Context context = constructRTI.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    String strM28733a = DatePeriodExtensions.m28733a(period, context);
                    constructRTI.setMiddleTitle(strM28733a);
                    constructRTI.setCompoundButtonTalkback(strM28733a);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(ConstructRTI constructRTI, DatePeriod datePeriod) {
                    m22659a(constructRTI, datePeriod);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$w$a$b */
            /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/storage/DatePeriod;", "newPeriod", "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/storage/DatePeriod;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<DatePeriod, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DatePeriod f23686e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ CompanyStatisticsFragment f23687i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f23688j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(DatePeriod datePeriod, CompanyStatisticsFragment companyStatisticsFragment, String str) {
                    super(2);
                    this.f23686e = datePeriod;
                    this.f23687i = companyStatisticsFragment;
                    this.f23688j = str;
                }

                /* JADX INFO: renamed from: a */
                public final void m22660a(DatePeriod newPeriod, Dialog dialog) {
                    Intrinsics3.m34267g(newPeriod, "newPeriod");
                    Intrinsics3.m34267g(dialog, "dialog");
                    if (newPeriod == this.f23686e) {
                        return;
                    }
                    this.f23687i.m22566O().m12286n(newPeriod, this.f23688j);
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(DatePeriod datePeriod, Dialog dialog) {
                    m22660a(datePeriod, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DatePeriod datePeriod, CompanyStatisticsFragment companyStatisticsFragment, String str) {
                super(1);
                this.f23682e = datePeriod;
                this.f23683i = companyStatisticsFragment;
                this.f23684j = str;
            }

            /* JADX INFO: renamed from: a */
            public final void m22658a(Recycler3<DatePeriod> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(_Arrays.m28519y0(DatePeriod.values()));
                recycler.m1800e(this.f23682e);
                recycler.m1798c(C11492a.f23685e);
                recycler.m1799d(new b(this.f23682e, this.f23683i, this.f23684j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<DatePeriod> recycler3) {
                m22658a(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6439w(DatePeriod datePeriod, CompanyStatisticsFragment companyStatisticsFragment, String str) {
            super(1);
            this.f23679e = datePeriod;
            this.f23680i = companyStatisticsFragment;
            this.f23681j = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m22657a(SingleChoiceDialogPackager<DatePeriod> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f28718EA);
            singleChoiceDialog.m1281o().m1315g(C7996l.f28761FA);
            singleChoiceDialog.m1356A(new a(this.f23679e, this.f23680i, this.f23681j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<DatePeriod> singleChoiceDialogPackager) {
            m22657a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$x */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6440x extends Lambda implements Function1<SingleChoiceDialogPackager<GroupedStatisticsSortedBy>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ GroupedStatisticsSortedBy f23689e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CompanyStatisticsFragment f23690i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f23691j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$x$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<GroupedStatisticsSortedBy>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ GroupedStatisticsSortedBy f23692e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CompanyStatisticsFragment f23693i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23694j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$x$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "constructRTI", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11493a extends Lambda implements Function2<ConstructRTI, GroupedStatisticsSortedBy, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11493a f23695e = new C11493a();

                public C11493a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m22663a(ConstructRTI constructRTI, GroupedStatisticsSortedBy sortedBy) {
                    Intrinsics3.m34267g(constructRTI, "constructRTI");
                    Intrinsics3.m34267g(sortedBy, "sortedBy");
                    Context context = constructRTI.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    String strM28751a = StatisticsSortedByExtensions.m28751a(sortedBy, context);
                    constructRTI.setMiddleTitle(strM28751a);
                    constructRTI.setCompoundButtonTalkback(strM28751a);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(ConstructRTI constructRTI, GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
                    m22663a(constructRTI, groupedStatisticsSortedBy);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$x$a$b */
            /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<GroupedStatisticsSortedBy, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ GroupedStatisticsSortedBy f23696e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ CompanyStatisticsFragment f23697i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f23698j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(GroupedStatisticsSortedBy groupedStatisticsSortedBy, CompanyStatisticsFragment companyStatisticsFragment, String str) {
                    super(2);
                    this.f23696e = groupedStatisticsSortedBy;
                    this.f23697i = companyStatisticsFragment;
                    this.f23698j = str;
                }

                /* JADX INFO: renamed from: a */
                public final void m22664a(GroupedStatisticsSortedBy sortedBy, Dialog dialog) {
                    Intrinsics3.m34267g(sortedBy, "sortedBy");
                    Intrinsics3.m34267g(dialog, "dialog");
                    if (sortedBy == this.f23696e) {
                        return;
                    }
                    this.f23697i.m22566O().m12289q(sortedBy, this.f23698j);
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(GroupedStatisticsSortedBy groupedStatisticsSortedBy, Dialog dialog) {
                    m22664a(groupedStatisticsSortedBy, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(GroupedStatisticsSortedBy groupedStatisticsSortedBy, CompanyStatisticsFragment companyStatisticsFragment, String str) {
                super(1);
                this.f23692e = groupedStatisticsSortedBy;
                this.f23693i = companyStatisticsFragment;
                this.f23694j = str;
            }

            /* JADX INFO: renamed from: a */
            public final void m22662a(Recycler3<GroupedStatisticsSortedBy> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(_Arrays.m28519y0(GroupedStatisticsSortedBy.values()));
                recycler.m1800e(this.f23692e);
                recycler.m1798c(C11493a.f23695e);
                recycler.m1799d(new b(this.f23692e, this.f23693i, this.f23694j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<GroupedStatisticsSortedBy> recycler3) {
                m22662a(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6440x(GroupedStatisticsSortedBy groupedStatisticsSortedBy, CompanyStatisticsFragment companyStatisticsFragment, String str) {
            super(1);
            this.f23689e = groupedStatisticsSortedBy;
            this.f23690i = companyStatisticsFragment;
            this.f23691j = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m22661a(SingleChoiceDialogPackager<GroupedStatisticsSortedBy> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f29136O5);
            singleChoiceDialog.m1281o().m1315g(C7996l.f29178P5);
            singleChoiceDialog.m1356A(new a(this.f23689e, this.f23690i, this.f23691j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<GroupedStatisticsSortedBy> singleChoiceDialogPackager) {
            m22661a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$y */
    /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6441y extends Lambda implements Function1<SingleChoiceDialogPackager<NetworkTypeForUI>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ NetworkTypeForUI f23699e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CompanyStatisticsFragment f23700i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f23701j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$y$a */
        /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<NetworkTypeForUI>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ NetworkTypeForUI f23702e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CompanyStatisticsFragment f23703i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23704j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$y$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "constructRTI", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "networkType", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11494a extends Lambda implements Function2<ConstructRTI, NetworkTypeForUI, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11494a f23705e = new C11494a();

                public C11494a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m22667a(ConstructRTI constructRTI, NetworkTypeForUI networkType) {
                    Intrinsics3.m34267g(constructRTI, "constructRTI");
                    Intrinsics3.m34267g(networkType, "networkType");
                    Context context = constructRTI.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    String strM28743a = NetworkTypeForUIExtensions.m28743a(networkType, context);
                    constructRTI.setMiddleTitle(strM28743a);
                    constructRTI.setCompoundButtonTalkback(strM28743a);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(ConstructRTI constructRTI, NetworkTypeForUI networkTypeForUI) {
                    m22667a(constructRTI, networkTypeForUI);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$y$a$b */
            /* JADX INFO: compiled from: CompanyStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "networkType", "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<NetworkTypeForUI, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ NetworkTypeForUI f23706e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ CompanyStatisticsFragment f23707i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f23708j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(NetworkTypeForUI networkTypeForUI, CompanyStatisticsFragment companyStatisticsFragment, String str) {
                    super(2);
                    this.f23706e = networkTypeForUI;
                    this.f23707i = companyStatisticsFragment;
                    this.f23708j = str;
                }

                /* JADX INFO: renamed from: a */
                public final void m22668a(NetworkTypeForUI networkType, Dialog dialog) {
                    Intrinsics3.m34267g(networkType, "networkType");
                    Intrinsics3.m34267g(dialog, "dialog");
                    if (networkType == this.f23706e) {
                        return;
                    }
                    this.f23707i.m22566O().m12287o(networkType, this.f23708j);
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(NetworkTypeForUI networkTypeForUI, Dialog dialog) {
                    m22668a(networkTypeForUI, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(NetworkTypeForUI networkTypeForUI, CompanyStatisticsFragment companyStatisticsFragment, String str) {
                super(1);
                this.f23702e = networkTypeForUI;
                this.f23703i = companyStatisticsFragment;
                this.f23704j = str;
            }

            /* JADX INFO: renamed from: a */
            public final void m22666a(Recycler3<NetworkTypeForUI> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(_Arrays.m28519y0(NetworkTypeForUI.values()));
                recycler.m1800e(this.f23702e);
                recycler.m1798c(C11494a.f23705e);
                recycler.m1799d(new b(this.f23702e, this.f23703i, this.f23704j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<NetworkTypeForUI> recycler3) {
                m22666a(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6441y(NetworkTypeForUI networkTypeForUI, CompanyStatisticsFragment companyStatisticsFragment, String str) {
            super(1);
            this.f23699e = networkTypeForUI;
            this.f23700i = companyStatisticsFragment;
            this.f23701j = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m22665a(SingleChoiceDialogPackager<NetworkTypeForUI> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f28804GA);
            singleChoiceDialog.m1281o().m1315g(C7996l.f28847HA);
            singleChoiceDialog.m1356A(new a(this.f23699e, this.f23700i, this.f23701j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<NetworkTypeForUI> singleChoiceDialogPackager) {
            m22665a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$z */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6442z extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23709e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6442z(String str) {
            super(0);
            this.f23709e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f23709e);
        }
    }

    public CompanyStatisticsFragment() {
        C6412B c6412b = new C6412B(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6414D(new C6413C(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(CompanyStatisticsViewModel.class), new C6415E(lazy5M27661a), new C6416F(null, lazy5M27661a), c6412b);
        DI di = DI.f41138a;
        this.iconCache = LazyJVM.m27662b(new C6442z(null));
        this.localization = LazyJVM.m27662b(new C6411A(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public final MemCache<String, Icon> m22557M() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final Localization m22558N() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: renamed from: P */
    public static final void m22559P(CompanyStatisticsFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        FragmentExtensions.m23999h(this$0);
    }

    /* JADX INFO: renamed from: Q */
    public static final void m22560Q(CompanyStatisticsFragment this$0, String company, View view) {
        CompanyStatisticsViewModel.f fVarM1363a;
        DatePeriod datePeriod;
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(company, "$company");
        OptionalHolder<CompanyStatisticsViewModel.f> value = this$0.m22566O().m12282j().getValue();
        if (value == null || (fVarM1363a = value.m1363a()) == null || (datePeriod = fVarM1363a.getDatePeriod()) == null) {
            return;
        }
        Intrinsics3.m34264d(view);
        this$0.m22562U(datePeriod, company, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final void m22561R(ConstructTTTS constructTTTS, Map<SelectedItem3, C6419c> map, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder, RecyclerAdapter.b bVar, UniversalViewHolder.a aVar) {
        constructTTTS.setItemSelectedQuietly(optionalHolder.m1363a());
        constructTTTS.setOnItemSelectedListener(new C6436t(optionalHolder, holder, bVar, aVar, map, this));
    }

    /* JADX INFO: renamed from: U */
    private final void m22562U(DatePeriod selectedDatePeriod, String company, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activity, "Select the date period on the Company statistics screen", null, sourceView, new C6439w(selectedDatePeriod, this, company), 4, null);
    }

    /* JADX INFO: renamed from: O */
    public final CompanyStatisticsViewModel m22566O() {
        return (CompanyStatisticsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: S */
    public final RecyclerAssistant m22567S(OptionalHolder<CompanyStatisticsViewModel.f> configurationHolder, String companyName) {
        RecyclerView recyclerView = this.recycler;
        if (recyclerView == null) {
            Intrinsics3.m34284x("recycler");
            recyclerView = null;
        }
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6437u(configurationHolder, this, companyName), 2, null);
    }

    /* JADX INFO: renamed from: T */
    public final void m22568T(GroupedStatisticsSortedBy selectedSortedBy, String companyName) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activity, "Select the applications sorting on the Company statistics screen", null, null, new C6438v(selectedSortedBy, this, companyName), 4, null);
    }

    /* JADX INFO: renamed from: V */
    public final void m22569V(GroupedStatisticsSortedBy selectedSortedBy, String companyName) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activity, "Select the domains sorting on the Company statistics screen", null, null, new C6440x(selectedSortedBy, this, companyName), 4, null);
    }

    /* JADX INFO: renamed from: W */
    public final void m22570W(NetworkTypeForUI selectedNetworkType, String companyName) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activity, "Select the network type for data usage on the Company statistics screen", null, null, new C6441y(selectedNetworkType, this, companyName), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28435u0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.recyclerAssistant = null;
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        final String string;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("company name")) == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        this.recycler = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(C7990f.f28109x7);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        this.progress = (AnimationView) viewFindViewById2;
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        ImageView imageView = (ImageView) view.findViewById(C7990f.f27651I2);
        imageView.setEnabled(false);
        TextView textView = (TextView) view.findViewById(C7990f.f28133z9);
        ImageView imageView2 = (ImageView) view.findViewById(C7990f.f27797V5);
        TextView textView2 = (TextView) view.findViewById(C7990f.f27972l2);
        view.findViewById(C7990f.f27993n1).setOnClickListener(new View.OnClickListener() { // from class: l2.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CompanyStatisticsFragment.m22559P(this.f36933e, view2);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: l2.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CompanyStatisticsFragment.m22560Q(this.f36935e, string, view2);
            }
        });
        RealTimeLiveData<OptionalHolder<CompanyStatisticsViewModel.f>> realTimeLiveDataM12282j = m22566O().m12282j();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM12282j.observe(viewLifecycleOwner, new C6435s(new C6434r(textView, textView2, imageView2, string, collapsingView, imageView)));
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f28133z9)))));
        m22566O().m12284l(string);
    }
}
