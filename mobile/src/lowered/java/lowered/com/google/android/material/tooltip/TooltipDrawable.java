package lowered.com.google.android.material.tooltip;

/** TooltipDrawable.java (com.google.android.material.tooltip.TooltipDrawable) */
public final class TooltipDrawable {
    public static int DEFAULT_STYLE;
    public static int DEFAULT_THEME_ATTR;
    public int arrowSize;
    /** Landroid/view/View$OnLayoutChangeListener; */
    public Object attachedViewLayoutChangeListener;
    /** Landroid/content/Context; */
    public Object context;
    /** Landroid/graphics/Rect; */
    public Object displayFrame;
    /** Landroid/graphics/Paint$FontMetrics; */
    public Object fontMetrics;
    public float labelOpacity;
    public int layoutMargin;
    public int locationOnScreenX;
    public int minHeight;
    public int minWidth;
    public int padding;
    /** Ljava/lang/CharSequence; */
    public Object text;
    /** Lcom/google/android/material/internal/TextDrawableHelper; */
    public Object textDrawableHelper;
    public float tooltipPivotX;
    public float tooltipPivotY;
    public float tooltipScaleX;
    public float tooltipScaleY;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_Tooltip;
        api.com.google.android.material.tooltip.TooltipDrawable.DEFAULT_STYLE = i0;
        i0 = api.com.google.android.material.R$attr.tooltipStyle;
        api.com.google.android.material.tooltip.TooltipDrawable.DEFAULT_THEME_ATTR = i0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object oA3 = null;
        int iA1 = 0;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).$init(arg1, arg2, arg3, arg4);
        arg2 = api.android.graphics.Paint$FontMetrics.$allocate();
        ((api.android.graphics.Paint$FontMetrics) arg2).$init();
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).fontMetrics = arg2;
        arg2 = api.com.google.android.material.internal.TextDrawableHelper.$allocate();
        ((api.com.google.android.material.internal.TextDrawableHelper) arg2).$init(self);
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).textDrawableHelper = arg2;
        oA3 = api.com.google.android.material.tooltip.TooltipDrawable$1.$allocate();
        ((api.com.google.android.material.tooltip.TooltipDrawable$1) oA3).$init(self);
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).attachedViewLayoutChangeListener = oA3;
        oA3 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) oA3).$init();
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).displayFrame = oA3;
        arg3 = 0x3f800000;
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).tooltipScaleX = Float.intBitsToFloat(arg3);
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).tooltipScaleY = Float.intBitsToFloat(arg3);
        arg4 = 0x3f000000;
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).tooltipPivotX = Float.intBitsToFloat(arg4);
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).tooltipPivotY = Float.intBitsToFloat(arg4);
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).labelOpacity = Float.intBitsToFloat(arg3);
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).context = arg1;
        oA3 = ((api.com.google.android.material.internal.TextDrawableHelper) arg2).getTextPaint();
        arg1 = ((api.android.content.Context) arg1).getResources();
        arg1 = ((api.android.content.res.Resources) arg1).getDisplayMetrics();
        iA1 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) arg1).density);
        ((api.android.text.TextPaint) oA3).density = Float.intBitsToFloat(iA1);
        arg1 = ((api.com.google.android.material.internal.TextDrawableHelper) arg2).getTextPaint();
        arg2 = api.android.graphics.Paint$Align.CENTER;
        ((api.android.graphics.Paint) arg1).setTextAlign(arg2);
        return;
    }

    /** access$000(Lcom/google/android/material/tooltip/TooltipDrawable;Landroid/view/View;)V */
    public static void access$000(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.tooltip.TooltipDrawable) arg1).updateLocationOnScreen(arg2);
        return;
    }

    /** calculatePointerOffset()F */
    public static float calculatePointerOffset(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).displayFrame;
                    i0 = ((api.android.graphics.Rect) o0).right;
                    o1 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i1 = ((api.android.graphics.Rect) o1).right;
                    i0 = i0 - i1;
                    i1 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).locationOnScreenX;
                    i0 = i0 - i1;
                    i1 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).layoutMargin;
                    i0 = i0 - i1;
                    if (i0 >= 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).displayFrame;
                    i0 = ((api.android.graphics.Rect) o0).right;
                    o1 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i1 = ((api.android.graphics.Rect) o1).right;
                    i0 = i0 - i1;
                    i1 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).locationOnScreenX;
                    i0 = i0 - i1;
                    i1 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).layoutMargin;
                    i0 = i0 - i1;
                case 2:
                    i0 = Float.floatToRawIntBits((float) i0);
                    block = 6; continue;
                case 3:
                    o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).displayFrame;
                    i0 = ((api.android.graphics.Rect) o0).left;
                    o1 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i1 = ((api.android.graphics.Rect) o1).left;
                    i0 = i0 - i1;
                    i1 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).locationOnScreenX;
                    i0 = i0 - i1;
                    i1 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).layoutMargin;
                    i0 = i0 + i1;
                    if (i0 <= 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).displayFrame;
                    i0 = ((api.android.graphics.Rect) o0).left;
                    o1 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i1 = ((api.android.graphics.Rect) o1).left;
                    i0 = i0 - i1;
                    i1 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).locationOnScreenX;
                    i0 = i0 - i1;
                    i1 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).layoutMargin;
                    i0 = i0 + i1;
                    block = 2; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** calculateTextCenterFromBaseline()F */
    public static float calculateTextCenterFromBaseline(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).textDrawableHelper;
        o0 = ((api.com.google.android.material.internal.TextDrawableHelper) o0).getTextPaint();
        o1 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).fontMetrics;
        ((api.android.graphics.Paint) o0).getFontMetrics(o1);
        o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).fontMetrics;
        i1 = Float.floatToRawIntBits(((api.android.graphics.Paint$FontMetrics) o0).descent);
        i0 = Float.floatToRawIntBits(((api.android.graphics.Paint$FontMetrics) o0).ascent);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i0));
        i0 = 0x40000000;
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
        return Float.intBitsToFloat(i1);
    }

    /** calculateTextOriginAndAlignment(Landroid/graphics/Rect;)F */
    public static float calculateTextOriginAndAlignment(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        iA1 = ((api.android.graphics.Rect) arg1).centerY();
        iA1 = Float.floatToRawIntBits((float) iA1);
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.tooltip.TooltipDrawable) self).calculateTextCenterFromBaseline());
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i0));
        return Float.intBitsToFloat(iA1);
    }

    /** create(Landroid/content/Context;)Lcom/google/android/material/tooltip/TooltipDrawable; */
    public static Object create(Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = api.com.google.android.material.tooltip.TooltipDrawable.DEFAULT_THEME_ATTR;
        i1 = api.com.google.android.material.tooltip.TooltipDrawable.DEFAULT_STYLE;
        i2 = 0;
        o2 = null;
        arg1 = api.com.google.android.material.tooltip.TooltipDrawable.createFromAttributes(arg1, o2, i0, i1);
        return arg1;
    }

    /** createFromAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)Lcom/google/android/material/tooltip/TooltipDrawable; */
    public static Object createFromAttributes(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.com.google.android.material.tooltip.TooltipDrawable.DEFAULT_THEME_ATTR;
        i1 = api.com.google.android.material.tooltip.TooltipDrawable.DEFAULT_STYLE;
        arg1 = api.com.google.android.material.tooltip.TooltipDrawable.createFromAttributes(arg1, arg2, i0, i1);
        return arg1;
    }

    /** createFromAttributes(Landroid/content/Context;Landroid/util/AttributeSet;II)Lcom/google/android/material/tooltip/TooltipDrawable; */
    public static Object createFromAttributes$2(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.tooltip.TooltipDrawable.$allocate();
        ((api.com.google.android.material.tooltip.TooltipDrawable) o0).$init(arg1, arg2, arg3, arg4);
        ((api.com.google.android.material.tooltip.TooltipDrawable) o0).loadFromAttributes(arg2, arg3, arg4);
        return o0;
    }

    /** createMarkerEdge()Lcom/google/android/material/shape/EdgeTreatment; */
    public static Object createMarkerEdge(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.tooltip.TooltipDrawable) self).calculatePointerOffset());
        i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
        o1 = ((api.android.graphics.drawable.Drawable) self).getBounds();
        i1 = ((api.android.graphics.Rect) o1).width();
        l1 = Double.doubleToRawLongBits((double) i1);
        i3 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).arrowSize;
        l3 = Double.doubleToRawLongBits((double) i3);
        l5 = 4611686018427387904L;
        l5 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l5)));
        l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l5));
        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) - Double.longBitsToDouble(l3));
        i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
        i2 = 0x40000000;
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
        i2 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
        i0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2)));
        i0 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
        o1 = api.com.google.android.material.shape.OffsetEdgeTreatment.$allocate();
        o2 = api.com.google.android.material.shape.MarkerEdgeTreatment.$allocate();
        i3 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).arrowSize;
        i3 = Float.floatToRawIntBits((float) i3);
        ((api.com.google.android.material.shape.MarkerEdgeTreatment) o2).$init(Float.intBitsToFloat(i3));
        ((api.com.google.android.material.shape.OffsetEdgeTreatment) o1).$init(o2, Float.intBitsToFloat(i0));
        return o1;
    }

    /** drawText(Landroid/graphics/Canvas;)V */
    public static void drawText(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o10 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).text;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.tooltip.TooltipDrawable) self).calculateTextOriginAndAlignment(o0));
                    i1 = (int) Float.intBitsToFloat(i1);
                    o2 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).textDrawableHelper;
                    o2 = ((api.com.google.android.material.internal.TextDrawableHelper) o2).getTextAppearance();
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).textDrawableHelper;
                    o2 = ((api.com.google.android.material.internal.TextDrawableHelper) o2).getTextPaint();
                    o3 = ((api.android.graphics.drawable.Drawable) self).getState();
                    ((api.android.text.TextPaint) o2).drawableState = o3;
                    o2 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).textDrawableHelper;
                    o3 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).context;
                    ((api.com.google.android.material.internal.TextDrawableHelper) o2).updateTextPaintDrawState(o3);
                    o2 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).textDrawableHelper;
                    o2 = ((api.com.google.android.material.internal.TextDrawableHelper) o2).getTextPaint();
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.tooltip.TooltipDrawable) self).labelOpacity);
                    i4 = 0x437f0000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i4));
                    i3 = (int) Float.intBitsToFloat(i3);
                    ((api.android.graphics.Paint) o2).setAlpha(i3);
                case 4:
                    o5 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).text;
                    i7 = ((api.java.lang.CharSequence) o5).length();
                    i0 = ((api.android.graphics.Rect) o0).centerX();
                    i8 = Float.floatToRawIntBits((float) i0);
                    i9 = Float.floatToRawIntBits((float) i1);
                    o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).textDrawableHelper;
                    o10 = ((api.com.google.android.material.internal.TextDrawableHelper) o0).getTextPaint();
                    i6 = 0;
                    o6 = null;
                    o4 = arg1;
                    ((api.android.graphics.Canvas) o4).drawText$3(o5, i6, i7, Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), o10);
                    return;
            }
        }
    }

    /** getTextWidth()F */
    public static float getTextWidth(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).text;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
                case 2:
                    o1 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).textDrawableHelper;
                    o0 = ((api.java.lang.CharSequence) o0).$toString();
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.TextDrawableHelper) o1).getTextWidth(o0));
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** loadFromAttributes(Landroid/util/AttributeSet;II)V */
    public static void loadFromAttributes(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).context;
                    o2 = api.com.google.android.material.R$styleable.Tooltip;
                    i6 = 0;
                    o6 = null;
                    o5 = new int[i6];
                    o1 = arg1;
                    i3 = arg2;
                    i4 = arg3;
                    arg1 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
                    oA2 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).context;
                    oA2 = ((api.android.content.Context) oA2).getResources();
                    arg3 = api.com.google.android.material.R$dimen.mtrl_tooltip_arrowSize;
                    arg2 = ((api.android.content.res.Resources) oA2).getDimensionPixelSize(arg3);
                    ((api.com.google.android.material.tooltip.TooltipDrawable) self).arrowSize = arg2;
                    oA2 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getShapeAppearanceModel();
                    oA2 = ((api.com.google.android.material.shape.ShapeAppearanceModel) oA2).toBuilder();
                    oA3 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).createMarkerEdge();
                    oA2 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA2).setBottomEdge(oA3);
                    oA2 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA2).build();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).setShapeAppearanceModel(oA2);
                    arg2 = api.com.google.android.material.R$styleable.Tooltip_android_text;
                    oA2 = ((api.android.content.res.TypedArray) arg1).getText(arg2);
                    ((api.com.google.android.material.tooltip.TooltipDrawable) self).setText(oA2);
                    oA2 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).context;
                    arg3 = api.com.google.android.material.R$styleable.Tooltip_android_textAppearance;
                    oA2 = api.com.google.android.material.resources.MaterialResources.getTextAppearance(oA2, arg1, arg3);
                    if (oA2 == null) { block = 3; continue; }
                case 1:
                    arg3 = api.com.google.android.material.R$styleable.Tooltip_android_textColor;
                    arg3 = ((api.android.content.res.TypedArray) arg1).hasValue(arg3);
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    oA3 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).context;
                    i0 = api.com.google.android.material.R$styleable.Tooltip_android_textColor;
                    oA3 = api.com.google.android.material.resources.MaterialResources.getColorStateList(oA3, arg1, i0);
                    ((api.com.google.android.material.resources.TextAppearance) oA2).setTextColor(oA3);
                case 3:
                    ((api.com.google.android.material.tooltip.TooltipDrawable) self).setTextAppearance(oA2);
                    oA2 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).context;
                    arg3 = api.com.google.android.material.R$attr.colorOnBackground;
                    o0 = api.com.google.android.material.tooltip.TooltipDrawable.class;
                    o1 = ((api.java.lang.Class) o0).getCanonicalName();
                    arg2 = api.com.google.android.material.color.MaterialColors.getColor(oA2, arg3, o1);
                    oA3 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).context;
                    i1 = 0x1010031;
                    o2 = ((api.java.lang.Class) o0).getCanonicalName();
                    arg3 = api.com.google.android.material.color.MaterialColors.getColor(oA3, i1, o2);
                    i1 = 229;
                    arg3 = api.androidx.core.graphics.ColorUtils.setAlphaComponent(arg3, i1);
                    i1 = 153;
                    arg2 = api.androidx.core.graphics.ColorUtils.setAlphaComponent(arg2, i1);
                    arg2 = api.com.google.android.material.color.MaterialColors.layer(arg3, arg2);
                    arg3 = api.com.google.android.material.R$styleable.Tooltip_backgroundTint;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getColor(arg3, arg2);
                    oA2 = api.android.content.res.ColorStateList.valueOf(arg2);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).setFillColor(oA2);
                    oA2 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).context;
                    arg3 = api.com.google.android.material.R$attr.colorSurface;
                    o0 = ((api.java.lang.Class) o0).getCanonicalName();
                    arg2 = api.com.google.android.material.color.MaterialColors.getColor(oA2, arg3, o0);
                    oA2 = api.android.content.res.ColorStateList.valueOf(arg2);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).setStrokeColor(oA2);
                    arg2 = api.com.google.android.material.R$styleable.Tooltip_android_padding;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(arg2, i6);
                    ((api.com.google.android.material.tooltip.TooltipDrawable) self).padding = arg2;
                    arg2 = api.com.google.android.material.R$styleable.Tooltip_android_minWidth;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(arg2, i6);
                    ((api.com.google.android.material.tooltip.TooltipDrawable) self).minWidth = arg2;
                    arg2 = api.com.google.android.material.R$styleable.Tooltip_android_minHeight;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(arg2, i6);
                    ((api.com.google.android.material.tooltip.TooltipDrawable) self).minHeight = arg2;
                    arg2 = api.com.google.android.material.R$styleable.Tooltip_android_layout_margin;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(arg2, i6);
                    ((api.com.google.android.material.tooltip.TooltipDrawable) self).layoutMargin = arg2;
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** updateLocationOnScreen(Landroid/view/View;)V */
    public static void updateLocationOnScreen(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 2;
        o0 = new int[i0];
        ((api.android.view.View) arg1).getLocationOnScreen(o0);
        i1 = 0;
        o1 = null;
        i0 = ((int[]) o0)[i1];
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).locationOnScreenX = i0;
        o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).displayFrame;
        ((api.android.view.View) arg1).getWindowVisibleDisplayFrame(o0);
        return;
    }

    /** detachView(Landroid/view/View;)V */
    public static void detachView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).attachedViewLayoutChangeListener;
                    ((api.android.view.View) arg1).removeOnLayoutChangeListener(o0);
                    return;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l1 = 0L, l3 = 0L;
        ((api.android.graphics.Canvas) arg1).save();
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.tooltip.TooltipDrawable) self).calculatePointerOffset());
        i1 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).arrowSize;
        l1 = Double.doubleToRawLongBits((double) i1);
        l3 = 4611686018427387904L;
        l3 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l3)));
        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) * Double.longBitsToDouble(l3));
        i3 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).arrowSize;
        l3 = Double.doubleToRawLongBits((double) i3);
        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) - Double.longBitsToDouble(l3));
        l1 = Double.doubleToRawLongBits(-Double.longBitsToDouble(l1));
        i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
        i2 = Float.floatToRawIntBits(((api.com.google.android.material.tooltip.TooltipDrawable) self).tooltipScaleX);
        i3 = Float.floatToRawIntBits(((api.com.google.android.material.tooltip.TooltipDrawable) self).tooltipScaleY);
        o4 = ((api.android.graphics.drawable.Drawable) self).getBounds();
        i4 = ((api.android.graphics.Rect) o4).left;
        i4 = Float.floatToRawIntBits((float) i4);
        o5 = ((api.android.graphics.drawable.Drawable) self).getBounds();
        i5 = ((api.android.graphics.Rect) o5).width();
        i5 = Float.floatToRawIntBits((float) i5);
        i6 = 0x3f000000;
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i6));
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i5));
        o5 = ((api.android.graphics.drawable.Drawable) self).getBounds();
        i5 = ((api.android.graphics.Rect) o5).top;
        i5 = Float.floatToRawIntBits((float) i5);
        o6 = ((api.android.graphics.drawable.Drawable) self).getBounds();
        i6 = ((api.android.graphics.Rect) o6).height();
        i6 = Float.floatToRawIntBits((float) i6);
        i7 = Float.floatToRawIntBits(((api.com.google.android.material.tooltip.TooltipDrawable) self).tooltipPivotY);
        i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i7));
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i6));
        ((api.android.graphics.Canvas) arg1).scale(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
        ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).$parent$draw(arg1);
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).drawText(arg1);
        ((api.android.graphics.Canvas) arg1).restore();
        return;
    }

    /** getIntrinsicHeight()I */
    public static int getIntrinsicHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).textDrawableHelper;
        o0 = ((api.com.google.android.material.internal.TextDrawableHelper) o0).getTextPaint();
        i0 = Float.floatToRawIntBits(((api.android.graphics.Paint) o0).getTextSize());
        i1 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).minHeight;
        i1 = Float.floatToRawIntBits((float) i1);
        i0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
        i0 = (int) Float.intBitsToFloat(i0);
        return i0;
    }

    /** getIntrinsicWidth()I */
    public static int getIntrinsicWidth(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).padding;
        i0 = i0 * 2;
        i0 = Float.floatToRawIntBits((float) i0);
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.tooltip.TooltipDrawable) self).getTextWidth());
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        i1 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).minWidth;
        i1 = Float.floatToRawIntBits((float) i1);
        i0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
        i0 = (int) Float.intBitsToFloat(i0);
        return i0;
    }

    /** getLayoutMargin()I */
    public static int getLayoutMargin(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).layoutMargin;
        return i0;
    }

    /** getMinHeight()I */
    public static int getMinHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).minHeight;
        return i0;
    }

    /** getMinWidth()I */
    public static int getMinWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).minWidth;
        return i0;
    }

    /** getText()Ljava/lang/CharSequence; */
    public static Object getText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).text;
        return o0;
    }

    /** getTextAppearance()Lcom/google/android/material/resources/TextAppearance; */
    public static Object getTextAppearance(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).textDrawableHelper;
        o0 = ((api.com.google.android.material.internal.TextDrawableHelper) o0).getTextAppearance();
        return o0;
    }

    /** getTextPadding()I */
    public static int getTextPadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).padding;
        return i0;
    }

    /** onBoundsChange(Landroid/graphics/Rect;)V */
    public static void onBoundsChange(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).$parent$onBoundsChange(arg1);
        arg1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getShapeAppearanceModel();
        arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) arg1).toBuilder();
        o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).createMarkerEdge();
        arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg1).setBottomEdge(o0);
        arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg1).build();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).setShapeAppearanceModel(arg1);
        return;
    }

    /** onStateChange([I)Z */
    public static int onStateChange(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).$parent$onStateChange(arg1);
        return iA1;
    }

    /** onTextSizeChange()V */
    public static void onTextSizeChange(Object self) throws Throwable {
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
        return;
    }

    /** setLayoutMargin(I)V */
    public static void setLayoutMargin(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).layoutMargin = arg1;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
        return;
    }

    /** setMinHeight(I)V */
    public static void setMinHeight(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).minHeight = arg1;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
        return;
    }

    /** setMinWidth(I)V */
    public static void setMinWidth(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).minWidth = arg1;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
        return;
    }

    /** setRelativeToView(Landroid/view/View;)V */
    public static void setRelativeToView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.tooltip.TooltipDrawable) self).updateLocationOnScreen(arg1);
                    o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).attachedViewLayoutChangeListener;
                    ((api.android.view.View) arg1).addOnLayoutChangeListener(o0);
                    return;
            }
        }
    }

    /** setRevealFraction(F)V */
    public static void setRevealFraction(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 0x3f99999a;
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).tooltipPivotY = Float.intBitsToFloat(i0);
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).tooltipScaleX = Float.intBitsToFloat(bits1);
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).tooltipScaleY = Float.intBitsToFloat(bits1);
        i0 = 0x3f800000;
        i1 = 0x3e428f5c;
        i2 = 0;
        o2 = null;
        bits1 = Float.floatToRawIntBits(api.com.google.android.material.animation.AnimationUtils.lerp(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1)));
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).labelOpacity = Float.intBitsToFloat(bits1);
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
        return;
    }

    /** setText(Ljava/lang/CharSequence;)V */
    public static void setText(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).text;
                    i0 = api.android.text.TextUtils.$equals(o0, arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.tooltip.TooltipDrawable) self).text = arg1;
                    arg1 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).textDrawableHelper;
                    i0 = 1;
                    ((api.com.google.android.material.internal.TextDrawableHelper) arg1).setTextWidthDirty(i0);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setTextAppearance(Lcom/google/android/material/resources/TextAppearance;)V */
    public static void setTextAppearance(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).textDrawableHelper;
        o1 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).context;
        ((api.com.google.android.material.internal.TextDrawableHelper) o0).setTextAppearance(arg1, o1);
        return;
    }

    /** setTextAppearanceResource(I)V */
    public static void setTextAppearanceResource(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.resources.TextAppearance.$allocate();
        o1 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).context;
        ((api.com.google.android.material.resources.TextAppearance) o0).$init(o1, arg1);
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).setTextAppearance(o0);
        return;
    }

    /** setTextPadding(I)V */
    public static void setTextPadding(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).padding = arg1;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
        return;
    }

    /** setTextResource(I)V */
    public static void setTextResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.tooltip.TooltipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        oA1 = ((api.android.content.res.Resources) o0).getString(arg1);
        ((api.com.google.android.material.tooltip.TooltipDrawable) self).setText(oA1);
        return;
    }
}
