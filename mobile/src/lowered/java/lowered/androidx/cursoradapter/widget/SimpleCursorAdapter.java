package lowered.androidx.cursoradapter.widget;

/** androidx.cursoradapter.widget.SimpleCursorAdapter */
public final class SimpleCursorAdapter {
    /** Landroidx/cursoradapter/widget/SimpleCursorAdapter$CursorToStringConverter; */
    public Object mCursorToStringConverter;
    /** [I */
    public int[] mFrom;
    /** [Ljava/lang/String; */
    public String[] mOriginalFrom;
    public int mStringConversionColumn;
    /** [I */
    public int[] mTo;
    /** Landroidx/cursoradapter/widget/SimpleCursorAdapter$ViewBinder; */
    public Object mViewBinder;

    /** <init>(Landroid/content/Context;ILandroid/database/Cursor;[Ljava/lang/String;[I)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.androidx.cursoradapter.widget.ResourceCursorAdapter) self).$init(arg1, arg2, arg3);
        iA1 = -1;
        ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mStringConversionColumn = iA1;
        ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mTo = arg5;
        ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mOriginalFrom = arg4;
        ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).findColumns(arg3, arg4);
        return;
    }

    /** <init>(Landroid/content/Context;ILandroid/database/Cursor;[Ljava/lang/String;[II)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        int iA1 = 0;
        ((api.androidx.cursoradapter.widget.ResourceCursorAdapter) self).$init$2(arg1, arg2, arg3, arg6);
        iA1 = -1;
        ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mStringConversionColumn = iA1;
        ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mTo = arg5;
        ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mOriginalFrom = arg4;
        ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).findColumns(arg3, arg4);
        return;
    }

    /** findColumns(Landroid/database/Cursor;[Ljava/lang/String;)V */
    public static void findColumns(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    o1 = ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mFrom;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o1);
                    if (i1 == i0) { block = 4; continue; }
                case 3:
                    o1 = new int[i0];
                    ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mFrom = o1;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (i1 >= i0) { block = 8; continue; }
                case 6:
                    o2 = ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mFrom;
                    o3 = ((Object[]) arg2)[i1];
                    i3 = ((api.android.database.Cursor) arg1).getColumnIndexOrThrow(o3);
                    ((int[]) o2)[i1] = i3;
                    i1 = i1 + 1;
                    block = 5; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mFrom = arg1;
                case 8:
                    return;
            }
        }
    }

    /** bindView(Landroid/view/View;Landroid/content/Context;Landroid/database/Cursor;)V */
    public static void bindView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mViewBinder;
                    o0 = ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mTo;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o2 = ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mFrom;
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i1) { block = 13; continue; }
                case 2:
                    i4 = ((int[]) o0)[i3];
                    o4 = ((api.android.view.View) arg1).findViewById(i4);
                    if (o4 == null) { block = 12; continue; }
                case 3:
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    i5 = ((int[]) o2)[i3];
                    i5 = ((api.androidx.cursoradapter.widget.SimpleCursorAdapter$ViewBinder) arg2).setViewValue(o4, arg3, i5);
                    if (i5 != 0) { block = 12; continue; }
                case 5:
                    i5 = ((int[]) o2)[i3];
                    o5 = ((api.android.database.Cursor) arg3).getString(i5);
                    if (o5 != null) { block = 7; continue; }
                case 6:
                    o5 = "";
                case 7:
                    i6 = (o4 instanceof api.android.widget.TextView ? 1 : 0);
                    if (i6 == 0) { block = 9; continue; }
                case 8:
                    o4 = bridge.Runtime.cast(o4, api.android.widget.TextView.class);
                    ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).setViewText(o4, o5);
                    block = 12; continue;
                case 9:
                    i6 = (o4 instanceof api.android.widget.ImageView ? 1 : 0);
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    o4 = bridge.Runtime.cast(o4, api.android.widget.ImageView.class);
                    ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).setViewImage(o4, o5);
                    block = 12; continue;
                case 11:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = ((api.java.lang.Object) o4).$getClass();
                    arg3 = ((api.java.lang.Class) arg3).getName();
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = " is not a ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = " view that can be bounds by this SimpleCursorAdapter";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 12:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 13:
                    return;
            }
        }
    }

    /** changeCursorAndColumns(Landroid/database/Cursor;[Ljava/lang/String;[I)V */
    public static void changeCursorAndColumns(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mOriginalFrom = arg2;
        ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mTo = arg3;
        ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).findColumns(arg1, arg2);
        ((api.androidx.cursoradapter.widget.CursorAdapter) self).$parent$changeCursor(arg1);
        return;
    }

    /** convertToString(Landroid/database/Cursor;)Ljava/lang/CharSequence; */
    public static Object convertToString(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mCursorToStringConverter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.cursoradapter.widget.SimpleCursorAdapter$CursorToStringConverter) o0).convertToString(arg1);
                    return arg1;
                case 2:
                    i0 = ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mStringConversionColumn;
                    i1 = -1;
                    if (i0 <= i1) { block = 4; continue; }
                case 3:
                    arg1 = ((api.android.database.Cursor) arg1).getString(i0);
                    return arg1;
                case 4:
                    arg1 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).$parent$convertToString(arg1);
                    return arg1;
            }
        }
    }

    /** getCursorToStringConverter()Landroidx/cursoradapter/widget/SimpleCursorAdapter$CursorToStringConverter; */
    public static Object getCursorToStringConverter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mCursorToStringConverter;
        return o0;
    }

    /** getStringConversionColumn()I */
    public static int getStringConversionColumn(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mStringConversionColumn;
        return i0;
    }

    /** getViewBinder()Landroidx/cursoradapter/widget/SimpleCursorAdapter$ViewBinder; */
    public static Object getViewBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mViewBinder;
        return o0;
    }

    /** setCursorToStringConverter(Landroidx/cursoradapter/widget/SimpleCursorAdapter$CursorToStringConverter;)V */
    public static void setCursorToStringConverter(Object self, Object arg1) throws Throwable {
        ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mCursorToStringConverter = arg1;
        return;
    }

    /** setStringConversionColumn(I)V */
    public static void setStringConversionColumn(Object self, int arg1) throws Throwable {
        ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mStringConversionColumn = arg1;
        return;
    }

    /** setViewBinder(Landroidx/cursoradapter/widget/SimpleCursorAdapter$ViewBinder;)V */
    public static void setViewBinder(Object self, Object arg1) throws Throwable {
        ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mViewBinder = arg1;
        return;
    }

    /** setViewImage(Landroid/widget/ImageView;Ljava/lang/String;)V */
    public static void setViewImage(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = api.java.lang.Integer.parseInt(arg2);
                        ((api.android.widget.ImageView) arg1).setImageResource(i0);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = api.android.net.Uri.parse(arg2);
                    ((api.android.widget.ImageView) arg1).setImageURI(arg2);
                case 3:
                    return;
            }
        }
    }

    /** setViewText(Landroid/widget/TextView;Ljava/lang/String;)V */
    public static void setViewText(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.android.widget.TextView) arg1).setText(arg2);
        return;
    }

    /** swapCursor(Landroid/database/Cursor;)Landroid/database/Cursor; */
    public static Object swapCursor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).mOriginalFrom;
        ((api.androidx.cursoradapter.widget.SimpleCursorAdapter) self).findColumns(arg1, o0);
        arg1 = ((api.androidx.cursoradapter.widget.CursorAdapter) self).$parent$swapCursor(arg1);
        return arg1;
    }
}
