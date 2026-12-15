package lowered.com.google.android.material.datepicker;

/** MonthsPagerAdapter.java (com.google.android.material.datepicker.MonthsPagerAdapter$1) */
public final class MonthsPagerAdapter$1 {
    /** Lcom/google/android/material/datepicker/MonthsPagerAdapter; */
    public Object this$0;
    /** Lcom/google/android/material/datepicker/MaterialCalendarGridView; */
    public Object val$monthGrid;

    /** <init>(Lcom/google/android/material/datepicker/MonthsPagerAdapter;Lcom/google/android/material/datepicker/MaterialCalendarGridView;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.datepicker.MonthsPagerAdapter$1) self).this$0 = arg1;
        ((api.com.google.android.material.datepicker.MonthsPagerAdapter$1) self).val$monthGrid = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V */
    public static void onItemClick(Object self, Object arg1, Object arg2, int arg3, long arg4) throws Throwable {
        int iA1 = 0;
        long lA2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.datepicker.MonthsPagerAdapter$1) self).val$monthGrid;
                    arg1 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) arg1).getAdapter();
                    iA1 = ((api.com.google.android.material.datepicker.MonthAdapter) arg1).withinMonth(arg3);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.datepicker.MonthsPagerAdapter$1) self).this$0;
                    arg1 = api.com.google.android.material.datepicker.MonthsPagerAdapter.access$000(arg1);
                    arg2 = ((api.com.google.android.material.datepicker.MonthsPagerAdapter$1) self).val$monthGrid;
                    arg2 = ((api.com.google.android.material.datepicker.MaterialCalendarGridView) arg2).getAdapter();
                    arg2 = ((api.com.google.android.material.datepicker.MonthAdapter) arg2).getItem(arg3);
                    lA2 = ((api.java.lang.Long) arg2).longValue();
                    ((api.com.google.android.material.datepicker.MaterialCalendar$OnDayClickListener) arg1).onDayClick(lA2);
                case 2:
                    return;
            }
        }
    }
}
