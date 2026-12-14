package lowered.n5;

/** n5.a */
public final class a {
    /** Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView; */
    public Object e;
    /** Lt7/a; */
    public Object i;
    /** Lt7/a; */
    public Object j;
    /** Ljava/lang/Integer; */
    public Object k;
    public boolean l;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;Lt7/a;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "chartView";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "parentScrollY";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "parentX";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.n5.a) self).e = arg1;
        ((api.n5.a) self).i = arg2;
        ((api.n5.a) self).j = arg3;
        return;
    }

    /** a(Landroid/view/MotionEvent;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o6 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.android.view.MotionEvent) arg1).getDownTime();
        l2 = ((api.android.view.MotionEvent) arg1).getEventTime();
        i4 = ((api.android.view.MotionEvent) arg1).getAction();
        i5 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
        o6 = ((api.n5.a) self).e;
        i6 = Float.floatToRawIntBits(((api.android.view.View) o6).getX());
        o7 = ((api.n5.a) self).j;
        o7 = ((api.t7.a) o7).invoke();
        o7 = bridge.Runtime.cast(o7, api.java.lang.Number.class);
        i7 = Float.floatToRawIntBits(((api.java.lang.Number) o7).floatValue());
        i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i7));
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i6));
        i6 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
        i7 = ((api.android.view.MotionEvent) arg1).getMetaState();
        arg1 = api.android.view.MotionEvent.obtain(l0, l2, i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7);
        o0 = ((api.n5.a) self).e;
        ((api.com.adguard.mobile.multikit.common.ui.view.chart.ChartView) o0).onTouchEvent(arg1);
        ((api.android.view.MotionEvent) arg1).recycle();
        return;
    }

    /** onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int onTouch(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "v";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = "event";
                    api.kotlin.jvm.internal.p.g(arg2, arg1);
                    arg1 = ((api.n5.a) self).e;
                    iA1 = Float.floatToRawIntBits(((api.android.view.View) arg1).getY());
                    o0 = ((api.n5.a) self).i;
                    o0 = ((api.t7.a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i0));
                    o0 = ((api.n5.a) self).e;
                    i0 = Float.floatToRawIntBits(((api.android.view.View) o0).getY());
                    o1 = ((api.n5.a) self).e;
                    i1 = ((api.android.view.View) o1).getHeight();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    o1 = ((api.n5.a) self).i;
                    o1 = ((api.t7.a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Number) o1).floatValue());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg2).getY());
                    iA1 = bridge.Runtime.cmpg(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i1));
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (iA1 > 0) { block = 3; continue; }
                case 1:
                    iA1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    if (iA1 > 0) { block = 3; continue; }
                case 2:
                    iA1 = i3;
                    block = 4; continue;
                case 3:
                    iA1 = i2;
                case 4:
                    o0 = ((api.n5.a) self).k;
                    i1 = ((api.android.view.MotionEvent) arg2).getAction();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.n5.a) self).k = o1;
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    if (iA1 != 0) { block = 11; continue; }
                case 6:
                    o1 = ((api.n5.a) self).k;
                    i4 = 2;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    if (i1 != i4) { block = 12; continue; }
                case 9:
                    if (iA1 == 0) { block = 12; continue; }
                case 10:
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    ((api.n5.a) self).l = i3;
                    ((api.n5.a) self).a(arg2);
                    return i3;
                case 12:
                    arg1 = ((api.n5.a) self).k;
                    if (arg1 != null) { block = 14; continue; }
                case 13:
                    block = 17; continue;
                case 14:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    if (iA1 != i4) { block = 17; continue; }
                case 15:
                    iA1 = ((api.n5.a) self).l;
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    ((api.n5.a) self).a(arg2);
                    return i3;
                case 17:
                    arg1 = ((api.n5.a) self).k;
                    if (arg1 != null) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    if (iA1 == i3) { block = 23; continue; }
                case 20:
                    arg1 = ((api.n5.a) self).k;
                    if (arg1 != null) { block = 22; continue; }
                case 21:
                    block = 25; continue;
                case 22:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    i0 = 3;
                    if (iA1 != i0) { block = 25; continue; }
                case 23:
                    iA1 = 0;
                    arg1 = null;
                    ((api.n5.a) self).k = arg1;
                    iA1 = ((api.n5.a) self).l;
                    if (iA1 == 0) { block = 25; continue; }
                case 24:
                    ((api.n5.a) self).a(arg2);
                    ((api.n5.a) self).l = i2;
                    return i3;
                case 25:
                    ((api.n5.a) self).l = i2;
                    return i2;
            }
        }
    }
}
