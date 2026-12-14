package lowered.com.google.android.material.datepicker;

/** com.google.android.material.datepicker.MaterialDatePicker$3 */
public final class MaterialDatePicker$3 {
    /** Lcom/google/android/material/datepicker/MaterialDatePicker; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/datepicker/MaterialDatePicker;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.datepicker.MaterialDatePicker$3) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onClick(Landroid/view/View;)V */
    public static void onClick(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.MaterialDatePicker$3) self).this$0;
                    o0 = api.com.google.android.material.datepicker.MaterialDatePicker.access$200(o0);
                    o0 = ((api.java.util.AbstractCollection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.view.View$OnClickListener.class);
                    ((api.android.view.View$OnClickListener) o1).onClick(arg1);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.google.android.material.datepicker.MaterialDatePicker$3) self).this$0;
                    ((api.androidx.fragment.app.DialogFragment) arg1).dismiss();
                    return;
            }
        }
    }
}
