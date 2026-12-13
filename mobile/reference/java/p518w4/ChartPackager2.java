package p518w4;

import android.annotation.SuppressLint;
import android.view.ViewGroup;
import com.adguard.mobile.multikit.common.p300ui.view.chart.ChartView;
import p323e7.Unit;
import p409m5.Points;
import p420n5.ChartViewScrollEventsInterceptor;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: w4.c, reason: use source file name */
/* JADX INFO: compiled from: ChartPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001as\u0010\r\u001a\u00020\u000b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\u0014\b\u0002\u0010\u0004*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072$\u0010\f\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"", "X", "Y", "Lm5/a;", "P", "Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;", "view", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function1;", "Lw4/b;", "Le7/E;", "block", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ChartPackager2 {

    /* JADX INFO: renamed from: w4.c$a */
    /* JADX INFO: compiled from: ChartPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\u0014\b\u0002\u0010\u0004*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"", "X", "Y", "Lm5/a;", "P", "", "a", "()Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Integer> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ViewGroup f41516e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ViewGroup viewGroup) {
            super(0);
            this.f41516e = viewGroup;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(this.f41516e.getScrollY());
        }
    }

    /* JADX INFO: renamed from: w4.c$b */
    /* JADX INFO: compiled from: ChartPackager.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\u0014\b\u0002\u0010\u0004*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"", "X", "Y", "Lm5/a;", "P", "", "a", "()Ljava/lang/Float;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Float> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ViewGroup f41517e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ViewGroup viewGroup) {
            super(0);
            this.f41517e = viewGroup;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke() {
            return Float.valueOf(this.f41517e.getX());
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: a */
    public static final <X extends Number, Y extends Number, P extends Points<X, Y>> void m39536a(ChartView view, ViewGroup viewGroup, Function1<? super ChartPackager<X, Y, P>, Unit> block) {
        Intrinsics3.m34267g(view, "view");
        Intrinsics3.m34267g(block, "block");
        ChartPackager chartPackager = new ChartPackager(view);
        block.invoke(chartPackager);
        chartPackager.m39535d();
        Unit unit = Unit.f31232a;
        view.requestLayout();
        if (viewGroup != null) {
            viewGroup.setOnTouchListener(new ChartViewScrollEventsInterceptor(view, new a(viewGroup), new b(viewGroup)));
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m39537b(ChartView chartView, ViewGroup viewGroup, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            viewGroup = null;
        }
        m39536a(chartView, viewGroup, function1);
    }
}
