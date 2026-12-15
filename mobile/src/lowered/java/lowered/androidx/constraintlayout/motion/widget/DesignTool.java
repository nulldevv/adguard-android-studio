package lowered.androidx.constraintlayout.motion.widget;

/** DesignTool.java (androidx.constraintlayout.motion.widget.DesignTool) */
public final class DesignTool {
    public static final boolean DEBUG = false;
    public static final String TAG = "DesignTool";
    /** Ljava/util/HashMap; */
    public static Object allAttributes;
    /** Ljava/util/HashMap; */
    public static Object allMargins;
    public String mLastEndState;
    public int mLastEndStateId;
    public String mLastStartState;
    public int mLastStartStateId;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout; */
    public Object mMotionLayout;
    /** Landroidx/constraintlayout/motion/widget/MotionScene; */
    public Object mSceneCache;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i2 = 0, i3 = 0, i7 = 0, i11 = 0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.androidx.constraintlayout.motion.widget.DesignTool.allAttributes = o0;
        o1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o1).$init();
        api.androidx.constraintlayout.motion.widget.DesignTool.allMargins = o1;
        i2 = 4;
        o2 = api.java.lang.Integer.valueOf(i2);
        o3 = api.android.util.Pair.create(o2, o2);
        o4 = "layout_constraintBottom_toBottomOf";
        ((api.java.util.HashMap) o0).put(o3, o4);
        i3 = 3;
        o3 = api.java.lang.Integer.valueOf(i3);
        o5 = api.android.util.Pair.create(o2, o3);
        o6 = "layout_constraintBottom_toTopOf";
        ((api.java.util.HashMap) o0).put(o5, o6);
        o2 = api.android.util.Pair.create(o3, o2);
        o5 = "layout_constraintTop_toBottomOf";
        ((api.java.util.HashMap) o0).put(o2, o5);
        o2 = api.android.util.Pair.create(o3, o3);
        o3 = "layout_constraintTop_toTopOf";
        ((api.java.util.HashMap) o0).put(o2, o3);
        i2 = 6;
        o2 = api.java.lang.Integer.valueOf(i2);
        o7 = api.android.util.Pair.create(o2, o2);
        o8 = "layout_constraintStart_toStartOf";
        ((api.java.util.HashMap) o0).put(o7, o8);
        i7 = 7;
        o7 = api.java.lang.Integer.valueOf(i7);
        o9 = api.android.util.Pair.create(o2, o7);
        o10 = "layout_constraintStart_toEndOf";
        ((api.java.util.HashMap) o0).put(o9, o10);
        o2 = api.android.util.Pair.create(o7, o2);
        o9 = "layout_constraintEnd_toStartOf";
        ((api.java.util.HashMap) o0).put(o2, o9);
        o2 = api.android.util.Pair.create(o7, o7);
        o7 = "layout_constraintEnd_toEndOf";
        ((api.java.util.HashMap) o0).put(o2, o7);
        i2 = 1;
        o2 = api.java.lang.Integer.valueOf(i2);
        o11 = api.android.util.Pair.create(o2, o2);
        o12 = "layout_constraintLeft_toLeftOf";
        ((api.java.util.HashMap) o0).put(o11, o12);
        i11 = 2;
        o11 = api.java.lang.Integer.valueOf(i11);
        o13 = api.android.util.Pair.create(o2, o11);
        o14 = "layout_constraintLeft_toRightOf";
        ((api.java.util.HashMap) o0).put(o13, o14);
        o13 = api.android.util.Pair.create(o11, o11);
        o15 = "layout_constraintRight_toRightOf";
        ((api.java.util.HashMap) o0).put(o13, o15);
        o2 = api.android.util.Pair.create(o11, o2);
        o11 = "layout_constraintRight_toLeftOf";
        ((api.java.util.HashMap) o0).put(o2, o11);
        i2 = 5;
        o2 = api.java.lang.Integer.valueOf(i2);
        o2 = api.android.util.Pair.create(o2, o2);
        o13 = "layout_constraintBaseline_toBaselineOf";
        ((api.java.util.HashMap) o0).put(o2, o13);
        o0 = "layout_marginBottom";
        ((api.java.util.HashMap) o1).put(o4, o0);
        ((api.java.util.HashMap) o1).put(o6, o0);
        o0 = "layout_marginTop";
        ((api.java.util.HashMap) o1).put(o5, o0);
        ((api.java.util.HashMap) o1).put(o3, o0);
        o0 = "layout_marginStart";
        ((api.java.util.HashMap) o1).put(o8, o0);
        ((api.java.util.HashMap) o1).put(o10, o0);
        o0 = "layout_marginEnd";
        ((api.java.util.HashMap) o1).put(o9, o0);
        o0 = "layout_marginEnd";
        ((api.java.util.HashMap) o1).put(o7, o0);
        o0 = "layout_marginLeft";
        ((api.java.util.HashMap) o1).put(o12, o0);
        o0 = "layout_marginLeft";
        ((api.java.util.HashMap) o1).put(o14, o0);
        o0 = "layout_marginRight";
        ((api.java.util.HashMap) o1).put(o15, o0);
        o0 = "layout_marginRight";
        ((api.java.util.HashMap) o1).put(o11, o0);
        return;
    }

    /** <init>(Landroidx/constraintlayout/motion/widget/MotionLayout;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastStartState = o0;
        ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastEndState = o0;
        i0 = -1;
        ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastStartStateId = i0;
        ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastEndStateId = i0;
        ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout = arg1;
        return;
    }

    /** Connect(ILandroidx/constraintlayout/widget/ConstraintSet;Landroid/view/View;Ljava/util/HashMap;II)V */
    public static void Connect(int arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.motion.widget.DesignTool.allAttributes;
                    o1 = api.java.lang.Integer.valueOf(arg5);
                    o2 = api.java.lang.Integer.valueOf(arg6);
                    o1 = api.android.util.Pair.create(o1, o2);
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = ((api.java.util.HashMap) arg4).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 6; continue; }
                case 1:
                    o2 = api.androidx.constraintlayout.motion.widget.DesignTool.allMargins;
                    o0 = ((api.java.util.HashMap) o2).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    arg4 = ((api.java.util.HashMap) arg4).get(o0);
                    arg4 = bridge.Runtime.cast(arg4, api.java.lang.String.class);
                    arg1 = api.androidx.constraintlayout.motion.widget.DesignTool.GetPxFromDp(arg1, arg4);
                case 3:
                    i7 = arg1;
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA0 = null;
                    block = 3; continue;
                case 5:
                    i5 = api.java.lang.Integer.parseInt(o1);
                    i3 = ((api.android.view.View) arg3).getId();
                    o2 = arg2;
                    i4 = arg5;
                    i6 = arg6;
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o2).connect(i3, i4, i5, i6, i7);
                case 6:
                    return;
            }
        }
    }

    /** GetPxFromDp(ILjava/lang/String;)I */
    public static int GetPxFromDp(int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 100;
                    i1 = ((api.java.lang.String) arg2).indexOf(i1);
                    i2 = -1;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    arg2 = ((api.java.lang.String) arg2).substring(i0, i1);
                    arg2 = api.java.lang.Integer.valueOf(arg2);
                    iA1 = ((api.java.lang.Integer) arg2).intValue();
                    iA1 = iA1 * arg1;
                    arg1 = Float.floatToRawIntBits((float) iA1);
                    iA1 = 0x43200000;
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(iA1));
                    arg1 = (int) Float.intBitsToFloat(arg1);
                    return arg1;
            }
        }
    }

    /** SetAbsolutePositions(ILandroidx/constraintlayout/widget/ConstraintSet;Landroid/view/View;Ljava/util/HashMap;)V */
    public static void SetAbsolutePositions(int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "layout_editor_absoluteX";
                    o0 = ((api.java.util.HashMap) arg4).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.android.view.View) arg3).getId();
                    i0 = api.androidx.constraintlayout.motion.widget.DesignTool.GetPxFromDp(arg1, o0);
                    ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).setEditorAbsoluteX(i1, i0);
                case 2:
                    o0 = "layout_editor_absoluteY";
                    arg4 = ((api.java.util.HashMap) arg4).get(o0);
                    arg4 = bridge.Runtime.cast(arg4, api.java.lang.String.class);
                    if (arg4 == null) { block = 4; continue; }
                case 3:
                    iA2 = ((api.android.view.View) arg3).getId();
                    arg1 = api.androidx.constraintlayout.motion.widget.DesignTool.GetPxFromDp(arg1, arg4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).setEditorAbsoluteY(iA2, arg1);
                case 4:
                    return;
            }
        }
    }

    /** SetBias(Landroidx/constraintlayout/widget/ConstraintSet;Landroid/view/View;Ljava/util/HashMap;I)V */
    public static void SetBias(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg4 != i0) { block = 2; continue; }
                case 1:
                    o1 = "layout_constraintVertical_bias";
                    block = 3; continue;
                case 2:
                    o1 = "layout_constraintHorizontal_bias";
                case 3:
                    arg3 = ((api.java.util.HashMap) arg3).get(o1);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
                    if (arg3 == null) { block = 8; continue; }
                case 4:
                    if (arg4 != 0) { block = 6; continue; }
                case 5:
                    iA1 = ((api.android.view.View) arg2).getId();
                    iA2 = Float.floatToRawIntBits(api.java.lang.Float.parseFloat(arg3));
                    ((api.androidx.constraintlayout.widget.ConstraintSet) arg1).setHorizontalBias(iA1, Float.intBitsToFloat(iA2));
                    block = 8; continue;
                case 6:
                    if (arg4 != i0) { block = 8; continue; }
                case 7:
                    iA1 = ((api.android.view.View) arg2).getId();
                    iA2 = Float.floatToRawIntBits(api.java.lang.Float.parseFloat(arg3));
                    ((api.androidx.constraintlayout.widget.ConstraintSet) arg1).setVerticalBias(iA1, Float.intBitsToFloat(iA2));
                case 8:
                    return;
            }
        }
    }

    /** SetDimensions(ILandroidx/constraintlayout/widget/ConstraintSet;Landroid/view/View;Ljava/util/HashMap;I)V */
    public static void SetDimensions(int arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg5 != i0) { block = 2; continue; }
                case 1:
                    o0 = "layout_height";
                    block = 3; continue;
                case 2:
                    o0 = "layout_width";
                case 3:
                    arg4 = ((api.java.util.HashMap) arg4).get(o0);
                    arg4 = bridge.Runtime.cast(arg4, api.java.lang.String.class);
                    if (arg4 == null) { block = 10; continue; }
                case 4:
                    o0 = "wrap_content";
                    i0 = ((api.java.lang.String) arg4).equalsIgnoreCase(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    arg1 = api.androidx.constraintlayout.motion.widget.DesignTool.GetPxFromDp(arg1, arg4);
                    block = 7; continue;
                case 6:
                    arg1 = -2;
                case 7:
                    if (arg5 != 0) { block = 9; continue; }
                case 8:
                    iA2 = ((api.android.view.View) arg3).getId();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).constrainWidth(iA2, arg1);
                    block = 10; continue;
                case 9:
                    iA2 = ((api.android.view.View) arg3).getId();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).constrainHeight(iA2, arg1);
                case 10:
                    return;
            }
        }
    }

    /** designAccess(ILjava/lang/String;Ljava/lang/Object;[FI[FI)I */
    public static int designAccess(Object self, int arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, int arg7) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA5 = null;
        int i0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = bridge.Runtime.cast(arg3, api.android.view.View.class);
                    iA4 = -1;
                    arg5 = 0;
                    oA5 = null;
                    if (arg1 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    return iA4;
                case 3:
                    if (arg3 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mFrameArrayList;
                    arg3 = ((api.java.util.HashMap) o0).get(arg3);
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (arg3 != null) { block = 7; continue; }
                case 5:
                    return iA4;
                case 6:
                    arg3 = oA5;
                case 7:
                    i0 = 1;
                    if (arg1 == 0) { block = 15; continue; }
                case 8:
                    if (arg1 == i0) { block = 14; continue; }
                case 9:
                    i0 = 2;
                    if (arg1 == i0) { block = 13; continue; }
                case 10:
                    arg5 = 3;
                    if (arg1 == arg5) { block = 12; continue; }
                case 11:
                    return iA4;
                case 12:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) oA1).mScene;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getDuration();
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionController) arg3).getAttributeValues(arg2, arg6, arg7);
                    return arg1;
                case 13:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) oA1).mScene;
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getDuration();
                    arg1 = arg1 / 16;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) arg3).buildKeyFrames(arg6, oA5);
                    return arg1;
                case 14:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) oA1).mScene;
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getDuration();
                    arg1 = arg1 / 16;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) arg3).buildPath(arg6, arg1);
                    return arg1;
                case 15:
                    return i0;
            }
        }
    }

    /** disableAutoTransition(Z)V */
    public static void disableAutoTransition(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).disableAutoTransition(arg1);
        return;
    }

    /** dumpConstraintSet(Ljava/lang/String;)V */
    public static void dumpConstraintSet(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mSceneCache;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene = o1;
                case 2:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).lookUpConstraintId(arg1);
                    o1 = api.java.lang.System.out;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = " dumping  ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = " (";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    arg1 = ")";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.io.PrintStream) o1).println(arg1);
                case 3:
                    try {
                        arg1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).mScene;
                        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) arg1).getConstraintSet(i0);
                        o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene;
                        i1 = 0;
                        o1 = null;
                        o1 = new int[i1];
                        ((api.androidx.constraintlayout.widget.ConstraintSet) arg1).dump(o0, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                case 6:
                    return;
            }
        }
    }

    /** getAnimationKeyFrames(Ljava/lang/Object;[F)I */
    public static int getAnimationKeyFrames(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getDuration();
                    i0 = i0 / 16;
                    o1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mFrameArrayList;
                    arg1 = ((api.java.util.HashMap) o1).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) arg1).buildKeyFrames(arg2, o1);
                    return i0;
            }
        }
    }

    /** getAnimationPath(Ljava/lang/Object;[FI)I */
    public static int getAnimationPath(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mFrameArrayList;
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    ((api.androidx.constraintlayout.motion.widget.MotionController) arg1).buildPath(arg2, arg3);
                    return arg3;
            }
        }
    }

    /** getAnimationRectangles(Ljava/lang/Object;[F)V */
    public static void getAnimationRectangles(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getDuration();
                    i0 = i0 / 16;
                    o1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mFrameArrayList;
                    arg1 = ((api.java.util.HashMap) o1).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.androidx.constraintlayout.motion.widget.MotionController) arg1).buildRectangles(arg2, i0);
                    return;
            }
        }
    }

    /** getEndState()Ljava/lang/String; */
    public static Object getEndState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getEndState();
                    i1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastEndStateId;
                    if (i1 != i0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastEndState;
                    return o0;
                case 2:
                    o1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).getConstraintSetNames(i0);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastEndState = o1;
                    ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastEndStateId = i0;
                case 4:
                    return o1;
            }
        }
    }

    /** getKeyFrameInfo(Ljava/lang/Object;I[I)I */
    public static int getKeyFrameInfo(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mFrameArrayList;
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionController) arg1).getKeyFrameInfo(arg2, arg3);
                    return iA1;
            }
        }
    }

    /** getKeyFramePosition(Ljava/lang/Object;IFF)F */
    public static float getKeyFramePosition(Object self, Object arg1, int arg2, float arg3, float arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return Float.intBitsToFloat(i1);
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mFrameArrayList;
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return Float.intBitsToFloat(i1);
                case 4:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) arg1).getKeyFrameParameter(arg2, Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4)));
                    return Float.intBitsToFloat(iA1);
            }
        }
    }

    /** getKeyFramePositions(Ljava/lang/Object;[I[F)I */
    public static int getKeyFramePositions(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mFrameArrayList;
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionController) arg1).getKeyFramePositions(arg2, arg3);
                    return iA1;
            }
        }
    }

    /** getKeyframe(III)Ljava/lang/Object; */
    public static Object getKeyframe(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    o0 = ((api.android.view.View) o0).getContext();
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o1).getKeyFrame(o0, arg1, arg2, arg3);
                    return oA1;
            }
        }
    }

    /** getKeyframe(Ljava/lang/Object;II)Ljava/lang/Object; */
    public static Object getKeyframe$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    iA1 = ((api.android.view.View) arg1).getId();
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene;
                    o0 = ((api.android.view.View) o0).getContext();
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o1).getKeyFrame(o0, arg2, iA1, arg3);
                    return arg1;
            }
        }
    }

    /** getKeyframeAtLocation(Ljava/lang/Object;FF)Ljava/lang/Object; */
    public static Object getKeyframeAtLocation(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mFrameArrayList;
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    arg1 = ((api.android.view.View) arg1).getParent();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    i1 = ((api.android.view.View) arg1).getWidth();
                    iA1 = ((api.android.view.View) arg1).getHeight();
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).getPositionKeyframe(i1, iA1, Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
                    return arg1;
                case 6:
                    return o1;
            }
        }
    }

    /** getPositionKeyframe(Ljava/lang/Object;Ljava/lang/Object;FF[Ljava/lang/String;[F)Ljava/lang/Boolean; */
    public static Object getPositionKeyframe(Object self, Object arg1, Object arg2, float arg3, float arg4, Object arg5, Object arg6) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i0 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.constraintlayout.motion.widget.KeyPositionBase ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o3 = arg1;
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.motion.widget.KeyPositionBase.class);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).mFrameArrayList;
                    o2 = arg2;
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    arg1 = ((api.java.util.HashMap) arg1).get(o2);
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    i4 = bits3;
                    i5 = bits4;
                    o6 = arg5;
                    o7 = arg6;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o1).positionKeyframe(o2, o3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6, o7);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).rebuildScene();
                    arg1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    iA2 = 1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).mInTransition = iA2;
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 2:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
            }
        }
    }

    /** getProgress()F */
    public static float getProgress(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getProgress());
        return Float.intBitsToFloat(i0);
    }

    /** getStartState()Ljava/lang/String; */
    public static Object getStartState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getStartState();
                    i1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastStartStateId;
                    if (i1 != i0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastStartState;
                    return o0;
                case 2:
                    o1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).getConstraintSetNames(i0);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastStartState = o1;
                    ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastStartStateId = i0;
                case 4:
                    o1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).getConstraintSetNames(i0);
                    return o0;
            }
        }
    }

    /** getState()Ljava/lang/String; */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastStartState;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastEndState;
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.DesignTool) self).getProgress());
                    i1 = 0x3c23d70a;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i1 > 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastStartState;
                    return o0;
                case 4:
                    i1 = 0x3f7d70a4;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 < 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastEndState;
                    return o0;
                case 6:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastStartState;
                    return o0;
            }
        }
    }

    /** getTransitionTimeMs()J */
    public static long getTransitionTimeMs(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
        l0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getTransitionTimeMs();
        return l0;
    }

    /** isInTransition()Z */
    public static int isInTransition(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastStartState;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastEndState;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** setAttributes(ILjava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void setAttributes(Object self, int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, oA1 = null;
        int i0 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = bridge.Runtime.cast(arg3, api.android.view.View.class);
                    arg4 = bridge.Runtime.cast(arg4, api.java.util.HashMap.class);
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    iA2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).lookUpConstraintId(arg2);
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene;
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getConstraintSet(iA2);
                    if (o6 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.android.view.View) arg3).getId();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o6).clear(i0);
                    i7 = 0;
                    o7 = null;
                    api.androidx.constraintlayout.motion.widget.DesignTool.SetDimensions(arg1, o6, arg3, arg4, i7);
                    i8 = 1;
                    api.androidx.constraintlayout.motion.widget.DesignTool.SetDimensions(arg1, o6, arg3, arg4, i8);
                    i4 = 6;
                    i5 = 6;
                    i0 = arg1;
                    o1 = o6;
                    o2 = arg3;
                    o3 = arg4;
                    api.androidx.constraintlayout.motion.widget.DesignTool.Connect(i0, o1, o2, o3, i4, i5);
                    i5 = 7;
                    api.androidx.constraintlayout.motion.widget.DesignTool.Connect(i0, o1, o2, o3, i4, i5);
                    i4 = 7;
                    api.androidx.constraintlayout.motion.widget.DesignTool.Connect(i0, o1, o2, o3, i4, i5);
                    i5 = 6;
                    api.androidx.constraintlayout.motion.widget.DesignTool.Connect(i0, o1, o2, o3, i4, i5);
                    i4 = 1;
                    i5 = 1;
                    api.androidx.constraintlayout.motion.widget.DesignTool.Connect(i0, o1, o2, o3, i4, i5);
                    i5 = 2;
                    api.androidx.constraintlayout.motion.widget.DesignTool.Connect(i0, o1, o2, o3, i4, i5);
                    i4 = 2;
                    api.androidx.constraintlayout.motion.widget.DesignTool.Connect(i0, o1, o2, o3, i4, i5);
                    i5 = 1;
                    api.androidx.constraintlayout.motion.widget.DesignTool.Connect(i0, o1, o2, o3, i4, i5);
                    i4 = 3;
                    i5 = 3;
                    api.androidx.constraintlayout.motion.widget.DesignTool.Connect(i0, o1, o2, o3, i4, i5);
                    i5 = 4;
                    api.androidx.constraintlayout.motion.widget.DesignTool.Connect(i0, o1, o2, o3, i4, i5);
                    i4 = 4;
                    i5 = 3;
                    api.androidx.constraintlayout.motion.widget.DesignTool.Connect(i0, o1, o2, o3, i4, i5);
                    i5 = 4;
                    api.androidx.constraintlayout.motion.widget.DesignTool.Connect(i0, o1, o2, o3, i4, i5);
                    i4 = 5;
                    i5 = 5;
                    api.androidx.constraintlayout.motion.widget.DesignTool.Connect(i0, o1, o2, o3, i4, i5);
                    api.androidx.constraintlayout.motion.widget.DesignTool.SetBias(o6, arg3, arg4, i7);
                    api.androidx.constraintlayout.motion.widget.DesignTool.SetBias(o6, arg3, arg4, i8);
                    api.androidx.constraintlayout.motion.widget.DesignTool.SetAbsolutePositions(arg1, o6, arg3, arg4);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) oA1).updateState(iA2, o6);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) oA1).requestLayout();
                    return;
            }
        }
    }

    /** setKeyFrame(Ljava/lang/Object;ILjava/lang/String;Ljava/lang/Object;)V */
    public static void setKeyFrame(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).setKeyframe(arg1, arg2, arg3, arg4);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    iA3 = 0x42c80000;
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) / Float.intBitsToFloat(iA3));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).mTransitionGoalPosition = Float.intBitsToFloat(arg2);
                    arg2 = 0;
                    oA2 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).mTransitionLastPosition = Float.intBitsToFloat(arg2);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).rebuildScene();
                    arg1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    arg2 = 1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).evaluate(arg2);
                case 2:
                    return;
            }
        }
    }

    /** setKeyFramePosition(Ljava/lang/Object;IIFF)Z */
    public static int setKeyFramePosition(Object self, Object arg1, int arg2, int arg3, float arg4, float arg5) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, oA2 = null, oA3 = null, oA4 = null, oA5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    arg3 = 0;
                    oA3 = null;
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg3;
                case 2:
                    oA2 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) oA2).mScene;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    oA2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) oA2).mFrameArrayList;
                    oA2 = ((api.java.util.HashMap) oA2).get(arg1);
                    oA2 = bridge.Runtime.cast(oA2, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionPosition);
                    i2 = 0x42c80000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    if (oA2 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene;
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).hasKeyFramePosition(arg1, i1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg3 = 2;
                    arg3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) oA2).getKeyFrameParameter(arg3, Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits5)));
                    i0 = 5;
                    arg2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) oA2).getKeyFrameParameter(i0, Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits5)));
                    oA4 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    oA4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) oA4).mScene;
                    oA3 = api.java.lang.Float.valueOf(Float.intBitsToFloat(arg3));
                    oA5 = "motion:percentX";
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) oA4).setKeyframe(arg1, i1, oA5, oA3);
                    oA3 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    oA3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) oA3).mScene;
                    oA2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(arg2));
                    oA4 = "motion:percentY";
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) oA3).setKeyframe(arg1, i1, oA4, oA2);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).rebuildScene();
                    arg1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    arg2 = 1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).evaluate(arg2);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    ((api.android.view.View) arg1).invalidate();
                    return arg2;
                case 6:
                    return arg3;
            }
        }
    }

    /** setKeyframe(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void setKeyframe(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.constraintlayout.motion.widget.Key ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.motion.widget.Key.class);
                    ((api.androidx.constraintlayout.motion.widget.Key) arg1).setValue(arg2, arg3);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).rebuildScene();
                    arg1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    iA2 = 1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).mInTransition = iA2;
                case 2:
                    return;
            }
        }
    }

    /** setState(Ljava/lang/String;)V */
    public static void setState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "motion_base";
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastStartState;
                    if (o0 != arg1) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastStartState = arg1;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastEndState = o0;
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene;
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mSceneCache;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene = o1;
                case 6:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).lookUpConstraintId(arg1);
                    ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastStartStateId = iA1;
                    if (iA1 == 0) { block = 12; continue; }
                case 7:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getStartState();
                    if (iA1 != i0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setProgress(Float.intBitsToFloat(i0));
                    block = 12; continue;
                case 9:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getEndState();
                    i1 = 0x3f800000;
                    if (iA1 != i0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setProgress(Float.intBitsToFloat(i1));
                    block = 12; continue;
                case 11:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).transitionToState(iA1);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setProgress(Float.intBitsToFloat(i1));
                case 12:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).requestLayout();
                    return;
            }
        }
    }

    /** setToolPosition(F)V */
    public static void setToolPosition(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mSceneCache;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene = o1;
                case 2:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).setProgress(Float.intBitsToFloat(bits1));
                    oA1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    i0 = 1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) oA1).evaluate(i0);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) oA1).requestLayout();
                    oA1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    ((api.android.view.View) oA1).invalidate();
                    return;
            }
        }
    }

    /** setTransition(Ljava/lang/String;Ljava/lang/String;)V */
    public static void setTransition(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mSceneCache;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene = o1;
                case 2:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).lookUpConstraintId(arg1);
                    o1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).lookUpConstraintId(arg2);
                    o2 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o2).setTransition(i0, i1);
                    ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastStartStateId = i0;
                    ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastEndStateId = i1;
                    ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastStartState = arg1;
                    ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mLastEndState = arg2;
                    return;
            }
        }
    }

    /** setViewDebug(Ljava/lang/Object;I)V */
    public static void setViewDebug(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mFrameArrayList;
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.motion.widget.MotionController) arg1).setDrawPath(arg2);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.DesignTool) self).mMotionLayout;
                    ((api.android.view.View) arg1).invalidate();
                case 4:
                    return;
            }
        }
    }
}
