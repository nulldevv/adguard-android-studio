package lowered.androidx.appcompat.graphics.drawable;

/** DrawerArrowDrawable.java (androidx.appcompat.graphics.drawable.DrawerArrowDrawable) */
public final class DrawerArrowDrawable {
    public static final int ARROW_DIRECTION_END = 3;
    public static final int ARROW_DIRECTION_LEFT = 0;
    public static final int ARROW_DIRECTION_RIGHT = 1;
    public static final int ARROW_DIRECTION_START = 2;
    public static float ARROW_HEAD_ANGLE;
    public float mArrowHeadLength;
    public float mArrowShaftLength;
    public float mBarGap;
    public float mBarLength;
    public int mDirection;
    public float mMaxCutForBarSize;
    /** Landroid/graphics/Paint; */
    public Object mPaint;
    /** Landroid/graphics/Path; */
    public Object mPath;
    public float mProgress;
    public int mSize;
    public boolean mSpin;
    public boolean mVerticalMirror;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        l0 = 4631530004285489152L;
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l0)));
        i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable.ARROW_HEAD_ANGLE = Float.intBitsToFloat(i0);
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        ((api.android.graphics.drawable.Drawable) self).$init();
        o0 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o0).$init();
        ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mPaint = o0;
        o1 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o1).$init();
        ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mPath = o1;
        i1 = 0;
        o1 = null;
        ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mVerticalMirror = i1;
        i2 = 2;
        ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mDirection = i2;
        o2 = api.android.graphics.Paint$Style.STROKE;
        ((api.android.graphics.Paint) o0).setStyle(o2);
        o2 = api.android.graphics.Paint$Join.MITER;
        ((api.android.graphics.Paint) o0).setStrokeJoin(o2);
        o2 = api.android.graphics.Paint$Cap.BUTT;
        ((api.android.graphics.Paint) o0).setStrokeCap(o2);
        i2 = 1;
        ((api.android.graphics.Paint) o0).setAntiAlias(i2);
        arg1 = ((api.android.content.Context) arg1).getTheme();
        o0 = api.androidx.appcompat.R$styleable.DrawerArrowToggle;
        i3 = api.androidx.appcompat.R$attr.drawerArrowStyle;
        i4 = api.androidx.appcompat.R$style.Base_Widget_AppCompat_DrawerArrowToggle;
        i5 = 0;
        o5 = null;
        arg1 = ((api.android.content.res.Resources$Theme) arg1).obtainStyledAttributes(o5, o0, i3, i4);
        i0 = api.androidx.appcompat.R$styleable.DrawerArrowToggle_color;
        i0 = ((api.android.content.res.TypedArray) arg1).getColor(i0, i1);
        ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).setColor(i0);
        i0 = api.androidx.appcompat.R$styleable.DrawerArrowToggle_thickness;
        i3 = 0;
        o3 = null;
        i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(i0, Float.intBitsToFloat(i3)));
        ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).setBarThickness(Float.intBitsToFloat(i0));
        i0 = api.androidx.appcompat.R$styleable.DrawerArrowToggle_spinBars;
        i0 = ((api.android.content.res.TypedArray) arg1).getBoolean(i0, i2);
        ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).setSpinEnabled(i0);
        i0 = api.androidx.appcompat.R$styleable.DrawerArrowToggle_gapBetweenBars;
        i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(i0, Float.intBitsToFloat(i3)));
        i0 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
        i0 = Float.floatToRawIntBits((float) i0);
        ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).setGapSize(Float.intBitsToFloat(i0));
        i0 = api.androidx.appcompat.R$styleable.DrawerArrowToggle_drawableSize;
        i0 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i0, i1);
        ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mSize = i0;
        i0 = api.androidx.appcompat.R$styleable.DrawerArrowToggle_barLength;
        i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(i0, Float.intBitsToFloat(i3)));
        i0 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
        i0 = Float.floatToRawIntBits((float) i0);
        ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mBarLength = Float.intBitsToFloat(i0);
        i0 = api.androidx.appcompat.R$styleable.DrawerArrowToggle_arrowHeadLength;
        i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(i0, Float.intBitsToFloat(i3)));
        i0 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
        i0 = Float.floatToRawIntBits((float) i0);
        ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mArrowHeadLength = Float.intBitsToFloat(i0);
        i0 = api.androidx.appcompat.R$styleable.DrawerArrowToggle_arrowShaftLength;
        i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(i0, Float.intBitsToFloat(i3)));
        ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mArrowShaftLength = Float.intBitsToFloat(i0);
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** lerp(FFF)F */
    public static float lerp(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(bits0));
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(bits2));
        bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) + Float.intBitsToFloat(bits1));
        return Float.intBitsToFloat(bits0);
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o10 = null, o11 = null, o13 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        long l3 = 0L, l7 = 0L, l10 = 0L, l13 = 0L, l16 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i3 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mDirection;
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (i3 == 0) { block = 7; continue; }
                case 1:
                    if (i3 == i5) { block = 6; continue; }
                case 2:
                    i6 = 3;
                    if (i3 == i6) { block = 5; continue; }
                case 3:
                    i3 = api.androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(self);
                    if (i3 != i5) { block = 7; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i3 = api.androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(self);
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    i4 = i5;
                case 7:
                    i3 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mArrowHeadLength);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i3));
                    i6 = 0x40000000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i6));
                    l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l7 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l7)));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l7));
                    i7 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mBarLength);
                    i8 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mProgress);
                    i3 = Float.floatToRawIntBits(api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable.lerp(Float.intBitsToFloat(i7), Float.intBitsToFloat(i3), Float.intBitsToFloat(i8)));
                    i7 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mBarLength);
                    i8 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mArrowShaftLength);
                    i9 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mProgress);
                    i7 = Float.floatToRawIntBits(api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable.lerp(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)));
                    i8 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mMaxCutForBarSize);
                    i9 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mProgress);
                    i10 = 0;
                    o10 = null;
                    i8 = Float.floatToRawIntBits(api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable.lerp(Float.intBitsToFloat(i10), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)));
                    i8 = api.java.lang.Math.round(Float.intBitsToFloat(i8));
                    i8 = Float.floatToRawIntBits((float) i8);
                    i9 = Float.floatToRawIntBits(api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable.ARROW_HEAD_ANGLE);
                    i11 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mProgress);
                    i9 = Float.floatToRawIntBits(api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable.lerp(Float.intBitsToFloat(i10), Float.intBitsToFloat(i9), Float.intBitsToFloat(i11)));
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    i11 = i10;
                    block = 10; continue;
                case 9:
                    i11 = -1020002304;
                case 10:
                    i12 = 0x43340000;
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    i13 = i12;
                    block = 13; continue;
                case 12:
                    i13 = i10;
                case 13:
                    i14 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mProgress);
                    i11 = Float.floatToRawIntBits(api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable.lerp(Float.intBitsToFloat(i11), Float.intBitsToFloat(i13), Float.intBitsToFloat(i14)));
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    i15 = i11;
                    l10 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    l16 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l10)));
                    l16 = Double.doubleToRawLongBits(Double.longBitsToDouble(l16) * Double.longBitsToDouble(l13));
                    i9 = i4;
                    l3 = api.java.lang.Math.round(Double.longBitsToDouble(l16));
                    i3 = Float.floatToRawIntBits((float) l3);
                    l10 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l10)));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l10));
                    l10 = api.java.lang.Math.round(Double.longBitsToDouble(l13));
                    i4 = Float.floatToRawIntBits((float) l10);
                    o10 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mPath;
                    ((api.android.graphics.Path) o10).rewind();
                    i10 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mBarGap);
                    o11 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mPaint;
                    i11 = Float.floatToRawIntBits(((api.android.graphics.Paint) o11).getStrokeWidth());
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i11));
                    i11 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mMaxCutForBarSize);
                    i11 = Float.floatToRawIntBits(-Float.intBitsToFloat(i11));
                    i13 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mProgress);
                    i10 = Float.floatToRawIntBits(api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable.lerp(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat(i13)));
                    i11 = Float.floatToRawIntBits(-Float.intBitsToFloat(i7));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) / Float.intBitsToFloat(i6));
                    o13 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mPath;
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i8));
                    i5 = 0;
                    o5 = null;
                    ((api.android.graphics.Path) o13).moveTo(Float.intBitsToFloat(i14), Float.intBitsToFloat(i5));
                    o13 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mPath;
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i6));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(i8));
                    ((api.android.graphics.Path) o13).rLineTo(Float.intBitsToFloat(i7), Float.intBitsToFloat(i5));
                    o5 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mPath;
                    ((api.android.graphics.Path) o5).moveTo(Float.intBitsToFloat(i11), Float.intBitsToFloat(i10));
                    o5 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mPath;
                    ((api.android.graphics.Path) o5).rLineTo(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    o5 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mPath;
                    i7 = Float.floatToRawIntBits(-Float.intBitsToFloat(i10));
                    ((api.android.graphics.Path) o5).moveTo(Float.intBitsToFloat(i11), Float.intBitsToFloat(i7));
                    o5 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mPath;
                    i4 = Float.floatToRawIntBits(-Float.intBitsToFloat(i4));
                    ((api.android.graphics.Path) o5).rLineTo(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    o3 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mPath;
                    ((api.android.graphics.Path) o3).close();
                    ((api.android.graphics.Canvas) arg1).save();
                    o3 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mPaint;
                    i3 = Float.floatToRawIntBits(((api.android.graphics.Paint) o3).getStrokeWidth());
                    i4 = ((api.android.graphics.Rect) o2).height();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = 0x40400000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i5));
                    i5 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mBarGap);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i5));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i6));
                    i4 = (int) Float.intBitsToFloat(i4);
                    i4 = i4 / 4;
                    i4 = i4 * 2;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i6 = 0x3fc00000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i6));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i5));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i3));
                    i2 = ((api.android.graphics.Rect) o2).centerX();
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.android.graphics.Canvas) o1).translate(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4));
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mSpin;
                    if (i2 == 0) { block = 18; continue; }
                case 14:
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mVerticalMirror;
                    i2 = i2 ^ i9;
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    i5 = -1;
                    block = 17; continue;
                case 16:
                    i5 = 1;
                case 17:
                    i2 = Float.floatToRawIntBits((float) i5);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) * Float.intBitsToFloat(i2));
                    ((api.android.graphics.Canvas) o1).rotate(Float.intBitsToFloat(i11));
                    block = 20; continue;
                case 18:
                    if (i9 == 0) { block = 20; continue; }
                case 19:
                    ((api.android.graphics.Canvas) o1).rotate(Float.intBitsToFloat(i12));
                case 20:
                    o2 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mPath;
                    o3 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).mPaint;
                    ((api.android.graphics.Canvas) o1).drawPath(o2, o3);
                    ((api.android.graphics.Canvas) arg1).restore();
                    return;
            }
        }
    }

    /** getArrowHeadLength()F */
    public static float getArrowHeadLength(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mArrowHeadLength);
        return Float.intBitsToFloat(i0);
    }

    /** getArrowShaftLength()F */
    public static float getArrowShaftLength(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mArrowShaftLength);
        return Float.intBitsToFloat(i0);
    }

    /** getBarLength()F */
    public static float getBarLength(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mBarLength);
        return Float.intBitsToFloat(i0);
    }

    /** getBarThickness()F */
    public static float getBarThickness(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mPaint;
        i0 = Float.floatToRawIntBits(((api.android.graphics.Paint) o0).getStrokeWidth());
        return Float.intBitsToFloat(i0);
    }

    /** getColor()I */
    public static int getColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mPaint;
        i0 = ((api.android.graphics.Paint) o0).getColor();
        return i0;
    }

    /** getDirection()I */
    public static int getDirection(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mDirection;
        return i0;
    }

    /** getGapSize()F */
    public static float getGapSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mBarGap);
        return Float.intBitsToFloat(i0);
    }

    /** getIntrinsicHeight()I */
    public static int getIntrinsicHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mSize;
        return i0;
    }

    /** getIntrinsicWidth()I */
    public static int getIntrinsicWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mSize;
        return i0;
    }

    /** getOpacity()I */
    public static int getOpacity(Object self) throws Throwable {
        int i0 = 0;
        i0 = -3;
        return i0;
    }

    /** getPaint()Landroid/graphics/Paint; */
    public static Object getPaint(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mPaint;
        return o0;
    }

    /** getProgress()F */
    public static float getProgress(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mProgress);
        return Float.intBitsToFloat(i0);
    }

    /** isSpinEnabled()Z */
    public static int isSpinEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mSpin;
        return i0;
    }

    /** setAlpha(I)V */
    public static void setAlpha(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mPaint;
                    i0 = ((api.android.graphics.Paint) o0).getAlpha();
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mPaint;
                    ((api.android.graphics.Paint) o0).setAlpha(arg1);
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setArrowHeadLength(F)V */
    public static void setArrowHeadLength(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mArrowHeadLength);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mArrowHeadLength = Float.intBitsToFloat(bits1);
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setArrowShaftLength(F)V */
    public static void setArrowShaftLength(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mArrowShaftLength);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mArrowShaftLength = Float.intBitsToFloat(bits1);
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setBarLength(F)V */
    public static void setBarLength(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mBarLength);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mBarLength = Float.intBitsToFloat(bits1);
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setBarThickness(F)V */
    public static void setBarThickness(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mPaint;
                    i0 = Float.floatToRawIntBits(((api.android.graphics.Paint) o0).getStrokeWidth());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mPaint;
                    ((api.android.graphics.Paint) o0).setStrokeWidth(Float.intBitsToFloat(bits1));
                    i0 = 0x40000000;
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i0));
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
                    bits1 = Float.floatToRawIntBits(api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable.ARROW_HEAD_ANGLE);
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l2)));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    bits1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mMaxCutForBarSize = Float.intBitsToFloat(bits1);
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setColor(I)V */
    public static void setColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mPaint;
                    i0 = ((api.android.graphics.Paint) o0).getColor();
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mPaint;
                    ((api.android.graphics.Paint) o0).setColor(arg1);
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setColorFilter(Landroid/graphics/ColorFilter;)V */
    public static void setColorFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mPaint;
        ((api.android.graphics.Paint) o0).setColorFilter(arg1);
        ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
        return;
    }

    /** setDirection(I)V */
    public static void setDirection(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mDirection;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mDirection = arg1;
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setGapSize(F)V */
    public static void setGapSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mBarGap);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mBarGap = Float.intBitsToFloat(bits1);
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setProgress(F)V */
    public static void setProgress(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mProgress);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mProgress = Float.intBitsToFloat(bits1);
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setSpinEnabled(Z)V */
    public static void setSpinEnabled(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mSpin;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mSpin = arg1;
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setVerticalMirror(Z)V */
    public static void setVerticalMirror(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mVerticalMirror;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) self).mVerticalMirror = arg1;
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }
}
