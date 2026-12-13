package p176R5;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: renamed from: R5.a, reason: use source file name */
/* JADX INFO: compiled from: CubicCurveData.java */
/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class CubicCurveData {

    /* JADX INFO: renamed from: a */
    public final PointF f8852a;

    /* JADX INFO: renamed from: b */
    public final PointF f8853b;

    /* JADX INFO: renamed from: c */
    public final PointF f8854c;

    public CubicCurveData() {
        this.f8852a = new PointF();
        this.f8853b = new PointF();
        this.f8854c = new PointF();
    }

    /* JADX INFO: renamed from: a */
    public PointF m10336a() {
        return this.f8852a;
    }

    /* JADX INFO: renamed from: b */
    public PointF m10337b() {
        return this.f8853b;
    }

    /* JADX INFO: renamed from: c */
    public PointF m10338c() {
        return this.f8854c;
    }

    /* JADX INFO: renamed from: d */
    public void m10339d(float f10, float f11) {
        this.f8852a.set(f10, f11);
    }

    /* JADX INFO: renamed from: e */
    public void m10340e(float f10, float f11) {
        this.f8853b.set(f10, f11);
    }

    /* JADX INFO: renamed from: f */
    public void m10341f(float f10, float f11) {
        this.f8854c.set(f10, f11);
    }

    @NonNull
    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.f8854c.x), Float.valueOf(this.f8854c.y), Float.valueOf(this.f8852a.x), Float.valueOf(this.f8852a.y), Float.valueOf(this.f8853b.x), Float.valueOf(this.f8853b.y));
    }

    public CubicCurveData(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f8852a = pointF;
        this.f8853b = pointF2;
        this.f8854c = pointF3;
    }
}
