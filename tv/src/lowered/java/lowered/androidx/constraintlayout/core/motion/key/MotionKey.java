package lowered.androidx.constraintlayout.core.motion.key;

/** MotionKey.java (androidx.constraintlayout.core.motion.key.MotionKey) */
public abstract class MotionKey {
    public static final String ALPHA = "alpha";
    public static final String CUSTOM = "CUSTOM";
    public static final String ELEVATION = "elevation";
    public static final String ROTATION = "rotationZ";
    public static final String ROTATION_X = "rotationX";
    public static final String SCALE_X = "scaleX";
    public static final String SCALE_Y = "scaleY";
    public static final String TRANSITION_PATH_ROTATE = "transitionPathRotate";
    public static final String TRANSLATION_X = "translationX";
    public static final String TRANSLATION_Y = "translationY";
    public static int UNSET;
    public static final String VISIBILITY = "visibility";
    /** Ljava/util/HashMap; */
    public Object mCustom;
    public int mFramePosition;
    public int mTargetId;
    public String mTargetString;
    public int mType;

    /** addValues(Ljava/util/HashMap;)V */
    public abstract void addValues(Object arg1);

    /** clone()Landroidx/constraintlayout/core/motion/key/MotionKey; */
    public abstract Object $clone$();

    /** getAttributeNames(Ljava/util/HashSet;)V */
    public abstract void getAttributeNames(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = api.androidx.constraintlayout.core.motion.key.MotionKey.UNSET;
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition = i0;
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mTargetId = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mTargetString = o0;
        return;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).$clone();
        return o0;
    }

    /** copy(Landroidx/constraintlayout/core/motion/key/MotionKey;)Landroidx/constraintlayout/core/motion/key/MotionKey; */
    public static Object copy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) arg1).mFramePosition;
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition = i0;
        i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) arg1).mTargetId;
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mTargetId = i0;
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) arg1).mTargetString;
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mTargetString = o0;
        iA1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) arg1).mType;
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mType = iA1;
        return self;
    }

    /** getFramePosition()I */
    public static int getFramePosition(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition;
        return i0;
    }

    /** matches(Ljava/lang/String;)Z */
    public static int matches(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mTargetString;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = ((api.java.lang.String) arg1).matches(o0);
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** setCustomAttribute(Ljava/lang/String;IF)V */
    public static void setCustomAttribute(Object self, Object arg1, int arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mCustom;
        o1 = api.androidx.constraintlayout.core.motion.CustomVariable.$allocate();
        ((api.androidx.constraintlayout.core.motion.CustomVariable) o1).$init(arg1, arg2, Float.intBitsToFloat(bits3));
        ((api.java.util.HashMap) o0).put(arg1, o1);
        return;
    }

    /** setCustomAttribute(Ljava/lang/String;II)V */
    public static void setCustomAttribute$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mCustom;
        o1 = api.androidx.constraintlayout.core.motion.CustomVariable.$allocate();
        ((api.androidx.constraintlayout.core.motion.CustomVariable) o1).$init(arg1, arg2, arg3);
        ((api.java.util.HashMap) o0).put(arg1, o1);
        return;
    }

    /** setCustomAttribute(Ljava/lang/String;ILjava/lang/String;)V */
    public static void setCustomAttribute$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mCustom;
        o1 = api.androidx.constraintlayout.core.motion.CustomVariable.$allocate();
        ((api.androidx.constraintlayout.core.motion.CustomVariable) o1).$init(arg1, arg2, arg3);
        ((api.java.util.HashMap) o0).put(arg1, o1);
        return;
    }

    /** setCustomAttribute(Ljava/lang/String;IZ)V */
    public static void setCustomAttribute$4(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mCustom;
        o1 = api.androidx.constraintlayout.core.motion.CustomVariable.$allocate();
        ((api.androidx.constraintlayout.core.motion.CustomVariable) o1).$init$2(arg1, arg2, arg3);
        ((api.java.util.HashMap) o0).put(arg1, o1);
        return;
    }

    /** setFramePosition(I)V */
    public static void setFramePosition(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition = arg1;
        return;
    }

    /** setInterpolation(Ljava/util/HashMap;)V */
    public static void setInterpolation(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setValue(IF)Z */
    public static int setValue(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return arg1;
    }

    /** setValue(II)Z */
    public static int setValue$2(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 100;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mFramePosition = arg2;
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** setValue(ILjava/lang/String;)Z */
    public static int setValue$3(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 101;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mTargetString = arg2;
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** setValue(IZ)Z */
    public static int setValue$4(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return arg1;
    }

    /** setViewId(I)Landroidx/constraintlayout/core/motion/key/MotionKey; */
    public static Object setViewId(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.motion.key.MotionKey) self).mTargetId = arg1;
        return self;
    }

    /** toBoolean(Ljava/lang/Object;)Z */
    public static int toBoolean(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    block = 3; continue;
                case 2:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    iA1 = api.java.lang.Boolean.parseBoolean(arg1);
                case 3:
                    return iA1;
            }
        }
    }

    /** toFloat(Ljava/lang/Object;)F */
    public static float toFloat(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.Float ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    block = 3; continue;
                case 2:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    iA1 = Float.floatToRawIntBits(api.java.lang.Float.parseFloat(arg1));
                case 3:
                    return Float.intBitsToFloat(iA1);
            }
        }
    }

    /** toInt(Ljava/lang/Object;)I */
    public static int toInt(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    block = 3; continue;
                case 2:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    iA1 = api.java.lang.Integer.parseInt(arg1);
                case 3:
                    return iA1;
            }
        }
    }
}
