package androidx.transition;

/** Slide.java */
class Slide$6 extends androidx.transition.Slide$CalculateSlideVertical {
    public Slide$6() {
        super((androidx.transition.Slide$1) null);
    }

    public float getGoneY(android.view.ViewGroup viewGroup, android.view.View view) {
        float value = view.getTranslationY();
        int value2 = ((android.view.View) viewGroup).getHeight();
        float value3 = (float) value2;
        return (value + value3);
    }
}
