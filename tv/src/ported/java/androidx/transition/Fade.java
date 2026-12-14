package androidx.transition;

/** Fade.java */
public class Fade extends androidx.transition.Visibility {
    public static final int IN = 1;
    private static final String LOG_TAG = "Fade";
    public static final int OUT = 2;
    private static final String PROPNAME_TRANSITION_ALPHA = "android:fade:transitionAlpha";

    public Fade() {
        super();
    }

    public Fade(int value) {
        super();
        this.setMode(value);
    }

    public Fade(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        int[] array = androidx.transition.Styleable.FADE;
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes(attributeSet, array);
        android.content.res.XmlResourceParser xmlResourceParser = (android.content.res.XmlResourceParser) attributeSet;
        int value = this.getMode();
        int value2 = androidx.core.content.res.TypedArrayUtils.getNamedInt(typedArray, (org.xmlpull.v1.XmlPullParser) xmlResourceParser, "fadingMode", 0, value);
        this.setMode(value2);
        typedArray.recycle();
    }

    private android.animation.Animator createAnimation(android.view.View view, float value, float value2) {
        int value3 = (value == value2 ? 0 : value > value2 ? 1 : -1);
        if (value3 != 0) {
            androidx.transition.ViewUtils.setTransitionAlpha(view, value);
            android.util.Property property = androidx.transition.ViewUtils.TRANSITION_ALPHA;
            float[] array = new float[1];
            array[0] = value2;
            android.animation.ObjectAnimator objectAnimator = android.animation.ObjectAnimator.ofFloat((Object) view, property, array);
            androidx.transition.Fade$FadeAnimatorListener fadeAnimatorListener = new androidx.transition.Fade$FadeAnimatorListener(view);
            ((android.animation.Animator) objectAnimator).addListener((android.animation.Animator.AnimatorListener) fadeAnimatorListener);
            androidx.transition.Fade$1 item = new androidx.transition.Fade$1(this, view);
            this.addListener((androidx.transition.Transition$TransitionListener) item);
            return objectAnimator;
        }
        return null;
    }

    private static float getStartAlpha(androidx.transition.TransitionValues transitionValues, float value) {
        if (transitionValues == null) {
            return value;
        }
        java.util.Map map = transitionValues.values;
        Object object = map.get((Object) "android:fade:transitionAlpha");
        Float item = (Float) object;
        if (item == null) {
            return value;
        }
        return item.floatValue();
    }

    public void captureStartValues(androidx.transition.TransitionValues transitionValues) {
        super.captureStartValues(transitionValues);
        java.util.Map map = transitionValues.values;
        android.view.View view = transitionValues.view;
        float value = androidx.transition.ViewUtils.getTransitionAlpha(view);
        Float item = Float.valueOf(value);
        map.put((Object) "android:fade:transitionAlpha", (Object) item);
    }

    public android.animation.Animator onAppear(android.view.ViewGroup viewGroup, android.view.View view, androidx.transition.TransitionValues transitionValues, androidx.transition.TransitionValues transitionValues2) {
        float value = androidx.transition.Fade.getStartAlpha(transitionValues, 0.0f);
        int value2 = (value == 1.0f ? 0 : value > 1.0f ? 1 : -1);
        if (value2 != 0) {
            return this.createAnimation(view, value, 1.0f);
        }
        return this.createAnimation(view, 0.0f, 1.0f);
    }

    public android.animation.Animator onDisappear(android.view.ViewGroup viewGroup, android.view.View view, androidx.transition.TransitionValues transitionValues, androidx.transition.TransitionValues transitionValues2) {
        androidx.transition.ViewUtils.saveNonTransitionAlpha(view);
        float value = androidx.transition.Fade.getStartAlpha(transitionValues, 1.0f);
        return this.createAnimation(view, value, 0.0f);
    }
}
