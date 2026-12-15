package Y5;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.animation.Animator.AnimatorListener;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/** BaseLottieAnimator.java */
public abstract class a extends ValueAnimator {
    public final Set e = new CopyOnWriteArraySet();
    public final Set i = new CopyOnWriteArraySet();

    public void a() {
        Iterator iterator = this.i.iterator();

        while (iterator.hasNext()) {
            ((AnimatorListener)iterator.next()).onAnimationCancel(this);
        }
    }

    public void addListener(AnimatorListener animatorListener) {
        this.i.add(animatorListener);
    }

    public void addUpdateListener(AnimatorUpdateListener animatorUpdateListener) {
        this.e.add(animatorUpdateListener);
    }

    public void b(boolean flag) {
        Iterator iterator = this.i.iterator();

        while (iterator.hasNext()) {
            ((AnimatorListener)iterator.next()).onAnimationEnd(this, flag);
        }
    }

    public void c() {
        Iterator iterator = this.i.iterator();

        while (iterator.hasNext()) {
            ((AnimatorListener)iterator.next()).onAnimationRepeat(this);
        }
    }

    public void d(boolean flag) {
        Iterator iterator = this.i.iterator();

        while (iterator.hasNext()) {
            ((AnimatorListener)iterator.next()).onAnimationStart(this, flag);
        }
    }

    public void e() {
        Iterator iterator = this.e.iterator();

        while (iterator.hasNext()) {
            ((AnimatorUpdateListener)iterator.next()).onAnimationUpdate(this);
        }
    }

    public long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    public void removeAllListeners() {
        this.i.clear();
    }

    public void removeAllUpdateListeners() {
        this.e.clear();
    }

    public void removeListener(AnimatorListener animatorListener) {
        this.i.remove(animatorListener);
    }

    public void removeUpdateListener(AnimatorUpdateListener animatorUpdateListener) {
        this.e.remove(animatorUpdateListener);
    }

    public ValueAnimator setDuration(long number) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }

    public void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    public void setStartDelay(long number) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }
}
