package com.google.android.material.floatingactionbutton;

/** FloatingActionButtonImplLollipop.java */
class FloatingActionButtonImplLollipop extends com.google.android.material.floatingactionbutton.FloatingActionButtonImpl {
    private android.animation.StateListAnimator stateListAnimator;

    public FloatingActionButtonImplLollipop(com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton, com.google.android.material.shadow.ShadowViewDelegate shadowViewDelegate) {
        super(floatingActionButton, shadowViewDelegate);
    }

    private android.animation.StateListAnimator createDefaultStateListAnimator(float value, float value2, float value3) {
        android.animation.StateListAnimator stateListAnimator = new android.animation.StateListAnimator();
        int[] array = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.PRESSED_ENABLED_STATE_SET;
        android.animation.Animator animator = this.createElevationAnimator(value, value3);
        stateListAnimator.addState(array, animator);
        int[] array2 = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.HOVERED_FOCUSED_ENABLED_STATE_SET;
        android.animation.Animator animator2 = this.createElevationAnimator(value, value2);
        stateListAnimator.addState(array2, animator2);
        int[] array3 = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.FOCUSED_ENABLED_STATE_SET;
        android.animation.Animator animator3 = this.createElevationAnimator(value, value2);
        stateListAnimator.addState(array3, animator3);
        int[] array4 = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.HOVERED_ENABLED_STATE_SET;
        android.animation.Animator animator4 = this.createElevationAnimator(value, value2);
        stateListAnimator.addState(array4, animator4);
        android.animation.AnimatorSet animatorSet = new android.animation.AnimatorSet();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = this.view;
        float[] array5 = new float[1];
        array5[0] = value;
        android.animation.ObjectAnimator objectAnimator = android.animation.ObjectAnimator.ofFloat((Object) floatingActionButton, "elevation", array5);
        android.animation.ObjectAnimator objectAnimator2 = objectAnimator.setDuration(0L);
        ((java.util.List) arrayList).add((Object) objectAnimator2);
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton2 = this.view;
        android.util.Property property = android.view.View.TRANSLATION_Z;
        float[] array6 = new float[1];
        array6[0] = 0.0f;
        android.animation.ObjectAnimator objectAnimator3 = android.animation.ObjectAnimator.ofFloat((Object) floatingActionButton2, property, array6);
        android.animation.ObjectAnimator objectAnimator4 = objectAnimator3.setDuration(100L);
        ((java.util.List) arrayList).add((Object) objectAnimator4);
        android.animation.Animator[] array7 = new android.animation.Animator[0];
        Object[] array8 = ((java.util.List) arrayList).toArray((Object[]) array7);
        android.animation.Animator[] array9 = (android.animation.Animator[]) array8;
        animatorSet.playSequentially(array9);
        android.animation.TimeInterpolator timeInterpolator = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ELEVATION_ANIM_INTERPOLATOR;
        animatorSet.setInterpolator(timeInterpolator);
        int[] array10 = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ENABLED_STATE_SET;
        stateListAnimator.addState(array10, (android.animation.Animator) animatorSet);
        int[] array11 = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.EMPTY_STATE_SET;
        android.animation.Animator animator5 = this.createElevationAnimator(0.0f, 0.0f);
        stateListAnimator.addState(array11, animator5);
        return stateListAnimator;
    }

    private android.animation.Animator createElevationAnimator(float value, float value2) {
        android.animation.AnimatorSet animatorSet = new android.animation.AnimatorSet();
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = this.view;
        float[] array = new float[1];
        array[0] = value;
        android.animation.ObjectAnimator objectAnimator = android.animation.ObjectAnimator.ofFloat((Object) floatingActionButton, "elevation", array);
        android.animation.ObjectAnimator objectAnimator2 = objectAnimator.setDuration(0L);
        android.animation.AnimatorSet.Builder builder = animatorSet.play((android.animation.Animator) objectAnimator2);
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton2 = this.view;
        android.util.Property property = android.view.View.TRANSLATION_Z;
        float[] array2 = new float[1];
        array2[0] = value2;
        android.animation.ObjectAnimator objectAnimator3 = android.animation.ObjectAnimator.ofFloat((Object) floatingActionButton2, property, array2);
        android.animation.ObjectAnimator objectAnimator4 = objectAnimator3.setDuration(100L);
        builder.with((android.animation.Animator) objectAnimator4);
        android.animation.TimeInterpolator timeInterpolator = com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ELEVATION_ANIM_INTERPOLATOR;
        animatorSet.setInterpolator(timeInterpolator);
        return animatorSet;
    }

