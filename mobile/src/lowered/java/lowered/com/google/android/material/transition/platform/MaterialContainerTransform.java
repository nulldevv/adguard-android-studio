package lowered.com.google.android.material.transition.platform;

/** MaterialContainerTransform.java (com.google.android.material.transition.platform.MaterialContainerTransform) */
public final class MaterialContainerTransform {
    /** Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholdsGroup; */
    public static Object DEFAULT_ENTER_THRESHOLDS;
    /** Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholdsGroup; */
    public static Object DEFAULT_ENTER_THRESHOLDS_ARC;
    /** Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholdsGroup; */
    public static Object DEFAULT_RETURN_THRESHOLDS;
    /** Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholdsGroup; */
    public static Object DEFAULT_RETURN_THRESHOLDS_ARC;
    public static final float ELEVATION_NOT_SET = -0x1.0000000000000p+0f;
    public static final int FADE_MODE_CROSS = 2;
    public static final int FADE_MODE_IN = 0;
    public static final int FADE_MODE_OUT = 1;
    public static final int FADE_MODE_THROUGH = 3;
    public static final int FIT_MODE_AUTO = 0;
    public static final int FIT_MODE_HEIGHT = 2;
    public static final int FIT_MODE_WIDTH = 1;
    public static final String PROP_BOUNDS = "materialContainerTransition:bounds";
    public static final String PROP_SHAPE_APPEARANCE = "materialContainerTransition:shapeAppearance";
    public static final String TAG = "MaterialContainerTransform";
    public static final int TRANSITION_DIRECTION_AUTO = 0;
    public static final int TRANSITION_DIRECTION_ENTER = 1;
    public static final int TRANSITION_DIRECTION_RETURN = 2;
    /** [Ljava/lang/String; */
    public static String[] TRANSITION_PROPS;
    public boolean appliedThemeValues;
    public int containerColor;
    public boolean drawDebugEnabled;
    public int drawingViewId;
    public boolean elevationShadowEnabled;
    public int endContainerColor;
    public float endElevation;
    /** Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public Object endShapeAppearanceModel;
    /** Landroid/view/View; */
    public Object endView;
    public int endViewId;
    public int fadeMode;
    /** Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholds; */
    public Object fadeProgressThresholds;
    public int fitMode;
    public boolean holdAtEndEnabled;
    public boolean pathMotionCustom;
    /** Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholds; */
    public Object scaleMaskProgressThresholds;
    /** Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholds; */
    public Object scaleProgressThresholds;
    public int scrimColor;
    /** Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholds; */
    public Object shapeMaskProgressThresholds;
    public int startContainerColor;
    public float startElevation;
    /** Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public Object startShapeAppearanceModel;
    /** Landroid/view/View; */
    public Object startView;
    public int startViewId;
    public int transitionDirection;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i14 = 0, i20 = 0;
        o0 = "materialContainerTransition:bounds";
        o1 = "materialContainerTransition:shapeAppearance";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        api.com.google.android.material.transition.platform.MaterialContainerTransform.TRANSITION_PROPS = o0;
        o0 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup.$allocate();
        o2 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.$allocate();
        i1 = 0x3e800000;
        i7 = 0;
        o7 = null;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds) o2).$init(Float.intBitsToFloat(i7), Float.intBitsToFloat(i1));
        o3 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.$allocate();
        i8 = 0x3f800000;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds) o3).$init(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
        o4 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.$allocate();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds) o4).$init(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
        o5 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.$allocate();
        i1 = 0x3f400000;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds) o5).$init(Float.intBitsToFloat(i7), Float.intBitsToFloat(i1));
        i6 = 0;
        o6 = null;
        o1 = o0;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup) o1).$init(o2, o3, o4, o5, o6);
        api.com.google.android.material.transition.platform.MaterialContainerTransform.DEFAULT_ENTER_THRESHOLDS = o0;
        o0 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup.$allocate();
        o10 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.$allocate();
        i1 = 0x3f19999a;
        i2 = 0x3f666666;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds) o10).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
        o11 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.$allocate();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds) o11).$init(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
        o12 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.$allocate();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds) o12).$init(Float.intBitsToFloat(i7), Float.intBitsToFloat(i2));
        o13 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.$allocate();
        i3 = 0x3e99999a;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds) o13).$init(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2));
        i14 = 0;
        o14 = null;
        o9 = o0;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup) o9).$init(o10, o11, o12, o13, o14);
        api.com.google.android.material.transition.platform.MaterialContainerTransform.DEFAULT_RETURN_THRESHOLDS = o0;
        o0 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup.$allocate();
        o3 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.$allocate();
        i4 = 0x3ecccccd;
        i5 = 0x3dcccccd;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds) o3).$init(Float.intBitsToFloat(i5), Float.intBitsToFloat(i4));
        o4 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.$allocate();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds) o4).$init(Float.intBitsToFloat(i5), Float.intBitsToFloat(i8));
        o6 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.$allocate();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds) o6).$init(Float.intBitsToFloat(i5), Float.intBitsToFloat(i8));
        o8 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.$allocate();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds) o8).$init(Float.intBitsToFloat(i5), Float.intBitsToFloat(i2));
        i20 = 0;
        o20 = null;
        o15 = o0;
        o16 = o3;
        o17 = o4;
        o18 = o6;
        o19 = o8;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup) o15).$init(o16, o17, o18, o19, o20);
        api.com.google.android.material.transition.platform.MaterialContainerTransform.DEFAULT_ENTER_THRESHOLDS_ARC = o0;
        o0 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup.$allocate();
        o10 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.$allocate();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds) o10).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
        o11 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.$allocate();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds) o11).$init(Float.intBitsToFloat(i7), Float.intBitsToFloat(i2));
        o12 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.$allocate();
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds) o12).$init(Float.intBitsToFloat(i7), Float.intBitsToFloat(i2));
        o13 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.$allocate();
        i1 = 0x3e4ccccd;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds) o13).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
        o9 = o0;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup) o9).$init(o10, o11, o12, o13, o14);
        api.com.google.android.material.transition.platform.MaterialContainerTransform.DEFAULT_RETURN_THRESHOLDS_ARC = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.android.transition.Transition) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).drawDebugEnabled = i0;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).holdAtEndEnabled = i0;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).pathMotionCustom = i0;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).appliedThemeValues = i0;
        i1 = 0x1020002;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).drawingViewId = i1;
        i1 = -1;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startViewId = i1;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endViewId = i1;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).containerColor = i0;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startContainerColor = i0;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endContainerColor = i0;
        i1 = 0x52000000;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).scrimColor = i1;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).transitionDirection = i0;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).fadeMode = i0;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).fitMode = i0;
        i0 = 1;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).elevationShadowEnabled = i0;
        i0 = -1082130432;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startElevation = Float.intBitsToFloat(i0);
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endElevation = Float.intBitsToFloat(i0);
        return;
    }

    /** <init>(Landroid/content/Context;Z)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.android.transition.Transition) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).drawDebugEnabled = i0;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).holdAtEndEnabled = i0;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).pathMotionCustom = i0;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).appliedThemeValues = i0;
        i1 = 0x1020002;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).drawingViewId = i1;
        i1 = -1;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startViewId = i1;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endViewId = i1;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).containerColor = i0;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startContainerColor = i0;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endContainerColor = i0;
        i1 = 0x52000000;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).scrimColor = i1;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).transitionDirection = i0;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).fadeMode = i0;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).fitMode = i0;
        i0 = 1;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).elevationShadowEnabled = i0;
        i1 = -1082130432;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startElevation = Float.intBitsToFloat(i1);
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endElevation = Float.intBitsToFloat(i1);
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).maybeApplyThemeValues(arg1, arg2);
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).appliedThemeValues = i0;
        return;
    }

    /** access$300(Lcom/google/android/material/transition/platform/MaterialContainerTransform;)Z */
    public static int access$300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) arg1).holdAtEndEnabled;
        return iA0;
    }

    /** buildThresholdsGroup(Z)Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholdsGroup; */
    public static Object buildThresholdsGroup(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.transition.Transition) self).getPathMotion();
                    i1 = (o0 instanceof api.android.transition.ArcMotion ? 1 : 0);
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    i0 = (o0 instanceof api.com.google.android.material.transition.platform.MaterialArcMotion ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.com.google.android.material.transition.platform.MaterialContainerTransform.DEFAULT_ENTER_THRESHOLDS;
                    o1 = api.com.google.android.material.transition.platform.MaterialContainerTransform.DEFAULT_RETURN_THRESHOLDS;
                    oA1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).getThresholdsOrDefault(arg1, o0, o1);
                    return oA1;
                case 4:
                    o0 = api.com.google.android.material.transition.platform.MaterialContainerTransform.DEFAULT_ENTER_THRESHOLDS_ARC;
                    o1 = api.com.google.android.material.transition.platform.MaterialContainerTransform.DEFAULT_RETURN_THRESHOLDS_ARC;
                    oA1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).getThresholdsOrDefault(arg1, o0, o1);
                    return oA1;
            }
        }
    }

    /** calculateDrawableBounds(Landroid/view/View;Landroid/view/View;FF)Landroid/graphics/RectF; */
    public static Object calculateDrawableBounds(Object arg1, Object arg2, float arg3, float arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        Object oA3 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.google.android.material.transition.platform.TransitionUtils.getLocationOnScreen(arg2);
                    ((api.android.graphics.RectF) arg1).offset(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
                    return arg1;
                case 2:
                    arg2 = api.android.graphics.RectF.$allocate();
                    bits2 = ((api.android.view.View) arg1).getWidth();
                    bits2 = Float.floatToRawIntBits((float) bits2);
                    iA0 = ((api.android.view.View) arg1).getHeight();
                    iA0 = Float.floatToRawIntBits((float) iA0);
                    bits3 = 0;
                    oA3 = null;
                    ((api.android.graphics.RectF) arg2).$init(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits2), Float.intBitsToFloat(iA0));
                    return arg2;
            }
        }
    }

    /** captureShapeAppearance(Landroid/view/View;Landroid/graphics/RectF;Lcom/google/android/material/shape/ShapeAppearanceModel;)Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object captureShapeAppearance(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.com.google.android.material.transition.platform.MaterialContainerTransform.getShapeAppearance(arg1, arg3);
        arg1 = api.com.google.android.material.transition.platform.TransitionUtils.convertToRelativeCornerSizes(arg1, arg2);
        return arg1;
    }

    /** captureValues(Landroid/transition/TransitionValues;Landroid/view/View;ILcom/google/android/material/shape/ShapeAppearanceModel;)V */
    public static void captureValues(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg3 == i0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.android.transition.TransitionValues) arg1).view;
                    arg2 = api.com.google.android.material.transition.platform.TransitionUtils.findDescendantOrAncestorById(arg2, arg3);
                    ((api.android.transition.TransitionValues) arg1).view = arg2;
                    block = 6; continue;
                case 2:
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    ((api.android.transition.TransitionValues) arg1).view = arg2;
                    block = 6; continue;
                case 4:
                    arg2 = ((api.android.transition.TransitionValues) arg1).view;
                    arg3 = api.com.google.android.material.R$id.mtrl_motion_snapshot_view;
                    arg2 = ((api.android.view.View) arg2).getTag(arg3);
                    iA1 = (arg2 instanceof api.android.view.View ? 1 : 0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg2 = ((api.android.transition.TransitionValues) arg1).view;
                    arg3 = api.com.google.android.material.R$id.mtrl_motion_snapshot_view;
                    arg2 = ((api.android.view.View) arg2).getTag(arg3);
                    arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
                    oA2 = ((api.android.transition.TransitionValues) arg1).view;
                    i0 = api.com.google.android.material.R$id.mtrl_motion_snapshot_view;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) oA2).setTag(i0, o1);
                    ((api.android.transition.TransitionValues) arg1).view = arg2;
                case 6:
                    arg2 = ((api.android.transition.TransitionValues) arg1).view;
                    arg3 = api.androidx.core.view.ViewCompat.isLaidOut(arg2);
                    if (arg3 != 0) { block = 9; continue; }
                case 7:
                    arg3 = ((api.android.view.View) arg2).getWidth();
                    if (arg3 != 0) { block = 9; continue; }
                case 8:
                    arg3 = ((api.android.view.View) arg2).getHeight();
                    if (arg3 == 0) { block = 13; continue; }
                case 9:
                    oA2 = ((api.android.view.View) arg2).getParent();
                    if (oA2 != null) { block = 11; continue; }
                case 10:
                    oA2 = api.com.google.android.material.transition.platform.TransitionUtils.getRelativeBounds(arg2);
                    block = 12; continue;
                case 11:
                    oA2 = api.com.google.android.material.transition.platform.TransitionUtils.getLocationOnScreen(arg2);
                case 12:
                    o0 = ((api.android.transition.TransitionValues) arg1).values;
                    o1 = "materialContainerTransition:bounds";
                    ((api.java.util.Map) o0).put(o1, oA2);
                    arg1 = ((api.android.transition.TransitionValues) arg1).values;
                    o0 = "materialContainerTransition:shapeAppearance";
                    arg2 = api.com.google.android.material.transition.platform.MaterialContainerTransform.captureShapeAppearance(arg2, oA2, arg4);
                    ((api.java.util.Map) arg1).put(o0, arg2);
                case 13:
                    return;
            }
        }
    }

    /** getElevationOrDefault(FLandroid/view/View;)F */
    public static float getElevationOrDefault(float arg1, Object arg2) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1082130432;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits0), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    bits0 = Float.floatToRawIntBits(api.androidx.core.view.ViewCompat.getElevation(arg2));
                case 3:
                    return Float.intBitsToFloat(bits0);
            }
        }
    }

    /** getShapeAppearance(Landroid/view/View;Lcom/google/android/material/shape/ShapeAppearanceModel;)Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object getShapeAppearance(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    iA1 = api.com.google.android.material.R$id.mtrl_motion_snapshot_view;
                    arg2 = ((api.android.view.View) arg1).getTag(iA1);
                    iA1 = (arg2 instanceof api.com.google.android.material.shape.ShapeAppearanceModel ? 1 : 0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = api.com.google.android.material.R$id.mtrl_motion_snapshot_view;
                    arg1 = ((api.android.view.View) arg1).getTag(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.shape.ShapeAppearanceModel.class);
                    return arg1;
                case 4:
                    arg2 = ((api.android.view.View) arg1).getContext();
                    i0 = api.com.google.android.material.transition.platform.MaterialContainerTransform.getTransitionShapeAppearanceResId(arg2);
                    i1 = -1;
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    arg1 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(arg2, i0, iA0);
                    arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg1).build();
                    return arg1;
                case 6:
                    iA1 = (arg1 instanceof api.com.google.android.material.shape.Shapeable ? 1 : 0);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.shape.Shapeable.class);
                    arg1 = ((api.com.google.android.material.shape.Shapeable) arg1).getShapeAppearanceModel();
                    return arg1;
                case 8:
                    arg1 = api.com.google.android.material.shape.ShapeAppearanceModel.builder();
                    arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg1).build();
                    return arg1;
            }
        }
    }

    /** getThresholdsOrDefault(ZLcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholdsGroup;Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholdsGroup;)Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholdsGroup; */
    public static Object getThresholdsOrDefault(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = arg3;
                case 3:
                    oA1 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup.$allocate();
                    arg3 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).fadeProgressThresholds;
                    o0 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup.access$400(arg2);
                    arg3 = api.com.google.android.material.transition.platform.TransitionUtils.defaultIfNull(arg3, o0);
                    o1 = arg3;
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.class);
                    arg3 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).scaleProgressThresholds;
                    o0 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup.access$500(arg2);
                    arg3 = api.com.google.android.material.transition.platform.TransitionUtils.defaultIfNull(arg3, o0);
                    o2 = arg3;
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.class);
                    arg3 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).scaleMaskProgressThresholds;
                    o0 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup.access$600(arg2);
                    arg3 = api.com.google.android.material.transition.platform.TransitionUtils.defaultIfNull(arg3, o0);
                    o3 = arg3;
                    o3 = bridge.Runtime.cast(o3, api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.class);
                    arg3 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).shapeMaskProgressThresholds;
                    arg2 = api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup.access$700(arg2);
                    arg2 = api.com.google.android.material.transition.platform.TransitionUtils.defaultIfNull(arg3, arg2);
                    o4 = arg2;
                    o4 = bridge.Runtime.cast(o4, api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholds.class);
                    i5 = 0;
                    o5 = null;
                    o0 = oA1;
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$ProgressThresholdsGroup) o0).$init(o1, o2, o3, o4, o5);
                    return oA1;
            }
        }
    }

    /** getTransitionShapeAppearanceResId(Landroid/content/Context;)I */
    public static int getTransitionShapeAppearanceResId(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = api.com.google.android.material.R$attr.transitionShapeAppearance;
        o0 = new int[] {i0};
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(o0);
        i0 = 0;
        o0 = null;
        i1 = -1;
        i0 = ((api.android.content.res.TypedArray) arg1).getResourceId(i0, i1);
        ((api.android.content.res.TypedArray) arg1).recycle();
        return i0;
    }

    /** isEntering(Landroid/graphics/RectF;Landroid/graphics/RectF;)Z */
    public static int isEntering(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).transitionDirection;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    if (i0 == i2) { block = 5; continue; }
                case 2:
                    iA1 = 2;
                    if (i0 != iA1) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Invalid transition direction: ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    i0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).transitionDirection;
                    ((api.java.lang.StringBuilder) arg2).append(i0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    return i2;
                case 6:
                    iA2 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.TransitionUtils.calculateArea(arg2));
                    iA1 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.TransitionUtils.calculateArea(arg1));
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA2), Float.intBitsToFloat(iA1));
                    if (iA1 <= 0) { block = 8; continue; }
                case 7:
                    i1 = i2;
                case 8:
                    return i1;
            }
        }
    }

    /** maybeApplyThemeValues(Landroid/content/Context;Z)V */
    public static void maybeApplyThemeValues(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.R$attr.motionEasingEmphasizedInterpolator;
                    o1 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
                    api.com.google.android.material.transition.platform.TransitionUtils.maybeApplyThemeInterpolator(self, arg1, i0, o1);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.com.google.android.material.R$attr.motionDurationLong2;
                    block = 3; continue;
                case 2:
                    arg2 = api.com.google.android.material.R$attr.motionDurationMedium4;
                case 3:
                    api.com.google.android.material.transition.platform.TransitionUtils.maybeApplyThemeDuration(self, arg1, arg2);
                    arg2 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).pathMotionCustom;
                    if (arg2 != 0) { block = 5; continue; }
                case 4:
                    arg2 = api.com.google.android.material.R$attr.motionPath;
                    api.com.google.android.material.transition.platform.TransitionUtils.maybeApplyThemePath(self, arg1, arg2);
                case 5:
                    return;
            }
        }
    }

    /** captureEndValues(Landroid/transition/TransitionValues;)V */
    public static void captureEndValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endView;
        i1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endViewId;
        o2 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endShapeAppearanceModel;
        api.com.google.android.material.transition.platform.MaterialContainerTransform.captureValues(arg1, o0, i1, o2);
        return;
    }

    /** captureStartValues(Landroid/transition/TransitionValues;)V */
    public static void captureStartValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startView;
        i1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startViewId;
        o2 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startShapeAppearanceModel;
        api.com.google.android.material.transition.platform.MaterialContainerTransform.captureValues(arg1, o0, i1, o2);
        return;
    }

    /** createAnimator(Landroid/view/ViewGroup;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator; */
    public static Object createAnimator(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null, o15 = null, o23 = null, o24 = null, o25 = null, o27 = null, o28 = null;
        int i1 = 0, i2 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0, i12 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i26 = 0, i27 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o0 = arg2;
                    o1 = arg3;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 20; continue; }
                case 1:
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 20; continue;
                case 3:
                    o3 = ((api.android.transition.TransitionValues) o0).values;
                    o4 = "materialContainerTransition:bounds";
                    o3 = ((api.java.util.Map) o3).get(o4);
                    o10 = o3;
                    o10 = bridge.Runtime.cast(o10, api.android.graphics.RectF.class);
                    o3 = ((api.android.transition.TransitionValues) o0).values;
                    o5 = "materialContainerTransition:shapeAppearance";
                    o3 = ((api.java.util.Map) o3).get(o5);
                    o11 = o3;
                    o11 = bridge.Runtime.cast(o11, api.com.google.android.material.shape.ShapeAppearanceModel.class);
                    if (o10 == null) { block = 19; continue; }
                case 4:
                    if (o11 != null) { block = 6; continue; }
                case 5:
                    block = 19; continue;
                case 6:
                    o3 = ((api.android.transition.TransitionValues) o1).values;
                    o3 = ((api.java.util.Map) o3).get(o4);
                    o14 = o3;
                    o14 = bridge.Runtime.cast(o14, api.android.graphics.RectF.class);
                    o3 = ((api.android.transition.TransitionValues) o1).values;
                    o3 = ((api.java.util.Map) o3).get(o5);
                    o15 = o3;
                    o15 = bridge.Runtime.cast(o15, api.com.google.android.material.shape.ShapeAppearanceModel.class);
                    if (o14 == null) { block = 18; continue; }
                case 7:
                    if (o15 != null) { block = 9; continue; }
                case 8:
                    block = 18; continue;
                case 9:
                    o4 = ((api.android.transition.TransitionValues) o0).view;
                    o5 = ((api.android.transition.TransitionValues) o1).view;
                    o0 = ((api.android.view.View) o5).getParent();
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o0 = o5;
                    block = 12; continue;
                case 11:
                    o0 = o4;
                case 12:
                    i1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) o6).drawingViewId;
                    i3 = ((api.android.view.View) o0).getId();
                    if (i1 != i3) { block = 14; continue; }
                case 13:
                    o1 = ((api.android.view.View) o0).getParent();
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    o2 = o1;
                    o1 = o0;
                    block = 15; continue;
                case 14:
                    i1 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) o6).drawingViewId;
                    o1 = api.com.google.android.material.transition.platform.TransitionUtils.findAncestorById(o0, i1);
                    o28 = o2;
                    o2 = o1;
                    o1 = o28;
                case 15:
                    o3 = api.com.google.android.material.transition.platform.TransitionUtils.getLocationOnScreen(o2);
                    i7 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).left);
                    i7 = Float.floatToRawIntBits(-Float.intBitsToFloat(i7));
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).top);
                    i3 = Float.floatToRawIntBits(-Float.intBitsToFloat(i3));
                    o1 = api.com.google.android.material.transition.platform.MaterialContainerTransform.calculateDrawableBounds(o2, o1, Float.intBitsToFloat(i7), Float.intBitsToFloat(i3));
                    ((api.android.graphics.RectF) o10).offset(Float.intBitsToFloat(i7), Float.intBitsToFloat(i3));
                    ((api.android.graphics.RectF) o14).offset(Float.intBitsToFloat(i7), Float.intBitsToFloat(i3));
                    i3 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) o6).isEntering(o10, o14);
                    i7 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) o6).appliedThemeValues;
                    if (i7 != 0) { block = 17; continue; }
                case 16:
                    o0 = ((api.android.view.View) o0).getContext();
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform) o6).maybeApplyThemeValues(o0, i3);
                case 17:
                    o0 = api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable.$allocate();
                    o7 = o0;
                    o8 = ((api.android.transition.Transition) self).getPathMotion();
                    i9 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.MaterialContainerTransform) o6).startElevation);
                    i12 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.MaterialContainerTransform.getElevationOrDefault(Float.intBitsToFloat(i9), o4));
                    i9 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.MaterialContainerTransform) o6).endElevation);
                    i16 = Float.floatToRawIntBits(api.com.google.android.material.transition.platform.MaterialContainerTransform.getElevationOrDefault(Float.intBitsToFloat(i9), o5));
                    i9 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) o6).containerColor;
                    i17 = i9;
                    i9 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) o6).startContainerColor;
                    i18 = i9;
                    i9 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) o6).endContainerColor;
                    i19 = i9;
                    i9 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) o6).scrimColor;
                    i20 = i9;
                    i9 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) o6).elevationShadowEnabled;
                    i22 = i9;
                    i9 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) o6).fadeMode;
                    o23 = api.com.google.android.material.transition.platform.FadeModeEvaluators.get(i9, i3);
                    i9 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) o6).fitMode;
                    o24 = api.com.google.android.material.transition.platform.FitModeEvaluators.get(i9, i3, o10, o14);
                    o25 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) o6).buildThresholdsGroup(i3);
                    i9 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) o6).drawDebugEnabled;
                    i26 = i9;
                    i27 = 0;
                    o27 = null;
                    o9 = o4;
                    o13 = o5;
                    i21 = i3;
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$TransitionDrawable) o7).$init(o8, o9, o10, o11, Float.intBitsToFloat(i12), o13, o14, o15, Float.intBitsToFloat(i16), i17, i18, i19, i20, i21, i22, o23, o24, o25, i26, o27);
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).left);
                    i3 = api.java.lang.Math.round(Float.intBitsToFloat(i3));
                    i7 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).top);
                    i7 = api.java.lang.Math.round(Float.intBitsToFloat(i7));
                    i8 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).right);
                    i8 = api.java.lang.Math.round(Float.intBitsToFloat(i8));
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).bottom);
                    i1 = api.java.lang.Math.round(Float.intBitsToFloat(i1));
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(i3, i7, i8, i1);
                    i1 = 2;
                    o1 = new float[i1];
                    ((float[]) o1)[0] = Float.intBitsToFloat(0);
                    ((float[]) o1)[1] = Float.intBitsToFloat(1065353216);
                    o7 = api.android.animation.ValueAnimator.ofFloat(o1);
                    o1 = api.com.google.android.material.transition.platform.MaterialContainerTransform$1.$allocate();
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$1) o1).$init(o6, o0);
                    ((api.android.animation.ValueAnimator) o7).addUpdateListener(o1);
                    o8 = api.com.google.android.material.transition.platform.MaterialContainerTransform$2.$allocate();
                    o3 = o0;
                    o0 = o8;
                    o1 = self;
                    ((api.com.google.android.material.transition.platform.MaterialContainerTransform$2) o0).$init(o1, o2, o3, o4, o5);
                    ((api.android.transition.Transition) o6).addListener(o8);
                    return o7;
                case 18:
                    o0 = api.com.google.android.material.transition.platform.MaterialContainerTransform.TAG;
                    o1 = "Skipping due to null end bounds. Ensure end view is laid out and measured.";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o1);
                    return o2;
                case 19:
                    o0 = api.com.google.android.material.transition.platform.MaterialContainerTransform.TAG;
                    o1 = "Skipping due to null start bounds. Ensure start view is laid out and measured.";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o1);
                case 20:
                    return o2;
            }
        }
    }

    /** getContainerColor()I */
    public static int getContainerColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).containerColor;
        return i0;
    }

    /** getDrawingViewId()I */
    public static int getDrawingViewId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).drawingViewId;
        return i0;
    }

    /** getEndContainerColor()I */
    public static int getEndContainerColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endContainerColor;
        return i0;
    }

    /** getEndElevation()F */
    public static float getEndElevation(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endElevation);
        return Float.intBitsToFloat(i0);
    }

    /** getEndShapeAppearanceModel()Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object getEndShapeAppearanceModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endShapeAppearanceModel;
        return o0;
    }

    /** getEndView()Landroid/view/View; */
    public static Object getEndView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endView;
        return o0;
    }

    /** getEndViewId()I */
    public static int getEndViewId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endViewId;
        return i0;
    }

    /** getFadeMode()I */
    public static int getFadeMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).fadeMode;
        return i0;
    }

    /** getFadeProgressThresholds()Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholds; */
    public static Object getFadeProgressThresholds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).fadeProgressThresholds;
        return o0;
    }

    /** getFitMode()I */
    public static int getFitMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).fitMode;
        return i0;
    }

    /** getScaleMaskProgressThresholds()Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholds; */
    public static Object getScaleMaskProgressThresholds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).scaleMaskProgressThresholds;
        return o0;
    }

    /** getScaleProgressThresholds()Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholds; */
    public static Object getScaleProgressThresholds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).scaleProgressThresholds;
        return o0;
    }

    /** getScrimColor()I */
    public static int getScrimColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).scrimColor;
        return i0;
    }

    /** getShapeMaskProgressThresholds()Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholds; */
    public static Object getShapeMaskProgressThresholds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).shapeMaskProgressThresholds;
        return o0;
    }

    /** getStartContainerColor()I */
    public static int getStartContainerColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startContainerColor;
        return i0;
    }

    /** getStartElevation()F */
    public static float getStartElevation(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startElevation);
        return Float.intBitsToFloat(i0);
    }

    /** getStartShapeAppearanceModel()Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object getStartShapeAppearanceModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startShapeAppearanceModel;
        return o0;
    }

    /** getStartView()Landroid/view/View; */
    public static Object getStartView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startView;
        return o0;
    }

    /** getStartViewId()I */
    public static int getStartViewId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startViewId;
        return i0;
    }

    /** getTransitionDirection()I */
    public static int getTransitionDirection(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).transitionDirection;
        return i0;
    }

    /** getTransitionProperties()[Ljava/lang/String; */
    public static Object getTransitionProperties(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.transition.platform.MaterialContainerTransform.TRANSITION_PROPS;
        return o0;
    }

    /** isDrawDebugEnabled()Z */
    public static int isDrawDebugEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).drawDebugEnabled;
        return i0;
    }

    /** isElevationShadowEnabled()Z */
    public static int isElevationShadowEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).elevationShadowEnabled;
        return i0;
    }

    /** isHoldAtEndEnabled()Z */
    public static int isHoldAtEndEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).holdAtEndEnabled;
        return i0;
    }

    /** setAllContainerColors(I)V */
    public static void setAllContainerColors(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).containerColor = arg1;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startContainerColor = arg1;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endContainerColor = arg1;
        return;
    }

    /** setContainerColor(I)V */
    public static void setContainerColor(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).containerColor = arg1;
        return;
    }

    /** setDrawDebugEnabled(Z)V */
    public static void setDrawDebugEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).drawDebugEnabled = arg1;
        return;
    }

    /** setDrawingViewId(I)V */
    public static void setDrawingViewId(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).drawingViewId = arg1;
        return;
    }

    /** setElevationShadowEnabled(Z)V */
    public static void setElevationShadowEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).elevationShadowEnabled = arg1;
        return;
    }

    /** setEndContainerColor(I)V */
    public static void setEndContainerColor(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endContainerColor = arg1;
        return;
    }

    /** setEndElevation(F)V */
    public static void setEndElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endElevation = Float.intBitsToFloat(bits1);
        return;
    }

    /** setEndShapeAppearanceModel(Lcom/google/android/material/shape/ShapeAppearanceModel;)V */
    public static void setEndShapeAppearanceModel(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endShapeAppearanceModel = arg1;
        return;
    }

    /** setEndView(Landroid/view/View;)V */
    public static void setEndView(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endView = arg1;
        return;
    }

    /** setEndViewId(I)V */
    public static void setEndViewId(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).endViewId = arg1;
        return;
    }

    /** setFadeMode(I)V */
    public static void setFadeMode(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).fadeMode = arg1;
        return;
    }

    /** setFadeProgressThresholds(Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholds;)V */
    public static void setFadeProgressThresholds(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).fadeProgressThresholds = arg1;
        return;
    }

    /** setFitMode(I)V */
    public static void setFitMode(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).fitMode = arg1;
        return;
    }

    /** setHoldAtEndEnabled(Z)V */
    public static void setHoldAtEndEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).holdAtEndEnabled = arg1;
        return;
    }

    /** setPathMotion(Landroid/transition/PathMotion;)V */
    public static void setPathMotion(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.android.transition.Transition) self).$parent$setPathMotion(arg1);
        iA1 = 1;
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).pathMotionCustom = iA1;
        return;
    }

    /** setScaleMaskProgressThresholds(Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholds;)V */
    public static void setScaleMaskProgressThresholds(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).scaleMaskProgressThresholds = arg1;
        return;
    }

    /** setScaleProgressThresholds(Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholds;)V */
    public static void setScaleProgressThresholds(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).scaleProgressThresholds = arg1;
        return;
    }

    /** setScrimColor(I)V */
    public static void setScrimColor(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).scrimColor = arg1;
        return;
    }

    /** setShapeMaskProgressThresholds(Lcom/google/android/material/transition/platform/MaterialContainerTransform$ProgressThresholds;)V */
    public static void setShapeMaskProgressThresholds(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).shapeMaskProgressThresholds = arg1;
        return;
    }

    /** setStartContainerColor(I)V */
    public static void setStartContainerColor(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startContainerColor = arg1;
        return;
    }

    /** setStartElevation(F)V */
    public static void setStartElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startElevation = Float.intBitsToFloat(bits1);
        return;
    }

    /** setStartShapeAppearanceModel(Lcom/google/android/material/shape/ShapeAppearanceModel;)V */
    public static void setStartShapeAppearanceModel(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startShapeAppearanceModel = arg1;
        return;
    }

    /** setStartView(Landroid/view/View;)V */
    public static void setStartView(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startView = arg1;
        return;
    }

    /** setStartViewId(I)V */
    public static void setStartViewId(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).startViewId = arg1;
        return;
    }

    /** setTransitionDirection(I)V */
    public static void setTransitionDirection(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.transition.platform.MaterialContainerTransform) self).transitionDirection = arg1;
        return;
    }
}
