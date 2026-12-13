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
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.statistics.StatisticsFragment;
import com.adguard.android.p298ui.view.ConstructTTS;
import com.adguard.android.p298ui.view.ConstructTTTS;
import com.adguard.android.p298ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;
import com.adguard.android.p298ui.viewmodel.statistics.support.NetworkTypeForUI;
import com.adguard.android.storage.DatePeriod;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.chart.ChartView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITIDI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p025C4.SingleChoiceDialogPackager;
import p025C4.SingleChoiceDialogPackager2;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.Recycler3;
import p046E5.Icon;
import p053F2.SelectedItem2;
import p053F2.SelectedItem3;
import p056F5.Localization;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p213V2.StatisticsViewModel;
import p223W2.AppStatisticsToShow;
import p223W2.CompanyStatisticsToShow;
import p253Z2.DataConverters;
import p255Z4.NavigationFragment;
import p255Z4.NavigationTelemetryTrackingFragment;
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
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p442p5.EndImage;
import p442p5.MiddleImage;
import p442p5.StartImage;
import p461r2.C10056a;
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
import p539y4.DialogInterface;
import p540y5.DataConverter;
import p544z.EventRefererPage;
import p550z5.InformationQuantityConverter;
import p557N4.AbstractC1350S;
import p557N4.C1333A;
import p557N4.C1381s;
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

