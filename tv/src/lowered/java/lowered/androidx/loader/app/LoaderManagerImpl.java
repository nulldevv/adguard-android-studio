package lowered.androidx.loader.app;

/** LoaderManagerImpl.java (androidx.loader.app.LoaderManagerImpl) */
public final class LoaderManagerImpl {
    public static boolean DEBUG;
    public static final String TAG = "LoaderManager";
    /** Landroidx/lifecycle/LifecycleOwner; */
    public Object mLifecycleOwner;
    /** Landroidx/loader/app/LoaderManagerImpl$LoaderViewModel; */
    public Object mLoaderViewModel;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/ViewModelStore;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.loader.app.LoaderManager) self).$init();
        ((api.androidx.loader.app.LoaderManagerImpl) self).mLifecycleOwner = arg1;
        arg1 = api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel.getInstance(arg2);
        ((api.androidx.loader.app.LoaderManagerImpl) self).mLoaderViewModel = arg1;
        return;
    }

    /** createAndInstallLoader(ILandroid/os/Bundle;Landroidx/loader/app/LoaderManager$LoaderCallbacks;Landroidx/loader/content/Loader;)Landroidx/loader/content/Loader; */
    public static Object createAndInstallLoader(Object self, int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.loader.app.LoaderManagerImpl) self).mLoaderViewModel;
                        ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) o0).startCreatingLoader();
                        o0 = ((api.androidx.loader.app.LoaderManager$LoaderCallbacks) arg3).onCreateLoader(arg1, arg2);
                        if (o0 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 1:
                    try {
                        o1 = ((api.java.lang.Object) o0).$getClass();
                        i1 = ((api.java.lang.Class) o1).isMemberClass();
                        if (i1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.java.lang.Object) o0).$getClass();
                        i1 = ((api.java.lang.Class) o1).getModifiers();
                        i1 = api.java.lang.reflect.Modifier.isStatic(i1);
                        if (i1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        oA1 = api.java.lang.IllegalArgumentException.$allocate();
                        arg2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg2).$init();
                        arg3 = "Object returned from onCreateLoader must not be a non-static inner member class: ";
                        ((api.java.lang.StringBuilder) arg2).append(arg3);
                        ((api.java.lang.StringBuilder) arg2).append$2(o0);
                        arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                        ((api.java.lang.IllegalArgumentException) oA1).$init(arg2);
                        throw (Throwable) oA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        oA1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o1 = api.androidx.loader.app.LoaderManagerImpl$LoaderInfo.$allocate();
                        ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) o1).$init(arg1, arg2, o0, arg4);
                        iA2 = api.androidx.loader.app.LoaderManagerImpl.DEBUG;
                        if (iA2 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        arg2 = "LoaderManager";
                        arg4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg4).$init();
                        o0 = "  Created new loader ";
                        ((api.java.lang.StringBuilder) arg4).append(o0);
                        ((api.java.lang.StringBuilder) arg4).append$2(o1);
                        arg4 = ((api.java.lang.StringBuilder) arg4).$toString();
                        api.android.util.Log.v(arg2, arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        arg2 = ((api.androidx.loader.app.LoaderManagerImpl) self).mLoaderViewModel;
                        ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) arg2).putLoader(arg1, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    oA1 = ((api.androidx.loader.app.LoaderManagerImpl) self).mLoaderViewModel;
                    ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) oA1).finishCreatingLoader();
                    oA1 = ((api.androidx.loader.app.LoaderManagerImpl) self).mLifecycleOwner;
                    oA1 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) o1).setCallback(oA1, arg3);
                    return oA1;
                case 10:
                    try {
                        oA1 = api.java.lang.IllegalArgumentException.$allocate();
                        arg2 = "Object returned from onCreateLoader must not be null";
                        ((api.java.lang.IllegalArgumentException) oA1).$init(arg2);
                        throw (Throwable) oA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    arg2 = ((api.androidx.loader.app.LoaderManagerImpl) self).mLoaderViewModel;
                    ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) arg2).finishCreatingLoader();
                    throw (Throwable) oA1;
            }
        }
    }

    /** destroyLoader(I)V */
    public static void destroyLoader(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl) self).mLoaderViewModel;
                    i0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) o0).isCreatingLoader();
                    if (i0 != 0) { block = 8; continue; }
                case 1:
                    o0 = api.android.os.Looper.getMainLooper();
                    o1 = api.android.os.Looper.myLooper();
                    if (o0 != o1) { block = 7; continue; }
                case 2:
                    i0 = api.androidx.loader.app.LoaderManagerImpl.DEBUG;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "destroyLoader in ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o1 = " of ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "LoaderManager";
                    api.android.util.Log.v(o1, o0);
                case 4:
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl) self).mLoaderViewModel;
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) o0).getLoader(arg1);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i1 = 1;
                    ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) o0).destroy(i1);
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl) self).mLoaderViewModel;
                    ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) o0).removeLoader(arg1);
                case 6:
                    return;
                case 7:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "destroyLoader must be called on the main thread";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 8:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Called while creating a loader";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V */
    public static void dump(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.loader.app.LoaderManagerImpl) self).mLoaderViewModel;
        ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) o0).dump(arg1, arg2, arg3, arg4);
        return;
    }

    /** getLoader(I)Landroidx/loader/content/Loader; */
    public static Object getLoader(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl) self).mLoaderViewModel;
                    i0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) o0).isCreatingLoader();
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl) self).mLoaderViewModel;
                    oA1 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) o0).getLoader(arg1);
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    oA1 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) oA1).getLoader();
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    return oA1;
                case 5:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Called while creating a loader";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** hasRunningLoaders()Z */
    public static int hasRunningLoaders(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.loader.app.LoaderManagerImpl) self).mLoaderViewModel;
        i0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) o0).hasRunningLoaders();
        return i0;
    }

    /** initLoader(ILandroid/os/Bundle;Landroidx/loader/app/LoaderManager$LoaderCallbacks;)Landroidx/loader/content/Loader; */
    public static Object initLoader(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl) self).mLoaderViewModel;
                    i0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) o0).isCreatingLoader();
                    if (i0 != 0) { block = 10; continue; }
                case 1:
                    o0 = api.android.os.Looper.getMainLooper();
                    o1 = api.android.os.Looper.myLooper();
                    if (o0 != o1) { block = 9; continue; }
                case 2:
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl) self).mLoaderViewModel;
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) o0).getLoader(arg1);
                    i1 = api.androidx.loader.app.LoaderManagerImpl.DEBUG;
                    o2 = "LoaderManager";
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "initLoader in ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o3 = ": args=";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.android.util.Log.v(o2, o1);
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    oA1 = ((api.androidx.loader.app.LoaderManagerImpl) self).createAndInstallLoader(arg1, arg2, arg3, o0);
                    return oA1;
                case 6:
                    arg1 = api.androidx.loader.app.LoaderManagerImpl.DEBUG;
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    arg2 = "  Re-using existing loader ";
                    ((api.java.lang.StringBuilder) oA1).append(arg2);
                    ((api.java.lang.StringBuilder) oA1).append$2(o0);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    api.android.util.Log.v(o2, oA1);
                case 8:
                    oA1 = ((api.androidx.loader.app.LoaderManagerImpl) self).mLifecycleOwner;
                    oA1 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) o0).setCallback(oA1, arg3);
                    return oA1;
                case 9:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "initLoader must be called on the main thread";
                    ((api.java.lang.IllegalStateException) oA1).$init(arg2);
                    throw (Throwable) oA1;
                case 10:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Called while creating a loader";
                    ((api.java.lang.IllegalStateException) oA1).$init(arg2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** markForRedelivery()V */
    public static void markForRedelivery(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.loader.app.LoaderManagerImpl) self).mLoaderViewModel;
        ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) o0).markForRedelivery();
        return;
    }

    /** restartLoader(ILandroid/os/Bundle;Landroidx/loader/app/LoaderManager$LoaderCallbacks;)Landroidx/loader/content/Loader; */
    public static Object restartLoader(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl) self).mLoaderViewModel;
                    i0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) o0).isCreatingLoader();
                    if (i0 != 0) { block = 9; continue; }
                case 1:
                    o0 = api.android.os.Looper.getMainLooper();
                    o1 = api.android.os.Looper.myLooper();
                    if (o0 != o1) { block = 8; continue; }
                case 2:
                    i0 = api.androidx.loader.app.LoaderManagerImpl.DEBUG;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "restartLoader in ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o1 = ": args=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "LoaderManager";
                    api.android.util.Log.v(o1, o0);
                case 4:
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl) self).mLoaderViewModel;
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) o0).getLoader(arg1);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) o0).destroy(i1);
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    oA1 = ((api.androidx.loader.app.LoaderManagerImpl) self).createAndInstallLoader(arg1, arg2, arg3, o0);
                    return oA1;
                case 8:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "restartLoader must be called on the main thread";
                    ((api.java.lang.IllegalStateException) oA1).$init(arg2);
                    throw (Throwable) oA1;
                case 9:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Called while creating a loader";
                    ((api.java.lang.IllegalStateException) oA1).$init(arg2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        i1 = 128;
        ((api.java.lang.StringBuilder) o0).$init(i1);
        o1 = "LoaderManager{";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = api.java.lang.System.identityHashCode(self);
        o1 = api.java.lang.Integer.toHexString(i1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = " in ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.loader.app.LoaderManagerImpl) self).mLifecycleOwner;
        api.androidx.core.util.DebugUtils.buildShortClassTag(o1, o0);
        o1 = "}}";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
