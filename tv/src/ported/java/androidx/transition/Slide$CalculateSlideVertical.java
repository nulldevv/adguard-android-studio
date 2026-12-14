package androidx.transition;

/** Slide.java */
abstract class Slide$CalculateSlideVertical implements androidx.transition.Slide$CalculateSlide {
    private Slide$CalculateSlideVertical() {}

    public Slide$CalculateSlideVertical(androidx.transition.Slide$1 item) {
        this();
    }

    public float getGoneX(android.view.ViewGroup viewGroup, android.view.View view) {
        return view.getTranslationX();
    }
}
