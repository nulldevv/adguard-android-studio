package lowered.androidx.appcompat.app;

/** androidx.appcompat.app.AlertController$AlertParams$1 */
public final class AlertController$AlertParams$1 {
    /** Landroidx/appcompat/app/AlertController$AlertParams; */
    public Object this$0;
    /** Landroidx/appcompat/app/AlertController$RecycleListView; */
    public Object val$listView;

    /** <init>(Landroidx/appcompat/app/AlertController$AlertParams;Landroid/content/Context;II[Ljava/lang/CharSequence;Landroidx/appcompat/app/AlertController$RecycleListView;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        ((api.androidx.appcompat.app.AlertController$AlertParams$1) self).this$0 = arg1;
        ((api.androidx.appcompat.app.AlertController$AlertParams$1) self).val$listView = arg6;
        ((api.android.widget.ArrayAdapter) self).$init(arg2, arg3, arg4, arg5);
        return;
    }

    /** getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View; */
    public static Object getView(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.android.widget.ArrayAdapter) self).$parent$getView(arg1, arg2, arg3);
                    arg3 = ((api.androidx.appcompat.app.AlertController$AlertParams$1) self).this$0;
                    arg3 = ((api.androidx.appcompat.app.AlertController$AlertParams) arg3).mCheckedItems;
                    if (arg3 == null) { block = 3; continue; }
                case 1:
                    iA3 = ((byte[]) arg3)[arg1];
                    if (iA3 == 0) { block = 3; continue; }
                case 2:
                    arg3 = ((api.androidx.appcompat.app.AlertController$AlertParams$1) self).val$listView;
                    i0 = 1;
                    ((api.android.widget.AbsListView) arg3).setItemChecked(arg1, i0);
                case 3:
                    return arg2;
            }
        }
    }
}
