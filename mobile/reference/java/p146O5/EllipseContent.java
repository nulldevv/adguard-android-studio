package p146O5;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import java.util.List;
import p156P5.BaseKeyframeAnimation;
import p176R5.KeyPath;
import p196T5.CircleShape;
import p196T5.ShapeTrimPath;
import p206U5.BaseLayer;
import p246Y5.MiscUtils;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: O5.f, reason: use source file name */
/* JADX INFO: compiled from: EllipseContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class EllipseContent implements PathContent, BaseKeyframeAnimation.b, KeyPathElementContent {

    /* JADX INFO: renamed from: b */
    public final String f7830b;

    /* JADX INFO: renamed from: c */
    public final LottieDrawable f7831c;

    /* JADX INFO: renamed from: d */
    public final BaseKeyframeAnimation<?, PointF> f7832d;

    /* JADX INFO: renamed from: e */
    public final BaseKeyframeAnimation<?, PointF> f7833e;

    /* JADX INFO: renamed from: f */
    public final CircleShape f7834f;

    /* JADX INFO: renamed from: h */
    public boolean f7836h;

    /* JADX INFO: renamed from: a */
    public final Path f7829a = new Path();

    /* JADX INFO: renamed from: g */
    public final CompoundTrimPathContent f7835g = new CompoundTrimPathContent();

    public EllipseContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, CircleShape circleShape) {
        this.f7830b = circleShape.m11534b();
        this.f7831c = lottieDrawable;
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationMo10827m = circleShape.m11536d().mo10827m();
        this.f7832d = baseKeyframeAnimationMo10827m;
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationMo10827m2 = circleShape.m11535c().mo10827m();
        this.f7833e = baseKeyframeAnimationMo10827m2;
        this.f7834f = circleShape;
        baseLayer.m11806i(baseKeyframeAnimationMo10827m);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m2);
        baseKeyframeAnimationMo10827m.m9613a(this);
        baseKeyframeAnimationMo10827m2.m9613a(this);
    }

    @Override // p156P5.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo9237a() {
        m9254f();
    }

    @Override // p146O5.Content
    /* JADX INFO: renamed from: b */
    public void mo9238b(List<Content> list, List<Content> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            Content content = list.get(i10);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.m9280j() == ShapeTrimPath.a.SIMULTANEOUSLY) {
                    this.f7835g.m9247a(trimPathContent);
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
    public final void m9254f() {
        this.f7836h = false;
        this.f7831c.invalidateSelf();
    }

    @Override // p176R5.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo9242g(T t10, @Nullable LottieValueCallback<T> lottieValueCallback) {
        if (t10 == LottieProperty.f25724k) {
            this.f7832d.m9626n(lottieValueCallback);
        } else if (t10 == LottieProperty.f25727n) {
            this.f7833e.m9626n(lottieValueCallback);
        }
    }

    @Override // p146O5.Content
    public String getName() {
        return this.f7830b;
    }

    @Override // p146O5.PathContent
    public Path getPath() {
        if (this.f7836h) {
            return this.f7829a;
        }
        this.f7829a.reset();
        if (this.f7834f.m11537e()) {
            this.f7836h = true;
            return this.f7829a;
        }
        PointF pointFMo9620h = this.f7832d.mo9620h();
        float f10 = pointFMo9620h.x / 2.0f;
        float f11 = pointFMo9620h.y / 2.0f;
        float f12 = f10 * 0.55228f;
        float f13 = 0.55228f * f11;
        this.f7829a.reset();
        if (this.f7834f.m11538f()) {
            float f14 = -f11;
            this.f7829a.moveTo(0.0f, f14);
            float f15 = 0.0f - f12;
            float f16 = -f10;
            float f17 = 0.0f - f13;
            this.f7829a.cubicTo(f15, f14, f16, f17, f16, 0.0f);
            float f18 = f13 + 0.0f;
            this.f7829a.cubicTo(f16, f18, f15, f11, 0.0f, f11);
            float f19 = f12 + 0.0f;
            this.f7829a.cubicTo(f19, f11, f10, f18, f10, 0.0f);
            this.f7829a.cubicTo(f10, f17, f19, f14, 0.0f, f14);
        } else {
            float f20 = -f11;
            this.f7829a.moveTo(0.0f, f20);
            float f21 = f12 + 0.0f;
            float f22 = 0.0f - f13;
            this.f7829a.cubicTo(f21, f20, f10, f22, f10, 0.0f);
            float f23 = f13 + 0.0f;
            this.f7829a.cubicTo(f10, f23, f21, f11, 0.0f, f11);
            float f24 = 0.0f - f12;
            float f25 = -f10;
            this.f7829a.cubicTo(f24, f11, f25, f23, f25, 0.0f);
            this.f7829a.cubicTo(f25, f22, f24, f20, 0.0f, f20);
        }
        PointF pointFMo9620h2 = this.f7833e.mo9620h();
        this.f7829a.offset(pointFMo9620h2.x, pointFMo9620h2.y);
        this.f7829a.close();
        this.f7835g.m9248b(this.f7829a);
        this.f7836h = true;
        return this.f7829a;
    }
}
