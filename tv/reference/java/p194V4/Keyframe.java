package p194V4;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import ch.qos.logback.core.CoreConstants;
import com.airbnb.lottie.LottieComposition;
import com.google.android.material.color.utilities.Contrast;

/* JADX INFO: renamed from: V4.a, reason: use source file name */
/* JADX INFO: compiled from: Keyframe.java */
/* JADX INFO: loaded from: classes2.dex */
public class Keyframe<T> {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final LottieComposition f5920a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final T f5921b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public T f5922c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Interpolator f5923d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final Interpolator f5924e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public final Interpolator f5925f;

    /* JADX INFO: renamed from: g */
    public final float f5926g;

    /* JADX INFO: renamed from: h */
    @Nullable
    public Float f5927h;

    /* JADX INFO: renamed from: i */
    public float f5928i;

    /* JADX INFO: renamed from: j */
    public float f5929j;

    /* JADX INFO: renamed from: k */
    public int f5930k;

    /* JADX INFO: renamed from: l */
    public int f5931l;

    /* JADX INFO: renamed from: m */
    public float f5932m;

    /* JADX INFO: renamed from: n */
    public float f5933n;

    /* JADX INFO: renamed from: o */
    public PointF f5934o;

    /* JADX INFO: renamed from: p */
    public PointF f5935p;

    public Keyframe(LottieComposition lottieComposition, @Nullable T t9, @Nullable T t10, @Nullable Interpolator interpolator, float f9, @Nullable Float f10) {
        this.f5928i = -3987645.8f;
        this.f5929j = -3987645.8f;
        this.f5930k = 784923401;
        this.f5931l = 784923401;
        this.f5932m = Float.MIN_VALUE;
        this.f5933n = Float.MIN_VALUE;
        this.f5934o = null;
        this.f5935p = null;
        this.f5920a = lottieComposition;
        this.f5921b = t9;
        this.f5922c = t10;
        this.f5923d = interpolator;
        this.f5924e = null;
        this.f5925f = null;
        this.f5926g = f9;
        this.f5927h = f10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m6951a(@FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN) float f9) {
        return f9 >= m6955e() && f9 < m6952b();
    }

    /* JADX INFO: renamed from: b */
    public float m6952b() {
        if (this.f5920a == null) {
            return 1.0f;
        }
        if (this.f5933n == Float.MIN_VALUE) {
            if (this.f5927h == null) {
                this.f5933n = 1.0f;
            } else {
                this.f5933n = m6955e() + ((this.f5927h.floatValue() - this.f5926g) / this.f5920a.m12644e());
            }
        }
        return this.f5933n;
    }

    /* JADX INFO: renamed from: c */
    public float m6953c() {
        if (this.f5929j == -3987645.8f) {
            this.f5929j = ((Float) this.f5922c).floatValue();
        }
        return this.f5929j;
    }

    /* JADX INFO: renamed from: d */
    public int m6954d() {
        if (this.f5931l == 784923401) {
            this.f5931l = ((Integer) this.f5922c).intValue();
        }
        return this.f5931l;
    }

    /* JADX INFO: renamed from: e */
    public float m6955e() {
        LottieComposition lottieComposition = this.f5920a;
        if (lottieComposition == null) {
            return 0.0f;
        }
        if (this.f5932m == Float.MIN_VALUE) {
            this.f5932m = (this.f5926g - lottieComposition.m12655p()) / this.f5920a.m12644e();
        }
        return this.f5932m;
    }

    /* JADX INFO: renamed from: f */
    public float m6956f() {
        if (this.f5928i == -3987645.8f) {
            this.f5928i = ((Float) this.f5921b).floatValue();
        }
        return this.f5928i;
    }

    /* JADX INFO: renamed from: g */
    public int m6957g() {
        if (this.f5930k == 784923401) {
            this.f5930k = ((Integer) this.f5921b).intValue();
        }
        return this.f5930k;
    }

    /* JADX INFO: renamed from: h */
    public boolean m6958h() {
        return this.f5923d == null && this.f5924e == null && this.f5925f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f5921b + ", endValue=" + this.f5922c + ", startFrame=" + this.f5926g + ", endFrame=" + this.f5927h + ", interpolator=" + this.f5923d + CoreConstants.CURLY_RIGHT;
    }

    public Keyframe(LottieComposition lottieComposition, @Nullable T t9, @Nullable T t10, @Nullable Interpolator interpolator, @Nullable Interpolator interpolator2, float f9, @Nullable Float f10) {
        this.f5928i = -3987645.8f;
        this.f5929j = -3987645.8f;
        this.f5930k = 784923401;
        this.f5931l = 784923401;
        this.f5932m = Float.MIN_VALUE;
        this.f5933n = Float.MIN_VALUE;
        this.f5934o = null;
        this.f5935p = null;
        this.f5920a = lottieComposition;
        this.f5921b = t9;
        this.f5922c = t10;
        this.f5923d = null;
        this.f5924e = interpolator;
        this.f5925f = interpolator2;
        this.f5926g = f9;
        this.f5927h = f10;
    }

    public Keyframe(LottieComposition lottieComposition, @Nullable T t9, @Nullable T t10, @Nullable Interpolator interpolator, @Nullable Interpolator interpolator2, @Nullable Interpolator interpolator3, float f9, @Nullable Float f10) {
        this.f5928i = -3987645.8f;
        this.f5929j = -3987645.8f;
        this.f5930k = 784923401;
        this.f5931l = 784923401;
        this.f5932m = Float.MIN_VALUE;
        this.f5933n = Float.MIN_VALUE;
        this.f5934o = null;
        this.f5935p = null;
        this.f5920a = lottieComposition;
        this.f5921b = t9;
        this.f5922c = t10;
        this.f5923d = interpolator;
        this.f5924e = interpolator2;
        this.f5925f = interpolator3;
        this.f5926g = f9;
        this.f5927h = f10;
    }

    public Keyframe(T t9) {
        this.f5928i = -3987645.8f;
        this.f5929j = -3987645.8f;
        this.f5930k = 784923401;
        this.f5931l = 784923401;
        this.f5932m = Float.MIN_VALUE;
        this.f5933n = Float.MIN_VALUE;
        this.f5934o = null;
        this.f5935p = null;
        this.f5920a = null;
        this.f5921b = t9;
        this.f5922c = t9;
        this.f5923d = null;
        this.f5924e = null;
        this.f5925f = null;
        this.f5926g = Float.MIN_VALUE;
        this.f5927h = Float.valueOf(Float.MAX_VALUE);
    }
}
