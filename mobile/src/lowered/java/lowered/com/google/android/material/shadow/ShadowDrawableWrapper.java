package lowered.com.google.android.material.shadow;

/** ShadowDrawableWrapper.java (com.google.android.material.shadow.ShadowDrawableWrapper) */
public final class ShadowDrawableWrapper {
    public static final double COS_45 = 0x0.0p+0d;
    public static final float SHADOW_BOTTOM_SCALE = 0x1.0000000000000p+0f;
    public static final float SHADOW_HORIZ_SCALE = 0x1.0000000000000p-1f;
    public static final float SHADOW_MULTIPLIER = 0x1.8000000000000p+0f;
    public static final float SHADOW_TOP_SCALE = 0x1.0000000000000p-2f;
    public boolean addPaddingForCorners;
    /** Landroid/graphics/RectF; */
    public Object contentBounds;
    public float cornerRadius;
    /** Landroid/graphics/Paint; */
    public Object cornerShadowPaint;
    /** Landroid/graphics/Path; */
    public Object cornerShadowPath;
    public boolean dirty;
    /** Landroid/graphics/Paint; */
    public Object edgeShadowPaint;
    public float maxShadowSize;
    public boolean printedShadowClipWarning;
    public float rawMaxShadowSize;
    public float rawShadowSize;
    public float rotation;
    public int shadowEndColor;
    public int shadowMiddleColor;
    public float shadowSize;
    public int shadowStartColor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        long l0 = 0L;
        l0 = 4631530004285489152L;
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l0)));
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l0)));
        api.com.google.android.material.shadow.ShadowDrawableWrapper.COS_45 = Double.longBitsToDouble(l0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;FFF)V */
    public static void initialize(Object self, Object arg1, Object arg2, float arg3, float arg4, float arg5) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, oA3 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        ((api.androidx.appcompat.graphics.drawable.DrawableWrapper) self).$init(arg2);
        iA2 = 1;
        ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).dirty = iA2;
        ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).addPaddingForCorners = iA2;
        iA2 = 0;
        arg2 = null;
        ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).printedShadowClipWarning = iA2;
        i0 = api.com.google.android.material.R$color.design_fab_shadow_start_color;
        i0 = api.androidx.core.content.ContextCompat.getColor(arg1, i0);
        ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).shadowStartColor = i0;
        i0 = api.com.google.android.material.R$color.design_fab_shadow_mid_color;
        i0 = api.androidx.core.content.ContextCompat.getColor(arg1, i0);
        ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).shadowMiddleColor = i0;
        i0 = api.com.google.android.material.R$color.design_fab_shadow_end_color;
        iA1 = api.androidx.core.content.ContextCompat.getColor(arg1, i0);
        ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).shadowEndColor = iA1;
        arg1 = api.android.graphics.Paint.$allocate();
        i0 = 5;
        ((api.android.graphics.Paint) arg1).$init(i0);
        ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).cornerShadowPaint = arg1;
        o0 = api.android.graphics.Paint$Style.FILL;
        ((api.android.graphics.Paint) arg1).setStyle(o0);
        bits3 = api.java.lang.Math.round(Float.intBitsToFloat(bits3));
        bits3 = Float.floatToRawIntBits((float) bits3);
        ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).cornerRadius = Float.intBitsToFloat(bits3);
        oA3 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) oA3).$init();
        ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).contentBounds = oA3;
        oA3 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) oA3).$init(arg1);
        ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).edgeShadowPaint = oA3;
        ((api.android.graphics.Paint) oA3).setAntiAlias(iA2);
        ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).setShadowSize(Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits5));
        return;
    }

    /** buildComponents(Landroid/graphics/Rect;)V */
    public static void buildComponents(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).rawMaxShadowSize);
        i1 = 0x3fc00000;
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
        o2 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).contentBounds;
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
        arg1 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).getWrappedDrawable();
        o0 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).contentBounds;
        i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).left);
        i1 = (int) Float.intBitsToFloat(i1);
        i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).top);
        i2 = (int) Float.intBitsToFloat(i2);
        i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).right);
        i3 = (int) Float.intBitsToFloat(i3);
        i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).bottom);
        i0 = (int) Float.intBitsToFloat(i0);
        ((api.android.graphics.drawable.Drawable) arg1).setBounds(i1, i2, i3, i0);
        ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).buildShadowCorners();
        return;
    }

    /** buildShadowCorners()V */
    public static void buildShadowCorners(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = 3;
                    i2 = 0;
                    o2 = null;
                    o3 = api.android.graphics.RectF.$allocate();
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerRadius);
                    i5 = Float.floatToRawIntBits(-Float.intBitsToFloat(i4));
                    i6 = Float.floatToRawIntBits(-Float.intBitsToFloat(i4));
                    ((api.android.graphics.RectF) o3).$init(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i4), Float.intBitsToFloat(i4));
                    o4 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o4).$init(o3);
                    i5 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).shadowSize);
                    i6 = Float.floatToRawIntBits(-Float.intBitsToFloat(i5));
                    i5 = Float.floatToRawIntBits(-Float.intBitsToFloat(i5));
                    ((api.android.graphics.RectF) o4).inset(Float.intBitsToFloat(i6), Float.intBitsToFloat(i5));
                    o5 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerShadowPath;
                    if (o5 != null) { block = 2; continue; }
                case 1:
                    o5 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o5).$init();
                    ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerShadowPath = o5;
                    block = 3; continue;
                case 2:
                    ((api.android.graphics.Path) o5).reset();
                case 3:
                    o5 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerShadowPath;
                    o6 = api.android.graphics.Path$FillType.EVEN_ODD;
                    ((api.android.graphics.Path) o5).setFillType(o6);
                    o5 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerShadowPath;
                    i6 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerRadius);
                    i6 = Float.floatToRawIntBits(-Float.intBitsToFloat(i6));
                    i7 = 0;
                    o7 = null;
                    ((api.android.graphics.Path) o5).moveTo(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    o5 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerShadowPath;
                    i6 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).shadowSize);
                    i6 = Float.floatToRawIntBits(-Float.intBitsToFloat(i6));
                    ((api.android.graphics.Path) o5).rLineTo(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    o5 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerShadowPath;
                    i6 = 0x43340000;
                    i8 = 0x42b40000;
                    ((api.android.graphics.Path) o5).arcTo(o4, Float.intBitsToFloat(i6), Float.intBitsToFloat(i8), i2);
                    o5 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerShadowPath;
                    i6 = 0x43870000;
                    i8 = -1028390912;
                    ((api.android.graphics.Path) o5).arcTo(o3, Float.intBitsToFloat(i6), Float.intBitsToFloat(i8), i2);
                    o5 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerShadowPath;
                    ((api.android.graphics.Path) o5).close();
                    i5 = Float.floatToRawIntBits(((api.android.graphics.RectF) o4).top);
                    i11 = Float.floatToRawIntBits(-Float.intBitsToFloat(i5));
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i11), Float.intBitsToFloat(i7));
                    i6 = 0x3f800000;
                    if (i5 <= 0) { block = 5; continue; }
                case 4:
                    i5 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerRadius);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i11));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i5));
                    i9 = 0x40000000;
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i9));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) + Float.intBitsToFloat(i5));
                    o15 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerShadowPaint;
                    o14 = api.android.graphics.RadialGradient.$allocate();
                    i9 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).shadowStartColor;
                    i10 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).shadowMiddleColor;
                    i12 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).shadowEndColor;
                    o12 = new int[] {i2, i9, i10, i12};
                    i9 = 4;
                    o13 = new float[i9];
                    ((float[]) o13)[i2] = Float.intBitsToFloat(i7);
                    i7 = 1;
                    ((float[]) o13)[i7] = Float.intBitsToFloat(i5);
                    i5 = 2;
                    ((float[]) o13)[i5] = Float.intBitsToFloat(i8);
                    ((float[]) o13)[i1] = Float.intBitsToFloat(i6);
                    o5 = api.android.graphics.Shader$TileMode.CLAMP;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o8 = o14;
                    o6 = o14;
                    o14 = o5;
                    ((api.android.graphics.RadialGradient) o8).$init(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), o12, o13, o14);
                    ((api.android.graphics.Paint) o15).setShader(o6);
                case 5:
                    o5 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).edgeShadowPaint;
                    o14 = api.android.graphics.LinearGradient.$allocate();
                    i8 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).top);
                    i10 = Float.floatToRawIntBits(((api.android.graphics.RectF) o4).top);
                    i3 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).shadowStartColor;
                    i4 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).shadowMiddleColor;
                    i6 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).shadowEndColor;
                    o11 = new int[] {i3, i4, i6};
                    o12 = new float[i1];
                    ((float[]) o12)[0] = Float.intBitsToFloat(0);
                    ((float[]) o12)[1] = Float.intBitsToFloat(1056964608);
                    ((float[]) o12)[2] = Float.intBitsToFloat(1065353216);
                    o13 = api.android.graphics.Shader$TileMode.CLAMP;
                    i7 = 0;
                    o7 = null;
                    i9 = 0;
                    o9 = null;
                    o6 = o14;
                    ((api.android.graphics.LinearGradient) o6).$init(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), o11, o12, o13);
                    ((api.android.graphics.Paint) o5).setShader(o14);
                    o1 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).edgeShadowPaint;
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
                    l4 = Double.doubleToRawLongBits(api.com.google.android.material.shadow.ShadowDrawableWrapper.COS_45);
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
                    l4 = Double.doubleToRawLongBits(api.com.google.android.material.shadow.ShadowDrawableWrapper.COS_45);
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
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o12 = null, o17 = null, o18 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i19 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o7 = arg1;
                    i8 = ((api.android.graphics.Canvas) arg1).save();
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).rotation);
                    o2 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).contentBounds;
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o2).centerX());
                    o3 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).contentBounds;
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).centerY());
                    ((api.android.graphics.Canvas) o7).rotate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    i9 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerRadius);
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i9));
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).shadowSize);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    o1 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).contentBounds;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).width());
                    i2 = 0x40000000;
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i11));
                    i2 = 0;
                    o2 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i1 <= 0) { block = 2; continue; }
                case 1:
                    i12 = i4;
                    block = 3; continue;
                case 2:
                    i12 = i3;
                case 3:
                    o1 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).contentBounds;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).height());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i11));
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 <= 0) { block = 5; continue; }
                case 4:
                    i13 = i4;
                    block = 6; continue;
                case 5:
                    i13 = i3;
                case 6:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).rawShadowSize);
                    i2 = 0x3e800000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i1));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    i3 = 0x3f000000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i1));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i3));
                    i14 = 0x3f800000;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i14));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i4));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i9));
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) / Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i9));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) / Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i9));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) / Float.intBitsToFloat(i1));
                    i4 = ((api.android.graphics.Canvas) arg1).save();
                    o1 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).contentBounds;
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).left);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i9));
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).top);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i9));
                    ((api.android.graphics.Canvas) o7).translate(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    ((api.android.graphics.Canvas) o7).scale(Float.intBitsToFloat(i15), Float.intBitsToFloat(i6));
                    o1 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerShadowPath;
                    o2 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerShadowPaint;
                    ((api.android.graphics.Canvas) o7).drawPath(o1, o2);
                    if (i12 == 0) { block = 8; continue; }
                case 7:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) / Float.intBitsToFloat(i15));
                    ((api.android.graphics.Canvas) o7).scale(Float.intBitsToFloat(i1), Float.intBitsToFloat(i14));
                    o1 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).contentBounds;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).width());
                    i16 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i11));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerRadius);
                    i3 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    o2 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).edgeShadowPaint;
                    i17 = 0;
                    o17 = null;
                    o1 = arg1;
                    o18 = o2;
                    i2 = i17;
                    i17 = i3;
                    i3 = i10;
                    i14 = i4;
                    i4 = i16;
                    i19 = i5;
                    i5 = i17;
                    i16 = i8;
                    i8 = i6;
                    o6 = o18;
                    ((api.android.graphics.Canvas) o1).drawRect(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6);
                    block = 9; continue;
                case 8:
                    i14 = i4;
                    i19 = i5;
                    i16 = i8;
                    i8 = i6;
                case 9:
                    ((api.android.graphics.Canvas) o7).restoreToCount(i14);
                    i14 = ((api.android.graphics.Canvas) arg1).save();
                    o1 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).contentBounds;
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).right);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i9));
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).bottom);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i9));
                    ((api.android.graphics.Canvas) o7).translate(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    i6 = i19;
                    ((api.android.graphics.Canvas) o7).scale(Float.intBitsToFloat(i15), Float.intBitsToFloat(i6));
                    i1 = 0x43340000;
                    ((api.android.graphics.Canvas) o7).rotate(Float.intBitsToFloat(i1));
                    o1 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerShadowPath;
                    o2 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerShadowPaint;
                    ((api.android.graphics.Canvas) o7).drawPath(o1, o2);
                    if (i12 == 0) { block = 11; continue; }
                case 10:
                    i1 = 0x3f800000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i15));
                    ((api.android.graphics.Canvas) o7).scale(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    o1 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).contentBounds;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).width());
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i11));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerRadius);
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).shadowSize);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    o12 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).edgeShadowPaint;
                    i2 = 0;
                    o2 = null;
                    o1 = arg1;
                    i3 = i10;
                    i17 = i8;
                    i8 = i6;
                    o6 = o12;
                    ((api.android.graphics.Canvas) o1).drawRect(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6);
                    block = 12; continue;
                case 11:
                    i17 = i8;
                    i8 = i6;
                case 12:
                    ((api.android.graphics.Canvas) o7).restoreToCount(i14);
                    i12 = ((api.android.graphics.Canvas) arg1).save();
                    o1 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).contentBounds;
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).left);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i9));
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).bottom);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i9));
                    ((api.android.graphics.Canvas) o7).translate(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    ((api.android.graphics.Canvas) o7).scale(Float.intBitsToFloat(i15), Float.intBitsToFloat(i8));
                    i1 = 0x43870000;
                    ((api.android.graphics.Canvas) o7).rotate(Float.intBitsToFloat(i1));
                    o1 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerShadowPath;
                    o2 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerShadowPaint;
                    ((api.android.graphics.Canvas) o7).drawPath(o1, o2);
                    if (i13 == 0) { block = 14; continue; }
                case 13:
                    i1 = 0x3f800000;
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i8));
                    ((api.android.graphics.Canvas) o7).scale(Float.intBitsToFloat(i14), Float.intBitsToFloat(i1));
                    o1 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).contentBounds;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).height());
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i11));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerRadius);
                    i5 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    o6 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).edgeShadowPaint;
                    i2 = 0;
                    o2 = null;
                    o1 = arg1;
                    i3 = i10;
                    ((api.android.graphics.Canvas) o1).drawRect(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6);
                case 14:
                    ((api.android.graphics.Canvas) o7).restoreToCount(i12);
                    i8 = ((api.android.graphics.Canvas) arg1).save();
                    o1 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).contentBounds;
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).right);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i9));
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).top);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i9));
                    ((api.android.graphics.Canvas) o7).translate(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    i9 = i17;
                    ((api.android.graphics.Canvas) o7).scale(Float.intBitsToFloat(i15), Float.intBitsToFloat(i9));
                    i1 = 0x42b40000;
                    ((api.android.graphics.Canvas) o7).rotate(Float.intBitsToFloat(i1));
                    o1 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerShadowPath;
                    o2 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerShadowPaint;
                    ((api.android.graphics.Canvas) o7).drawPath(o1, o2);
                    if (i13 == 0) { block = 16; continue; }
                case 15:
                    i1 = 0x3f800000;
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i9));
                    ((api.android.graphics.Canvas) o7).scale(Float.intBitsToFloat(i14), Float.intBitsToFloat(i1));
                    o1 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).contentBounds;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).height());
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i11));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).cornerRadius);
                    i5 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    o6 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) o0).edgeShadowPaint;
                    i2 = 0;
                    o2 = null;
                    o1 = arg1;
                    i3 = i10;
                    ((api.android.graphics.Canvas) o1).drawRect(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6);
                case 16:
                    ((api.android.graphics.Canvas) o7).restoreToCount(i8);
                    i1 = i16;
                    ((api.android.graphics.Canvas) o7).restoreToCount(i1);
                    return;
            }
        }
    }

    /** toEven(F)I */
    public static int toEven(float arg1) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bits0 = api.java.lang.Math.round(Float.intBitsToFloat(bits0));
                    i0 = bits0 % 2;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    bits0 = bits0 + -1;
                case 2:
                    return bits0;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).dirty;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).getBounds();
                    ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).buildComponents(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).dirty = i0;
                case 2:
                    ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).drawShadow(arg1);
                    ((api.androidx.appcompat.graphics.drawable.DrawableWrapper) self).$parent$draw(arg1);
                    return;
            }
        }
    }

    /** getCornerRadius()F */
    public static float getCornerRadius(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).cornerRadius);
        return Float.intBitsToFloat(i0);
    }

    /** getMaxShadowSize()F */
    public static float getMaxShadowSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).rawMaxShadowSize);
        return Float.intBitsToFloat(i0);
    }

    /** getMinHeight()F */
    public static float getMinHeight(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).rawMaxShadowSize);
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).cornerRadius);
        i2 = 0x3fc00000;
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
        i4 = 0x40000000;
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i4));
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
        i0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i4));
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).rawMaxShadowSize);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i4));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        return Float.intBitsToFloat(i0);
    }

    /** getMinWidth()F */
    public static float getMinWidth(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).rawMaxShadowSize);
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).cornerRadius);
        i2 = 0x40000000;
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
        i0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).rawMaxShadowSize);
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
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).rawMaxShadowSize);
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).cornerRadius);
        i2 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).addPaddingForCorners;
        i0 = Float.floatToRawIntBits(api.com.google.android.material.shadow.ShadowDrawableWrapper.calculateVerticalPadding(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), i2));
        l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l0)));
        i0 = (int) Double.longBitsToDouble(l0);
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).rawMaxShadowSize);
        i2 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).cornerRadius);
        i3 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).addPaddingForCorners;
        i1 = Float.floatToRawIntBits(api.com.google.android.material.shadow.ShadowDrawableWrapper.calculateHorizontalPadding(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), i3));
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
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).rawShadowSize);
        return Float.intBitsToFloat(i0);
    }

    /** onBoundsChange(Landroid/graphics/Rect;)V */
    public static void onBoundsChange(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).dirty = iA1;
        return;
    }

    /** setAddPaddingForCorners(Z)V */
    public static void setAddPaddingForCorners(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).addPaddingForCorners = arg1;
        ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).invalidateSelf();
        return;
    }

    /** setAlpha(I)V */
    public static void setAlpha(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.graphics.drawable.DrawableWrapper) self).$parent$setAlpha(arg1);
        o0 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).cornerShadowPaint;
        ((api.android.graphics.Paint) o0).setAlpha(arg1);
        o0 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).edgeShadowPaint;
        ((api.android.graphics.Paint) o0).setAlpha(arg1);
        return;
    }

    /** setCornerRadius(F)V */
    public static void setCornerRadius(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bits1 = api.java.lang.Math.round(Float.intBitsToFloat(bits1));
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).cornerRadius);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).cornerRadius = Float.intBitsToFloat(bits1);
                    bits1 = 1;
                    ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).dirty = bits1;
                    ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).invalidateSelf();
                    return;
            }
        }
    }

    /** setMaxShadowSize(F)V */
    public static void setMaxShadowSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).rawShadowSize);
        ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).setShadowSize(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
        return;
    }

    /** setRotation(F)V */
    public static void setRotation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).rotation);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).rotation = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setShadowSize(F)V */
    public static void setShadowSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).rawMaxShadowSize);
        ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).setShadowSize(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
        return;
    }

    /** setShadowSize(FF)V */
    public static void setShadowSize$2(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i1 < 0) { block = 10; continue; }
                case 1:
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (i0 < 0) { block = 10; continue; }
                case 2:
                    bits1 = api.com.google.android.material.shadow.ShadowDrawableWrapper.toEven(Float.intBitsToFloat(bits1));
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    bits2 = api.com.google.android.material.shadow.ShadowDrawableWrapper.toEven(Float.intBitsToFloat(bits2));
                    bits2 = Float.floatToRawIntBits((float) bits2);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    i1 = 1;
                    if (i0 <= 0) { block = 6; continue; }
                case 3:
                    bits1 = ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).printedShadowClipWarning;
                    if (bits1 != 0) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).printedShadowClipWarning = i1;
                case 5:
                    bits1 = bits2;
                case 6:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).rawShadowSize);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 != 0) { block = 9; continue; }
                case 7:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).rawMaxShadowSize);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits2));
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).rawShadowSize = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).rawMaxShadowSize = Float.intBitsToFloat(bits2);
                    i0 = 0x3fc00000;
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
                    bits1 = api.java.lang.Math.round(Float.intBitsToFloat(bits1));
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).shadowSize = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).maxShadowSize = Float.intBitsToFloat(bits2);
                    ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).dirty = i1;
                    ((api.com.google.android.material.shadow.ShadowDrawableWrapper) self).invalidateSelf();
                    return;
                case 10:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "invalid shadow size";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }
}
