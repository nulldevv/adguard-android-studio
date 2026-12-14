package androidx.transition;

/** ChangeScroll.java */
public class ChangeScroll extends androidx.transition.Transition {
    private static final String[] PROPERTIES;
    private static final String PROPNAME_SCROLL_X = "android:changeScroll:x";
    private static final String PROPNAME_SCROLL_Y = "android:changeScroll:y";

    static {
        String[] array = new String[] {"android:changeScroll:x", "android:changeScroll:y"};
        PROPERTIES = array;
    }

    public ChangeScroll() {
        super();
    }

    public ChangeScroll(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void captureValues(androidx.transition.TransitionValues transitionValues) {
        java.util.Map map = transitionValues.values;
        android.view.View view = transitionValues.view;
        int value = view.getScrollX();
        Integer integer = Integer.valueOf(value);
        map.put((Object) "android:changeScroll:x", (Object) integer);
        java.util.Map map2 = transitionValues.values;
        android.view.View view2 = transitionValues.view;
        int value2 = view2.getScrollY();
        Integer integer2 = Integer.valueOf(value2);
        map2.put((Object) "android:changeScroll:y", (Object) integer2);
    }

    public void captureEndValues(androidx.transition.TransitionValues transitionValues) {
        this.captureValues(transitionValues);
    }

    public void captureStartValues(androidx.transition.TransitionValues transitionValues) {
        this.captureValues(transitionValues);
    }

    public android.animation.Animator createAnimator(android.view.ViewGroup viewGroup, androidx.transition.TransitionValues transitionValues, androidx.transition.TransitionValues transitionValues2) {
        if (transitionValues == null) {
            return null;
        }
        if (transitionValues2 != null) {
            android.view.View view = transitionValues2.view;
            java.util.Map map = transitionValues.values;
            Object object = map.get((Object) "android:changeScroll:x");
            Integer integer = (Integer) object;
            int value = integer.intValue();
            java.util.Map map2 = transitionValues2.values;
            Object object2 = map2.get((Object) "android:changeScroll:x");
            Integer integer2 = (Integer) object2;
            int value2 = integer2.intValue();
            java.util.Map map3 = transitionValues.values;
            Object object3 = map3.get((Object) "android:changeScroll:y");
            Integer integer3 = (Integer) object3;
            int value3 = integer3.intValue();
            java.util.Map map4 = transitionValues2.values;
            Object object4 = map4.get((Object) "android:changeScroll:y");
            Integer integer4 = (Integer) object4;
            int value4 = integer4.intValue();
            if (value == value2) {
                if (value3 == value4) {
                    return androidx.transition.TransitionUtils.mergeAnimators((android.animation.Animator) null, (android.animation.Animator) null);
                }
                view.setScrollY(value3);
                int[] array = new int[] {value3, value4};
                android.animation.ObjectAnimator objectAnimator = android.animation.ObjectAnimator.ofInt((Object) view, "scrollY", array);
                return androidx.transition.TransitionUtils.mergeAnimators((android.animation.Animator) null, (android.animation.Animator) objectAnimator);
            }
            view.setScrollX(value);
            int[] array2 = new int[] {value, value2};
            android.animation.ObjectAnimator objectAnimator2 = android.animation.ObjectAnimator.ofInt((Object) view, "scrollX", array2);
            if (value3 == value4) {
                return androidx.transition.TransitionUtils.mergeAnimators((android.animation.Animator) objectAnimator2, (android.animation.Animator) null);
            }
            view.setScrollY(value3);
            int[] array3 = new int[] {value3, value4};
            android.animation.ObjectAnimator objectAnimator3 = android.animation.ObjectAnimator.ofInt((Object) view, "scrollY", array3);
            return androidx.transition.TransitionUtils.mergeAnimators((android.animation.Animator) objectAnimator2, (android.animation.Animator) objectAnimator3);
        }
        return null;
    }

    public String[] getTransitionProperties() {
        return androidx.transition.ChangeScroll.PROPERTIES;
    }
}
