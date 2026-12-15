package lowered.androidx.transition;

/** TransitionManager.java (androidx.transition.TransitionManager) */
public final class TransitionManager {
    public static final String LOG_TAG = "TransitionManager";
    /** Landroidx/transition/Transition; */
    public static Object sDefaultTransition;
    /** Ljava/util/ArrayList; */
    public static Object sPendingTransitions;
    /** Ljava/lang/ThreadLocal; */
    public static Object sRunningTransitions;
    /** Landroidx/collection/ArrayMap; */
    public Object mScenePairTransitions;
    /** Landroidx/collection/ArrayMap; */
    public Object mSceneTransitions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.transition.AutoTransition.$allocate();
        ((api.androidx.transition.AutoTransition) o0).$init();
        api.androidx.transition.TransitionManager.sDefaultTransition = o0;
        o0 = api.java.lang.ThreadLocal.$allocate();
        ((api.java.lang.ThreadLocal) o0).$init();
        api.androidx.transition.TransitionManager.sRunningTransitions = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        api.androidx.transition.TransitionManager.sPendingTransitions = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.collection.ArrayMap.$allocate();
        ((api.androidx.collection.ArrayMap) o0).$init();
        ((api.androidx.transition.TransitionManager) self).mSceneTransitions = o0;
        o0 = api.androidx.collection.ArrayMap.$allocate();
        ((api.androidx.collection.ArrayMap) o0).$init();
        ((api.androidx.transition.TransitionManager) self).mScenePairTransitions = o0;
        return;
    }

    /** beginDelayedTransition(Landroid/view/ViewGroup;)V */
    public static void beginDelayedTransition(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        api.androidx.transition.TransitionManager.beginDelayedTransition(arg1, o0);
        return;
    }

    /** beginDelayedTransition(Landroid/view/ViewGroup;Landroidx/transition/Transition;)V */
    public static void beginDelayedTransition$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.transition.TransitionManager.sPendingTransitions;
                    i0 = ((api.java.util.ArrayList) o0).contains(arg1);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = api.androidx.core.view.ViewCompat.isLaidOut(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = api.androidx.transition.TransitionManager.sPendingTransitions;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    arg2 = api.androidx.transition.TransitionManager.sDefaultTransition;
                case 4:
                    arg2 = ((api.androidx.transition.Transition) arg2).$clone();
                    api.androidx.transition.TransitionManager.sceneChangeSetup(arg1, arg2);
                    i0 = 0;
                    o0 = null;
                    api.androidx.transition.Scene.setCurrentScene(arg1, o0);
                    api.androidx.transition.TransitionManager.sceneChangeRunTransition(arg1, arg2);
                case 5:
                    return;
            }
        }
    }

    /** changeScene(Landroidx/transition/Scene;Landroidx/transition/Transition;)V */
    public static void changeScene(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.Scene) arg1).getSceneRoot();
                    o1 = api.androidx.transition.TransitionManager.sPendingTransitions;
                    i1 = ((api.java.util.ArrayList) o1).contains(o0);
                    if (i1 != 0) { block = 9; continue; }
                case 1:
                    o1 = api.androidx.transition.Scene.getCurrentScene(o0);
                    if (arg2 != null) { block = 5; continue; }
                case 2:
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.transition.Scene) o1).exit();
                case 4:
                    ((api.androidx.transition.Scene) arg1).enter();
                    block = 9; continue;
                case 5:
                    o2 = api.androidx.transition.TransitionManager.sPendingTransitions;
                    ((api.java.util.ArrayList) o2).add(o0);
                    arg2 = ((api.androidx.transition.Transition) arg2).$clone();
                    if (o1 == null) { block = 8; continue; }
                case 6:
                    i1 = ((api.androidx.transition.Scene) o1).isCreatedFromLayoutResource();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i1 = 1;
                    ((api.androidx.transition.Transition) arg2).setCanRemoveViews(i1);
                case 8:
                    api.androidx.transition.TransitionManager.sceneChangeSetup(o0, arg2);
                    ((api.androidx.transition.Scene) arg1).enter();
                    api.androidx.transition.TransitionManager.sceneChangeRunTransition(o0, arg2);
                case 9:
                    return;
            }
        }
    }

    /** endTransitions(Landroid/view/ViewGroup;)V */
    public static void endTransitions(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.transition.TransitionManager.sPendingTransitions;
                    ((api.java.util.ArrayList) o0).remove(arg1);
                    o0 = api.androidx.transition.TransitionManager.getRunningTransitions();
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i1 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init(o0);
                    i0 = ((api.java.util.ArrayList) o1).size();
                    i0 = i0 + -1;
                case 3:
                    if (i0 < 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.ArrayList) o1).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o2).forceToEnd(arg1);
                    i0 = i0 + -1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** getRunningTransitions()Landroidx/collection/ArrayMap; */
    public static Object getRunningTransitions() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.transition.TransitionManager.sRunningTransitions;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.ref.WeakReference.class);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.androidx.collection.ArrayMap.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    o0 = api.androidx.collection.ArrayMap.$allocate();
                    ((api.androidx.collection.ArrayMap) o0).$init();
                    o1 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o1).$init(o0);
                    o2 = api.androidx.transition.TransitionManager.sRunningTransitions;
                    ((api.java.lang.ThreadLocal) o2).set(o1);
                    return o0;
            }
        }
    }

    /** getTransition(Landroidx/transition/Scene;)Landroidx/transition/Transition; */
    public static Object getTransition(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.Scene) arg1).getSceneRoot();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = api.androidx.transition.Scene.getCurrentScene(o0);
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.transition.TransitionManager) self).mScenePairTransitions;
                    o1 = ((api.androidx.collection.SimpleArrayMap) o1).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.collection.ArrayMap.class);
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.androidx.collection.SimpleArrayMap) o1).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.transition.Transition.class);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    o0 = ((api.androidx.transition.TransitionManager) self).mSceneTransitions;
                    arg1 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.transition.Transition.class);
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = api.androidx.transition.TransitionManager.sDefaultTransition;
                case 8:
                    return arg1;
            }
        }
    }

    /** go(Landroidx/transition/Scene;)V */
    public static void go(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.transition.TransitionManager.sDefaultTransition;
        api.androidx.transition.TransitionManager.changeScene(arg1, o0);
        return;
    }

    /** go(Landroidx/transition/Scene;Landroidx/transition/Transition;)V */
    public static void go$2(Object arg1, Object arg2) throws Throwable {
        api.androidx.transition.TransitionManager.changeScene(arg1, arg2);
        return;
    }

    /** sceneChangeRunTransition(Landroid/view/ViewGroup;Landroidx/transition/Transition;)V */
    public static void sceneChangeRunTransition(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.transition.TransitionManager$MultiListener.$allocate();
                    ((api.androidx.transition.TransitionManager$MultiListener) o0).$init(arg2, arg1);
                    ((api.android.view.View) arg1).addOnAttachStateChangeListener(o0);
                    arg1 = ((api.android.view.View) arg1).getViewTreeObserver();
                    ((api.android.view.ViewTreeObserver) arg1).addOnPreDrawListener(o0);
                case 3:
                    return;
            }
        }
    }

    /** sceneChangeSetup(Landroid/view/ViewGroup;Landroidx/transition/Transition;)V */
    public static void sceneChangeSetup(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.transition.TransitionManager.getRunningTransitions();
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i1 = ((api.java.util.ArrayList) o0).size();
                    if (i1 <= 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.transition.Transition.class);
                    ((api.androidx.transition.Transition) o1).pause(arg1);
                    block = 3; continue;
                case 5:
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    i0 = 1;
                    ((api.androidx.transition.Transition) arg2).captureValues(arg1, i0);
                case 7:
                    arg1 = api.androidx.transition.Scene.getCurrentScene(arg1);
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    ((api.androidx.transition.Scene) arg1).exit();
                case 9:
                    return;
            }
        }
    }

    /** setTransition(Landroidx/transition/Scene;Landroidx/transition/Scene;Landroidx/transition/Transition;)V */
    public static void setTransition(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.TransitionManager) self).mScenePairTransitions;
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.androidx.collection.ArrayMap.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.collection.ArrayMap.$allocate();
                    ((api.androidx.collection.ArrayMap) o0).$init();
                    o1 = ((api.androidx.transition.TransitionManager) self).mScenePairTransitions;
                    ((api.androidx.collection.SimpleArrayMap) o1).put(arg2, o0);
                case 2:
                    ((api.androidx.collection.SimpleArrayMap) o0).put(arg1, arg3);
                    return;
            }
        }
    }

    /** setTransition(Landroidx/transition/Scene;Landroidx/transition/Transition;)V */
    public static void setTransition$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.TransitionManager) self).mSceneTransitions;
        ((api.androidx.collection.SimpleArrayMap) o0).put(arg1, arg2);
        return;
    }

    /** transitionTo(Landroidx/transition/Scene;)V */
    public static void transitionTo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.TransitionManager) self).getTransition(arg1);
        api.androidx.transition.TransitionManager.changeScene(arg1, o0);
        return;
    }
}
