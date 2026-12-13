package p146O5;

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
import p136N5.LPaint;
import p156P5.BaseKeyframeAnimation;
import p156P5.ColorKeyframeAnimation;
import p156P5.DropShadowKeyframeAnimation;
import p156P5.ValueCallbackKeyframeAnimation;
import p176R5.KeyPath;
import p196T5.ShapeFill;
import p206U5.BaseLayer;
import p246Y5.MiscUtils;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: O5.g, reason: use source file name */
/* JADX INFO: compiled from: FillContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class FillContent implements DrawingContent, BaseKeyframeAnimation.b, KeyPathElementContent {

    /* JADX INFO: renamed from: a */
    public final Path f7837a;

    /* JADX INFO: renamed from: b */
    public final Paint f7838b;

    /* JADX INFO: renamed from: c */
    public final BaseLayer f7839c;

    /* JADX INFO: renamed from: d */
    public final String f7840d;

    /* JADX INFO: renamed from: e */
    public final boolean f7841e;

    /* JADX INFO: renamed from: f */
    public final List<PathContent> f7842f;

    /* JADX INFO: renamed from: g */
    public final BaseKeyframeAnimation<Integer, Integer> f7843g;

    /* JADX INFO: renamed from: h */
    public final BaseKeyframeAnimation<Integer, Integer> f7844h;

    /* JADX INFO: renamed from: i */
    @Nullable
    public BaseKeyframeAnimation<ColorFilter, ColorFilter> f7845i;

    /* JADX INFO: renamed from: j */
    public final LottieDrawable f7846j;

    /* JADX INFO: renamed from: k */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f7847k;

    /* JADX INFO: renamed from: l */
    public float f7848l;

    /* JADX INFO: renamed from: m */
    @Nullable
    public DropShadowKeyframeAnimation f7849m;

    public FillContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeFill shapeFill) {
        Path path = new Path();
        this.f7837a = path;
        this.f7838b = new LPaint(1);
        this.f7842f = new ArrayList();
        this.f7839c = baseLayer;
        this.f7840d = shapeFill.m11602d();
        this.f7841e = shapeFill.m11604f();
        this.f7846j = lottieDrawable;
        if (baseLayer.mo11818v() != null) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m = baseLayer.mo11818v().m11533a().mo10827m();
            this.f7847k = baseKeyframeAnimationMo10827m;
            baseKeyframeAnimationMo10827m.m9613a(this);
            baseLayer.m11806i(this.f7847k);
        }
        if (baseLayer.mo11820x() != null) {
            this.f7849m = new DropShadowKeyframeAnimation(this, baseLayer, baseLayer.mo11820x());
        }
        if (shapeFill.m11600b() == null || shapeFill.m11603e() == null) {
            this.f7843g = null;
            this.f7844h = null;
            return;
        }
        path.setFillType(shapeFill.m11601c());
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationMo10827m2 = shapeFill.m11600b().mo10827m();
        this.f7843g = baseKeyframeAnimationMo10827m2;
        baseKeyframeAnimationMo10827m2.m9613a(this);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m2);
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationMo10827m3 = shapeFill.m11603e().mo10827m();
        this.f7844h = baseKeyframeAnimationMo10827m3;
        baseKeyframeAnimationMo10827m3.m9613a(this);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m3);
    }

    @Override // p156P5.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo9237a() {
        this.f7846j.invalidateSelf();
    }

    @Override // p146O5.Content
    /* JADX INFO: renamed from: b */
    public void mo9238b(List<Content> list, List<Content> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            Content content = list2.get(i10);
            if (content instanceof PathContent) {
                this.f7842f.add((PathContent) content);
            }
        }
    }

    @Override // p176R5.KeyPathElement
    /* JADX INFO: renamed from: c */
    public void mo9239c(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.m13860k(keyPath, i10, list, keyPath2, this);
    }

    @Override // p146O5.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo9240e(RectF rectF, Matrix matrix, boolean z9) {
        this.f7837a.reset();
        for (int i10 = 0; i10 < this.f7842f.size(); i10++) {
            this.f7837a.addPath(this.f7842f.get(i10).getPath(), matrix);
        }
        this.f7837a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p176R5.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo9242g(T t10, @Nullable LottieValueCallback<T> lottieValueCallback) {
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation2;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation3;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation4;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation5;
        if (t10 == LottieProperty.f25714a) {
            this.f7843g.m9626n(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25717d) {
            this.f7844h.m9626n(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25709K) {
            BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f7845i;
            if (baseKeyframeAnimation != null) {
                this.f7839c.m11798G(baseKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.f7845i = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f7845i = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.m9613a(this);
            this.f7839c.m11806i(this.f7845i);
            return;
        }
        if (t10 == LottieProperty.f25723j) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.f7847k;
            if (baseKeyframeAnimation2 != null) {
                baseKeyframeAnimation2.m9626n(lottieValueCallback);
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f7847k = valueCallbackKeyframeAnimation2;
            valueCallbackKeyframeAnimation2.m9613a(this);
            this.f7839c.m11806i(this.f7847k);
            return;
        }
        if (t10 == LottieProperty.f25718e && (dropShadowKeyframeAnimation5 = this.f7849m) != null) {
            dropShadowKeyframeAnimation5.m9637c(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25705G && (dropShadowKeyframeAnimation4 = this.f7849m) != null) {
            dropShadowKeyframeAnimation4.m9640f(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25706H && (dropShadowKeyframeAnimation3 = this.f7849m) != null) {
            dropShadowKeyframeAnimation3.m9638d(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25707I && (dropShadowKeyframeAnimation2 = this.f7849m) != null) {
            dropShadowKeyframeAnimation2.m9639e(lottieValueCallback);
        } else {
            if (t10 != LottieProperty.f25708J || (dropShadowKeyframeAnimation = this.f7849m) == null) {
                return;
            }
            dropShadowKeyframeAnimation.m9641g(lottieValueCallback);
        }
    }

    @Override // p146O5.Content
    public String getName() {
        return this.f7840d;
    }

    @Override // p146O5.DrawingContent
    /* JADX INFO: renamed from: h */
    public void mo9243h(Canvas canvas, Matrix matrix, int i10) {
        if (this.f7841e) {
            return;
        }
        L2.m24614a("FillContent#draw");
        this.f7838b.setColor((MiscUtils.m13852c((int) ((((i10 / 255.0f) * this.f7844h.mo9620h().intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (((ColorKeyframeAnimation) this.f7843g).m9633p() & ViewCompat.MEASURED_SIZE_MASK));
        BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f7845i;
        if (baseKeyframeAnimation != null) {
            this.f7838b.setColorFilter(baseKeyframeAnimation.mo9620h());
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.f7847k;
        if (baseKeyframeAnimation2 != null) {
            float fFloatValue = baseKeyframeAnimation2.mo9620h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f7838b.setMaskFilter(null);
            } else if (fFloatValue != this.f7848l) {
                this.f7838b.setMaskFilter(this.f7839c.m11819w(fFloatValue));
            }
            this.f7848l = fFloatValue;
        }
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation = this.f7849m;
        if (dropShadowKeyframeAnimation != null) {
            dropShadowKeyframeAnimation.m9636b(this.f7838b);
        }
        this.f7837a.reset();
        for (int i11 = 0; i11 < this.f7842f.size(); i11++) {
            this.f7837a.addPath(this.f7842f.get(i11).getPath(), matrix);
        }
        canvas.drawPath(this.f7837a, this.f7838b);
        L2.m24615b("FillContent#draw");
    }
}
