package lowered.androidx.fragment.app;

/** FragmentLifecycleCallbacksDispatcher.java (androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) */
public final class FragmentLifecycleCallbacksDispatcher {
    /** Landroidx/fragment/app/FragmentManager; */
    public Object mFragmentManager;
    /** Ljava/util/concurrent/CopyOnWriteArrayList; */
    public Object mLifecycleCallbacks;

    /** <init>(Landroidx/fragment/app/FragmentManager;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
        ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks = o0;
        ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager = arg1;
        return;
    }

    /** dispatchOnFragmentActivityCreated(Landroidx/fragment/app/Fragment;Landroid/os/Bundle;Z)V */
    public static void dispatchOnFragmentActivityCreated(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getParent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getParentFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getLifecycleCallbacksDispatcher();
                    i1 = 1;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentActivityCreated(arg1, arg2, i1);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder.class);
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    i2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mRecursive;
                    if (i2 == 0) { block = 3; continue; }
                case 6:
                    o1 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mCallback;
                    o2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks) o1).onFragmentActivityCreated(o2, arg1, arg2);
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** dispatchOnFragmentAttached(Landroidx/fragment/app/Fragment;Z)V */
    public static void dispatchOnFragmentAttached(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getHost();
                    o0 = ((api.androidx.fragment.app.FragmentHostCallback) o0).getContext();
                    o1 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).getParent();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.fragment.app.Fragment) o1).getParentFragmentManager();
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).getLifecycleCallbacksDispatcher();
                    i2 = 1;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o1).dispatchOnFragmentAttached(arg1, i2);
                case 2:
                    o1 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks;
                    o1 = ((api.java.util.concurrent.CopyOnWriteArrayList) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder.class);
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    i3 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o2).mRecursive;
                    if (i3 == 0) { block = 3; continue; }
                case 6:
                    o2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o2).mCallback;
                    o3 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks) o2).onFragmentAttached(o3, arg1, o0);
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** dispatchOnFragmentCreated(Landroidx/fragment/app/Fragment;Landroid/os/Bundle;Z)V */
    public static void dispatchOnFragmentCreated(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getParent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getParentFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getLifecycleCallbacksDispatcher();
                    i1 = 1;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentCreated(arg1, arg2, i1);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder.class);
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    i2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mRecursive;
                    if (i2 == 0) { block = 3; continue; }
                case 6:
                    o1 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mCallback;
                    o2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks) o1).onFragmentCreated(o2, arg1, arg2);
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** dispatchOnFragmentDestroyed(Landroidx/fragment/app/Fragment;Z)V */
    public static void dispatchOnFragmentDestroyed(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getParent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getParentFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getLifecycleCallbacksDispatcher();
                    i1 = 1;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentDestroyed(arg1, i1);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder.class);
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    i2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mRecursive;
                    if (i2 == 0) { block = 3; continue; }
                case 6:
                    o1 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mCallback;
                    o2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks) o1).onFragmentDestroyed(o2, arg1);
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** dispatchOnFragmentDetached(Landroidx/fragment/app/Fragment;Z)V */
    public static void dispatchOnFragmentDetached(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getParent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getParentFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getLifecycleCallbacksDispatcher();
                    i1 = 1;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentDetached(arg1, i1);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder.class);
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    i2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mRecursive;
                    if (i2 == 0) { block = 3; continue; }
                case 6:
                    o1 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mCallback;
                    o2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks) o1).onFragmentDetached(o2, arg1);
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** dispatchOnFragmentPaused(Landroidx/fragment/app/Fragment;Z)V */
    public static void dispatchOnFragmentPaused(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getParent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getParentFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getLifecycleCallbacksDispatcher();
                    i1 = 1;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentPaused(arg1, i1);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder.class);
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    i2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mRecursive;
                    if (i2 == 0) { block = 3; continue; }
                case 6:
                    o1 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mCallback;
                    o2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks) o1).onFragmentPaused(o2, arg1);
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** dispatchOnFragmentPreAttached(Landroidx/fragment/app/Fragment;Z)V */
    public static void dispatchOnFragmentPreAttached(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getHost();
                    o0 = ((api.androidx.fragment.app.FragmentHostCallback) o0).getContext();
                    o1 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).getParent();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.fragment.app.Fragment) o1).getParentFragmentManager();
                    o1 = ((api.androidx.fragment.app.FragmentManager) o1).getLifecycleCallbacksDispatcher();
                    i2 = 1;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o1).dispatchOnFragmentPreAttached(arg1, i2);
                case 2:
                    o1 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks;
                    o1 = ((api.java.util.concurrent.CopyOnWriteArrayList) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder.class);
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    i3 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o2).mRecursive;
                    if (i3 == 0) { block = 3; continue; }
                case 6:
                    o2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o2).mCallback;
                    o3 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks) o2).onFragmentPreAttached(o3, arg1, o0);
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** dispatchOnFragmentPreCreated(Landroidx/fragment/app/Fragment;Landroid/os/Bundle;Z)V */
    public static void dispatchOnFragmentPreCreated(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getParent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getParentFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getLifecycleCallbacksDispatcher();
                    i1 = 1;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentPreCreated(arg1, arg2, i1);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder.class);
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    i2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mRecursive;
                    if (i2 == 0) { block = 3; continue; }
                case 6:
                    o1 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mCallback;
                    o2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks) o1).onFragmentPreCreated(o2, arg1, arg2);
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** dispatchOnFragmentResumed(Landroidx/fragment/app/Fragment;Z)V */
    public static void dispatchOnFragmentResumed(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getParent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getParentFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getLifecycleCallbacksDispatcher();
                    i1 = 1;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentResumed(arg1, i1);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder.class);
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    i2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mRecursive;
                    if (i2 == 0) { block = 3; continue; }
                case 6:
                    o1 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mCallback;
                    o2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks) o1).onFragmentResumed(o2, arg1);
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** dispatchOnFragmentSaveInstanceState(Landroidx/fragment/app/Fragment;Landroid/os/Bundle;Z)V */
    public static void dispatchOnFragmentSaveInstanceState(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getParent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getParentFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getLifecycleCallbacksDispatcher();
                    i1 = 1;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentSaveInstanceState(arg1, arg2, i1);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder.class);
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    i2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mRecursive;
                    if (i2 == 0) { block = 3; continue; }
                case 6:
                    o1 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mCallback;
                    o2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks) o1).onFragmentSaveInstanceState(o2, arg1, arg2);
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** dispatchOnFragmentStarted(Landroidx/fragment/app/Fragment;Z)V */
    public static void dispatchOnFragmentStarted(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getParent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getParentFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getLifecycleCallbacksDispatcher();
                    i1 = 1;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentStarted(arg1, i1);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder.class);
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    i2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mRecursive;
                    if (i2 == 0) { block = 3; continue; }
                case 6:
                    o1 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mCallback;
                    o2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks) o1).onFragmentStarted(o2, arg1);
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** dispatchOnFragmentStopped(Landroidx/fragment/app/Fragment;Z)V */
    public static void dispatchOnFragmentStopped(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getParent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getParentFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getLifecycleCallbacksDispatcher();
                    i1 = 1;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentStopped(arg1, i1);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder.class);
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    i2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mRecursive;
                    if (i2 == 0) { block = 3; continue; }
                case 6:
                    o1 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mCallback;
                    o2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks) o1).onFragmentStopped(o2, arg1);
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** dispatchOnFragmentViewCreated(Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;Z)V */
    public static void dispatchOnFragmentViewCreated(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getParent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getParentFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getLifecycleCallbacksDispatcher();
                    i1 = 1;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentViewCreated(arg1, arg2, arg3, i1);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder.class);
                    if (arg4 == 0) { block = 6; continue; }
                case 5:
                    i2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mRecursive;
                    if (i2 == 0) { block = 3; continue; }
                case 6:
                    o1 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mCallback;
                    o2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks) o1).onFragmentViewCreated(o2, arg1, arg2, arg3);
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** dispatchOnFragmentViewDestroyed(Landroidx/fragment/app/Fragment;Z)V */
    public static void dispatchOnFragmentViewDestroyed(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getParent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getParentFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).getLifecycleCallbacksDispatcher();
                    i1 = 1;
                    ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) o0).dispatchOnFragmentViewDestroyed(arg1, i1);
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks;
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder.class);
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    i2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mRecursive;
                    if (i2 == 0) { block = 3; continue; }
                case 6:
                    o1 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).mCallback;
                    o2 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mFragmentManager;
                    ((api.androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks) o1).onFragmentViewDestroyed(o2, arg1);
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** registerFragmentLifecycleCallbacks(Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;Z)V */
    public static void registerFragmentLifecycleCallbacks(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks;
        o1 = api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder.$allocate();
        ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o1).$init(arg1, arg2);
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).add(o1);
        return;
    }

    /** unregisterFragmentLifecycleCallbacks(Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;)V */
    public static void unregisterFragmentLifecycleCallbacks(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks;
                        i1 = ((api.java.util.concurrent.CopyOnWriteArrayList) o1).size();
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        if (i2 >= i1) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks;
                        o3 = ((api.java.util.concurrent.CopyOnWriteArrayList) o3).get(i2);
                        o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder.class);
                        o3 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher$FragmentLifecycleCallbacksHolder) o3).mCallback;
                        if (o3 != arg1) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.androidx.fragment.app.FragmentLifecycleCallbacksDispatcher) self).mLifecycleCallbacks;
                        ((api.java.util.concurrent.CopyOnWriteArrayList) arg1).remove(i2);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i2 = i2 + 1;
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    throw (Throwable) arg1;
            }
        }
    }
}
