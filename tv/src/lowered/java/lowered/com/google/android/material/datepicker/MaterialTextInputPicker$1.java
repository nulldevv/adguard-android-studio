package lowered.com.google.android.material.datepicker;

/** com.google.android.material.datepicker.MaterialTextInputPicker$1 */
public final class MaterialTextInputPicker$1 {
    /** Lcom/google/android/material/datepicker/MaterialTextInputPicker; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/datepicker/MaterialTextInputPicker;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.datepicker.MaterialTextInputPicker$1) self).this$0 = arg1;
        ((api.com.google.android.material.datepicker.OnSelectionChangedListener) self).$init();
        return;
    }

    /** onIncompleteSelectionChanged()V */
    public static void onIncompleteSelectionChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.MaterialTextInputPicker$1) self).this$0;
                    o0 = ((api.com.google.android.material.datepicker.PickerFragment) o0).onSelectionChangedListeners;
                    o0 = ((api.java.util.AbstractCollection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.datepicker.OnSelectionChangedListener.class);
                    ((api.com.google.android.material.datepicker.OnSelectionChangedListener) o1).onIncompleteSelectionChanged();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onSelectionChanged(Ljava/lang/Object;)V */
    public static void onSelectionChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.datepicker.MaterialTextInputPicker$1) self).this$0;
                    o0 = ((api.com.google.android.material.datepicker.PickerFragment) o0).onSelectionChangedListeners;
                    o0 = ((api.java.util.AbstractCollection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.datepicker.OnSelectionChangedListener.class);
                    ((api.com.google.android.material.datepicker.OnSelectionChangedListener) o1).onSelectionChanged(arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
