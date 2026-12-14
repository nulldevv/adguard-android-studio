package lowered.androidx.constraintlayout.core.state;

/** androidx.constraintlayout.core.state.Transition */
public final class Transition {
    public static final int END = 1;
    public static final int INTERPOLATED = 2;
    public static int START;
    /** Ljava/util/HashMap; */
    public Object keyPositions;
    public int pathMotionArc;
    /** Ljava/util/HashMap; */
    public Object state;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.core.state.Transition) self).state = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.core.state.Transition) self).keyPositions = o0;
        i0 = -1;
        ((api.androidx.constraintlayout.core.state.Transition) self).pathMotionArc = i0;
        return;
    }

    /** getWidgetState(Ljava/lang/String;Landroidx/constraintlayout/core/widgets/ConstraintWidget;I)Landroidx/constraintlayout/core/state/Transition$WidgetState; */
    public static Object getWidgetState(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.Transition) self).state;
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.state.Transition$WidgetState.class);
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.core.state.Transition$WidgetState.$allocate();
                    ((api.androidx.constraintlayout.core.state.Transition$WidgetState) o0).$init();
                    i1 = ((api.androidx.constraintlayout.core.state.Transition) self).pathMotionArc;
                    i2 = -1;
                    if (i1 == i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.state.Transition$WidgetState) o0).motionControl;
                    ((api.androidx.constraintlayout.core.motion.Motion) o2).setPathMotionArc(i1);
                case 3:
                    o1 = ((api.androidx.constraintlayout.core.state.Transition) self).state;
                    ((api.java.util.HashMap) o1).put(arg1, o0);
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.constraintlayout.core.state.Transition$WidgetState) o0).update(arg2, arg3);
                case 5:
                    return o0;
            }
        }
    }

    /** addCustomColor(ILjava/lang/String;Ljava/lang/String;I)V */
    public static void addCustomColor(Object self, int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg2 = ((api.androidx.constraintlayout.core.state.Transition) self).getWidgetState(arg2, o0, arg1);
        oA1 = ((api.androidx.constraintlayout.core.state.Transition$WidgetState) arg2).getFrame(arg1);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).addCustomColor(arg3, arg4);
        return;
    }

    /** addCustomFloat(ILjava/lang/String;Ljava/lang/String;F)V */
    public static void addCustomFloat(Object self, int arg1, Object arg2, Object arg3, float arg4) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg2 = ((api.androidx.constraintlayout.core.state.Transition) self).getWidgetState(arg2, o0, arg1);
        oA1 = ((api.androidx.constraintlayout.core.state.Transition$WidgetState) arg2).getFrame(arg1);
        ((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).addCustomFloat(arg3, Float.intBitsToFloat(bits4));
        return;
    }

    /** addKeyAttribute(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/TypedBundle;)V */
    public static void addKeyAttribute(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        arg1 = ((api.androidx.constraintlayout.core.state.Transition) self).getWidgetState(arg1, o0, i1);
        ((api.androidx.constraintlayout.core.state.Transition$WidgetState) arg1).setKeyAttribute(arg2);
        return;
    }

    /** addKeyCycle(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/TypedBundle;)V */
    public static void addKeyCycle(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        arg1 = ((api.androidx.constraintlayout.core.state.Transition) self).getWidgetState(arg1, o0, i1);
        ((api.androidx.constraintlayout.core.state.Transition$WidgetState) arg1).setKeyCycle(arg2);
        return;
    }

    /** addKeyPosition(Ljava/lang/String;IIFF)V */
    public static void addKeyPosition(Object self, Object arg1, int arg2, int arg3, float arg4, float arg5) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null, oA3 = null, oA4 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.motion.utils.TypedBundle.$allocate();
                    ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) o0).$init();
                    i1 = 510;
                    i2 = 2;
                    ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) o0).add(i1, i2);
                    i1 = 100;
                    ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) o0).add(i1, arg2);
                    i1 = 506;
                    ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) o0).add(i1, Float.intBitsToFloat(bits4));
                    i1 = 507;
                    ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) o0).add(i1, Float.intBitsToFloat(bits5));
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.androidx.constraintlayout.core.state.Transition) self).getWidgetState(arg1, o1, i2);
                    ((api.androidx.constraintlayout.core.state.Transition$WidgetState) o1).setKeyPosition(o0);
                    o0 = api.androidx.constraintlayout.core.state.Transition$KeyPosition.$allocate();
                    o2 = o0;
                    o3 = arg1;
                    i4 = arg2;
                    i5 = arg3;
                    i6 = bits4;
                    i7 = bits5;
                    ((api.androidx.constraintlayout.core.state.Transition$KeyPosition) o2).$init(o3, i4, i5, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    oA3 = ((api.androidx.constraintlayout.core.state.Transition) self).keyPositions;
                    oA4 = api.java.lang.Integer.valueOf(arg2);
                    oA3 = ((api.java.util.HashMap) oA3).get(oA4);
                    oA3 = bridge.Runtime.cast(oA3, api.java.util.HashMap.class);
                    if (oA3 != null) { block = 2; continue; }
                case 1:
                    oA3 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) oA3).$init();
                    oA4 = ((api.androidx.constraintlayout.core.state.Transition) self).keyPositions;
                    oA2 = api.java.lang.Integer.valueOf(arg2);
                    ((api.java.util.HashMap) oA4).put(oA2, oA3);
                case 2:
                    ((api.java.util.HashMap) oA3).put(arg1, o0);
                    return;
            }
        }
    }

    /** addKeyPosition(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/TypedBundle;)V */
    public static void addKeyPosition$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        arg1 = ((api.androidx.constraintlayout.core.state.Transition) self).getWidgetState(arg1, o0, i1);
        ((api.androidx.constraintlayout.core.state.Transition$WidgetState) arg1).setKeyPosition(arg2);
        return;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.state.Transition) self).state;
        ((api.java.util.HashMap) o0).clear();
        return;
    }

    /** contains(Ljava/lang/String;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.constraintlayout.core.state.Transition) self).state;
        iA1 = ((api.java.util.HashMap) o0).containsKey(arg1);
        return iA1;
    }

    /** fillKeyPositions(Landroidx/constraintlayout/core/state/WidgetFrame;[F[F[F)V */
    public static void fillKeyPositions(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = 100;
                    if (i0 > i2) { block = 6; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.state.Transition) self).keyPositions;
                    o3 = api.java.lang.Integer.valueOf(i0);
                    o2 = ((api.java.util.HashMap) o2).get(o3);
                    o2 = bridge.Runtime.cast(o2, api.java.util.HashMap.class);
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    o3 = ((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).widget;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).stringId;
                    o2 = ((api.java.util.HashMap) o2).get(o3);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.state.Transition$KeyPosition.class);
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.Transition$KeyPosition) o2).x);
                    ((float[]) arg2)[i1] = Float.intBitsToFloat(i3);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.Transition$KeyPosition) o2).y);
                    ((float[]) arg3)[i1] = Float.intBitsToFloat(i3);
                    i2 = ((api.androidx.constraintlayout.core.state.Transition$KeyPosition) o2).frame;
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((float[]) arg4)[i1] = Float.intBitsToFloat(i2);
                    i1 = i1 + 1;
                case 5:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** findNextPosition(Ljava/lang/String;I)Landroidx/constraintlayout/core/state/Transition$KeyPosition; */
    public static Object findNextPosition(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 100;
                    if (arg2 > i0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.state.Transition) self).keyPositions;
                    o1 = api.java.lang.Integer.valueOf(arg2);
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.HashMap.class);
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.state.Transition$KeyPosition.class);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    arg2 = arg2 + 1;
                    block = 0; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findPreviousPosition(Ljava/lang/String;I)Landroidx/constraintlayout/core/state/Transition$KeyPosition; */
    public static Object findPreviousPosition(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 < 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.state.Transition) self).keyPositions;
                    o1 = api.java.lang.Integer.valueOf(arg2);
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.HashMap.class);
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.state.Transition$KeyPosition.class);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    arg2 = arg2 + -1;
                    block = 0; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getEnd(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)Landroidx/constraintlayout/core/state/WidgetFrame; */
    public static Object getEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).stringId;
        i0 = 0;
        o0 = null;
        i1 = 1;
        arg1 = ((api.androidx.constraintlayout.core.state.Transition) self).getWidgetState(arg1, o0, i1);
        arg1 = ((api.androidx.constraintlayout.core.state.Transition$WidgetState) arg1).end;
        return arg1;
    }

    /** getEnd(Ljava/lang/String;)Landroidx/constraintlayout/core/state/WidgetFrame; */
    public static Object getEnd$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.Transition) self).state;
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.state.Transition$WidgetState.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.constraintlayout.core.state.Transition$WidgetState) arg1).end;
                    return arg1;
            }
        }
    }

    /** getInterpolated(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)Landroidx/constraintlayout/core/state/WidgetFrame; */
    public static Object getInterpolated(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).stringId;
        i0 = 0;
        o0 = null;
        i1 = 2;
        arg1 = ((api.androidx.constraintlayout.core.state.Transition) self).getWidgetState(arg1, o0, i1);
        arg1 = ((api.androidx.constraintlayout.core.state.Transition$WidgetState) arg1).interpolated;
        return arg1;
    }

    /** getInterpolated(Ljava/lang/String;)Landroidx/constraintlayout/core/state/WidgetFrame; */
    public static Object getInterpolated$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.Transition) self).state;
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.state.Transition$WidgetState.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.constraintlayout.core.state.Transition$WidgetState) arg1).interpolated;
                    return arg1;
            }
        }
    }

    /** getKeyFrames(Ljava/lang/String;[F[I[I)I */
    public static int getKeyFrames(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.constraintlayout.core.state.Transition) self).state;
        arg1 = ((api.java.util.HashMap) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.state.Transition$WidgetState.class);
        arg1 = ((api.androidx.constraintlayout.core.state.Transition$WidgetState) arg1).motionControl;
        iA1 = ((api.androidx.constraintlayout.core.motion.Motion) arg1).buildKeyFrames(arg2, arg3, arg4);
        return iA1;
    }

    /** getMotion(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/Motion; */
    public static Object getMotion(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        arg1 = ((api.androidx.constraintlayout.core.state.Transition) self).getWidgetState(arg1, o0, i1);
        arg1 = ((api.androidx.constraintlayout.core.state.Transition$WidgetState) arg1).motionControl;
        return arg1;
    }

    /** getNumberKeyPositions(Landroidx/constraintlayout/core/state/WidgetFrame;)I */
    public static int getNumberKeyPositions(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = 100;
                    if (i0 > i2) { block = 6; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.state.Transition) self).keyPositions;
                    o3 = api.java.lang.Integer.valueOf(i0);
                    o2 = ((api.java.util.HashMap) o2).get(o3);
                    o2 = bridge.Runtime.cast(o2, api.java.util.HashMap.class);
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    o3 = ((api.androidx.constraintlayout.core.state.WidgetFrame) arg1).widget;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).stringId;
                    o2 = ((api.java.util.HashMap) o2).get(o3);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.state.Transition$KeyPosition.class);
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    i1 = i1 + 1;
                case 5:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 6:
                    return i1;
            }
        }
    }

    /** getPath(Ljava/lang/String;)[F */
    public static Object getPath(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.state.Transition) self).state;
        arg1 = ((api.java.util.HashMap) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.state.Transition$WidgetState.class);
        i0 = 124;
        o0 = new float[i0];
        arg1 = ((api.androidx.constraintlayout.core.state.Transition$WidgetState) arg1).motionControl;
        i1 = 62;
        ((api.androidx.constraintlayout.core.motion.Motion) arg1).buildPath(o0, i1);
        return o0;
    }

    /** getStart(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)Landroidx/constraintlayout/core/state/WidgetFrame; */
    public static Object getStart(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).stringId;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        arg1 = ((api.androidx.constraintlayout.core.state.Transition) self).getWidgetState(arg1, o0, i1);
        arg1 = ((api.androidx.constraintlayout.core.state.Transition$WidgetState) arg1).start;
        return arg1;
    }

    /** getStart(Ljava/lang/String;)Landroidx/constraintlayout/core/state/WidgetFrame; */
    public static Object getStart$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.Transition) self).state;
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.state.Transition$WidgetState.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.constraintlayout.core.state.Transition$WidgetState) arg1).start;
                    return arg1;
            }
        }
    }

    /** hasPositionKeyframes()Z */
    public static int hasPositionKeyframes(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.Transition) self).keyPositions;
                    i0 = ((api.java.util.HashMap) o0).size();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** interpolate(IIF)V */
    public static void interpolate(Object self, int arg1, int arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.Transition) self).state;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.androidx.constraintlayout.core.state.Transition) self).state;
                    o1 = ((api.java.util.HashMap) o2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.state.Transition$WidgetState.class);
                    ((api.androidx.constraintlayout.core.state.Transition$WidgetState) o1).interpolate(arg1, arg2, Float.intBitsToFloat(bits3), self);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.state.Transition) self).state;
        i0 = ((api.java.util.HashMap) o0).isEmpty();
        return i0;
    }

    /** setTransitionProperties(Landroidx/constraintlayout/core/motion/utils/TypedBundle;)V */
    public static void setTransitionProperties(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = 509;
        iA1 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) arg1).getInteger(i0);
        ((api.androidx.constraintlayout.core.state.Transition) self).pathMotionArc = iA1;
        return;
    }

    /** updateFrom(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;I)V */
    public static void updateFrom(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg1).getChildren();
                    i0 = ((api.java.util.ArrayList) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.ArrayList) arg1).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).stringId;
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.androidx.constraintlayout.core.state.Transition) self).getWidgetState(o3, o4, arg2);
                    ((api.androidx.constraintlayout.core.state.Transition$WidgetState) o3).update(o2, arg2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
