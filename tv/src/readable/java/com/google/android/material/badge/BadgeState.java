package com.google.android.material.badge;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.R.dimen;
import com.google.android.material.R.plurals;
import com.google.android.material.R.string;
import com.google.android.material.R.style;
import com.google.android.material.R.styleable;
import com.google.android.material.badge.BadgeState$State;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import java.util.Locale;
import java.util.Locale.Category;

public final class BadgeState {
    private static final String BADGE_RESOURCE_TAG = "badge";
    private static final int DEFAULT_MAX_BADGE_CHARACTER_COUNT = 4;
    final float badgeHeight;
    final float badgeRadius;
    final float badgeWidePadding;
    final float badgeWidth;
    final float badgeWithTextHeight;
    final float badgeWithTextRadius;
    final float badgeWithTextWidth;
    private final BadgeState$State currentState;
    final int horizontalInset;
    final int horizontalInsetWithText;
    int offsetAlignmentMode;
    private final BadgeState$State overridingState;

    public BadgeState(Context context, int number, int number2, int number3, BadgeState$State state) {
        BadgeState$State state2 = new BadgeState$State();
        this.currentState = state2;
        BadgeState$State state3 = state;
        if (state == null) {
            state3 = new BadgeState$State();
        }

        if (number != 0) {
            BadgeState$State.access$002(state3, number);
        }

        TypedArray typedArray = this.generateTypedArray(context, BadgeState$State.access$000(state3), number2, number3);
        Resources resources = context.getResources();
        this.badgeRadius = typedArray.getDimensionPixelSize(styleable.Badge_badgeRadius, -1);
        this.badgeWidePadding = typedArray.getDimensionPixelSize(
            styleable.Badge_badgeWidePadding, resources.getDimensionPixelSize(dimen.mtrl_badge_long_text_horizontal_padding)
        );
        this.horizontalInset = context.getResources().getDimensionPixelSize(dimen.mtrl_badge_horizontal_edge_offset);
        this.horizontalInsetWithText = context.getResources().getDimensionPixelSize(dimen.mtrl_badge_text_horizontal_edge_offset);
        this.badgeWithTextRadius = typedArray.getDimensionPixelSize(styleable.Badge_badgeWithTextRadius, -1);
        this.badgeWidth = typedArray.getDimension(styleable.Badge_badgeWidth, resources.getDimension(dimen.m3_badge_size));
        this.badgeWithTextWidth = typedArray.getDimension(styleable.Badge_badgeWithTextWidth, resources.getDimension(dimen.m3_badge_with_text_size));
        this.badgeHeight = typedArray.getDimension(styleable.Badge_badgeHeight, resources.getDimension(dimen.m3_badge_size));
        this.badgeWithTextHeight = typedArray.getDimension(styleable.Badge_badgeWithTextHeight, resources.getDimension(dimen.m3_badge_with_text_size));
        number = styleable.Badge_offsetAlignmentMode;
        boolean flag = true;
        this.offsetAlignmentMode = typedArray.getInt(number, 1);
        if (BadgeState$State.access$100(state3) == -2) {
            number = 255;
        } else {
            number = BadgeState$State.access$100(state3);
        }

        BadgeState$State.access$102(state2, number);
        Object string2;
        if (BadgeState$State.access$200(state3) == null) {
            string2 = context.getString(string.mtrl_badge_numberless_content_description);
        } else {
            string2 = BadgeState$State.access$200(state3);
        }

        BadgeState$State.access$202(state2, (CharSequence)string2);
        if (BadgeState$State.access$300(state3) == 0) {
            number = plurals.mtrl_badge_content_description;
        } else {
            number = BadgeState$State.access$300(state3);
        }

        BadgeState$State.access$302(state2, number);
        if (BadgeState$State.access$400(state3) == 0) {
            number = string.mtrl_exceed_max_badge_number_content_description;
        } else {
            number = BadgeState$State.access$400(state3);
        }

        BadgeState$State.access$402(state2, number);
        string2 = BadgeState$State.access$500(state3);
        byte octet = 0;
        boolean flag2 = flag;
        if (string2 != null) {
            if (BadgeState$State.access$500(state3)) {
                flag2 = flag;
            } else {
                flag2 = false;
            }
        }

        BadgeState$State.access$502(state2, flag2);
        if (BadgeState$State.access$600(state3) == -2) {
            number = typedArray.getInt(styleable.Badge_maxCharacterCount, 4);
        } else {
            number = BadgeState$State.access$600(state3);
        }

        BadgeState$State.access$602(state2, number);
        if (BadgeState$State.access$700(state3) != -2) {
            BadgeState$State.access$702(state2, BadgeState$State.access$700(state3));
        } else if (typedArray.hasValue(styleable.Badge_number)) {
            BadgeState$State.access$702(state2, typedArray.getInt(styleable.Badge_number, 0));
        } else {
            BadgeState$State.access$702(state2, -1);
        }

        if (BadgeState$State.access$800(state3) == null) {
            number = typedArray.getResourceId(styleable.Badge_badgeShapeAppearance, style.ShapeAppearance_M3_Sys_Shape_Corner_Full);
        } else {
            number = BadgeState$State.access$800(state3);
        }

        BadgeState$State.access$802(state2, number);
        if (BadgeState$State.access$900(state3) == null) {
            number = typedArray.getResourceId(styleable.Badge_badgeShapeAppearanceOverlay, 0);
        } else {
            number = BadgeState$State.access$900(state3);
        }

        BadgeState$State.access$902(state2, number);
        if (BadgeState$State.access$1000(state3) == null) {
            number = typedArray.getResourceId(styleable.Badge_badgeWithTextShapeAppearance, style.ShapeAppearance_M3_Sys_Shape_Corner_Full);
        } else {
            number = BadgeState$State.access$1000(state3);
        }

        BadgeState$State.access$1002(state2, number);
        if (BadgeState$State.access$1100(state3) == null) {
            number = typedArray.getResourceId(styleable.Badge_badgeWithTextShapeAppearanceOverlay, 0);
        } else {
            number = BadgeState$State.access$1100(state3);
        }

        BadgeState$State.access$1102(state2, number);
        if (BadgeState$State.access$1200(state3) == null) {
            number = readColorFromAttributes(context, typedArray, styleable.Badge_backgroundColor);
        } else {
            number = BadgeState$State.access$1200(state3);
        }

        BadgeState$State.access$1202(state2, number);
        if (BadgeState$State.access$1300(state3) == null) {
            number = typedArray.getResourceId(styleable.Badge_badgeTextAppearance, style.TextAppearance_MaterialComponents_Badge);
        } else {
            number = BadgeState$State.access$1300(state3);
        }

        BadgeState$State.access$1302(state2, number);
        if (BadgeState$State.access$1400(state3) != null) {
            BadgeState$State.access$1402(state2, BadgeState$State.access$1400(state3));
        } else if (typedArray.hasValue(styleable.Badge_badgeTextColor)) {
            BadgeState$State.access$1402(state2, readColorFromAttributes(context, typedArray, styleable.Badge_badgeTextColor));
        } else {
            BadgeState$State.access$1402(state2, new TextAppearance(context, BadgeState$State.access$1300(state2)).getTextColor().getDefaultColor());
        }

        if (BadgeState$State.access$1500(state3) == null) {
            number = typedArray.getInt(styleable.Badge_badgeGravity, 8388661);
        } else {
            number = BadgeState$State.access$1500(state3);
        }

        BadgeState$State.access$1502(state2, number);
        if (BadgeState$State.access$1600(state3) == null) {
            number = typedArray.getDimensionPixelOffset(styleable.Badge_horizontalOffset, 0);
        } else {
            number = BadgeState$State.access$1600(state3);
        }

        BadgeState$State.access$1602(state2, number);
        if (BadgeState$State.access$1700(state3) == null) {
            number = typedArray.getDimensionPixelOffset(styleable.Badge_verticalOffset, 0);
        } else {
            number = BadgeState$State.access$1700(state3);
        }

        BadgeState$State.access$1702(state2, number);
        if (BadgeState$State.access$1800(state3) == null) {
            number = typedArray.getDimensionPixelOffset(styleable.Badge_horizontalOffsetWithText, BadgeState$State.access$1600(state2));
        } else {
            number = BadgeState$State.access$1800(state3);
        }

        BadgeState$State.access$1802(state2, number);
        if (BadgeState$State.access$1900(state3) == null) {
            number = typedArray.getDimensionPixelOffset(styleable.Badge_verticalOffsetWithText, BadgeState$State.access$1700(state2));
        } else {
            number = BadgeState$State.access$1900(state3);
        }

        BadgeState$State.access$1902(state2, number);
        if (BadgeState$State.access$2000(state3) == null) {
            number = 0;
        } else {
            number = BadgeState$State.access$2000(state3);
        }

        BadgeState$State.access$2002(state2, number);
        if (BadgeState$State.access$2100(state3) == null) {
            number = octet;
        } else {
            number = BadgeState$State.access$2100(state3);
        }

        BadgeState$State.access$2102(state2, number);
        typedArray.recycle();
        if (BadgeState$State.access$2200(state3) == null) {
            BadgeState$State.access$2202(state2, Locale.getDefault(Category.FORMAT));
        } else {
            BadgeState$State.access$2202(state2, BadgeState$State.access$2200(state3));
        }

        this.overridingState = state3;
    }

