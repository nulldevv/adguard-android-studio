package com.google.android.material.textfield;

/** IconHelper.java */
class IconHelper {
    private IconHelper() {}

    public static void applyIconTint(com.google.android.material.textfield.TextInputLayout textInputLayout, com.google.android.material.internal.CheckableImageButton checkableImageButton, android.content.res.ColorStateList colorStateList, android.graphics.PorterDuff.Mode mode) {
        android.graphics.drawable.Drawable drawable = ((android.widget.ImageView) checkableImageButton).getDrawable();
        if (drawable == null) {
            android.graphics.drawable.Drawable drawable2 = ((android.widget.ImageView) checkableImageButton).getDrawable();
            if (drawable2 == drawable) {
                return;
            }
            ((androidx.appcompat.widget.AppCompatImageButton) checkableImageButton).setImageDrawable(drawable);
            return;
        }
        android.graphics.drawable.Drawable drawable3 = androidx.core.graphics.drawable.DrawableCompat.wrap(drawable);
        android.graphics.drawable.Drawable drawable4 = drawable3.mutate();
        if (colorStateList == null) {
            androidx.core.graphics.drawable.DrawableCompat.setTintList(drawable4, colorStateList);
            if (mode == null) {
                android.graphics.drawable.Drawable drawable5 = ((android.widget.ImageView) checkableImageButton).getDrawable();
                if (drawable5 == drawable4) {
                    return;
                }
                ((androidx.appcompat.widget.AppCompatImageButton) checkableImageButton).setImageDrawable(drawable4);
                return;
            }
            androidx.core.graphics.drawable.DrawableCompat.setTintMode(drawable4, mode);
            android.graphics.drawable.Drawable drawable6 = ((android.widget.ImageView) checkableImageButton).getDrawable();
            if (drawable6 == drawable4) {
                return;
            }
            ((androidx.appcompat.widget.AppCompatImageButton) checkableImageButton).setImageDrawable(drawable4);
            return;
        }
        boolean flag = colorStateList.isStateful();
        if (!flag) {
            androidx.core.graphics.drawable.DrawableCompat.setTintList(drawable4, colorStateList);
            if (mode == null) {
                android.graphics.drawable.Drawable drawable7 = ((android.widget.ImageView) checkableImageButton).getDrawable();
                if (drawable7 == drawable4) {
                    return;
                }
                ((androidx.appcompat.widget.AppCompatImageButton) checkableImageButton).setImageDrawable(drawable4);
                return;
            }
            androidx.core.graphics.drawable.DrawableCompat.setTintMode(drawable4, mode);
            android.graphics.drawable.Drawable drawable8 = ((android.widget.ImageView) checkableImageButton).getDrawable();
            if (drawable8 == drawable4) {
                return;
            }
            ((androidx.appcompat.widget.AppCompatImageButton) checkableImageButton).setImageDrawable(drawable4);
            return;
        }
        int[] array = com.google.android.material.textfield.IconHelper.mergeIconState(textInputLayout, checkableImageButton);
        int value = colorStateList.getDefaultColor();
        int value2 = colorStateList.getColorForState(array, value);
        android.content.res.ColorStateList colorStateList2 = android.content.res.ColorStateList.valueOf(value2);
        androidx.core.graphics.drawable.DrawableCompat.setTintList(drawable4, colorStateList2);
        if (mode == null) {
            android.graphics.drawable.Drawable drawable9 = ((android.widget.ImageView) checkableImageButton).getDrawable();
            if (drawable9 == drawable4) {
                return;
            }
            ((androidx.appcompat.widget.AppCompatImageButton) checkableImageButton).setImageDrawable(drawable4);
            return;
        }
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(drawable4, mode);
        android.graphics.drawable.Drawable drawable10 = ((android.widget.ImageView) checkableImageButton).getDrawable();
        if (drawable10 == drawable4) {
            return;
        }
        ((androidx.appcompat.widget.AppCompatImageButton) checkableImageButton).setImageDrawable(drawable4);
    }

