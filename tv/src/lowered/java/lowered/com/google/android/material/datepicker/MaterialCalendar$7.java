package lowered.com.google.android.material.datepicker;

/** com.google.android.material.datepicker.MaterialCalendar$7 */
public final class MaterialCalendar$7 {
    /** Lcom/google/android/material/datepicker/MaterialCalendar; */
    public Object this$0;
    /** Lcom/google/android/material/button/MaterialButton; */
    public Object val$monthDropSelect;
    /** Lcom/google/android/material/datepicker/MonthsPagerAdapter; */
    public Object val$monthsPagerAdapter;

    /** <init>(Lcom/google/android/material/datepicker/MaterialCalendar;Lcom/google/android/material/datepicker/MonthsPagerAdapter;Lcom/google/android/material/button/MaterialButton;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.google.android.material.datepicker.MaterialCalendar$7) self).this$0 = arg1;
        ((api.com.google.android.material.datepicker.MaterialCalendar$7) self).val$monthsPagerAdapter = arg2;
        ((api.com.google.android.material.datepicker.MaterialCalendar$7) self).val$monthDropSelect = arg3;
        ((api.androidx.recyclerview.widget.RecyclerView$OnScrollListener) self).$init();
        return;
    }

    /** onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V */
    public static void onScrollStateChanged(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.com.google.android.material.datepicker.MaterialCalendar$7) self).val$monthDropSelect;
                    oA2 = ((api.android.widget.TextView) oA2).getText();
                    ((api.android.view.View) arg1).announceForAccessibility(oA2);
                case 2:
                    return;
            }
        }
    }

    /** onScrolled(Landroidx/recyclerview/widget/RecyclerView;II)V */
    public static void onScrolled(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null, oA3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.datepicker.MaterialCalendar$7) self).this$0;
                    arg1 = ((api.com.google.android.material.datepicker.MaterialCalendar) arg1).getLayoutManager();
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) arg1).findFirstVisibleItemPosition();
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.google.android.material.datepicker.MaterialCalendar$7) self).this$0;
                    arg1 = ((api.com.google.android.material.datepicker.MaterialCalendar) arg1).getLayoutManager();
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) arg1).findLastVisibleItemPosition();
                case 3:
                    oA2 = ((api.com.google.android.material.datepicker.MaterialCalendar$7) self).this$0;
                    oA3 = ((api.com.google.android.material.datepicker.MaterialCalendar$7) self).val$monthsPagerAdapter;
                    oA3 = ((api.com.google.android.material.datepicker.MonthsPagerAdapter) oA3).getPageMonth(iA1);
                    api.com.google.android.material.datepicker.MaterialCalendar.access$602(oA2, oA3);
                    oA2 = ((api.com.google.android.material.datepicker.MaterialCalendar$7) self).val$monthDropSelect;
                    oA3 = ((api.com.google.android.material.datepicker.MaterialCalendar$7) self).val$monthsPagerAdapter;
                    arg1 = ((api.com.google.android.material.datepicker.MonthsPagerAdapter) oA3).getPageTitle(iA1);
                    ((api.android.widget.TextView) oA2).setText(arg1);
                    return;
            }
        }
    }
}
