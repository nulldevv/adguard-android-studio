package lowered.androidx.cursoradapter.widget;

/** CursorAdapter.java (androidx.cursoradapter.widget.CursorAdapter) */
public abstract class CursorAdapter {
    public static final int FLAG_AUTO_REQUERY = 1;
    public static final int FLAG_REGISTER_CONTENT_OBSERVER = 2;
    public boolean mAutoRequery;
    /** Landroidx/cursoradapter/widget/CursorAdapter$ChangeObserver; */
    public Object mChangeObserver;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/database/Cursor; */
    public Object mCursor;
    /** Landroidx/cursoradapter/widget/CursorFilter; */
    public Object mCursorFilter;
    /** Landroid/database/DataSetObserver; */
    public Object mDataSetObserver;
    public boolean mDataValid;
    /** Landroid/widget/FilterQueryProvider; */
    public Object mFilterQueryProvider;
    public int mRowIDColumn;

    /** bindView(Landroid/view/View;Landroid/content/Context;Landroid/database/Cursor;)V */
    public abstract void bindView(Object arg1, Object arg2, Object arg3);

    /** newView(Landroid/content/Context;Landroid/database/Cursor;Landroid/view/ViewGroup;)Landroid/view/View; */
    public abstract Object newView(Object arg1, Object arg2, Object arg3);

