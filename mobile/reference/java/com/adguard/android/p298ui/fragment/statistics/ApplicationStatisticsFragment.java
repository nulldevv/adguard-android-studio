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
import androidx.annotation.DrawableRes;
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
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.statistics.ApplicationStatisticsFragment;
import com.adguard.android.p298ui.view.ConstructTTTS;
import com.adguard.android.storage.DatePeriod;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.chart.ChartView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITIIIIII;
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
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p213V2.ApplicationStatisticsViewModel;
import p253Z2.DataConverters;
import p255Z4.NavigationTelemetryTrackingFragment;
import p288c1.CompanyRequestsStatisticsData;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7992h;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7._Arrays;
import p337g.DatePeriodExtensions;
import p337g.TupleDoubleDataUnitExtensions;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p406m2.LongRangeExtensions;
import p406m2.RequestsStatsSummaryExtensions;
import p409m5.Points4;
import p442p5.EndImage;
import p442p5.FifthBottomImage;
import p442p5.FirstBottomImage;
import p442p5.FourthBottomImage;
import p442p5.SecondBottomImage;
import p442p5.StartImage;
import p442p5.ThirdBottomImage;
import p461r2.C10057b;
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
import p557N4.C1333A;
import p557N4.C1384v;
import p557N4.C1385w;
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

/* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 [2\u00020\u0001:\u000f\\]^_`abcde@GLQUB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u001e\u0010\u0018J\u0017\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001fH\u0003¢\u0006\u0004\b!\u0010\"J_\u00101\u001a\u00020\u0010*\u00020#2\u0016\u0010'\u001a\u0012\u0012\u0004\u0012\u00020%\u0012\b\u0012\u00060&R\u00020\u00000$2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00130(2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020%0\u00042\n\u0010-\u001a\u00060+R\u00020,2\n\u00100\u001a\u00060.R\u00020/H\u0002¢\u0006\u0004\b1\u00102J-\u00109\u001a\u0004\u0018\u00010\u000e2\u0006\u00104\u001a\u0002032\b\u00106\u001a\u0004\u0018\u0001052\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b9\u0010:J!\u0010<\u001a\u00020\u00102\u0006\u0010;\u001a\u00020\u000e2\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0010H\u0016¢\u0006\u0004\b>\u0010\u0003R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR'\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020F0E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010A\u001a\u0004\bH\u0010IR\u001b\u0010O\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010A\u001a\u0004\bM\u0010NR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010Z\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "LZ4/m;", "<init>", "()V", "LC5/b;", "LV2/e$h;", "configurationHolder", "LN4/Q;", "X", "(LC5/b;)LN4/Q;", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "", "packageName", "Landroid/view/View;", "sourceView", "Le7/E;", "Y", "(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Landroid/view/View;)V", "", "filterTrafficAllowed", "blockAdsAllowed", "", "O", "(ZZ)I", "filterHttpsTraffic", "Q", "S", "(Z)I", "proxyAllowed", "R", "LV2/e$a;", "settings", "P", "(LV2/e$a;)I", "Lcom/adguard/android/ui/view/ConstructTTTS;", "", "LF2/g;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;", "itemsWithChartConfiguration", "LC5/a;", "openedHolder", "selectedHolder", "LN4/P$b;", "LN4/P;", "adapterAssistant", "LN4/e0$a;", "LN4/e0;", "viewHolderAssistant", "W", "(Lcom/adguard/android/ui/view/ConstructTTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "LV2/e;", "k", "Le7/g;", "V", "()LV2/e;", "vm", "Lx5/n;", "LE5/b;", "l", "T", "()Lx5/n;", "iconCache", "LF5/f;", "m", "U", "()LF5/f;", "localization", "Landroidx/recyclerview/widget/RecyclerView;", "n", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "o", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "progress", "p", "LN4/Q;", "recyclerAssistant", "q", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ApplicationStatisticsFragment extends NavigationTelemetryTrackingFragment {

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

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$A */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6384A extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f23374e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f23375i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6384A(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f23374e = interfaceC10177a;
            this.f23375i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f23374e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f23375i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a */
    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a;", "LN4/w;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "", "packageName", "appName", "", "uid", "LV2/e$a;", "settings", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Ljava/lang/String;Ljava/lang/String;ILV2/e$a;)V", "g", "Ljava/lang/String;", "getPackageName", "()Ljava/lang/String;", "h", "getAppName", IntegerTokenConverter.CONVERTER_KEY, "I", "j", "()I", "LV2/e$a;", "()LV2/e$a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6385a extends C1385w<C6385a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String appName;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final ApplicationStatisticsViewModel.AppManagementSettings settings;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ApplicationStatisticsFragment f23380k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$a */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIIIIII;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIIIIII;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITIIIIII, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ApplicationStatisticsFragment f23381e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f23382i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23383j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ApplicationStatisticsViewModel.AppManagementSettings f23384k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ int f23385l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ApplicationStatisticsFragment applicationStatisticsFragment, String str, String str2, ApplicationStatisticsViewModel.AppManagementSettings appManagementSettings, int i10) {
                super(3);
                this.f23381e = applicationStatisticsFragment;
                this.f23382i = str;
                this.f23383j = str2;
                this.f23384k = appManagementSettings;
                this.f23385l = i10;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22473c(ApplicationStatisticsFragment this$0, int i10, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                int[] iArr = {C7990f.f27974l4};
                int i11 = C7990f.f27985m4;
                Bundle bundle = new Bundle();
                bundle.putInt("uid", i10);
                Unit unit = Unit.f31232a;
                this$0.m14047s(iArr, i11, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m22474b(UniversalViewHolder.a aVar, ConstructITIIIIII view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                Icon icon = (Icon) this.f23381e.m22456T().m39907i(this.f23382i);
                StartImage.a.m37261b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                view.setMiddleTitle(this.f23383j);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                FirstBottomImage.a.m37256a(view, this.f23381e.m22462O(this.f23384k.getFilterTrafficAllowed(), this.f23384k.getBlockAdsAllowed()), false, 2, null);
                SecondBottomImage.a.m37259a(view, this.f23381e.m22464Q(this.f23384k.getFilterTrafficAllowed(), this.f23384k.getFilterHttpsTraffic()), false, 2, null);
                ThirdBottomImage.a.m37262a(view, this.f23381e.m22466S(this.f23384k.getFilterTrafficAllowed()), false, 2, null);
                FourthBottomImage.a.m37257a(view, this.f23381e.m22465R(this.f23384k.getFilterTrafficAllowed(), this.f23384k.getProcessThroughOutboundProxyAllowed()), false, 2, null);
                FifthBottomImage.a.m37255a(view, this.f23381e.m22463P(this.f23384k), false, 2, null);
                final ApplicationStatisticsFragment applicationStatisticsFragment = this.f23381e;
                final int i10 = this.f23385l;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.p
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ApplicationStatisticsFragment.C6385a.a.m22473c(applicationStatisticsFragment, i10, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITIIIIII constructITIIIIII, RecyclerAdapter.b bVar) {
                m22474b(aVar, constructITIIIIII, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$b */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6385a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f23386e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10) {
                super(1);
                this.f23386e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6385a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f23386e == it.getUid());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$a$c */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6385a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ApplicationStatisticsViewModel.AppManagementSettings f23387e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ApplicationStatisticsViewModel.AppManagementSettings appManagementSettings) {
                super(1);
                this.f23387e = appManagementSettings;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6385a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f23387e, it.getSettings()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6385a(ApplicationStatisticsFragment applicationStatisticsFragment, String packageName, String appName, int i10, ApplicationStatisticsViewModel.AppManagementSettings settings) {
            super(new a(applicationStatisticsFragment, packageName, appName, settings, i10), null, new b(i10), new c(settings), false, 18, null);
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(appName, "appName");
            Intrinsics3.m34267g(settings, "settings");
            this.f23380k = applicationStatisticsFragment;
            this.packageName = packageName;
            this.appName = appName;
            this.uid = i10;
            this.settings = settings;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ApplicationStatisticsViewModel.AppManagementSettings getSettings() {
            return this.settings;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final int getUid() {
            return this.uid;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$b */
    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$b;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6386b extends AbstractC1350S<C6386b> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$b$a */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f23389e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m22477a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(C7996l.f30546vA);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22477a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$b$b */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$b;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6386b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23390e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6386b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6386b() {
            super(C7991g.f28171F2, a.f23389e, null, b.f23390e, null, false, 52, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$c */
    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$c;", "LN4/S;", "", "description", "<init>", "(Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6387c extends AbstractC1350S<C6387c> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$c$a */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f23391e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(3);
                this.f23391e = str;
            }

            /* JADX INFO: renamed from: a */
            public final void m22479a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView == null) {
                    return;
                }
                textView.setText(this.f23391e);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22479a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6387c(String description) {
            super(C7991g.f28137A2, new a(description), null, null, null, false, 60, null);
            Intrinsics3.m34267g(description, "description");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$d */
    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0082\u0004\u0018\u00002\u00020\u0001B3\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;", "", "", "colorAttrRes", "", "Lm5/k;", "points", "Le7/n;", "", "legend", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;ILjava/util/Collection;Le7/n;)V", "a", "I", "()I", "b", "Ljava/util/Collection;", "c", "()Ljava/util/Collection;", "Le7/n;", "()Le7/n;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6388d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int colorAttrRes;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Collection<Points4> points;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Tuples<String, String> legend;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ApplicationStatisticsFragment f23395d;

        public C6388d(@AttrRes ApplicationStatisticsFragment applicationStatisticsFragment, int i10, Collection<Points4> points, Tuples<String, String> legend) {
            Intrinsics3.m34267g(points, "points");
            Intrinsics3.m34267g(legend, "legend");
            this.f23395d = applicationStatisticsFragment;
            this.colorAttrRes = i10;
            this.points = points;
            this.legend = legend;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getColorAttrRes() {
            return this.colorAttrRes;
        }

        /* JADX INFO: renamed from: b */
        public final Tuples<String, String> m22481b() {
            return this.legend;
        }

        /* JADX INFO: renamed from: c */
        public final Collection<Points4> m22482c() {
            return this.points;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$e */
    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0003R\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0004\u001a\u00060\u0003R\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;", "chartConfiguration", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;)V", "g", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6389e extends AbstractC1350S<C6389e> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final C6388d chartConfiguration;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ ApplicationStatisticsFragment f23397h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$e$a */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C6388d f23398e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lw4/b;", "", "Lm5/k;", "Le7/E;", "a", "(Lw4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11481a extends Lambda implements Function1<ChartPackager<Long, Long, Points4>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C6388d f23399e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f23400i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$e$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lw4/a;", "", "Lm5/k;", "Le7/E;", "a", "(Lw4/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11482a extends Lambda implements Function1<ChartHandler<Long, Long, Points4>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ View f23401e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ C6388d f23402i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11482a(View view, C6388d c6388d) {
                        super(1);
                        this.f23401e = view;
                        this.f23402i = c6388d;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22486a(ChartHandler<Long, Long, Points4> data) {
                        Intrinsics3.m34267g(data, "$this$data");
                        Context context = ((ChartView) this.f23401e).getContext();
                        Intrinsics3.m34266f(context, "getContext(...)");
                        data.m39531g(Integer.valueOf(ColorExtensions.m40365a(context, this.f23402i.getColorAttrRes())));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ChartHandler<Long, Long, Points4> chartHandler) {
                        m22486a(chartHandler);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$e$a$a$b */
                /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lw4/g;", "Le7/E;", "a", "(Lw4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<LegendHandler2, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ C6388d f23403e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(C6388d c6388d) {
                        super(1);
                        this.f23403e = c6388d;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22487a(LegendHandler2 legend) {
                        Intrinsics3.m34267g(legend, "$this$legend");
                        legend.m39562j(this.f23403e.m22481b().m27666c());
                        legend.m39561i(this.f23403e.m22481b().m27667d());
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LegendHandler2 legendHandler2) {
                        m22487a(legendHandler2);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11481a(C6388d c6388d, View view) {
                    super(1);
                    this.f23399e = c6388d;
                    this.f23400i = view;
                }

                /* JADX INFO: renamed from: a */
                public final void m22485a(ChartPackager<Long, Long, Points4> chart) {
                    Intrinsics3.m34267g(chart, "$this$chart");
                    chart.m39532a(this.f23399e.m22482c(), new C11482a(this.f23400i, this.f23399e));
                    chart.m39534c(new b(this.f23399e));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ChartPackager<Long, Long, Points4> chartPackager) {
                    m22485a(chartPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C6388d c6388d) {
                super(3);
                this.f23398e = c6388d;
            }

            /* JADX INFO: renamed from: a */
            public final void m22484a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                ChartPackager2.m39537b((ChartView) view, null, new C11481a(this.f23398e, view), 2, null);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22484a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$e$b */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6389e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23404e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6389e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$e$c */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6389e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C6388d f23405e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C6388d c6388d) {
                super(1);
                this.f23405e = c6388d;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6389e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f23405e, it.chartConfiguration));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6389e(ApplicationStatisticsFragment applicationStatisticsFragment, C6388d chartConfiguration) {
            super(C7991g.f28144B2, new a(chartConfiguration), null, b.f23404e, new c(chartConfiguration), false, 36, null);
            Intrinsics3.m34267g(chartConfiguration, "chartConfiguration");
            this.f23397h = applicationStatisticsFragment;
            this.chartConfiguration = chartConfiguration;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$f */
    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$f;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6390f extends AbstractC1350S<C6390f> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$f$a */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f23407e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m22490a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(C7996l.f29989iB);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22490a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$f$b */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$f;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6390f, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23408e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6390f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6390f() {
            super(C7991g.f28171F2, a.f23407e, null, b.f23408e, null, false, 52, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h */
    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "Lc1/e;", "companyStatistic", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lc1/e;)V", "g", "Lc1/e;", IntegerTokenConverter.CONVERTER_KEY, "()Lc1/e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6392h extends C1384v<C6392h> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final CompanyRequestsStatisticsData companyStatistic;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ ApplicationStatisticsFragment f23410h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$a */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ApplicationStatisticsFragment f23411e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CompanyRequestsStatisticsData f23412i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "it", "Le7/E;", "a", "(Landroid/graphics/drawable/Drawable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11483a extends Lambda implements Function1<Drawable, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ WeakReference<ConstructITI> f23413e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11483a(WeakReference<ConstructITI> weakReference) {
                    super(1);
                    this.f23413e = weakReference;
                }

                /* JADX INFO: renamed from: a */
                public final void m22496a(Drawable drawable) {
                    ConstructITI constructITI = this.f23413e.get();
                    if (constructITI != null) {
                        StartImage.a.m37261b(constructITI, drawable, false, 2, null);
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
                    m22496a(drawable);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ApplicationStatisticsFragment applicationStatisticsFragment, CompanyRequestsStatisticsData companyRequestsStatisticsData) {
                super(3);
                this.f23411e = applicationStatisticsFragment;
                this.f23412i = companyRequestsStatisticsData;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22494c(ApplicationStatisticsFragment this$0, CompanyRequestsStatisticsData companyStatistic, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(companyStatistic, "$companyStatistic");
                int i10 = C7990f.f27903f;
                Bundle bundle = new Bundle();
                bundle.putString("company name", companyStatistic.getCompany().getName());
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m22495b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                this.f23411e.m22467V().m12217l(this.f23412i, new C11483a(new WeakReference(view)));
                view.setMiddleTitle(this.f23412i.getCompany().getDisplayName());
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setMiddleSummary(RequestsStatsSummaryExtensions.m34925a(context, this.f23411e.m22457U(), this.f23412i.getBlockedAds(), this.f23412i.getBlockedTrackers(), this.f23412i.getTotalRequests()));
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final ApplicationStatisticsFragment applicationStatisticsFragment = this.f23411e;
                final CompanyRequestsStatisticsData companyRequestsStatisticsData = this.f23412i;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.q
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ApplicationStatisticsFragment.C6392h.a.m22494c(applicationStatisticsFragment, companyRequestsStatisticsData, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m22495b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$b */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6392h, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CompanyRequestsStatisticsData f23414e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(CompanyRequestsStatisticsData companyRequestsStatisticsData) {
                super(1);
                this.f23414e = companyRequestsStatisticsData;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6392h it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f23414e.getCompany().getName(), it.getCompanyStatistic().getCompany().getName()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$h$c */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6392h, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CompanyRequestsStatisticsData f23415e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(CompanyRequestsStatisticsData companyRequestsStatisticsData) {
                super(1);
                this.f23415e = companyRequestsStatisticsData;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6392h it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f23415e.getTotalRequests() == it.getCompanyStatistic().getTotalRequests() && this.f23415e.getBlockedAds() == it.getCompanyStatistic().getBlockedAds() && this.f23415e.getBlockedTrackers() == it.getCompanyStatistic().getBlockedTrackers());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6392h(ApplicationStatisticsFragment applicationStatisticsFragment, CompanyRequestsStatisticsData companyStatistic) {
            super(new a(applicationStatisticsFragment, companyStatistic), null, new b(companyStatistic), new c(companyStatistic), false, 18, null);
            Intrinsics3.m34267g(companyStatistic, "companyStatistic");
            this.f23410h = applicationStatisticsFragment;
            this.companyStatistic = companyStatistic;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final CompanyRequestsStatisticsData getCompanyStatistic() {
            return this.companyStatistic;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$i */
    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$i;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6393i extends AbstractC1350S<C6393i> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$i$a */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f23417e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m22499a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(C7996l.f30632xA);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22499a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        public C6393i() {
            super(C7991g.f28172F3, a.f23417e, null, null, null, false, 60, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j */
    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$j;", "Lr2/b;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "LV2/e$c;", "bundleForDataUsage", "LV2/e$d;", "bundleForDataUsageCharts", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "LC5/a;", "", "openedHolder", "LC5/b;", "LF2/g;", "selectedHolder", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;LV2/e$c;LV2/e$d;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V", "g", "LV2/e$c;", IntegerTokenConverter.CONVERTER_KEY, "()LV2/e$c;", "h", "LV2/e$d;", "j", "()LV2/e$d;", "Lcom/adguard/android/storage/DatePeriod;", "l", "()Lcom/adguard/android/storage/DatePeriod;", "LC5/a;", "k", "()LC5/a;", "LC5/b;", "m", "()LC5/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6394j extends C10057b<C6394j> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final ApplicationStatisticsViewModel.BundleForDataUsage bundleForDataUsage;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final ApplicationStatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final DatePeriod selectedDatePeriod;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final OptionalHolder<SelectedItem3> selectedHolder;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ApplicationStatisticsFragment f23423l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$a */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/android/ui/view/ConstructTTTS;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/android/ui/view/ConstructTTTS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructTTTS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ApplicationStatisticsViewModel.BundleForDataUsageCharts f23424e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DatePeriod f23425i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ApplicationStatisticsFragment f23426j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ApplicationStatisticsViewModel.BundleForDataUsage f23427k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Holder<Boolean> f23428l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f23429m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ApplicationStatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts, DatePeriod datePeriod, ApplicationStatisticsFragment applicationStatisticsFragment, ApplicationStatisticsViewModel.BundleForDataUsage bundleForDataUsage, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(3);
                this.f23424e = bundleForDataUsageCharts;
                this.f23425i = datePeriod;
                this.f23426j = applicationStatisticsFragment;
                this.f23427k = bundleForDataUsage;
                this.f23428l = holder;
                this.f23429m = optionalHolder;
            }

            /* JADX INFO: renamed from: a */
            public final void m22505a(UniversalViewHolder.a aVar, ConstructTTTS view, RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                Tuples<String, String> tuplesM34911b = LongRangeExtensions.m34911b(this.f23424e.getRange(), this.f23425i, this.f23426j.m22457U());
                Map mapM28281k = Maps2.m28281k(Tuples3.m27680a(SelectedItem3.Start, new C6388d(this.f23426j, C7986b.f27267A, this.f23424e.m12249c(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.Middle, new C6388d(this.f23426j, C7986b.f27270D, this.f23424e.m12250d(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.End, new C6388d(this.f23426j, C7986b.f27305z, this.f23424e.m12247a(), tuplesM34911b)));
                Tuple2 tuple2M40422b = DataConverter.m40422b(new InformationQuantityConverter(), this.f23427k.getSaved(), 0, 2, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setStartTitle(TupleDoubleDataUnitExtensions.m28757a(tuple2M40422b, context));
                String string = view.getContext().getString(C7996l.f30718zA);
                Intrinsics3.m34266f(string, "getString(...)");
                view.setStartSummary(string);
                Tuple2 tuple2M40422b2 = DataConverter.m40422b(new InformationQuantityConverter(), this.f23427k.getSent(), 0, 2, null);
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                view.setMiddleTitle(TupleDoubleDataUnitExtensions.m28757a(tuple2M40422b2, context2));
                String string2 = view.getContext().getString(C7996l.f28546AA);
                Intrinsics3.m34266f(string2, "getString(...)");
                view.setMiddleSummary(string2);
                Tuple2 tuple2M40422b3 = DataConverter.m40422b(new InformationQuantityConverter(), this.f23427k.getReceived(), 0, 2, null);
                Context context3 = view.getContext();
                Intrinsics3.m34266f(context3, "getContext(...)");
                view.setEndTitle(TupleDoubleDataUnitExtensions.m28757a(tuple2M40422b3, context3));
                String string3 = view.getContext().getString(C7996l.f30675yA);
                Intrinsics3.m34266f(string3, "getString(...)");
                view.setEndSummary(string3);
                this.f23426j.m22468W(view, mapM28281k, this.f23428l, this.f23429m, assistant, aVar);
                view.m23453A(this.f23427k.getSaved(), this.f23427k.getSent(), this.f23427k.getReceived());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructTTTS constructTTTS, RecyclerAdapter.b bVar) {
                m22505a(aVar, constructTTTS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$b */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$j;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$j;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6394j, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23430e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6394j it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$j$c */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$j;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$j;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6394j, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ApplicationStatisticsViewModel.BundleForDataUsage f23431e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ApplicationStatisticsViewModel.BundleForDataUsageCharts f23432i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DatePeriod f23433j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Holder<Boolean> f23434k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f23435l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ApplicationStatisticsViewModel.BundleForDataUsage bundleForDataUsage, ApplicationStatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts, DatePeriod datePeriod, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(1);
                this.f23431e = bundleForDataUsage;
                this.f23432i = bundleForDataUsageCharts;
                this.f23433j = datePeriod;
                this.f23434k = holder;
                this.f23435l = optionalHolder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6394j it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f23431e.getSaved() == it.getBundleForDataUsage().getSaved() && this.f23431e.getReceived() == it.getBundleForDataUsage().getReceived() && this.f23431e.getSent() == it.getBundleForDataUsage().getSent() && Intrinsics3.m34262b(this.f23432i, it.getBundleForDataUsageCharts()) && this.f23433j == it.getSelectedDatePeriod() && this.f23434k.m1361a().booleanValue() == it.m22502k().m1361a().booleanValue() && this.f23435l.m1363a() == it.m22504m().m1363a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6394j(ApplicationStatisticsFragment applicationStatisticsFragment, ApplicationStatisticsViewModel.BundleForDataUsage bundleForDataUsage, ApplicationStatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts, DatePeriod selectedDatePeriod, Holder<Boolean> openedHolder, OptionalHolder<SelectedItem3> selectedHolder) {
            super(C7991g.f28151C2, new a(bundleForDataUsageCharts, selectedDatePeriod, applicationStatisticsFragment, bundleForDataUsage, openedHolder, selectedHolder), null, b.f23430e, new c(bundleForDataUsage, bundleForDataUsageCharts, selectedDatePeriod, openedHolder, selectedHolder), 4, null);
            Intrinsics3.m34267g(bundleForDataUsage, "bundleForDataUsage");
            Intrinsics3.m34267g(bundleForDataUsageCharts, "bundleForDataUsageCharts");
            Intrinsics3.m34267g(selectedDatePeriod, "selectedDatePeriod");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            Intrinsics3.m34267g(selectedHolder, "selectedHolder");
            this.f23423l = applicationStatisticsFragment;
            this.bundleForDataUsage = bundleForDataUsage;
            this.bundleForDataUsageCharts = bundleForDataUsageCharts;
            this.selectedDatePeriod = selectedDatePeriod;
            this.openedHolder = openedHolder;
            this.selectedHolder = selectedHolder;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ApplicationStatisticsViewModel.BundleForDataUsage getBundleForDataUsage() {
            return this.bundleForDataUsage;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final ApplicationStatisticsViewModel.BundleForDataUsageCharts getBundleForDataUsageCharts() {
            return this.bundleForDataUsageCharts;
        }

        /* JADX INFO: renamed from: k */
        public final Holder<Boolean> m22502k() {
            return this.openedHolder;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final DatePeriod getSelectedDatePeriod() {
            return this.selectedDatePeriod;
        }

        /* JADX INFO: renamed from: m */
        public final OptionalHolder<SelectedItem3> m22504m() {
            return this.selectedHolder;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$k */
    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$k;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "", "packageName", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6395k extends AbstractC1350S<C6395k> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ApplicationStatisticsFragment f23436g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$k$a */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DatePeriod f23437e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ApplicationStatisticsFragment f23438i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23439j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DatePeriod datePeriod, ApplicationStatisticsFragment applicationStatisticsFragment, String str) {
                super(3);
                this.f23437e = datePeriod;
                this.f23438i = applicationStatisticsFragment;
                this.f23439j = str;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22509c(ApplicationStatisticsFragment this$0, DatePeriod datePeriod, String packageName, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(datePeriod, "$datePeriod");
                Intrinsics3.m34267g(packageName, "$packageName");
                Intrinsics3.m34264d(view);
                this$0.m22469Y(datePeriod, packageName, view);
            }

            /* JADX INFO: renamed from: b */
            public final void m22510b(UniversalViewHolder.a bind, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(bind, "$this$bind");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) bind.m8778b(C7990f.f27635G8);
                if (textView == null) {
                    return;
                }
                DatePeriod datePeriod = this.f23437e;
                Context context = textView.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                textView.setText(DatePeriodExtensions.m28733a(datePeriod, context));
                final ApplicationStatisticsFragment applicationStatisticsFragment = this.f23438i;
                final DatePeriod datePeriod2 = this.f23437e;
                final String str = this.f23439j;
                textView.setOnClickListener(new View.OnClickListener() { // from class: l2.r
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ApplicationStatisticsFragment.C6395k.a.m22509c(applicationStatisticsFragment, datePeriod2, str, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22510b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$k$b */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$k;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$k;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6395k, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23440e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6395k it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6395k(ApplicationStatisticsFragment applicationStatisticsFragment, DatePeriod datePeriod, String packageName) {
            super(C7991g.f28165E2, new a(datePeriod, applicationStatisticsFragment, packageName), null, b.f23440e, null, false, 52, null);
            Intrinsics3.m34267g(datePeriod, "datePeriod");
            Intrinsics3.m34267g(packageName, "packageName");
            this.f23436g = applicationStatisticsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$l */
    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$l;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "", "packageName", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6396l extends C1384v<C6396l> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ApplicationStatisticsFragment f23441g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$l$a */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ApplicationStatisticsFragment f23442e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f23443i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ApplicationStatisticsFragment applicationStatisticsFragment, String str) {
                super(3);
                this.f23442e = applicationStatisticsFragment;
                this.f23443i = str;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22513c(ApplicationStatisticsFragment this$0, String packageName, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(packageName, "$packageName");
                int i10 = C7990f.f27914g;
                Bundle bundle = new Bundle();
                bundle.putString("search query", packageName);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m22514b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37260a(view, C7989e.f27369L1, false, 2, null);
                view.setMiddleTitle(C7996l.f29141OA);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final ApplicationStatisticsFragment applicationStatisticsFragment = this.f23442e;
                final String str = this.f23443i;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.s
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ApplicationStatisticsFragment.C6396l.a.m22513c(applicationStatisticsFragment, str, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m22514b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$l$b */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$l;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$l;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6396l, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23444e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6396l it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6396l(ApplicationStatisticsFragment applicationStatisticsFragment, String packageName) {
            super(new a(applicationStatisticsFragment, packageName), null, b.f23444e, null, false, 26, null);
            Intrinsics3.m34267g(packageName, "packageName");
            this.f23441g = applicationStatisticsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m */
    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$m;", "Lr2/b;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "LV2/e$e;", "bundleForRequests", "LV2/e$f;", "bundleForRequestsCharts", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "LC5/a;", "", "openedHolder", "LC5/b;", "LF2/g;", "selectedHolder", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;LV2/e$e;LV2/e$f;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V", "g", "LV2/e$e;", IntegerTokenConverter.CONVERTER_KEY, "()LV2/e$e;", "h", "LV2/e$f;", "j", "()LV2/e$f;", "Lcom/adguard/android/storage/DatePeriod;", "l", "()Lcom/adguard/android/storage/DatePeriod;", "LC5/a;", "k", "()LC5/a;", "LC5/b;", "m", "()LC5/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6397m extends C10057b<C6397m> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final ApplicationStatisticsViewModel.BundleForRequests bundleForRequests;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final ApplicationStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final DatePeriod selectedDatePeriod;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final OptionalHolder<SelectedItem3> selectedHolder;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ApplicationStatisticsFragment f23450l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$a */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/android/ui/view/ConstructTTTS;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/android/ui/view/ConstructTTTS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructTTTS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ApplicationStatisticsViewModel.BundleForRequestsCharts f23451e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DatePeriod f23452i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ApplicationStatisticsFragment f23453j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ApplicationStatisticsViewModel.BundleForRequests f23454k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Holder<Boolean> f23455l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f23456m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ApplicationStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts, DatePeriod datePeriod, ApplicationStatisticsFragment applicationStatisticsFragment, ApplicationStatisticsViewModel.BundleForRequests bundleForRequests, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(3);
                this.f23451e = bundleForRequestsCharts;
                this.f23452i = datePeriod;
                this.f23453j = applicationStatisticsFragment;
                this.f23454k = bundleForRequests;
                this.f23455l = holder;
                this.f23456m = optionalHolder;
            }

            /* JADX INFO: renamed from: a */
            public final void m22521a(UniversalViewHolder.a aVar, ConstructTTTS view, RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                Tuples<String, String> tuplesM34911b = LongRangeExtensions.m34911b(this.f23451e.getRange(), this.f23452i, this.f23453j.m22457U());
                Map mapM28281k = Maps2.m28281k(Tuples3.m27680a(SelectedItem3.Start, new C6388d(this.f23453j, C7986b.f27304y, this.f23451e.m12257a(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.Middle, new C6388d(this.f23453j, C7986b.f27302w, this.f23451e.m12258b(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.End, new C6388d(this.f23453j, C7986b.f27305z, this.f23451e.m12260d(), tuplesM34911b)));
                DataConverters dataConverters = DataConverters.f12628a;
                Tuple2 tuple2M40422b = DataConverter.m40422b(DataConverters.m13956b(dataConverters, this.f23453j.m22457U(), null, 2, null), this.f23454k.getBlockedAds(), 0, 2, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setStartTitle(TupleDoubleDataUnitExtensions.m28758b(tuple2M40422b, context));
                String string = view.getContext().getString(C7996l.f29183PA);
                Intrinsics3.m34266f(string, "getString(...)");
                view.setStartSummary(string);
                Tuple2 tuple2M40422b2 = DataConverter.m40422b(DataConverters.m13956b(dataConverters, this.f23453j.m22457U(), null, 2, null), this.f23454k.getBlockedTrackers(), 0, 2, null);
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                view.setMiddleTitle(TupleDoubleDataUnitExtensions.m28758b(tuple2M40422b2, context2));
                String string2 = view.getContext().getString(C7996l.f29267RA);
                Intrinsics3.m34266f(string2, "getString(...)");
                view.setMiddleSummary(string2);
                Tuple2 tuple2M40422b3 = DataConverter.m40422b(DataConverters.m13956b(dataConverters, this.f23453j.m22457U(), null, 2, null), this.f23454k.getTotalRequests(), 0, 2, null);
                Context context3 = view.getContext();
                Intrinsics3.m34266f(context3, "getContext(...)");
                view.setEndTitle(TupleDoubleDataUnitExtensions.m28758b(tuple2M40422b3, context3));
                String string3 = view.getContext().getString(C7996l.f29225QA);
                Intrinsics3.m34266f(string3, "getString(...)");
                view.setEndSummary(string3);
                this.f23453j.m22468W(view, mapM28281k, this.f23455l, this.f23456m, assistant, aVar);
                view.m23453A(this.f23454k.getBlockedAds(), this.f23454k.getBlockedTrackers(), this.f23454k.getTotalRequests());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructTTTS constructTTTS, RecyclerAdapter.b bVar) {
                m22521a(aVar, constructTTTS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$b */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$m;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$m;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6397m, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23457e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6397m it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$m$c */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$m;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$m;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6397m, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ApplicationStatisticsViewModel.BundleForRequests f23458e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ApplicationStatisticsViewModel.BundleForRequestsCharts f23459i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DatePeriod f23460j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Holder<Boolean> f23461k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f23462l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ApplicationStatisticsViewModel.BundleForRequests bundleForRequests, ApplicationStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts, DatePeriod datePeriod, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(1);
                this.f23458e = bundleForRequests;
                this.f23459i = bundleForRequestsCharts;
                this.f23460j = datePeriod;
                this.f23461k = holder;
                this.f23462l = optionalHolder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6397m it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f23458e.getBlockedAds() == it.getBundleForRequests().getBlockedAds() && this.f23458e.getBlockedTrackers() == it.getBundleForRequests().getBlockedTrackers() && this.f23458e.getTotalRequests() == it.getBundleForRequests().getTotalRequests() && Intrinsics3.m34262b(this.f23459i, it.getBundleForRequestsCharts()) && this.f23460j == it.getSelectedDatePeriod() && this.f23461k.m1361a().booleanValue() == it.m22518k().m1361a().booleanValue() && this.f23462l.m1363a() == it.m22520m().m1363a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6397m(ApplicationStatisticsFragment applicationStatisticsFragment, ApplicationStatisticsViewModel.BundleForRequests bundleForRequests, ApplicationStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts, DatePeriod selectedDatePeriod, Holder<Boolean> openedHolder, OptionalHolder<SelectedItem3> selectedHolder) {
            super(C7991g.f28158D2, new a(bundleForRequestsCharts, selectedDatePeriod, applicationStatisticsFragment, bundleForRequests, openedHolder, selectedHolder), null, b.f23457e, new c(bundleForRequests, bundleForRequestsCharts, selectedDatePeriod, openedHolder, selectedHolder), 4, null);
            Intrinsics3.m34267g(bundleForRequests, "bundleForRequests");
            Intrinsics3.m34267g(bundleForRequestsCharts, "bundleForRequestsCharts");
            Intrinsics3.m34267g(selectedDatePeriod, "selectedDatePeriod");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            Intrinsics3.m34267g(selectedHolder, "selectedHolder");
            this.f23450l = applicationStatisticsFragment;
            this.bundleForRequests = bundleForRequests;
            this.bundleForRequestsCharts = bundleForRequestsCharts;
            this.selectedDatePeriod = selectedDatePeriod;
            this.openedHolder = openedHolder;
            this.selectedHolder = selectedHolder;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ApplicationStatisticsViewModel.BundleForRequests getBundleForRequests() {
            return this.bundleForRequests;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final ApplicationStatisticsViewModel.BundleForRequestsCharts getBundleForRequestsCharts() {
            return this.bundleForRequestsCharts;
        }

        /* JADX INFO: renamed from: k */
        public final Holder<Boolean> m22518k() {
            return this.openedHolder;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final DatePeriod getSelectedDatePeriod() {
            return this.selectedDatePeriod;
        }

        /* JADX INFO: renamed from: m */
        public final OptionalHolder<SelectedItem3> m22520m() {
            return this.selectedHolder;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$n */
    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$n;", "LN4/A;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "", "packageName", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Ljava/lang/String;)V", "g", "Ljava/lang/String;", "getPackageName", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6398n extends C1333A<C6398n> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ ApplicationStatisticsFragment f23464h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$n$a */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ApplicationStatisticsFragment f23465e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f23466i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ApplicationStatisticsFragment applicationStatisticsFragment, String str) {
                super(3);
                this.f23465e = applicationStatisticsFragment;
                this.f23466i = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m22525c(ApplicationStatisticsFragment this$0, String packageName, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(packageName, "$packageName");
                int i10 = C7990f.f27892e;
                Bundle bundle = new Bundle();
                bundle.putString("package_name", packageName);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m22526b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f30503uA);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final ApplicationStatisticsFragment applicationStatisticsFragment = this.f23465e;
                final String str = this.f23466i;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.t
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ApplicationStatisticsFragment.C6398n.a.m22525c(applicationStatisticsFragment, str, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m22526b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$n$b */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$n;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$n;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6398n, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23467e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6398n it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6398n(ApplicationStatisticsFragment applicationStatisticsFragment, String packageName) {
            super(C7991g.f28183H2, new a(applicationStatisticsFragment, packageName), null, b.f23467e, null, false, 52, null);
            Intrinsics3.m34267g(packageName, "packageName");
            this.f23464h = applicationStatisticsFragment;
            this.packageName = packageName;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o */
    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$o;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "", "packageName", "appName", "", "uid", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Ljava/lang/String;Ljava/lang/String;I)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6399o extends AbstractC1350S<C6399o> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ApplicationStatisticsFragment f23468g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "c", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f23469e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ApplicationStatisticsFragment f23470i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23471j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f23472k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11484a extends Lambda implements Function1<PopupPackager, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ApplicationStatisticsFragment f23473e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f23474i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11485a extends Lambda implements Function1<PopupItem, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ApplicationStatisticsFragment f23475e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ int f23476i;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11486a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ ApplicationStatisticsFragment f23477e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ int f23478i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11486a(ApplicationStatisticsFragment applicationStatisticsFragment, int i10) {
                            super(0);
                            this.f23477e = applicationStatisticsFragment;
                            this.f23478i = i10;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            ApplicationStatisticsFragment applicationStatisticsFragment = this.f23477e;
                            int[] iArr = {C7990f.f27974l4};
                            int i10 = C7990f.f27985m4;
                            Bundle bundle = new Bundle();
                            bundle.putInt("uid", this.f23478i);
                            Unit unit = Unit.f31232a;
                            applicationStatisticsFragment.m14047s(iArr, i10, bundle);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11485a(ApplicationStatisticsFragment applicationStatisticsFragment, int i10) {
                        super(1);
                        this.f23475e = applicationStatisticsFragment;
                        this.f23476i = i10;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22534a(PopupItem item) {
                        Intrinsics3.m34267g(item, "$this$item");
                        item.m7702f(new C11486a(this.f23475e, this.f23476i));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                        m22534a(popupItem);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11484a(ApplicationStatisticsFragment applicationStatisticsFragment, int i10) {
                    super(1);
                    this.f23473e = applicationStatisticsFragment;
                    this.f23474i = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m22533a(PopupPackager popup) {
                    Intrinsics3.m34267g(popup, "$this$popup");
                    popup.m7708c(C7990f.f27848a1, new C11485a(this.f23473e, this.f23474i));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
                    m22533a(popupPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, ApplicationStatisticsFragment applicationStatisticsFragment, String str2, int i10) {
                super(3);
                this.f23469e = str;
                this.f23470i = applicationStatisticsFragment;
                this.f23471j = str2;
                this.f23472k = i10;
            }

            /* JADX INFO: renamed from: d */
            public static final void m22530d(ApplicationStatisticsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                FragmentExtensions.m23999h(this$0);
            }

            /* JADX INFO: renamed from: e */
            public static final void m22531e(PopupInterface2 popup, View view) {
                Intrinsics3.m34267g(popup, "$popup");
                popup.show();
            }

            /* JADX INFO: renamed from: c */
            public final void m22532c(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) aVar.m8778b(C7990f.f28133z9);
                if (textView != null) {
                    textView.setText(this.f23469e);
                }
                ImageView imageView = (ImageView) aVar.m8778b(C7990f.f27803W0);
                if (imageView != null) {
                    Icon icon = (Icon) this.f23470i.m22456T().m39907i(this.f23471j);
                    imageView.setImageDrawable(icon != null ? icon.getDrawable() : null);
                }
                View viewM8778b = aVar.m8778b(C7990f.f27993n1);
                if (viewM8778b != null) {
                    final ApplicationStatisticsFragment applicationStatisticsFragment = this.f23470i;
                    viewM8778b.setOnClickListener(new View.OnClickListener() { // from class: l2.u
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ApplicationStatisticsFragment.C6399o.a.m22530d(applicationStatisticsFragment, view2);
                        }
                    });
                }
                ImageView imageView2 = (ImageView) aVar.m8778b(C7990f.f27944i7);
                if (imageView2 != null) {
                    final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(imageView2, C7992h.f28477b, new C11484a(this.f23470i, this.f23472k));
                    imageView2.setOnClickListener(new View.OnClickListener() { // from class: l2.v
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ApplicationStatisticsFragment.C6399o.a.m22531e(popupInterface2M7711a, view2);
                        }
                    });
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22532c(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$o$b */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$o;", "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$o;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6399o, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23479e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6399o it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6399o(ApplicationStatisticsFragment applicationStatisticsFragment, String packageName, String appName, int i10) {
            super(C7991g.f28177G2, new a(appName, applicationStatisticsFragment, packageName, i10), null, b.f23479e, null, false, 52, null);
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(appName, "appName");
            this.f23468g = applicationStatisticsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$p */
    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LV2/e$h;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6400p extends Lambda implements Function1<OptionalHolder<ApplicationStatisticsViewModel.h>, Unit> {
        public C6400p() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m22536a(OptionalHolder<ApplicationStatisticsViewModel.h> it) {
            AnimationView animationView;
            RecyclerView recyclerView;
            Intrinsics3.m34267g(it, "it");
            RecyclerAssistant recyclerAssistant = ApplicationStatisticsFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            ApplicationStatisticsFragment applicationStatisticsFragment = ApplicationStatisticsFragment.this;
            applicationStatisticsFragment.recyclerAssistant = applicationStatisticsFragment.m22458X(it);
            Animation animation = Animation.f32811a;
            AnimationView animationView2 = ApplicationStatisticsFragment.this.progress;
            if (animationView2 == null) {
                Intrinsics3.m34284x("progress");
                animationView = null;
            } else {
                animationView = animationView2;
            }
            RecyclerView recyclerView2 = ApplicationStatisticsFragment.this.recycler;
            if (recyclerView2 == null) {
                Intrinsics3.m34284x("recycler");
                recyclerView = null;
            } else {
                recyclerView = recyclerView2;
            }
            Animation.m29563p(animation, animationView, recyclerView, null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<ApplicationStatisticsViewModel.h> optionalHolder) {
            m22536a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$q */
    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6401q implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f23481a;

        public C6401q(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f23481a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f23481a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f23481a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$r */
    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LF2/g;", "item", "Le7/E;", "a", "(LF2/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6402r extends Lambda implements Function1<SelectedItem3, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<SelectedItem3> f23482e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Holder<Boolean> f23483i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerAdapter.b f23484j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ UniversalViewHolder.a f23485k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Map<SelectedItem3, C6388d> f23486l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ ApplicationStatisticsFragment f23487m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6402r(OptionalHolder<SelectedItem3> optionalHolder, Holder<Boolean> holder, RecyclerAdapter.b bVar, UniversalViewHolder.a aVar, Map<SelectedItem3, C6388d> map, ApplicationStatisticsFragment applicationStatisticsFragment) {
            super(1);
            this.f23482e = optionalHolder;
            this.f23483i = holder;
            this.f23484j = bVar;
            this.f23485k = aVar;
            this.f23486l = map;
            this.f23487m = applicationStatisticsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m22537a(SelectedItem3 selectedItem3) {
            C6388d c6388d;
            this.f23482e.m1367e(selectedItem3);
            if (selectedItem3 == null && this.f23483i.m1361a().booleanValue()) {
                this.f23483i.m1362b(Boolean.FALSE);
                this.f23484j.m8641n(this.f23485k);
                return;
            }
            if (selectedItem3 == null || this.f23483i.m1361a().booleanValue()) {
                if (selectedItem3 == null || (c6388d = this.f23486l.get(selectedItem3)) == null) {
                    return;
                }
                this.f23484j.m8643p(this.f23485k, new C6389e(this.f23487m, c6388d));
                return;
            }
            C6388d c6388d2 = this.f23486l.get(selectedItem3);
            if (c6388d2 == null) {
                return;
            }
            this.f23483i.m1362b(Boolean.TRUE);
            this.f23484j.m8632e(this.f23485k, new C6389e(this.f23487m, c6388d2));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SelectedItem3 selectedItem3) {
            m22537a(selectedItem3);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s */
    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6403s extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<ApplicationStatisticsViewModel.h> f23488e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ApplicationStatisticsFragment f23489i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$a */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<ApplicationStatisticsViewModel.h> f23490e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ApplicationStatisticsFragment f23491i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<ApplicationStatisticsViewModel.h> optionalHolder, ApplicationStatisticsFragment applicationStatisticsFragment) {
                super(1);
                this.f23490e = optionalHolder;
                this.f23491i = applicationStatisticsFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                ApplicationStatisticsViewModel.h hVarM1363a = this.f23490e.m1363a();
                if (hVarM1363a == null) {
                    return;
                }
                String packageName = hVarM1363a.getPackageName();
                Integer uid = hVarM1363a.getUid();
                if (uid != null) {
                    int iIntValue = uid.intValue();
                    entities.add(new C6399o(this.f23491i, packageName, hVarM1363a.getApplicationName(), iIntValue));
                    entities.add(new C6395k(this.f23491i, hVarM1363a.getDatePeriod(), hVarM1363a.getPackageName()));
                    String applicationDescription = hVarM1363a.getApplicationDescription();
                    if (applicationDescription != null) {
                        entities.add(new C6387c(applicationDescription));
                    }
                    ApplicationStatisticsFragment applicationStatisticsFragment = this.f23491i;
                    ApplicationStatisticsViewModel.BundleForRequests bundleForRequests = hVarM1363a.getBundleForRequests();
                    ApplicationStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts = hVarM1363a.getBundleForRequestsCharts();
                    DatePeriod datePeriod = hVarM1363a.getDatePeriod();
                    Boolean bool = Boolean.FALSE;
                    entities.add(new C6397m(applicationStatisticsFragment, bundleForRequests, bundleForRequestsCharts, datePeriod, new Holder(bool), new OptionalHolder(null, 1, null)));
                    entities.add(new C6394j(this.f23491i, hVarM1363a.getBundleForDataUsage(), hVarM1363a.getBundleForDataUsageCharts(), hVarM1363a.getDatePeriod(), new Holder(bool), new OptionalHolder(null, 1, null)));
                    entities.add(new C6396l(this.f23491i, hVarM1363a.getPackageName()));
                    entities.add(this.f23491i.new C6390f());
                    List list = (List) CollectionExtensions.m39815b(hVarM1363a.m12268h());
                    if (list != null) {
                        ApplicationStatisticsFragment applicationStatisticsFragment2 = this.f23491i;
                        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new C6392h(applicationStatisticsFragment2, (CompanyRequestsStatisticsData) it.next()));
                        }
                        entities.addAll(arrayList);
                        if (hVarM1363a.getShowSeeMoreCompanies()) {
                            entities.add(new C6398n(applicationStatisticsFragment2, packageName));
                        }
                    } else {
                        entities.add(this.f23491i.new C6393i());
                    }
                    ApplicationStatisticsViewModel.AppManagementSettings appManagementSettings = hVarM1363a.getAppManagementSettings();
                    ApplicationStatisticsFragment applicationStatisticsFragment3 = this.f23491i;
                    entities.add(applicationStatisticsFragment3.new C6386b());
                    entities.add(new C6385a(applicationStatisticsFragment3, hVarM1363a.getPackageName(), hVarM1363a.getApplicationName(), iIntValue, appManagementSettings));
                }
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$b */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f23492e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s$b$a */
            /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "it", "", "a", "(LN4/S;I)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, Integer, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f23493e = new a();

                public a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final Boolean m22540a(AbstractC1350S<?> hideIf, int i10) {
                    Intrinsics3.m34267g(hideIf, "$this$hideIf");
                    return Boolean.TRUE;
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Boolean mo40893invoke(AbstractC1350S<?> abstractC1350S, Integer num) {
                    return m22540a(abstractC1350S, num.intValue());
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m22539a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8578e(a.f23493e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m22539a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6403s(OptionalHolder<ApplicationStatisticsViewModel.h> optionalHolder, ApplicationStatisticsFragment applicationStatisticsFragment) {
            super(1);
            this.f23488e = optionalHolder;
            this.f23489i = applicationStatisticsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m22538a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f23488e, this.f23489i));
            linearRecycler.m8718q(b.f23492e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m22538a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$t */
    /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/storage/DatePeriod;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6404t extends Lambda implements Function1<SingleChoiceDialogPackager<DatePeriod>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DatePeriod f23494e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ApplicationStatisticsFragment f23495i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f23496j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$t$a */
        /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/storage/DatePeriod;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<DatePeriod>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DatePeriod f23497e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ApplicationStatisticsFragment f23498i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23499j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$t$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "constructRTI", "Lcom/adguard/android/storage/DatePeriod;", TypedValues.Cycle.S_WAVE_PERIOD, "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/storage/DatePeriod;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11487a extends Lambda implements Function2<ConstructRTI, DatePeriod, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11487a f23500e = new C11487a();

                public C11487a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m22543a(ConstructRTI constructRTI, DatePeriod period) {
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
                    m22543a(constructRTI, datePeriod);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$t$a$b */
            /* JADX INFO: compiled from: ApplicationStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/storage/DatePeriod;", "newPeriod", "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/storage/DatePeriod;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<DatePeriod, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DatePeriod f23501e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ApplicationStatisticsFragment f23502i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f23503j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(DatePeriod datePeriod, ApplicationStatisticsFragment applicationStatisticsFragment, String str) {
                    super(2);
                    this.f23501e = datePeriod;
                    this.f23502i = applicationStatisticsFragment;
                    this.f23503j = str;
                }

                /* JADX INFO: renamed from: a */
                public final void m22544a(DatePeriod newPeriod, Dialog dialog) {
                    Intrinsics3.m34267g(newPeriod, "newPeriod");
                    Intrinsics3.m34267g(dialog, "dialog");
                    if (newPeriod == this.f23501e) {
                        return;
                    }
                    this.f23502i.m22467V().m12219n(newPeriod, this.f23503j);
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(DatePeriod datePeriod, Dialog dialog) {
                    m22544a(datePeriod, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DatePeriod datePeriod, ApplicationStatisticsFragment applicationStatisticsFragment, String str) {
                super(1);
                this.f23497e = datePeriod;
                this.f23498i = applicationStatisticsFragment;
                this.f23499j = str;
            }

            /* JADX INFO: renamed from: a */
            public final void m22542a(Recycler3<DatePeriod> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(_Arrays.m28519y0(DatePeriod.values()));
                recycler.m1800e(this.f23497e);
                recycler.m1798c(C11487a.f23500e);
                recycler.m1799d(new b(this.f23497e, this.f23498i, this.f23499j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<DatePeriod> recycler3) {
                m22542a(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6404t(DatePeriod datePeriod, ApplicationStatisticsFragment applicationStatisticsFragment, String str) {
            super(1);
            this.f23494e = datePeriod;
            this.f23495i = applicationStatisticsFragment;
            this.f23496j = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m22541a(SingleChoiceDialogPackager<DatePeriod> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f28718EA);
            singleChoiceDialog.m1281o().m1315g(C7996l.f28761FA);
            singleChoiceDialog.m1356A(new a(this.f23494e, this.f23495i, this.f23496j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<DatePeriod> singleChoiceDialogPackager) {
            m22541a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$u */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6405u extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23504e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6405u(String str) {
            super(0);
            this.f23504e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f23504e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$v */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6406v extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23505e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6406v(String str) {
            super(0);
            this.f23505e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f23505e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$w */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6407w extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23506e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6407w(String str) {
            super(0);
            this.f23506e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f23506e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$x */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6408x extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f23507e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6408x(Fragment fragment) {
            super(0);
            this.f23507e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f23507e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$y */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6409y extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f23508e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6409y(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f23508e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f23508e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$z */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6410z extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f23509e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6410z(Lazy5 lazy5) {
            super(0);
            this.f23509e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f23509e).getViewModelStore();
        }
    }

    public ApplicationStatisticsFragment() {
        C6407w c6407w = new C6407w(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6409y(new C6408x(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(ApplicationStatisticsViewModel.class), new C6410z(lazy5M27661a), new C6384A(null, lazy5M27661a), c6407w);
        DI di = DI.f41138a;
        this.iconCache = LazyJVM.m27662b(new C6405u(null));
        this.localization = LazyJVM.m27662b(new C6406v(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public final MemCache<String, Icon> m22456T() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public final Localization m22457U() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public final RecyclerAssistant m22458X(OptionalHolder<ApplicationStatisticsViewModel.h> configurationHolder) {
        RecyclerView recyclerView = this.recycler;
        if (recyclerView == null) {
            Intrinsics3.m34284x("recycler");
            recyclerView = null;
        }
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6403s(configurationHolder, this), 2, null);
    }

    @DrawableRes
    /* JADX INFO: renamed from: O */
    public final int m22462O(boolean filterTrafficAllowed, boolean blockAdsAllowed) {
        return (filterTrafficAllowed && blockAdsAllowed) ? C7989e.f27455f : C7989e.f27460g;
    }

    @DrawableRes
    /* JADX INFO: renamed from: P */
    public final int m22463P(ApplicationStatisticsViewModel.AppManagementSettings settings) {
        return (settings.getFilterTrafficAllowed() || (settings.getWifiAccessAllowed() || settings.getCellularAccessAllowed() || settings.getWifiAccessWhenScreenIsOffAllowed() || settings.getCellularAccessWhenScreenIsOffAllowed() || settings.getRoamingAccessAllowed())) ? C7989e.f27522s1 : C7989e.f27527t1;
    }

    @DrawableRes
    /* JADX INFO: renamed from: Q */
    public final int m22464Q(boolean filterTrafficAllowed, boolean filterHttpsTraffic) {
        return (filterTrafficAllowed && filterHttpsTraffic) ? C7989e.f27349H1 : C7989e.f27354I1;
    }

    @DrawableRes
    /* JADX INFO: renamed from: R */
    public final int m22465R(boolean filterTrafficAllowed, boolean proxyAllowed) {
        return (filterTrafficAllowed && proxyAllowed) ? C7989e.f27488l2 : C7989e.f27493m2;
    }

    @DrawableRes
    /* JADX INFO: renamed from: S */
    public final int m22466S(boolean filterTrafficAllowed) {
        return filterTrafficAllowed ? C7989e.f27480k : C7989e.f27485l;
    }

    /* JADX INFO: renamed from: V */
    public final ApplicationStatisticsViewModel m22467V() {
        return (ApplicationStatisticsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: W */
    public final void m22468W(ConstructTTTS constructTTTS, Map<SelectedItem3, C6388d> map, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder, RecyclerAdapter.b bVar, UniversalViewHolder.a aVar) {
        constructTTTS.setItemSelectedQuietly(optionalHolder.m1363a());
        constructTTTS.setOnItemSelectedListener(new C6402r(optionalHolder, holder, bVar, aVar, map, this));
    }

    /* JADX INFO: renamed from: Y */
    public final void m22469Y(DatePeriod selectedDatePeriod, String packageName, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activity, "Select the date period on the Application statistics screen", null, sourceView, new C6404t(selectedDatePeriod, this, packageName), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28358j0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.recyclerAssistant = null;
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("package_name")) == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        this.recycler = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(C7990f.f28109x7);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        this.progress = (AnimationView) viewFindViewById2;
        RealTimeLiveData<OptionalHolder<ApplicationStatisticsViewModel.h>> realTimeLiveDataM12215j = m22467V().m12215j();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM12215j.observe(viewLifecycleOwner, new C6401q(new C6400p()));
        m22467V().m12218m(string);
    }
}
