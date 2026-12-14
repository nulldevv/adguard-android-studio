package androidx.transition;

/** TranslationAnimationCreator.java */
class TranslationAnimationCreator {
    private TranslationAnimationCreator() {}

    public static android.animation.Animator createAnimation(android.view.View view, androidx.transition.TransitionValues transitionValues, int value, int value2, float value3, float value4, float value5, float value6, android.animation.TimeInterpolator timeInterpolator, androidx.transition.Transition transition) {
        float value7 = view.getTranslationX();
        float value8 = view.getTranslationY();
        android.view.View view2 = transitionValues.view;
        int value9 = androidx.transition.R.id.transition_position;
        Object object = view2.getTag(value9);
        int[] array = (int[]) object;
        if (array == null) {
            float value10 = (value3 - value7);
            int value11 = Math.round(value10);
            int value12 = (value11 + value);
            float value13 = (value4 - value8);
            int value14 = Math.round(value13);
            int value15 = (value2 + value14);
            view.setTranslationX(value3);
            view.setTranslationY(value4);
            int value16 = (value3 == value5 ? 0 : value3 > value5 ? 1 : -1);
            if (value16 != 0) {
                android.util.Property property = android.view.View.TRANSLATION_X;
                float[] array2 = new float[2];
                array2[0] = value3;
                array2[1] = value5;
                android.animation.PropertyValuesHolder propertyValuesHolder = android.animation.PropertyValuesHolder.ofFloat(property, array2);
                android.util.Property property2 = android.view.View.TRANSLATION_Y;
                float[] array3 = new float[2];
                array3[0] = value4;
                array3[1] = value6;
                android.animation.PropertyValuesHolder propertyValuesHolder2 = android.animation.PropertyValuesHolder.ofFloat(property2, array3);
                android.animation.PropertyValuesHolder[] array4 = new android.animation.PropertyValuesHolder[] {propertyValuesHolder, propertyValuesHolder2};
                android.animation.ObjectAnimator objectAnimator = android.animation.ObjectAnimator.ofPropertyValuesHolder((Object) view, array4);
                android.view.View view3 = transitionValues.view;
                androidx.transition.TranslationAnimationCreator$TransitionPositionListener transitionPositionListener = new androidx.transition.TranslationAnimationCreator$TransitionPositionListener(view, view3, value12, value15, value7, value8);
                transition.addListener((androidx.transition.Transition$TransitionListener) transitionPositionListener);
                ((android.animation.Animator) objectAnimator).addListener((android.animation.Animator.AnimatorListener) transitionPositionListener);
                androidx.transition.AnimatorUtils.addPauseListener((android.animation.Animator) objectAnimator, (android.animation.AnimatorListenerAdapter) transitionPositionListener);
                ((android.animation.Animator) objectAnimator).setInterpolator(timeInterpolator);
                return objectAnimator;
            }
            int value17 = (value4 == value6 ? 0 : value4 > value6 ? 1 : -1);
            if (value17 != 0) {
                android.util.Property property3 = android.view.View.TRANSLATION_X;
                float[] array5 = new float[2];
                array5[0] = value3;
                array5[1] = value5;
                android.animation.PropertyValuesHolder propertyValuesHolder3 = android.animation.PropertyValuesHolder.ofFloat(property3, array5);
                android.util.Property property4 = android.view.View.TRANSLATION_Y;
                float[] array6 = new float[2];
                array6[0] = value4;
                array6[1] = value6;
                android.animation.PropertyValuesHolder propertyValuesHolder4 = android.animation.PropertyValuesHolder.ofFloat(property4, array6);
                android.animation.PropertyValuesHolder[] array7 = new android.animation.PropertyValuesHolder[] {propertyValuesHolder3, propertyValuesHolder4};
                android.animation.ObjectAnimator objectAnimator2 = android.animation.ObjectAnimator.ofPropertyValuesHolder((Object) view, array7);
                android.view.View view4 = transitionValues.view;
                androidx.transition.TranslationAnimationCreator$TransitionPositionListener transitionPositionListener2 = new androidx.transition.TranslationAnimationCreator$TransitionPositionListener(view, view4, value12, value15, value7, value8);
                transition.addListener((androidx.transition.Transition$TransitionListener) transitionPositionListener2);
                ((android.animation.Animator) objectAnimator2).addListener((android.animation.Animator.AnimatorListener) transitionPositionListener2);
                androidx.transition.AnimatorUtils.addPauseListener((android.animation.Animator) objectAnimator2, (android.animation.AnimatorListenerAdapter) transitionPositionListener2);
                ((android.animation.Animator) objectAnimator2).setInterpolator(timeInterpolator);
                return objectAnimator2;
            }
            return null;
        }
        int value18 = array[0];
        int value19 = (value18 - value);
        float value20 = (float) value19;
        float value21 = (value20 + value7);
        int value22 = array[1];
        int value23 = (value22 - value2);
        float value24 = (float) value23;
        float value25 = (value24 + value8);
        float value26 = (value21 - value7);
        int value27 = Math.round(value26);
        int value28 = (value27 + value);
        float value29 = (value25 - value8);
        int value30 = Math.round(value29);
        int value31 = (value2 + value30);
        view.setTranslationX(value21);
        view.setTranslationY(value25);
        int value32 = (value21 == value5 ? 0 : value21 > value5 ? 1 : -1);
        if (value32 != 0) {
            android.util.Property property5 = android.view.View.TRANSLATION_X;
            float[] array8 = new float[2];
            array8[0] = value21;
            array8[1] = value5;
            android.animation.PropertyValuesHolder propertyValuesHolder5 = android.animation.PropertyValuesHolder.ofFloat(property5, array8);
            android.util.Property property6 = android.view.View.TRANSLATION_Y;
            float[] array9 = new float[2];
            array9[0] = value25;
            array9[1] = value6;
            android.animation.PropertyValuesHolder propertyValuesHolder6 = android.animation.PropertyValuesHolder.ofFloat(property6, array9);
            android.animation.PropertyValuesHolder[] array10 = new android.animation.PropertyValuesHolder[] {propertyValuesHolder5, propertyValuesHolder6};
            android.animation.ObjectAnimator objectAnimator3 = android.animation.ObjectAnimator.ofPropertyValuesHolder((Object) view, array10);
            android.view.View view5 = transitionValues.view;
            androidx.transition.TranslationAnimationCreator$TransitionPositionListener transitionPositionListener3 = new androidx.transition.TranslationAnimationCreator$TransitionPositionListener(view, view5, value28, value31, value7, value8);
            transition.addListener((androidx.transition.Transition$TransitionListener) transitionPositionListener3);
            ((android.animation.Animator) objectAnimator3).addListener((android.animation.Animator.AnimatorListener) transitionPositionListener3);
            androidx.transition.AnimatorUtils.addPauseListener((android.animation.Animator) objectAnimator3, (android.animation.AnimatorListenerAdapter) transitionPositionListener3);
            ((android.animation.Animator) objectAnimator3).setInterpolator(timeInterpolator);
            return objectAnimator3;
        }
        int value33 = (value25 == value6 ? 0 : value25 > value6 ? 1 : -1);
        if (value33 != 0) {
            android.util.Property property7 = android.view.View.TRANSLATION_X;
            float[] array11 = new float[2];
            array11[0] = value21;
            array11[1] = value5;
            android.animation.PropertyValuesHolder propertyValuesHolder7 = android.animation.PropertyValuesHolder.ofFloat(property7, array11);
            android.util.Property property8 = android.view.View.TRANSLATION_Y;
            float[] array12 = new float[2];
            array12[0] = value25;
            array12[1] = value6;
            android.animation.PropertyValuesHolder propertyValuesHolder8 = android.animation.PropertyValuesHolder.ofFloat(property8, array12);
            android.animation.PropertyValuesHolder[] array13 = new android.animation.PropertyValuesHolder[] {propertyValuesHolder7, propertyValuesHolder8};
            android.animation.ObjectAnimator objectAnimator4 = android.animation.ObjectAnimator.ofPropertyValuesHolder((Object) view, array13);
            android.view.View view6 = transitionValues.view;
            androidx.transition.TranslationAnimationCreator$TransitionPositionListener transitionPositionListener4 = new androidx.transition.TranslationAnimationCreator$TransitionPositionListener(view, view6, value28, value31, value7, value8);
            transition.addListener((androidx.transition.Transition$TransitionListener) transitionPositionListener4);
            ((android.animation.Animator) objectAnimator4).addListener((android.animation.Animator.AnimatorListener) transitionPositionListener4);
            androidx.transition.AnimatorUtils.addPauseListener((android.animation.Animator) objectAnimator4, (android.animation.AnimatorListenerAdapter) transitionPositionListener4);
            ((android.animation.Animator) objectAnimator4).setInterpolator(timeInterpolator);
            return objectAnimator4;
        }
        return null;
    }
}
