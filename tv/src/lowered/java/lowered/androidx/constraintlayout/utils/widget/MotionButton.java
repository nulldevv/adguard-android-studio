package lowered.androidx.constraintlayout.utils.widget;

/** MotionButton.java (androidx.constraintlayout.utils.widget.MotionButton) */
public final class MotionButton {
    /** Landroid/graphics/Path; */
    public Object mPath;
    /** Landroid/graphics/RectF; */
    public Object mRect;
    public float mRound;
    public float mRoundPercent;
    /** Landroid/view/ViewOutlineProvider; */
    public Object mViewOutlineProvider;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.widget.AppCompatButton) self).$init(arg1);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRoundPercent = Float.intBitsToFloat(i0);
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRound = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.utils.widget.MotionButton) self).init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.widget.AppCompatButton) self).$init(arg1, arg2);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRoundPercent = Float.intBitsToFloat(i0);
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRound = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.utils.widget.MotionButton) self).init(arg1, arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        ((api.androidx.appcompat.widget.AppCompatButton) self).$init(arg1, arg2, arg3);
        arg3 = 0;
        oA3 = null;
        ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRoundPercent = Float.intBitsToFloat(arg3);
        arg3 = 0x7fc00000;
        ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRound = Float.intBitsToFloat(arg3);
        ((api.androidx.constraintlayout.utils.widget.MotionButton) self).init(arg1, arg2);
        return;
    }

    /** access$000(Landroidx/constraintlayout/utils/widget/MotionButton;)F */
    public static float access$000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionButton) arg1).mRoundPercent);
        return Float.intBitsToFloat(iA0);
    }

    /** access$100(Landroidx/constraintlayout/utils/widget/MotionButton;)F */
    public static float access$100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionButton) arg1).mRound);
        return Float.intBitsToFloat(iA0);
    }

    /** init(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void init(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 0;
                    arg1 = null;
                    ((api.android.view.View) self).setPadding(iA1, iA1, iA1, iA1);
                    if (arg2 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = api.androidx.constraintlayout.widget.R$styleable.ImageFilterView;
                    arg2 = ((api.android.content.Context) o0).obtainStyledAttributes(arg2, o1);
                    i0 = ((api.android.content.res.TypedArray) arg2).getIndexCount();
                case 2:
                    if (iA1 >= i0) { block = 8; continue; }
                case 3:
                    i1 = ((api.android.content.res.TypedArray) arg2).getIndex(iA1);
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ImageFilterView_round;
                    i3 = 0;
                    o3 = null;
                    if (i1 != i2) { block = 5; continue; }
                case 4:
                    i1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getDimension(i1, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.utils.widget.MotionButton) self).setRound(Float.intBitsToFloat(i1));
                    block = 7; continue;
                case 5:
                    i2 = api.androidx.constraintlayout.widget.R$styleable.ImageFilterView_roundPercent;
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    i1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getFloat(i1, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.utils.widget.MotionButton) self).setRoundPercent(Float.intBitsToFloat(i1));
                case 7:
                    iA1 = iA1 + 1;
                    block = 2; continue;
                case 8:
                    ((api.android.content.res.TypedArray) arg2).recycle();
                case 9:
                    return;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        ((api.android.view.View) self).$parent$draw(arg1);
        return;
    }

    /** getRound()F */
    public static float getRound(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRound);
        return Float.intBitsToFloat(i0);
    }

    /** getRoundPercent()F */
    public static float getRoundPercent(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRoundPercent);
        return Float.intBitsToFloat(i0);
    }

    /** setRound(F)V */
    public static void setRound(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRound = Float.intBitsToFloat(bits1);
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRoundPercent);
                    i0 = -1082130432;
                    ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRoundPercent = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.utils.widget.MotionButton) self).setRoundPercent(Float.intBitsToFloat(bits1));
                    return;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRound);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = i2;
                    block = 5; continue;
                case 4:
                    i0 = i1;
                case 5:
                    ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRound = Float.intBitsToFloat(bits1);
                    i3 = 0;
                    o3 = null;
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i3));
                    if (bits1 == 0) { block = 13; continue; }
                case 6:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mPath;
                    if (oA1 != null) { block = 8; continue; }
                case 7:
                    oA1 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) oA1).$init();
                    ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mPath = oA1;
                case 8:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRect;
                    if (oA1 != null) { block = 10; continue; }
                case 9:
                    oA1 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) oA1).$init();
                    ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRect = oA1;
                case 10:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mViewOutlineProvider;
                    if (oA1 != null) { block = 12; continue; }
                case 11:
                    oA1 = api.androidx.constraintlayout.utils.widget.MotionButton$2.$allocate();
                    ((api.androidx.constraintlayout.utils.widget.MotionButton$2) oA1).$init(self);
                    ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mViewOutlineProvider = oA1;
                    ((api.android.view.View) self).setOutlineProvider(oA1);
                case 12:
                    ((api.android.view.View) self).setClipToOutline(i2);
                    bits1 = ((api.android.view.View) self).getWidth();
                    i1 = ((api.android.view.View) self).getHeight();
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRect;
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.RectF) o2).set(Float.intBitsToFloat(i3), Float.intBitsToFloat(i3), Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mPath;
                    ((api.android.graphics.Path) oA1).reset();
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mPath;
                    o1 = ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRect;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRound);
                    o3 = api.android.graphics.Path$Direction.CW;
                    ((api.android.graphics.Path) oA1).addRoundRect(o1, Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), o3);
                    block = 14; continue;
                case 13:
                    ((api.android.view.View) self).setClipToOutline(i1);
                case 14:
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    ((api.android.view.View) self).invalidateOutline();
                case 16:
                    return;
            }
        }
    }

    /** setRoundPercent(F)V */
    public static void setRoundPercent(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o1 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRoundPercent);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = i2;
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRoundPercent = Float.intBitsToFloat(bits1);
                    i3 = 0;
                    o3 = null;
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i3));
                    if (bits1 == 0) { block = 11; continue; }
                case 4:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mPath;
                    if (oA1 != null) { block = 6; continue; }
                case 5:
                    oA1 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) oA1).$init();
                    ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mPath = oA1;
                case 6:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRect;
                    if (oA1 != null) { block = 8; continue; }
                case 7:
                    oA1 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) oA1).$init();
                    ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRect = oA1;
                case 8:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mViewOutlineProvider;
                    if (oA1 != null) { block = 10; continue; }
                case 9:
                    oA1 = api.androidx.constraintlayout.utils.widget.MotionButton$1.$allocate();
                    ((api.androidx.constraintlayout.utils.widget.MotionButton$1) oA1).$init(self);
                    ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mViewOutlineProvider = oA1;
                    ((api.android.view.View) self).setOutlineProvider(oA1);
                case 10:
                    ((api.android.view.View) self).setClipToOutline(i2);
                    bits1 = ((api.android.view.View) self).getWidth();
                    i1 = ((api.android.view.View) self).getHeight();
                    i2 = api.java.lang.Math.min(bits1, i1);
                    i2 = Float.floatToRawIntBits((float) i2);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRoundPercent);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i4));
                    i4 = 0x40000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i4));
                    o4 = ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRect;
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.RectF) o4).set(Float.intBitsToFloat(i3), Float.intBitsToFloat(i3), Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mPath;
                    ((api.android.graphics.Path) oA1).reset();
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mPath;
                    o1 = ((api.androidx.constraintlayout.utils.widget.MotionButton) self).mRect;
                    o3 = api.android.graphics.Path$Direction.CW;
                    ((api.android.graphics.Path) oA1).addRoundRect(o1, Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), o3);
                    block = 12; continue;
                case 11:
                    ((api.android.view.View) self).setClipToOutline(i1);
                case 12:
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    ((api.android.view.View) self).invalidateOutline();
                case 14:
                    return;
            }
        }
    }
}
