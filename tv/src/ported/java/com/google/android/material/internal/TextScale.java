package com.google.android.material.internal;

/** TextScale.java */
public class TextScale extends androidx.transition.Transition {
    private static final String PROPNAME_SCALE = "android:textscale:scale";

    public TextScale() {
        super();
    }

    private void captureValues(androidx.transition.TransitionValues transitionValues) {
        android.view.View view = transitionValues.view;
        boolean flag = view instanceof android.widget.TextView;
        if (!flag) {
            return;
        }
        android.widget.TextView textView = (android.widget.TextView) view;
        java.util.Map map = transitionValues.values;
        float value = ((android.view.View) textView).getScaleX();
        Float item = Float.valueOf(value);
        map.put((Object) "android:textscale:scale", (Object) item);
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
        if (transitionValues2 == null) {
            return null;
        }
        android.view.View view = transitionValues.view;
        boolean flag = view instanceof android.widget.TextView;
        if (!flag) {
            return null;
        }
        android.view.View view2 = transitionValues2.view;
        boolean flag2 = view2 instanceof android.widget.TextView;
        if (flag2) {
            android.widget.TextView textView = (android.widget.TextView) view2;
            java.util.Map map = transitionValues.values;
            java.util.Map map2 = transitionValues2.values;
            Object object = map.get((Object) "android:textscale:scale");
            if (object == null) {
                Object object2 = map2.get((Object) "android:textscale:scale");
                if (object2 == null) {
                    int value = (1.0f == 1.0f ? 0 : 1.0f > 1.0f ? 1 : -1);
                    if (value != 0) {
                        float[] array = new float[2];
                        array[0] = 1.0f;
                        array[1] = 1.0f;
                        android.animation.ValueAnimator valueAnimator = android.animation.ValueAnimator.ofFloat(array);
                        com.google.android.material.internal.TextScale$1 item = new com.google.android.material.internal.TextScale$1(this, textView);
                        valueAnimator.addUpdateListener((android.animation.ValueAnimator.AnimatorUpdateListener) item);
                        return valueAnimator;
                    }
                    return null;
                }
                Object object3 = map2.get((Object) "android:textscale:scale");
                Float item2 = (Float) object3;
                float value2 = item2.floatValue();
                int value3 = (1.0f == value2 ? 0 : 1.0f > value2 ? 1 : -1);
                if (value3 != 0) {
                    float[] array2 = new float[2];
                    array2[0] = 1.0f;
                    array2[1] = value2;
                    android.animation.ValueAnimator valueAnimator2 = android.animation.ValueAnimator.ofFloat(array2);
                    com.google.android.material.internal.TextScale$1 item3 = new com.google.android.material.internal.TextScale$1(this, textView);
                    valueAnimator2.addUpdateListener((android.animation.ValueAnimator.AnimatorUpdateListener) item3);
                    return valueAnimator2;
                }
                return null;
            }
            Object object4 = map.get((Object) "android:textscale:scale");
            Float item4 = (Float) object4;
            float value4 = item4.floatValue();
            Object object5 = map2.get((Object) "android:textscale:scale");
            if (object5 == null) {
                int value5 = (value4 == 1.0f ? 0 : value4 > 1.0f ? 1 : -1);
                if (value5 != 0) {
                    float[] array3 = new float[2];
                    array3[0] = value4;
                    array3[1] = 1.0f;
                    android.animation.ValueAnimator valueAnimator3 = android.animation.ValueAnimator.ofFloat(array3);
                    com.google.android.material.internal.TextScale$1 item5 = new com.google.android.material.internal.TextScale$1(this, textView);
                    valueAnimator3.addUpdateListener((android.animation.ValueAnimator.AnimatorUpdateListener) item5);
                    return valueAnimator3;
                }
                return null;
            }
            Object object6 = map2.get((Object) "android:textscale:scale");
            Float item6 = (Float) object6;
            float value6 = item6.floatValue();
            int value7 = (value4 == value6 ? 0 : value4 > value6 ? 1 : -1);
            if (value7 != 0) {
                float[] array4 = new float[2];
                array4[0] = value4;
                array4[1] = value6;
                android.animation.ValueAnimator valueAnimator4 = android.animation.ValueAnimator.ofFloat(array4);
                com.google.android.material.internal.TextScale$1 item7 = new com.google.android.material.internal.TextScale$1(this, textView);
                valueAnimator4.addUpdateListener((android.animation.ValueAnimator.AnimatorUpdateListener) item7);
                return valueAnimator4;
            }
            return null;
        }
        return null;
    }
}
