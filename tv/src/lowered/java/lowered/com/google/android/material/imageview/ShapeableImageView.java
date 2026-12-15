package lowered.com.google.android.material.imageview;

/** ShapeableImageView.java (com.google.android.material.imageview.ShapeableImageView) */
public final class ShapeableImageView {
    public static final int DEF_STYLE_RES = 0;
    public static final int UNDEFINED_PADDING = -2147483648;
    /** Landroid/graphics/Paint; */
    public Object borderPaint;
    public int bottomContentPadding;
    /** Landroid/graphics/Paint; */
    public Object clearPaint;
    /** Landroid/graphics/RectF; */
    public Object destination;
    public int endContentPadding;
    public boolean hasAdjustedPaddingAfterLayoutDirectionResolved;
    public int leftContentPadding;
    /** Landroid/graphics/Path; */
    public Object maskPath;
    /** Landroid/graphics/RectF; */
    public Object maskRect;
    /** Landroid/graphics/Path; */
    public Object path;
    /** Lcom/google/android/material/shape/ShapeAppearancePathProvider; */
    public Object pathProvider;
    public int rightContentPadding;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object shadowDrawable;
    /** Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public Object shapeAppearanceModel;
    public int startContentPadding;
    /** Landroid/content/res/ColorStateList; */
    public Object strokeColor;
    public float strokeWidth;
    public int topContentPadding;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_ShapeableImageView;
        api.com.google.android.material.imageview.ShapeableImageView.DEF_STYLE_RES = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.imageview.ShapeableImageView) self).$init(arg1, o0, i1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.imageview.ShapeableImageView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        i0 = api.com.google.android.material.imageview.ShapeableImageView.DEF_STYLE_RES;
        arg1 = api.com.google.android.material.theme.overlay.MaterialThemeOverlay.wrap(arg1, arg2, arg3, i0);
        ((api.androidx.appcompat.widget.AppCompatImageView) self).$init(arg1, arg2, arg3);
        arg1 = api.com.google.android.material.shape.ShapeAppearancePathProvider.getInstance();
        ((api.com.google.android.material.imageview.ShapeableImageView) self).pathProvider = arg1;
        arg1 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) arg1).$init();
        ((api.com.google.android.material.imageview.ShapeableImageView) self).path = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.imageview.ShapeableImageView) self).hasAdjustedPaddingAfterLayoutDirectionResolved = iA1;
        o1 = ((api.android.view.View) self).getContext();
        o2 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o2).$init();
        ((api.com.google.android.material.imageview.ShapeableImageView) self).clearPaint = o2;
        i3 = 1;
        ((api.android.graphics.Paint) o2).setAntiAlias(i3);
        i4 = -1;
        ((api.android.graphics.Paint) o2).setColor(i4);
        o4 = api.android.graphics.PorterDuffXfermode.$allocate();
        o5 = api.android.graphics.PorterDuff$Mode.DST_OUT;
        ((api.android.graphics.PorterDuffXfermode) o4).$init(o5);
        ((api.android.graphics.Paint) o2).setXfermode(o4);
        o2 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o2).$init();
        ((api.com.google.android.material.imageview.ShapeableImageView) self).destination = o2;
        o2 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o2).$init();
        ((api.com.google.android.material.imageview.ShapeableImageView) self).maskRect = o2;
        o2 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o2).$init();
        ((api.com.google.android.material.imageview.ShapeableImageView) self).maskPath = o2;
        o2 = api.com.google.android.material.R$styleable.ShapeableImageView;
        o2 = ((api.android.content.Context) o1).obtainStyledAttributes(arg2, o2, arg3, i0);
        i4 = 2;
        i5 = 0;
        o5 = null;
        ((api.android.view.View) self).setLayerType(i4, o5);
        i4 = api.com.google.android.material.R$styleable.ShapeableImageView_strokeColor;
        o4 = api.com.google.android.material.resources.MaterialResources.getColorStateList(o1, o2, i4);
        ((api.com.google.android.material.imageview.ShapeableImageView) self).strokeColor = o4;
        i4 = api.com.google.android.material.R$styleable.ShapeableImageView_strokeWidth;
        i4 = ((api.android.content.res.TypedArray) o2).getDimensionPixelSize(i4, iA1);
        i4 = Float.floatToRawIntBits((float) i4);
        ((api.com.google.android.material.imageview.ShapeableImageView) self).strokeWidth = Float.intBitsToFloat(i4);
        i4 = api.com.google.android.material.R$styleable.ShapeableImageView_contentPadding;
        iA1 = ((api.android.content.res.TypedArray) o2).getDimensionPixelSize(i4, iA1);
        ((api.com.google.android.material.imageview.ShapeableImageView) self).leftContentPadding = iA1;
        ((api.com.google.android.material.imageview.ShapeableImageView) self).topContentPadding = iA1;
        ((api.com.google.android.material.imageview.ShapeableImageView) self).rightContentPadding = iA1;
        ((api.com.google.android.material.imageview.ShapeableImageView) self).bottomContentPadding = iA1;
        i4 = api.com.google.android.material.R$styleable.ShapeableImageView_contentPaddingLeft;
        i4 = ((api.android.content.res.TypedArray) o2).getDimensionPixelSize(i4, iA1);
        ((api.com.google.android.material.imageview.ShapeableImageView) self).leftContentPadding = i4;
        i4 = api.com.google.android.material.R$styleable.ShapeableImageView_contentPaddingTop;
        i4 = ((api.android.content.res.TypedArray) o2).getDimensionPixelSize(i4, iA1);
        ((api.com.google.android.material.imageview.ShapeableImageView) self).topContentPadding = i4;
        i4 = api.com.google.android.material.R$styleable.ShapeableImageView_contentPaddingRight;
        i4 = ((api.android.content.res.TypedArray) o2).getDimensionPixelSize(i4, iA1);
        ((api.com.google.android.material.imageview.ShapeableImageView) self).rightContentPadding = i4;
        i4 = api.com.google.android.material.R$styleable.ShapeableImageView_contentPaddingBottom;
        iA1 = ((api.android.content.res.TypedArray) o2).getDimensionPixelSize(i4, iA1);
        ((api.com.google.android.material.imageview.ShapeableImageView) self).bottomContentPadding = iA1;
        iA1 = api.com.google.android.material.R$styleable.ShapeableImageView_contentPaddingStart;
        i4 = -2147483648;
        iA1 = ((api.android.content.res.TypedArray) o2).getDimensionPixelSize(iA1, i4);
        ((api.com.google.android.material.imageview.ShapeableImageView) self).startContentPadding = iA1;
        iA1 = api.com.google.android.material.R$styleable.ShapeableImageView_contentPaddingEnd;
        iA1 = ((api.android.content.res.TypedArray) o2).getDimensionPixelSize(iA1, i4);
        ((api.com.google.android.material.imageview.ShapeableImageView) self).endContentPadding = iA1;
        ((api.android.content.res.TypedArray) o2).recycle();
        arg1 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) arg1).$init();
        ((api.com.google.android.material.imageview.ShapeableImageView) self).borderPaint = arg1;
        o2 = api.android.graphics.Paint$Style.STROKE;
        ((api.android.graphics.Paint) arg1).setStyle(o2);
        ((api.android.graphics.Paint) arg1).setAntiAlias(i3);
        arg1 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(o1, arg2, arg3, i0);
        arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg1).build();
        ((api.com.google.android.material.imageview.ShapeableImageView) self).shapeAppearanceModel = arg1;
        arg1 = api.com.google.android.material.imageview.ShapeableImageView$OutlineProvider.$allocate();
        ((api.com.google.android.material.imageview.ShapeableImageView$OutlineProvider) arg1).$init(self);
        ((api.android.view.View) self).setOutlineProvider(arg1);
        return;
    }

    /** access$000(Lcom/google/android/material/imageview/ShapeableImageView;)Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.imageview.ShapeableImageView) arg1).shapeAppearanceModel;
        return arg1;
    }

    /** access$100(Lcom/google/android/material/imageview/ShapeableImageView;)Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.imageview.ShapeableImageView) arg1).shadowDrawable;
        return arg1;
    }

    /** access$102(Lcom/google/android/material/imageview/ShapeableImageView;Lcom/google/android/material/shape/MaterialShapeDrawable;)Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public static Object access$102(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.imageview.ShapeableImageView) arg1).shadowDrawable = arg2;
        return arg2;
    }

    /** access$200(Lcom/google/android/material/imageview/ShapeableImageView;)Landroid/graphics/RectF; */
    public static Object access$200(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.imageview.ShapeableImageView) arg1).destination;
        return arg1;
    }

    /** drawStroke(Landroid/graphics/Canvas;)V */
    public static void drawStroke(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).strokeColor;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).borderPaint;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.imageview.ShapeableImageView) self).strokeWidth);
                    ((api.android.graphics.Paint) o0).setStrokeWidth(Float.intBitsToFloat(i1));
                    o0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).strokeColor;
                    o1 = ((api.android.view.View) self).getDrawableState();
                    o2 = ((api.com.google.android.material.imageview.ShapeableImageView) self).strokeColor;
                    i2 = ((api.android.content.res.ColorStateList) o2).getDefaultColor();
                    i0 = ((api.android.content.res.ColorStateList) o0).getColorForState(o1, i2);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.imageview.ShapeableImageView) self).strokeWidth);
                    i2 = 0;
                    o2 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 <= 0) { block = 5; continue; }
                case 3:
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.google.android.material.imageview.ShapeableImageView) self).borderPaint;
                    ((api.android.graphics.Paint) o1).setColor(i0);
                    o0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).path;
                    o1 = ((api.com.google.android.material.imageview.ShapeableImageView) self).borderPaint;
                    ((api.android.graphics.Canvas) arg1).drawPath(o0, o1);
                case 5:
                    return;
            }
        }
    }

    /** isContentPaddingRelative()Z */
    public static int isContentPaddingRelative(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).startContentPadding;
                    i1 = -2147483648;
                    if (i0 != i1) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).endContentPadding;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** isRtl()Z */
    public static int isRtl(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getLayoutDirection();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** updateShapeMask(II)V */
    public static void updateShapeMask(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).destination;
        i1 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getPaddingLeft();
        i1 = Float.floatToRawIntBits((float) i1);
        i2 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getPaddingTop();
        i2 = Float.floatToRawIntBits((float) i2);
        i3 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getPaddingRight();
        i3 = arg1 - i3;
        i3 = Float.floatToRawIntBits((float) i3);
        i4 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getPaddingBottom();
        i4 = arg2 - i4;
        i4 = Float.floatToRawIntBits((float) i4);
        ((api.android.graphics.RectF) o0).set(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
        o0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).pathProvider;
        o1 = ((api.com.google.android.material.imageview.ShapeableImageView) self).shapeAppearanceModel;
        o2 = ((api.com.google.android.material.imageview.ShapeableImageView) self).destination;
        o3 = ((api.com.google.android.material.imageview.ShapeableImageView) self).path;
        i4 = 0x3f800000;
        ((api.com.google.android.material.shape.ShapeAppearancePathProvider) o0).calculatePath(o1, Float.intBitsToFloat(i4), o2, o3);
        o0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).maskPath;
        ((api.android.graphics.Path) o0).rewind();
        o0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).maskPath;
        o1 = ((api.com.google.android.material.imageview.ShapeableImageView) self).path;
        ((api.android.graphics.Path) o0).addPath(o1);
        o0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).maskRect;
        arg1 = Float.floatToRawIntBits((float) arg1);
        arg2 = Float.floatToRawIntBits((float) arg2);
        i1 = 0;
        o1 = null;
        ((api.android.graphics.RectF) o0).set(Float.intBitsToFloat(i1), Float.intBitsToFloat(i1), Float.intBitsToFloat(arg1), Float.intBitsToFloat(arg2));
        oA1 = ((api.com.google.android.material.imageview.ShapeableImageView) self).maskPath;
        oA2 = ((api.com.google.android.material.imageview.ShapeableImageView) self).maskRect;
        o0 = api.android.graphics.Path$Direction.CCW;
        ((api.android.graphics.Path) oA1).addRect(oA2, o0);
        return;
    }

    /** getContentPaddingBottom()I */
    public static int getContentPaddingBottom(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).bottomContentPadding;
        return i0;
    }

    /** getContentPaddingEnd()I */
    public static int getContentPaddingEnd(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).endContentPadding;
                    i1 = -2147483648;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).isRtl();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).leftContentPadding;
                    block = 5; continue;
                case 4:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).rightContentPadding;
                case 5:
                    return i0;
            }
        }
    }

    /** getContentPaddingLeft()I */
    public static int getContentPaddingLeft(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).isContentPaddingRelative();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).isRtl();
                    i1 = -2147483648;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).endContentPadding;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).isRtl();
                    if (i0 != 0) { block = 7; continue; }
                case 5:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).startContentPadding;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).leftContentPadding;
                    return i0;
            }
        }
    }

    /** getContentPaddingRight()I */
    public static int getContentPaddingRight(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).isContentPaddingRelative();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).isRtl();
                    i1 = -2147483648;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).startContentPadding;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).isRtl();
                    if (i0 != 0) { block = 7; continue; }
                case 5:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).endContentPadding;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).rightContentPadding;
                    return i0;
            }
        }
    }

    /** getContentPaddingStart()I */
    public static int getContentPaddingStart(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).startContentPadding;
                    i1 = -2147483648;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).isRtl();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).rightContentPadding;
                    block = 5; continue;
                case 4:
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).leftContentPadding;
                case 5:
                    return i0;
            }
        }
    }

    /** getContentPaddingTop()I */
    public static int getContentPaddingTop(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).topContentPadding;
        return i0;
    }

    /** getPaddingBottom()I */
    public static int getPaddingBottom(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.android.view.View) self).$parent$getPaddingBottom();
        i1 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getContentPaddingBottom();
        i0 = i0 - i1;
        return i0;
    }

    /** getPaddingEnd()I */
    public static int getPaddingEnd(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.android.view.View) self).$parent$getPaddingEnd();
        i1 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getContentPaddingEnd();
        i0 = i0 - i1;
        return i0;
    }

    /** getPaddingLeft()I */
    public static int getPaddingLeft(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.android.view.View) self).$parent$getPaddingLeft();
        i1 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getContentPaddingLeft();
        i0 = i0 - i1;
        return i0;
    }

    /** getPaddingRight()I */
    public static int getPaddingRight(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.android.view.View) self).$parent$getPaddingRight();
        i1 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getContentPaddingRight();
        i0 = i0 - i1;
        return i0;
    }

    /** getPaddingStart()I */
    public static int getPaddingStart(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.android.view.View) self).$parent$getPaddingStart();
        i1 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getContentPaddingStart();
        i0 = i0 - i1;
        return i0;
    }

    /** getPaddingTop()I */
    public static int getPaddingTop(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.android.view.View) self).$parent$getPaddingTop();
        i1 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getContentPaddingTop();
        i0 = i0 - i1;
        return i0;
    }

    /** getShapeAppearanceModel()Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object getShapeAppearanceModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).shapeAppearanceModel;
        return o0;
    }

    /** getStrokeColor()Landroid/content/res/ColorStateList; */
    public static Object getStrokeColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).strokeColor;
        return o0;
    }

    /** getStrokeWidth()F */
    public static float getStrokeWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.imageview.ShapeableImageView) self).strokeWidth);
        return Float.intBitsToFloat(i0);
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.android.view.View) self).$parent$onDraw(arg1);
        o0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).maskPath;
        o1 = ((api.com.google.android.material.imageview.ShapeableImageView) self).clearPaint;
        ((api.android.graphics.Canvas) arg1).drawPath(o0, o1);
        ((api.com.google.android.material.imageview.ShapeableImageView) self).drawStroke(arg1);
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onMeasure(arg1, arg2);
                    arg1 = ((api.com.google.android.material.imageview.ShapeableImageView) self).hasAdjustedPaddingAfterLayoutDirectionResolved;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.android.view.View) self).isLayoutDirectionResolved();
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    arg1 = 1;
                    ((api.com.google.android.material.imageview.ShapeableImageView) self).hasAdjustedPaddingAfterLayoutDirectionResolved = arg1;
                    arg1 = ((api.android.view.View) self).isPaddingRelative();
                    if (arg1 != 0) { block = 8; continue; }
                case 5:
                    arg1 = ((api.com.google.android.material.imageview.ShapeableImageView) self).isContentPaddingRelative();
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.android.view.View) self).$parent$getPaddingLeft();
                    arg2 = ((api.android.view.View) self).$parent$getPaddingTop();
                    i0 = ((api.android.view.View) self).$parent$getPaddingRight();
                    i1 = ((api.android.view.View) self).$parent$getPaddingBottom();
                    ((api.com.google.android.material.imageview.ShapeableImageView) self).setPadding(arg1, arg2, i0, i1);
                    return;
                case 8:
                    arg1 = ((api.android.view.View) self).$parent$getPaddingStart();
                    arg2 = ((api.android.view.View) self).$parent$getPaddingTop();
                    i0 = ((api.android.view.View) self).$parent$getPaddingEnd();
                    i1 = ((api.android.view.View) self).$parent$getPaddingBottom();
                    ((api.com.google.android.material.imageview.ShapeableImageView) self).setPaddingRelative(arg1, arg2, i0, i1);
                    return;
            }
        }
    }

    /** onSizeChanged(IIII)V */
    public static void onSizeChanged(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.android.view.View) self).$parent$onSizeChanged(arg1, arg2, arg3, arg4);
        ((api.com.google.android.material.imageview.ShapeableImageView) self).updateShapeMask(arg1, arg2);
        return;
    }

    /** setContentPadding(IIII)V */
    public static void setContentPadding(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        i0 = -2147483648;
        ((api.com.google.android.material.imageview.ShapeableImageView) self).startContentPadding = i0;
        ((api.com.google.android.material.imageview.ShapeableImageView) self).endContentPadding = i0;
        i0 = ((api.android.view.View) self).$parent$getPaddingLeft();
        i1 = ((api.com.google.android.material.imageview.ShapeableImageView) self).leftContentPadding;
        i0 = i0 - i1;
        i0 = i0 + arg1;
        i1 = ((api.android.view.View) self).$parent$getPaddingTop();
        i2 = ((api.com.google.android.material.imageview.ShapeableImageView) self).topContentPadding;
        i1 = i1 - i2;
        i1 = i1 + arg2;
        i2 = ((api.android.view.View) self).$parent$getPaddingRight();
        i3 = ((api.com.google.android.material.imageview.ShapeableImageView) self).rightContentPadding;
        i2 = i2 - i3;
        i2 = i2 + arg3;
        i3 = ((api.android.view.View) self).$parent$getPaddingBottom();
        i4 = ((api.com.google.android.material.imageview.ShapeableImageView) self).bottomContentPadding;
        i3 = i3 - i4;
        i3 = i3 + arg4;
        ((api.android.view.View) self).$parent$setPadding(i0, i1, i2, i3);
        ((api.com.google.android.material.imageview.ShapeableImageView) self).leftContentPadding = arg1;
        ((api.com.google.android.material.imageview.ShapeableImageView) self).topContentPadding = arg2;
        ((api.com.google.android.material.imageview.ShapeableImageView) self).rightContentPadding = arg3;
        ((api.com.google.android.material.imageview.ShapeableImageView) self).bottomContentPadding = arg4;
        return;
    }

    /** setContentPaddingRelative(IIII)V */
    public static void setContentPaddingRelative(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).$parent$getPaddingStart();
                    i1 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getContentPaddingStart();
                    i0 = i0 - i1;
                    i0 = i0 + arg1;
                    i1 = ((api.android.view.View) self).$parent$getPaddingTop();
                    i2 = ((api.com.google.android.material.imageview.ShapeableImageView) self).topContentPadding;
                    i1 = i1 - i2;
                    i1 = i1 + arg2;
                    i2 = ((api.android.view.View) self).$parent$getPaddingEnd();
                    i3 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getContentPaddingEnd();
                    i2 = i2 - i3;
                    i2 = i2 + arg3;
                    i3 = ((api.android.view.View) self).$parent$getPaddingBottom();
                    i4 = ((api.com.google.android.material.imageview.ShapeableImageView) self).bottomContentPadding;
                    i3 = i3 - i4;
                    i3 = i3 + arg4;
                    ((api.android.view.View) self).$parent$setPaddingRelative(i0, i1, i2, i3);
                    i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).isRtl();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = arg3;
                    block = 3; continue;
                case 2:
                    i0 = arg1;
                case 3:
                    ((api.com.google.android.material.imageview.ShapeableImageView) self).leftContentPadding = i0;
                    ((api.com.google.android.material.imageview.ShapeableImageView) self).topContentPadding = arg2;
                    arg2 = ((api.com.google.android.material.imageview.ShapeableImageView) self).isRtl();
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = arg3;
                case 6:
                    ((api.com.google.android.material.imageview.ShapeableImageView) self).rightContentPadding = arg1;
                    ((api.com.google.android.material.imageview.ShapeableImageView) self).bottomContentPadding = arg4;
                    return;
            }
        }
    }

    /** setPadding(IIII)V */
    public static void setPadding(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getContentPaddingLeft();
        arg1 = arg1 + i0;
        i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getContentPaddingTop();
        arg2 = arg2 + i0;
        i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getContentPaddingRight();
        arg3 = arg3 + i0;
        i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getContentPaddingBottom();
        arg4 = arg4 + i0;
        ((api.android.view.View) self).$parent$setPadding(arg1, arg2, arg3, arg4);
        return;
    }

    /** setPaddingRelative(IIII)V */
    public static void setPaddingRelative(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getContentPaddingStart();
        arg1 = arg1 + i0;
        i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getContentPaddingTop();
        arg2 = arg2 + i0;
        i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getContentPaddingEnd();
        arg3 = arg3 + i0;
        i0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).getContentPaddingBottom();
        arg4 = arg4 + i0;
        ((api.android.view.View) self).$parent$setPaddingRelative(arg1, arg2, arg3, arg4);
        return;
    }

    /** setShapeAppearanceModel(Lcom/google/android/material/shape/ShapeAppearanceModel;)V */
    public static void setShapeAppearanceModel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.imageview.ShapeableImageView) self).shapeAppearanceModel = arg1;
                    o0 = ((api.com.google.android.material.imageview.ShapeableImageView) self).shadowDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setShapeAppearanceModel(arg1);
                case 2:
                    iA1 = ((api.android.view.View) self).getWidth();
                    i0 = ((api.android.view.View) self).getHeight();
                    ((api.com.google.android.material.imageview.ShapeableImageView) self).updateShapeMask(iA1, i0);
                    ((api.android.view.View) self).invalidate();
                    ((api.android.view.View) self).invalidateOutline();
                    return;
            }
        }
    }

    /** setStrokeColor(Landroid/content/res/ColorStateList;)V */
    public static void setStrokeColor(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.imageview.ShapeableImageView) self).strokeColor = arg1;
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setStrokeColorResource(I)V */
    public static void setStrokeColorResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(o0, arg1);
        ((api.com.google.android.material.imageview.ShapeableImageView) self).setStrokeColor(oA1);
        return;
    }

    /** setStrokeWidth(F)V */
    public static void setStrokeWidth(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.imageview.ShapeableImageView) self).strokeWidth);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.imageview.ShapeableImageView) self).strokeWidth = Float.intBitsToFloat(bits1);
                    ((api.android.view.View) self).invalidate();
                case 2:
                    return;
            }
        }
    }

    /** setStrokeWidthResource(I)V */
    public static void setStrokeWidthResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) self).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(arg1);
        arg1 = Float.floatToRawIntBits((float) arg1);
        ((api.com.google.android.material.imageview.ShapeableImageView) self).setStrokeWidth(Float.intBitsToFloat(arg1));
        return;
    }
}