    private TypedArray generateTypedArray(Context context, int styleAttribute, int number, int number2) {
        AttributeSet attributeSet;
        if (styleAttribute != 0) {
            attributeSet = DrawableUtils.parseDrawableXml(context, styleAttribute, "badge");
            styleAttribute = attributeSet.getStyleAttribute();
        } else {
            attributeSet = null;
            styleAttribute = 0;
        }

        if (styleAttribute == 0) {
            styleAttribute = number2;
        }

        return ThemeEnforcement.obtainStyledAttributes(context, attributeSet, styleable.Badge, number, styleAttribute, new int[0]);
    }

    private static int readColorFromAttributes(Context context, TypedArray typedArray, int number) {
        return MaterialResources.getColorStateList(context, typedArray, number).getDefaultColor();
    }

    public void clearNumber() {
        this.setNumber(-1);
    }

    public int getAdditionalHorizontalOffset() {
        return BadgeState$State.access$2000(this.currentState);
    }

    public int getAdditionalVerticalOffset() {
        return BadgeState$State.access$2100(this.currentState);
    }

    public int getAlpha() {
        return BadgeState$State.access$100(this.currentState);
    }

    public int getBackgroundColor() {
        return BadgeState$State.access$1200(this.currentState);
    }

    public int getBadgeGravity() {
        return BadgeState$State.access$1500(this.currentState);
    }

