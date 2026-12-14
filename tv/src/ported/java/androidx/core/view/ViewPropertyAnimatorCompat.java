package androidx.core.view;

/** ViewPropertyAnimatorCompat.java */
public final class ViewPropertyAnimatorCompat {
    private final java.lang.ref.WeakReference mView;

    public ViewPropertyAnimatorCompat(android.view.View view) {
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) view);
        this.mView = weakReference;
    }

    public static void a(androidx.core.view.ViewPropertyAnimatorUpdateListener viewPropertyAnimatorUpdateListener, android.view.View view, android.animation.ValueAnimator valueAnimator) {
        androidx.core.view.ViewPropertyAnimatorCompat.lambda$setUpdateListener$0(viewPropertyAnimatorUpdateListener, view, valueAnimator);
    }

    private static void lambda$setUpdateListener$0(androidx.core.view.ViewPropertyAnimatorUpdateListener viewPropertyAnimatorUpdateListener, android.view.View view, android.animation.ValueAnimator valueAnimator) {
        viewPropertyAnimatorUpdateListener.onAnimationUpdate(view);
    }

    private void setListenerInternal(android.view.View view, androidx.core.view.ViewPropertyAnimatorListener viewPropertyAnimatorListener) {
        if (viewPropertyAnimatorListener == null) {
            android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
            viewPropertyAnimator.setListener((android.animation.Animator.AnimatorListener) null);
            return;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator2 = view.animate();
        androidx.core.view.ViewPropertyAnimatorCompat$1 item = new androidx.core.view.ViewPropertyAnimatorCompat$1(this, viewPropertyAnimatorListener, view);
        viewPropertyAnimator2.setListener((android.animation.Animator.AnimatorListener) item);
    }

    public androidx.core.view.ViewPropertyAnimatorCompat alpha(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.alpha(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat alphaBy(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.alphaBy(value);
        return this;
    }

    public void cancel() {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.cancel();
    }

    public long getDuration() {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return 0L;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        return viewPropertyAnimator.getDuration();
    }

    public android.view.animation.Interpolator getInterpolator() {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return null;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        android.animation.TimeInterpolator timeInterpolator = viewPropertyAnimator.getInterpolator();
        return (android.view.animation.Interpolator) timeInterpolator;
    }

    public long getStartDelay() {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return 0L;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        return viewPropertyAnimator.getStartDelay();
    }

    public androidx.core.view.ViewPropertyAnimatorCompat rotation(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.rotation(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat rotationBy(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.rotationBy(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat rotationX(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.rotationX(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat rotationXBy(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.rotationXBy(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat rotationY(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.rotationY(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat rotationYBy(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.rotationYBy(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat scaleX(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.scaleX(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat scaleXBy(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.scaleXBy(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat scaleY(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.scaleY(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat scaleYBy(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.scaleYBy(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat setDuration(long value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.setDuration(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat setInterpolator(android.view.animation.Interpolator interpolator) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.setInterpolator((android.animation.TimeInterpolator) interpolator);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat setListener(androidx.core.view.ViewPropertyAnimatorListener viewPropertyAnimatorListener) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        this.setListenerInternal(view, viewPropertyAnimatorListener);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat setStartDelay(long value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.setStartDelay(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat setUpdateListener(androidx.core.view.ViewPropertyAnimatorUpdateListener viewPropertyAnimatorUpdateListener) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        if (viewPropertyAnimatorUpdateListener == null) {
            android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
            viewPropertyAnimator.setUpdateListener((android.animation.ValueAnimator.AnimatorUpdateListener) null);
            return this;
        }
        androidx.core.view.I item = new androidx.core.view.I(viewPropertyAnimatorUpdateListener, view);
        android.view.ViewPropertyAnimator viewPropertyAnimator2 = view.animate();
        viewPropertyAnimator2.setUpdateListener((android.animation.ValueAnimator.AnimatorUpdateListener) item);
        return this;
    }

    public void start() {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.start();
    }

    public androidx.core.view.ViewPropertyAnimatorCompat translationX(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.translationX(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat translationXBy(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.translationXBy(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat translationY(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.translationY(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat translationYBy(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.translationYBy(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat translationZ(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        androidx.core.view.ViewPropertyAnimatorCompat$Api21Impl.translationZ(viewPropertyAnimator, value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat translationZBy(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        androidx.core.view.ViewPropertyAnimatorCompat$Api21Impl.translationZBy(viewPropertyAnimator, value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat withEndAction(Runnable runnable) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.withEndAction(runnable);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat withLayer() {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.withLayer();
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat withStartAction(Runnable runnable) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.withStartAction(runnable);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat x(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.x(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat xBy(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.xBy(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat y(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.y(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat yBy(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        viewPropertyAnimator.yBy(value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat z(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        androidx.core.view.ViewPropertyAnimatorCompat$Api21Impl.z(viewPropertyAnimator, value);
        return this;
    }

    public androidx.core.view.ViewPropertyAnimatorCompat zBy(float value) {
        java.lang.ref.WeakReference weakReference = this.mView;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            return this;
        }
        android.view.ViewPropertyAnimator viewPropertyAnimator = view.animate();
        androidx.core.view.ViewPropertyAnimatorCompat$Api21Impl.zBy(viewPropertyAnimator, value);
        return this;
    }
}
