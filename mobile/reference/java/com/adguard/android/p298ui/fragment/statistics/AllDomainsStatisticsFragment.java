package com.adguard.android.p298ui.fragment.statistics;

import android.content.Context;
import android.graphics.drawable.Drawable;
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
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.statistics.AllDomainsStatisticsFragment;
import com.adguard.android.p298ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;
import com.adguard.android.storage.DatePeriod;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingViewOrchestrator;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p025C4.SingleChoiceDialogPackager;
import p025C4.SingleChoiceDialogPackager2;
import p026C5.OptionalHolder;
import p035D4.Recycler3;
import p056F5.Localization;
import p139N8.Strings2;
import p145O4.PrimaryTransformStrategy;
import p152P1.BackButtonTelemetryTrackingFragment;
import p213V2.AllDomainsStatisticsViewModel;
import p288c1.DomainRequestsStatisticsData;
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
import p539y4.Dialog;
import p557N4.AbstractC1350S;
import p557N4.C1384v;
import p557N4.CustomSettingsHandler;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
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

/* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 @2\u00020\u0001:\u0002ABB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J'\u0010!\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\"J'\u0010#\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b#\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006C"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/AllDomainsStatisticsFragment;", "LP1/j;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/b;", "LV2/c$a;", "configurationHolder", "LN4/Q;", "O", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "v", "()Z", "onDestroyView", "", "companyName", "configuration", "sourceView", "Q", "(Ljava/lang/String;LV2/c$a;Landroid/view/View;)V", "P", "LV2/c;", "m", "Le7/g;", "N", "()LV2/c;", "vm", "LF5/f;", "n", "M", "()LF5/f;", "localization", "o", "LN4/Q;", "recyclerAssistant", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "p", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "searchView", "q", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "r", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "preloader", "Lg5/q;", "s", "Lg5/q;", "softInputModeAssistant", "t", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AllDomainsStatisticsFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ConstructLEIT searchView;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public AnimationView preloader;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$b */
    /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/AllDomainsStatisticsFragment$b;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/AllDomainsStatisticsFragment;", "", "companyName", "domain", "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/AllDomainsStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V", "g", "Ljava/lang/String;", "getCompanyName", "()Ljava/lang/String;", "h", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6359b extends C1384v<C6359b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String companyName;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String domain;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AllDomainsStatisticsFragment f23240i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$b$a */
        /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AllDomainsStatisticsFragment f23241e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f23242i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23243j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ long f23244k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ long f23245l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ long f23246m;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "iconDrawable", "Le7/E;", "a", "(Landroid/graphics/drawable/Drawable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11475a extends Lambda implements Function1<Drawable, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ WeakReference<ConstructITI> f23247e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11475a(WeakReference<ConstructITI> weakReference) {
                    super(1);
                    this.f23247e = weakReference;
                }

                /* JADX INFO: renamed from: a */
                public final void m22384a(Drawable drawable) {
                    ConstructITI constructITI = this.f23247e.get();
                    if (constructITI != null) {
                        StartImage.a.m37261b(constructITI, drawable, false, 2, null);
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
                    m22384a(drawable);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AllDomainsStatisticsFragment allDomainsStatisticsFragment, String str, String str2, long j10, long j11, long j12) {
                super(3);
                this.f23241e = allDomainsStatisticsFragment;
                this.f23242i = str;
                this.f23243j = str2;
                this.f23244k = j10;
                this.f23245l = j11;
                this.f23246m = j12;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22382c(AllDomainsStatisticsFragment this$0, String domain, String companyName, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(domain, "$domain");
                Intrinsics3.m34267g(companyName, "$companyName");
                int i10 = C7990f.f27897e4;
                Bundle bundle = new Bundle();
                bundle.putString("domain", domain);
                bundle.putString("company name", companyName);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m22383b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                this.f23241e.m22377N().m12187f(this.f23242i, this.f23243j, new C11475a(new WeakReference(view)));
                view.setMiddleTitle(this.f23243j);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setMiddleSummary(RequestsStatsSummaryExtensions.m34925a(context, this.f23241e.m22375M(), this.f23244k, this.f23245l, this.f23246m));
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final AllDomainsStatisticsFragment allDomainsStatisticsFragment = this.f23241e;
                final String str = this.f23243j;
                final String str2 = this.f23242i;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.j
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AllDomainsStatisticsFragment.C6359b.a.m22382c(allDomainsStatisticsFragment, str, str2, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m22383b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6359b(AllDomainsStatisticsFragment allDomainsStatisticsFragment, String companyName, String domain, long j10, long j11, long j12) {
            super(new a(allDomainsStatisticsFragment, companyName, domain, j10, j11, j12), null, null, null, false, 30, null);
            Intrinsics3.m34267g(companyName, "companyName");
            Intrinsics3.m34267g(domain, "domain");
            this.f23240i = allDomainsStatisticsFragment;
            this.companyName = companyName;
            this.domain = domain;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$c */
    /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LV2/c$a;", "holder", "Le7/E;", "c", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6360c extends Lambda implements Function1<OptionalHolder<AllDomainsStatisticsViewModel.a>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f23248e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TextView f23249i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AllDomainsStatisticsFragment f23250j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ View f23251k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ CollapsingView f23252l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ String f23253m;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$c$a */
        /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TextView f23254e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AllDomainsStatisticsViewModel.a f23255i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f23256j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ View f23257k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TextView textView, AllDomainsStatisticsViewModel.a aVar, View view, View view2) {
                super(0);
                this.f23254e = textView;
                this.f23255i = aVar;
                this.f23256j = view;
                this.f23257k = view2;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                TextView textView = this.f23254e;
                DatePeriod selectedDatePeriod = this.f23255i.getSelectedDatePeriod();
                Context context = this.f23256j.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                textView.setText(DatePeriodExtensions.m28733a(selectedDatePeriod, context));
                this.f23257k.setEnabled(true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6360c(View view, TextView textView, AllDomainsStatisticsFragment allDomainsStatisticsFragment, View view2, CollapsingView collapsingView, String str) {
            super(1);
            this.f23248e = view;
            this.f23249i = textView;
            this.f23250j = allDomainsStatisticsFragment;
            this.f23251k = view2;
            this.f23252l = collapsingView;
            this.f23253m = str;
        }

        /* JADX INFO: renamed from: d */
        public static final void m22387d(AllDomainsStatisticsFragment this$0, String company, AllDomainsStatisticsViewModel.a configuration, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(company, "$company");
            Intrinsics3.m34267g(configuration, "$configuration");
            Intrinsics3.m34264d(view);
            this$0.m22379Q(company, configuration, view);
        }

        /* JADX INFO: renamed from: e */
        public static final void m22388e(AllDomainsStatisticsFragment this$0, String company, AllDomainsStatisticsViewModel.a configuration, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(company, "$company");
            Intrinsics3.m34267g(configuration, "$configuration");
            Intrinsics3.m34264d(view);
            this$0.m22378P(company, configuration, view);
        }

        /* JADX INFO: renamed from: c */
        public final void m22389c(OptionalHolder<AllDomainsStatisticsViewModel.a> holder) {
            Intrinsics3.m34267g(holder, "holder");
            final AllDomainsStatisticsViewModel.a aVarM1363a = holder.m1363a();
            if (aVarM1363a == null) {
                return;
            }
            View view = this.f23248e;
            final AllDomainsStatisticsFragment allDomainsStatisticsFragment = this.f23250j;
            final String str = this.f23253m;
            view.setOnClickListener(new View.OnClickListener() { // from class: l2.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AllDomainsStatisticsFragment.C6360c.m22387d(allDomainsStatisticsFragment, str, aVarM1363a, view2);
                }
            });
            TextView textView = this.f23249i;
            final AllDomainsStatisticsFragment allDomainsStatisticsFragment2 = this.f23250j;
            final String str2 = this.f23253m;
            textView.setOnClickListener(new View.OnClickListener() { // from class: l2.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AllDomainsStatisticsFragment.C6360c.m22388e(allDomainsStatisticsFragment2, str2, aVarM1363a, view2);
                }
            });
            if (this.f23250j.recyclerAssistant != null) {
                RecyclerAssistant recyclerAssistant = this.f23250j.recyclerAssistant;
                if (recyclerAssistant != null) {
                    recyclerAssistant.m8658a();
                }
                TextView textView2 = this.f23249i;
                DatePeriod selectedDatePeriod = aVarM1363a.getSelectedDatePeriod();
                Context context = this.f23251k.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                textView2.setText(DatePeriodExtensions.m28733a(selectedDatePeriod, context));
                return;
            }
            AllDomainsStatisticsFragment allDomainsStatisticsFragment3 = this.f23250j;
            RecyclerView recyclerView = allDomainsStatisticsFragment3.recyclerView;
            RecyclerView recyclerView2 = null;
            if (recyclerView == null) {
                Intrinsics3.m34284x("recyclerView");
                recyclerView = null;
            }
            allDomainsStatisticsFragment3.recyclerAssistant = allDomainsStatisticsFragment3.m22376O(recyclerView, holder);
            Animation animation = Animation.f32811a;
            AnimationView animationView = this.f23250j.preloader;
            if (animationView == null) {
                Intrinsics3.m34284x("preloader");
                animationView = null;
            }
            RecyclerView recyclerView3 = this.f23250j.recyclerView;
            if (recyclerView3 == null) {
                Intrinsics3.m34284x("recyclerView");
            } else {
                recyclerView2 = recyclerView3;
            }
            View view2 = this.f23248e;
            animation.m29573n(animationView, new View[]{recyclerView2, view2, this.f23252l}, new a(this.f23249i, aVarM1363a, this.f23251k, view2));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<AllDomainsStatisticsViewModel.a> optionalHolder) {
            m22389c(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$d */
    /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6361d implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f23258a;

        public C6361d(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f23258a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f23258a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f23258a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e */
    /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6362e extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<AllDomainsStatisticsViewModel.a> f23260i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$a */
        /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<AllDomainsStatisticsViewModel.a> f23261e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AllDomainsStatisticsFragment f23262i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<AllDomainsStatisticsViewModel.a> optionalHolder, AllDomainsStatisticsFragment allDomainsStatisticsFragment) {
                super(1);
                this.f23261e = optionalHolder;
                this.f23262i = allDomainsStatisticsFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                AllDomainsStatisticsViewModel.a aVarM1363a = this.f23261e.m1363a();
                if (aVarM1363a == null) {
                    return;
                }
                List<DomainRequestsStatisticsData> listM12191b = aVarM1363a.m12191b();
                AllDomainsStatisticsFragment allDomainsStatisticsFragment = this.f23262i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM12191b, 10));
                for (DomainRequestsStatisticsData domainRequestsStatisticsData : listM12191b) {
                    arrayList.add(new C6359b(allDomainsStatisticsFragment, aVarM1363a.getCompanyName(), domainRequestsStatisticsData.getDomain(), domainRequestsStatisticsData.getBlockedAds(), domainRequestsStatisticsData.getBlockedTrackers(), domainRequestsStatisticsData.getTotalRequests()));
                }
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$b */
        /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/U;", "Le7/E;", "a", "(LN4/U;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<SearchHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f23263e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$b$a */
            /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "query", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, String, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f23264e = new a();

                public a() {
                    super(2);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean mo40893invoke(AbstractC1350S<?> filterWithNormalizedQuery, String query) {
                    Intrinsics3.m34267g(filterWithNormalizedQuery, "$this$filterWithNormalizedQuery");
                    Intrinsics3.m34267g(query, "query");
                    return Boolean.valueOf(filterWithNormalizedQuery instanceof C6359b ? Strings2.m9014N(((C6359b) filterWithNormalizedQuery).getDomain(), query, true) : false);
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m22391a(SearchHandlers search) {
                Intrinsics3.m34267g(search, "$this$search");
                SearchQueryNormalization.m37725a(search, a.f23264e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SearchHandlers searchHandlers) {
                m22391a(searchHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$c */
        /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/F;", "Le7/E;", "a", "(LN4/F;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<CustomSettingsHandler, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f23265e = new c();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e$c$a */
            /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/F$a;", "Le7/E;", "a", "(LN4/F$a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<CustomSettingsHandler.a, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f23266e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m22394a(CustomSettingsHandler.a search) {
                    Intrinsics3.m34267g(search, "$this$search");
                    search.m8572c(PrimaryTransformStrategy.GetPrimary);
                    search.m8573d(true);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler.a aVar) {
                    m22394a(aVar);
                    return Unit.f31232a;
                }
            }

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m22393a(CustomSettingsHandler customSettings) {
                Intrinsics3.m34267g(customSettings, "$this$customSettings");
                customSettings.m8568i(PrimaryTransformStrategy.GetPrimary);
                customSettings.m8569j(true);
                customSettings.m8566g(a.f23266e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler customSettingsHandler) {
                m22393a(customSettingsHandler);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6362e(OptionalHolder<AllDomainsStatisticsViewModel.a> optionalHolder) {
            super(1);
            this.f23260i = optionalHolder;
        }

        /* JADX INFO: renamed from: a */
        public final void m22390a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f23260i, AllDomainsStatisticsFragment.this));
            ConstructLEIT constructLEIT = AllDomainsStatisticsFragment.this.searchView;
            if (constructLEIT == null) {
                Intrinsics3.m34284x("searchView");
                constructLEIT = null;
            }
            linearRecycler.m8727z(constructLEIT, b.f23263e);
            linearRecycler.m8717p(c.f23265e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m22390a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$f */
    /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/storage/DatePeriod;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6363f extends Lambda implements Function1<SingleChoiceDialogPackager<DatePeriod>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AllDomainsStatisticsViewModel.a f23267e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AllDomainsStatisticsFragment f23268i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f23269j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$f$a */
        /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/storage/DatePeriod;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<DatePeriod>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AllDomainsStatisticsViewModel.a f23270e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AllDomainsStatisticsFragment f23271i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23272j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "constructRTI", "Lcom/adguard/android/storage/DatePeriod;", TypedValues.Cycle.S_WAVE_PERIOD, "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/storage/DatePeriod;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11476a extends Lambda implements Function2<ConstructRTI, DatePeriod, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11476a f23273e = new C11476a();

                public C11476a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m22397a(ConstructRTI constructRTI, DatePeriod period) {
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
                    m22397a(constructRTI, datePeriod);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$f$a$b */
            /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/storage/DatePeriod;", TypedValues.Cycle.S_WAVE_PERIOD, "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/storage/DatePeriod;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<DatePeriod, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AllDomainsStatisticsViewModel.a f23274e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AllDomainsStatisticsFragment f23275i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f23276j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(AllDomainsStatisticsViewModel.a aVar, AllDomainsStatisticsFragment allDomainsStatisticsFragment, String str) {
                    super(2);
                    this.f23274e = aVar;
                    this.f23275i = allDomainsStatisticsFragment;
                    this.f23276j = str;
                }

                /* JADX INFO: renamed from: a */
                public final void m22398a(DatePeriod period, Dialog dialog) {
                    Intrinsics3.m34267g(period, "period");
                    Intrinsics3.m34267g(dialog, "dialog");
                    if (period == this.f23274e.getSelectedDatePeriod()) {
                        return;
                    }
                    this.f23275i.m22377N().m12188g(period, this.f23276j);
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(DatePeriod datePeriod, Dialog dialog) {
                    m22398a(datePeriod, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AllDomainsStatisticsViewModel.a aVar, AllDomainsStatisticsFragment allDomainsStatisticsFragment, String str) {
                super(1);
                this.f23270e = aVar;
                this.f23271i = allDomainsStatisticsFragment;
                this.f23272j = str;
            }

            /* JADX INFO: renamed from: a */
            public final void m22396a(Recycler3<DatePeriod> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(_Collections.m28194Z0(DatePeriod.getEntries()));
                recycler.m1800e(this.f23270e.getSelectedDatePeriod());
                recycler.m1798c(C11476a.f23273e);
                recycler.m1799d(new b(this.f23270e, this.f23271i, this.f23272j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<DatePeriod> recycler3) {
                m22396a(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6363f(AllDomainsStatisticsViewModel.a aVar, AllDomainsStatisticsFragment allDomainsStatisticsFragment, String str) {
            super(1);
            this.f23267e = aVar;
            this.f23268i = allDomainsStatisticsFragment;
            this.f23269j = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m22395a(SingleChoiceDialogPackager<DatePeriod> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f28718EA);
            singleChoiceDialog.m1281o().m1315g(C7996l.f28761FA);
            singleChoiceDialog.m1356A(new a(this.f23267e, this.f23268i, this.f23269j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<DatePeriod> singleChoiceDialogPackager) {
            m22395a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$g */
    /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6364g extends Lambda implements Function1<SingleChoiceDialogPackager<GroupedStatisticsSortedBy>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AllDomainsStatisticsViewModel.a f23277e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AllDomainsStatisticsFragment f23278i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f23279j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$g$a */
        /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<GroupedStatisticsSortedBy>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AllDomainsStatisticsViewModel.a f23280e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AllDomainsStatisticsFragment f23281i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23282j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "constructRTI", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11477a extends Lambda implements Function2<ConstructRTI, GroupedStatisticsSortedBy, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11477a f23283e = new C11477a();

                public C11477a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m22401a(ConstructRTI constructRTI, GroupedStatisticsSortedBy sortedBy) {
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
                    m22401a(constructRTI, groupedStatisticsSortedBy);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$g$a$b */
            /* JADX INFO: compiled from: AllDomainsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<GroupedStatisticsSortedBy, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AllDomainsStatisticsViewModel.a f23284e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AllDomainsStatisticsFragment f23285i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f23286j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(AllDomainsStatisticsViewModel.a aVar, AllDomainsStatisticsFragment allDomainsStatisticsFragment, String str) {
                    super(2);
                    this.f23284e = aVar;
                    this.f23285i = allDomainsStatisticsFragment;
                    this.f23286j = str;
                }

                /* JADX INFO: renamed from: a */
                public final void m22402a(GroupedStatisticsSortedBy sortedBy, Dialog dialog) {
                    Intrinsics3.m34267g(sortedBy, "sortedBy");
                    Intrinsics3.m34267g(dialog, "dialog");
                    if (sortedBy == this.f23284e.getSortedBy()) {
                        return;
                    }
                    this.f23285i.m22377N().m12189h(sortedBy, this.f23286j);
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(GroupedStatisticsSortedBy groupedStatisticsSortedBy, Dialog dialog) {
                    m22402a(groupedStatisticsSortedBy, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AllDomainsStatisticsViewModel.a aVar, AllDomainsStatisticsFragment allDomainsStatisticsFragment, String str) {
                super(1);
                this.f23280e = aVar;
                this.f23281i = allDomainsStatisticsFragment;
                this.f23282j = str;
            }

            /* JADX INFO: renamed from: a */
            public final void m22400a(Recycler3<GroupedStatisticsSortedBy> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(_Collections.m28194Z0(GroupedStatisticsSortedBy.getEntries()));
                recycler.m1800e(this.f23280e.getSortedBy());
                recycler.m1798c(C11477a.f23283e);
                recycler.m1799d(new b(this.f23280e, this.f23281i, this.f23282j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<GroupedStatisticsSortedBy> recycler3) {
                m22400a(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6364g(AllDomainsStatisticsViewModel.a aVar, AllDomainsStatisticsFragment allDomainsStatisticsFragment, String str) {
            super(1);
            this.f23277e = aVar;
            this.f23278i = allDomainsStatisticsFragment;
            this.f23279j = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m22399a(SingleChoiceDialogPackager<GroupedStatisticsSortedBy> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f29136O5);
            singleChoiceDialog.m1281o().m1315g(C7996l.f29178P5);
            singleChoiceDialog.m1356A(new a(this.f23277e, this.f23278i, this.f23279j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<GroupedStatisticsSortedBy> singleChoiceDialogPackager) {
            m22399a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$h */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6365h extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23287e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6365h(String str) {
            super(0);
            this.f23287e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f23287e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$i */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6366i extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23288e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6366i(String str) {
            super(0);
            this.f23288e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f23288e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6367j extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f23289e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6367j(Fragment fragment) {
            super(0);
            this.f23289e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f23289e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6368k extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f23290e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6368k(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f23290e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f23290e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$l */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6369l extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f23291e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6369l(Lazy5 lazy5) {
            super(0);
            this.f23291e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f23291e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$m */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6370m extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f23292e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f23293i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6370m(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f23292e = interfaceC10177a;
            this.f23293i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f23292e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f23293i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public AllDomainsStatisticsFragment() {
        C6366i c6366i = new C6366i(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6368k(new C6367j(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(AllDomainsStatisticsViewModel.class), new C6369l(lazy5M27661a), new C6370m(null, lazy5M27661a), c6366i);
        DI di = DI.f41138a;
        this.localization = LazyJVM.m27662b(new C6365h(null));
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public final Localization m22375M() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public final RecyclerAssistant m22376O(RecyclerView recyclerView, OptionalHolder<AllDomainsStatisticsViewModel.a> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6362e(configurationHolder), 2, null);
    }

    /* JADX INFO: renamed from: N */
    public final AllDomainsStatisticsViewModel m22377N() {
        return (AllDomainsStatisticsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: P */
    public final void m22378P(String companyName, AllDomainsStatisticsViewModel.a configuration, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activity, "Select the date period on the 'All domains statistics' screen", null, sourceView, new C6363f(configuration, this, companyName), 4, null);
    }

    /* JADX INFO: renamed from: Q */
    public final void m22379Q(String companyName, AllDomainsStatisticsViewModel.a configuration, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activity, "Select the domains statistics sorting for the 'All domains Statistics' screen", null, sourceView, new C6364g(configuration, this, companyName), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28330f0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.recyclerAssistant = null;
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        ConstructLEIT constructLEIT;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("company name")) == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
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
        ConstructLEIT constructLEIT2 = (ConstructLEIT) view.findViewById(C7990f.f27961k2);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        RealTimeLiveData<OptionalHolder<AllDomainsStatisticsViewModel.a>> realTimeLiveDataM12185d = m22377N().m12185d();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM12185d.observe(viewLifecycleOwner, new C6361d(new C6360c(viewFindViewById5, textView, this, view, collapsingView, string)));
        CollapsingViewOrchestrator collapsingViewOrchestrator = CollapsingViewOrchestrator.f25516a;
        ConstructLEIT constructLEIT3 = this.searchView;
        if (constructLEIT3 == null) {
            Intrinsics3.m34284x("searchView");
            constructLEIT = null;
        } else {
            constructLEIT = constructLEIT3;
        }
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingViewOrchestrator.m24242a(collapsingView, constructLEIT, constructLEIT2, MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28078u9), Integer.valueOf(C7990f.f28111x9), Integer.valueOf(C7990f.f28132z8)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27961k2), Integer.valueOf(C7990f.f27972l2)))));
        m22377N().m12186e(string);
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
