package p146O5;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import java.util.List;
import p156P5.BaseKeyframeAnimation;
import p176R5.KeyPath;
import p196T5.PolystarShape;
import p196T5.ShapeTrimPath;
import p206U5.BaseLayer;
import p246Y5.MiscUtils;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: O5.n, reason: use source file name */
/* JADX INFO: compiled from: PolystarContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class PolystarContent implements PathContent, BaseKeyframeAnimation.b, KeyPathElementContent {

    /* JADX INFO: renamed from: b */
    public final String f7890b;

    /* JADX INFO: renamed from: c */
    public final LottieDrawable f7891c;

    /* JADX INFO: renamed from: d */
    public final PolystarShape.a f7892d;

    /* JADX INFO: renamed from: e */
    public final boolean f7893e;

    /* JADX INFO: renamed from: f */
    public final boolean f7894f;

    /* JADX INFO: renamed from: g */
    public final BaseKeyframeAnimation<?, Float> f7895g;

    /* JADX INFO: renamed from: h */
    public final BaseKeyframeAnimation<?, PointF> f7896h;

    /* JADX INFO: renamed from: i */
    public final BaseKeyframeAnimation<?, Float> f7897i;

    /* JADX INFO: renamed from: j */
    @Nullable
    public final BaseKeyframeAnimation<?, Float> f7898j;

    /* JADX INFO: renamed from: k */
    public final BaseKeyframeAnimation<?, Float> f7899k;

    /* JADX INFO: renamed from: l */
    @Nullable
    public final BaseKeyframeAnimation<?, Float> f7900l;

    /* JADX INFO: renamed from: m */
    public final BaseKeyframeAnimation<?, Float> f7901m;

    /* JADX INFO: renamed from: o */
    public boolean f7903o;

    /* JADX INFO: renamed from: a */
    public final Path f7889a = new Path();

    /* JADX INFO: renamed from: n */
    public final CompoundTrimPathContent f7902n = new CompoundTrimPathContent();

    /* JADX INFO: renamed from: O5.n$a */
    /* JADX INFO: compiled from: PolystarContent.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7904a;

        static {
            int[] iArr = new int[PolystarShape.a.values().length];
            f7904a = iArr;
            try {
                iArr[PolystarShape.a.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7904a[PolystarShape.a.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public PolystarContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, PolystarShape polystarShape) {
        this.f7891c = lottieDrawable;
        this.f7890b = polystarShape.m11573d();
        PolystarShape.a aVarM11579j = polystarShape.m11579j();
        this.f7892d = aVarM11579j;
        this.f7893e = polystarShape.m11580k();
        this.f7894f = polystarShape.m11581l();
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m = polystarShape.m11576g().mo10827m();
        this.f7895g = baseKeyframeAnimationMo10827m;
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationMo10827m2 = polystarShape.m11577h().mo10827m();
        this.f7896h = baseKeyframeAnimationMo10827m2;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m3 = polystarShape.m11578i().mo10827m();
        this.f7897i = baseKeyframeAnimationMo10827m3;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m4 = polystarShape.m11574e().mo10827m();
        this.f7899k = baseKeyframeAnimationMo10827m4;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m5 = polystarShape.m11575f().mo10827m();
        this.f7901m = baseKeyframeAnimationMo10827m5;
        PolystarShape.a aVar = PolystarShape.a.STAR;
        if (aVarM11579j == aVar) {
            this.f7898j = polystarShape.m11571b().mo10827m();
            this.f7900l = polystarShape.m11572c().mo10827m();
        } else {
            this.f7898j = null;
            this.f7900l = null;
        }
        baseLayer.m11806i(baseKeyframeAnimationMo10827m);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m2);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m3);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m4);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m5);
        if (aVarM11579j == aVar) {
            baseLayer.m11806i(this.f7898j);
            baseLayer.m11806i(this.f7900l);
        }
        baseKeyframeAnimationMo10827m.m9613a(this);
        baseKeyframeAnimationMo10827m2.m9613a(this);
        baseKeyframeAnimationMo10827m3.m9613a(this);
        baseKeyframeAnimationMo10827m4.m9613a(this);
        baseKeyframeAnimationMo10827m5.m9613a(this);
        if (aVarM11579j == aVar) {
            this.f7898j.m9613a(this);
            this.f7900l.m9613a(this);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m9266j() {
        this.f7903o = false;
        this.f7891c.invalidateSelf();
    }

    @Override // p156P5.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo9237a() {
        m9266j();
    }

    @Override // p146O5.Content
    /* JADX INFO: renamed from: b */
    public void mo9238b(List<Content> list, List<Content> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            Content content = list.get(i10);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.m9280j() == ShapeTrimPath.a.SIMULTANEOUSLY) {
                    this.f7902n.m9247a(trimPathContent);
                    trimPathContent.m9276c(this);
                }
            }
        }
    }

    @Override // p176R5.KeyPathElement
    /* JADX INFO: renamed from: c */
    public void mo9239c(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.m13860k(keyPath, i10, list, keyPath2, this);
    }

    /* JADX INFO: renamed from: f */
    public final void m9267f() {
        int iFloor = (int) Math.floor(this.f7895g.mo9620h().floatValue());
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation = this.f7897i;
        double radians = Math.toRadians((baseKeyframeAnimation == null ? 0.0d : baseKeyframeAnimation.mo9620h().floatValue()) - 90.0d);
        double d10 = iFloor;
        float fFloatValue = this.f7901m.mo9620h().floatValue() / 100.0f;
        float fFloatValue2 = this.f7899k.mo9620h().floatValue();
        double d11 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d11);
        float fSin = (float) (Math.sin(radians) * d11);
        this.f7889a.moveTo(fCos, fSin);
        double d12 = (float) (6.283185307179586d / d10);
        double d13 = radians + d12;
        double dCeil = Math.ceil(d10);
        int i10 = 0;
        while (i10 < dCeil) {
            float fCos2 = (float) (Math.cos(d13) * d11);
            double d14 = dCeil;
            float fSin2 = (float) (d11 * Math.sin(d13));
            if (fFloatValue != 0.0f) {
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f10 = fFloatValue2 * fFloatValue * 0.25f;
                this.f7889a.cubicTo(fCos - (fCos3 * f10), fSin - (fSin3 * f10), fCos2 + (((float) Math.cos(dAtan3)) * f10), fSin2 + (f10 * ((float) Math.sin(dAtan3))), fCos2, fSin2);
            } else {
                this.f7889a.lineTo(fCos2, fSin2);
            }
            d13 += d12;
            i10++;
            fSin = fSin2;
            fCos = fCos2;
            dCeil = d14;
            d11 = d11;
            d12 = d12;
        }
        PointF pointFMo9620h = this.f7896h.mo9620h();
        this.f7889a.offset(pointFMo9620h.x, pointFMo9620h.y);
        this.f7889a.close();
    }

    @Override // p176R5.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo9242g(T t10, @Nullable LottieValueCallback<T> lottieValueCallback) {
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation;
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2;
        if (t10 == LottieProperty.f25736w) {
            this.f7895g.m9626n(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25737x) {
            this.f7897i.m9626n(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25727n) {
            this.f7896h.m9626n(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25738y && (baseKeyframeAnimation2 = this.f7898j) != null) {
            baseKeyframeAnimation2.m9626n(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25739z) {
            this.f7899k.m9626n(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25699A && (baseKeyframeAnimation = this.f7900l) != null) {
            baseKeyframeAnimation.m9626n(lottieValueCallback);
        } else if (t10 == LottieProperty.f25700B) {
            this.f7901m.m9626n(lottieValueCallback);
        }
    }

    @Override // p146O5.Content
    public String getName() {
        return this.f7890b;
    }

    @Override // p146O5.PathContent
    public Path getPath() {
        if (this.f7903o) {
            return this.f7889a;
        }
        this.f7889a.reset();
        if (this.f7893e) {
            this.f7903o = true;
            return this.f7889a;
        }
        int i10 = a.f7904a[this.f7892d.ordinal()];
        if (i10 == 1) {
            m9268i();
        } else if (i10 == 2) {
            m9267f();
        }
        this.f7889a.close();
        this.f7902n.m9248b(this.f7889a);
        this.f7903o = true;
        return this.f7889a;
    }

    /* JADX INFO: renamed from: i */
    public final void m9268i() {
        float f10;
        float f11;
        double d10;
        float fSin;
        float f12;
        float f13;
        float f14;
        float fFloatValue = this.f7895g.mo9620h().floatValue();
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation = this.f7897i;
        double radians = Math.toRadians((baseKeyframeAnimation == null ? 0.0d : baseKeyframeAnimation.mo9620h().floatValue()) - 90.0d);
        double d11 = fFloatValue;
        float f15 = (float) (6.283185307179586d / d11);
        if (this.f7894f) {
            f15 *= -1.0f;
        }
        float f16 = f15 / 2.0f;
        float f17 = fFloatValue - ((int) fFloatValue);
        if (f17 != 0.0f) {
            radians += (double) ((1.0f - f17) * f16);
        }
        float fFloatValue2 = this.f7899k.mo9620h().floatValue();
        float fFloatValue3 = this.f7898j.mo9620h().floatValue();
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2 = this.f7900l;
        float fFloatValue4 = baseKeyframeAnimation2 != null ? baseKeyframeAnimation2.mo9620h().floatValue() / 100.0f : 0.0f;
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation3 = this.f7901m;
        float fFloatValue5 = baseKeyframeAnimation3 != null ? baseKeyframeAnimation3.mo9620h().floatValue() / 100.0f : 0.0f;
        if (f17 != 0.0f) {
            f12 = ((fFloatValue2 - fFloatValue3) * f17) + fFloatValue3;
            double d12 = f12;
            float fCos = (float) (d12 * Math.cos(radians));
            fSin = (float) (d12 * Math.sin(radians));
            this.f7889a.moveTo(fCos, fSin);
            d10 = radians + ((double) ((f15 * f17) / 2.0f));
            f10 = fCos;
            f11 = f16;
        } else {
            double d13 = fFloatValue2;
            float fCos2 = (float) (Math.cos(radians) * d13);
            float fSin2 = (float) (d13 * Math.sin(radians));
            this.f7889a.moveTo(fCos2, fSin2);
            f10 = fCos2;
            f11 = f16;
            d10 = radians + ((double) f11);
            fSin = fSin2;
            f12 = 0.0f;
        }
        double dCeil = Math.ceil(d11) * 2.0d;
        int i10 = 0;
        float f18 = f11;
        float f19 = f10;
        boolean z9 = false;
        while (true) {
            double d14 = i10;
            if (d14 >= dCeil) {
                PointF pointFMo9620h = this.f7896h.mo9620h();
                this.f7889a.offset(pointFMo9620h.x, pointFMo9620h.y);
                this.f7889a.close();
                return;
            }
            float f20 = z9 ? fFloatValue2 : fFloatValue3;
            float f21 = (f12 == 0.0f || d14 != dCeil - 2.0d) ? f18 : (f15 * f17) / 2.0f;
            if (f12 == 0.0f || d14 != dCeil - 1.0d) {
                f12 = f20;
            }
            double d15 = f12;
            double d16 = dCeil;
            float fCos3 = (float) (d15 * Math.cos(d10));
            float fSin3 = (float) (d15 * Math.sin(d10));
            if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                this.f7889a.lineTo(fCos3, fSin3);
                f13 = fFloatValue4;
                f14 = fFloatValue5;
            } else {
                f13 = fFloatValue4;
                double dAtan2 = (float) (Math.atan2(fSin, f19) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin4 = (float) Math.sin(dAtan2);
                f14 = fFloatValue5;
                double dAtan3 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan3);
                float fSin5 = (float) Math.sin(dAtan3);
                float f22 = z9 ? f13 : f14;
                float f23 = z9 ? f14 : f13;
                float f24 = (z9 ? fFloatValue3 : fFloatValue2) * f22 * 0.47829f;
                float f25 = fCos4 * f24;
                float f26 = f24 * fSin4;
                float f27 = (z9 ? fFloatValue2 : fFloatValue3) * f23 * 0.47829f;
                float f28 = fCos5 * f27;
                float f29 = f27 * fSin5;
                if (f17 != 0.0f) {
                    if (i10 == 0) {
                        f25 *= f17;
                        f26 *= f17;
                    } else if (d14 == d16 - 1.0d) {
                        f28 *= f17;
                        f29 *= f17;
                    }
                }
                this.f7889a.cubicTo(f19 - f25, fSin - f26, fCos3 + f28, fSin3 + f29, fCos3, fSin3);
            }
            d10 += (double) f21;
            z9 = !z9;
            i10++;
            f19 = fCos3;
            fSin = fSin3;
            fFloatValue5 = f14;
            fFloatValue4 = f13;
            f12 = f12;
            f15 = f15;
            dCeil = d16;
        }
    }
}
