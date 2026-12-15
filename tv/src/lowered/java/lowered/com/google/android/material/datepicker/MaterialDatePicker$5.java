package lowered.com.google.android.material.datepicker;

/** MaterialDatePicker.java (com.google.android.material.datepicker.MaterialDatePicker$5) */
public final class MaterialDatePicker$5 {
    /** Lcom/google/android/material/datepicker/MaterialDatePicker; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/datepicker/MaterialDatePicker;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.datepicker.MaterialDatePicker$5) self).this$0 = arg1;
        ((api.com.google.android.material.datepicker.OnSelectionChangedListener) self).$init();
        return;
    }

    /** onIncompleteSelectionChanged()V */
    public static void onIncompleteSelectionChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker$5) self).this$0;
        o0 = api.com.google.android.material.datepicker.MaterialDatePicker.access$300(o0);
        i1 = 0;
        o1 = null;
        ((api.android.view.View) o0).setEnabled(i1);
        return;
    }

    /** onSelectionChanged(Ljava/lang/Object;)V */
    public static void onSelectionChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.com.google.android.material.datepicker.MaterialDatePicker$5) self).this$0;
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker) arg1).getHeaderText();
        ((api.com.google.android.material.datepicker.MaterialDatePicker) arg1).updateHeader(o0);
        arg1 = ((api.com.google.android.material.datepicker.MaterialDatePicker$5) self).this$0;
        arg1 = api.com.google.android.material.datepicker.MaterialDatePicker.access$300(arg1);
        o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker$5) self).this$0;
        o0 = api.com.google.android.material.datepicker.MaterialDatePicker.access$100(o0);
        i0 = ((api.com.google.android.material.datepicker.DateSelector) o0).isSelectionComplete();
        ((api.android.view.View) arg1).setEnabled(i0);
        return;
    }
}
