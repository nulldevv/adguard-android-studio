package com.google.android.material.navigation;

/** NavigationBarItemView.java */
class NavigationBarItemView$ActiveIndicatorTransform {
    private static final float ALPHA_FRACTION = 0.2f;
    private static final float SCALE_X_HIDDEN = 0.4f;
    private static final float SCALE_X_SHOWN = 1.0f;

    private NavigationBarItemView$ActiveIndicatorTransform() {}

    public NavigationBarItemView$ActiveIndicatorTransform(com.google.android.material.navigation.NavigationBarItemView$1 item) {
        this();
    }

    public float calculateAlpha(float value, float value2) {
        int value3 = (value2 == 0.0f ? 0 : value2 > 0.0f ? 1 : -1);
        if (value3 != 0) {
            if (value3 != 0) {
                return com.google.android.material.animation.AnimationUtils.lerp(0.0f, 1.0f, 0.0f, 0.20000000298023224f, value);
            }
            return com.google.android.material.animation.AnimationUtils.lerp(0.0f, 1.0f, 0.0f, 1.0f, value);
        }
        if (value3 != 0) {
            return com.google.android.material.animation.AnimationUtils.lerp(0.0f, 1.0f, 0.800000011920929f, 0.20000000298023224f, value);
        }
        return com.google.android.material.animation.AnimationUtils.lerp(0.0f, 1.0f, 0.800000011920929f, 1.0f, value);
    }

    public float calculateScaleX(float value, float value2) {
        return com.google.android.material.animation.AnimationUtils.lerp(0.4000000059604645f, 1.0f, value);
    }

    public float calculateScaleY(float value, float value2) {
        return 1.0f;
    }

    public void updateForProgress(float value, float value2, android.view.View view) {
        float value3 = this.calculateScaleX(value, value2);
        view.setScaleX(value3);
        float value4 = this.calculateScaleY(value, value2);
        view.setScaleY(value4);
        float value5 = this.calculateAlpha(value, value2);
        view.setAlpha(value5);
    }
}
