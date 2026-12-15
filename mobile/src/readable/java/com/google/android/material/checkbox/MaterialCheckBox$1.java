package com.google.android.material.checkbox;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback;

/** MaterialCheckBox.java */
class MaterialCheckBox$1 extends Animatable2Compat$AnimationCallback {
    final MaterialCheckBox this$0;

    public MaterialCheckBox$1(MaterialCheckBox this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(Drawable drawable) {
        super.onAnimationEnd(drawable);
        ColorStateList colorStateList = this.this$0.buttonTintList;
        if (colorStateList != null) {
            DrawableCompat.setTintList(drawable, colorStateList);
        }
    }

    public void onAnimationStart(Drawable drawable) {
        super.onAnimationStart(drawable);
        MaterialCheckBox materialCheckBox = this.this$0;
        ColorStateList colorStateList = materialCheckBox.buttonTintList;
        if (colorStateList != null) {
            DrawableCompat.setTint(drawable, colorStateList.getColorForState(MaterialCheckBox.access$000(materialCheckBox), this.this$0.buttonTintList.getDefaultColor()));
        }
    }
}
