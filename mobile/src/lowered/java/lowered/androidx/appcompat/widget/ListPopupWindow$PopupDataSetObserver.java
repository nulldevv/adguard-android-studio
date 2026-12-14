package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ListPopupWindow$PopupDataSetObserver */
public final class ListPopupWindow$PopupDataSetObserver {
    /** Landroidx/appcompat/widget/ListPopupWindow; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/ListPopupWindow;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ListPopupWindow$PopupDataSetObserver) self).this$0 = arg1;
        ((api.android.database.DataSetObserver) self).$init();
        return;
    }

    /** onChanged()V */
    public static void onChanged(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow$PopupDataSetObserver) self).this$0;
                    i0 = ((api.androidx.appcompat.widget.ListPopupWindow) o0).isShowing();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.ListPopupWindow$PopupDataSetObserver) self).this$0;
                    ((api.androidx.appcompat.widget.ListPopupWindow) o0).show();
                case 2:
                    return;
            }
        }
    }

    /** onInvalidated()V */
    public static void onInvalidated(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.ListPopupWindow$PopupDataSetObserver) self).this$0;
        ((api.androidx.appcompat.widget.ListPopupWindow) o0).dismiss();
        return;
    }
}
