package com.google.android.material.ripple;

/** RippleUtils.java */
class RippleUtils$RippleUtilsLollipop {
    private RippleUtils$RippleUtilsLollipop() {}

    public static android.graphics.drawable.Drawable access$000(android.content.Context context, int value) {
        return com.google.android.material.ripple.RippleUtils$RippleUtilsLollipop.createOvalRipple(context, value);
    }

    private static android.graphics.drawable.Drawable createOvalRipple(android.content.Context context, int value) {
        android.graphics.drawable.GradientDrawable gradientDrawable = new android.graphics.drawable.GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setShape(1);
        android.graphics.drawable.InsetDrawable insetDrawable = new android.graphics.drawable.InsetDrawable((android.graphics.drawable.Drawable) gradientDrawable, value, value, value, value);
        int value2 = com.google.android.material.R.attr.colorControlHighlight;
        android.content.res.ColorStateList colorStateList = android.content.res.ColorStateList.valueOf(0);
        android.content.res.ColorStateList colorStateList2 = com.google.android.material.color.MaterialColors.getColorStateList(context, value2, colorStateList);
        android.graphics.drawable.RippleDrawable rippleDrawable = new android.graphics.drawable.RippleDrawable(colorStateList2, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) insetDrawable);
        return rippleDrawable;
    }
}
