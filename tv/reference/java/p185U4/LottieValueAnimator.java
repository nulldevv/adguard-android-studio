package p185U4;

import android.view.Choreographer;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.airbnb.lottie.L2;
import com.airbnb.lottie.LottieComposition;
import com.google.android.material.color.utilities.Contrast;

/* JADX INFO: renamed from: U4.e, reason: use source file name */
/* JADX INFO: compiled from: LottieValueAnimator.java */
/* JADX INFO: loaded from: classes2.dex */
public class LottieValueAnimator extends BaseLottieAnimator implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: q */
    @Nullable
    public LottieComposition f5611q;

    /* JADX INFO: renamed from: j */
    public float f5604j = 1.0f;

    /* JADX INFO: renamed from: k */
    public boolean f5605k = false;

    /* JADX INFO: renamed from: l */
    public long f5606l = 0;

    /* JADX INFO: renamed from: m */
    public float f5607m = 0.0f;

    /* JADX INFO: renamed from: n */
    public int f5608n = 0;

    /* JADX INFO: renamed from: o */
    public float f5609o = -2.1474836E9f;

    /* JADX INFO: renamed from: p */
    public float f5610p = 2.1474836E9f;

    /* JADX INFO: renamed from: r */
    @VisibleForTesting
    public boolean f5612r = false;

    /* JADX INFO: renamed from: A */
    public void m6535A(float f9) {
        this.f5604j = f9;
    }

    /* JADX INFO: renamed from: B */
    public final void m6536B() {
        if (this.f5611q == null) {
            return;
        }
        float f9 = this.f5607m;
        if (f9 < this.f5609o || f9 > this.f5610p) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f5609o), Float.valueOf(this.f5610p), Float.valueOf(this.f5607m)));
        }
    }

    @Override // p185U4.BaseLottieAnimator
    /* JADX INFO: renamed from: a */
    public void mo6520a() {
        super.mo6520a();
        m6521b(m6545n());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public void cancel() {
        mo6520a();
        m6549r();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j9) {
        m6548q();
        if (this.f5611q == null || !isRunning()) {
            return;
        }
        L2.m12636a("LottieValueAnimator#doFrame");
        long j10 = this.f5606l;
        float fM6541j = (j10 != 0 ? j9 - j10 : 0L) / m6541j();
        float f9 = this.f5607m;
        if (m6545n()) {
            fM6541j = -fM6541j;
        }
        float f10 = f9 + fM6541j;
        this.f5607m = f10;
        boolean z9 = !MiscUtils.m6562d(f10, m6543l(), m6542k());
        this.f5607m = MiscUtils.m6560b(this.f5607m, m6543l(), m6542k());
        this.f5606l = j9;
        m6524e();
        if (z9) {
            if (getRepeatCount() == -1 || this.f5608n < getRepeatCount()) {
                m6522c();
                this.f5608n++;
                if (getRepeatMode() == 2) {
                    this.f5605k = !this.f5605k;
                    m6552u();
                } else {
                    this.f5607m = m6545n() ? m6542k() : m6543l();
                }
                this.f5606l = j9;
            } else {
                this.f5607m = this.f5604j < 0.0f ? m6543l() : m6542k();
                m6549r();
                m6521b(m6545n());
            }
        }
        m6536B();
        L2.m12637b("LottieValueAnimator#doFrame");
    }

    /* JADX INFO: renamed from: f */
    public void m6537f() {
        this.f5611q = null;
        this.f5609o = -2.1474836E9f;
        this.f5610p = 2.1474836E9f;
    }

    @MainThread
    /* JADX INFO: renamed from: g */
    public void m6538g() {
        m6549r();
        m6521b(m6545n());
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN)
    public float getAnimatedFraction() {
        float fM6543l;
        float fM6542k;
        float fM6543l2;
        if (this.f5611q == null) {
            return 0.0f;
        }
        if (m6545n()) {
            fM6543l = m6542k() - this.f5607m;
            fM6542k = m6542k();
            fM6543l2 = m6543l();
        } else {
            fM6543l = this.f5607m - m6543l();
            fM6542k = m6542k();
            fM6543l2 = m6543l();
        }
        return fM6543l / (fM6542k - fM6543l2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m6539h());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        LottieComposition lottieComposition = this.f5611q;
        if (lottieComposition == null) {
            return 0L;
        }
        return (long) lottieComposition.m12643d();
    }

    @FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN)
    /* JADX INFO: renamed from: h */
    public float m6539h() {
        LottieComposition lottieComposition = this.f5611q;
        if (lottieComposition == null) {
            return 0.0f;
        }
        return (this.f5607m - lottieComposition.m12655p()) / (this.f5611q.m12645f() - this.f5611q.m12655p());
    }

    /* JADX INFO: renamed from: i */
    public float m6540i() {
        return this.f5607m;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f5612r;
    }

    /* JADX INFO: renamed from: j */
    public final float m6541j() {
        LottieComposition lottieComposition = this.f5611q;
        if (lottieComposition == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / lottieComposition.m12648i()) / Math.abs(this.f5604j);
    }

    /* JADX INFO: renamed from: k */
    public float m6542k() {
        LottieComposition lottieComposition = this.f5611q;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f9 = this.f5610p;
        return f9 == 2.1474836E9f ? lottieComposition.m12645f() : f9;
    }

    /* JADX INFO: renamed from: l */
    public float m6543l() {
        LottieComposition lottieComposition = this.f5611q;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f9 = this.f5609o;
        return f9 == -2.1474836E9f ? lottieComposition.m12655p() : f9;
    }

    /* JADX INFO: renamed from: m */
    public float m6544m() {
        return this.f5604j;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m6545n() {
        return m6544m() < 0.0f;
    }

    @MainThread
    /* JADX INFO: renamed from: o */
    public void m6546o() {
        m6549r();
    }

    @MainThread
    /* JADX INFO: renamed from: p */
    public void m6547p() {
        this.f5612r = true;
        m6523d(m6545n());
        m6554w((int) (m6545n() ? m6542k() : m6543l()));
        this.f5606l = 0L;
        this.f5608n = 0;
        m6548q();
    }

    /* JADX INFO: renamed from: q */
    public void m6548q() {
        if (isRunning()) {
            m6550s(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @MainThread
    /* JADX INFO: renamed from: r */
    public void m6549r() {
        m6550s(true);
    }

    @MainThread
    /* JADX INFO: renamed from: s */
    public void m6550s(boolean z9) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z9) {
            this.f5612r = false;
        }
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i9) {
        super.setRepeatMode(i9);
        if (i9 == 2 || !this.f5605k) {
            return;
        }
        this.f5605k = false;
        m6552u();
    }

    @MainThread
    /* JADX INFO: renamed from: t */
    public void m6551t() {
        this.f5612r = true;
        m6548q();
        this.f5606l = 0L;
        if (m6545n() && m6540i() == m6543l()) {
            this.f5607m = m6542k();
        } else {
            if (m6545n() || m6540i() != m6542k()) {
                return;
            }
            this.f5607m = m6543l();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m6552u() {
        m6535A(-m6544m());
    }

    /* JADX INFO: renamed from: v */
    public void m6553v(LottieComposition lottieComposition) {
        boolean z9 = this.f5611q == null;
        this.f5611q = lottieComposition;
        if (z9) {
            m6556y(Math.max(this.f5609o, lottieComposition.m12655p()), Math.min(this.f5610p, lottieComposition.m12645f()));
        } else {
            m6556y((int) lottieComposition.m12655p(), (int) lottieComposition.m12645f());
        }
        float f9 = this.f5607m;
        this.f5607m = 0.0f;
        m6554w((int) f9);
        m6524e();
    }

    /* JADX INFO: renamed from: w */
    public void m6554w(float f9) {
        if (this.f5607m == f9) {
            return;
        }
        this.f5607m = MiscUtils.m6560b(f9, m6543l(), m6542k());
        this.f5606l = 0L;
        m6524e();
    }

    /* JADX INFO: renamed from: x */
    public void m6555x(float f9) {
        m6556y(this.f5609o, f9);
    }

    /* JADX INFO: renamed from: y */
    public void m6556y(float f9, float f10) {
        if (f9 > f10) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f9), Float.valueOf(f10)));
        }
        LottieComposition lottieComposition = this.f5611q;
        float fM12655p = lottieComposition == null ? -3.4028235E38f : lottieComposition.m12655p();
        LottieComposition lottieComposition2 = this.f5611q;
        float fM12645f = lottieComposition2 == null ? Float.MAX_VALUE : lottieComposition2.m12645f();
        float fM6560b = MiscUtils.m6560b(f9, fM12655p, fM12645f);
        float fM6560b2 = MiscUtils.m6560b(f10, fM12655p, fM12645f);
        if (fM6560b == this.f5609o && fM6560b2 == this.f5610p) {
            return;
        }
        this.f5609o = fM6560b;
        this.f5610p = fM6560b2;
        m6554w((int) MiscUtils.m6560b(this.f5607m, fM6560b, fM6560b2));
    }

    /* JADX INFO: renamed from: z */
    public void m6557z(int i9) {
        m6556y(i9, (int) this.f5610p);
    }
}
