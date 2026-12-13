package p122N4;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: renamed from: N4.a, reason: use source file name */
/* JADX INFO: compiled from: CubicCurveData.java */
/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class CubicCurveData {

    /* JADX INFO: renamed from: a */
    public final PointF f3801a;

    /* JADX INFO: renamed from: b */
    public final PointF f3802b;

    /* JADX INFO: renamed from: c */
    public final PointF f3803c;

    public CubicCurveData() {
        this.f3801a = new PointF();
        this.f3802b = new PointF();
        this.f3803c = new PointF();
    }

    /* JADX INFO: renamed from: a */
    public PointF m4540a() {
        return this.f3801a;
    }

    /* JADX INFO: renamed from: b */
    public PointF m4541b() {
        return this.f3802b;
    }

    /* JADX INFO: renamed from: c */
    public PointF m4542c() {
        return this.f3803c;
    }

    /* JADX INFO: renamed from: d */
    public void m4543d(float f9, float f10) {
        this.f3801a.set(f9, f10);
    }

    /* JADX INFO: renamed from: e */
    public void m4544e(float f9, float f10) {
        this.f3802b.set(f9, f10);
    }

    /* JADX INFO: renamed from: f */
    public void m4545f(float f9, float f10) {
        this.f3803c.set(f9, f10);
    }

    @NonNull
    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.f3803c.x), Float.valueOf(this.f3803c.y), Float.valueOf(this.f3801a.x), Float.valueOf(this.f3801a.y), Float.valueOf(this.f3802b.x), Float.valueOf(this.f3802b.y));
    }

    public CubicCurveData(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f3801a = pointF;
        this.f3802b = pointF2;
        this.f3803c = pointF3;
    }
}
