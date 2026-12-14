package lowered.androidx.constraintlayout.helper.widget;

/** androidx.constraintlayout.helper.widget.Layer */
public final class Layer {
    public static final String TAG = "Layer";
    public boolean mApplyElevationOnAttach;
    public boolean mApplyVisibilityOnAttach;
    public float mComputedCenterX;
    public float mComputedCenterY;
    public float mComputedMaxX;
    public float mComputedMaxY;
    public float mComputedMinX;
    public float mComputedMinY;
    /** Landroidx/constraintlayout/widget/ConstraintLayout; */
    public Object mContainer;
    public float mGroupRotateAngle;
    public boolean mNeedBounds;
    public float mRotationCenterX;
    public float mRotationCenterY;
    public float mScaleX;
    public float mScaleY;
    public float mShiftX;
    public float mShiftY;
    /** [Landroid/view/View; */
    public Object[] mViews;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$init(arg1);
        iA1 = 0x7fc00000;
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mRotationCenterX = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mRotationCenterY = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mGroupRotateAngle = Float.intBitsToFloat(iA1);
        i0 = 0x3f800000;
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mScaleX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mScaleY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedCenterX = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedCenterY = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMaxX = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMaxY = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMinX = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMinY = Float.intBitsToFloat(iA1);
        iA1 = 1;
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mNeedBounds = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mViews = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mShiftX = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mShiftY = Float.intBitsToFloat(iA1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$init(arg1, arg2);
        iA1 = 0x7fc00000;
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mRotationCenterX = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mRotationCenterY = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mGroupRotateAngle = Float.intBitsToFloat(iA1);
        iA2 = 0x3f800000;
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mScaleX = Float.intBitsToFloat(iA2);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mScaleY = Float.intBitsToFloat(iA2);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedCenterX = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedCenterY = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMaxX = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMaxY = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMinX = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMinY = Float.intBitsToFloat(iA1);
        iA1 = 1;
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mNeedBounds = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mViews = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mShiftX = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mShiftY = Float.intBitsToFloat(iA1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$init(arg1, arg2, arg3);
        iA1 = 0x7fc00000;
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mRotationCenterX = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mRotationCenterY = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mGroupRotateAngle = Float.intBitsToFloat(iA1);
        iA2 = 0x3f800000;
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mScaleX = Float.intBitsToFloat(iA2);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mScaleY = Float.intBitsToFloat(iA2);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedCenterX = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedCenterY = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMaxX = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMaxY = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMinX = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMinY = Float.intBitsToFloat(iA1);
        iA1 = 1;
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mNeedBounds = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mViews = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mShiftX = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mShiftY = Float.intBitsToFloat(iA1);
        return;
    }

    /** reCacheViews()V */
    public static void reCacheViews(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Layer) self).mContainer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = ((api.androidx.constraintlayout.helper.widget.Layer) self).mViews;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    i1 = java.lang.reflect.Array.getLength(o1);
                    if (i1 == i0) { block = 7; continue; }
                case 6:
                    o0 = new api.android.view.View[i0];
                    ((api.androidx.constraintlayout.helper.widget.Layer) self).mViews = o0;
                case 7:
                    i0 = 0;
                    o0 = null;
                case 8:
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    if (i0 >= i1) { block = 10; continue; }
                case 9:
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds;
                    i1 = ((int[]) o1)[i0];
                    o2 = ((api.androidx.constraintlayout.helper.widget.Layer) self).mViews;
                    o3 = ((api.androidx.constraintlayout.helper.widget.Layer) self).mContainer;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) o3).getViewById(i1);
                    ((Object[]) o2)[i0] = o1;
                    i0 = i0 + 1;
                    block = 8; continue;
                case 10:
                    return;
            }
        }
    }

    /** transform()V */
    public static void transform(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Layer) self).mContainer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Layer) self).mViews;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.helper.widget.Layer) self).reCacheViews();
                case 4:
                    ((api.androidx.constraintlayout.helper.widget.Layer) self).calcCenters();
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mGroupRotateAngle);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    l0 = 0L;
                    block = 7; continue;
                case 6:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mGroupRotateAngle);
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l0)));
                case 7:
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l0)));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l0)));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mScaleX);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mScaleY);
                    i5 = Float.floatToRawIntBits(-Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i0));
                    i0 = 0;
                    o0 = null;
                case 8:
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    if (i0 >= i2) { block = 12; continue; }
                case 9:
                    o2 = ((api.androidx.constraintlayout.helper.widget.Layer) self).mViews;
                    o2 = ((Object[]) o2)[i0];
                    i6 = ((api.android.view.View) o2).getLeft();
                    i7 = ((api.android.view.View) o2).getRight();
                    i6 = i6 + i7;
                    i6 = i6 / 2;
                    i7 = ((api.android.view.View) o2).getTop();
                    i8 = ((api.android.view.View) o2).getBottom();
                    i7 = i7 + i8;
                    i7 = i7 / 2;
                    i6 = Float.floatToRawIntBits((float) i6);
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedCenterX);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i8));
                    i7 = Float.floatToRawIntBits((float) i7);
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedCenterY);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(i8));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i6));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i7));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) + Float.intBitsToFloat(i9));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(i6));
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mShiftX);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) + Float.intBitsToFloat(i9));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i1));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i7));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i9));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i7));
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mShiftY);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i7));
                    ((api.android.view.View) o2).setTranslationX(Float.intBitsToFloat(i8));
                    ((api.android.view.View) o2).setTranslationY(Float.intBitsToFloat(i6));
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mScaleY);
                    ((api.android.view.View) o2).setScaleY(Float.intBitsToFloat(i6));
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mScaleX);
                    ((api.android.view.View) o2).setScaleX(Float.intBitsToFloat(i6));
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mGroupRotateAngle);
                    i6 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i6));
                    if (i6 != 0) { block = 11; continue; }
                case 10:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mGroupRotateAngle);
                    ((api.android.view.View) o2).setRotation(Float.intBitsToFloat(i6));
                case 11:
                    i0 = i0 + 1;
                    block = 8; continue;
                case 12:
                    return;
            }
        }
    }

    /** applyLayoutFeaturesInConstraintSet(Landroidx/constraintlayout/widget/ConstraintLayout;)V */
    public static void applyLayoutFeaturesInConstraintSet(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).applyLayoutFeatures(arg1);
        return;
    }

    /** calcCenters()V */
    public static void calcCenters(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Layer) self).mContainer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.constraintlayout.helper.widget.Layer) self).mNeedBounds;
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedCenterX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedCenterY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mRotationCenterX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 10; continue; }
                case 7:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mRotationCenterY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mRotationCenterY);
                    ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedCenterY = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mRotationCenterX);
                    ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedCenterX = Float.intBitsToFloat(i0);
                    block = 19; continue;
                case 10:
                    o0 = ((api.androidx.constraintlayout.helper.widget.Layer) self).mContainer;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).getViews(o0);
                    i1 = 0;
                    o1 = null;
                    o2 = ((Object[]) o0)[i1];
                    i2 = ((api.android.view.View) o2).getLeft();
                    o3 = ((Object[]) o0)[i1];
                    i3 = ((api.android.view.View) o3).getTop();
                    o4 = ((Object[]) o0)[i1];
                    i4 = ((api.android.view.View) o4).getRight();
                    o5 = ((Object[]) o0)[i1];
                    i5 = ((api.android.view.View) o5).getBottom();
                case 11:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    if (i1 >= i6) { block = 13; continue; }
                case 12:
                    o6 = ((Object[]) o0)[i1];
                    i7 = ((api.android.view.View) o6).getLeft();
                    i2 = api.java.lang.Math.min(i2, i7);
                    i7 = ((api.android.view.View) o6).getTop();
                    i3 = api.java.lang.Math.min(i3, i7);
                    i7 = ((api.android.view.View) o6).getRight();
                    i4 = api.java.lang.Math.max(i4, i7);
                    i6 = ((api.android.view.View) o6).getBottom();
                    i5 = api.java.lang.Math.max(i5, i6);
                    i1 = i1 + 1;
                    block = 11; continue;
                case 13:
                    i0 = Float.floatToRawIntBits((float) i4);
                    ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMaxX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits((float) i5);
                    ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMaxY = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits((float) i2);
                    ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMinX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits((float) i3);
                    ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMinY = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mRotationCenterX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    i2 = i2 + i4;
                    i2 = i2 / 2;
                    i0 = Float.floatToRawIntBits((float) i2);
                    ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedCenterX = Float.intBitsToFloat(i0);
                    block = 16; continue;
                case 15:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mRotationCenterX);
                    ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedCenterX = Float.intBitsToFloat(i0);
                case 16:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mRotationCenterY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    i3 = i3 + i5;
                    i3 = i3 / 2;
                    i0 = Float.floatToRawIntBits((float) i3);
                    ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedCenterY = Float.intBitsToFloat(i0);
                    block = 19; continue;
                case 18:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mRotationCenterY);
                    ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedCenterY = Float.intBitsToFloat(i0);
                case 19:
                    return;
            }
        }
    }

    /** init(Landroid/util/AttributeSet;)V */
    public static void init(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$parent$init(arg1);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mUseViewMeasure = i0;
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    o1 = ((api.android.view.View) self).getContext();
                    o2 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout;
                    arg1 = ((api.android.content.Context) o1).obtainStyledAttributes(arg1, o2);
                    i1 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                case 2:
                    if (i0 >= i1) { block = 8; continue; }
                case 3:
                    i2 = ((api.android.content.res.TypedArray) arg1).getIndex(i0);
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_android_visibility;
                    i4 = 1;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    ((api.androidx.constraintlayout.helper.widget.Layer) self).mApplyVisibilityOnAttach = i4;
                    block = 7; continue;
                case 5:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_android_elevation;
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    ((api.androidx.constraintlayout.helper.widget.Layer) self).mApplyElevationOnAttach = i4;
                case 7:
                    i0 = i0 + 1;
                    block = 2; continue;
                case 8:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                case 9:
                    return;
            }
        }
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$parent$onAttachedToWindow();
                    o0 = ((api.android.view.View) self).getParent();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout.class);
                    ((api.androidx.constraintlayout.helper.widget.Layer) self).mContainer = o0;
                    i0 = ((api.androidx.constraintlayout.helper.widget.Layer) self).mApplyVisibilityOnAttach;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.helper.widget.Layer) self).mApplyElevationOnAttach;
                    if (i0 == 0) { block = 11; continue; }
                case 2:
                    i0 = ((api.android.view.View) self).getVisibility();
                    i1 = Float.floatToRawIntBits(((api.android.view.View) self).getElevation());
                    i2 = 0;
                    o2 = null;
                case 3:
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    if (i2 >= i3) { block = 11; continue; }
                case 4:
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds;
                    i3 = ((int[]) o3)[i2];
                    o4 = ((api.androidx.constraintlayout.helper.widget.Layer) self).mContainer;
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) o4).getViewById(i3);
                    if (o3 == null) { block = 10; continue; }
                case 5:
                    i4 = ((api.androidx.constraintlayout.helper.widget.Layer) self).mApplyVisibilityOnAttach;
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    ((api.android.view.View) o3).setVisibility(i0);
                case 7:
                    i4 = ((api.androidx.constraintlayout.helper.widget.Layer) self).mApplyElevationOnAttach;
                    if (i4 == 0) { block = 10; continue; }
                case 8:
                    i4 = 0;
                    o4 = null;
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i4));
                    if (i4 <= 0) { block = 10; continue; }
                case 9:
                    i4 = Float.floatToRawIntBits(((api.android.view.View) o3).getTranslationZ());
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i1));
                    ((api.android.view.View) o3).setTranslationZ(Float.intBitsToFloat(i4));
                case 10:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 11:
                    return;
            }
        }
    }

    /** setElevation(F)V */
    public static void setElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.android.view.View) self).$parent$setElevation(Float.intBitsToFloat(bits1));
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).applyLayoutFeatures();
        return;
    }

    /** setPivotX(F)V */
    public static void setPivotX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mRotationCenterX = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).transform();
        return;
    }

    /** setPivotY(F)V */
    public static void setPivotY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mRotationCenterY = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).transform();
        return;
    }

    /** setRotation(F)V */
    public static void setRotation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mGroupRotateAngle = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).transform();
        return;
    }

    /** setScaleX(F)V */
    public static void setScaleX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mScaleX = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).transform();
        return;
    }

    /** setScaleY(F)V */
    public static void setScaleY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mScaleY = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).transform();
        return;
    }

    /** setTranslationX(F)V */
    public static void setTranslationX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mShiftX = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).transform();
        return;
    }

    /** setTranslationY(F)V */
    public static void setTranslationY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mShiftY = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).transform();
        return;
    }

    /** setVisibility(I)V */
    public static void setVisibility(Object self, int arg1) throws Throwable {
        ((api.android.view.View) self).$parent$setVisibility(arg1);
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).applyLayoutFeatures();
        return;
    }

    /** updatePostLayout(Landroidx/constraintlayout/widget/ConstraintLayout;)V */
    public static void updatePostLayout(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        ((api.androidx.constraintlayout.helper.widget.Layer) self).reCacheViews();
        iA1 = 0x7fc00000;
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedCenterX = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedCenterY = Float.intBitsToFloat(iA1);
        arg1 = ((api.android.view.View) self).getLayoutParams();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
        arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).getConstraintWidget();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setWidth(i0);
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setHeight(i0);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).calcCenters();
        iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMinX);
        iA1 = (int) Float.intBitsToFloat(iA1);
        i0 = ((api.android.view.View) self).getPaddingLeft();
        iA1 = iA1 - i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMinY);
        i0 = (int) Float.intBitsToFloat(i0);
        i1 = ((api.android.view.View) self).getPaddingTop();
        i0 = i0 - i1;
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMaxX);
        i1 = (int) Float.intBitsToFloat(i1);
        i2 = ((api.android.view.View) self).getPaddingRight();
        i1 = i1 + i2;
        i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mComputedMaxY);
        i2 = (int) Float.intBitsToFloat(i2);
        i3 = ((api.android.view.View) self).getPaddingBottom();
        i2 = i2 + i3;
        ((api.android.view.View) self).layout(iA1, i0, i1, i2);
        ((api.androidx.constraintlayout.helper.widget.Layer) self).transform();
        return;
    }

    /** updatePreDraw(Landroidx/constraintlayout/widget/ConstraintLayout;)V */
    public static void updatePreDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.helper.widget.Layer) self).mContainer = arg1;
                    iA1 = Float.floatToRawIntBits(((api.android.view.View) self).getRotation());
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.helper.widget.Layer) self).mGroupRotateAngle);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    ((api.androidx.constraintlayout.helper.widget.Layer) self).mGroupRotateAngle = Float.intBitsToFloat(iA1);
                    block = 4; continue;
                case 3:
                    ((api.androidx.constraintlayout.helper.widget.Layer) self).mGroupRotateAngle = Float.intBitsToFloat(iA1);
                case 4:
                    return;
            }
        }
    }
}
