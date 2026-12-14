package androidx.transition;

/** Slide.java */
abstract class Slide$CalculateSlideHorizontal implements androidx.transition.Slide$CalculateSlide {
    private Slide$CalculateSlideHorizontal() {}

    public Slide$CalculateSlideHorizontal(androidx.transition.Slide$1 item) {
        this();
    }

    public float getGoneY(android.view.ViewGroup viewGroup, android.view.View view) {
        return view.getTranslationY();
    }
}
