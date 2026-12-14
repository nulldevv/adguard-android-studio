package lowered.com.google.android.material.timepicker;

/** com.google.android.material.timepicker.TimePickerView$2 */
public final class TimePickerView$2 {
    /** Lcom/google/android/material/timepicker/TimePickerView; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/timepicker/TimePickerView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.timepicker.TimePickerView$2) self).this$0 = arg1;
        ((api.android.view.GestureDetector$SimpleOnGestureListener) self).$init();
        return;
    }

    /** onDoubleTap(Landroid/view/MotionEvent;)Z */
    public static int onDoubleTap(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.timepicker.TimePickerView$2) self).this$0;
                    arg1 = api.com.google.android.material.timepicker.TimePickerView.access$100(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.timepicker.TimePickerView$OnDoubleTapListener) arg1).onDoubleTap();
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }
}
