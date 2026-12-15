package lowered.androidx.cardview.widget;

/** CardView.java (androidx.cardview.widget.CardView) */
public final class CardView {
    /** [I */
    public static int[] COLOR_BACKGROUND_ATTR;
    /** Landroidx/cardview/widget/CardViewImpl; */
    public static Object IMPL;
    /** Landroidx/cardview/widget/CardViewDelegate; */
    public Object mCardViewDelegate;
    public boolean mCompatPadding;
    /** Landroid/graphics/Rect; */
    public Object mContentPadding;
    public boolean mPreventCornerOverlap;
    /** Landroid/graphics/Rect; */
    public Object mShadowBounds;
    public int mUserSetMinHeight;
    public int mUserSetMinWidth;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0x1010031;
        o0 = new int[] {i0};
        api.androidx.cardview.widget.CardView.COLOR_BACKGROUND_ATTR = o0;
        o0 = api.androidx.cardview.widget.CardViewApi21Impl.$allocate();
        ((api.androidx.cardview.widget.CardViewApi21Impl) o0).$init();
        api.androidx.cardview.widget.CardView.IMPL = o0;
        ((api.androidx.cardview.widget.CardViewImpl) o0).initStatic();
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.cardview.widget.CardView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.cardview.R$attr.cardViewStyle;
        ((api.androidx.cardview.widget.CardView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.FrameLayout) self).$init(arg1, arg2, arg3);
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.androidx.cardview.widget.CardView) self).mContentPadding = o0;
                    o1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o1).$init();
                    ((api.androidx.cardview.widget.CardView) self).mShadowBounds = o1;
                    o3 = api.androidx.cardview.widget.CardView$1.$allocate();
                    ((api.androidx.cardview.widget.CardView$1) o3).$init(self);
                    ((api.androidx.cardview.widget.CardView) self).mCardViewDelegate = o3;
                    o1 = api.androidx.cardview.R$styleable.CardView;
                    i2 = api.androidx.cardview.R$style.CardView;
                    arg2 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o1, arg3, i2);
                    arg3 = api.androidx.cardview.R$styleable.CardView_cardBackgroundColor;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    i1 = 0;
                    o1 = null;
                    if (arg3 == 0) { block = 3; continue; }
                case 1:
                    arg3 = api.androidx.cardview.R$styleable.CardView_cardBackgroundColor;
                    oA3 = ((api.android.content.res.TypedArray) arg2).getColorStateList(arg3);
                case 2:
                    o5 = oA3;
                    block = 7; continue;
                case 3:
                    oA3 = ((api.android.view.View) self).getContext();
                    o2 = api.androidx.cardview.widget.CardView.COLOR_BACKGROUND_ATTR;
                    oA3 = ((api.android.content.Context) oA3).obtainStyledAttributes(o2);
                    i2 = ((api.android.content.res.TypedArray) oA3).getColor(i1, i1);
                    ((api.android.content.res.TypedArray) oA3).recycle();
                    arg3 = 3;
                    oA3 = new float[arg3];
                    api.android.graphics.Color.colorToHSV(i2, oA3);
                    i2 = 2;
                    arg3 = Float.floatToRawIntBits(((float[]) oA3)[i2]);
                    i2 = 0x3f000000;
                    arg3 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg3), Float.intBitsToFloat(i2));
                    if (arg3 <= 0) { block = 5; continue; }
                case 4:
                    oA3 = ((api.android.view.View) self).getResources();
                    i2 = api.androidx.cardview.R$color.cardview_light_background;
                    arg3 = ((api.android.content.res.Resources) oA3).getColor(i2);
                    block = 6; continue;
                case 5:
                    oA3 = ((api.android.view.View) self).getResources();
                    i2 = api.androidx.cardview.R$color.cardview_dark_background;
                    arg3 = ((api.android.content.res.Resources) oA3).getColor(i2);
                case 6:
                    oA3 = api.android.content.res.ColorStateList.valueOf(arg3);
                    block = 2; continue;
                case 7:
                    arg3 = api.androidx.cardview.R$styleable.CardView_cardCornerRadius;
                    i2 = 0;
                    o2 = null;
                    i6 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getDimension(arg3, Float.intBitsToFloat(i2)));
                    arg3 = api.androidx.cardview.R$styleable.CardView_cardElevation;
                    i7 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getDimension(arg3, Float.intBitsToFloat(i2)));
                    arg3 = api.androidx.cardview.R$styleable.CardView_cardMaxElevation;
                    arg3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getDimension(arg3, Float.intBitsToFloat(i2)));
                    i2 = api.androidx.cardview.R$styleable.CardView_cardUseCompatPadding;
                    i2 = ((api.android.content.res.TypedArray) arg2).getBoolean(i2, i1);
                    ((api.androidx.cardview.widget.CardView) self).mCompatPadding = i2;
                    i2 = api.androidx.cardview.R$styleable.CardView_cardPreventCornerOverlap;
                    i4 = 1;
                    i2 = ((api.android.content.res.TypedArray) arg2).getBoolean(i2, i4);
                    ((api.androidx.cardview.widget.CardView) self).mPreventCornerOverlap = i2;
                    i2 = api.androidx.cardview.R$styleable.CardView_contentPadding;
                    i2 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(i2, i1);
                    i4 = api.androidx.cardview.R$styleable.CardView_contentPaddingLeft;
                    i4 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(i4, i2);
                    ((api.android.graphics.Rect) o0).left = i4;
                    i4 = api.androidx.cardview.R$styleable.CardView_contentPaddingTop;
                    i4 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(i4, i2);
                    ((api.android.graphics.Rect) o0).top = i4;
                    i4 = api.androidx.cardview.R$styleable.CardView_contentPaddingRight;
                    i4 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(i4, i2);
                    ((api.android.graphics.Rect) o0).right = i4;
                    i4 = api.androidx.cardview.R$styleable.CardView_contentPaddingBottom;
                    i2 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(i4, i2);
                    ((api.android.graphics.Rect) o0).bottom = i2;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(arg3));
                    if (i0 <= 0) { block = 9; continue; }
                case 8:
                    i8 = i7;
                    block = 10; continue;
                case 9:
                    i8 = arg3;
                case 10:
                    arg3 = api.androidx.cardview.R$styleable.CardView_android_minWidth;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, i1);
                    ((api.androidx.cardview.widget.CardView) self).mUserSetMinWidth = arg3;
                    arg3 = api.androidx.cardview.R$styleable.CardView_android_minHeight;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(arg3, i1);
                    ((api.androidx.cardview.widget.CardView) self).mUserSetMinHeight = arg3;
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    o2 = api.androidx.cardview.widget.CardView.IMPL;
                    o4 = arg1;
                    ((api.androidx.cardview.widget.CardViewImpl) o2).initialize(o3, o4, o5, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    return;
            }
        }
    }

    /** access$001(Landroidx/cardview/widget/CardView;IIII)V */
    public static void access$001(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.android.view.View) arg1).$parent$setPadding(arg2, arg3, arg4, arg5);
        return;
    }

    /** access$101(Landroidx/cardview/widget/CardView;I)V */
    public static void access$101(Object arg1, int arg2) throws Throwable {
        ((api.android.view.View) arg1).$parent$setMinimumWidth(arg2);
        return;
    }

    /** access$201(Landroidx/cardview/widget/CardView;I)V */
    public static void access$201(Object arg1, int arg2) throws Throwable {
        ((api.android.view.View) arg1).$parent$setMinimumHeight(arg2);
        return;
    }

    /** getCardBackgroundColor()Landroid/content/res/ColorStateList; */
    public static Object getCardBackgroundColor(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.cardview.widget.CardView.IMPL;
        o1 = ((api.androidx.cardview.widget.CardView) self).mCardViewDelegate;
        o0 = ((api.androidx.cardview.widget.CardViewImpl) o0).getBackgroundColor(o1);
        return o0;
    }

    /** getCardElevation()F */
    public static float getCardElevation(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.androidx.cardview.widget.CardView.IMPL;
        o1 = ((api.androidx.cardview.widget.CardView) self).mCardViewDelegate;
        i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.CardViewImpl) o0).getElevation(o1));
        return Float.intBitsToFloat(i0);
    }

    /** getContentPaddingBottom()I */
    public static int getContentPaddingBottom(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.cardview.widget.CardView) self).mContentPadding;
        i0 = ((api.android.graphics.Rect) o0).bottom;
        return i0;
    }

    /** getContentPaddingLeft()I */
    public static int getContentPaddingLeft(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.cardview.widget.CardView) self).mContentPadding;
        i0 = ((api.android.graphics.Rect) o0).left;
        return i0;
    }

    /** getContentPaddingRight()I */
    public static int getContentPaddingRight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.cardview.widget.CardView) self).mContentPadding;
        i0 = ((api.android.graphics.Rect) o0).right;
        return i0;
    }

    /** getContentPaddingTop()I */
    public static int getContentPaddingTop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.cardview.widget.CardView) self).mContentPadding;
        i0 = ((api.android.graphics.Rect) o0).top;
        return i0;
    }

    /** getMaxCardElevation()F */
    public static float getMaxCardElevation(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.androidx.cardview.widget.CardView.IMPL;
        o1 = ((api.androidx.cardview.widget.CardView) self).mCardViewDelegate;
        i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.CardViewImpl) o0).getMaxElevation(o1));
        return Float.intBitsToFloat(i0);
    }

    /** getPreventCornerOverlap()Z */
    public static int getPreventCornerOverlap(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.cardview.widget.CardView) self).mPreventCornerOverlap;
        return i0;
    }

    /** getRadius()F */
    public static float getRadius(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.androidx.cardview.widget.CardView.IMPL;
        o1 = ((api.androidx.cardview.widget.CardView) self).mCardViewDelegate;
        i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.CardViewImpl) o0).getRadius(o1));
        return Float.intBitsToFloat(i0);
    }

    /** getUseCompatPadding()Z */
    public static int getUseCompatPadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.cardview.widget.CardView) self).mCompatPadding;
        return i0;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.cardview.widget.CardView.IMPL;
                    i1 = (o0 instanceof api.androidx.cardview.widget.CardViewApi21Impl ? 1 : 0);
                    if (i1 != 0) { block = 10; continue; }
                case 1:
                    i1 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i2 = 0x40000000;
                    i3 = -2147483648;
                    if (i1 == i3) { block = 4; continue; }
                case 2:
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o4 = ((api.androidx.cardview.widget.CardView) self).mCardViewDelegate;
                    i4 = Float.floatToRawIntBits(((api.androidx.cardview.widget.CardViewImpl) o0).getMinWidth(o4));
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l4)));
                    i4 = (int) Double.longBitsToDouble(l4);
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg1);
                    arg1 = api.java.lang.Math.max(i4, arg1);
                    arg1 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg1, i1);
                case 5:
                    i1 = api.android.view.View$MeasureSpec.getMode(arg2);
                    if (i1 == i3) { block = 8; continue; }
                case 6:
                    if (i1 == i2) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o2 = ((api.androidx.cardview.widget.CardView) self).mCardViewDelegate;
                    i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.CardViewImpl) o0).getMinHeight(o2));
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l2)));
                    i0 = (int) Double.longBitsToDouble(l2);
                    arg2 = api.android.view.View$MeasureSpec.getSize(arg2);
                    arg2 = api.java.lang.Math.max(i0, arg2);
                    arg2 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg2, i1);
                case 9:
                    ((api.android.widget.FrameLayout) self).$parent$onMeasure(arg1, arg2);
                    block = 11; continue;
                case 10:
                    ((api.android.widget.FrameLayout) self).$parent$onMeasure(arg1, arg2);
                case 11:
                    return;
            }
        }
    }

    /** setCardBackgroundColor(I)V */
    public static void setCardBackgroundColor(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = api.androidx.cardview.widget.CardView.IMPL;
        o1 = ((api.androidx.cardview.widget.CardView) self).mCardViewDelegate;
        oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
        ((api.androidx.cardview.widget.CardViewImpl) o0).setBackgroundColor(o1, oA1);
        return;
    }

    /** setCardBackgroundColor(Landroid/content/res/ColorStateList;)V */
    public static void setCardBackgroundColor$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.cardview.widget.CardView.IMPL;
        o1 = ((api.androidx.cardview.widget.CardView) self).mCardViewDelegate;
        ((api.androidx.cardview.widget.CardViewImpl) o0).setBackgroundColor(o1, arg1);
        return;
    }

    /** setCardElevation(F)V */
    public static void setCardElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null;
        o0 = api.androidx.cardview.widget.CardView.IMPL;
        o1 = ((api.androidx.cardview.widget.CardView) self).mCardViewDelegate;
        ((api.androidx.cardview.widget.CardViewImpl) o0).setElevation(o1, Float.intBitsToFloat(bits1));
        return;
    }

    /** setContentPadding(IIII)V */
    public static void setContentPadding(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        o0 = ((api.androidx.cardview.widget.CardView) self).mContentPadding;
        ((api.android.graphics.Rect) o0).set(arg1, arg2, arg3, arg4);
        oA1 = api.androidx.cardview.widget.CardView.IMPL;
        oA2 = ((api.androidx.cardview.widget.CardView) self).mCardViewDelegate;
        ((api.androidx.cardview.widget.CardViewImpl) oA1).updatePadding(oA2);
        return;
    }

    /** setMaxCardElevation(F)V */
    public static void setMaxCardElevation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null;
        o0 = api.androidx.cardview.widget.CardView.IMPL;
        o1 = ((api.androidx.cardview.widget.CardView) self).mCardViewDelegate;
        ((api.androidx.cardview.widget.CardViewImpl) o0).setMaxElevation(o1, Float.intBitsToFloat(bits1));
        return;
    }

    /** setMinimumHeight(I)V */
    public static void setMinimumHeight(Object self, int arg1) throws Throwable {
        ((api.androidx.cardview.widget.CardView) self).mUserSetMinHeight = arg1;
        ((api.android.view.View) self).$parent$setMinimumHeight(arg1);
        return;
    }

    /** setMinimumWidth(I)V */
    public static void setMinimumWidth(Object self, int arg1) throws Throwable {
        ((api.androidx.cardview.widget.CardView) self).mUserSetMinWidth = arg1;
        ((api.android.view.View) self).$parent$setMinimumWidth(arg1);
        return;
    }

    /** setPadding(IIII)V */
    public static void setPadding(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        return;
    }

    /** setPaddingRelative(IIII)V */
    public static void setPaddingRelative(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        return;
    }

    /** setPreventCornerOverlap(Z)V */
    public static void setPreventCornerOverlap(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.cardview.widget.CardView) self).mPreventCornerOverlap;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.cardview.widget.CardView) self).mPreventCornerOverlap = arg1;
                    oA1 = api.androidx.cardview.widget.CardView.IMPL;
                    o0 = ((api.androidx.cardview.widget.CardView) self).mCardViewDelegate;
                    ((api.androidx.cardview.widget.CardViewImpl) oA1).onPreventCornerOverlapChanged(o0);
                case 2:
                    return;
            }
        }
    }

    /** setRadius(F)V */
    public static void setRadius(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null;
        o0 = api.androidx.cardview.widget.CardView.IMPL;
        o1 = ((api.androidx.cardview.widget.CardView) self).mCardViewDelegate;
        ((api.androidx.cardview.widget.CardViewImpl) o0).setRadius(o1, Float.intBitsToFloat(bits1));
        return;
    }

    /** setUseCompatPadding(Z)V */
    public static void setUseCompatPadding(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.cardview.widget.CardView) self).mCompatPadding;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.cardview.widget.CardView) self).mCompatPadding = arg1;
                    oA1 = api.androidx.cardview.widget.CardView.IMPL;
                    o0 = ((api.androidx.cardview.widget.CardView) self).mCardViewDelegate;
                    ((api.androidx.cardview.widget.CardViewImpl) oA1).onCompatPaddingChanged(o0);
                case 2:
                    return;
            }
        }
    }
}
