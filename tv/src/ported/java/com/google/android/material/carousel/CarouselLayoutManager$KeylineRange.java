package com.google.android.material.carousel;

/** CarouselLayoutManager.java */
class CarouselLayoutManager$KeylineRange {
    final com.google.android.material.carousel.KeylineState$Keyline left;
    final com.google.android.material.carousel.KeylineState$Keyline right;

    public CarouselLayoutManager$KeylineRange(com.google.android.material.carousel.KeylineState$Keyline keyline, com.google.android.material.carousel.KeylineState$Keyline keyline2) {
        float value = keyline.loc;
        float value2 = keyline2.loc;
        int value3 = (value == value2 ? 0 : value < value2 ? -1 : 1);
        if (value3 > 0) {
            androidx.core.util.Preconditions.checkArgument(false);
            this.left = keyline;
            this.right = keyline2;
            return;
        }
        androidx.core.util.Preconditions.checkArgument(true);
        this.left = keyline;
        this.right = keyline2;
    }
}
