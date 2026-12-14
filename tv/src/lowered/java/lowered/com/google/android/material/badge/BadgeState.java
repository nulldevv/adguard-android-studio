package lowered.com.google.android.material.badge;

/** com.google.android.material.badge.BadgeState */
public final class BadgeState {
    public static final String BADGE_RESOURCE_TAG = "badge";
    public static final int DEFAULT_MAX_BADGE_CHARACTER_COUNT = 4;
    public float badgeHeight;
    public float badgeRadius;
    public float badgeWidePadding;
    public float badgeWidth;
    public float badgeWithTextHeight;
    public float badgeWithTextRadius;
    public float badgeWithTextWidth;
    /** Lcom/google/android/material/badge/BadgeState$State; */
    public Object currentState;
    public int horizontalInset;
    public int horizontalInsetWithText;
    public int offsetAlignmentMode;
    /** Lcom/google/android/material/badge/BadgeState$State; */
    public Object overridingState;

    /** <init>(Landroid/content/Context;IIILcom/google/android/material/badge/BadgeState$State;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o3 = null, oA2 = null, oA3 = null, oA4 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.com.google.android.material.badge.BadgeState$State.$allocate();
                    ((api.com.google.android.material.badge.BadgeState$State) o0).$init();
                    ((api.com.google.android.material.badge.BadgeState) self).currentState = o0;
                    if (arg5 != null) { block = 2; continue; }
                case 1:
                    arg5 = api.com.google.android.material.badge.BadgeState$State.$allocate();
                    ((api.com.google.android.material.badge.BadgeState$State) arg5).$init();
                case 2:
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    api.com.google.android.material.badge.BadgeState$State.access$002(arg5, arg2);
                case 4:
                    arg2 = api.com.google.android.material.badge.BadgeState$State.access$000(arg5);
                    oA2 = ((api.com.google.android.material.badge.BadgeState) self).generateTypedArray(arg1, arg2, arg3, arg4);
                    oA3 = ((api.android.content.Context) arg1).getResources();
                    arg4 = api.com.google.android.material.R$styleable.Badge_badgeRadius;
                    i1 = -1;
                    arg4 = ((api.android.content.res.TypedArray) oA2).getDimensionPixelSize(arg4, i1);
                    arg4 = Float.floatToRawIntBits((float) arg4);
                    ((api.com.google.android.material.badge.BadgeState) self).badgeRadius = Float.intBitsToFloat(arg4);
                    arg4 = api.com.google.android.material.R$styleable.Badge_badgeWidePadding;
                    i2 = api.com.google.android.material.R$dimen.mtrl_badge_long_text_horizontal_padding;
                    i2 = ((api.android.content.res.Resources) oA3).getDimensionPixelSize(i2);
                    arg4 = ((api.android.content.res.TypedArray) oA2).getDimensionPixelSize(arg4, i2);
                    arg4 = Float.floatToRawIntBits((float) arg4);
                    ((api.com.google.android.material.badge.BadgeState) self).badgeWidePadding = Float.intBitsToFloat(arg4);
                    oA4 = ((api.android.content.Context) arg1).getResources();
                    i2 = api.com.google.android.material.R$dimen.mtrl_badge_horizontal_edge_offset;
                    arg4 = ((api.android.content.res.Resources) oA4).getDimensionPixelSize(i2);
                    ((api.com.google.android.material.badge.BadgeState) self).horizontalInset = arg4;
                    oA4 = ((api.android.content.Context) arg1).getResources();
                    i2 = api.com.google.android.material.R$dimen.mtrl_badge_text_horizontal_edge_offset;
                    arg4 = ((api.android.content.res.Resources) oA4).getDimensionPixelSize(i2);
                    ((api.com.google.android.material.badge.BadgeState) self).horizontalInsetWithText = arg4;
                    arg4 = api.com.google.android.material.R$styleable.Badge_badgeWithTextRadius;
                    arg4 = ((api.android.content.res.TypedArray) oA2).getDimensionPixelSize(arg4, i1);
                    arg4 = Float.floatToRawIntBits((float) arg4);
                    ((api.com.google.android.material.badge.BadgeState) self).badgeWithTextRadius = Float.intBitsToFloat(arg4);
                    arg4 = api.com.google.android.material.R$styleable.Badge_badgeWidth;
                    i2 = api.com.google.android.material.R$dimen.m3_badge_size;
                    i2 = Float.floatToRawIntBits(((api.android.content.res.Resources) oA3).getDimension(i2));
                    arg4 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) oA2).getDimension(arg4, Float.intBitsToFloat(i2)));
                    ((api.com.google.android.material.badge.BadgeState) self).badgeWidth = Float.intBitsToFloat(arg4);
                    arg4 = api.com.google.android.material.R$styleable.Badge_badgeWithTextWidth;
                    i2 = api.com.google.android.material.R$dimen.m3_badge_with_text_size;
                    i2 = Float.floatToRawIntBits(((api.android.content.res.Resources) oA3).getDimension(i2));
                    arg4 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) oA2).getDimension(arg4, Float.intBitsToFloat(i2)));
                    ((api.com.google.android.material.badge.BadgeState) self).badgeWithTextWidth = Float.intBitsToFloat(arg4);
                    arg4 = api.com.google.android.material.R$styleable.Badge_badgeHeight;
                    i2 = api.com.google.android.material.R$dimen.m3_badge_size;
                    i2 = Float.floatToRawIntBits(((api.android.content.res.Resources) oA3).getDimension(i2));
                    arg4 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) oA2).getDimension(arg4, Float.intBitsToFloat(i2)));
                    ((api.com.google.android.material.badge.BadgeState) self).badgeHeight = Float.intBitsToFloat(arg4);
                    arg4 = api.com.google.android.material.R$styleable.Badge_badgeWithTextHeight;
                    i2 = api.com.google.android.material.R$dimen.m3_badge_with_text_size;
                    arg3 = Float.floatToRawIntBits(((api.android.content.res.Resources) oA3).getDimension(i2));
                    arg3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) oA2).getDimension(arg4, Float.intBitsToFloat(arg3)));
                    ((api.com.google.android.material.badge.BadgeState) self).badgeWithTextHeight = Float.intBitsToFloat(arg3);
                    arg3 = api.com.google.android.material.R$styleable.Badge_offsetAlignmentMode;
                    arg4 = 1;
                    arg3 = ((api.android.content.res.TypedArray) oA2).getInt(arg3, arg4);
                    ((api.com.google.android.material.badge.BadgeState) self).offsetAlignmentMode = arg3;
                    arg3 = api.com.google.android.material.badge.BadgeState$State.access$100(arg5);
                    i2 = -2;
                    if (arg3 != i2) { block = 6; continue; }
                case 5:
                    arg3 = 255;
                    block = 7; continue;
                case 6:
                    arg3 = api.com.google.android.material.badge.BadgeState$State.access$100(arg5);
                case 7:
                    api.com.google.android.material.badge.BadgeState$State.access$102(o0, arg3);
                    oA3 = api.com.google.android.material.badge.BadgeState$State.access$200(arg5);
                    if (oA3 != null) { block = 9; continue; }
                case 8:
                    arg3 = api.com.google.android.material.R$string.mtrl_badge_numberless_content_description;
                    oA3 = ((api.android.content.Context) arg1).getString(arg3);
                    block = 10; continue;
                case 9:
                    oA3 = api.com.google.android.material.badge.BadgeState$State.access$200(arg5);
                case 10:
                    api.com.google.android.material.badge.BadgeState$State.access$202(o0, oA3);
                    arg3 = api.com.google.android.material.badge.BadgeState$State.access$300(arg5);
                    if (arg3 != 0) { block = 12; continue; }
                case 11:
                    arg3 = api.com.google.android.material.R$plurals.mtrl_badge_content_description;
                    block = 13; continue;
                case 12:
                    arg3 = api.com.google.android.material.badge.BadgeState$State.access$300(arg5);
                case 13:
                    api.com.google.android.material.badge.BadgeState$State.access$302(o0, arg3);
                    arg3 = api.com.google.android.material.badge.BadgeState$State.access$400(arg5);
                    if (arg3 != 0) { block = 15; continue; }
                case 14:
                    arg3 = api.com.google.android.material.R$string.mtrl_exceed_max_badge_number_content_description;
                    block = 16; continue;
                case 15:
                    arg3 = api.com.google.android.material.badge.BadgeState$State.access$400(arg5);
                case 16:
                    api.com.google.android.material.badge.BadgeState$State.access$402(o0, arg3);
                    oA3 = api.com.google.android.material.badge.BadgeState$State.access$500(arg5);
                    i3 = 0;
                    o3 = null;
                    if (oA3 == null) { block = 20; continue; }
                case 17:
                    oA3 = api.com.google.android.material.badge.BadgeState$State.access$500(arg5);
                    arg3 = ((api.java.lang.Boolean) oA3).booleanValue();
                    if (arg3 == 0) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    arg4 = i3;
                case 20:
                    oA3 = api.java.lang.Boolean.valueOf(arg4);
                    api.com.google.android.material.badge.BadgeState$State.access$502(o0, oA3);
                    arg3 = api.com.google.android.material.badge.BadgeState$State.access$600(arg5);
                    if (arg3 != i2) { block = 22; continue; }
                case 21:
                    arg3 = api.com.google.android.material.R$styleable.Badge_maxCharacterCount;
                    arg4 = 4;
                    arg3 = ((api.android.content.res.TypedArray) oA2).getInt(arg3, arg4);
                    block = 23; continue;
                case 22:
                    arg3 = api.com.google.android.material.badge.BadgeState$State.access$600(arg5);
                case 23:
                    api.com.google.android.material.badge.BadgeState$State.access$602(o0, arg3);
                    arg3 = api.com.google.android.material.badge.BadgeState$State.access$700(arg5);
                    if (arg3 == i2) { block = 25; continue; }
                case 24:
                    arg3 = api.com.google.android.material.badge.BadgeState$State.access$700(arg5);
                    api.com.google.android.material.badge.BadgeState$State.access$702(o0, arg3);
                    block = 28; continue;
                case 25:
                    arg3 = api.com.google.android.material.R$styleable.Badge_number;
                    arg3 = ((api.android.content.res.TypedArray) oA2).hasValue(arg3);
                    if (arg3 == 0) { block = 27; continue; }
                case 26:
                    arg3 = api.com.google.android.material.R$styleable.Badge_number;
                    arg3 = ((api.android.content.res.TypedArray) oA2).getInt(arg3, i3);
                    api.com.google.android.material.badge.BadgeState$State.access$702(o0, arg3);
                    block = 28; continue;
                case 27:
                    api.com.google.android.material.badge.BadgeState$State.access$702(o0, i1);
                case 28:
                    oA3 = api.com.google.android.material.badge.BadgeState$State.access$800(arg5);
                    if (oA3 != null) { block = 30; continue; }
                case 29:
                    arg3 = api.com.google.android.material.R$styleable.Badge_badgeShapeAppearance;
                    arg4 = api.com.google.android.material.R$style.ShapeAppearance_M3_Sys_Shape_Corner_Full;
                    arg3 = ((api.android.content.res.TypedArray) oA2).getResourceId(arg3, arg4);
                    block = 31; continue;
                case 30:
                    oA3 = api.com.google.android.material.badge.BadgeState$State.access$800(arg5);
                    arg3 = ((api.java.lang.Integer) oA3).intValue();
                case 31:
                    oA3 = api.java.lang.Integer.valueOf(arg3);
                    api.com.google.android.material.badge.BadgeState$State.access$802(o0, oA3);
                    oA3 = api.com.google.android.material.badge.BadgeState$State.access$900(arg5);
                    if (oA3 != null) { block = 33; continue; }
                case 32:
                    arg3 = api.com.google.android.material.R$styleable.Badge_badgeShapeAppearanceOverlay;
                    arg3 = ((api.android.content.res.TypedArray) oA2).getResourceId(arg3, i3);
                    block = 34; continue;
                case 33:
                    oA3 = api.com.google.android.material.badge.BadgeState$State.access$900(arg5);
                    arg3 = ((api.java.lang.Integer) oA3).intValue();
                case 34:
                    oA3 = api.java.lang.Integer.valueOf(arg3);
                    api.com.google.android.material.badge.BadgeState$State.access$902(o0, oA3);
                    oA3 = api.com.google.android.material.badge.BadgeState$State.access$1000(arg5);
                    if (oA3 != null) { block = 36; continue; }
                case 35:
                    arg3 = api.com.google.android.material.R$styleable.Badge_badgeWithTextShapeAppearance;
                    arg4 = api.com.google.android.material.R$style.ShapeAppearance_M3_Sys_Shape_Corner_Full;
                    arg3 = ((api.android.content.res.TypedArray) oA2).getResourceId(arg3, arg4);
                    block = 37; continue;
                case 36:
                    oA3 = api.com.google.android.material.badge.BadgeState$State.access$1000(arg5);
                    arg3 = ((api.java.lang.Integer) oA3).intValue();
                case 37:
                    oA3 = api.java.lang.Integer.valueOf(arg3);
                    api.com.google.android.material.badge.BadgeState$State.access$1002(o0, oA3);
                    oA3 = api.com.google.android.material.badge.BadgeState$State.access$1100(arg5);
                    if (oA3 != null) { block = 39; continue; }
                case 38:
                    arg3 = api.com.google.android.material.R$styleable.Badge_badgeWithTextShapeAppearanceOverlay;
                    arg3 = ((api.android.content.res.TypedArray) oA2).getResourceId(arg3, i3);
                    block = 40; continue;
                case 39:
                    oA3 = api.com.google.android.material.badge.BadgeState$State.access$1100(arg5);
                    arg3 = ((api.java.lang.Integer) oA3).intValue();
                case 40:
                    oA3 = api.java.lang.Integer.valueOf(arg3);
                    api.com.google.android.material.badge.BadgeState$State.access$1102(o0, oA3);
                    oA3 = api.com.google.android.material.badge.BadgeState$State.access$1200(arg5);
                    if (oA3 != null) { block = 42; continue; }
                case 41:
                    arg3 = api.com.google.android.material.R$styleable.Badge_backgroundColor;
                    arg3 = api.com.google.android.material.badge.BadgeState.readColorFromAttributes(arg1, oA2, arg3);
                    block = 43; continue;
                case 42:
                    oA3 = api.com.google.android.material.badge.BadgeState$State.access$1200(arg5);
                    arg3 = ((api.java.lang.Integer) oA3).intValue();
                case 43:
                    oA3 = api.java.lang.Integer.valueOf(arg3);
                    api.com.google.android.material.badge.BadgeState$State.access$1202(o0, oA3);
                    oA3 = api.com.google.android.material.badge.BadgeState$State.access$1300(arg5);
                    if (oA3 != null) { block = 45; continue; }
                case 44:
                    arg3 = api.com.google.android.material.R$styleable.Badge_badgeTextAppearance;
                    arg4 = api.com.google.android.material.R$style.TextAppearance_MaterialComponents_Badge;
                    arg3 = ((api.android.content.res.TypedArray) oA2).getResourceId(arg3, arg4);
                    block = 46; continue;
                case 45:
                    oA3 = api.com.google.android.material.badge.BadgeState$State.access$1300(arg5);
                    arg3 = ((api.java.lang.Integer) oA3).intValue();
                case 46:
                    oA3 = api.java.lang.Integer.valueOf(arg3);
                    api.com.google.android.material.badge.BadgeState$State.access$1302(o0, oA3);
                    oA3 = api.com.google.android.material.badge.BadgeState$State.access$1400(arg5);
                    if (oA3 == null) { block = 48; continue; }
                case 47:
                    arg1 = api.com.google.android.material.badge.BadgeState$State.access$1400(arg5);
                    api.com.google.android.material.badge.BadgeState$State.access$1402(o0, arg1);
                    block = 51; continue;
                case 48:
                    arg3 = api.com.google.android.material.R$styleable.Badge_badgeTextColor;
                    arg3 = ((api.android.content.res.TypedArray) oA2).hasValue(arg3);
                    if (arg3 == 0) { block = 50; continue; }
                case 49:
                    arg3 = api.com.google.android.material.R$styleable.Badge_badgeTextColor;
                    iA1 = api.com.google.android.material.badge.BadgeState.readColorFromAttributes(arg1, oA2, arg3);
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    api.com.google.android.material.badge.BadgeState$State.access$1402(o0, arg1);
                    block = 51; continue;
                case 50:
                    oA3 = api.com.google.android.material.resources.TextAppearance.$allocate();
                    oA4 = api.com.google.android.material.badge.BadgeState$State.access$1300(o0);
                    arg4 = ((api.java.lang.Integer) oA4).intValue();
                    ((api.com.google.android.material.resources.TextAppearance) oA3).$init(arg1, arg4);
                    arg1 = ((api.com.google.android.material.resources.TextAppearance) oA3).getTextColor();
                    iA1 = ((api.android.content.res.ColorStateList) arg1).getDefaultColor();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    api.com.google.android.material.badge.BadgeState$State.access$1402(o0, arg1);
                case 51:
                    arg1 = api.com.google.android.material.badge.BadgeState$State.access$1500(arg5);
                    if (arg1 != null) { block = 53; continue; }
                case 52:
                    iA1 = api.com.google.android.material.R$styleable.Badge_badgeGravity;
                    arg3 = 0x800035;
                    iA1 = ((api.android.content.res.TypedArray) oA2).getInt(iA1, arg3);
                    block = 54; continue;
                case 53:
                    arg1 = api.com.google.android.material.badge.BadgeState$State.access$1500(arg5);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                case 54:
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    api.com.google.android.material.badge.BadgeState$State.access$1502(o0, arg1);
                    arg1 = api.com.google.android.material.badge.BadgeState$State.access$1600(arg5);
                    if (arg1 != null) { block = 56; continue; }
                case 55:
                    iA1 = api.com.google.android.material.R$styleable.Badge_horizontalOffset;
                    iA1 = ((api.android.content.res.TypedArray) oA2).getDimensionPixelOffset(iA1, i3);
                    block = 57; continue;
                case 56:
                    arg1 = api.com.google.android.material.badge.BadgeState$State.access$1600(arg5);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                case 57:
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    api.com.google.android.material.badge.BadgeState$State.access$1602(o0, arg1);
                    arg1 = api.com.google.android.material.badge.BadgeState$State.access$1700(arg5);
                    if (arg1 != null) { block = 59; continue; }
                case 58:
                    iA1 = api.com.google.android.material.R$styleable.Badge_verticalOffset;
                    iA1 = ((api.android.content.res.TypedArray) oA2).getDimensionPixelOffset(iA1, i3);
                    block = 60; continue;
                case 59:
                    arg1 = api.com.google.android.material.badge.BadgeState$State.access$1700(arg5);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                case 60:
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    api.com.google.android.material.badge.BadgeState$State.access$1702(o0, arg1);
                    arg1 = api.com.google.android.material.badge.BadgeState$State.access$1800(arg5);
                    if (arg1 != null) { block = 62; continue; }
                case 61:
                    iA1 = api.com.google.android.material.R$styleable.Badge_horizontalOffsetWithText;
                    oA3 = api.com.google.android.material.badge.BadgeState$State.access$1600(o0);
                    arg3 = ((api.java.lang.Integer) oA3).intValue();
                    iA1 = ((api.android.content.res.TypedArray) oA2).getDimensionPixelOffset(iA1, arg3);
                    block = 63; continue;
                case 62:
                    arg1 = api.com.google.android.material.badge.BadgeState$State.access$1800(arg5);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                case 63:
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    api.com.google.android.material.badge.BadgeState$State.access$1802(o0, arg1);
                    arg1 = api.com.google.android.material.badge.BadgeState$State.access$1900(arg5);
                    if (arg1 != null) { block = 65; continue; }
                case 64:
                    iA1 = api.com.google.android.material.R$styleable.Badge_verticalOffsetWithText;
                    oA3 = api.com.google.android.material.badge.BadgeState$State.access$1700(o0);
                    arg3 = ((api.java.lang.Integer) oA3).intValue();
                    iA1 = ((api.android.content.res.TypedArray) oA2).getDimensionPixelOffset(iA1, arg3);
                    block = 66; continue;
                case 65:
                    arg1 = api.com.google.android.material.badge.BadgeState$State.access$1900(arg5);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                case 66:
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    api.com.google.android.material.badge.BadgeState$State.access$1902(o0, arg1);
                    arg1 = api.com.google.android.material.badge.BadgeState$State.access$2000(arg5);
                    if (arg1 != null) { block = 68; continue; }
                case 67:
                    iA1 = i3;
                    block = 69; continue;
                case 68:
                    arg1 = api.com.google.android.material.badge.BadgeState$State.access$2000(arg5);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                case 69:
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    api.com.google.android.material.badge.BadgeState$State.access$2002(o0, arg1);
                    arg1 = api.com.google.android.material.badge.BadgeState$State.access$2100(arg5);
                    if (arg1 != null) { block = 71; continue; }
                case 70:
                    block = 72; continue;
                case 71:
                    arg1 = api.com.google.android.material.badge.BadgeState$State.access$2100(arg5);
                    i3 = ((api.java.lang.Integer) arg1).intValue();
                case 72:
                    arg1 = api.java.lang.Integer.valueOf(i3);
                    api.com.google.android.material.badge.BadgeState$State.access$2102(o0, arg1);
                    ((api.android.content.res.TypedArray) oA2).recycle();
                    arg1 = api.com.google.android.material.badge.BadgeState$State.access$2200(arg5);
                    if (arg1 != null) { block = 74; continue; }
                case 73:
                    arg1 = api.java.util.Locale$Category.FORMAT;
                    arg1 = api.java.util.Locale.getDefault(arg1);
                    api.com.google.android.material.badge.BadgeState$State.access$2202(o0, arg1);
                    block = 75; continue;
                case 74:
                    arg1 = api.com.google.android.material.badge.BadgeState$State.access$2200(arg5);
                    api.com.google.android.material.badge.BadgeState$State.access$2202(o0, arg1);
                case 75:
                    ((api.com.google.android.material.badge.BadgeState) self).overridingState = arg5;
                    return;
            }
        }
    }

    /** generateTypedArray(Landroid/content/Context;III)Landroid/content/res/TypedArray; */
    public static Object generateTypedArray(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, oA2 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    o1 = "badge";
                    oA2 = api.com.google.android.material.drawable.DrawableUtils.parseDrawableXml(arg1, arg2, o1);
                    i1 = ((api.android.util.AttributeSet) oA2).getStyleAttribute();
                    o2 = oA2;
                    block = 3; continue;
                case 2:
                    arg2 = 0;
                    oA2 = null;
                    o2 = oA2;
                    i1 = i0;
                case 3:
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    i5 = arg4;
                    block = 6; continue;
                case 5:
                    i5 = i1;
                case 6:
                    o3 = api.com.google.android.material.R$styleable.Badge;
                    o6 = new int[i0];
                    o1 = arg1;
                    i4 = arg3;
                    arg1 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o1, o2, o3, i4, i5, o6);
                    return arg1;
            }
        }
    }

    /** readColorFromAttributes(Landroid/content/Context;Landroid/content/res/TypedArray;I)I */
    public static int readColorFromAttributes(Object arg1, Object arg2, int arg3) throws Throwable {
        int iA0 = 0;
        arg1 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, arg2, arg3);
        iA0 = ((api.android.content.res.ColorStateList) arg1).getDefaultColor();
        return iA0;
    }

    /** clearNumber()V */
    public static void clearNumber(Object self) throws Throwable {
        int i0 = 0;
        i0 = -1;
        ((api.com.google.android.material.badge.BadgeState) self).setNumber(i0);
        return;
    }

    /** getAdditionalHorizontalOffset()I */
    public static int getAdditionalHorizontalOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        o0 = api.com.google.android.material.badge.BadgeState$State.access$2000(o0);
        i0 = ((api.java.lang.Integer) o0).intValue();
        return i0;
    }

    /** getAdditionalVerticalOffset()I */
    public static int getAdditionalVerticalOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        o0 = api.com.google.android.material.badge.BadgeState$State.access$2100(o0);
        i0 = ((api.java.lang.Integer) o0).intValue();
        return i0;
    }

    /** getAlpha()I */
    public static int getAlpha(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        i0 = api.com.google.android.material.badge.BadgeState$State.access$100(o0);
        return i0;
    }

    /** getBackgroundColor()I */
    public static int getBackgroundColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        o0 = api.com.google.android.material.badge.BadgeState$State.access$1200(o0);
        i0 = ((api.java.lang.Integer) o0).intValue();
        return i0;
    }

    /** getBadgeGravity()I */
    public static int getBadgeGravity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        o0 = api.com.google.android.material.badge.BadgeState$State.access$1500(o0);
        i0 = ((api.java.lang.Integer) o0).intValue();
        return i0;
    }

    /** getBadgeShapeAppearanceOverlayResId()I */
    public static int getBadgeShapeAppearanceOverlayResId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        o0 = api.com.google.android.material.badge.BadgeState$State.access$900(o0);
        i0 = ((api.java.lang.Integer) o0).intValue();
        return i0;
    }

    /** getBadgeShapeAppearanceResId()I */
    public static int getBadgeShapeAppearanceResId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        o0 = api.com.google.android.material.badge.BadgeState$State.access$800(o0);
        i0 = ((api.java.lang.Integer) o0).intValue();
        return i0;
    }

    /** getBadgeTextColor()I */
    public static int getBadgeTextColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        o0 = api.com.google.android.material.badge.BadgeState$State.access$1400(o0);
        i0 = ((api.java.lang.Integer) o0).intValue();
        return i0;
    }

    /** getBadgeWithTextShapeAppearanceOverlayResId()I */
    public static int getBadgeWithTextShapeAppearanceOverlayResId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        o0 = api.com.google.android.material.badge.BadgeState$State.access$1100(o0);
        i0 = ((api.java.lang.Integer) o0).intValue();
        return i0;
    }

    /** getBadgeWithTextShapeAppearanceResId()I */
    public static int getBadgeWithTextShapeAppearanceResId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        o0 = api.com.google.android.material.badge.BadgeState$State.access$1000(o0);
        i0 = ((api.java.lang.Integer) o0).intValue();
        return i0;
    }

    /** getContentDescriptionExceedsMaxBadgeNumberStringResource()I */
    public static int getContentDescriptionExceedsMaxBadgeNumberStringResource(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        i0 = api.com.google.android.material.badge.BadgeState$State.access$400(o0);
        return i0;
    }

    /** getContentDescriptionNumberless()Ljava/lang/CharSequence; */
    public static Object getContentDescriptionNumberless(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        o0 = api.com.google.android.material.badge.BadgeState$State.access$200(o0);
        return o0;
    }

    /** getContentDescriptionQuantityStrings()I */
    public static int getContentDescriptionQuantityStrings(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        i0 = api.com.google.android.material.badge.BadgeState$State.access$300(o0);
        return i0;
    }

    /** getHorizontalOffsetWithText()I */
    public static int getHorizontalOffsetWithText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        o0 = api.com.google.android.material.badge.BadgeState$State.access$1800(o0);
        i0 = ((api.java.lang.Integer) o0).intValue();
        return i0;
    }

    /** getHorizontalOffsetWithoutText()I */
    public static int getHorizontalOffsetWithoutText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        o0 = api.com.google.android.material.badge.BadgeState$State.access$1600(o0);
        i0 = ((api.java.lang.Integer) o0).intValue();
        return i0;
    }

    /** getMaxCharacterCount()I */
    public static int getMaxCharacterCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        i0 = api.com.google.android.material.badge.BadgeState$State.access$600(o0);
        return i0;
    }

    /** getNumber()I */
    public static int getNumber(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        i0 = api.com.google.android.material.badge.BadgeState$State.access$700(o0);
        return i0;
    }

    /** getNumberLocale()Ljava/util/Locale; */
    public static Object getNumberLocale(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        o0 = api.com.google.android.material.badge.BadgeState$State.access$2200(o0);
        return o0;
    }

    /** getOverridingState()Lcom/google/android/material/badge/BadgeState$State; */
    public static Object getOverridingState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        return o0;
    }

    /** getTextAppearanceResId()I */
    public static int getTextAppearanceResId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        o0 = api.com.google.android.material.badge.BadgeState$State.access$1300(o0);
        i0 = ((api.java.lang.Integer) o0).intValue();
        return i0;
    }

    /** getVerticalOffsetWithText()I */
    public static int getVerticalOffsetWithText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        o0 = api.com.google.android.material.badge.BadgeState$State.access$1900(o0);
        i0 = ((api.java.lang.Integer) o0).intValue();
        return i0;
    }

    /** getVerticalOffsetWithoutText()I */
    public static int getVerticalOffsetWithoutText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        o0 = api.com.google.android.material.badge.BadgeState$State.access$1700(o0);
        i0 = ((api.java.lang.Integer) o0).intValue();
        return i0;
    }

    /** hasNumber()Z */
    public static int hasNumber(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
                    i0 = api.com.google.android.material.badge.BadgeState$State.access$700(o0);
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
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

    /** isVisible()Z */
    public static int isVisible(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        o0 = api.com.google.android.material.badge.BadgeState$State.access$500(o0);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** setAdditionalHorizontalOffset(I)V */
    public static void setAdditionalHorizontalOffset(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        o1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$2002(o0, o1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$2002(o0, oA1);
        return;
    }

    /** setAdditionalVerticalOffset(I)V */
    public static void setAdditionalVerticalOffset(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        o1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$2102(o0, o1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$2102(o0, oA1);
        return;
    }

    /** setAlpha(I)V */
    public static void setAlpha(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        api.com.google.android.material.badge.BadgeState$State.access$102(o0, arg1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        api.com.google.android.material.badge.BadgeState$State.access$102(o0, arg1);
        return;
    }

    /** setBackgroundColor(I)V */
    public static void setBackgroundColor(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        o1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1202(o0, o1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1202(o0, oA1);
        return;
    }

    /** setBadgeGravity(I)V */
    public static void setBadgeGravity(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        o1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1502(o0, o1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1502(o0, oA1);
        return;
    }

    /** setBadgeShapeAppearanceOverlayResId(I)V */
    public static void setBadgeShapeAppearanceOverlayResId(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        o1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$902(o0, o1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$902(o0, oA1);
        return;
    }

    /** setBadgeShapeAppearanceResId(I)V */
    public static void setBadgeShapeAppearanceResId(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        o1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$802(o0, o1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$802(o0, oA1);
        return;
    }

    /** setBadgeTextColor(I)V */
    public static void setBadgeTextColor(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        o1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1402(o0, o1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1402(o0, oA1);
        return;
    }

    /** setBadgeWithTextShapeAppearanceOverlayResId(I)V */
    public static void setBadgeWithTextShapeAppearanceOverlayResId(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        o1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1102(o0, o1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1102(o0, oA1);
        return;
    }

    /** setBadgeWithTextShapeAppearanceResId(I)V */
    public static void setBadgeWithTextShapeAppearanceResId(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        o1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1002(o0, o1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1002(o0, oA1);
        return;
    }

    /** setContentDescriptionExceedsMaxBadgeNumberStringResource(I)V */
    public static void setContentDescriptionExceedsMaxBadgeNumberStringResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        api.com.google.android.material.badge.BadgeState$State.access$402(o0, arg1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        api.com.google.android.material.badge.BadgeState$State.access$402(o0, arg1);
        return;
    }

    /** setContentDescriptionNumberless(Ljava/lang/CharSequence;)V */
    public static void setContentDescriptionNumberless(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        api.com.google.android.material.badge.BadgeState$State.access$202(o0, arg1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        api.com.google.android.material.badge.BadgeState$State.access$202(o0, arg1);
        return;
    }

    /** setContentDescriptionQuantityStringsResource(I)V */
    public static void setContentDescriptionQuantityStringsResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        api.com.google.android.material.badge.BadgeState$State.access$302(o0, arg1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        api.com.google.android.material.badge.BadgeState$State.access$302(o0, arg1);
        return;
    }

    /** setHorizontalOffsetWithText(I)V */
    public static void setHorizontalOffsetWithText(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        o1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1802(o0, o1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1802(o0, oA1);
        return;
    }

    /** setHorizontalOffsetWithoutText(I)V */
    public static void setHorizontalOffsetWithoutText(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        o1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1602(o0, o1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1602(o0, oA1);
        return;
    }

    /** setMaxCharacterCount(I)V */
    public static void setMaxCharacterCount(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        api.com.google.android.material.badge.BadgeState$State.access$602(o0, arg1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        api.com.google.android.material.badge.BadgeState$State.access$602(o0, arg1);
        return;
    }

    /** setNumber(I)V */
    public static void setNumber(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        api.com.google.android.material.badge.BadgeState$State.access$702(o0, arg1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        api.com.google.android.material.badge.BadgeState$State.access$702(o0, arg1);
        return;
    }

    /** setNumberLocale(Ljava/util/Locale;)V */
    public static void setNumberLocale(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        api.com.google.android.material.badge.BadgeState$State.access$2202(o0, arg1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        api.com.google.android.material.badge.BadgeState$State.access$2202(o0, arg1);
        return;
    }

    /** setTextAppearanceResId(I)V */
    public static void setTextAppearanceResId(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        o1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1302(o0, o1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1302(o0, oA1);
        return;
    }

    /** setVerticalOffsetWithText(I)V */
    public static void setVerticalOffsetWithText(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        o1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1902(o0, o1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1902(o0, oA1);
        return;
    }

    /** setVerticalOffsetWithoutText(I)V */
    public static void setVerticalOffsetWithoutText(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        o1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1702(o0, o1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$1702(o0, oA1);
        return;
    }

    /** setVisible(Z)V */
    public static void setVisible(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.google.android.material.badge.BadgeState) self).overridingState;
        o1 = api.java.lang.Boolean.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$502(o0, o1);
        o0 = ((api.com.google.android.material.badge.BadgeState) self).currentState;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        api.com.google.android.material.badge.BadgeState$State.access$502(o0, oA1);
        return;
    }
}
