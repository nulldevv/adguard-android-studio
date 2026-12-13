package p146O5;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import p156P5.BaseKeyframeAnimation;
import p156P5.ColorKeyframeAnimation;
import p156P5.ValueCallbackKeyframeAnimation;
import p196T5.ShapeStroke;
import p206U5.BaseLayer;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: O5.t, reason: use source file name */
/* JADX INFO: compiled from: StrokeContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class StrokeContent extends BaseStrokeContent {

    /* JADX INFO: renamed from: r */
    public final BaseLayer f7937r;

    /* JADX INFO: renamed from: s */
    public final String f7938s;

    /* JADX INFO: renamed from: t */
    public final boolean f7939t;

    /* JADX INFO: renamed from: u */
    public final BaseKeyframeAnimation<Integer, Integer> f7940u;

    /* JADX INFO: renamed from: v */
    @Nullable
    public BaseKeyframeAnimation<ColorFilter, ColorFilter> f7941v;

    public StrokeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeStroke shapeStroke) {
        super(lottieDrawable, baseLayer, shapeStroke.m11611b().toPaintCap(), shapeStroke.m11614e().toPaintJoin(), shapeStroke.m11616g(), shapeStroke.m11618i(), shapeStroke.m11619j(), shapeStroke.m11615f(), shapeStroke.m11613d());
        this.f7937r = baseLayer;
        this.f7938s = shapeStroke.m11617h();
        this.f7939t = shapeStroke.m11620k();
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationMo10827m = shapeStroke.m11612c().mo10827m();
        this.f7940u = baseKeyframeAnimationMo10827m;
        baseKeyframeAnimationMo10827m.m9613a(this);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m);
    }

    @Override // p146O5.BaseStrokeContent, p176R5.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo9242g(T t10, @Nullable LottieValueCallback<T> lottieValueCallback) {
        super.mo9242g(t10, lottieValueCallback);
        if (t10 == LottieProperty.f25715b) {
            this.f7940u.m9626n(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25709K) {
            BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f7941v;
            if (baseKeyframeAnimation != null) {
                this.f7937r.m11798G(baseKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.f7941v = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f7941v = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.m9613a(this);
            this.f7937r.m11806i(this.f7940u);
        }
    }

    @Override // p146O5.Content
    public String getName() {
        return this.f7938s;
    }

    @Override // p146O5.BaseStrokeContent, p146O5.DrawingContent
    /* JADX INFO: renamed from: h */
    public void mo9243h(Canvas canvas, Matrix matrix, int i10) {
        if (this.f7939t) {
            return;
        }
        this.f7806i.setColor(((ColorKeyframeAnimation) this.f7940u).m9633p());
        BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f7941v;
        if (baseKeyframeAnimation != null) {
            this.f7806i.setColorFilter(baseKeyframeAnimation.mo9620h());
        }
        super.mo9243h(canvas, matrix, i10);
    }
}
