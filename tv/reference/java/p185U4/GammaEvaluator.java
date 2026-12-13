package p185U4;

/* JADX INFO: renamed from: U4.b, reason: use source file name */
/* JADX INFO: compiled from: GammaEvaluator.java */
/* JADX INFO: loaded from: classes2.dex */
public class GammaEvaluator {
    /* JADX INFO: renamed from: a */
    public static float m6525a(float f9) {
        return f9 <= 0.04045f ? f9 / 12.92f : (float) Math.pow((f9 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    /* JADX INFO: renamed from: b */
    public static float m6526b(float f9) {
        return f9 <= 0.0031308f ? f9 * 12.92f : (float) ((Math.pow(f9, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    /* JADX INFO: renamed from: c */
    public static int m6527c(float f9, int i9, int i10) {
        if (i9 == i10) {
            return i9;
        }
        float f10 = ((i9 >> 24) & 255) / 255.0f;
        float fM6525a = m6525a(((i9 >> 16) & 255) / 255.0f);
        float fM6525a2 = m6525a(((i9 >> 8) & 255) / 255.0f);
        float fM6525a3 = m6525a((i9 & 255) / 255.0f);
        float fM6525a4 = m6525a(((i10 >> 16) & 255) / 255.0f);
        float f11 = f10 + (((((i10 >> 24) & 255) / 255.0f) - f10) * f9);
        float fM6525a5 = fM6525a2 + ((m6525a(((i10 >> 8) & 255) / 255.0f) - fM6525a2) * f9);
        float fM6525a6 = fM6525a3 + (f9 * (m6525a((i10 & 255) / 255.0f) - fM6525a3));
        return (Math.round(m6526b(fM6525a + ((fM6525a4 - fM6525a) * f9)) * 255.0f) << 16) | (Math.round(f11 * 255.0f) << 24) | (Math.round(m6526b(fM6525a5) * 255.0f) << 8) | Math.round(m6526b(fM6525a6) * 255.0f);
    }
}
