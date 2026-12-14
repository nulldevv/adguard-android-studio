package com.google.android.material.carousel;

/** KeylineState.java */
final class KeylineState$Keyline {
    final float loc;
    final float locOffset;
    final float mask;
    final float maskedItemSize;

    public KeylineState$Keyline(float value, float value2, float value3, float value4) {
        this.loc = value;
        this.locOffset = value2;
        this.mask = value3;
        this.maskedItemSize = value4;
    }

    public static com.google.android.material.carousel.KeylineState$Keyline lerp(com.google.android.material.carousel.KeylineState$Keyline keyline, com.google.android.material.carousel.KeylineState$Keyline keyline2, float value) {
        float value2 = keyline.loc;
        float value3 = keyline2.loc;
        float value4 = com.google.android.material.animation.AnimationUtils.lerp(value2, value3, value);
        float value5 = keyline.locOffset;
        float value6 = keyline2.locOffset;
        float value7 = com.google.android.material.animation.AnimationUtils.lerp(value5, value6, value);
        float value8 = keyline.mask;
        float value9 = keyline2.mask;
        float value10 = com.google.android.material.animation.AnimationUtils.lerp(value8, value9, value);
        float value11 = keyline.maskedItemSize;
        float value12 = keyline2.maskedItemSize;
        float value13 = com.google.android.material.animation.AnimationUtils.lerp(value11, value12, value);
        return new com.google.android.material.carousel.KeylineState$Keyline(value4, value7, value10, value13);
    }
}
