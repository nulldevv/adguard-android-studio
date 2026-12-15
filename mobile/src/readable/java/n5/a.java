package n5;

import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;
import com.adguard.mobile.multikit.common.ui.view.chart.ChartView;
import kotlin.jvm.internal.p;

/** ChartViewScrollEventsInterceptor.kt */
@kotlin.Metadata(
    d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u00a2\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0017\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\rH\u0002\u00a2\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0019\u0010\u0018R$\u0010 \u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010'\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&\u00a8\u0006("},
    d2 = {"Ln5/a;", "Landroid/view/View$OnTouchListener;", "Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;", "chartView", "Lkotlin/Function0;", "", "parentScrollY", "", "parentX", "<init>", "(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;Lt7/a;Lt7/a;)V", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", "event", "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "Le7/E;", "a", "(Landroid/view/MotionEvent;)V", "chartView", "Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;", "parentScrollY", "Lt7/a;", "parentX", "lastDetectedAction", "Ljava/lang/Integer;", "getLastDetectedAction", "()Ljava/lang/Integer;", "setLastDetectedAction", "(Ljava/lang/Integer;)V", "lastDetectedAction", "chartViewInterceptionInProgress", "Z", "getChartViewInterceptionInProgress", "()Z", "setChartViewInterceptionInProgress", "(Z)V", "chartViewInterceptionInProgress", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class a implements OnTouchListener {
    public final ChartView chartView;
    public final t7.a parentScrollY;
    public final t7.a parentX;
    public Integer lastDetectedAction;
    public boolean chartViewInterceptionInProgress;

    public a(ChartView chartView, t7.a parentScrollY, t7.a parentX) {
        p.g(chartView, "chartView");
        p.g(parentScrollY, "parentScrollY");
        p.g(parentX, "parentX");
        this.chartView = chartView;
        this.parentScrollY = parentScrollY;
        this.parentX = parentX;
    }

    public final void a(MotionEvent motionEvent) {
        motionEvent = MotionEvent.obtain(
            motionEvent.getDownTime(),
            motionEvent.getEventTime(),
            motionEvent.getAction(),
            motionEvent.getX() - (this.chartView.getX() - ((Number)this.parentX.invoke()).floatValue()),
            motionEvent.getY(),
            motionEvent.getMetaState()
        );
        this.chartView.onTouchEvent(motionEvent);
        motionEvent.recycle();
    }

    public boolean onTouch(View view, MotionEvent event) {
        p.g(view, "v");
        p.g(event, "event");
        float amount = this.chartView.getY();
        float amount2 = ((Number)this.parentScrollY.invoke()).floatValue();
        float amount3 = this.chartView.getY();
        float height = this.chartView.getHeight();
        float amount4 = ((Number)this.parentScrollY.invoke()).floatValue();
        float amount5 = event.getY();
        boolean flag = amount - amount2 <= amount5 && amount5 <= amount3 + height - amount4;

        Integer lastDetectedAction = this.lastDetectedAction;
        Integer lastDetectedAction2 = event.getAction();
        this.lastDetectedAction = lastDetectedAction2;
        if (lastDetectedAction2 != 0 || !flag) {
            lastDetectedAction2 = this.lastDetectedAction;
            if (lastDetectedAction2 == null || lastDetectedAction2 != 2 || !flag || lastDetectedAction != null) {
                Integer lastDetectedAction3 = this.lastDetectedAction;
                if (lastDetectedAction3 != null && lastDetectedAction3 == 2 && this.chartViewInterceptionInProgress) {
                    this.a(event);
                    return true;
                }

                label69: {
                    Integer lastDetectedAction4 = this.lastDetectedAction;
                    if (lastDetectedAction4 == null || lastDetectedAction4 != 1) {
                        Integer lastDetectedAction5 = this.lastDetectedAction;
                        if (lastDetectedAction5 == null || lastDetectedAction5 != 3) {
                            break label69;
                        }
                    }

                    this.lastDetectedAction = null;
                    if (this.chartViewInterceptionInProgress) {
                        this.a(event);
                        this.chartViewInterceptionInProgress = false;
                        return true;
                    }
                }

                this.chartViewInterceptionInProgress = false;
                return false;
            }
        }

        this.chartViewInterceptionInProgress = true;
        this.a(event);
        return true;
    }
}
