package lowered.androidx.core.view;

/** ViewCompat.java (androidx.core.view.ViewCompat$UnhandledKeyEventManager) */
public final class ViewCompat$UnhandledKeyEventManager {
    /** Ljava/util/ArrayList; */
    public static Object sViewsWithListeners;
    /** Landroid/util/SparseArray; */
    public Object mCapturedKeys;
    /** Ljava/lang/ref/WeakReference; */
    public Object mLastDispatchedPreViewKeyEvent;
    /** Ljava/util/WeakHashMap; */
    public Object mViewsContainingListeners;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        api.androidx.core.view.ViewCompat$UnhandledKeyEventManager.sViewsWithListeners = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).mViewsContainingListeners = o0;
        ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).mCapturedKeys = o0;
        ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).mLastDispatchedPreViewKeyEvent = o0;
        return;
    }

    /** at(Landroid/view/View;)Landroidx/core/view/ViewCompat$UnhandledKeyEventManager; */
    public static Object at(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.R$id.tag_unhandled_key_event_manager;
                    o0 = ((api.android.view.View) arg1).getTag(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.view.ViewCompat$UnhandledKeyEventManager.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.view.ViewCompat$UnhandledKeyEventManager.$allocate();
                    ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) o0).$init();
                    i1 = api.androidx.core.R$id.tag_unhandled_key_event_manager;
                    ((api.android.view.View) arg1).setTag(i1, o0);
                case 2:
                    return o0;
            }
        }
    }

    /** dispatchInOrder(Landroid/view/View;Landroid/view/KeyEvent;)Landroid/view/View; */
    public static Object dispatchInOrder(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).mViewsContainingListeners;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    i0 = ((api.java.util.WeakHashMap) o0).containsKey(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    i2 = ((api.android.view.ViewGroup) o0).getChildCount();
                    i2 = i2 + -1;
                case 5:
                    if (i2 < 0) { block = 9; continue; }
                case 6:
                    o3 = ((api.android.view.ViewGroup) o0).getChildAt(i2);
                    o3 = ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).dispatchInOrder(o3, arg2);
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    return o3;
                case 8:
                    i2 = i2 + -1;
                    block = 5; continue;
                case 9:
                    iA2 = ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).onUnhandledKeyEvent(arg1, arg2);
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    return arg1;
                case 11:
                    return o1;
            }
        }
    }

    /** getCapturedKeys()Landroid/util/SparseArray; */
    public static Object getCapturedKeys(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).mCapturedKeys;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) o0).$init();
                    ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).mCapturedKeys = o0;
                case 2:
                    o0 = ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).mCapturedKeys;
                    return o0;
            }
        }
    }

    /** onUnhandledKeyEvent(Landroid/view/View;Landroid/view/KeyEvent;)Z */
    public static int onUnhandledKeyEvent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.R$id.tag_unhandled_key_listeners;
                    o0 = ((api.android.view.View) arg1).getTag(i0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = ((api.java.util.ArrayList) o0).size();
                    i2 = 1;
                    i1 = i1 - i2;
                case 2:
                    if (i1 < 0) { block = 6; continue; }
                case 3:
                    o3 = ((api.java.util.ArrayList) o0).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.androidx.core.view.ViewCompat$OnUnhandledKeyEventListenerCompat.class);
                    i3 = ((api.androidx.core.view.ViewCompat$OnUnhandledKeyEventListenerCompat) o3).onUnhandledKeyEvent(arg1, arg2);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    i1 = i1 + -1;
                    block = 2; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** recalcViewsWithUnhandled()V */
    public static void recalcViewsWithUnhandled(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).mViewsContainingListeners;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.WeakHashMap) o0).clear();
                case 2:
                    o0 = api.androidx.core.view.ViewCompat$UnhandledKeyEventManager.sViewsWithListeners;
                    i1 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    bridge.Runtime.lock(o0);
                case 5:
                    try {
                        o1 = ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).mViewsContainingListeners;
                        if (o1 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o1 = api.java.util.WeakHashMap.$allocate();
                        ((api.java.util.WeakHashMap) o1).$init();
                        ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).mViewsContainingListeners = o1;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o1 = caughtError;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        i1 = ((api.java.util.ArrayList) o0).size();
                        i1 = i1 + -1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        if (i1 < 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        o2 = api.androidx.core.view.ViewCompat$UnhandledKeyEventManager.sViewsWithListeners;
                        o3 = ((api.java.util.ArrayList) o2).get(i1);
                        o3 = bridge.Runtime.cast(o3, api.java.lang.ref.WeakReference.class);
                        o3 = ((api.java.lang.ref.Reference) o3).get();
                        o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                        if (o3 != null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        ((api.java.util.ArrayList) o2).remove(i1);
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        o2 = ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).mViewsContainingListeners;
                        o4 = api.java.lang.Boolean.TRUE;
                        ((api.java.util.WeakHashMap) o2).put(o3, o4);
                        o2 = ((api.android.view.View) o3).getParent();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        i3 = (o2 instanceof api.android.view.View ? 1 : 0);
                        if (i3 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    try {
                        o3 = ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).mViewsContainingListeners;
                        o4 = o2;
                        o4 = bridge.Runtime.cast(o4, api.android.view.View.class);
                        o5 = api.java.lang.Boolean.TRUE;
                        ((api.java.util.WeakHashMap) o3).put(o4, o5);
                        o2 = ((api.android.view.ViewParent) o2).getParent();
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    try {
                        i1 = i1 + -1;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 17:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 18:
                    throw (Throwable) o1;
            }
        }
    }

    /** registerListeningView(Landroid/view/View;)V */
    public static void registerListeningView(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.ViewCompat$UnhandledKeyEventManager.sViewsWithListeners;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.java.util.ArrayList) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.java.lang.ref.WeakReference.class);
                        o2 = ((api.java.lang.ref.Reference) o2).get();
                        if (o2 != arg1) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o1 = api.androidx.core.view.ViewCompat$UnhandledKeyEventManager.sViewsWithListeners;
                        o2 = api.java.lang.ref.WeakReference.$allocate();
                        ((api.java.lang.ref.WeakReference) o2).$init(arg1);
                        ((api.java.util.ArrayList) o1).add(o2);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    throw (Throwable) arg1;
            }
        }
    }

    /** unregisterListeningView(Landroid/view/View;)V */
    public static void unregisterListeningView(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.ViewCompat$UnhandledKeyEventManager.sViewsWithListeners;
                    bridge.Runtime.lock(o0);
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = api.androidx.core.view.ViewCompat$UnhandledKeyEventManager.sViewsWithListeners;
                        i3 = ((api.java.util.ArrayList) o2).size();
                        if (i1 >= i3) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o3 = ((api.java.util.ArrayList) o2).get(i1);
                        o3 = bridge.Runtime.cast(o3, api.java.lang.ref.WeakReference.class);
                        o3 = ((api.java.lang.ref.Reference) o3).get();
                        if (o3 != arg1) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        ((api.java.util.ArrayList) o2).remove(i1);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        i1 = i1 + 1;
                        block = 1; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    throw (Throwable) arg1;
            }
        }
    }

    /** dispatch(Landroid/view/View;Landroid/view/KeyEvent;)Z */
    public static int dispatch(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.KeyEvent) arg2).getAction();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).recalcViewsWithUnhandled();
                case 2:
                    arg1 = ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).dispatchInOrder(arg1, arg2);
                    i0 = ((api.android.view.KeyEvent) arg2).getAction();
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    iA2 = ((api.android.view.KeyEvent) arg2).getKeyCode();
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    i0 = api.android.view.KeyEvent.isModifierKey(iA2);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).getCapturedKeys();
                    o1 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o1).$init(arg1);
                    ((api.android.util.SparseArray) o0).put(iA2, o1);
                case 6:
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    iA1 = 1;
                    block = 9; continue;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                case 9:
                    return iA1;
            }
        }
    }

    /** preDispatch(Landroid/view/KeyEvent;)Z */
    public static int preDispatch(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).mLastDispatchedPreViewKeyEvent;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    if (o0 != arg1) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(arg1);
                    ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).mLastDispatchedPreViewKeyEvent = o0;
                    o0 = ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).getCapturedKeys();
                    i2 = ((api.android.view.KeyEvent) arg1).getAction();
                    i3 = 1;
                    if (i2 != i3) { block = 6; continue; }
                case 4:
                    i2 = ((api.android.view.KeyEvent) arg1).getKeyCode();
                    i2 = ((api.android.util.SparseArray) o0).indexOfKey(i2);
                    if (i2 < 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.android.util.SparseArray) o0).valueAt(i2);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.ref.WeakReference.class);
                    ((api.android.util.SparseArray) o0).removeAt(i2);
                    block = 7; continue;
                case 6:
                    i4 = 0;
                    o4 = null;
                case 7:
                    if (o4 != null) { block = 9; continue; }
                case 8:
                    i2 = ((api.android.view.KeyEvent) arg1).getKeyCode();
                    o0 = ((api.android.util.SparseArray) o0).get(i2);
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.java.lang.ref.WeakReference.class);
                case 9:
                    if (o4 == null) { block = 14; continue; }
                case 10:
                    o0 = ((api.java.lang.ref.Reference) o4).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    if (o0 == null) { block = 13; continue; }
                case 11:
                    i1 = ((api.android.view.View) o0).isAttachedToWindow();
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    ((api.androidx.core.view.ViewCompat$UnhandledKeyEventManager) self).onUnhandledKeyEvent(o0, arg1);
                case 13:
                    return i3;
                case 14:
                    return i1;
            }
        }
    }
}
