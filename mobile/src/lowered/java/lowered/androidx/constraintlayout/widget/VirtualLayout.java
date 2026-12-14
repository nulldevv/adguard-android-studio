package lowered.androidx.constraintlayout.widget;

/** androidx.constraintlayout.widget.VirtualLayout */
public final class VirtualLayout {
    public boolean mApplyElevationOnAttach;
    public boolean mApplyVisibilityOnAttach;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$init(arg1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$init(arg1, arg2, arg3);
        return;
    }

    /** applyLayoutFeaturesInConstraintSet(Landroidx/constraintlayout/widget/ConstraintLayout;)V */
    public static void applyLayoutFeaturesInConstraintSet(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).applyLayoutFeatures(arg1);
        return;
    }

    /** init(Landroid/util/AttributeSet;)V */
    public static void init(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$parent$init(arg1);
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout;
                    arg1 = ((api.android.content.Context) o0).obtainStyledAttributes(arg1, o1);
                    i0 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 8; continue; }
                case 3:
                    i2 = ((api.android.content.res.TypedArray) arg1).getIndex(i1);
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_android_visibility;
                    i4 = 1;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    ((api.androidx.constraintlayout.widget.VirtualLayout) self).mApplyVisibilityOnAttach = i4;
                    block = 7; continue;
                case 5:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_Layout_android_elevation;
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    ((api.androidx.constraintlayout.widget.VirtualLayout) self).mApplyElevationOnAttach = i4;
                case 7:
                    i1 = i1 + 1;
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
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.ConstraintHelper) self).$parent$onAttachedToWindow();
                    i0 = ((api.androidx.constraintlayout.widget.VirtualLayout) self).mApplyVisibilityOnAttach;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.widget.VirtualLayout) self).mApplyElevationOnAttach;
                    if (i0 == 0) { block = 12; continue; }
                case 2:
                    o0 = ((api.android.view.View) self).getParent();
                    i1 = (o0 instanceof api.androidx.constraintlayout.widget.ConstraintLayout ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout.class);
                    i1 = ((api.android.view.View) self).getVisibility();
                    i2 = Float.floatToRawIntBits(((api.android.view.View) self).getElevation());
                    i3 = 0;
                    o3 = null;
                case 4:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mCount;
                    if (i3 >= i4) { block = 12; continue; }
                case 5:
                    o4 = ((api.androidx.constraintlayout.widget.ConstraintHelper) self).mIds;
                    i4 = ((int[]) o4)[i3];
                    o4 = ((api.androidx.constraintlayout.widget.ConstraintLayout) o0).getViewById(i4);
                    if (o4 == null) { block = 11; continue; }
                case 6:
                    i5 = ((api.androidx.constraintlayout.widget.VirtualLayout) self).mApplyVisibilityOnAttach;
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    ((api.android.view.View) o4).setVisibility(i1);
                case 8:
                    i5 = ((api.androidx.constraintlayout.widget.VirtualLayout) self).mApplyElevationOnAttach;
                    if (i5 == 0) { block = 11; continue; }
                case 9:
                    i5 = 0;
                    o5 = null;
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i5));
                    if (i5 <= 0) { block = 11; continue; }
                case 10:
                    i5 = Float.floatToRawIntBits(((api.android.view.View) o4).getTranslationZ());
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i2));
                    ((api.android.view.View) o4).setTranslationZ(Float.intBitsToFloat(i5));
                case 11:
                    i3 = i3 + 1;
                    block = 4; continue;
                case 12:
                    return;
            }
        }
    }

    /** onMeasure(Landroidx/constraintlayout/core/widgets/VirtualLayout;II)V */
    public static void onMeasure(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        return;
    }

    /** setElevation(F)V */
    public static void setElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.android.view.View) self).$parent$setElevation(Float.intBitsToFloat(bits1));
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).applyLayoutFeatures();
        return;
    }

    /** setVisibility(I)V */
    public static void setVisibility(Object self, int arg1) throws Throwable {
        ((api.android.view.View) self).$parent$setVisibility(arg1);
        ((api.androidx.constraintlayout.widget.ConstraintHelper) self).applyLayoutFeatures();
        return;
    }
}
