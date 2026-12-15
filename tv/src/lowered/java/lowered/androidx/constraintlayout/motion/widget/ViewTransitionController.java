package lowered.androidx.constraintlayout.motion.widget;

/** ViewTransitionController.java (androidx.constraintlayout.motion.widget.ViewTransitionController) */
public final class ViewTransitionController {
    public String TAG;
    /** Ljava/util/ArrayList; */
    public Object animations;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout; */
    public Object mMotionLayout;
    /** Ljava/util/HashSet; */
    public Object mRelatedViews;
    /** Ljava/util/ArrayList; */
    public Object removeList;
    /** Ljava/util/ArrayList; */
    public Object viewTransitions;

    /** <init>(Landroidx/constraintlayout/motion/widget/MotionLayout;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).viewTransitions = o0;
        o0 = "ViewTransitionController";
        ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).TAG = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).removeList = o0;
        ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).mMotionLayout = arg1;
        return;
    }

    /** access$000(Landroidx/constraintlayout/motion/widget/ViewTransitionController;)Landroidx/constraintlayout/motion/widget/MotionLayout; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) arg1).mMotionLayout;
        return arg1;
    }

    /** listenForSharedVariable(Landroidx/constraintlayout/motion/widget/ViewTransition;Z)V */
    public static void listenForSharedVariable(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        i3 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) arg1).getSharedValueID();
        i5 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) arg1).getSharedValue();
        o6 = api.androidx.constraintlayout.widget.ConstraintLayout.getSharedValues();
        i7 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) arg1).getSharedValueID();
        o8 = api.androidx.constraintlayout.motion.widget.ViewTransitionController$1.$allocate();
        o0 = o8;
        o1 = self;
        o2 = arg1;
        i4 = arg2;
        ((api.androidx.constraintlayout.motion.widget.ViewTransitionController$1) o0).$init(o1, o2, i3, i4, i5);
        ((api.androidx.constraintlayout.widget.SharedValues) o6).addListener(i7, o8);
        return;
    }

    /** viewTransition(Landroidx/constraintlayout/motion/widget/ViewTransition;[Landroid/view/View;)V */
    public static void viewTransition(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).mMotionLayout;
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getCurrentState();
                    i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) arg1).mViewTransitionMode;
                    i1 = 2;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i0 = -1;
                    if (i4 != i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).TAG;
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "No support for ViewTransition within transition yet. Currently: ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).mMotionLayout;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).$toString();
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(arg1, arg2);
                    return;
                case 3:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).mMotionLayout;
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getConstraintSet(i4);
                    if (o5 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o3 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).mMotionLayout;
                    o1 = arg1;
                    o2 = self;
                    o6 = arg2;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) o1).applyTransition(o2, o3, i4, o5, o6);
                    block = 7; continue;
                case 6:
                    o3 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).mMotionLayout;
                    i5 = 0;
                    o5 = null;
                    o1 = arg1;
                    o2 = self;
                    o6 = arg2;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) o1).applyTransition(o2, o3, i4, o5, o6);
                case 7:
                    return;
            }
        }
    }

    /** add(Landroidx/constraintlayout/motion/widget/ViewTransition;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).viewTransitions;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).mRelatedViews = o0;
                    i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) arg1).getStateTransition();
                    i1 = 4;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).listenForSharedVariable(arg1, i0);
                    block = 4; continue;
                case 2:
                    i0 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) arg1).getStateTransition();
                    i1 = 5;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).listenForSharedVariable(arg1, i0);
                case 4:
                    return;
            }
        }
    }

    /** addAnimation(Landroidx/constraintlayout/motion/widget/ViewTransition$Animate;)V */
    public static void addAnimation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).animations;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).animations = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).animations;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    return;
            }
        }
    }

    /** animate()V */
    public static void animate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).animations;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.ViewTransition$Animate.class);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) o1).mutate();
                    block = 3; continue;
                case 5:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).animations;
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).removeList;
                    ((api.java.util.ArrayList) o0).removeAll(o1);
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).removeList;
                    ((api.java.util.ArrayList) o0).clear();
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).animations;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).animations = o0;
                case 7:
                    return;
            }
        }
    }

    /** applyViewTransition(ILandroidx/constraintlayout/motion/widget/MotionController;)Z */
    public static int applyViewTransition(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).viewTransitions;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.ViewTransition.class);
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) o1).getId();
                    if (i2 != arg1) { block = 1; continue; }
                case 3:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) o1).mKeyFrames;
                    ((api.androidx.constraintlayout.motion.widget.KeyFrames) oA1).addAllFrames(arg2);
                    arg1 = 1;
                    return arg1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** enableViewTransition(IZ)V */
    public static void enableViewTransition(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).viewTransitions;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.ViewTransition.class);
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) o1).getId();
                    if (i2 != arg1) { block = 1; continue; }
                case 3:
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) o1).setEnabled(arg2);
                case 4:
                    return;
            }
        }
    }

    /** invalidate()V */
    public static void invalidate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).mMotionLayout;
        ((api.android.view.View) o0).invalidate();
        return;
    }

    /** isViewTransitionEnabled(I)Z */
    public static int isViewTransitionEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).viewTransitions;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.ViewTransition.class);
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) o1).getId();
                    if (i2 != arg1) { block = 1; continue; }
                case 3:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) o1).isEnabled();
                    return arg1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** remove(I)V */
    public static void remove(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).viewTransitions;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.ViewTransition.class);
                    i3 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) o1).getId();
                    if (i3 != arg1) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).mRelatedViews = o2;
                    oA1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).viewTransitions;
                    ((api.java.util.ArrayList) oA1).remove(o1);
                case 7:
                    return;
            }
        }
    }

    /** removeAnimation(Landroidx/constraintlayout/motion/widget/ViewTransition$Animate;)V */
    public static void removeAnimation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).removeList;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** touchEvent(Landroid/view/MotionEvent;)V */
    public static void touchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).mMotionLayout;
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getCurrentState();
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).mRelatedViews;
                    if (o1 != null) { block = 10; continue; }
                case 3:
                    o1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o1).$init();
                    ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).mRelatedViews = o1;
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).viewTransitions;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.ViewTransition.class);
                    o3 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).mMotionLayout;
                    i3 = ((api.android.view.ViewGroup) o3).getChildCount();
                    i4 = 0;
                    o4 = null;
                case 6:
                    if (i4 >= i3) { block = 4; continue; }
                case 7:
                    o5 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).mMotionLayout;
                    o5 = ((api.android.view.ViewGroup) o5).getChildAt(i4);
                    i6 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) o2).matchesView(o5);
                    if (i6 == 0) { block = 9; continue; }
                case 8:
                    ((api.android.view.View) o5).getId();
                    o6 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).mRelatedViews;
                    ((api.java.util.HashSet) o6).add(o5);
                case 9:
                    i4 = i4 + 1;
                    block = 6; continue;
                case 10:
                    i7 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i8 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    o9 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o9).$init();
                    iA1 = ((api.android.view.MotionEvent) arg1).getAction();
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).animations;
                    if (o1 == null) { block = 15; continue; }
                case 11:
                    i1 = ((api.java.util.ArrayList) o1).isEmpty();
                    if (i1 != 0) { block = 15; continue; }
                case 12:
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).animations;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 13:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.ViewTransition$Animate.class);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition$Animate) o2).reactTo(iA1, Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    block = 13; continue;
                case 15:
                    if (iA1 == 0) { block = 18; continue; }
                case 16:
                    i1 = 1;
                    if (iA1 == i1) { block = 18; continue; }
                case 17:
                    block = 27; continue;
                case 18:
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).mMotionLayout;
                    o10 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).getConstraintSet(i0);
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).viewTransitions;
                    o11 = ((api.java.util.ArrayList) o1).iterator();
                case 19:
                    i1 = ((api.java.util.Iterator) o11).hasNext();
                    if (i1 == 0) { block = 27; continue; }
                case 20:
                    o1 = ((api.java.util.Iterator) o11).next();
                    o12 = o1;
                    o12 = bridge.Runtime.cast(o12, api.androidx.constraintlayout.motion.widget.ViewTransition.class);
                    i1 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) o12).supports(iA1);
                    if (i1 == 0) { block = 19; continue; }
                case 21:
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).mRelatedViews;
                    o13 = ((api.java.util.HashSet) o1).iterator();
                case 22:
                    i1 = ((api.java.util.Iterator) o13).hasNext();
                    if (i1 == 0) { block = 19; continue; }
                case 23:
                    o1 = ((api.java.util.Iterator) o13).next();
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    i2 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) o12).matchesView(o1);
                    if (i2 != 0) { block = 25; continue; }
                case 24:
                    block = 22; continue;
                case 25:
                    ((api.android.view.View) o1).getHitRect(o9);
                    i2 = (int) Float.intBitsToFloat(i7);
                    i3 = (int) Float.intBitsToFloat(i8);
                    i2 = ((api.android.graphics.Rect) o9).contains(i2, i3);
                    if (i2 == 0) { block = 22; continue; }
                case 26:
                    o3 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).mMotionLayout;
                    o6 = new api.android.view.View[] {(api.android.view.View) o1};
                    o1 = o12;
                    o2 = self;
                    i4 = i0;
                    o5 = o10;
                    ((api.androidx.constraintlayout.motion.widget.ViewTransition) o1).applyTransition(o2, o3, i4, o5, o6);
                    block = 22; continue;
                case 27:
                    return;
            }
        }
    }

    /** viewTransition(I[Landroid/view/View;)V */
    public static void viewTransition$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, oA1 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).viewTransitions;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.motion.widget.ViewTransition.class);
                    i4 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) o3).getId();
                    if (i4 != arg1) { block = 1; continue; }
                case 3:
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                case 4:
                    if (i5 >= i2) { block = 8; continue; }
                case 5:
                    o6 = ((Object[]) arg2)[i5];
                    i7 = ((api.androidx.constraintlayout.motion.widget.ViewTransition) o3).checkTags(o6);
                    if (i7 == 0) { block = 7; continue; }
                case 6:
                    ((api.java.util.ArrayList) o0).add(o6);
                case 7:
                    i5 = i5 + 1;
                    block = 4; continue;
                case 8:
                    i2 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    o2 = new api.android.view.View[i4];
                    o2 = ((api.java.util.ArrayList) o0).toArray(o2);
                    o2 = bridge.Runtime.cast(o2, api.android.view.View[].class);
                    ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).viewTransition(o3, o2);
                    ((api.java.util.ArrayList) o0).clear();
                case 10:
                    o2 = o3;
                    block = 1; continue;
                case 11:
                    if (o2 != null) { block = 13; continue; }
                case 12:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) self).TAG;
                    arg2 = " Could not find ViewTransition";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(oA1, arg2);
                case 13:
                    return;
            }
        }
    }
}
