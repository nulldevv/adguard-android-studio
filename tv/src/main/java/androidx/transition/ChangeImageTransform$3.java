package androidx.transition;

import android.widget.ImageView.ScaleType;

/** ChangeImageTransform.java */
class ChangeImageTransform$3 {
    private ChangeImageTransform$3() {}

    static final int[] $SwitchMap$android$widget$ImageView$ScaleType;

    static {
        int[] caseByOrdinal = new int[ScaleType.values().length];
        $SwitchMap$android$widget$ImageView$ScaleType = caseByOrdinal;

        try {
            caseByOrdinal[ScaleType.FIT_XY.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$android$widget$ImageView$ScaleType[ScaleType.CENTER_CROP.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }
    }
}
