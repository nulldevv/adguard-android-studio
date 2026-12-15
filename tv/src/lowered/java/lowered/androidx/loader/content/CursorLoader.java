package lowered.androidx.loader.content;

/** CursorLoader.java (androidx.loader.content.CursorLoader) */
public final class CursorLoader {
    /** Landroidx/core/os/CancellationSignal; */
    public Object mCancellationSignal;
    /** Landroid/database/Cursor; */
    public Object mCursor;
    /** Landroidx/loader/content/Loader$ForceLoadContentObserver; */
    public Object mObserver;
    /** [Ljava/lang/String; */
    public String[] mProjection;
    public String mSelection;
    /** [Ljava/lang/String; */
    public String[] mSelectionArgs;
    public String mSortOrder;
    /** Landroid/net/Uri; */
    public Object mUri;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.loader.content.AsyncTaskLoader) self).$init(arg1);
        arg1 = api.androidx.loader.content.Loader$ForceLoadContentObserver.$allocate();
        ((api.androidx.loader.content.Loader$ForceLoadContentObserver) arg1).$init(self);
        ((api.androidx.loader.content.CursorLoader) self).mObserver = arg1;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        ((api.androidx.loader.content.AsyncTaskLoader) self).$init(arg1);
        arg1 = api.androidx.loader.content.Loader$ForceLoadContentObserver.$allocate();
        ((api.androidx.loader.content.Loader$ForceLoadContentObserver) arg1).$init(self);
        ((api.androidx.loader.content.CursorLoader) self).mObserver = arg1;
        ((api.androidx.loader.content.CursorLoader) self).mUri = arg2;
        ((api.androidx.loader.content.CursorLoader) self).mProjection = arg3;
        ((api.androidx.loader.content.CursorLoader) self).mSelection = arg4;
        ((api.androidx.loader.content.CursorLoader) self).mSelectionArgs = arg5;
        ((api.androidx.loader.content.CursorLoader) self).mSortOrder = arg6;
        return;
    }

    /** cancelLoadInBackground()V */
    public static void cancelLoadInBackground(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.loader.content.AsyncTaskLoader) self).$parent$cancelLoadInBackground();
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.androidx.loader.content.CursorLoader) self).mCancellationSignal;
                        if (o0 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.androidx.core.os.CancellationSignal) o0).cancel();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(self);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) o0;
            }
        }
    }

    /** deliverResult(Landroid/database/Cursor;)V */
    public static void deliverResult(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.loader.content.Loader) self).isReset();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    ((api.android.database.Cursor) arg1).close();
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.loader.content.CursorLoader) self).mCursor;
                    ((api.androidx.loader.content.CursorLoader) self).mCursor = arg1;
                    i1 = ((api.androidx.loader.content.Loader) self).isStarted();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.loader.content.Loader) self).$parent$deliverResult(arg1);
                case 6:
                    if (o0 == null) { block = 10; continue; }
                case 7:
                    if (o0 == arg1) { block = 10; continue; }
                case 8:
                    iA1 = ((api.android.database.Cursor) o0).isClosed();
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    ((api.android.database.Cursor) o0).close();
                case 10:
                    return;
            }
        }
    }

    /** deliverResult(Ljava/lang/Object;)V */
    public static void deliverResult$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.database.Cursor.class);
        ((api.androidx.loader.content.CursorLoader) self).deliverResult(arg1);
        return;
    }

    /** dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V */
    public static void dump(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.androidx.loader.content.AsyncTaskLoader) self).$parent$dump(arg1, arg2, arg3, arg4);
        ((api.java.io.PrintWriter) arg3).print(arg1);
        arg2 = "mUri=";
        ((api.java.io.PrintWriter) arg3).print(arg2);
        arg2 = ((api.androidx.loader.content.CursorLoader) self).mUri;
        ((api.java.io.PrintWriter) arg3).println$2(arg2);
        ((api.java.io.PrintWriter) arg3).print(arg1);
        arg2 = "mProjection=";
        ((api.java.io.PrintWriter) arg3).print(arg2);
        arg2 = ((api.androidx.loader.content.CursorLoader) self).mProjection;
        arg2 = api.java.util.Arrays.$toString$2(arg2);
        ((api.java.io.PrintWriter) arg3).println(arg2);
        ((api.java.io.PrintWriter) arg3).print(arg1);
        arg2 = "mSelection=";
        ((api.java.io.PrintWriter) arg3).print(arg2);
        arg2 = ((api.androidx.loader.content.CursorLoader) self).mSelection;
        ((api.java.io.PrintWriter) arg3).println(arg2);
        ((api.java.io.PrintWriter) arg3).print(arg1);
        arg2 = "mSelectionArgs=";
        ((api.java.io.PrintWriter) arg3).print(arg2);
        arg2 = ((api.androidx.loader.content.CursorLoader) self).mSelectionArgs;
        arg2 = api.java.util.Arrays.$toString$2(arg2);
        ((api.java.io.PrintWriter) arg3).println(arg2);
        ((api.java.io.PrintWriter) arg3).print(arg1);
        arg2 = "mSortOrder=";
        ((api.java.io.PrintWriter) arg3).print(arg2);
        arg2 = ((api.androidx.loader.content.CursorLoader) self).mSortOrder;
        ((api.java.io.PrintWriter) arg3).println(arg2);
        ((api.java.io.PrintWriter) arg3).print(arg1);
        arg2 = "mCursor=";
        ((api.java.io.PrintWriter) arg3).print(arg2);
        arg2 = ((api.androidx.loader.content.CursorLoader) self).mCursor;
        ((api.java.io.PrintWriter) arg3).println$2(arg2);
        ((api.java.io.PrintWriter) arg3).print(arg1);
        arg1 = "mContentChanged=";
        ((api.java.io.PrintWriter) arg3).print(arg1);
        iA1 = ((api.androidx.loader.content.Loader) self).mContentChanged;
        ((api.java.io.PrintWriter) arg3).println(iA1);
        return;
    }

    /** getProjection()[Ljava/lang/String; */
    public static Object getProjection(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.loader.content.CursorLoader) self).mProjection;
        return o0;
    }

    /** getSelection()Ljava/lang/String; */
    public static Object getSelection(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.loader.content.CursorLoader) self).mSelection;
        return o0;
    }

    /** getSelectionArgs()[Ljava/lang/String; */
    public static Object getSelectionArgs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.loader.content.CursorLoader) self).mSelectionArgs;
        return o0;
    }

    /** getSortOrder()Ljava/lang/String; */
    public static Object getSortOrder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.loader.content.CursorLoader) self).mSortOrder;
        return o0;
    }

    /** getUri()Landroid/net/Uri; */
    public static Object getUri(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.loader.content.CursorLoader) self).mUri;
        return o0;
    }

    /** loadInBackground()Landroid/database/Cursor; */
    public static Object loadInBackground(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.androidx.loader.content.AsyncTaskLoader) self).isLoadInBackgroundCanceled();
                        if (i0 != 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 2:
                    try {
                        o0 = api.androidx.core.os.CancellationSignal.$allocate();
                        ((api.androidx.core.os.CancellationSignal) o0).$init();
                        ((api.androidx.loader.content.CursorLoader) self).mCancellationSignal = o0;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    try {
                        o1 = ((api.androidx.loader.content.Loader) self).getContext();
                        o2 = ((api.android.content.Context) o1).getContentResolver();
                        o3 = ((api.androidx.loader.content.CursorLoader) self).mUri;
                        o4 = ((api.androidx.loader.content.CursorLoader) self).mProjection;
                        o5 = ((api.androidx.loader.content.CursorLoader) self).mSelection;
                        o6 = ((api.androidx.loader.content.CursorLoader) self).mSelectionArgs;
                        o7 = ((api.androidx.loader.content.CursorLoader) self).mSortOrder;
                        o8 = ((api.androidx.loader.content.CursorLoader) self).mCancellationSignal;
                        o1 = api.androidx.core.content.ContentResolverCompat.query$2(o2, o3, o4, o5, o6, o7, o8);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    if (o1 == null) { block = 11; continue; }
                case 6:
                    try {
                        ((api.android.database.Cursor) o1).getCount();
                        o2 = ((api.androidx.loader.content.CursorLoader) self).mObserver;
                        ((api.android.database.Cursor) o1).registerContentObserver(o2);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 11; continue;
                case 8:
                    o1 = caughtError;
                    block = 15; continue;
                case 9:
                    o2 = caughtError;
                case 10:
                    try {
                        ((api.android.database.Cursor) o1).close();
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    bridge.Runtime.lock(self);
                case 12:
                    try {
                        ((api.androidx.loader.content.CursorLoader) self).mCancellationSignal = o0;
                        bridge.Runtime.unlock(self);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        o0 = caughtError;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 14:
                    throw (Throwable) o0;
                case 15:
                    bridge.Runtime.lock(self);
                case 16:
                    try {
                        ((api.androidx.loader.content.CursorLoader) self).mCancellationSignal = o0;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    throw (Throwable) o1;
                case 18:
                    o0 = caughtError;
                case 19:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 20:
                    throw (Throwable) o0;
                case 21:
                    o0 = caughtError;
                    block = 23; continue;
                case 22:
                    try {
                        o0 = api.androidx.core.os.OperationCanceledException.$allocate();
                        ((api.androidx.core.os.OperationCanceledException) o0).$init();
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 23:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 24:
                    throw (Throwable) o0;
            }
        }
    }

    /** loadInBackground()Ljava/lang/Object; */
    public static Object loadInBackground$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.loader.content.CursorLoader) self).loadInBackground();
        return o0;
    }

    /** onCanceled(Landroid/database/Cursor;)V */
    public static void onCanceled(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.database.Cursor) arg1).isClosed();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.android.database.Cursor) arg1).close();
                case 3:
                    return;
            }
        }
    }

    /** onCanceled(Ljava/lang/Object;)V */
    public static void onCanceled$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.database.Cursor.class);
        ((api.androidx.loader.content.CursorLoader) self).onCanceled(arg1);
        return;
    }

    /** onReset()V */
    public static void onReset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.loader.content.Loader) self).$parent$onReset();
                    ((api.androidx.loader.content.CursorLoader) self).onStopLoading();
                    o0 = ((api.androidx.loader.content.CursorLoader) self).mCursor;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.database.Cursor) o0).isClosed();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.loader.content.CursorLoader) self).mCursor;
                    ((api.android.database.Cursor) o0).close();
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.loader.content.CursorLoader) self).mCursor = o0;
                    return;
            }
        }
    }

    /** onStartLoading()V */
    public static void onStartLoading(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.loader.content.CursorLoader) self).mCursor;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.loader.content.CursorLoader) self).deliverResult(o0);
                case 2:
                    i0 = ((api.androidx.loader.content.Loader) self).takeContentChanged();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.loader.content.CursorLoader) self).mCursor;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.loader.content.Loader) self).forceLoad();
                case 5:
                    return;
            }
        }
    }

    /** onStopLoading()V */
    public static void onStopLoading(Object self) throws Throwable {
        ((api.androidx.loader.content.Loader) self).cancelLoad();
        return;
    }

    /** setProjection([Ljava/lang/String;)V */
    public static void setProjection(Object self, Object arg1) throws Throwable {
        ((api.androidx.loader.content.CursorLoader) self).mProjection = arg1;
        return;
    }

    /** setSelection(Ljava/lang/String;)V */
    public static void setSelection(Object self, Object arg1) throws Throwable {
        ((api.androidx.loader.content.CursorLoader) self).mSelection = arg1;
        return;
    }

    /** setSelectionArgs([Ljava/lang/String;)V */
    public static void setSelectionArgs(Object self, Object arg1) throws Throwable {
        ((api.androidx.loader.content.CursorLoader) self).mSelectionArgs = arg1;
        return;
    }

    /** setSortOrder(Ljava/lang/String;)V */
    public static void setSortOrder(Object self, Object arg1) throws Throwable {
        ((api.androidx.loader.content.CursorLoader) self).mSortOrder = arg1;
        return;
    }

    /** setUri(Landroid/net/Uri;)V */
    public static void setUri(Object self, Object arg1) throws Throwable {
        ((api.androidx.loader.content.CursorLoader) self).mUri = arg1;
        return;
    }
}
