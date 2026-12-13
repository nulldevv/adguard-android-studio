package p246Y5;

import android.view.Choreographer;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.airbnb.lottie.L2;
import com.airbnb.lottie.LottieComposition;
import com.google.android.material.color.utilities.Contrast;

/* JADX INFO: renamed from: Y5.e, reason: use source file name */
/* JADX INFO: compiled from: LottieValueAnimator.java */
/* JADX INFO: loaded from: classes2.dex */
public class LottieValueAnimator extends BaseLottieAnimator implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: q */
    @Nullable
    public LottieComposition f12398q;

    /* JADX INFO: renamed from: j */
    public float f12391j = 1.0f;

    /* JADX INFO: renamed from: k */
    public boolean f12392k = false;

    /* JADX INFO: renamed from: l */
    public long f12393l = 0;

    /* JADX INFO: renamed from: m */
    public float f12394m = 0.0f;

    /* JADX INFO: renamed from: n */
    public int f12395n = 0;

    /* JADX INFO: renamed from: o */
    public float f12396o = -2.1474836E9f;

    /* JADX INFO: renamed from: p */
    public float f12397p = 2.1474836E9f;

    /* JADX INFO: renamed from: r */
    @VisibleForTesting
    public boolean f12399r = false;

    /* JADX INFO: renamed from: A */
    public void m13826A(float f10) {
        this.f12391j = f10;
    }

    /* JADX INFO: renamed from: B */
    public final void m13827B() {
        if (this.f12398q == null) {
            return;
        }
        float f10 = this.f12394m;
        if (f10 < this.f12396o || f10 > this.f12397p) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f12396o), Float.valueOf(this.f12397p), Float.valueOf(this.f12394m)));
        }
    }

    @Override // p246Y5.BaseLottieAnimator
    /* JADX INFO: renamed from: a */
    public void mo13811a() {
        super.mo13811a();
        m13812b(m13836n());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public void cancel() {
        mo13811a();
        m13840r();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        m13839q();
        if (this.f12398q == null || !isRunning()) {
            return;
        }
        L2.m24614a("LottieValueAnimator#doFrame");
        long j11 = this.f12393l;
        float fM13832j = (j11 != 0 ? j10 - j11 : 0L) / m13832j();
        float f10 = this.f12394m;
        if (m13836n()) {
            fM13832j = -fM13832j;
        }
        float f11 = f10 + fM13832j;
        this.f12394m = f11;
        boolean z9 = !MiscUtils.m13853d(f11, m13834l(), m13833k());
        this.f12394m = MiscUtils.m13851b(this.f12394m, m13834l(), m13833k());
        this.f12393l = j10;
        m13815e();
        if (z9) {
            if (getRepeatCount() == -1 || this.f12395n < getRepeatCount()) {
                m13813c();
                this.f12395n++;
                if (getRepeatMode() == 2) {
                    this.f12392k = !this.f12392k;
                    m13843u();
                } else {
                    this.f12394m = m13836n() ? m13833k() : m13834l();
                }
                this.f12393l = j10;
            } else {
                this.f12394m = this.f12391j < 0.0f ? m13834l() : m13833k();
                m13840r();
                m13812b(m13836n());
            }
        }
        m13827B();
        L2.m24615b("LottieValueAnimator#doFrame");
    }

    /* JADX INFO: renamed from: f */
    public void m13828f() {
        this.f12398q = null;
        this.f12396o = -2.1474836E9f;
        this.f12397p = 2.1474836E9f;
    }

    @MainThread
    /* JADX INFO: renamed from: g */
    public void m13829g() {
        m13840r();
        m13812b(m13836n());
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN)
    public float getAnimatedFraction() {
        float fM13834l;
        float fM13833k;
        float fM13834l2;
        if (this.f12398q == null) {
            return 0.0f;
        }
        if (m13836n()) {
            fM13834l = m13833k() - this.f12394m;
            fM13833k = m13833k();
            fM13834l2 = m13834l();
        } else {
            fM13834l = this.f12394m - m13834l();
            fM13833k = m13833k();
            fM13834l2 = m13834l();
        }
        return fM13834l / (fM13833k - fM13834l2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m13830h());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        LottieComposition lottieComposition = this.f12398q;
        if (lottieComposition == null) {
            return 0L;
        }
        return (long) lottieComposition.m24621d();
    }

    @FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN)
    /* JADX INFO: renamed from: h */
    public float m13830h() {
        LottieComposition lottieComposition = this.f12398q;
        if (lottieComposition == null) {
            return 0.0f;
        }
        return (this.f12394m - lottieComposition.m24633p()) / (this.f12398q.m24623f() - this.f12398q.m24633p());
    }

    /* JADX INFO: renamed from: i */
    public float m13831i() {
        return this.f12394m;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f12399r;
    }

    /* JADX INFO: renamed from: j */
    public final float m13832j() {
        LottieComposition lottieComposition = this.f12398q;
        if (lottieComposition == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / lottieComposition.m24626i()) / Math.abs(this.f12391j);
    }

    /* JADX INFO: renamed from: k */
    public float m13833k() {
        LottieComposition lottieComposition = this.f12398q;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f10 = this.f12397p;
        return f10 == 2.1474836E9f ? lottieComposition.m24623f() : f10;
    }

    /* JADX INFO: renamed from: l */
    public float m13834l() {
        LottieComposition lottieComposition = this.f12398q;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f10 = this.f12396o;
        return f10 == -2.1474836E9f ? lottieComposition.m24633p() : f10;
    }

    /* JADX INFO: renamed from: m */
    public float m13835m() {
        return this.f12391j;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m13836n() {
        return m13835m() < 0.0f;
    }

    @MainThread
    /* JADX INFO: renamed from: o */
    public void m13837o() {
        m13840r();
    }

    @MainThread
    /* JADX INFO: renamed from: p */
    public void m13838p() {
        this.f12399r = true;
        m13814d(m13836n());
        m13845w((int) (m13836n() ? m13833k() : m13834l()));
        this.f12393l = 0L;
        this.f12395n = 0;
        m13839q();
    }

    /* JADX INFO: renamed from: q */
    public void m13839q() {
        if (isRunning()) {
            m13841s(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @MainThread
    /* JADX INFO: renamed from: r */
    public void m13840r() {
        m13841s(true);
    }

    @MainThread
    /* JADX INFO: renamed from: s */
    public void m13841s(boolean z9) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z9) {
            this.f12399r = false;
        }
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i10) {
        super.setRepeatMode(i10);
        if (i10 == 2 || !this.f12392k) {
            return;
        }
        this.f12392k = false;
        m13843u();
    }

    @MainThread
    /* JADX INFO: renamed from: t */
    public void m13842t() {
        this.f12399r = true;
        m13839q();
        this.f12393l = 0L;
        if (m13836n() && m13831i() == m13834l()) {
            this.f12394m = m13833k();
        } else {
            if (m13836n() || m13831i() != m13833k()) {
                return;
            }
            this.f12394m = m13834l();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m13843u() {
        m13826A(-m13835m());
    }

    /* JADX INFO: renamed from: v */
    public void m13844v(LottieComposition lottieComposition) {
        boolean z9 = this.f12398q == null;
        this.f12398q = lottieComposition;
        if (z9) {
            m13847y(Math.max(this.f12396o, lottieComposition.m24633p()), Math.min(this.f12397p, lottieComposition.m24623f()));
        } else {
            m13847y((int) lottieComposition.m24633p(), (int) lottieComposition.m24623f());
        }
        float f10 = this.f12394m;
        this.f12394m = 0.0f;
        m13845w((int) f10);
        m13815e();
    }

    /* JADX INFO: renamed from: w */
    public void m13845w(float f10) {
        if (this.f12394m == f10) {
            return;
        }
        this.f12394m = MiscUtils.m13851b(f10, m13834l(), m13833k());
        this.f12393l = 0L;
        m13815e();
    }

    /* JADX INFO: renamed from: x */
    public void m13846x(float f10) {
        m13847y(this.f12396o, f10);
    }

    /* JADX INFO: renamed from: y */
    public void m13847y(float f10, float f11) {
        if (f10 > f11) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f10), Float.valueOf(f11)));
        }
        LottieComposition lottieComposition = this.f12398q;
        float fM24633p = lottieComposition == null ? -3.4028235E38f : lottieComposition.m24633p();
        LottieComposition lottieComposition2 = this.f12398q;
        float fM24623f = lottieComposition2 == null ? Float.MAX_VALUE : lottieComposition2.m24623f();
        float fM13851b = MiscUtils.m13851b(f10, fM24633p, fM24623f);
        float fM13851b2 = MiscUtils.m13851b(f11, fM24633p, fM24623f);
        if (fM13851b == this.f12396o && fM13851b2 == this.f12397p) {
            return;
        }
        this.f12396o = fM13851b;
        this.f12397p = fM13851b2;
        m13845w((int) MiscUtils.m13851b(this.f12394m, fM13851b, fM13851b2));
    }

    /* JADX INFO: renamed from: z */
    public void m13848z(int i10) {
        m13847y(i10, (int) this.f12397p);
    }
}
