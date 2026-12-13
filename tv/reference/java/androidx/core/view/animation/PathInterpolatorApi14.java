package androidx.core.view.animation;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
class PathInterpolatorApi14 implements Interpolator {
    private static final float PRECISION = 0.002f;

    /* JADX INFO: renamed from: mX */
    private final float[] f7519mX;

    /* JADX INFO: renamed from: mY */
    private final float[] f7520mY;

    public PathInterpolatorApi14(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int i9 = (int) (length / 0.002f);
        int i10 = i9 + 1;
        this.f7519mX = new float[i10];
        this.f7520mY = new float[i10];
        float[] fArr = new float[2];
        for (int i11 = 0; i11 < i10; i11++) {
            pathMeasure.getPosTan((i11 * length) / i9, fArr, null);
            this.f7519mX[i11] = fArr[0];
            this.f7520mY[i11] = fArr[1];
        }
    }

    private static Path createCubic(float f9, float f10, float f11, float f12) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f9, f10, f11, f12, 1.0f, 1.0f);
        return path;
    }

    private static Path createQuad(float f9, float f10) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.quadTo(f9, f10, 1.0f, 1.0f);
        return path;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f9) {
        if (f9 <= 0.0f) {
            return 0.0f;
        }
        if (f9 >= 1.0f) {
            return 1.0f;
        }
        int length = this.f7519mX.length - 1;
        int i9 = 0;
        while (length - i9 > 1) {
            int i10 = (i9 + length) / 2;
            if (f9 < this.f7519mX[i10]) {
                length = i10;
            } else {
                i9 = i10;
            }
        }
        float[] fArr = this.f7519mX;
        float f10 = fArr[length];
        float f11 = fArr[i9];
        float f12 = f10 - f11;
        if (f12 == 0.0f) {
            return this.f7520mY[i9];
        }
        float f13 = (f9 - f11) / f12;
        float[] fArr2 = this.f7520mY;
        float f14 = fArr2[i9];
        return f14 + (f13 * (fArr2[length] - f14));
    }

    public PathInterpolatorApi14(float f9, float f10) {
        this(createQuad(f9, f10));
    }

    public PathInterpolatorApi14(float f9, float f10, float f11, float f12) {
        this(createCubic(f9, f10, f11, f12));
    }
}
