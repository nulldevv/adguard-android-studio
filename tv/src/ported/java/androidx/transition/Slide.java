package androidx.transition;

/** Slide.java */
public class Slide extends androidx.transition.Visibility {
    private static final String PROPNAME_SCREEN_POSITION = "android:slide:screenPosition";
    private static final android.animation.TimeInterpolator sAccelerate;
    private static final androidx.transition.Slide$CalculateSlide sCalculateBottom;
    private static final androidx.transition.Slide$CalculateSlide sCalculateEnd;
    private static final androidx.transition.Slide$CalculateSlide sCalculateLeft;
    private static final androidx.transition.Slide$CalculateSlide sCalculateRight;
    private static final androidx.transition.Slide$CalculateSlide sCalculateStart;
    private static final androidx.transition.Slide$CalculateSlide sCalculateTop;
    private static final android.animation.TimeInterpolator sDecelerate;
    private androidx.transition.Slide$CalculateSlide mSlideCalculator;
    private int mSlideEdge;

    static {
        android.view.animation.DecelerateInterpolator decelerateInterpolator = new android.view.animation.DecelerateInterpolator();
        sDecelerate = decelerateInterpolator;
        android.view.animation.AccelerateInterpolator accelerateInterpolator = new android.view.animation.AccelerateInterpolator();
        sAccelerate = accelerateInterpolator;
        androidx.transition.Slide$1 item = new androidx.transition.Slide$1();
        sCalculateLeft = item;
        androidx.transition.Slide$2 item2 = new androidx.transition.Slide$2();
        sCalculateStart = item2;
        androidx.transition.Slide$3 item3 = new androidx.transition.Slide$3();
        sCalculateTop = item3;
        androidx.transition.Slide$4 item4 = new androidx.transition.Slide$4();
        sCalculateRight = item4;
        androidx.transition.Slide$5 item5 = new androidx.transition.Slide$5();
        sCalculateEnd = item5;
        androidx.transition.Slide$6 item6 = new androidx.transition.Slide$6();
        sCalculateBottom = item6;
    }

    public Slide() {
        super();
        androidx.transition.Slide$CalculateSlide calculateSlide = androidx.transition.Slide.sCalculateBottom;
        this.mSlideCalculator = calculateSlide;
        this.mSlideEdge = 80;
        this.setSlideEdge(80);
    }

    public Slide(int value) {
        super();
        androidx.transition.Slide$CalculateSlide calculateSlide = androidx.transition.Slide.sCalculateBottom;
        this.mSlideCalculator = calculateSlide;
        this.mSlideEdge = 80;
        this.setSlideEdge(value);
    }

    public Slide(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        androidx.transition.Slide$CalculateSlide calculateSlide = androidx.transition.Slide.sCalculateBottom;
        this.mSlideCalculator = calculateSlide;
        this.mSlideEdge = 80;
        int[] array = androidx.transition.Styleable.SLIDE;
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes(attributeSet, array);
        org.xmlpull.v1.XmlPullParser xmlPullParser = (org.xmlpull.v1.XmlPullParser) attributeSet;
        int value = androidx.core.content.res.TypedArrayUtils.getNamedInt(typedArray, xmlPullParser, "slideEdge", 0, 80);
        typedArray.recycle();
        this.setSlideEdge(value);
    }

    private void captureValues(androidx.transition.TransitionValues transitionValues) {
        android.view.View view = transitionValues.view;
        int[] array = new int[2];
        view.getLocationOnScreen(array);
        java.util.Map map = transitionValues.values;
        map.put((Object) "android:slide:screenPosition", (Object) array);
    }

    public void captureEndValues(androidx.transition.TransitionValues transitionValues) {
        super.captureEndValues(transitionValues);
        this.captureValues(transitionValues);
    }

    public void captureStartValues(androidx.transition.TransitionValues transitionValues) {
        super.captureStartValues(transitionValues);
        this.captureValues(transitionValues);
    }

    public int getSlideEdge() {
        return this.mSlideEdge;
    }

    public android.animation.Animator onAppear(android.view.ViewGroup viewGroup, android.view.View view, androidx.transition.TransitionValues transitionValues, androidx.transition.TransitionValues transitionValues2) {
        if (transitionValues2 != null) {
            java.util.Map map = transitionValues2.values;
            Object object = map.get((Object) "android:slide:screenPosition");
            int[] array = (int[]) object;
            float value = view.getTranslationX();
            float value2 = view.getTranslationY();
            androidx.transition.Slide$CalculateSlide calculateSlide = this.mSlideCalculator;
            float value3 = calculateSlide.getGoneX(viewGroup, view);
            androidx.transition.Slide$CalculateSlide calculateSlide2 = this.mSlideCalculator;
            float value4 = calculateSlide2.getGoneY(viewGroup, view);
            int value5 = array[0];
            int value6 = array[1];
            android.animation.TimeInterpolator timeInterpolator = androidx.transition.Slide.sDecelerate;
            return androidx.transition.TranslationAnimationCreator.createAnimation(view, transitionValues2, value5, value6, value3, value4, value, value2, timeInterpolator, (androidx.transition.Transition) this);
        }
        return null;
    }

