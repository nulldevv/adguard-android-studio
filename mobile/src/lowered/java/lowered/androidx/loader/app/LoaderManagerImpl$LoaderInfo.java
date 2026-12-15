package lowered.androidx.loader.app;

/** LoaderManagerImpl.java (androidx.loader.app.LoaderManagerImpl$LoaderInfo) */
public final class LoaderManagerImpl$LoaderInfo {
    /** Landroid/os/Bundle; */
    public Object mArgs;
    public int mId;
    /** Landroidx/lifecycle/LifecycleOwner; */
    public Object mLifecycleOwner;
    /** Landroidx/loader/content/Loader; */
    public Object mLoader;
    /** Landroidx/loader/app/LoaderManagerImpl$LoaderObserver; */
    public Object mObserver;
    /** Landroidx/loader/content/Loader; */
    public Object mPriorLoader;

    /** <init>(ILandroid/os/Bundle;Landroidx/loader/content/Loader;Landroidx/loader/content/Loader;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.androidx.lifecycle.MutableLiveData) self).$init();
        ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mId = arg1;
        ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mArgs = arg2;
        ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mLoader = arg3;
        ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mPriorLoader = arg4;
        ((api.androidx.loader.content.Loader) arg3).registerListener(arg1, self);
        return;
    }

    /** destroy(Z)Landroidx/loader/content/Loader; */
    public static Object destroy(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.loader.app.LoaderManagerImpl.DEBUG;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "  Destroying: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "LoaderManager";
                    api.android.util.Log.v(o1, o0);
                case 2:
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mLoader;
                    ((api.androidx.loader.content.Loader) o0).cancelLoad();
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mLoader;
                    ((api.androidx.loader.content.Loader) o0).abandon();
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mObserver;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).removeObserver(o0);
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.loader.app.LoaderManagerImpl$LoaderObserver) o0).reset();
                case 5:
                    o1 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mLoader;
                    ((api.androidx.loader.content.Loader) o1).unregisterListener(self);
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderObserver) o0).hasDeliveredData();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    if (arg1 == 0) { block = 9; continue; }
                case 8:
                    oA1 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mLoader;
                    ((api.androidx.loader.content.Loader) oA1).reset();
                    oA1 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mPriorLoader;
                    return oA1;
                case 9:
                    oA1 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mLoader;
                    return oA1;
            }
        }
    }

    /** dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V */
    public static void dump(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "mId=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    i0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mId;
                    ((api.java.io.PrintWriter) arg3).print(i0);
                    o0 = " mArgs=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mArgs;
                    ((api.java.io.PrintWriter) arg3).println$2(o0);
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "mLoader=";
                    ((api.java.io.PrintWriter) arg3).print(o0);
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mLoader;
                    ((api.java.io.PrintWriter) arg3).println$2(o0);
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mLoader;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o2 = "  ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.loader.content.Loader) o0).dump(o1, arg2, arg3, arg4);
                    arg2 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mObserver;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    arg2 = "mCallbacks=";
                    ((api.java.io.PrintWriter) arg3).print(arg2);
                    arg2 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mObserver;
                    ((api.java.io.PrintWriter) arg3).println$2(arg2);
                    arg2 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mObserver;
                    arg4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg4).$init();
                    ((api.java.lang.StringBuilder) arg4).append(arg1);
                    ((api.java.lang.StringBuilder) arg4).append(o2);
                    arg4 = ((api.java.lang.StringBuilder) arg4).$toString();
                    ((api.androidx.loader.app.LoaderManagerImpl$LoaderObserver) arg2).dump(arg4, arg3);
                case 2:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    arg2 = "mData=";
                    ((api.java.io.PrintWriter) arg3).print(arg2);
                    arg2 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).getLoader();
                    arg4 = ((api.androidx.lifecycle.LiveData) self).getValue();
                    arg2 = ((api.androidx.loader.content.Loader) arg2).dataToString(arg4);
                    ((api.java.io.PrintWriter) arg3).println(arg2);
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    arg1 = "mStarted=";
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    iA1 = ((api.androidx.lifecycle.LiveData) self).hasActiveObservers();
                    ((api.java.io.PrintWriter) arg3).println(iA1);
                    return;
            }
        }
    }

    /** getLoader()Landroidx/loader/content/Loader; */
    public static Object getLoader(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mLoader;
        return o0;
    }

    /** isCallbackWaitingForData()Z */
    public static int isCallbackWaitingForData(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.lifecycle.LiveData) self).hasActiveObservers();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mObserver;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderObserver) o0).hasDeliveredData();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i1 = 1;
                case 5:
                    return i1;
            }
        }
    }

    /** markForRedelivery()V */
    public static void markForRedelivery(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mLifecycleOwner;
                    o1 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mObserver;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.lifecycle.LiveData) self).$parent$removeObserver(o1);
                    ((api.androidx.lifecycle.LiveData) self).observe(o0, o1);
                case 3:
                    return;
            }
        }
    }

    /** onActive()V */
    public static void onActive(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.loader.app.LoaderManagerImpl.DEBUG;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "  Starting: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "LoaderManager";
                    api.android.util.Log.v(o1, o0);
                case 2:
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mLoader;
                    ((api.androidx.loader.content.Loader) o0).startLoading();
                    return;
            }
        }
    }

    /** onInactive()V */
    public static void onInactive(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.loader.app.LoaderManagerImpl.DEBUG;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "  Stopping: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "LoaderManager";
                    api.android.util.Log.v(o1, o0);
                case 2:
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mLoader;
                    ((api.androidx.loader.content.Loader) o0).stopLoading();
                    return;
            }
        }
    }

    /** onLoadComplete(Landroidx/loader/content/Loader;Ljava/lang/Object;)V */
    public static void onLoadComplete(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = api.androidx.loader.app.LoaderManagerImpl.DEBUG;
                    o0 = "LoaderManager";
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o1 = "onLoadComplete: ";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append$2(self);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.android.util.Log.v(o0, arg1);
                case 2:
                    arg1 = api.android.os.Looper.myLooper();
                    o1 = api.android.os.Looper.getMainLooper();
                    if (arg1 != o1) { block = 4; continue; }
                case 3:
                    ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).setValue(arg2);
                    block = 7; continue;
                case 4:
                    iA1 = api.androidx.loader.app.LoaderManagerImpl.DEBUG;
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = "onLoadComplete was incorrectly called on a background thread";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, arg1);
                case 6:
                    ((api.androidx.lifecycle.MutableLiveData) self).postValue(arg2);
                case 7:
                    return;
            }
        }
    }

    /** removeObserver(Landroidx/lifecycle/Observer;)V */
    public static void removeObserver(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.lifecycle.LiveData) self).$parent$removeObserver(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mLifecycleOwner = arg1;
        ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mObserver = arg1;
        return;
    }

    /** setCallback(Landroidx/lifecycle/LifecycleOwner;Landroidx/loader/app/LoaderManager$LoaderCallbacks;)Landroidx/loader/content/Loader; */
    public static Object setCallback(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.loader.app.LoaderManagerImpl$LoaderObserver.$allocate();
                    o1 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mLoader;
                    ((api.androidx.loader.app.LoaderManagerImpl$LoaderObserver) o0).$init(o1, arg2);
                    ((api.androidx.lifecycle.LiveData) self).observe(arg1, o0);
                    arg2 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mObserver;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).removeObserver(arg2);
                case 2:
                    ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mLifecycleOwner = arg1;
                    ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mObserver = o0;
                    arg1 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mLoader;
                    return arg1;
            }
        }
    }

    /** setValue(Ljava/lang/Object;)V */
    public static void setValue(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.lifecycle.MutableLiveData) self).$parent$setValue(arg1);
                    arg1 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mPriorLoader;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.loader.content.Loader) arg1).reset();
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mPriorLoader = arg1;
                case 2:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        i1 = 64;
        ((api.java.lang.StringBuilder) o0).$init(i1);
        o1 = "LoaderInfo{";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = api.java.lang.System.identityHashCode(self);
        o1 = api.java.lang.Integer.toHexString(i1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = " #";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mId;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = " : ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) self).mLoader;
        api.androidx.core.util.DebugUtils.buildShortClassTag(o1, o0);
        o1 = "}}";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
