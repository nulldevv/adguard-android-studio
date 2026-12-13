package p140P4;

import android.graphics.PointF;
import androidx.annotation.FloatRange;
import ch.qos.logback.core.CoreConstants;
import com.google.android.material.color.utilities.Contrast;
import java.util.ArrayList;
import java.util.List;
import p122N4.CubicCurveData;
import p185U4.Logger3;
import p185U4.MiscUtils;

/* JADX INFO: renamed from: P4.n, reason: use source file name */
/* JADX INFO: compiled from: ShapeData.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeData {

    /* JADX INFO: renamed from: a */
    public final List<CubicCurveData> f4414a;

    /* JADX INFO: renamed from: b */
    public PointF f4415b;

    /* JADX INFO: renamed from: c */
    public boolean f4416c;

    public ShapeData(PointF pointF, boolean z9, List<CubicCurveData> list) {
        this.f4415b = pointF;
        this.f4416c = z9;
        this.f4414a = new ArrayList(list);
    }

    /* JADX INFO: renamed from: a */
    public List<CubicCurveData> m5191a() {
        return this.f4414a;
    }

    /* JADX INFO: renamed from: b */
    public PointF m5192b() {
        return this.f4415b;
    }

    /* JADX INFO: renamed from: c */
    public void m5193c(ShapeData shapeData, ShapeData shapeData2, @FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN) float f9) {
        if (this.f4415b == null) {
            this.f4415b = new PointF();
        }
        this.f4416c = shapeData.m5194d() || shapeData2.m5194d();
        if (shapeData.m5191a().size() != shapeData2.m5191a().size()) {
            Logger3.m6533c("Curves must have the same number of control points. Shape 1: " + shapeData.m5191a().size() + "\tShape 2: " + shapeData2.m5191a().size());
        }
        int iMin = Math.min(shapeData.m5191a().size(), shapeData2.m5191a().size());
        if (this.f4414a.size() < iMin) {
            for (int size = this.f4414a.size(); size < iMin; size++) {
                this.f4414a.add(new CubicCurveData());
            }
        } else if (this.f4414a.size() > iMin) {
            for (int size2 = this.f4414a.size() - 1; size2 >= iMin; size2--) {
                List<CubicCurveData> list = this.f4414a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFM5192b = shapeData.m5192b();
        PointF pointFM5192b2 = shapeData2.m5192b();
        m5196f(MiscUtils.m6567i(pointFM5192b.x, pointFM5192b2.x, f9), MiscUtils.m6567i(pointFM5192b.y, pointFM5192b2.y, f9));
        for (int size3 = this.f4414a.size() - 1; size3 >= 0; size3--) {
            CubicCurveData cubicCurveData = shapeData.m5191a().get(size3);
            CubicCurveData cubicCurveData2 = shapeData2.m5191a().get(size3);
            PointF pointFM4540a = cubicCurveData.m4540a();
            PointF pointFM4541b = cubicCurveData.m4541b();
            PointF pointFM4542c = cubicCurveData.m4542c();
            PointF pointFM4540a2 = cubicCurveData2.m4540a();
            PointF pointFM4541b2 = cubicCurveData2.m4541b();
            PointF pointFM4542c2 = cubicCurveData2.m4542c();
            this.f4414a.get(size3).m4543d(MiscUtils.m6567i(pointFM4540a.x, pointFM4540a2.x, f9), MiscUtils.m6567i(pointFM4540a.y, pointFM4540a2.y, f9));
            this.f4414a.get(size3).m4544e(MiscUtils.m6567i(pointFM4541b.x, pointFM4541b2.x, f9), MiscUtils.m6567i(pointFM4541b.y, pointFM4541b2.y, f9));
            this.f4414a.get(size3).m4545f(MiscUtils.m6567i(pointFM4542c.x, pointFM4542c2.x, f9), MiscUtils.m6567i(pointFM4542c.y, pointFM4542c2.y, f9));
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m5194d() {
        return this.f4416c;
    }

    /* JADX INFO: renamed from: e */
    public void m5195e(boolean z9) {
        this.f4416c = z9;
    }

    /* JADX INFO: renamed from: f */
    public void m5196f(float f9, float f10) {
        if (this.f4415b == null) {
            this.f4415b = new PointF();
        }
        this.f4415b.set(f9, f10);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f4414a.size() + "closed=" + this.f4416c + CoreConstants.CURLY_RIGHT;
    }

    public ShapeData() {
        this.f4414a = new ArrayList();
    }
}