    /** <init>(Landroid/content/Context;Landroid/database/Cursor;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        ((api.android.widget.BaseAdapter) self).$init();
        i0 = 1;
        ((api.androidx.cursoradapter.widget.CursorAdapter) self).init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/database/Cursor;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.android.widget.BaseAdapter) self).$init();
        ((api.androidx.cursoradapter.widget.CursorAdapter) self).init(arg1, arg2, arg3);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/database/Cursor;Z)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.BaseAdapter) self).$init();
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 1;
                    block = 3; continue;
                case 2:
                    arg3 = 2;
                case 3:
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** changeCursor(Landroid/database/Cursor;)V */
    public static void changeCursor(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).swapCursor(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.database.Cursor) arg1).close();
                case 2:
                    return;
            }
        }
    }

    /** convertToString(Landroid/database/Cursor;)Ljava/lang/CharSequence; */
    public static Object convertToString(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "";
                    block = 3; continue;
                case 2:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                case 3:
                    return arg1;
            }
        }
    }

    /** getCount()I */
    public static int getCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mDataValid;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursor;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.android.database.Cursor) o0).getCount();
                    return i0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** getCursor()Landroid/database/Cursor; */
    public static Object getCursor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursor;
        return o0;
    }

    /** getDropDownView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View; */
    public static Object getDropDownView(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mDataValid;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursor;
                    ((api.android.database.Cursor) o0).moveToPosition(arg1);
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    oA1 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mContext;
                    arg2 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursor;
                    arg2 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).newDropDownView(oA1, arg2, arg3);
                case 3:
                    oA1 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mContext;
                    arg3 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursor;
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).bindView(arg2, oA1, arg3);
                    return arg2;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getFilter()Landroid/widget/Filter; */
    public static Object getFilter(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursorFilter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.cursoradapter.widget.CursorFilter.$allocate();
                    ((api.androidx.cursoradapter.widget.CursorFilter) o0).$init(self);
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursorFilter = o0;
                case 2:
                    o0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursorFilter;
                    return o0;
            }
        }
    }

    /** getFilterQueryProvider()Landroid/widget/FilterQueryProvider; */
    public static Object getFilterQueryProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mFilterQueryProvider;
        return o0;
    }

    /** getItem(I)Ljava/lang/Object; */
    public static Object getItem(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mDataValid;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursor;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.database.Cursor) o0).moveToPosition(arg1);
                    oA1 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursor;
                    return oA1;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getItemId(I)J */
    public static long getItemId(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mDataValid;
                    l1 = 0L;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursor;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    arg1 = ((api.android.database.Cursor) o0).moveToPosition(arg1);
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursor;
                    i0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mRowIDColumn;
                    l0 = ((api.android.database.Cursor) oA1).getLong(i0);
                    return l0;
                case 4:
                    return l1;
            }
        }
    }

    /** getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View; */
    public static Object getView(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mDataValid;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursor;
                    i0 = ((api.android.database.Cursor) o0).moveToPosition(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mContext;
                    arg2 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursor;
                    arg2 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).newView(oA1, arg2, arg3);
                case 4:
                    oA1 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mContext;
                    arg3 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursor;
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).bindView(arg2, oA1, arg3);
                    return arg2;
                case 5:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "couldn\'t move cursor to position ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(oA1);
                    throw (Throwable) arg2;
                case 6:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "this should only be called when the cursor is valid";
                    ((api.java.lang.IllegalStateException) oA1).$init(arg2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** hasStableIds()Z */
    public static int hasStableIds(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** init(Landroid/content/Context;Landroid/database/Cursor;I)V */
    public static void init(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg3 & 1;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != i2) { block = 2; continue; }
                case 1:
                    arg3 = arg3 | 2;
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).mAutoRequery = i2;
                    block = 3; continue;
                case 2:
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).mAutoRequery = i1;
                case 3:
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                case 5:
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursor = arg2;
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).mDataValid = i1;
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).mContext = arg1;
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = "_id";
                    iA1 = ((api.android.database.Cursor) arg2).getColumnIndexOrThrow(arg1);
                    block = 8; continue;
                case 7:
                    iA1 = -1;
                case 8:
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).mRowIDColumn = iA1;
                    iA1 = 2;
                    arg3 = arg3 & iA1;
                    if (arg3 != iA1) { block = 10; continue; }
                case 9:
                    arg1 = api.androidx.cursoradapter.widget.CursorAdapter$ChangeObserver.$allocate();
                    ((api.androidx.cursoradapter.widget.CursorAdapter$ChangeObserver) arg1).$init(self);
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).mChangeObserver = arg1;
                    arg1 = api.androidx.cursoradapter.widget.CursorAdapter$MyDataSetObserver.$allocate();
                    ((api.androidx.cursoradapter.widget.CursorAdapter$MyDataSetObserver) arg1).$init(self);
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).mDataSetObserver = arg1;
                    block = 11; continue;
                case 10:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).mChangeObserver = arg1;
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).mDataSetObserver = arg1;
                case 11:
                    if (i1 == 0) { block = 16; continue; }
                case 12:
                    arg1 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mChangeObserver;
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    ((api.android.database.Cursor) arg2).registerContentObserver(arg1);
                case 14:
                    arg1 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mDataSetObserver;
                    if (arg1 == null) { block = 16; continue; }
                case 15:
                    ((api.android.database.Cursor) arg2).registerDataSetObserver(arg1);
                case 16:
                    return;
            }
        }
    }

    /** init(Landroid/content/Context;Landroid/database/Cursor;Z)V */
    public static void init$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 1;
                    block = 3; continue;
                case 2:
                    arg3 = 2;
                case 3:
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** newDropDownView(Landroid/content/Context;Landroid/database/Cursor;Landroid/view/ViewGroup;)Landroid/view/View; */
    public static Object newDropDownView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).newView(arg1, arg2, arg3);
        return arg1;
    }

    /** onContentChanged()V */
    public static void onContentChanged(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mAutoRequery;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursor;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.android.database.Cursor) o0).isClosed();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursor;
                    i0 = ((api.android.database.Cursor) o0).requery();
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).mDataValid = i0;
                case 4:
                    return;
            }
        }
    }

    /** runQueryOnBackgroundThread(Ljava/lang/CharSequence;)Landroid/database/Cursor; */
    public static Object runQueryOnBackgroundThread(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mFilterQueryProvider;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.widget.FilterQueryProvider) o0).runQuery(arg1);
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursor;
                    return arg1;
            }
        }
    }

    /** setFilterQueryProvider(Landroid/widget/FilterQueryProvider;)V */
    public static void setFilterQueryProvider(Object self, Object arg1) throws Throwable {
        ((api.androidx.cursoradapter.widget.CursorAdapter) self).mFilterQueryProvider = arg1;
        return;
    }

    /** swapCursor(Landroid/database/Cursor;)Landroid/database/Cursor; */
    public static Object swapCursor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursor;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    o1 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mChangeObserver;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.android.database.Cursor) o0).unregisterContentObserver(o1);
                case 5:
                    o1 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mDataSetObserver;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.android.database.Cursor) o0).unregisterDataSetObserver(o1);
                case 7:
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).mCursor = arg1;
                    if (arg1 == null) { block = 13; continue; }
                case 8:
                    o1 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mChangeObserver;
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    ((api.android.database.Cursor) arg1).registerContentObserver(o1);
                case 10:
                    o1 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).mDataSetObserver;
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    ((api.android.database.Cursor) arg1).registerDataSetObserver(o1);
                case 12:
                    o1 = "_id";
                    iA1 = ((api.android.database.Cursor) arg1).getColumnIndexOrThrow(o1);
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).mRowIDColumn = iA1;
                    iA1 = 1;
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).mDataValid = iA1;
                    ((api.android.widget.BaseAdapter) self).notifyDataSetChanged();
                    block = 14; continue;
                case 13:
                    iA1 = -1;
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).mRowIDColumn = iA1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.cursoradapter.widget.CursorAdapter) self).mDataValid = iA1;
                    ((api.android.widget.BaseAdapter) self).notifyDataSetInvalidated();
                case 14:
                    return o0;
            }
        }
    }
}
