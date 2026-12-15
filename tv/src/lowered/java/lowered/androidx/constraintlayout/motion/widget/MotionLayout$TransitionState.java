package lowered.androidx.constraintlayout.motion.widget;

/** MotionLayout.java (androidx.constraintlayout.motion.widget.MotionLayout$TransitionState) */
public final class MotionLayout$TransitionState {
    /** [Landroidx/constraintlayout/motion/widget/MotionLayout$TransitionState; */
    public static Object[] $VALUES;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout$TransitionState; */
    public static Object FINISHED;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout$TransitionState; */
    public static Object MOVING;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout$TransitionState; */
    public static Object SETUP;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout$TransitionState; */
    public static Object UNDEFINED;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.$allocate();
        o1 = "UNDEFINED";
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState) o0).$init(o1, i2);
        api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.UNDEFINED = o0;
        o1 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.$allocate();
        o2 = "SETUP";
        i3 = 1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState) o1).$init(o2, i3);
        api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.SETUP = o1;
        o2 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.$allocate();
        o3 = "MOVING";
        i4 = 2;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState) o2).$init(o3, i4);
        api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.MOVING = o2;
        o3 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.$allocate();
        o4 = "FINISHED";
        i5 = 3;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState) o3).$init(o4, i5);
        api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.FINISHED = o3;
        o0 = new api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState[] {(api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState) o0, (api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState) o1, (api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState) o2, (api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState) o3};
        api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Landroidx/constraintlayout/motion/widget/MotionLayout$TransitionState; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.class);
        return arg1;
    }

    /** values()[Landroidx/constraintlayout/motion/widget/MotionLayout$TransitionState; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.$VALUES;
        o0 = ((api.arrays.api_androidx_constraintlayout_motion_widget_MotionLayout$TransitionState$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState[].class);
        return o0;
    }
}
