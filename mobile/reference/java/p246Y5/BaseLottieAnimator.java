package p246Y5;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: Y5.a, reason: use source file name */
/* JADX INFO: compiled from: BaseLottieAnimator.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseLottieAnimator extends ValueAnimator {

    /* JADX INFO: renamed from: e */
    public final Set<ValueAnimator.AnimatorUpdateListener> f12387e = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: i */
    public final Set<Animator.AnimatorListener> f12388i = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: a */
    public void mo13811a() {
        Iterator<Animator.AnimatorListener> it = this.f12388i.iterator();
        while (it.hasNext()) {
            it.next().onAnimationCancel(this);
        }
    }

    @Override // android.animation.Animator
    public void addListener(Animator.AnimatorListener animatorListener) {
        this.f12388i.add(animatorListener);
    }

    @Override // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f12387e.add(animatorUpdateListener);
    }

    /* JADX INFO: renamed from: b */
    public void m13812b(boolean z9) {
        Iterator<Animator.AnimatorListener> it = this.f12388i.iterator();
        while (it.hasNext()) {
            it.next().onAnimationEnd(this, z9);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m13813c() {
        Iterator<Animator.AnimatorListener> it = this.f12388i.iterator();
        while (it.hasNext()) {
            it.next().onAnimationRepeat(this);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m13814d(boolean z9) {
        Iterator<Animator.AnimatorListener> it = this.f12388i.iterator();
        while (it.hasNext()) {
            it.next().onAnimationStart(this, z9);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m13815e() {
        Iterator<ValueAnimator.AnimatorUpdateListener> it = this.f12387e.iterator();
        while (it.hasNext()) {
            it.next().onAnimationUpdate(this);
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    @Override // android.animation.Animator
    public void removeAllListeners() {
        this.f12388i.clear();
    }

    @Override // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
        this.f12387e.clear();
    }

    @Override // android.animation.Animator
    public void removeListener(Animator.AnimatorListener animatorListener) {
        this.f12388i.remove(animatorListener);
    }

    @Override // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f12387e.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setStartDelay(long j10) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public ValueAnimator setDuration(long j10) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }
}
