package lowered.androidx.transition;

/** TransitionManager.java (androidx.transition.TransitionManager$MultiListener) */
public final class TransitionManager$MultiListener {
    /** Landroid/view/ViewGroup; */
    public Object mSceneRoot;
    /** Landroidx/transition/Transition; */
    public Object mTransition;

    /** <init>(Landroidx/transition/Transition;Landroid/view/ViewGroup;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.transition.TransitionManager$MultiListener) self).mTransition = arg1;
        ((api.androidx.transition.TransitionManager$MultiListener) self).mSceneRoot = arg2;
        return;
    }

    /** removeListeners()V */
    public static void removeListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.TransitionManager$MultiListener) self).mSceneRoot;
        o0 = ((api.android.view.View) o0).getViewTreeObserver();
        ((api.android.view.ViewTreeObserver) o0).removeOnPreDrawListener(self);
        o0 = ((api.androidx.transition.TransitionManager$MultiListener) self).mSceneRoot;
        ((api.android.view.View) o0).removeOnAttachStateChangeListener(self);
        return;
    }

    /** onPreDraw()Z */
    public static int onPreDraw(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.transition.TransitionManager$MultiListener) self).removeListeners();
                    o0 = api.androidx.transition.TransitionManager.sPendingTransitions;
                    o1 = ((api.androidx.transition.TransitionManager$MultiListener) self).mSceneRoot;
                    i0 = ((api.java.util.ArrayList) o0).remove(o1);
                    i1 = 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = api.androidx.transition.TransitionManager.getRunningTransitions();
                    o2 = ((api.androidx.transition.TransitionManager$MultiListener) self).mSceneRoot;
                    o2 = ((api.androidx.collection.SimpleArrayMap) o0).get(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.util.ArrayList.class);
                    i3 = 0;
                    o3 = null;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o4 = ((api.androidx.transition.TransitionManager$MultiListener) self).mSceneRoot;
                    ((api.androidx.collection.SimpleArrayMap) o0).put(o4, o2);
                    block = 6; continue;
                case 4:
                    i4 = ((api.java.util.ArrayList) o2).size();
                    if (i4 <= 0) { block = 6; continue; }
                case 5:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init(o2);
                case 6:
                    o4 = ((api.androidx.transition.TransitionManager$MultiListener) self).mTransition;
                    ((api.java.util.ArrayList) o2).add(o4);
                    o2 = ((api.androidx.transition.TransitionManager$MultiListener) self).mTransition;
                    o4 = api.androidx.transition.TransitionManager$MultiListener$1.$allocate();
                    ((api.androidx.transition.TransitionManager$MultiListener$1) o4).$init(self, o0);
                    ((api.androidx.transition.Transition) o2).addListener(o4);
                    o0 = ((api.androidx.transition.TransitionManager$MultiListener) self).mTransition;
                    o2 = ((api.androidx.transition.TransitionManager$MultiListener) self).mSceneRoot;
                    i4 = 0;
                    o4 = null;
                    ((api.androidx.transition.Transition) o0).captureValues(o2, i4);
                    if (o3 == null) { block = 10; continue; }
                case 7:
                    o0 = ((api.java.util.ArrayList) o3).iterator();
                case 8:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.transition.Transition.class);
                    o3 = ((api.androidx.transition.TransitionManager$MultiListener) self).mSceneRoot;
                    ((api.androidx.transition.Transition) o2).resume(o3);
                    block = 8; continue;
                case 10:
                    o0 = ((api.androidx.transition.TransitionManager$MultiListener) self).mTransition;
                    o2 = ((api.androidx.transition.TransitionManager$MultiListener) self).mSceneRoot;
                    ((api.androidx.transition.Transition) o0).playTransition(o2);
                    return i1;
            }
        }
    }

    /** onViewAttachedToWindow(Landroid/view/View;)V */
    public static void onViewAttachedToWindow(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onViewDetachedFromWindow(Landroid/view/View;)V */
    public static void onViewDetachedFromWindow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.transition.TransitionManager$MultiListener) self).removeListeners();
                    arg1 = api.androidx.transition.TransitionManager.sPendingTransitions;
                    o0 = ((api.androidx.transition.TransitionManager$MultiListener) self).mSceneRoot;
                    ((api.java.util.ArrayList) arg1).remove(o0);
                    arg1 = api.androidx.transition.TransitionManager.getRunningTransitions();
                    o0 = ((api.androidx.transition.TransitionManager$MultiListener) self).mSceneRoot;
                    arg1 = ((api.androidx.collection.SimpleArrayMap) arg1).get(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.ArrayList.class);
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.java.util.ArrayList) arg1).size();
                    if (i0 <= 0) { block = 5; continue; }
                case 2:
                    arg1 = ((api.java.util.ArrayList) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.transition.Transition.class);
                    o1 = ((api.androidx.transition.TransitionManager$MultiListener) self).mSceneRoot;
                    ((api.androidx.transition.Transition) o0).resume(o1);
                    block = 3; continue;
                case 5:
                    arg1 = ((api.androidx.transition.TransitionManager$MultiListener) self).mTransition;
                    i0 = 1;
                    ((api.androidx.transition.Transition) arg1).clearValues(i0);
                    return;
            }
        }
    }
}