    public static android.widget.ImageView.ScaleType convertScaleType(int value) {
        if (value == 0) {
            return android.widget.ImageView.ScaleType.FIT_XY;
        }
        if (value == 1) {
            return android.widget.ImageView.ScaleType.FIT_START;
        }
        if (value == 2) {
            return android.widget.ImageView.ScaleType.FIT_CENTER;
        }
        if (value == 3) {
            return android.widget.ImageView.ScaleType.FIT_END;
        }
        if (value == 5) {
            return android.widget.ImageView.ScaleType.CENTER_CROP;
        }
        if (value == 6) {
            return android.widget.ImageView.ScaleType.CENTER_INSIDE;
        }
        return android.widget.ImageView.ScaleType.CENTER;
    }

    private static int[] mergeIconState(com.google.android.material.textfield.TextInputLayout textInputLayout, com.google.android.material.internal.CheckableImageButton checkableImageButton) {
        int[] array = ((android.view.View) textInputLayout).getDrawableState();
        int[] array2 = ((android.view.View) checkableImageButton).getDrawableState();
        int length = array.length;
        int length2 = array.length;
        int length3 = array2.length;
        int value = (length2 + length3);
        int[] array3 = java.util.Arrays.copyOf(array, value);
        int length4 = array2.length;
        System.arraycopy((Object) array2, 0, (Object) array3, length, length4);
        return array3;
    }

    public static void refreshIconDrawableState(com.google.android.material.textfield.TextInputLayout textInputLayout, com.google.android.material.internal.CheckableImageButton checkableImageButton, android.content.res.ColorStateList colorStateList) {
        android.graphics.drawable.Drawable drawable = ((android.widget.ImageView) checkableImageButton).getDrawable();
        android.graphics.drawable.Drawable drawable2 = ((android.widget.ImageView) checkableImageButton).getDrawable();
        if (drawable2 == null) {
            return;
        }
        if (colorStateList == null) {
            return;
        }
        boolean flag = colorStateList.isStateful();
        if (flag) {
            int[] array = com.google.android.material.textfield.IconHelper.mergeIconState(textInputLayout, checkableImageButton);
            int value = colorStateList.getDefaultColor();
            int value2 = colorStateList.getColorForState(array, value);
            android.graphics.drawable.Drawable drawable3 = androidx.core.graphics.drawable.DrawableCompat.wrap(drawable);
            android.graphics.drawable.Drawable drawable4 = drawable3.mutate();
            android.content.res.ColorStateList colorStateList2 = android.content.res.ColorStateList.valueOf(value2);
            androidx.core.graphics.drawable.DrawableCompat.setTintList(drawable4, colorStateList2);
            ((androidx.appcompat.widget.AppCompatImageButton) checkableImageButton).setImageDrawable(drawable4);
            return;
        }
    }

    public static void setCompatRippleBackgroundIfNeeded(com.google.android.material.internal.CheckableImageButton checkableImageButton) {

    }

