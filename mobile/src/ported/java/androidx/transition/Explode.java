package androidx.transition;

/** Explode.java */
public class Explode extends androidx.transition.Visibility {
    private static final String PROPNAME_SCREEN_BOUNDS = "android:explode:screenBounds";
    private static final android.animation.TimeInterpolator sAccelerate;
    private static final android.animation.TimeInterpolator sDecelerate;
    private int[] mTempLoc;

    static {
        android.view.animation.DecelerateInterpolator decelerateInterpolator = new android.view.animation.DecelerateInterpolator();
        sDecelerate = decelerateInterpolator;
        android.view.animation.AccelerateInterpolator accelerateInterpolator = new android.view.animation.AccelerateInterpolator();
        sAccelerate = accelerateInterpolator;
    }

    public Explode() {
        super();
        int[] array = new int[2];
        this.mTempLoc = array;
        androidx.transition.CircularPropagation circularPropagation = new androidx.transition.CircularPropagation();
        this.setPropagation((androidx.transition.TransitionPropagation) circularPropagation);
    }

    public Explode(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        int[] array = new int[2];
        this.mTempLoc = array;
        androidx.transition.CircularPropagation circularPropagation = new androidx.transition.CircularPropagation();
        this.setPropagation((androidx.transition.TransitionPropagation) circularPropagation);
    }

    private static float calculateDistance(float value, float value2) {
        float value3 = (value * value);
        float value4 = (value2 * value2);
        float value5 = (value3 + value4);
        double value6 = (double) value5;
        double value7 = Math.sqrt(value6);
        return (float) value7;
    }

    private static float calculateMaxDistance(android.view.View view, int value, int value2) {
        int value3 = view.getWidth();
        int value4 = (value3 - value);
        int value5 = Math.max(value, value4);
        int value6 = view.getHeight();
        int value7 = (value6 - value2);
        int value8 = Math.max(value2, value7);
        float value9 = (float) value5;
        float value10 = (float) value8;
        return androidx.transition.Explode.calculateDistance(value9, value10);
    }

