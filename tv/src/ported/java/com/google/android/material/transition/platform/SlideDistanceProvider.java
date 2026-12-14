package com.google.android.material.transition.platform;

/** SlideDistanceProvider.java */
public final class SlideDistanceProvider implements com.google.android.material.transition.platform.VisibilityAnimatorProvider {
    private static final int DEFAULT_DISTANCE = -1;
    private int slideDistance;
    private int slideEdge;

    public SlideDistanceProvider(int value) {
        this.slideDistance = -1;
        this.slideEdge = value;
    }

    private static android.animation.Animator createTranslationAppearAnimator(android.view.View view, android.view.View view2, int value, int value2) {
        float value3 = view2.getTranslationX();
        float value4 = view2.getTranslationY();
        if (value == 3) {
            float value5 = (float) value2;
            float value6 = (value5 + value3);
            return com.google.android.material.transition.platform.SlideDistanceProvider.createTranslationXAnimator(view2, value6, value3, value3);
        }
        if (value == 5) {
            float value7 = (float) value2;
            float value8 = (value3 - value7);
            return com.google.android.material.transition.platform.SlideDistanceProvider.createTranslationXAnimator(view2, value8, value3, value3);
        }
        if (value == 48) {
            float value9 = (float) value2;
            float value10 = (value4 - value9);
            return com.google.android.material.transition.platform.SlideDistanceProvider.createTranslationYAnimator(view2, value10, value4, value4);
        }
        if (value == 80) {
            float value11 = (float) value2;
            float value12 = (value11 + value4);
            return com.google.android.material.transition.platform.SlideDistanceProvider.createTranslationYAnimator(view2, value12, value4, value4);
        }
        if (value == 0x800003) {
            boolean flag = com.google.android.material.transition.platform.SlideDistanceProvider.isRtl(view);
            if (!flag) {
                float value13 = (float) value2;
                float value14 = (value3 - value13);
                return com.google.android.material.transition.platform.SlideDistanceProvider.createTranslationXAnimator(view2, value14, value3, value3);
            }
            float value15 = (float) value2;
            float value16 = (value15 + value3);
            return com.google.android.material.transition.platform.SlideDistanceProvider.createTranslationXAnimator(view2, value16, value3, value3);
        }
        if (value != 0x800005) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid slide direction: ");
            stringBuilder.append(value);
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        boolean flag2 = com.google.android.material.transition.platform.SlideDistanceProvider.isRtl(view);
        if (!flag2) {
            float value17 = (float) value2;
            float value18 = (value17 + value3);
            return com.google.android.material.transition.platform.SlideDistanceProvider.createTranslationXAnimator(view2, value18, value3, value3);
        }
        float value19 = (float) value2;
        float value20 = (value3 - value19);
        return com.google.android.material.transition.platform.SlideDistanceProvider.createTranslationXAnimator(view2, value20, value3, value3);
    }

    private static android.animation.Animator createTranslationDisappearAnimator(android.view.View view, android.view.View view2, int value, int value2) {
        float value3 = view2.getTranslationX();
        float value4 = view2.getTranslationY();
        if (value == 3) {
            float value5 = (float) value2;
            float value6 = (value3 - value5);
            return com.google.android.material.transition.platform.SlideDistanceProvider.createTranslationXAnimator(view2, value3, value6, value3);
        }
        if (value == 5) {
            float value7 = (float) value2;
            float value8 = (value7 + value3);
            return com.google.android.material.transition.platform.SlideDistanceProvider.createTranslationXAnimator(view2, value3, value8, value3);
        }
        if (value == 48) {
            float value9 = (float) value2;
            float value10 = (value9 + value4);
            return com.google.android.material.transition.platform.SlideDistanceProvider.createTranslationYAnimator(view2, value4, value10, value4);
        }
        if (value == 80) {
            float value11 = (float) value2;
            float value12 = (value4 - value11);
            return com.google.android.material.transition.platform.SlideDistanceProvider.createTranslationYAnimator(view2, value4, value12, value4);
        }
        if (value == 0x800003) {
            boolean flag = com.google.android.material.transition.platform.SlideDistanceProvider.isRtl(view);
            if (!flag) {
                float value13 = (float) value2;
                float value14 = (value13 + value3);
                return com.google.android.material.transition.platform.SlideDistanceProvider.createTranslationXAnimator(view2, value3, value14, value3);
            }
            float value15 = (float) value2;
            float value16 = (value3 - value15);
            return com.google.android.material.transition.platform.SlideDistanceProvider.createTranslationXAnimator(view2, value3, value16, value3);
        }
        if (value != 0x800005) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid slide direction: ");
            stringBuilder.append(value);
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        boolean flag2 = com.google.android.material.transition.platform.SlideDistanceProvider.isRtl(view);
        if (!flag2) {
            float value17 = (float) value2;
            float value18 = (value3 - value17);
            return com.google.android.material.transition.platform.SlideDistanceProvider.createTranslationXAnimator(view2, value3, value18, value3);
        }
        float value19 = (float) value2;
        float value20 = (value19 + value3);
        return com.google.android.material.transition.platform.SlideDistanceProvider.createTranslationXAnimator(view2, value3, value20, value3);
    }