    public int getBadgeShapeAppearanceOverlayResId() {
        return BadgeState$State.access$900(this.currentState);
    }

    public int getBadgeShapeAppearanceResId() {
        return BadgeState$State.access$800(this.currentState);
    }

    public int getBadgeTextColor() {
        return BadgeState$State.access$1400(this.currentState);
    }

    public int getBadgeWithTextShapeAppearanceOverlayResId() {
        return BadgeState$State.access$1100(this.currentState);
    }

    public int getBadgeWithTextShapeAppearanceResId() {
        return BadgeState$State.access$1000(this.currentState);
    }

    public int getContentDescriptionExceedsMaxBadgeNumberStringResource() {
        return BadgeState$State.access$400(this.currentState);
    }

    public CharSequence getContentDescriptionNumberless() {
        return BadgeState$State.access$200(this.currentState);
    }

    public int getContentDescriptionQuantityStrings() {
        return BadgeState$State.access$300(this.currentState);
    }

    public int getHorizontalOffsetWithText() {
        return BadgeState$State.access$1800(this.currentState);
    }

    public int getHorizontalOffsetWithoutText() {
        return BadgeState$State.access$1600(this.currentState);
    }

    public int getMaxCharacterCount() {
        return BadgeState$State.access$600(this.currentState);
    }

    public int getNumber() {
        return BadgeState$State.access$700(this.currentState);
    }

    public Locale getNumberLocale() {
        return BadgeState$State.access$2200(this.currentState);
    }

    public BadgeState$State getOverridingState() {
        return this.overridingState;
    }

    public int getTextAppearanceResId() {
        return BadgeState$State.access$1300(this.currentState);
    }

    public int getVerticalOffsetWithText() {
        return BadgeState$State.access$1900(this.currentState);
    }

    public int getVerticalOffsetWithoutText() {
        return BadgeState$State.access$1700(this.currentState);
    }

