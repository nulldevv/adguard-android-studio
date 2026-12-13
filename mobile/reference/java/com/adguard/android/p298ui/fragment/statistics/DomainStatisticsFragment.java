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
import com.adguard.android.p298ui.fragment.statistics.DomainStatisticsFragment;
import com.adguard.android.p298ui.view.ConstructTTTS;
import com.adguard.android.storage.DatePeriod;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.chart.ChartView;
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
import p213V2.DomainStatisticsViewModel;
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
import p442p5.StartImage;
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

/* JADX INFO: compiled from: DomainStatisticsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 Q2\u00020\u0001:\u0010RSTUVWXYZ[29>CGJB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ_\u0010\u001a\u001a\u00020\u0019*\u00020\n2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u00060\rR\u00020\u00000\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\n\u0010\u0015\u001a\u00060\u0013R\u00020\u00142\n\u0010\u0018\u001a\u00060\u0016R\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0019H\u0016¢\u0006\u0004\b(\u0010\u0003J/\u0010/\u001a\u00020\u00192\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020\"H\u0002¢\u0006\u0004\b/\u00100R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R'\u0010<\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u000208078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u00103\u001a\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u00103\u001a\u0004\b?\u0010@R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010KR\u0018\u0010P\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006\\"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "LZ4/m;", "<init>", "()V", "LC5/b;", "LV2/j$f;", "configurationHolder", "LN4/Q;", "N", "(LC5/b;)LN4/Q;", "Lcom/adguard/android/ui/view/ConstructTTTS;", "", "LF2/g;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$d;", "itemsWithChartConfiguration", "LC5/a;", "", "openedHolder", "selectedHolder", "LN4/P$b;", "LN4/P;", "adapterAssistant", "LN4/e0$a;", "LN4/e0;", "viewHolderAssistant", "Le7/E;", "M", "(Lcom/adguard/android/ui/view/ConstructTTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "", "companyName", "domain", "sourceView", "O", "(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V", "LV2/j;", "k", "Le7/g;", "L", "()LV2/j;", "vm", "Lx5/n;", "LE5/b;", "l", "J", "()Lx5/n;", "iconCache", "LF5/f;", "m", "K", "()LF5/f;", "localization", "Landroidx/recyclerview/widget/RecyclerView;", "n", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "o", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "progress", "p", "Ljava/lang/String;", "q", "company", "r", "LN4/Q;", "recyclerAssistant", "s", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DomainStatisticsFragment extends NavigationTelemetryTrackingFragment {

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
    public String domain;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public String company;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$A */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6443A extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f23719e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6443A(Lazy5 lazy5) {
            super(0);
            this.f23719e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f23719e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$B */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6444B extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f23720e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f23721i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6444B(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f23720e = interfaceC10177a;
            this.f23721i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f23720e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f23721i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$a */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$a;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "", "packageName", Action.NAME_ATTRIBUTE, "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V", "g", "Ljava/lang/String;", "getPackageName", "()Ljava/lang/String;", "h", "getName", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6445a extends C1384v<C6445a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DomainStatisticsFragment f23724i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$a$a */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DomainStatisticsFragment f23725e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f23726i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23727j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ long f23728k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ long f23729l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ long f23730m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DomainStatisticsFragment domainStatisticsFragment, String str, String str2, long j10, long j11, long j12) {
                super(3);
                this.f23725e = domainStatisticsFragment;
                this.f23726i = str;
                this.f23727j = str2;
                this.f23728k = j10;
                this.f23729l = j11;
                this.f23730m = j12;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22688c(DomainStatisticsFragment this$0, String packageName, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(packageName, "$packageName");
                int i10 = C7990f.f27565A4;
                Bundle bundle = new Bundle();
                bundle.putString("package_name", packageName);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m22689b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                Icon icon = (Icon) this.f23725e.m22678J().m39907i(this.f23726i);
                StartImage.a.m37261b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                view.setMiddleTitle(this.f23727j);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setMiddleSummary(RequestsStatsSummaryExtensions.m34925a(context, this.f23725e.m22679K(), this.f23728k, this.f23729l, this.f23730m));
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final DomainStatisticsFragment domainStatisticsFragment = this.f23725e;
                final String str = this.f23726i;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.G
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DomainStatisticsFragment.C6445a.a.m22688c(domainStatisticsFragment, str, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m22689b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6445a(DomainStatisticsFragment domainStatisticsFragment, String packageName, String name, long j10, long j11, long j12) {
            super(new a(domainStatisticsFragment, packageName, name, j10, j11, j12), null, null, null, false, 30, null);
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(name, "name");
            this.f23724i = domainStatisticsFragment;
            this.packageName = packageName;
            this.name = name;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$b */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$b;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6446b extends AbstractC1350S<C6446b> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$b$a */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f23732e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m22690a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(C7996l.f28884I5);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22690a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$b$b */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$b;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6446b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23733e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6446b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6446b() {
            super(C7991g.f28389n3, a.f23732e, null, b.f23733e, null, false, 52, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$c */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$c;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6447c extends AbstractC1350S<C6447c> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$c$a */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f23735e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m22692a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(C7996l.f28926J5);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22692a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$c$b */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$c;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6447c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23736e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6447c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6447c() {
            super(C7991g.f28396o3, a.f23735e, null, b.f23736e, null, false, 52, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$d */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0082\u0004\u0018\u00002\u00020\u0001B3\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$d;", "", "", "colorAttrRes", "", "Lm5/k;", "points", "Le7/n;", "", "legend", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;ILjava/util/Collection;Le7/n;)V", "a", "I", "()I", "b", "Ljava/util/Collection;", "c", "()Ljava/util/Collection;", "Le7/n;", "()Le7/n;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6448d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int colorAttrRes;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Collection<Points4> points;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Tuples<String, String> legend;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ DomainStatisticsFragment f23740d;

        public C6448d(@AttrRes DomainStatisticsFragment domainStatisticsFragment, int i10, Collection<Points4> points, Tuples<String, String> legend) {
            Intrinsics3.m34267g(points, "points");
            Intrinsics3.m34267g(legend, "legend");
            this.f23740d = domainStatisticsFragment;
            this.colorAttrRes = i10;
            this.points = points;
            this.legend = legend;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getColorAttrRes() {
            return this.colorAttrRes;
        }

        /* JADX INFO: renamed from: b */
        public final Tuples<String, String> m22695b() {
            return this.legend;
        }

        /* JADX INFO: renamed from: c */
        public final Collection<Points4> m22696c() {
            return this.points;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$e */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0003R\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0004\u001a\u00060\u0003R\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$e;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$d;", "chartConfiguration", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$d;)V", "g", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6449e extends AbstractC1350S<C6449e> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final C6448d chartConfiguration;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ DomainStatisticsFragment f23742h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$e$a */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C6448d f23743e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lw4/b;", "", "Lm5/k;", "Le7/E;", "a", "(Lw4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11495a extends Lambda implements Function1<ChartPackager<Long, Long, Points4>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C6448d f23744e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f23745i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$e$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lw4/a;", "", "Lm5/k;", "Le7/E;", "a", "(Lw4/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11496a extends Lambda implements Function1<ChartHandler<Long, Long, Points4>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ View f23746e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ C6448d f23747i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11496a(View view, C6448d c6448d) {
                        super(1);
                        this.f23746e = view;
                        this.f23747i = c6448d;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22700a(ChartHandler<Long, Long, Points4> data) {
                        Intrinsics3.m34267g(data, "$this$data");
                        Context context = ((ChartView) this.f23746e).getContext();
                        Intrinsics3.m34266f(context, "getContext(...)");
                        data.m39531g(Integer.valueOf(ColorExtensions.m40365a(context, this.f23747i.getColorAttrRes())));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ChartHandler<Long, Long, Points4> chartHandler) {
                        m22700a(chartHandler);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$e$a$a$b */
                /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lw4/g;", "Le7/E;", "a", "(Lw4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<LegendHandler2, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ C6448d f23748e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(C6448d c6448d) {
                        super(1);
                        this.f23748e = c6448d;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22701a(LegendHandler2 legend) {
                        Intrinsics3.m34267g(legend, "$this$legend");
                        legend.m39562j(this.f23748e.m22695b().m27666c());
                        legend.m39561i(this.f23748e.m22695b().m27667d());
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LegendHandler2 legendHandler2) {
                        m22701a(legendHandler2);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11495a(C6448d c6448d, View view) {
                    super(1);
                    this.f23744e = c6448d;
                    this.f23745i = view;
                }

                /* JADX INFO: renamed from: a */
                public final void m22699a(ChartPackager<Long, Long, Points4> chart) {
                    Intrinsics3.m34267g(chart, "$this$chart");
                    chart.m39532a(this.f23744e.m22696c(), new C11496a(this.f23745i, this.f23744e));
                    chart.m39534c(new b(this.f23744e));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ChartPackager<Long, Long, Points4> chartPackager) {
                    m22699a(chartPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C6448d c6448d) {
                super(3);
                this.f23743e = c6448d;
            }

            /* JADX INFO: renamed from: a */
            public final void m22698a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                ChartPackager2.m39537b((ChartView) view, null, new C11495a(this.f23743e, view), 2, null);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22698a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$e$b */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$e;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6449e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23749e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6449e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$e$c */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$e;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6449e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C6448d f23750e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C6448d c6448d) {
                super(1);
                this.f23750e = c6448d;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6449e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f23750e, it.chartConfiguration));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6449e(DomainStatisticsFragment domainStatisticsFragment, C6448d chartConfiguration) {
            super(C7991g.f28361j3, new a(chartConfiguration), null, b.f23749e, new c(chartConfiguration), false, 36, null);
            Intrinsics3.m34267g(chartConfiguration, "chartConfiguration");
            this.f23742h = domainStatisticsFragment;
            this.chartConfiguration = chartConfiguration;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$g */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$g;", "Lr2/b;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "LV2/j$b;", "bundleForDataUsage", "LV2/j$c;", "bundleForDataUsageCharts", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "LC5/a;", "", "openedHolder", "LC5/b;", "LF2/g;", "selectedHolder", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;LV2/j$b;LV2/j$c;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V", "g", "LV2/j$b;", IntegerTokenConverter.CONVERTER_KEY, "()LV2/j$b;", "h", "LV2/j$c;", "j", "()LV2/j$c;", "Lcom/adguard/android/storage/DatePeriod;", "l", "()Lcom/adguard/android/storage/DatePeriod;", "LC5/a;", "k", "()LC5/a;", "LC5/b;", "m", "()LC5/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6451g extends C10057b<C6451g> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final DomainStatisticsViewModel.BundleForDataUsage bundleForDataUsage;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final DomainStatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final DatePeriod selectedDatePeriod;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final OptionalHolder<SelectedItem3> selectedHolder;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ DomainStatisticsFragment f23756l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$g$a */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/android/ui/view/ConstructTTTS;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/android/ui/view/ConstructTTTS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructTTTS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DomainStatisticsViewModel.BundleForDataUsageCharts f23757e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DatePeriod f23758i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DomainStatisticsFragment f23759j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ DomainStatisticsViewModel.BundleForDataUsage f23760k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Holder<Boolean> f23761l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f23762m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DomainStatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts, DatePeriod datePeriod, DomainStatisticsFragment domainStatisticsFragment, DomainStatisticsViewModel.BundleForDataUsage bundleForDataUsage, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(3);
                this.f23757e = bundleForDataUsageCharts;
                this.f23758i = datePeriod;
                this.f23759j = domainStatisticsFragment;
                this.f23760k = bundleForDataUsage;
                this.f23761l = holder;
                this.f23762m = optionalHolder;
            }

            /* JADX INFO: renamed from: a */
            public final void m22709a(UniversalViewHolder.a aVar, ConstructTTTS view, RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                Tuples<String, String> tuplesM34911b = LongRangeExtensions.m34911b(this.f23757e.getRange(), this.f23758i, this.f23759j.m22679K());
                Map mapM28281k = Maps2.m28281k(Tuples3.m27680a(SelectedItem3.Start, new C6448d(this.f23759j, C7986b.f27267A, this.f23757e.m12376c(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.Middle, new C6448d(this.f23759j, C7986b.f27270D, this.f23757e.m12377d(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.End, new C6448d(this.f23759j, C7986b.f27305z, this.f23757e.m12375b(), tuplesM34911b)));
                Tuple2 tuple2M40422b = DataConverter.m40422b(new InformationQuantityConverter(), this.f23760k.getSaved(), 0, 2, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setStartTitle(TupleDoubleDataUnitExtensions.m28757a(tuple2M40422b, context));
                String string = view.getContext().getString(C7996l.f30718zA);
                Intrinsics3.m34266f(string, "getString(...)");
                view.setStartSummary(string);
                Tuple2 tuple2M40422b2 = DataConverter.m40422b(new InformationQuantityConverter(), this.f23760k.getSent(), 0, 2, null);
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                view.setMiddleTitle(TupleDoubleDataUnitExtensions.m28757a(tuple2M40422b2, context2));
                String string2 = view.getContext().getString(C7996l.f28546AA);
                Intrinsics3.m34266f(string2, "getString(...)");
                view.setMiddleSummary(string2);
                Tuple2 tuple2M40422b3 = DataConverter.m40422b(new InformationQuantityConverter(), this.f23760k.getReceived(), 0, 2, null);
                Context context3 = view.getContext();
                Intrinsics3.m34266f(context3, "getContext(...)");
                view.setEndTitle(TupleDoubleDataUnitExtensions.m28757a(tuple2M40422b3, context3));
                String string3 = view.getContext().getString(C7996l.f30675yA);
                Intrinsics3.m34266f(string3, "getString(...)");
                view.setEndSummary(string3);
                this.f23759j.m22680M(view, mapM28281k, this.f23761l, this.f23762m, assistant, aVar);
                view.m23453A(this.f23760k.getSaved(), this.f23760k.getSent(), this.f23760k.getReceived());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructTTTS constructTTTS, RecyclerAdapter.b bVar) {
                m22709a(aVar, constructTTTS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$g$b */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$g;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6451g, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23763e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6451g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$g$c */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$g;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6451g, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DomainStatisticsViewModel.BundleForDataUsage f23764e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DomainStatisticsViewModel.BundleForDataUsageCharts f23765i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DatePeriod f23766j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Holder<Boolean> f23767k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f23768l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(DomainStatisticsViewModel.BundleForDataUsage bundleForDataUsage, DomainStatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts, DatePeriod datePeriod, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(1);
                this.f23764e = bundleForDataUsage;
                this.f23765i = bundleForDataUsageCharts;
                this.f23766j = datePeriod;
                this.f23767k = holder;
                this.f23768l = optionalHolder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6451g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f23764e.getSaved() == it.getBundleForDataUsage().getSaved() && this.f23764e.getReceived() == it.getBundleForDataUsage().getReceived() && this.f23764e.getSent() == it.getBundleForDataUsage().getSent() && Intrinsics3.m34262b(this.f23765i, it.getBundleForDataUsageCharts()) && this.f23766j == it.getSelectedDatePeriod() && this.f23767k.m1361a().booleanValue() == it.m22706k().m1361a().booleanValue() && this.f23768l.m1363a() == it.m22708m().m1363a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6451g(DomainStatisticsFragment domainStatisticsFragment, DomainStatisticsViewModel.BundleForDataUsage bundleForDataUsage, DomainStatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts, DatePeriod selectedDatePeriod, Holder<Boolean> openedHolder, OptionalHolder<SelectedItem3> selectedHolder) {
            super(C7991g.f28368k3, new a(bundleForDataUsageCharts, selectedDatePeriod, domainStatisticsFragment, bundleForDataUsage, openedHolder, selectedHolder), null, b.f23763e, new c(bundleForDataUsage, bundleForDataUsageCharts, selectedDatePeriod, openedHolder, selectedHolder), 4, null);
            Intrinsics3.m34267g(bundleForDataUsage, "bundleForDataUsage");
            Intrinsics3.m34267g(bundleForDataUsageCharts, "bundleForDataUsageCharts");
            Intrinsics3.m34267g(selectedDatePeriod, "selectedDatePeriod");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            Intrinsics3.m34267g(selectedHolder, "selectedHolder");
            this.f23756l = domainStatisticsFragment;
            this.bundleForDataUsage = bundleForDataUsage;
            this.bundleForDataUsageCharts = bundleForDataUsageCharts;
            this.selectedDatePeriod = selectedDatePeriod;
            this.openedHolder = openedHolder;
            this.selectedHolder = selectedHolder;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final DomainStatisticsViewModel.BundleForDataUsage getBundleForDataUsage() {
            return this.bundleForDataUsage;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final DomainStatisticsViewModel.BundleForDataUsageCharts getBundleForDataUsageCharts() {
            return this.bundleForDataUsageCharts;
        }

        /* JADX INFO: renamed from: k */
        public final Holder<Boolean> m22706k() {
            return this.openedHolder;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final DatePeriod getSelectedDatePeriod() {
            return this.selectedDatePeriod;
        }

        /* JADX INFO: renamed from: m */
        public final OptionalHolder<SelectedItem3> m22708m() {
            return this.selectedHolder;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$h */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$h;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "", "companyName", "domain", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6452h extends AbstractC1350S<C6452h> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ DomainStatisticsFragment f23769g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$h$a */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DatePeriod f23770e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DomainStatisticsFragment f23771i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23772j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f23773k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DatePeriod datePeriod, DomainStatisticsFragment domainStatisticsFragment, String str, String str2) {
                super(3);
                this.f23770e = datePeriod;
                this.f23771i = domainStatisticsFragment;
                this.f23772j = str;
                this.f23773k = str2;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22713c(DomainStatisticsFragment this$0, DatePeriod datePeriod, String companyName, String domain, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(datePeriod, "$datePeriod");
                Intrinsics3.m34267g(companyName, "$companyName");
                Intrinsics3.m34267g(domain, "$domain");
                Intrinsics3.m34264d(view);
                this$0.m22686O(datePeriod, companyName, domain, view);
            }

            /* JADX INFO: renamed from: b */
            public final void m22714b(UniversalViewHolder.a bind, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(bind, "$this$bind");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) bind.m8778b(C7990f.f27635G8);
                if (textView == null) {
                    return;
                }
                DatePeriod datePeriod = this.f23770e;
                Context context = textView.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                textView.setText(DatePeriodExtensions.m28733a(datePeriod, context));
                final DomainStatisticsFragment domainStatisticsFragment = this.f23771i;
                final DatePeriod datePeriod2 = this.f23770e;
                final String str = this.f23772j;
                final String str2 = this.f23773k;
                textView.setOnClickListener(new View.OnClickListener() { // from class: l2.H
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DomainStatisticsFragment.C6452h.a.m22713c(domainStatisticsFragment, datePeriod2, str, str2, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22714b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$h$b */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$h;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$h;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6452h, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23774e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6452h it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6452h(DomainStatisticsFragment domainStatisticsFragment, DatePeriod datePeriod, String companyName, String domain) {
            super(C7991g.f28382m3, new a(datePeriod, domainStatisticsFragment, companyName, domain), null, b.f23774e, null, false, 52, null);
            Intrinsics3.m34267g(datePeriod, "datePeriod");
            Intrinsics3.m34267g(companyName, "companyName");
            Intrinsics3.m34267g(domain, "domain");
            this.f23769g = domainStatisticsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$i */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$i;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "", "domain", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6453i extends C1384v<C6453i> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ DomainStatisticsFragment f23775g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$i$a */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DomainStatisticsFragment f23776e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f23777i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DomainStatisticsFragment domainStatisticsFragment, String str) {
                super(3);
                this.f23776e = domainStatisticsFragment;
                this.f23777i = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m22717c(DomainStatisticsFragment this$0, String domain, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(domain, "$domain");
                int i10 = C7990f.f27576B4;
                Bundle bundle = new Bundle();
                bundle.putString("search query", domain);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m22718b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37260a(view, C7989e.f27369L1, false, 2, null);
                view.setMiddleTitle(C7996l.f29141OA);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final DomainStatisticsFragment domainStatisticsFragment = this.f23776e;
                final String str = this.f23777i;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.I
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DomainStatisticsFragment.C6453i.a.m22717c(domainStatisticsFragment, str, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m22718b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$i$b */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$i;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6453i, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23778e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6453i it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6453i(DomainStatisticsFragment domainStatisticsFragment, String domain) {
            super(new a(domainStatisticsFragment, domain), null, b.f23778e, null, false, 26, null);
            Intrinsics3.m34267g(domain, "domain");
            this.f23775g = domainStatisticsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$j */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$j;", "Lr2/b;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "LV2/j$d;", "bundleForRequests", "LV2/j$e;", "bundleForRequestsCharts", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "LC5/a;", "", "openedHolder", "LC5/b;", "LF2/g;", "selectedHolder", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;LV2/j$d;LV2/j$e;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V", "g", "LV2/j$d;", IntegerTokenConverter.CONVERTER_KEY, "()LV2/j$d;", "h", "LV2/j$e;", "j", "()LV2/j$e;", "Lcom/adguard/android/storage/DatePeriod;", "l", "()Lcom/adguard/android/storage/DatePeriod;", "LC5/a;", "k", "()LC5/a;", "LC5/b;", "m", "()LC5/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6454j extends C10057b<C6454j> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final DomainStatisticsViewModel.BundleForRequests bundleForRequests;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final DomainStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final DatePeriod selectedDatePeriod;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final OptionalHolder<SelectedItem3> selectedHolder;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ DomainStatisticsFragment f23784l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$j$a */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/android/ui/view/ConstructTTTS;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/android/ui/view/ConstructTTTS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructTTTS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DomainStatisticsViewModel.BundleForRequestsCharts f23785e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DatePeriod f23786i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DomainStatisticsFragment f23787j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ DomainStatisticsViewModel.BundleForRequests f23788k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Holder<Boolean> f23789l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f23790m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DomainStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts, DatePeriod datePeriod, DomainStatisticsFragment domainStatisticsFragment, DomainStatisticsViewModel.BundleForRequests bundleForRequests, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(3);
                this.f23785e = bundleForRequestsCharts;
                this.f23786i = datePeriod;
                this.f23787j = domainStatisticsFragment;
                this.f23788k = bundleForRequests;
                this.f23789l = holder;
                this.f23790m = optionalHolder;
            }

            /* JADX INFO: renamed from: a */
            public final void m22725a(UniversalViewHolder.a aVar, ConstructTTTS view, RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                Tuples<String, String> tuplesM34911b = LongRangeExtensions.m34911b(this.f23785e.getRange(), this.f23786i, this.f23787j.m22679K());
                Map mapM28281k = Maps2.m28281k(Tuples3.m27680a(SelectedItem3.Start, new C6448d(this.f23787j, C7986b.f27304y, this.f23785e.m12384a(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.Middle, new C6448d(this.f23787j, C7986b.f27302w, this.f23785e.m12385b(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.End, new C6448d(this.f23787j, C7986b.f27305z, this.f23785e.m12387d(), tuplesM34911b)));
                DataConverters dataConverters = DataConverters.f12628a;
                Tuple2 tuple2M40422b = DataConverter.m40422b(DataConverters.m13956b(dataConverters, this.f23787j.m22679K(), null, 2, null), this.f23788k.getBlockedAds(), 0, 2, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setStartTitle(TupleDoubleDataUnitExtensions.m28758b(tuple2M40422b, context));
                String string = view.getContext().getString(C7996l.f29183PA);
                Intrinsics3.m34266f(string, "getString(...)");
                view.setStartSummary(string);
                Tuple2 tuple2M40422b2 = DataConverter.m40422b(DataConverters.m13956b(dataConverters, this.f23787j.m22679K(), null, 2, null), this.f23788k.getBlockedTrackers(), 0, 2, null);
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                view.setMiddleTitle(TupleDoubleDataUnitExtensions.m28758b(tuple2M40422b2, context2));
                String string2 = view.getContext().getString(C7996l.f29267RA);
                Intrinsics3.m34266f(string2, "getString(...)");
                view.setMiddleSummary(string2);
                Tuple2 tuple2M40422b3 = DataConverter.m40422b(DataConverters.m13956b(dataConverters, this.f23787j.m22679K(), null, 2, null), this.f23788k.getTotalRequests(), 0, 2, null);
                Context context3 = view.getContext();
                Intrinsics3.m34266f(context3, "getContext(...)");
                view.setEndTitle(TupleDoubleDataUnitExtensions.m28758b(tuple2M40422b3, context3));
                String string3 = view.getContext().getString(C7996l.f29225QA);
                Intrinsics3.m34266f(string3, "getString(...)");
                view.setEndSummary(string3);
                this.f23787j.m22680M(view, mapM28281k, this.f23789l, this.f23790m, assistant, aVar);
                view.m23453A(this.f23788k.getBlockedAds(), this.f23788k.getBlockedTrackers(), this.f23788k.getTotalRequests());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructTTTS constructTTTS, RecyclerAdapter.b bVar) {
                m22725a(aVar, constructTTTS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$j$b */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$j;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$j;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6454j, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23791e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6454j it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$j$c */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$j;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$j;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6454j, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DomainStatisticsViewModel.BundleForRequests f23792e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DomainStatisticsViewModel.BundleForRequestsCharts f23793i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DatePeriod f23794j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Holder<Boolean> f23795k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f23796l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(DomainStatisticsViewModel.BundleForRequests bundleForRequests, DomainStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts, DatePeriod datePeriod, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(1);
                this.f23792e = bundleForRequests;
                this.f23793i = bundleForRequestsCharts;
                this.f23794j = datePeriod;
                this.f23795k = holder;
                this.f23796l = optionalHolder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6454j it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f23792e.getBlockedAds() == it.getBundleForRequests().getBlockedAds() && this.f23792e.getBlockedTrackers() == it.getBundleForRequests().getBlockedTrackers() && this.f23792e.getTotalRequests() == it.getBundleForRequests().getTotalRequests() && Intrinsics3.m34262b(this.f23793i, it.getBundleForRequestsCharts()) && this.f23794j == it.getSelectedDatePeriod() && this.f23795k.m1361a().booleanValue() == it.m22722k().m1361a().booleanValue() && this.f23796l.m1363a() == it.m22724m().m1363a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6454j(DomainStatisticsFragment domainStatisticsFragment, DomainStatisticsViewModel.BundleForRequests bundleForRequests, DomainStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts, DatePeriod selectedDatePeriod, Holder<Boolean> openedHolder, OptionalHolder<SelectedItem3> selectedHolder) {
            super(C7991g.f28375l3, new a(bundleForRequestsCharts, selectedDatePeriod, domainStatisticsFragment, bundleForRequests, openedHolder, selectedHolder), null, b.f23791e, new c(bundleForRequests, bundleForRequestsCharts, selectedDatePeriod, openedHolder, selectedHolder), 4, null);
            Intrinsics3.m34267g(bundleForRequests, "bundleForRequests");
            Intrinsics3.m34267g(bundleForRequestsCharts, "bundleForRequestsCharts");
            Intrinsics3.m34267g(selectedDatePeriod, "selectedDatePeriod");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            Intrinsics3.m34267g(selectedHolder, "selectedHolder");
            this.f23784l = domainStatisticsFragment;
            this.bundleForRequests = bundleForRequests;
            this.bundleForRequestsCharts = bundleForRequestsCharts;
            this.selectedDatePeriod = selectedDatePeriod;
            this.openedHolder = openedHolder;
            this.selectedHolder = selectedHolder;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final DomainStatisticsViewModel.BundleForRequests getBundleForRequests() {
            return this.bundleForRequests;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final DomainStatisticsViewModel.BundleForRequestsCharts getBundleForRequestsCharts() {
            return this.bundleForRequestsCharts;
        }

        /* JADX INFO: renamed from: k */
        public final Holder<Boolean> m22722k() {
            return this.openedHolder;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final DatePeriod getSelectedDatePeriod() {
            return this.selectedDatePeriod;
        }

        /* JADX INFO: renamed from: m */
        public final OptionalHolder<SelectedItem3> m22724m() {
            return this.selectedHolder;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$k */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$k;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6455k extends C1384v<C6455k> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$k$a */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DomainStatisticsFragment f23798e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DomainStatisticsFragment domainStatisticsFragment) {
                super(3);
                this.f23798e = domainStatisticsFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22729c(DomainStatisticsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                NavigationFragment.m14040p(this$0, C7990f.f28117y4, null, 2, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m22730b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f28968K5);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final DomainStatisticsFragment domainStatisticsFragment = this.f23798e;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.J
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DomainStatisticsFragment.C6455k.a.m22729c(domainStatisticsFragment, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m22730b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$k$b */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$k;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$k;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6455k, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23799e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6455k it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6455k() {
            super(new a(DomainStatisticsFragment.this), null, b.f23799e, null, false, 26, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$l */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$l;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "", "companyName", "domain", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;Ljava/lang/String;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6456l extends C1384v<C6456l> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ DomainStatisticsFragment f23800g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$l$a */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DomainStatisticsFragment f23801e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f23802i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23803j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DomainStatisticsFragment domainStatisticsFragment, String str, String str2) {
                super(3);
                this.f23801e = domainStatisticsFragment;
                this.f23802i = str;
                this.f23803j = str2;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22733c(DomainStatisticsFragment this$0, String companyName, String domain, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(companyName, "$companyName");
                Intrinsics3.m34267g(domain, "$domain");
                int i10 = C7990f.f28128z4;
                Bundle bundle = new Bundle();
                bundle.putString("company name", companyName);
                bundle.putString("domain", domain);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m22734b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f29010L5);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final DomainStatisticsFragment domainStatisticsFragment = this.f23801e;
                final String str = this.f23802i;
                final String str2 = this.f23803j;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.K
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DomainStatisticsFragment.C6456l.a.m22733c(domainStatisticsFragment, str, str2, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m22734b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$l$b */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$l;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$l;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6456l, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23804e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6456l it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6456l(DomainStatisticsFragment domainStatisticsFragment, String companyName, String domain) {
            super(new a(domainStatisticsFragment, companyName, domain), null, b.f23804e, null, false, 26, null);
            Intrinsics3.m34267g(companyName, "companyName");
            Intrinsics3.m34267g(domain, "domain");
            this.f23800g = domainStatisticsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$m */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0012\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$m;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "", "companyName", "domain", "subdomain", "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJ)V", "g", "Ljava/lang/String;", "getCompanyName", "()Ljava/lang/String;", "h", "getDomain", IntegerTokenConverter.CONVERTER_KEY, "k", "j", "J", "()J", "l", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6457m extends C1384v<C6457m> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String companyName;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String domain;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String subdomain;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final long blockedAds;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final long blockedTrackers;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final long totalRequests;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ DomainStatisticsFragment f23811m;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$m$a */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DomainStatisticsFragment f23812e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f23813i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23814j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ long f23815k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ long f23816l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ long f23817m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ String f23818n;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$m$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "iconDrawable", "Le7/E;", "a", "(Landroid/graphics/drawable/Drawable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11497a extends Lambda implements Function1<Drawable, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ WeakReference<ConstructITI> f23819e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11497a(WeakReference<ConstructITI> weakReference) {
                    super(1);
                    this.f23819e = weakReference;
                }

                /* JADX INFO: renamed from: a */
                public final void m22743a(Drawable drawable) {
                    ConstructITI constructITI = this.f23819e.get();
                    if (constructITI != null) {
                        StartImage.a.m37261b(constructITI, drawable, false, 2, null);
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
                    m22743a(drawable);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DomainStatisticsFragment domainStatisticsFragment, String str, String str2, long j10, long j11, long j12, String str3) {
                super(3);
                this.f23812e = domainStatisticsFragment;
                this.f23813i = str;
                this.f23814j = str2;
                this.f23815k = j10;
                this.f23816l = j11;
                this.f23817m = j12;
                this.f23818n = str3;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22741c(DomainStatisticsFragment this$0, String subdomain, String domain, String companyName, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(subdomain, "$subdomain");
                Intrinsics3.m34267g(domain, "$domain");
                Intrinsics3.m34267g(companyName, "$companyName");
                int i10 = C7990f.f27587C4;
                Bundle bundle = new Bundle();
                bundle.putString("subdomain", subdomain);
                bundle.putString("domain", domain);
                bundle.putString("company name", companyName);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m22742b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                this.f23812e.m22685L().m12353i(this.f23813i, this.f23814j, new C11497a(new WeakReference(view)));
                view.setMiddleTitle(this.f23814j);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setMiddleSummary(RequestsStatsSummaryExtensions.m34925a(context, this.f23812e.m22679K(), this.f23815k, this.f23816l, this.f23817m));
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final DomainStatisticsFragment domainStatisticsFragment = this.f23812e;
                final String str = this.f23814j;
                final String str2 = this.f23818n;
                final String str3 = this.f23813i;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.L
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DomainStatisticsFragment.C6457m.a.m22741c(domainStatisticsFragment, str, str2, str3, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m22742b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$m$b */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$m;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$m;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6457m, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f23820e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(1);
                this.f23820e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6457m it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f23820e, it.getSubdomain()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$m$c */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$m;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$m;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6457m, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ long f23821e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ long f23822i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ long f23823j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(long j10, long j11, long j12) {
                super(1);
                this.f23821e = j10;
                this.f23822i = j11;
                this.f23823j = j12;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6457m it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f23821e == it.getBlockedAds() && this.f23822i == it.getBlockedTrackers() && this.f23823j == it.getTotalRequests());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6457m(DomainStatisticsFragment domainStatisticsFragment, String companyName, String domain, String subdomain, long j10, long j11, long j12) {
            super(new a(domainStatisticsFragment, companyName, subdomain, j10, j11, j12, domain), null, new b(subdomain), new c(j10, j11, j12), false, 18, null);
            Intrinsics3.m34267g(companyName, "companyName");
            Intrinsics3.m34267g(domain, "domain");
            Intrinsics3.m34267g(subdomain, "subdomain");
            this.f23811m = domainStatisticsFragment;
            this.companyName = companyName;
            this.domain = domain;
            this.subdomain = subdomain;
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
        public final String getSubdomain() {
            return this.subdomain;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final long getTotalRequests() {
            return this.totalRequests;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$n */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$n;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6458n extends AbstractC1350S<C6458n> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$n$a */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f23825e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m22746a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(C7996l.f29052M5);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22746a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$n$b */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$n;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$n;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6458n, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23826e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6458n it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6458n() {
            super(C7991g.f28389n3, a.f23825e, null, b.f23826e, null, false, 52, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$o */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$o;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6459o extends AbstractC1350S<C6459o> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$o$a */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f23828e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m22748a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(C7996l.f29094N5);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22748a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$o$b */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$o;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$o;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6459o, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23829e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6459o it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6459o() {
            super(C7991g.f28396o3, a.f23828e, null, b.f23829e, null, false, 52, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$p */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$p;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "", "domain", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6460p extends AbstractC1350S<C6460p> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ DomainStatisticsFragment f23830g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$p$a */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f23831e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DomainStatisticsFragment f23832i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$p$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "iconDrawable", "Le7/E;", "a", "(Landroid/graphics/drawable/Drawable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11498a extends Lambda implements Function1<Drawable, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ WeakReference<ImageView> f23833e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11498a(WeakReference<ImageView> weakReference) {
                    super(1);
                    this.f23833e = weakReference;
                }

                /* JADX INFO: renamed from: a */
                public final void m22753a(Drawable drawable) {
                    ImageView imageView = this.f23833e.get();
                    if (imageView != null) {
                        imageView.setImageDrawable(drawable);
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
                    m22753a(drawable);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, DomainStatisticsFragment domainStatisticsFragment) {
                super(3);
                this.f23831e = str;
                this.f23832i = domainStatisticsFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22751c(DomainStatisticsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                FragmentExtensions.m23999h(this$0);
            }

            /* JADX INFO: renamed from: b */
            public final void m22752b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) aVar.m8778b(C7990f.f28133z9);
                if (textView != null) {
                    textView.setText(this.f23831e);
                }
                WeakReference weakReference = new WeakReference(aVar.m8778b(C7990f.f27929h3));
                String str = this.f23832i.company;
                if (str != null) {
                    DomainStatisticsFragment domainStatisticsFragment = this.f23832i;
                    domainStatisticsFragment.m22685L().m12353i(str, this.f23831e, new C11498a(weakReference));
                }
                View viewM8778b = aVar.m8778b(C7990f.f27993n1);
                if (viewM8778b != null) {
                    final DomainStatisticsFragment domainStatisticsFragment2 = this.f23832i;
                    viewM8778b.setOnClickListener(new View.OnClickListener() { // from class: l2.M
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            DomainStatisticsFragment.C6460p.a.m22751c(domainStatisticsFragment2, view2);
                        }
                    });
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22752b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$p$b */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$p;", "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$p;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6460p, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23834e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6460p it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6460p(DomainStatisticsFragment domainStatisticsFragment, String domain) {
            super(C7991g.f28403p3, new a(domain, domainStatisticsFragment), null, b.f23834e, null, false, 52, null);
            Intrinsics3.m34267g(domain, "domain");
            this.f23830g = domainStatisticsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$q */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LV2/j$f;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6461q extends Lambda implements Function1<OptionalHolder<DomainStatisticsViewModel.f>, Unit> {
        public C6461q() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m22755a(OptionalHolder<DomainStatisticsViewModel.f> it) {
            AnimationView animationView;
            RecyclerView recyclerView;
            Intrinsics3.m34267g(it, "it");
            RecyclerAssistant recyclerAssistant = DomainStatisticsFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            DomainStatisticsFragment domainStatisticsFragment = DomainStatisticsFragment.this;
            domainStatisticsFragment.recyclerAssistant = domainStatisticsFragment.m22681N(it);
            Animation animation = Animation.f32811a;
            AnimationView animationView2 = DomainStatisticsFragment.this.progress;
            if (animationView2 == null) {
                Intrinsics3.m34284x("progress");
                animationView = null;
            } else {
                animationView = animationView2;
            }
            RecyclerView recyclerView2 = DomainStatisticsFragment.this.recycler;
            if (recyclerView2 == null) {
                Intrinsics3.m34284x("recycler");
                recyclerView = null;
            } else {
                recyclerView = recyclerView2;
            }
            Animation.m29563p(animation, animationView, recyclerView, null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<DomainStatisticsViewModel.f> optionalHolder) {
            m22755a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$r */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6462r implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f23836a;

        public C6462r(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f23836a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f23836a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f23836a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$s */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LF2/g;", "item", "Le7/E;", "a", "(LF2/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6463s extends Lambda implements Function1<SelectedItem3, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<SelectedItem3> f23837e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Holder<Boolean> f23838i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerAdapter.b f23839j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ UniversalViewHolder.a f23840k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Map<SelectedItem3, C6448d> f23841l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ DomainStatisticsFragment f23842m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6463s(OptionalHolder<SelectedItem3> optionalHolder, Holder<Boolean> holder, RecyclerAdapter.b bVar, UniversalViewHolder.a aVar, Map<SelectedItem3, C6448d> map, DomainStatisticsFragment domainStatisticsFragment) {
            super(1);
            this.f23837e = optionalHolder;
            this.f23838i = holder;
            this.f23839j = bVar;
            this.f23840k = aVar;
            this.f23841l = map;
            this.f23842m = domainStatisticsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m22756a(SelectedItem3 selectedItem3) {
            C6448d c6448d;
            this.f23837e.m1367e(selectedItem3);
            if (selectedItem3 == null && this.f23838i.m1361a().booleanValue()) {
                this.f23838i.m1362b(Boolean.FALSE);
                this.f23839j.m8641n(this.f23840k);
                return;
            }
            if (selectedItem3 == null || this.f23838i.m1361a().booleanValue()) {
                if (selectedItem3 == null || (c6448d = this.f23841l.get(selectedItem3)) == null) {
                    return;
                }
                this.f23839j.m8643p(this.f23840k, new C6449e(this.f23842m, c6448d));
                return;
            }
            C6448d c6448d2 = this.f23841l.get(selectedItem3);
            if (c6448d2 == null) {
                return;
            }
            this.f23838i.m1362b(Boolean.TRUE);
            this.f23839j.m8632e(this.f23840k, new C6449e(this.f23842m, c6448d2));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SelectedItem3 selectedItem3) {
            m22756a(selectedItem3);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6464t extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DomainStatisticsViewModel.f> f23843e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DomainStatisticsFragment f23844i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$a */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<DomainStatisticsViewModel.f> f23845e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DomainStatisticsFragment f23846i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<DomainStatisticsViewModel.f> optionalHolder, DomainStatisticsFragment domainStatisticsFragment) {
                super(1);
                this.f23845e = optionalHolder;
                this.f23846i = domainStatisticsFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                a aVar;
                Intrinsics3.m34267g(entities, "$this$entities");
                DomainStatisticsViewModel.f fVarM1363a = this.f23845e.m1363a();
                if (fVarM1363a == null) {
                    return;
                }
                entities.add(new C6460p(this.f23846i, fVarM1363a.getDomain()));
                entities.add(new C6452h(this.f23846i, fVarM1363a.getDatePeriod(), fVarM1363a.getCompanyName(), fVarM1363a.getDomain()));
                DomainStatisticsFragment domainStatisticsFragment = this.f23846i;
                DomainStatisticsViewModel.BundleForRequests bundleForRequests = fVarM1363a.getBundleForRequests();
                DomainStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts = fVarM1363a.getBundleForRequestsCharts();
                DatePeriod datePeriod = fVarM1363a.getDatePeriod();
                Boolean bool = Boolean.FALSE;
                entities.add(new C6454j(domainStatisticsFragment, bundleForRequests, bundleForRequestsCharts, datePeriod, new Holder(bool), new OptionalHolder(null, 1, null)));
                entities.add(new C6451g(this.f23846i, fVarM1363a.getBundleForDataUsage(), fVarM1363a.getBundleForDataUsageCharts(), fVarM1363a.getDatePeriod(), new Holder(bool), new OptionalHolder(null, 1, null)));
                entities.add(new C6453i(this.f23846i, fVarM1363a.getDomain()));
                entities.add(this.f23846i.new C6459o());
                List list = (List) CollectionExtensions.m39815b(fVarM1363a.m12398k());
                if (list != null) {
                    DomainStatisticsFragment domainStatisticsFragment2 = this.f23846i;
                    ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                    for (Iterator it = list.iterator(); it.hasNext(); it = it) {
                        DomainRequestsStatisticsData domainRequestsStatisticsData = (DomainRequestsStatisticsData) it.next();
                        ArrayList arrayList2 = arrayList;
                        arrayList2.add(new C6457m(domainStatisticsFragment2, fVarM1363a.getCompanyName(), fVarM1363a.getDomain(), domainRequestsStatisticsData.getDomain(), domainRequestsStatisticsData.getBlockedAds(), domainRequestsStatisticsData.getBlockedTrackers(), domainRequestsStatisticsData.getTotalRequests()));
                        arrayList = arrayList2;
                        domainStatisticsFragment2 = domainStatisticsFragment2;
                    }
                    DomainStatisticsFragment domainStatisticsFragment3 = domainStatisticsFragment2;
                    entities.addAll(arrayList);
                    if (fVarM1363a.getShowSeeAllSubdomains()) {
                        entities.add(new C6456l(domainStatisticsFragment3, fVarM1363a.getCompanyName(), fVarM1363a.getDomain()));
                    }
                    aVar = this;
                } else {
                    aVar = this;
                    entities.add(aVar.f23846i.new C6458n());
                }
                entities.add(aVar.f23846i.new C6447c());
                List list2 = (List) CollectionExtensions.m39815b(fVarM1363a.m12388a());
                if (list2 == null) {
                    entities.add(aVar.f23846i.new C6446b());
                    return;
                }
                DomainStatisticsFragment domainStatisticsFragment4 = aVar.f23846i;
                ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(list2, 10));
                for (Iterator it2 = list2.iterator(); it2.hasNext(); it2 = it2) {
                    AppStatisticsData appStatisticsData = (AppStatisticsData) it2.next();
                    arrayList3.add(new C6445a(domainStatisticsFragment4, appStatisticsData.getApp().getPackageName(), appStatisticsData.getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), appStatisticsData.getAds(), appStatisticsData.getTrackers(), appStatisticsData.getRequests()));
                }
                entities.addAll(arrayList3);
                if (fVarM1363a.getShowSeeAllApplications()) {
                    entities.add(domainStatisticsFragment4.new C6455k());
                }
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$b */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f23847e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t$b$a */
            /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "it", "", "a", "(LN4/S;I)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, Integer, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f23848e = new a();

                public a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final Boolean m22759a(AbstractC1350S<?> hideIf, int i10) {
                    Intrinsics3.m34267g(hideIf, "$this$hideIf");
                    boolean z9 = false;
                    if (!(hideIf instanceof C6457m) && !(hideIf instanceof C6445a) && !(hideIf instanceof C6451g)) {
                        z9 = true;
                    }
                    return Boolean.valueOf(z9);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Boolean mo40893invoke(AbstractC1350S<?> abstractC1350S, Integer num) {
                    return m22759a(abstractC1350S, num.intValue());
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m22758a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8578e(a.f23848e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m22758a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6464t(OptionalHolder<DomainStatisticsViewModel.f> optionalHolder, DomainStatisticsFragment domainStatisticsFragment) {
            super(1);
            this.f23843e = optionalHolder;
            this.f23844i = domainStatisticsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m22757a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f23843e, this.f23844i));
            linearRecycler.m8718q(b.f23847e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m22757a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$u */
    /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/storage/DatePeriod;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6465u extends Lambda implements Function1<SingleChoiceDialogPackager<DatePeriod>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DatePeriod f23849e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DomainStatisticsFragment f23850i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f23851j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f23852k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$u$a */
        /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/storage/DatePeriod;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<DatePeriod>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DatePeriod f23853e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DomainStatisticsFragment f23854i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23855j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f23856k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$u$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "constructRTI", "Lcom/adguard/android/storage/DatePeriod;", TypedValues.Cycle.S_WAVE_PERIOD, "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/storage/DatePeriod;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11499a extends Lambda implements Function2<ConstructRTI, DatePeriod, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11499a f23857e = new C11499a();

                public C11499a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m22762a(ConstructRTI constructRTI, DatePeriod period) {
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
                    m22762a(constructRTI, datePeriod);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$u$a$b */
            /* JADX INFO: compiled from: DomainStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/storage/DatePeriod;", "newPeriod", "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/storage/DatePeriod;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<DatePeriod, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DatePeriod f23858e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ DomainStatisticsFragment f23859i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f23860j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ String f23861k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(DatePeriod datePeriod, DomainStatisticsFragment domainStatisticsFragment, String str, String str2) {
                    super(2);
                    this.f23858e = datePeriod;
                    this.f23859i = domainStatisticsFragment;
                    this.f23860j = str;
                    this.f23861k = str2;
                }

                /* JADX INFO: renamed from: a */
                public final void m22763a(DatePeriod newPeriod, Dialog dialog) {
                    Intrinsics3.m34267g(newPeriod, "newPeriod");
                    Intrinsics3.m34267g(dialog, "dialog");
                    if (newPeriod == this.f23858e) {
                        return;
                    }
                    this.f23859i.m22685L().m12354j(newPeriod, this.f23860j, this.f23861k);
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(DatePeriod datePeriod, Dialog dialog) {
                    m22763a(datePeriod, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DatePeriod datePeriod, DomainStatisticsFragment domainStatisticsFragment, String str, String str2) {
                super(1);
                this.f23853e = datePeriod;
                this.f23854i = domainStatisticsFragment;
                this.f23855j = str;
                this.f23856k = str2;
            }

            /* JADX INFO: renamed from: a */
            public final void m22761a(Recycler3<DatePeriod> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(_Arrays.m28519y0(DatePeriod.values()));
                recycler.m1800e(this.f23853e);
                recycler.m1798c(C11499a.f23857e);
                recycler.m1799d(new b(this.f23853e, this.f23854i, this.f23855j, this.f23856k));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<DatePeriod> recycler3) {
                m22761a(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6465u(DatePeriod datePeriod, DomainStatisticsFragment domainStatisticsFragment, String str, String str2) {
            super(1);
            this.f23849e = datePeriod;
            this.f23850i = domainStatisticsFragment;
            this.f23851j = str;
            this.f23852k = str2;
        }

        /* JADX INFO: renamed from: a */
        public final void m22760a(SingleChoiceDialogPackager<DatePeriod> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f28718EA);
            singleChoiceDialog.m1281o().m1315g(C7996l.f28761FA);
            singleChoiceDialog.m1356A(new a(this.f23849e, this.f23850i, this.f23851j, this.f23852k));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<DatePeriod> singleChoiceDialogPackager) {
            m22760a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$v */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6466v extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23862e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6466v(String str) {
            super(0);
            this.f23862e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f23862e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$w */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6467w extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23863e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6467w(String str) {
            super(0);
            this.f23863e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f23863e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$x */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6468x extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23864e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6468x(String str) {
            super(0);
            this.f23864e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f23864e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$y */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6469y extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f23865e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6469y(Fragment fragment) {
            super(0);
            this.f23865e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f23865e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$z */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6470z extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f23866e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6470z(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f23866e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f23866e.invoke();
        }
    }

    public DomainStatisticsFragment() {
        C6468x c6468x = new C6468x(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6470z(new C6469y(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(DomainStatisticsViewModel.class), new C6443A(lazy5M27661a), new C6444B(null, lazy5M27661a), c6468x);
        DI di = DI.f41138a;
        this.iconCache = LazyJVM.m27662b(new C6466v(null));
        this.localization = LazyJVM.m27662b(new C6467w(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final MemCache<String, Icon> m22678J() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final Localization m22679K() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public final void m22680M(ConstructTTTS constructTTTS, Map<SelectedItem3, C6448d> map, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder, RecyclerAdapter.b bVar, UniversalViewHolder.a aVar) {
        constructTTTS.setItemSelectedQuietly(optionalHolder.m1363a());
        constructTTTS.setOnItemSelectedListener(new C6463s(optionalHolder, holder, bVar, aVar, map, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final RecyclerAssistant m22681N(OptionalHolder<DomainStatisticsViewModel.f> configurationHolder) {
        RecyclerView recyclerView = this.recycler;
        if (recyclerView == null) {
            Intrinsics3.m34284x("recycler");
            recyclerView = null;
        }
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6464t(configurationHolder, this), 2, null);
    }

    /* JADX INFO: renamed from: L */
    public final DomainStatisticsViewModel m22685L() {
        return (DomainStatisticsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: O */
    public final void m22686O(DatePeriod selectedDatePeriod, String companyName, String domain, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activity, "Select the date period on the 'Domain statistics' screen", null, sourceView, new C6465u(selectedDatePeriod, this, companyName, domain), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28175G0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.recyclerAssistant = null;
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        String string2;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("domain")) == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        this.domain = string;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("company name")) == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        this.company = string2;
        String str = this.domain;
        if (str == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        this.recycler = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(C7990f.f28109x7);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        this.progress = (AnimationView) viewFindViewById2;
        RealTimeLiveData<OptionalHolder<DomainStatisticsViewModel.f>> realTimeLiveDataM12351f = m22685L().m12351f();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM12351f.observe(viewLifecycleOwner, new C6462r(new C6461q()));
        m22685L().m12352h(string2, str);
    }
}
