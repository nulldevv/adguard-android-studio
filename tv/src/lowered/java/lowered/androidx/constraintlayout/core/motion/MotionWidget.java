package lowered.androidx.constraintlayout.core.motion;

/** MotionWidget.java (androidx.constraintlayout.core.motion.MotionWidget) */
public final class MotionWidget {
    public static final int FILL_PARENT = -1;
    public static final int GONE_UNSET = -2147483648;
    public static final int INTERNAL_MATCH_CONSTRAINT = -3;
    public static final int INTERNAL_MATCH_PARENT = -1;
    public static final int INTERNAL_WRAP_CONTENT = -2;
    public static final int INTERNAL_WRAP_CONTENT_CONSTRAINED = -4;
    public static final int INVISIBLE = 0;
    public static final int MATCH_CONSTRAINT = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    public static final int MATCH_PARENT = -1;
    public static final int PARENT_ID = 0;
    public static final int ROTATE_LEFT_OF_PORTRATE = 4;
    public static final int ROTATE_NONE = 0;
    public static final int ROTATE_PORTRATE_OF_LEFT = 2;
    public static final int ROTATE_PORTRATE_OF_RIGHT = 1;
    public static final int ROTATE_RIGHT_OF_PORTRATE = 3;
    public static final int UNSET = -1;
    public static final int VISIBILITY_MODE_IGNORE = 1;
    public static final int VISIBILITY_MODE_NORMAL = 0;
    public static final int VISIBLE = 4;
    public static final int WRAP_CONTENT = -2;
    public float mProgress;
    public float mTransitionPathRotate;
    /** Landroidx/constraintlayout/core/motion/MotionWidget$Motion; */
    public Object motion;
    /** Landroidx/constraintlayout/core/motion/MotionWidget$PropertySet; */
    public Object propertySet;
    /** Landroidx/constraintlayout/core/state/WidgetFrame; */
    public Object widgetFrame;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.constraintlayout.core.state.WidgetFrame.$allocate();
        ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).$init();
        ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame = o0;
        o0 = api.androidx.constraintlayout.core.motion.MotionWidget$Motion.$allocate();
        ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) o0).$init();
        ((api.androidx.constraintlayout.core.motion.MotionWidget) self).motion = o0;
        o0 = api.androidx.constraintlayout.core.motion.MotionWidget$PropertySet.$allocate();
        ((api.androidx.constraintlayout.core.motion.MotionWidget$PropertySet) o0).$init();
        ((api.androidx.constraintlayout.core.motion.MotionWidget) self).propertySet = o0;
        return;
    }

    /** <init>(Landroidx/constraintlayout/core/state/WidgetFrame;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.constraintlayout.core.state.WidgetFrame.$allocate();
        ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).$init();
        ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame = o0;
        o0 = api.androidx.constraintlayout.core.motion.MotionWidget$Motion.$allocate();
        ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) o0).$init();
        ((api.androidx.constraintlayout.core.motion.MotionWidget) self).motion = o0;
        o0 = api.androidx.constraintlayout.core.motion.MotionWidget$PropertySet.$allocate();
        ((api.androidx.constraintlayout.core.motion.MotionWidget$PropertySet) o0).$init();
        ((api.androidx.constraintlayout.core.motion.MotionWidget) self).propertySet = o0;
        ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame = arg1;
        return;
    }

    /** findViewById(I)Landroidx/constraintlayout/core/motion/MotionWidget; */
    public static Object findViewById(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return oA1;
    }

    /** getAlpha()F */
    public static float getAlpha(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).propertySet;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionWidget$PropertySet) o0).alpha);
        return Float.intBitsToFloat(i0);
    }

    /** getBottom()I */
    public static int getBottom(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).bottom;
        return i0;
    }

    /** getCustomAttribute(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/CustomVariable; */
    public static Object getCustomAttribute(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        arg1 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).getCustomAttribute(arg1);
        return arg1;
    }

    /** getCustomAttributeNames()Ljava/util/Set; */
    public static Object getCustomAttributeNames(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        o0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).getCustomAttributeNames();
        return o0;
    }

    /** getHeight()I */
    public static int getHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i1 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).bottom;
        i0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).top;
        i1 = i1 - i0;
        return i1;
    }

    /** getId(Ljava/lang/String;)I */
    public static int getId(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.constraintlayout.core.motion.utils.TypedValues$Attributes.getId(arg1);
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    iA1 = api.androidx.constraintlayout.core.motion.utils.TypedValues$Motion.getId(arg1);
                    return iA1;
            }
        }
    }

    /** getLeft()I */
    public static int getLeft(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).left;
        return i0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.java.lang.Object) self).$getClass();
        o0 = ((api.java.lang.Class) o0).getSimpleName();
        return o0;
    }

    /** getParent()Landroidx/constraintlayout/core/motion/MotionWidget; */
    public static Object getParent(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getPivotX()F */
    public static float getPivotX(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).pivotX);
        return Float.intBitsToFloat(i0);
    }

    /** getPivotY()F */
    public static float getPivotY(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).pivotY);
        return Float.intBitsToFloat(i0);
    }

    /** getRight()I */
    public static int getRight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).right;
        return i0;
    }

    /** getRotationX()F */
    public static float getRotationX(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).rotationX);
        return Float.intBitsToFloat(i0);
    }

    /** getRotationY()F */
    public static float getRotationY(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).rotationY);
        return Float.intBitsToFloat(i0);
    }

    /** getRotationZ()F */
    public static float getRotationZ(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).rotationZ);
        return Float.intBitsToFloat(i0);
    }

    /** getScaleX()F */
    public static float getScaleX(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).scaleX);
        return Float.intBitsToFloat(i0);
    }

    /** getScaleY()F */
    public static float getScaleY(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).scaleY);
        return Float.intBitsToFloat(i0);
    }

    /** getTop()I */
    public static int getTop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).top;
        return i0;
    }

    /** getTranslationX()F */
    public static float getTranslationX(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).translationX);
        return Float.intBitsToFloat(i0);
    }

    /** getTranslationY()F */
    public static float getTranslationY(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).translationY);
        return Float.intBitsToFloat(i0);
    }

    /** getTranslationZ()F */
    public static float getTranslationZ(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) o0).translationZ);
        return Float.intBitsToFloat(i0);
    }

    /** getValueAttributes(I)F */
    public static float getValueAttributes(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 303: block = 14; continue;
                        case 304: block = 13; continue;
                        case 305: block = 12; continue;
                        case 306: block = 11; continue;
                        case 307: block = 1; continue;
                        case 308: block = 10; continue;
                        case 309: block = 9; continue;
                        case 310: block = 8; continue;
                        case 311: block = 7; continue;
                        case 312: block = 6; continue;
                        case 313: block = 5; continue;
                        case 314: block = 4; continue;
                        case 315: block = 3; continue;
                        case 316: block = 2; continue;
                    }
                case 1:
                    arg1 = 0x7fc00000;
                    return Float.intBitsToFloat(arg1);
                case 2:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionWidget) self).mTransitionPathRotate);
                    return Float.intBitsToFloat(arg1);
                case 3:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionWidget) self).mProgress);
                    return Float.intBitsToFloat(arg1);
                case 4:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).pivotY);
                    return Float.intBitsToFloat(arg1);
                case 5:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).pivotX);
                    return Float.intBitsToFloat(arg1);
                case 6:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).scaleY);
                    return Float.intBitsToFloat(arg1);
                case 7:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).scaleX);
                    return Float.intBitsToFloat(arg1);
                case 8:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).rotationZ);
                    return Float.intBitsToFloat(arg1);
                case 9:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).rotationY);
                    return Float.intBitsToFloat(arg1);
                case 10:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).rotationX);
                    return Float.intBitsToFloat(arg1);
                case 11:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).translationZ);
                    return Float.intBitsToFloat(arg1);
                case 12:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).translationY);
                    return Float.intBitsToFloat(arg1);
                case 13:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).translationX);
                    return Float.intBitsToFloat(arg1);
                case 14:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).alpha);
                    return Float.intBitsToFloat(arg1);
            }
        }
    }

    /** getVisibility()I */
    public static int getVisibility(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).propertySet;
        i0 = ((api.androidx.constraintlayout.core.motion.MotionWidget$PropertySet) o0).visibility;
        return i0;
    }

    /** getWidgetFrame()Landroidx/constraintlayout/core/state/WidgetFrame; */
    public static Object getWidgetFrame(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        return o0;
    }

    /** getWidth()I */
    public static int getWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i1 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).right;
        i0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).left;
        i1 = i1 - i0;
        return i1;
    }

    /** getX()I */
    public static int getX(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).left;
        return i0;
    }

    /** getY()I */
    public static int getY(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i0 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).top;
        return i0;
    }

    /** layout(IIII)V */
    public static void layout(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.androidx.constraintlayout.core.motion.MotionWidget) self).setBounds(arg1, arg2, arg3, arg4);
        return;
    }

    /** setBounds(IIII)V */
    public static void setBounds(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.core.state.WidgetFrame.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).$init(o1);
                    ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).top = arg2;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).left = arg1;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).right = arg3;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).bottom = arg4;
                    return;
            }
        }
    }

    /** setCustomAttribute(Ljava/lang/String;IF)V */
    public static void setCustomAttribute(Object self, Object arg1, int arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).setCustomAttribute(arg1, arg2, Float.intBitsToFloat(bits3));
        return;
    }

    /** setCustomAttribute(Ljava/lang/String;II)V */
    public static void setCustomAttribute$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).setCustomAttribute(arg1, arg2, arg3);
        return;
    }

    /** setCustomAttribute(Ljava/lang/String;ILjava/lang/String;)V */
    public static void setCustomAttribute$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).setCustomAttribute(arg1, arg2, arg3);
        return;
    }

    /** setCustomAttribute(Ljava/lang/String;IZ)V */
    public static void setCustomAttribute$4(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).setCustomAttribute$2(arg1, arg2, arg3);
        return;
    }

    /** setPivotX(F)V */
    public static void setPivotX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).pivotX = Float.intBitsToFloat(bits1);
        return;
    }

    /** setPivotY(F)V */
    public static void setPivotY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).pivotY = Float.intBitsToFloat(bits1);
        return;
    }

    /** setRotationX(F)V */
    public static void setRotationX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).rotationX = Float.intBitsToFloat(bits1);
        return;
    }

    /** setRotationY(F)V */
    public static void setRotationY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).rotationY = Float.intBitsToFloat(bits1);
        return;
    }

    /** setRotationZ(F)V */
    public static void setRotationZ(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).rotationZ = Float.intBitsToFloat(bits1);
        return;
    }

    /** setScaleX(F)V */
    public static void setScaleX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).scaleX = Float.intBitsToFloat(bits1);
        return;
    }

    /** setScaleY(F)V */
    public static void setScaleY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).scaleY = Float.intBitsToFloat(bits1);
        return;
    }

    /** setTranslationX(F)V */
    public static void setTranslationX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).translationX = Float.intBitsToFloat(bits1);
        return;
    }

    /** setTranslationY(F)V */
    public static void setTranslationY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).translationY = Float.intBitsToFloat(bits1);
        return;
    }

    /** setTranslationZ(F)V */
    public static void setTranslationZ(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        ((api.androidx.constraintlayout.core.state.WidgetFrame) o0).translationZ = Float.intBitsToFloat(bits1);
        return;
    }

    /** setValue(IF)Z */
    public static int setValue(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).setValueAttributes(arg1, Float.intBitsToFloat(bits2));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).setValueMotion(arg1, Float.intBitsToFloat(bits2));
                    return arg1;
            }
        }
    }

    /** setValue(II)Z */
    public static int setValue$2(Object self, int arg1, int arg2) throws Throwable {
        arg2 = Float.floatToRawIntBits((float) arg2);
        arg1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).setValueAttributes(arg1, Float.intBitsToFloat(arg2));
        return arg1;
    }

    /** setValue(ILjava/lang/String;)Z */
    public static int setValue$3(Object self, int arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).setValueMotion(arg1, arg2);
        return arg1;
    }

    /** setValue(IZ)Z */
    public static int setValue$4(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return arg1;
    }

    /** setValueAttributes(IF)Z */
    public static int setValueAttributes(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 303: block = 14; continue;
                        case 304: block = 13; continue;
                        case 305: block = 12; continue;
                        case 306: block = 11; continue;
                        case 307: block = 1; continue;
                        case 308: block = 10; continue;
                        case 309: block = 9; continue;
                        case 310: block = 8; continue;
                        case 311: block = 7; continue;
                        case 312: block = 6; continue;
                        case 313: block = 5; continue;
                        case 314: block = 4; continue;
                        case 315: block = 3; continue;
                        case 316: block = 2; continue;
                    }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    ((api.androidx.constraintlayout.core.motion.MotionWidget) self).mTransitionPathRotate = Float.intBitsToFloat(bits2);
                    block = 15; continue;
                case 3:
                    ((api.androidx.constraintlayout.core.motion.MotionWidget) self).mProgress = Float.intBitsToFloat(bits2);
                    block = 15; continue;
                case 4:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).pivotY = Float.intBitsToFloat(bits2);
                    block = 15; continue;
                case 5:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).pivotX = Float.intBitsToFloat(bits2);
                    block = 15; continue;
                case 6:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).scaleY = Float.intBitsToFloat(bits2);
                    block = 15; continue;
                case 7:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).scaleX = Float.intBitsToFloat(bits2);
                    block = 15; continue;
                case 8:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).rotationZ = Float.intBitsToFloat(bits2);
                    block = 15; continue;
                case 9:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).rotationY = Float.intBitsToFloat(bits2);
                    block = 15; continue;
                case 10:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).rotationX = Float.intBitsToFloat(bits2);
                    block = 15; continue;
                case 11:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).translationZ = Float.intBitsToFloat(bits2);
                    block = 15; continue;
                case 12:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).translationY = Float.intBitsToFloat(bits2);
                    block = 15; continue;
                case 13:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).translationX = Float.intBitsToFloat(bits2);
                    block = 15; continue;
                case 14:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) oA1).alpha = Float.intBitsToFloat(bits2);
                case 15:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** setValueMotion(IF)Z */
    public static int setValueMotion(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 600: block = 4; continue;
                        case 601: block = 3; continue;
                        case 602: block = 2; continue;
                    }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).motion;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) oA1).mQuantizeMotionPhase = Float.intBitsToFloat(bits2);
                    block = 5; continue;
                case 3:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).motion;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) oA1).mPathRotate = Float.intBitsToFloat(bits2);
                    block = 5; continue;
                case 4:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).motion;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) oA1).mMotionStagger = Float.intBitsToFloat(bits2);
                case 5:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** setValueMotion(II)Z */
    public static int setValueMotion$2(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 605: block = 9; continue;
                        case 606: block = 8; continue;
                        case 607: block = 7; continue;
                        case 608: block = 6; continue;
                        case 609: block = 5; continue;
                        case 610: block = 4; continue;
                        case 611: block = 3; continue;
                        case 612: block = 2; continue;
                    }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).motion;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) oA1).mQuantizeInterpolatorID = arg2;
                    block = 10; continue;
                case 3:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).motion;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) oA1).mQuantizeInterpolatorType = arg2;
                    block = 10; continue;
                case 4:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).motion;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) oA1).mQuantizeMotionSteps = arg2;
                    block = 10; continue;
                case 5:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).motion;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) oA1).mPolarRelativeTo = arg2;
                    block = 10; continue;
                case 6:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).motion;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) oA1).mDrawPath = arg2;
                    block = 10; continue;
                case 7:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).motion;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) oA1).mPathMotionArc = arg2;
                    block = 10; continue;
                case 8:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).motion;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) oA1).mAnimateCircleAngleTo = arg2;
                    block = 10; continue;
                case 9:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).motion;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) oA1).mAnimateRelativeTo = arg2;
                case 10:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** setValueMotion(ILjava/lang/String;)Z */
    public static int setValueMotion$3(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 603;
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 604;
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 3:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).motion;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) oA1).mQuantizeInterpolatorString = arg2;
                    block = 5; continue;
                case 4:
                    oA1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).motion;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) oA1).mTransitionEasing = arg2;
                case 5:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** setVisibility(I)V */
    public static void setVisibility(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).propertySet;
        ((api.androidx.constraintlayout.core.motion.MotionWidget$PropertySet) o0).visibility = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i1 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o1).left;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o2 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i2 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).top;
        ((api.java.lang.StringBuilder) o0).append(i2);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o2 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i2 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o2).right;
        ((api.java.lang.StringBuilder) o0).append(i2);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) self).widgetFrame;
        i1 = ((api.androidx.constraintlayout.core.state.WidgetFrame) o1).bottom;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