    private static void setIconClickable(com.google.android.material.internal.CheckableImageButton checkableImageButton, android.view.View.OnLongClickListener onLongClickListener) {
        boolean flag = androidx.core.view.ViewCompat.hasOnClickListeners((android.view.View) checkableImageButton);
        if (onLongClickListener == null) {
            if (flag) {
                ((android.view.View) checkableImageButton).setFocusable(true);
                ((android.view.View) checkableImageButton).setClickable(flag);
                checkableImageButton.setPressable(flag);
                ((android.view.View) checkableImageButton).setLongClickable(false);
                if (1 == 0) {
                    androidx.core.view.ViewCompat.setImportantForAccessibility((android.view.View) checkableImageButton, 2);
                    return;
                }
                androidx.core.view.ViewCompat.setImportantForAccessibility((android.view.View) checkableImageButton, 1);
                return;
            }
            if (0 == 0) {
                ((android.view.View) checkableImageButton).setFocusable(false);
                ((android.view.View) checkableImageButton).setClickable(flag);
                checkableImageButton.setPressable(flag);
                ((android.view.View) checkableImageButton).setLongClickable(false);
                if (0 == 0) {
                    androidx.core.view.ViewCompat.setImportantForAccessibility((android.view.View) checkableImageButton, 2);
                    return;
                }
                androidx.core.view.ViewCompat.setImportantForAccessibility((android.view.View) checkableImageButton, 1);
                return;
            }
            ((android.view.View) checkableImageButton).setFocusable(true);
            ((android.view.View) checkableImageButton).setClickable(flag);
            checkableImageButton.setPressable(flag);
            ((android.view.View) checkableImageButton).setLongClickable(false);
            if (1 == 0) {
                androidx.core.view.ViewCompat.setImportantForAccessibility((android.view.View) checkableImageButton, 2);
                return;
            }
            androidx.core.view.ViewCompat.setImportantForAccessibility((android.view.View) checkableImageButton, 1);
            return;
        }
        if (flag) {
            ((android.view.View) checkableImageButton).setFocusable(true);
            ((android.view.View) checkableImageButton).setClickable(flag);
            checkableImageButton.setPressable(flag);
            ((android.view.View) checkableImageButton).setLongClickable(true);
            if (1 == 0) {
                androidx.core.view.ViewCompat.setImportantForAccessibility((android.view.View) checkableImageButton, 2);
                return;
            }
            androidx.core.view.ViewCompat.setImportantForAccessibility((android.view.View) checkableImageButton, 1);
            return;
        }
        if (1 == 0) {
            ((android.view.View) checkableImageButton).setFocusable(false);
            ((android.view.View) checkableImageButton).setClickable(flag);
            checkableImageButton.setPressable(flag);
            ((android.view.View) checkableImageButton).setLongClickable(true);
            if (0 == 0) {
                androidx.core.view.ViewCompat.setImportantForAccessibility((android.view.View) checkableImageButton, 2);
                return;
            }
            androidx.core.view.ViewCompat.setImportantForAccessibility((android.view.View) checkableImageButton, 1);
            return;
        }
        ((android.view.View) checkableImageButton).setFocusable(true);
        ((android.view.View) checkableImageButton).setClickable(flag);
        checkableImageButton.setPressable(flag);
        ((android.view.View) checkableImageButton).setLongClickable(true);
        if (1 == 0) {
            androidx.core.view.ViewCompat.setImportantForAccessibility((android.view.View) checkableImageButton, 2);
            return;
        }
        androidx.core.view.ViewCompat.setImportantForAccessibility((android.view.View) checkableImageButton, 1);
    }

    public static void setIconMinSize(com.google.android.material.internal.CheckableImageButton checkableImageButton, int value) {
        ((android.view.View) checkableImageButton).setMinimumWidth(value);
        ((android.view.View) checkableImageButton).setMinimumHeight(value);
    }

    public static void setIconOnClickListener(com.google.android.material.internal.CheckableImageButton checkableImageButton, android.view.View.OnClickListener onClickListener, android.view.View.OnLongClickListener onLongClickListener) {
        ((android.view.View) checkableImageButton).setOnClickListener(onClickListener);
        com.google.android.material.textfield.IconHelper.setIconClickable(checkableImageButton, onLongClickListener);
    }

    public static void setIconOnLongClickListener(com.google.android.material.internal.CheckableImageButton checkableImageButton, android.view.View.OnLongClickListener onLongClickListener) {
        ((android.view.View) checkableImageButton).setOnLongClickListener(onLongClickListener);
        com.google.android.material.textfield.IconHelper.setIconClickable(checkableImageButton, onLongClickListener);
    }

    public static void setIconScaleType(com.google.android.material.internal.CheckableImageButton checkableImageButton, android.widget.ImageView.ScaleType scaleType) {
        ((android.widget.ImageView) checkableImageButton).setScaleType(scaleType);
    }
}
