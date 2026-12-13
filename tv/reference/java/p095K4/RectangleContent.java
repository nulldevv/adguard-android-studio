package p095K4;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import java.util.List;
import p104L4.BaseKeyframeAnimation;
import p104L4.FloatKeyframeAnimation;
import p122N4.KeyPath;
import p140P4.RectangleShape;
import p140P4.ShapeTrimPath;
import p149Q4.BaseLayer;
import p185U4.MiscUtils;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: K4.o, reason: use source file name */
/* JADX INFO: compiled from: RectangleContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class RectangleContent implements BaseKeyframeAnimation.b, KeyPathElementContent, PathContent {

    /* JADX INFO: renamed from: c */
    public final String f2733c;

    /* JADX INFO: renamed from: d */
    public final boolean f2734d;

    /* JADX INFO: renamed from: e */
    public final LottieDrawable f2735e;

    /* JADX INFO: renamed from: f */
    public final BaseKeyframeAnimation<?, PointF> f2736f;

    /* JADX INFO: renamed from: g */
    public final BaseKeyframeAnimation<?, PointF> f2737g;

    /* JADX INFO: renamed from: h */
    public final BaseKeyframeAnimation<?, Float> f2738h;

    /* JADX INFO: renamed from: k */
    public boolean f2741k;

    /* JADX INFO: renamed from: a */
    public final Path f2731a = new Path();

    /* JADX INFO: renamed from: b */
    public final RectF f2732b = new RectF();

    /* JADX INFO: renamed from: i */
    public final CompoundTrimPathContent f2739i = new CompoundTrimPathContent();

    /* JADX INFO: renamed from: j */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f2740j = null;

    public RectangleContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, RectangleShape rectangleShape) {
        this.f2733c = rectangleShape.m5180c();
        this.f2734d = rectangleShape.m5183f();
        this.f2735e = lottieDrawable;
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationMo4731m = rectangleShape.m5181d().mo4731m();
        this.f2736f = baseKeyframeAnimationMo4731m;
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationMo4731m2 = rectangleShape.m5182e().mo4731m();
        this.f2737g = baseKeyframeAnimationMo4731m2;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m3 = rectangleShape.m5179b().mo4731m();
        this.f2738h = baseKeyframeAnimationMo4731m3;
        baseLayer.m5458i(baseKeyframeAnimationMo4731m);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m2);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m3);
        baseKeyframeAnimationMo4731m.m3600a(this);
        baseKeyframeAnimationMo4731m2.m3600a(this);
        baseKeyframeAnimationMo4731m3.m3600a(this);
    }

    /* JADX INFO: renamed from: f */
    private void m3356f() {
        this.f2741k = false;
        this.f2735e.invalidateSelf();
    }

    @Override // p104L4.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo3324a() {
        m3356f();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[SYNTHETIC] */
    @Override // p095K4.Content
    /* JADX INFO: renamed from: b */
    public void mo3325b(List<Content> list, List<Content> list2) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            Content content = list.get(i9);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.m3367j() == ShapeTrimPath.a.SIMULTANEOUSLY) {
                    this.f2739i.m3334a(trimPathContent);
                    trimPathContent.m3363c(this);
                } else if (content instanceof RoundedCornersContent) {
                    this.f2740j = ((RoundedCornersContent) content).m3360g();
                }
            } else if (content instanceof RoundedCornersContent) {
                this.f2740j = ((RoundedCornersContent) content).m3360g();
            }
        }
    }

    @Override // p122N4.KeyPathElement
    /* JADX INFO: renamed from: c */
    public void mo3326c(KeyPath keyPath, int i9, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.m6569k(keyPath, i9, list, keyPath2, this);
    }

    @Override // p122N4.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo3329g(T t9, @Nullable LottieValueCallback<T> lottieValueCallback) {
        if (t9 == LottieProperty.f11338l) {
            this.f2737g.m3613n(lottieValueCallback);
        } else if (t9 == LottieProperty.f11340n) {
            this.f2736f.m3613n(lottieValueCallback);
        } else if (t9 == LottieProperty.f11339m) {
            this.f2738h.m3613n(lottieValueCallback);
        }
    }

    @Override // p095K4.Content
    public String getName() {
        return this.f2733c;
    }

    @Override // p095K4.PathContent
    public Path getPath() {
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation;
        if (this.f2741k) {
            return this.f2731a;
        }
        this.f2731a.reset();
        if (this.f2734d) {
            this.f2741k = true;
            return this.f2731a;
        }
        PointF pointFMo3607h = this.f2737g.mo3607h();
        float f9 = pointFMo3607h.x / 2.0f;
        float f10 = pointFMo3607h.y / 2.0f;
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2 = this.f2738h;
        float fM3631p = baseKeyframeAnimation2 == null ? 0.0f : ((FloatKeyframeAnimation) baseKeyframeAnimation2).m3631p();
        if (fM3631p == 0.0f && (baseKeyframeAnimation = this.f2740j) != null) {
            fM3631p = Math.min(baseKeyframeAnimation.mo3607h().floatValue(), Math.min(f9, f10));
        }
        float fMin = Math.min(f9, f10);
        if (fM3631p > fMin) {
            fM3631p = fMin;
        }
        PointF pointFMo3607h2 = this.f2736f.mo3607h();
        this.f2731a.moveTo(pointFMo3607h2.x + f9, (pointFMo3607h2.y - f10) + fM3631p);
        this.f2731a.lineTo(pointFMo3607h2.x + f9, (pointFMo3607h2.y + f10) - fM3631p);
        if (fM3631p > 0.0f) {
            RectF rectF = this.f2732b;
            float f11 = pointFMo3607h2.x;
            float f12 = fM3631p * 2.0f;
            float f13 = pointFMo3607h2.y;
            rectF.set((f11 + f9) - f12, (f13 + f10) - f12, f11 + f9, f13 + f10);
            this.f2731a.arcTo(this.f2732b, 0.0f, 90.0f, false);
        }
        this.f2731a.lineTo((pointFMo3607h2.x - f9) + fM3631p, pointFMo3607h2.y + f10);
        if (fM3631p > 0.0f) {
            RectF rectF2 = this.f2732b;
            float f14 = pointFMo3607h2.x;
            float f15 = pointFMo3607h2.y;
            float f16 = fM3631p * 2.0f;
            rectF2.set(f14 - f9, (f15 + f10) - f16, (f14 - f9) + f16, f15 + f10);
            this.f2731a.arcTo(this.f2732b, 90.0f, 90.0f, false);
        }
        this.f2731a.lineTo(pointFMo3607h2.x - f9, (pointFMo3607h2.y - f10) + fM3631p);
        if (fM3631p > 0.0f) {
            RectF rectF3 = this.f2732b;
            float f17 = pointFMo3607h2.x;
            float f18 = pointFMo3607h2.y;
            float f19 = fM3631p * 2.0f;
            rectF3.set(f17 - f9, f18 - f10, (f17 - f9) + f19, (f18 - f10) + f19);
            this.f2731a.arcTo(this.f2732b, 180.0f, 90.0f, false);
        }
        this.f2731a.lineTo((pointFMo3607h2.x + f9) - fM3631p, pointFMo3607h2.y - f10);
        if (fM3631p > 0.0f) {
            RectF rectF4 = this.f2732b;
            float f20 = pointFMo3607h2.x;
            float f21 = fM3631p * 2.0f;
            float f22 = pointFMo3607h2.y;
            rectF4.set((f20 + f9) - f21, f22 - f10, f20 + f9, (f22 - f10) + f21);
            this.f2731a.arcTo(this.f2732b, 270.0f, 90.0f, false);
        }
        this.f2731a.close();
        this.f2739i.m3335b(this.f2731a);
        this.f2741k = true;
        return this.f2731a;
    }
}
