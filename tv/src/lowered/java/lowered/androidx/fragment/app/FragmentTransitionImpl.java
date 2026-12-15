package lowered.androidx.fragment.app;

/** FragmentTransitionImpl.java (androidx.fragment.app.FragmentTransitionImpl) */
public abstract class FragmentTransitionImpl {

    /** addTarget(Ljava/lang/Object;Landroid/view/View;)V */
    public abstract void addTarget(Object arg1, Object arg2);

    /** addTargets(Ljava/lang/Object;Ljava/util/ArrayList;)V */
    public abstract void addTargets(Object arg1, Object arg2);

    /** beginDelayedTransition(Landroid/view/ViewGroup;Ljava/lang/Object;)V */
    public abstract void beginDelayedTransition(Object arg1, Object arg2);

    /** canHandle(Ljava/lang/Object;)Z */
    public abstract boolean canHandle(Object arg1);

    /** cloneTransition(Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object cloneTransition(Object arg1);

    /** mergeTransitionsInSequence(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object mergeTransitionsInSequence(Object arg1, Object arg2, Object arg3);

    /** mergeTransitionsTogether(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object mergeTransitionsTogether(Object arg1, Object arg2, Object arg3);

    /** removeTarget(Ljava/lang/Object;Landroid/view/View;)V */
    public abstract void removeTarget(Object arg1, Object arg2);

    /** replaceTargets(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V */
    public abstract void replaceTargets(Object arg1, Object arg2, Object arg3);

    /** scheduleHideFragmentView(Ljava/lang/Object;Landroid/view/View;Ljava/util/ArrayList;)V */
    public abstract void scheduleHideFragmentView(Object arg1, Object arg2, Object arg3);

    /** scheduleRemoveTargets(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/lang/Object;Ljava/util/ArrayList;)V */
    public abstract void scheduleRemoveTargets(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7);

    /** setEpicenter(Ljava/lang/Object;Landroid/graphics/Rect;)V */
    public abstract void setEpicenter(Object arg1, Object arg2);

    /** setEpicenter(Ljava/lang/Object;Landroid/view/View;)V */
    public abstract void setEpicenter$(Object arg1, Object arg2);

    /** setSharedElementTargets(Ljava/lang/Object;Landroid/view/View;Ljava/util/ArrayList;)V */
    public abstract void setSharedElementTargets(Object arg1, Object arg2, Object arg3);

    /** swapSharedElementTargets(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V */
    public abstract void swapSharedElementTargets(Object arg1, Object arg2, Object arg3);

