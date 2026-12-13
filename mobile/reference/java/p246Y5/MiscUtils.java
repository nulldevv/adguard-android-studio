package p246Y5;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.FloatRange;
import com.google.android.material.color.utilities.Contrast;
import java.util.List;
import p146O5.KeyPathElementContent;
import p176R5.CubicCurveData;
import p176R5.KeyPath;
import p196T5.ShapeData;

/* JADX INFO: renamed from: Y5.g, reason: use source file name */
/* JADX INFO: compiled from: MiscUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class MiscUtils {

    /* JADX INFO: renamed from: a */
    public static final PointF f12402a = new PointF();

    /* JADX INFO: renamed from: a */
    public static PointF m13850a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    /* JADX INFO: renamed from: b */
    public static float m13851b(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f12, f10));
    }

    /* JADX INFO: renamed from: c */
    public static int m13852c(int i10, int i11, int i12) {
        return Math.max(i11, Math.min(i12, i10));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m13853d(float f10, float f11, float f12) {
        return f10 >= f11 && f10 <= f12;
    }

    /* JADX INFO: renamed from: e */
    public static int m13854e(int i10, int i11) {
        int i12 = i10 / i11;
        return (((i10 ^ i11) >= 0) || i10 % i11 == 0) ? i12 : i12 - 1;
    }

    /* JADX INFO: renamed from: f */
    public static int m13855f(float f10, float f11) {
        return m13856g((int) f10, (int) f11);
    }

    /* JADX INFO: renamed from: g */
    public static int m13856g(int i10, int i11) {
        return i10 - (i11 * m13854e(i10, i11));
    }

    /* JADX INFO: renamed from: h */
    public static void m13857h(ShapeData shapeData, Path path) {
        path.reset();
        PointF pointFM11595b = shapeData.m11595b();
        path.moveTo(pointFM11595b.x, pointFM11595b.y);
        f12402a.set(pointFM11595b.x, pointFM11595b.y);
        for (int i10 = 0; i10 < shapeData.m11594a().size(); i10++) {
            CubicCurveData cubicCurveData = shapeData.m11594a().get(i10);
            PointF pointFM10336a = cubicCurveData.m10336a();
            PointF pointFM10337b = cubicCurveData.m10337b();
            PointF pointFM10338c = cubicCurveData.m10338c();
            PointF pointF = f12402a;
            if (pointFM10336a.equals(pointF) && pointFM10337b.equals(pointFM10338c)) {
                path.lineTo(pointFM10338c.x, pointFM10338c.y);
            } else {
                path.cubicTo(pointFM10336a.x, pointFM10336a.y, pointFM10337b.x, pointFM10337b.y, pointFM10338c.x, pointFM10338c.y);
            }
            pointF.set(pointFM10338c.x, pointFM10338c.y);
        }
        if (shapeData.m11597d()) {
            path.close();
        }
    }

    /* JADX INFO: renamed from: i */
    public static float m13858i(float f10, float f11, @FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN) float f12) {
        return f10 + (f12 * (f11 - f10));
    }

    /* JADX INFO: renamed from: j */
    public static int m13859j(int i10, int i11, @FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN) float f10) {
        return (int) (i10 + (f10 * (i11 - i10)));
    }

    /* JADX INFO: renamed from: k */
    public static void m13860k(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2, KeyPathElementContent keyPathElementContent) {
        if (keyPath.m10352c(keyPathElementContent.getName(), i10)) {
            list.add(keyPath2.m10350a(keyPathElementContent.getName()).m10358i(keyPathElementContent));
        }
    }
}
