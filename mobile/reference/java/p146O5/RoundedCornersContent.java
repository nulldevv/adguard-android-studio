package p146O5;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import java.util.ArrayList;
import java.util.List;
import p156P5.BaseKeyframeAnimation;
import p176R5.CubicCurveData;
import p196T5.RoundedCorners;
import p196T5.ShapeData;
import p206U5.BaseLayer;

/* JADX INFO: renamed from: O5.q, reason: use source file name */
/* JADX INFO: compiled from: RoundedCornersContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class RoundedCornersContent implements ShapeModifierContent, BaseKeyframeAnimation.b {

    /* JADX INFO: renamed from: a */
    public final LottieDrawable f7926a;

    /* JADX INFO: renamed from: b */
    public final String f7927b;

    /* JADX INFO: renamed from: c */
    public final BaseKeyframeAnimation<Float, Float> f7928c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public ShapeData f7929d;

    public RoundedCornersContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, RoundedCorners roundedCorners) {
        this.f7926a = lottieDrawable;
        this.f7927b = roundedCorners.m11593c();
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m = roundedCorners.m11592b().mo10827m();
        this.f7928c = baseKeyframeAnimationMo10827m;
        baseLayer.m11806i(baseKeyframeAnimationMo10827m);
        baseKeyframeAnimationMo10827m.m9613a(this);
    }

    /* JADX INFO: renamed from: c */
    public static int m9270c(int i10, int i11) {
        int i12 = i10 / i11;
        return ((i10 ^ i11) >= 0 || i11 * i12 == i10) ? i12 : i12 - 1;
    }

    /* JADX INFO: renamed from: f */
    public static int m9271f(int i10, int i11) {
        return i10 - (m9270c(i10, i11) * i11);
    }

    @Override // p156P5.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo9237a() {
        this.f7926a.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009f  */
    @Override // p146O5.ShapeModifierContent
    /* JADX INFO: renamed from: d */
    public ShapeData mo9272d(ShapeData shapeData) {
        boolean z9;
        List<CubicCurveData> listM11594a = shapeData.m11594a();
        if (listM11594a.size() <= 2) {
            return shapeData;
        }
        float fFloatValue = this.f7928c.mo9620h().floatValue();
        if (fFloatValue == 0.0f) {
            return shapeData;
        }
        ShapeData shapeDataM9274i = m9274i(shapeData);
        shapeDataM9274i.m11599f(shapeData.m11595b().x, shapeData.m11595b().y);
        List<CubicCurveData> listM11594a2 = shapeDataM9274i.m11594a();
        boolean zM11597d = shapeData.m11597d();
        int i10 = 0;
        int i11 = 0;
        while (i10 < listM11594a.size()) {
            CubicCurveData cubicCurveData = listM11594a.get(i10);
            CubicCurveData cubicCurveData2 = listM11594a.get(m9271f(i10 - 1, listM11594a.size()));
            CubicCurveData cubicCurveData3 = listM11594a.get(m9271f(i10 - 2, listM11594a.size()));
            PointF pointFM10338c = (i10 != 0 || zM11597d) ? cubicCurveData2.m10338c() : shapeData.m11595b();
            PointF pointFM10337b = (i10 != 0 || zM11597d) ? cubicCurveData2.m10337b() : pointFM10338c;
            PointF pointFM10336a = cubicCurveData.m10336a();
            PointF pointFM10338c2 = cubicCurveData3.m10338c();
            PointF pointFM10338c3 = cubicCurveData.m10338c();
            if (!shapeData.m11597d() && i10 == 0) {
                z9 = i10 == listM11594a.size() + (-1);
            }
            if (pointFM10337b.equals(pointFM10338c) && pointFM10336a.equals(pointFM10338c) && !z9) {
                float f10 = pointFM10338c.x;
                float f11 = f10 - pointFM10338c2.x;
                float f12 = pointFM10338c.y;
                float f13 = f12 - pointFM10338c2.y;
                float f14 = pointFM10338c3.x - f10;
                float f15 = pointFM10338c3.y - f12;
                float fHypot = (float) Math.hypot(f11, f13);
                float fHypot2 = (float) Math.hypot(f14, f15);
                float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                float f16 = pointFM10338c.x;
                float f17 = ((pointFM10338c2.x - f16) * fMin) + f16;
                float f18 = pointFM10338c.y;
                float f19 = ((pointFM10338c2.y - f18) * fMin) + f18;
                float f20 = ((pointFM10338c3.x - f16) * fMin2) + f16;
                float f21 = ((pointFM10338c3.y - f18) * fMin2) + f18;
                float f22 = f17 - ((f17 - f16) * 0.5519f);
                float f23 = f19 - ((f19 - f18) * 0.5519f);
                float f24 = f20 - ((f20 - f16) * 0.5519f);
                float f25 = f21 - ((f21 - f18) * 0.5519f);
                CubicCurveData cubicCurveData4 = listM11594a2.get(m9271f(i11 - 1, listM11594a2.size()));
                CubicCurveData cubicCurveData5 = listM11594a2.get(i11);
                cubicCurveData4.m10340e(f17, f19);
                cubicCurveData4.m10341f(f17, f19);
                if (i10 == 0) {
                    shapeDataM9274i.m11599f(f17, f19);
                }
                cubicCurveData5.m10339d(f22, f23);
                CubicCurveData cubicCurveData6 = listM11594a2.get(i11 + 1);
                cubicCurveData5.m10340e(f24, f25);
                cubicCurveData5.m10341f(f20, f21);
                cubicCurveData6.m10339d(f20, f21);
                i11 += 2;
            } else {
                CubicCurveData cubicCurveData7 = listM11594a2.get(m9271f(i11 - 1, listM11594a2.size()));
                CubicCurveData cubicCurveData8 = listM11594a2.get(i11);
                cubicCurveData7.m10340e(cubicCurveData2.m10338c().x, cubicCurveData2.m10338c().y);
                cubicCurveData7.m10341f(cubicCurveData2.m10338c().x, cubicCurveData2.m10338c().y);
                cubicCurveData8.m10339d(cubicCurveData.m10338c().x, cubicCurveData.m10338c().y);
                i11++;
            }
            i10++;
            listM11594a = listM11594a;
        }
        return shapeDataM9274i;
    }

    /* JADX INFO: renamed from: g */
    public BaseKeyframeAnimation<Float, Float> m9273g() {
        return this.f7928c;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public final ShapeData m9274i(ShapeData shapeData) {
        List<CubicCurveData> listM11594a = shapeData.m11594a();
        boolean zM11597d = shapeData.m11597d();
        int size = listM11594a.size() - 1;
        int i10 = 0;
        while (size >= 0) {
            CubicCurveData cubicCurveData = listM11594a.get(size);
            CubicCurveData cubicCurveData2 = listM11594a.get(m9271f(size - 1, listM11594a.size()));
            PointF pointFM10338c = (size != 0 || zM11597d) ? cubicCurveData2.m10338c() : shapeData.m11595b();
            i10 = (((size != 0 || zM11597d) ? cubicCurveData2.m10337b() : pointFM10338c).equals(pointFM10338c) && cubicCurveData.m10336a().equals(pointFM10338c) && !(!shapeData.m11597d() && size == 0 && size == listM11594a.size() - 1)) ? i10 + 2 : i10 + 1;
            size--;
        }
        ShapeData shapeData2 = this.f7929d;
        if (shapeData2 == null || shapeData2.m11594a().size() != i10) {
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(new CubicCurveData());
            }
            this.f7929d = new ShapeData(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.f7929d.m11598e(zM11597d);
        return this.f7929d;
    }

    @Override // p146O5.Content
    /* JADX INFO: renamed from: b */
    public void mo9238b(List<Content> list, List<Content> list2) {
    }
}