    private void calculateOut(android.view.View view, android.graphics.Rect rect, int[] array) {
        int[] array2 = this.mTempLoc;
        view.getLocationOnScreen(array2);
        int[] array3 = this.mTempLoc;
        int value = array3[0];
        int value2 = array3[1];
        android.graphics.Rect rect2 = this.getEpicenter();
        if (rect2 != null) {
            int value3 = rect2.centerX();
            int value4 = rect2.centerY();
            int value5 = rect.centerX();
            int value6 = rect.centerY();
            int value7 = (value5 - value3);
            float value8 = (float) value7;
            int value9 = (value6 - value4);
            float value10 = (float) value9;
            int value11 = (value8 == 0.0f ? 0 : value8 > 0.0f ? 1 : -1);
            if (value11 != 0) {
                float value12 = androidx.transition.Explode.calculateDistance(value8, value10);
                float value13 = (value8 / value12);
                float value14 = (value10 / value12);
                int value15 = (value3 - value);
                int value16 = (value4 - value2);
                float value17 = androidx.transition.Explode.calculateMaxDistance(view, value15, value16);
                float value18 = (value13 * value17);
                int value19 = Math.round(value18);
                array[0] = value19;
                float value20 = (value17 * value14);
                int value21 = Math.round(value20);
                array[1] = value21;
                return;
            }
            int value22 = (value10 == 0.0f ? 0 : value10 > 0.0f ? 1 : -1);
            if (value22 != 0) {
                float value23 = androidx.transition.Explode.calculateDistance(value8, value10);
                float value24 = (value8 / value23);
                float value25 = (value10 / value23);
                int value26 = (value3 - value);
                int value27 = (value4 - value2);
                float value28 = androidx.transition.Explode.calculateMaxDistance(view, value26, value27);
                float value29 = (value24 * value28);
                int value30 = Math.round(value29);
                array[0] = value30;
                float value31 = (value28 * value25);
                int value32 = Math.round(value31);
                array[1] = value32;
                return;
            }
            double value33 = Math.random();
            double value34 = (value33 * 2.0d);
            float value35 = (float) value34;
            float value36 = (value35 - 1.0f);
            double value37 = Math.random();
            double value38 = (value37 * 2.0d);
            float value39 = (float) value38;
            float value40 = (value39 - 1.0f);
            float value41 = androidx.transition.Explode.calculateDistance(value36, value40);
            float value42 = (value36 / value41);
            float value43 = (value40 / value41);
            int value44 = (value3 - value);
            int value45 = (value4 - value2);
            float value46 = androidx.transition.Explode.calculateMaxDistance(view, value44, value45);
            float value47 = (value42 * value46);
            int value48 = Math.round(value47);
            array[0] = value48;
            float value49 = (value46 * value43);
            int value50 = Math.round(value49);
            array[1] = value50;
            return;
        }
        int value51 = view.getWidth();
        int value52 = (value51 / 2);
        int value53 = (value52 + value);
        float value54 = view.getTranslationX();
        int value55 = Math.round(value54);
        int value56 = (value53 + value55);
        int value57 = view.getHeight();
        int value58 = (value57 / 2);
        int value59 = (value58 + value2);
        float value60 = view.getTranslationY();
        int value61 = Math.round(value60);
        int value62 = (value59 + value61);
        int value63 = rect.centerX();
        int value64 = rect.centerY();
        int value65 = (value63 - value56);
        float value66 = (float) value65;
        int value67 = (value64 - value62);
        float value68 = (float) value67;
        int value69 = (value66 == 0.0f ? 0 : value66 > 0.0f ? 1 : -1);
        if (value69 != 0) {
            float value70 = androidx.transition.Explode.calculateDistance(value66, value68);
            float value71 = (value66 / value70);
            float value72 = (value68 / value70);
            int value73 = (value56 - value);
            int value74 = (value62 - value2);
            float value75 = androidx.transition.Explode.calculateMaxDistance(view, value73, value74);
            float value76 = (value71 * value75);
            int value77 = Math.round(value76);
            array[0] = value77;
            float value78 = (value75 * value72);
            int value79 = Math.round(value78);
            array[1] = value79;
            return;
        }
        int value80 = (value68 == 0.0f ? 0 : value68 > 0.0f ? 1 : -1);
        if (value80 != 0) {
            float value81 = androidx.transition.Explode.calculateDistance(value66, value68);
            float value82 = (value66 / value81);
            float value83 = (value68 / value81);
            int value84 = (value56 - value);
            int value85 = (value62 - value2);
            float value86 = androidx.transition.Explode.calculateMaxDistance(view, value84, value85);
            float value87 = (value82 * value86);
            int value88 = Math.round(value87);
            array[0] = value88;
            float value89 = (value86 * value83);
            int value90 = Math.round(value89);
            array[1] = value90;
            return;
        }
        double value91 = Math.random();
        double value92 = (value91 * 2.0d);
        float value93 = (float) value92;
        float value94 = (value93 - 1.0f);
        double value95 = Math.random();
        double value96 = (value95 * 2.0d);
        float value97 = (float) value96;
        float value98 = (value97 - 1.0f);
        float value99 = androidx.transition.Explode.calculateDistance(value94, value98);
        float value100 = (value94 / value99);
        float value101 = (value98 / value99);
        int value102 = (value56 - value);
        int value103 = (value62 - value2);
        float value104 = androidx.transition.Explode.calculateMaxDistance(view, value102, value103);
        float value105 = (value100 * value104);
        int value106 = Math.round(value105);
        array[0] = value106;
        float value107 = (value104 * value101);
        int value108 = Math.round(value107);
        array[1] = value108;
    }

    private void captureValues(androidx.transition.TransitionValues transitionValues) {
        android.view.View view = transitionValues.view;
        int[] array = this.mTempLoc;
        view.getLocationOnScreen(array);
        int[] array2 = this.mTempLoc;
        int value = array2[0];
        int value2 = array2[1];
        int value3 = view.getWidth();
        int value4 = (value3 + value);
        int value5 = view.getHeight();
        int value6 = (value5 + value2);
        java.util.Map map = transitionValues.values;
        android.graphics.Rect rect = new android.graphics.Rect(value, value2, value4, value6);
        map.put((Object) "android:explode:screenBounds", (Object) rect);
    }