    public boolean hasNumber() {
        boolean flag = BadgeState$State.access$700(this.currentState) != -1;

        return flag;
    }

    public boolean isVisible() {
        return BadgeState$State.access$500(this.currentState);
    }

    public void setAdditionalHorizontalOffset(int number) {
        BadgeState$State.access$2002(this.overridingState, number);
        BadgeState$State.access$2002(this.currentState, number);
    }

    public void setAdditionalVerticalOffset(int number) {
        BadgeState$State.access$2102(this.overridingState, number);
        BadgeState$State.access$2102(this.currentState, number);
    }

    public void setAlpha(int number) {
        BadgeState$State.access$102(this.overridingState, number);
        BadgeState$State.access$102(this.currentState, number);
    }

    public void setBackgroundColor(int number) {
        BadgeState$State.access$1202(this.overridingState, number);
        BadgeState$State.access$1202(this.currentState, number);
    }

    public void setBadgeGravity(int number) {
        BadgeState$State.access$1502(this.overridingState, number);
        BadgeState$State.access$1502(this.currentState, number);
    }

    public void setBadgeShapeAppearanceOverlayResId(int number) {
        BadgeState$State.access$902(this.overridingState, number);
        BadgeState$State.access$902(this.currentState, number);
    }

    public void setBadgeShapeAppearanceResId(int number) {
        BadgeState$State.access$802(this.overridingState, number);
        BadgeState$State.access$802(this.currentState, number);
    }

    public void setBadgeTextColor(int number) {
        BadgeState$State.access$1402(this.overridingState, number);
        BadgeState$State.access$1402(this.currentState, number);
    }

    public void setBadgeWithTextShapeAppearanceOverlayResId(int number) {
        BadgeState$State.access$1102(this.overridingState, number);
        BadgeState$State.access$1102(this.currentState, number);
    }

    public void setBadgeWithTextShapeAppearanceResId(int number) {
        BadgeState$State.access$1002(this.overridingState, number);
        BadgeState$State.access$1002(this.currentState, number);
    }

    public void setContentDescriptionExceedsMaxBadgeNumberStringResource(int number) {
        BadgeState$State.access$402(this.overridingState, number);
        BadgeState$State.access$402(this.currentState, number);
    }

    public void setContentDescriptionNumberless(CharSequence charSequence) {
        BadgeState$State.access$202(this.overridingState, charSequence);
        BadgeState$State.access$202(this.currentState, charSequence);
    }

    public void setContentDescriptionQuantityStringsResource(int number) {
        BadgeState$State.access$302(this.overridingState, number);
        BadgeState$State.access$302(this.currentState, number);
    }

    public void setHorizontalOffsetWithText(int number) {
        BadgeState$State.access$1802(this.overridingState, number);
        BadgeState$State.access$1802(this.currentState, number);
    }

    public void setHorizontalOffsetWithoutText(int number) {
        BadgeState$State.access$1602(this.overridingState, number);
        BadgeState$State.access$1602(this.currentState, number);
    }

    public void setMaxCharacterCount(int number) {
        BadgeState$State.access$602(this.overridingState, number);
        BadgeState$State.access$602(this.currentState, number);
    }

    public void setNumber(int number) {
        BadgeState$State.access$702(this.overridingState, number);
        BadgeState$State.access$702(this.currentState, number);
    }

    public void setNumberLocale(Locale locale) {
        BadgeState$State.access$2202(this.overridingState, locale);
        BadgeState$State.access$2202(this.currentState, locale);
    }

    public void setTextAppearanceResId(int number) {
        BadgeState$State.access$1302(this.overridingState, number);
        BadgeState$State.access$1302(this.currentState, number);
    }

    public void setVerticalOffsetWithText(int number) {
        BadgeState$State.access$1902(this.overridingState, number);
        BadgeState$State.access$1902(this.currentState, number);
    }

    public void setVerticalOffsetWithoutText(int number) {
        BadgeState$State.access$1702(this.overridingState, number);
        BadgeState$State.access$1702(this.currentState, number);
    }

    public void setVisible(boolean flag) {
        BadgeState$State.access$502(this.overridingState, flag);
        BadgeState$State.access$502(this.currentState, flag);
    }
}
