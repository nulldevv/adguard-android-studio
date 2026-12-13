package p140P4;

import p185U4.GammaEvaluator;
import p185U4.MiscUtils;

/* JADX INFO: renamed from: P4.d, reason: use source file name */
/* JADX INFO: compiled from: GradientColor.java */
/* JADX INFO: loaded from: classes2.dex */
public class GradientColor {

    /* JADX INFO: renamed from: a */
    public final float[] f4359a;

    /* JADX INFO: renamed from: b */
    public final int[] f4360b;

    public GradientColor(float[] fArr, int[] iArr) {
        this.f4359a = fArr;
        this.f4360b = iArr;
    }

    /* JADX INFO: renamed from: a */
    public int[] m5136a() {
        return this.f4360b;
    }

    /* JADX INFO: renamed from: b */
    public float[] m5137b() {
        return this.f4359a;
    }

    /* JADX INFO: renamed from: c */
    public int m5138c() {
        return this.f4360b.length;
    }

    /* JADX INFO: renamed from: d */
    public void m5139d(GradientColor gradientColor, GradientColor gradientColor2, float f9) {
        if (gradientColor.f4360b.length == gradientColor2.f4360b.length) {
            for (int i9 = 0; i9 < gradientColor.f4360b.length; i9++) {
                this.f4359a[i9] = MiscUtils.m6567i(gradientColor.f4359a[i9], gradientColor2.f4359a[i9], f9);
                this.f4360b[i9] = GammaEvaluator.m6527c(f9, gradientColor.f4360b[i9], gradientColor2.f4360b[i9]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + gradientColor.f4360b.length + " vs " + gradientColor2.f4360b.length + ")");
    }
}