    public void captureEndValues(androidx.transition.TransitionValues transitionValues) {
        super.captureEndValues(transitionValues);
        this.captureValues(transitionValues);
    }

    public void captureStartValues(androidx.transition.TransitionValues transitionValues) {
        super.captureStartValues(transitionValues);
        this.captureValues(transitionValues);
    }

    public android.animation.Animator onAppear(android.view.ViewGroup viewGroup, android.view.View view, androidx.transition.TransitionValues transitionValues, androidx.transition.TransitionValues transitionValues2) {
        if (transitionValues2 != null) {
            java.util.Map map = transitionValues2.values;
            Object object = map.get((Object) "android:explode:screenBounds");
            android.graphics.Rect rect = (android.graphics.Rect) object;
            float value = view.getTranslationX();
            float value2 = view.getTranslationY();
            int[] array = this.mTempLoc;
            this.calculateOut((android.view.View) viewGroup, rect, array);
            int[] array2 = this.mTempLoc;
            int value3 = array2[0];
            float value4 = (float) value3;
            float value5 = (value + value4);
            int value6 = array2[1];
            float value7 = (float) value6;
            float value8 = (value2 + value7);
            int value9 = rect.left;
            int value10 = rect.top;
            android.animation.TimeInterpolator timeInterpolator = androidx.transition.Explode.sDecelerate;
            return androidx.transition.TranslationAnimationCreator.createAnimation(view, transitionValues2, value9, value10, value5, value8, value, value2, timeInterpolator, (androidx.transition.Transition) this);
        }
        return null;
    }

    public android.animation.Animator onDisappear(android.view.ViewGroup viewGroup, android.view.View view, androidx.transition.TransitionValues transitionValues, androidx.transition.TransitionValues transitionValues2) {
        if (transitionValues != null) {
            java.util.Map map = transitionValues.values;
            Object object = map.get((Object) "android:explode:screenBounds");
            android.graphics.Rect rect = (android.graphics.Rect) object;
            int value = rect.left;
            int value2 = rect.top;
            float value3 = view.getTranslationX();
            float value4 = view.getTranslationY();
            android.view.View view2 = transitionValues.view;
            int value5 = androidx.transition.R.id.transition_position;
            Object object2 = view2.getTag(value5);
            int[] array = (int[]) object2;
            if (array == null) {
                int[] array2 = this.mTempLoc;
                this.calculateOut((android.view.View) viewGroup, rect, array2);
                int[] array3 = this.mTempLoc;
                int value6 = array3[0];
                float value7 = (float) value6;
                float value8 = (value3 + value7);
                int value9 = array3[1];
                float value10 = (float) value9;
                float value11 = (value4 + value10);
                android.animation.TimeInterpolator timeInterpolator = androidx.transition.Explode.sAccelerate;
                return androidx.transition.TranslationAnimationCreator.createAnimation(view, transitionValues, value, value2, value3, value4, value8, value11, timeInterpolator, (androidx.transition.Transition) this);
            }
            int value12 = array[0];
            int value13 = rect.left;
            int value14 = (value12 - value13);
            float value15 = (float) value14;
            float value16 = (value15 + value3);
            int value17 = array[1];
            int value18 = rect.top;
            int value19 = (value17 - value18);
            float value20 = (float) value19;
            float value21 = (value20 + value4);
            rect.offsetTo(value12, value17);
            int[] array4 = this.mTempLoc;
            this.calculateOut((android.view.View) viewGroup, rect, array4);
            int[] array5 = this.mTempLoc;
            int value22 = array5[0];
            float value23 = (float) value22;
            float value24 = (value16 + value23);
            int value25 = array5[1];
            float value26 = (float) value25;
            float value27 = (value21 + value26);
            android.animation.TimeInterpolator timeInterpolator2 = androidx.transition.Explode.sAccelerate;
            return androidx.transition.TranslationAnimationCreator.createAnimation(view, transitionValues, value, value2, value3, value4, value24, value27, timeInterpolator2, (androidx.transition.Transition) this);
        }
        return null;
    }
}