    public com.google.android.material.floatingactionbutton.BorderDrawable createBorderDrawable(int value, android.content.res.ColorStateList colorStateList) {
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = this.view;
        android.content.Context context = ((android.view.View) floatingActionButton).getContext();
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel = this.shapeAppearance;
        Object object = androidx.core.util.Preconditions.checkNotNull((Object) shapeAppearanceModel);
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel2 = (com.google.android.material.shape.ShapeAppearanceModel) object;
        com.google.android.material.floatingactionbutton.BorderDrawable borderDrawable = new com.google.android.material.floatingactionbutton.BorderDrawable(shapeAppearanceModel2);
        int value2 = com.google.android.material.R.color.design_fab_stroke_top_outer_color;
        int value3 = androidx.core.content.ContextCompat.getColor(context, value2);
        int value4 = com.google.android.material.R.color.design_fab_stroke_top_inner_color;
        int value5 = androidx.core.content.ContextCompat.getColor(context, value4);
        int value6 = com.google.android.material.R.color.design_fab_stroke_end_inner_color;
        int value7 = androidx.core.content.ContextCompat.getColor(context, value6);
        int value8 = com.google.android.material.R.color.design_fab_stroke_end_outer_color;
        int value9 = androidx.core.content.ContextCompat.getColor(context, value8);
        borderDrawable.setGradientColors(value3, value5, value7, value9);
        float value10 = (float) value;
        borderDrawable.setBorderWidth(value10);
        borderDrawable.setBorderTint(colorStateList);
        return borderDrawable;
    }

    public com.google.android.material.shape.MaterialShapeDrawable createShapeDrawable() {
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel = this.shapeAppearance;
        Object object = androidx.core.util.Preconditions.checkNotNull((Object) shapeAppearanceModel);
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel2 = (com.google.android.material.shape.ShapeAppearanceModel) object;
        com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop$AlwaysStatefulMaterialShapeDrawable alwaysStatefulMaterialShapeDrawable = new com.google.android.material.floatingactionbutton.FloatingActionButtonImplLollipop$AlwaysStatefulMaterialShapeDrawable(shapeAppearanceModel2);
        return alwaysStatefulMaterialShapeDrawable;
    }

    public float getElevation() {
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = this.view;
        return ((android.view.View) floatingActionButton).getElevation();
    }

    public void getPadding(android.graphics.Rect rect) {
        com.google.android.material.shadow.ShadowViewDelegate shadowViewDelegate2 = this.shadowViewDelegate;
        boolean flag = shadowViewDelegate2.isCompatPaddingEnabled();
        if (!flag) {
            boolean flag2 = this.shouldExpandBoundsForA11y();
            if (flag2) {
                rect.set(0, 0, 0, 0);
                return;
            }
            int value = this.minTouchTargetSize;
            com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = this.view;
            int value2 = floatingActionButton.getSizeDimension();
            int value3 = (value - value2);
            int value4 = (value3 / 2);
            rect.set(value4, value4, value4, value4);
            return;
        }
        super.getPadding(rect);
    }

