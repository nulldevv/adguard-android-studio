package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.view.View;
import com.google.android.material.internal.MultiViewUpdateListener$Listener;
import java.util.Collection;

public class MultiViewUpdateListener implements AnimatorUpdateListener {
    private final MultiViewUpdateListener$Listener listener;
    private final View[] views;

    public MultiViewUpdateListener(MultiViewUpdateListener$Listener listener, Collection collection) {
        this.listener = listener;
        this.views = (View[])collection.toArray(new View[0]);
    }

    public MultiViewUpdateListener(MultiViewUpdateListener$Listener listener, View... views) {
        this.listener = listener;
        this.views = views;
    }

    public static void a(ValueAnimator valueAnimator, View view) {
        setScale(valueAnimator, view);
    }

    public static MultiViewUpdateListener alphaListener(Collection collection) {
        return new MultiViewUpdateListener(new e(), collection);
    }

    public static MultiViewUpdateListener alphaListener(View... value) {
        return new MultiViewUpdateListener(new e(), value);
    }

    public static void b(ValueAnimator valueAnimator, View view) {
        setTranslationY(valueAnimator, view);
    }

    public static void c(ValueAnimator valueAnimator, View view) {
        setAlpha(valueAnimator, view);
    }

    public static void d(ValueAnimator valueAnimator, View view) {
        setTranslationX(valueAnimator, view);
    }

    public static MultiViewUpdateListener scaleListener(Collection collection) {
        return new MultiViewUpdateListener(new c(), collection);
    }

    public static MultiViewUpdateListener scaleListener(View... value) {
        return new MultiViewUpdateListener(new c(), value);
    }

    private static void setAlpha(ValueAnimator valueAnimator, View view) {
        view.setAlpha((Float)valueAnimator.getAnimatedValue());
    }

    private static void setScale(ValueAnimator valueAnimator, View view) {
        Float value = (Float)valueAnimator.getAnimatedValue();
        view.setScaleX(value);
        view.setScaleY(value);
    }

    private static void setTranslationX(ValueAnimator valueAnimator, View view) {
        view.setTranslationX((Float)valueAnimator.getAnimatedValue());
    }

    private static void setTranslationY(ValueAnimator valueAnimator, View view) {
        view.setTranslationY((Float)valueAnimator.getAnimatedValue());
    }

    public static MultiViewUpdateListener translationXListener(Collection collection) {
        return new MultiViewUpdateListener(new b(), collection);
    }

    public static MultiViewUpdateListener translationXListener(View... value) {
        return new MultiViewUpdateListener(new b(), value);
    }

    public static MultiViewUpdateListener translationYListener(Collection collection) {
        return new MultiViewUpdateListener(new d(), collection);
    }

    public static MultiViewUpdateListener translationYListener(View... value) {
        return new MultiViewUpdateListener(new d(), value);
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        for (Object elementOfvar4 : this.views) {
            View view = (View) elementOfvar4;
            this.listener.onAnimationUpdate(valueAnimator, view);
        }
    }
}
