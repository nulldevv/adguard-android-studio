package lowered.com.google.android.material.chip;

/** ChipDrawable.java (com.google.android.material.chip.ChipDrawable) */
public final class ChipDrawable {
    public static final boolean DEBUG = false;
    /** [I */
    public static int[] DEFAULT_STATE;
    public static final int MAX_CHIP_ICON_HEIGHT = 24;
    public static final String NAMESPACE_APP = "http://schemas.android.com/apk/res-auto";
    /** Landroid/graphics/drawable/ShapeDrawable; */
    public static Object closeIconRippleMask;
    public int alpha;
    public boolean checkable;
    /** Landroid/graphics/drawable/Drawable; */
    public Object checkedIcon;
    /** Landroid/content/res/ColorStateList; */
    public Object checkedIconTint;
    public boolean checkedIconVisible;
    /** Landroid/content/res/ColorStateList; */
    public Object chipBackgroundColor;
    public float chipCornerRadius;
    public float chipEndPadding;
    /** Landroid/graphics/drawable/Drawable; */
    public Object chipIcon;
    public float chipIconSize;
    /** Landroid/content/res/ColorStateList; */
    public Object chipIconTint;
    public boolean chipIconVisible;
    public float chipMinHeight;
    /** Landroid/graphics/Paint; */
    public Object chipPaint;
    public float chipStartPadding;
    /** Landroid/content/res/ColorStateList; */
    public Object chipStrokeColor;
    public float chipStrokeWidth;
    /** Landroid/content/res/ColorStateList; */
    public Object chipSurfaceColor;
    /** Landroid/graphics/drawable/Drawable; */
    public Object closeIcon;
    /** Ljava/lang/CharSequence; */
    public Object closeIconContentDescription;
    public float closeIconEndPadding;
    /** Landroid/graphics/drawable/Drawable; */
    public Object closeIconRipple;
    public float closeIconSize;
    public float closeIconStartPadding;
    /** [I */
    public int[] closeIconStateSet;
    /** Landroid/content/res/ColorStateList; */
    public Object closeIconTint;
    public boolean closeIconVisible;
    /** Landroid/graphics/ColorFilter; */
    public Object colorFilter;
    /** Landroid/content/res/ColorStateList; */
    public Object compatRippleColor;
    /** Landroid/content/Context; */
    public Object context;
    public boolean currentChecked;
    public int currentChipBackgroundColor;
    public int currentChipStrokeColor;
    public int currentChipSurfaceColor;
    public int currentCompatRippleColor;
    public int currentCompositeSurfaceBackgroundColor;
    public int currentTextColor;
    public int currentTint;
    /** Landroid/graphics/Paint; */
    public Object debugPaint;
    /** Ljava/lang/ref/WeakReference; */
    public Object delegate;
    /** Landroid/graphics/Paint$FontMetrics; */
    public Object fontMetrics;
    public boolean hasChipIconTint;
    /** Lcom/google/android/material/animation/MotionSpec; */
    public Object hideMotionSpec;
    public float iconEndPadding;
    public float iconStartPadding;
    public boolean isShapeThemingEnabled;
    public int maxWidth;
    /** Landroid/graphics/PointF; */
    public Object pointF;
    /** Landroid/graphics/RectF; */
    public Object rectF;
    /** Landroid/content/res/ColorStateList; */
    public Object rippleColor;
    /** Landroid/graphics/Path; */
    public Object shapePath;
    public boolean shouldDrawText;
    /** Lcom/google/android/material/animation/MotionSpec; */
    public Object showMotionSpec;
    /** Ljava/lang/CharSequence; */
    public Object text;
    /** Lcom/google/android/material/internal/TextDrawableHelper; */
    public Object textDrawableHelper;
    public float textEndPadding;
    public float textStartPadding;
    /** Landroid/content/res/ColorStateList; */
    public Object tint;
    /** Landroid/graphics/PorterDuffColorFilter; */
    public Object tintFilter;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object tintMode;
    /** Landroid/text/TextUtils$TruncateAt; */
    public Object truncateAt;
    public boolean useCompatRipple;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0x101009e;
        o0 = new int[] {i0};
        api.com.google.android.material.chip.ChipDrawable.DEFAULT_STATE = o0;
        o0 = api.android.graphics.drawable.ShapeDrawable.$allocate();
        o1 = api.android.graphics.drawable.shapes.OvalShape.$allocate();
        ((api.android.graphics.drawable.shapes.OvalShape) o1).$init();
        ((api.android.graphics.drawable.ShapeDrawable) o0).$init(o1);
        api.com.google.android.material.chip.ChipDrawable.closeIconRippleMask = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA4 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).$init(arg1, arg2, arg3, arg4);
                    iA2 = -1082130432;
                    ((api.com.google.android.material.chip.ChipDrawable) self).chipCornerRadius = Float.intBitsToFloat(iA2);
                    arg2 = api.android.graphics.Paint.$allocate();
                    arg3 = 1;
                    ((api.android.graphics.Paint) arg2).$init(arg3);
                    ((api.com.google.android.material.chip.ChipDrawable) self).chipPaint = arg2;
                    arg2 = api.android.graphics.Paint$FontMetrics.$allocate();
                    ((api.android.graphics.Paint$FontMetrics) arg2).$init();
                    ((api.com.google.android.material.chip.ChipDrawable) self).fontMetrics = arg2;
                    arg2 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) arg2).$init();
                    ((api.com.google.android.material.chip.ChipDrawable) self).rectF = arg2;
                    arg2 = api.android.graphics.PointF.$allocate();
                    ((api.android.graphics.PointF) arg2).$init();
                    ((api.com.google.android.material.chip.ChipDrawable) self).pointF = arg2;
                    arg2 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) arg2).$init();
                    ((api.com.google.android.material.chip.ChipDrawable) self).shapePath = arg2;
                    iA2 = 255;
                    ((api.com.google.android.material.chip.ChipDrawable) self).alpha = iA2;
                    arg2 = api.android.graphics.PorterDuff$Mode.SRC_IN;
                    ((api.com.google.android.material.chip.ChipDrawable) self).tintMode = arg2;
                    arg2 = api.java.lang.ref.WeakReference.$allocate();
                    arg4 = 0;
                    oA4 = null;
                    ((api.java.lang.ref.WeakReference) arg2).$init(oA4);
                    ((api.com.google.android.material.chip.ChipDrawable) self).delegate = arg2;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).initializeElevationOverlay(arg1);
                    ((api.com.google.android.material.chip.ChipDrawable) self).context = arg1;
                    arg2 = api.com.google.android.material.internal.TextDrawableHelper.$allocate();
                    ((api.com.google.android.material.internal.TextDrawableHelper) arg2).$init(self);
                    ((api.com.google.android.material.chip.ChipDrawable) self).textDrawableHelper = arg2;
                    o0 = "";
                    ((api.com.google.android.material.chip.ChipDrawable) self).text = o0;
                    arg2 = ((api.com.google.android.material.internal.TextDrawableHelper) arg2).getTextPaint();
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    arg1 = ((api.android.content.res.Resources) arg1).getDisplayMetrics();
                    iA1 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) arg1).density);
                    ((api.android.text.TextPaint) arg2).density = Float.intBitsToFloat(iA1);
                    ((api.com.google.android.material.chip.ChipDrawable) self).debugPaint = oA4;
                    arg1 = api.com.google.android.material.chip.ChipDrawable.DEFAULT_STATE;
                    ((api.android.graphics.drawable.Drawable) self).setState(arg1);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setCloseIconState(arg1);
                    ((api.com.google.android.material.chip.ChipDrawable) self).shouldDrawText = arg3;
                    iA1 = api.com.google.android.material.ripple.RippleUtils.USE_FRAMEWORK_RIPPLE;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.google.android.material.chip.ChipDrawable.closeIconRippleMask;
                    iA2 = -1;
                    ((api.android.graphics.drawable.Drawable) arg1).setTint(iA2);
                case 2:
                    return;
            }
        }
    }

    /** applyChildDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void applyChildDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(self);
                    i0 = api.androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(self);
                    api.androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection(arg1, i0);
                    i0 = ((api.android.graphics.drawable.Drawable) self).getLevel();
                    ((api.android.graphics.drawable.Drawable) arg1).setLevel(i0);
                    i0 = ((api.android.graphics.drawable.Drawable) self).isVisible();
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.drawable.Drawable) arg1).setVisible(i0, i1);
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIcon;
                    if (arg1 != o0) { block = 6; continue; }
                case 3:
                    i0 = ((api.android.graphics.drawable.Drawable) arg1).isStateful();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).getCloseIconState();
                    ((api.android.graphics.drawable.Drawable) arg1).setState(o0);
                case 5:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIconTint;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(arg1, o0);
                    return;
                case 6:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIcon;
                    if (arg1 != o0) { block = 9; continue; }
                case 7:
                    i1 = ((api.com.google.android.material.chip.ChipDrawable) self).hasChipIconTint;
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIconTint;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, o1);
                case 9:
                    i0 = ((api.android.graphics.drawable.Drawable) arg1).isStateful();
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = ((api.android.graphics.drawable.Drawable) self).getState();
                    ((api.android.graphics.drawable.Drawable) arg1).setState(o0);
                case 11:
                    return;
            }
        }
    }

    /** calculateChipIconBounds(Landroid/graphics/Rect;Landroid/graphics/RectF;)V */
    public static void calculateChipIconBounds(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.RectF) arg2).setEmpty();
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsChipIcon();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCheckedIcon();
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipStartPadding);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).iconStartPadding);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).getCurrentChipIconWidth());
                    i2 = api.androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(self);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    i2 = ((api.android.graphics.Rect) arg1).left;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i0));
                    ((api.android.graphics.RectF) arg2).left = Float.intBitsToFloat(i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i1));
                    ((api.android.graphics.RectF) arg2).right = Float.intBitsToFloat(i2);
                    block = 5; continue;
                case 4:
                    i2 = ((api.android.graphics.Rect) arg1).right;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i0));
                    ((api.android.graphics.RectF) arg2).right = Float.intBitsToFloat(i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i1));
                    ((api.android.graphics.RectF) arg2).left = Float.intBitsToFloat(i2);
                case 5:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).getCurrentChipIconHeight());
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.Rect) arg1).exactCenterY());
                    i1 = 0x40000000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i1));
                    ((api.android.graphics.RectF) arg2).top = Float.intBitsToFloat(iA1);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i0));
                    ((api.android.graphics.RectF) arg2).bottom = Float.intBitsToFloat(iA1);
                case 6:
                    return;
            }
        }
    }

    /** calculateChipTouchBounds(Landroid/graphics/Rect;Landroid/graphics/RectF;)V */
    public static void calculateChipTouchBounds(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.RectF) arg2).set$2(arg1);
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCloseIcon();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipEndPadding);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).closeIconEndPadding);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).closeIconSize);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).closeIconStartPadding);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).textEndPadding);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = api.androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(self);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    iA1 = ((api.android.graphics.Rect) arg1).right;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i0));
                    ((api.android.graphics.RectF) arg2).right = Float.intBitsToFloat(iA1);
                    block = 4; continue;
                case 3:
                    iA1 = ((api.android.graphics.Rect) arg1).left;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i0));
                    ((api.android.graphics.RectF) arg2).left = Float.intBitsToFloat(iA1);
                case 4:
                    return;
            }
        }
    }

    /** calculateCloseIconBounds(Landroid/graphics/Rect;Landroid/graphics/RectF;)V */
    public static void calculateCloseIconBounds(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.RectF) arg2).setEmpty();
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCloseIcon();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipEndPadding);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).closeIconEndPadding);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = api.androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(self);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.android.graphics.Rect) arg1).right;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i0));
                    ((api.android.graphics.RectF) arg2).right = Float.intBitsToFloat(i1);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).closeIconSize);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i0));
                    ((api.android.graphics.RectF) arg2).left = Float.intBitsToFloat(i1);
                    block = 4; continue;
                case 3:
                    i1 = ((api.android.graphics.Rect) arg1).left;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i0));
                    ((api.android.graphics.RectF) arg2).left = Float.intBitsToFloat(i1);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).closeIconSize);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i0));
                    ((api.android.graphics.RectF) arg2).right = Float.intBitsToFloat(i1);
                case 4:
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.Rect) arg1).exactCenterY());
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).closeIconSize);
                    i1 = 0x40000000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i1));
                    ((api.android.graphics.RectF) arg2).top = Float.intBitsToFloat(iA1);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i0));
                    ((api.android.graphics.RectF) arg2).bottom = Float.intBitsToFloat(iA1);
                case 5:
                    return;
            }
        }
    }

    /** calculateCloseIconTouchBounds(Landroid/graphics/Rect;Landroid/graphics/RectF;)V */
    public static void calculateCloseIconTouchBounds(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.RectF) arg2).setEmpty();
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCloseIcon();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipEndPadding);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).closeIconEndPadding);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).closeIconSize);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).closeIconStartPadding);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).textEndPadding);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = api.androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(self);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.android.graphics.Rect) arg1).right;
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.RectF) arg2).right = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i0));
                    ((api.android.graphics.RectF) arg2).left = Float.intBitsToFloat(i1);
                    block = 4; continue;
                case 3:
                    i1 = ((api.android.graphics.Rect) arg1).left;
                    i2 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.RectF) arg2).left = Float.intBitsToFloat(i2);
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i0));
                    ((api.android.graphics.RectF) arg2).right = Float.intBitsToFloat(i1);
                case 4:
                    i0 = ((api.android.graphics.Rect) arg1).top;
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.android.graphics.RectF) arg2).top = Float.intBitsToFloat(i0);
                    iA1 = ((api.android.graphics.Rect) arg1).bottom;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    ((api.android.graphics.RectF) arg2).bottom = Float.intBitsToFloat(iA1);
                case 5:
                    return;
            }
        }
    }

    /** calculateTextBounds(Landroid/graphics/Rect;Landroid/graphics/RectF;)V */
    public static void calculateTextBounds(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.RectF) arg2).setEmpty();
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).text;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipStartPadding);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconWidth());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).textStartPadding);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipEndPadding);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateCloseIconWidth());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).textEndPadding);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i2 = api.androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(self);
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    i2 = ((api.android.graphics.Rect) arg1).left;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i0));
                    ((api.android.graphics.RectF) arg2).left = Float.intBitsToFloat(i2);
                    i0 = ((api.android.graphics.Rect) arg1).right;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    ((api.android.graphics.RectF) arg2).right = Float.intBitsToFloat(i0);
                    block = 4; continue;
                case 3:
                    i2 = ((api.android.graphics.Rect) arg1).left;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i1));
                    ((api.android.graphics.RectF) arg2).left = Float.intBitsToFloat(i2);
                    i1 = ((api.android.graphics.Rect) arg1).right;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i0));
                    ((api.android.graphics.RectF) arg2).right = Float.intBitsToFloat(i1);
                case 4:
                    i0 = ((api.android.graphics.Rect) arg1).top;
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.android.graphics.RectF) arg2).top = Float.intBitsToFloat(i0);
                    iA1 = ((api.android.graphics.Rect) arg1).bottom;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    ((api.android.graphics.RectF) arg2).bottom = Float.intBitsToFloat(iA1);
                case 5:
                    return;
            }
        }
    }

    /** calculateTextCenterFromBaseline()F */
    public static float calculateTextCenterFromBaseline(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).textDrawableHelper;
        o0 = ((api.com.google.android.material.internal.TextDrawableHelper) o0).getTextPaint();
        o1 = ((api.com.google.android.material.chip.ChipDrawable) self).fontMetrics;
        ((api.android.graphics.Paint) o0).getFontMetrics(o1);
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).fontMetrics;
        i1 = Float.floatToRawIntBits(((api.android.graphics.Paint$FontMetrics) o0).descent);
        i0 = Float.floatToRawIntBits(((api.android.graphics.Paint$FontMetrics) o0).ascent);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i0));
        i0 = 0x40000000;
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
        return Float.intBitsToFloat(i1);
    }

    /** canShowCheckedIcon()Z */
    public static int canShowCheckedIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIconVisible;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).checkable;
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

    /** createFromAttributes(Landroid/content/Context;Landroid/util/AttributeSet;II)Lcom/google/android/material/chip/ChipDrawable; */
    public static Object createFromAttributes(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.chip.ChipDrawable.$allocate();
        ((api.com.google.android.material.chip.ChipDrawable) o0).$init(arg1, arg2, arg3, arg4);
        ((api.com.google.android.material.chip.ChipDrawable) o0).loadFromAttributes(arg2, arg3, arg4);
        return o0;
    }

    /** createFromResource(Landroid/content/Context;I)Lcom/google/android/material/chip/ChipDrawable; */
    public static Object createFromResource(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "chip";
                    oA1 = api.com.google.android.material.drawable.DrawableUtils.parseDrawableXml(arg1, arg2, o0);
                    i0 = ((api.android.util.AttributeSet) oA1).getStyleAttribute();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_Chip_Entry;
                case 2:
                    i1 = api.com.google.android.material.R$attr.chipStandaloneStyle;
                    arg1 = api.com.google.android.material.chip.ChipDrawable.createFromAttributes(arg1, oA1, i1, i0);
                    return arg1;
            }
        }
    }

    /** drawCheckedIcon(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V */
    public static void drawCheckedIcon(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCheckedIcon();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    ((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconBounds(arg2, o0);
                    arg2 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).left);
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).top);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA2));
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
                    o2 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o2).width());
                    i2 = (int) Float.intBitsToFloat(i2);
                    o3 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).height());
                    i3 = (int) Float.intBitsToFloat(i3);
                    i4 = 0;
                    o4 = null;
                    ((api.android.graphics.drawable.Drawable) o1).setBounds(i4, i4, i2, i3);
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
                    ((api.android.graphics.drawable.Drawable) o1).draw(arg1);
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    iA2 = Float.floatToRawIntBits(-Float.intBitsToFloat(iA2));
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA2));
                case 2:
                    return;
            }
        }
    }

    /** drawChipBackground(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V */
    public static void drawChipBackground(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).isShapeThemingEnabled;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipPaint;
                    i1 = ((api.com.google.android.material.chip.ChipDrawable) self).currentChipBackgroundColor;
                    ((api.android.graphics.Paint) o0).setColor(i1);
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipPaint;
                    o1 = api.android.graphics.Paint$Style.FILL;
                    ((api.android.graphics.Paint) o0).setStyle(o1);
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipPaint;
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).getTintColorFilter();
                    ((api.android.graphics.Paint) o0).setColorFilter(o1);
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    ((api.android.graphics.RectF) o0).set$2(arg2);
                    arg2 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).getChipCornerRadius());
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).getChipCornerRadius());
                    o2 = ((api.com.google.android.material.chip.ChipDrawable) self).chipPaint;
                    ((api.android.graphics.Canvas) arg1).drawRoundRect(arg2, Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), o2);
                case 2:
                    return;
            }
        }
    }

    /** drawChipIcon(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V */
    public static void drawChipIcon(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsChipIcon();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    ((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconBounds(arg2, o0);
                    arg2 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).left);
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).top);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA2));
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIcon;
                    o2 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o2).width());
                    i2 = (int) Float.intBitsToFloat(i2);
                    o3 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).height());
                    i3 = (int) Float.intBitsToFloat(i3);
                    i4 = 0;
                    o4 = null;
                    ((api.android.graphics.drawable.Drawable) o1).setBounds(i4, i4, i2, i3);
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIcon;
                    ((api.android.graphics.drawable.Drawable) o1).draw(arg1);
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    iA2 = Float.floatToRawIntBits(-Float.intBitsToFloat(iA2));
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA2));
                case 2:
                    return;
            }
        }
    }

    /** drawChipStroke(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V */
    public static void drawChipStroke(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipStrokeWidth);
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 <= 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).isShapeThemingEnabled;
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipPaint;
                    i1 = ((api.com.google.android.material.chip.ChipDrawable) self).currentChipStrokeColor;
                    ((api.android.graphics.Paint) o0).setColor(i1);
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipPaint;
                    o1 = api.android.graphics.Paint$Style.STROKE;
                    ((api.android.graphics.Paint) o0).setStyle(o1);
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).isShapeThemingEnabled;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipPaint;
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).getTintColorFilter();
                    ((api.android.graphics.Paint) o0).setColorFilter(o1);
                case 4:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    i1 = ((api.android.graphics.Rect) arg2).left;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipStrokeWidth);
                    i3 = 0x40000000;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i4));
                    i4 = ((api.android.graphics.Rect) arg2).top;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i5));
                    i5 = ((api.android.graphics.Rect) arg2).right;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i6));
                    iA2 = ((api.android.graphics.Rect) arg2).bottom;
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) - Float.intBitsToFloat(i2));
                    ((api.android.graphics.RectF) o0).set(Float.intBitsToFloat(i1), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(iA2));
                    iA2 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipCornerRadius);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipStrokeWidth);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i3));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) - Float.intBitsToFloat(i0));
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).chipPaint;
                    ((api.android.graphics.Canvas) arg1).drawRoundRect(o0, Float.intBitsToFloat(iA2), Float.intBitsToFloat(iA2), o1);
                case 5:
                    return;
            }
        }
    }

    /** drawChipSurface(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V */
    public static void drawChipSurface(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).isShapeThemingEnabled;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipPaint;
                    i1 = ((api.com.google.android.material.chip.ChipDrawable) self).currentChipSurfaceColor;
                    ((api.android.graphics.Paint) o0).setColor(i1);
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipPaint;
                    o1 = api.android.graphics.Paint$Style.FILL;
                    ((api.android.graphics.Paint) o0).setStyle(o1);
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    ((api.android.graphics.RectF) o0).set$2(arg2);
                    arg2 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).getChipCornerRadius());
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).getChipCornerRadius());
                    o2 = ((api.com.google.android.material.chip.ChipDrawable) self).chipPaint;
                    ((api.android.graphics.Canvas) arg1).drawRoundRect(arg2, Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), o2);
                case 2:
                    return;
            }
        }
    }

    /** drawCloseIcon(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V */
    public static void drawCloseIcon(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCloseIcon();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    ((api.com.google.android.material.chip.ChipDrawable) self).calculateCloseIconBounds(arg2, o0);
                    arg2 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).left);
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).top);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA2));
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIcon;
                    o2 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o2).width());
                    i2 = (int) Float.intBitsToFloat(i2);
                    o3 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).height());
                    i3 = (int) Float.intBitsToFloat(i3);
                    i4 = 0;
                    o4 = null;
                    ((api.android.graphics.drawable.Drawable) o1).setBounds(i4, i4, i2, i3);
                    i1 = api.com.google.android.material.ripple.RippleUtils.USE_FRAMEWORK_RIPPLE;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIconRipple;
                    o2 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIcon;
                    o2 = ((api.android.graphics.drawable.Drawable) o2).getBounds();
                    ((api.android.graphics.drawable.Drawable) o1).setBounds(o2);
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIconRipple;
                    ((api.android.graphics.drawable.Drawable) o1).jumpToCurrentState();
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIconRipple;
                    ((api.android.graphics.drawable.Drawable) o1).draw(arg1);
                    block = 4; continue;
                case 3:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIcon;
                    ((api.android.graphics.drawable.Drawable) o1).draw(arg1);
                case 4:
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    iA2 = Float.floatToRawIntBits(-Float.intBitsToFloat(iA2));
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA2));
                case 5:
                    return;
            }
        }
    }

    /** drawCompatRipple(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V */
    public static void drawCompatRipple(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipPaint;
                    i1 = ((api.com.google.android.material.chip.ChipDrawable) self).currentCompatRippleColor;
                    ((api.android.graphics.Paint) o0).setColor(i1);
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipPaint;
                    o1 = api.android.graphics.Paint$Style.FILL;
                    ((api.android.graphics.Paint) o0).setStyle(o1);
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    ((api.android.graphics.RectF) o0).set$2(arg2);
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).isShapeThemingEnabled;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).getChipCornerRadius());
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).getChipCornerRadius());
                    o2 = ((api.com.google.android.material.chip.ChipDrawable) self).chipPaint;
                    ((api.android.graphics.Canvas) arg1).drawRoundRect(arg2, Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), o2);
                    block = 3; continue;
                case 2:
                    o0 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o0).$init$2(arg2);
                    arg2 = ((api.com.google.android.material.chip.ChipDrawable) self).shapePath;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).calculatePathForSize(o0, arg2);
                    arg2 = ((api.com.google.android.material.chip.ChipDrawable) self).chipPaint;
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).shapePath;
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getBoundsAsRectF();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).$parent$drawShape(arg1, arg2, o0, o1);
                case 3:
                    return;
            }
        }
    }

    /** drawDebug(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V */
    public static void drawDebug(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).debugPaint;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    i1 = -16777216;
                    i2 = 127;
                    i1 = api.androidx.core.graphics.ColorUtils.setAlphaComponent(i1, i2);
                    ((api.android.graphics.Paint) o0).setColor(i1);
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).debugPaint;
                    ((api.android.graphics.Canvas) arg1).drawRect(arg2, o0);
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsChipIcon();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCheckedIcon();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    ((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconBounds(arg2, o0);
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).debugPaint;
                    ((api.android.graphics.Canvas) arg1).drawRect$2(o0, o1);
                case 4:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).text;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i0 = ((api.android.graphics.Rect) arg2).left;
                    i4 = Float.floatToRawIntBits((float) i0);
                    i5 = Float.floatToRawIntBits(((api.android.graphics.Rect) arg2).exactCenterY());
                    i0 = ((api.android.graphics.Rect) arg2).right;
                    i6 = Float.floatToRawIntBits((float) i0);
                    i7 = Float.floatToRawIntBits(((api.android.graphics.Rect) arg2).exactCenterY());
                    o8 = ((api.com.google.android.material.chip.ChipDrawable) self).debugPaint;
                    o3 = arg1;
                    ((api.android.graphics.Canvas) o3).drawLine(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), o8);
                case 6:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCloseIcon();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    ((api.com.google.android.material.chip.ChipDrawable) self).calculateCloseIconBounds(arg2, o0);
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).debugPaint;
                    ((api.android.graphics.Canvas) arg1).drawRect$2(o0, o1);
                case 8:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).debugPaint;
                    i1 = -65536;
                    i1 = api.androidx.core.graphics.ColorUtils.setAlphaComponent(i1, i2);
                    ((api.android.graphics.Paint) o0).setColor(i1);
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    ((api.com.google.android.material.chip.ChipDrawable) self).calculateChipTouchBounds(arg2, o0);
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).debugPaint;
                    ((api.android.graphics.Canvas) arg1).drawRect$2(o0, o1);
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).debugPaint;
                    i1 = -16711936;
                    i1 = api.androidx.core.graphics.ColorUtils.setAlphaComponent(i1, i2);
                    ((api.android.graphics.Paint) o0).setColor(i1);
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    ((api.com.google.android.material.chip.ChipDrawable) self).calculateCloseIconTouchBounds(arg2, o0);
                    arg2 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).debugPaint;
                    ((api.android.graphics.Canvas) arg1).drawRect$2(arg2, o0);
                case 9:
                    return;
            }
        }
    }

    /** drawText(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V */
    public static void drawText(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o8 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).text;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).pointF;
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).calculateTextOriginAndAlignment(arg2, o0);
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    ((api.com.google.android.material.chip.ChipDrawable) self).calculateTextBounds(arg2, o1);
                    arg2 = ((api.com.google.android.material.chip.ChipDrawable) self).textDrawableHelper;
                    arg2 = ((api.com.google.android.material.internal.TextDrawableHelper) arg2).getTextAppearance();
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    arg2 = ((api.com.google.android.material.chip.ChipDrawable) self).textDrawableHelper;
                    arg2 = ((api.com.google.android.material.internal.TextDrawableHelper) arg2).getTextPaint();
                    o1 = ((api.android.graphics.drawable.Drawable) self).getState();
                    ((api.android.text.TextPaint) arg2).drawableState = o1;
                    arg2 = ((api.com.google.android.material.chip.ChipDrawable) self).textDrawableHelper;
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
                    ((api.com.google.android.material.internal.TextDrawableHelper) arg2).updateTextPaintDrawState(o1);
                case 3:
                    arg2 = ((api.com.google.android.material.chip.ChipDrawable) self).textDrawableHelper;
                    arg2 = ((api.com.google.android.material.internal.TextDrawableHelper) arg2).getTextPaint();
                    ((api.android.graphics.Paint) arg2).setTextAlign(o0);
                    arg2 = ((api.com.google.android.material.chip.ChipDrawable) self).textDrawableHelper;
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).getText();
                    o0 = ((api.java.lang.CharSequence) o0).$toString();
                    iA2 = Float.floatToRawIntBits(((api.com.google.android.material.internal.TextDrawableHelper) arg2).getTextWidth(o0));
                    iA2 = api.java.lang.Math.round(Float.intBitsToFloat(iA2));
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).width());
                    i0 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
                    i1 = 0;
                    o1 = null;
                    if (iA2 <= i0) { block = 5; continue; }
                case 4:
                    iA2 = 1;
                    block = 6; continue;
                case 5:
                    iA2 = i1;
                case 6:
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    i1 = ((api.android.graphics.Canvas) arg1).save();
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    ((api.android.graphics.Canvas) arg1).clipRect(o0);
                case 8:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).text;
                    if (iA2 == 0) { block = 11; continue; }
                case 9:
                    o2 = ((api.com.google.android.material.chip.ChipDrawable) self).truncateAt;
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    o2 = ((api.com.google.android.material.chip.ChipDrawable) self).textDrawableHelper;
                    o2 = ((api.com.google.android.material.internal.TextDrawableHelper) o2).getTextPaint();
                    o3 = ((api.com.google.android.material.chip.ChipDrawable) self).rectF;
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).width());
                    o4 = ((api.com.google.android.material.chip.ChipDrawable) self).truncateAt;
                    o0 = api.android.text.TextUtils.ellipsize(o0, o2, Float.intBitsToFloat(i3), o4);
                case 11:
                    o3 = o0;
                    i5 = ((api.java.lang.CharSequence) o3).length();
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).pointF;
                    i6 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).x);
                    i7 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).y);
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).textDrawableHelper;
                    o8 = ((api.com.google.android.material.internal.TextDrawableHelper) o0).getTextPaint();
                    i4 = 0;
                    o4 = null;
                    o2 = arg1;
                    ((api.android.graphics.Canvas) o2).drawText$3(o3, i4, i5, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), o8);
                    if (iA2 == 0) { block = 13; continue; }
                case 12:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i1);
                case 13:
                    return;
            }
        }
    }

    /** getCurrentChipIconHeight()F */
    public static float getCurrentChipIconHeight(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).currentChecked;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIcon;
                case 3:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipIconSize);
                    i2 = 0;
                    o2 = null;
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i2 > 0) { block = 7; continue; }
                case 4:
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
                    i2 = 24;
                    i1 = Float.floatToRawIntBits(api.com.google.android.material.internal.ViewUtils.dpToPx(o1, i2));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l1)));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    i2 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicHeight();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    if (i2 > 0) { block = 7; continue; }
                case 6:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicHeight();
                    i0 = Float.floatToRawIntBits((float) i0);
                    return Float.intBitsToFloat(i0);
                case 7:
                    return Float.intBitsToFloat(i1);
            }
        }
    }

    /** getCurrentChipIconWidth()F */
    public static float getCurrentChipIconWidth(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).currentChecked;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIcon;
                case 3:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipIconSize);
                    i2 = 0;
                    o2 = null;
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i2 > 0) { block = 6; continue; }
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
                    i0 = Float.floatToRawIntBits((float) i0);
                    return Float.intBitsToFloat(i0);
                case 6:
                    return Float.intBitsToFloat(i1);
            }
        }
    }

    /** getTintColorFilter()Landroid/graphics/ColorFilter; */
    public static Object getTintColorFilter(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).colorFilter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).tintFilter;
                case 3:
                    return o0;
            }
        }
    }

    /** hasState([II)Z */
    public static int hasState(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = i0;
                case 3:
                    if (i2 >= i1) { block = 7; continue; }
                case 4:
                    i3 = ((int[]) arg1)[i2];
                    if (i3 != arg2) { block = 6; continue; }
                case 5:
                    iA0 = 1;
                    return iA0;
                case 6:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 7:
                    return i0;
            }
        }
    }

    /** isStateful(Landroid/content/res/ColorStateList;)Z */
    public static int isStateful(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA0 = ((api.android.content.res.ColorStateList) arg1).isStateful();
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** isStateful(Landroid/graphics/drawable/Drawable;)Z */
    public static int isStateful$2(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA0 = ((api.android.graphics.drawable.Drawable) arg1).isStateful();
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** isStateful(Lcom/google/android/material/resources/TextAppearance;)Z */
    public static int isStateful$3(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.resources.TextAppearance) arg1).getTextColor();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    arg1 = ((api.com.google.android.material.resources.TextAppearance) arg1).getTextColor();
                    iA0 = ((api.android.content.res.ColorStateList) arg1).isStateful();
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return iA0;
            }
        }
    }

    /** loadFromAttributes(Landroid/util/AttributeSet;II)V */
    public static void loadFromAttributes(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
                    o2 = api.com.google.android.material.R$styleable.Chip;
                    i6 = 0;
                    o6 = null;
                    o5 = new int[i6];
                    o1 = arg1;
                    i3 = arg2;
                    i4 = arg3;
                    oA2 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
                    arg3 = api.com.google.android.material.R$styleable.Chip_shapeAppearance;
                    arg3 = ((api.android.content.res.TypedArray) oA2).hasValue(arg3);
                    ((api.com.google.android.material.chip.ChipDrawable) self).isShapeThemingEnabled = arg3;
                    oA3 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
                    i0 = api.com.google.android.material.R$styleable.Chip_chipSurfaceColor;
                    oA3 = api.com.google.android.material.resources.MaterialResources.getColorStateList(oA3, oA2, i0);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setChipSurfaceColor(oA3);
                    oA3 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
                    i0 = api.com.google.android.material.R$styleable.Chip_chipBackgroundColor;
                    oA3 = api.com.google.android.material.resources.MaterialResources.getColorStateList(oA3, oA2, i0);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setChipBackgroundColor(oA3);
                    arg3 = api.com.google.android.material.R$styleable.Chip_chipMinHeight;
                    i0 = 0;
                    o0 = null;
                    arg3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) oA2).getDimension(arg3, Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.chip.ChipDrawable) self).setChipMinHeight(Float.intBitsToFloat(arg3));
                    arg3 = api.com.google.android.material.R$styleable.Chip_chipCornerRadius;
                    arg3 = ((api.android.content.res.TypedArray) oA2).hasValue(arg3);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.com.google.android.material.R$styleable.Chip_chipCornerRadius;
                    arg3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) oA2).getDimension(arg3, Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.chip.ChipDrawable) self).setChipCornerRadius(Float.intBitsToFloat(arg3));
                case 2:
                    oA3 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
                    i1 = api.com.google.android.material.R$styleable.Chip_chipStrokeColor;
                    oA3 = api.com.google.android.material.resources.MaterialResources.getColorStateList(oA3, oA2, i1);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setChipStrokeColor(oA3);
                    arg3 = api.com.google.android.material.R$styleable.Chip_chipStrokeWidth;
                    arg3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) oA2).getDimension(arg3, Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.chip.ChipDrawable) self).setChipStrokeWidth(Float.intBitsToFloat(arg3));
                    oA3 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
                    i1 = api.com.google.android.material.R$styleable.Chip_rippleColor;
                    oA3 = api.com.google.android.material.resources.MaterialResources.getColorStateList(oA3, oA2, i1);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setRippleColor(oA3);
                    arg3 = api.com.google.android.material.R$styleable.Chip_android_text;
                    oA3 = ((api.android.content.res.TypedArray) oA2).getText(arg3);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setText(oA3);
                    oA3 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
                    i1 = api.com.google.android.material.R$styleable.Chip_android_textAppearance;
                    oA3 = api.com.google.android.material.resources.MaterialResources.getTextAppearance(oA3, oA2, i1);
                    i1 = api.com.google.android.material.R$styleable.Chip_android_textSize;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.resources.TextAppearance) oA3).getTextSize());
                    i1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) oA2).getDimension(i1, Float.intBitsToFloat(i2)));
                    ((api.com.google.android.material.resources.TextAppearance) oA3).setTextSize(Float.intBitsToFloat(i1));
                    ((api.com.google.android.material.chip.ChipDrawable) self).setTextAppearance(oA3);
                    arg3 = api.com.google.android.material.R$styleable.Chip_android_ellipsize;
                    arg3 = ((api.android.content.res.TypedArray) oA2).getInt(arg3, i6);
                    i1 = 1;
                    if (arg3 == i1) { block = 8; continue; }
                case 3:
                    i1 = 2;
                    if (arg3 == i1) { block = 7; continue; }
                case 4:
                    i1 = 3;
                    if (arg3 == i1) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    oA3 = api.android.text.TextUtils$TruncateAt.END;
                    ((api.com.google.android.material.chip.ChipDrawable) self).setEllipsize(oA3);
                    block = 9; continue;
                case 7:
                    oA3 = api.android.text.TextUtils$TruncateAt.MIDDLE;
                    ((api.com.google.android.material.chip.ChipDrawable) self).setEllipsize(oA3);
                    block = 9; continue;
                case 8:
                    oA3 = api.android.text.TextUtils$TruncateAt.START;
                    ((api.com.google.android.material.chip.ChipDrawable) self).setEllipsize(oA3);
                case 9:
                    arg3 = api.com.google.android.material.R$styleable.Chip_chipIconVisible;
                    arg3 = ((api.android.content.res.TypedArray) oA2).getBoolean(arg3, i6);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setChipIconVisible$2(arg3);
                    oA3 = "http://schemas.android.com/apk/res-auto";
                    if (arg1 == null) { block = 13; continue; }
                case 10:
                    o1 = "chipIconEnabled";
                    o1 = ((api.android.util.AttributeSet) arg1).getAttributeValue(oA3, o1);
                    if (o1 == null) { block = 13; continue; }
                case 11:
                    o1 = "chipIconVisible";
                    o1 = ((api.android.util.AttributeSet) arg1).getAttributeValue(oA3, o1);
                    if (o1 != null) { block = 13; continue; }
                case 12:
                    i1 = api.com.google.android.material.R$styleable.Chip_chipIconEnabled;
                    i1 = ((api.android.content.res.TypedArray) oA2).getBoolean(i1, i6);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setChipIconVisible$2(i1);
                case 13:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
                    i2 = api.com.google.android.material.R$styleable.Chip_chipIcon;
                    o1 = api.com.google.android.material.resources.MaterialResources.getDrawable(o1, oA2, i2);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setChipIcon(o1);
                    i1 = api.com.google.android.material.R$styleable.Chip_chipIconTint;
                    i1 = ((api.android.content.res.TypedArray) oA2).hasValue(i1);
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
                    i2 = api.com.google.android.material.R$styleable.Chip_chipIconTint;
                    o1 = api.com.google.android.material.resources.MaterialResources.getColorStateList(o1, oA2, i2);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setChipIconTint(o1);
                case 15:
                    i1 = api.com.google.android.material.R$styleable.Chip_chipIconSize;
                    i2 = -1082130432;
                    i1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) oA2).getDimension(i1, Float.intBitsToFloat(i2)));
                    ((api.com.google.android.material.chip.ChipDrawable) self).setChipIconSize(Float.intBitsToFloat(i1));
                    i1 = api.com.google.android.material.R$styleable.Chip_closeIconVisible;
                    i1 = ((api.android.content.res.TypedArray) oA2).getBoolean(i1, i6);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setCloseIconVisible(i1);
                    if (arg1 == null) { block = 19; continue; }
                case 16:
                    o1 = "closeIconEnabled";
                    o1 = ((api.android.util.AttributeSet) arg1).getAttributeValue(oA3, o1);
                    if (o1 == null) { block = 19; continue; }
                case 17:
                    o1 = "closeIconVisible";
                    o1 = ((api.android.util.AttributeSet) arg1).getAttributeValue(oA3, o1);
                    if (o1 != null) { block = 19; continue; }
                case 18:
                    i1 = api.com.google.android.material.R$styleable.Chip_closeIconEnabled;
                    i1 = ((api.android.content.res.TypedArray) oA2).getBoolean(i1, i6);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setCloseIconVisible(i1);
                case 19:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
                    i2 = api.com.google.android.material.R$styleable.Chip_closeIcon;
                    o1 = api.com.google.android.material.resources.MaterialResources.getDrawable(o1, oA2, i2);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setCloseIcon(o1);
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
                    i2 = api.com.google.android.material.R$styleable.Chip_closeIconTint;
                    o1 = api.com.google.android.material.resources.MaterialResources.getColorStateList(o1, oA2, i2);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setCloseIconTint(o1);
                    i1 = api.com.google.android.material.R$styleable.Chip_closeIconSize;
                    i1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) oA2).getDimension(i1, Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.chip.ChipDrawable) self).setCloseIconSize(Float.intBitsToFloat(i1));
                    i1 = api.com.google.android.material.R$styleable.Chip_android_checkable;
                    i1 = ((api.android.content.res.TypedArray) oA2).getBoolean(i1, i6);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setCheckable(i1);
                    i1 = api.com.google.android.material.R$styleable.Chip_checkedIconVisible;
                    i1 = ((api.android.content.res.TypedArray) oA2).getBoolean(i1, i6);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setCheckedIconVisible$2(i1);
                    if (arg1 == null) { block = 23; continue; }
                case 20:
                    o1 = "checkedIconEnabled";
                    o1 = ((api.android.util.AttributeSet) arg1).getAttributeValue(oA3, o1);
                    if (o1 == null) { block = 23; continue; }
                case 21:
                    o1 = "checkedIconVisible";
                    arg1 = ((api.android.util.AttributeSet) arg1).getAttributeValue(oA3, o1);
                    if (arg1 != null) { block = 23; continue; }
                case 22:
                    iA1 = api.com.google.android.material.R$styleable.Chip_checkedIconEnabled;
                    iA1 = ((api.android.content.res.TypedArray) oA2).getBoolean(iA1, i6);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setCheckedIconVisible$2(iA1);
                case 23:
                    arg1 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
                    arg3 = api.com.google.android.material.R$styleable.Chip_checkedIcon;
                    arg1 = api.com.google.android.material.resources.MaterialResources.getDrawable(arg1, oA2, arg3);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setCheckedIcon(arg1);
                    iA1 = api.com.google.android.material.R$styleable.Chip_checkedIconTint;
                    iA1 = ((api.android.content.res.TypedArray) oA2).hasValue(iA1);
                    if (iA1 == 0) { block = 25; continue; }
                case 24:
                    arg1 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
                    arg3 = api.com.google.android.material.R$styleable.Chip_checkedIconTint;
                    arg1 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, oA2, arg3);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setCheckedIconTint(arg1);
                case 25:
                    arg1 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
                    arg3 = api.com.google.android.material.R$styleable.Chip_showMotionSpec;
                    arg1 = api.com.google.android.material.animation.MotionSpec.createFromAttribute(arg1, oA2, arg3);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setShowMotionSpec(arg1);
                    arg1 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
                    arg3 = api.com.google.android.material.R$styleable.Chip_hideMotionSpec;
                    arg1 = api.com.google.android.material.animation.MotionSpec.createFromAttribute(arg1, oA2, arg3);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setHideMotionSpec(arg1);
                    iA1 = api.com.google.android.material.R$styleable.Chip_chipStartPadding;
                    iA1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) oA2).getDimension(iA1, Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.chip.ChipDrawable) self).setChipStartPadding(Float.intBitsToFloat(iA1));
                    iA1 = api.com.google.android.material.R$styleable.Chip_iconStartPadding;
                    iA1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) oA2).getDimension(iA1, Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.chip.ChipDrawable) self).setIconStartPadding(Float.intBitsToFloat(iA1));
                    iA1 = api.com.google.android.material.R$styleable.Chip_iconEndPadding;
                    iA1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) oA2).getDimension(iA1, Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.chip.ChipDrawable) self).setIconEndPadding(Float.intBitsToFloat(iA1));
                    iA1 = api.com.google.android.material.R$styleable.Chip_textStartPadding;
                    iA1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) oA2).getDimension(iA1, Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.chip.ChipDrawable) self).setTextStartPadding(Float.intBitsToFloat(iA1));
                    iA1 = api.com.google.android.material.R$styleable.Chip_textEndPadding;
                    iA1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) oA2).getDimension(iA1, Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.chip.ChipDrawable) self).setTextEndPadding(Float.intBitsToFloat(iA1));
                    iA1 = api.com.google.android.material.R$styleable.Chip_closeIconStartPadding;
                    iA1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) oA2).getDimension(iA1, Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.chip.ChipDrawable) self).setCloseIconStartPadding(Float.intBitsToFloat(iA1));
                    iA1 = api.com.google.android.material.R$styleable.Chip_closeIconEndPadding;
                    iA1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) oA2).getDimension(iA1, Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.chip.ChipDrawable) self).setCloseIconEndPadding(Float.intBitsToFloat(iA1));
                    iA1 = api.com.google.android.material.R$styleable.Chip_chipEndPadding;
                    iA1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) oA2).getDimension(iA1, Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.chip.ChipDrawable) self).setChipEndPadding(Float.intBitsToFloat(iA1));
                    iA1 = api.com.google.android.material.R$styleable.Chip_android_maxWidth;
                    arg3 = 0x7fffffff;
                    iA1 = ((api.android.content.res.TypedArray) oA2).getDimensionPixelSize(iA1, arg3);
                    ((api.com.google.android.material.chip.ChipDrawable) self).setMaxWidth(iA1);
                    ((api.android.content.res.TypedArray) oA2).recycle();
                    return;
            }
        }
    }

    /** onStateChange([I[I)Z */
    public static int onStateChange(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).$parent$onStateChange(arg1);
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).chipSurfaceColor;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i3 = ((api.com.google.android.material.chip.ChipDrawable) self).currentChipSurfaceColor;
                    i1 = ((api.android.content.res.ColorStateList) o1).getColorForState(arg1, i3);
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    i1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).compositeElevationOverlayIfNeeded(i1);
                    i3 = ((api.com.google.android.material.chip.ChipDrawable) self).currentChipSurfaceColor;
                    i4 = 1;
                    if (i3 == i1) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.chip.ChipDrawable) self).currentChipSurfaceColor = i1;
                    i0 = i4;
                case 5:
                    o3 = ((api.com.google.android.material.chip.ChipDrawable) self).chipBackgroundColor;
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    i5 = ((api.com.google.android.material.chip.ChipDrawable) self).currentChipBackgroundColor;
                    i3 = ((api.android.content.res.ColorStateList) o3).getColorForState(arg1, i5);
                    block = 8; continue;
                case 7:
                    i3 = i2;
                case 8:
                    i3 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).compositeElevationOverlayIfNeeded(i3);
                    i5 = ((api.com.google.android.material.chip.ChipDrawable) self).currentChipBackgroundColor;
                    if (i5 == i3) { block = 10; continue; }
                case 9:
                    ((api.com.google.android.material.chip.ChipDrawable) self).currentChipBackgroundColor = i3;
                    i0 = i4;
                case 10:
                    i1 = api.com.google.android.material.color.MaterialColors.layer(i1, i3);
                    i3 = ((api.com.google.android.material.chip.ChipDrawable) self).currentCompositeSurfaceBackgroundColor;
                    if (i3 == i1) { block = 12; continue; }
                case 11:
                    i3 = i4;
                    block = 13; continue;
                case 12:
                    i3 = i2;
                case 13:
                    o5 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getFillColor();
                    if (o5 != null) { block = 15; continue; }
                case 14:
                    i5 = i4;
                    block = 16; continue;
                case 15:
                    i5 = i2;
                case 16:
                    i3 = i3 | i5;
                    if (i3 == 0) { block = 18; continue; }
                case 17:
                    ((api.com.google.android.material.chip.ChipDrawable) self).currentCompositeSurfaceBackgroundColor = i1;
                    o0 = api.android.content.res.ColorStateList.valueOf(i1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).setFillColor(o0);
                    i0 = i4;
                case 18:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).chipStrokeColor;
                    if (o1 == null) { block = 20; continue; }
                case 19:
                    i3 = ((api.com.google.android.material.chip.ChipDrawable) self).currentChipStrokeColor;
                    i1 = ((api.android.content.res.ColorStateList) o1).getColorForState(arg1, i3);
                    block = 21; continue;
                case 20:
                    i1 = i2;
                case 21:
                    i3 = ((api.com.google.android.material.chip.ChipDrawable) self).currentChipStrokeColor;
                    if (i3 == i1) { block = 23; continue; }
                case 22:
                    ((api.com.google.android.material.chip.ChipDrawable) self).currentChipStrokeColor = i1;
                    i0 = i4;
                case 23:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).compatRippleColor;
                    if (o1 == null) { block = 26; continue; }
                case 24:
                    i1 = api.com.google.android.material.ripple.RippleUtils.shouldDrawRippleCompat(arg1);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).compatRippleColor;
                    i3 = ((api.com.google.android.material.chip.ChipDrawable) self).currentCompatRippleColor;
                    i1 = ((api.android.content.res.ColorStateList) o1).getColorForState(arg1, i3);
                    block = 27; continue;
                case 26:
                    i1 = i2;
                case 27:
                    i3 = ((api.com.google.android.material.chip.ChipDrawable) self).currentCompatRippleColor;
                    if (i3 == i1) { block = 30; continue; }
                case 28:
                    ((api.com.google.android.material.chip.ChipDrawable) self).currentCompatRippleColor = i1;
                    i1 = ((api.com.google.android.material.chip.ChipDrawable) self).useCompatRipple;
                    if (i1 == 0) { block = 30; continue; }
                case 29:
                    i0 = i4;
                case 30:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).textDrawableHelper;
                    o1 = ((api.com.google.android.material.internal.TextDrawableHelper) o1).getTextAppearance();
                    if (o1 == null) { block = 33; continue; }
                case 31:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).textDrawableHelper;
                    o1 = ((api.com.google.android.material.internal.TextDrawableHelper) o1).getTextAppearance();
                    o1 = ((api.com.google.android.material.resources.TextAppearance) o1).getTextColor();
                    if (o1 == null) { block = 33; continue; }
                case 32:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).textDrawableHelper;
                    o1 = ((api.com.google.android.material.internal.TextDrawableHelper) o1).getTextAppearance();
                    o1 = ((api.com.google.android.material.resources.TextAppearance) o1).getTextColor();
                    i3 = ((api.com.google.android.material.chip.ChipDrawable) self).currentTextColor;
                    i1 = ((api.android.content.res.ColorStateList) o1).getColorForState(arg1, i3);
                    block = 34; continue;
                case 33:
                    i1 = i2;
                case 34:
                    i3 = ((api.com.google.android.material.chip.ChipDrawable) self).currentTextColor;
                    if (i3 == i1) { block = 36; continue; }
                case 35:
                    ((api.com.google.android.material.chip.ChipDrawable) self).currentTextColor = i1;
                    i0 = i4;
                case 36:
                    o1 = ((api.android.graphics.drawable.Drawable) self).getState();
                    i3 = 0x10100a0;
                    i1 = api.com.google.android.material.chip.ChipDrawable.hasState(o1, i3);
                    if (i1 == 0) { block = 39; continue; }
                case 37:
                    i1 = ((api.com.google.android.material.chip.ChipDrawable) self).checkable;
                    if (i1 == 0) { block = 39; continue; }
                case 38:
                    i1 = i4;
                    block = 40; continue;
                case 39:
                    i1 = i2;
                case 40:
                    i3 = ((api.com.google.android.material.chip.ChipDrawable) self).currentChecked;
                    if (i3 == i1) { block = 45; continue; }
                case 41:
                    o3 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
                    if (o3 == null) { block = 45; continue; }
                case 42:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconWidth());
                    ((api.com.google.android.material.chip.ChipDrawable) self).currentChecked = i1;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconWidth());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 44; continue; }
                case 43:
                    i0 = i4;
                    i1 = i0;
                    block = 46; continue;
                case 44:
                    i1 = i2;
                    i0 = i4;
                    block = 46; continue;
                case 45:
                    i1 = i2;
                case 46:
                    o3 = ((api.com.google.android.material.chip.ChipDrawable) self).tint;
                    if (o3 == null) { block = 48; continue; }
                case 47:
                    i5 = ((api.com.google.android.material.chip.ChipDrawable) self).currentTint;
                    i3 = ((api.android.content.res.ColorStateList) o3).getColorForState(arg1, i5);
                    block = 49; continue;
                case 48:
                    i3 = i2;
                case 49:
                    i5 = ((api.com.google.android.material.chip.ChipDrawable) self).currentTint;
                    if (i5 == i3) { block = 51; continue; }
                case 50:
                    ((api.com.google.android.material.chip.ChipDrawable) self).currentTint = i3;
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).tint;
                    o3 = ((api.com.google.android.material.chip.ChipDrawable) self).tintMode;
                    o0 = api.com.google.android.material.drawable.DrawableUtils.updateTintFilter(self, o0, o3);
                    ((api.com.google.android.material.chip.ChipDrawable) self).tintFilter = o0;
                    block = 52; continue;
                case 51:
                    i4 = i0;
                case 52:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIcon;
                    i0 = api.com.google.android.material.chip.ChipDrawable.isStateful(o0);
                    if (i0 == 0) { block = 54; continue; }
                case 53:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIcon;
                    i0 = ((api.android.graphics.drawable.Drawable) o0).setState(arg1);
                    i4 = i4 | i0;
                case 54:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
                    i0 = api.com.google.android.material.chip.ChipDrawable.isStateful(o0);
                    if (i0 == 0) { block = 56; continue; }
                case 55:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
                    i0 = ((api.android.graphics.drawable.Drawable) o0).setState(arg1);
                    i4 = i4 | i0;
                case 56:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIcon;
                    i0 = api.com.google.android.material.chip.ChipDrawable.isStateful(o0);
                    if (i0 == 0) { block = 58; continue; }
                case 57:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i3 = java.lang.reflect.Array.getLength(arg2);
                    i0 = i0 + i3;
                    o0 = new int[i0];
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    api.java.lang.System.arraycopy(arg1, i2, o0, i2, i3);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    i3 = java.lang.reflect.Array.getLength(arg2);
                    api.java.lang.System.arraycopy(arg2, i2, o0, iA1, i3);
                    arg1 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIcon;
                    iA1 = ((api.android.graphics.drawable.Drawable) arg1).setState(o0);
                    i4 = i4 | iA1;
                case 58:
                    iA1 = api.com.google.android.material.ripple.RippleUtils.USE_FRAMEWORK_RIPPLE;
                    if (iA1 == 0) { block = 61; continue; }
                case 59:
                    arg1 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIconRipple;
                    iA1 = api.com.google.android.material.chip.ChipDrawable.isStateful(arg1);
                    if (iA1 == 0) { block = 61; continue; }
                case 60:
                    arg1 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIconRipple;
                    iA1 = ((api.android.graphics.drawable.Drawable) arg1).setState(arg2);
                    i4 = i4 | iA1;
                case 61:
                    if (i4 == 0) { block = 63; continue; }
                case 62:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                case 63:
                    if (i1 == 0) { block = 65; continue; }
                case 64:
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 65:
                    return i4;
            }
        }
    }

    /** setChipSurfaceColor(Landroid/content/res/ColorStateList;)V */
    public static void setChipSurfaceColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipSurfaceColor;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).chipSurfaceColor = arg1;
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getState();
                    ((api.com.google.android.material.chip.ChipDrawable) self).onStateChange(arg1);
                case 2:
                    return;
            }
        }
    }

    /** showsCheckedIcon()Z */
    public static int showsCheckedIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIconVisible;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).currentChecked;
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

    /** showsChipIcon()Z */
    public static int showsChipIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIconVisible;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIcon;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** showsCloseIcon()Z */
    public static int showsCloseIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIconVisible;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIcon;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** unapplyChildDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void unapplyChildDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(o0);
                case 2:
                    return;
            }
        }
    }

    /** updateCompatRippleColor()V */
    public static void updateCompatRippleColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).useCompatRipple;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rippleColor;
                    o0 = api.com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.com.google.android.material.chip.ChipDrawable) self).compatRippleColor = o0;
                    return;
            }
        }
    }

    /** updateFrameworkCloseIconRipple()V */
    public static void updateFrameworkCloseIconRipple(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.android.graphics.drawable.RippleDrawable.$allocate();
        o1 = ((api.com.google.android.material.chip.ChipDrawable) self).getRippleColor();
        o1 = api.com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(o1);
        o2 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIcon;
        o3 = api.com.google.android.material.chip.ChipDrawable.closeIconRippleMask;
        ((api.android.graphics.drawable.RippleDrawable) o0).$init(o1, o2, o3);
        ((api.com.google.android.material.chip.ChipDrawable) self).closeIconRipple = o0;
        return;
    }

    /** calculateChipIconWidth()F */
    public static float calculateChipIconWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsChipIcon();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCheckedIcon();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
                case 4:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).iconStartPadding);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).getCurrentChipIconWidth());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).iconEndPadding);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** calculateCloseIconWidth()F */
    public static float calculateCloseIconWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCloseIcon();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).closeIconStartPadding);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).closeIconSize);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).closeIconEndPadding);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    return Float.intBitsToFloat(i0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** calculateTextOriginAndAlignment(Landroid/graphics/Rect;Landroid/graphics/PointF;)Landroid/graphics/Paint$Align; */
    public static Object calculateTextOriginAndAlignment(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.android.graphics.PointF) arg2).set(Float.intBitsToFloat(i0), Float.intBitsToFloat(i0));
                    o0 = api.android.graphics.Paint$Align.LEFT;
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).text;
                    if (o1 == null) { block = 5; continue; }
                case 1:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipStartPadding);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconWidth());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).textStartPadding);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i2 = api.androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(self);
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    i2 = ((api.android.graphics.Rect) arg1).left;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i1));
                    ((api.android.graphics.PointF) arg2).x = Float.intBitsToFloat(i2);
                    block = 4; continue;
                case 3:
                    i0 = ((api.android.graphics.Rect) arg1).right;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    ((api.android.graphics.PointF) arg2).x = Float.intBitsToFloat(i0);
                    o0 = api.android.graphics.Paint$Align.RIGHT;
                case 4:
                    iA1 = ((api.android.graphics.Rect) arg1).centerY();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateTextCenterFromBaseline());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i1));
                    ((api.android.graphics.PointF) arg2).y = Float.intBitsToFloat(iA1);
                case 5:
                    return o0;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i1 = ((api.android.graphics.Rect) o0).isEmpty();
                    if (i1 != 0) { block = 12; continue; }
                case 1:
                    i1 = ((api.com.google.android.material.chip.ChipDrawable) self).getAlpha();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    i7 = ((api.com.google.android.material.chip.ChipDrawable) self).alpha;
                    i1 = 255;
                    if (i7 >= i1) { block = 5; continue; }
                case 4:
                    i2 = ((api.android.graphics.Rect) o0).left;
                    i3 = Float.floatToRawIntBits((float) i2);
                    i2 = ((api.android.graphics.Rect) o0).top;
                    i4 = Float.floatToRawIntBits((float) i2);
                    i2 = ((api.android.graphics.Rect) o0).right;
                    i5 = Float.floatToRawIntBits((float) i2);
                    i2 = ((api.android.graphics.Rect) o0).bottom;
                    i6 = Float.floatToRawIntBits((float) i2);
                    o2 = arg1;
                    i2 = api.com.google.android.material.canvas.CanvasCompat.saveLayerAlpha(o2, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7);
                    block = 6; continue;
                case 5:
                    i2 = 0;
                    o2 = null;
                case 6:
                    ((api.com.google.android.material.chip.ChipDrawable) self).drawChipSurface(arg1, o0);
                    ((api.com.google.android.material.chip.ChipDrawable) self).drawChipBackground(arg1, o0);
                    i3 = ((api.com.google.android.material.chip.ChipDrawable) self).isShapeThemingEnabled;
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).$parent$draw(arg1);
                case 8:
                    ((api.com.google.android.material.chip.ChipDrawable) self).drawChipStroke(arg1, o0);
                    ((api.com.google.android.material.chip.ChipDrawable) self).drawCompatRipple(arg1, o0);
                    ((api.com.google.android.material.chip.ChipDrawable) self).drawChipIcon(arg1, o0);
                    ((api.com.google.android.material.chip.ChipDrawable) self).drawCheckedIcon(arg1, o0);
                    i3 = ((api.com.google.android.material.chip.ChipDrawable) self).shouldDrawText;
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    ((api.com.google.android.material.chip.ChipDrawable) self).drawText(arg1, o0);
                case 10:
                    ((api.com.google.android.material.chip.ChipDrawable) self).drawCloseIcon(arg1, o0);
                    ((api.com.google.android.material.chip.ChipDrawable) self).drawDebug(arg1, o0);
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).alpha;
                    if (i0 >= i1) { block = 12; continue; }
                case 11:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i2);
                case 12:
                    return;
            }
        }
    }

    /** getAlpha()I */
    public static int getAlpha(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.chip.ChipDrawable) self).alpha;
        return i0;
    }

    /** getCheckedIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getCheckedIcon(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
        return o0;
    }

    /** getCheckedIconTint()Landroid/content/res/ColorStateList; */
    public static Object getCheckedIconTint(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIconTint;
        return o0;
    }

    /** getChipBackgroundColor()Landroid/content/res/ColorStateList; */
    public static Object getChipBackgroundColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipBackgroundColor;
        return o0;
    }

    /** getChipCornerRadius()F */
    public static float getChipCornerRadius(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).isShapeThemingEnabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) self).getTopLeftCornerResolvedSize());
                    block = 3; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipCornerRadius);
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getChipEndPadding()F */
    public static float getChipEndPadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipEndPadding);
        return Float.intBitsToFloat(i0);
    }

    /** getChipIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getChipIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIcon;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.graphics.drawable.DrawableCompat.unwrap(o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getChipIconSize()F */
    public static float getChipIconSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipIconSize);
        return Float.intBitsToFloat(i0);
    }

    /** getChipIconTint()Landroid/content/res/ColorStateList; */
    public static Object getChipIconTint(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIconTint;
        return o0;
    }

    /** getChipMinHeight()F */
    public static float getChipMinHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipMinHeight);
        return Float.intBitsToFloat(i0);
    }

    /** getChipStartPadding()F */
    public static float getChipStartPadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipStartPadding);
        return Float.intBitsToFloat(i0);
    }

    /** getChipStrokeColor()Landroid/content/res/ColorStateList; */
    public static Object getChipStrokeColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipStrokeColor;
        return o0;
    }

    /** getChipStrokeWidth()F */
    public static float getChipStrokeWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipStrokeWidth);
        return Float.intBitsToFloat(i0);
    }

    /** getChipTouchBounds(Landroid/graphics/RectF;)V */
    public static void getChipTouchBounds(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.graphics.drawable.Drawable) self).getBounds();
        ((api.com.google.android.material.chip.ChipDrawable) self).calculateChipTouchBounds(o0, arg1);
        return;
    }

    /** getCloseIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getCloseIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIcon;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.graphics.drawable.DrawableCompat.unwrap(o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getCloseIconContentDescription()Ljava/lang/CharSequence; */
    public static Object getCloseIconContentDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIconContentDescription;
        return o0;
    }

    /** getCloseIconEndPadding()F */
    public static float getCloseIconEndPadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).closeIconEndPadding);
        return Float.intBitsToFloat(i0);
    }

    /** getCloseIconSize()F */
    public static float getCloseIconSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).closeIconSize);
        return Float.intBitsToFloat(i0);
    }

    /** getCloseIconStartPadding()F */
    public static float getCloseIconStartPadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).closeIconStartPadding);
        return Float.intBitsToFloat(i0);
    }

    /** getCloseIconState()[I */
    public static Object getCloseIconState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIconStateSet;
        return o0;
    }

    /** getCloseIconTint()Landroid/content/res/ColorStateList; */
    public static Object getCloseIconTint(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIconTint;
        return o0;
    }

    /** getCloseIconTouchBounds(Landroid/graphics/RectF;)V */
    public static void getCloseIconTouchBounds(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.graphics.drawable.Drawable) self).getBounds();
        ((api.com.google.android.material.chip.ChipDrawable) self).calculateCloseIconTouchBounds(o0, arg1);
        return;
    }

    /** getColorFilter()Landroid/graphics/ColorFilter; */
    public static Object getColorFilter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).colorFilter;
        return o0;
    }

    /** getEllipsize()Landroid/text/TextUtils$TruncateAt; */
    public static Object getEllipsize(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).truncateAt;
        return o0;
    }

    /** getHideMotionSpec()Lcom/google/android/material/animation/MotionSpec; */
    public static Object getHideMotionSpec(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).hideMotionSpec;
        return o0;
    }

    /** getIconEndPadding()F */
    public static float getIconEndPadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).iconEndPadding);
        return Float.intBitsToFloat(i0);
    }

    /** getIconStartPadding()F */
    public static float getIconStartPadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).iconStartPadding);
        return Float.intBitsToFloat(i0);
    }

    /** getIntrinsicHeight()I */
    public static int getIntrinsicHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipMinHeight);
        i0 = (int) Float.intBitsToFloat(i0);
        return i0;
    }

    /** getIntrinsicWidth()I */
    public static int getIntrinsicWidth(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipStartPadding);
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconWidth());
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).textStartPadding);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        o1 = ((api.com.google.android.material.chip.ChipDrawable) self).textDrawableHelper;
        o2 = ((api.com.google.android.material.chip.ChipDrawable) self).getText();
        o2 = ((api.java.lang.CharSequence) o2).$toString();
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.TextDrawableHelper) o1).getTextWidth(o2));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).textEndPadding);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateCloseIconWidth());
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipEndPadding);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        i0 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
        i1 = ((api.com.google.android.material.chip.ChipDrawable) self).maxWidth;
        i0 = api.java.lang.Math.min(i0, i1);
        return i0;
    }

    /** getMaxWidth()I */
    public static int getMaxWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.chip.ChipDrawable) self).maxWidth;
        return i0;
    }

    /** getOpacity()I */
    public static int getOpacity(Object self) throws Throwable {
        int i0 = 0;
        i0 = -3;
        return i0;
    }

    /** getOutline(Landroid/graphics/Outline;)V */
    public static void getOutline(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).isShapeThemingEnabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).$parent$getOutline(arg1);
                    return;
                case 2:
                    o0 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i1 = ((api.android.graphics.Rect) o0).isEmpty();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipCornerRadius);
                    ((api.android.graphics.Outline) arg1).setRoundRect(o0, Float.intBitsToFloat(i1));
                    block = 5; continue;
                case 4:
                    i5 = ((api.com.google.android.material.chip.ChipDrawable) self).getIntrinsicWidth();
                    i6 = ((api.com.google.android.material.chip.ChipDrawable) self).getIntrinsicHeight();
                    i7 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipCornerRadius);
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = arg1;
                    ((api.android.graphics.Outline) o2).setRoundRect(i3, i4, i5, i6, Float.intBitsToFloat(i7));
                case 5:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).getAlpha();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = 0x437f0000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    ((api.android.graphics.Outline) arg1).setAlpha(Float.intBitsToFloat(i0));
                    return;
            }
        }
    }

    /** getRippleColor()Landroid/content/res/ColorStateList; */
    public static Object getRippleColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rippleColor;
        return o0;
    }

    /** getShowMotionSpec()Lcom/google/android/material/animation/MotionSpec; */
    public static Object getShowMotionSpec(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).showMotionSpec;
        return o0;
    }

    /** getText()Ljava/lang/CharSequence; */
    public static Object getText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).text;
        return o0;
    }

    /** getTextAppearance()Lcom/google/android/material/resources/TextAppearance; */
    public static Object getTextAppearance(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).textDrawableHelper;
        o0 = ((api.com.google.android.material.internal.TextDrawableHelper) o0).getTextAppearance();
        return o0;
    }

    /** getTextEndPadding()F */
    public static float getTextEndPadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).textEndPadding);
        return Float.intBitsToFloat(i0);
    }

    /** getTextStartPadding()F */
    public static float getTextStartPadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).textStartPadding);
        return Float.intBitsToFloat(i0);
    }

    /** getUseCompatRipple()Z */
    public static int getUseCompatRipple(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.chip.ChipDrawable) self).useCompatRipple;
        return i0;
    }

    /** invalidateDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void invalidateDrawable(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable$Callback) arg1).invalidateDrawable(self);
                case 2:
                    return;
            }
        }
    }

    /** isCheckable()Z */
    public static int isCheckable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.chip.ChipDrawable) self).checkable;
        return i0;
    }

    /** isCheckedIconEnabled()Z */
    public static int isCheckedIconEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.chip.ChipDrawable) self).isCheckedIconVisible();
        return i0;
    }

    /** isCheckedIconVisible()Z */
    public static int isCheckedIconVisible(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIconVisible;
        return i0;
    }

    /** isChipIconEnabled()Z */
    public static int isChipIconEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.chip.ChipDrawable) self).isChipIconVisible();
        return i0;
    }

    /** isChipIconVisible()Z */
    public static int isChipIconVisible(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIconVisible;
        return i0;
    }

    /** isCloseIconEnabled()Z */
    public static int isCloseIconEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.chip.ChipDrawable) self).isCloseIconVisible();
        return i0;
    }

    /** isCloseIconStateful()Z */
    public static int isCloseIconStateful(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIcon;
        i0 = api.com.google.android.material.chip.ChipDrawable.isStateful(o0);
        return i0;
    }

    /** isCloseIconVisible()Z */
    public static int isCloseIconVisible(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIconVisible;
        return i0;
    }

    /** isShapeThemingEnabled()Z */
    public static int isShapeThemingEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.chip.ChipDrawable) self).isShapeThemingEnabled;
        return i0;
    }

    /** isStateful()Z */
    public static int isStateful$4(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipSurfaceColor;
                    i0 = api.com.google.android.material.chip.ChipDrawable.isStateful$2(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipBackgroundColor;
                    i0 = api.com.google.android.material.chip.ChipDrawable.isStateful$2(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipStrokeColor;
                    i0 = api.com.google.android.material.chip.ChipDrawable.isStateful$2(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 3:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).useCompatRipple;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).compatRippleColor;
                    i0 = api.com.google.android.material.chip.ChipDrawable.isStateful$2(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 5:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).textDrawableHelper;
                    o0 = ((api.com.google.android.material.internal.TextDrawableHelper) o0).getTextAppearance();
                    i0 = api.com.google.android.material.chip.ChipDrawable.isStateful$3(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 6:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).canShowCheckedIcon();
                    if (i0 != 0) { block = 12; continue; }
                case 7:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIcon;
                    i0 = api.com.google.android.material.chip.ChipDrawable.isStateful(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 8:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
                    i0 = api.com.google.android.material.chip.ChipDrawable.isStateful(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 9:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).tint;
                    i0 = api.com.google.android.material.chip.ChipDrawable.isStateful$2(o0);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i0 = 0;
                    o0 = null;
                    block = 13; continue;
                case 12:
                    i0 = 1;
                case 13:
                    return i0;
            }
        }
    }

    /** onLayoutDirectionChanged(I)Z */
    public static int onLayoutDirectionChanged(Object self, int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.drawable.Drawable) self).$parent$onLayoutDirectionChanged(arg1);
                    i1 = ((api.com.google.android.material.chip.ChipDrawable) self).showsChipIcon();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIcon;
                    i1 = api.androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection(o1, arg1);
                    i0 = i0 | i1;
                case 2:
                    i1 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCheckedIcon();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
                    i1 = api.androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection(o1, arg1);
                    i0 = i0 | i1;
                case 4:
                    i1 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCloseIcon();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIcon;
                    arg1 = api.androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection(o1, arg1);
                    i0 = i0 | arg1;
                case 6:
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                case 8:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** onLevelChange(I)Z */
    public static int onLevelChange(Object self, int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.drawable.Drawable) self).$parent$onLevelChange(arg1);
                    i1 = ((api.com.google.android.material.chip.ChipDrawable) self).showsChipIcon();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIcon;
                    i1 = ((api.android.graphics.drawable.Drawable) o1).setLevel(arg1);
                    i0 = i0 | i1;
                case 2:
                    i1 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCheckedIcon();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
                    i1 = ((api.android.graphics.drawable.Drawable) o1).setLevel(arg1);
                    i0 = i0 | i1;
                case 4:
                    i1 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCloseIcon();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIcon;
                    arg1 = ((api.android.graphics.drawable.Drawable) o1).setLevel(arg1);
                    i0 = i0 | arg1;
                case 6:
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                case 8:
                    return i0;
            }
        }
    }

    /** onSizeChange()V */
    public static void onSizeChange(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).delegate;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.chip.ChipDrawable$Delegate.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable$Delegate) o0).onChipDrawableSizeChange();
                case 2:
                    return;
            }
        }
    }

    /** onStateChange([I)Z */
    public static int onStateChange$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).isShapeThemingEnabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).$parent$onStateChange(arg1);
                case 2:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).getCloseIconState();
                    iA1 = ((api.com.google.android.material.chip.ChipDrawable) self).onStateChange(arg1, o0);
                    return iA1;
            }
        }
    }

    /** onTextSizeChange()V */
    public static void onTextSizeChange(Object self) throws Throwable {
        ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
        ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
        return;
    }

    /** scheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V */
    public static void scheduleDrawable(Object self, Object arg1, Object arg2, long arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable$Callback) arg1).scheduleDrawable(self, arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** setAlpha(I)V */
    public static void setAlpha(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).alpha;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).alpha = arg1;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setCheckable(Z)V */
    public static void setCheckable(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).checkable;
                    if (i0 == arg1) { block = 6; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).checkable = arg1;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconWidth());
                    if (arg1 != 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.com.google.android.material.chip.ChipDrawable) self).currentChecked;
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.google.android.material.chip.ChipDrawable) self).currentChecked = arg1;
                case 4:
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconWidth());
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    arg1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(arg1));
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 6:
                    return;
            }
        }
    }

    /** setCheckableResource(I)V */
    public static void setCheckableResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getBoolean(arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).setCheckable(arg1);
        return;
    }

    /** setCheckedIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setCheckedIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
                    if (o0 == arg1) { block = 3; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconWidth());
                    ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon = arg1;
                    iA1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconWidth());
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
                    ((api.com.google.android.material.chip.ChipDrawable) self).unapplyChildDrawable(o1);
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
                    ((api.com.google.android.material.chip.ChipDrawable) self).applyChildDrawable(o1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1));
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 3:
                    return;
            }
        }
    }

    /** setCheckedIconEnabled(Z)V */
    public static void setCheckedIconEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.chip.ChipDrawable) self).setCheckedIconVisible$2(arg1);
        return;
    }

    /** setCheckedIconEnabledResource(I)V */
    public static void setCheckedIconEnabledResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getBoolean(arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).setCheckedIconVisible$2(arg1);
        return;
    }

    /** setCheckedIconResource(I)V */
    public static void setCheckedIconResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).setCheckedIcon(oA1);
        return;
    }

    /** setCheckedIconTint(Landroid/content/res/ColorStateList;)V */
    public static void setCheckedIconTint(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIconTint;
                    if (o0 == arg1) { block = 4; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).checkedIconTint = arg1;
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).canShowCheckedIcon();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, arg1);
                case 3:
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getState();
                    ((api.com.google.android.material.chip.ChipDrawable) self).onStateChange(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setCheckedIconTintResource(I)V */
    public static void setCheckedIconTintResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(o0, arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).setCheckedIconTint(oA1);
        return;
    }

    /** setCheckedIconVisible(I)V */
    public static void setCheckedIconVisible(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getBoolean(arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).setCheckedIconVisible$2(arg1);
        return;
    }

    /** setCheckedIconVisible(Z)V */
    public static void setCheckedIconVisible$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIconVisible;
                    if (i0 == arg1) { block = 6; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCheckedIcon();
                    ((api.com.google.android.material.chip.ChipDrawable) self).checkedIconVisible = arg1;
                    arg1 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCheckedIcon();
                    if (i0 == arg1) { block = 6; continue; }
                case 2:
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
                    ((api.com.google.android.material.chip.ChipDrawable) self).applyChildDrawable(oA1);
                    block = 5; continue;
                case 4:
                    oA1 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
                    ((api.com.google.android.material.chip.ChipDrawable) self).unapplyChildDrawable(oA1);
                case 5:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 6:
                    return;
            }
        }
    }

    /** setChipBackgroundColor(Landroid/content/res/ColorStateList;)V */
    public static void setChipBackgroundColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipBackgroundColor;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).chipBackgroundColor = arg1;
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getState();
                    ((api.com.google.android.material.chip.ChipDrawable) self).onStateChange(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChipBackgroundColorResource(I)V */
    public static void setChipBackgroundColorResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(o0, arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).setChipBackgroundColor(oA1);
        return;
    }

    /** setChipCornerRadius(F)V */
    public static void setChipCornerRadius(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipCornerRadius);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).chipCornerRadius = Float.intBitsToFloat(bits1);
                    o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) self).getShapeAppearanceModel();
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).withCornerSize(Float.intBitsToFloat(bits1));
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).setShapeAppearanceModel(oA1);
                case 2:
                    return;
            }
        }
    }

    /** setChipCornerRadiusResource(I)V */
    public static void setChipCornerRadiusResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
        ((api.com.google.android.material.chip.ChipDrawable) self).setChipCornerRadius(Float.intBitsToFloat(arg1));
        return;
    }

    /** setChipEndPadding(F)V */
    public static void setChipEndPadding(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipEndPadding);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).chipEndPadding = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 2:
                    return;
            }
        }
    }

    /** setChipEndPaddingResource(I)V */
    public static void setChipEndPaddingResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
        ((api.com.google.android.material.chip.ChipDrawable) self).setChipEndPadding(Float.intBitsToFloat(arg1));
        return;
    }

    /** setChipIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setChipIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).getChipIcon();
                    if (o0 == arg1) { block = 8; continue; }
                case 1:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconWidth());
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(arg1);
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    ((api.com.google.android.material.chip.ChipDrawable) self).chipIcon = arg1;
                    iA1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconWidth());
                    ((api.com.google.android.material.chip.ChipDrawable) self).unapplyChildDrawable(o0);
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsChipIcon();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIcon;
                    ((api.com.google.android.material.chip.ChipDrawable) self).applyChildDrawable(o0);
                case 6:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA1));
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 8:
                    return;
            }
        }
    }

    /** setChipIconEnabled(Z)V */
    public static void setChipIconEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.chip.ChipDrawable) self).setChipIconVisible$2(arg1);
        return;
    }

    /** setChipIconEnabledResource(I)V */
    public static void setChipIconEnabledResource(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.chip.ChipDrawable) self).setChipIconVisible(arg1);
        return;
    }

    /** setChipIconResource(I)V */
    public static void setChipIconResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).setChipIcon(oA1);
        return;
    }

    /** setChipIconSize(F)V */
    public static void setChipIconSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipIconSize);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconWidth());
                    ((api.com.google.android.material.chip.ChipDrawable) self).chipIconSize = Float.intBitsToFloat(bits1);
                    bits1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconWidth());
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (bits1 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 3:
                    return;
            }
        }
    }

    /** setChipIconSizeResource(I)V */
    public static void setChipIconSizeResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
        ((api.com.google.android.material.chip.ChipDrawable) self).setChipIconSize(Float.intBitsToFloat(arg1));
        return;
    }

    /** setChipIconTint(Landroid/content/res/ColorStateList;)V */
    public static void setChipIconTint(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.com.google.android.material.chip.ChipDrawable) self).hasChipIconTint = i0;
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIconTint;
                    if (o0 == arg1) { block = 4; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).chipIconTint = arg1;
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsChipIcon();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIcon;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, arg1);
                case 3:
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getState();
                    ((api.com.google.android.material.chip.ChipDrawable) self).onStateChange(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setChipIconTintResource(I)V */
    public static void setChipIconTintResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(o0, arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).setChipIconTint(oA1);
        return;
    }

    /** setChipIconVisible(I)V */
    public static void setChipIconVisible(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getBoolean(arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).setChipIconVisible$2(arg1);
        return;
    }

    /** setChipIconVisible(Z)V */
    public static void setChipIconVisible$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIconVisible;
                    if (i0 == arg1) { block = 6; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsChipIcon();
                    ((api.com.google.android.material.chip.ChipDrawable) self).chipIconVisible = arg1;
                    arg1 = ((api.com.google.android.material.chip.ChipDrawable) self).showsChipIcon();
                    if (i0 == arg1) { block = 6; continue; }
                case 2:
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIcon;
                    ((api.com.google.android.material.chip.ChipDrawable) self).applyChildDrawable(oA1);
                    block = 5; continue;
                case 4:
                    oA1 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIcon;
                    ((api.com.google.android.material.chip.ChipDrawable) self).unapplyChildDrawable(oA1);
                case 5:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 6:
                    return;
            }
        }
    }

    /** setChipMinHeight(F)V */
    public static void setChipMinHeight(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipMinHeight);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).chipMinHeight = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 2:
                    return;
            }
        }
    }

    /** setChipMinHeightResource(I)V */
    public static void setChipMinHeightResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
        ((api.com.google.android.material.chip.ChipDrawable) self).setChipMinHeight(Float.intBitsToFloat(arg1));
        return;
    }

    /** setChipStartPadding(F)V */
    public static void setChipStartPadding(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipStartPadding);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).chipStartPadding = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 2:
                    return;
            }
        }
    }

    /** setChipStartPaddingResource(I)V */
    public static void setChipStartPaddingResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
        ((api.com.google.android.material.chip.ChipDrawable) self).setChipStartPadding(Float.intBitsToFloat(arg1));
        return;
    }

    /** setChipStrokeColor(Landroid/content/res/ColorStateList;)V */
    public static void setChipStrokeColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipStrokeColor;
                    if (o0 == arg1) { block = 4; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).chipStrokeColor = arg1;
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).isShapeThemingEnabled;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).setStrokeColor(arg1);
                case 3:
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getState();
                    ((api.com.google.android.material.chip.ChipDrawable) self).onStateChange(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setChipStrokeColorResource(I)V */
    public static void setChipStrokeColorResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(o0, arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).setChipStrokeColor(oA1);
        return;
    }

    /** setChipStrokeWidth(F)V */
    public static void setChipStrokeWidth(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).chipStrokeWidth);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).chipStrokeWidth = Float.intBitsToFloat(bits1);
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).chipPaint;
                    ((api.android.graphics.Paint) o0).setStrokeWidth(Float.intBitsToFloat(bits1));
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).isShapeThemingEnabled;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).$parent$setStrokeWidth(Float.intBitsToFloat(bits1));
                case 3:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                case 4:
                    return;
            }
        }
    }

    /** setChipStrokeWidthResource(I)V */
    public static void setChipStrokeWidthResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
        ((api.com.google.android.material.chip.ChipDrawable) self).setChipStrokeWidth(Float.intBitsToFloat(arg1));
        return;
    }

    /** setCloseIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setCloseIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).getCloseIcon();
                    if (o0 == arg1) { block = 10; continue; }
                case 1:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateCloseIconWidth());
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(arg1);
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    ((api.com.google.android.material.chip.ChipDrawable) self).closeIcon = arg1;
                    iA1 = api.com.google.android.material.ripple.RippleUtils.USE_FRAMEWORK_RIPPLE;
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.chip.ChipDrawable) self).updateFrameworkCloseIconRipple();
                case 6:
                    iA1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateCloseIconWidth());
                    ((api.com.google.android.material.chip.ChipDrawable) self).unapplyChildDrawable(o0);
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCloseIcon();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIcon;
                    ((api.com.google.android.material.chip.ChipDrawable) self).applyChildDrawable(o0);
                case 8:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA1));
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 10:
                    return;
            }
        }
    }

    /** setCloseIconContentDescription(Ljava/lang/CharSequence;)V */
    public static void setCloseIconContentDescription(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIconContentDescription;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.text.BidiFormatter.getInstance();
                    arg1 = ((api.androidx.core.text.BidiFormatter) o0).unicodeWrap(arg1);
                    ((api.com.google.android.material.chip.ChipDrawable) self).closeIconContentDescription = arg1;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setCloseIconEnabled(Z)V */
    public static void setCloseIconEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.chip.ChipDrawable) self).setCloseIconVisible(arg1);
        return;
    }

    /** setCloseIconEnabledResource(I)V */
    public static void setCloseIconEnabledResource(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.chip.ChipDrawable) self).setCloseIconVisible$2(arg1);
        return;
    }

    /** setCloseIconEndPadding(F)V */
    public static void setCloseIconEndPadding(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).closeIconEndPadding);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).closeIconEndPadding = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    bits1 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCloseIcon();
                    if (bits1 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 3:
                    return;
            }
        }
    }

    /** setCloseIconEndPaddingResource(I)V */
    public static void setCloseIconEndPaddingResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
        ((api.com.google.android.material.chip.ChipDrawable) self).setCloseIconEndPadding(Float.intBitsToFloat(arg1));
        return;
    }

    /** setCloseIconResource(I)V */
    public static void setCloseIconResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).setCloseIcon(oA1);
        return;
    }

    /** setCloseIconSize(F)V */
    public static void setCloseIconSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).closeIconSize);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).closeIconSize = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    bits1 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCloseIcon();
                    if (bits1 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 3:
                    return;
            }
        }
    }

    /** setCloseIconSizeResource(I)V */
    public static void setCloseIconSizeResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
        ((api.com.google.android.material.chip.ChipDrawable) self).setCloseIconSize(Float.intBitsToFloat(arg1));
        return;
    }

    /** setCloseIconStartPadding(F)V */
    public static void setCloseIconStartPadding(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).closeIconStartPadding);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).closeIconStartPadding = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    bits1 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCloseIcon();
                    if (bits1 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 3:
                    return;
            }
        }
    }

    /** setCloseIconStartPaddingResource(I)V */
    public static void setCloseIconStartPaddingResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
        ((api.com.google.android.material.chip.ChipDrawable) self).setCloseIconStartPadding(Float.intBitsToFloat(arg1));
        return;
    }

    /** setCloseIconState([I)Z */
    public static int setCloseIconState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIconStateSet;
                    i0 = api.java.util.Arrays.$equals$6(o0, arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).closeIconStateSet = arg1;
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCloseIcon();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.android.graphics.drawable.Drawable) self).getState();
                    iA1 = ((api.com.google.android.material.chip.ChipDrawable) self).onStateChange(o0, arg1);
                    return iA1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** setCloseIconTint(Landroid/content/res/ColorStateList;)V */
    public static void setCloseIconTint(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIconTint;
                    if (o0 == arg1) { block = 4; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).closeIconTint = arg1;
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCloseIcon();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIcon;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, arg1);
                case 3:
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getState();
                    ((api.com.google.android.material.chip.ChipDrawable) self).onStateChange(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setCloseIconTintResource(I)V */
    public static void setCloseIconTintResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(o0, arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).setCloseIconTint(oA1);
        return;
    }

    /** setCloseIconVisible(I)V */
    public static void setCloseIconVisible(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = ((api.android.content.res.Resources) o0).getBoolean(arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).setCloseIconVisible(arg1);
        return;
    }

    /** setCloseIconVisible(Z)V */
    public static void setCloseIconVisible$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIconVisible;
                    if (i0 == arg1) { block = 6; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCloseIcon();
                    ((api.com.google.android.material.chip.ChipDrawable) self).closeIconVisible = arg1;
                    arg1 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCloseIcon();
                    if (i0 == arg1) { block = 6; continue; }
                case 2:
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIcon;
                    ((api.com.google.android.material.chip.ChipDrawable) self).applyChildDrawable(oA1);
                    block = 5; continue;
                case 4:
                    oA1 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIcon;
                    ((api.com.google.android.material.chip.ChipDrawable) self).unapplyChildDrawable(oA1);
                case 5:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 6:
                    return;
            }
        }
    }

    /** setColorFilter(Landroid/graphics/ColorFilter;)V */
    public static void setColorFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).colorFilter;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).colorFilter = arg1;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setDelegate(Lcom/google/android/material/chip/ChipDrawable$Delegate;)V */
    public static void setDelegate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) o0).$init(arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).delegate = o0;
        return;
    }

    /** setEllipsize(Landroid/text/TextUtils$TruncateAt;)V */
    public static void setEllipsize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.chip.ChipDrawable) self).truncateAt = arg1;
        return;
    }

    /** setHideMotionSpec(Lcom/google/android/material/animation/MotionSpec;)V */
    public static void setHideMotionSpec(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.chip.ChipDrawable) self).hideMotionSpec = arg1;
        return;
    }

    /** setHideMotionSpecResource(I)V */
    public static void setHideMotionSpecResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        oA1 = api.com.google.android.material.animation.MotionSpec.createFromResource(o0, arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).setHideMotionSpec(oA1);
        return;
    }

    /** setIconEndPadding(F)V */
    public static void setIconEndPadding(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).iconEndPadding);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconWidth());
                    ((api.com.google.android.material.chip.ChipDrawable) self).iconEndPadding = Float.intBitsToFloat(bits1);
                    bits1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconWidth());
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (bits1 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 3:
                    return;
            }
        }
    }

    /** setIconEndPaddingResource(I)V */
    public static void setIconEndPaddingResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
        ((api.com.google.android.material.chip.ChipDrawable) self).setIconEndPadding(Float.intBitsToFloat(arg1));
        return;
    }

    /** setIconStartPadding(F)V */
    public static void setIconStartPadding(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).iconStartPadding);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconWidth());
                    ((api.com.google.android.material.chip.ChipDrawable) self).iconStartPadding = Float.intBitsToFloat(bits1);
                    bits1 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).calculateChipIconWidth());
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (bits1 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 3:
                    return;
            }
        }
    }

    /** setIconStartPaddingResource(I)V */
    public static void setIconStartPaddingResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
        ((api.com.google.android.material.chip.ChipDrawable) self).setIconStartPadding(Float.intBitsToFloat(arg1));
        return;
    }

    /** setMaxWidth(I)V */
    public static void setMaxWidth(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.chip.ChipDrawable) self).maxWidth = arg1;
        return;
    }

    /** setRippleColor(Landroid/content/res/ColorStateList;)V */
    public static void setRippleColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).rippleColor;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).rippleColor = arg1;
                    ((api.com.google.android.material.chip.ChipDrawable) self).updateCompatRippleColor();
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getState();
                    ((api.com.google.android.material.chip.ChipDrawable) self).onStateChange(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setRippleColorResource(I)V */
    public static void setRippleColorResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(o0, arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).setRippleColor(oA1);
        return;
    }

    /** setShouldDrawText(Z)V */
    public static void setShouldDrawText(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.chip.ChipDrawable) self).shouldDrawText = arg1;
        return;
    }

    /** setShowMotionSpec(Lcom/google/android/material/animation/MotionSpec;)V */
    public static void setShowMotionSpec(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.chip.ChipDrawable) self).showMotionSpec = arg1;
        return;
    }

    /** setShowMotionSpecResource(I)V */
    public static void setShowMotionSpecResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        oA1 = api.com.google.android.material.animation.MotionSpec.createFromResource(o0, arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).setShowMotionSpec(oA1);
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
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "";
                case 2:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).text;
                    i0 = api.android.text.TextUtils.$equals(o0, arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.chip.ChipDrawable) self).text = arg1;
                    arg1 = ((api.com.google.android.material.chip.ChipDrawable) self).textDrawableHelper;
                    i0 = 1;
                    ((api.com.google.android.material.internal.TextDrawableHelper) arg1).setTextWidthDirty(i0);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 4:
                    return;
            }
        }
    }

    /** setTextAppearance(Lcom/google/android/material/resources/TextAppearance;)V */
    public static void setTextAppearance(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).textDrawableHelper;
        o1 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        ((api.com.google.android.material.internal.TextDrawableHelper) o0).setTextAppearance(arg1, o1);
        return;
    }

    /** setTextAppearanceResource(I)V */
    public static void setTextAppearanceResource(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.resources.TextAppearance.$allocate();
        o1 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        ((api.com.google.android.material.resources.TextAppearance) o0).$init(o1, arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).setTextAppearance(o0);
        return;
    }

    /** setTextColor(I)V */
    public static void setTextColor(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).setTextColor(oA1);
        return;
    }

    /** setTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setTextColor$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).getTextAppearance();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.resources.TextAppearance) o0).setTextColor(arg1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setTextEndPadding(F)V */
    public static void setTextEndPadding(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).textEndPadding);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).textEndPadding = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 2:
                    return;
            }
        }
    }

    /** setTextEndPaddingResource(I)V */
    public static void setTextEndPaddingResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
        ((api.com.google.android.material.chip.ChipDrawable) self).setTextEndPadding(Float.intBitsToFloat(arg1));
        return;
    }

    /** setTextResource(I)V */
    public static void setTextResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        oA1 = ((api.android.content.res.Resources) o0).getString(arg1);
        ((api.com.google.android.material.chip.ChipDrawable) self).setText(oA1);
        return;
    }

    /** setTextSize(F)V */
    public static void setTextSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).getTextAppearance();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.resources.TextAppearance) o0).setTextSize(Float.intBitsToFloat(bits1));
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).textDrawableHelper;
                    o0 = ((api.com.google.android.material.internal.TextDrawableHelper) o0).getTextPaint();
                    ((api.android.graphics.Paint) o0).setTextSize(Float.intBitsToFloat(bits1));
                    ((api.com.google.android.material.chip.ChipDrawable) self).onTextSizeChange();
                case 2:
                    return;
            }
        }
    }

    /** setTextStartPadding(F)V */
    public static void setTextStartPadding(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.chip.ChipDrawable) self).textStartPadding);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).textStartPadding = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                    ((api.com.google.android.material.chip.ChipDrawable) self).onSizeChange();
                case 2:
                    return;
            }
        }
    }

    /** setTextStartPaddingResource(I)V */
    public static void setTextStartPaddingResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.chip.ChipDrawable) self).context;
        o0 = ((api.android.content.Context) o0).getResources();
        arg1 = Float.floatToRawIntBits(((api.android.content.res.Resources) o0).getDimension(arg1));
        ((api.com.google.android.material.chip.ChipDrawable) self).setTextStartPadding(Float.intBitsToFloat(arg1));
        return;
    }

    /** setTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).tint;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).tint = arg1;
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getState();
                    ((api.com.google.android.material.chip.ChipDrawable) self).onStateChange(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).tintMode;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).tintMode = arg1;
                    o0 = ((api.com.google.android.material.chip.ChipDrawable) self).tint;
                    arg1 = api.com.google.android.material.drawable.DrawableUtils.updateTintFilter(self, o0, arg1);
                    ((api.com.google.android.material.chip.ChipDrawable) self).tintFilter = arg1;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setUseCompatRipple(Z)V */
    public static void setUseCompatRipple(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.chip.ChipDrawable) self).useCompatRipple;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.chip.ChipDrawable) self).useCompatRipple = arg1;
                    ((api.com.google.android.material.chip.ChipDrawable) self).updateCompatRippleColor();
                    oA1 = ((api.android.graphics.drawable.Drawable) self).getState();
                    ((api.com.google.android.material.chip.ChipDrawable) self).onStateChange(oA1);
                case 2:
                    return;
            }
        }
    }

    /** setVisible(ZZ)Z */
    public static int setVisible(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.drawable.Drawable) self).$parent$setVisible(arg1, arg2);
                    i1 = ((api.com.google.android.material.chip.ChipDrawable) self).showsChipIcon();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).chipIcon;
                    i1 = ((api.android.graphics.drawable.Drawable) o1).setVisible(arg1, arg2);
                    i0 = i0 | i1;
                case 2:
                    i1 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCheckedIcon();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).checkedIcon;
                    i1 = ((api.android.graphics.drawable.Drawable) o1).setVisible(arg1, arg2);
                    i0 = i0 | i1;
                case 4:
                    i1 = ((api.com.google.android.material.chip.ChipDrawable) self).showsCloseIcon();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.com.google.android.material.chip.ChipDrawable) self).closeIcon;
                    arg1 = ((api.android.graphics.drawable.Drawable) o1).setVisible(arg1, arg2);
                    i0 = i0 | arg1;
                case 6:
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) self).invalidateSelf();
                case 8:
                    return i0;
            }
        }
    }

    /** shouldDrawText()Z */
    public static int shouldDrawText(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.chip.ChipDrawable) self).shouldDrawText;
        return i0;
    }

    /** unscheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V */
    public static void unscheduleDrawable(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable$Callback) arg1).unscheduleDrawable(self, arg2);
                case 2:
                    return;
            }
        }
    }
}
