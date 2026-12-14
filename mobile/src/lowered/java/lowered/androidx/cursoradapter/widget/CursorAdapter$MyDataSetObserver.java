package lowered.androidx.cursoradapter.widget;

/** androidx.cursoradapter.widget.CursorAdapter$MyDataSetObserver */
public final class CursorAdapter$MyDataSetObserver {
    /** Landroidx/cursoradapter/widget/CursorAdapter; */
    public Object this$0;

    /** <init>(Landroidx/cursoradapter/widget/CursorAdapter;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.cursoradapter.widget.CursorAdapter$MyDataSetObserver) self).this$0 = arg1;
        ((api.android.database.DataSetObserver) self).$init();
        return;
    }

    /** onChanged()V */
    public static void onChanged(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.cursoradapter.widget.CursorAdapter$MyDataSetObserver) self).this$0;
        i1 = 1;
        ((api.androidx.cursoradapter.widget.CursorAdapter) o0).mDataValid = i1;
        ((api.android.widget.BaseAdapter) o0).notifyDataSetChanged();
        return;
    }

    /** onInvalidated()V */
    public static void onInvalidated(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.cursoradapter.widget.CursorAdapter$MyDataSetObserver) self).this$0;
        i1 = 0;
        o1 = null;
        ((api.androidx.cursoradapter.widget.CursorAdapter) o0).mDataValid = i1;
        ((api.android.widget.BaseAdapter) o0).notifyDataSetInvalidated();
        return;
    }
}
