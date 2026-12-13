package p095K4;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import java.util.ArrayList;
import java.util.List;
import p104L4.BaseKeyframeAnimation;
import p122N4.CubicCurveData;
import p140P4.RoundedCorners;
import p140P4.ShapeData;
import p149Q4.BaseLayer;

/* JADX INFO: renamed from: K4.q, reason: use source file name */
/* JADX INFO: compiled from: RoundedCornersContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class RoundedCornersContent implements ShapeModifierContent, BaseKeyframeAnimation.b {

    /* JADX INFO: renamed from: a */
    public final LottieDrawable f2752a;

    /* JADX INFO: renamed from: b */
    public final String f2753b;

    /* JADX INFO: renamed from: c */
    public final BaseKeyframeAnimation<Float, Float> f2754c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public ShapeData f2755d;

    public RoundedCornersContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, RoundedCorners roundedCorners) {
        this.f2752a = lottieDrawable;
        this.f2753b = roundedCorners.m5190c();
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m = roundedCorners.m5189b().mo4731m();
        this.f2754c = baseKeyframeAnimationMo4731m;
        baseLayer.m5458i(baseKeyframeAnimationMo4731m);
        baseKeyframeAnimationMo4731m.m3600a(this);
    }

    /* JADX INFO: renamed from: c */
    public static int m3357c(int i9, int i10) {
        int i11 = i9 / i10;
        return ((i9 ^ i10) >= 0 || i10 * i11 == i9) ? i11 : i11 - 1;
    }

    /* JADX INFO: renamed from: f */
    public static int m3358f(int i9, int i10) {
        return i9 - (m3357c(i9, i10) * i10);
    }

    @Override // p104L4.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo3324a() {
        this.f2752a.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009f  */
    @Override // p095K4.ShapeModifierContent
    /* JADX INFO: renamed from: d */
    public ShapeData mo3359d(ShapeData shapeData) {
        boolean z9;
        List<CubicCurveData> listM5191a = shapeData.m5191a();
        if (listM5191a.size() <= 2) {
            return shapeData;
        }
        float fFloatValue = this.f2754c.mo3607h().floatValue();
        if (fFloatValue == 0.0f) {
            return shapeData;
        }
        ShapeData shapeDataM3361i = m3361i(shapeData);
        shapeDataM3361i.m5196f(shapeData.m5192b().x, shapeData.m5192b().y);
        List<CubicCurveData> listM5191a2 = shapeDataM3361i.m5191a();
        boolean zM5194d = shapeData.m5194d();
        int i9 = 0;
        int i10 = 0;
        while (i9 < listM5191a.size()) {
            CubicCurveData cubicCurveData = listM5191a.get(i9);
            CubicCurveData cubicCurveData2 = listM5191a.get(m3358f(i9 - 1, listM5191a.size()));
            CubicCurveData cubicCurveData3 = listM5191a.get(m3358f(i9 - 2, listM5191a.size()));
            PointF pointFM4542c = (i9 != 0 || zM5194d) ? cubicCurveData2.m4542c() : shapeData.m5192b();
            PointF pointFM4541b = (i9 != 0 || zM5194d) ? cubicCurveData2.m4541b() : pointFM4542c;
            PointF pointFM4540a = cubicCurveData.m4540a();
            PointF pointFM4542c2 = cubicCurveData3.m4542c();
            PointF pointFM4542c3 = cubicCurveData.m4542c();
            if (!shapeData.m5194d() && i9 == 0) {
                z9 = i9 == listM5191a.size() + (-1);
            }
            if (pointFM4541b.equals(pointFM4542c) && pointFM4540a.equals(pointFM4542c) && !z9) {
                float f9 = pointFM4542c.x;
                float f10 = f9 - pointFM4542c2.x;
                float f11 = pointFM4542c.y;
                float f12 = f11 - pointFM4542c2.y;
                float f13 = pointFM4542c3.x - f9;
                float f14 = pointFM4542c3.y - f11;
                float fHypot = (float) Math.hypot(f10, f12);
                float fHypot2 = (float) Math.hypot(f13, f14);
                float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                float f15 = pointFM4542c.x;
                float f16 = ((pointFM4542c2.x - f15) * fMin) + f15;
                float f17 = pointFM4542c.y;
                float f18 = ((pointFM4542c2.y - f17) * fMin) + f17;
                float f19 = ((pointFM4542c3.x - f15) * fMin2) + f15;
                float f20 = ((pointFM4542c3.y - f17) * fMin2) + f17;
                float f21 = f16 - ((f16 - f15) * 0.5519f);
                float f22 = f18 - ((f18 - f17) * 0.5519f);
                float f23 = f19 - ((f19 - f15) * 0.5519f);
                float f24 = f20 - ((f20 - f17) * 0.5519f);
                CubicCurveData cubicCurveData4 = listM5191a2.get(m3358f(i10 - 1, listM5191a2.size()));
                CubicCurveData cubicCurveData5 = listM5191a2.get(i10);
                cubicCurveData4.m4544e(f16, f18);
                cubicCurveData4.m4545f(f16, f18);
                if (i9 == 0) {
                    shapeDataM3361i.m5196f(f16, f18);
                }
                cubicCurveData5.m4543d(f21, f22);
                CubicCurveData cubicCurveData6 = listM5191a2.get(i10 + 1);
                cubicCurveData5.m4544e(f23, f24);
                cubicCurveData5.m4545f(f19, f20);
                cubicCurveData6.m4543d(f19, f20);
                i10 += 2;
            } else {
                CubicCurveData cubicCurveData7 = listM5191a2.get(m3358f(i10 - 1, listM5191a2.size()));
                CubicCurveData cubicCurveData8 = listM5191a2.get(i10);
                cubicCurveData7.m4544e(cubicCurveData2.m4542c().x, cubicCurveData2.m4542c().y);
                cubicCurveData7.m4545f(cubicCurveData2.m4542c().x, cubicCurveData2.m4542c().y);
                cubicCurveData8.m4543d(cubicCurveData.m4542c().x, cubicCurveData.m4542c().y);
                i10++;
            }
            i9++;
            listM5191a = listM5191a;
        }
        return shapeDataM3361i;
    }

    /* JADX INFO: renamed from: g */
    public BaseKeyframeAnimation<Float, Float> m3360g() {
        return this.f2754c;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public final ShapeData m3361i(ShapeData shapeData) {
        List<CubicCurveData> listM5191a = shapeData.m5191a();
        boolean zM5194d = shapeData.m5194d();
        int size = listM5191a.size() - 1;
        int i9 = 0;
        while (size >= 0) {
            CubicCurveData cubicCurveData = listM5191a.get(size);
            CubicCurveData cubicCurveData2 = listM5191a.get(m3358f(size - 1, listM5191a.size()));
            PointF pointFM4542c = (size != 0 || zM5194d) ? cubicCurveData2.m4542c() : shapeData.m5192b();
            i9 = (((size != 0 || zM5194d) ? cubicCurveData2.m4541b() : pointFM4542c).equals(pointFM4542c) && cubicCurveData.m4540a().equals(pointFM4542c) && !(!shapeData.m5194d() && size == 0 && size == listM5191a.size() - 1)) ? i9 + 2 : i9 + 1;
            size--;
        }
        ShapeData shapeData2 = this.f2755d;
        if (shapeData2 == null || shapeData2.m5191a().size() != i9) {
            ArrayList arrayList = new ArrayList(i9);
            for (int i10 = 0; i10 < i9; i10++) {
                arrayList.add(new CubicCurveData());
            }
            this.f2755d = new ShapeData(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.f2755d.m5195e(zM5194d);
        return this.f2755d;
    }

    @Override // p095K4.Content
    /* JADX INFO: renamed from: b */
    public void mo3325b(List<Content> list, List<Content> list2) {
    }
}
