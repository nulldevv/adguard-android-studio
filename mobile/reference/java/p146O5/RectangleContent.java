package p146O5;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import java.util.List;
import p156P5.BaseKeyframeAnimation;
import p156P5.FloatKeyframeAnimation;
import p176R5.KeyPath;
import p196T5.RectangleShape;
import p196T5.ShapeTrimPath;
import p206U5.BaseLayer;
import p246Y5.MiscUtils;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: O5.o, reason: use source file name */
/* JADX INFO: compiled from: RectangleContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class RectangleContent implements BaseKeyframeAnimation.b, KeyPathElementContent, PathContent {

    /* JADX INFO: renamed from: c */
    public final String f7907c;

    /* JADX INFO: renamed from: d */
    public final boolean f7908d;

    /* JADX INFO: renamed from: e */
    public final LottieDrawable f7909e;

    /* JADX INFO: renamed from: f */
    public final BaseKeyframeAnimation<?, PointF> f7910f;

    /* JADX INFO: renamed from: g */
    public final BaseKeyframeAnimation<?, PointF> f7911g;

    /* JADX INFO: renamed from: h */
    public final BaseKeyframeAnimation<?, Float> f7912h;

    /* JADX INFO: renamed from: k */
    public boolean f7915k;

    /* JADX INFO: renamed from: a */
    public final Path f7905a = new Path();

    /* JADX INFO: renamed from: b */
    public final RectF f7906b = new RectF();

    /* JADX INFO: renamed from: i */
    public final CompoundTrimPathContent f7913i = new CompoundTrimPathContent();

    /* JADX INFO: renamed from: j */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f7914j = null;

    public RectangleContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, RectangleShape rectangleShape) {
        this.f7907c = rectangleShape.m11583c();
        this.f7908d = rectangleShape.m11586f();
        this.f7909e = lottieDrawable;
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationMo10827m = rectangleShape.m11584d().mo10827m();
        this.f7910f = baseKeyframeAnimationMo10827m;
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationMo10827m2 = rectangleShape.m11585e().mo10827m();
        this.f7911g = baseKeyframeAnimationMo10827m2;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m3 = rectangleShape.m11582b().mo10827m();
        this.f7912h = baseKeyframeAnimationMo10827m3;
        baseLayer.m11806i(baseKeyframeAnimationMo10827m);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m2);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m3);
        baseKeyframeAnimationMo10827m.m9613a(this);
        baseKeyframeAnimationMo10827m2.m9613a(this);
        baseKeyframeAnimationMo10827m3.m9613a(this);
    }

    /* JADX INFO: renamed from: f */
    private void m9269f() {
        this.f7915k = false;
        this.f7909e.invalidateSelf();
    }

    @Override // p156P5.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo9237a() {
        m9269f();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[SYNTHETIC] */
    @Override // p146O5.Content
    /* JADX INFO: renamed from: b */
    public void mo9238b(List<Content> list, List<Content> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            Content content = list.get(i10);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.m9280j() == ShapeTrimPath.a.SIMULTANEOUSLY) {
                    this.f7913i.m9247a(trimPathContent);
                    trimPathContent.m9276c(this);
                } else if (content instanceof RoundedCornersContent) {
                    this.f7914j = ((RoundedCornersContent) content).m9273g();
                }
            } else if (content instanceof RoundedCornersContent) {
                this.f7914j = ((RoundedCornersContent) content).m9273g();
            }
        }
    }

    @Override // p176R5.KeyPathElement
    /* JADX INFO: renamed from: c */
    public void mo9239c(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.m13860k(keyPath, i10, list, keyPath2, this);
    }

    @Override // p176R5.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo9242g(T t10, @Nullable LottieValueCallback<T> lottieValueCallback) {
        if (t10 == LottieProperty.f25725l) {
            this.f7911g.m9626n(lottieValueCallback);
        } else if (t10 == LottieProperty.f25727n) {
            this.f7910f.m9626n(lottieValueCallback);
        } else if (t10 == LottieProperty.f25726m) {
            this.f7912h.m9626n(lottieValueCallback);
        }
    }

    @Override // p146O5.Content
    public String getName() {
        return this.f7907c;
    }

    @Override // p146O5.PathContent
    public Path getPath() {
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation;
        if (this.f7915k) {
            return this.f7905a;
        }
        this.f7905a.reset();
        if (this.f7908d) {
            this.f7915k = true;
            return this.f7905a;
        }
        PointF pointFMo9620h = this.f7911g.mo9620h();
        float f10 = pointFMo9620h.x / 2.0f;
        float f11 = pointFMo9620h.y / 2.0f;
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2 = this.f7912h;
        float fM9644p = baseKeyframeAnimation2 == null ? 0.0f : ((FloatKeyframeAnimation) baseKeyframeAnimation2).m9644p();
        if (fM9644p == 0.0f && (baseKeyframeAnimation = this.f7914j) != null) {
            fM9644p = Math.min(baseKeyframeAnimation.mo9620h().floatValue(), Math.min(f10, f11));
        }
        float fMin = Math.min(f10, f11);
        if (fM9644p > fMin) {
            fM9644p = fMin;
        }
        PointF pointFMo9620h2 = this.f7910f.mo9620h();
        this.f7905a.moveTo(pointFMo9620h2.x + f10, (pointFMo9620h2.y - f11) + fM9644p);
        this.f7905a.lineTo(pointFMo9620h2.x + f10, (pointFMo9620h2.y + f11) - fM9644p);
        if (fM9644p > 0.0f) {
            RectF rectF = this.f7906b;
            float f12 = pointFMo9620h2.x;
            float f13 = fM9644p * 2.0f;
            float f14 = pointFMo9620h2.y;
            rectF.set((f12 + f10) - f13, (f14 + f11) - f13, f12 + f10, f14 + f11);
            this.f7905a.arcTo(this.f7906b, 0.0f, 90.0f, false);
        }
        this.f7905a.lineTo((pointFMo9620h2.x - f10) + fM9644p, pointFMo9620h2.y + f11);
        if (fM9644p > 0.0f) {
            RectF rectF2 = this.f7906b;
            float f15 = pointFMo9620h2.x;
            float f16 = pointFMo9620h2.y;
            float f17 = fM9644p * 2.0f;
            rectF2.set(f15 - f10, (f16 + f11) - f17, (f15 - f10) + f17, f16 + f11);
            this.f7905a.arcTo(this.f7906b, 90.0f, 90.0f, false);
        }
        this.f7905a.lineTo(pointFMo9620h2.x - f10, (pointFMo9620h2.y - f11) + fM9644p);
        if (fM9644p > 0.0f) {
            RectF rectF3 = this.f7906b;
            float f18 = pointFMo9620h2.x;
            float f19 = pointFMo9620h2.y;
            float f20 = fM9644p * 2.0f;
            rectF3.set(f18 - f10, f19 - f11, (f18 - f10) + f20, (f19 - f11) + f20);
            this.f7905a.arcTo(this.f7906b, 180.0f, 90.0f, false);
        }
        this.f7905a.lineTo((pointFMo9620h2.x + f10) - fM9644p, pointFMo9620h2.y - f11);
        if (fM9644p > 0.0f) {
            RectF rectF4 = this.f7906b;
            float f21 = pointFMo9620h2.x;
            float f22 = fM9644p * 2.0f;
            float f23 = pointFMo9620h2.y;
            rectF4.set((f21 + f10) - f22, f23 - f11, f21 + f10, (f23 - f11) + f22);
            this.f7905a.arcTo(this.f7906b, 270.0f, 90.0f, false);
        }
        this.f7905a.close();
        this.f7913i.m9248b(this.f7905a);
        this.f7915k = true;
        return this.f7905a;
    }
}
