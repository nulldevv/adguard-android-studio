package lowered.com.google.android.material.textfield;

/** MaterialAutoCompleteTextView.java (com.google.android.material.textfield.MaterialAutoCompleteTextView$1) */
public final class MaterialAutoCompleteTextView$1 {
    /** Lcom/google/android/material/textfield/MaterialAutoCompleteTextView; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/textfield/MaterialAutoCompleteTextView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$1) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V */
    public static void onItemClick(Object self, Object arg1, Object arg2, int arg3, long arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$1) self).this$0;
                    if (arg3 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.google.android.material.textfield.MaterialAutoCompleteTextView.access$000(arg1);
                    arg1 = ((api.androidx.appcompat.widget.ListPopupWindow) arg1).getSelectedItem();
                    block = 3; continue;
                case 2:
                    arg1 = ((api.android.widget.AutoCompleteTextView) arg1).getAdapter();
                    arg1 = ((api.android.widget.Adapter) arg1).getItem(arg3);
                case 3:
                    o0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$1) self).this$0;
                    api.com.google.android.material.textfield.MaterialAutoCompleteTextView.access$100(o0, arg1);
                    arg1 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$1) self).this$0;
                    o0 = ((api.android.widget.AutoCompleteTextView) arg1).getOnItemClickListener();
                    if (o0 == null) { block = 10; continue; }
                case 4:
                    if (arg2 == null) { block = 8; continue; }
                case 5:
                    if (arg3 >= 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o2 = arg2;
                    i3 = arg3;
                    l4 = arg4;
                    block = 9; continue;
                case 8:
                    arg1 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$1) self).this$0;
                    arg1 = api.com.google.android.material.textfield.MaterialAutoCompleteTextView.access$000(arg1);
                    arg2 = ((api.androidx.appcompat.widget.ListPopupWindow) arg1).getSelectedView();
                    arg1 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$1) self).this$0;
                    arg1 = api.com.google.android.material.textfield.MaterialAutoCompleteTextView.access$000(arg1);
                    arg3 = ((api.androidx.appcompat.widget.ListPopupWindow) arg1).getSelectedItemPosition();
                    arg1 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$1) self).this$0;
                    arg1 = api.com.google.android.material.textfield.MaterialAutoCompleteTextView.access$000(arg1);
                    arg4 = ((api.androidx.appcompat.widget.ListPopupWindow) arg1).getSelectedItemId();
                    block = 7; continue;
                case 9:
                    arg1 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$1) self).this$0;
                    arg1 = api.com.google.android.material.textfield.MaterialAutoCompleteTextView.access$000(arg1);
                    o1 = ((api.androidx.appcompat.widget.ListPopupWindow) arg1).getListView();
                    ((api.android.widget.AdapterView$OnItemClickListener) o0).onItemClick(o1, o2, i3, l4);
                case 10:
                    arg1 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$1) self).this$0;
                    arg1 = api.com.google.android.material.textfield.MaterialAutoCompleteTextView.access$000(arg1);
                    ((api.androidx.appcompat.widget.ListPopupWindow) arg1).dismiss();
                    return;
            }
        }
    }
}
