package lowered.androidx.loader.app;

/** LoaderManagerImpl.java (androidx.loader.app.LoaderManagerImpl$LoaderViewModel) */
public final class LoaderManagerImpl$LoaderViewModel {
    /** Landroidx/lifecycle/ViewModelProvider$Factory; */
    public static Object FACTORY;
    public boolean mCreatingLoader;
    /** Landroidx/collection/SparseArrayCompat; */
    public Object mLoaders;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel$1.$allocate();
        ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel$1) o0).$init();
        api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel.FACTORY = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$init();
        o0 = api.androidx.collection.SparseArrayCompat.$allocate();
        ((api.androidx.collection.SparseArrayCompat) o0).$init();
        ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) self).mLoaders = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) self).mCreatingLoader = i0;
        return;
    }

    /** getInstance(Landroidx/lifecycle/ViewModelStore;)Landroidx/loader/app/LoaderManagerImpl$LoaderViewModel; */
    public static Object getInstance(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.lifecycle.ViewModelProvider.$allocate();
        o1 = api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel.FACTORY;
        ((api.androidx.lifecycle.ViewModelProvider) o0).$init(arg1, o1);
        arg1 = api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel.class;
        arg1 = ((api.androidx.lifecycle.ViewModelProvider) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel.class);
        return arg1;
    }

    /** dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V */
    public static void dump(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) self).mLoaders;
                    i0 = ((api.androidx.collection.SparseArrayCompat) o0).size();
                    if (i0 <= 0) { block = 4; continue; }
                case 1:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o0 = "Loaders:";
                    ((api.java.io.PrintWriter) arg3).println(o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o1 = "    ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    i1 = 0;
                    o1 = null;
                case 2:
                    o2 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) self).mLoaders;
                    i2 = ((api.androidx.collection.SparseArrayCompat) o2).size();
                    if (i1 >= i2) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) self).mLoaders;
                    o2 = ((api.androidx.collection.SparseArrayCompat) o2).valueAt(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.loader.app.LoaderManagerImpl$LoaderInfo.class);
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o3 = "  #";
                    ((api.java.io.PrintWriter) arg3).print(o3);
                    o3 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) self).mLoaders;
                    i3 = ((api.androidx.collection.SparseArrayCompat) o3).keyAt(i1);
                    ((api.java.io.PrintWriter) arg3).print(i3);
                    o3 = ": ";
                    ((api.java.io.PrintWriter) arg3).print(o3);
                    o3 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) o2).$toString();
                    ((api.java.io.PrintWriter) arg3).println(o3);
                    ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) o2).dump(o0, arg2, arg3, arg4);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** finishCreatingLoader()V */
    public static void finishCreatingLoader(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) self).mCreatingLoader = i0;
        return;
    }

    /** getLoader(I)Landroidx/loader/app/LoaderManagerImpl$LoaderInfo; */
    public static Object getLoader(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) self).mLoaders;
        oA1 = ((api.androidx.collection.SparseArrayCompat) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.androidx.loader.app.LoaderManagerImpl$LoaderInfo.class);
        return oA1;
    }

    /** hasRunningLoaders()Z */
    public static int hasRunningLoaders(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) self).mLoaders;
                    i0 = ((api.androidx.collection.SparseArrayCompat) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) self).mLoaders;
                    o3 = ((api.androidx.collection.SparseArrayCompat) o3).valueAt(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.loader.app.LoaderManagerImpl$LoaderInfo.class);
                    i3 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) o3).isCallbackWaitingForData();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    return i0;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** isCreatingLoader()Z */
    public static int isCreatingLoader(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) self).mCreatingLoader;
        return i0;
    }

    /** markForRedelivery()V */
    public static void markForRedelivery(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) self).mLoaders;
                    i0 = ((api.androidx.collection.SparseArrayCompat) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) self).mLoaders;
                    o2 = ((api.androidx.collection.SparseArrayCompat) o2).valueAt(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.loader.app.LoaderManagerImpl$LoaderInfo.class);
                    ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) o2).markForRedelivery();
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) self).mLoaders;
                    i0 = ((api.androidx.collection.SparseArrayCompat) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) self).mLoaders;
                    o2 = ((api.androidx.collection.SparseArrayCompat) o2).valueAt(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.loader.app.LoaderManagerImpl$LoaderInfo.class);
                    i3 = 1;
                    ((api.androidx.loader.app.LoaderManagerImpl$LoaderInfo) o2).destroy(i3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) self).mLoaders;
                    ((api.androidx.collection.SparseArrayCompat) o0).clear();
                    return;
            }
        }
    }

    /** putLoader(ILandroidx/loader/app/LoaderManagerImpl$LoaderInfo;)V */
    public static void putLoader(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) self).mLoaders;
        ((api.androidx.collection.SparseArrayCompat) o0).put(arg1, arg2);
        return;
    }

    /** removeLoader(I)V */
    public static void removeLoader(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) self).mLoaders;
        ((api.androidx.collection.SparseArrayCompat) o0).remove(arg1);
        return;
    }

    /** startCreatingLoader()V */
    public static void startCreatingLoader(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.loader.app.LoaderManagerImpl$LoaderViewModel) self).mCreatingLoader = i0;
        return;
    }
}
