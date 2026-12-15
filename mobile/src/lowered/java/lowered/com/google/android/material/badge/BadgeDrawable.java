package lowered.com.google.android.material.badge;

/** BadgeDrawable.java (com.google.android.material.badge.BadgeDrawable) */
public final class BadgeDrawable {
    public static final int BADGE_RADIUS_NOT_SPECIFIED = -1;
    public static final int BOTTOM_END = 8388693;
    public static final int BOTTOM_START = 8388691;
    public static final String DEFAULT_EXCEED_MAX_BADGE_NUMBER_SUFFIX = "+";
    public static final int DEFAULT_STYLE = 0;
    public static final int DEFAULT_THEME_ATTR = 0;
    public static final int MAX_CIRCULAR_BADGE_NUMBER_COUNT = 9;
    public static final int OFFSET_ALIGNMENT_MODE_EDGE = 0;
    public static final int OFFSET_ALIGNMENT_MODE_LEGACY = 1;
    public static final int TOP_END = 8388661;
    public static final int TOP_START = 8388659;
    /** Ljava/lang/ref/WeakReference; */
    public Object anchorViewRef;
    /** Landroid/graphics/Rect; */
    public Object badgeBounds;
    public float badgeCenterX;
    public float badgeCenterY;
    /** Ljava/lang/ref/WeakReference; */
    public Object contextRef;
    public float cornerRadius;
    /** Ljava/lang/ref/WeakReference; */
    public Object customBadgeParentRef;
    public float halfBadgeHeight;
    public float halfBadgeWidth;
    public int maxBadgeNumber;
    /** Lcom/google/android/material/shape/MaterialShapeDrawable; */
    public Object shapeDrawable;
    /** Lcom/google/android/material/badge/BadgeState; */
    public Object state;
    /** Lcom/google/android/material/internal/TextDrawableHelper; */
    public Object textDrawableHelper;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$style.Widget_MaterialComponents_Badge;
        api.com.google.android.material.badge.BadgeDrawable.DEFAULT_STYLE = i0;
        i0 = api.com.google.android.material.R$attr.badgeStyle;
        api.com.google.android.material.badge.BadgeDrawable.DEFAULT_THEME_ATTR = i0;
        return;
    }

    /** <init>(Landroid/content/Context;IIILcom/google/android/material/badge/BadgeState$State;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, oA2 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.drawable.Drawable) self).$init();
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(arg1);
                    ((api.com.google.android.material.badge.BadgeDrawable) self).contextRef = o0;
                    api.com.google.android.material.internal.ThemeEnforcement.checkMaterialTheme(arg1);
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.com.google.android.material.badge.BadgeDrawable) self).badgeBounds = o0;
                    o0 = api.com.google.android.material.internal.TextDrawableHelper.$allocate();
                    ((api.com.google.android.material.internal.TextDrawableHelper) o0).$init(self);
                    ((api.com.google.android.material.badge.BadgeDrawable) self).textDrawableHelper = o0;
                    o0 = ((api.com.google.android.material.internal.TextDrawableHelper) o0).getTextPaint();
                    o1 = api.android.graphics.Paint$Align.CENTER;
                    ((api.android.graphics.Paint) o0).setTextAlign(o1);
                    o0 = api.com.google.android.material.badge.BadgeState.$allocate();
                    o2 = o0;
                    o3 = arg1;
                    i4 = arg2;
                    i5 = arg3;
                    i6 = arg4;
                    o7 = arg5;
                    ((api.com.google.android.material.badge.BadgeState) o2).$init(o3, i4, i5, i6, o7);
                    ((api.com.google.android.material.badge.BadgeDrawable) self).state = o0;
                    oA2 = api.com.google.android.material.shape.MaterialShapeDrawable.$allocate();
                    arg3 = ((api.com.google.android.material.badge.BadgeState) o0).hasNumber();
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = ((api.com.google.android.material.badge.BadgeState) o0).getBadgeWithTextShapeAppearanceResId();
                    block = 3; continue;
                case 2:
                    arg3 = ((api.com.google.android.material.badge.BadgeState) o0).getBadgeShapeAppearanceResId();
                case 3:
                    arg4 = ((api.com.google.android.material.badge.BadgeState) o0).hasNumber();
                    if (arg4 == 0) { block = 5; continue; }
                case 4:
                    arg4 = ((api.com.google.android.material.badge.BadgeState) o0).getBadgeWithTextShapeAppearanceOverlayResId();
                    block = 6; continue;
                case 5:
                    arg4 = ((api.com.google.android.material.badge.BadgeState) o0).getBadgeShapeAppearanceOverlayResId();
                case 6:
                    arg1 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(arg1, arg3, arg4);
                    arg1 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) arg1).build();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) oA2).$init(arg1);
                    ((api.com.google.android.material.badge.BadgeDrawable) self).shapeDrawable = oA2;
                    ((api.com.google.android.material.badge.BadgeDrawable) self).restoreState();
                    return;
            }
        }
    }

    /** calculateCenterAndBounds(Landroid/graphics/Rect;Landroid/view/View;)V */
    public static void calculateCenterAndBounds(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.badge.BadgeDrawable) self).hasNumber();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeState) o0).badgeRadius);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeState) o0).badgeWithTextRadius);
                case 3:
                    ((api.com.google.android.material.badge.BadgeDrawable) self).cornerRadius = Float.intBitsToFloat(i0);
                    i1 = -1082130432;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    i2 = 0x40000000;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.badge.BadgeDrawable) self).halfBadgeHeight = Float.intBitsToFloat(i0);
                    ((api.com.google.android.material.badge.BadgeDrawable) self).halfBadgeWidth = Float.intBitsToFloat(i0);
                    block = 14; continue;
                case 5:
                    i0 = ((api.com.google.android.material.badge.BadgeDrawable) self).hasNumber();
                    if (i0 != 0) { block = 8; continue; }
                case 6:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeState) o0).badgeHeight);
                case 7:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
                    block = 9; continue;
                case 8:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeState) o0).badgeWithTextHeight);
                    block = 7; continue;
                case 9:
                    i0 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.com.google.android.material.badge.BadgeDrawable) self).halfBadgeHeight = Float.intBitsToFloat(i0);
                    i0 = ((api.com.google.android.material.badge.BadgeDrawable) self).hasNumber();
                    if (i0 != 0) { block = 12; continue; }
                case 10:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeState) o0).badgeWidth);
                case 11:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
                    block = 13; continue;
                case 12:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeState) o0).badgeWithTextWidth);
                    block = 11; continue;
                case 13:
                    i0 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.com.google.android.material.badge.BadgeDrawable) self).halfBadgeWidth = Float.intBitsToFloat(i0);
                case 14:
                    i0 = ((api.com.google.android.material.badge.BadgeDrawable) self).getNumber();
                    i1 = 9;
                    if (i0 <= i1) { block = 16; continue; }
                case 15:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).getBadgeText();
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeDrawable) self).halfBadgeWidth);
                    o3 = ((api.com.google.android.material.badge.BadgeDrawable) self).textDrawableHelper;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.TextDrawableHelper) o3).getTextWidth(o0));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
                    o2 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeState) o2).badgeWidePadding);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.badge.BadgeDrawable) self).halfBadgeWidth = Float.intBitsToFloat(i0);
                case 16:
                    i0 = ((api.com.google.android.material.badge.BadgeDrawable) self).getTotalVerticalOffsetForState();
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i1 = ((api.com.google.android.material.badge.BadgeState) o1).getBadgeGravity();
                    i2 = 0x800053;
                    if (i1 == i2) { block = 19; continue; }
                case 17:
                    i3 = 0x800055;
                    if (i1 == i3) { block = 19; continue; }
                case 18:
                    i1 = ((api.android.graphics.Rect) arg1).top;
                    i1 = i1 + i0;
                    i0 = Float.floatToRawIntBits((float) i1);
                    ((api.com.google.android.material.badge.BadgeDrawable) self).badgeCenterY = Float.intBitsToFloat(i0);
                    block = 20; continue;
                case 19:
                    i1 = ((api.android.graphics.Rect) arg1).bottom;
                    i1 = i1 - i0;
                    i0 = Float.floatToRawIntBits((float) i1);
                    ((api.com.google.android.material.badge.BadgeDrawable) self).badgeCenterY = Float.intBitsToFloat(i0);
                case 20:
                    i0 = ((api.com.google.android.material.badge.BadgeDrawable) self).getTotalHorizontalOffsetForState();
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i1 = ((api.com.google.android.material.badge.BadgeState) o1).getBadgeGravity();
                    i3 = 0x800033;
                    if (i1 == i3) { block = 26; continue; }
                case 21:
                    if (i1 == i2) { block = 26; continue; }
                case 22:
                    iA2 = api.androidx.core.view.ViewCompat.getLayoutDirection(arg2);
                    if (iA2 != 0) { block = 24; continue; }
                case 23:
                    iA1 = ((api.android.graphics.Rect) arg1).right;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    iA2 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeDrawable) self).halfBadgeWidth);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(iA2));
                    iA2 = Float.floatToRawIntBits((float) i0);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(iA2));
                    block = 25; continue;
                case 24:
                    iA1 = ((api.android.graphics.Rect) arg1).left;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    iA2 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeDrawable) self).halfBadgeWidth);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(iA2));
                    iA2 = Float.floatToRawIntBits((float) i0);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(iA2));
                case 25:
                    ((api.com.google.android.material.badge.BadgeDrawable) self).badgeCenterX = Float.intBitsToFloat(iA1);
                    block = 30; continue;
                case 26:
                    iA2 = api.androidx.core.view.ViewCompat.getLayoutDirection(arg2);
                    if (iA2 != 0) { block = 28; continue; }
                case 27:
                    iA1 = ((api.android.graphics.Rect) arg1).left;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    iA2 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeDrawable) self).halfBadgeWidth);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(iA2));
                    iA2 = Float.floatToRawIntBits((float) i0);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(iA2));
                    block = 29; continue;
                case 28:
                    iA1 = ((api.android.graphics.Rect) arg1).right;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    iA2 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeDrawable) self).halfBadgeWidth);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(iA2));
                    iA2 = Float.floatToRawIntBits((float) i0);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(iA2));
                case 29:
                    ((api.com.google.android.material.badge.BadgeDrawable) self).badgeCenterX = Float.intBitsToFloat(iA1);
                case 30:
                    return;
            }
        }
    }

    /** create(Landroid/content/Context;)Lcom/google/android/material/badge/BadgeDrawable; */
    public static Object create(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o6 = api.com.google.android.material.badge.BadgeDrawable.$allocate();
        i3 = api.com.google.android.material.badge.BadgeDrawable.DEFAULT_THEME_ATTR;
        i4 = api.com.google.android.material.badge.BadgeDrawable.DEFAULT_STYLE;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        o0 = o6;
        o1 = arg1;
        ((api.com.google.android.material.badge.BadgeDrawable) o0).$init(o1, i2, i3, i4, o5);
        return o6;
    }

    /** createFromResource(Landroid/content/Context;I)Lcom/google/android/material/badge/BadgeDrawable; */
    public static Object createFromResource(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o6 = api.com.google.android.material.badge.BadgeDrawable.$allocate();
        i3 = api.com.google.android.material.badge.BadgeDrawable.DEFAULT_THEME_ATTR;
        i4 = api.com.google.android.material.badge.BadgeDrawable.DEFAULT_STYLE;
        i5 = 0;
        o5 = null;
        o0 = o6;
        o1 = arg1;
        i2 = arg2;
        ((api.com.google.android.material.badge.BadgeDrawable) o0).$init(o1, i2, i3, i4, o5);
        return o6;
    }

    /** createFromSavedState(Landroid/content/Context;Lcom/google/android/material/badge/BadgeState$State;)Lcom/google/android/material/badge/BadgeDrawable; */
    public static Object createFromSavedState(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o6 = api.com.google.android.material.badge.BadgeDrawable.$allocate();
        i3 = api.com.google.android.material.badge.BadgeDrawable.DEFAULT_THEME_ATTR;
        i4 = api.com.google.android.material.badge.BadgeDrawable.DEFAULT_STYLE;
        i2 = 0;
        o2 = null;
        o0 = o6;
        o1 = arg1;
        o5 = arg2;
        ((api.com.google.android.material.badge.BadgeDrawable) o0).$init(o1, i2, i3, i4, o5);
        return o6;
    }

    /** drawText(Landroid/graphics/Canvas;)V */
    public static void drawText(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).getBadgeText();
        o2 = ((api.com.google.android.material.badge.BadgeDrawable) self).textDrawableHelper;
        o2 = ((api.com.google.android.material.internal.TextDrawableHelper) o2).getTextPaint();
        i3 = ((api.java.lang.String) o1).length();
        i4 = 0;
        o4 = null;
        ((api.android.graphics.Paint) o2).getTextBounds(o1, i4, i3, o0);
        i2 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeDrawable) self).badgeCenterX);
        i3 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeDrawable) self).badgeCenterY);
        i0 = ((api.android.graphics.Rect) o0).height();
        i0 = i0 / 2;
        i0 = Float.floatToRawIntBits((float) i0);
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i0));
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).textDrawableHelper;
        o0 = ((api.com.google.android.material.internal.TextDrawableHelper) o0).getTextPaint();
        ((api.android.graphics.Canvas) arg1).drawText(o1, Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), o0);
        return;
    }

    /** getBadgeText()Ljava/lang/String; */
    public static Object getBadgeText(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.badge.BadgeDrawable) self).getNumber();
                    i1 = ((api.com.google.android.material.badge.BadgeDrawable) self).maxBadgeNumber;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    o0 = ((api.com.google.android.material.badge.BadgeState) o0).getNumberLocale();
                    o0 = api.java.text.NumberFormat.getInstance(o0);
                    i1 = ((api.com.google.android.material.badge.BadgeDrawable) self).getNumber();
                    l1 = (long) i1;
                    o0 = ((api.java.text.NumberFormat) o0).format(l1);
                    return o0;
                case 2:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).contextRef;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.content.Context.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = "";
                    return o0;
                case 4:
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    o1 = ((api.com.google.android.material.badge.BadgeState) o1).getNumberLocale();
                    i2 = api.com.google.android.material.R$string.mtrl_exceed_max_badge_number_suffix;
                    o0 = ((api.android.content.Context) o0).getString(i2);
                    i2 = ((api.com.google.android.material.badge.BadgeDrawable) self).maxBadgeNumber;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = "+";
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o3};
                    o0 = api.java.lang.String.format(o1, o0, o2);
                    return o0;
            }
        }
    }

    /** getTotalHorizontalOffsetForState()I */
    public static int getTotalHorizontalOffsetForState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.badge.BadgeDrawable) self).hasNumber();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i0 = ((api.com.google.android.material.badge.BadgeState) o0).getHorizontalOffsetWithText();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i0 = ((api.com.google.android.material.badge.BadgeState) o0).getHorizontalOffsetWithoutText();
                case 3:
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i1 = ((api.com.google.android.material.badge.BadgeState) o1).offsetAlignmentMode;
                    i2 = 1;
                    if (i1 != i2) { block = 8; continue; }
                case 4:
                    i1 = ((api.com.google.android.material.badge.BadgeDrawable) self).hasNumber();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i1 = ((api.com.google.android.material.badge.BadgeState) o1).horizontalInsetWithText;
                    block = 7; continue;
                case 6:
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i1 = ((api.com.google.android.material.badge.BadgeState) o1).horizontalInset;
                case 7:
                    i0 = i0 + i1;
                case 8:
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i1 = ((api.com.google.android.material.badge.BadgeState) o1).getAdditionalHorizontalOffset();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** getTotalVerticalOffsetForState()I */
    public static int getTotalVerticalOffsetForState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.badge.BadgeDrawable) self).hasNumber();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i0 = ((api.com.google.android.material.badge.BadgeState) o0).getVerticalOffsetWithText();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i0 = ((api.com.google.android.material.badge.BadgeState) o0).getVerticalOffsetWithoutText();
                case 3:
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i1 = ((api.com.google.android.material.badge.BadgeState) o1).offsetAlignmentMode;
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeDrawable) self).halfBadgeHeight);
                    i1 = api.java.lang.Math.round(Float.intBitsToFloat(i1));
                    i0 = i0 - i1;
                case 5:
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i1 = ((api.com.google.android.material.badge.BadgeState) o1).getAdditionalVerticalOffset();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** onAlphaUpdated()V */
    public static void onAlphaUpdated(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).textDrawableHelper;
        o0 = ((api.com.google.android.material.internal.TextDrawableHelper) o0).getTextPaint();
        i1 = ((api.com.google.android.material.badge.BadgeDrawable) self).getAlpha();
        ((api.android.graphics.Paint) o0).setAlpha(i1);
        ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
        return;
    }

    /** onBackgroundColorUpdated()V */
    public static void onBackgroundColorUpdated(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i0 = ((api.com.google.android.material.badge.BadgeState) o0).getBackgroundColor();
                    o0 = api.android.content.res.ColorStateList.valueOf(i0);
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).shapeDrawable;
                    o1 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).getFillColor();
                    if (o1 == o0) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).shapeDrawable;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).setFillColor(o0);
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** onBadgeGravityUpdated()V */
    public static void onBadgeGravityUpdated(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).anchorViewRef;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).anchorViewRef;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).customBadgeParentRef;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.android.widget.FrameLayout.class);
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    ((api.com.google.android.material.badge.BadgeDrawable) self).updateBadgeCoordinates(o0, o1);
                case 6:
                    return;
            }
        }
    }

    /** onBadgeShapeAppearanceUpdated()V */
    public static void onBadgeShapeAppearanceUpdated(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).contextRef;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.content.Context.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).shapeDrawable;
                    o2 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i2 = ((api.com.google.android.material.badge.BadgeState) o2).hasNumber();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i2 = ((api.com.google.android.material.badge.BadgeState) o2).getBadgeWithTextShapeAppearanceResId();
                    block = 5; continue;
                case 4:
                    o2 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i2 = ((api.com.google.android.material.badge.BadgeState) o2).getBadgeShapeAppearanceResId();
                case 5:
                    o3 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i3 = ((api.com.google.android.material.badge.BadgeState) o3).hasNumber();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o3 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i3 = ((api.com.google.android.material.badge.BadgeState) o3).getBadgeWithTextShapeAppearanceOverlayResId();
                    block = 8; continue;
                case 7:
                    o3 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i3 = ((api.com.google.android.material.badge.BadgeState) o3).getBadgeShapeAppearanceOverlayResId();
                case 8:
                    o0 = api.com.google.android.material.shape.ShapeAppearanceModel.builder(o0, i2, i3);
                    o0 = ((api.com.google.android.material.shape.ShapeAppearanceModel$Builder) o0).build();
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o1).setShapeAppearanceModel(o0);
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                    return;
            }
        }
    }

    /** onBadgeTextAppearanceUpdated()V */
    public static void onBadgeTextAppearanceUpdated(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).contextRef;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.content.Context.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.google.android.material.resources.TextAppearance.$allocate();
                    o2 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i2 = ((api.com.google.android.material.badge.BadgeState) o2).getTextAppearanceResId();
                    ((api.com.google.android.material.resources.TextAppearance) o1).$init(o0, i2);
                    o2 = ((api.com.google.android.material.badge.BadgeDrawable) self).textDrawableHelper;
                    o2 = ((api.com.google.android.material.internal.TextDrawableHelper) o2).getTextAppearance();
                    if (o2 != o1) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = ((api.com.google.android.material.badge.BadgeDrawable) self).textDrawableHelper;
                    ((api.com.google.android.material.internal.TextDrawableHelper) o2).setTextAppearance(o1, o0);
                    ((api.com.google.android.material.badge.BadgeDrawable) self).onBadgeTextColorUpdated();
                    ((api.com.google.android.material.badge.BadgeDrawable) self).updateCenterAndBounds();
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                    return;
            }
        }
    }

    /** onBadgeTextColorUpdated()V */
    public static void onBadgeTextColorUpdated(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).textDrawableHelper;
        o0 = ((api.com.google.android.material.internal.TextDrawableHelper) o0).getTextPaint();
        o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        i1 = ((api.com.google.android.material.badge.BadgeState) o1).getBadgeTextColor();
        ((api.android.graphics.Paint) o0).setColor(i1);
        ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
        return;
    }

    /** onMaxCharacterCountUpdated()V */
    public static void onMaxCharacterCountUpdated(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.com.google.android.material.badge.BadgeDrawable) self).updateMaxBadgeNumber();
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).textDrawableHelper;
        i1 = 1;
        ((api.com.google.android.material.internal.TextDrawableHelper) o0).setTextWidthDirty(i1);
        ((api.com.google.android.material.badge.BadgeDrawable) self).updateCenterAndBounds();
        ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
        return;
    }

    /** onNumberUpdated()V */
    public static void onNumberUpdated(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).textDrawableHelper;
        i1 = 1;
        ((api.com.google.android.material.internal.TextDrawableHelper) o0).setTextWidthDirty(i1);
        ((api.com.google.android.material.badge.BadgeDrawable) self).onBadgeShapeAppearanceUpdated();
        ((api.com.google.android.material.badge.BadgeDrawable) self).updateCenterAndBounds();
        ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
        return;
    }

    /** onVisibilityUpdated()V */
    public static void onVisibilityUpdated(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i0 = ((api.com.google.android.material.badge.BadgeState) o0).isVisible();
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.drawable.Drawable) self).setVisible(i0, i1);
                    i1 = api.com.google.android.material.badge.BadgeUtils.USE_COMPAT_PARENT;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).getCustomBadgeParent();
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).getCustomBadgeParent();
                    o0 = ((api.android.view.View) o0).getParent();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    ((api.android.view.View) o0).invalidate();
                case 4:
                    return;
            }
        }
    }

    /** restoreState()V */
    public static void restoreState(Object self) throws Throwable {
        ((api.com.google.android.material.badge.BadgeDrawable) self).onBadgeShapeAppearanceUpdated();
        ((api.com.google.android.material.badge.BadgeDrawable) self).onBadgeTextAppearanceUpdated();
        ((api.com.google.android.material.badge.BadgeDrawable) self).onMaxCharacterCountUpdated();
        ((api.com.google.android.material.badge.BadgeDrawable) self).onNumberUpdated();
        ((api.com.google.android.material.badge.BadgeDrawable) self).onAlphaUpdated();
        ((api.com.google.android.material.badge.BadgeDrawable) self).onBackgroundColorUpdated();
        ((api.com.google.android.material.badge.BadgeDrawable) self).onBadgeTextColorUpdated();
        ((api.com.google.android.material.badge.BadgeDrawable) self).onBadgeGravityUpdated();
        ((api.com.google.android.material.badge.BadgeDrawable) self).updateCenterAndBounds();
        ((api.com.google.android.material.badge.BadgeDrawable) self).onVisibilityUpdated();
        return;
    }

    /** tryWrapAnchorInCompatParent(Landroid/view/View;)V */
    public static void tryWrapAnchorInCompatParent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getParent();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.android.view.View) o0).getId();
                    i2 = api.com.google.android.material.R$id.mtrl_anchor_parent;
                    if (i1 == i2) { block = 4; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).customBadgeParentRef;
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    if (o1 != o0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    api.com.google.android.material.badge.BadgeDrawable.updateAnchorParentToNotClip(arg1);
                    o1 = api.android.widget.FrameLayout.$allocate();
                    o2 = ((api.android.view.View) arg1).getContext();
                    ((api.android.widget.FrameLayout) o1).$init(o2);
                    i2 = api.com.google.android.material.R$id.mtrl_anchor_parent;
                    ((api.android.view.View) o1).setId(i2);
                    i2 = 0;
                    o2 = null;
                    ((api.android.view.ViewGroup) o1).setClipChildren(i2);
                    ((api.android.view.ViewGroup) o1).setClipToPadding(i2);
                    o2 = ((api.android.view.View) arg1).getLayoutParams();
                    ((api.android.view.View) o1).setLayoutParams(o2);
                    i2 = ((api.android.view.View) arg1).getWidth();
                    ((api.android.view.View) o1).setMinimumWidth(i2);
                    i2 = ((api.android.view.View) arg1).getHeight();
                    ((api.android.view.View) o1).setMinimumHeight(i2);
                    i2 = ((api.android.view.ViewGroup) o0).indexOfChild(arg1);
                    ((api.android.view.ViewGroup) o0).removeViewAt(i2);
                    o3 = api.android.widget.FrameLayout$LayoutParams.$allocate();
                    i4 = -1;
                    ((api.android.widget.FrameLayout$LayoutParams) o3).$init(i4, i4);
                    ((api.android.view.View) arg1).setLayoutParams(o3);
                    ((api.android.view.ViewGroup) o1).addView(arg1);
                    ((api.android.view.ViewGroup) o0).addView(o1, i2);
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(o1);
                    ((api.com.google.android.material.badge.BadgeDrawable) self).customBadgeParentRef = o0;
                    o0 = api.com.google.android.material.badge.BadgeDrawable$1.$allocate();
                    ((api.com.google.android.material.badge.BadgeDrawable$1) o0).$init(self, arg1, o1);
                    ((api.android.view.View) o1).post(o0);
                    return;
            }
        }
    }

    /** updateAnchorParentToNotClip(Landroid/view/View;)V */
    public static void updateAnchorParentToNotClip(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.android.view.View) arg1).getParent();
        arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
        i0 = 0;
        o0 = null;
        ((api.android.view.ViewGroup) arg1).setClipChildren(i0);
        ((api.android.view.ViewGroup) arg1).setClipToPadding(i0);
        return;
    }

    /** updateCenterAndBounds()V */
    public static void updateCenterAndBounds(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).contextRef;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.content.Context.class);
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).anchorViewRef;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    block = 3; continue;
                case 2:
                    o1 = o2;
                case 3:
                    if (o0 == null) { block = 17; continue; }
                case 4:
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    block = 17; continue;
                case 6:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    o3 = ((api.com.google.android.material.badge.BadgeDrawable) self).badgeBounds;
                    ((api.android.graphics.Rect) o0).set(o3);
                    o3 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o3).$init();
                    ((api.android.view.View) o1).getDrawingRect(o3);
                    o4 = ((api.com.google.android.material.badge.BadgeDrawable) self).customBadgeParentRef;
                    if (o4 == null) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.lang.ref.Reference) o4).get();
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup.class);
                case 8:
                    if (o2 != null) { block = 10; continue; }
                case 9:
                    i4 = api.com.google.android.material.badge.BadgeUtils.USE_COMPAT_PARENT;
                    if (i4 == 0) { block = 13; continue; }
                case 10:
                    if (o2 != null) { block = 12; continue; }
                case 11:
                    o2 = ((api.android.view.View) o1).getParent();
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup.class);
                case 12:
                    ((api.android.view.ViewGroup) o2).offsetDescendantRectToMyCoords(o1, o3);
                case 13:
                    ((api.com.google.android.material.badge.BadgeDrawable) self).calculateCenterAndBounds(o3, o1);
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).badgeBounds;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeDrawable) self).badgeCenterX);
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeDrawable) self).badgeCenterY);
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeDrawable) self).halfBadgeWidth);
                    i5 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeDrawable) self).halfBadgeHeight);
                    api.com.google.android.material.badge.BadgeUtils.updateBadgeBounds(o1, Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.badge.BadgeDrawable) self).cornerRadius);
                    i2 = -1082130432;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    o2 = ((api.com.google.android.material.badge.BadgeDrawable) self).shapeDrawable;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o2).setCornerSize(Float.intBitsToFloat(i1));
                case 15:
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).badgeBounds;
                    i0 = ((api.android.graphics.Rect) o0).$equals(o1);
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).shapeDrawable;
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).badgeBounds;
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(o1);
                case 17:
                    return;
            }
        }
    }

    /** updateMaxBadgeNumber()V */
    public static void updateMaxBadgeNumber(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        i0 = ((api.com.google.android.material.badge.BadgeDrawable) self).getMaxCharacterCount();
        l0 = Double.doubleToRawLongBits((double) i0);
        l2 = 4607182418800017408L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(l2));
        l2 = 4621819117588971520L;
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l2), Double.longBitsToDouble(l0)));
        i0 = (int) Double.longBitsToDouble(l0);
        i0 = i0 + -1;
        ((api.com.google.android.material.badge.BadgeDrawable) self).maxBadgeNumber = i0;
        return;
    }

    /** clearNumber()V */
    public static void clearNumber(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.badge.BadgeDrawable) self).hasNumber();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    ((api.com.google.android.material.badge.BadgeState) o0).clearNumber();
                    ((api.com.google.android.material.badge.BadgeDrawable) self).onNumberUpdated();
                case 2:
                    return;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i0 = ((api.android.graphics.Rect) o0).isEmpty();
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.badge.BadgeDrawable) self).getAlpha();
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    i0 = ((api.android.graphics.drawable.Drawable) self).isVisible();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).shapeDrawable;
                    ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).draw(arg1);
                    i0 = ((api.com.google.android.material.badge.BadgeDrawable) self).hasNumber();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.badge.BadgeDrawable) self).drawText(arg1);
                case 6:
                    return;
            }
        }
    }

    /** getAdditionalHorizontalOffset()I */
    public static int getAdditionalHorizontalOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        i0 = ((api.com.google.android.material.badge.BadgeState) o0).getAdditionalHorizontalOffset();
        return i0;
    }

    /** getAdditionalVerticalOffset()I */
    public static int getAdditionalVerticalOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        i0 = ((api.com.google.android.material.badge.BadgeState) o0).getAdditionalVerticalOffset();
        return i0;
    }

    /** getAlpha()I */
    public static int getAlpha(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        i0 = ((api.com.google.android.material.badge.BadgeState) o0).getAlpha();
        return i0;
    }

    /** getBackgroundColor()I */
    public static int getBackgroundColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).shapeDrawable;
        o0 = ((api.com.google.android.material.shape.MaterialShapeDrawable) o0).getFillColor();
        i0 = ((api.android.content.res.ColorStateList) o0).getDefaultColor();
        return i0;
    }

    /** getBadgeGravity()I */
    public static int getBadgeGravity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        i0 = ((api.com.google.android.material.badge.BadgeState) o0).getBadgeGravity();
        return i0;
    }

    /** getBadgeNumberLocale()Ljava/util/Locale; */
    public static Object getBadgeNumberLocale(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        o0 = ((api.com.google.android.material.badge.BadgeState) o0).getNumberLocale();
        return o0;
    }

    /** getBadgeTextColor()I */
    public static int getBadgeTextColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).textDrawableHelper;
        o0 = ((api.com.google.android.material.internal.TextDrawableHelper) o0).getTextPaint();
        i0 = ((api.android.graphics.Paint) o0).getColor();
        return i0;
    }

    /** getContentDescription()Ljava/lang/CharSequence; */
    public static Object getContentDescription(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.drawable.Drawable) self).isVisible();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = ((api.com.google.android.material.badge.BadgeDrawable) self).hasNumber();
                    if (i0 == 0) { block = 10; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i0 = ((api.com.google.android.material.badge.BadgeState) o0).getContentDescriptionQuantityStrings();
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).contextRef;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.content.Context.class);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    i1 = ((api.com.google.android.material.badge.BadgeDrawable) self).getNumber();
                    i2 = ((api.com.google.android.material.badge.BadgeDrawable) self).maxBadgeNumber;
                    if (i1 > i2) { block = 8; continue; }
                case 7:
                    o0 = ((api.android.content.Context) o0).getResources();
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i1 = ((api.com.google.android.material.badge.BadgeState) o1).getContentDescriptionQuantityStrings();
                    i2 = ((api.com.google.android.material.badge.BadgeDrawable) self).getNumber();
                    i3 = ((api.com.google.android.material.badge.BadgeDrawable) self).getNumber();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    o0 = ((api.android.content.res.Resources) o0).getQuantityString(i1, i2, o3);
                    return o0;
                case 8:
                    o1 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i1 = ((api.com.google.android.material.badge.BadgeState) o1).getContentDescriptionExceedsMaxBadgeNumberStringResource();
                    i2 = ((api.com.google.android.material.badge.BadgeDrawable) self).maxBadgeNumber;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o0 = ((api.android.content.Context) o0).getString(i1, o2);
                    return o0;
                case 9:
                    return o1;
                case 10:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    o0 = ((api.com.google.android.material.badge.BadgeState) o0).getContentDescriptionNumberless();
                    return o0;
            }
        }
    }

    /** getCustomBadgeParent()Landroid/widget/FrameLayout; */
    public static Object getCustomBadgeParent(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).customBadgeParentRef;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.widget.FrameLayout.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getHorizontalOffset()I */
    public static int getHorizontalOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        i0 = ((api.com.google.android.material.badge.BadgeState) o0).getHorizontalOffsetWithoutText();
        return i0;
    }

    /** getHorizontalOffsetWithText()I */
    public static int getHorizontalOffsetWithText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        i0 = ((api.com.google.android.material.badge.BadgeState) o0).getHorizontalOffsetWithText();
        return i0;
    }

    /** getHorizontalOffsetWithoutText()I */
    public static int getHorizontalOffsetWithoutText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        i0 = ((api.com.google.android.material.badge.BadgeState) o0).getHorizontalOffsetWithoutText();
        return i0;
    }

    /** getIntrinsicHeight()I */
    public static int getIntrinsicHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).badgeBounds;
        i0 = ((api.android.graphics.Rect) o0).height();
        return i0;
    }

    /** getIntrinsicWidth()I */
    public static int getIntrinsicWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).badgeBounds;
        i0 = ((api.android.graphics.Rect) o0).width();
        return i0;
    }

    /** getMaxCharacterCount()I */
    public static int getMaxCharacterCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        i0 = ((api.com.google.android.material.badge.BadgeState) o0).getMaxCharacterCount();
        return i0;
    }

    /** getNumber()I */
    public static int getNumber(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.badge.BadgeDrawable) self).hasNumber();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i0 = ((api.com.google.android.material.badge.BadgeState) o0).getNumber();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getOpacity()I */
    public static int getOpacity(Object self) throws Throwable {
        int i0 = 0;
        i0 = -3;
        return i0;
    }

    /** getSavedState()Lcom/google/android/material/badge/BadgeState$State; */
    public static Object getSavedState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        o0 = ((api.com.google.android.material.badge.BadgeState) o0).getOverridingState();
        return o0;
    }

    /** getVerticalOffset()I */
    public static int getVerticalOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        i0 = ((api.com.google.android.material.badge.BadgeState) o0).getVerticalOffsetWithoutText();
        return i0;
    }

    /** getVerticalOffsetWithText()I */
    public static int getVerticalOffsetWithText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        i0 = ((api.com.google.android.material.badge.BadgeState) o0).getVerticalOffsetWithText();
        return i0;
    }

    /** getVerticalOffsetWithoutText()I */
    public static int getVerticalOffsetWithoutText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        i0 = ((api.com.google.android.material.badge.BadgeState) o0).getVerticalOffsetWithoutText();
        return i0;
    }

    /** hasNumber()Z */
    public static int hasNumber(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        i0 = ((api.com.google.android.material.badge.BadgeState) o0).hasNumber();
        return i0;
    }

    /** isStateful()Z */
    public static int isStateful(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** onStateChange([I)Z */
    public static int onStateChange(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.android.graphics.drawable.Drawable) self).$parent$onStateChange(arg1);
        return iA1;
    }

    /** onTextSizeChange()V */
    public static void onTextSizeChange(Object self) throws Throwable {
        ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
        return;
    }

    /** setAdditionalHorizontalOffset(I)V */
    public static void setAdditionalHorizontalOffset(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        ((api.com.google.android.material.badge.BadgeState) o0).setAdditionalHorizontalOffset(arg1);
        ((api.com.google.android.material.badge.BadgeDrawable) self).updateCenterAndBounds();
        return;
    }

    /** setAdditionalVerticalOffset(I)V */
    public static void setAdditionalVerticalOffset(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        ((api.com.google.android.material.badge.BadgeState) o0).setAdditionalVerticalOffset(arg1);
        ((api.com.google.android.material.badge.BadgeDrawable) self).updateCenterAndBounds();
        return;
    }

    /** setAlpha(I)V */
    public static void setAlpha(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        ((api.com.google.android.material.badge.BadgeState) o0).setAlpha(arg1);
        ((api.com.google.android.material.badge.BadgeDrawable) self).onAlphaUpdated();
        return;
    }

    /** setBackgroundColor(I)V */
    public static void setBackgroundColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        ((api.com.google.android.material.badge.BadgeState) o0).setBackgroundColor(arg1);
        ((api.com.google.android.material.badge.BadgeDrawable) self).onBackgroundColorUpdated();
        return;
    }

    /** setBadgeGravity(I)V */
    public static void setBadgeGravity(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i0 = ((api.com.google.android.material.badge.BadgeState) o0).getBadgeGravity();
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    ((api.com.google.android.material.badge.BadgeState) o0).setBadgeGravity(arg1);
                    ((api.com.google.android.material.badge.BadgeDrawable) self).onBadgeGravityUpdated();
                case 2:
                    return;
            }
        }
    }

    /** setBadgeNumberLocale(Ljava/util/Locale;)V */
    public static void setBadgeNumberLocale(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    o0 = ((api.com.google.android.material.badge.BadgeState) o0).getNumberLocale();
                    i0 = ((api.java.util.Locale) arg1).$equals(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    ((api.com.google.android.material.badge.BadgeState) o0).setNumberLocale(arg1);
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                case 2:
                    return;
            }
        }
    }

    /** setBadgeTextColor(I)V */
    public static void setBadgeTextColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).textDrawableHelper;
                    o0 = ((api.com.google.android.material.internal.TextDrawableHelper) o0).getTextPaint();
                    i0 = ((api.android.graphics.Paint) o0).getColor();
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    ((api.com.google.android.material.badge.BadgeState) o0).setBadgeTextColor(arg1);
                    ((api.com.google.android.material.badge.BadgeDrawable) self).onBadgeTextColorUpdated();
                case 2:
                    return;
            }
        }
    }

    /** setBadgeWithTextShapeAppearance(I)V */
    public static void setBadgeWithTextShapeAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        ((api.com.google.android.material.badge.BadgeState) o0).setBadgeWithTextShapeAppearanceResId(arg1);
        ((api.com.google.android.material.badge.BadgeDrawable) self).onBadgeShapeAppearanceUpdated();
        return;
    }

    /** setBadgeWithTextShapeAppearanceOverlay(I)V */
    public static void setBadgeWithTextShapeAppearanceOverlay(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        ((api.com.google.android.material.badge.BadgeState) o0).setBadgeWithTextShapeAppearanceOverlayResId(arg1);
        ((api.com.google.android.material.badge.BadgeDrawable) self).onBadgeShapeAppearanceUpdated();
        return;
    }

    /** setBadgeWithoutTextShapeAppearance(I)V */
    public static void setBadgeWithoutTextShapeAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        ((api.com.google.android.material.badge.BadgeState) o0).setBadgeShapeAppearanceResId(arg1);
        ((api.com.google.android.material.badge.BadgeDrawable) self).onBadgeShapeAppearanceUpdated();
        return;
    }

    /** setBadgeWithoutTextShapeAppearanceOverlay(I)V */
    public static void setBadgeWithoutTextShapeAppearanceOverlay(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        ((api.com.google.android.material.badge.BadgeState) o0).setBadgeShapeAppearanceOverlayResId(arg1);
        ((api.com.google.android.material.badge.BadgeDrawable) self).onBadgeShapeAppearanceUpdated();
        return;
    }

    /** setColorFilter(Landroid/graphics/ColorFilter;)V */
    public static void setColorFilter(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setContentDescriptionExceedsMaxBadgeNumberStringResource(I)V */
    public static void setContentDescriptionExceedsMaxBadgeNumberStringResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        ((api.com.google.android.material.badge.BadgeState) o0).setContentDescriptionExceedsMaxBadgeNumberStringResource(arg1);
        return;
    }

    /** setContentDescriptionNumberless(Ljava/lang/CharSequence;)V */
    public static void setContentDescriptionNumberless(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        ((api.com.google.android.material.badge.BadgeState) o0).setContentDescriptionNumberless(arg1);
        return;
    }

    /** setContentDescriptionQuantityStringsResource(I)V */
    public static void setContentDescriptionQuantityStringsResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        ((api.com.google.android.material.badge.BadgeState) o0).setContentDescriptionQuantityStringsResource(arg1);
        return;
    }

    /** setHorizontalOffset(I)V */
    public static void setHorizontalOffset(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.badge.BadgeDrawable) self).setHorizontalOffsetWithoutText(arg1);
        ((api.com.google.android.material.badge.BadgeDrawable) self).setHorizontalOffsetWithText(arg1);
        return;
    }

    /** setHorizontalOffsetWithText(I)V */
    public static void setHorizontalOffsetWithText(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        ((api.com.google.android.material.badge.BadgeState) o0).setHorizontalOffsetWithText(arg1);
        ((api.com.google.android.material.badge.BadgeDrawable) self).updateCenterAndBounds();
        return;
    }

    /** setHorizontalOffsetWithoutText(I)V */
    public static void setHorizontalOffsetWithoutText(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        ((api.com.google.android.material.badge.BadgeState) o0).setHorizontalOffsetWithoutText(arg1);
        ((api.com.google.android.material.badge.BadgeDrawable) self).updateCenterAndBounds();
        return;
    }

    /** setMaxCharacterCount(I)V */
    public static void setMaxCharacterCount(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i0 = ((api.com.google.android.material.badge.BadgeState) o0).getMaxCharacterCount();
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    ((api.com.google.android.material.badge.BadgeState) o0).setMaxCharacterCount(arg1);
                    ((api.com.google.android.material.badge.BadgeDrawable) self).onMaxCharacterCountUpdated();
                case 2:
                    return;
            }
        }
    }

    /** setNumber(I)V */
    public static void setNumber(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    arg1 = api.java.lang.Math.max(i0, arg1);
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    i0 = ((api.com.google.android.material.badge.BadgeState) o0).getNumber();
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
                    ((api.com.google.android.material.badge.BadgeState) o0).setNumber(arg1);
                    ((api.com.google.android.material.badge.BadgeDrawable) self).onNumberUpdated();
                case 2:
                    return;
            }
        }
    }

    /** setTextAppearance(I)V */
    public static void setTextAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        ((api.com.google.android.material.badge.BadgeState) o0).setTextAppearanceResId(arg1);
        ((api.com.google.android.material.badge.BadgeDrawable) self).onBadgeTextAppearanceUpdated();
        return;
    }

    /** setVerticalOffset(I)V */
    public static void setVerticalOffset(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.badge.BadgeDrawable) self).setVerticalOffsetWithoutText(arg1);
        ((api.com.google.android.material.badge.BadgeDrawable) self).setVerticalOffsetWithText(arg1);
        return;
    }

    /** setVerticalOffsetWithText(I)V */
    public static void setVerticalOffsetWithText(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        ((api.com.google.android.material.badge.BadgeState) o0).setVerticalOffsetWithText(arg1);
        ((api.com.google.android.material.badge.BadgeDrawable) self).updateCenterAndBounds();
        return;
    }

    /** setVerticalOffsetWithoutText(I)V */
    public static void setVerticalOffsetWithoutText(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        ((api.com.google.android.material.badge.BadgeState) o0).setVerticalOffsetWithoutText(arg1);
        ((api.com.google.android.material.badge.BadgeDrawable) self).updateCenterAndBounds();
        return;
    }

    /** setVisible(Z)V */
    public static void setVisible(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeDrawable) self).state;
        ((api.com.google.android.material.badge.BadgeState) o0).setVisible(arg1);
        ((api.com.google.android.material.badge.BadgeDrawable) self).onVisibilityUpdated();
        return;
    }

    /** updateBadgeCoordinates(Landroid/view/View;)V */
    public static void updateBadgeCoordinates(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.badge.BadgeDrawable) self).updateBadgeCoordinates(arg1, o0);
        return;
    }

    /** updateBadgeCoordinates(Landroid/view/View;Landroid/view/ViewGroup;)V */
    public static void updateBadgeCoordinates$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.android.widget.FrameLayout ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.FrameLayout.class);
                    ((api.com.google.android.material.badge.BadgeDrawable) self).updateBadgeCoordinates(arg1, arg2);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "customBadgeParent must be a FrameLayout";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** updateBadgeCoordinates(Landroid/view/View;Landroid/widget/FrameLayout;)V */
    public static void updateBadgeCoordinates$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(arg1);
                    ((api.com.google.android.material.badge.BadgeDrawable) self).anchorViewRef = o0;
                    i0 = api.com.google.android.material.badge.BadgeUtils.USE_COMPAT_PARENT;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.badge.BadgeDrawable) self).tryWrapAnchorInCompatParent(arg1);
                    block = 4; continue;
                case 3:
                    o1 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o1).$init(arg2);
                    ((api.com.google.android.material.badge.BadgeDrawable) self).customBadgeParentRef = o1;
                case 4:
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    api.com.google.android.material.badge.BadgeDrawable.updateAnchorParentToNotClip(arg1);
                case 6:
                    ((api.com.google.android.material.badge.BadgeDrawable) self).updateCenterAndBounds();
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                    return;
            }
        }
    }
}
