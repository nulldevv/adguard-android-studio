package com.adguard.android.p298ui.fragment.statistics;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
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
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.statistics.AllApplicationsStatisticsFragment;
import com.adguard.android.p298ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;
import com.adguard.android.storage.DatePeriod;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingViewOrchestrator;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import java.util.ArrayList;
import java.util.List;
import p025C4.SingleChoiceDialogPackager;
import p025C4.SingleChoiceDialogPackager2;
import p026C5.OptionalHolder;
import p035D4.Recycler3;
import p046E5.Icon;
import p056F5.Localization;
import p139N8.Strings2;
import p145O4.PrimaryTransformStrategy;
import p152P1.BackButtonTelemetryTrackingFragment;
import p213V2.AllApplicationsStatisticsViewModel;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p337g.DatePeriodExtensions;
import p337g.StatisticsSortedByExtensions;
import p343g5.RealTimeLiveData;
import p343g5.SoftInputModeAssistant;
import p354h5.Animation;
import p406m2.RequestsStatsSummaryExtensions;
import p442p5.EndImage;
import p442p5.StartImage;
import p461r2.SearchQueryNormalization;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p530x5.MemCache;
import p539y4.Dialog;
import p557N4.AbstractC1350S;
import p557N4.C1384v;
import p557N4.CustomSettingsHandler;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.PlaceholderHandler;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.SearchHandlers;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002EFB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u001f\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010 R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010+R'\u00103\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010$\u001a\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006G"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;", "LP1/j;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/b;", "LV2/a$b;", "configurationHolder", "LN4/Q;", "Q", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "v", "()Z", "onDestroyView", "configuration", "sourceView", "S", "(LV2/a$b;Landroid/view/View;)V", "R", "LV2/a;", "m", "Le7/g;", "P", "()LV2/a;", "vm", "LF5/f;", "n", "O", "()LF5/f;", "localization", "Lx5/n;", "", "LE5/b;", "o", "N", "()Lx5/n;", "iconCache", "p", "LN4/Q;", "recyclerAssistant", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "q", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "searchView", "r", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "s", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "preloader", "Lg5/q;", "t", "Lg5/q;", "softInputModeAssistant", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AllApplicationsStatisticsFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 iconCache;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public ConstructLEIT searchView;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public AnimationView preloader;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a */
    /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$a;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;", "", "packageName", Action.NAME_ATTRIBUTE, "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V", "g", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "h", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6331a extends C1384v<C6331a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AllApplicationsStatisticsFragment f23115i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$a$a */
        /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AllApplicationsStatisticsFragment f23116e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f23117i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23118j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ long f23119k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ long f23120l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ long f23121m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AllApplicationsStatisticsFragment allApplicationsStatisticsFragment, String str, String str2, long j10, long j11, long j12) {
                super(3);
                this.f23116e = allApplicationsStatisticsFragment;
                this.f23117i = str;
                this.f23118j = str2;
                this.f23119k = j10;
                this.f23120l = j11;
                this.f23121m = j12;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22297c(AllApplicationsStatisticsFragment this$0, String packageName, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(packageName, "$packageName");
                int i10 = C7990f.f27670K;
                Bundle bundle = new Bundle();
                bundle.putString("package_name", packageName);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m22298b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                Icon icon = (Icon) this.f23116e.m22288N().m39907i(this.f23117i);
                StartImage.a.m37261b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                view.setMiddleTitle(this.f23118j);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setMiddleSummary(RequestsStatsSummaryExtensions.m34925a(context, this.f23116e.m22289O(), this.f23119k, this.f23120l, this.f23121m));
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final AllApplicationsStatisticsFragment allApplicationsStatisticsFragment = this.f23116e;
                final String str = this.f23117i;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AllApplicationsStatisticsFragment.C6331a.a.m22297c(allApplicationsStatisticsFragment, str, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m22298b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6331a(AllApplicationsStatisticsFragment allApplicationsStatisticsFragment, String packageName, String name, long j10, long j11, long j12) {
            super(new a(allApplicationsStatisticsFragment, packageName, name, j10, j11, j12), null, null, null, false, 30, null);
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(name, "name");
            this.f23115i = allApplicationsStatisticsFragment;
            this.packageName = packageName;
            this.name = name;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$b */
    /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$b;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6332b extends AbstractC1350S<C6332b> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$b$a */
        /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f23123e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m22299a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22299a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$b$b */
        /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$b;", "Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6332b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23124e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6332b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$b$c */
        /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$b;", "Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6332b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f23125e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6332b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6332b() {
            super(C7991g.f28390n4, a.f23123e, null, b.f23124e, c.f23125e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$c */
    /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LV2/a$b;", "holder", "Le7/E;", "c", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6333c extends Lambda implements Function1<OptionalHolder<AllApplicationsStatisticsViewModel.b>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TextView f23126e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f23127i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AllApplicationsStatisticsFragment f23128j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ View f23129k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ CollapsingView f23130l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$c$a */
        /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TextView f23131e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AllApplicationsStatisticsViewModel.b f23132i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f23133j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ View f23134k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TextView textView, AllApplicationsStatisticsViewModel.b bVar, View view, View view2) {
                super(0);
                this.f23131e = textView;
                this.f23132i = bVar;
                this.f23133j = view;
                this.f23134k = view2;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                TextView textView = this.f23131e;
                DatePeriod selectedDatePeriod = this.f23132i.getSelectedDatePeriod();
                Context context = this.f23133j.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                textView.setText(DatePeriodExtensions.m28733a(selectedDatePeriod, context));
                this.f23134k.setEnabled(true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6333c(TextView textView, View view, AllApplicationsStatisticsFragment allApplicationsStatisticsFragment, View view2, CollapsingView collapsingView) {
            super(1);
            this.f23126e = textView;
            this.f23127i = view;
            this.f23128j = allApplicationsStatisticsFragment;
            this.f23129k = view2;
            this.f23130l = collapsingView;
        }

        /* JADX INFO: renamed from: d */
        public static final void m22304d(AllApplicationsStatisticsFragment this$0, AllApplicationsStatisticsViewModel.b configuration, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(configuration, "$configuration");
            Intrinsics3.m34264d(view);
            this$0.m22292R(configuration, view);
        }

        /* JADX INFO: renamed from: e */
        public static final void m22305e(AllApplicationsStatisticsFragment this$0, AllApplicationsStatisticsViewModel.b configuration, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(configuration, "$configuration");
            Intrinsics3.m34264d(view);
            this$0.m22293S(configuration, view);
        }

        /* JADX INFO: renamed from: c */
        public final void m22306c(OptionalHolder<AllApplicationsStatisticsViewModel.b> holder) {
            Intrinsics3.m34267g(holder, "holder");
            final AllApplicationsStatisticsViewModel.b bVarM1363a = holder.m1363a();
            if (bVarM1363a == null) {
                return;
            }
            TextView textView = this.f23126e;
            final AllApplicationsStatisticsFragment allApplicationsStatisticsFragment = this.f23128j;
            textView.setOnClickListener(new View.OnClickListener() { // from class: l2.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AllApplicationsStatisticsFragment.C6333c.m22304d(allApplicationsStatisticsFragment, bVarM1363a, view);
                }
            });
            View view = this.f23127i;
            final AllApplicationsStatisticsFragment allApplicationsStatisticsFragment2 = this.f23128j;
            view.setOnClickListener(new View.OnClickListener() { // from class: l2.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AllApplicationsStatisticsFragment.C6333c.m22305e(allApplicationsStatisticsFragment2, bVarM1363a, view2);
                }
            });
            if (this.f23128j.recyclerAssistant != null) {
                RecyclerAssistant recyclerAssistant = this.f23128j.recyclerAssistant;
                if (recyclerAssistant != null) {
                    recyclerAssistant.m8658a();
                }
                TextView textView2 = this.f23126e;
                DatePeriod selectedDatePeriod = bVarM1363a.getSelectedDatePeriod();
                Context context = this.f23129k.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                textView2.setText(DatePeriodExtensions.m28733a(selectedDatePeriod, context));
                return;
            }
            AllApplicationsStatisticsFragment allApplicationsStatisticsFragment3 = this.f23128j;
            RecyclerView recyclerView = allApplicationsStatisticsFragment3.recyclerView;
            RecyclerView recyclerView2 = null;
            if (recyclerView == null) {
                Intrinsics3.m34284x("recyclerView");
                recyclerView = null;
            }
            allApplicationsStatisticsFragment3.recyclerAssistant = allApplicationsStatisticsFragment3.m22290Q(recyclerView, holder);
            Animation animation = Animation.f32811a;
            AnimationView animationView = this.f23128j.preloader;
            if (animationView == null) {
                Intrinsics3.m34284x("preloader");
                animationView = null;
            }
            RecyclerView recyclerView3 = this.f23128j.recyclerView;
            if (recyclerView3 == null) {
                Intrinsics3.m34284x("recyclerView");
            } else {
                recyclerView2 = recyclerView3;
            }
            View view2 = this.f23127i;
            animation.m29573n(animationView, new View[]{recyclerView2, view2, this.f23130l}, new a(this.f23126e, bVarM1363a, this.f23129k, view2));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<AllApplicationsStatisticsViewModel.b> optionalHolder) {
            m22306c(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$d */
    /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6334d implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f23135a;

        public C6334d(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f23135a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f23135a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f23135a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$e */
    /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6335e extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<AllApplicationsStatisticsViewModel.b> f23137i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$e$a */
        /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<AllApplicationsStatisticsViewModel.b> f23138e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AllApplicationsStatisticsFragment f23139i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<AllApplicationsStatisticsViewModel.b> optionalHolder, AllApplicationsStatisticsFragment allApplicationsStatisticsFragment) {
                super(1);
                this.f23138e = optionalHolder;
                this.f23139i = allApplicationsStatisticsFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                AllApplicationsStatisticsViewModel.b bVarM1363a = this.f23138e.m1363a();
                if (bVarM1363a == null) {
                    return;
                }
                List<AllApplicationsStatisticsViewModel.a> listM12163c = bVarM1363a.m12163c();
                AllApplicationsStatisticsFragment allApplicationsStatisticsFragment = this.f23139i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM12163c, 10));
                for (AllApplicationsStatisticsViewModel.a aVar : listM12163c) {
                    arrayList.add(new C6331a(allApplicationsStatisticsFragment, aVar.getPackageName(), aVar.getTitle(), aVar.getBlockedAds(), aVar.getBlockedTrackers(), aVar.getTotalRequests()));
                }
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$e$b */
        /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/U;", "Le7/E;", "a", "(LN4/U;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<SearchHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AllApplicationsStatisticsFragment f23140e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$e$b$a */
            /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "query", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, String, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f23141e = new a();

                public a() {
                    super(2);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean mo40893invoke(AbstractC1350S<?> filterWithNormalizedQuery, String query) {
                    Intrinsics3.m34267g(filterWithNormalizedQuery, "$this$filterWithNormalizedQuery");
                    Intrinsics3.m34267g(query, "query");
                    boolean z9 = false;
                    if (filterWithNormalizedQuery instanceof C6331a) {
                        C6331a c6331a = (C6331a) filterWithNormalizedQuery;
                        if (Strings2.m9014N(c6331a.getName(), query, true) || Strings2.m9014N(c6331a.getPackageName(), query, true)) {
                            z9 = true;
                        }
                    }
                    return Boolean.valueOf(z9);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$e$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/L;", "Le7/E;", "a", "(LN4/L;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11468b extends Lambda implements Function1<PlaceholderHandler, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11468b f23142e = new C11468b();

                public C11468b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m22310a(PlaceholderHandler placeholder) {
                    Intrinsics3.m34267g(placeholder, "$this$placeholder");
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PlaceholderHandler placeholderHandler) {
                    m22310a(placeholderHandler);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AllApplicationsStatisticsFragment allApplicationsStatisticsFragment) {
                super(1);
                this.f23140e = allApplicationsStatisticsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m22308a(SearchHandlers search) {
                Intrinsics3.m34267g(search, "$this$search");
                SearchQueryNormalization.m37725a(search, a.f23141e);
                search.m8672h(this.f23140e.new C6332b(), C11468b.f23142e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SearchHandlers searchHandlers) {
                m22308a(searchHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$e$c */
        /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/F;", "Le7/E;", "a", "(LN4/F;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<CustomSettingsHandler, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f23143e = new c();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$e$c$a */
            /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/F$a;", "Le7/E;", "a", "(LN4/F$a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<CustomSettingsHandler.a, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f23144e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m22312a(CustomSettingsHandler.a search) {
                    Intrinsics3.m34267g(search, "$this$search");
                    search.m8572c(PrimaryTransformStrategy.GetPrimary);
                    search.m8573d(true);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler.a aVar) {
                    m22312a(aVar);
                    return Unit.f31232a;
                }
            }

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m22311a(CustomSettingsHandler customSettings) {
                Intrinsics3.m34267g(customSettings, "$this$customSettings");
                customSettings.m8568i(PrimaryTransformStrategy.GetPrimary);
                customSettings.m8569j(true);
                customSettings.m8566g(a.f23144e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler customSettingsHandler) {
                m22311a(customSettingsHandler);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6335e(OptionalHolder<AllApplicationsStatisticsViewModel.b> optionalHolder) {
            super(1);
            this.f23137i = optionalHolder;
        }

        /* JADX INFO: renamed from: a */
        public final void m22307a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f23137i, AllApplicationsStatisticsFragment.this));
            ConstructLEIT constructLEIT = AllApplicationsStatisticsFragment.this.searchView;
            if (constructLEIT == null) {
                Intrinsics3.m34284x("searchView");
                constructLEIT = null;
            }
            linearRecycler.m8727z(constructLEIT, new b(AllApplicationsStatisticsFragment.this));
            linearRecycler.m8717p(c.f23143e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m22307a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$f */
    /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/storage/DatePeriod;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6336f extends Lambda implements Function1<SingleChoiceDialogPackager<DatePeriod>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AllApplicationsStatisticsViewModel.b f23145e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AllApplicationsStatisticsFragment f23146i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$f$a */
        /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/storage/DatePeriod;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<DatePeriod>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AllApplicationsStatisticsViewModel.b f23147e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AllApplicationsStatisticsFragment f23148i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "constructRTI", "Lcom/adguard/android/storage/DatePeriod;", TypedValues.Cycle.S_WAVE_PERIOD, "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/storage/DatePeriod;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11469a extends Lambda implements Function2<ConstructRTI, DatePeriod, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11469a f23149e = new C11469a();

                public C11469a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m22315a(ConstructRTI constructRTI, DatePeriod period) {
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
                    m22315a(constructRTI, datePeriod);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$f$a$b */
            /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/storage/DatePeriod;", TypedValues.Cycle.S_WAVE_PERIOD, "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/storage/DatePeriod;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<DatePeriod, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AllApplicationsStatisticsViewModel.b f23150e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AllApplicationsStatisticsFragment f23151i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(AllApplicationsStatisticsViewModel.b bVar, AllApplicationsStatisticsFragment allApplicationsStatisticsFragment) {
                    super(2);
                    this.f23150e = bVar;
                    this.f23151i = allApplicationsStatisticsFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m22316a(DatePeriod period, Dialog dialog) {
                    Intrinsics3.m34267g(period, "period");
                    Intrinsics3.m34267g(dialog, "dialog");
                    if (period == this.f23150e.getSelectedDatePeriod()) {
                        return;
                    }
                    this.f23151i.m22291P().m12154h(period);
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(DatePeriod datePeriod, Dialog dialog) {
                    m22316a(datePeriod, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AllApplicationsStatisticsViewModel.b bVar, AllApplicationsStatisticsFragment allApplicationsStatisticsFragment) {
                super(1);
                this.f23147e = bVar;
                this.f23148i = allApplicationsStatisticsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m22314a(Recycler3<DatePeriod> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(_Collections.m28194Z0(DatePeriod.getEntries()));
                recycler.m1800e(this.f23147e.getSelectedDatePeriod());
                recycler.m1798c(C11469a.f23149e);
                recycler.m1799d(new b(this.f23147e, this.f23148i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<DatePeriod> recycler3) {
                m22314a(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6336f(AllApplicationsStatisticsViewModel.b bVar, AllApplicationsStatisticsFragment allApplicationsStatisticsFragment) {
            super(1);
            this.f23145e = bVar;
            this.f23146i = allApplicationsStatisticsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m22313a(SingleChoiceDialogPackager<DatePeriod> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f28718EA);
            singleChoiceDialog.m1281o().m1315g(C7996l.f28761FA);
            singleChoiceDialog.m1356A(new a(this.f23145e, this.f23146i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<DatePeriod> singleChoiceDialogPackager) {
            m22313a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$g */
    /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6337g extends Lambda implements Function1<SingleChoiceDialogPackager<GroupedStatisticsSortedBy>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AllApplicationsStatisticsViewModel.b f23152e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AllApplicationsStatisticsFragment f23153i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$g$a */
        /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<GroupedStatisticsSortedBy>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AllApplicationsStatisticsViewModel.b f23154e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AllApplicationsStatisticsFragment f23155i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "constructRTI", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11470a extends Lambda implements Function2<ConstructRTI, GroupedStatisticsSortedBy, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11470a f23156e = new C11470a();

                public C11470a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m22319a(ConstructRTI constructRTI, GroupedStatisticsSortedBy sortedBy) {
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
                    m22319a(constructRTI, groupedStatisticsSortedBy);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$g$a$b */
            /* JADX INFO: compiled from: AllApplicationsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<GroupedStatisticsSortedBy, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AllApplicationsStatisticsViewModel.b f23157e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AllApplicationsStatisticsFragment f23158i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(AllApplicationsStatisticsViewModel.b bVar, AllApplicationsStatisticsFragment allApplicationsStatisticsFragment) {
                    super(2);
                    this.f23157e = bVar;
                    this.f23158i = allApplicationsStatisticsFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m22320a(GroupedStatisticsSortedBy sortedBy, Dialog dialog) {
                    Intrinsics3.m34267g(sortedBy, "sortedBy");
                    Intrinsics3.m34267g(dialog, "dialog");
                    if (sortedBy == this.f23157e.getSelectedSortedBy()) {
                        return;
                    }
                    this.f23158i.m22291P().m12155i(sortedBy);
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(GroupedStatisticsSortedBy groupedStatisticsSortedBy, Dialog dialog) {
                    m22320a(groupedStatisticsSortedBy, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AllApplicationsStatisticsViewModel.b bVar, AllApplicationsStatisticsFragment allApplicationsStatisticsFragment) {
                super(1);
                this.f23154e = bVar;
                this.f23155i = allApplicationsStatisticsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m22318a(Recycler3<GroupedStatisticsSortedBy> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(_Collections.m28194Z0(GroupedStatisticsSortedBy.getEntries()));
                recycler.m1800e(this.f23154e.getSelectedSortedBy());
                recycler.m1798c(C11470a.f23156e);
                recycler.m1799d(new b(this.f23154e, this.f23155i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<GroupedStatisticsSortedBy> recycler3) {
                m22318a(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6337g(AllApplicationsStatisticsViewModel.b bVar, AllApplicationsStatisticsFragment allApplicationsStatisticsFragment) {
            super(1);
            this.f23152e = bVar;
            this.f23153i = allApplicationsStatisticsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m22317a(SingleChoiceDialogPackager<GroupedStatisticsSortedBy> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f28889IA);
            singleChoiceDialog.m1281o().m1315g(C7996l.f28931JA);
            singleChoiceDialog.m1356A(new a(this.f23152e, this.f23153i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<GroupedStatisticsSortedBy> singleChoiceDialogPackager) {
            m22317a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$h */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6338h extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23159e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6338h(String str) {
            super(0);
            this.f23159e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f23159e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$i */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6339i extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23160e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6339i(String str) {
            super(0);
            this.f23160e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f23160e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$j */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6340j extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23161e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6340j(String str) {
            super(0);
            this.f23161e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f23161e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6341k extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f23162e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6341k(Fragment fragment) {
            super(0);
            this.f23162e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f23162e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$l */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6342l extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f23163e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6342l(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f23163e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f23163e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$m */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6343m extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f23164e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6343m(Lazy5 lazy5) {
            super(0);
            this.f23164e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f23164e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$n */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6344n extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f23165e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f23166i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6344n(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f23165e = interfaceC10177a;
            this.f23166i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f23165e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f23166i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public AllApplicationsStatisticsFragment() {
        C6340j c6340j = new C6340j(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6342l(new C6341k(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(AllApplicationsStatisticsViewModel.class), new C6343m(lazy5M27661a), new C6344n(null, lazy5M27661a), c6340j);
        DI di = DI.f41138a;
        this.localization = LazyJVM.m27662b(new C6338h(null));
        this.iconCache = LazyJVM.m27662b(new C6339i(null));
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final MemCache<String, Icon> m22288N() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public final Localization m22289O() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public final RecyclerAssistant m22290Q(RecyclerView recyclerView, OptionalHolder<AllApplicationsStatisticsViewModel.b> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6335e(configurationHolder), 2, null);
    }

    /* JADX INFO: renamed from: P */
    public final AllApplicationsStatisticsViewModel m22291P() {
        return (AllApplicationsStatisticsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: R */
    public final void m22292R(AllApplicationsStatisticsViewModel.b configuration, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activity, "Select the date period on the All statistics screen", null, sourceView, new C6336f(configuration, this), 4, null);
    }

    /* JADX INFO: renamed from: S */
    public final void m22293S(AllApplicationsStatisticsViewModel.b configuration, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activity, "Select the app statistics sorting for the All applications screen", null, sourceView, new C6337g(configuration, this), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28316d0, container, false);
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
        SoftInputModeAssistant softInputModeAssistant = this.softInputModeAssistant;
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        softInputModeAssistant.m29073A((RecyclerView) viewFindViewById);
        View viewFindViewById2 = view.findViewById(C7990f.f28132z8);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        this.searchView = (ConstructLEIT) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById3, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(C7990f.f28076u7);
        Intrinsics3.m34266f(viewFindViewById4, "findViewById(...)");
        this.preloader = (AnimationView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(C7990f.f27756R8);
        viewFindViewById5.setEnabled(false);
        TextView textView = (TextView) view.findViewById(C7990f.f28111x9);
        ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27961k2);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        RealTimeLiveData<OptionalHolder<AllApplicationsStatisticsViewModel.b>> realTimeLiveDataM12152f = m22291P().m12152f();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM12152f.observe(viewLifecycleOwner, new C6334d(new C6333c(textView, viewFindViewById5, this, view, collapsingView)));
        CollapsingViewOrchestrator collapsingViewOrchestrator = CollapsingViewOrchestrator.f25516a;
        ConstructLEIT constructLEIT2 = this.searchView;
        if (constructLEIT2 == null) {
            Intrinsics3.m34284x("searchView");
            constructLEIT2 = null;
        }
        ConstructLEIT constructLEIT3 = constructLEIT2;
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingViewOrchestrator.m24242a(collapsingView, constructLEIT3, constructLEIT, MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28078u9), Integer.valueOf(C7990f.f28111x9), Integer.valueOf(C7990f.f28132z8)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27961k2), Integer.valueOf(C7990f.f27972l2)))));
        m22291P().m12153g();
    }

    @Override // p255Z4.NavigationFragment
    /* JADX INFO: renamed from: v */
    public boolean mo14048v() {
        ConstructLEIT constructLEIT = this.searchView;
        if (constructLEIT == null) {
            Intrinsics3.m34284x("searchView");
            constructLEIT = null;
        }
        if (Intrinsics3.m34262b(constructLEIT.m24362t(), Boolean.TRUE)) {
            return true;
        }
        return super.mo14048v();
    }
}
