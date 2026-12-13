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
import com.adguard.android.p298ui.fragment.statistics.AllSubdomainsStatisticsFragment;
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
import p213V2.AllSubdomainsStatisticsViewModel;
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

/* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 A2\u00020\u0001:\u0002BCB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J/\u0010\"\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\"\u0010#J/\u0010$\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0012H\u0002¢\u0006\u0004\b$\u0010#R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006D"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;", "LP1/j;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/b;", "LV2/d$a;", "configurationHolder", "LN4/Q;", "O", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "v", "()Z", "onDestroyView", "", "companyName", "domain", "configuration", "sourceView", "Q", "(Ljava/lang/String;Ljava/lang/String;LV2/d$a;Landroid/view/View;)V", "P", "LV2/d;", "m", "Le7/g;", "N", "()LV2/d;", "vm", "LF5/f;", "n", "M", "()LF5/f;", "localization", "o", "LN4/Q;", "recyclerAssistant", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "p", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "searchView", "q", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "r", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "preloader", "Lg5/q;", "s", "Lg5/q;", "softInputModeAssistant", "t", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AllSubdomainsStatisticsFragment extends BackButtonTelemetryTrackingFragment {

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

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b */
    /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$b;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;", "", "companyName", "domain", "subdomain", "", "blockedAds", "blockedTrackers", "totalRequests", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJ)V", "g", "Ljava/lang/String;", "getCompanyName", "()Ljava/lang/String;", "h", "getDomain", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6372b extends C1384v<C6372b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String companyName;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String domain;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String subdomain;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AllSubdomainsStatisticsFragment f23305j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a */
        /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AllSubdomainsStatisticsFragment f23306e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f23307i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23308j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ long f23309k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ long f23310l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ long f23311m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ String f23312n;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "iconDrawable", "Le7/E;", "a", "(Landroid/graphics/drawable/Drawable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11478a extends Lambda implements Function1<Drawable, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ WeakReference<ConstructITI> f23313e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11478a(WeakReference<ConstructITI> weakReference) {
                    super(1);
                    this.f23313e = weakReference;
                }

                /* JADX INFO: renamed from: a */
                public final void m22423a(Drawable drawable) {
                    ConstructITI constructITI = this.f23313e.get();
                    if (constructITI != null) {
                        StartImage.a.m37261b(constructITI, drawable, false, 2, null);
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
                    m22423a(drawable);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment, String str, String str2, long j10, long j11, long j12, String str3) {
                super(3);
                this.f23306e = allSubdomainsStatisticsFragment;
                this.f23307i = str;
                this.f23308j = str2;
                this.f23309k = j10;
                this.f23310l = j11;
                this.f23311m = j12;
                this.f23312n = str3;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22421c(AllSubdomainsStatisticsFragment this$0, String subdomain, String domain, String companyName, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(subdomain, "$subdomain");
                Intrinsics3.m34267g(domain, "$domain");
                Intrinsics3.m34267g(companyName, "$companyName");
                int i10 = C7990f.f27908f4;
                Bundle bundle = new Bundle();
                bundle.putString("subdomain", subdomain);
                bundle.putString("domain", domain);
                bundle.putString("company name", companyName);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m22422b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                this.f23306e.m22416N().m12199f(this.f23307i, this.f23308j, new C11478a(new WeakReference(view)));
                view.setMiddleTitle(this.f23308j);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setMiddleSummary(RequestsStatsSummaryExtensions.m34925a(context, this.f23306e.m22414M(), this.f23309k, this.f23310l, this.f23311m));
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment = this.f23306e;
                final String str = this.f23308j;
                final String str2 = this.f23312n;
                final String str3 = this.f23307i;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.m
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AllSubdomainsStatisticsFragment.C6372b.a.m22421c(allSubdomainsStatisticsFragment, str, str2, str3, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m22422b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6372b(AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment, String companyName, String domain, String subdomain, long j10, long j11, long j12) {
            super(new a(allSubdomainsStatisticsFragment, companyName, subdomain, j10, j11, j12, domain), null, null, null, false, 30, null);
            Intrinsics3.m34267g(companyName, "companyName");
            Intrinsics3.m34267g(domain, "domain");
            Intrinsics3.m34267g(subdomain, "subdomain");
            this.f23305j = allSubdomainsStatisticsFragment;
            this.companyName = companyName;
            this.domain = domain;
            this.subdomain = subdomain;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getSubdomain() {
            return this.subdomain;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c */
    /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LV2/d$a;", "holder", "Le7/E;", "c", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6373c extends Lambda implements Function1<OptionalHolder<AllSubdomainsStatisticsViewModel.a>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f23314e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TextView f23315i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AllSubdomainsStatisticsFragment f23316j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ View f23317k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ CollapsingView f23318l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ String f23319m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ String f23320n;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c$a */
        /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TextView f23321e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AllSubdomainsStatisticsViewModel.a f23322i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f23323j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ View f23324k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TextView textView, AllSubdomainsStatisticsViewModel.a aVar, View view, View view2) {
                super(0);
                this.f23321e = textView;
                this.f23322i = aVar;
                this.f23323j = view;
                this.f23324k = view2;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                TextView textView = this.f23321e;
                DatePeriod selectedDatePeriod = this.f23322i.getSelectedDatePeriod();
                Context context = this.f23323j.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                textView.setText(DatePeriodExtensions.m28733a(selectedDatePeriod, context));
                this.f23324k.setEnabled(true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6373c(View view, TextView textView, AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment, View view2, CollapsingView collapsingView, String str, String str2) {
            super(1);
            this.f23314e = view;
            this.f23315i = textView;
            this.f23316j = allSubdomainsStatisticsFragment;
            this.f23317k = view2;
            this.f23318l = collapsingView;
            this.f23319m = str;
            this.f23320n = str2;
        }

        /* JADX INFO: renamed from: d */
        public static final void m22426d(AllSubdomainsStatisticsFragment this$0, String company, String domain, AllSubdomainsStatisticsViewModel.a configuration, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(company, "$company");
            Intrinsics3.m34267g(domain, "$domain");
            Intrinsics3.m34267g(configuration, "$configuration");
            Intrinsics3.m34264d(view);
            this$0.m22418Q(company, domain, configuration, view);
        }

        /* JADX INFO: renamed from: e */
        public static final void m22427e(AllSubdomainsStatisticsFragment this$0, String company, String domain, AllSubdomainsStatisticsViewModel.a configuration, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(company, "$company");
            Intrinsics3.m34267g(domain, "$domain");
            Intrinsics3.m34267g(configuration, "$configuration");
            Intrinsics3.m34264d(view);
            this$0.m22417P(company, domain, configuration, view);
        }

        /* JADX INFO: renamed from: c */
        public final void m22428c(OptionalHolder<AllSubdomainsStatisticsViewModel.a> holder) {
            Intrinsics3.m34267g(holder, "holder");
            final AllSubdomainsStatisticsViewModel.a aVarM1363a = holder.m1363a();
            if (aVarM1363a == null) {
                return;
            }
            View view = this.f23314e;
            final AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment = this.f23316j;
            final String str = this.f23319m;
            final String str2 = this.f23320n;
            view.setOnClickListener(new View.OnClickListener() { // from class: l2.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AllSubdomainsStatisticsFragment.C6373c.m22426d(allSubdomainsStatisticsFragment, str, str2, aVarM1363a, view2);
                }
            });
            TextView textView = this.f23315i;
            final AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment2 = this.f23316j;
            final String str3 = this.f23319m;
            final String str4 = this.f23320n;
            textView.setOnClickListener(new View.OnClickListener() { // from class: l2.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AllSubdomainsStatisticsFragment.C6373c.m22427e(allSubdomainsStatisticsFragment2, str3, str4, aVarM1363a, view2);
                }
            });
            if (this.f23316j.recyclerAssistant != null) {
                RecyclerAssistant recyclerAssistant = this.f23316j.recyclerAssistant;
                if (recyclerAssistant != null) {
                    recyclerAssistant.m8658a();
                }
                TextView textView2 = this.f23315i;
                DatePeriod selectedDatePeriod = aVarM1363a.getSelectedDatePeriod();
                Context context = this.f23317k.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                textView2.setText(DatePeriodExtensions.m28733a(selectedDatePeriod, context));
                return;
            }
            AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment3 = this.f23316j;
            RecyclerView recyclerView = allSubdomainsStatisticsFragment3.recyclerView;
            RecyclerView recyclerView2 = null;
            if (recyclerView == null) {
                Intrinsics3.m34284x("recyclerView");
                recyclerView = null;
            }
            allSubdomainsStatisticsFragment3.recyclerAssistant = allSubdomainsStatisticsFragment3.m22415O(recyclerView, holder);
            Animation animation = Animation.f32811a;
            AnimationView animationView = this.f23316j.preloader;
            if (animationView == null) {
                Intrinsics3.m34284x("preloader");
                animationView = null;
            }
            RecyclerView recyclerView3 = this.f23316j.recyclerView;
            if (recyclerView3 == null) {
                Intrinsics3.m34284x("recyclerView");
            } else {
                recyclerView2 = recyclerView3;
            }
            View view2 = this.f23314e;
            animation.m29573n(animationView, new View[]{recyclerView2, view2, this.f23318l}, new a(this.f23315i, aVarM1363a, this.f23317k, view2));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<AllSubdomainsStatisticsViewModel.a> optionalHolder) {
            m22428c(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$d */
    /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6374d implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f23325a;

        public C6374d(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f23325a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f23325a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f23325a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$e */
    /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6375e extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<AllSubdomainsStatisticsViewModel.a> f23327i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$e$a */
        /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<AllSubdomainsStatisticsViewModel.a> f23328e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AllSubdomainsStatisticsFragment f23329i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<AllSubdomainsStatisticsViewModel.a> optionalHolder, AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment) {
                super(1);
                this.f23328e = optionalHolder;
                this.f23329i = allSubdomainsStatisticsFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                AllSubdomainsStatisticsViewModel.a aVarM1363a = this.f23328e.m1363a();
                if (aVarM1363a == null) {
                    return;
                }
                List<DomainRequestsStatisticsData> listM12203b = aVarM1363a.m12203b();
                AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment = this.f23329i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM12203b, 10));
                for (DomainRequestsStatisticsData domainRequestsStatisticsData : listM12203b) {
                    ArrayList arrayList2 = arrayList;
                    arrayList2.add(new C6372b(allSubdomainsStatisticsFragment, aVarM1363a.getCompanyName(), aVarM1363a.getCompanyName(), domainRequestsStatisticsData.getDomain(), domainRequestsStatisticsData.getBlockedAds(), domainRequestsStatisticsData.getBlockedTrackers(), domainRequestsStatisticsData.getTotalRequests()));
                    arrayList = arrayList2;
                    aVarM1363a = aVarM1363a;
                }
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$e$b */
        /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/U;", "Le7/E;", "a", "(LN4/U;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<SearchHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f23330e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$e$b$a */
            /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "query", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, String, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f23331e = new a();

                public a() {
                    super(2);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean mo40893invoke(AbstractC1350S<?> filterWithNormalizedQuery, String query) {
                    Intrinsics3.m34267g(filterWithNormalizedQuery, "$this$filterWithNormalizedQuery");
                    Intrinsics3.m34267g(query, "query");
                    return Boolean.valueOf(filterWithNormalizedQuery instanceof C6372b ? Strings2.m9014N(((C6372b) filterWithNormalizedQuery).getSubdomain(), query, true) : false);
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m22430a(SearchHandlers search) {
                Intrinsics3.m34267g(search, "$this$search");
                SearchQueryNormalization.m37725a(search, a.f23331e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SearchHandlers searchHandlers) {
                m22430a(searchHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$e$c */
        /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/F;", "Le7/E;", "a", "(LN4/F;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<CustomSettingsHandler, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f23332e = new c();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$e$c$a */
            /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/F$a;", "Le7/E;", "a", "(LN4/F$a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<CustomSettingsHandler.a, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f23333e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m22433a(CustomSettingsHandler.a search) {
                    Intrinsics3.m34267g(search, "$this$search");
                    search.m8572c(PrimaryTransformStrategy.GetPrimary);
                    search.m8573d(true);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler.a aVar) {
                    m22433a(aVar);
                    return Unit.f31232a;
                }
            }

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m22432a(CustomSettingsHandler customSettings) {
                Intrinsics3.m34267g(customSettings, "$this$customSettings");
                customSettings.m8568i(PrimaryTransformStrategy.GetPrimary);
                customSettings.m8569j(true);
                customSettings.m8566g(a.f23333e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler customSettingsHandler) {
                m22432a(customSettingsHandler);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6375e(OptionalHolder<AllSubdomainsStatisticsViewModel.a> optionalHolder) {
            super(1);
            this.f23327i = optionalHolder;
        }

        /* JADX INFO: renamed from: a */
        public final void m22429a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f23327i, AllSubdomainsStatisticsFragment.this));
            ConstructLEIT constructLEIT = AllSubdomainsStatisticsFragment.this.searchView;
            if (constructLEIT == null) {
                Intrinsics3.m34284x("searchView");
                constructLEIT = null;
            }
            linearRecycler.m8727z(constructLEIT, b.f23330e);
            linearRecycler.m8717p(c.f23332e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m22429a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$f */
    /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/storage/DatePeriod;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6376f extends Lambda implements Function1<SingleChoiceDialogPackager<DatePeriod>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AllSubdomainsStatisticsViewModel.a f23334e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AllSubdomainsStatisticsFragment f23335i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f23336j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f23337k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$f$a */
        /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/storage/DatePeriod;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<DatePeriod>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AllSubdomainsStatisticsViewModel.a f23338e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AllSubdomainsStatisticsFragment f23339i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23340j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f23341k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "constructRTI", "Lcom/adguard/android/storage/DatePeriod;", TypedValues.Cycle.S_WAVE_PERIOD, "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/storage/DatePeriod;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11479a extends Lambda implements Function2<ConstructRTI, DatePeriod, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11479a f23342e = new C11479a();

                public C11479a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m22436a(ConstructRTI constructRTI, DatePeriod period) {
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
                    m22436a(constructRTI, datePeriod);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$f$a$b */
            /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/storage/DatePeriod;", TypedValues.Cycle.S_WAVE_PERIOD, "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/storage/DatePeriod;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<DatePeriod, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AllSubdomainsStatisticsViewModel.a f23343e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AllSubdomainsStatisticsFragment f23344i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f23345j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ String f23346k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(AllSubdomainsStatisticsViewModel.a aVar, AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment, String str, String str2) {
                    super(2);
                    this.f23343e = aVar;
                    this.f23344i = allSubdomainsStatisticsFragment;
                    this.f23345j = str;
                    this.f23346k = str2;
                }

                /* JADX INFO: renamed from: a */
                public final void m22437a(DatePeriod period, Dialog dialog) {
                    Intrinsics3.m34267g(period, "period");
                    Intrinsics3.m34267g(dialog, "dialog");
                    if (period == this.f23343e.getSelectedDatePeriod()) {
                        return;
                    }
                    this.f23344i.m22416N().m12200g(period, this.f23345j, this.f23346k);
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(DatePeriod datePeriod, Dialog dialog) {
                    m22437a(datePeriod, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AllSubdomainsStatisticsViewModel.a aVar, AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment, String str, String str2) {
                super(1);
                this.f23338e = aVar;
                this.f23339i = allSubdomainsStatisticsFragment;
                this.f23340j = str;
                this.f23341k = str2;
            }

            /* JADX INFO: renamed from: a */
            public final void m22435a(Recycler3<DatePeriod> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(_Collections.m28194Z0(DatePeriod.getEntries()));
                recycler.m1800e(this.f23338e.getSelectedDatePeriod());
                recycler.m1798c(C11479a.f23342e);
                recycler.m1799d(new b(this.f23338e, this.f23339i, this.f23340j, this.f23341k));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<DatePeriod> recycler3) {
                m22435a(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6376f(AllSubdomainsStatisticsViewModel.a aVar, AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment, String str, String str2) {
            super(1);
            this.f23334e = aVar;
            this.f23335i = allSubdomainsStatisticsFragment;
            this.f23336j = str;
            this.f23337k = str2;
        }

        /* JADX INFO: renamed from: a */
        public final void m22434a(SingleChoiceDialogPackager<DatePeriod> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f28718EA);
            singleChoiceDialog.m1281o().m1315g(C7996l.f28761FA);
            singleChoiceDialog.m1356A(new a(this.f23334e, this.f23335i, this.f23336j, this.f23337k));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<DatePeriod> singleChoiceDialogPackager) {
            m22434a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$g */
    /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6377g extends Lambda implements Function1<SingleChoiceDialogPackager<GroupedStatisticsSortedBy>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AllSubdomainsStatisticsViewModel.a f23347e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AllSubdomainsStatisticsFragment f23348i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f23349j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f23350k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$g$a */
        /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<GroupedStatisticsSortedBy>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AllSubdomainsStatisticsViewModel.a f23351e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AllSubdomainsStatisticsFragment f23352i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f23353j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f23354k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "constructRTI", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11480a extends Lambda implements Function2<ConstructRTI, GroupedStatisticsSortedBy, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11480a f23355e = new C11480a();

                public C11480a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m22440a(ConstructRTI constructRTI, GroupedStatisticsSortedBy sortedBy) {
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
                    m22440a(constructRTI, groupedStatisticsSortedBy);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$g$a$b */
            /* JADX INFO: compiled from: AllSubdomainsStatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<GroupedStatisticsSortedBy, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AllSubdomainsStatisticsViewModel.a f23356e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AllSubdomainsStatisticsFragment f23357i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f23358j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ String f23359k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(AllSubdomainsStatisticsViewModel.a aVar, AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment, String str, String str2) {
                    super(2);
                    this.f23356e = aVar;
                    this.f23357i = allSubdomainsStatisticsFragment;
                    this.f23358j = str;
                    this.f23359k = str2;
                }

                /* JADX INFO: renamed from: a */
                public final void m22441a(GroupedStatisticsSortedBy sortedBy, Dialog dialog) {
                    Intrinsics3.m34267g(sortedBy, "sortedBy");
                    Intrinsics3.m34267g(dialog, "dialog");
                    if (sortedBy == this.f23356e.getSortedBy()) {
                        return;
                    }
                    this.f23357i.m22416N().m12201h(sortedBy, this.f23358j, this.f23359k);
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(GroupedStatisticsSortedBy groupedStatisticsSortedBy, Dialog dialog) {
                    m22441a(groupedStatisticsSortedBy, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AllSubdomainsStatisticsViewModel.a aVar, AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment, String str, String str2) {
                super(1);
                this.f23351e = aVar;
                this.f23352i = allSubdomainsStatisticsFragment;
                this.f23353j = str;
                this.f23354k = str2;
            }

            /* JADX INFO: renamed from: a */
            public final void m22439a(Recycler3<GroupedStatisticsSortedBy> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(_Collections.m28194Z0(GroupedStatisticsSortedBy.getEntries()));
                recycler.m1800e(this.f23351e.getSortedBy());
                recycler.m1798c(C11480a.f23355e);
                recycler.m1799d(new b(this.f23351e, this.f23352i, this.f23353j, this.f23354k));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<GroupedStatisticsSortedBy> recycler3) {
                m22439a(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6377g(AllSubdomainsStatisticsViewModel.a aVar, AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment, String str, String str2) {
            super(1);
            this.f23347e = aVar;
            this.f23348i = allSubdomainsStatisticsFragment;
            this.f23349j = str;
            this.f23350k = str2;
        }

        /* JADX INFO: renamed from: a */
        public final void m22438a(SingleChoiceDialogPackager<GroupedStatisticsSortedBy> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f30246oB);
            singleChoiceDialog.m1356A(new a(this.f23347e, this.f23348i, this.f23349j, this.f23350k));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<GroupedStatisticsSortedBy> singleChoiceDialogPackager) {
            m22438a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$h */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6378h extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23360e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6378h(String str) {
            super(0);
            this.f23360e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f23360e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$i */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6379i extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23361e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6379i(String str) {
            super(0);
            this.f23361e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f23361e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6380j extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f23362e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6380j(Fragment fragment) {
            super(0);
            this.f23362e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f23362e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6381k extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f23363e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6381k(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f23363e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f23363e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$l */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6382l extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f23364e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6382l(Lazy5 lazy5) {
            super(0);
            this.f23364e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f23364e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$m */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6383m extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f23365e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f23366i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6383m(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f23365e = interfaceC10177a;
            this.f23366i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f23365e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f23366i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public AllSubdomainsStatisticsFragment() {
        C6379i c6379i = new C6379i(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6381k(new C6380j(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(AllSubdomainsStatisticsViewModel.class), new C6382l(lazy5M27661a), new C6383m(null, lazy5M27661a), c6379i);
        DI di = DI.f41138a;
        this.localization = LazyJVM.m27662b(new C6378h(null));
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public final Localization m22414M() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public final RecyclerAssistant m22415O(RecyclerView recyclerView, OptionalHolder<AllSubdomainsStatisticsViewModel.a> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6375e(configurationHolder), 2, null);
    }

    /* JADX INFO: renamed from: N */
    public final AllSubdomainsStatisticsViewModel m22416N() {
        return (AllSubdomainsStatisticsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: P */
    public final void m22417P(String companyName, String domain, AllSubdomainsStatisticsViewModel.a configuration, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activity, "Select the date period on the 'Subdomains statistics' screen", null, sourceView, new C6376f(configuration, this, companyName, domain), 4, null);
    }

    /* JADX INFO: renamed from: Q */
    public final void m22418Q(String companyName, String domain, AllSubdomainsStatisticsViewModel.a configuration, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activity, "Select the subdomains statistics sorting for the 'Subdomains Statistics' screen", null, sourceView, new C6377g(configuration, this, companyName, domain), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28337g0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.recyclerAssistant = null;
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        String string2;
        ConstructLEIT constructLEIT;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("company name")) == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("domain")) == null) {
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
        ConstructLEIT constructLEIT2 = (ConstructLEIT) view.findViewById(C7990f.f27961k2);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        View viewFindViewById5 = view.findViewById(C7990f.f27756R8);
        viewFindViewById5.setEnabled(false);
        TextView textView = (TextView) view.findViewById(C7990f.f28111x9);
        RealTimeLiveData<OptionalHolder<AllSubdomainsStatisticsViewModel.a>> realTimeLiveDataM12197d = m22416N().m12197d();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM12197d.observe(viewLifecycleOwner, new C6374d(new C6373c(viewFindViewById5, textView, this, view, collapsingView, string, string2)));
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
        m22416N().m12198e(string, string2);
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
