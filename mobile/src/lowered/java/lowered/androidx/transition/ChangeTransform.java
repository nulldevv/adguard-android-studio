package lowered.androidx.transition;

/** ChangeTransform.java (androidx.transition.ChangeTransform) */
public final class ChangeTransform {
    /** Landroid/util/Property; */
    public static Object NON_TRANSLATIONS_PROPERTY;
    public static final String PROPNAME_INTERMEDIATE_MATRIX = "android:changeTransform:intermediateMatrix";
    public static final String PROPNAME_INTERMEDIATE_PARENT_MATRIX = "android:changeTransform:intermediateParentMatrix";
    public static final String PROPNAME_MATRIX = "android:changeTransform:matrix";
    public static final String PROPNAME_PARENT = "android:changeTransform:parent";
    public static final String PROPNAME_PARENT_MATRIX = "android:changeTransform:parentMatrix";
    public static final String PROPNAME_TRANSFORMS = "android:changeTransform:transforms";
    public static boolean SUPPORTS_VIEW_REMOVAL_SUPPRESSION;
    /** Landroid/util/Property; */
    public static Object TRANSLATIONS_PROPERTY;
    /** [Ljava/lang/String; */
    public static String[] sTransitionProperties;
    public boolean mReparent;
    /** Landroid/graphics/Matrix; */
    public Object mTempMatrix;
    public boolean mUseOverlay;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = "android:changeTransform:transforms";
        o1 = "android:changeTransform:parentMatrix";
        o2 = "android:changeTransform:matrix";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o0, (api.java.lang.String) o1};
        api.androidx.transition.ChangeTransform.sTransitionProperties = o0;
        o0 = api.androidx.transition.ChangeTransform$1.$allocate();
        o1 = float[].class;
        o2 = "nonTranslations";
        ((api.androidx.transition.ChangeTransform$1) o0).$init(o1, o2);
        api.androidx.transition.ChangeTransform.NON_TRANSLATIONS_PROPERTY = o0;
        o0 = api.androidx.transition.ChangeTransform$2.$allocate();
        o1 = api.android.graphics.PointF.class;
        o2 = "translations";
        ((api.androidx.transition.ChangeTransform$2) o0).$init(o1, o2);
        api.androidx.transition.ChangeTransform.TRANSLATIONS_PROPERTY = o0;
        i0 = 1;
        api.androidx.transition.ChangeTransform.SUPPORTS_VIEW_REMOVAL_SUPPRESSION = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.transition.Transition) self).$init();
        i0 = 1;
        ((api.androidx.transition.ChangeTransform) self).mUseOverlay = i0;
        ((api.androidx.transition.ChangeTransform) self).mReparent = i0;
        o0 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o0).$init();
        ((api.androidx.transition.ChangeTransform) self).mTempMatrix = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        ((api.androidx.transition.Transition) self).$init(arg1, arg2);
        i0 = 1;
        ((api.androidx.transition.ChangeTransform) self).mUseOverlay = i0;
        ((api.androidx.transition.ChangeTransform) self).mReparent = i0;
        o1 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o1).$init();
        ((api.androidx.transition.ChangeTransform) self).mTempMatrix = o1;
        o1 = api.androidx.transition.Styleable.CHANGE_TRANSFORM;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o1);
        arg2 = bridge.Runtime.cast(arg2, api.org.xmlpull.v1.XmlPullParser.class);
        o1 = "reparentWithOverlay";
        i1 = api.androidx.core.content.res.TypedArrayUtils.getNamedBoolean(arg1, arg2, o1, i0, i0);
        ((api.androidx.transition.ChangeTransform) self).mUseOverlay = i1;
        o1 = "reparent";
        i2 = 0;
        o2 = null;
        iA2 = api.androidx.core.content.res.TypedArrayUtils.getNamedBoolean(arg1, arg2, o1, i2, i0);
        ((api.androidx.transition.ChangeTransform) self).mReparent = iA2;
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** captureValues(Landroidx/transition/TransitionValues;)V */
    public static void captureValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.TransitionValues) arg1).view;
                    i1 = ((api.android.view.View) o0).getVisibility();
                    i2 = 8;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.transition.TransitionValues) arg1).values;
                    o2 = "android:changeTransform:parent";
                    o3 = ((api.android.view.View) o0).getParent();
                    ((api.java.util.Map) o1).put(o2, o3);
                    o1 = api.androidx.transition.ChangeTransform$Transforms.$allocate();
                    ((api.androidx.transition.ChangeTransform$Transforms) o1).$init(o0);
                    o2 = ((api.androidx.transition.TransitionValues) arg1).values;
                    o3 = "android:changeTransform:transforms";
                    ((api.java.util.Map) o2).put(o3, o1);
                    o1 = ((api.android.view.View) o0).getMatrix();
                    if (o1 == null) { block = 6; continue; }
                case 3:
                    i2 = ((api.android.graphics.Matrix) o1).isIdentity();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o2 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o2).$init(o1);
                    block = 7; continue;
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    o1 = ((api.androidx.transition.TransitionValues) arg1).values;
                    o3 = "android:changeTransform:matrix";
                    ((api.java.util.Map) o1).put(o3, o2);
                    i1 = ((api.androidx.transition.ChangeTransform) self).mReparent;
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o1).$init();
                    o2 = ((api.android.view.View) o0).getParent();
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup.class);
                    api.androidx.transition.ViewUtils.transformMatrixToGlobal(o2, o1);
                    i3 = ((api.android.view.View) o2).getScrollX();
                    i3 = -i3;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i2 = ((api.android.view.View) o2).getScrollY();
                    i2 = -i2;
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.android.graphics.Matrix) o1).preTranslate(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2));
                    o2 = ((api.androidx.transition.TransitionValues) arg1).values;
                    o3 = "android:changeTransform:parentMatrix";
                    ((api.java.util.Map) o2).put(o3, o1);
                    o1 = ((api.androidx.transition.TransitionValues) arg1).values;
                    i2 = api.androidx.transition.R$id.transition_transform;
                    o2 = ((api.android.view.View) o0).getTag(i2);
                    o3 = "android:changeTransform:intermediateMatrix";
                    ((api.java.util.Map) o1).put(o3, o2);
                    arg1 = ((api.androidx.transition.TransitionValues) arg1).values;
                    i1 = api.androidx.transition.R$id.parent_matrix;
                    o0 = ((api.android.view.View) o0).getTag(i1);
                    o1 = "android:changeTransform:intermediateParentMatrix";
                    ((api.java.util.Map) arg1).put(o1, o0);
                case 9:
                    return;
            }
        }
    }

    /** createGhostView(Landroid/view/ViewGroup;Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;)V */
    public static void createGhostView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.TransitionValues) arg3).view;
                    o1 = ((api.androidx.transition.TransitionValues) arg3).values;
                    o2 = "android:changeTransform:parentMatrix";
                    o1 = ((api.java.util.Map) o1).get(o2);
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.Matrix.class);
                    o2 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o2).$init(o1);
                    api.androidx.transition.ViewUtils.transformMatrixToLocal(arg1, o2);
                    arg1 = api.androidx.transition.GhostViewUtils.addGhost(o0, arg1, o2);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.transition.TransitionValues) arg2).values;
                    o2 = "android:changeTransform:parent";
                    o1 = ((api.java.util.Map) o1).get(o2);
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                    o2 = ((api.androidx.transition.TransitionValues) arg2).view;
                    ((api.androidx.transition.GhostView) arg1).reserveEndViewTransition(o1, o2);
                    o1 = self;
                case 3:
                    o2 = ((api.androidx.transition.Transition) o1).mParent;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o1 = o2;
                    block = 3; continue;
                case 5:
                    o2 = api.androidx.transition.ChangeTransform$GhostListener.$allocate();
                    ((api.androidx.transition.ChangeTransform$GhostListener) o2).$init(o0, arg1);
                    ((api.androidx.transition.Transition) o1).addListener(o2);
                    iA1 = api.androidx.transition.ChangeTransform.SUPPORTS_VIEW_REMOVAL_SUPPRESSION;
                    if (iA1 == 0) { block = 9; continue; }
                case 6:
                    arg1 = ((api.androidx.transition.TransitionValues) arg2).view;
                    arg2 = ((api.androidx.transition.TransitionValues) arg3).view;
                    if (arg1 == arg2) { block = 8; continue; }
                case 7:
                    iA2 = 0;
                    arg2 = null;
                    api.androidx.transition.ViewUtils.setTransitionAlpha(arg1, Float.intBitsToFloat(iA2));
                case 8:
                    iA1 = 0x3f800000;
                    api.androidx.transition.ViewUtils.setTransitionAlpha(o0, Float.intBitsToFloat(iA1));
                case 9:
                    return;
            }
        }
    }

    /** createTransformAnimator(Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;Z)Landroid/animation/ObjectAnimator; */
    public static Object createTransformAnimator(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, i8 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.transition.TransitionValues) arg1).values;
                    o0 = "android:changeTransform:matrix";
                    arg1 = ((api.java.util.Map) arg1).get(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.Matrix.class);
                    o1 = ((api.androidx.transition.TransitionValues) arg2).values;
                    o0 = ((api.java.util.Map) o1).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.Matrix.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.transition.MatrixUtils.IDENTITY_MATRIX;
                case 2:
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.transition.MatrixUtils.IDENTITY_MATRIX;
                case 4:
                    o4 = o0;
                    i0 = ((api.android.graphics.Matrix) arg1).$equals(o4);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 6:
                    o0 = ((api.androidx.transition.TransitionValues) arg2).values;
                    o1 = "android:changeTransform:transforms";
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o6 = o0;
                    o6 = bridge.Runtime.cast(o6, api.androidx.transition.ChangeTransform$Transforms.class);
                    o5 = ((api.androidx.transition.TransitionValues) arg2).view;
                    api.androidx.transition.ChangeTransform.setIdentityTransforms(o5);
                    iA2 = 9;
                    o0 = new float[iA2];
                    ((api.android.graphics.Matrix) arg1).getValues(o0);
                    arg1 = new float[iA2];
                    ((api.android.graphics.Matrix) o4).getValues(arg1);
                    o7 = api.androidx.transition.ChangeTransform$PathAnimatorMatrix.$allocate();
                    ((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) o7).$init(o5, o0);
                    o1 = api.androidx.transition.ChangeTransform.NON_TRANSLATIONS_PROPERTY;
                    o2 = api.androidx.transition.FloatArrayEvaluator.$allocate();
                    arg2 = new float[iA2];
                    ((api.androidx.transition.FloatArrayEvaluator) o2).$init(arg2);
                    arg2 = new float[][] {(float[]) o0, (float[]) arg1};
                    arg2 = api.android.animation.PropertyValuesHolder.ofObject(o1, o2, arg2);
                    o1 = ((api.androidx.transition.Transition) self).getPathMotion();
                    i2 = 2;
                    i3 = Float.floatToRawIntBits(((float[]) o0)[i2]);
                    i8 = 5;
                    i0 = Float.floatToRawIntBits(((float[]) o0)[i8]);
                    i2 = Float.floatToRawIntBits(((float[]) arg1)[i2]);
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i8]);
                    arg1 = ((api.androidx.transition.PathMotion) o1).getPath(Float.intBitsToFloat(i3), Float.intBitsToFloat(i0), Float.intBitsToFloat(i2), Float.intBitsToFloat(iA1));
                    o0 = api.androidx.transition.ChangeTransform.TRANSLATIONS_PROPERTY;
                    arg1 = api.androidx.transition.PropertyValuesHolderUtils.ofPointF(o0, arg1);
                    arg1 = new api.android.animation.PropertyValuesHolder[] {(api.android.animation.PropertyValuesHolder) arg2, (api.android.animation.PropertyValuesHolder) arg1};
                    arg1 = api.android.animation.ObjectAnimator.ofPropertyValuesHolder(o7, arg1);
                    arg2 = api.androidx.transition.ChangeTransform$3.$allocate();
                    o1 = arg2;
                    o2 = self;
                    i3 = arg3;
                    ((api.androidx.transition.ChangeTransform$3) o1).$init(o2, i3, o4, o5, o6, o7);
                    ((api.android.animation.Animator) arg1).addListener(arg2);
                    api.androidx.transition.AnimatorUtils.addPauseListener(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** parentsMatch(Landroid/view/ViewGroup;Landroid/view/ViewGroup;)Z */
    public static int parentsMatch(Object self, Object arg1, Object arg2) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.transition.Transition) self).isValidTarget(arg1);
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    i0 = ((api.androidx.transition.Transition) self).isValidTarget(arg2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    arg1 = ((api.androidx.transition.Transition) self).getMatchedTransitionValues(arg1, i1);
                    if (arg1 == null) { block = 10; continue; }
                case 4:
                    arg1 = ((api.androidx.transition.TransitionValues) arg1).view;
                    if (arg2 != arg1) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = i2;
                case 7:
                    i2 = i1;
                    block = 10; continue;
                case 8:
                    if (arg1 != arg2) { block = 6; continue; }
                case 9:
                    block = 7; continue;
                case 10:
                    return i2;
            }
        }
    }

    /** setIdentityTransforms(Landroid/view/View;)V */
    public static void setIdentityTransforms(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0x3f800000;
        i5 = 0x3f800000;
        i6 = 0;
        o6 = null;
        o0 = arg1;
        api.androidx.transition.ChangeTransform.setTransforms(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
        return;
    }

    /** setMatricesForParent(Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;)V */
    public static void setMatricesForParent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.TransitionValues) arg2).values;
                    o1 = "android:changeTransform:parentMatrix";
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.Matrix.class);
                    arg2 = ((api.androidx.transition.TransitionValues) arg2).view;
                    i2 = api.androidx.transition.R$id.parent_matrix;
                    ((api.android.view.View) arg2).setTag(i2, o0);
                    arg2 = ((api.androidx.transition.ChangeTransform) self).mTempMatrix;
                    ((api.android.graphics.Matrix) arg2).reset();
                    ((api.android.graphics.Matrix) o0).invert(arg2);
                    o0 = ((api.androidx.transition.TransitionValues) arg1).values;
                    o2 = "android:changeTransform:matrix";
                    o0 = ((api.java.util.Map) o0).get(o2);
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.Matrix.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    o3 = ((api.androidx.transition.TransitionValues) arg1).values;
                    ((api.java.util.Map) o3).put(o2, o0);
                case 2:
                    arg1 = ((api.androidx.transition.TransitionValues) arg1).values;
                    arg1 = ((api.java.util.Map) arg1).get(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.Matrix.class);
                    ((api.android.graphics.Matrix) o0).postConcat(arg1);
                    ((api.android.graphics.Matrix) o0).postConcat(arg2);
                    return;
            }
        }
    }

    /** setTransforms(Landroid/view/View;FFFFFFFF)V */
    public static void setTransforms(Object arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int bits4 = Float.floatToRawIntBits(arg5);
        int bits5 = Float.floatToRawIntBits(arg6);
        int bits6 = Float.floatToRawIntBits(arg7);
        int bits7 = Float.floatToRawIntBits(arg8);
        int bits8 = Float.floatToRawIntBits(arg9);
        ((api.android.view.View) arg1).setTranslationX(Float.intBitsToFloat(bits1));
        ((api.android.view.View) arg1).setTranslationY(Float.intBitsToFloat(bits2));
        api.androidx.core.view.ViewCompat.setTranslationZ(arg1, Float.intBitsToFloat(bits3));
        ((api.android.view.View) arg1).setScaleX(Float.intBitsToFloat(bits4));
        ((api.android.view.View) arg1).setScaleY(Float.intBitsToFloat(bits5));
        ((api.android.view.View) arg1).setRotationX(Float.intBitsToFloat(bits6));
        ((api.android.view.View) arg1).setRotationY(Float.intBitsToFloat(bits7));
        ((api.android.view.View) arg1).setRotation(Float.intBitsToFloat(bits8));
        return;
    }

    /** captureEndValues(Landroidx/transition/TransitionValues;)V */
    public static void captureEndValues(Object self, Object arg1) throws Throwable {
        ((api.androidx.transition.ChangeTransform) self).captureValues(arg1);
        return;
    }

    /** captureStartValues(Landroidx/transition/TransitionValues;)V */
    public static void captureStartValues(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.transition.ChangeTransform) self).captureValues(arg1);
                    i0 = api.androidx.transition.ChangeTransform.SUPPORTS_VIEW_REMOVAL_SUPPRESSION;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.transition.TransitionValues) arg1).view;
                    o0 = ((api.android.view.View) o0).getParent();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    arg1 = ((api.androidx.transition.TransitionValues) arg1).view;
                    ((api.android.view.ViewGroup) o0).startViewTransition(arg1);
                case 2:
                    return;
            }
        }
    }

    /** createAnimator(Landroid/view/ViewGroup;Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;)Landroid/animation/Animator; */
    public static Object createAnimator(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 22; continue; }
                case 1:
                    if (arg3 == null) { block = 22; continue; }
                case 2:
                    o0 = ((api.androidx.transition.TransitionValues) arg2).values;
                    o1 = "android:changeTransform:parent";
                    i0 = ((api.java.util.Map) o0).containsKey(o1);
                    if (i0 == 0) { block = 22; continue; }
                case 3:
                    o0 = ((api.androidx.transition.TransitionValues) arg3).values;
                    i0 = ((api.java.util.Map) o0).containsKey(o1);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 22; continue;
                case 5:
                    o0 = ((api.androidx.transition.TransitionValues) arg2).values;
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    o2 = ((api.androidx.transition.TransitionValues) arg3).values;
                    o1 = ((api.java.util.Map) o2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                    i2 = ((api.androidx.transition.ChangeTransform) self).mReparent;
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    i1 = ((api.androidx.transition.ChangeTransform) self).parentsMatch(o0, o1);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    i1 = 1;
                    block = 9; continue;
                case 8:
                    i1 = 0;
                    o1 = null;
                case 9:
                    o2 = ((api.androidx.transition.TransitionValues) arg2).values;
                    o3 = "android:changeTransform:intermediateMatrix";
                    o2 = ((api.java.util.Map) o2).get(o3);
                    o2 = bridge.Runtime.cast(o2, api.android.graphics.Matrix.class);
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    o3 = ((api.androidx.transition.TransitionValues) arg2).values;
                    o4 = "android:changeTransform:matrix";
                    ((api.java.util.Map) o3).put(o4, o2);
                case 11:
                    o2 = ((api.androidx.transition.TransitionValues) arg2).values;
                    o3 = "android:changeTransform:intermediateParentMatrix";
                    o2 = ((api.java.util.Map) o2).get(o3);
                    o2 = bridge.Runtime.cast(o2, api.android.graphics.Matrix.class);
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    o3 = ((api.androidx.transition.TransitionValues) arg2).values;
                    o4 = "android:changeTransform:parentMatrix";
                    ((api.java.util.Map) o3).put(o4, o2);
                case 13:
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    ((api.androidx.transition.ChangeTransform) self).setMatricesForParent(arg2, arg3);
                case 15:
                    o2 = ((api.androidx.transition.ChangeTransform) self).createTransformAnimator(arg2, arg3, i1);
                    if (i1 == 0) { block = 19; continue; }
                case 16:
                    if (o2 == null) { block = 19; continue; }
                case 17:
                    i1 = ((api.androidx.transition.ChangeTransform) self).mUseOverlay;
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    ((api.androidx.transition.ChangeTransform) self).createGhostView(arg1, arg2, arg3);
                    block = 21; continue;
                case 19:
                    iA1 = api.androidx.transition.ChangeTransform.SUPPORTS_VIEW_REMOVAL_SUPPRESSION;
                    if (iA1 != 0) { block = 21; continue; }
                case 20:
                    arg1 = ((api.androidx.transition.TransitionValues) arg2).view;
                    ((api.android.view.ViewGroup) o0).endViewTransition(arg1);
                case 21:
                    return o2;
                case 22:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getReparent()Z */
    public static int getReparent(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.transition.ChangeTransform) self).mReparent;
        return i0;
    }

    /** getReparentWithOverlay()Z */
    public static int getReparentWithOverlay(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.transition.ChangeTransform) self).mUseOverlay;
        return i0;
    }

    /** getTransitionProperties()[Ljava/lang/String; */
    public static Object getTransitionProperties(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.transition.ChangeTransform.sTransitionProperties;
        return o0;
    }

    /** setReparent(Z)V */
    public static void setReparent(Object self, int arg1) throws Throwable {
        ((api.androidx.transition.ChangeTransform) self).mReparent = arg1;
        return;
    }

    /** setReparentWithOverlay(Z)V */
    public static void setReparentWithOverlay(Object self, int arg1) throws Throwable {
        ((api.androidx.transition.ChangeTransform) self).mUseOverlay = arg1;
        return;
    }
}
