package lowered.androidx.fragment.app;

/** FragmentStore.java (androidx.fragment.app.FragmentStore) */
public final class FragmentStore {
    public static final String TAG = "FragmentManager";
    /** Ljava/util/HashMap; */
    public Object mActive;
    /** Ljava/util/ArrayList; */
    public Object mAdded;
    /** Landroidx/fragment/app/FragmentManagerViewModel; */
    public Object mNonConfig;
    /** Ljava/util/HashMap; */
    public Object mSavedState;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.fragment.app.FragmentStore) self).mAdded = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.fragment.app.FragmentStore) self).mActive = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.fragment.app.FragmentStore) self).mSavedState = o0;
        return;
    }

    /** addFragment(Landroidx/fragment/app/Fragment;)V */
    public static void addFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                    i0 = ((api.java.util.ArrayList) o0).contains(arg1);
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                        ((api.java.util.ArrayList) o1).add(arg1);
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    i0 = 1;
                    ((api.androidx.fragment.app.Fragment) arg1).mAdded = i0;
                    return;
                case 4:
                    arg1 = caughtError;
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
                case 7:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fragment already added: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** burpActive()V */
    public static void burpActive(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
        o0 = ((api.java.util.HashMap) o0).values();
        i1 = 0;
        o1 = null;
        o1 = api.java.util.Collections.singleton(o1);
        ((api.java.util.Collection) o0).removeAll(o1);
        return;
    }

    /** containsActiveFragment(Ljava/lang/String;)Z */
    public static int containsActiveFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** dispatchStateChange(I)V */
    public static void dispatchStateChange(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
                    o0 = ((api.java.util.HashMap) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentStateManager.class);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    ((api.androidx.fragment.app.FragmentStateManager) o1).setFragmentManagerState(arg1);
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V */
    public static void dump(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o1 = "    ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
                    i1 = ((api.java.util.HashMap) o1).isEmpty();
                    if (i1 != 0) { block = 6; continue; }
                case 1:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o1 = "Active Fragments:";
                    ((api.java.io.PrintWriter) arg3).println(o1);
                    o1 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
                    o1 = ((api.java.util.HashMap) o1).values();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.FragmentStateManager.class);
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) o2).getFragment();
                    ((api.java.io.PrintWriter) arg3).println$2(o2);
                    ((api.androidx.fragment.app.Fragment) o2).dump(o0, arg2, arg3, arg4);
                    block = 2; continue;
                case 5:
                    o2 = "null";
                    ((api.java.io.PrintWriter) arg3).println(o2);
                    block = 2; continue;
                case 6:
                    arg2 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                    iA2 = ((api.java.util.ArrayList) arg2).size();
                    if (iA2 <= 0) { block = 10; continue; }
                case 7:
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    arg4 = "Added Fragments:";
                    ((api.java.io.PrintWriter) arg3).println(arg4);
                    iA4 = 0;
                    arg4 = null;
                case 8:
                    if (iA4 >= iA2) { block = 10; continue; }
                case 9:
                    o0 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                    o0 = ((api.java.util.ArrayList) o0).get(iA4);
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.Fragment.class);
                    ((api.java.io.PrintWriter) arg3).print(arg1);
                    o1 = "  #";
                    ((api.java.io.PrintWriter) arg3).print(o1);
                    ((api.java.io.PrintWriter) arg3).print(iA4);
                    o1 = ": ";
                    ((api.java.io.PrintWriter) arg3).print(o1);
                    o0 = ((api.androidx.fragment.app.Fragment) o0).$toString();
                    ((api.java.io.PrintWriter) arg3).println(o0);
                    iA4 = iA4 + 1;
                    block = 8; continue;
                case 10:
                    return;
            }
        }
    }

    /** findActiveFragment(Ljava/lang/String;)Landroidx/fragment/app/Fragment; */
    public static Object findActiveFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.FragmentStateManager.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.fragment.app.FragmentStateManager) arg1).getFragment();
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findFragmentById(I)Landroidx/fragment/app/Fragment; */
    public static Object findFragmentById(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.Fragment.class);
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    i2 = ((api.androidx.fragment.app.Fragment) o1).mFragmentId;
                    if (i2 != arg1) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 6:
                    o0 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
                    o0 = ((api.java.util.HashMap) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentStateManager.class);
                    if (o1 == null) { block = 7; continue; }
                case 9:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) o1).getFragment();
                    i2 = ((api.androidx.fragment.app.Fragment) o1).mFragmentId;
                    if (i2 != arg1) { block = 7; continue; }
                case 10:
                    return o1;
                case 11:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** findFragmentByTag(Ljava/lang/String;)Landroidx/fragment/app/Fragment; */
    public static Object findFragmentByTag(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 2:
                    if (i0 < 0) { block = 7; continue; }
                case 3:
                    o1 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.Fragment.class);
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    o2 = ((api.androidx.fragment.app.Fragment) o1).mTag;
                    i2 = ((api.java.lang.String) arg1).$equals(o2);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    i0 = i0 + -1;
                    block = 2; continue;
                case 7:
                    if (arg1 == null) { block = 13; continue; }
                case 8:
                    o0 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
                    o0 = ((api.java.util.HashMap) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 9:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 10:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentStateManager.class);
                    if (o1 == null) { block = 9; continue; }
                case 11:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) o1).getFragment();
                    o2 = ((api.androidx.fragment.app.Fragment) o1).mTag;
                    i2 = ((api.java.lang.String) arg1).$equals(o2);
                    if (i2 == 0) { block = 9; continue; }
                case 12:
                    return o1;
                case 13:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findFragmentByWho(Ljava/lang/String;)Landroidx/fragment/app/Fragment; */
    public static Object findFragmentByWho(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
                    o0 = ((api.java.util.HashMap) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentStateManager.class);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    o1 = ((api.androidx.fragment.app.FragmentStateManager) o1).getFragment();
                    o1 = ((api.androidx.fragment.app.Fragment) o1).findFragmentByWho(arg1);
                    if (o1 == null) { block = 1; continue; }
                case 4:
                    return o1;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findFragmentIndexInContainer(Landroidx/fragment/app/Fragment;)I */
    public static int findFragmentIndexInContainer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) arg1).mContainer;
                    i1 = -1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                    iA1 = ((api.java.util.ArrayList) o2).indexOf(arg1);
                    i2 = iA1 + -1;
                case 3:
                    if (i2 < 0) { block = 8; continue; }
                case 4:
                    o3 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.Fragment.class);
                    o4 = ((api.androidx.fragment.app.Fragment) o3).mContainer;
                    if (o4 != o0) { block = 7; continue; }
                case 5:
                    o3 = ((api.androidx.fragment.app.Fragment) o3).mView;
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    iA1 = ((api.android.view.ViewGroup) o0).indexOfChild(o3);
                    iA1 = iA1 + 1;
                    return iA1;
                case 7:
                    i2 = i2 + -1;
                    block = 3; continue;
                case 8:
                    iA1 = iA1 + 1;
                    o2 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (iA1 >= i2) { block = 13; continue; }
                case 9:
                    o2 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                    o2 = ((api.java.util.ArrayList) o2).get(iA1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.Fragment.class);
                    o3 = ((api.androidx.fragment.app.Fragment) o2).mContainer;
                    if (o3 != o0) { block = 12; continue; }
                case 10:
                    o2 = ((api.androidx.fragment.app.Fragment) o2).mView;
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    iA1 = ((api.android.view.ViewGroup) o0).indexOfChild(o2);
                    return iA1;
                case 12:
                    block = 8; continue;
                case 13:
                    return i1;
            }
        }
    }

    /** getActiveFragmentCount()I */
    public static int getActiveFragmentCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
        i0 = ((api.java.util.HashMap) o0).size();
        return i0;
    }

    /** getActiveFragmentStateManagers()Ljava/util/List; */
    public static Object getActiveFragmentStateManagers(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
                    o1 = ((api.java.util.HashMap) o1).values();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.FragmentStateManager.class);
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.ArrayList) o0).add(o2);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** getActiveFragments()Ljava/util/List; */
    public static Object getActiveFragments(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
                    o1 = ((api.java.util.HashMap) o1).values();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.FragmentStateManager.class);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) o2).getFragment();
                    ((api.java.util.ArrayList) o0).add(o2);
                    block = 1; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                    ((api.java.util.ArrayList) o0).add(o2);
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** getAllSavedState()Ljava/util/HashMap; */
    public static Object getAllSavedState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentStore) self).mSavedState;
        return o0;
    }

    /** getFragmentStateManager(Ljava/lang/String;)Landroidx/fragment/app/FragmentStateManager; */
    public static Object getFragmentStateManager(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
        arg1 = ((api.java.util.HashMap) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.FragmentStateManager.class);
        return arg1;
    }

    /** getFragments()Ljava/util/List; */
    public static Object getFragments(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.Collections.emptyList();
                    return o0;
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        o1 = api.java.util.ArrayList.$allocate();
                        o2 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                        ((api.java.util.ArrayList) o1).$init(o2);
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    throw (Throwable) o1;
            }
        }
    }

    /** getNonConfig()Landroidx/fragment/app/FragmentManagerViewModel; */
    public static Object getNonConfig(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentStore) self).mNonConfig;
        return o0;
    }

    /** getSavedState(Ljava/lang/String;)Landroid/os/Bundle; */
    public static Object getSavedState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentStore) self).mSavedState;
        arg1 = ((api.java.util.HashMap) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
        return arg1;
    }

    /** makeActive(Landroidx/fragment/app/FragmentStateManager;)V */
    public static void makeActive(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) arg1).getFragment();
                    o1 = ((api.androidx.fragment.app.Fragment) o0).mWho;
                    i1 = ((api.androidx.fragment.app.FragmentStore) self).containsActiveFragment(o1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
                    o2 = ((api.androidx.fragment.app.Fragment) o0).mWho;
                    ((api.java.util.HashMap) o1).put(o2, arg1);
                    iA1 = ((api.androidx.fragment.app.Fragment) o0).mRetainInstanceChangedWhileDetached;
                    if (iA1 == 0) { block = 7; continue; }
                case 3:
                    iA1 = ((api.androidx.fragment.app.Fragment) o0).mRetainInstance;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.androidx.fragment.app.FragmentStore) self).mNonConfig;
                    ((api.androidx.fragment.app.FragmentManagerViewModel) arg1).addRetainedFragment(o0);
                    block = 6; continue;
                case 5:
                    arg1 = ((api.androidx.fragment.app.FragmentStore) self).mNonConfig;
                    ((api.androidx.fragment.app.FragmentManagerViewModel) arg1).removeRetainedFragment(o0);
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.fragment.app.Fragment) o0).mRetainInstanceChangedWhileDetached = iA1;
                case 7:
                    iA1 = 2;
                    iA1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(iA1);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o1 = "Added fragment to active set ";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append$2(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = "FragmentManager";
                    api.android.util.Log.v(o0, arg1);
                case 9:
                    return;
            }
        }
    }

    /** makeInactive(Landroidx/fragment/app/FragmentStateManager;)V */
    public static void makeInactive(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStateManager) arg1).getFragment();
                    i1 = ((api.androidx.fragment.app.Fragment) o0).mRetainInstance;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.fragment.app.FragmentStore) self).mNonConfig;
                    ((api.androidx.fragment.app.FragmentManagerViewModel) o1).removeRetainedFragment(o0);
                case 2:
                    o1 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
                    o2 = ((api.androidx.fragment.app.Fragment) o0).mWho;
                    o1 = ((api.java.util.HashMap) o1).get(o2);
                    if (o1 == arg1) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    arg1 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
                    o1 = ((api.androidx.fragment.app.Fragment) o0).mWho;
                    i2 = 0;
                    o2 = null;
                    arg1 = ((api.java.util.HashMap) arg1).put(o1, o2);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.FragmentStateManager.class);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    iA1 = 2;
                    iA1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(iA1);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o1 = "Removed fragment from active set ";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append$2(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = "FragmentManager";
                    api.android.util.Log.v(o0, arg1);
                case 8:
                    return;
            }
        }
    }

    /** moveToExpectedState()V */
    public static void moveToExpectedState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.Fragment.class);
                    o2 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
                    o1 = ((api.androidx.fragment.app.Fragment) o1).mWho;
                    o1 = ((api.java.util.HashMap) o2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentStateManager.class);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    ((api.androidx.fragment.app.FragmentStateManager) o1).moveToExpectedState();
                    block = 1; continue;
                case 4:
                    o0 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
                    o0 = ((api.java.util.HashMap) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.fragment.app.FragmentStateManager.class);
                    if (o1 == null) { block = 5; continue; }
                case 7:
                    ((api.androidx.fragment.app.FragmentStateManager) o1).moveToExpectedState();
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) o1).getFragment();
                    i3 = ((api.androidx.fragment.app.Fragment) o2).mRemoving;
                    if (i3 == 0) { block = 5; continue; }
                case 8:
                    i3 = ((api.androidx.fragment.app.Fragment) o2).isInBackStack();
                    if (i3 != 0) { block = 5; continue; }
                case 9:
                    i3 = ((api.androidx.fragment.app.Fragment) o2).mBeingSaved;
                    if (i3 == 0) { block = 12; continue; }
                case 10:
                    o3 = ((api.androidx.fragment.app.FragmentStore) self).mSavedState;
                    o4 = ((api.androidx.fragment.app.Fragment) o2).mWho;
                    i3 = ((api.java.util.HashMap) o3).containsKey(o4);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    o2 = ((api.androidx.fragment.app.Fragment) o2).mWho;
                    o3 = ((api.androidx.fragment.app.FragmentStateManager) o1).saveState();
                    ((api.androidx.fragment.app.FragmentStore) self).setSavedState(o2, o3);
                case 12:
                    ((api.androidx.fragment.app.FragmentStore) self).makeInactive(o1);
                    block = 5; continue;
                case 13:
                    return;
            }
        }
    }

    /** removeFragment(Landroidx/fragment/app/Fragment;)V */
    public static void removeFragment(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                        ((api.java.util.ArrayList) o1).remove(arg1);
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.Fragment) arg1).mAdded = i0;
                    return;
                case 3:
                    arg1 = caughtError;
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    throw (Throwable) arg1;
            }
        }
    }

    /** resetActiveFragments()V */
    public static void resetActiveFragments(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
        ((api.java.util.HashMap) o0).clear();
        return;
    }

    /** restoreAddedFragments(Ljava/util/List;)V */
    public static void restoreAddedFragments(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                    ((api.java.util.ArrayList) o0).clear();
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = ((api.androidx.fragment.app.FragmentStore) self).findActiveFragment(o0);
                    if (o1 == null) { block = 7; continue; }
                case 4:
                    i2 = 2;
                    i2 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i2);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "restoreSaveState: added (";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = "): ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    o2 = "FragmentManager";
                    api.android.util.Log.v(o2, o0);
                case 6:
                    ((api.androidx.fragment.app.FragmentStore) self).addFragment(o1);
                    block = 2; continue;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No instantiated fragment for (";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ")";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 8:
                    return;
            }
        }
    }

    /** restoreSaveState(Ljava/util/HashMap;)V */
    public static void restoreSaveState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentStore) self).mSavedState;
        ((api.java.util.HashMap) o0).clear();
        o0 = ((api.androidx.fragment.app.FragmentStore) self).mSavedState;
        ((api.java.util.HashMap) o0).putAll(arg1);
        return;
    }

    /** saveActiveFragments()Ljava/util/ArrayList; */
    public static Object saveActiveFragments(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
                    i1 = ((api.java.util.HashMap) o1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = ((api.androidx.fragment.app.FragmentStore) self).mActive;
                    o1 = ((api.java.util.HashMap) o1).values();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.fragment.app.FragmentStateManager.class);
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    o3 = ((api.androidx.fragment.app.FragmentStateManager) o2).getFragment();
                    o4 = ((api.androidx.fragment.app.Fragment) o3).mWho;
                    o2 = ((api.androidx.fragment.app.FragmentStateManager) o2).saveState();
                    ((api.androidx.fragment.app.FragmentStore) self).setSavedState(o4, o2);
                    o2 = ((api.androidx.fragment.app.Fragment) o3).mWho;
                    ((api.java.util.ArrayList) o0).add(o2);
                    i2 = 2;
                    i2 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i2);
                    if (i2 == 0) { block = 1; continue; }
                case 4:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o4 = "Saved state of ";
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    ((api.java.lang.StringBuilder) o2).append$2(o3);
                    o4 = ": ";
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    o3 = ((api.androidx.fragment.app.Fragment) o3).mSavedFragmentState;
                    ((api.java.lang.StringBuilder) o2).append$2(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    o3 = "FragmentManager";
                    api.android.util.Log.v(o3, o2);
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** saveAddedFragments()Ljava/util/ArrayList; */
    public static Object saveAddedFragments(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                        i1 = ((api.java.util.ArrayList) o1).isEmpty();
                        if (i1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(o0);
                        i0 = 0;
                        o0 = null;
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = api.java.util.ArrayList.$allocate();
                        o2 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                        i2 = ((api.java.util.ArrayList) o2).size();
                        ((api.java.util.ArrayList) o1).$init(i2);
                        o2 = ((api.androidx.fragment.app.FragmentStore) self).mAdded;
                        o2 = ((api.java.util.ArrayList) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        i3 = ((api.java.util.Iterator) o2).hasNext();
                        if (i3 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o3 = ((api.java.util.Iterator) o2).next();
                        o3 = bridge.Runtime.cast(o3, api.androidx.fragment.app.Fragment.class);
                        o4 = ((api.androidx.fragment.app.Fragment) o3).mWho;
                        ((api.java.util.ArrayList) o1).add(o4);
                        i4 = 2;
                        i4 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i4);
                        if (i4 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o4 = "FragmentManager";
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "saveAllState: adding fragment (";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        o6 = ((api.androidx.fragment.app.Fragment) o3).mWho;
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        o6 = "): ";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append$2(o3);
                        o3 = ((api.java.lang.StringBuilder) o5).$toString();
                        api.android.util.Log.v(o4, o3);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    throw (Throwable) o1;
            }
        }
    }

    /** setNonConfig(Landroidx/fragment/app/FragmentManagerViewModel;)V */
    public static void setNonConfig(Object self, Object arg1) throws Throwable {
        ((api.androidx.fragment.app.FragmentStore) self).mNonConfig = arg1;
        return;
    }

    /** setSavedState(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle; */
    public static Object setSavedState(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentStore) self).mSavedState;
                    arg1 = ((api.java.util.HashMap) o0).put(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
                    return arg1;
                case 2:
                    arg2 = ((api.androidx.fragment.app.FragmentStore) self).mSavedState;
                    arg1 = ((api.java.util.HashMap) arg2).remove(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
                    return arg1;
            }
        }
    }
}
