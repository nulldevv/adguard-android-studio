package p256Z5;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import ch.qos.logback.core.CoreConstants;
import com.airbnb.lottie.LottieComposition;
import com.google.android.material.color.utilities.Contrast;

/* JADX INFO: renamed from: Z5.a, reason: use source file name */
/* JADX INFO: compiled from: Keyframe.java */
/* JADX INFO: loaded from: classes2.dex */
public class Keyframe<T> {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final LottieComposition f12707a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final T f12708b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public T f12709c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Interpolator f12710d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final Interpolator f12711e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public final Interpolator f12712f;

    /* JADX INFO: renamed from: g */
    public final float f12713g;

    /* JADX INFO: renamed from: h */
    @Nullable
    public Float f12714h;

    /* JADX INFO: renamed from: i */
    public float f12715i;

    /* JADX INFO: renamed from: j */
    public float f12716j;

    /* JADX INFO: renamed from: k */
    public int f12717k;

    /* JADX INFO: renamed from: l */
    public int f12718l;

    /* JADX INFO: renamed from: m */
    public float f12719m;

    /* JADX INFO: renamed from: n */
    public float f12720n;

    /* JADX INFO: renamed from: o */
    public PointF f12721o;

    /* JADX INFO: renamed from: p */
    public PointF f12722p;

    public Keyframe(LottieComposition lottieComposition, @Nullable T t10, @Nullable T t11, @Nullable Interpolator interpolator, float f10, @Nullable Float f11) {
        this.f12715i = -3987645.8f;
        this.f12716j = -3987645.8f;
        this.f12717k = 784923401;
        this.f12718l = 784923401;
        this.f12719m = Float.MIN_VALUE;
        this.f12720n = Float.MIN_VALUE;
        this.f12721o = null;
        this.f12722p = null;
        this.f12707a = lottieComposition;
        this.f12708b = t10;
        this.f12709c = t11;
        this.f12710d = interpolator;
        this.f12711e = null;
        this.f12712f = null;
        this.f12713g = f10;
        this.f12714h = f11;
    }

    /* JADX INFO: renamed from: a */
    public boolean m14063a(@FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN) float f10) {
        return f10 >= m14067e() && f10 < m14064b();
    }

    /* JADX INFO: renamed from: b */
    public float m14064b() {
        if (this.f12707a == null) {
            return 1.0f;
        }
        if (this.f12720n == Float.MIN_VALUE) {
            if (this.f12714h == null) {
                this.f12720n = 1.0f;
            } else {
                this.f12720n = m14067e() + ((this.f12714h.floatValue() - this.f12713g) / this.f12707a.m24622e());
            }
        }
        return this.f12720n;
    }

    /* JADX INFO: renamed from: c */
    public float m14065c() {
        if (this.f12716j == -3987645.8f) {
            this.f12716j = ((Float) this.f12709c).floatValue();
        }
        return this.f12716j;
    }

    /* JADX INFO: renamed from: d */
    public int m14066d() {
        if (this.f12718l == 784923401) {
            this.f12718l = ((Integer) this.f12709c).intValue();
        }
        return this.f12718l;
    }

    /* JADX INFO: renamed from: e */
    public float m14067e() {
        LottieComposition lottieComposition = this.f12707a;
        if (lottieComposition == null) {
            return 0.0f;
        }
        if (this.f12719m == Float.MIN_VALUE) {
            this.f12719m = (this.f12713g - lottieComposition.m24633p()) / this.f12707a.m24622e();
        }
        return this.f12719m;
    }

    /* JADX INFO: renamed from: f */
    public float m14068f() {
        if (this.f12715i == -3987645.8f) {
            this.f12715i = ((Float) this.f12708b).floatValue();
        }
        return this.f12715i;
    }

    /* JADX INFO: renamed from: g */
    public int m14069g() {
        if (this.f12717k == 784923401) {
            this.f12717k = ((Integer) this.f12708b).intValue();
        }
        return this.f12717k;
    }

    /* JADX INFO: renamed from: h */
    public boolean m14070h() {
        return this.f12710d == null && this.f12711e == null && this.f12712f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f12708b + ", endValue=" + this.f12709c + ", startFrame=" + this.f12713g + ", endFrame=" + this.f12714h + ", interpolator=" + this.f12710d + CoreConstants.CURLY_RIGHT;
    }

    public Keyframe(LottieComposition lottieComposition, @Nullable T t10, @Nullable T t11, @Nullable Interpolator interpolator, @Nullable Interpolator interpolator2, float f10, @Nullable Float f11) {
        this.f12715i = -3987645.8f;
        this.f12716j = -3987645.8f;
        this.f12717k = 784923401;
        this.f12718l = 784923401;
        this.f12719m = Float.MIN_VALUE;
        this.f12720n = Float.MIN_VALUE;
        this.f12721o = null;
        this.f12722p = null;
        this.f12707a = lottieComposition;
        this.f12708b = t10;
        this.f12709c = t11;
        this.f12710d = null;
        this.f12711e = interpolator;
        this.f12712f = interpolator2;
        this.f12713g = f10;
        this.f12714h = f11;
    }

    public Keyframe(LottieComposition lottieComposition, @Nullable T t10, @Nullable T t11, @Nullable Interpolator interpolator, @Nullable Interpolator interpolator2, @Nullable Interpolator interpolator3, float f10, @Nullable Float f11) {
        this.f12715i = -3987645.8f;
        this.f12716j = -3987645.8f;
        this.f12717k = 784923401;
        this.f12718l = 784923401;
        this.f12719m = Float.MIN_VALUE;
        this.f12720n = Float.MIN_VALUE;
        this.f12721o = null;
        this.f12722p = null;
        this.f12707a = lottieComposition;
        this.f12708b = t10;
        this.f12709c = t11;
        this.f12710d = interpolator;
        this.f12711e = interpolator2;
        this.f12712f = interpolator3;
        this.f12713g = f10;
        this.f12714h = f11;
    }

    public Keyframe(T t10) {
        this.f12715i = -3987645.8f;
        this.f12716j = -3987645.8f;
        this.f12717k = 784923401;
        this.f12718l = 784923401;
        this.f12719m = Float.MIN_VALUE;
        this.f12720n = Float.MIN_VALUE;
        this.f12721o = null;
        this.f12722p = null;
        this.f12707a = null;
        this.f12708b = t10;
        this.f12709c = t10;
        this.f12710d = null;
        this.f12711e = null;
        this.f12712f = null;
        this.f12713g = Float.MIN_VALUE;
        this.f12714h = Float.valueOf(Float.MAX_VALUE);
    }
}
