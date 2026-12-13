package p518w4;

import android.content.Context;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.ContextExtensions2;
import com.adguard.mobile.multikit.common.p300ui.view.chart.ChartView;
import java.lang.Number;
import java.util.Collection;
import p323e7.Unit;
import p363i3.C8495b;
import p409m5.ChartAdapter;
import p409m5.Points;
import p529x4.LabelHandler3;
import p538y3.StyleExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w4.b, reason: use source file name */
/* JADX INFO: compiled from: ChartPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\u0014\b\u0002\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u00020\u0006B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJA\u0010\u0011\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\u000b2$\u0010\u0010\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0014\u001a\u00020\u000f2$\u0010\u0010\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR(\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR*\u0010\"\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, m34209d2 = {"Lw4/b;", "", "X", "Y", "Lm5/a;", "P", "", "Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;", "view", "<init>", "(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;)V", "", "points", "Lkotlin/Function1;", "Lw4/a;", "Le7/E;", "block", "a", "(Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)V", "Lx4/d;", "b", "(Lkotlin/jvm/functions/Function1;)V", "Lw4/g;", "c", DateTokenConverter.CONVERTER_KEY, "()V", "Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;", "Landroid/content/Context;", "Landroid/content/Context;", "styledContext", "Lx4/d;", "labelHandler", "Lw4/d;", "Lw4/d;", "chartHandler", "Lw4/f;", "e", "Lw4/f;", "verticalOffsetHandler", "Lw4/e;", "f", "Lw4/e;", "legendHandler", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ChartPackager<X extends Number, Y extends Number, P extends Points<X, Y>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ChartView view;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Context styledContext;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public LabelHandler3<X, Y, P> labelHandler;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ChartHandler2<X, Y, P> chartHandler;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public VerticalOffsetHandler verticalOffsetHandler;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public LegendHandler legendHandler;

    public ChartPackager(ChartView view) {
        Intrinsics3.m34267g(view, "view");
        this.view = view;
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        Context contextM40393a = StyleExtensions.m40393a(context, C8495b.f33120e);
        Context context2 = view.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        Context contextM23985e = ContextExtensions2.m23985e(contextM40393a, context2, C8495b.f33088Q);
        this.styledContext = contextM23985e;
        this.labelHandler = new LabelHandler3<>(contextM23985e);
        this.verticalOffsetHandler = new VerticalOffsetHandler(contextM23985e);
        this.legendHandler = new LegendHandler(contextM23985e);
    }

    /* JADX INFO: renamed from: a */
    public final void m39532a(Collection<? extends P> points, Function1<? super ChartHandler<X, Y, P>, Unit> block) {
        Intrinsics3.m34267g(points, "points");
        Intrinsics3.m34267g(block, "block");
        ChartHandler2<X, Y, P> chartHandler2 = new ChartHandler2<>(points, this.styledContext);
        block.invoke(chartHandler2);
        this.chartHandler = chartHandler2;
    }

    /* JADX INFO: renamed from: b */
    public final void m39533b(Function1<? super LabelHandler3<X, Y, P>, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        LabelHandler3<X, Y, P> labelHandler3 = new LabelHandler3<>(this.styledContext);
        block.invoke(labelHandler3);
        this.labelHandler = labelHandler3;
    }

    /* JADX INFO: renamed from: c */
    public final void m39534c(Function1<? super LegendHandler2, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        block.invoke(this.legendHandler);
    }

    /* JADX INFO: renamed from: d */
    public final void m39535d() {
        ChartAdapter<?, ?, ?> chartAdapter;
        ChartView chartView = this.view;
        ChartHandler2<X, Y, P> chartHandler2 = this.chartHandler;
        if (chartHandler2 != null) {
            Context context = this.styledContext;
            Collection<P> collectionM39527c = chartHandler2.m39527c();
            float fM39543k = chartHandler2.m39543k();
            int iM39540h = chartHandler2.m39540h();
            boolean zM39541i = chartHandler2.m39541i();
            float fM39542j = chartHandler2.m39542j();
            float fM39552e = this.verticalOffsetHandler.m39552e();
            float fM39551d = this.verticalOffsetHandler.m39551d();
            int iM39849e = this.labelHandler.getMarker().m39849e();
            float fM39851g = this.labelHandler.getMarker().m39851g();
            float fM39850f = this.labelHandler.getMarker().m39850f();
            chartAdapter = new ChartAdapter<>(context, collectionM39527c, fM39543k, iM39540h, zM39541i, fM39542j, fM39552e, fM39551d, iM39849e, fM39851g, this.labelHandler.m39858c().m39854j(), this.labelHandler.m39858c().m39853i(), this.labelHandler.m39858c().getTextTypeface(), this.labelHandler.m39858c().m39852h(), this.labelHandler.getLine().m39847d(), this.labelHandler.getLine().m39848e(), fM39850f, this.labelHandler.m39858c().m39871e(), this.legendHandler.m39545l(), this.legendHandler.m39544k(), this.legendHandler.m39546m(), this.legendHandler.m39549p(), this.legendHandler.m39547n(), this.legendHandler.m39548o(), this.legendHandler.m39550q());
        } else {
            chartAdapter = null;
        }
        chartView.setAdapter(chartAdapter);
    }
}