    /** wrapTransitionInSet(Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object wrapTransitionInSet(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** bfsAddViewChildren(Ljava/util/List;Landroid/view/View;)V */
    public static void bfsAddViewChildren(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = api.androidx.fragment.app.FragmentTransitionImpl.containedBeforeIndex(arg1, arg2, i0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.androidx.core.view.ViewCompat.getTransitionName(arg2);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.List) arg1).add(arg2);
                case 4:
                    iA1 = i0;
                case 5:
                    i1 = ((api.java.util.List) arg1).size();
                    if (iA1 >= i1) { block = 14; continue; }
                case 6:
                    o1 = ((api.java.util.List) arg1).get(iA1);
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    i2 = (o1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i2 == 0) { block = 13; continue; }
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                    i2 = ((api.android.view.ViewGroup) o1).getChildCount();
                    i3 = 0;
                    o3 = null;
                case 8:
                    if (i3 >= i2) { block = 13; continue; }
                case 9:
                    o4 = ((api.android.view.ViewGroup) o1).getChildAt(i3);
                    i5 = api.androidx.fragment.app.FragmentTransitionImpl.containedBeforeIndex(arg1, o4, i0);
                    if (i5 != 0) { block = 12; continue; }
                case 10:
                    o5 = api.androidx.core.view.ViewCompat.getTransitionName(o4);
                    if (o5 == null) { block = 12; continue; }
                case 11:
                    ((api.java.util.List) arg1).add(o4);
                case 12:
                    i3 = i3 + 1;
                    block = 8; continue;
                case 13:
                    iA1 = iA1 + 1;
                    block = 5; continue;
                case 14:
                    return;
            }
        }
    }

    /** containedBeforeIndex(Ljava/util/List;Landroid/view/View;I)Z */
    public static int containedBeforeIndex(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    if (i1 >= arg3) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.List) arg1).get(i1);
                    if (o2 != arg2) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** isNullOrEmpty(Ljava/util/List;)Z */
    public static int isNullOrEmpty(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    iA0 = ((api.java.util.List) arg1).isEmpty();
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** getBoundsOnScreen(Landroid/view/View;Landroid/graphics/Rect;)V */
    public static void getBoundsOnScreen(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.isAttachedToWindow(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o0).$init();
                    i1 = ((api.android.view.View) arg1).getWidth();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = ((api.android.view.View) arg1).getHeight();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = 0;
                    o3 = null;
                    ((api.android.graphics.RectF) o0).set(Float.intBitsToFloat(i3), Float.intBitsToFloat(i3), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    o1 = ((api.android.view.View) arg1).getMatrix();
                    ((api.android.graphics.Matrix) o1).mapRect(o0);
                    i1 = ((api.android.view.View) arg1).getLeft();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = ((api.android.view.View) arg1).getTop();
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.android.graphics.RectF) o0).offset(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    o1 = ((api.android.view.View) arg1).getParent();
                case 3:
                    i2 = (o1 instanceof api.android.view.View ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    i2 = ((api.android.view.View) o1).getScrollX();
                    i2 = -i2;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = ((api.android.view.View) o1).getScrollY();
                    i3 = -i3;
                    i3 = Float.floatToRawIntBits((float) i3);
                    ((api.android.graphics.RectF) o0).offset(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    o2 = ((api.android.view.View) o1).getMatrix();
                    ((api.android.graphics.Matrix) o2).mapRect(o0);
                    i2 = ((api.android.view.View) o1).getLeft();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = ((api.android.view.View) o1).getTop();
                    i3 = Float.floatToRawIntBits((float) i3);
                    ((api.android.graphics.RectF) o0).offset(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    o1 = ((api.android.view.View) o1).getParent();
                    block = 3; continue;
                case 5:
                    i1 = 2;
                    o1 = new int[i1];
                    arg1 = ((api.android.view.View) arg1).getRootView();
                    ((api.android.view.View) arg1).getLocationOnScreen(o1);
                    iA1 = 0;
                    arg1 = null;
                    iA1 = ((int[]) o1)[iA1];
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i2 = 1;
                    i1 = ((int[]) o1)[i2];
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.RectF) o0).offset(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i1));
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).left);
                    iA1 = api.java.lang.Math.round(Float.intBitsToFloat(iA1));
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).top);
                    i1 = api.java.lang.Math.round(Float.intBitsToFloat(i1));
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).right);
                    i2 = api.java.lang.Math.round(Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).bottom);
                    i0 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
                    ((api.android.graphics.Rect) arg2).set(iA1, i1, i2, i0);
                    return;
            }
        }
    }

    /** prepareSetNameOverridesReordered(Ljava/util/ArrayList;)Ljava/util/ArrayList; */
    public static Object prepareSetNameOverridesReordered(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = ((api.java.util.ArrayList) arg1).size();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.ArrayList) arg1).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    o4 = api.androidx.core.view.ViewCompat.getTransitionName(o3);
                    ((api.java.util.ArrayList) o0).add(o4);
                    i4 = 0;
                    o4 = null;
                    api.androidx.core.view.ViewCompat.setTransitionName(o3, o4);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** setListenerForTransitionEnd(Landroidx/fragment/app/Fragment;Ljava/lang/Object;Landroidx/core/os/CancellationSignal;Ljava/lang/Runnable;)V */
    public static void setListenerForTransitionEnd(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.java.lang.Runnable) arg4).run();
        return;
    }

    /** setNameOverridesReordered(Landroid/view/View;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/Map;)V */
    public static void setNameOverridesReordered(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i2 = ((api.java.util.ArrayList) arg3).size();
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    if (i1 >= i2) { block = 10; continue; }
                case 2:
                    o3 = ((api.java.util.ArrayList) arg2).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    o4 = api.androidx.core.view.ViewCompat.getTransitionName(o3);
                    ((api.java.util.ArrayList) o6).add(o4);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    i5 = 0;
                    o5 = null;
                    api.androidx.core.view.ViewCompat.setTransitionName(o3, o5);
                    o3 = ((api.java.util.Map) arg5).get(o4);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i5 = i0;
                case 5:
                    if (i5 >= i2) { block = 9; continue; }
                case 6:
                    o7 = ((api.java.util.ArrayList) arg4).get(i5);
                    i7 = ((api.java.lang.String) o3).$equals(o7);
                    if (i7 == 0) { block = 8; continue; }
                case 7:
                    o3 = ((api.java.util.ArrayList) arg3).get(i5);
                    o3 = bridge.Runtime.cast(o3, api.android.view.View.class);
                    api.androidx.core.view.ViewCompat.setTransitionName(o3, o4);
                    block = 9; continue;
                case 8:
                    i5 = i5 + 1;
                    block = 5; continue;
                case 9:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 10:
                    arg5 = api.androidx.fragment.app.FragmentTransitionImpl$1.$allocate();
                    o0 = arg5;
                    o1 = self;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg2;
                    ((api.androidx.fragment.app.FragmentTransitionImpl$1) o0).$init(o1, i2, o3, o4, o5, o6);
                    api.androidx.core.view.OneShotPreDrawListener.add(arg1, arg5);
                    return;
            }
        }
    }
}
