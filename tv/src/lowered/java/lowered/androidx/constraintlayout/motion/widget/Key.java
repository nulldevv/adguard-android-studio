package lowered.androidx.constraintlayout.motion.widget;

/** Key.java (androidx.constraintlayout.motion.widget.Key) */
public abstract class Key {
    public static final String ALPHA = "alpha";
    public static final String CURVEFIT = "curveFit";
    public static final String CUSTOM = "CUSTOM";
    public static final String ELEVATION = "elevation";
    public static final String MOTIONPROGRESS = "motionProgress";
    public static final String PIVOT_X = "transformPivotX";
    public static final String PIVOT_Y = "transformPivotY";
    public static final String PROGRESS = "progress";
    public static final String ROTATION = "rotation";
    public static final String ROTATION_X = "rotationX";
    public static final String ROTATION_Y = "rotationY";
    public static final String SCALE_X = "scaleX";
    public static final String SCALE_Y = "scaleY";
    public static final String TRANSITIONEASING = "transitionEasing";
    public static final String TRANSITION_PATH_ROTATE = "transitionPathRotate";
    public static final String TRANSLATION_X = "translationX";
    public static final String TRANSLATION_Y = "translationY";
    public static final String TRANSLATION_Z = "translationZ";
    public static int UNSET;
    public static final String VISIBILITY = "visibility";
    public static final String WAVE_OFFSET = "waveOffset";
    public static final String WAVE_PERIOD = "wavePeriod";
    public static final String WAVE_PHASE = "wavePhase";
    public static final String WAVE_VARIES_BY = "waveVariesBy";
    /** Ljava/util/HashMap; */
    public Object mCustomConstraints;
    public int mFramePosition;
    public int mTargetId;
    public String mTargetString;
    public int mType;

    /** addValues(Ljava/util/HashMap;)V */
    public abstract void addValues(Object arg1);

    /** clone()Landroidx/constraintlayout/motion/widget/Key; */
    public abstract Object $clone$();

    /** getAttributeNames(Ljava/util/HashSet;)V */
    public abstract void getAttributeNames(Object arg1);

    /** load(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public abstract void load(Object arg1, Object arg2);

    /** setValue(Ljava/lang/String;Ljava/lang/Object;)V */
    public abstract void setValue(String arg1, Object arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = api.androidx.constraintlayout.motion.widget.Key.UNSET;
        ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition = i0;
        ((api.androidx.constraintlayout.motion.widget.Key) self).mTargetId = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.Key) self).mTargetString = o0;
        return;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.Key) self).$clone();
        return o0;
    }

    /** copy(Landroidx/constraintlayout/motion/widget/Key;)Landroidx/constraintlayout/motion/widget/Key; */
    public static Object copy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.Key) arg1).mFramePosition;
        ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition = i0;
        i0 = ((api.androidx.constraintlayout.motion.widget.Key) arg1).mTargetId;
        ((api.androidx.constraintlayout.motion.widget.Key) self).mTargetId = i0;
        o0 = ((api.androidx.constraintlayout.motion.widget.Key) arg1).mTargetString;
        ((api.androidx.constraintlayout.motion.widget.Key) self).mTargetString = o0;
        i0 = ((api.androidx.constraintlayout.motion.widget.Key) arg1).mType;
        ((api.androidx.constraintlayout.motion.widget.Key) self).mType = i0;
        arg1 = ((api.androidx.constraintlayout.motion.widget.Key) arg1).mCustomConstraints;
        ((api.androidx.constraintlayout.motion.widget.Key) self).mCustomConstraints = arg1;
        return self;
    }

    /** getFramePosition()I */
    public static int getFramePosition(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition;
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
                    o0 = ((api.androidx.constraintlayout.motion.widget.Key) self).mTargetString;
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

    /** setFramePosition(I)V */
    public static void setFramePosition(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.Key) self).mFramePosition = arg1;
        return;
    }

    /** setInterpolation(Ljava/util/HashMap;)V */
    public static void setInterpolation(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setViewId(I)Landroidx/constraintlayout/motion/widget/Key; */
    public static Object setViewId(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.Key) self).mTargetId = arg1;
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
