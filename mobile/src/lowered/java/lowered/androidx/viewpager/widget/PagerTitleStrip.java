package lowered.androidx.viewpager.widget;

/** PagerTitleStrip.java (androidx.viewpager.widget.PagerTitleStrip) */
public final class PagerTitleStrip {
    /** [I */
    public static int[] ATTRS;
    public static final float SIDE_ALPHA = 0x1.3333340000000p-1f;
    /** [I */
    public static int[] TEXT_ATTRS;
    public static final int TEXT_SPACING = 16;
    /** Landroid/widget/TextView; */
    public Object mCurrText;
    public int mGravity;
    public int mLastKnownCurrentPage;
    public float mLastKnownPositionOffset;
    /** Landroid/widget/TextView; */
    public Object mNextText;
    public int mNonPrimaryAlpha;
    /** Landroidx/viewpager/widget/PagerTitleStrip$PageListener; */
    public Object mPageListener;
    /** Landroidx/viewpager/widget/ViewPager; */
    public Object mPager;
    /** Landroid/widget/TextView; */
    public Object mPrevText;
    public int mScaledTextSpacing;
    public int mTextColor;
    public boolean mUpdatingPositions;
    public boolean mUpdatingText;
    /** Ljava/lang/ref/WeakReference; */
    public Object mWatchingAdapter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = 0x1010098;
        i1 = 0x10100af;
        i2 = 0x1010034;
        i3 = 0x1010095;
        o0 = new int[] {i2, i3, i0, i1};
        api.androidx.viewpager.widget.PagerTitleStrip.ATTRS = o0;
        i0 = 0x101038c;
        o0 = new int[] {i0};
        api.androidx.viewpager.widget.PagerTitleStrip.TEXT_ATTRS = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.viewpager.widget.PagerTitleStrip) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$init(arg1, arg2);
                    i0 = -1;
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).mLastKnownCurrentPage = i0;
                    i0 = -1082130432;
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).mLastKnownPositionOffset = Float.intBitsToFloat(i0);
                    o0 = api.androidx.viewpager.widget.PagerTitleStrip$PageListener.$allocate();
                    ((api.androidx.viewpager.widget.PagerTitleStrip$PageListener) o0).$init(self);
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPageListener = o0;
                    o0 = api.android.widget.TextView.$allocate();
                    ((api.android.widget.TextView) o0).$init(arg1);
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPrevText = o0;
                    ((api.android.view.ViewGroup) self).addView(o0);
                    o0 = api.android.widget.TextView.$allocate();
                    ((api.android.widget.TextView) o0).$init(arg1);
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText = o0;
                    ((api.android.view.ViewGroup) self).addView(o0);
                    o0 = api.android.widget.TextView.$allocate();
                    ((api.android.widget.TextView) o0).$init(arg1);
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).mNextText = o0;
                    ((api.android.view.ViewGroup) self).addView(o0);
                    o0 = api.androidx.viewpager.widget.PagerTitleStrip.ATTRS;
                    arg2 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    i0 = 0;
                    o0 = null;
                    i1 = ((api.android.content.res.TypedArray) arg2).getResourceId(i0, i0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPrevText;
                    api.androidx.core.widget.TextViewCompat.setTextAppearance(o2, i1);
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
                    api.androidx.core.widget.TextViewCompat.setTextAppearance(o2, i1);
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mNextText;
                    api.androidx.core.widget.TextViewCompat.setTextAppearance(o2, i1);
                case 2:
                    i2 = 1;
                    i2 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(i2, i0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).setTextSize(i0, Float.intBitsToFloat(i2));
                case 4:
                    i2 = 2;
                    i3 = ((api.android.content.res.TypedArray) arg2).hasValue(i2);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    i2 = ((api.android.content.res.TypedArray) arg2).getColor(i2, i0);
                    o3 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPrevText;
                    ((api.android.widget.TextView) o3).setTextColor(i2);
                    o3 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
                    ((api.android.widget.TextView) o3).setTextColor(i2);
                    o3 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mNextText;
                    ((api.android.widget.TextView) o3).setTextColor(i2);
                case 6:
                    i2 = 3;
                    i3 = 80;
                    i2 = ((api.android.content.res.TypedArray) arg2).getInteger(i2, i3);
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).mGravity = i2;
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    arg2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
                    arg2 = ((api.android.widget.TextView) arg2).getTextColors();
                    iA2 = ((api.android.content.res.ColorStateList) arg2).getDefaultColor();
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).mTextColor = iA2;
                    iA2 = 0x3f19999a;
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).setNonPrimaryAlpha(Float.intBitsToFloat(iA2));
                    arg2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPrevText;
                    o2 = api.android.text.TextUtils$TruncateAt.END;
                    ((api.android.widget.TextView) arg2).setEllipsize(o2);
                    arg2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
                    ((api.android.widget.TextView) arg2).setEllipsize(o2);
                    arg2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mNextText;
                    ((api.android.widget.TextView) arg2).setEllipsize(o2);
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    arg2 = api.androidx.viewpager.widget.PagerTitleStrip.TEXT_ATTRS;
                    arg2 = ((api.android.content.Context) arg1).obtainStyledAttributes(i1, arg2);
                    i0 = ((api.android.content.res.TypedArray) arg2).getBoolean(i0, i0);
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    arg2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPrevText;
                    api.androidx.viewpager.widget.PagerTitleStrip.setSingleLineAllCaps(arg2);
                    arg2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
                    api.androidx.viewpager.widget.PagerTitleStrip.setSingleLineAllCaps(arg2);
                    arg2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mNextText;
                    api.androidx.viewpager.widget.PagerTitleStrip.setSingleLineAllCaps(arg2);
                    block = 10; continue;
                case 9:
                    arg2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPrevText;
                    ((api.android.widget.TextView) arg2).setSingleLine();
                    arg2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
                    ((api.android.widget.TextView) arg2).setSingleLine();
                    arg2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mNextText;
                    ((api.android.widget.TextView) arg2).setSingleLine();
                case 10:
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    arg1 = ((api.android.content.res.Resources) arg1).getDisplayMetrics();
                    iA1 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) arg1).density);
                    iA2 = 0x41800000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(iA2));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).mScaledTextSpacing = iA1;
                    return;
            }
        }
    }

    /** setSingleLineAllCaps(Landroid/widget/TextView;)V */
    public static void setSingleLineAllCaps(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.viewpager.widget.PagerTitleStrip$SingleLineAllCapsTransform.$allocate();
        o1 = ((api.android.view.View) arg1).getContext();
        ((api.androidx.viewpager.widget.PagerTitleStrip$SingleLineAllCapsTransform) o0).$init(o1);
        ((api.android.widget.TextView) arg1).setTransformationMethod(o0);
        return;
    }

    /** getMinHeight()I */
    public static int getMinHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getBackground();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicHeight();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getTextSpacing()I */
    public static int getTextSpacing(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mScaledTextSpacing;
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$onAttachedToWindow();
                    o0 = ((api.android.view.View) self).getParent();
                    i1 = (o0 instanceof api.androidx.viewpager.widget.ViewPager ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.viewpager.widget.ViewPager.class);
                    o1 = ((api.androidx.viewpager.widget.ViewPager) o0).getAdapter();
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPageListener;
                    ((api.androidx.viewpager.widget.ViewPager) o0).setInternalPageChangeListener(o2);
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPageListener;
                    ((api.androidx.viewpager.widget.ViewPager) o0).addOnAdapterChangeListener(o2);
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPager = o0;
                    o0 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mWatchingAdapter;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.androidx.viewpager.widget.PagerAdapter.class);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).updateAdapter(o0, o1);
                    return;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "PagerTitleStrip must be a direct child of a ViewPager.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$onDetachedFromWindow();
                    o0 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPager;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) o0).getAdapter();
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).updateAdapter(o0, o1);
                    o0 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPager;
                    ((api.androidx.viewpager.widget.ViewPager) o0).setInternalPageChangeListener(o1);
                    o0 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPager;
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPageListener;
                    ((api.androidx.viewpager.widget.ViewPager) o0).removeOnAdapterChangeListener(o2);
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPager = o1;
                case 2:
                    return;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPager;
                    if (oA1 == null) { block = 5; continue; }
                case 1:
                    arg1 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.PagerTitleStrip) self).mLastKnownPositionOffset);
                    arg2 = 0;
                    oA2 = null;
                    arg3 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg1), Float.intBitsToFloat(arg2));
                    if (arg3 < 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = arg2;
                case 4:
                    arg2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mLastKnownCurrentPage;
                    arg3 = 1;
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).updateTextPositions(arg2, Float.intBitsToFloat(arg1), arg3);
                case 5:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i1 = 0x40000000;
                    if (i0 != i1) { block = 5; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).getPaddingTop();
                    i2 = ((api.android.view.View) self).getPaddingBottom();
                    i0 = i0 + i2;
                    i2 = -2;
                    i3 = api.android.view.ViewGroup.getChildMeasureSpec(arg2, i0, i2);
                    i4 = api.android.view.View$MeasureSpec.getSize(arg1);
                    i5 = Float.floatToRawIntBits((float) i4);
                    i6 = 0x3e4ccccd;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i6));
                    i5 = (int) Float.intBitsToFloat(i5);
                    arg1 = api.android.view.ViewGroup.getChildMeasureSpec(arg1, i5, i2);
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPrevText;
                    ((api.android.view.View) o2).measure(arg1, i3);
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
                    ((api.android.view.View) o2).measure(arg1, i3);
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mNextText;
                    ((api.android.view.View) o2).measure(arg1, i3);
                    arg1 = api.android.view.View$MeasureSpec.getMode(arg2);
                    if (arg1 != i1) { block = 3; continue; }
                case 2:
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg2);
                    block = 4; continue;
                case 3:
                    oA1 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
                    arg1 = ((api.android.view.View) oA1).getMeasuredHeight();
                    i1 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).getMinHeight();
                    arg1 = arg1 + i0;
                    arg1 = api.java.lang.Math.max(i1, arg1);
                case 4:
                    o0 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
                    i0 = ((api.android.view.View) o0).getMeasuredState();
                    i0 = i0 << 16;
                    arg1 = api.android.view.View.resolveSizeAndState(arg1, arg2, i0);
                    ((api.android.view.View) self).setMeasuredDimension(i4, arg1);
                    return;
                case 5:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "Must measure with an exact width";
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** requestLayout()V */
    public static void requestLayout(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mUpdatingText;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** setGravity(I)V */
    public static void setGravity(Object self, int arg1) throws Throwable {
        ((api.androidx.viewpager.widget.PagerTitleStrip) self).mGravity = arg1;
        ((api.androidx.viewpager.widget.PagerTitleStrip) self).requestLayout();
        return;
    }

    /** setNonPrimaryAlpha(F)V */
    public static void setNonPrimaryAlpha(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0x437f0000;
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
        bits1 = (int) Float.intBitsToFloat(bits1);
        bits1 = bits1 & 255;
        ((api.androidx.viewpager.widget.PagerTitleStrip) self).mNonPrimaryAlpha = bits1;
        bits1 = bits1 << 24;
        i0 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mTextColor;
        i1 = 0xffffff;
        i0 = i0 & i1;
        bits1 = bits1 | i0;
        o0 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPrevText;
        ((api.android.widget.TextView) o0).setTextColor(bits1);
        o0 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mNextText;
        ((api.android.widget.TextView) o0).setTextColor(bits1);
        return;
    }

    /** setTextColor(I)V */
    public static void setTextColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.viewpager.widget.PagerTitleStrip) self).mTextColor = arg1;
        o0 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
        ((api.android.widget.TextView) o0).setTextColor(arg1);
        arg1 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mNonPrimaryAlpha;
        arg1 = arg1 << 24;
        i0 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mTextColor;
        i1 = 0xffffff;
        i0 = i0 & i1;
        arg1 = arg1 | i0;
        o0 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPrevText;
        ((api.android.widget.TextView) o0).setTextColor(arg1);
        o0 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mNextText;
        ((api.android.widget.TextView) o0).setTextColor(arg1);
        return;
    }

    /** setTextSize(IF)V */
    public static void setTextSize(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        o0 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPrevText;
        ((api.android.widget.TextView) o0).setTextSize(arg1, Float.intBitsToFloat(bits2));
        o0 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
        ((api.android.widget.TextView) o0).setTextSize(arg1, Float.intBitsToFloat(bits2));
        o0 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mNextText;
        ((api.android.widget.TextView) o0).setTextSize(arg1, Float.intBitsToFloat(bits2));
        return;
    }

    /** setTextSpacing(I)V */
    public static void setTextSpacing(Object self, int arg1) throws Throwable {
        ((api.androidx.viewpager.widget.PagerTitleStrip) self).mScaledTextSpacing = arg1;
        ((api.androidx.viewpager.widget.PagerTitleStrip) self).requestLayout();
        return;
    }

    /** updateAdapter(Landroidx/viewpager/widget/PagerAdapter;Landroidx/viewpager/widget/PagerAdapter;)V */
    public static void updateAdapter(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPageListener;
                    ((api.androidx.viewpager.widget.PagerAdapter) arg1).unregisterDataSetObserver(o0);
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).mWatchingAdapter = arg1;
                case 2:
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPageListener;
                    ((api.androidx.viewpager.widget.PagerAdapter) arg2).registerDataSetObserver(arg1);
                    arg1 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) arg1).$init(arg2);
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).mWatchingAdapter = arg1;
                case 4:
                    arg1 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPager;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    i0 = -1;
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).mLastKnownCurrentPage = i0;
                    i0 = -1082130432;
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).mLastKnownPositionOffset = Float.intBitsToFloat(i0);
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) arg1).getCurrentItem();
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).updateText(iA1, arg2);
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).requestLayout();
                case 6:
                    return;
            }
        }
    }

    /** updateText(ILandroidx/viewpager/widget/PagerAdapter;)V */
    public static void updateText(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.viewpager.widget.PagerAdapter) arg2).getCount();
                    block = 3; continue;
                case 2:
                    i1 = i0;
                case 3:
                    i2 = 1;
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).mUpdatingText = i2;
                    i3 = 0;
                    o3 = null;
                    if (arg1 < i2) { block = 6; continue; }
                case 4:
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    i2 = arg1 + -1;
                    o2 = ((api.androidx.viewpager.widget.PagerAdapter) arg2).getPageTitle(i2);
                    block = 7; continue;
                case 6:
                    o2 = o3;
                case 7:
                    o4 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPrevText;
                    ((api.android.widget.TextView) o4).setText(o2);
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
                    if (arg2 == null) { block = 10; continue; }
                case 8:
                    if (arg1 >= i1) { block = 10; continue; }
                case 9:
                    o4 = ((api.androidx.viewpager.widget.PagerAdapter) arg2).getPageTitle(arg1);
                    block = 11; continue;
                case 10:
                    o4 = o3;
                case 11:
                    ((api.android.widget.TextView) o2).setText(o4);
                    i2 = arg1 + 1;
                    if (i2 >= i1) { block = 14; continue; }
                case 12:
                    if (arg2 == null) { block = 14; continue; }
                case 13:
                    o3 = ((api.androidx.viewpager.widget.PagerAdapter) arg2).getPageTitle(i2);
                case 14:
                    arg2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mNextText;
                    ((api.android.widget.TextView) arg2).setText(o3);
                    iA2 = ((api.android.view.View) self).getWidth();
                    i1 = ((api.android.view.View) self).getPaddingLeft();
                    iA2 = iA2 - i1;
                    i1 = ((api.android.view.View) self).getPaddingRight();
                    iA2 = iA2 - i1;
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    i1 = 0x3f4ccccd;
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(i1));
                    iA2 = (int) Float.intBitsToFloat(iA2);
                    iA2 = api.java.lang.Math.max(i0, iA2);
                    i1 = -2147483648;
                    iA2 = api.android.view.View$MeasureSpec.makeMeasureSpec(iA2, i1);
                    i2 = ((api.android.view.View) self).getHeight();
                    i3 = ((api.android.view.View) self).getPaddingTop();
                    i2 = i2 - i3;
                    i3 = ((api.android.view.View) self).getPaddingBottom();
                    i2 = i2 - i3;
                    i2 = api.java.lang.Math.max(i0, i2);
                    i1 = api.android.view.View$MeasureSpec.makeMeasureSpec(i2, i1);
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mPrevText;
                    ((api.android.view.View) o2).measure(iA2, i1);
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mCurrText;
                    ((api.android.view.View) o2).measure(iA2, i1);
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mNextText;
                    ((api.android.view.View) o2).measure(iA2, i1);
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).mLastKnownCurrentPage = arg1;
                    iA2 = ((api.androidx.viewpager.widget.PagerTitleStrip) self).mUpdatingPositions;
                    if (iA2 != 0) { block = 16; continue; }
                case 15:
                    iA2 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.PagerTitleStrip) self).mLastKnownPositionOffset);
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).updateTextPositions(arg1, Float.intBitsToFloat(iA2), i0);
                case 16:
                    ((api.androidx.viewpager.widget.PagerTitleStrip) self).mUpdatingText = i0;
                    return;
            }
        }
    }

    /** updateTextPositions(IFZ)V */
    public static void updateTextPositions(Object self, int arg1, float arg2, int arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o12 = null, o14 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = arg1;
                    i2 = bits2;
                    i3 = ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mLastKnownCurrentPage;
                    if (i1 == i3) { block = 2; continue; }
                case 1:
                    o3 = ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mPager;
                    o3 = ((api.androidx.viewpager.widget.ViewPager) o3).getAdapter();
                    ((api.androidx.viewpager.widget.PagerTitleStrip) o0).updateText(i1, o3);
                    block = 5; continue;
                case 2:
                    if (arg3 != 0) { block = 5; continue; }
                case 3:
                    i1 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.PagerTitleStrip) o0).mLastKnownPositionOffset);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    i1 = 1;
                    ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mUpdatingPositions = i1;
                    o1 = ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mPrevText;
                    i1 = ((api.android.view.View) o1).getMeasuredWidth();
                    o3 = ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mCurrText;
                    i3 = ((api.android.view.View) o3).getMeasuredWidth();
                    o4 = ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mNextText;
                    i4 = ((api.android.view.View) o4).getMeasuredWidth();
                    i5 = i3 / 2;
                    i6 = ((api.android.view.View) self).getWidth();
                    i7 = ((api.android.view.View) self).getHeight();
                    i8 = ((api.android.view.View) self).getPaddingLeft();
                    i9 = ((api.android.view.View) self).getPaddingRight();
                    i10 = ((api.android.view.View) self).getPaddingTop();
                    i11 = ((api.android.view.View) self).getPaddingBottom();
                    i12 = i8 + i5;
                    i13 = i9 + i5;
                    i12 = i6 - i12;
                    i12 = i12 - i13;
                    i14 = 0x3f000000;
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) + Float.intBitsToFloat(i2));
                    i15 = 0x3f800000;
                    i16 = bridge.Runtime.cmpl(Float.intBitsToFloat(i14), Float.intBitsToFloat(i15));
                    if (i16 <= 0) { block = 7; continue; }
                case 6:
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) - Float.intBitsToFloat(i15));
                case 7:
                    i13 = i6 - i13;
                    i12 = Float.floatToRawIntBits((float) i12);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) * Float.intBitsToFloat(i14));
                    i12 = (int) Float.intBitsToFloat(i12);
                    i13 = i13 - i12;
                    i13 = i13 - i5;
                    i3 = i3 + i13;
                    o5 = ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mPrevText;
                    i5 = ((api.android.widget.TextView) o5).getBaseline();
                    o12 = ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mCurrText;
                    i12 = ((api.android.widget.TextView) o12).getBaseline();
                    o14 = ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mNextText;
                    i14 = ((api.android.widget.TextView) o14).getBaseline();
                    i15 = api.java.lang.Math.max(i5, i12);
                    i15 = api.java.lang.Math.max(i15, i14);
                    i5 = i15 - i5;
                    i12 = i15 - i12;
                    i15 = i15 - i14;
                    o14 = ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mPrevText;
                    i14 = ((api.android.view.View) o14).getMeasuredHeight();
                    i14 = i14 + i5;
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mCurrText;
                    i2 = ((api.android.view.View) o2).getMeasuredHeight();
                    i2 = i2 + i12;
                    arg1 = i4;
                    o4 = ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mNextText;
                    i4 = ((api.android.view.View) o4).getMeasuredHeight();
                    i4 = i4 + i15;
                    i2 = api.java.lang.Math.max(i14, i2);
                    i2 = api.java.lang.Math.max(i2, i4);
                    i4 = ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mGravity;
                    i4 = i4 & 112;
                    i14 = 16;
                    if (i4 == i14) { block = 12; continue; }
                case 8:
                    i14 = 80;
                    if (i4 == i14) { block = 10; continue; }
                case 9:
                    i5 = i5 + i10;
                    i12 = i12 + i10;
                    i10 = i10 + i15;
                    block = 13; continue;
                case 10:
                    i7 = i7 - i11;
                    i7 = i7 - i2;
                case 11:
                    i5 = i5 + i7;
                    i12 = i12 + i7;
                    i10 = i7 + i15;
                    block = 13; continue;
                case 12:
                    i7 = i7 - i10;
                    i7 = i7 - i11;
                    i7 = i7 - i2;
                    i7 = i7 / 2;
                    block = 11; continue;
                case 13:
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mCurrText;
                    i4 = ((api.android.view.View) o2).getMeasuredHeight();
                    i4 = i4 + i12;
                    ((api.android.view.View) o2).layout(i13, i12, i3, i4);
                    i2 = ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mScaledTextSpacing;
                    i13 = i13 - i2;
                    i13 = i13 - i1;
                    i2 = api.java.lang.Math.min(i8, i13);
                    o4 = ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mPrevText;
                    i1 = i1 + i2;
                    i7 = ((api.android.view.View) o4).getMeasuredHeight();
                    i7 = i7 + i5;
                    ((api.android.view.View) o4).layout(i2, i5, i1, i7);
                    i6 = i6 - i9;
                    i6 = i6 - arg1;
                    i1 = ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mScaledTextSpacing;
                    i3 = i3 + i1;
                    i1 = api.java.lang.Math.max(i6, i3);
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mNextText;
                    i4 = i1 + arg1;
                    i3 = ((api.android.view.View) o2).getMeasuredHeight();
                    i3 = i3 + i10;
                    ((api.android.view.View) o2).layout(i1, i10, i4, i3);
                    i1 = bits2;
                    ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mLastKnownPositionOffset = Float.intBitsToFloat(i1);
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mUpdatingPositions = i1;
                    return;
            }
        }
    }
}
