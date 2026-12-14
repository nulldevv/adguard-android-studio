package lowered.androidx.constraintlayout.core.motion;

/** androidx.constraintlayout.core.motion.MotionWidget$PropertySet */
public final class MotionWidget$PropertySet {
    public float alpha;
    public float mProgress;
    public int mVisibilityMode;
    public int visibility;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 4;
        ((api.androidx.constraintlayout.core.motion.MotionWidget$PropertySet) self).visibility = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.MotionWidget$PropertySet) self).mVisibilityMode = i0;
        i0 = 0x3f800000;
        ((api.androidx.constraintlayout.core.motion.MotionWidget$PropertySet) self).alpha = Float.intBitsToFloat(i0);
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.motion.MotionWidget$PropertySet) self).mProgress = Float.intBitsToFloat(i0);
        return;
    }
}
