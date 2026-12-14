package lowered.androidx.constraintlayout.utils.widget;

/** androidx.constraintlayout.utils.widget.MockView */
public final class MockView {
    public int mDiagonalsColor;
    public boolean mDrawDiagonals;
    public boolean mDrawLabel;
    public int mMargin;
    /** Landroid/graphics/Paint; */
    public Object mPaintDiagonals;
    /** Landroid/graphics/Paint; */
    public Object mPaintText;
    /** Landroid/graphics/Paint; */
    public Object mPaintTextBackground;
    public String mText;
    public int mTextBackgroundColor;
    /** Landroid/graphics/Rect; */
    public Object mTextBounds;
    public int mTextColor;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.android.view.View) self).$init(arg1);
        o0 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintDiagonals = o0;
        o0 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintText = o0;
        o0 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintTextBackground = o0;
        i0 = 1;
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mDrawDiagonals = i0;
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mDrawLabel = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mText = o0;
        o1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o1).$init();
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextBounds = o1;
        i1 = 0;
        o1 = null;
        i2 = 255;
        i1 = api.android.graphics.Color.argb(i2, i1, i1, i1);
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mDiagonalsColor = i1;
        i1 = 200;
        i1 = api.android.graphics.Color.argb(i2, i1, i1, i1);
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextColor = i1;
        i1 = 50;
        i1 = api.android.graphics.Color.argb(i2, i1, i1, i1);
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextBackgroundColor = i1;
        i1 = 4;
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mMargin = i1;
        ((api.androidx.constraintlayout.utils.widget.MockView) self).init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.android.view.View) self).$init(arg1, arg2);
        o0 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintDiagonals = o0;
        o0 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintText = o0;
        o0 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintTextBackground = o0;
        i0 = 1;
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mDrawDiagonals = i0;
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mDrawLabel = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mText = o0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextBounds = o0;
        i0 = 0;
        o0 = null;
        i1 = 255;
        i0 = api.android.graphics.Color.argb(i1, i0, i0, i0);
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mDiagonalsColor = i0;
        i0 = 200;
        i0 = api.android.graphics.Color.argb(i1, i0, i0, i0);
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextColor = i0;
        i0 = 50;
        i0 = api.android.graphics.Color.argb(i1, i0, i0, i0);
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextBackgroundColor = i0;
        i0 = 4;
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mMargin = i0;
        ((api.androidx.constraintlayout.utils.widget.MockView) self).init(arg1, arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int i0 = 0;
        ((api.android.view.View) self).$init(arg1, arg2, arg3);
        oA3 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) oA3).$init();
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintDiagonals = oA3;
        oA3 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) oA3).$init();
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintText = oA3;
        oA3 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) oA3).$init();
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintTextBackground = oA3;
        arg3 = 1;
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mDrawDiagonals = arg3;
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mDrawLabel = arg3;
        arg3 = 0;
        oA3 = null;
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mText = oA3;
        oA3 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) oA3).$init();
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextBounds = oA3;
        arg3 = 0;
        oA3 = null;
        i0 = 255;
        arg3 = api.android.graphics.Color.argb(i0, arg3, arg3, arg3);
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mDiagonalsColor = arg3;
        arg3 = 200;
        arg3 = api.android.graphics.Color.argb(i0, arg3, arg3, arg3);
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextColor = arg3;
        arg3 = 50;
        arg3 = api.android.graphics.Color.argb(i0, arg3, arg3, arg3);
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextBackgroundColor = arg3;
        arg3 = 4;
        ((api.androidx.constraintlayout.utils.widget.MockView) self).mMargin = arg3;
        ((api.androidx.constraintlayout.utils.widget.MockView) self).init(arg1, arg2);
        return;
    }

    /** init(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void init(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 17; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.widget.R$styleable.MockView;
                    arg2 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    i0 = ((api.android.content.res.TypedArray) arg2).getIndexCount();
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 16; continue; }
                case 3:
                    i2 = ((api.android.content.res.TypedArray) arg2).getIndex(i1);
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MockView_mock_label;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    o2 = ((api.android.content.res.TypedArray) arg2).getString(i2);
                    ((api.androidx.constraintlayout.utils.widget.MockView) self).mText = o2;
                    block = 15; continue;
                case 5:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MockView_mock_showDiagonals;
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    i3 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mDrawDiagonals;
                    i2 = ((api.android.content.res.TypedArray) arg2).getBoolean(i2, i3);
                    ((api.androidx.constraintlayout.utils.widget.MockView) self).mDrawDiagonals = i2;
                    block = 15; continue;
                case 7:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MockView_mock_diagonalsColor;
                    if (i2 != i3) { block = 9; continue; }
                case 8:
                    i3 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mDiagonalsColor;
                    i2 = ((api.android.content.res.TypedArray) arg2).getColor(i2, i3);
                    ((api.androidx.constraintlayout.utils.widget.MockView) self).mDiagonalsColor = i2;
                    block = 15; continue;
                case 9:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MockView_mock_labelBackgroundColor;
                    if (i2 != i3) { block = 11; continue; }
                case 10:
                    i3 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextBackgroundColor;
                    i2 = ((api.android.content.res.TypedArray) arg2).getColor(i2, i3);
                    ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextBackgroundColor = i2;
                    block = 15; continue;
                case 11:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MockView_mock_labelColor;
                    if (i2 != i3) { block = 13; continue; }
                case 12:
                    i3 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextColor;
                    i2 = ((api.android.content.res.TypedArray) arg2).getColor(i2, i3);
                    ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextColor = i2;
                    block = 15; continue;
                case 13:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MockView_mock_showLabel;
                    if (i2 != i3) { block = 15; continue; }
                case 14:
                    i3 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mDrawLabel;
                    i2 = ((api.android.content.res.TypedArray) arg2).getBoolean(i2, i3);
                    ((api.androidx.constraintlayout.utils.widget.MockView) self).mDrawLabel = i2;
                case 15:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 16:
                    ((api.android.content.res.TypedArray) arg2).recycle();
                case 17:
                    arg2 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mText;
                    if (arg2 != null) { block = 19; continue; }
                case 18:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getResources();
                        iA2 = ((api.android.view.View) self).getId();
                        arg1 = ((api.android.content.res.Resources) arg1).getResourceEntryName(iA2);
                        ((api.androidx.constraintlayout.utils.widget.MockView) self).mText = arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    arg1 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintDiagonals;
                    iA2 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mDiagonalsColor;
                    ((api.android.graphics.Paint) arg1).setColor(iA2);
                    arg1 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintDiagonals;
                    iA2 = 1;
                    ((api.android.graphics.Paint) arg1).setAntiAlias(iA2);
                    arg1 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintText;
                    i0 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextColor;
                    ((api.android.graphics.Paint) arg1).setColor(i0);
                    arg1 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintText;
                    ((api.android.graphics.Paint) arg1).setAntiAlias(iA2);
                    arg1 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintTextBackground;
                    iA2 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextBackgroundColor;
                    ((api.android.graphics.Paint) arg1).setColor(iA2);
                    iA1 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mMargin;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    arg2 = ((api.android.view.View) self).getResources();
                    arg2 = ((api.android.content.res.Resources) arg2).getDisplayMetrics();
                    iA2 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) arg2).xdpi);
                    i0 = 0x43200000;
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) / Float.intBitsToFloat(i0));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(iA2));
                    iA1 = api.java.lang.Math.round(Float.intBitsToFloat(iA1));
                    ((api.androidx.constraintlayout.utils.widget.MockView) self).mMargin = iA1;
                    return;
            }
        }
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onDraw(arg1);
                    i0 = ((api.android.view.View) self).getWidth();
                    i1 = ((api.android.view.View) self).getHeight();
                    i2 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mDrawDiagonals;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    i0 = i0 + -1;
                    i1 = i1 + -1;
                    i8 = Float.floatToRawIntBits((float) i0);
                    i9 = Float.floatToRawIntBits((float) i1);
                    o7 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintDiagonals;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = arg1;
                    i5 = i8;
                    i6 = i9;
                    ((api.android.graphics.Canvas) o2).drawLine(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7);
                    i6 = 0;
                    o6 = null;
                    o7 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintDiagonals;
                    i4 = i9;
                    ((api.android.graphics.Canvas) o2).drawLine(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7);
                    o7 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintDiagonals;
                    i4 = 0;
                    o4 = null;
                    ((api.android.graphics.Canvas) o2).drawLine(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7);
                    o7 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintDiagonals;
                    i3 = i8;
                    i6 = i9;
                    ((api.android.graphics.Canvas) o2).drawLine(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7);
                    i5 = 0;
                    o5 = null;
                    o7 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintDiagonals;
                    i4 = i9;
                    ((api.android.graphics.Canvas) o2).drawLine(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7);
                    i6 = 0;
                    o6 = null;
                    o7 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintDiagonals;
                    i3 = 0;
                    o3 = null;
                    ((api.android.graphics.Canvas) o2).drawLine(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7);
                case 2:
                    o2 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mText;
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    i3 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mDrawLabel;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintText;
                    i4 = ((api.java.lang.String) o2).length();
                    o5 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextBounds;
                    i6 = 0;
                    o6 = null;
                    ((api.android.graphics.Paint) o3).getTextBounds(o2, i6, i4, o5);
                    o2 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextBounds;
                    i2 = ((api.android.graphics.Rect) o2).width();
                    i0 = i0 - i2;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i2 = 0x40000000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
                    o3 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextBounds;
                    i3 = ((api.android.graphics.Rect) o3).height();
                    i1 = i1 - i3;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    o2 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextBounds;
                    i2 = ((api.android.graphics.Rect) o2).height();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    o2 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextBounds;
                    i3 = (int) Float.intBitsToFloat(i0);
                    i4 = (int) Float.intBitsToFloat(i1);
                    ((api.android.graphics.Rect) o2).offset(i3, i4);
                    o2 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextBounds;
                    i3 = ((api.android.graphics.Rect) o2).left;
                    i4 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mMargin;
                    i3 = i3 - i4;
                    i5 = ((api.android.graphics.Rect) o2).top;
                    i5 = i5 - i4;
                    i6 = ((api.android.graphics.Rect) o2).right;
                    i6 = i6 + i4;
                    i7 = ((api.android.graphics.Rect) o2).bottom;
                    i7 = i7 + i4;
                    ((api.android.graphics.Rect) o2).set(i3, i5, i6, i7);
                    o2 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mTextBounds;
                    o3 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintTextBackground;
                    ((api.android.graphics.Canvas) arg1).drawRect$2(o2, o3);
                    o2 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mText;
                    o3 = ((api.androidx.constraintlayout.utils.widget.MockView) self).mPaintText;
                    ((api.android.graphics.Canvas) arg1).drawText(o2, Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), o3);
                case 5:
                    return;
            }
        }
    }
}
