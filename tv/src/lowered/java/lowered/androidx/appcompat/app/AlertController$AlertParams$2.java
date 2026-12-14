package lowered.androidx.appcompat.app;

/** androidx.appcompat.app.AlertController$AlertParams$2 */
public final class AlertController$AlertParams$2 {
    public int mIsCheckedIndex;
    public int mLabelIndex;
    /** Landroidx/appcompat/app/AlertController$AlertParams; */
    public Object this$0;
    /** Landroidx/appcompat/app/AlertController; */
    public Object val$dialog;
    /** Landroidx/appcompat/app/AlertController$RecycleListView; */
    public Object val$listView;

    /** <init>(Landroidx/appcompat/app/AlertController$AlertParams;Landroid/content/Context;Landroid/database/Cursor;ZLandroidx/appcompat/app/AlertController$RecycleListView;Landroidx/appcompat/app/AlertController;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0, iA3 = 0;
        ((api.androidx.appcompat.app.AlertController$AlertParams$2) self).this$0 = arg1;
        ((api.androidx.appcompat.app.AlertController$AlertParams$2) self).val$listView = arg5;
        ((api.androidx.appcompat.app.AlertController$AlertParams$2) self).val$dialog = arg6;
        ((api.android.widget.CursorAdapter) self).$init(arg2, arg3, arg4);
        arg2 = ((api.android.widget.CursorAdapter) self).getCursor();
        arg3 = ((api.androidx.appcompat.app.AlertController$AlertParams) arg1).mLabelColumn;
        iA3 = ((api.android.database.Cursor) arg2).getColumnIndexOrThrow(arg3);
        ((api.androidx.appcompat.app.AlertController$AlertParams$2) self).mLabelIndex = iA3;
        arg1 = ((api.androidx.appcompat.app.AlertController$AlertParams) arg1).mIsCheckedColumn;
        iA1 = ((api.android.database.Cursor) arg2).getColumnIndexOrThrow(arg1);
        ((api.androidx.appcompat.app.AlertController$AlertParams$2) self).mIsCheckedIndex = iA1;
        return;
    }

    /** bindView(Landroid/view/View;Landroid/content/Context;Landroid/database/Cursor;)V */
    public static void bindView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = 0x1020014;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.CheckedTextView.class);
                    iA2 = ((api.androidx.appcompat.app.AlertController$AlertParams$2) self).mLabelIndex;
                    arg2 = ((api.android.database.Cursor) arg3).getString(iA2);
                    ((api.android.widget.TextView) arg1).setText(arg2);
                    arg1 = ((api.androidx.appcompat.app.AlertController$AlertParams$2) self).val$listView;
                    iA2 = ((api.android.database.Cursor) arg3).getPosition();
                    i0 = ((api.androidx.appcompat.app.AlertController$AlertParams$2) self).mIsCheckedIndex;
                    iA3 = ((api.android.database.Cursor) arg3).getInt(i0);
                    i0 = 1;
                    if (iA3 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.android.widget.AbsListView) arg1).setItemChecked(iA2, i0);
                    return;
            }
        }
    }

    /** newView(Landroid/content/Context;Landroid/database/Cursor;Landroid/view/ViewGroup;)Landroid/view/View; */
    public static Object newView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        arg1 = ((api.androidx.appcompat.app.AlertController$AlertParams$2) self).this$0;
        arg1 = ((api.androidx.appcompat.app.AlertController$AlertParams) arg1).mInflater;
        arg2 = ((api.androidx.appcompat.app.AlertController$AlertParams$2) self).val$dialog;
        iA2 = ((api.androidx.appcompat.app.AlertController) arg2).mMultiChoiceItemLayout;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA2, arg3, i0);
        return arg1;
    }
}
