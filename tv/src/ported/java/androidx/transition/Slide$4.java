package androidx.transition;

/** Slide.java */
class Slide$4 extends androidx.transition.Slide$CalculateSlideHorizontal {
    public Slide$4() {
        super((androidx.transition.Slide$1) null);
    }

    public float getGoneX(android.view.ViewGroup viewGroup, android.view.View view) {
        float value = view.getTranslationX();
        int value2 = ((android.view.View) viewGroup).getWidth();
        float value3 = (float) value2;
        return (value + value3);
    }
}
