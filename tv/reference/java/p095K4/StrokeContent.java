package p095K4;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import p104L4.BaseKeyframeAnimation;
import p104L4.ColorKeyframeAnimation;
import p104L4.ValueCallbackKeyframeAnimation;
import p140P4.ShapeStroke;
import p149Q4.BaseLayer;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: K4.t, reason: use source file name */
/* JADX INFO: compiled from: StrokeContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class StrokeContent extends BaseStrokeContent {

    /* JADX INFO: renamed from: r */
    public final BaseLayer f2763r;

    /* JADX INFO: renamed from: s */
    public final String f2764s;

    /* JADX INFO: renamed from: t */
    public final boolean f2765t;

    /* JADX INFO: renamed from: u */
    public final BaseKeyframeAnimation<Integer, Integer> f2766u;

    /* JADX INFO: renamed from: v */
    @Nullable
    public BaseKeyframeAnimation<ColorFilter, ColorFilter> f2767v;

    public StrokeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeStroke shapeStroke) {
        super(lottieDrawable, baseLayer, shapeStroke.m5208b().toPaintCap(), shapeStroke.m5211e().toPaintJoin(), shapeStroke.m5213g(), shapeStroke.m5215i(), shapeStroke.m5216j(), shapeStroke.m5212f(), shapeStroke.m5210d());
        this.f2763r = baseLayer;
        this.f2764s = shapeStroke.m5214h();
        this.f2765t = shapeStroke.m5217k();
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationMo4731m = shapeStroke.m5209c().mo4731m();
        this.f2766u = baseKeyframeAnimationMo4731m;
        baseKeyframeAnimationMo4731m.m3600a(this);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m);
    }

    @Override // p095K4.BaseStrokeContent, p122N4.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo3329g(T t9, @Nullable LottieValueCallback<T> lottieValueCallback) {
        super.mo3329g(t9, lottieValueCallback);
        if (t9 == LottieProperty.f11328b) {
            this.f2766u.m3613n(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11322K) {
            BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f2767v;
            if (baseKeyframeAnimation != null) {
                this.f2763r.m5450G(baseKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.f2767v = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f2767v = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.m3600a(this);
            this.f2763r.m5458i(this.f2766u);
        }
    }

    @Override // p095K4.Content
    public String getName() {
        return this.f2764s;
    }

    @Override // p095K4.BaseStrokeContent, p095K4.DrawingContent
    /* JADX INFO: renamed from: h */
    public void mo3330h(Canvas canvas, Matrix matrix, int i9) {
        if (this.f2765t) {
            return;
        }
        this.f2632i.setColor(((ColorKeyframeAnimation) this.f2766u).m3620p());
        BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f2767v;
        if (baseKeyframeAnimation != null) {
            this.f2632i.setColorFilter(baseKeyframeAnimation.mo3607h());
        }
        super.mo3330h(canvas, matrix, i9);
    }
}