    public android.animation.Animator onDisappear(android.view.ViewGroup viewGroup, android.view.View view, androidx.transition.TransitionValues transitionValues, androidx.transition.TransitionValues transitionValues2) {
        if (transitionValues != null) {
            java.util.Map map = transitionValues.values;
            Object object = map.get((Object) "android:slide:screenPosition");
            int[] array = (int[]) object;
            float value = view.getTranslationX();
            float value2 = view.getTranslationY();
            androidx.transition.Slide$CalculateSlide calculateSlide = this.mSlideCalculator;
            float value3 = calculateSlide.getGoneX(viewGroup, view);
            androidx.transition.Slide$CalculateSlide calculateSlide2 = this.mSlideCalculator;
            float value4 = calculateSlide2.getGoneY(viewGroup, view);
            int value5 = array[0];
            int value6 = array[1];
            android.animation.TimeInterpolator timeInterpolator = androidx.transition.Slide.sAccelerate;
            return androidx.transition.TranslationAnimationCreator.createAnimation(view, transitionValues, value5, value6, value, value2, value3, value4, timeInterpolator, (androidx.transition.Transition) this);
        }
        return null;
    }

    public void setSlideEdge(int value) {
        if (value == 3) {
            androidx.transition.Slide$CalculateSlide calculateSlide = androidx.transition.Slide.sCalculateLeft;
            this.mSlideCalculator = calculateSlide;
            this.mSlideEdge = value;
            androidx.transition.SidePropagation sidePropagation = new androidx.transition.SidePropagation();
            sidePropagation.setSide(value);
            this.setPropagation((androidx.transition.TransitionPropagation) sidePropagation);
            return;
        }
        if (value == 5) {
            androidx.transition.Slide$CalculateSlide calculateSlide2 = androidx.transition.Slide.sCalculateRight;
            this.mSlideCalculator = calculateSlide2;
            this.mSlideEdge = value;
            androidx.transition.SidePropagation sidePropagation2 = new androidx.transition.SidePropagation();
            sidePropagation2.setSide(value);
            this.setPropagation((androidx.transition.TransitionPropagation) sidePropagation2);
            return;
        }
        if (value == 48) {
            androidx.transition.Slide$CalculateSlide calculateSlide3 = androidx.transition.Slide.sCalculateTop;
            this.mSlideCalculator = calculateSlide3;
            this.mSlideEdge = value;
            androidx.transition.SidePropagation sidePropagation3 = new androidx.transition.SidePropagation();
            sidePropagation3.setSide(value);
            this.setPropagation((androidx.transition.TransitionPropagation) sidePropagation3);
            return;
        }
        if (value == 80) {
            androidx.transition.Slide$CalculateSlide calculateSlide4 = androidx.transition.Slide.sCalculateBottom;
            this.mSlideCalculator = calculateSlide4;
            this.mSlideEdge = value;
            androidx.transition.SidePropagation sidePropagation4 = new androidx.transition.SidePropagation();
            sidePropagation4.setSide(value);
            this.setPropagation((androidx.transition.TransitionPropagation) sidePropagation4);
            return;
        }
        if (value == 0x800003) {
            androidx.transition.Slide$CalculateSlide calculateSlide5 = androidx.transition.Slide.sCalculateStart;
            this.mSlideCalculator = calculateSlide5;
            this.mSlideEdge = value;
            androidx.transition.SidePropagation sidePropagation5 = new androidx.transition.SidePropagation();
            sidePropagation5.setSide(value);
            this.setPropagation((androidx.transition.TransitionPropagation) sidePropagation5);
            return;
        }
        if (value != 0x800005) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Invalid slide direction");
            throw illegalArgumentException;
        }
        androidx.transition.Slide$CalculateSlide calculateSlide6 = androidx.transition.Slide.sCalculateEnd;
        this.mSlideCalculator = calculateSlide6;
        this.mSlideEdge = value;
        androidx.transition.SidePropagation sidePropagation6 = new androidx.transition.SidePropagation();
        sidePropagation6.setSide(value);
        this.setPropagation((androidx.transition.TransitionPropagation) sidePropagation6);
    }
}
