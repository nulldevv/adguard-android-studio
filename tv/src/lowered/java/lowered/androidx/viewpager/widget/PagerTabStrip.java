package lowered.androidx.viewpager.widget;

/** PagerTabStrip.java (androidx.viewpager.widget.PagerTabStrip) */
public final class PagerTabStrip {
    public static final int FULL_UNDERLINE_HEIGHT = 1;
    public static final int INDICATOR_HEIGHT = 3;
    public static final int MIN_PADDING_BOTTOM = 6;
    public static final int MIN_STRIP_HEIGHT = 32;
    public static final int MIN_TEXT_SPACING = 64;
    public static final int TAB_PADDING = 16;
    public static final int TAB_SPACING = 32;
    public static final String TAG = "PagerTabStrip";
    public boolean mDrawFullUnderline;
    public boolean mDrawFullUnderlineSet;
    public int mFullUnderlineHeight;
    public boolean mIgnoreTap;
    public int mIndicatorColor;
    public int mIndicatorHeight;
    public float mInitialMotionX;
    public float mInitialMotionY;
    public int mMinPaddingBottom;
    public int mMinStripHeight;
    public int mMinTextSpacing;
    public int mTabAlpha;
    public int mTabPadding;
    /** Landroid/graphics/Paint; */
    public Object mTabPaint;
    /** Landroid/graphics/Rect; */
    public Object mTempRect;
    public int mTouchSlop;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.viewpager.widget.PagerTabStrip) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).$init(arg1, arg2);
                    arg2 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) arg2).$init();
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mTabPaint = arg2;
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mTempRect = o0;
                    i0 = 255;
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mTabAlpha = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mDrawFullUnderline = i0;
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mDrawFullUnderlineSet = i0;
                    i1 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mTextColor;
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mIndicatorColor = i1;
                    ((api.android.graphics.Paint) arg2).setColor(i1);
                    arg2 = ((api.android.content.Context) arg1).getResources();
                    arg2 = ((api.android.content.res.Resources) arg2).getDisplayMetrics();
                    iA2 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) arg2).density);
                    i1 = 0x40400000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(iA2));
                    i2 = 0x3f000000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mIndicatorHeight = i1;
                    i1 = 0x40c00000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(iA2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mMinPaddingBottom = i1;
                    i1 = 0x42800000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(iA2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mMinTextSpacing = i1;
                    i1 = 0x41800000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(iA2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mTabPadding = i1;
                    i1 = 0x3f800000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(iA2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mFullUnderlineHeight = i1;
                    i1 = 0x42000000;
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(i1));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) + Float.intBitsToFloat(i2));
                    iA2 = (int) Float.intBitsToFloat(iA2);
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mMinStripHeight = iA2;
                    arg1 = api.android.view.ViewConfiguration.get(arg1);
                    iA1 = ((api.android.view.ViewConfiguration) arg1).getScaledTouchSlop();
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mTouchSlop = iA1;
                    iA1 = ((api.android.view.View) self).getPaddingLeft();
                    iA2 = ((api.android.view.View) self).getPaddingTop();
                    i1 = ((api.android.view.View) self).getPaddingRight();
                    i2 = ((api.android.view.View) self).getPaddingBottom();
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).setPadding(iA1, iA2, i1, i2);
                    iA1 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).getTextSpacing();
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).setTextSpacing(iA1);
                    ((api.android.view.View) self).setWillNotDraw(i0);
                    arg1 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPrevText;
                    iA2 = 1;
                    ((api.android.view.View) arg1).setFocusable(iA2);
                    arg1 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPrevText;
                    o0 = api.androidx.viewpager.widget.PagerTabStrip$1.$allocate();
                    ((api.androidx.viewpager.widget.PagerTabStrip$1) o0).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(o0);
                    arg1 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mNextText;
                    ((api.android.view.View) arg1).setFocusable(iA2);
                    arg1 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mNextText;
                    o0 = api.androidx.viewpager.widget.PagerTabStrip$2.$allocate();
                    ((api.androidx.viewpager.widget.PagerTabStrip$2) o0).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(o0);
                    arg1 = ((api.android.view.View) self).getBackground();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mDrawFullUnderline = iA2;
                case 2:
                    return;
            }
        }
    }

    /** getDrawFullUnderline()Z */
    public static int getDrawFullUnderline(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mDrawFullUnderline;
        return i0;
    }

    /** getMinHeight()I */
    public static int getMinHeight(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).$parent$getMinHeight();
        i1 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mMinStripHeight;
        i0 = api.java.lang.Math.max(i0, i1);
        return i0;
    }

    /** getTabIndicatorColor()I */
    public static int getTabIndicatorColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mIndicatorColor;
        return i0;
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o6 = null, o8 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onDraw(arg1);
                    i0 = ((api.android.view.View) self).getHeight();
                    o1 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
                    i1 = ((api.android.view.View) o1).getLeft();
                    i2 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mTabPadding;
                    i1 = i1 - i2;
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
                    i2 = ((api.android.view.View) o2).getRight();
                    i3 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mTabPadding;
                    i2 = i2 + i3;
                    i3 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mIndicatorHeight;
                    i3 = i0 - i3;
                    o4 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mTabPaint;
                    i5 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mTabAlpha;
                    i5 = i5 << 24;
                    i6 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mIndicatorColor;
                    i7 = 0xffffff;
                    i6 = i6 & i7;
                    i5 = i5 | i6;
                    ((api.android.graphics.Paint) o4).setColor(i5);
                    i9 = Float.floatToRawIntBits((float) i1);
                    i10 = Float.floatToRawIntBits((float) i3);
                    i11 = Float.floatToRawIntBits((float) i2);
                    i5 = Float.floatToRawIntBits((float) i0);
                    o13 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mTabPaint;
                    o8 = arg1;
                    i12 = i5;
                    ((api.android.graphics.Canvas) o8).drawRect(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), o13);
                    i1 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mDrawFullUnderline;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mTabPaint;
                    i2 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mIndicatorColor;
                    i2 = i2 & i7;
                    i3 = -16777216;
                    i2 = i2 | i3;
                    ((api.android.graphics.Paint) o1).setColor(i2);
                    i1 = ((api.android.view.View) self).getPaddingLeft();
                    i2 = Float.floatToRawIntBits((float) i1);
                    i1 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mFullUnderlineHeight;
                    i0 = i0 - i1;
                    i3 = Float.floatToRawIntBits((float) i0);
                    i0 = ((api.android.view.View) self).getWidth();
                    i1 = ((api.android.view.View) self).getPaddingRight();
                    i0 = i0 - i1;
                    i4 = Float.floatToRawIntBits((float) i0);
                    o6 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mTabPaint;
                    o1 = arg1;
                    ((api.android.graphics.Canvas) o1).drawRect(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6);
                case 2:
                    return;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getAction();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i2 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mIgnoreTap;
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i3 = 1;
                    if (i0 == 0) { block = 14; continue; }
                case 4:
                    if (i0 == i3) { block = 10; continue; }
                case 5:
                    i1 = 2;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    block = 15; continue;
                case 7:
                    i0 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.PagerTabStrip) self).mInitialMotionX);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i2)));
                    i1 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mTouchSlop;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 > 0) { block = 9; continue; }
                case 8:
                    i0 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.PagerTabStrip) self).mInitialMotionY);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i0));
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA1)));
                    i0 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mTouchSlop;
                    i0 = Float.floatToRawIntBits((float) i0);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
                    if (iA1 <= 0) { block = 15; continue; }
                case 9:
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mIgnoreTap = i3;
                    block = 15; continue;
                case 10:
                    arg1 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
                    iA1 = ((api.android.view.View) arg1).getLeft();
                    i0 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mTabPadding;
                    iA1 = iA1 - i0;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    iA1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(iA1));
                    if (iA1 >= 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPager;
                    i0 = ((api.androidx.viewpager.widget.ViewPager) arg1).getCurrentItem();
                    i0 = i0 - i3;
                    ((api.androidx.viewpager.widget.ViewPager) arg1).setCurrentItem(i0);
                    block = 15; continue;
                case 12:
                    arg1 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
                    iA1 = ((api.android.view.View) arg1).getRight();
                    i0 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mTabPadding;
                    iA1 = iA1 + i0;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(iA1));
                    if (iA1 <= 0) { block = 15; continue; }
                case 13:
                    arg1 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPager;
                    i0 = ((api.androidx.viewpager.widget.ViewPager) arg1).getCurrentItem();
                    i0 = i0 + i3;
                    ((api.androidx.viewpager.widget.ViewPager) arg1).setCurrentItem(i0);
                    block = 15; continue;
                case 14:
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mInitialMotionX = Float.intBitsToFloat(i2);
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mInitialMotionY = Float.intBitsToFloat(iA1);
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mIgnoreTap = i1;
                case 15:
                    return i3;
            }
        }
    }

    /** setBackgroundColor(I)V */
    public static void setBackgroundColor(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setBackgroundColor(arg1);
                    i0 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mDrawFullUnderlineSet;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = -16777216;
                    arg1 = arg1 & i0;
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mDrawFullUnderline = arg1;
                case 5:
                    return;
            }
        }
    }

    /** setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackgroundDrawable(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setBackgroundDrawable(arg1);
                    i0 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mDrawFullUnderlineSet;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mDrawFullUnderline = iA1;
                case 5:
                    return;
            }
        }
    }

    /** setBackgroundResource(I)V */
    public static void setBackgroundResource(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setBackgroundResource(arg1);
                    i0 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mDrawFullUnderlineSet;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    ((api.androidx.viewpager.widget.PagerTabStrip) self).mDrawFullUnderline = arg1;
                case 5:
                    return;
            }
        }
    }

    /** setDrawFullUnderline(Z)V */
    public static void setDrawFullUnderline(Object self, int arg1) throws Throwable {
        ((api.androidx.viewpager.widget.PagerTabStrip) self).mDrawFullUnderline = arg1;
        arg1 = 1;
        ((api.androidx.viewpager.widget.PagerTabStrip) self).mDrawFullUnderlineSet = arg1;
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setPadding(IIII)V */
    public static void setPadding(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mMinPaddingBottom;
                    if (arg4 >= i0) { block = 2; continue; }
                case 1:
                    arg4 = i0;
                case 2:
                    ((api.android.view.View) self).$parent$setPadding(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** setTabIndicatorColor(I)V */
    public static void setTabIndicatorColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.viewpager.widget.PagerTabStrip) self).mIndicatorColor = arg1;
        o0 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mTabPaint;
        ((api.android.graphics.Paint) o0).setColor(arg1);
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setTabIndicatorColorResource(I)V */
    public static void setTabIndicatorColorResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getContext();
        arg1 = api.androidx.core.content.ContextCompat.getColor(o0, arg1);
        ((api.androidx.viewpager.widget.PagerTabStrip) self).setTabIndicatorColor(arg1);
        return;
    }

    /** setTextSpacing(I)V */
    public static void setTextSpacing(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mMinTextSpacing;
                    if (arg1 >= i0) { block = 2; continue; }
                case 1:
                    arg1 = i0;
                case 2:
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).$parent$setTextSpacing(arg1);
                    return;
            }
        }
    }

    /** updateTextPositions(IFZ)V */
    public static void updateTextPositions(Object self, int arg1, float arg2, int arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mTempRect;
        i1 = ((api.android.view.View) self).getHeight();
        o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
        i2 = ((api.android.view.View) o2).getLeft();
        i3 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mTabPadding;
        i2 = i2 - i3;
        o3 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
        i3 = ((api.android.view.View) o3).getRight();
        i4 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mTabPadding;
        i3 = i3 + i4;
        i4 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mIndicatorHeight;
        i4 = i1 - i4;
        ((api.android.graphics.Rect) o0).set(i2, i4, i3, i1);
        ((api.androidx.viewpager.widget.PagerTitleStrip) self).$parent$updateTextPositions(arg1, Float.intBitsToFloat(bits2), arg3);
        arg1 = 0x3f000000;
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(arg1));
        arg1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits2)));
        bits2 = 0x40000000;
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(bits2));
        bits2 = 0x437f0000;
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(bits2));
        arg1 = (int) Float.intBitsToFloat(arg1);
        ((api.androidx.viewpager.widget.PagerTabStrip) self).mTabAlpha = arg1;
        oA1 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
        arg1 = ((api.android.view.View) oA1).getLeft();
        bits2 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mTabPadding;
        arg1 = arg1 - bits2;
        oA2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
        bits2 = ((api.android.view.View) oA2).getRight();
        arg3 = ((api.androidx.viewpager.widget.PagerTabStrip) self).mTabPadding;
        bits2 = bits2 + arg3;
        ((api.android.graphics.Rect) o0).union(arg1, i4, bits2, i1);
        ((api.android.view.View) self).invalidate(o0);
        return;
    }
}
