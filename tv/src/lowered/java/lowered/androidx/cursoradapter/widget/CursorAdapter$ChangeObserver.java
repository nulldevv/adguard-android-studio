package lowered.androidx.cursoradapter.widget;

/** androidx.cursoradapter.widget.CursorAdapter$ChangeObserver */
public final class CursorAdapter$ChangeObserver {
    /** Landroidx/cursoradapter/widget/CursorAdapter; */
    public Object this$0;

    /** <init>(Landroidx/cursoradapter/widget/CursorAdapter;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.cursoradapter.widget.CursorAdapter$ChangeObserver) self).this$0 = arg1;
        arg1 = api.android.os.Handler.$allocate();
        ((api.android.os.Handler) arg1).$init();
        ((api.android.database.ContentObserver) self).$init(arg1);
        return;
    }

    /** deliverSelfNotifications()Z */
    public static int deliverSelfNotifications(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** onChange(Z)V */
    public static void onChange(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.cursoradapter.widget.CursorAdapter$ChangeObserver) self).this$0;
        ((api.androidx.cursoradapter.widget.CursorAdapter) oA1).onContentChanged();
        return;
    }
}
