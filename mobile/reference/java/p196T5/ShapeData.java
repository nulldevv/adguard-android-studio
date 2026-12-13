package p196T5;

import android.graphics.PointF;
import androidx.annotation.FloatRange;
import ch.qos.logback.core.CoreConstants;
import com.google.android.material.color.utilities.Contrast;
import java.util.ArrayList;
import java.util.List;
import p176R5.CubicCurveData;
import p246Y5.Logger3;
import p246Y5.MiscUtils;

/* JADX INFO: renamed from: T5.n, reason: use source file name */
/* JADX INFO: compiled from: ShapeData.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapeData {

    /* JADX INFO: renamed from: a */
    public final List<CubicCurveData> f10082a;

    /* JADX INFO: renamed from: b */
    public PointF f10083b;

    /* JADX INFO: renamed from: c */
    public boolean f10084c;

    public ShapeData(PointF pointF, boolean z9, List<CubicCurveData> list) {
        this.f10083b = pointF;
        this.f10084c = z9;
        this.f10082a = new ArrayList(list);
    }

    /* JADX INFO: renamed from: a */
    public List<CubicCurveData> m11594a() {
        return this.f10082a;
    }

    /* JADX INFO: renamed from: b */
    public PointF m11595b() {
        return this.f10083b;
    }

    /* JADX INFO: renamed from: c */
    public void m11596c(ShapeData shapeData, ShapeData shapeData2, @FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN) float f10) {
        if (this.f10083b == null) {
            this.f10083b = new PointF();
        }
        this.f10084c = shapeData.m11597d() || shapeData2.m11597d();
        if (shapeData.m11594a().size() != shapeData2.m11594a().size()) {
            Logger3.m13824c("Curves must have the same number of control points. Shape 1: " + shapeData.m11594a().size() + "\tShape 2: " + shapeData2.m11594a().size());
        }
        int iMin = Math.min(shapeData.m11594a().size(), shapeData2.m11594a().size());
        if (this.f10082a.size() < iMin) {
            for (int size = this.f10082a.size(); size < iMin; size++) {
                this.f10082a.add(new CubicCurveData());
            }
        } else if (this.f10082a.size() > iMin) {
            for (int size2 = this.f10082a.size() - 1; size2 >= iMin; size2--) {
                List<CubicCurveData> list = this.f10082a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFM11595b = shapeData.m11595b();
        PointF pointFM11595b2 = shapeData2.m11595b();
        m11599f(MiscUtils.m13858i(pointFM11595b.x, pointFM11595b2.x, f10), MiscUtils.m13858i(pointFM11595b.y, pointFM11595b2.y, f10));
        for (int size3 = this.f10082a.size() - 1; size3 >= 0; size3--) {
            CubicCurveData cubicCurveData = shapeData.m11594a().get(size3);
            CubicCurveData cubicCurveData2 = shapeData2.m11594a().get(size3);
            PointF pointFM10336a = cubicCurveData.m10336a();
            PointF pointFM10337b = cubicCurveData.m10337b();
            PointF pointFM10338c = cubicCurveData.m10338c();
            PointF pointFM10336a2 = cubicCurveData2.m10336a();
            PointF pointFM10337b2 = cubicCurveData2.m10337b();
            PointF pointFM10338c2 = cubicCurveData2.m10338c();
            this.f10082a.get(size3).m10339d(MiscUtils.m13858i(pointFM10336a.x, pointFM10336a2.x, f10), MiscUtils.m13858i(pointFM10336a.y, pointFM10336a2.y, f10));
            this.f10082a.get(size3).m10340e(MiscUtils.m13858i(pointFM10337b.x, pointFM10337b2.x, f10), MiscUtils.m13858i(pointFM10337b.y, pointFM10337b2.y, f10));
            this.f10082a.get(size3).m10341f(MiscUtils.m13858i(pointFM10338c.x, pointFM10338c2.x, f10), MiscUtils.m13858i(pointFM10338c.y, pointFM10338c2.y, f10));
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m11597d() {
        return this.f10084c;
    }

    /* JADX INFO: renamed from: e */
    public void m11598e(boolean z9) {
        this.f10084c = z9;
    }

    /* JADX INFO: renamed from: f */
    public void m11599f(float f10, float f11) {
        if (this.f10083b == null) {
            this.f10083b = new PointF();
        }
        this.f10083b.set(f10, f11);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f10082a.size() + "closed=" + this.f10084c + CoreConstants.CURLY_RIGHT;
    }

    public ShapeData() {
        this.f10082a = new ArrayList();
    }
}
