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
import com.adguard.android.p298ui.fragment.statistics.SubdomainStatisticsFragment;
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
import p213V2.SubdomainStatisticsViewModel;
import p223W2.AppStatisticsData;
import p253Z2.DataConverters;
import p255Z4.NavigationFragment;
import p255Z4.NavigationTelemetryTrackingFragment;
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

/* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u0000 S2\u00020\u0001:\fTUVWXYZ[\\]3:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ_\u0010\u001a\u001a\u00020\u0019*\u00020\n2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u00060\rR\u00020\u00000\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\n\u0010\u0015\u001a\u00060\u0013R\u00020\u00142\n\u0010\u0018\u001a\u00060\u0016R\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0019H\u0016¢\u0006\u0004\b(\u0010\u0003J7\u00100\u001a\u00020\u00192\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020+2\u0006\u0010/\u001a\u00020\"H\u0002¢\u0006\u0004\b0\u00101R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R'\u0010=\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u000209088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00104\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u00104\u001a\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010LR\u0018\u0010O\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010LR\u0018\u0010R\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006^"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "LZ4/m;", "<init>", "()V", "LC5/b;", "LV2/n$f;", "configurationHolder", "LN4/Q;", "N", "(LC5/b;)LN4/Q;", "Lcom/adguard/android/ui/view/ConstructTTTS;", "", "LF2/g;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$d;", "itemsWithChartConfiguration", "LC5/a;", "", "openedHolder", "selectedHolder", "LN4/P$b;", "LN4/P;", "adapterAssistant", "LN4/e0$a;", "LN4/e0;", "viewHolderAssistant", "Le7/E;", "M", "(Lcom/adguard/android/ui/view/ConstructTTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "", "companyName", "domain", "subdomain", "sourceView", "O", "(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V", "LV2/n;", "k", "Le7/g;", "L", "()LV2/n;", "vm", "Lx5/n;", "LE5/b;", "l", "J", "()Lx5/n;", "iconCache", "LF5/f;", "m", "K", "()LF5/f;", "localization", "Landroidx/recyclerview/widget/RecyclerView;", "n", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "o", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "progress", "p", "Ljava/lang/String;", "q", "r", "company", "s", "LN4/Q;", "recyclerAssistant", "t", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SubdomainStatisticsFragment extends NavigationTelemetryTrackingFragment {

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
    public String subdomain;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public String company;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$a */
    /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$a;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "", "packageName", Action.NAME_ATTRIBUTE, "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V", "g", "Ljava/lang/String;", "getPackageName", "()Ljava/lang/String;", "h", "getName", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6582a extends C1384v<C6582a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SubdomainStatisticsFragment f24521i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$a$a */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SubdomainStatisticsFragment f24522e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f24523i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f24524j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ long f24525k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ long f24526l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ long f24527m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SubdomainStatisticsFragment subdomainStatisticsFragment, String str, String str2, long j10, long j11, long j12) {
                super(3);
                this.f24522e = subdomainStatisticsFragment;
                this.f24523i = str;
                this.f24524j = str2;
                this.f24525k = j10;
                this.f24526l = j11;
                this.f24527m = j12;
            }

            /* JADX INFO: renamed from: c */
            public static final void m23282c(SubdomainStatisticsFragment this$0, String packageName, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(packageName, "$packageName");
                int i10 = C7990f.f28074u5;
                Bundle bundle = new Bundle();
                bundle.putString("package_name", packageName);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m23283b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                Icon icon = (Icon) this.f24522e.m23272J().m39907i(this.f24523i);
                StartImage.a.m37261b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                view.setMiddleTitle(this.f24524j);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setMiddleSummary(RequestsStatsSummaryExtensions.m34925a(context, this.f24522e.m23273K(), this.f24525k, this.f24526l, this.f24527m));
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final SubdomainStatisticsFragment subdomainStatisticsFragment = this.f24522e;
                final String str = this.f24523i;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.H0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        SubdomainStatisticsFragment.C6582a.a.m23282c(subdomainStatisticsFragment, str, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m23283b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6582a(SubdomainStatisticsFragment subdomainStatisticsFragment, String packageName, String name, long j10, long j11, long j12) {
            super(new a(subdomainStatisticsFragment, packageName, name, j10, j11, j12), null, null, null, false, 30, null);
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(name, "name");
            this.f24521i = subdomainStatisticsFragment;
            this.packageName = packageName;
            this.name = name;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$b */
    /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$b;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6583b extends AbstractC1350S<C6583b> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$b$a */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f24529e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m23284a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(C7996l.f30117lB);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m23284a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$b$b */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$b;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6583b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24530e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6583b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6583b() {
            super(C7991g.f28173F4, a.f24529e, null, b.f24530e, null, false, 52, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$c */
    /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$c;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6584c extends AbstractC1350S<C6584c> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$c$a */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f24532e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m23286a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(C7996l.f30160mB);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m23286a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$c$b */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$c;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6584c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24533e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6584c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6584c() {
            super(C7991g.f28179G4, a.f24532e, null, b.f24533e, null, false, 52, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$d */
    /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0082\u0004\u0018\u00002\u00020\u0001B3\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$d;", "", "", "colorAttrRes", "", "Lm5/k;", "points", "Le7/n;", "", "legend", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;ILjava/util/Collection;Le7/n;)V", "a", "I", "()I", "b", "Ljava/util/Collection;", "c", "()Ljava/util/Collection;", "Le7/n;", "()Le7/n;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6585d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int colorAttrRes;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Collection<Points4> points;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Tuples<String, String> legend;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ SubdomainStatisticsFragment f24537d;

        public C6585d(@AttrRes SubdomainStatisticsFragment subdomainStatisticsFragment, int i10, Collection<Points4> points, Tuples<String, String> legend) {
            Intrinsics3.m34267g(points, "points");
            Intrinsics3.m34267g(legend, "legend");
            this.f24537d = subdomainStatisticsFragment;
            this.colorAttrRes = i10;
            this.points = points;
            this.legend = legend;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getColorAttrRes() {
            return this.colorAttrRes;
        }

        /* JADX INFO: renamed from: b */
        public final Tuples<String, String> m23289b() {
            return this.legend;
        }

        /* JADX INFO: renamed from: c */
        public final Collection<Points4> m23290c() {
            return this.points;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$e */
    /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0003R\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0004\u001a\u00060\u0003R\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$e;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$d;", "chartConfiguration", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$d;)V", "g", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6586e extends AbstractC1350S<C6586e> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final C6585d chartConfiguration;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ SubdomainStatisticsFragment f24539h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$e$a */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C6585d f24540e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lw4/b;", "", "Lm5/k;", "Le7/E;", "a", "(Lw4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11548a extends Lambda implements Function1<ChartPackager<Long, Long, Points4>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C6585d f24541e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f24542i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$e$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lw4/a;", "", "Lm5/k;", "Le7/E;", "a", "(Lw4/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11549a extends Lambda implements Function1<ChartHandler<Long, Long, Points4>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ View f24543e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ C6585d f24544i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11549a(View view, C6585d c6585d) {
                        super(1);
                        this.f24543e = view;
                        this.f24544i = c6585d;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m23294a(ChartHandler<Long, Long, Points4> data) {
                        Intrinsics3.m34267g(data, "$this$data");
                        Context context = ((ChartView) this.f24543e).getContext();
                        Intrinsics3.m34266f(context, "getContext(...)");
                        data.m39531g(Integer.valueOf(ColorExtensions.m40365a(context, this.f24544i.getColorAttrRes())));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ChartHandler<Long, Long, Points4> chartHandler) {
                        m23294a(chartHandler);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$e$a$a$b */
                /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lw4/g;", "Le7/E;", "a", "(Lw4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<LegendHandler2, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ C6585d f24545e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(C6585d c6585d) {
                        super(1);
                        this.f24545e = c6585d;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m23295a(LegendHandler2 legend) {
                        Intrinsics3.m34267g(legend, "$this$legend");
                        legend.m39562j(this.f24545e.m23289b().m27666c());
                        legend.m39561i(this.f24545e.m23289b().m27667d());
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LegendHandler2 legendHandler2) {
                        m23295a(legendHandler2);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11548a(C6585d c6585d, View view) {
                    super(1);
                    this.f24541e = c6585d;
                    this.f24542i = view;
                }

                /* JADX INFO: renamed from: a */
                public final void m23293a(ChartPackager<Long, Long, Points4> chart) {
                    Intrinsics3.m34267g(chart, "$this$chart");
                    chart.m39532a(this.f24541e.m23290c(), new C11549a(this.f24542i, this.f24541e));
                    chart.m39534c(new b(this.f24541e));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ChartPackager<Long, Long, Points4> chartPackager) {
                    m23293a(chartPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C6585d c6585d) {
                super(3);
                this.f24540e = c6585d;
            }

            /* JADX INFO: renamed from: a */
            public final void m23292a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                ChartPackager2.m39537b((ChartView) view, null, new C11548a(this.f24540e, view), 2, null);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m23292a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$e$b */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$e;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6586e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24546e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6586e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$e$c */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$e;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6586e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C6585d f24547e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C6585d c6585d) {
                super(1);
                this.f24547e = c6585d;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6586e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f24547e, it.chartConfiguration));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6586e(SubdomainStatisticsFragment subdomainStatisticsFragment, C6585d chartConfiguration) {
            super(C7991g.f28146B4, new a(chartConfiguration), null, b.f24546e, new c(chartConfiguration), false, 36, null);
            Intrinsics3.m34267g(chartConfiguration, "chartConfiguration");
            this.f24539h = subdomainStatisticsFragment;
            this.chartConfiguration = chartConfiguration;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$g */
    /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$g;", "Lr2/b;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "LV2/n$b;", "bundleForDataUsage", "LV2/n$c;", "bundleForDataUsageCharts", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "LC5/a;", "", "openedHolder", "LC5/b;", "LF2/g;", "selectedHolder", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;LV2/n$b;LV2/n$c;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V", "g", "LV2/n$b;", IntegerTokenConverter.CONVERTER_KEY, "()LV2/n$b;", "h", "LV2/n$c;", "j", "()LV2/n$c;", "Lcom/adguard/android/storage/DatePeriod;", "l", "()Lcom/adguard/android/storage/DatePeriod;", "LC5/a;", "k", "()LC5/a;", "LC5/b;", "m", "()LC5/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6588g extends C10057b<C6588g> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final SubdomainStatisticsViewModel.BundleForDataUsage bundleForDataUsage;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final SubdomainStatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final DatePeriod selectedDatePeriod;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final OptionalHolder<SelectedItem3> selectedHolder;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ SubdomainStatisticsFragment f24553l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$g$a */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/android/ui/view/ConstructTTTS;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/android/ui/view/ConstructTTTS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructTTTS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SubdomainStatisticsViewModel.BundleForDataUsageCharts f24554e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DatePeriod f24555i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ SubdomainStatisticsFragment f24556j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ SubdomainStatisticsViewModel.BundleForDataUsage f24557k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Holder<Boolean> f24558l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f24559m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SubdomainStatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts, DatePeriod datePeriod, SubdomainStatisticsFragment subdomainStatisticsFragment, SubdomainStatisticsViewModel.BundleForDataUsage bundleForDataUsage, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(3);
                this.f24554e = bundleForDataUsageCharts;
                this.f24555i = datePeriod;
                this.f24556j = subdomainStatisticsFragment;
                this.f24557k = bundleForDataUsage;
                this.f24558l = holder;
                this.f24559m = optionalHolder;
            }

            /* JADX INFO: renamed from: a */
            public final void m23303a(UniversalViewHolder.a aVar, ConstructTTTS view, RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                Tuples<String, String> tuplesM34911b = LongRangeExtensions.m34911b(this.f24554e.getRange(), this.f24555i, this.f24556j.m23273K());
                Map mapM28281k = Maps2.m28281k(Tuples3.m27680a(SelectedItem3.Start, new C6585d(this.f24556j, C7986b.f27267A, this.f24554e.m12661c(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.Middle, new C6585d(this.f24556j, C7986b.f27270D, this.f24554e.m12662d(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.End, new C6585d(this.f24556j, C7986b.f27305z, this.f24554e.m12660b(), tuplesM34911b)));
                Tuple2 tuple2M40422b = DataConverter.m40422b(new InformationQuantityConverter(), this.f24557k.getSaved(), 0, 2, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setStartTitle(TupleDoubleDataUnitExtensions.m28757a(tuple2M40422b, context));
                String string = view.getContext().getString(C7996l.f30718zA);
                Intrinsics3.m34266f(string, "getString(...)");
                view.setStartSummary(string);
                Tuple2 tuple2M40422b2 = DataConverter.m40422b(new InformationQuantityConverter(), this.f24557k.getSent(), 0, 2, null);
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                view.setMiddleTitle(TupleDoubleDataUnitExtensions.m28757a(tuple2M40422b2, context2));
                String string2 = view.getContext().getString(C7996l.f28546AA);
                Intrinsics3.m34266f(string2, "getString(...)");
                view.setMiddleSummary(string2);
                Tuple2 tuple2M40422b3 = DataConverter.m40422b(new InformationQuantityConverter(), this.f24557k.getReceived(), 0, 2, null);
                Context context3 = view.getContext();
                Intrinsics3.m34266f(context3, "getContext(...)");
                view.setEndTitle(TupleDoubleDataUnitExtensions.m28757a(tuple2M40422b3, context3));
                String string3 = view.getContext().getString(C7996l.f30675yA);
                Intrinsics3.m34266f(string3, "getString(...)");
                view.setEndSummary(string3);
                this.f24556j.m23274M(view, mapM28281k, this.f24558l, this.f24559m, assistant, aVar);
                view.m23453A(this.f24557k.getSaved(), this.f24557k.getSent(), this.f24557k.getReceived());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructTTTS constructTTTS, RecyclerAdapter.b bVar) {
                m23303a(aVar, constructTTTS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$g$b */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$g;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6588g, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24560e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6588g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$g$c */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$g;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6588g, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SubdomainStatisticsViewModel.BundleForDataUsage f24561e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SubdomainStatisticsViewModel.BundleForDataUsageCharts f24562i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DatePeriod f24563j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Holder<Boolean> f24564k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f24565l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(SubdomainStatisticsViewModel.BundleForDataUsage bundleForDataUsage, SubdomainStatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts, DatePeriod datePeriod, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(1);
                this.f24561e = bundleForDataUsage;
                this.f24562i = bundleForDataUsageCharts;
                this.f24563j = datePeriod;
                this.f24564k = holder;
                this.f24565l = optionalHolder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6588g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f24561e.getSaved() == it.getBundleForDataUsage().getSaved() && this.f24561e.getReceived() == it.getBundleForDataUsage().getReceived() && this.f24561e.getSent() == it.getBundleForDataUsage().getSent() && Intrinsics3.m34262b(this.f24562i, it.getBundleForDataUsageCharts()) && this.f24563j == it.getSelectedDatePeriod() && this.f24564k.m1361a().booleanValue() == it.m23300k().m1361a().booleanValue() && this.f24565l.m1363a() == it.m23302m().m1363a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6588g(SubdomainStatisticsFragment subdomainStatisticsFragment, SubdomainStatisticsViewModel.BundleForDataUsage bundleForDataUsage, SubdomainStatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts, DatePeriod selectedDatePeriod, Holder<Boolean> openedHolder, OptionalHolder<SelectedItem3> selectedHolder) {
            super(C7991g.f28153C4, new a(bundleForDataUsageCharts, selectedDatePeriod, subdomainStatisticsFragment, bundleForDataUsage, openedHolder, selectedHolder), null, b.f24560e, new c(bundleForDataUsage, bundleForDataUsageCharts, selectedDatePeriod, openedHolder, selectedHolder), 4, null);
            Intrinsics3.m34267g(bundleForDataUsage, "bundleForDataUsage");
            Intrinsics3.m34267g(bundleForDataUsageCharts, "bundleForDataUsageCharts");
            Intrinsics3.m34267g(selectedDatePeriod, "selectedDatePeriod");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            Intrinsics3.m34267g(selectedHolder, "selectedHolder");
            this.f24553l = subdomainStatisticsFragment;
            this.bundleForDataUsage = bundleForDataUsage;
            this.bundleForDataUsageCharts = bundleForDataUsageCharts;
            this.selectedDatePeriod = selectedDatePeriod;
            this.openedHolder = openedHolder;
            this.selectedHolder = selectedHolder;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final SubdomainStatisticsViewModel.BundleForDataUsage getBundleForDataUsage() {
            return this.bundleForDataUsage;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final SubdomainStatisticsViewModel.BundleForDataUsageCharts getBundleForDataUsageCharts() {
            return this.bundleForDataUsageCharts;
        }

        /* JADX INFO: renamed from: k */
        public final Holder<Boolean> m23300k() {
            return this.openedHolder;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final DatePeriod getSelectedDatePeriod() {
            return this.selectedDatePeriod;
        }

        /* JADX INFO: renamed from: m */
        public final OptionalHolder<SelectedItem3> m23302m() {
            return this.selectedHolder;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$h */
    /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$h;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "", "companyName", "domain", "subdomain", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6589h extends AbstractC1350S<C6589h> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ SubdomainStatisticsFragment f24566g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$h$a */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DatePeriod f24567e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SubdomainStatisticsFragment f24568i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f24569j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f24570k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f24571l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DatePeriod datePeriod, SubdomainStatisticsFragment subdomainStatisticsFragment, String str, String str2, String str3) {
                super(3);
                this.f24567e = datePeriod;
                this.f24568i = subdomainStatisticsFragment;
                this.f24569j = str;
                this.f24570k = str2;
                this.f24571l = str3;
            }

            /* JADX INFO: renamed from: c */
            public static final void m23307c(SubdomainStatisticsFragment this$0, DatePeriod datePeriod, String companyName, String domain, String subdomain, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(datePeriod, "$datePeriod");
                Intrinsics3.m34267g(companyName, "$companyName");
                Intrinsics3.m34267g(domain, "$domain");
                Intrinsics3.m34267g(subdomain, "$subdomain");
                Intrinsics3.m34264d(view);
                this$0.m23280O(datePeriod, companyName, domain, subdomain, view);
            }

            /* JADX INFO: renamed from: b */
            public final void m23308b(UniversalViewHolder.a bind, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(bind, "$this$bind");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) bind.m8778b(C7990f.f27635G8);
                if (textView == null) {
                    return;
                }
                DatePeriod datePeriod = this.f24567e;
                Context context = textView.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                textView.setText(DatePeriodExtensions.m28733a(datePeriod, context));
                final SubdomainStatisticsFragment subdomainStatisticsFragment = this.f24568i;
                final DatePeriod datePeriod2 = this.f24567e;
                final String str = this.f24569j;
                final String str2 = this.f24570k;
                final String str3 = this.f24571l;
                textView.setOnClickListener(new View.OnClickListener() { // from class: l2.I0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        SubdomainStatisticsFragment.C6589h.a.m23307c(subdomainStatisticsFragment, datePeriod2, str, str2, str3, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m23308b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$h$b */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$h;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$h;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6589h, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24572e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6589h it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6589h(SubdomainStatisticsFragment subdomainStatisticsFragment, DatePeriod datePeriod, String companyName, String domain, String subdomain) {
            super(C7991g.f28167E4, new a(datePeriod, subdomainStatisticsFragment, companyName, domain, subdomain), null, b.f24572e, null, false, 52, null);
            Intrinsics3.m34267g(datePeriod, "datePeriod");
            Intrinsics3.m34267g(companyName, "companyName");
            Intrinsics3.m34267g(domain, "domain");
            Intrinsics3.m34267g(subdomain, "subdomain");
            this.f24566g = subdomainStatisticsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$i */
    /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$i;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "", "domain", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6590i extends C1384v<C6590i> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ SubdomainStatisticsFragment f24573g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$i$a */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SubdomainStatisticsFragment f24574e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f24575i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SubdomainStatisticsFragment subdomainStatisticsFragment, String str) {
                super(3);
                this.f24574e = subdomainStatisticsFragment;
                this.f24575i = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m23311c(SubdomainStatisticsFragment this$0, String domain, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(domain, "$domain");
                int i10 = C7990f.f28085v5;
                Bundle bundle = new Bundle();
                bundle.putString("search query", domain);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m23312b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37260a(view, C7989e.f27369L1, false, 2, null);
                view.setMiddleTitle(C7996l.f29141OA);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final SubdomainStatisticsFragment subdomainStatisticsFragment = this.f24574e;
                final String str = this.f24575i;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.J0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        SubdomainStatisticsFragment.C6590i.a.m23311c(subdomainStatisticsFragment, str, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m23312b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$i$b */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$i;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6590i, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24576e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6590i it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6590i(SubdomainStatisticsFragment subdomainStatisticsFragment, String domain) {
            super(new a(subdomainStatisticsFragment, domain), null, b.f24576e, null, false, 26, null);
            Intrinsics3.m34267g(domain, "domain");
            this.f24573g = subdomainStatisticsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j */
    /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$j;", "Lr2/b;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "LV2/n$d;", "bundleForRequests", "LV2/n$e;", "bundleForRequestsCharts", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "LC5/a;", "", "openedHolder", "LC5/b;", "LF2/g;", "selectedHolder", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;LV2/n$d;LV2/n$e;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V", "g", "LV2/n$d;", IntegerTokenConverter.CONVERTER_KEY, "()LV2/n$d;", "h", "LV2/n$e;", "j", "()LV2/n$e;", "Lcom/adguard/android/storage/DatePeriod;", "l", "()Lcom/adguard/android/storage/DatePeriod;", "LC5/a;", "k", "()LC5/a;", "LC5/b;", "m", "()LC5/b;", "setSelectedHolder", "(LC5/b;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6591j extends C10057b<C6591j> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final SubdomainStatisticsViewModel.BundleForRequests bundleForRequests;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final SubdomainStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final DatePeriod selectedDatePeriod;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public OptionalHolder<SelectedItem3> selectedHolder;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ SubdomainStatisticsFragment f24582l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j$a */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/android/ui/view/ConstructTTTS;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/android/ui/view/ConstructTTTS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructTTTS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SubdomainStatisticsViewModel.BundleForRequestsCharts f24583e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DatePeriod f24584i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ SubdomainStatisticsFragment f24585j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ SubdomainStatisticsViewModel.BundleForRequests f24586k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Holder<Boolean> f24587l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f24588m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SubdomainStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts, DatePeriod datePeriod, SubdomainStatisticsFragment subdomainStatisticsFragment, SubdomainStatisticsViewModel.BundleForRequests bundleForRequests, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(3);
                this.f24583e = bundleForRequestsCharts;
                this.f24584i = datePeriod;
                this.f24585j = subdomainStatisticsFragment;
                this.f24586k = bundleForRequests;
                this.f24587l = holder;
                this.f24588m = optionalHolder;
            }

            /* JADX INFO: renamed from: a */
            public final void m23319a(UniversalViewHolder.a aVar, ConstructTTTS view, RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                Tuples<String, String> tuplesM34911b = LongRangeExtensions.m34911b(this.f24583e.getRange(), this.f24584i, this.f24585j.m23273K());
                Map mapM28281k = Maps2.m28281k(Tuples3.m27680a(SelectedItem3.Start, new C6585d(this.f24585j, C7986b.f27304y, this.f24583e.m12669a(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.Middle, new C6585d(this.f24585j, C7986b.f27302w, this.f24583e.m12670b(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.End, new C6585d(this.f24585j, C7986b.f27305z, this.f24583e.m12672d(), tuplesM34911b)));
                DataConverters dataConverters = DataConverters.f12628a;
                Tuple2 tuple2M40422b = DataConverter.m40422b(DataConverters.m13956b(dataConverters, this.f24585j.m23273K(), null, 2, null), this.f24586k.getBlockedAds(), 0, 2, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setStartTitle(TupleDoubleDataUnitExtensions.m28758b(tuple2M40422b, context));
                String string = view.getContext().getString(C7996l.f29183PA);
                Intrinsics3.m34266f(string, "getString(...)");
                view.setStartSummary(string);
                Tuple2 tuple2M40422b2 = DataConverter.m40422b(DataConverters.m13956b(dataConverters, this.f24585j.m23273K(), null, 2, null), this.f24586k.getBlockedTrackers(), 0, 2, null);
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                view.setMiddleTitle(TupleDoubleDataUnitExtensions.m28758b(tuple2M40422b2, context2));
                String string2 = view.getContext().getString(C7996l.f29267RA);
                Intrinsics3.m34266f(string2, "getString(...)");
                view.setMiddleSummary(string2);
                Tuple2 tuple2M40422b3 = DataConverter.m40422b(DataConverters.m13956b(dataConverters, this.f24585j.m23273K(), null, 2, null), this.f24586k.getTotalRequests(), 0, 2, null);
                Context context3 = view.getContext();
                Intrinsics3.m34266f(context3, "getContext(...)");
                view.setEndTitle(TupleDoubleDataUnitExtensions.m28758b(tuple2M40422b3, context3));
                String string3 = view.getContext().getString(C7996l.f29225QA);
                Intrinsics3.m34266f(string3, "getString(...)");
                view.setEndSummary(string3);
                this.f24585j.m23274M(view, mapM28281k, this.f24587l, this.f24588m, assistant, aVar);
                view.m23453A(this.f24586k.getBlockedAds(), this.f24586k.getBlockedTrackers(), this.f24586k.getTotalRequests());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructTTTS constructTTTS, RecyclerAdapter.b bVar) {
                m23319a(aVar, constructTTTS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j$b */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$j;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$j;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6591j, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24589e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6591j it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j$c */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$j;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$j;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6591j, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SubdomainStatisticsViewModel.BundleForRequests f24590e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SubdomainStatisticsViewModel.BundleForRequestsCharts f24591i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DatePeriod f24592j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Holder<Boolean> f24593k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f24594l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(SubdomainStatisticsViewModel.BundleForRequests bundleForRequests, SubdomainStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts, DatePeriod datePeriod, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(1);
                this.f24590e = bundleForRequests;
                this.f24591i = bundleForRequestsCharts;
                this.f24592j = datePeriod;
                this.f24593k = holder;
                this.f24594l = optionalHolder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6591j it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f24590e.getBlockedAds() == it.getBundleForRequests().getBlockedAds() && this.f24590e.getBlockedTrackers() == it.getBundleForRequests().getBlockedTrackers() && this.f24590e.getTotalRequests() == it.getBundleForRequests().getTotalRequests() && Intrinsics3.m34262b(this.f24591i, it.getBundleForRequestsCharts()) && this.f24592j == it.getSelectedDatePeriod() && this.f24593k.m1361a().booleanValue() == it.m23316k().m1361a().booleanValue() && this.f24594l.m1363a() == it.m23318m().m1363a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6591j(SubdomainStatisticsFragment subdomainStatisticsFragment, SubdomainStatisticsViewModel.BundleForRequests bundleForRequests, SubdomainStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts, DatePeriod selectedDatePeriod, Holder<Boolean> openedHolder, OptionalHolder<SelectedItem3> selectedHolder) {
            super(C7991g.f28160D4, new a(bundleForRequestsCharts, selectedDatePeriod, subdomainStatisticsFragment, bundleForRequests, openedHolder, selectedHolder), null, b.f24589e, new c(bundleForRequests, bundleForRequestsCharts, selectedDatePeriod, openedHolder, selectedHolder), 4, null);
            Intrinsics3.m34267g(bundleForRequests, "bundleForRequests");
            Intrinsics3.m34267g(bundleForRequestsCharts, "bundleForRequestsCharts");
            Intrinsics3.m34267g(selectedDatePeriod, "selectedDatePeriod");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            Intrinsics3.m34267g(selectedHolder, "selectedHolder");
            this.f24582l = subdomainStatisticsFragment;
            this.bundleForRequests = bundleForRequests;
            this.bundleForRequestsCharts = bundleForRequestsCharts;
            this.selectedDatePeriod = selectedDatePeriod;
            this.openedHolder = openedHolder;
            this.selectedHolder = selectedHolder;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final SubdomainStatisticsViewModel.BundleForRequests getBundleForRequests() {
            return this.bundleForRequests;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final SubdomainStatisticsViewModel.BundleForRequestsCharts getBundleForRequestsCharts() {
            return this.bundleForRequestsCharts;
        }

        /* JADX INFO: renamed from: k */
        public final Holder<Boolean> m23316k() {
            return this.openedHolder;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final DatePeriod getSelectedDatePeriod() {
            return this.selectedDatePeriod;
        }

        /* JADX INFO: renamed from: m */
        public final OptionalHolder<SelectedItem3> m23318m() {
            return this.selectedHolder;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$k */
    /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$k;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6592k extends C1384v<C6592k> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$k$a */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SubdomainStatisticsFragment f24596e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SubdomainStatisticsFragment subdomainStatisticsFragment) {
                super(3);
                this.f24596e = subdomainStatisticsFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m23323c(SubdomainStatisticsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                NavigationFragment.m14040p(this$0, C7990f.f28063t5, null, 2, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m23324b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f30203nB);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final SubdomainStatisticsFragment subdomainStatisticsFragment = this.f24596e;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.K0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        SubdomainStatisticsFragment.C6592k.a.m23323c(subdomainStatisticsFragment, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m23324b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$k$b */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$k;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$k;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6592k, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24597e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6592k it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6592k() {
            super(new a(SubdomainStatisticsFragment.this), null, b.f24597e, null, false, 26, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$l */
    /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$l;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "", "domain", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6593l extends AbstractC1350S<C6593l> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ SubdomainStatisticsFragment f24598g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$l$a */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f24599e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SubdomainStatisticsFragment f24600i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$l$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "iconDrawable", "Le7/E;", "a", "(Landroid/graphics/drawable/Drawable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11550a extends Lambda implements Function1<Drawable, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ WeakReference<ImageView> f24601e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11550a(WeakReference<ImageView> weakReference) {
                    super(1);
                    this.f24601e = weakReference;
                }

                /* JADX INFO: renamed from: a */
                public final void m23329a(Drawable drawable) {
                    ImageView imageView = this.f24601e.get();
                    if (imageView != null) {
                        imageView.setImageDrawable(drawable);
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
                    m23329a(drawable);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, SubdomainStatisticsFragment subdomainStatisticsFragment) {
                super(3);
                this.f24599e = str;
                this.f24600i = subdomainStatisticsFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m23327c(SubdomainStatisticsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                FragmentExtensions.m23999h(this$0);
            }

            /* JADX INFO: renamed from: b */
            public final void m23328b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) aVar.m8778b(C7990f.f28133z9);
                if (textView != null) {
                    textView.setText(this.f24599e);
                }
                WeakReference weakReference = new WeakReference(aVar.m8778b(C7990f.f27924g9));
                String str = this.f24600i.company;
                if (str != null) {
                    SubdomainStatisticsFragment subdomainStatisticsFragment = this.f24600i;
                    subdomainStatisticsFragment.m23279L().m12640i(str, this.f24599e, new C11550a(weakReference));
                }
                View viewM8778b = aVar.m8778b(C7990f.f27993n1);
                if (viewM8778b != null) {
                    final SubdomainStatisticsFragment subdomainStatisticsFragment2 = this.f24600i;
                    viewM8778b.setOnClickListener(new View.OnClickListener() { // from class: l2.L0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            SubdomainStatisticsFragment.C6593l.a.m23327c(subdomainStatisticsFragment2, view2);
                        }
                    });
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m23328b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$l$b */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$l;", "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$l;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6593l, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24602e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6593l it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6593l(SubdomainStatisticsFragment subdomainStatisticsFragment, String domain) {
            super(C7991g.f28185H4, new a(domain, subdomainStatisticsFragment), null, b.f24602e, null, false, 52, null);
            Intrinsics3.m34267g(domain, "domain");
            this.f24598g = subdomainStatisticsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$m */
    /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LV2/n$f;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6594m extends Lambda implements Function1<OptionalHolder<SubdomainStatisticsViewModel.f>, Unit> {
        public C6594m() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m23331a(OptionalHolder<SubdomainStatisticsViewModel.f> it) {
            AnimationView animationView;
            RecyclerView recyclerView;
            Intrinsics3.m34267g(it, "it");
            RecyclerAssistant recyclerAssistant = SubdomainStatisticsFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            SubdomainStatisticsFragment subdomainStatisticsFragment = SubdomainStatisticsFragment.this;
            subdomainStatisticsFragment.recyclerAssistant = subdomainStatisticsFragment.m23275N(it);
            Animation animation = Animation.f32811a;
            AnimationView animationView2 = SubdomainStatisticsFragment.this.progress;
            if (animationView2 == null) {
                Intrinsics3.m34284x("progress");
                animationView = null;
            } else {
                animationView = animationView2;
            }
            RecyclerView recyclerView2 = SubdomainStatisticsFragment.this.recycler;
            if (recyclerView2 == null) {
                Intrinsics3.m34284x("recycler");
                recyclerView = null;
            } else {
                recyclerView = recyclerView2;
            }
            Animation.m29563p(animation, animationView, recyclerView, null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<SubdomainStatisticsViewModel.f> optionalHolder) {
            m23331a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$n */
    /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6595n implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f24604a;

        public C6595n(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f24604a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f24604a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f24604a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$o */
    /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LF2/g;", "item", "Le7/E;", "a", "(LF2/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6596o extends Lambda implements Function1<SelectedItem3, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<SelectedItem3> f24605e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Holder<Boolean> f24606i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerAdapter.b f24607j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ UniversalViewHolder.a f24608k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Map<SelectedItem3, C6585d> f24609l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ SubdomainStatisticsFragment f24610m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6596o(OptionalHolder<SelectedItem3> optionalHolder, Holder<Boolean> holder, RecyclerAdapter.b bVar, UniversalViewHolder.a aVar, Map<SelectedItem3, C6585d> map, SubdomainStatisticsFragment subdomainStatisticsFragment) {
            super(1);
            this.f24605e = optionalHolder;
            this.f24606i = holder;
            this.f24607j = bVar;
            this.f24608k = aVar;
            this.f24609l = map;
            this.f24610m = subdomainStatisticsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m23332a(SelectedItem3 selectedItem3) {
            C6585d c6585d;
            this.f24605e.m1367e(selectedItem3);
            if (selectedItem3 == null && this.f24606i.m1361a().booleanValue()) {
                this.f24606i.m1362b(Boolean.FALSE);
                this.f24607j.m8641n(this.f24608k);
                return;
            }
            if (selectedItem3 == null || this.f24606i.m1361a().booleanValue()) {
                if (selectedItem3 == null || (c6585d = this.f24609l.get(selectedItem3)) == null) {
                    return;
                }
                this.f24607j.m8643p(this.f24608k, new C6586e(this.f24610m, c6585d));
                return;
            }
            C6585d c6585d2 = this.f24609l.get(selectedItem3);
            if (c6585d2 == null) {
                return;
            }
            this.f24606i.m1362b(Boolean.TRUE);
            this.f24607j.m8632e(this.f24608k, new C6586e(this.f24610m, c6585d2));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SelectedItem3 selectedItem3) {
            m23332a(selectedItem3);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p */
    /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6597p extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<SubdomainStatisticsViewModel.f> f24611e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SubdomainStatisticsFragment f24612i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p$a */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<SubdomainStatisticsViewModel.f> f24613e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SubdomainStatisticsFragment f24614i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<SubdomainStatisticsViewModel.f> optionalHolder, SubdomainStatisticsFragment subdomainStatisticsFragment) {
                super(1);
                this.f24613e = optionalHolder;
                this.f24614i = subdomainStatisticsFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                SubdomainStatisticsViewModel.f fVarM1363a = this.f24613e.m1363a();
                if (fVarM1363a == null) {
                    return;
                }
                entities.add(new C6593l(this.f24614i, fVarM1363a.getSubdomain()));
                entities.add(new C6589h(this.f24614i, fVarM1363a.getDatePeriod(), fVarM1363a.getCompanyName(), fVarM1363a.getDomain(), fVarM1363a.getSubdomain()));
                SubdomainStatisticsFragment subdomainStatisticsFragment = this.f24614i;
                SubdomainStatisticsViewModel.BundleForRequests bundleForRequests = fVarM1363a.getBundleForRequests();
                SubdomainStatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts = fVarM1363a.getBundleForRequestsCharts();
                DatePeriod datePeriod = fVarM1363a.getDatePeriod();
                Boolean bool = Boolean.FALSE;
                entities.add(new C6591j(subdomainStatisticsFragment, bundleForRequests, bundleForRequestsCharts, datePeriod, new Holder(bool), new OptionalHolder(null, 1, null)));
                entities.add(new C6588g(this.f24614i, fVarM1363a.getBundleForDataUsage(), fVarM1363a.getBundleForDataUsageCharts(), fVarM1363a.getDatePeriod(), new Holder(bool), new OptionalHolder(null, 1, null)));
                entities.add(new C6590i(this.f24614i, fVarM1363a.getDomain()));
                entities.add(this.f24614i.new C6584c());
                List list = (List) CollectionExtensions.m39815b(fVarM1363a.m12673a());
                if (list == null) {
                    entities.add(this.f24614i.new C6583b());
                    return;
                }
                SubdomainStatisticsFragment subdomainStatisticsFragment2 = this.f24614i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                for (Iterator it = list.iterator(); it.hasNext(); it = it) {
                    AppStatisticsData appStatisticsData = (AppStatisticsData) it.next();
                    arrayList.add(new C6582a(subdomainStatisticsFragment2, appStatisticsData.getApp().getPackageName(), appStatisticsData.getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), appStatisticsData.getAds(), appStatisticsData.getTrackers(), appStatisticsData.getRequests()));
                }
                entities.addAll(arrayList);
                if (fVarM1363a.getShowSeeAllApplications()) {
                    entities.add(subdomainStatisticsFragment2.new C6592k());
                }
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p$b */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f24615e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p$b$a */
            /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "it", "", "a", "(LN4/S;I)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, Integer, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f24616e = new a();

                public a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final Boolean m23335a(AbstractC1350S<?> hideIf, int i10) {
                    Intrinsics3.m34267g(hideIf, "$this$hideIf");
                    boolean z9 = false;
                    if (!(hideIf instanceof C6582a) && !(hideIf instanceof C6588g)) {
                        z9 = true;
                    }
                    return Boolean.valueOf(z9);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Boolean mo40893invoke(AbstractC1350S<?> abstractC1350S, Integer num) {
                    return m23335a(abstractC1350S, num.intValue());
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m23334a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8578e(a.f24616e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m23334a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6597p(OptionalHolder<SubdomainStatisticsViewModel.f> optionalHolder, SubdomainStatisticsFragment subdomainStatisticsFragment) {
            super(1);
            this.f24611e = optionalHolder;
            this.f24612i = subdomainStatisticsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m23333a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f24611e, this.f24612i));
            linearRecycler.m8718q(b.f24615e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m23333a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q */
    /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/storage/DatePeriod;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6598q extends Lambda implements Function1<SingleChoiceDialogPackager<DatePeriod>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DatePeriod f24617e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SubdomainStatisticsFragment f24618i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f24619j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f24620k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f24621l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q$a */
        /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/storage/DatePeriod;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<DatePeriod>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DatePeriod f24622e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SubdomainStatisticsFragment f24623i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f24624j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f24625k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f24626l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "constructRTI", "Lcom/adguard/android/storage/DatePeriod;", TypedValues.Cycle.S_WAVE_PERIOD, "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/storage/DatePeriod;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11551a extends Lambda implements Function2<ConstructRTI, DatePeriod, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11551a f24627e = new C11551a();

                public C11551a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m23338a(ConstructRTI constructRTI, DatePeriod period) {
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
                    m23338a(constructRTI, datePeriod);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q$a$b */
            /* JADX INFO: compiled from: SubdomainStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/storage/DatePeriod;", "newPeriod", "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/storage/DatePeriod;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<DatePeriod, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DatePeriod f24628e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ SubdomainStatisticsFragment f24629i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f24630j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ String f24631k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ String f24632l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(DatePeriod datePeriod, SubdomainStatisticsFragment subdomainStatisticsFragment, String str, String str2, String str3) {
                    super(2);
                    this.f24628e = datePeriod;
                    this.f24629i = subdomainStatisticsFragment;
                    this.f24630j = str;
                    this.f24631k = str2;
                    this.f24632l = str3;
                }

                /* JADX INFO: renamed from: a */
                public final void m23339a(DatePeriod newPeriod, Dialog dialog) {
                    Intrinsics3.m34267g(newPeriod, "newPeriod");
                    Intrinsics3.m34267g(dialog, "dialog");
                    if (newPeriod == this.f24628e) {
                        return;
                    }
                    this.f24629i.m23279L().m12641j(newPeriod, this.f24630j, this.f24631k, this.f24632l);
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(DatePeriod datePeriod, Dialog dialog) {
                    m23339a(datePeriod, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DatePeriod datePeriod, SubdomainStatisticsFragment subdomainStatisticsFragment, String str, String str2, String str3) {
                super(1);
                this.f24622e = datePeriod;
                this.f24623i = subdomainStatisticsFragment;
                this.f24624j = str;
                this.f24625k = str2;
                this.f24626l = str3;
            }

            /* JADX INFO: renamed from: a */
            public final void m23337a(Recycler3<DatePeriod> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(_Arrays.m28519y0(DatePeriod.values()));
                recycler.m1800e(this.f24622e);
                recycler.m1798c(C11551a.f24627e);
                recycler.m1799d(new b(this.f24622e, this.f24623i, this.f24624j, this.f24625k, this.f24626l));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<DatePeriod> recycler3) {
                m23337a(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6598q(DatePeriod datePeriod, SubdomainStatisticsFragment subdomainStatisticsFragment, String str, String str2, String str3) {
            super(1);
            this.f24617e = datePeriod;
            this.f24618i = subdomainStatisticsFragment;
            this.f24619j = str;
            this.f24620k = str2;
            this.f24621l = str3;
        }

        /* JADX INFO: renamed from: a */
        public final void m23336a(SingleChoiceDialogPackager<DatePeriod> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f28718EA);
            singleChoiceDialog.m1281o().m1315g(C7996l.f28761FA);
            singleChoiceDialog.m1356A(new a(this.f24617e, this.f24618i, this.f24619j, this.f24620k, this.f24621l));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<DatePeriod> singleChoiceDialogPackager) {
            m23336a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$r */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6599r extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24633e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6599r(String str) {
            super(0);
            this.f24633e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f24633e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$s */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6600s extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24634e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6600s(String str) {
            super(0);
            this.f24634e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f24634e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$t */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6601t extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24635e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6601t(String str) {
            super(0);
            this.f24635e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f24635e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$u */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6602u extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f24636e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6602u(Fragment fragment) {
            super(0);
            this.f24636e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f24636e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$v */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6603v extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f24637e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6603v(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f24637e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f24637e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$w */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6604w extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f24638e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6604w(Lazy5 lazy5) {
            super(0);
            this.f24638e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f24638e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$x */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6605x extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f24639e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f24640i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6605x(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f24639e = interfaceC10177a;
            this.f24640i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f24639e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f24640i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public SubdomainStatisticsFragment() {
        C6601t c6601t = new C6601t(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6603v(new C6602u(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(SubdomainStatisticsViewModel.class), new C6604w(lazy5M27661a), new C6605x(null, lazy5M27661a), c6601t);
        DI di = DI.f41138a;
        this.iconCache = LazyJVM.m27662b(new C6599r(null));
        this.localization = LazyJVM.m27662b(new C6600s(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final MemCache<String, Icon> m23272J() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final Localization m23273K() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public final void m23274M(ConstructTTTS constructTTTS, Map<SelectedItem3, C6585d> map, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder, RecyclerAdapter.b bVar, UniversalViewHolder.a aVar) {
        constructTTTS.setItemSelectedQuietly(optionalHolder.m1363a());
        constructTTTS.setOnItemSelectedListener(new C6596o(optionalHolder, holder, bVar, aVar, map, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final RecyclerAssistant m23275N(OptionalHolder<SubdomainStatisticsViewModel.f> configurationHolder) {
        RecyclerView recyclerView = this.recycler;
        if (recyclerView == null) {
            Intrinsics3.m34284x("recycler");
            recyclerView = null;
        }
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6597p(configurationHolder, this), 2, null);
    }

    /* JADX INFO: renamed from: L */
    public final SubdomainStatisticsViewModel m23279L() {
        return (SubdomainStatisticsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: O */
    public final void m23280O(DatePeriod selectedDatePeriod, String companyName, String domain, String subdomain, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activity, "Select the date period on the 'Subdomain statistics' screen", null, sourceView, new C6598q(selectedDatePeriod, this, companyName, domain, subdomain), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28353i2, container, false);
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
        String string3;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("domain")) == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        this.domain = string;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("subdomain")) == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        this.subdomain = string2;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string3 = arguments3.getString("company name")) == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        this.company = string3;
        String str = this.domain;
        if (str == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        String str2 = this.subdomain;
        if (str2 == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        this.recycler = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(C7990f.f28109x7);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        this.progress = (AnimationView) viewFindViewById2;
        RealTimeLiveData<OptionalHolder<SubdomainStatisticsViewModel.f>> realTimeLiveDataM12638f = m23279L().m12638f();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM12638f.observe(viewLifecycleOwner, new C6595n(new C6594m()));
        m23279L().m12639h(string3, str, str2);
    }
}
