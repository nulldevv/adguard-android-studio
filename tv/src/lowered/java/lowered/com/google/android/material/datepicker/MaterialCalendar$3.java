package lowered.com.google.android.material.datepicker;

/** MaterialCalendar.java (com.google.android.material.datepicker.MaterialCalendar$3) */
public final class MaterialCalendar$3 {
    /** Lcom/google/android/material/datepicker/MaterialCalendar; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/datepicker/MaterialCalendar;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.datepicker.MaterialCalendar$3) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onDayClick(J)V */
    public static void onDayClick(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.MaterialCalendar$3) self).this$0;
                    o0 = api.com.google.android.material.datepicker.MaterialCalendar.access$100(o0);
                    o0 = ((api.com.google.android.material.datepicker.CalendarConstraints) o0).getDateValidator();
                    i0 = ((api.com.google.android.material.datepicker.CalendarConstraints$DateValidator) o0).isValid(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.datepicker.MaterialCalendar$3) self).this$0;
                    o0 = api.com.google.android.material.datepicker.MaterialCalendar.access$200(o0);
                    ((api.com.google.android.material.datepicker.DateSelector) o0).select(arg1);
                    oA1 = ((api.com.google.android.material.datepicker.MaterialCalendar$3) self).this$0;
                    oA1 = ((api.com.google.android.material.datepicker.PickerFragment) oA1).onSelectionChangedListeners;
                    oA1 = ((api.java.util.AbstractCollection) oA1).iterator();
                case 2:
                    iA2 = ((api.java.util.Iterator) oA1).hasNext();
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    oA2 = ((api.java.util.Iterator) oA1).next();
                    oA2 = bridge.Runtime.cast(oA2, api.com.google.android.material.datepicker.OnSelectionChangedListener.class);
                    o0 = ((api.com.google.android.material.datepicker.MaterialCalendar$3) self).this$0;
                    o0 = api.com.google.android.material.datepicker.MaterialCalendar.access$200(o0);
                    o0 = ((api.com.google.android.material.datepicker.DateSelector) o0).getSelection();
                    ((api.com.google.android.material.datepicker.OnSelectionChangedListener) oA2).onSelectionChanged(o0);
                    block = 2; continue;
                case 4:
                    oA1 = ((api.com.google.android.material.datepicker.MaterialCalendar$3) self).this$0;
                    oA1 = api.com.google.android.material.datepicker.MaterialCalendar.access$000(oA1);
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) oA1).getAdapter();
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) oA1).notifyDataSetChanged();
                    oA1 = ((api.com.google.android.material.datepicker.MaterialCalendar$3) self).this$0;
                    oA1 = api.com.google.android.material.datepicker.MaterialCalendar.access$300(oA1);
                    if (oA1 == null) { block = 6; continue; }
                case 5:
                    oA1 = ((api.com.google.android.material.datepicker.MaterialCalendar$3) self).this$0;
                    oA1 = api.com.google.android.material.datepicker.MaterialCalendar.access$300(oA1);
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) oA1).getAdapter();
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) oA1).notifyDataSetChanged();
                case 6:
                    return;
            }
        }
    }
}
