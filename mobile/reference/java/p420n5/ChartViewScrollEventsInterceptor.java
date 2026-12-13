package p420n5;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.chart.ChartView;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: n5.a, reason: use source file name */
/* JADX INFO: compiled from: ChartViewScrollEventsInterceptor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R$\u0010 \u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010'\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, m34209d2 = {"Ln5/a;", "Landroid/view/View$OnTouchListener;", "Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;", "chartView", "Lkotlin/Function0;", "", "parentScrollY", "", "parentX", "<init>", "(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;Lt7/a;Lt7/a;)V", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "Le7/E;", "a", "(Landroid/view/MotionEvent;)V", "e", "Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;", IntegerTokenConverter.CONVERTER_KEY, "Lt7/a;", "j", "k", "Ljava/lang/Integer;", "getLastDetectedAction", "()Ljava/lang/Integer;", "setLastDetectedAction", "(Ljava/lang/Integer;)V", "lastDetectedAction", "l", "Z", "getChartViewInterceptionInProgress", "()Z", "setChartViewInterceptionInProgress", "(Z)V", "chartViewInterceptionInProgress", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ChartViewScrollEventsInterceptor implements View.OnTouchListener {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ChartView chartView;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final InterfaceC10177a<Integer> parentScrollY;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final InterfaceC10177a<Float> parentX;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Integer lastDetectedAction;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean chartViewInterceptionInProgress;

    public ChartViewScrollEventsInterceptor(ChartView chartView, InterfaceC10177a<Integer> parentScrollY, InterfaceC10177a<Float> parentX) {
        Intrinsics3.m34267g(chartView, "chartView");
        Intrinsics3.m34267g(parentScrollY, "parentScrollY");
        Intrinsics3.m34267g(parentX, "parentX");
        this.chartView = chartView;
        this.parentScrollY = parentScrollY;
        this.parentX = parentX;
    }

    /* JADX INFO: renamed from: a */
    public final void m35433a(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), motionEvent.getX() - (this.chartView.getX() - this.parentX.invoke().floatValue()), motionEvent.getY(), motionEvent.getMetaState());
        this.chartView.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View v10, MotionEvent event) {
        Integer num;
        Integer num2;
        Intrinsics3.m34267g(v10, "v");
        Intrinsics3.m34267g(event, "event");
        float y9 = this.chartView.getY() - this.parentScrollY.invoke().floatValue();
        float y10 = (this.chartView.getY() + this.chartView.getHeight()) - this.parentScrollY.invoke().floatValue();
        float y11 = event.getY();
        boolean z9 = y9 <= y11 && y11 <= y10;
        Integer num3 = this.lastDetectedAction;
        Integer numValueOf = Integer.valueOf(event.getAction());
        this.lastDetectedAction = numValueOf;
        if ((numValueOf.intValue() == 0 && z9) || ((num = this.lastDetectedAction) != null && num.intValue() == 2 && z9 && num3 == null)) {
            this.chartViewInterceptionInProgress = true;
            m35433a(event);
            return true;
        }
        Integer num4 = this.lastDetectedAction;
        if (num4 != null && num4.intValue() == 2 && this.chartViewInterceptionInProgress) {
            m35433a(event);
            return true;
        }
        Integer num5 = this.lastDetectedAction;
        if ((num5 != null && num5.intValue() == 1) || ((num2 = this.lastDetectedAction) != null && num2.intValue() == 3)) {
            this.lastDetectedAction = null;
            if (this.chartViewInterceptionInProgress) {
                m35433a(event);
                this.chartViewInterceptionInProgress = false;
                return true;
            }
        }
        this.chartViewInterceptionInProgress = false;
        return false;
    }
}
