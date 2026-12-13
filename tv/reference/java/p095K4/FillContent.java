package p095K4;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.L2;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import java.util.ArrayList;
import java.util.List;
import p086J4.LPaint;
import p104L4.BaseKeyframeAnimation;
import p104L4.ColorKeyframeAnimation;
import p104L4.DropShadowKeyframeAnimation;
import p104L4.ValueCallbackKeyframeAnimation;
import p122N4.KeyPath;
import p140P4.ShapeFill;
import p149Q4.BaseLayer;
import p185U4.MiscUtils;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: K4.g, reason: use source file name */
/* JADX INFO: compiled from: FillContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class FillContent implements DrawingContent, BaseKeyframeAnimation.b, KeyPathElementContent {

    /* JADX INFO: renamed from: a */
    public final Path f2663a;

    /* JADX INFO: renamed from: b */
    public final Paint f2664b;

    /* JADX INFO: renamed from: c */
    public final BaseLayer f2665c;

    /* JADX INFO: renamed from: d */
    public final String f2666d;

    /* JADX INFO: renamed from: e */
    public final boolean f2667e;

    /* JADX INFO: renamed from: f */
    public final List<PathContent> f2668f;

    /* JADX INFO: renamed from: g */
    public final BaseKeyframeAnimation<Integer, Integer> f2669g;

    /* JADX INFO: renamed from: h */
    public final BaseKeyframeAnimation<Integer, Integer> f2670h;

    /* JADX INFO: renamed from: i */
    @Nullable
    public BaseKeyframeAnimation<ColorFilter, ColorFilter> f2671i;

    /* JADX INFO: renamed from: j */
    public final LottieDrawable f2672j;

    /* JADX INFO: renamed from: k */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f2673k;

    /* JADX INFO: renamed from: l */
    public float f2674l;

    /* JADX INFO: renamed from: m */
    @Nullable
    public DropShadowKeyframeAnimation f2675m;

    public FillContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeFill shapeFill) {
        Path path = new Path();
        this.f2663a = path;
        this.f2664b = new LPaint(1);
        this.f2668f = new ArrayList();
        this.f2665c = baseLayer;
        this.f2666d = shapeFill.m5199d();
        this.f2667e = shapeFill.m5201f();
        this.f2672j = lottieDrawable;
        if (baseLayer.mo5470v() != null) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m = baseLayer.mo5470v().m5130a().mo4731m();
            this.f2673k = baseKeyframeAnimationMo4731m;
            baseKeyframeAnimationMo4731m.m3600a(this);
            baseLayer.m5458i(this.f2673k);
        }
        if (baseLayer.mo5472x() != null) {
            this.f2675m = new DropShadowKeyframeAnimation(this, baseLayer, baseLayer.mo5472x());
        }
        if (shapeFill.m5197b() == null || shapeFill.m5200e() == null) {
            this.f2669g = null;
            this.f2670h = null;
            return;
        }
        path.setFillType(shapeFill.m5198c());
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationMo4731m2 = shapeFill.m5197b().mo4731m();
        this.f2669g = baseKeyframeAnimationMo4731m2;
        baseKeyframeAnimationMo4731m2.m3600a(this);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m2);
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationMo4731m3 = shapeFill.m5200e().mo4731m();
        this.f2670h = baseKeyframeAnimationMo4731m3;
        baseKeyframeAnimationMo4731m3.m3600a(this);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m3);
    }

    @Override // p104L4.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo3324a() {
        this.f2672j.invalidateSelf();
    }

    @Override // p095K4.Content
    /* JADX INFO: renamed from: b */
    public void mo3325b(List<Content> list, List<Content> list2) {
        for (int i9 = 0; i9 < list2.size(); i9++) {
            Content content = list2.get(i9);
            if (content instanceof PathContent) {
                this.f2668f.add((PathContent) content);
            }
        }
    }

    @Override // p122N4.KeyPathElement
    /* JADX INFO: renamed from: c */
    public void mo3326c(KeyPath keyPath, int i9, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.m6569k(keyPath, i9, list, keyPath2, this);
    }

    @Override // p095K4.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo3327e(RectF rectF, Matrix matrix, boolean z9) {
        this.f2663a.reset();
        for (int i9 = 0; i9 < this.f2668f.size(); i9++) {
            this.f2663a.addPath(this.f2668f.get(i9).getPath(), matrix);
        }
        this.f2663a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p122N4.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo3329g(T t9, @Nullable LottieValueCallback<T> lottieValueCallback) {
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation2;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation3;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation4;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation5;
        if (t9 == LottieProperty.f11327a) {
            this.f2669g.m3613n(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11330d) {
            this.f2670h.m3613n(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11322K) {
            BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f2671i;
            if (baseKeyframeAnimation != null) {
                this.f2665c.m5450G(baseKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.f2671i = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f2671i = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.m3600a(this);
            this.f2665c.m5458i(this.f2671i);
            return;
        }
        if (t9 == LottieProperty.f11336j) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.f2673k;
            if (baseKeyframeAnimation2 != null) {
                baseKeyframeAnimation2.m3613n(lottieValueCallback);
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f2673k = valueCallbackKeyframeAnimation2;
            valueCallbackKeyframeAnimation2.m3600a(this);
            this.f2665c.m5458i(this.f2673k);
            return;
        }
        if (t9 == LottieProperty.f11331e && (dropShadowKeyframeAnimation5 = this.f2675m) != null) {
            dropShadowKeyframeAnimation5.m3624c(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11318G && (dropShadowKeyframeAnimation4 = this.f2675m) != null) {
            dropShadowKeyframeAnimation4.m3627f(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11319H && (dropShadowKeyframeAnimation3 = this.f2675m) != null) {
            dropShadowKeyframeAnimation3.m3625d(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11320I && (dropShadowKeyframeAnimation2 = this.f2675m) != null) {
            dropShadowKeyframeAnimation2.m3626e(lottieValueCallback);
        } else {
            if (t9 != LottieProperty.f11321J || (dropShadowKeyframeAnimation = this.f2675m) == null) {
                return;
            }
            dropShadowKeyframeAnimation.m3628g(lottieValueCallback);
        }
    }

    @Override // p095K4.Content
    public String getName() {
        return this.f2666d;
    }

    @Override // p095K4.DrawingContent
    /* JADX INFO: renamed from: h */
    public void mo3330h(Canvas canvas, Matrix matrix, int i9) {
        if (this.f2667e) {
            return;
        }
        L2.m12636a("FillContent#draw");
        this.f2664b.setColor((MiscUtils.m6561c((int) ((((i9 / 255.0f) * this.f2670h.mo3607h().intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (((ColorKeyframeAnimation) this.f2669g).m3620p() & ViewCompat.MEASURED_SIZE_MASK));
        BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f2671i;
        if (baseKeyframeAnimation != null) {
            this.f2664b.setColorFilter(baseKeyframeAnimation.mo3607h());
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.f2673k;
        if (baseKeyframeAnimation2 != null) {
            float fFloatValue = baseKeyframeAnimation2.mo3607h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f2664b.setMaskFilter(null);
            } else if (fFloatValue != this.f2674l) {
                this.f2664b.setMaskFilter(this.f2665c.m5471w(fFloatValue));
            }
            this.f2674l = fFloatValue;
        }
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation = this.f2675m;
        if (dropShadowKeyframeAnimation != null) {
            dropShadowKeyframeAnimation.m3623b(this.f2664b);
        }
        this.f2663a.reset();
        for (int i10 = 0; i10 < this.f2668f.size(); i10++) {
            this.f2663a.addPath(this.f2668f.get(i10).getPath(), matrix);
        }
        canvas.drawPath(this.f2663a, this.f2664b);
        L2.m12637b("FillContent#draw");
    }
}
