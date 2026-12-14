package androidx.core.view;

/** WindowInsetsAnimationCompat.java */
class WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener implements android.view.View.OnApplyWindowInsetsListener {
    private static final int COMPAT_ANIMATION_DURATION = 160;
    final androidx.core.view.WindowInsetsAnimationCompat$Callback mCallback;
    private androidx.core.view.WindowInsetsCompat mLastInsets;

    public WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener(android.view.View view, androidx.core.view.WindowInsetsAnimationCompat$Callback callback) {
        this.mCallback = callback;
        androidx.core.view.WindowInsetsCompat windowInsetsCompat = androidx.core.view.ViewCompat.getRootWindowInsets(view);
        if (windowInsetsCompat == null) {
            this.mLastInsets = null;
            return;
        }
        androidx.core.view.WindowInsetsCompat$Builder builder = new androidx.core.view.WindowInsetsCompat$Builder(windowInsetsCompat);
        androidx.core.view.WindowInsetsCompat windowInsetsCompat2 = builder.build();
        this.mLastInsets = windowInsetsCompat2;
    }

    public android.view.WindowInsets onApplyWindowInsets(android.view.View view, android.view.WindowInsets windowInsets) {
        boolean flag = view.isLaidOut();
        if (flag) {
            androidx.core.view.WindowInsetsCompat windowInsetsCompat = androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(windowInsets, view);
            androidx.core.view.WindowInsetsCompat windowInsetsCompat2 = this.mLastInsets;
            if (windowInsetsCompat2 != null) {
                androidx.core.view.WindowInsetsCompat windowInsetsCompat3 = this.mLastInsets;
                if (windowInsetsCompat3 != null) {
                    androidx.core.view.WindowInsetsAnimationCompat$Callback callback = androidx.core.view.WindowInsetsAnimationCompat$Impl21.getCallback(view);
                    if (callback == null) {
                        androidx.core.view.WindowInsetsCompat windowInsetsCompat4 = this.mLastInsets;
                        int value = androidx.core.view.WindowInsetsAnimationCompat$Impl21.buildAnimationMask(windowInsetsCompat, windowInsetsCompat4);
                        if (value != 0) {
                            androidx.core.view.WindowInsetsCompat windowInsetsCompat5 = this.mLastInsets;
                            android.view.animation.Interpolator interpolator = androidx.core.view.WindowInsetsAnimationCompat$Impl21.createInsetInterpolator(value, windowInsetsCompat, windowInsetsCompat5);
                            androidx.core.view.WindowInsetsAnimationCompat windowInsetsAnimationCompat = new androidx.core.view.WindowInsetsAnimationCompat(value, interpolator, 160L);
                            windowInsetsAnimationCompat.setFraction(0.0f);
                            float[] array = new float[2];
                            array[0] = 0.0f;
                            array[1] = 1.0f;
                            android.animation.ValueAnimator valueAnimator = android.animation.ValueAnimator.ofFloat(array);
                            long value2 = windowInsetsAnimationCompat.getDurationMillis();
                            android.animation.ValueAnimator valueAnimator2 = valueAnimator.setDuration(value2);
                            androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat boundsCompat = androidx.core.view.WindowInsetsAnimationCompat$Impl21.computeAnimationBounds(windowInsetsCompat, windowInsetsCompat5, value);
                            androidx.core.view.WindowInsetsAnimationCompat$Impl21.dispatchOnPrepare(view, windowInsetsAnimationCompat, windowInsets, false);
                            androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$1 item = new androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$1(this, windowInsetsAnimationCompat, windowInsetsCompat, windowInsetsCompat5, value, view);
                            valueAnimator2.addUpdateListener((android.animation.ValueAnimator.AnimatorUpdateListener) item);
                            androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2 item2 = new androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2(this, windowInsetsAnimationCompat, view);
                            ((android.animation.Animator) valueAnimator2).addListener((android.animation.Animator.AnimatorListener) item2);
                            androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$3 item3 = new androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$3(this, view, windowInsetsAnimationCompat, boundsCompat, valueAnimator2);
                            androidx.core.view.OneShotPreDrawListener.add(view, (Runnable) item3);
                            this.mLastInsets = windowInsetsCompat;
                            return androidx.core.view.WindowInsetsAnimationCompat$Impl21.forwardToViewIfNeeded(view, windowInsets);
                        }
                        return androidx.core.view.WindowInsetsAnimationCompat$Impl21.forwardToViewIfNeeded(view, windowInsets);
                    }
                    android.view.WindowInsets windowInsets2 = callback.mDispachedInsets;
                    boolean flag2 = java.util.Objects.equals((Object) windowInsets2, (Object) windowInsets);
                    if (!flag2) {
                        androidx.core.view.WindowInsetsCompat windowInsetsCompat6 = this.mLastInsets;
                        int value3 = androidx.core.view.WindowInsetsAnimationCompat$Impl21.buildAnimationMask(windowInsetsCompat, windowInsetsCompat6);
                        if (value3 != 0) {
                            androidx.core.view.WindowInsetsCompat windowInsetsCompat7 = this.mLastInsets;
                            android.view.animation.Interpolator interpolator2 = androidx.core.view.WindowInsetsAnimationCompat$Impl21.createInsetInterpolator(value3, windowInsetsCompat, windowInsetsCompat7);
                            androidx.core.view.WindowInsetsAnimationCompat windowInsetsAnimationCompat2 = new androidx.core.view.WindowInsetsAnimationCompat(value3, interpolator2, 160L);
                            windowInsetsAnimationCompat2.setFraction(0.0f);
                            float[] array2 = new float[2];
                            array2[0] = 0.0f;
                            array2[1] = 1.0f;
                            android.animation.ValueAnimator valueAnimator3 = android.animation.ValueAnimator.ofFloat(array2);
                            long value4 = windowInsetsAnimationCompat2.getDurationMillis();
                            android.animation.ValueAnimator valueAnimator4 = valueAnimator3.setDuration(value4);
                            androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat boundsCompat2 = androidx.core.view.WindowInsetsAnimationCompat$Impl21.computeAnimationBounds(windowInsetsCompat, windowInsetsCompat7, value3);
                            androidx.core.view.WindowInsetsAnimationCompat$Impl21.dispatchOnPrepare(view, windowInsetsAnimationCompat2, windowInsets, false);
                            androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$1 item4 = new androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$1(this, windowInsetsAnimationCompat2, windowInsetsCompat, windowInsetsCompat7, value3, view);
                            valueAnimator4.addUpdateListener((android.animation.ValueAnimator.AnimatorUpdateListener) item4);
                            androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2 item5 = new androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2(this, windowInsetsAnimationCompat2, view);
                            ((android.animation.Animator) valueAnimator4).addListener((android.animation.Animator.AnimatorListener) item5);
                            androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$3 item6 = new androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$3(this, view, windowInsetsAnimationCompat2, boundsCompat2, valueAnimator4);
                            androidx.core.view.OneShotPreDrawListener.add(view, (Runnable) item6);
                            this.mLastInsets = windowInsetsCompat;
                            return androidx.core.view.WindowInsetsAnimationCompat$Impl21.forwardToViewIfNeeded(view, windowInsets);
                        }
                        return androidx.core.view.WindowInsetsAnimationCompat$Impl21.forwardToViewIfNeeded(view, windowInsets);
                    }
                    return androidx.core.view.WindowInsetsAnimationCompat$Impl21.forwardToViewIfNeeded(view, windowInsets);
                }
                this.mLastInsets = windowInsetsCompat;
                return androidx.core.view.WindowInsetsAnimationCompat$Impl21.forwardToViewIfNeeded(view, windowInsets);
            }
            androidx.core.view.WindowInsetsCompat windowInsetsCompat8 = androidx.core.view.ViewCompat.getRootWindowInsets(view);
            this.mLastInsets = windowInsetsCompat8;
            androidx.core.view.WindowInsetsCompat windowInsetsCompat9 = this.mLastInsets;
            if (windowInsetsCompat9 != null) {
                androidx.core.view.WindowInsetsAnimationCompat$Callback callback2 = androidx.core.view.WindowInsetsAnimationCompat$Impl21.getCallback(view);
                if (callback2 == null) {
                    androidx.core.view.WindowInsetsCompat windowInsetsCompat10 = this.mLastInsets;
                    int value5 = androidx.core.view.WindowInsetsAnimationCompat$Impl21.buildAnimationMask(windowInsetsCompat, windowInsetsCompat10);
                    if (value5 != 0) {
                        androidx.core.view.WindowInsetsCompat windowInsetsCompat11 = this.mLastInsets;
                        android.view.animation.Interpolator interpolator3 = androidx.core.view.WindowInsetsAnimationCompat$Impl21.createInsetInterpolator(value5, windowInsetsCompat, windowInsetsCompat11);
                        androidx.core.view.WindowInsetsAnimationCompat windowInsetsAnimationCompat3 = new androidx.core.view.WindowInsetsAnimationCompat(value5, interpolator3, 160L);
                        windowInsetsAnimationCompat3.setFraction(0.0f);
                        float[] array3 = new float[2];
                        array3[0] = 0.0f;
                        array3[1] = 1.0f;
                        android.animation.ValueAnimator valueAnimator5 = android.animation.ValueAnimator.ofFloat(array3);
                        long value6 = windowInsetsAnimationCompat3.getDurationMillis();
                        android.animation.ValueAnimator valueAnimator6 = valueAnimator5.setDuration(value6);
                        androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat boundsCompat3 = androidx.core.view.WindowInsetsAnimationCompat$Impl21.computeAnimationBounds(windowInsetsCompat, windowInsetsCompat11, value5);
                        androidx.core.view.WindowInsetsAnimationCompat$Impl21.dispatchOnPrepare(view, windowInsetsAnimationCompat3, windowInsets, false);
                        androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$1 item7 = new androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$1(this, windowInsetsAnimationCompat3, windowInsetsCompat, windowInsetsCompat11, value5, view);
                        valueAnimator6.addUpdateListener((android.animation.ValueAnimator.AnimatorUpdateListener) item7);
                        androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2 item8 = new androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2(this, windowInsetsAnimationCompat3, view);
                        ((android.animation.Animator) valueAnimator6).addListener((android.animation.Animator.AnimatorListener) item8);
                        androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$3 item9 = new androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$3(this, view, windowInsetsAnimationCompat3, boundsCompat3, valueAnimator6);
                        androidx.core.view.OneShotPreDrawListener.add(view, (Runnable) item9);
                        this.mLastInsets = windowInsetsCompat;
                        return androidx.core.view.WindowInsetsAnimationCompat$Impl21.forwardToViewIfNeeded(view, windowInsets);
                    }
                    return androidx.core.view.WindowInsetsAnimationCompat$Impl21.forwardToViewIfNeeded(view, windowInsets);
                }
                android.view.WindowInsets windowInsets3 = callback2.mDispachedInsets;
                boolean flag3 = java.util.Objects.equals((Object) windowInsets3, (Object) windowInsets);
                if (!flag3) {
                    androidx.core.view.WindowInsetsCompat windowInsetsCompat12 = this.mLastInsets;
                    int value7 = androidx.core.view.WindowInsetsAnimationCompat$Impl21.buildAnimationMask(windowInsetsCompat, windowInsetsCompat12);
                    if (value7 != 0) {
                        androidx.core.view.WindowInsetsCompat windowInsetsCompat13 = this.mLastInsets;
                        android.view.animation.Interpolator interpolator4 = androidx.core.view.WindowInsetsAnimationCompat$Impl21.createInsetInterpolator(value7, windowInsetsCompat, windowInsetsCompat13);
                        androidx.core.view.WindowInsetsAnimationCompat windowInsetsAnimationCompat4 = new androidx.core.view.WindowInsetsAnimationCompat(value7, interpolator4, 160L);
                        windowInsetsAnimationCompat4.setFraction(0.0f);
                        float[] array4 = new float[2];
                        array4[0] = 0.0f;
                        array4[1] = 1.0f;
                        android.animation.ValueAnimator valueAnimator7 = android.animation.ValueAnimator.ofFloat(array4);
                        long value8 = windowInsetsAnimationCompat4.getDurationMillis();
                        android.animation.ValueAnimator valueAnimator8 = valueAnimator7.setDuration(value8);
                        androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat boundsCompat4 = androidx.core.view.WindowInsetsAnimationCompat$Impl21.computeAnimationBounds(windowInsetsCompat, windowInsetsCompat13, value7);
                        androidx.core.view.WindowInsetsAnimationCompat$Impl21.dispatchOnPrepare(view, windowInsetsAnimationCompat4, windowInsets, false);
                        androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$1 item10 = new androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$1(this, windowInsetsAnimationCompat4, windowInsetsCompat, windowInsetsCompat13, value7, view);
                        valueAnimator8.addUpdateListener((android.animation.ValueAnimator.AnimatorUpdateListener) item10);
                        androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2 item11 = new androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2(this, windowInsetsAnimationCompat4, view);
                        ((android.animation.Animator) valueAnimator8).addListener((android.animation.Animator.AnimatorListener) item11);
                        androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$3 item12 = new androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$3(this, view, windowInsetsAnimationCompat4, boundsCompat4, valueAnimator8);
                        androidx.core.view.OneShotPreDrawListener.add(view, (Runnable) item12);
                        this.mLastInsets = windowInsetsCompat;
                        return androidx.core.view.WindowInsetsAnimationCompat$Impl21.forwardToViewIfNeeded(view, windowInsets);
                    }
                    return androidx.core.view.WindowInsetsAnimationCompat$Impl21.forwardToViewIfNeeded(view, windowInsets);
                }
                return androidx.core.view.WindowInsetsAnimationCompat$Impl21.forwardToViewIfNeeded(view, windowInsets);
            }
            this.mLastInsets = windowInsetsCompat;
            return androidx.core.view.WindowInsetsAnimationCompat$Impl21.forwardToViewIfNeeded(view, windowInsets);
        }
        androidx.core.view.WindowInsetsCompat windowInsetsCompat14 = androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(windowInsets, view);
        this.mLastInsets = windowInsetsCompat14;
        return androidx.core.view.WindowInsetsAnimationCompat$Impl21.forwardToViewIfNeeded(view, windowInsets);
    }
}
