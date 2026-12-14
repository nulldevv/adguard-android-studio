package androidx.transition;

/** Slide.java */
class Slide$2 extends androidx.transition.Slide$CalculateSlideHorizontal {
    public Slide$2() {
        super((androidx.transition.Slide$1) null);
    }

    public float getGoneX(android.view.ViewGroup viewGroup, android.view.View view) {
        int value = androidx.core.view.ViewCompat.getLayoutDirection((android.view.View) viewGroup);
        if (value != 1) {
            float value2 = view.getTranslationX();
            int value3 = ((android.view.View) viewGroup).getWidth();
            float value4 = (float) value3;
            return (value2 - value4);
        }
        float value5 = view.getTranslationX();
        int value6 = ((android.view.View) viewGroup).getWidth();
        float value7 = (float) value6;
        float value8 = (value5 + value7);
        return value8;
    }
}
