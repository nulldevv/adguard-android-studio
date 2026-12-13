package p185U4;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.FloatRange;
import com.google.android.material.color.utilities.Contrast;
import java.util.List;
import p095K4.KeyPathElementContent;
import p122N4.CubicCurveData;
import p122N4.KeyPath;
import p140P4.ShapeData;

/* JADX INFO: renamed from: U4.g, reason: use source file name */
/* JADX INFO: compiled from: MiscUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class MiscUtils {

    /* JADX INFO: renamed from: a */
    public static final PointF f5615a = new PointF();

    /* JADX INFO: renamed from: a */
    public static PointF m6559a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    /* JADX INFO: renamed from: b */
    public static float m6560b(float f9, float f10, float f11) {
        return Math.max(f10, Math.min(f11, f9));
    }

    /* JADX INFO: renamed from: c */
    public static int m6561c(int i9, int i10, int i11) {
        return Math.max(i10, Math.min(i11, i9));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m6562d(float f9, float f10, float f11) {
        return f9 >= f10 && f9 <= f11;
    }

    /* JADX INFO: renamed from: e */
    public static int m6563e(int i9, int i10) {
        int i11 = i9 / i10;
        return (((i9 ^ i10) >= 0) || i9 % i10 == 0) ? i11 : i11 - 1;
    }

    /* JADX INFO: renamed from: f */
    public static int m6564f(float f9, float f10) {
        return m6565g((int) f9, (int) f10);
    }

    /* JADX INFO: renamed from: g */
    public static int m6565g(int i9, int i10) {
        return i9 - (i10 * m6563e(i9, i10));
    }

    /* JADX INFO: renamed from: h */
    public static void m6566h(ShapeData shapeData, Path path) {
        path.reset();
        PointF pointFM5192b = shapeData.m5192b();
        path.moveTo(pointFM5192b.x, pointFM5192b.y);
        f5615a.set(pointFM5192b.x, pointFM5192b.y);
        for (int i9 = 0; i9 < shapeData.m5191a().size(); i9++) {
            CubicCurveData cubicCurveData = shapeData.m5191a().get(i9);
            PointF pointFM4540a = cubicCurveData.m4540a();
            PointF pointFM4541b = cubicCurveData.m4541b();
            PointF pointFM4542c = cubicCurveData.m4542c();
            PointF pointF = f5615a;
            if (pointFM4540a.equals(pointF) && pointFM4541b.equals(pointFM4542c)) {
                path.lineTo(pointFM4542c.x, pointFM4542c.y);
            } else {
                path.cubicTo(pointFM4540a.x, pointFM4540a.y, pointFM4541b.x, pointFM4541b.y, pointFM4542c.x, pointFM4542c.y);
            }
            pointF.set(pointFM4542c.x, pointFM4542c.y);
        }
        if (shapeData.m5194d()) {
            path.close();
        }
    }

    /* JADX INFO: renamed from: i */
    public static float m6567i(float f9, float f10, @FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN) float f11) {
        return f9 + (f11 * (f10 - f9));
    }

    /* JADX INFO: renamed from: j */
    public static int m6568j(int i9, int i10, @FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN) float f9) {
        return (int) (i9 + (f9 * (i10 - i9)));
    }

    /* JADX INFO: renamed from: k */
    public static void m6569k(KeyPath keyPath, int i9, List<KeyPath> list, KeyPath keyPath2, KeyPathElementContent keyPathElementContent) {
        if (keyPath.m4556c(keyPathElementContent.getName(), i9)) {
            list.add(keyPath2.m4554a(keyPathElementContent.getName()).m4562i(keyPathElementContent));
        }
    }
}
