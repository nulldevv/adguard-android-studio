package lowered.com.google.android.material.datepicker;

/** com.google.android.material.datepicker.MaterialCalendar$2 */
public final class MaterialCalendar$2 {
    /** Lcom/google/android/material/datepicker/MaterialCalendar; */
    public Object this$0;
    public int val$orientation;

    /** <init>(Lcom/google/android/material/datepicker/MaterialCalendar;Landroid/content/Context;IZI)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.com.google.android.material.datepicker.MaterialCalendar$2) self).this$0 = arg1;
        ((api.com.google.android.material.datepicker.MaterialCalendar$2) self).val$orientation = arg5;
        ((api.com.google.android.material.datepicker.SmoothCalendarLayoutManager) self).$init(arg2, arg3, arg4);
        return;
    }

    /** calculateExtraLayoutSpace(Landroidx/recyclerview/widget/RecyclerView$State;[I)V */
    public static void calculateExtraLayoutSpace(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.google.android.material.datepicker.MaterialCalendar$2) self).val$orientation;
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.datepicker.MaterialCalendar$2) self).this$0;
                    arg1 = api.com.google.android.material.datepicker.MaterialCalendar.access$000(arg1);
                    iA1 = ((api.android.view.View) arg1).getWidth();
                    ((int[]) arg2)[i1] = iA1;
                    arg1 = ((api.com.google.android.material.datepicker.MaterialCalendar$2) self).this$0;
                    arg1 = api.com.google.android.material.datepicker.MaterialCalendar.access$000(arg1);
                    iA1 = ((api.android.view.View) arg1).getWidth();
                    ((int[]) arg2)[i0] = iA1;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.google.android.material.datepicker.MaterialCalendar$2) self).this$0;
                    arg1 = api.com.google.android.material.datepicker.MaterialCalendar.access$000(arg1);
                    iA1 = ((api.android.view.View) arg1).getHeight();
                    ((int[]) arg2)[i1] = iA1;
                    arg1 = ((api.com.google.android.material.datepicker.MaterialCalendar$2) self).this$0;
                    arg1 = api.com.google.android.material.datepicker.MaterialCalendar.access$000(arg1);
                    iA1 = ((api.android.view.View) arg1).getHeight();
                    ((int[]) arg2)[i0] = iA1;
                case 3:
                    return;
            }
        }
    }
}