    public void initializeBackgroundDrawable(android.content.res.ColorStateList colorStateList, android.graphics.PorterDuff.Mode mode, android.content.res.ColorStateList colorStateList2, int value) {
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = this.createShapeDrawable();
        this.shapeDrawable = materialShapeDrawable;
        materialShapeDrawable.setTintList(colorStateList);
        if (mode == null) {
            com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable2 = this.shapeDrawable;
            com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = this.view;
            android.content.Context context = ((android.view.View) floatingActionButton).getContext();
            materialShapeDrawable2.initializeElevationOverlay(context);
            if (value <= 0) {
                this.borderDrawable = null;
                com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable3 = this.shapeDrawable;
                android.content.res.ColorStateList colorStateList3 = com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(colorStateList2);
                android.graphics.drawable.RippleDrawable rippleDrawable = new android.graphics.drawable.RippleDrawable(colorStateList3, (android.graphics.drawable.Drawable) materialShapeDrawable3, (android.graphics.drawable.Drawable) null);
                this.rippleDrawable = rippleDrawable;
                this.contentBackground = rippleDrawable;
                return;
            }
            com.google.android.material.floatingactionbutton.BorderDrawable borderDrawable = this.createBorderDrawable(value, colorStateList);
            this.borderDrawable = borderDrawable;
            com.google.android.material.floatingactionbutton.BorderDrawable borderDrawable2 = this.borderDrawable;
            Object object = androidx.core.util.Preconditions.checkNotNull((Object) borderDrawable2);
            android.graphics.drawable.Drawable drawable = (android.graphics.drawable.Drawable) object;
            com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable4 = this.shapeDrawable;
            Object object2 = androidx.core.util.Preconditions.checkNotNull((Object) materialShapeDrawable4);
            android.graphics.drawable.Drawable drawable2 = (android.graphics.drawable.Drawable) object2;
            android.graphics.drawable.Drawable[] array = new android.graphics.drawable.Drawable[] {drawable, drawable2};
            android.graphics.drawable.LayerDrawable layerDrawable = new android.graphics.drawable.LayerDrawable(array);
            android.content.res.ColorStateList colorStateList4 = com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(colorStateList2);
            android.graphics.drawable.RippleDrawable rippleDrawable2 = new android.graphics.drawable.RippleDrawable(colorStateList4, (android.graphics.drawable.Drawable) layerDrawable, (android.graphics.drawable.Drawable) null);
            this.rippleDrawable = rippleDrawable2;
            this.contentBackground = rippleDrawable2;
            return;
        }
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable5 = this.shapeDrawable;
        materialShapeDrawable5.setTintMode(mode);
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable6 = this.shapeDrawable;
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton2 = this.view;
        android.content.Context context2 = ((android.view.View) floatingActionButton2).getContext();
        materialShapeDrawable6.initializeElevationOverlay(context2);
        if (value <= 0) {
            this.borderDrawable = null;
            com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable7 = this.shapeDrawable;
            android.content.res.ColorStateList colorStateList5 = com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(colorStateList2);
            android.graphics.drawable.RippleDrawable rippleDrawable3 = new android.graphics.drawable.RippleDrawable(colorStateList5, (android.graphics.drawable.Drawable) materialShapeDrawable7, (android.graphics.drawable.Drawable) null);
            this.rippleDrawable = rippleDrawable3;
            this.contentBackground = rippleDrawable3;
            return;
        }
        com.google.android.material.floatingactionbutton.BorderDrawable borderDrawable3 = this.createBorderDrawable(value, colorStateList);
        this.borderDrawable = borderDrawable3;
        com.google.android.material.floatingactionbutton.BorderDrawable borderDrawable4 = this.borderDrawable;
        Object object3 = androidx.core.util.Preconditions.checkNotNull((Object) borderDrawable4);
        android.graphics.drawable.Drawable drawable3 = (android.graphics.drawable.Drawable) object3;
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable8 = this.shapeDrawable;
        Object object4 = androidx.core.util.Preconditions.checkNotNull((Object) materialShapeDrawable8);
        android.graphics.drawable.Drawable drawable4 = (android.graphics.drawable.Drawable) object4;
        android.graphics.drawable.Drawable[] array2 = new android.graphics.drawable.Drawable[] {drawable3, drawable4};
        android.graphics.drawable.LayerDrawable layerDrawable2 = new android.graphics.drawable.LayerDrawable(array2);
        android.content.res.ColorStateList colorStateList6 = com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(colorStateList2);
        android.graphics.drawable.RippleDrawable rippleDrawable4 = new android.graphics.drawable.RippleDrawable(colorStateList6, (android.graphics.drawable.Drawable) layerDrawable2, (android.graphics.drawable.Drawable) null);
        this.rippleDrawable = rippleDrawable4;
        this.contentBackground = rippleDrawable4;
    }

    public void jumpDrawableToCurrentState() {

    }

    public void onCompatShadowChanged() {
        this.updatePadding();
    }

    public void onDrawableStateChanged(int[] array) {

    }

    public void onElevationsChanged(float value, float value2, float value3) {
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton = this.view;
        android.animation.StateListAnimator stateListAnimator = ((android.view.View) floatingActionButton).getStateListAnimator();
        android.animation.StateListAnimator stateListAnimator2 = this.stateListAnimator;
        if (stateListAnimator != stateListAnimator2) {
            boolean flag = this.shouldAddPadding();
            if (!flag) {
                return;
            }
            this.updatePadding();
            return;
        }
        android.animation.StateListAnimator stateListAnimator3 = this.createDefaultStateListAnimator(value, value2, value3);
        this.stateListAnimator = stateListAnimator3;
        com.google.android.material.floatingactionbutton.FloatingActionButton floatingActionButton2 = this.view;
        ((android.view.View) floatingActionButton2).setStateListAnimator(stateListAnimator3);
        boolean flag2 = this.shouldAddPadding();
        if (!flag2) {
            return;
        }
        this.updatePadding();
    }

    public boolean requirePreDrawListener() {
        return false;
    }

    public void setRippleColor(android.content.res.ColorStateList colorStateList) {
        android.graphics.drawable.Drawable drawable = this.rippleDrawable;
        boolean flag = drawable instanceof android.graphics.drawable.RippleDrawable;
        if (!flag) {
            super.setRippleColor(colorStateList);
            return;
        }
        android.graphics.drawable.RippleDrawable rippleDrawable2 = (android.graphics.drawable.RippleDrawable) drawable;
        android.content.res.ColorStateList colorStateList2 = com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(colorStateList);
        rippleDrawable2.setColor(colorStateList2);
    }

    public boolean shouldAddPadding() {
        com.google.android.material.shadow.ShadowViewDelegate shadowViewDelegate2 = this.shadowViewDelegate;
        boolean flag = shadowViewDelegate2.isCompatPaddingEnabled();
        if (flag) {
            return true;
        }
        boolean flag2 = this.shouldExpandBoundsForA11y();
        if (flag2) {
            return false;
        }
        return true;
    }

    public void updateFromViewRotation() {

    }
}
