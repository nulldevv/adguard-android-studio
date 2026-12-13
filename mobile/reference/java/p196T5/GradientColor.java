package p196T5;

import p246Y5.GammaEvaluator;
import p246Y5.MiscUtils;

/* JADX INFO: renamed from: T5.d, reason: use source file name */
/* JADX INFO: compiled from: GradientColor.java */
/* JADX INFO: loaded from: classes2.dex */
public class GradientColor {

    /* JADX INFO: renamed from: a */
    public final float[] f10027a;

    /* JADX INFO: renamed from: b */
    public final int[] f10028b;

    public GradientColor(float[] fArr, int[] iArr) {
        this.f10027a = fArr;
        this.f10028b = iArr;
    }

    /* JADX INFO: renamed from: a */
    public int[] m11539a() {
        return this.f10028b;
    }

    /* JADX INFO: renamed from: b */
    public float[] m11540b() {
        return this.f10027a;
    }

    /* JADX INFO: renamed from: c */
    public int m11541c() {
        return this.f10028b.length;
    }

    /* JADX INFO: renamed from: d */
    public void m11542d(GradientColor gradientColor, GradientColor gradientColor2, float f10) {
        if (gradientColor.f10028b.length == gradientColor2.f10028b.length) {
            for (int i10 = 0; i10 < gradientColor.f10028b.length; i10++) {
                this.f10027a[i10] = MiscUtils.m13858i(gradientColor.f10027a[i10], gradientColor2.f10027a[i10], f10);
                this.f10028b[i10] = GammaEvaluator.m13818c(f10, gradientColor.f10028b[i10], gradientColor2.f10028b[i10]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + gradientColor.f10028b.length + " vs " + gradientColor2.f10028b.length + ")");
    }
}
