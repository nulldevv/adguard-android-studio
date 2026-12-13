package p095K4;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import java.util.List;
import p104L4.BaseKeyframeAnimation;
import p122N4.KeyPath;
import p140P4.PolystarShape;
import p140P4.ShapeTrimPath;
import p149Q4.BaseLayer;
import p185U4.MiscUtils;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: K4.n, reason: use source file name */
/* JADX INFO: compiled from: PolystarContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class PolystarContent implements PathContent, BaseKeyframeAnimation.b, KeyPathElementContent {

    /* JADX INFO: renamed from: b */
    public final String f2716b;

    /* JADX INFO: renamed from: c */
    public final LottieDrawable f2717c;

    /* JADX INFO: renamed from: d */
    public final PolystarShape.a f2718d;

    /* JADX INFO: renamed from: e */
    public final boolean f2719e;

    /* JADX INFO: renamed from: f */
    public final boolean f2720f;

    /* JADX INFO: renamed from: g */
    public final BaseKeyframeAnimation<?, Float> f2721g;

    /* JADX INFO: renamed from: h */
    public final BaseKeyframeAnimation<?, PointF> f2722h;

    /* JADX INFO: renamed from: i */
    public final BaseKeyframeAnimation<?, Float> f2723i;

    /* JADX INFO: renamed from: j */
    @Nullable
    public final BaseKeyframeAnimation<?, Float> f2724j;

    /* JADX INFO: renamed from: k */
    public final BaseKeyframeAnimation<?, Float> f2725k;

    /* JADX INFO: renamed from: l */
    @Nullable
    public final BaseKeyframeAnimation<?, Float> f2726l;

    /* JADX INFO: renamed from: m */
    public final BaseKeyframeAnimation<?, Float> f2727m;

    /* JADX INFO: renamed from: o */
    public boolean f2729o;

    /* JADX INFO: renamed from: a */
    public final Path f2715a = new Path();

    /* JADX INFO: renamed from: n */
    public final CompoundTrimPathContent f2728n = new CompoundTrimPathContent();

    /* JADX INFO: renamed from: K4.n$a */
    /* JADX INFO: compiled from: PolystarContent.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2730a;

        static {
            int[] iArr = new int[PolystarShape.a.values().length];
            f2730a = iArr;
            try {
                iArr[PolystarShape.a.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2730a[PolystarShape.a.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public PolystarContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, PolystarShape polystarShape) {
        this.f2717c = lottieDrawable;
        this.f2716b = polystarShape.m5170d();
        PolystarShape.a aVarM5176j = polystarShape.m5176j();
        this.f2718d = aVarM5176j;
        this.f2719e = polystarShape.m5177k();
        this.f2720f = polystarShape.m5178l();
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m = polystarShape.m5173g().mo4731m();
        this.f2721g = baseKeyframeAnimationMo4731m;
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationMo4731m2 = polystarShape.m5174h().mo4731m();
        this.f2722h = baseKeyframeAnimationMo4731m2;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m3 = polystarShape.m5175i().mo4731m();
        this.f2723i = baseKeyframeAnimationMo4731m3;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m4 = polystarShape.m5171e().mo4731m();
        this.f2725k = baseKeyframeAnimationMo4731m4;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m5 = polystarShape.m5172f().mo4731m();
        this.f2727m = baseKeyframeAnimationMo4731m5;
        PolystarShape.a aVar = PolystarShape.a.STAR;
        if (aVarM5176j == aVar) {
            this.f2724j = polystarShape.m5168b().mo4731m();
            this.f2726l = polystarShape.m5169c().mo4731m();
        } else {
            this.f2724j = null;
            this.f2726l = null;
        }
        baseLayer.m5458i(baseKeyframeAnimationMo4731m);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m2);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m3);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m4);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m5);
        if (aVarM5176j == aVar) {
            baseLayer.m5458i(this.f2724j);
            baseLayer.m5458i(this.f2726l);
        }
        baseKeyframeAnimationMo4731m.m3600a(this);
        baseKeyframeAnimationMo4731m2.m3600a(this);
        baseKeyframeAnimationMo4731m3.m3600a(this);
        baseKeyframeAnimationMo4731m4.m3600a(this);
        baseKeyframeAnimationMo4731m5.m3600a(this);
        if (aVarM5176j == aVar) {
            this.f2724j.m3600a(this);
            this.f2726l.m3600a(this);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m3353j() {
        this.f2729o = false;
        this.f2717c.invalidateSelf();
    }

    @Override // p104L4.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo3324a() {
        m3353j();
    }

    @Override // p095K4.Content
    /* JADX INFO: renamed from: b */
    public void mo3325b(List<Content> list, List<Content> list2) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            Content content = list.get(i9);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.m3367j() == ShapeTrimPath.a.SIMULTANEOUSLY) {
                    this.f2728n.m3334a(trimPathContent);
                    trimPathContent.m3363c(this);
                }
            }
        }
    }

    @Override // p122N4.KeyPathElement
    /* JADX INFO: renamed from: c */
    public void mo3326c(KeyPath keyPath, int i9, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.m6569k(keyPath, i9, list, keyPath2, this);
    }

    /* JADX INFO: renamed from: f */
    public final void m3354f() {
        int iFloor = (int) Math.floor(this.f2721g.mo3607h().floatValue());
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation = this.f2723i;
        double radians = Math.toRadians((baseKeyframeAnimation == null ? 0.0d : baseKeyframeAnimation.mo3607h().floatValue()) - 90.0d);
        double d9 = iFloor;
        float fFloatValue = this.f2727m.mo3607h().floatValue() / 100.0f;
        float fFloatValue2 = this.f2725k.mo3607h().floatValue();
        double d10 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d10);
        float fSin = (float) (Math.sin(radians) * d10);
        this.f2715a.moveTo(fCos, fSin);
        double d11 = (float) (6.283185307179586d / d9);
        double d12 = radians + d11;
        double dCeil = Math.ceil(d9);
        int i9 = 0;
        while (i9 < dCeil) {
            float fCos2 = (float) (Math.cos(d12) * d10);
            double d13 = dCeil;
            float fSin2 = (float) (d10 * Math.sin(d12));
            if (fFloatValue != 0.0f) {
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f9 = fFloatValue2 * fFloatValue * 0.25f;
                this.f2715a.cubicTo(fCos - (fCos3 * f9), fSin - (fSin3 * f9), fCos2 + (((float) Math.cos(dAtan3)) * f9), fSin2 + (f9 * ((float) Math.sin(dAtan3))), fCos2, fSin2);
            } else {
                this.f2715a.lineTo(fCos2, fSin2);
            }
            d12 += d11;
            i9++;
            fSin = fSin2;
            fCos = fCos2;
            dCeil = d13;
            d10 = d10;
            d11 = d11;
        }
        PointF pointFMo3607h = this.f2722h.mo3607h();
        this.f2715a.offset(pointFMo3607h.x, pointFMo3607h.y);
        this.f2715a.close();
    }

    @Override // p122N4.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo3329g(T t9, @Nullable LottieValueCallback<T> lottieValueCallback) {
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation;
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2;
        if (t9 == LottieProperty.f11349w) {
            this.f2721g.m3613n(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11350x) {
            this.f2723i.m3613n(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11340n) {
            this.f2722h.m3613n(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11351y && (baseKeyframeAnimation2 = this.f2724j) != null) {
            baseKeyframeAnimation2.m3613n(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11352z) {
            this.f2725k.m3613n(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11312A && (baseKeyframeAnimation = this.f2726l) != null) {
            baseKeyframeAnimation.m3613n(lottieValueCallback);
        } else if (t9 == LottieProperty.f11313B) {
            this.f2727m.m3613n(lottieValueCallback);
        }
    }

    @Override // p095K4.Content
    public String getName() {
        return this.f2716b;
    }

    @Override // p095K4.PathContent
    public Path getPath() {
        if (this.f2729o) {
            return this.f2715a;
        }
        this.f2715a.reset();
        if (this.f2719e) {
            this.f2729o = true;
            return this.f2715a;
        }
        int i9 = a.f2730a[this.f2718d.ordinal()];
        if (i9 == 1) {
            m3355i();
        } else if (i9 == 2) {
            m3354f();
        }
        this.f2715a.close();
        this.f2728n.m3335b(this.f2715a);
        this.f2729o = true;
        return this.f2715a;
    }

    /* JADX INFO: renamed from: i */
    public final void m3355i() {
        float f9;
        float f10;
        double d9;
        float fSin;
        float f11;
        float f12;
        float f13;
        float fFloatValue = this.f2721g.mo3607h().floatValue();
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation = this.f2723i;
        double radians = Math.toRadians((baseKeyframeAnimation == null ? 0.0d : baseKeyframeAnimation.mo3607h().floatValue()) - 90.0d);
        double d10 = fFloatValue;
        float f14 = (float) (6.283185307179586d / d10);
        if (this.f2720f) {
            f14 *= -1.0f;
        }
        float f15 = f14 / 2.0f;
        float f16 = fFloatValue - ((int) fFloatValue);
        if (f16 != 0.0f) {
            radians += (double) ((1.0f - f16) * f15);
        }
        float fFloatValue2 = this.f2725k.mo3607h().floatValue();
        float fFloatValue3 = this.f2724j.mo3607h().floatValue();
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2 = this.f2726l;
        float fFloatValue4 = baseKeyframeAnimation2 != null ? baseKeyframeAnimation2.mo3607h().floatValue() / 100.0f : 0.0f;
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation3 = this.f2727m;
        float fFloatValue5 = baseKeyframeAnimation3 != null ? baseKeyframeAnimation3.mo3607h().floatValue() / 100.0f : 0.0f;
        if (f16 != 0.0f) {
            f11 = ((fFloatValue2 - fFloatValue3) * f16) + fFloatValue3;
            double d11 = f11;
            float fCos = (float) (d11 * Math.cos(radians));
            fSin = (float) (d11 * Math.sin(radians));
            this.f2715a.moveTo(fCos, fSin);
            d9 = radians + ((double) ((f14 * f16) / 2.0f));
            f9 = fCos;
            f10 = f15;
        } else {
            double d12 = fFloatValue2;
            float fCos2 = (float) (Math.cos(radians) * d12);
            float fSin2 = (float) (d12 * Math.sin(radians));
            this.f2715a.moveTo(fCos2, fSin2);
            f9 = fCos2;
            f10 = f15;
            d9 = radians + ((double) f10);
            fSin = fSin2;
            f11 = 0.0f;
        }
        double dCeil = Math.ceil(d10) * 2.0d;
        int i9 = 0;
        float f17 = f10;
        float f18 = f9;
        boolean z9 = false;
        while (true) {
            double d13 = i9;
            if (d13 >= dCeil) {
                PointF pointFMo3607h = this.f2722h.mo3607h();
                this.f2715a.offset(pointFMo3607h.x, pointFMo3607h.y);
                this.f2715a.close();
                return;
            }
            float f19 = z9 ? fFloatValue2 : fFloatValue3;
            float f20 = (f11 == 0.0f || d13 != dCeil - 2.0d) ? f17 : (f14 * f16) / 2.0f;
            if (f11 == 0.0f || d13 != dCeil - 1.0d) {
                f11 = f19;
            }
            double d14 = f11;
            double d15 = dCeil;
            float fCos3 = (float) (d14 * Math.cos(d9));
            float fSin3 = (float) (d14 * Math.sin(d9));
            if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                this.f2715a.lineTo(fCos3, fSin3);
                f12 = fFloatValue4;
                f13 = fFloatValue5;
            } else {
                f12 = fFloatValue4;
                double dAtan2 = (float) (Math.atan2(fSin, f18) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin4 = (float) Math.sin(dAtan2);
                f13 = fFloatValue5;
                double dAtan3 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan3);
                float fSin5 = (float) Math.sin(dAtan3);
                float f21 = z9 ? f12 : f13;
                float f22 = z9 ? f13 : f12;
                float f23 = (z9 ? fFloatValue3 : fFloatValue2) * f21 * 0.47829f;
                float f24 = fCos4 * f23;
                float f25 = f23 * fSin4;
                float f26 = (z9 ? fFloatValue2 : fFloatValue3) * f22 * 0.47829f;
                float f27 = fCos5 * f26;
                float f28 = f26 * fSin5;
                if (f16 != 0.0f) {
                    if (i9 == 0) {
                        f24 *= f16;
                        f25 *= f16;
                    } else if (d13 == d15 - 1.0d) {
                        f27 *= f16;
                        f28 *= f16;
                    }
                }
                this.f2715a.cubicTo(f18 - f24, fSin - f25, fCos3 + f27, fSin3 + f28, fCos3, fSin3);
            }
            d9 += (double) f20;
            z9 = !z9;
            i9++;
            f18 = fCos3;
            fSin = fSin3;
            fFloatValue5 = f13;
            fFloatValue4 = f12;
            f11 = f11;
            f14 = f14;
            dCeil = d15;
        }
    }
}
