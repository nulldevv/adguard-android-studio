package lowered.androidx.constraintlayout.widget;

/** androidx.constraintlayout.widget.Placeholder */
public final class Placeholder {
    /** Landroid/view/View; */
    public Object mContent;
    public int mContentId;
    public int mEmptyVisibility;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.android.view.View) self).$init(arg1);
        iA1 = -1;
        ((api.androidx.constraintlayout.widget.Placeholder) self).mContentId = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.widget.Placeholder) self).mContent = arg1;
        i0 = 4;
        ((api.androidx.constraintlayout.widget.Placeholder) self).mEmptyVisibility = i0;
        ((api.androidx.constraintlayout.widget.Placeholder) self).init(arg1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.android.view.View) self).$init(arg1, arg2);
        iA1 = -1;
        ((api.androidx.constraintlayout.widget.Placeholder) self).mContentId = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.widget.Placeholder) self).mContent = arg1;
        iA1 = 4;
        ((api.androidx.constraintlayout.widget.Placeholder) self).mEmptyVisibility = iA1;
        ((api.androidx.constraintlayout.widget.Placeholder) self).init(arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.android.view.View) self).$init(arg1, arg2, arg3);
        iA1 = -1;
        ((api.androidx.constraintlayout.widget.Placeholder) self).mContentId = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.widget.Placeholder) self).mContent = arg1;
        iA1 = 4;
        ((api.androidx.constraintlayout.widget.Placeholder) self).mEmptyVisibility = iA1;
        ((api.androidx.constraintlayout.widget.Placeholder) self).init(arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        ((api.android.view.View) self).$init(arg1, arg2, arg3);
        iA1 = -1;
        ((api.androidx.constraintlayout.widget.Placeholder) self).mContentId = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.widget.Placeholder) self).mContent = arg1;
        iA1 = 4;
        ((api.androidx.constraintlayout.widget.Placeholder) self).mEmptyVisibility = iA1;
        ((api.androidx.constraintlayout.widget.Placeholder) self).init(arg2);
        return;
    }

    /** init(Landroid/util/AttributeSet;)V */
    public static void init(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.widget.Placeholder) self).mEmptyVisibility;
                    ((api.android.view.View) self).$parent$setVisibility(i0);
                    i0 = -1;
                    ((api.androidx.constraintlayout.widget.Placeholder) self).mContentId = i0;
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_placeholder;
                    arg1 = ((api.android.content.Context) o0).obtainStyledAttributes(arg1, o1);
                    i0 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 8; continue; }
                case 3:
                    i2 = ((api.android.content.res.TypedArray) arg1).getIndex(i1);
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_placeholder_content;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    i3 = ((api.androidx.constraintlayout.widget.Placeholder) self).mContentId;
                    i2 = ((api.android.content.res.TypedArray) arg1).getResourceId(i2, i3);
                    ((api.androidx.constraintlayout.widget.Placeholder) self).mContentId = i2;
                    block = 7; continue;
                case 5:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ConstraintLayout_placeholder_placeholder_emptyVisibility;
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    i3 = ((api.androidx.constraintlayout.widget.Placeholder) self).mEmptyVisibility;
                    i2 = ((api.android.content.res.TypedArray) arg1).getInt(i2, i3);
                    ((api.androidx.constraintlayout.widget.Placeholder) self).mEmptyVisibility = i2;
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

    /** getContent()Landroid/view/View; */
    public static Object getContent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.Placeholder) self).mContent;
        return o0;
    }

    /** getEmptyVisibility()I */
    public static int getEmptyVisibility(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.widget.Placeholder) self).mEmptyVisibility;
        return i0;
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).isInEditMode();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 223;
                    ((api.android.graphics.Canvas) arg1).drawRGB(i0, i0, i0);
                    o0 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) o0).$init();
                    i1 = 255;
                    i2 = 210;
                    ((api.android.graphics.Paint) o0).setARGB(i1, i2, i2, i2);
                    o1 = api.android.graphics.Paint$Align.CENTER;
                    ((api.android.graphics.Paint) o0).setTextAlign(o1);
                    o1 = api.android.graphics.Typeface.DEFAULT;
                    i2 = 0;
                    o2 = null;
                    o1 = api.android.graphics.Typeface.create(o1, i2);
                    ((api.android.graphics.Paint) o0).setTypeface(o1);
                    o1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o1).$init();
                    ((api.android.graphics.Canvas) arg1).getClipBounds(o1);
                    i3 = ((api.android.graphics.Rect) o1).height();
                    i3 = Float.floatToRawIntBits((float) i3);
                    ((api.android.graphics.Paint) o0).setTextSize(Float.intBitsToFloat(i3));
                    i3 = ((api.android.graphics.Rect) o1).height();
                    i4 = ((api.android.graphics.Rect) o1).width();
                    o5 = api.android.graphics.Paint$Align.LEFT;
                    ((api.android.graphics.Paint) o0).setTextAlign(o5);
                    i5 = 1;
                    o6 = "?";
                    ((api.android.graphics.Paint) o0).getTextBounds(o6, i2, i5, o1);
                    i2 = Float.floatToRawIntBits((float) i4);
                    i4 = 0x40000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i4));
                    i5 = ((api.android.graphics.Rect) o1).width();
                    i5 = Float.floatToRawIntBits((float) i5);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i4));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i5));
                    i5 = ((api.android.graphics.Rect) o1).left;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i5));
                    i3 = Float.floatToRawIntBits((float) i3);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i4));
                    i5 = ((api.android.graphics.Rect) o1).height();
                    i5 = Float.floatToRawIntBits((float) i5);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i4));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i5));
                    i1 = ((api.android.graphics.Rect) o1).bottom;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i1));
                    ((api.android.graphics.Canvas) arg1).drawText(o6, Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), o0);
                case 2:
                    return;
            }
        }
    }

    /** setContentId(I)V */
    public static void setContentId(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.widget.Placeholder) self).mContentId;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.constraintlayout.widget.Placeholder) self).mContent;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setVisibility(i1);
                    o0 = ((api.androidx.constraintlayout.widget.Placeholder) self).mContent;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).isInPlaceholder = i1;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.widget.Placeholder) self).mContent = o0;
                case 4:
                    ((api.androidx.constraintlayout.widget.Placeholder) self).mContentId = arg1;
                    i0 = -1;
                    if (arg1 == i0) { block = 7; continue; }
                case 5:
                    o0 = ((api.android.view.View) self).getParent();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    oA1 = ((api.android.view.View) o0).findViewById(arg1);
                    if (oA1 == null) { block = 7; continue; }
                case 6:
                    i0 = 8;
                    ((api.android.view.View) oA1).setVisibility(i0);
                case 7:
                    return;
            }
        }
    }

    /** setEmptyVisibility(I)V */
    public static void setEmptyVisibility(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.widget.Placeholder) self).mEmptyVisibility = arg1;
        return;
    }

    /** updatePostMeasure(Landroidx/constraintlayout/widget/ConstraintLayout;)V */
    public static void updatePostMeasure(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.widget.Placeholder) self).mContent;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.android.view.View) self).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    o0 = ((api.androidx.constraintlayout.widget.Placeholder) self).mContent;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).widget;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setVisibility(i2);
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getHorizontalDimensionBehaviour();
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED;
                    if (o1 == o2) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).widget;
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).widget;
                    i3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).getWidth();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setWidth(i3);
                case 4:
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).widget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getVerticalDimensionBehaviour();
                    if (o1 == o2) { block = 6; continue; }
                case 5:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).widget;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).widget;
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getHeight();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setHeight(i1);
                case 6:
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o0).widget;
                    i0 = 8;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setVisibility(i0);
                    return;
            }
        }
    }

    /** updatePreLayout(Landroidx/constraintlayout/widget/ConstraintLayout;)V */
    public static void updatePreLayout(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.widget.Placeholder) self).mContentId;
                    i1 = -1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).isInEditMode();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.constraintlayout.widget.Placeholder) self).mEmptyVisibility;
                    ((api.android.view.View) self).setVisibility(i0);
                case 3:
                    i0 = ((api.androidx.constraintlayout.widget.Placeholder) self).mContentId;
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    ((api.androidx.constraintlayout.widget.Placeholder) self).mContent = arg1;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    i0 = 1;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).isInPlaceholder = i0;
                    arg1 = ((api.androidx.constraintlayout.widget.Placeholder) self).mContent;
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setVisibility(i0);
                    ((api.android.view.View) self).setVisibility(i0);
                case 5:
                    return;
            }
        }
    }
}
