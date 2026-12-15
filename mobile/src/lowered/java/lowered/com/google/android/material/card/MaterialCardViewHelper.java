package lowered.com.google.android.material.card;

/** MaterialCardViewHelper.java (com.google.android.material.card.MaterialCardViewHelper) */
public final class MaterialCardViewHelper {
    public static final float CARD_VIEW_SHADOW_MULTIPLIER = 0x1.8000000000000p+0f;
    public static final int CHECKED_ICON_LAYER_INDEX = 2;
    /** Landroid/graphics/drawable/Drawable; */
    public static Object CHECKED_ICON_NONE;
    public static final double COS_45 = 0x0.0p+0d;
    public static final int DEFAULT_FADE_ANIM_DURATION = 300;
    public static final int DEFAULT_STROKE_VALUE = -1;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object bgDrawable;
    public boolean checkable;
    public float checkedAnimationProgress;
    /** Landroid/graphics/drawable/Drawable; */
    public Object checkedIcon;
    public int checkedIconGravity;
    public int checkedIconMargin;
    public int checkedIconSize;
    /** Landroid/content/res/ColorStateList; */
    public Object checkedIconTint;
    /** Landroid/graphics/drawable/LayerDrawable; */
    public Object clickableForegroundDrawable;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object compatRippleDrawable;
    /** Landroid/graphics/drawable/Drawable; */
    public Object fgDrawable;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object foregroundContentDrawable;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object foregroundShapeDrawable;
    /** Landroid/animation/ValueAnimator; */
    public Object iconAnimator;
    /** Landroid/animation/TimeInterpolator; */
    public Object iconFadeAnimInterpolator;
    public int iconFadeInAnimDuration;
    public int iconFadeOutAnimDuration;
    public boolean isBackgroundOverwritten;
    /** Lcom/google/android/material/card/MaterialCardView; */
    public Object materialCardView;
    /** Landroid/content/res/ColorStateList; */
    public Object rippleColor;
    /** Landroid/graphics/drawable/Drawable; */
    public Object rippleDrawable;
    /** Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public Object shapeAppearanceModel;
    /** Landroid/content/res/ColorStateList; */
    public Object strokeColor;
    public int strokeWidth;
    /** Landroid/graphics/Rect; */
    public Object userContentPadding;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 4631530004285489152L;
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l0)));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l0)));
                    api.com.google.android.material.card.MaterialCardViewHelper.COS_45 = Double.longBitsToDouble(l0);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 28;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    o0 = api.android.graphics.drawable.ColorDrawable.$allocate();
                    ((api.android.graphics.drawable.ColorDrawable) o0).$init();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.com.google.android.material.card.MaterialCardViewHelper.CHECKED_ICON_NONE = o0;
                    return;
            }
        }
    }

    /** <init>(Lcom/google/android/material/card/MaterialCardView;Landroid/util/AttributeSet;II)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null, oA4 = null;
        int i0 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).userContentPadding = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).isBackgroundOverwritten = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedAnimationProgress = Float.intBitsToFloat(i0);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView = arg1;
                    o1 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
                    o2 = ((api.android.view.View) arg1).getContext();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).$init(o2, arg2, arg3, arg4);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).bgDrawable = o1;
                    oA4 = ((api.android.view.View) arg1).getContext();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).initializeElevationOverlay(oA4);
                    arg4 = -12303292;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).setShadowColor(arg4);
                    oA4 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).getShapeAppearanceModel();
                    oA4 = ((api.com.google.android.material.shape.ShapeAppearanceModel) oA4).toBuilder();
                    o1 = ((api.android.view.View) arg1).getContext();
                    o2 = api.com.google.android.material.R$styleable.CardView;
                    i3 = api.com.google.android.material.R$style.CardView;
                    arg2 = ((api.android.content.Context) o1).obtainStyledAttributes(arg2, o2, arg3, i3);
                    arg3 = api.com.google.android.material.R$styleable.CardView_cardCornerRadius;
                    arg3 = ((api.android.content.res.TypedArray) arg2).hasValue(arg3);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.com.google.android.material.R$styleable.CardView_cardCornerRadius;
                    arg3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getDimension(arg3, Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA4).setAllCornerSizes(Float.intBitsToFloat(arg3));
                case 2:
                    oA3 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) oA3).$init();
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).foregroundContentDrawable = oA3;
                    oA3 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) oA4).build();
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).setShapeAppearanceModel(oA3);
                    oA3 = ((api.android.view.View) arg1).getContext();
                    arg4 = api.com.google.android.material.R$attr.motionEasingLinearInterpolator;
                    o0 = api.com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR;
                    oA3 = api.com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(oA3, arg4, o0);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).iconFadeAnimInterpolator = oA3;
                    oA3 = ((api.android.view.View) arg1).getContext();
                    arg4 = api.com.google.android.material.R$attr.motionDurationShort2;
                    i0 = 300;
                    arg3 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(oA3, arg4, i0);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).iconFadeInAnimDuration = arg3;
                    arg1 = ((api.android.view.View) arg1).getContext();
                    arg3 = api.com.google.android.material.R$attr.motionDurationShort1;
                    iA1 = api.com.google.android.material.motion.MotionUtils.resolveThemeDuration(arg1, arg3, i0);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).iconFadeOutAnimDuration = iA1;
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    return;
            }
        }
    }

    /** a(Lcom/google/android/material/card/MaterialCardViewHelper;Landroid/animation/ValueAnimator;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.card.MaterialCardViewHelper) arg1).lambda$animateCheckedIcon$0(arg2);
        return;
    }

    /** calculateActualCornerPadding()F */
    public static float calculateActualCornerPadding(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).shapeAppearanceModel;
        o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).getTopLeftCorner();
        o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).bgDrawable;
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) o1).getTopLeftCornerResolvedSize());
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.card.MaterialCardViewHelper) self).calculateCornerPaddingForCornerTreatment(o0, Float.intBitsToFloat(i1)));
        o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).shapeAppearanceModel;
        o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o1).getTopRightCorner();
        o2 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).bgDrawable;
        i2 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) o2).getTopRightCornerResolvedSize());
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.card.MaterialCardViewHelper) self).calculateCornerPaddingForCornerTreatment(o1, Float.intBitsToFloat(i2)));
        i0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
        o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).shapeAppearanceModel;
        o1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o1).getBottomRightCorner();
        o2 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).bgDrawable;
        i2 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) o2).getBottomRightCornerResolvedSize());
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.card.MaterialCardViewHelper) self).calculateCornerPaddingForCornerTreatment(o1, Float.intBitsToFloat(i2)));
        o2 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).shapeAppearanceModel;
        o2 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o2).getBottomLeftCorner();
        o3 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).bgDrawable;
        i3 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) o3).getBottomLeftCornerResolvedSize());
        i2 = Float.floatToRawIntBits(((api.com.google.android.material.card.MaterialCardViewHelper) self).calculateCornerPaddingForCornerTreatment(o2, Float.intBitsToFloat(i3)));
        i1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2)));
        i0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
        return Float.intBitsToFloat(i0);
    }

    /** calculateCornerPaddingForCornerTreatment(Lcom/google/android/material/shape/CornerTreatment;F)F */
    public static float calculateCornerPaddingForCornerTreatment(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.shape.RoundedCornerTreatment ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = 4607182418800017408L;
                    l2 = Double.doubleToRawLongBits(api.com.google.android.material.card.MaterialCardViewHelper.COS_45);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(l2));
                    lA1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits2));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(lA1));
                    iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    return Float.intBitsToFloat(iA1);
                case 2:
                    iA1 = (arg1 instanceof api.com.google.android.material.shape.CutCornerTreatment ? 1 : 0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 0x40000000;
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(iA1));
                    return Float.intBitsToFloat(bits2);
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return Float.intBitsToFloat(iA1);
            }
        }
    }

    /** calculateHorizontalBackgroundPadding()F */
    public static float calculateHorizontalBackgroundPadding(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.CardView) o0).getMaxCardElevation());
                    i1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).shouldAddCornerPaddingOutsideCardBackground();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.card.MaterialCardViewHelper) self).calculateActualCornerPadding());
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** calculateVerticalBackgroundPadding()F */
    public static float calculateVerticalBackgroundPadding(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    i0 = Float.floatToRawIntBits(((api.androidx.cardview.widget.CardView) o0).getMaxCardElevation());
                    i1 = 0x3fc00000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).shouldAddCornerPaddingOutsideCardBackground();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.card.MaterialCardViewHelper) self).calculateActualCornerPadding());
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** canClipToOutline()Z */
    public static int canClipToOutline(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).bgDrawable;
        i0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).isRoundRect();
        return i0;
    }

    /** createCompatRippleDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object createCompatRippleDrawable(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.android.graphics.drawable.StateListDrawable.$allocate();
        ((api.android.graphics.drawable.StateListDrawable) o0).$init();
        o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).createForegroundShapeDrawable();
        ((api.com.google.android.material.card.MaterialCardViewHelper) self).compatRippleDrawable = o1;
        o2 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).rippleColor;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).setFillColor(o2);
        i1 = 0x10100a7;
        o1 = new int[] {i1};
        o2 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).compatRippleDrawable;
        ((api.android.graphics.drawable.StateListDrawable) o0).addState(o1, o2);
        return o0;
    }

    /** createForegroundRippleDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object createForegroundRippleDrawable(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.ripple.RippleUtils.USE_FRAMEWORK_RIPPLE;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).createForegroundShapeDrawable();
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).foregroundShapeDrawable = o0;
                    o0 = api.android.graphics.drawable.RippleDrawable.$allocate();
                    o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).rippleColor;
                    i2 = 0;
                    o2 = null;
                    o3 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).foregroundShapeDrawable;
                    ((api.android.graphics.drawable.RippleDrawable) o0).$init(o1, o2, o3);
                    return o0;
                case 2:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).createCompatRippleDrawable();
                    return o0;
            }
        }
    }

    /** createForegroundShapeDrawable()Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public static Object createForegroundShapeDrawable(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
        o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).shapeAppearanceModel;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).$init(o1);
        return o0;
    }

    /** getClickableForeground()Landroid/graphics/drawable/Drawable; */
    public static Object getClickableForeground(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).rippleDrawable;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).createForegroundRippleDrawable();
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).rippleDrawable = o1;
                case 2:
                    o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).clickableForegroundDrawable;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = api.android.graphics.drawable.LayerDrawable.$allocate();
                    o2 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).rippleDrawable;
                    o3 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).foregroundContentDrawable;
                    o4 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIcon;
                    i5 = 3;
                    o5 = new api.android.graphics.drawable.Drawable[i5];
                    i6 = 0;
                    o6 = null;
                    ((Object[]) o5)[i6] = o2;
                    i2 = 1;
                    ((Object[]) o5)[i2] = o3;
                    ((Object[]) o5)[i0] = o4;
                    ((api.android.graphics.drawable.LayerDrawable) o1).$init(o5);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).clickableForegroundDrawable = o1;
                    i2 = api.com.google.android.material.R$id.mtrl_card_checked_layer_id;
                    ((api.android.graphics.drawable.LayerDrawable) o1).setId(i0, i2);
                case 4:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).clickableForegroundDrawable;
                    return o0;
            }
        }
    }

    /** getParentCardViewCalculatedCornerPadding()F */
    public static float getParentCardViewCalculatedCornerPadding(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    i0 = ((api.androidx.cardview.widget.CardView) o0).getPreventCornerOverlap();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    i0 = ((api.androidx.cardview.widget.CardView) o0).getUseCompatPadding();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    l0 = 4607182418800017408L;
                    l2 = Double.doubleToRawLongBits(api.com.google.android.material.card.MaterialCardViewHelper.COS_45);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(l2));
                    o2 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.card.MaterialCardView) o2).getCardViewRadius());
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    return Float.intBitsToFloat(i0);
                case 3:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** insetDrawable(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable; */
    public static Object insetDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    i0 = ((api.androidx.cardview.widget.CardView) o0).getUseCompatPadding();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.card.MaterialCardViewHelper) self).calculateVerticalBackgroundPadding());
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l0)));
                    i0 = (int) Double.longBitsToDouble(l0);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.card.MaterialCardViewHelper) self).calculateHorizontalBackgroundPadding());
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l1)));
                    i1 = (int) Double.longBitsToDouble(l1);
                    i7 = i0;
                    i6 = i1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i6 = i0;
                    i7 = i6;
                case 3:
                    o0 = api.com.google.android.material.card.MaterialCardViewHelper$1.$allocate();
                    o1 = o0;
                    o2 = self;
                    o3 = arg1;
                    i4 = i6;
                    i5 = i7;
                    ((api.com.google.android.material.card.MaterialCardViewHelper$1) o1).$init(o2, o3, i4, i5, i6, i7);
                    return o0;
            }
        }
    }

    /** isCheckedIconBottom()Z */
    public static int isCheckedIconBottom(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconGravity;
                    i1 = 80;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isCheckedIconEnd()Z */
    public static int isCheckedIconEnd(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconGravity;
                    i1 = 0x800005;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** lambda$animateCheckedIcon$0(Landroid/animation/ValueAnimator;)V */
    public static void lambda$animateCheckedIcon$0(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        arg1 = ((api.android.animation.ValueAnimator) arg1).getAnimatedValue();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
        iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
        i0 = 0x437f0000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(iA1));
        i0 = (int) Float.intBitsToFloat(i0);
        o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIcon;
        ((api.android.graphics.drawable.Drawable) o1).setAlpha(i0);
        ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedAnimationProgress = Float.intBitsToFloat(iA1);
        return;
    }

    /** shouldAddCornerPaddingInsideCardBackground()Z */
    public static int shouldAddCornerPaddingInsideCardBackground(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    i0 = ((api.androidx.cardview.widget.CardView) o0).getPreventCornerOverlap();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).canClipToOutline();
                    if (i0 != 0) { block = 3; continue; }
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

    /** shouldAddCornerPaddingOutsideCardBackground()Z */
    public static int shouldAddCornerPaddingOutsideCardBackground(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    i0 = ((api.androidx.cardview.widget.CardView) o0).getPreventCornerOverlap();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).canClipToOutline();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    i0 = ((api.androidx.cardview.widget.CardView) o0).getUseCompatPadding();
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

    /** updateInsetForeground(Landroid/graphics/drawable/Drawable;)V */
    public static void updateInsetForeground(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    o0 = ((api.android.view.View) o0).getForeground();
                    i0 = (o0 instanceof api.android.graphics.drawable.InsetDrawable ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    o0 = ((api.android.view.View) o0).getForeground();
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.InsetDrawable.class);
                    ((api.android.graphics.drawable.DrawableWrapper) o0).setDrawable(arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    arg1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).insetDrawable(arg1);
                    ((api.android.view.View) o0).setForeground(arg1);
                case 3:
                    return;
            }
        }
    }

    /** updateRippleColor()V */
    public static void updateRippleColor(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.ripple.RippleUtils.USE_FRAMEWORK_RIPPLE;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).rippleDrawable;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.RippleDrawable.class);
                    o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).rippleColor;
                    ((api.android.graphics.drawable.RippleDrawable) o0).setColor(o1);
                    block = 5; continue;
                case 3:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).compatRippleDrawable;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).rippleColor;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setFillColor(o1);
                case 5:
                    return;
            }
        }
    }

    /** animateCheckedIcon(Z)V */
    public static void animateCheckedIcon(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x3f800000;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    i1 = i0;
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedAnimationProgress);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
                    block = 6; continue;
                case 5:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedAnimationProgress);
                case 6:
                    o2 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).iconAnimator;
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    ((api.android.animation.ValueAnimator) o2).cancel();
                    i2 = 0;
                    o2 = null;
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).iconAnimator = o2;
                case 8:
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedAnimationProgress);
                    i3 = 2;
                    o3 = new float[i3];
                    i4 = 0;
                    o4 = null;
                    ((float[]) o3)[i4] = Float.intBitsToFloat(i2);
                    i2 = 1;
                    ((float[]) o3)[i2] = Float.intBitsToFloat(i1);
                    o1 = api.android.animation.ValueAnimator.ofFloat(o3);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).iconAnimator = o1;
                    o2 = api.com.google.android.material.card.a.$allocate();
                    ((api.com.google.android.material.card.a) o2).$init(self);
                    ((api.android.animation.ValueAnimator) o1).addUpdateListener(o2);
                    o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).iconAnimator;
                    o2 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).iconFadeAnimInterpolator;
                    ((api.android.animation.ValueAnimator) o1).setInterpolator(o2);
                    o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).iconAnimator;
                    if (arg1 == 0) { block = 11; continue; }
                case 9:
                    arg1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).iconFadeInAnimDuration;
                case 10:
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(i0));
                    l2 = (long) Float.intBitsToFloat(arg1);
                    block = 12; continue;
                case 11:
                    arg1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).iconFadeOutAnimDuration;
                    block = 10; continue;
                case 12:
                    ((api.android.animation.ValueAnimator) o1).setDuration(l2);
                    oA1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).iconAnimator;
                    ((api.android.animation.ValueAnimator) oA1).start();
                    return;
            }
        }
    }

    /** forceRippleRedraw()V */
    public static void forceRippleRedraw(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).rippleDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.graphics.drawable.Drawable) o0).getBounds();
                    i1 = ((api.android.graphics.Rect) o0).bottom;
                    o2 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).rippleDrawable;
                    i3 = ((api.android.graphics.Rect) o0).left;
                    i4 = ((api.android.graphics.Rect) o0).top;
                    i5 = ((api.android.graphics.Rect) o0).right;
                    i6 = i1 + -1;
                    ((api.android.graphics.drawable.Drawable) o2).setBounds(i3, i4, i5, i6);
                    o2 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).rippleDrawable;
                    i3 = ((api.android.graphics.Rect) o0).left;
                    i4 = ((api.android.graphics.Rect) o0).top;
                    i0 = ((api.android.graphics.Rect) o0).right;
                    ((api.android.graphics.drawable.Drawable) o2).setBounds(i3, i4, i0, i1);
                case 2:
                    return;
            }
        }
    }

    /** getBackground()Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public static Object getBackground(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).bgDrawable;
        return o0;
    }

    /** getCardBackgroundColor()Landroid/content/res/ColorStateList; */
    public static Object getCardBackgroundColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).bgDrawable;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getFillColor();
        return o0;
    }

    /** getCardForegroundColor()Landroid/content/res/ColorStateList; */
    public static Object getCardForegroundColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).foregroundContentDrawable;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getFillColor();
        return o0;
    }

    /** getCheckedIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getCheckedIcon(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIcon;
        return o0;
    }

    /** getCheckedIconGravity()I */
    public static int getCheckedIconGravity(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconGravity;
        return i0;
    }

    /** getCheckedIconMargin()I */
    public static int getCheckedIconMargin(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconMargin;
        return i0;
    }

    /** getCheckedIconSize()I */
    public static int getCheckedIconSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconSize;
        return i0;
    }

    /** getCheckedIconTint()Landroid/content/res/ColorStateList; */
    public static Object getCheckedIconTint(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconTint;
        return o0;
    }

    /** getCornerRadius()F */
    public static float getCornerRadius(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).bgDrawable;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getTopLeftCornerResolvedSize());
        return Float.intBitsToFloat(i0);
    }

    /** getProgress()F */
    public static float getProgress(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).bgDrawable;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getInterpolation());
        return Float.intBitsToFloat(i0);
    }

    /** getRippleColor()Landroid/content/res/ColorStateList; */
    public static Object getRippleColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).rippleColor;
        return o0;
    }

    /** getShapeAppearanceModel()Lcom/google/android/material/shape/ShapeAppearanceModel; */
    public static Object getShapeAppearanceModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).shapeAppearanceModel;
        return o0;
    }

    /** getStrokeColor()I */
    public static int getStrokeColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).strokeColor;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.android.content.res.ColorStateList) o0).getDefaultColor();
                case 3:
                    return i0;
            }
        }
    }

    /** getStrokeColorStateList()Landroid/content/res/ColorStateList; */
    public static Object getStrokeColorStateList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).strokeColor;
        return o0;
    }

    /** getStrokeWidth()I */
    public static int getStrokeWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).strokeWidth;
        return i0;
    }

    /** getUserContentPadding()Landroid/graphics/Rect; */
    public static Object getUserContentPadding(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).userContentPadding;
        return o0;
    }

    /** isBackgroundOverwritten()Z */
    public static int isBackgroundOverwritten(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).isBackgroundOverwritten;
        return i0;
    }

    /** isCheckable()Z */
    public static int isCheckable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkable;
        return i0;
    }

    /** loadFromAttributes(Landroid/content/res/TypedArray;)V */
    public static void loadFromAttributes(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    o0 = ((api.android.view.View) o0).getContext();
                    i1 = api.com.google.android.material.R$styleable.MaterialCardView_strokeColor;
                    o0 = api.com.google.android.material.resources.MaterialResources.getColorStateList(o0, arg1, i1);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).strokeColor = o0;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    o0 = api.android.content.res.ColorStateList.valueOf(i0);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).strokeColor = o0;
                case 2:
                    i0 = api.com.google.android.material.R$styleable.MaterialCardView_strokeWidth;
                    i1 = 0;
                    o1 = null;
                    i0 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i0, i1);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).strokeWidth = i0;
                    i0 = api.com.google.android.material.R$styleable.MaterialCardView_android_checkable;
                    i0 = ((api.android.content.res.TypedArray) arg1).getBoolean(i0, i1);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkable = i0;
                    o2 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    ((api.android.view.View) o2).setLongClickable(i0);
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    o0 = ((api.android.view.View) o0).getContext();
                    i2 = api.com.google.android.material.R$styleable.MaterialCardView_checkedIconTint;
                    o0 = api.com.google.android.material.resources.MaterialResources.getColorStateList(o0, arg1, i2);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconTint = o0;
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    o0 = ((api.android.view.View) o0).getContext();
                    i2 = api.com.google.android.material.R$styleable.MaterialCardView_checkedIcon;
                    o0 = api.com.google.android.material.resources.MaterialResources.getDrawable(o0, arg1, i2);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).setCheckedIcon(o0);
                    i0 = api.com.google.android.material.R$styleable.MaterialCardView_checkedIconSize;
                    i0 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i0, i1);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).setCheckedIconSize(i0);
                    i0 = api.com.google.android.material.R$styleable.MaterialCardView_checkedIconMargin;
                    i0 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i0, i1);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).setCheckedIconMargin(i0);
                    i0 = api.com.google.android.material.R$styleable.MaterialCardView_checkedIconGravity;
                    i1 = 0x800035;
                    i0 = ((api.android.content.res.TypedArray) arg1).getInteger(i0, i1);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconGravity = i0;
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    o0 = ((api.android.view.View) o0).getContext();
                    i1 = api.com.google.android.material.R$styleable.MaterialCardView_rippleColor;
                    o0 = api.com.google.android.material.resources.MaterialResources.getColorStateList(o0, arg1, i1);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).rippleColor = o0;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    i1 = api.com.google.android.material.R$attr.colorControlHighlight;
                    i0 = api.com.google.android.material.color.MaterialColors.getColor(o0, i1);
                    o0 = api.android.content.res.ColorStateList.valueOf(i0);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).rippleColor = o0;
                case 4:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    o0 = ((api.android.view.View) o0).getContext();
                    i1 = api.com.google.android.material.R$styleable.MaterialCardView_cardForegroundColor;
                    arg1 = api.com.google.android.material.resources.MaterialResources.getColorStateList(o0, arg1, i1);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).setCardForegroundColor(arg1);
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).updateRippleColor();
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).updateElevation();
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).updateStroke();
                    arg1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).bgDrawable;
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).insetDrawable(o0);
                    ((api.com.google.android.material.card.MaterialCardView) arg1).setBackgroundInternal(o0);
                    arg1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    iA1 = ((api.android.view.View) arg1).isClickable();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).getClickableForeground();
                    block = 7; continue;
                case 6:
                    arg1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).foregroundContentDrawable;
                case 7:
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).fgDrawable = arg1;
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    arg1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).insetDrawable(arg1);
                    ((api.android.view.View) o0).setForeground(arg1);
                    return;
            }
        }
    }

    /** recalculateCheckedIconPosition(II)V */
    public static void recalculateCheckedIconPosition(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).clickableForegroundDrawable;
                    if (o0 == null) { block = 22; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    i0 = ((api.androidx.cardview.widget.CardView) o0).getUseCompatPadding();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.card.MaterialCardViewHelper) self).calculateVerticalBackgroundPadding());
                    i1 = 0x40000000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l2)));
                    i0 = (int) Double.longBitsToDouble(l2);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.card.MaterialCardViewHelper) self).calculateHorizontalBackgroundPadding());
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i1));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l1)));
                    i1 = (int) Double.longBitsToDouble(l1);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 4:
                    i2 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).isCheckedIconEnd();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    i2 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconMargin;
                    i2 = arg1 - i2;
                    i3 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconSize;
                    i2 = i2 - i3;
                    i2 = i2 - i1;
                    block = 7; continue;
                case 6:
                    i2 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconMargin;
                case 7:
                    i3 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).isCheckedIconBottom();
                    if (i3 == 0) { block = 10; continue; }
                case 8:
                    i3 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconMargin;
                case 9:
                    i9 = i3;
                    block = 11; continue;
                case 10:
                    i3 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconMargin;
                    i3 = arg2 - i3;
                    i4 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconSize;
                    i3 = i3 - i4;
                    i3 = i3 - i0;
                    block = 9; continue;
                case 11:
                    i3 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).isCheckedIconEnd();
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    arg1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconMargin;
                    block = 14; continue;
                case 13:
                    i3 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconMargin;
                    arg1 = arg1 - i3;
                    i3 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconSize;
                    arg1 = arg1 - i3;
                    arg1 = arg1 - i1;
                case 14:
                    i1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).isCheckedIconBottom();
                    if (i1 == 0) { block = 17; continue; }
                case 15:
                    i1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconMargin;
                    arg2 = arg2 - i1;
                    i1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconSize;
                    arg2 = arg2 - i1;
                    arg2 = arg2 - i0;
                case 16:
                    i7 = arg2;
                    block = 18; continue;
                case 17:
                    arg2 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconMargin;
                    block = 16; continue;
                case 18:
                    oA2 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    arg2 = api.androidx.core.view.ViewCompat.getLayoutDirection(oA2);
                    i0 = 1;
                    if (arg2 != i0) { block = 20; continue; }
                case 19:
                    i6 = arg1;
                    i8 = i2;
                    block = 21; continue;
                case 20:
                    i8 = arg1;
                    i6 = i2;
                case 21:
                    o4 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).clickableForegroundDrawable;
                    i5 = 2;
                    ((api.android.graphics.drawable.LayerDrawable) o4).setLayerInset(i5, i6, i7, i8, i9);
                case 22:
                    return;
            }
        }
    }

    /** setBackgroundOverwritten(Z)V */
    public static void setBackgroundOverwritten(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.card.MaterialCardViewHelper) self).isBackgroundOverwritten = arg1;
        return;
    }

    /** setCardBackgroundColor(Landroid/content/res/ColorStateList;)V */
    public static void setCardBackgroundColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).bgDrawable;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setFillColor(arg1);
        return;
    }

    /** setCardForegroundColor(Landroid/content/res/ColorStateList;)V */
    public static void setCardForegroundColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).foregroundContentDrawable;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = api.android.content.res.ColorStateList.valueOf(iA1);
                case 2:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setFillColor(arg1);
                    return;
            }
        }
    }

    /** setCheckable(Z)V */
    public static void setCheckable(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkable = arg1;
        return;
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.card.MaterialCardViewHelper) self).setChecked(arg1, i0);
        return;
    }

    /** setChecked(ZZ)V */
    public static void setChecked$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIcon;
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).animateCheckedIcon(arg1);
                    block = 10; continue;
                case 3:
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    arg2 = 255;
                    block = 6; continue;
                case 5:
                    arg2 = 0;
                    oA2 = null;
                case 6:
                    ((api.android.graphics.drawable.Drawable) o0).setAlpha(arg2);
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = 0x3f800000;
                    block = 9; continue;
                case 8:
                    arg1 = 0;
                    oA1 = null;
                case 9:
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedAnimationProgress = Float.intBitsToFloat(arg1);
                case 10:
                    return;
            }
        }
    }

    /** setCheckedIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setCheckedIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(arg1);
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIcon = arg1;
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconTint;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(arg1, o0);
                    arg1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    iA1 = ((api.com.google.android.material.card.MaterialCardView) arg1).isChecked();
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).setChecked(iA1);
                    block = 3; continue;
                case 2:
                    arg1 = api.com.google.android.material.card.MaterialCardViewHelper.CHECKED_ICON_NONE;
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIcon = arg1;
                case 3:
                    arg1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).clickableForegroundDrawable;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    i0 = api.com.google.android.material.R$id.mtrl_card_checked_layer_id;
                    o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIcon;
                    ((api.android.graphics.drawable.LayerDrawable) arg1).setDrawableByLayerId(i0, o1);
                case 5:
                    return;
            }
        }
    }

    /** setCheckedIconGravity(I)V */
    public static void setCheckedIconGravity(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconGravity = arg1;
        oA1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
        arg1 = ((api.android.view.View) oA1).getMeasuredWidth();
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
        i0 = ((api.android.view.View) o0).getMeasuredHeight();
        ((api.com.google.android.material.card.MaterialCardViewHelper) self).recalculateCheckedIconPosition(arg1, i0);
        return;
    }

    /** setCheckedIconMargin(I)V */
    public static void setCheckedIconMargin(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconMargin = arg1;
        return;
    }

    /** setCheckedIconSize(I)V */
    public static void setCheckedIconSize(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconSize = arg1;
        return;
    }

    /** setCheckedIconTint(Landroid/content/res/ColorStateList;)V */
    public static void setCheckedIconTint(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIconTint = arg1;
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).checkedIcon;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCornerRadius(F)V */
    public static void setCornerRadius(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).shapeAppearanceModel;
                    oA1 = ((api.com.google.android.material.shape.ShapeAppearanceModel) o0).withCornerSize(Float.intBitsToFloat(bits1));
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).setShapeAppearanceModel(oA1);
                    oA1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).fgDrawable;
                    ((api.android.graphics.drawable.Drawable) oA1).invalidateSelf();
                    bits1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).shouldAddCornerPaddingOutsideCardBackground();
                    if (bits1 != 0) { block = 2; continue; }
                case 1:
                    bits1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).shouldAddCornerPaddingInsideCardBackground();
                    if (bits1 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).updateContentPadding();
                case 3:
                    bits1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).shouldAddCornerPaddingOutsideCardBackground();
                    if (bits1 == 0) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).updateInsets();
                case 5:
                    return;
            }
        }
    }

    /** setProgress(F)V */
    public static void setProgress(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).bgDrawable;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setInterpolation(Float.intBitsToFloat(bits1));
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).foregroundContentDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setInterpolation(Float.intBitsToFloat(bits1));
                case 2:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).foregroundShapeDrawable;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setInterpolation(Float.intBitsToFloat(bits1));
                case 4:
                    return;
            }
        }
    }

    /** setRippleColor(Landroid/content/res/ColorStateList;)V */
    public static void setRippleColor(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.card.MaterialCardViewHelper) self).rippleColor = arg1;
        ((api.com.google.android.material.card.MaterialCardViewHelper) self).updateRippleColor();
        return;
    }

    /** setShapeAppearanceModel(Lcom/google/android/material/shape/ShapeAppearanceModel;)V */
    public static void setShapeAppearanceModel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).shapeAppearanceModel = arg1;
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).bgDrawable;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setShapeAppearanceModel(arg1);
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).bgDrawable;
                    i1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).isRoundRect();
                    i1 = i1 ^ 1;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setShadowBitmapDrawingEnable(i1);
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).foregroundContentDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setShapeAppearanceModel(arg1);
                case 2:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).foregroundShapeDrawable;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setShapeAppearanceModel(arg1);
                case 4:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).compatRippleDrawable;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setShapeAppearanceModel(arg1);
                case 6:
                    return;
            }
        }
    }

    /** setStrokeColor(Landroid/content/res/ColorStateList;)V */
    public static void setStrokeColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).strokeColor;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).strokeColor = arg1;
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).updateStroke();
                    return;
            }
        }
    }

    /** setStrokeWidth(I)V */
    public static void setStrokeWidth(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).strokeWidth;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).strokeWidth = arg1;
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).updateStroke();
                    return;
            }
        }
    }

    /** setUserContentPadding(IIII)V */
    public static void setUserContentPadding(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).userContentPadding;
        ((api.android.graphics.Rect) o0).set(arg1, arg2, arg3, arg4);
        ((api.com.google.android.material.card.MaterialCardViewHelper) self).updateContentPadding();
        return;
    }

    /** updateClickable()V */
    public static void updateClickable(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).fgDrawable;
                    o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    i1 = ((api.android.view.View) o1).isClickable();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).getClickableForeground();
                    block = 3; continue;
                case 2:
                    o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).foregroundContentDrawable;
                case 3:
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).fgDrawable = o1;
                    if (o0 == o1) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.card.MaterialCardViewHelper) self).updateInsetForeground(o1);
                case 5:
                    return;
            }
        }
    }

    /** updateContentPadding()V */
    public static void updateContentPadding(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).shouldAddCornerPaddingInsideCardBackground();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).shouldAddCornerPaddingOutsideCardBackground();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.card.MaterialCardViewHelper) self).calculateActualCornerPadding());
                case 5:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.card.MaterialCardViewHelper) self).getParentCardViewCalculatedCornerPadding());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i0 = (int) Float.intBitsToFloat(i0);
                    o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    o2 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).userContentPadding;
                    i3 = ((api.android.graphics.Rect) o2).left;
                    i3 = i3 + i0;
                    i4 = ((api.android.graphics.Rect) o2).top;
                    i4 = i4 + i0;
                    i5 = ((api.android.graphics.Rect) o2).right;
                    i5 = i5 + i0;
                    i2 = ((api.android.graphics.Rect) o2).bottom;
                    i2 = i2 + i0;
                    ((api.com.google.android.material.card.MaterialCardView) o1).setAncestorContentPadding(i3, i4, i5, i2);
                    return;
            }
        }
    }

    /** updateElevation()V */
    public static void updateElevation(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).bgDrawable;
        o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
        i1 = Float.floatToRawIntBits(((api.androidx.cardview.widget.CardView) o1).getCardElevation());
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setElevation(Float.intBitsToFloat(i1));
        return;
    }

    /** updateInsets()V */
    public static void updateInsets(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).isBackgroundOverwritten();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).bgDrawable;
                    o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).insetDrawable(o1);
                    ((api.com.google.android.material.card.MaterialCardView) o0).setBackgroundInternal(o1);
                case 2:
                    o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).materialCardView;
                    o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).fgDrawable;
                    o1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).insetDrawable(o1);
                    ((api.android.view.View) o0).setForeground(o1);
                    return;
            }
        }
    }

    /** updateStroke()V */
    public static void updateStroke(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).foregroundContentDrawable;
        i1 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).strokeWidth;
        i1 = Float.floatToRawIntBits((float) i1);
        o2 = ((api.com.google.android.material.card.MaterialCardViewHelper) self).strokeColor;
        ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).setStroke(Float.intBitsToFloat(i1), o2);
        return;
    }
}
