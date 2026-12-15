package lowered.androidx.transition;

/** ChangeBounds.java (androidx.transition.ChangeBounds) */
public final class ChangeBounds {
    /** Landroid/util/Property; */
    public static Object BOTTOM_RIGHT_ONLY_PROPERTY;
    /** Landroid/util/Property; */
    public static Object BOTTOM_RIGHT_PROPERTY;
    /** Landroid/util/Property; */
    public static Object DRAWABLE_ORIGIN_PROPERTY;
    /** Landroid/util/Property; */
    public static Object POSITION_PROPERTY;
    public static final String PROPNAME_BOUNDS = "android:changeBounds:bounds";
    public static final String PROPNAME_CLIP = "android:changeBounds:clip";
    public static final String PROPNAME_PARENT = "android:changeBounds:parent";
    public static final String PROPNAME_WINDOW_X = "android:changeBounds:windowX";
    public static final String PROPNAME_WINDOW_Y = "android:changeBounds:windowY";
    /** Landroid/util/Property; */
    public static Object TOP_LEFT_ONLY_PROPERTY;
    /** Landroid/util/Property; */
    public static Object TOP_LEFT_PROPERTY;
    /** Landroidx/transition/RectEvaluator; */
    public static Object sRectEvaluator;
    /** [Ljava/lang/String; */
    public static String[] sTransitionProperties;
    public boolean mReparent;
    public boolean mResizeClip;
    /** [I */
    public int[] mTempLocation;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = "android:changeBounds:windowX";
        o1 = "android:changeBounds:windowY";
        o2 = "android:changeBounds:bounds";
        o3 = "android:changeBounds:clip";
        o4 = "android:changeBounds:parent";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o0, (api.java.lang.String) o1};
        api.androidx.transition.ChangeBounds.sTransitionProperties = o0;
        o0 = api.androidx.transition.ChangeBounds$1.$allocate();
        o1 = "boundsOrigin";
        o2 = api.android.graphics.PointF.class;
        ((api.androidx.transition.ChangeBounds$1) o0).$init(o2, o1);
        api.androidx.transition.ChangeBounds.DRAWABLE_ORIGIN_PROPERTY = o0;
        o0 = api.androidx.transition.ChangeBounds$2.$allocate();
        o1 = "topLeft";
        ((api.androidx.transition.ChangeBounds$2) o0).$init(o2, o1);
        api.androidx.transition.ChangeBounds.TOP_LEFT_PROPERTY = o0;
        o0 = api.androidx.transition.ChangeBounds$3.$allocate();
        o3 = "bottomRight";
        ((api.androidx.transition.ChangeBounds$3) o0).$init(o2, o3);
        api.androidx.transition.ChangeBounds.BOTTOM_RIGHT_PROPERTY = o0;
        o0 = api.androidx.transition.ChangeBounds$4.$allocate();
        ((api.androidx.transition.ChangeBounds$4) o0).$init(o2, o3);
        api.androidx.transition.ChangeBounds.BOTTOM_RIGHT_ONLY_PROPERTY = o0;
        o0 = api.androidx.transition.ChangeBounds$5.$allocate();
        ((api.androidx.transition.ChangeBounds$5) o0).$init(o2, o1);
        api.androidx.transition.ChangeBounds.TOP_LEFT_ONLY_PROPERTY = o0;
        o0 = api.androidx.transition.ChangeBounds$6.$allocate();
        o1 = "position";
        ((api.androidx.transition.ChangeBounds$6) o0).$init(o2, o1);
        api.androidx.transition.ChangeBounds.POSITION_PROPERTY = o0;
        o0 = api.androidx.transition.RectEvaluator.$allocate();
        ((api.androidx.transition.RectEvaluator) o0).$init();
        api.androidx.transition.ChangeBounds.sRectEvaluator = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.transition.Transition) self).$init();
        i0 = 2;
        o0 = new int[i0];
        ((api.androidx.transition.ChangeBounds) self).mTempLocation = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.transition.ChangeBounds) self).mResizeClip = i0;
        ((api.androidx.transition.ChangeBounds) self).mReparent = i0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        ((api.androidx.transition.Transition) self).$init(arg1, arg2);
        i0 = 2;
        o0 = new int[i0];
        ((api.androidx.transition.ChangeBounds) self).mTempLocation = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.transition.ChangeBounds) self).mResizeClip = i0;
        ((api.androidx.transition.ChangeBounds) self).mReparent = i0;
        o1 = api.androidx.transition.Styleable.CHANGE_BOUNDS;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o1);
        arg2 = bridge.Runtime.cast(arg2, api.android.content.res.XmlResourceParser.class);
        o1 = "resizeClip";
        iA2 = api.androidx.core.content.res.TypedArrayUtils.getNamedBoolean(arg1, arg2, o1, i0, i0);
        ((api.android.content.res.TypedArray) arg1).recycle();
        ((api.androidx.transition.ChangeBounds) self).setResizeClip(iA2);
        return;
    }

    /** captureValues(Landroidx/transition/TransitionValues;)V */
    public static void captureValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.TransitionValues) arg1).view;
                    i1 = api.androidx.core.view.ViewCompat.isLaidOut(o0);
                    if (i1 != 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.android.view.View) o0).getWidth();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.android.view.View) o0).getHeight();
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    o1 = ((api.androidx.transition.TransitionValues) arg1).values;
                    o2 = api.android.graphics.Rect.$allocate();
                    i3 = ((api.android.view.View) o0).getLeft();
                    i4 = ((api.android.view.View) o0).getTop();
                    i5 = ((api.android.view.View) o0).getRight();
                    i6 = ((api.android.view.View) o0).getBottom();
                    ((api.android.graphics.Rect) o2).$init(i3, i4, i5, i6);
                    o3 = "android:changeBounds:bounds";
                    ((api.java.util.Map) o1).put(o3, o2);
                    o1 = ((api.androidx.transition.TransitionValues) arg1).values;
                    o2 = ((api.androidx.transition.TransitionValues) arg1).view;
                    o2 = ((api.android.view.View) o2).getParent();
                    o3 = "android:changeBounds:parent";
                    ((api.java.util.Map) o1).put(o3, o2);
                    i1 = ((api.androidx.transition.ChangeBounds) self).mReparent;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.transition.TransitionValues) arg1).view;
                    o2 = ((api.androidx.transition.ChangeBounds) self).mTempLocation;
                    ((api.android.view.View) o1).getLocationInWindow(o2);
                    o1 = ((api.androidx.transition.TransitionValues) arg1).values;
                    o2 = ((api.androidx.transition.ChangeBounds) self).mTempLocation;
                    i3 = 0;
                    o3 = null;
                    i2 = ((int[]) o2)[i3];
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = "android:changeBounds:windowX";
                    ((api.java.util.Map) o1).put(o3, o2);
                    o1 = ((api.androidx.transition.TransitionValues) arg1).values;
                    o2 = ((api.androidx.transition.ChangeBounds) self).mTempLocation;
                    i3 = 1;
                    i2 = ((int[]) o2)[i3];
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = "android:changeBounds:windowY";
                    ((api.java.util.Map) o1).put(o3, o2);
                case 5:
                    i1 = ((api.androidx.transition.ChangeBounds) self).mResizeClip;
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.androidx.transition.TransitionValues) arg1).values;
                    o1 = "android:changeBounds:clip";
                    o0 = api.androidx.core.view.ViewCompat.getClipBounds(o0);
                    ((api.java.util.Map) arg1).put(o1, o0);
                case 7:
                    return;
            }
        }
    }

    /** parentMatches(Landroid/view/View;Landroid/view/View;)Z */
    public static int parentMatches(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.transition.ChangeBounds) self).mReparent;
                    i1 = 1;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.transition.Transition) self).getMatchedTransitionValues(arg1, i1);
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 5; continue; }
                case 2:
                    if (arg1 != arg2) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    arg1 = ((api.androidx.transition.TransitionValues) o0).view;
                    if (arg2 != arg1) { block = 4; continue; }
                case 6:
                    return i1;
            }
        }
    }

    /** captureEndValues(Landroidx/transition/TransitionValues;)V */
    public static void captureEndValues(Object self, Object arg1) throws Throwable {
        ((api.androidx.transition.ChangeBounds) self).captureValues(arg1);
        return;
    }

    /** captureStartValues(Landroidx/transition/TransitionValues;)V */
    public static void captureStartValues(Object self, Object arg1) throws Throwable {
        ((api.androidx.transition.ChangeBounds) self).captureValues(arg1);
        return;
    }

    /** createAnimator(Landroid/view/ViewGroup;Landroidx/transition/TransitionValues;Landroidx/transition/TransitionValues;)Landroid/animation/Animator; */
    public static Object createAnimator(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = self;
                    o0 = arg2;
                    o1 = arg3;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    block = 64; continue;
                case 3:
                    o5 = ((api.androidx.transition.TransitionValues) o0).values;
                    o6 = ((api.androidx.transition.TransitionValues) o1).values;
                    o7 = "android:changeBounds:parent";
                    o5 = ((api.java.util.Map) o5).get(o7);
                    o5 = bridge.Runtime.cast(o5, api.android.view.ViewGroup.class);
                    o6 = ((api.java.util.Map) o6).get(o7);
                    o6 = bridge.Runtime.cast(o6, api.android.view.ViewGroup.class);
                    if (o5 == null) { block = 5; continue; }
                case 4:
                    if (o6 != null) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    block = 64; continue;
                case 6:
                    o10 = ((api.androidx.transition.TransitionValues) o1).view;
                    i5 = ((api.androidx.transition.ChangeBounds) o8).parentMatches(o5, o6);
                    if (i5 == 0) { block = 59; continue; }
                case 7:
                    o5 = ((api.androidx.transition.TransitionValues) o0).values;
                    o6 = "android:changeBounds:bounds";
                    o5 = ((api.java.util.Map) o5).get(o6);
                    o5 = bridge.Runtime.cast(o5, api.android.graphics.Rect.class);
                    o7 = ((api.androidx.transition.TransitionValues) o1).values;
                    o6 = ((api.java.util.Map) o7).get(o6);
                    o6 = bridge.Runtime.cast(o6, api.android.graphics.Rect.class);
                    i7 = ((api.android.graphics.Rect) o5).left;
                    i11 = ((api.android.graphics.Rect) o6).left;
                    i12 = ((api.android.graphics.Rect) o5).top;
                    i13 = ((api.android.graphics.Rect) o6).top;
                    i14 = ((api.android.graphics.Rect) o5).right;
                    i15 = ((api.android.graphics.Rect) o6).right;
                    i5 = ((api.android.graphics.Rect) o5).bottom;
                    i6 = ((api.android.graphics.Rect) o6).bottom;
                    i4 = i14 - i7;
                    i3 = i5 - i12;
                    i2 = i15 - i11;
                    i9 = i6 - i13;
                    o0 = ((api.androidx.transition.TransitionValues) o0).values;
                    o17 = o10;
                    o10 = "android:changeBounds:clip";
                    o0 = ((api.java.util.Map) o0).get(o10);
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.Rect.class);
                    o1 = ((api.androidx.transition.TransitionValues) o1).values;
                    o1 = ((api.java.util.Map) o1).get(o10);
                    o10 = o1;
                    o10 = bridge.Runtime.cast(o10, api.android.graphics.Rect.class);
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    if (i3 != 0) { block = 11; continue; }
                case 9:
                    if (i2 == 0) { block = 19; continue; }
                case 10:
                    if (i9 == 0) { block = 19; continue; }
                case 11:
                    if (i7 != i11) { block = 15; continue; }
                case 12:
                    if (i12 == i13) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i1 = 0;
                    o1 = null;
                    block = 16; continue;
                case 15:
                    i1 = 1;
                case 16:
                    if (i14 != i15) { block = 18; continue; }
                case 17:
                    if (i5 == i6) { block = 20; continue; }
                case 18:
                    i16 = 1;
                    i1 = i1 + 1;
                    block = 20; continue;
                case 19:
                    i1 = 0;
                    o1 = null;
                case 20:
                    if (o0 == null) { block = 24; continue; }
                case 21:
                    i18 = ((api.android.graphics.Rect) o0).$equals(o10);
                    if (i18 == 0) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    i16 = 1;
                    block = 27; continue;
                case 24:
                    if (o0 != null) { block = 28; continue; }
                case 25:
                    if (o10 == null) { block = 28; continue; }
                case 26:
                    block = 23; continue;
                case 27:
                    i1 = i1 + 1;
                case 28:
                    if (i1 <= 0) { block = 58; continue; }
                case 29:
                    arg1 = o10;
                    i10 = ((api.androidx.transition.ChangeBounds) o8).mResizeClip;
                    if (i10 != 0) { block = 40; continue; }
                case 30:
                    o10 = o17;
                    api.androidx.transition.ViewUtils.setLeftTopRightBottom(o10, i7, i12, i14, i5);
                    i0 = 2;
                    if (i1 != i0) { block = 35; continue; }
                case 31:
                    if (i4 != i2) { block = 34; continue; }
                case 32:
                    if (i3 != i9) { block = 34; continue; }
                case 33:
                    o0 = ((api.androidx.transition.Transition) self).getPathMotion();
                    i1 = Float.floatToRawIntBits((float) i7);
                    i2 = Float.floatToRawIntBits((float) i12);
                    i3 = Float.floatToRawIntBits((float) i11);
                    i4 = Float.floatToRawIntBits((float) i13);
                    o0 = ((api.androidx.transition.PathMotion) o0).getPath(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    o1 = api.androidx.transition.ChangeBounds.POSITION_PROPERTY;
                    o0 = api.androidx.transition.ObjectAnimatorUtils.ofPointF(o10, o1, o0);
                    block = 55; continue;
                case 34:
                    o0 = api.androidx.transition.ChangeBounds$ViewBounds.$allocate();
                    ((api.androidx.transition.ChangeBounds$ViewBounds) o0).$init(o10);
                    o1 = ((api.androidx.transition.Transition) self).getPathMotion();
                    i2 = Float.floatToRawIntBits((float) i7);
                    i3 = Float.floatToRawIntBits((float) i12);
                    i4 = Float.floatToRawIntBits((float) i11);
                    i7 = Float.floatToRawIntBits((float) i13);
                    o1 = ((api.androidx.transition.PathMotion) o1).getPath(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i7));
                    o2 = api.androidx.transition.ChangeBounds.TOP_LEFT_PROPERTY;
                    o1 = api.androidx.transition.ObjectAnimatorUtils.ofPointF(o0, o2, o1);
                    o2 = ((api.androidx.transition.Transition) self).getPathMotion();
                    i3 = Float.floatToRawIntBits((float) i14);
                    i4 = Float.floatToRawIntBits((float) i5);
                    i5 = Float.floatToRawIntBits((float) i15);
                    i6 = Float.floatToRawIntBits((float) i6);
                    o2 = ((api.androidx.transition.PathMotion) o2).getPath(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    o3 = api.androidx.transition.ChangeBounds.BOTTOM_RIGHT_PROPERTY;
                    o2 = api.androidx.transition.ObjectAnimatorUtils.ofPointF(o0, o3, o2);
                    o3 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) o3).$init();
                    i4 = 2;
                    o4 = new api.android.animation.Animator[i4];
                    i5 = 0;
                    o5 = null;
                    ((Object[]) o4)[i5] = o1;
                    i1 = 1;
                    ((Object[]) o4)[i1] = o2;
                    ((api.android.animation.AnimatorSet) o3).playTogether(o4);
                    o1 = api.androidx.transition.ChangeBounds$7.$allocate();
                    ((api.androidx.transition.ChangeBounds$7) o1).$init(o8, o0);
                    ((api.android.animation.Animator) o3).addListener(o1);
                    o0 = o3;
                    block = 55; continue;
                case 35:
                    if (i7 != i11) { block = 39; continue; }
                case 36:
                    if (i12 == i13) { block = 38; continue; }
                case 37:
                    block = 39; continue;
                case 38:
                    o0 = ((api.androidx.transition.Transition) self).getPathMotion();
                    i1 = Float.floatToRawIntBits((float) i14);
                    i2 = Float.floatToRawIntBits((float) i5);
                    i3 = Float.floatToRawIntBits((float) i15);
                    i4 = Float.floatToRawIntBits((float) i6);
                    o0 = ((api.androidx.transition.PathMotion) o0).getPath(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    o1 = api.androidx.transition.ChangeBounds.BOTTOM_RIGHT_ONLY_PROPERTY;
                    o0 = api.androidx.transition.ObjectAnimatorUtils.ofPointF(o10, o1, o0);
                    block = 55; continue;
                case 39:
                    o0 = ((api.androidx.transition.Transition) self).getPathMotion();
                    i1 = Float.floatToRawIntBits((float) i7);
                    i2 = Float.floatToRawIntBits((float) i12);
                    i3 = Float.floatToRawIntBits((float) i11);
                    i4 = Float.floatToRawIntBits((float) i13);
                    o0 = ((api.androidx.transition.PathMotion) o0).getPath(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    o1 = api.androidx.transition.ChangeBounds.TOP_LEFT_ONLY_PROPERTY;
                    o0 = api.androidx.transition.ObjectAnimatorUtils.ofPointF(o10, o1, o0);
                    block = 55; continue;
                case 40:
                    o10 = o17;
                    i1 = api.java.lang.Math.max(i4, i2);
                    i5 = api.java.lang.Math.max(i3, i9);
                    i1 = i1 + i7;
                    i5 = i5 + i12;
                    api.androidx.transition.ViewUtils.setLeftTopRightBottom(o10, i7, i12, i1, i5);
                    if (i7 != i11) { block = 44; continue; }
                case 41:
                    if (i12 == i13) { block = 43; continue; }
                case 42:
                    block = 44; continue;
                case 43:
                    i12 = 0;
                    o12 = null;
                    block = 45; continue;
                case 44:
                    o1 = ((api.androidx.transition.Transition) self).getPathMotion();
                    i5 = Float.floatToRawIntBits((float) i7);
                    i7 = Float.floatToRawIntBits((float) i12);
                    i12 = Float.floatToRawIntBits((float) i11);
                    i14 = Float.floatToRawIntBits((float) i13);
                    o1 = ((api.androidx.transition.PathMotion) o1).getPath(Float.intBitsToFloat(i5), Float.intBitsToFloat(i7), Float.intBitsToFloat(i12), Float.intBitsToFloat(i14));
                    o5 = api.androidx.transition.ChangeBounds.POSITION_PROPERTY;
                    o1 = api.androidx.transition.ObjectAnimatorUtils.ofPointF(o10, o5, o1);
                    o12 = o1;
                case 45:
                    if (o0 != null) { block = 47; continue; }
                case 46:
                    o0 = api.android.graphics.Rect.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.Rect) o0).$init(i1, i1, i4, i3);
                    block = 48; continue;
                case 47:
                    i1 = 0;
                    o1 = null;
                case 48:
                    if (arg1 != null) { block = 50; continue; }
                case 49:
                    o3 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o3).$init(i1, i1, i2, i9);
                    block = 51; continue;
                case 50:
                    o3 = arg1;
                case 51:
                    i1 = ((api.android.graphics.Rect) o0).$equals(o3);
                    if (i1 != 0) { block = 53; continue; }
                case 52:
                    api.androidx.core.view.ViewCompat.setClipBounds(o10, o0);
                    o1 = api.androidx.transition.ChangeBounds.sRectEvaluator;
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o3};
                    o2 = "clipBounds";
                    o9 = api.android.animation.ObjectAnimator.ofObject(o10, o2, o1, o0);
                    o14 = api.androidx.transition.ChangeBounds$8.$allocate();
                    o0 = o14;
                    o1 = self;
                    o2 = o10;
                    o3 = arg1;
                    i4 = i11;
                    i5 = i13;
                    i7 = i6;
                    i6 = i15;
                    ((api.androidx.transition.ChangeBounds$8) o0).$init(o1, o2, o3, i4, i5, i6, i7);
                    ((api.android.animation.Animator) o9).addListener(o14);
                    o4 = o9;
                    block = 54; continue;
                case 53:
                    i4 = 0;
                    o4 = null;
                case 54:
                    o0 = api.androidx.transition.TransitionUtils.mergeAnimators(o12, o4);
                case 55:
                    o1 = ((api.android.view.View) o10).getParent();
                    i1 = (o1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 57; continue; }
                case 56:
                    o1 = ((api.android.view.View) o10).getParent();
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                    i2 = 1;
                    api.androidx.transition.ViewGroupUtils.suppressLayout(o1, i2);
                    o2 = api.androidx.transition.ChangeBounds$9.$allocate();
                    ((api.androidx.transition.ChangeBounds$9) o2).$init(o8, o1);
                    ((api.androidx.transition.Transition) o8).addListener(o2);
                case 57:
                    return o0;
                case 58:
                    i0 = 0;
                    o0 = null;
                    block = 62; continue;
                case 59:
                    o2 = ((api.androidx.transition.TransitionValues) o0).values;
                    o3 = "android:changeBounds:windowX";
                    o2 = ((api.java.util.Map) o2).get(o3);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    o0 = ((api.androidx.transition.TransitionValues) o0).values;
                    o4 = "android:changeBounds:windowY";
                    o0 = ((api.java.util.Map) o0).get(o4);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    o5 = ((api.androidx.transition.TransitionValues) o1).values;
                    o3 = ((api.java.util.Map) o5).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    o1 = ((api.androidx.transition.TransitionValues) o1).values;
                    o1 = ((api.java.util.Map) o1).get(o4);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    if (i2 != i3) { block = 63; continue; }
                case 60:
                    if (i0 == i1) { block = 58; continue; }
                case 61:
                    block = 63; continue;
                case 62:
                    return o0;
                case 63:
                    o4 = ((api.androidx.transition.ChangeBounds) o8).mTempLocation;
                    o5 = arg1;
                    ((api.android.view.View) o5).getLocationInWindow(o4);
                    i4 = ((api.android.view.View) o10).getWidth();
                    i6 = ((api.android.view.View) o10).getHeight();
                    o7 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    o4 = api.android.graphics.Bitmap.createBitmap(i4, i6, o7);
                    o6 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) o6).$init(o4);
                    ((api.android.view.View) o10).draw(o6);
                    o6 = api.android.graphics.drawable.BitmapDrawable.$allocate();
                    ((api.android.graphics.drawable.BitmapDrawable) o6).$init(o4);
                    i7 = Float.floatToRawIntBits(api.androidx.transition.ViewUtils.getTransitionAlpha(o10));
                    i4 = 0;
                    o4 = null;
                    api.androidx.transition.ViewUtils.setTransitionAlpha(o10, Float.intBitsToFloat(i4));
                    o4 = api.androidx.transition.ViewUtils.getOverlay(arg1);
                    ((api.androidx.transition.ViewOverlayImpl) o4).add(o6);
                    o4 = ((api.androidx.transition.Transition) self).getPathMotion();
                    o9 = ((api.androidx.transition.ChangeBounds) o8).mTempLocation;
                    i11 = 0;
                    o11 = null;
                    i11 = ((int[]) o9)[i11];
                    i2 = i2 - i11;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i12 = 1;
                    i9 = ((int[]) o9)[i12];
                    i0 = i0 - i9;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i3 = i3 - i11;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i1 = i1 - i9;
                    i1 = Float.floatToRawIntBits((float) i1);
                    o0 = ((api.androidx.transition.PathMotion) o4).getPath(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0), Float.intBitsToFloat(i3), Float.intBitsToFloat(i1));
                    o1 = api.androidx.transition.ChangeBounds.DRAWABLE_ORIGIN_PROPERTY;
                    o0 = api.androidx.transition.PropertyValuesHolderUtils.ofPointF(o1, o0);
                    o0 = new api.android.animation.PropertyValuesHolder[] {(api.android.animation.PropertyValuesHolder) o0};
                    o9 = api.android.animation.ObjectAnimator.ofPropertyValuesHolder(o6, o0);
                    o11 = api.androidx.transition.ChangeBounds$10.$allocate();
                    o0 = o11;
                    o1 = self;
                    o2 = arg1;
                    o3 = o6;
                    o4 = o10;
                    i5 = i7;
                    ((api.androidx.transition.ChangeBounds$10) o0).$init(o1, o2, o3, o4, Float.intBitsToFloat(i5));
                    ((api.android.animation.Animator) o9).addListener(o11);
                    return o9;
                case 64:
                    return o0;
            }
        }
    }

    /** getResizeClip()Z */
    public static int getResizeClip(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.transition.ChangeBounds) self).mResizeClip;
        return i0;
    }

    /** getTransitionProperties()[Ljava/lang/String; */
    public static Object getTransitionProperties(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.transition.ChangeBounds.sTransitionProperties;
        return o0;
    }

    /** setResizeClip(Z)V */
    public static void setResizeClip(Object self, int arg1) throws Throwable {
        ((api.androidx.transition.ChangeBounds) self).mResizeClip = arg1;
        return;
    }
}