    private static android.animation.Animator createTranslationXAnimator(android.view.View view, float value, float value2, float value3) {
        android.util.Property property = android.view.View.TRANSLATION_X;
        float[] array = new float[2];
        array[0] = value;
        array[1] = value2;
        android.animation.PropertyValuesHolder propertyValuesHolder = android.animation.PropertyValuesHolder.ofFloat(property, array);
        android.animation.PropertyValuesHolder[] array2 = new android.animation.PropertyValuesHolder[] {propertyValuesHolder};
        android.animation.ObjectAnimator objectAnimator = android.animation.ObjectAnimator.ofPropertyValuesHolder((Object) view, array2);
        com.google.android.material.transition.platform.SlideDistanceProvider$1 item = new com.google.android.material.transition.platform.SlideDistanceProvider$1(view, value3);
        ((android.animation.Animator) objectAnimator).addListener((android.animation.Animator.AnimatorListener) item);
        return objectAnimator;
    }

    private static android.animation.Animator createTranslationYAnimator(android.view.View view, float value, float value2, float value3) {
        android.util.Property property = android.view.View.TRANSLATION_Y;
        float[] array = new float[2];
        array[0] = value;
        array[1] = value2;
        android.animation.PropertyValuesHolder propertyValuesHolder = android.animation.PropertyValuesHolder.ofFloat(property, array);
        android.animation.PropertyValuesHolder[] array2 = new android.animation.PropertyValuesHolder[] {propertyValuesHolder};
        android.animation.ObjectAnimator objectAnimator = android.animation.ObjectAnimator.ofPropertyValuesHolder((Object) view, array2);
        com.google.android.material.transition.platform.SlideDistanceProvider$2 item = new com.google.android.material.transition.platform.SlideDistanceProvider$2(view, value3);
        ((android.animation.Animator) objectAnimator).addListener((android.animation.Animator.AnimatorListener) item);
        return objectAnimator;
    }

    private int getSlideDistanceOrDefault(android.content.Context context) {
        int value = this.slideDistance;
        if (value == -1) {
            android.content.res.Resources resources = context.getResources();
            int value2 = com.google.android.material.R.dimen.mtrl_transition_shared_axis_slide_distance;
            return resources.getDimensionPixelSize(value2);
        }
        return value;
    }

    private static boolean isRtl(android.view.View view) {
        int value = androidx.core.view.ViewCompat.getLayoutDirection(view);
        if (value != 1) {
            return false;
        }
        return true;
    }

    public android.animation.Animator createAppear(android.view.ViewGroup viewGroup, android.view.View view) {
        int value = this.slideEdge;
        android.content.Context context = view.getContext();
        int value2 = this.getSlideDistanceOrDefault(context);
        return com.google.android.material.transition.platform.SlideDistanceProvider.createTranslationAppearAnimator((android.view.View) viewGroup, view, value, value2);
    }

    public android.animation.Animator createDisappear(android.view.ViewGroup viewGroup, android.view.View view) {
        int value = this.slideEdge;
        android.content.Context context = view.getContext();
        int value2 = this.getSlideDistanceOrDefault(context);
        return com.google.android.material.transition.platform.SlideDistanceProvider.createTranslationDisappearAnimator((android.view.View) viewGroup, view, value, value2);
    }

    public int getSlideDistance() {
        return this.slideDistance;
    }

    public int getSlideEdge() {
        return this.slideEdge;
    }

    public void setSlideDistance(int value) {
        if (value < 0) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Slide distance must be positive. If attempting to reverse the direction of the slide, use setSlideEdge(int) instead.");
            throw illegalArgumentException;
        }
        this.slideDistance = value;
    }

    public void setSlideEdge(int value) {
        this.slideEdge = value;
    }
}
