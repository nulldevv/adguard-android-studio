package p185U4;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: U4.a, reason: use source file name */
/* JADX INFO: compiled from: BaseLottieAnimator.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseLottieAnimator extends ValueAnimator {

    /* JADX INFO: renamed from: e */
    public final Set<ValueAnimator.AnimatorUpdateListener> f5600e = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: i */
    public final Set<Animator.AnimatorListener> f5601i = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: a */
    public void mo6520a() {
        Iterator<Animator.AnimatorListener> it = this.f5601i.iterator();
        while (it.hasNext()) {
            it.next().onAnimationCancel(this);
        }
    }

    @Override // android.animation.Animator
    public void addListener(Animator.AnimatorListener animatorListener) {
        this.f5601i.add(animatorListener);
    }

    @Override // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f5600e.add(animatorUpdateListener);
    }

    /* JADX INFO: renamed from: b */
    public void m6521b(boolean z9) {
        Iterator<Animator.AnimatorListener> it = this.f5601i.iterator();
        while (it.hasNext()) {
            it.next().onAnimationEnd(this, z9);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m6522c() {
        Iterator<Animator.AnimatorListener> it = this.f5601i.iterator();
        while (it.hasNext()) {
            it.next().onAnimationRepeat(this);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m6523d(boolean z9) {
        Iterator<Animator.AnimatorListener> it = this.f5601i.iterator();
        while (it.hasNext()) {
            it.next().onAnimationStart(this, z9);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m6524e() {
        Iterator<ValueAnimator.AnimatorUpdateListener> it = this.f5600e.iterator();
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
        this.f5601i.clear();
    }

    @Override // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
        this.f5600e.clear();
    }

    @Override // android.animation.Animator
    public void removeListener(Animator.AnimatorListener animatorListener) {
        this.f5601i.remove(animatorListener);
    }

    @Override // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f5600e.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setStartDelay(long j9) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public ValueAnimator setDuration(long j9) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }
}
