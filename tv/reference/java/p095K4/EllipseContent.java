package p095K4;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import java.util.List;
import p104L4.BaseKeyframeAnimation;
import p122N4.KeyPath;
import p140P4.CircleShape;
import p140P4.ShapeTrimPath;
import p149Q4.BaseLayer;
import p185U4.MiscUtils;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: K4.f, reason: use source file name */
/* JADX INFO: compiled from: EllipseContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class EllipseContent implements PathContent, BaseKeyframeAnimation.b, KeyPathElementContent {

    /* JADX INFO: renamed from: b */
    public final String f2656b;

    /* JADX INFO: renamed from: c */
    public final LottieDrawable f2657c;

    /* JADX INFO: renamed from: d */
    public final BaseKeyframeAnimation<?, PointF> f2658d;

    /* JADX INFO: renamed from: e */
    public final BaseKeyframeAnimation<?, PointF> f2659e;

    /* JADX INFO: renamed from: f */
    public final CircleShape f2660f;

    /* JADX INFO: renamed from: h */
    public boolean f2662h;

    /* JADX INFO: renamed from: a */
    public final Path f2655a = new Path();

    /* JADX INFO: renamed from: g */
    public final CompoundTrimPathContent f2661g = new CompoundTrimPathContent();

    public EllipseContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, CircleShape circleShape) {
        this.f2656b = circleShape.m5131b();
        this.f2657c = lottieDrawable;
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationMo4731m = circleShape.m5133d().mo4731m();
        this.f2658d = baseKeyframeAnimationMo4731m;
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationMo4731m2 = circleShape.m5132c().mo4731m();
        this.f2659e = baseKeyframeAnimationMo4731m2;
        this.f2660f = circleShape;
        baseLayer.m5458i(baseKeyframeAnimationMo4731m);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m2);
        baseKeyframeAnimationMo4731m.m3600a(this);
        baseKeyframeAnimationMo4731m2.m3600a(this);
    }

    @Override // p104L4.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo3324a() {
        m3341f();
    }

    @Override // p095K4.Content
    /* JADX INFO: renamed from: b */
    public void mo3325b(List<Content> list, List<Content> list2) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            Content content = list.get(i9);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.m3367j() == ShapeTrimPath.a.SIMULTANEOUSLY) {
                    this.f2661g.m3334a(trimPathContent);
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
    public final void m3341f() {
        this.f2662h = false;
        this.f2657c.invalidateSelf();
    }

    @Override // p122N4.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo3329g(T t9, @Nullable LottieValueCallback<T> lottieValueCallback) {
        if (t9 == LottieProperty.f11337k) {
            this.f2658d.m3613n(lottieValueCallback);
        } else if (t9 == LottieProperty.f11340n) {
            this.f2659e.m3613n(lottieValueCallback);
        }
    }

    @Override // p095K4.Content
    public String getName() {
        return this.f2656b;
    }

    @Override // p095K4.PathContent
    public Path getPath() {
        if (this.f2662h) {
            return this.f2655a;
        }
        this.f2655a.reset();
        if (this.f2660f.m5134e()) {
            this.f2662h = true;
            return this.f2655a;
        }
        PointF pointFMo3607h = this.f2658d.mo3607h();
        float f9 = pointFMo3607h.x / 2.0f;
        float f10 = pointFMo3607h.y / 2.0f;
        float f11 = f9 * 0.55228f;
        float f12 = 0.55228f * f10;
        this.f2655a.reset();
        if (this.f2660f.m5135f()) {
            float f13 = -f10;
            this.f2655a.moveTo(0.0f, f13);
            float f14 = 0.0f - f11;
            float f15 = -f9;
            float f16 = 0.0f - f12;
            this.f2655a.cubicTo(f14, f13, f15, f16, f15, 0.0f);
            float f17 = f12 + 0.0f;
            this.f2655a.cubicTo(f15, f17, f14, f10, 0.0f, f10);
            float f18 = f11 + 0.0f;
            this.f2655a.cubicTo(f18, f10, f9, f17, f9, 0.0f);
            this.f2655a.cubicTo(f9, f16, f18, f13, 0.0f, f13);
        } else {
            float f19 = -f10;
            this.f2655a.moveTo(0.0f, f19);
            float f20 = f11 + 0.0f;
            float f21 = 0.0f - f12;
            this.f2655a.cubicTo(f20, f19, f9, f21, f9, 0.0f);
            float f22 = f12 + 0.0f;
            this.f2655a.cubicTo(f9, f22, f20, f10, 0.0f, f10);
            float f23 = 0.0f - f11;
            float f24 = -f9;
            this.f2655a.cubicTo(f23, f10, f24, f22, f24, 0.0f);
            this.f2655a.cubicTo(f24, f21, f23, f19, 0.0f, f19);
        }
        PointF pointFMo3607h2 = this.f2659e.mo3607h();
        this.f2655a.offset(pointFMo3607h2.x, pointFMo3607h2.y);
        this.f2655a.close();
        this.f2661g.m3335b(this.f2655a);
        this.f2662h = true;
        return this.f2655a;
    }
}
