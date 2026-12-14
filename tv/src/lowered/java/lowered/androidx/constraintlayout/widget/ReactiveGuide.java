package lowered.androidx.constraintlayout.widget;

/** androidx.constraintlayout.widget.ReactiveGuide */
public final class ReactiveGuide {
    public boolean mAnimateChange;
    public boolean mApplyToAllConstraintSets;
    public int mApplyToConstraintSetId;
    public int mAttributeId;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.android.view.View) self).$init(arg1);
        iA1 = -1;
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAttributeId = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAnimateChange = iA1;
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mApplyToConstraintSetId = iA1;
        iA1 = 1;
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mApplyToAllConstraintSets = iA1;
        iA1 = 8;
        ((api.android.view.View) self).$parent$setVisibility(iA1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).init(arg1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.android.view.View) self).$init(arg1, arg2);
        iA1 = -1;
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAttributeId = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAnimateChange = iA1;
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mApplyToConstraintSetId = iA1;
        iA1 = 1;
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mApplyToAllConstraintSets = iA1;
        iA1 = 8;
        ((api.android.view.View) self).$parent$setVisibility(iA1);
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).init(arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.android.view.View) self).$init(arg1, arg2, arg3);
        iA1 = -1;
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAttributeId = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAnimateChange = iA1;
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mApplyToConstraintSetId = iA1;
        iA1 = 1;
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mApplyToAllConstraintSets = iA1;
        iA1 = 8;
        ((api.android.view.View) self).$parent$setVisibility(iA1);
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).init(arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        ((api.android.view.View) self).$init(arg1, arg2, arg3);
        iA1 = -1;
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAttributeId = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAnimateChange = iA1;
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mApplyToConstraintSetId = iA1;
        iA1 = 1;
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mApplyToAllConstraintSets = iA1;
        iA1 = 8;
        ((api.android.view.View) self).$parent$setVisibility(iA1);
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).init(arg2);
        return;
    }

    /** changeValue(IILandroidx/constraintlayout/motion/widget/MotionLayout;I)V */
    public static void changeValue(Object self, int arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg3).getConstraintSet(arg4);
        ((api.androidx.constraintlayout.widget.ConstraintSet) o0).setGuidelineEnd(arg2, arg1);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg3).updateState(arg4, o0);
        return;
    }

    /** init(Landroid/util/AttributeSet;)V */
    public static void init(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 13; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_ReactiveGuide;
                    arg1 = ((api.android.content.Context) o0).obtainStyledAttributes(arg1, o1);
                    i0 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 12; continue; }
                case 3:
                    i2 = ((api.android.content.res.TypedArray) arg1).getIndex(i1);
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_ReactiveGuide_reactiveGuide_valueId;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    i3 = ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAttributeId;
                    i2 = ((api.android.content.res.TypedArray) arg1).getResourceId(i2, i3);
                    ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAttributeId = i2;
                    block = 11; continue;
                case 5:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_ReactiveGuide_reactiveGuide_animateChange;
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    i3 = ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAnimateChange;
                    i2 = ((api.android.content.res.TypedArray) arg1).getBoolean(i2, i3);
                    ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAnimateChange = i2;
                    block = 11; continue;
                case 7:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_ReactiveGuide_reactiveGuide_applyToConstraintSet;
                    if (i2 != i3) { block = 9; continue; }
                case 8:
                    i3 = ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mApplyToConstraintSetId;
                    i2 = ((api.android.content.res.TypedArray) arg1).getResourceId(i2, i3);
                    ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mApplyToConstraintSetId = i2;
                    block = 11; continue;
                case 9:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_ReactiveGuide_reactiveGuide_applyToAllConstraintSets;
                    if (i2 != i3) { block = 11; continue; }
                case 10:
                    i3 = ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mApplyToAllConstraintSets;
                    i2 = ((api.android.content.res.TypedArray) arg1).getBoolean(i2, i3);
                    ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mApplyToAllConstraintSets = i2;
                case 11:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 12:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                case 13:
                    iA1 = ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAttributeId;
                    i0 = -1;
                    if (iA1 == i0) { block = 15; continue; }
                case 14:
                    arg1 = api.androidx.constraintlayout.widget.ConstraintLayout.getSharedValues();
                    i0 = ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAttributeId;
                    ((api.androidx.constraintlayout.widget.SharedValues) arg1).addListener(i0, self);
                case 15:
                    return;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        return;
    }

    /** getApplyToConstraintSetId()I */
    public static int getApplyToConstraintSetId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mApplyToConstraintSetId;
        return i0;
    }

    /** getAttributeId()I */
    public static int getAttributeId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAttributeId;
        return i0;
    }

    /** isAnimatingChange()Z */
    public static int isAnimatingChange(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAnimateChange;
        return i0;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        ((api.android.view.View) self).setMeasuredDimension(arg1, arg1);
        return;
    }

    /** onNewValue(III)V */
    public static void onNewValue(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.ReactiveGuide) self).setGuidelineBegin(arg2);
                    arg1 = ((api.android.view.View) self).getId();
                    if (arg1 > 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA3 = ((api.android.view.View) self).getParent();
                    arg3 = (oA3 instanceof api.androidx.constraintlayout.motion.widget.MotionLayout ? 1 : 0);
                    if (arg3 == 0) { block = 18; continue; }
                case 3:
                    oA3 = ((api.android.view.View) self).getParent();
                    oA3 = bridge.Runtime.cast(oA3, api.androidx.constraintlayout.motion.widget.MotionLayout.class);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) oA3).getCurrentState();
                    i1 = ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mApplyToConstraintSetId;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i0 = i1;
                case 5:
                    i1 = ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAnimateChange;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 13; continue; }
                case 6:
                    i1 = ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mApplyToAllConstraintSets;
                    if (i1 == 0) { block = 12; continue; }
                case 7:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) oA3).getConstraintSetIds();
                case 8:
                    i3 = java.lang.reflect.Array.getLength(o1);
                    if (i2 >= i3) { block = 12; continue; }
                case 9:
                    i3 = ((int[]) o1)[i2];
                    if (i3 == i0) { block = 11; continue; }
                case 10:
                    ((api.androidx.constraintlayout.widget.ReactiveGuide) self).changeValue(arg2, arg1, oA3, i3);
                case 11:
                    i2 = i2 + 1;
                    block = 8; continue;
                case 12:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) oA3).cloneConstraintSet(i0);
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o1).setGuidelineEnd(arg1, arg2);
                    arg1 = 1000;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) oA3).updateStateAnimate(i0, o1, arg1);
                    block = 18; continue;
                case 13:
                    i1 = ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mApplyToAllConstraintSets;
                    if (i1 == 0) { block = 17; continue; }
                case 14:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) oA3).getConstraintSetIds();
                case 15:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i2 >= i1) { block = 18; continue; }
                case 16:
                    i1 = ((int[]) o0)[i2];
                    ((api.androidx.constraintlayout.widget.ReactiveGuide) self).changeValue(arg2, arg1, oA3, i1);
                    i2 = i2 + 1;
                    block = 15; continue;
                case 17:
                    ((api.androidx.constraintlayout.widget.ReactiveGuide) self).changeValue(arg2, arg1, oA3, i0);
                case 18:
                    return;
            }
        }
    }

    /** setAnimateChange(Z)V */
    public static void setAnimateChange(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAnimateChange = arg1;
        return;
    }

    /** setApplyToConstraintSetId(I)V */
    public static void setApplyToConstraintSetId(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mApplyToConstraintSetId = arg1;
        return;
    }

    /** setAttributeId(I)V */
    public static void setAttributeId(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.widget.ConstraintLayout.getSharedValues();
                    i1 = ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAttributeId;
                    i2 = -1;
                    if (i1 == i2) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.widget.SharedValues) o0).removeListener(i1, self);
                case 2:
                    ((api.androidx.constraintlayout.widget.ReactiveGuide) self).mAttributeId = arg1;
                    if (arg1 == i2) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.widget.SharedValues) o0).addListener(arg1, self);
                case 4:
                    return;
            }
        }
    }

    /** setGuidelineBegin(I)V */
    public static void setGuidelineBegin(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).guideBegin = arg1;
        ((api.android.view.View) self).setLayoutParams(o0);
        return;
    }

    /** setGuidelineEnd(I)V */
    public static void setGuidelineEnd(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).guideEnd = arg1;
        ((api.android.view.View) self).setLayoutParams(o0);
        return;
    }

    /** setGuidelinePercent(F)V */
    public static void setGuidelinePercent(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.android.view.View) self).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
        ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).guidePercent = Float.intBitsToFloat(bits1);
        ((api.android.view.View) self).setLayoutParams(o0);
        return;
    }

    /** setVisibility(I)V */
    public static void setVisibility(Object self, int arg1) throws Throwable {
        return;
    }
}