/* JADX INFO: compiled from: StatisticsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001:\u0014nopqrstuvwRZ_dhkxyz{B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010\u000eJ_\u00103\u001a\u00020\f*\u00020$2\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u00020&\u0012\b\u0012\u00060'R\u00020\u00000%2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020&0\u00042\n\u0010/\u001a\u00060-R\u00020.2\n\u00102\u001a\u000600R\u000201H\u0002¢\u0006\u0004\b3\u00104J_\u00107\u001a\u00020\f*\u0002052\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u000206\u0012\b\u0012\u00060'R\u00020\u00000%2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\f\u0010,\u001a\b\u0012\u0004\u0012\u0002060\u00042\n\u0010/\u001a\u00060-R\u00020.2\n\u00102\u001a\u000600R\u000201H\u0002¢\u0006\u0004\b7\u00108J%\u0010<\u001a\u00020\f*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:092\u0006\u0010;\u001a\u00020\u0005H\u0002¢\u0006\u0004\b<\u0010=J%\u0010>\u001a\u00020\f*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:092\u0006\u0010;\u001a\u00020\u0005H\u0002¢\u0006\u0004\b>\u0010=J%\u0010?\u001a\u00020\f*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:092\u0006\u0010;\u001a\u00020\u0005H\u0002¢\u0006\u0004\b?\u0010=J%\u0010@\u001a\u00020\f*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:092\u0006\u0010;\u001a\u00020\u0005H\u0002¢\u0006\u0004\b@\u0010=J-\u0010G\u001a\u0004\u0018\u00010\n2\u0006\u0010B\u001a\u00020A2\b\u0010D\u001a\u0004\u0018\u00010C2\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bG\u0010HJ!\u0010J\u001a\u00020\f2\u0006\u0010I\u001a\u00020\n2\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bJ\u0010KJ\u000f\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\fH\u0016¢\u0006\u0004\bO\u0010\u0003J\u000f\u0010P\u001a\u00020\fH\u0016¢\u0006\u0004\bP\u0010\u0003R\u001b\u0010V\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR'\u0010]\u001a\u000e\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00020Y0W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010S\u001a\u0004\b[\u0010\\R\u001b\u0010b\u001a\u00020^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010S\u001a\u0004\b`\u0010aR\u0016\u0010f\u001a\u00020c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010j\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010m\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010l¨\u0006|"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "LZ4/m;", "<init>", "()V", "LC5/b;", "LV2/m$j;", "configurationHolder", "LN4/Q;", "e0", "(LC5/b;)LN4/Q;", "Landroid/view/View;", "option", "Le7/E;", "h0", "(Landroid/view/View;)V", "Landroid/widget/ImageView;", "datePeriodOption", "f0", "(Landroid/widget/ImageView;LC5/b;)V", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "sourceView", "m0", "(Lcom/adguard/android/storage/DatePeriod;Landroid/view/View;)V", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;", "entityType", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "selectedNetworkType", "n0", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Landroid/view/View;)V", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "selectedStatisticsSortedBy", "k0", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Landroid/view/View;)V", "l0", "j0", "Lcom/adguard/android/ui/view/ConstructTTTS;", "", "LF2/g;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$e;", "itemsWithChartConfiguration", "LC5/a;", "", "openedHolder", "selectedHolder", "LN4/P$b;", "LN4/P;", "adapterAssistant", "LN4/e0$a;", "LN4/e0;", "viewHolderAssistant", "d0", "(Lcom/adguard/android/ui/view/ConstructTTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V", "Lcom/adguard/android/ui/view/ConstructTTS;", "LF2/f;", "c0", "(Lcom/adguard/android/ui/view/ConstructTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V", "", "LN4/S;", "configuration", "X", "(Ljava/util/List;LV2/m$j;)V", "U", "W", "V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "Y", "()Lz/e;", "onResume", "onDestroyView", "LV2/m;", "k", "Le7/g;", "b0", "()LV2/m;", "vm", "Lx5/n;", "", "LE5/b;", "l", "Z", "()Lx5/n;", "iconCache", "LF5/f;", "m", "a0", "()LF5/f;", "localization", "Landroidx/recyclerview/widget/RecyclerView;", "n", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "o", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "progress", "p", "LN4/Q;", "recyclerAssistant", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "q", "r", "s", "t", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StatisticsFragment extends NavigationTelemetryTrackingFragment {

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

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$A */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6544A extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$A$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ StatisticsFragment f24281e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$A$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: StatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11536a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ StatisticsFragment f24282e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11536a(StatisticsFragment statisticsFragment) {
                    super(1);
                    this.f24282e = statisticsFragment;
                }

                /* JADX INFO: renamed from: c */
                public static final void m23135c(StatisticsFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    this$0.m23123b0().m12531j();
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m23136b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f28589BA);
                    final StatisticsFragment statisticsFragment = this.f24282e;
                    negative.m1757e(new DialogInterface.b() { // from class: l2.G0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            StatisticsFragment.C6544A.a.C11536a.m23135c(statisticsFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m23136b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$A$a$b */
            /* JADX INFO: compiled from: StatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f24283e = new b();

                public b() {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(StatisticsFragment statisticsFragment) {
                super(1);
                this.f24281e = statisticsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m23133a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1774w(true);
                buttons.m1769m(new C11536a(this.f24281e));
                buttons.m1761c(b.f24283e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m23133a(buttons3);
                return Unit.f31232a;
            }
        }

        public C6544A() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m23132a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f28675DA);
            defaultDialog.m1281o().m1315g(C7996l.f28632CA);
            defaultDialog.m1296A(new a(StatisticsFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m23132a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$B */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6545B extends Lambda implements Function1<SingleChoiceDialogPackager<GroupedStatisticsSortedBy>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ GroupedStatisticsSortedBy f24284e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StatisticsFragment f24285i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$B$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<GroupedStatisticsSortedBy>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ GroupedStatisticsSortedBy f24286e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ StatisticsFragment f24287i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$B$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: StatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "constructRTI", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11537a extends Lambda implements Function2<ConstructRTI, GroupedStatisticsSortedBy, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11537a f24288e = new C11537a();

                public C11537a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m23139a(ConstructRTI constructRTI, GroupedStatisticsSortedBy sortedBy) {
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
                    m23139a(constructRTI, groupedStatisticsSortedBy);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$B$a$b */
            /* JADX INFO: compiled from: StatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<GroupedStatisticsSortedBy, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ GroupedStatisticsSortedBy f24289e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ StatisticsFragment f24290i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(GroupedStatisticsSortedBy groupedStatisticsSortedBy, StatisticsFragment statisticsFragment) {
                    super(2);
                    this.f24289e = groupedStatisticsSortedBy;
                    this.f24290i = statisticsFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m23140a(GroupedStatisticsSortedBy sortedBy, Dialog dialog) {
                    Intrinsics3.m34267g(sortedBy, "sortedBy");
                    Intrinsics3.m34267g(dialog, "dialog");
                    if (sortedBy == this.f24289e) {
                        return;
                    }
                    this.f24290i.m23123b0().m12528A(sortedBy);
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(GroupedStatisticsSortedBy groupedStatisticsSortedBy, Dialog dialog) {
                    m23140a(groupedStatisticsSortedBy, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(GroupedStatisticsSortedBy groupedStatisticsSortedBy, StatisticsFragment statisticsFragment) {
                super(1);
                this.f24286e = groupedStatisticsSortedBy;
                this.f24287i = statisticsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m23138a(Recycler3<GroupedStatisticsSortedBy> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(_Arrays.m28519y0(GroupedStatisticsSortedBy.values()));
                recycler.m1800e(this.f24286e);
                recycler.m1798c(C11537a.f24288e);
                recycler.m1799d(new b(this.f24286e, this.f24287i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<GroupedStatisticsSortedBy> recycler3) {
                m23138a(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6545B(GroupedStatisticsSortedBy groupedStatisticsSortedBy, StatisticsFragment statisticsFragment) {
            super(1);
            this.f24284e = groupedStatisticsSortedBy;
            this.f24285i = statisticsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m23137a(SingleChoiceDialogPackager<GroupedStatisticsSortedBy> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f28889IA);
            singleChoiceDialog.m1281o().m1315g(C7996l.f28931JA);
            singleChoiceDialog.m1356A(new a(this.f24284e, this.f24285i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<GroupedStatisticsSortedBy> singleChoiceDialogPackager) {
            m23137a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$C */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6546C extends Lambda implements Function1<SingleChoiceDialogPackager<GroupedStatisticsSortedBy>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ GroupedStatisticsSortedBy f24291e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StatisticsFragment f24292i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$C$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<GroupedStatisticsSortedBy>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ GroupedStatisticsSortedBy f24293e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ StatisticsFragment f24294i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$C$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: StatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "constructRTI", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11538a extends Lambda implements Function2<ConstructRTI, GroupedStatisticsSortedBy, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11538a f24295e = new C11538a();

                public C11538a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m23143a(ConstructRTI constructRTI, GroupedStatisticsSortedBy sortedBy) {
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
                    m23143a(constructRTI, groupedStatisticsSortedBy);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$C$a$b */
            /* JADX INFO: compiled from: StatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "sortedBy", "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<GroupedStatisticsSortedBy, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ GroupedStatisticsSortedBy f24296e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ StatisticsFragment f24297i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(GroupedStatisticsSortedBy groupedStatisticsSortedBy, StatisticsFragment statisticsFragment) {
                    super(2);
                    this.f24296e = groupedStatisticsSortedBy;
                    this.f24297i = statisticsFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m23144a(GroupedStatisticsSortedBy sortedBy, Dialog dialog) {
                    Intrinsics3.m34267g(sortedBy, "sortedBy");
                    Intrinsics3.m34267g(dialog, "dialog");
                    if (sortedBy == this.f24296e) {
                        return;
                    }
                    this.f24297i.m23123b0().m12529B(sortedBy);
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(GroupedStatisticsSortedBy groupedStatisticsSortedBy, Dialog dialog) {
                    m23144a(groupedStatisticsSortedBy, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(GroupedStatisticsSortedBy groupedStatisticsSortedBy, StatisticsFragment statisticsFragment) {
                super(1);
                this.f24293e = groupedStatisticsSortedBy;
                this.f24294i = statisticsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m23142a(Recycler3<GroupedStatisticsSortedBy> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(_Arrays.m28519y0(GroupedStatisticsSortedBy.values()));
                recycler.m1800e(this.f24293e);
                recycler.m1798c(C11538a.f24295e);
                recycler.m1799d(new b(this.f24293e, this.f24294i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<GroupedStatisticsSortedBy> recycler3) {
                m23142a(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6546C(GroupedStatisticsSortedBy groupedStatisticsSortedBy, StatisticsFragment statisticsFragment) {
            super(1);
            this.f24291e = groupedStatisticsSortedBy;
            this.f24292i = statisticsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m23141a(SingleChoiceDialogPackager<GroupedStatisticsSortedBy> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f28973KA);
            singleChoiceDialog.m1281o().m1315g(C7996l.f29015LA);
            singleChoiceDialog.m1356A(new a(this.f24291e, this.f24292i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<GroupedStatisticsSortedBy> singleChoiceDialogPackager) {
            m23141a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$D */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/storage/DatePeriod;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6547D extends Lambda implements Function1<SingleChoiceDialogPackager<DatePeriod>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DatePeriod f24298e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StatisticsFragment f24299i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$D$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/storage/DatePeriod;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<DatePeriod>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DatePeriod f24300e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ StatisticsFragment f24301i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$D$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: StatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "constructRTI", "Lcom/adguard/android/storage/DatePeriod;", TypedValues.Cycle.S_WAVE_PERIOD, "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/storage/DatePeriod;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11539a extends Lambda implements Function2<ConstructRTI, DatePeriod, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11539a f24302e = new C11539a();

                public C11539a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m23147a(ConstructRTI constructRTI, DatePeriod period) {
                    Intrinsics3.m34267g(constructRTI, "constructRTI");
                    Intrinsics3.m34267g(period, "period");
                    Context context = constructRTI.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    String strM28733a = DatePeriodExtensions.m28733a(period, context);
                    constructRTI.setMiddleTitle(strM28733a);
                    constructRTI.setCompoundButtonTalkback(strM28733a);
                    EndImage.a.m37252a(constructRTI, LongRangeExtensions.m34910a(period), false, 2, null);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(ConstructRTI constructRTI, DatePeriod datePeriod) {
                    m23147a(constructRTI, datePeriod);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$D$a$b */
            /* JADX INFO: compiled from: StatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/storage/DatePeriod;", TypedValues.Cycle.S_WAVE_PERIOD, "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/storage/DatePeriod;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<DatePeriod, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DatePeriod f24303e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ StatisticsFragment f24304i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(DatePeriod datePeriod, StatisticsFragment statisticsFragment) {
                    super(2);
                    this.f24303e = datePeriod;
                    this.f24304i = statisticsFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m23148a(DatePeriod period, Dialog dialog) {
                    Intrinsics3.m34267g(period, "period");
                    Intrinsics3.m34267g(dialog, "dialog");
                    if (period == this.f24303e) {
                        return;
                    }
                    this.f24304i.m23123b0().m12546z(period);
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(DatePeriod datePeriod, Dialog dialog) {
                    m23148a(datePeriod, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DatePeriod datePeriod, StatisticsFragment statisticsFragment) {
                super(1);
                this.f24300e = datePeriod;
                this.f24301i = statisticsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m23146a(Recycler3<DatePeriod> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(_Arrays.m28519y0(DatePeriod.values()));
                recycler.m1800e(this.f24300e);
                recycler.m1798c(C11539a.f24302e);
                recycler.m1799d(new b(this.f24300e, this.f24301i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<DatePeriod> recycler3) {
                m23146a(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6547D(DatePeriod datePeriod, StatisticsFragment statisticsFragment) {
            super(1);
            this.f24298e = datePeriod;
            this.f24299i = statisticsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m23145a(SingleChoiceDialogPackager<DatePeriod> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f28718EA);
            singleChoiceDialog.m1281o().m1315g(C7996l.f28761FA);
            singleChoiceDialog.m1356A(new a(this.f24298e, this.f24299i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<DatePeriod> singleChoiceDialogPackager) {
            m23145a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$E */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6548E extends Lambda implements Function1<SingleChoiceDialogPackager<NetworkTypeForUI>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ NetworkTypeForUI f24305e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ EnumC6575t f24306i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ StatisticsFragment f24307j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$E$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<NetworkTypeForUI>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ NetworkTypeForUI f24308e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ EnumC6575t f24309i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ StatisticsFragment f24310j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$E$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: StatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "constructRTI", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "networkType", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11540a extends Lambda implements Function2<ConstructRTI, NetworkTypeForUI, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11540a f24311e = new C11540a();

                public C11540a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m23151a(ConstructRTI constructRTI, NetworkTypeForUI networkType) {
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
                    m23151a(constructRTI, networkTypeForUI);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$E$a$b */
            /* JADX INFO: compiled from: StatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "networkType", "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<NetworkTypeForUI, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ NetworkTypeForUI f24312e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ EnumC6575t f24313i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ StatisticsFragment f24314j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$E$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: StatisticsFragment.kt */
                @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                public /* synthetic */ class C11541a {

                    /* JADX INFO: renamed from: a */
                    public static final /* synthetic */ int[] f24315a;

                    static {
                        int[] iArr = new int[EnumC6575t.values().length];
                        try {
                            iArr[EnumC6575t.Requests.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[EnumC6575t.DataUsage.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[EnumC6575t.Dns.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        f24315a = iArr;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(NetworkTypeForUI networkTypeForUI, EnumC6575t enumC6575t, StatisticsFragment statisticsFragment) {
                    super(2);
                    this.f24312e = networkTypeForUI;
                    this.f24313i = enumC6575t;
                    this.f24314j = statisticsFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m23152a(NetworkTypeForUI networkType, Dialog dialog) {
                    Intrinsics3.m34267g(networkType, "networkType");
                    Intrinsics3.m34267g(dialog, "dialog");
                    if (networkType == this.f24312e) {
                        return;
                    }
                    int i10 = C11541a.f24315a[this.f24313i.ordinal()];
                    if (i10 == 1) {
                        this.f24314j.m23123b0().m12545y(networkType);
                    } else if (i10 == 2) {
                        this.f24314j.m23123b0().m12543w(networkType);
                    } else if (i10 == 3) {
                        this.f24314j.m23123b0().m12544x(networkType);
                    }
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(NetworkTypeForUI networkTypeForUI, Dialog dialog) {
                    m23152a(networkTypeForUI, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(NetworkTypeForUI networkTypeForUI, EnumC6575t enumC6575t, StatisticsFragment statisticsFragment) {
                super(1);
                this.f24308e = networkTypeForUI;
                this.f24309i = enumC6575t;
                this.f24310j = statisticsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m23150a(Recycler3<NetworkTypeForUI> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(_Arrays.m28519y0(NetworkTypeForUI.values()));
                recycler.m1800e(this.f24308e);
                recycler.m1798c(C11540a.f24311e);
                recycler.m1799d(new b(this.f24308e, this.f24309i, this.f24310j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<NetworkTypeForUI> recycler3) {
                m23150a(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6548E(NetworkTypeForUI networkTypeForUI, EnumC6575t enumC6575t, StatisticsFragment statisticsFragment) {
            super(1);
            this.f24305e = networkTypeForUI;
            this.f24306i = enumC6575t;
            this.f24307j = statisticsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m23149a(SingleChoiceDialogPackager<NetworkTypeForUI> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f28804GA);
            singleChoiceDialog.m1281o().m1315g(C7996l.f28847HA);
            singleChoiceDialog.m1356A(new a(this.f24305e, this.f24306i, this.f24307j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<NetworkTypeForUI> singleChoiceDialogPackager) {
            m23149a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$F */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6549F extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24316e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6549F(String str) {
            super(0);
            this.f24316e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f24316e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$G */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6550G extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24317e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6550G(String str) {
            super(0);
            this.f24317e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f24317e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$H */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6551H extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24318e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6551H(String str) {
            super(0);
            this.f24318e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f24318e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$I */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6552I extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f24319e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6552I(Fragment fragment) {
            super(0);
            this.f24319e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f24319e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$J */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6553J extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f24320e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6553J(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f24320e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f24320e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$K */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6554K extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f24321e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6554K(Lazy5 lazy5) {
            super(0);
            this.f24321e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f24321e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$L */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6555L extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f24322e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f24323i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6555L(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f24322e = interfaceC10177a;
            this.f24323i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f24322e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f24323i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$a */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u00060\u0006R\u00020\u00020\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R!\u0010\u0007\u001a\f\u0012\b\u0012\u00060\u0006R\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a;", "LN4/s;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "LW2/b;", "applicationStatistic", "", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$l;", "appCompanies", "LC5/a;", "", "openedHolder", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LW2/b;Ljava/util/List;LC5/a;)V", "g", "LW2/b;", IntegerTokenConverter.CONVERTER_KEY, "()LW2/b;", "h", "Ljava/util/List;", "getAppCompanies", "()Ljava/util/List;", "LC5/a;", "getOpenedHolder", "()LC5/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6556a extends C1381s<C6556a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final AppStatisticsToShow applicationStatistic;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final List<C6567l> appCompanies;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ StatisticsFragment f24327j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITIDI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ StatisticsFragment f24328e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppStatisticsToShow f24329i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f24330j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ List<C6567l> f24331k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: StatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11542a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ StatisticsFragment f24332e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AppStatisticsToShow f24333i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11542a(StatisticsFragment statisticsFragment, AppStatisticsToShow appStatisticsToShow) {
                    super(0);
                    this.f24332e = statisticsFragment;
                    this.f24333i = appStatisticsToShow;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    StatisticsFragment statisticsFragment = this.f24332e;
                    int i10 = C7990f.f27692M;
                    Bundle bundle = new Bundle();
                    bundle.putString("package_name", this.f24333i.getPackageName());
                    Unit unit = Unit.f31232a;
                    statisticsFragment.m14045o(i10, bundle);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(StatisticsFragment statisticsFragment, AppStatisticsToShow appStatisticsToShow, Holder<Boolean> holder, List<C6567l> list) {
                super(3);
                this.f24328e = statisticsFragment;
                this.f24329i = appStatisticsToShow;
                this.f24330j = holder;
                this.f24331k = list;
            }

            /* JADX INFO: renamed from: c */
            public static final int m23155c(Holder<Boolean> holder) {
                return holder.m1361a().booleanValue() ? C7989e.f27481k0 : C7989e.f27466h0;
            }

            /* JADX INFO: renamed from: d */
            public static final void m23156d(Holder openedHolder, ConstructITIDI view, RecyclerAdapter.b assistant, UniversalViewHolder.a this_null, List appCompanies, View view2) {
                Intrinsics3.m34267g(openedHolder, "$openedHolder");
                Intrinsics3.m34267g(view, "$view");
                Intrinsics3.m34267g(assistant, "$assistant");
                Intrinsics3.m34267g(this_null, "$this_null");
                Intrinsics3.m34267g(appCompanies, "$appCompanies");
                openedHolder.m1362b(Boolean.valueOf(!((Boolean) openedHolder.m1361a()).booleanValue()));
                MiddleImage.a.m37258a(view, m23155c(openedHolder), false, 2, null);
                if (((Boolean) openedHolder.m1361a()).booleanValue()) {
                    assistant.m8631d(this_null, appCompanies);
                } else {
                    assistant.m8640m(this_null, appCompanies.size());
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m23157b(final UniversalViewHolder.a aVar, final ConstructITIDI view, final RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                Icon icon = (Icon) this.f24328e.m23109Z().m39907i(this.f24329i.getPackageName());
                StartImage.a.m37261b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                MiddleImage.a.m37258a(view, m23155c(this.f24330j), false, 2, null);
                view.setMiddleTitle(this.f24329i.getAppName());
                view.setMiddleTitleSingleLine(true);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setMiddleSummary(RequestsStatsSummaryExtensions.m34925a(context, this.f24328e.m23110a0(), this.f24329i.getBlockedAds(), this.f24329i.getBlockedTrackers(), this.f24329i.getTotalRequests()));
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                view.setEndIconClickListener(new C11542a(this.f24328e, this.f24329i));
                final Holder<Boolean> holder = this.f24330j;
                final List<C6567l> list = this.f24331k;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.x0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        StatisticsFragment.C6556a.a.m23156d(holder, view, assistant, aVar, list, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITIDI constructITIDI, RecyclerAdapter.b bVar) {
                m23157b(aVar, constructITIDI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$b */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6556a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppStatisticsToShow f24334e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AppStatisticsToShow appStatisticsToShow) {
                super(1);
                this.f24334e = appStatisticsToShow;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6556a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f24334e.getPackageName(), it.getApplicationStatistic().getPackageName()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$a$c */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6556a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppStatisticsToShow f24335e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(AppStatisticsToShow appStatisticsToShow) {
                super(1);
                this.f24335e = appStatisticsToShow;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6556a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f24335e.getBlockedAds() == it.getApplicationStatistic().getBlockedAds() && this.f24335e.getBlockedTrackers() == it.getApplicationStatistic().getBlockedTrackers() && this.f24335e.getTotalRequests() == it.getApplicationStatistic().getTotalRequests());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6556a(StatisticsFragment statisticsFragment, AppStatisticsToShow applicationStatistic, List<C6567l> appCompanies, Holder<Boolean> openedHolder) {
            super(new a(statisticsFragment, applicationStatistic, openedHolder, appCompanies), null, new b(applicationStatistic), new c(applicationStatistic), false, 18, null);
            Intrinsics3.m34267g(applicationStatistic, "applicationStatistic");
            Intrinsics3.m34267g(appCompanies, "appCompanies");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            this.f24327j = statisticsFragment;
            this.applicationStatistic = applicationStatistic;
            this.appCompanies = appCompanies;
            this.openedHolder = openedHolder;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final AppStatisticsToShow getApplicationStatistic() {
            return this.applicationStatistic;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$b */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$b;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6557b extends AbstractC1350S<C6557b> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$b$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f24337e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m23160a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(C7996l.f30589wA);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m23160a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$b$b */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$b;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6557b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24338e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6557b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6557b() {
            super(C7991g.f28172F3, a.f24337e, null, b.f24338e, null, false, 52, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$c */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$c;", "LN4/A;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "", "batteryUsageMah", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;D)V", "g", "D", IntegerTokenConverter.CONVERTER_KEY, "()D", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6558c extends C1333A<C6558c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final double batteryUsageMah;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$c$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ StatisticsFragment f24341e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ double f24342i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(StatisticsFragment statisticsFragment, double d10) {
                super(3);
                this.f24341e = statisticsFragment;
                this.f24342i = d10;
            }

            /* JADX INFO: renamed from: c */
            public static final void m23164c(StatisticsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                NavigationFragment.m14040p(this$0, C7990f.f28102x0, null, 2, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m23165b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37260a(view, C7989e.f27491m0, false, 2, null);
                view.setMiddleTitle(C7996l.f29603ZA);
                view.setMiddleSummary(this.f24341e.getString(C7996l.f29646aB, Double.valueOf(this.f24342i)));
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final StatisticsFragment statisticsFragment = this.f24341e;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.y0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        StatisticsFragment.C6558c.a.m23164c(statisticsFragment, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m23165b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$c$b */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$c;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6558c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ double f24343e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(double d10) {
                super(1);
                this.f24343e = d10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6558c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.getBatteryUsageMah() == this.f24343e);
            }
        }

        public C6558c(double d10) {
            super(C7991g.f28474z4, new a(StatisticsFragment.this, d10), null, new b(d10), null, false, 52, null);
            this.batteryUsageMah = d10;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final double getBatteryUsageMah() {
            return this.batteryUsageMah;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$d */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$d;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6559d extends AbstractC1350S<C6559d> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$d$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f24345e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m23167a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m23167a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$d$b */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$d;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6559d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24346e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6559d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6559d() {
            super(C7991g.f28139A4, a.f24345e, null, b.f24346e, null, false, 52, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$e */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0082\u0004\u0018\u00002\u00020\u0001B3\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$e;", "", "", "colorAttrRes", "", "Lm5/k;", "points", "Le7/n;", "", "legend", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;ILjava/util/Collection;Le7/n;)V", "a", "I", "()I", "b", "Ljava/util/Collection;", "c", "()Ljava/util/Collection;", "Le7/n;", "()Le7/n;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6560e {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int colorAttrRes;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Collection<Points4> points;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Tuples<String, String> legend;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ StatisticsFragment f24350d;

        public C6560e(@AttrRes StatisticsFragment statisticsFragment, int i10, Collection<Points4> points, Tuples<String, String> legend) {
            Intrinsics3.m34267g(points, "points");
            Intrinsics3.m34267g(legend, "legend");
            this.f24350d = statisticsFragment;
            this.colorAttrRes = i10;
            this.points = points;
            this.legend = legend;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getColorAttrRes() {
            return this.colorAttrRes;
        }

        /* JADX INFO: renamed from: b */
        public final Tuples<String, String> m23170b() {
            return this.legend;
        }

        /* JADX INFO: renamed from: c */
        public final Collection<Points4> m23171c() {
            return this.points;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$f */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0003R\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0004\u001a\u00060\u0003R\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$f;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$e;", "chartConfiguration", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$e;)V", "g", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6561f extends AbstractC1350S<C6561f> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final C6560e chartConfiguration;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ StatisticsFragment f24352h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$f$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C6560e f24353e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: StatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lw4/b;", "", "Lm5/k;", "Le7/E;", "a", "(Lw4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11543a extends Lambda implements Function1<ChartPackager<Long, Long, Points4>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C6560e f24354e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f24355i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$f$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: StatisticsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lw4/a;", "", "Lm5/k;", "Le7/E;", "a", "(Lw4/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11544a extends Lambda implements Function1<ChartHandler<Long, Long, Points4>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ View f24356e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ C6560e f24357i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11544a(View view, C6560e c6560e) {
                        super(1);
                        this.f24356e = view;
                        this.f24357i = c6560e;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m23175a(ChartHandler<Long, Long, Points4> data) {
                        Intrinsics3.m34267g(data, "$this$data");
                        Context context = ((ChartView) this.f24356e).getContext();
                        Intrinsics3.m34266f(context, "getContext(...)");
                        data.m39531g(Integer.valueOf(ColorExtensions.m40365a(context, this.f24357i.getColorAttrRes())));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ChartHandler<Long, Long, Points4> chartHandler) {
                        m23175a(chartHandler);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$f$a$a$b */
                /* JADX INFO: compiled from: StatisticsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lw4/g;", "Le7/E;", "a", "(Lw4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<LegendHandler2, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ C6560e f24358e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(C6560e c6560e) {
                        super(1);
                        this.f24358e = c6560e;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m23176a(LegendHandler2 legend) {
                        Intrinsics3.m34267g(legend, "$this$legend");
                        legend.m39562j(this.f24358e.m23170b().m27666c());
                        legend.m39561i(this.f24358e.m23170b().m27667d());
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LegendHandler2 legendHandler2) {
                        m23176a(legendHandler2);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11543a(C6560e c6560e, View view) {
                    super(1);
                    this.f24354e = c6560e;
                    this.f24355i = view;
                }

                /* JADX INFO: renamed from: a */
                public final void m23174a(ChartPackager<Long, Long, Points4> chart) {
                    Intrinsics3.m34267g(chart, "$this$chart");
                    chart.m39532a(this.f24354e.m23171c(), new C11544a(this.f24355i, this.f24354e));
                    chart.m39534c(new b(this.f24354e));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ChartPackager<Long, Long, Points4> chartPackager) {
                    m23174a(chartPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C6560e c6560e) {
                super(3);
                this.f24353e = c6560e;
            }

            /* JADX INFO: renamed from: a */
            public final void m23173a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                ChartPackager2.m39537b((ChartView) view, null, new C11543a(this.f24353e, view), 2, null);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m23173a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$f$b */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$f;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6561f, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24359e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6561f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$f$c */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$f;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6561f, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C6560e f24360e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C6560e c6560e) {
                super(1);
                this.f24360e = c6560e;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6561f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f24360e, it.chartConfiguration));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6561f(StatisticsFragment statisticsFragment, C6560e chartConfiguration) {
            super(C7991g.f28425s4, new a(chartConfiguration), null, b.f24359e, new c(chartConfiguration), false, 36, null);
            Intrinsics3.m34267g(chartConfiguration, "chartConfiguration");
            this.f24352h = statisticsFragment;
            this.chartConfiguration = chartConfiguration;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$g */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$g;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "LW2/e;", "companyStatistic", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LW2/e;)V", "g", "LW2/e;", IntegerTokenConverter.CONVERTER_KEY, "()LW2/e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6562g extends C1384v<C6562g> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final CompanyStatisticsToShow companyStatistic;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ StatisticsFragment f24362h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$g$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ StatisticsFragment f24363e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CompanyStatisticsToShow f24364i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: StatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "it", "Le7/E;", "a", "(Landroid/graphics/drawable/Drawable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11545a extends Lambda implements Function1<Drawable, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ WeakReference<ConstructITI> f24365e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11545a(WeakReference<ConstructITI> weakReference) {
                    super(1);
                    this.f24365e = weakReference;
                }

                /* JADX INFO: renamed from: a */
                public final void m23183a(Drawable drawable) {
                    ConstructITI constructITI = this.f24365e.get();
                    if (constructITI != null) {
                        StartImage.a.m37261b(constructITI, drawable, false, 2, null);
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
                    m23183a(drawable);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(StatisticsFragment statisticsFragment, CompanyStatisticsToShow companyStatisticsToShow) {
                super(3);
                this.f24363e = statisticsFragment;
                this.f24364i = companyStatisticsToShow;
            }

            /* JADX INFO: renamed from: c */
            public static final void m23181c(StatisticsFragment this$0, CompanyStatisticsToShow companyStatistic, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(companyStatistic, "$companyStatistic");
                int i10 = C7990f.f27703N;
                Bundle bundle = new Bundle();
                bundle.putString("company name", companyStatistic.getName());
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m23182b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                this.f24363e.m23123b0().m12542v(this.f24364i, new C11545a(new WeakReference(view)));
                view.setMiddleTitle(this.f24364i.getDisplayName());
                view.setMiddleTitleSingleLine(true);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setMiddleSummary(RequestsStatsSummaryExtensions.m34925a(context, this.f24363e.m23110a0(), this.f24364i.getBlockedAds(), this.f24364i.getBlockedTrackers(), this.f24364i.getTotalRequests()));
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final StatisticsFragment statisticsFragment = this.f24363e;
                final CompanyStatisticsToShow companyStatisticsToShow = this.f24364i;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.z0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        StatisticsFragment.C6562g.a.m23181c(statisticsFragment, companyStatisticsToShow, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m23182b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$g$b */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$g;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6562g, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CompanyStatisticsToShow f24366e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(CompanyStatisticsToShow companyStatisticsToShow) {
                super(1);
                this.f24366e = companyStatisticsToShow;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6562g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f24366e.getName(), it.getCompanyStatistic().getName()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$g$c */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$g;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6562g, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CompanyStatisticsToShow f24367e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(CompanyStatisticsToShow companyStatisticsToShow) {
                super(1);
                this.f24367e = companyStatisticsToShow;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6562g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f24367e.getBlockedAds() == it.getCompanyStatistic().getBlockedAds() && this.f24367e.getBlockedTrackers() == it.getCompanyStatistic().getBlockedTrackers() && this.f24367e.getTotalRequests() == it.getCompanyStatistic().getTotalRequests());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6562g(StatisticsFragment statisticsFragment, CompanyStatisticsToShow companyStatistic) {
            super(new a(statisticsFragment, companyStatistic), null, new b(companyStatistic), new c(companyStatistic), false, 18, null);
            Intrinsics3.m34267g(companyStatistic, "companyStatistic");
            this.f24362h = statisticsFragment;
            this.companyStatistic = companyStatistic;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final CompanyStatisticsToShow getCompanyStatistic() {
            return this.companyStatistic;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$h */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$h;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6563h extends AbstractC1350S<C6563h> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$h$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f24369e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m23186a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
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
                m23186a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$h$b */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$h;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$h;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6563h, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24370e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6563h it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6563h() {
            super(C7991g.f28172F3, a.f24369e, null, b.f24370e, null, false, 52, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$i */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$i;", "Lr2/b;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "LV2/m$b;", "bundleForDataUsage", "LV2/m$c;", "bundleForDataUsageCharts", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "LC5/a;", "", "openedHolder", "LC5/b;", "LF2/g;", "selectedHolder", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LV2/m$b;LV2/m$c;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V", "g", "LV2/m$b;", IntegerTokenConverter.CONVERTER_KEY, "()LV2/m$b;", "h", "LV2/m$c;", "j", "()LV2/m$c;", "Lcom/adguard/android/storage/DatePeriod;", "l", "()Lcom/adguard/android/storage/DatePeriod;", "LC5/a;", "k", "()LC5/a;", "LC5/b;", "m", "()LC5/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6564i extends C10057b<C6564i> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final StatisticsViewModel.BundleForDataUsage bundleForDataUsage;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final StatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final DatePeriod selectedDatePeriod;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final OptionalHolder<SelectedItem3> selectedHolder;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ StatisticsFragment f24376l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$i$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/android/ui/view/ConstructTTTS;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/android/ui/view/ConstructTTTS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructTTTS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ StatisticsViewModel.BundleForDataUsageCharts f24377e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DatePeriod f24378i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ StatisticsFragment f24379j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ StatisticsViewModel.BundleForDataUsage f24380k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Holder<Boolean> f24381l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f24382m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(StatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts, DatePeriod datePeriod, StatisticsFragment statisticsFragment, StatisticsViewModel.BundleForDataUsage bundleForDataUsage, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(3);
                this.f24377e = bundleForDataUsageCharts;
                this.f24378i = datePeriod;
                this.f24379j = statisticsFragment;
                this.f24380k = bundleForDataUsage;
                this.f24381l = holder;
                this.f24382m = optionalHolder;
            }

            /* JADX INFO: renamed from: a */
            public final void m23193a(UniversalViewHolder.a aVar, ConstructTTTS view, RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                Tuples<String, String> tuplesM34911b = LongRangeExtensions.m34911b(this.f24377e.getRange(), this.f24378i, this.f24379j.m23110a0());
                Map mapM28281k = Maps2.m28281k(Tuples3.m27680a(SelectedItem3.Start, new C6560e(this.f24379j, C7986b.f27267A, this.f24377e.m12575c(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.Middle, new C6560e(this.f24379j, C7986b.f27270D, this.f24377e.m12576d(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.End, new C6560e(this.f24379j, C7986b.f27305z, this.f24377e.m12573a(), tuplesM34911b)));
                Tuple2 tuple2M40422b = DataConverter.m40422b(new InformationQuantityConverter(), this.f24380k.getSaved(), 0, 2, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setStartTitle(TupleDoubleDataUnitExtensions.m28761e(tuple2M40422b, context));
                String string = view.getContext().getString(C7996l.f30718zA);
                Intrinsics3.m34266f(string, "getString(...)");
                view.setStartSummary(string);
                Tuple2 tuple2M40422b2 = DataConverter.m40422b(new InformationQuantityConverter(), this.f24380k.getUploaded(), 0, 2, null);
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                view.setMiddleTitle(TupleDoubleDataUnitExtensions.m28761e(tuple2M40422b2, context2));
                String string2 = view.getContext().getString(C7996l.f28546AA);
                Intrinsics3.m34266f(string2, "getString(...)");
                view.setMiddleSummary(string2);
                Tuple2 tuple2M40422b3 = DataConverter.m40422b(new InformationQuantityConverter(), this.f24380k.getDownloaded(), 0, 2, null);
                Context context3 = view.getContext();
                Intrinsics3.m34266f(context3, "getContext(...)");
                view.setEndTitle(TupleDoubleDataUnitExtensions.m28761e(tuple2M40422b3, context3));
                String string3 = view.getContext().getString(C7996l.f30675yA);
                Intrinsics3.m34266f(string3, "getString(...)");
                view.setEndSummary(string3);
                this.f24379j.m23111d0(view, mapM28281k, this.f24381l, this.f24382m, assistant, aVar);
                view.m23453A(this.f24380k.getSaved(), this.f24380k.getUploaded(), this.f24380k.getDownloaded());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructTTTS constructTTTS, RecyclerAdapter.b bVar) {
                m23193a(aVar, constructTTTS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$i$b */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$i;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6564i, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24383e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6564i it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$i$c */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$i;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6564i, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ StatisticsViewModel.BundleForDataUsage f24384e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ StatisticsViewModel.BundleForDataUsageCharts f24385i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DatePeriod f24386j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Holder<Boolean> f24387k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f24388l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(StatisticsViewModel.BundleForDataUsage bundleForDataUsage, StatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts, DatePeriod datePeriod, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(1);
                this.f24384e = bundleForDataUsage;
                this.f24385i = bundleForDataUsageCharts;
                this.f24386j = datePeriod;
                this.f24387k = holder;
                this.f24388l = optionalHolder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6564i it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f24384e.getSaved() == it.getBundleForDataUsage().getSaved() && this.f24384e.getUploaded() == it.getBundleForDataUsage().getUploaded() && this.f24384e.getDownloaded() == it.getBundleForDataUsage().getDownloaded() && Intrinsics3.m34262b(this.f24385i, it.getBundleForDataUsageCharts()) && this.f24386j == it.getSelectedDatePeriod() && this.f24387k.m1361a().booleanValue() == it.m23190k().m1361a().booleanValue() && this.f24388l.m1363a() == it.m23192m().m1363a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6564i(StatisticsFragment statisticsFragment, StatisticsViewModel.BundleForDataUsage bundleForDataUsage, StatisticsViewModel.BundleForDataUsageCharts bundleForDataUsageCharts, DatePeriod selectedDatePeriod, Holder<Boolean> openedHolder, OptionalHolder<SelectedItem3> selectedHolder) {
            super(C7991g.f28439u4, new a(bundleForDataUsageCharts, selectedDatePeriod, statisticsFragment, bundleForDataUsage, openedHolder, selectedHolder), null, b.f24383e, new c(bundleForDataUsage, bundleForDataUsageCharts, selectedDatePeriod, openedHolder, selectedHolder), 4, null);
            Intrinsics3.m34267g(bundleForDataUsage, "bundleForDataUsage");
            Intrinsics3.m34267g(bundleForDataUsageCharts, "bundleForDataUsageCharts");
            Intrinsics3.m34267g(selectedDatePeriod, "selectedDatePeriod");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            Intrinsics3.m34267g(selectedHolder, "selectedHolder");
            this.f24376l = statisticsFragment;
            this.bundleForDataUsage = bundleForDataUsage;
            this.bundleForDataUsageCharts = bundleForDataUsageCharts;
            this.selectedDatePeriod = selectedDatePeriod;
            this.openedHolder = openedHolder;
            this.selectedHolder = selectedHolder;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final StatisticsViewModel.BundleForDataUsage getBundleForDataUsage() {
            return this.bundleForDataUsage;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final StatisticsViewModel.BundleForDataUsageCharts getBundleForDataUsageCharts() {
            return this.bundleForDataUsageCharts;
        }

        /* JADX INFO: renamed from: k */
        public final Holder<Boolean> m23190k() {
            return this.openedHolder;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final DatePeriod getSelectedDatePeriod() {
            return this.selectedDatePeriod;
        }

        /* JADX INFO: renamed from: m */
        public final OptionalHolder<SelectedItem3> m23192m() {
            return this.selectedHolder;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$j */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j;", "Lr2/a;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "LV2/m$d;", "bundleForDnsDataUsage", "LV2/m$e;", "bundleForDnsDataUsageCharts", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "LC5/a;", "", "openedHolder", "LC5/b;", "LF2/f;", "selectedHolder", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LV2/m$d;LV2/m$e;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V", "g", "LV2/m$d;", IntegerTokenConverter.CONVERTER_KEY, "()LV2/m$d;", "h", "LV2/m$e;", "j", "()LV2/m$e;", "Lcom/adguard/android/storage/DatePeriod;", "l", "()Lcom/adguard/android/storage/DatePeriod;", "LC5/a;", "k", "()LC5/a;", "LC5/b;", "m", "()LC5/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6565j extends C10056a<C6565j> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final StatisticsViewModel.BundleForDnsDataUsage bundleForDnsDataUsage;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final StatisticsViewModel.BundleForDnsDataUsageCharts bundleForDnsDataUsageCharts;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final DatePeriod selectedDatePeriod;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final OptionalHolder<SelectedItem2> selectedHolder;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ StatisticsFragment f24394l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$j$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/android/ui/view/ConstructTTS;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/android/ui/view/ConstructTTS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructTTS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ StatisticsViewModel.BundleForDnsDataUsageCharts f24395e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DatePeriod f24396i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ StatisticsFragment f24397j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ StatisticsViewModel.BundleForDnsDataUsage f24398k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Holder<Boolean> f24399l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ OptionalHolder<SelectedItem2> f24400m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(StatisticsViewModel.BundleForDnsDataUsageCharts bundleForDnsDataUsageCharts, DatePeriod datePeriod, StatisticsFragment statisticsFragment, StatisticsViewModel.BundleForDnsDataUsage bundleForDnsDataUsage, Holder<Boolean> holder, OptionalHolder<SelectedItem2> optionalHolder) {
                super(3);
                this.f24395e = bundleForDnsDataUsageCharts;
                this.f24396i = datePeriod;
                this.f24397j = statisticsFragment;
                this.f24398k = bundleForDnsDataUsage;
                this.f24399l = holder;
                this.f24400m = optionalHolder;
            }

            /* JADX INFO: renamed from: a */
            public final void m23201a(UniversalViewHolder.a aVar, ConstructTTS view, RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                Tuples<String, String> tuplesM34911b = LongRangeExtensions.m34911b(this.f24395e.getRange(), this.f24396i, this.f24397j.m23110a0());
                Map mapM28281k = Maps2.m28281k(Tuples3.m27680a(SelectedItem2.Start, new C6560e(this.f24397j, C7986b.f27304y, this.f24395e.m12581a(), tuplesM34911b)), Tuples3.m27680a(SelectedItem2.End, new C6560e(this.f24397j, C7986b.f27305z, this.f24395e.m12583c(), tuplesM34911b)));
                DataConverters dataConverters = DataConverters.f12628a;
                Tuple2 tuple2M40422b = DataConverter.m40422b(DataConverters.m13956b(dataConverters, this.f24397j.m23110a0(), null, 2, null), this.f24398k.getBlockedDnsRequests(), 0, 2, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setStartTitle(TupleDoubleDataUnitExtensions.m28758b(tuple2M40422b, context));
                String string = view.getContext().getString(C7996l.f29057MA);
                Intrinsics3.m34266f(string, "getString(...)");
                view.setStartSummary(string);
                Tuple2 tuple2M40422b2 = DataConverter.m40422b(DataConverters.m13956b(dataConverters, this.f24397j.m23110a0(), null, 2, null), this.f24398k.getTotalDnsRequests(), 0, 2, null);
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                view.setEndTitle(TupleDoubleDataUnitExtensions.m28758b(tuple2M40422b2, context2));
                String string2 = view.getContext().getString(C7996l.f29099NA);
                Intrinsics3.m34266f(string2, "getString(...)");
                view.setEndSummary(string2);
                this.f24397j.m23124c0(view, mapM28281k, this.f24399l, this.f24400m, assistant, aVar);
                view.m23435y(this.f24398k.getBlockedDnsRequests(), this.f24398k.getTotalDnsRequests());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructTTS constructTTS, RecyclerAdapter.b bVar) {
                m23201a(aVar, constructTTS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$j$b */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6565j, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24401e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6565j it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$j$c */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6565j, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ StatisticsViewModel.BundleForDnsDataUsage f24402e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ StatisticsViewModel.BundleForDnsDataUsageCharts f24403i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DatePeriod f24404j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Holder<Boolean> f24405k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ OptionalHolder<SelectedItem2> f24406l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(StatisticsViewModel.BundleForDnsDataUsage bundleForDnsDataUsage, StatisticsViewModel.BundleForDnsDataUsageCharts bundleForDnsDataUsageCharts, DatePeriod datePeriod, Holder<Boolean> holder, OptionalHolder<SelectedItem2> optionalHolder) {
                super(1);
                this.f24402e = bundleForDnsDataUsage;
                this.f24403i = bundleForDnsDataUsageCharts;
                this.f24404j = datePeriod;
                this.f24405k = holder;
                this.f24406l = optionalHolder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6565j it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f24402e.getBlockedDnsRequests() == it.getBundleForDnsDataUsage().getBlockedDnsRequests() && this.f24402e.getTotalDnsRequests() == it.getBundleForDnsDataUsage().getTotalDnsRequests() && Intrinsics3.m34262b(this.f24403i, it.getBundleForDnsDataUsageCharts()) && this.f24404j == it.getSelectedDatePeriod() && this.f24405k.m1361a().booleanValue() == it.m23198k().m1361a().booleanValue() && this.f24406l.m1363a() == it.m23200m().m1363a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6565j(StatisticsFragment statisticsFragment, StatisticsViewModel.BundleForDnsDataUsage bundleForDnsDataUsage, StatisticsViewModel.BundleForDnsDataUsageCharts bundleForDnsDataUsageCharts, DatePeriod selectedDatePeriod, Holder<Boolean> openedHolder, OptionalHolder<SelectedItem2> selectedHolder) {
            super(C7991g.f28432t4, new a(bundleForDnsDataUsageCharts, selectedDatePeriod, statisticsFragment, bundleForDnsDataUsage, openedHolder, selectedHolder), null, b.f24401e, new c(bundleForDnsDataUsage, bundleForDnsDataUsageCharts, selectedDatePeriod, openedHolder, selectedHolder), 4, null);
            Intrinsics3.m34267g(bundleForDnsDataUsage, "bundleForDnsDataUsage");
            Intrinsics3.m34267g(bundleForDnsDataUsageCharts, "bundleForDnsDataUsageCharts");
            Intrinsics3.m34267g(selectedDatePeriod, "selectedDatePeriod");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            Intrinsics3.m34267g(selectedHolder, "selectedHolder");
            this.f24394l = statisticsFragment;
            this.bundleForDnsDataUsage = bundleForDnsDataUsage;
            this.bundleForDnsDataUsageCharts = bundleForDnsDataUsageCharts;
            this.selectedDatePeriod = selectedDatePeriod;
            this.openedHolder = openedHolder;
            this.selectedHolder = selectedHolder;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final StatisticsViewModel.BundleForDnsDataUsage getBundleForDnsDataUsage() {
            return this.bundleForDnsDataUsage;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final StatisticsViewModel.BundleForDnsDataUsageCharts getBundleForDnsDataUsageCharts() {
            return this.bundleForDnsDataUsageCharts;
        }

        /* JADX INFO: renamed from: k */
        public final Holder<Boolean> m23198k() {
            return this.openedHolder;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final DatePeriod getSelectedDatePeriod() {
            return this.selectedDatePeriod;
        }

        /* JADX INFO: renamed from: m */
        public final OptionalHolder<SelectedItem2> m23200m() {
            return this.selectedHolder;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$k */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$k;", "Lr2/b;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "LV2/m$f;", "bundleForDnsRequests", "LV2/m$g;", "bundleForDnsRequestsCharts", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "LC5/a;", "", "openedHolder", "LC5/b;", "LF2/g;", "selectedHolder", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LV2/m$f;LV2/m$g;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V", "g", "LV2/m$f;", IntegerTokenConverter.CONVERTER_KEY, "()LV2/m$f;", "h", "LV2/m$g;", "j", "()LV2/m$g;", "Lcom/adguard/android/storage/DatePeriod;", "l", "()Lcom/adguard/android/storage/DatePeriod;", "LC5/a;", "k", "()LC5/a;", "LC5/b;", "m", "()LC5/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6566k extends C10057b<C6566k> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final StatisticsViewModel.BundleForDnsRequests bundleForDnsRequests;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final StatisticsViewModel.BundleForDnsRequestsCharts bundleForDnsRequestsCharts;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final DatePeriod selectedDatePeriod;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final OptionalHolder<SelectedItem3> selectedHolder;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ StatisticsFragment f24412l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$k$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/android/ui/view/ConstructTTTS;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/android/ui/view/ConstructTTTS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructTTTS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ StatisticsViewModel.BundleForDnsRequestsCharts f24413e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DatePeriod f24414i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ StatisticsFragment f24415j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ StatisticsViewModel.BundleForDnsRequests f24416k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Holder<Boolean> f24417l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f24418m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(StatisticsViewModel.BundleForDnsRequestsCharts bundleForDnsRequestsCharts, DatePeriod datePeriod, StatisticsFragment statisticsFragment, StatisticsViewModel.BundleForDnsRequests bundleForDnsRequests, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(3);
                this.f24413e = bundleForDnsRequestsCharts;
                this.f24414i = datePeriod;
                this.f24415j = statisticsFragment;
                this.f24416k = bundleForDnsRequests;
                this.f24417l = holder;
                this.f24418m = optionalHolder;
            }

            /* JADX INFO: renamed from: a */
            public final void m23209a(UniversalViewHolder.a aVar, ConstructTTTS view, RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                Tuples<String, String> tuplesM34911b = LongRangeExtensions.m34911b(this.f24413e.getRange(), this.f24414i, this.f24415j.m23110a0());
                Map mapM28281k = Maps2.m28281k(Tuples3.m27680a(SelectedItem3.Start, new C6560e(this.f24415j, C7986b.f27267A, this.f24413e.m12592c(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.Middle, new C6560e(this.f24415j, C7986b.f27270D, this.f24413e.m12593d(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.End, new C6560e(this.f24415j, C7986b.f27305z, this.f24413e.m12590a(), tuplesM34911b)));
                Tuple2 tuple2M40422b = DataConverter.m40422b(new InformationQuantityConverter(), this.f24416k.getSavedForDnsRequests(), 0, 2, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setStartTitle(TupleDoubleDataUnitExtensions.m28761e(tuple2M40422b, context));
                String string = view.getContext().getString(C7996l.f30718zA);
                Intrinsics3.m34266f(string, "getString(...)");
                view.setStartSummary(string);
                Tuple2 tuple2M40422b2 = DataConverter.m40422b(new InformationQuantityConverter(), this.f24416k.getUploadedForDnsRequests(), 0, 2, null);
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                view.setMiddleTitle(TupleDoubleDataUnitExtensions.m28761e(tuple2M40422b2, context2));
                String string2 = view.getContext().getString(C7996l.f28546AA);
                Intrinsics3.m34266f(string2, "getString(...)");
                view.setMiddleSummary(string2);
                Tuple2 tuple2M40422b3 = DataConverter.m40422b(new InformationQuantityConverter(), this.f24416k.getDownloadedForDnsRequests(), 0, 2, null);
                Context context3 = view.getContext();
                Intrinsics3.m34266f(context3, "getContext(...)");
                view.setEndTitle(TupleDoubleDataUnitExtensions.m28761e(tuple2M40422b3, context3));
                String string3 = view.getContext().getString(C7996l.f30675yA);
                Intrinsics3.m34266f(string3, "getString(...)");
                view.setEndSummary(string3);
                this.f24415j.m23111d0(view, mapM28281k, this.f24417l, this.f24418m, assistant, aVar);
                view.m23453A(this.f24416k.getSavedForDnsRequests(), this.f24416k.getUploadedForDnsRequests(), this.f24416k.getDownloadedForDnsRequests());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructTTTS constructTTTS, RecyclerAdapter.b bVar) {
                m23209a(aVar, constructTTTS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$k$b */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$k;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$k;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6566k, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24419e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6566k it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$k$c */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$k;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$k;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6566k, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ StatisticsViewModel.BundleForDnsRequests f24420e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ StatisticsViewModel.BundleForDnsRequestsCharts f24421i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DatePeriod f24422j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Holder<Boolean> f24423k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f24424l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(StatisticsViewModel.BundleForDnsRequests bundleForDnsRequests, StatisticsViewModel.BundleForDnsRequestsCharts bundleForDnsRequestsCharts, DatePeriod datePeriod, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(1);
                this.f24420e = bundleForDnsRequests;
                this.f24421i = bundleForDnsRequestsCharts;
                this.f24422j = datePeriod;
                this.f24423k = holder;
                this.f24424l = optionalHolder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6566k it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f24420e.getSavedForDnsRequests() == it.getBundleForDnsRequests().getSavedForDnsRequests() && this.f24420e.getUploadedForDnsRequests() == it.getBundleForDnsRequests().getUploadedForDnsRequests() && this.f24420e.getDownloadedForDnsRequests() == it.getBundleForDnsRequests().getDownloadedForDnsRequests() && Intrinsics3.m34262b(this.f24421i, it.getBundleForDnsRequestsCharts()) && this.f24422j == it.getSelectedDatePeriod() && this.f24423k.m1361a().booleanValue() == it.m23206k().m1361a().booleanValue() && this.f24424l.m1363a() == it.m23208m().m1363a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6566k(StatisticsFragment statisticsFragment, StatisticsViewModel.BundleForDnsRequests bundleForDnsRequests, StatisticsViewModel.BundleForDnsRequestsCharts bundleForDnsRequestsCharts, DatePeriod selectedDatePeriod, Holder<Boolean> openedHolder, OptionalHolder<SelectedItem3> selectedHolder) {
            super(C7991g.f28446v4, new a(bundleForDnsRequestsCharts, selectedDatePeriod, statisticsFragment, bundleForDnsRequests, openedHolder, selectedHolder), null, b.f24419e, new c(bundleForDnsRequests, bundleForDnsRequestsCharts, selectedDatePeriod, openedHolder, selectedHolder), 4, null);
            Intrinsics3.m34267g(bundleForDnsRequests, "bundleForDnsRequests");
            Intrinsics3.m34267g(bundleForDnsRequestsCharts, "bundleForDnsRequestsCharts");
            Intrinsics3.m34267g(selectedDatePeriod, "selectedDatePeriod");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            Intrinsics3.m34267g(selectedHolder, "selectedHolder");
            this.f24412l = statisticsFragment;
            this.bundleForDnsRequests = bundleForDnsRequests;
            this.bundleForDnsRequestsCharts = bundleForDnsRequestsCharts;
            this.selectedDatePeriod = selectedDatePeriod;
            this.openedHolder = openedHolder;
            this.selectedHolder = selectedHolder;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final StatisticsViewModel.BundleForDnsRequests getBundleForDnsRequests() {
            return this.bundleForDnsRequests;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final StatisticsViewModel.BundleForDnsRequestsCharts getBundleForDnsRequestsCharts() {
            return this.bundleForDnsRequestsCharts;
        }

        /* JADX INFO: renamed from: k */
        public final Holder<Boolean> m23206k() {
            return this.openedHolder;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final DatePeriod getSelectedDatePeriod() {
            return this.selectedDatePeriod;
        }

        /* JADX INFO: renamed from: m */
        public final OptionalHolder<SelectedItem3> m23208m() {
            return this.selectedHolder;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$l */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$l;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "LW2/e;", "companyStatistic", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LW2/e;)V", "g", "LW2/e;", IntegerTokenConverter.CONVERTER_KEY, "()LW2/e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6567l extends C1384v<C6567l> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final CompanyStatisticsToShow companyStatistic;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ StatisticsFragment f24426h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$l$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ StatisticsFragment f24427e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CompanyStatisticsToShow f24428i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$l$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: StatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "it", "Le7/E;", "a", "(Landroid/graphics/drawable/Drawable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11546a extends Lambda implements Function1<Drawable, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ WeakReference<ConstructITI> f24429e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11546a(WeakReference<ConstructITI> weakReference) {
                    super(1);
                    this.f24429e = weakReference;
                }

                /* JADX INFO: renamed from: a */
                public final void m23214a(Drawable drawable) {
                    ConstructITI constructITI = this.f24429e.get();
                    if (constructITI != null) {
                        StartImage.a.m37261b(constructITI, drawable, false, 2, null);
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
                    m23214a(drawable);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(StatisticsFragment statisticsFragment, CompanyStatisticsToShow companyStatisticsToShow) {
                super(3);
                this.f24427e = statisticsFragment;
                this.f24428i = companyStatisticsToShow;
            }

            /* JADX INFO: renamed from: a */
            public final void m23213a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                this.f24427e.m23123b0().m12542v(this.f24428i, new C11546a(new WeakReference(view)));
                view.setMiddleTitle(this.f24428i.getDisplayName());
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setBackgroundColor(ColorExtensions.m40365a(context, C7986b.f27286g));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m23213a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$l$b */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$l;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$l;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6567l, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CompanyStatisticsToShow f24430e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(CompanyStatisticsToShow companyStatisticsToShow) {
                super(1);
                this.f24430e = companyStatisticsToShow;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6567l it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f24430e.getName(), it.getCompanyStatistic().getName()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6567l(StatisticsFragment statisticsFragment, CompanyStatisticsToShow companyStatistic) {
            super(new a(statisticsFragment, companyStatistic), null, new b(companyStatistic), null, false, 26, null);
            Intrinsics3.m34267g(companyStatistic, "companyStatistic");
            this.f24426h = statisticsFragment;
            this.companyStatistic = companyStatistic;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final CompanyStatisticsToShow getCompanyStatistic() {
            return this.companyStatistic;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$m */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$m;", "LN4/v;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6568m extends C1384v<C6568m> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$m$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ StatisticsFragment f24432e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(StatisticsFragment statisticsFragment) {
                super(3);
                this.f24432e = statisticsFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m23217c(StatisticsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                NavigationFragment.m14040p(this$0, C7990f.f28124z0, null, 2, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m23218b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37260a(view, C7989e.f27369L1, false, 2, null);
                view.setMiddleTitle(C7996l.f29141OA);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final StatisticsFragment statisticsFragment = this.f24432e;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.A0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        StatisticsFragment.C6568m.a.m23217c(statisticsFragment, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m23218b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$m$b */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$m;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$m;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6568m, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24433e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6568m it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6568m() {
            super(new a(StatisticsFragment.this), null, b.f24433e, null, false, 26, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$n */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$n;", "Lr2/b;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "LV2/m$h;", "bundleForRequests", "LV2/m$i;", "bundleForRequestsCharts", "Lcom/adguard/android/storage/DatePeriod;", "selectedDatePeriod", "LC5/a;", "", "openedHolder", "LC5/b;", "LF2/g;", "selectedHolder", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LV2/m$h;LV2/m$i;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V", "g", "LV2/m$h;", IntegerTokenConverter.CONVERTER_KEY, "()LV2/m$h;", "h", "LV2/m$i;", "j", "()LV2/m$i;", "Lcom/adguard/android/storage/DatePeriod;", "l", "()Lcom/adguard/android/storage/DatePeriod;", "LC5/a;", "k", "()LC5/a;", "LC5/b;", "m", "()LC5/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6569n extends C10057b<C6569n> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final StatisticsViewModel.BundleForRequests bundleForRequests;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final StatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final DatePeriod selectedDatePeriod;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final OptionalHolder<SelectedItem3> selectedHolder;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ StatisticsFragment f24439l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$n$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/android/ui/view/ConstructTTTS;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/android/ui/view/ConstructTTTS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructTTTS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ StatisticsViewModel.BundleForRequestsCharts f24440e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DatePeriod f24441i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ StatisticsFragment f24442j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ StatisticsViewModel.BundleForRequests f24443k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Holder<Boolean> f24444l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f24445m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(StatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts, DatePeriod datePeriod, StatisticsFragment statisticsFragment, StatisticsViewModel.BundleForRequests bundleForRequests, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(3);
                this.f24440e = bundleForRequestsCharts;
                this.f24441i = datePeriod;
                this.f24442j = statisticsFragment;
                this.f24443k = bundleForRequests;
                this.f24444l = holder;
                this.f24445m = optionalHolder;
            }

            /* JADX INFO: renamed from: a */
            public final void m23225a(UniversalViewHolder.a aVar, ConstructTTTS view, RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                Tuples<String, String> tuplesM34911b = LongRangeExtensions.m34911b(this.f24440e.getRange(), this.f24441i, this.f24442j.m23110a0());
                Map mapM28281k = Maps2.m28281k(Tuples3.m27680a(SelectedItem3.Start, new C6560e(this.f24442j, C7986b.f27304y, this.f24440e.m12600a(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.Middle, new C6560e(this.f24442j, C7986b.f27302w, this.f24440e.m12601b(), tuplesM34911b)), Tuples3.m27680a(SelectedItem3.End, new C6560e(this.f24442j, C7986b.f27305z, this.f24440e.m12603d(), tuplesM34911b)));
                DataConverters dataConverters = DataConverters.f12628a;
                Tuple2 tuple2M40422b = DataConverter.m40422b(DataConverters.m13956b(dataConverters, this.f24442j.m23110a0(), null, 2, null), this.f24443k.getBlockedAds(), 0, 2, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setStartTitle(TupleDoubleDataUnitExtensions.m28758b(tuple2M40422b, context));
                String string = view.getContext().getString(C7996l.f29183PA);
                Intrinsics3.m34266f(string, "getString(...)");
                view.setStartSummary(string);
                Tuple2 tuple2M40422b2 = DataConverter.m40422b(DataConverters.m13956b(dataConverters, this.f24442j.m23110a0(), null, 2, null), this.f24443k.getBlockedTrackers(), 0, 2, null);
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                view.setMiddleTitle(TupleDoubleDataUnitExtensions.m28758b(tuple2M40422b2, context2));
                String string2 = view.getContext().getString(C7996l.f29267RA);
                Intrinsics3.m34266f(string2, "getString(...)");
                view.setMiddleSummary(string2);
                Tuple2 tuple2M40422b3 = DataConverter.m40422b(DataConverters.m13956b(dataConverters, this.f24442j.m23110a0(), null, 2, null), this.f24443k.getTotalRequests(), 0, 2, null);
                Context context3 = view.getContext();
                Intrinsics3.m34266f(context3, "getContext(...)");
                view.setEndTitle(TupleDoubleDataUnitExtensions.m28758b(tuple2M40422b3, context3));
                String string3 = view.getContext().getString(C7996l.f29225QA);
                Intrinsics3.m34266f(string3, "getString(...)");
                view.setEndSummary(string3);
                this.f24442j.m23111d0(view, mapM28281k, this.f24444l, this.f24445m, assistant, aVar);
                view.m23453A(this.f24443k.getBlockedAds(), this.f24443k.getBlockedTrackers(), this.f24443k.getTotalRequests());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructTTTS constructTTTS, RecyclerAdapter.b bVar) {
                m23225a(aVar, constructTTTS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$n$b */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$n;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$n;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6569n, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24446e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6569n it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$n$c */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$n;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$n;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6569n, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ StatisticsViewModel.BundleForRequests f24447e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ StatisticsViewModel.BundleForRequestsCharts f24448i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DatePeriod f24449j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Holder<Boolean> f24450k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ OptionalHolder<SelectedItem3> f24451l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(StatisticsViewModel.BundleForRequests bundleForRequests, StatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts, DatePeriod datePeriod, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder) {
                super(1);
                this.f24447e = bundleForRequests;
                this.f24448i = bundleForRequestsCharts;
                this.f24449j = datePeriod;
                this.f24450k = holder;
                this.f24451l = optionalHolder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6569n it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f24447e.getBlockedAds() == it.getBundleForRequests().getBlockedAds() && this.f24447e.getBlockedTrackers() == it.getBundleForRequests().getBlockedTrackers() && this.f24447e.getTotalRequests() == it.getBundleForRequests().getTotalRequests() && Intrinsics3.m34262b(this.f24448i, it.getBundleForRequestsCharts()) && this.f24449j == it.getSelectedDatePeriod() && this.f24450k.m1361a().booleanValue() == it.m23222k().m1361a().booleanValue() && this.f24451l.m1363a() == it.m23224m().m1363a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6569n(StatisticsFragment statisticsFragment, StatisticsViewModel.BundleForRequests bundleForRequests, StatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts, DatePeriod selectedDatePeriod, Holder<Boolean> openedHolder, OptionalHolder<SelectedItem3> selectedHolder) {
            super(C7991g.f28453w4, new a(bundleForRequestsCharts, selectedDatePeriod, statisticsFragment, bundleForRequests, openedHolder, selectedHolder), null, b.f24446e, new c(bundleForRequests, bundleForRequestsCharts, selectedDatePeriod, openedHolder, selectedHolder), 4, null);
            Intrinsics3.m34267g(bundleForRequests, "bundleForRequests");
            Intrinsics3.m34267g(bundleForRequestsCharts, "bundleForRequestsCharts");
            Intrinsics3.m34267g(selectedDatePeriod, "selectedDatePeriod");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            Intrinsics3.m34267g(selectedHolder, "selectedHolder");
            this.f24439l = statisticsFragment;
            this.bundleForRequests = bundleForRequests;
            this.bundleForRequestsCharts = bundleForRequestsCharts;
            this.selectedDatePeriod = selectedDatePeriod;
            this.openedHolder = openedHolder;
            this.selectedHolder = selectedHolder;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final StatisticsViewModel.BundleForRequests getBundleForRequests() {
            return this.bundleForRequests;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final StatisticsViewModel.BundleForRequestsCharts getBundleForRequestsCharts() {
            return this.bundleForRequestsCharts;
        }

        /* JADX INFO: renamed from: k */
        public final Holder<Boolean> m23222k() {
            return this.openedHolder;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final DatePeriod getSelectedDatePeriod() {
            return this.selectedDatePeriod;
        }

        /* JADX INFO: renamed from: m */
        public final OptionalHolder<SelectedItem3> m23224m() {
            return this.selectedHolder;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$o */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$o;", "LN4/A;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6570o extends C1333A<C6570o> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$o$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ StatisticsFragment f24453e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(StatisticsFragment statisticsFragment) {
                super(3);
                this.f24453e = statisticsFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m23229c(StatisticsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                NavigationFragment.m14040p(this$0, C7990f.f28113y0, null, 2, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m23230b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f30460tA);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final StatisticsFragment statisticsFragment = this.f24453e;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.B0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        StatisticsFragment.C6570o.a.m23229c(statisticsFragment, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m23230b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$o$b */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$o;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$o;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6570o, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24454e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6570o it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6570o() {
            super(C7991g.f28467y4, new a(StatisticsFragment.this), null, b.f24454e, null, false, 52, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$p */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$p;", "LN4/A;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6571p extends C1333A<C6571p> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$p$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ StatisticsFragment f24456e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(StatisticsFragment statisticsFragment) {
                super(3);
                this.f24456e = statisticsFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m23233c(StatisticsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                NavigationFragment.m14040p(this$0, C7990f.f27681L, null, 2, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m23234b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f30503uA);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final StatisticsFragment statisticsFragment = this.f24456e;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.C0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        StatisticsFragment.C6571p.a.m23233c(statisticsFragment, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m23234b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$p$b */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$p;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$p;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6571p, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24457e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6571p it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6571p() {
            super(C7991g.f28467y4, new a(StatisticsFragment.this), null, b.f24457e, null, false, 52, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$q */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$q;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "statisticsSortedBy", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V", "g", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6572q extends AbstractC1350S<C6572q> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final GroupedStatisticsSortedBy statisticsSortedBy;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ StatisticsFragment f24459h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$q$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ GroupedStatisticsSortedBy f24460e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ StatisticsFragment f24461i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(GroupedStatisticsSortedBy groupedStatisticsSortedBy, StatisticsFragment statisticsFragment) {
                super(3);
                this.f24460e = groupedStatisticsSortedBy;
                this.f24461i = statisticsFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m23238c(StatisticsFragment this$0, GroupedStatisticsSortedBy statisticsSortedBy, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(statisticsSortedBy, "$statisticsSortedBy");
                Intrinsics3.m34264d(view);
                this$0.m23128k0(statisticsSortedBy, view);
            }

            /* JADX INFO: renamed from: b */
            public final void m23239b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) aVar.m8778b(C7990f.f27946i9);
                if (textView != null) {
                    textView.setText(C7996l.f29946hB);
                }
                TextView textView2 = (TextView) aVar.m8778b(C7990f.f27635G8);
                if (textView2 != null) {
                    final GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.f24460e;
                    final StatisticsFragment statisticsFragment = this.f24461i;
                    Context context = textView2.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    textView2.setText(StatisticsSortedByExtensions.m28751a(groupedStatisticsSortedBy, context));
                    textView2.setOnClickListener(new View.OnClickListener() { // from class: l2.D0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            StatisticsFragment.C6572q.a.m23238c(statisticsFragment, groupedStatisticsSortedBy, view2);
                        }
                    });
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m23239b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$q$b */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$q;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$q;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6572q, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24462e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6572q it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$q$c */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$q;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$q;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6572q, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ GroupedStatisticsSortedBy f24463e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
                super(1);
                this.f24463e = groupedStatisticsSortedBy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6572q it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f24463e == it.getStatisticsSortedBy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6572q(StatisticsFragment statisticsFragment, GroupedStatisticsSortedBy statisticsSortedBy) {
            super(C7991g.f28460x4, new a(statisticsSortedBy, statisticsFragment), null, b.f24462e, new c(statisticsSortedBy), false, 36, null);
            Intrinsics3.m34267g(statisticsSortedBy, "statisticsSortedBy");
            this.f24459h = statisticsFragment;
            this.statisticsSortedBy = statisticsSortedBy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final GroupedStatisticsSortedBy getStatisticsSortedBy() {
            return this.statisticsSortedBy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$r */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$r;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "statisticsSortedBy", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V", "g", "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6573r extends AbstractC1350S<C6573r> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final GroupedStatisticsSortedBy statisticsSortedBy;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ StatisticsFragment f24465h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$r$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ GroupedStatisticsSortedBy f24466e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ StatisticsFragment f24467i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(GroupedStatisticsSortedBy groupedStatisticsSortedBy, StatisticsFragment statisticsFragment) {
                super(3);
                this.f24466e = groupedStatisticsSortedBy;
                this.f24467i = statisticsFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m23244c(StatisticsFragment this$0, GroupedStatisticsSortedBy statisticsSortedBy, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(statisticsSortedBy, "$statisticsSortedBy");
                Intrinsics3.m34264d(view);
                this$0.m23129l0(statisticsSortedBy, view);
            }

            /* JADX INFO: renamed from: b */
            public final void m23245b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) aVar.m8778b(C7990f.f27946i9);
                if (textView != null) {
                    textView.setText(C7996l.f29989iB);
                }
                TextView textView2 = (TextView) aVar.m8778b(C7990f.f27635G8);
                if (textView2 != null) {
                    final GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.f24466e;
                    final StatisticsFragment statisticsFragment = this.f24467i;
                    Context context = textView2.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    textView2.setText(StatisticsSortedByExtensions.m28751a(groupedStatisticsSortedBy, context));
                    textView2.setOnClickListener(new View.OnClickListener() { // from class: l2.E0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            StatisticsFragment.C6573r.a.m23244c(statisticsFragment, groupedStatisticsSortedBy, view2);
                        }
                    });
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m23245b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$r$b */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$r;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$r;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6573r, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24468e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6573r it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$r$c */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$r;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$r;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6573r, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ GroupedStatisticsSortedBy f24469e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
                super(1);
                this.f24469e = groupedStatisticsSortedBy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6573r it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f24469e == it.getStatisticsSortedBy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6573r(StatisticsFragment statisticsFragment, GroupedStatisticsSortedBy statisticsSortedBy) {
            super(C7991g.f28460x4, new a(statisticsSortedBy, statisticsFragment), null, b.f24468e, new c(statisticsSortedBy), false, 36, null);
            Intrinsics3.m34267g(statisticsSortedBy, "statisticsSortedBy");
            this.f24465h = statisticsFragment;
            this.statisticsSortedBy = statisticsSortedBy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final GroupedStatisticsSortedBy getStatisticsSortedBy() {
            return this.statisticsSortedBy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$s */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;", "type", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "networkType", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V", "g", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;", "j", "()Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;", "h", "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6574s extends AbstractC1350S<C6574s> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final EnumC6575t type;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final NetworkTypeForUI networkType;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StatisticsFragment f24472i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$s$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ EnumC6575t f24473e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ NetworkTypeForUI f24474i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ StatisticsFragment f24475j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(EnumC6575t enumC6575t, NetworkTypeForUI networkTypeForUI, StatisticsFragment statisticsFragment) {
                super(3);
                this.f24473e = enumC6575t;
                this.f24474i = networkTypeForUI;
                this.f24475j = statisticsFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m23251c(StatisticsFragment this$0, EnumC6575t type, NetworkTypeForUI networkType, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(type, "$type");
                Intrinsics3.m34267g(networkType, "$networkType");
                Intrinsics3.m34264d(view);
                this$0.m23131n0(type, networkType, view);
            }

            /* JADX INFO: renamed from: b */
            public final void m23252b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) aVar.m8778b(C7990f.f27946i9);
                if (textView != null) {
                    textView.setText(this.f24473e.getTextId());
                }
                TextView textView2 = (TextView) aVar.m8778b(C7990f.f27635G8);
                if (textView2 != null) {
                    final NetworkTypeForUI networkTypeForUI = this.f24474i;
                    final StatisticsFragment statisticsFragment = this.f24475j;
                    final EnumC6575t enumC6575t = this.f24473e;
                    Context context = textView2.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    textView2.setText(NetworkTypeForUIExtensions.m28743a(networkTypeForUI, context));
                    textView2.setOnClickListener(new View.OnClickListener() { // from class: l2.F0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            StatisticsFragment.C6574s.a.m23251c(statisticsFragment, enumC6575t, networkTypeForUI, view2);
                        }
                    });
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m23252b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$s$b */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6574s, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ EnumC6575t f24476e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(EnumC6575t enumC6575t) {
                super(1);
                this.f24476e = enumC6575t;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6574s it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f24476e == it.getType());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$s$c */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;", "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6574s, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ NetworkTypeForUI f24477e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(NetworkTypeForUI networkTypeForUI) {
                super(1);
                this.f24477e = networkTypeForUI;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6574s it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f24477e == it.getNetworkType());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6574s(StatisticsFragment statisticsFragment, EnumC6575t type, NetworkTypeForUI networkType) {
            super(C7991g.f28460x4, new a(type, networkType, statisticsFragment), null, new b(type), new c(networkType), false, 36, null);
            Intrinsics3.m34267g(type, "type");
            Intrinsics3.m34267g(networkType, "networkType");
            this.f24472i = statisticsFragment;
            this.type = type;
            this.networkType = networkType;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final NetworkTypeForUI getNetworkType() {
            return this.networkType;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final EnumC6575t getType() {
            return this.type;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$t */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;", "", "", "textId", "<init>", "(Ljava/lang/String;II)V", "I", "getTextId", "()I", "Requests", "DataUsage", "Dns", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC6575t {
        Requests(C7996l.f29774dB),
        DataUsage(C7996l.f29689bB),
        Dns(C7996l.f29731cB);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
        private final int textId;

        EnumC6575t(int i10) {
            this.textId = i10;
        }

        public static EnumEntries<EnumC6575t> getEntries() {
            return $ENTRIES;
        }

        public final int getTextId() {
            return this.textId;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$u */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LV2/m$j;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6576u extends Lambda implements Function1<OptionalHolder<StatisticsViewModel.j>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImageView f24479i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ CollapsingView f24480j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ImageView f24481k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$u$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImageView f24482e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ImageView f24483i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ImageView imageView, ImageView imageView2) {
                super(0);
                this.f24482e = imageView;
                this.f24483i = imageView2;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ImageView imageView = this.f24482e;
                if (imageView != null) {
                    imageView.setEnabled(true);
                }
                ImageView imageView2 = this.f24483i;
                if (imageView2 == null) {
                    return;
                }
                imageView2.setEnabled(true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6576u(ImageView imageView, CollapsingView collapsingView, ImageView imageView2) {
            super(1);
            this.f24479i = imageView;
            this.f24480j = collapsingView;
            this.f24481k = imageView2;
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
        public final void m23255a(OptionalHolder<StatisticsViewModel.j> it) {
            Intrinsics3.m34267g(it, "it");
            StatisticsFragment statisticsFragment = StatisticsFragment.this;
            ImageView datePeriodOption = this.f24479i;
            Intrinsics3.m34266f(datePeriodOption, "$datePeriodOption");
            statisticsFragment.m23125f0(datePeriodOption, it);
            RecyclerAssistant recyclerAssistant = StatisticsFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            StatisticsFragment statisticsFragment2 = StatisticsFragment.this;
            statisticsFragment2.recyclerAssistant = statisticsFragment2.m23112e0(it);
            Animation animation = Animation.f32811a;
            AnimationView animationView = StatisticsFragment.this.progress;
            RecyclerView recyclerView = null;
            if (animationView == null) {
                Intrinsics3.m34284x("progress");
                animationView = null;
            }
            RecyclerView recyclerView2 = StatisticsFragment.this.recycler;
            if (recyclerView2 == null) {
                Intrinsics3.m34284x("recycler");
            } else {
                recyclerView = recyclerView2;
            }
            CollapsingView collapsingView = this.f24480j;
            ImageView imageView = this.f24481k;
            ImageView imageView2 = this.f24479i;
            animation.m29573n(animationView, new View[]{recyclerView, collapsingView, imageView, imageView2}, new a(imageView, imageView2));
            StatisticsFragment statisticsFragment3 = StatisticsFragment.this;
            ImageView option = this.f24481k;
            Intrinsics3.m34266f(option, "$option");
            statisticsFragment3.m23126h0(option);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<StatisticsViewModel.j> optionalHolder) {
            m23255a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$v */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6577v implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f24484a;

        public C6577v(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f24484a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f24484a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f24484a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$w */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LF2/g;", "item", "Le7/E;", "a", "(LF2/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6578w extends Lambda implements Function1<SelectedItem3, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<SelectedItem3> f24485e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Holder<Boolean> f24486i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerAdapter.b f24487j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ UniversalViewHolder.a f24488k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Map<SelectedItem3, C6560e> f24489l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ StatisticsFragment f24490m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6578w(OptionalHolder<SelectedItem3> optionalHolder, Holder<Boolean> holder, RecyclerAdapter.b bVar, UniversalViewHolder.a aVar, Map<SelectedItem3, C6560e> map, StatisticsFragment statisticsFragment) {
            super(1);
            this.f24485e = optionalHolder;
            this.f24486i = holder;
            this.f24487j = bVar;
            this.f24488k = aVar;
            this.f24489l = map;
            this.f24490m = statisticsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m23256a(SelectedItem3 selectedItem3) {
            C6560e c6560e;
            this.f24485e.m1367e(selectedItem3);
            if (selectedItem3 == null && this.f24486i.m1361a().booleanValue()) {
                this.f24486i.m1362b(Boolean.FALSE);
                this.f24487j.m8641n(this.f24488k);
                return;
            }
            if (selectedItem3 == null || this.f24486i.m1361a().booleanValue()) {
                if (selectedItem3 == null || (c6560e = this.f24489l.get(selectedItem3)) == null) {
                    return;
                }
                this.f24487j.m8643p(this.f24488k, new C6561f(this.f24490m, c6560e));
                return;
            }
            C6560e c6560e2 = this.f24489l.get(selectedItem3);
            if (c6560e2 == null) {
                return;
            }
            this.f24486i.m1362b(Boolean.TRUE);
            this.f24487j.m8632e(this.f24488k, new C6561f(this.f24490m, c6560e2));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SelectedItem3 selectedItem3) {
            m23256a(selectedItem3);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$x */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LF2/f;", "item", "Le7/E;", "a", "(LF2/f;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6579x extends Lambda implements Function1<SelectedItem2, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<SelectedItem2> f24491e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Holder<Boolean> f24492i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerAdapter.b f24493j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ UniversalViewHolder.a f24494k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Map<SelectedItem2, C6560e> f24495l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ StatisticsFragment f24496m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6579x(OptionalHolder<SelectedItem2> optionalHolder, Holder<Boolean> holder, RecyclerAdapter.b bVar, UniversalViewHolder.a aVar, Map<SelectedItem2, C6560e> map, StatisticsFragment statisticsFragment) {
            super(1);
            this.f24491e = optionalHolder;
            this.f24492i = holder;
            this.f24493j = bVar;
            this.f24494k = aVar;
            this.f24495l = map;
            this.f24496m = statisticsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m23257a(SelectedItem2 selectedItem2) {
            C6560e c6560e;
            this.f24491e.m1367e(selectedItem2);
            if (selectedItem2 == null && this.f24492i.m1361a().booleanValue()) {
                this.f24492i.m1362b(Boolean.FALSE);
                this.f24493j.m8641n(this.f24494k);
                return;
            }
            if (selectedItem2 == null || this.f24492i.m1361a().booleanValue()) {
                if (selectedItem2 == null || (c6560e = this.f24495l.get(selectedItem2)) == null) {
                    return;
                }
                this.f24493j.m8643p(this.f24494k, new C6561f(this.f24496m, c6560e));
                return;
            }
            C6560e c6560e2 = this.f24495l.get(selectedItem2);
            if (c6560e2 == null) {
                return;
            }
            this.f24492i.m1362b(Boolean.TRUE);
            this.f24493j.m8632e(this.f24494k, new C6561f(this.f24496m, c6560e2));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SelectedItem2 selectedItem2) {
            m23257a(selectedItem2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$y */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6580y extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<StatisticsViewModel.j> f24497e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StatisticsFragment f24498i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$y$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<StatisticsViewModel.j> f24499e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ StatisticsFragment f24500i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<StatisticsViewModel.j> optionalHolder, StatisticsFragment statisticsFragment) {
                super(1);
                this.f24499e = optionalHolder;
                this.f24500i = statisticsFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                StatisticsViewModel.j jVarM1363a = this.f24499e.m1363a();
                if (jVarM1363a == null) {
                    return;
                }
                this.f24500i.m23121X(entities, jVarM1363a);
                this.f24500i.m23118U(entities, jVarM1363a);
                this.f24500i.m23120W(entities, jVarM1363a);
                this.f24500i.m23119V(entities, jVarM1363a);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$y$b */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f24501e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$y$b$a */
            /* JADX INFO: compiled from: StatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "it", "", "a", "(LN4/S;I)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, Integer, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f24502e = new a();

                public a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final Boolean m23260a(AbstractC1350S<?> hideIf, int i10) {
                    Intrinsics3.m34267g(hideIf, "$this$hideIf");
                    return Boolean.TRUE;
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Boolean mo40893invoke(AbstractC1350S<?> abstractC1350S, Integer num) {
                    return m23260a(abstractC1350S, num.intValue());
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m23259a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8578e(a.f24502e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m23259a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6580y(OptionalHolder<StatisticsViewModel.j> optionalHolder, StatisticsFragment statisticsFragment) {
            super(1);
            this.f24497e = optionalHolder;
            this.f24498i = statisticsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m23258a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f24497e, this.f24498i));
            linearRecycler.m8718q(b.f24501e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m23258a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$z */
    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6581z extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f24503e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StatisticsFragment f24504i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$z$a */
        /* JADX INFO: compiled from: StatisticsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f24505e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ StatisticsFragment f24506i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.StatisticsFragment$z$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: StatisticsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11547a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ StatisticsFragment f24507e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f24508i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11547a(StatisticsFragment statisticsFragment, View view) {
                    super(0);
                    this.f24507e = statisticsFragment;
                    this.f24508i = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f24507e.m23127j0(this.f24508i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view, StatisticsFragment statisticsFragment) {
                super(1);
                this.f24505e = view;
                this.f24506i = statisticsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m23262a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                Context context = this.f24505e.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                item.m7703g(Integer.valueOf(ColorExtensions.m40365a(context, C7986b.f27273G)));
                item.m7702f(new C11547a(this.f24506i, this.f24505e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m23262a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6581z(View view, StatisticsFragment statisticsFragment) {
            super(1);
            this.f24503e = view;
            this.f24504i = statisticsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m23261a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            popup.m7708c(C7990f.f27906f2, new a(this.f24503e, this.f24504i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m23261a(popupPackager);
            return Unit.f31232a;
        }
    }

    public StatisticsFragment() {
        C6551H c6551h = new C6551H(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6553J(new C6552I(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(StatisticsViewModel.class), new C6554K(lazy5M27661a), new C6555L(null, lazy5M27661a), c6551h);
        DI di = DI.f41138a;
        this.iconCache = LazyJVM.m27662b(new C6549F(null));
        this.localization = LazyJVM.m27662b(new C6550G(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public final MemCache<String, Icon> m23109Z() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public final Localization m23110a0() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public final void m23111d0(ConstructTTTS constructTTTS, Map<SelectedItem3, C6560e> map, Holder<Boolean> holder, OptionalHolder<SelectedItem3> optionalHolder, RecyclerAdapter.b bVar, UniversalViewHolder.a aVar) {
        constructTTTS.setItemSelectedQuietly(optionalHolder.m1363a());
        constructTTTS.setOnItemSelectedListener(new C6578w(optionalHolder, holder, bVar, aVar, map, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public final RecyclerAssistant m23112e0(OptionalHolder<StatisticsViewModel.j> configurationHolder) {
        RecyclerView recyclerView = this.recycler;
        if (recyclerView == null) {
            Intrinsics3.m34284x("recycler");
            recyclerView = null;
        }
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6580y(configurationHolder, this), 2, null);
    }

    /* JADX INFO: renamed from: g0 */
    public static final void m23113g0(StatisticsFragment this$0, StatisticsViewModel.j configuration, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(configuration, "$configuration");
        DatePeriod datePeriod = configuration.getDatePeriod();
        Intrinsics3.m34264d(view);
        this$0.m23130m0(datePeriod, view);
    }

    /* JADX INFO: renamed from: i0 */
    public static final void m23114i0(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: renamed from: U */
    public final void m23118U(List<AbstractC1350S<?>> list, StatisticsViewModel.j jVar) {
        List listM28624m;
        list.add(new C6572q(this, jVar.getStatisticsSortedByForApplications()));
        List<AppStatisticsToShow> list2 = (List) CollectionExtensions.m39815b(jVar.m12605b());
        if (list2 != null) {
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(list2, 10));
            for (AppStatisticsToShow appStatisticsToShow : list2) {
                List<CompanyStatisticsToShow> list3 = jVar.m12604a().get(appStatisticsToShow.getPackageName());
                if (list3 != null) {
                    listM28624m = new ArrayList(Iterables2.m28635x(list3, 10));
                    Iterator<T> it = list3.iterator();
                    while (it.hasNext()) {
                        listM28624m.add(new C6567l(this, (CompanyStatisticsToShow) it.next()));
                    }
                } else {
                    listM28624m = Collections4.m28624m();
                }
                arrayList.add(new C6556a(this, appStatisticsToShow, listM28624m, new Holder(Boolean.FALSE)));
            }
            list.addAll(arrayList);
            if (jVar.getShowSeeMoreApplications()) {
                list.add(new C6570o());
            }
        } else {
            list.add(new C6557b());
        }
        list.add(new C6573r(this, jVar.getStatisticsSortedByForCompanies()));
        List list4 = (List) CollectionExtensions.m39815b(jVar.m12615l());
        if (list4 == null) {
            list.add(new C6563h());
            return;
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(list4, 10));
        Iterator it2 = list4.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new C6562g(this, (CompanyStatisticsToShow) it2.next()));
        }
        list.addAll(arrayList2);
        if (jVar.getShowSeeMoreCompanies()) {
            list.add(new C6571p());
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m23119V(List<AbstractC1350S<?>> list, StatisticsViewModel.j jVar) {
        list.add(new C6559d());
        list.add(new C6558c(jVar.getBatteryUsageMah()));
    }

    /* JADX INFO: renamed from: W */
    public final void m23120W(List<AbstractC1350S<?>> list, StatisticsViewModel.j jVar) {
        list.add(new C6574s(this, EnumC6575t.Dns, jVar.getNetworkTypeForDns()));
        StatisticsViewModel.BundleForDnsDataUsage bundleForDnsDataUsage = jVar.getBundleForDnsDataUsage();
        StatisticsViewModel.BundleForDnsDataUsageCharts bundleForDnsDataUsageCharts = jVar.getBundleForDnsDataUsageCharts();
        DatePeriod datePeriod = jVar.getDatePeriod();
        Boolean bool = Boolean.FALSE;
        list.add(new C6565j(this, bundleForDnsDataUsage, bundleForDnsDataUsageCharts, datePeriod, new Holder(bool), new OptionalHolder(null, 1, null)));
        list.add(new C6566k(this, jVar.getBundleForDnsRequests(), jVar.getBundleForDnsRequestsCharts(), jVar.getDatePeriod(), new Holder(bool), new OptionalHolder(null, 1, null)));
    }

    /* JADX INFO: renamed from: X */
    public final void m23121X(List<AbstractC1350S<?>> list, StatisticsViewModel.j jVar) {
        list.add(new C6574s(this, EnumC6575t.Requests, jVar.getNetworkTypeForRequests()));
        StatisticsViewModel.BundleForRequests bundleForRequests = jVar.getBundleForRequests();
        StatisticsViewModel.BundleForRequestsCharts bundleForRequestsCharts = jVar.getBundleForRequestsCharts();
        DatePeriod datePeriod = jVar.getDatePeriod();
        Boolean bool = Boolean.FALSE;
        list.add(new C6569n(this, bundleForRequests, bundleForRequestsCharts, datePeriod, new Holder(bool), new OptionalHolder(null, 1, null)));
        list.add(new C6568m());
        list.add(new C6574s(this, EnumC6575t.DataUsage, jVar.getNetworkTypeForDataUsage()));
        list.add(new C6564i(this, jVar.getBundleForDataUsage(), jVar.getBundleForDataUsageCharts(), jVar.getDatePeriod(), new Holder(bool), new OptionalHolder(null, 1, null)));
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.StatisticsScreen;
    }

    /* JADX INFO: renamed from: b0 */
    public final StatisticsViewModel m23123b0() {
        return (StatisticsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m23124c0(ConstructTTS constructTTS, Map<SelectedItem2, C6560e> map, Holder<Boolean> holder, OptionalHolder<SelectedItem2> optionalHolder, RecyclerAdapter.b bVar, UniversalViewHolder.a aVar) {
        constructTTS.setItemSelectedQuietly(optionalHolder.m1363a());
        constructTTS.setOnItemSelectedListener(new C6579x(optionalHolder, holder, bVar, aVar, map, this));
    }

    /* JADX INFO: renamed from: f0 */
    public final void m23125f0(ImageView datePeriodOption, OptionalHolder<StatisticsViewModel.j> configurationHolder) {
        final StatisticsViewModel.j jVarM1363a = configurationHolder.m1363a();
        if (jVarM1363a == null) {
            return;
        }
        datePeriodOption.setImageResource(LongRangeExtensions.m34910a(jVarM1363a.getDatePeriod()));
        datePeriodOption.setOnClickListener(new View.OnClickListener() { // from class: l2.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StatisticsFragment.m23113g0(this.f36931e, jVarM1363a, view);
            }
        });
    }

    /* JADX INFO: renamed from: h0 */
    public final void m23126h0(View option) {
        final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(option, C7992h.f28496u, new C6581z(option, this));
        option.setOnClickListener(new View.OnClickListener() { // from class: l2.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StatisticsFragment.m23114i0(popupInterface2M7711a, view);
            }
        });
    }

    /* JADX INFO: renamed from: j0 */
    public final void m23127j0(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Clear all statistics", null, sourceView, new C6544A(), 4, null);
    }

    /* JADX INFO: renamed from: k0 */
    public final void m23128k0(GroupedStatisticsSortedBy selectedStatisticsSortedBy, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activity, "Select the app statistic for applications on the main statistics screen", null, sourceView, new C6545B(selectedStatisticsSortedBy, this), 4, null);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m23129l0(GroupedStatisticsSortedBy selectedStatisticsSortedBy, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activity, "Select the app statistic for companies on the main statistics screen", null, sourceView, new C6546C(selectedStatisticsSortedBy, this), 4, null);
    }

    /* JADX INFO: renamed from: m0 */
    public final void m23130m0(DatePeriod selectedDatePeriod, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activity, "Select the date period on the Statistics fragment", null, sourceView, new C6547D(selectedDatePeriod, this), 4, null);
    }

    /* JADX INFO: renamed from: n0 */
    public final void m23131n0(EnumC6575t entityType, NetworkTypeForUI selectedNetworkType, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activity, "Select the network type for the entity type '" + entityType + "'", null, sourceView, new C6548E(selectedNetworkType, entityType, this), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28325e2, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.recyclerAssistant = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m23123b0().m12541u();
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        this.recycler = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(C7990f.f28109x7);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        this.progress = (AnimationView) viewFindViewById2;
        ImageView imageView = (ImageView) view.findViewById(C7990f.f27944i7);
        imageView.setEnabled(false);
        ImageView imageView2 = (ImageView) view.findViewById(C7990f.f27662J2);
        imageView2.setEnabled(false);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        RealTimeLiveData<OptionalHolder<StatisticsViewModel.j>> realTimeLiveDataM12533l = m23123b0().m12533l();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM12533l.observe(viewLifecycleOwner, new C6577v(new C6576u(imageView2, collapsingView, imageView)));
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f28133z9)))));
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m23123b0(), null, 1, null);
    }
}
