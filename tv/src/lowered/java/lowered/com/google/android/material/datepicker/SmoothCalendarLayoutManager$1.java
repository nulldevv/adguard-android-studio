package lowered.com.google.android.material.datepicker;

/** com.google.android.material.datepicker.SmoothCalendarLayoutManager$1 */
public final class SmoothCalendarLayoutManager$1 {
    /** Lcom/google/android/material/datepicker/SmoothCalendarLayoutManager; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/datepicker/SmoothCalendarLayoutManager;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.datepicker.SmoothCalendarLayoutManager$1) self).this$0 = arg1;
        ((api.androidx.recyclerview.widget.LinearSmoothScroller) self).$init(arg2);
        return;
    }

    /** calculateSpeedPerPixel(Landroid/util/DisplayMetrics;)F */
    public static float calculateSpeedPerPixel(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        iA1 = ((api.android.util.DisplayMetrics) arg1).densityDpi;
        iA1 = Float.floatToRawIntBits((float) iA1);
        i0 = 0x42c80000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(iA1));
        return Float.intBitsToFloat(i0);
    }
}
