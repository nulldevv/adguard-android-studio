package lowered.com.google.android.material.datepicker;

/** MaterialDatePicker.java (com.google.android.material.datepicker.MaterialDatePicker$1) */
public final class MaterialDatePicker$1 {
    /** Lcom/google/android/material/datepicker/MaterialDatePicker; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/datepicker/MaterialDatePicker;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.datepicker.MaterialDatePicker$1) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onClick(Landroid/view/View;)V */
    public static void onClick(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.datepicker.MaterialDatePicker$1) self).this$0;
                    arg1 = api.com.google.android.material.datepicker.MaterialDatePicker.access$000(arg1);
                    arg1 = ((api.java.util.AbstractCollection) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener.class);
                    o1 = ((api.com.google.android.material.datepicker.MaterialDatePicker$1) self).this$0;
                    o1 = ((api.com.google.android.material.datepicker.MaterialDatePicker) o1).getSelection();
                    ((api.com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener) o0).onPositiveButtonClick(o1);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.google.android.material.datepicker.MaterialDatePicker$1) self).this$0;
                    ((api.androidx.fragment.app.DialogFragment) arg1).dismiss();
                    return;
            }
        }
    }
}
