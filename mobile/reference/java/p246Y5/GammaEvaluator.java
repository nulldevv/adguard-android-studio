package p246Y5;

/* JADX INFO: renamed from: Y5.b, reason: use source file name */
/* JADX INFO: compiled from: GammaEvaluator.java */
/* JADX INFO: loaded from: classes2.dex */
public class GammaEvaluator {
    /* JADX INFO: renamed from: a */
    public static float m13816a(float f10) {
        return f10 <= 0.04045f ? f10 / 12.92f : (float) Math.pow((f10 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    /* JADX INFO: renamed from: b */
    public static float m13817b(float f10) {
        return f10 <= 0.0031308f ? f10 * 12.92f : (float) ((Math.pow(f10, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    /* JADX INFO: renamed from: c */
    public static int m13818c(float f10, int i10, int i11) {
        if (i10 == i11) {
            return i10;
        }
        float f11 = ((i10 >> 24) & 255) / 255.0f;
        float fM13816a = m13816a(((i10 >> 16) & 255) / 255.0f);
        float fM13816a2 = m13816a(((i10 >> 8) & 255) / 255.0f);
        float fM13816a3 = m13816a((i10 & 255) / 255.0f);
        float fM13816a4 = m13816a(((i11 >> 16) & 255) / 255.0f);
        float f12 = f11 + (((((i11 >> 24) & 255) / 255.0f) - f11) * f10);
        float fM13816a5 = fM13816a2 + ((m13816a(((i11 >> 8) & 255) / 255.0f) - fM13816a2) * f10);
        float fM13816a6 = fM13816a3 + (f10 * (m13816a((i11 & 255) / 255.0f) - fM13816a3));
        return (Math.round(m13817b(fM13816a + ((fM13816a4 - fM13816a) * f10)) * 255.0f) << 16) | (Math.round(f12 * 255.0f) << 24) | (Math.round(m13817b(fM13816a5) * 255.0f) << 8) | Math.round(m13817b(fM13816a6) * 255.0f);
    }
}
