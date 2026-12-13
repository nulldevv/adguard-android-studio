package com.adguard.android.p298ui.fragment;

import android.animation.Animator;
import android.content.Context;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.IdRes;
import androidx.core.widget.NestedScrollView;
import com.adguard.android.p298ui.fragment.BatteryUsageFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.chart.ChartView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITT;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlinx.datetime.internal.dateCalculations;
import p032D1.Links;
import p152P1.BackButtonTelemetryTrackingFragment;
import p225W4.ShadowExtensions2;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.MapsJVM;
import p334f7._Collections;
import p343g5.Navigation2;
import p354h5.Animation;
import p367i7.Comparisons;
import p407m3.Bus;
import p409m5.Points3;
import p436p.BatteryManager;
import p436p.BatteryUsage;
import p440p3.Subscription2;
import p442p5.EndTextBlock;
import p483t2.Traffic;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p518w4.ChartHandler;
import p518w4.ChartPackager;
import p518w4.ChartPackager2;
import p518w4.LegendHandler2;
import p529x4.LabelHandler3;
import p529x4.TextHandler2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: BatteryUsageFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ^2\u00020\u0001:\u0001_B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001a\u001a\u00020\u000e*\u00020\n2\f\b\u0001\u0010\u0019\u001a\u00020\u0017\"\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u0016J\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020 2\u0006\u0010#\u001a\u00020\u001eH\u0002¢\u0006\u0004\b$\u0010\"J\u0017\u0010&\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001eH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001eH\u0002¢\u0006\u0004\b(\u0010'J\u0017\u0010)\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001eH\u0002¢\u0006\u0004\b)\u0010'R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u00103R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010<R\u0018\u0010C\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010<R\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR$\u0010]\u001a\u0012\u0012\u0004\u0012\u00020Y0Xj\b\u0012\u0004\u0012\u00020Y`Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006`"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/BatteryUsageFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "Lp/a$c;", "usage", "M", "(Lp/a$c;)V", "", "", "ids", "E", "(Landroid/view/View;[I)V", "O", "P", "", "time", "", "K", "(J)Ljava/lang/String;", "traffic", "L", "seconds", "G", "(J)J", "I", "J", "Lm3/e;", "m", "Le7/g;", "A", "()Lm3/e;", "bus", "Lp/a;", "n", "F", "()Lp/a;", "batteryManager", "LD1/h;", "o", "H", "()LD1/h;", "links", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;", "p", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;", "cpuForeground", "q", "cpuBackground", "r", "mobileData", "s", "wifiData", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "t", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "dailyUsageMah", "Landroid/widget/TextView;", "u", "Landroid/widget/TextView;", "dailyUsagePercent", "Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;", "v", "Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;", "chartView", "Landroidx/core/widget/NestedScrollView;", "w", "Landroidx/core/widget/NestedScrollView;", "usageDetails", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "x", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "progress", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "y", "Ljava/util/ArrayList;", "subscriptions", "z", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BatteryUsageFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 batteryManager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ConstructITT cpuForeground;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public ConstructITT cpuBackground;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public ConstructITT mobileData;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public ConstructITT wifiData;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public ConstructITI dailyUsageMah;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public TextView dailyUsagePercent;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public ChartView chartView;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public NestedScrollView usageDetails;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public AnimationView progress;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.BatteryUsageFragment$b */
    /* JADX INFO: compiled from: BatteryUsageFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4649b extends FunctionReferenceImpl implements Function1<BatteryManager.c, Unit> {
        public C4649b(Object obj) {
            super(1, obj, BatteryUsageFragment.class, "onBatteryUsageReceived", "onBatteryUsageReceived(Lcom/adguard/android/management/battery/BatteryManager$BatteryUsageHistory;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m17495b(BatteryManager.c p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((BatteryUsageFragment) this.receiver).m17492M(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(BatteryManager.c cVar) {
            m17495b(cVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.BatteryUsageFragment$c */
    /* JADX INFO: compiled from: BatteryUsageFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lw4/b;", "", "", "Lm5/j;", "Le7/E;", "a", "(Lw4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4650c extends Lambda implements Function1<ChartPackager<Long, Float, Points3>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<Points3> f16424e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BatteryManager.c f16425i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ BatteryUsageFragment f16426j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.BatteryUsageFragment$c$a */
        /* JADX INFO: compiled from: BatteryUsageFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lw4/a;", "", "", "Lm5/j;", "Le7/E;", "a", "(Lw4/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ChartHandler<Long, Float, Points3>, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f16427e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m17497a(ChartHandler<Long, Float, Points3> data) {
                Intrinsics3.m34267g(data, "$this$data");
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ChartHandler<Long, Float, Points3> chartHandler) {
                m17497a(chartHandler);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.BatteryUsageFragment$c$b */
        /* JADX INFO: compiled from: BatteryUsageFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lw4/g;", "Le7/E;", "a", "(Lw4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<LegendHandler2, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BatteryManager.c f16428e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ BatteryUsageFragment f16429i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.BatteryUsageFragment$c$b$a */
            /* JADX INFO: compiled from: Comparisons.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return Comparisons.m29845d(Long.valueOf(((Date) t10).getTime()), Long.valueOf(((Date) t11).getTime()));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(BatteryManager.c cVar, BatteryUsageFragment batteryUsageFragment) {
                super(1);
                this.f16428e = cVar;
                this.f16429i = batteryUsageFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m17498a(LegendHandler2 legend) {
                Intrinsics3.m34267g(legend, "$this$legend");
                List listM28185S0 = _Collections.m28185S0(this.f16428e.m37134a().keySet(), new a());
                Tuples tuples = new Tuples(_Collections.m28214l0(listM28185S0), _Collections.m28225w0(listM28185S0));
                Date date = (Date) tuples.m27664a();
                Date date2 = (Date) tuples.m27665b();
                legend.m39562j(DateFormat.getTimeFormat(this.f16429i.getContext()).format(date));
                legend.m39561i(DateFormat.getTimeFormat(this.f16429i.getContext()).format(date2));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LegendHandler2 legendHandler2) {
                m17498a(legendHandler2);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.BatteryUsageFragment$c$c */
        /* JADX INFO: compiled from: BatteryUsageFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lx4/d;", "", "", "Lm5/j;", "Le7/E;", "a", "(Lx4/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<LabelHandler3<Long, Float, Points3>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BatteryUsageFragment f16430e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.BatteryUsageFragment$c$c$a */
            /* JADX INFO: compiled from: BatteryUsageFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lx4/g;", "", "", "Lm5/j;", "Le7/E;", "a", "(Lx4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<TextHandler2<Long, Float, Points3>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ BatteryUsageFragment f16431e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.BatteryUsageFragment$c$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: BatteryUsageFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lm5/j;", "point", "", "a", "(Lm5/j;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11113a extends Lambda implements Function1<Points3, String> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ BatteryUsageFragment f16432e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11113a(BatteryUsageFragment batteryUsageFragment) {
                        super(1);
                        this.f16432e = batteryUsageFragment;
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final String invoke(Points3 point) {
                        Intrinsics3.m34267g(point, "point");
                        return FragmentExtensions.m23996e(this.f16432e, C7996l.f29682b4, new Object[]{Double.valueOf((((double) point.m35076b().floatValue()) * ((double) 100)) / this.f16432e.m17485F().m37119m()), point.m35076b(), DateFormat.format("d MMM HH:mm", point.m35075a().longValue())}, null, 4, null);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(BatteryUsageFragment batteryUsageFragment) {
                    super(1);
                    this.f16431e = batteryUsageFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m17500a(TextHandler2<Long, Float, Points3> text) {
                    Intrinsics3.m34267g(text, "$this$text");
                    text.m39873g(new C11113a(this.f16431e));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(TextHandler2<Long, Float, Points3> textHandler2) {
                    m17500a(textHandler2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(BatteryUsageFragment batteryUsageFragment) {
                super(1);
                this.f16430e = batteryUsageFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m17499a(LabelHandler3<Long, Float, Points3> label) {
                Intrinsics3.m34267g(label, "$this$label");
                label.m39859d(new a(this.f16430e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LabelHandler3<Long, Float, Points3> labelHandler3) {
                m17499a(labelHandler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4650c(List<Points3> list, BatteryManager.c cVar, BatteryUsageFragment batteryUsageFragment) {
            super(1);
            this.f16424e = list;
            this.f16425i = cVar;
            this.f16426j = batteryUsageFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m17496a(ChartPackager<Long, Float, Points3> chart) {
            Intrinsics3.m34267g(chart, "$this$chart");
            chart.m39532a(this.f16424e, a.f16427e);
            chart.m39534c(new b(this.f16425i, this.f16426j));
            chart.m39533b(new c(this.f16426j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ChartPackager<Long, Float, Points3> chartPackager) {
            m17496a(chartPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.BatteryUsageFragment$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4651d extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16433e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4651d(String str) {
            super(0);
            this.f16433e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f16433e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.BatteryUsageFragment$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4652e extends Lambda implements InterfaceC10177a<BatteryManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16434e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4652e(String str) {
            super(0);
            this.f16434e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p.a] */
        @Override // p488t7.InterfaceC10177a
        public final BatteryManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(BatteryManager.class), this.f16434e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.BatteryUsageFragment$f */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4653f extends Lambda implements InterfaceC10177a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16435e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4653f(String str) {
            super(0);
            this.f16435e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.h, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Links invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Links.class), this.f16435e);
        }
    }

    public BatteryUsageFragment() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C4651d(null));
        this.batteryManager = LazyJVM.m27662b(new C4652e(null));
        this.links = LazyJVM.m27662b(new C4653f(null));
        this.subscriptions = new ArrayList<>();
    }

    /* JADX INFO: renamed from: A */
    private final Bus m17479A() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: N */
    public static final void m17483N(ImageView imageView, BatteryUsageFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Navigation2 navigation2 = Navigation2.f32346a;
        Context context = imageView.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        Navigation2.m29027F(navigation2, context, this$0.m17487H().mo1639b(), imageView, false, 8, null);
    }

    /* JADX INFO: renamed from: E */
    public final void m17484E(View view, @IdRes int... iArr) {
        for (int i10 : iArr) {
            View viewFindViewById = view.findViewById(i10);
            if (viewFindViewById != null) {
                viewFindViewById.setClickable(false);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final BatteryManager m17485F() {
        return (BatteryManager) this.batteryManager.getValue();
    }

    /* JADX INFO: renamed from: G */
    public final long m17486G(long seconds) {
        return seconds / ((long) dateCalculations.SECONDS_PER_HOUR);
    }

    /* JADX INFO: renamed from: H */
    public final Links m17487H() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: renamed from: I */
    public final long m17488I(long seconds) {
        long j10 = 60;
        return (seconds - ((m17486G(seconds) * j10) * j10)) / j10;
    }

    /* JADX INFO: renamed from: J */
    public final long m17489J(long seconds) {
        long j10 = 60;
        return (seconds - ((m17486G(seconds) * j10) * j10)) - (m17488I(seconds) * j10);
    }

    /* JADX INFO: renamed from: K */
    public final String m17490K(long time) {
        long jM17486G = m17486G(time);
        long jM17488I = m17488I(time);
        long jM17489J = m17489J(time);
        return jM17486G > 0 ? FragmentExtensions.m23996e(this, C7996l.f29767d4, new Object[]{Long.valueOf(jM17486G), Long.valueOf(jM17488I), Long.valueOf(jM17489J)}, null, 4, null) : FragmentExtensions.m23996e(this, C7996l.f29810e4, new Object[]{Long.valueOf(jM17488I), Long.valueOf(jM17489J)}, null, 4, null);
    }

    /* JADX INFO: renamed from: L */
    public final String m17491L(long traffic) {
        Traffic trafficM38048d = Traffic.INSTANCE.m38048d(traffic);
        return FragmentExtensions.m23996e(this, trafficM38048d.getUnit().getPlaceholderId(), new Object[]{Double.valueOf(trafficM38048d.getTraffic())}, null, 4, null);
    }

    /* JADX INFO: renamed from: M */
    public final void m17492M(BatteryManager.c usage) {
        NestedScrollView nestedScrollView;
        AnimationView animationView;
        double processBatteryUsage = usage.getUsage().getProcessBatteryUsage() + usage.getUsage().getChildBatteryUsage();
        ConstructITI constructITI = this.dailyUsageMah;
        AnimationView animationView2 = null;
        if (constructITI == null) {
            Intrinsics3.m34284x("dailyUsageMah");
            constructITI = null;
        }
        constructITI.setMiddleSummary(FragmentExtensions.m23996e(this, C7996l.f29724c4, new Object[]{Double.valueOf(processBatteryUsage)}, null, 4, null));
        TextView textView = this.dailyUsagePercent;
        if (textView == null) {
            Intrinsics3.m34284x("dailyUsagePercent");
            textView = null;
        }
        textView.setText(FragmentExtensions.m23996e(this, C7996l.f29853f4, new Object[]{Double.valueOf((processBatteryUsage * ((double) 100)) / m17485F().m37119m())}, null, 4, null));
        ConstructITT constructITT = this.cpuForeground;
        if (constructITT != null) {
            EndTextBlock.a.m37254a(constructITT, m17490K(usage.getUsage().getChildForegroundCpuTimeSeconds() + usage.getUsage().getProcessForegroundCpuTimeSeconds()), null, 2, null);
        }
        ConstructITT constructITT2 = this.cpuBackground;
        if (constructITT2 != null) {
            EndTextBlock.a.m37254a(constructITT2, m17490K(usage.getUsage().getChildBackgroundCpuTimeSeconds() + usage.getUsage().getProcessBackgroundCpuTimeSeconds()), null, 2, null);
        }
        ConstructITT constructITT3 = this.mobileData;
        if (constructITT3 != null) {
            EndTextBlock.a.m37254a(constructITT3, m17491L(usage.getUsage().getMobileBytesTransmitted()), null, 2, null);
        }
        ConstructITT constructITT4 = this.wifiData;
        if (constructITT4 != null) {
            EndTextBlock.a.m37254a(constructITT4, m17491L(usage.getUsage().getWifiBytesTransmitted()), null, 2, null);
        }
        m17494P(usage);
        NestedScrollView nestedScrollView2 = this.usageDetails;
        if (nestedScrollView2 == null) {
            Intrinsics3.m34284x("usageDetails");
            nestedScrollView = null;
        } else {
            nestedScrollView = nestedScrollView2;
        }
        Animation.m29558g(nestedScrollView, false, 0L, 0L, null, 30, null);
        AnimationView animationView3 = this.progress;
        if (animationView3 == null) {
            Intrinsics3.m34284x("progress");
            animationView = null;
        } else {
            animationView = animationView3;
        }
        Animation.m29561k(animationView, false, 0L, 0L, null, 30, null);
        AnimationView animationView4 = this.progress;
        if (animationView4 == null) {
            Intrinsics3.m34284x("progress");
        } else {
            animationView2 = animationView4;
        }
        animationView2.m24171e();
    }

    /* JADX INFO: renamed from: O */
    public final void m17493O() {
        AnimationView animationView;
        Animation animation = Animation.f32811a;
        NestedScrollView nestedScrollView = this.usageDetails;
        if (nestedScrollView == null) {
            Intrinsics3.m34284x("usageDetails");
            nestedScrollView = null;
        }
        Animator animatorM29567w = Animation.m29567w(animation, nestedScrollView, 0L, 0L, 6, null);
        AnimationView animationView2 = this.progress;
        if (animationView2 == null) {
            Intrinsics3.m34284x("progress");
            animationView2 = null;
        }
        animationView2.m24170d();
        AnimationView animationView3 = this.progress;
        if (animationView3 == null) {
            Intrinsics3.m34284x("progress");
            animationView = null;
        } else {
            animationView = animationView3;
        }
        Animation.m29558g(animationView, false, 0L, 0L, null, 30, null);
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(5, -1);
        BatteryManager batteryManagerM17485F = m17485F();
        Date time = calendar.getTime();
        Intrinsics3.m34266f(time, "getTime(...)");
        batteryManagerM17485F.m37128v(time, date);
        animatorM29567w.start();
    }

    /* JADX INFO: renamed from: P */
    public final void m17494P(BatteryManager.c usage) {
        Map<Date, BatteryUsage> mapM37134a = usage.m37134a();
        ArrayList arrayList = new ArrayList(mapM37134a.size());
        for (Map.Entry<Date, BatteryUsage> entry : mapM37134a.entrySet()) {
            arrayList.add(new Points3(entry.getKey().getTime(), entry.getValue().getProcessBatteryUsage() + entry.getValue().getChildBatteryUsage()));
        }
        List listM28198b1 = _Collections.m28198b1(arrayList);
        ChartView chartView = this.chartView;
        NestedScrollView nestedScrollView = null;
        if (chartView == null) {
            Intrinsics3.m34284x("chartView");
            chartView = null;
        }
        NestedScrollView nestedScrollView2 = this.usageDetails;
        if (nestedScrollView2 == null) {
            Intrinsics3.m34284x("usageDetails");
        } else {
            nestedScrollView = nestedScrollView2;
        }
        ChartPackager2.m39536a(chartView, nestedScrollView, new C4650c(listM28198b1, usage, this));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28414r0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        Bus.a.m35008c(m17479A(), this.subscriptions, false, 2, null);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m17493O();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.cpuForeground = (ConstructITT) view.findViewById(C7990f.f27563A2);
        this.cpuBackground = (ConstructITT) view.findViewById(C7990f.f28126z2);
        this.mobileData = (ConstructITT) view.findViewById(C7990f.f27699M6);
        this.wifiData = (ConstructITT) view.findViewById(C7990f.f27812W9);
        View viewFindViewById = view.findViewById(C7990f.f28037r1);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        this.dailyUsageMah = (ConstructITI) viewFindViewById;
        View viewFindViewById2 = view.findViewById(C7990f.f28048s1);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        this.dailyUsagePercent = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(C7990f.f27815X1);
        Intrinsics3.m34266f(viewFindViewById3, "findViewById(...)");
        this.chartView = (ChartView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(C7990f.f28109x7);
        Intrinsics3.m34266f(viewFindViewById4, "findViewById(...)");
        this.progress = (AnimationView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(C7990f.f27724O9);
        NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById5;
        Intrinsics3.m34264d(nestedScrollView);
        ShadowExtensions2.m13025h(nestedScrollView, new View[0], null, 2, null);
        Intrinsics3.m34266f(viewFindViewById5, "apply(...)");
        this.usageDetails = nestedScrollView;
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f27990m9)))));
        final ImageView imageView = (ImageView) view.findViewById(C7990f.f27998n6);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: P1.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BatteryUsageFragment.m17483N(imageView, this, view2);
            }
        });
        m17484E(view, C7990f.f28037r1, C7990f.f27563A2, C7990f.f28126z2, C7990f.f27699M6, C7990f.f27812W9);
        this.subscriptions.add(m17479A().mo35002b(Reflection.m34216b(BatteryManager.c.class), true, false, true, new C4649b(this)));
    }
}
