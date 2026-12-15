package lowered.androidx.cardview.widget;

/** RoundRectDrawableWithShadow.java (androidx.cardview.widget.RoundRectDrawableWithShadow) */
public final class RoundRectDrawableWithShadow {
    public static final double COS_45 = 0x0.0p+0d;
    public static final float SHADOW_MULTIPLIER = 0x1.8000000000000p+0f;
    /** Landroidx/cardview/widget/RoundRectDrawableWithShadow$RoundRectHelper; */
    public static Object sRoundRectHelper;
    public boolean mAddPaddingForCorners;
    /** Landroid/content/res/ColorStateList; */
    public Object mBackground;
    /** Landroid/graphics/RectF; */
    public Object mCardBounds;
    public float mCornerRadius;
    /** Landroid/graphics/Paint; */
    public Object mCornerShadowPaint;
    /** Landroid/graphics/Path; */
    public Object mCornerShadowPath;
    public boolean mDirty;
    /** Landroid/graphics/Paint; */
    public Object mEdgeShadowPaint;
    public int mInsetShadow;
    /** Landroid/graphics/Paint; */
    public Object mPaint;
    public boolean mPrintedShadowClipWarning;
    public float mRawMaxShadowSize;
    public float mRawShadowSize;
    public int mShadowEndColor;
    public float mShadowSize;
    public int mShadowStartColor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        long l0 = 0L;
        l0 = 4631530004285489152L;
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l0)));
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l0)));
        api.androidx.cardview.widget.RoundRectDrawableWithShadow.COS_45 = Double.longBitsToDouble(l0);
        return;
    }

    /** <init>(Landroid/content/res/Resources;Landroid/content/res/ColorStateList;FFF)V */
    public static void initialize(Object self, Object arg1, Object arg2, float arg3, float arg4, float arg5) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        ((api.android.graphics.drawable.Drawable) self).$init();
        i0 = 1;
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mDirty = i0;
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mAddPaddingForCorners = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mPrintedShadowClipWarning = i0;
        i1 = api.androidx.cardview.R$color.cardview_shadow_start_color;
        i1 = ((api.android.content.res.Resources) arg1).getColor(i1);
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mShadowStartColor = i1;
        i1 = api.androidx.cardview.R$color.cardview_shadow_end_color;
        i1 = ((api.android.content.res.Resources) arg1).getColor(i1);
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mShadowEndColor = i1;
        i1 = api.androidx.cardview.R$dimen.cardview_compat_inset_shadow;
        iA1 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(i1);
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mInsetShadow = iA1;
        arg1 = api.android.graphics.Paint.$allocate();
        i1 = 5;
        ((api.android.graphics.Paint) arg1).$init(i1);
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mPaint = arg1;
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).setBackground(arg2);
        arg1 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) arg1).$init(i1);
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerShadowPaint = arg1;
        arg2 = api.android.graphics.Paint$Style.FILL;
        ((api.android.graphics.Paint) arg1).setStyle(arg2);
        iA1 = 0x3f000000;
        bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) + Float.intBitsToFloat(iA1));
        iA1 = (int) Float.intBitsToFloat(bits3);
        iA1 = Float.floatToRawIntBits((float) iA1);
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerRadius = Float.intBitsToFloat(iA1);
        arg1 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) arg1).$init();
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCardBounds = arg1;
        arg1 = api.android.graphics.Paint.$allocate();
        arg2 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerShadowPaint;
        ((api.android.graphics.Paint) arg1).$init(arg2);
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mEdgeShadowPaint = arg1;
        ((api.android.graphics.Paint) arg1).setAntiAlias(i0);
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).setShadowSize(Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits5));
        return;
    }

    /** buildComponents(Landroid/graphics/Rect;)V */
    public static void buildComponents(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mRawMaxShadowSize);
        i1 = 0x3fc00000;
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
        o2 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCardBounds;
        i3 = ((api.android.graphics.Rect) arg1).left;
        i3 = Float.floatToRawIntBits((float) i3);
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i0));
        i4 = ((api.android.graphics.Rect) arg1).top;
        i4 = Float.floatToRawIntBits((float) i4);
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i1));
        i5 = ((api.android.graphics.Rect) arg1).right;
        i5 = Float.floatToRawIntBits((float) i5);
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i0));
        iA1 = ((api.android.graphics.Rect) arg1).bottom;
        iA1 = Float.floatToRawIntBits((float) iA1);
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i1));
        ((api.android.graphics.RectF) o2).set(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(iA1));
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).buildShadowCorners();
        return;
    }

    /** buildShadowCorners()V */
    public static void buildShadowCorners(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null, o19 = null, o20 = null, o21 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = 3;
                    i2 = 0;
                    o2 = null;
                    o3 = api.android.graphics.RectF.$allocate();
                    i4 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mCornerRadius);
                    i5 = Float.floatToRawIntBits(-Float.intBitsToFloat(i4));
                    i6 = Float.floatToRawIntBits(-Float.intBitsToFloat(i4));
                    ((api.android.graphics.RectF) o3).$init(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i4), Float.intBitsToFloat(i4));
                    o4 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o4).$init(o3);
                    i5 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mShadowSize);
                    i6 = Float.floatToRawIntBits(-Float.intBitsToFloat(i5));
                    i5 = Float.floatToRawIntBits(-Float.intBitsToFloat(i5));
                    ((api.android.graphics.RectF) o4).inset(Float.intBitsToFloat(i6), Float.intBitsToFloat(i5));
                    o5 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mCornerShadowPath;
                    if (o5 != null) { block = 2; continue; }
                case 1:
                    o5 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o5).$init();
                    ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mCornerShadowPath = o5;
                    block = 3; continue;
                case 2:
                    ((api.android.graphics.Path) o5).reset();
                case 3:
                    o5 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mCornerShadowPath;
                    o6 = api.android.graphics.Path$FillType.EVEN_ODD;
                    ((api.android.graphics.Path) o5).setFillType(o6);
                    o5 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mCornerShadowPath;
                    i6 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mCornerRadius);
                    i6 = Float.floatToRawIntBits(-Float.intBitsToFloat(i6));
                    i7 = 0;
                    o7 = null;
                    ((api.android.graphics.Path) o5).moveTo(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    o5 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mCornerShadowPath;
                    i6 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mShadowSize);
                    i6 = Float.floatToRawIntBits(-Float.intBitsToFloat(i6));
                    ((api.android.graphics.Path) o5).rLineTo(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    o5 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mCornerShadowPath;
                    i6 = 0x43340000;
                    i8 = 0x42b40000;
                    ((api.android.graphics.Path) o5).arcTo(o4, Float.intBitsToFloat(i6), Float.intBitsToFloat(i8), i2);
                    o4 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mCornerShadowPath;
                    i5 = 0x43870000;
                    i6 = -1028390912;
                    ((api.android.graphics.Path) o4).arcTo(o3, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i2);
                    o3 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mCornerShadowPath;
                    ((api.android.graphics.Path) o3).close();
                    i3 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mCornerRadius);
                    i4 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mShadowSize);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i4));
                    o4 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mCornerShadowPaint;
                    o5 = api.android.graphics.RadialGradient.$allocate();
                    i6 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mCornerRadius);
                    i8 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mShadowSize);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i8));
                    i6 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mShadowStartColor;
                    i8 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mShadowEndColor;
                    o12 = new int[] {i6, i6, i8};
                    i6 = 0x3f800000;
                    o13 = new float[i1];
                    ((float[]) o13)[i2] = Float.intBitsToFloat(i7);
                    i7 = 1;
                    ((float[]) o13)[i7] = Float.intBitsToFloat(i3);
                    i3 = 2;
                    ((float[]) o13)[i3] = Float.intBitsToFloat(i6);
                    o21 = api.android.graphics.Shader$TileMode.CLAMP;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o8 = o5;
                    o14 = o21;
                    ((api.android.graphics.RadialGradient) o8).$init(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), o12, o13, o14);
                    ((api.android.graphics.Paint) o4).setShader(o5);
                    o3 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mEdgeShadowPaint;
                    o4 = api.android.graphics.LinearGradient.$allocate();
                    i5 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mCornerRadius);
                    i6 = Float.floatToRawIntBits(-Float.intBitsToFloat(i5));
                    i7 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mShadowSize);
                    i16 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i7));
                    i5 = Float.floatToRawIntBits(-Float.intBitsToFloat(i5));
                    i18 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i7));
                    i5 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mShadowStartColor;
                    i6 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mShadowEndColor;
                    o19 = new int[] {i5, i5, i6};
                    o1 = new float[i1];
                    ((float[]) o1)[0] = Float.intBitsToFloat(0);
                    ((float[]) o1)[1] = Float.intBitsToFloat(1056964608);
                    ((float[]) o1)[2] = Float.intBitsToFloat(1065353216);
                    i15 = 0;
                    o15 = null;
                    i17 = 0;
                    o17 = null;
                    o14 = o4;
                    o20 = o1;
                    ((api.android.graphics.LinearGradient) o14).$init(Float.intBitsToFloat(i15), Float.intBitsToFloat(i16), Float.intBitsToFloat(i17), Float.intBitsToFloat(i18), o19, o20, o21);
                    ((api.android.graphics.Paint) o3).setShader(o4);
                    o1 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) o0).mEdgeShadowPaint;
                    ((api.android.graphics.Paint) o1).setAntiAlias(i2);
                    return;
            }
        }
    }

    /** calculateHorizontalPadding(FFZ)F */
    public static float calculateHorizontalPadding(float arg1, float arg2, int arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        long l0 = 0L, l2 = 0L, l4 = 0L, lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits0));
                    l2 = 4607182418800017408L;
                    l4 = Double.doubleToRawLongBits(api.androidx.cardview.widget.RoundRectDrawableWithShadow.COS_45);
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l4));
                    lA0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(lA0));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l2));
                    bits0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                case 2:
                    return Float.intBitsToFloat(bits0);
            }
        }
    }

    /** calculateVerticalPadding(FFZ)F */
    public static float calculateVerticalPadding(float arg1, float arg2, int arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int i0 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x3fc00000;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(i0));
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits0));
                    l2 = 4607182418800017408L;
                    l4 = Double.doubleToRawLongBits(api.androidx.cardview.widget.RoundRectDrawableWithShadow.COS_45);
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l4));
                    lA0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(lA0));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l2));
                    bits0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    return Float.intBitsToFloat(bits0);
                case 2:
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(i0));
                    return Float.intBitsToFloat(bits0);
            }
        }
    }

    /** drawShadow(Landroid/graphics/Canvas;)V */
    public static void drawShadow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerRadius);
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mShadowSize);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    i2 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mInsetShadow;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mRawShadowSize);
                    i3 = 0x40000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i2));
                    o2 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCardBounds;
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o2).width());
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i9));
                    i3 = 0;
                    o3 = null;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    i2 = i5;
                    block = 3; continue;
                case 2:
                    i2 = i4;
                case 3:
                    o6 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCardBounds;
                    i6 = Float.floatToRawIntBits(((api.android.graphics.RectF) o6).height());
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i9));
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(i3));
                    if (i3 <= 0) { block = 5; continue; }
                case 4:
                    i10 = i5;
                    block = 6; continue;
                case 5:
                    i10 = i4;
                case 6:
                    i11 = ((api.android.graphics.Canvas) arg1).save();
                    o3 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCardBounds;
                    i4 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).left);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).top);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i0));
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i4), Float.intBitsToFloat(i3));
                    o3 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerShadowPath;
                    o4 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerShadowPaint;
                    ((api.android.graphics.Canvas) arg1).drawPath(o3, o4);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o3 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCardBounds;
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).width());
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i9));
                    i3 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerRadius);
                    i7 = Float.floatToRawIntBits(-Float.intBitsToFloat(i3));
                    o8 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mEdgeShadowPaint;
                    i4 = 0;
                    o4 = null;
                    o3 = arg1;
                    i5 = i1;
                    ((api.android.graphics.Canvas) o3).drawRect(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), o8);
                case 8:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i11);
                    i11 = ((api.android.graphics.Canvas) arg1).save();
                    o3 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCardBounds;
                    i4 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).right);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).bottom);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i0));
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i4), Float.intBitsToFloat(i3));
                    i3 = 0x43340000;
                    ((api.android.graphics.Canvas) arg1).rotate(Float.intBitsToFloat(i3));
                    o3 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerShadowPath;
                    o4 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerShadowPaint;
                    ((api.android.graphics.Canvas) arg1).drawPath(o3, o4);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCardBounds;
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o2).width());
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i9));
                    i2 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerRadius);
                    i2 = Float.floatToRawIntBits(-Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mShadowSize);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    o8 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mEdgeShadowPaint;
                    i4 = 0;
                    o4 = null;
                    o3 = arg1;
                    i5 = i1;
                    ((api.android.graphics.Canvas) o3).drawRect(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), o8);
                case 10:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i11);
                    i2 = ((api.android.graphics.Canvas) arg1).save();
                    o3 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCardBounds;
                    i4 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).left);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).bottom);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i0));
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i4), Float.intBitsToFloat(i3));
                    i3 = 0x43870000;
                    ((api.android.graphics.Canvas) arg1).rotate(Float.intBitsToFloat(i3));
                    o3 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerShadowPath;
                    o4 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerShadowPaint;
                    ((api.android.graphics.Canvas) arg1).drawPath(o3, o4);
                    if (i10 == 0) { block = 12; continue; }
                case 11:
                    o3 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCardBounds;
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).height());
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i9));
                    i3 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerRadius);
                    i7 = Float.floatToRawIntBits(-Float.intBitsToFloat(i3));
                    o8 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mEdgeShadowPaint;
                    i4 = 0;
                    o4 = null;
                    o3 = arg1;
                    i5 = i1;
                    ((api.android.graphics.Canvas) o3).drawRect(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), o8);
                case 12:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i2);
                    i2 = ((api.android.graphics.Canvas) arg1).save();
                    o3 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCardBounds;
                    i4 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).right);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).top);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i0));
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i4), Float.intBitsToFloat(i3));
                    i0 = 0x42b40000;
                    ((api.android.graphics.Canvas) arg1).rotate(Float.intBitsToFloat(i0));
                    o0 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerShadowPath;
                    o3 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerShadowPaint;
                    ((api.android.graphics.Canvas) arg1).drawPath(o0, o3);
                    if (i10 == 0) { block = 14; continue; }
                case 13:
                    o0 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCardBounds;
                    i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).height());
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i9));
                    i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerRadius);
                    i7 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    o8 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mEdgeShadowPaint;
                    i4 = 0;
                    o4 = null;
                    o3 = arg1;
                    i5 = i1;
                    ((api.android.graphics.Canvas) o3).drawRect(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), o8);
                case 14:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i2);
                    return;
            }
        }
    }

    /** setBackground(Landroid/content/res/ColorStateList;)V */
    public static void setBackground(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = api.android.content.res.ColorStateList.valueOf(iA1);
                case 2:
                    ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mBackground = arg1;
                    o0 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mPaint;
                    o1 = ((api.android.graphics.drawable.Drawable) self).getState();
                    o2 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mBackground;
                    i2 = ((api.android.content.res.ColorStateList) o2).getDefaultColor();
                    iA1 = ((api.android.content.res.ColorStateList) arg1).getColorForState(o1, i2);
                    ((api.android.graphics.Paint) o0).setColor(iA1);
                    return;
            }
        }
    }

    /** setShadowSize(FF)V */
    public static void setShadowSize(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    o2 = ". Must be >= 0";
                    if (i1 < 0) { block = 11; continue; }
                case 1:
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (i0 < 0) { block = 10; continue; }
                case 2:
                    bits1 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).toEven(Float.intBitsToFloat(bits1));
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    bits2 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).toEven(Float.intBitsToFloat(bits2));
                    bits2 = Float.floatToRawIntBits((float) bits2);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    i1 = 1;
                    if (i0 <= 0) { block = 6; continue; }
                case 3:
                    bits1 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mPrintedShadowClipWarning;
                    if (bits1 != 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mPrintedShadowClipWarning = i1;
                case 5:
                    bits1 = bits2;
                case 6:
                    i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mRawShadowSize);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 != 0) { block = 9; continue; }
                case 7:
                    i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mRawMaxShadowSize);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits2));
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mRawShadowSize = Float.intBitsToFloat(bits1);
                    ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mRawMaxShadowSize = Float.intBitsToFloat(bits2);
                    bits2 = 0x3fc00000;
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(bits2));
                    bits2 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mInsetShadow;
                    bits2 = Float.floatToRawIntBits((float) bits2);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(bits2));
                    bits2 = 0x3f000000;
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(bits2));
                    bits1 = (int) Float.intBitsToFloat(bits1);
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mShadowSize = Float.intBitsToFloat(bits1);
                    ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mDirty = i1;
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                    return;
                case 10:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Invalid max shadow size ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(bits2));
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 11:
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Invalid shadow size ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(bits1));
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** toEven(F)I */
    public static int toEven(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x3f000000;
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i0));
                    bits1 = (int) Float.intBitsToFloat(bits1);
                    i0 = bits1 % 2;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    bits1 = bits1 - i1;
                case 2:
                    return bits1;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mDirty;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).buildComponents(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mDirty = i0;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mRawShadowSize);
                    i1 = 0x40000000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    i2 = 0;
                    o2 = null;
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0));
                    ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).drawShadow(arg1);
                    i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mRawShadowSize);
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0));
                    o0 = api.androidx.cardview.widget.RoundRectDrawableWithShadow.sRoundRectHelper;
                    o1 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCardBounds;
                    i2 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerRadius);
                    o3 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mPaint;
                    ((api.androidx.cardview.widget.RoundRectDrawableWithShadow$RoundRectHelper) o0).drawRoundRect(arg1, o1, Float.intBitsToFloat(i2), o3);
                    return;
            }
        }
    }

    /** getColor()Landroid/content/res/ColorStateList; */
    public static Object getColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mBackground;
        return o0;
    }

    /** getCornerRadius()F */
    public static float getCornerRadius(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerRadius);
        return Float.intBitsToFloat(i0);
    }

    /** getMaxShadowAndCornerPadding(Landroid/graphics/Rect;)V */
    public static void getMaxShadowAndCornerPadding(Object self, Object arg1) throws Throwable {
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).getPadding(arg1);
        return;
    }

    /** getMaxShadowSize()F */
    public static float getMaxShadowSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mRawMaxShadowSize);
        return Float.intBitsToFloat(i0);
    }

    /** getMinHeight()F */
    public static float getMinHeight(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mRawMaxShadowSize);
        i1 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerRadius);
        i2 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mInsetShadow;
        i2 = Float.floatToRawIntBits((float) i2);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
        i2 = 0x3fc00000;
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
        i4 = 0x40000000;
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i4));
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
        i0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i4));
        i1 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mRawMaxShadowSize);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
        i2 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mInsetShadow;
        i2 = Float.floatToRawIntBits((float) i2);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i4));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        return Float.intBitsToFloat(i0);
    }

    /** getMinWidth()F */
    public static float getMinWidth(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mRawMaxShadowSize);
        i1 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerRadius);
        i2 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mInsetShadow;
        i2 = Float.floatToRawIntBits((float) i2);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
        i2 = 0x40000000;
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
        i0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
        i1 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mRawMaxShadowSize);
        i3 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mInsetShadow;
        i3 = Float.floatToRawIntBits((float) i3);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        return Float.intBitsToFloat(i0);
    }

    /** getOpacity()I */
    public static int getOpacity(Object self) throws Throwable {
        int i0 = 0;
        i0 = -3;
        return i0;
    }

    /** getPadding(Landroid/graphics/Rect;)Z */
    public static int getPadding(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L;
        i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mRawMaxShadowSize);
        i1 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerRadius);
        i2 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mAddPaddingForCorners;
        i0 = Float.floatToRawIntBits(api.androidx.cardview.widget.RoundRectDrawableWithShadow.calculateVerticalPadding(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), i2));
        l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l0)));
        i0 = (int) Double.longBitsToDouble(l0);
        i1 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mRawMaxShadowSize);
        i2 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerRadius);
        i3 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mAddPaddingForCorners;
        i1 = Float.floatToRawIntBits(api.androidx.cardview.widget.RoundRectDrawableWithShadow.calculateHorizontalPadding(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), i3));
        l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
        l1 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l1)));
        i1 = (int) Double.longBitsToDouble(l1);
        ((api.android.graphics.Rect) arg1).set(i1, i0, i1, i0);
        iA1 = 1;
        return iA1;
    }

    /** getShadowSize()F */
    public static float getShadowSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mRawShadowSize);
        return Float.intBitsToFloat(i0);
    }

    /** isStateful()Z */
    public static int isStateful(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mBackground;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.content.res.ColorStateList) o0).isStateful();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.android.graphics.drawable.Drawable) self).$parent$isStateful();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** onBoundsChange(Landroid/graphics/Rect;)V */
    public static void onBoundsChange(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.android.graphics.drawable.Drawable) self).$parent$onBoundsChange(arg1);
        iA1 = 1;
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mDirty = iA1;
        return;
    }

    /** onStateChange([I)Z */
    public static int onStateChange(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mBackground;
                    i1 = ((api.android.content.res.ColorStateList) o0).getDefaultColor();
                    iA1 = ((api.android.content.res.ColorStateList) o0).getColorForState(arg1, i1);
                    o0 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mPaint;
                    i0 = ((api.android.graphics.Paint) o0).getColor();
                    if (i0 != iA1) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o0 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mPaint;
                    ((api.android.graphics.Paint) o0).setColor(iA1);
                    iA1 = 1;
                    ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mDirty = iA1;
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                    return iA1;
            }
        }
    }

    /** setAddPaddingForCorners(Z)V */
    public static void setAddPaddingForCorners(Object self, int arg1) throws Throwable {
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mAddPaddingForCorners = arg1;
        ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
        return;
    }

    /** setAlpha(I)V */
    public static void setAlpha(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mPaint;
        ((api.android.graphics.Paint) o0).setAlpha(arg1);
        o0 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerShadowPaint;
        ((api.android.graphics.Paint) o0).setAlpha(arg1);
        o0 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mEdgeShadowPaint;
        ((api.android.graphics.Paint) o0).setAlpha(arg1);
        return;
    }

    /** setColor(Landroid/content/res/ColorStateList;)V */
    public static void setColor(Object self, Object arg1) throws Throwable {
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).setBackground(arg1);
        ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
        return;
    }

    /** setColorFilter(Landroid/graphics/ColorFilter;)V */
    public static void setColorFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mPaint;
        ((api.android.graphics.Paint) o0).setColorFilter(arg1);
        return;
    }

    /** setCornerRadius(F)V */
    public static void setCornerRadius(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 < 0) { block = 4; continue; }
                case 1:
                    i0 = 0x3f000000;
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i0));
                    bits1 = (int) Float.intBitsToFloat(bits1);
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerRadius);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mCornerRadius = Float.intBitsToFloat(bits1);
                    bits1 = 1;
                    ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mDirty = bits1;
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                    return;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Invalid radius ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(bits1));
                    oA1 = ". Must be >= 0";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** setMaxShadowSize(F)V */
    public static void setMaxShadowSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mRawShadowSize);
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).setShadowSize(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
        return;
    }

    /** setShadowSize(F)V */
    public static void setShadowSize$2(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).mRawMaxShadowSize);
        ((api.androidx.cardview.widget.RoundRectDrawableWithShadow) self).setShadowSize(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
        return;
    }
}
