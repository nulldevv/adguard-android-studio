package p149Q4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.L2;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.google.android.material.color.utilities.Contrast;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p104L4.BaseKeyframeAnimation;
import p104L4.ValueCallbackKeyframeAnimation;
import p122N4.KeyPath;
import p131O4.AnimatableFloatValue;
import p185U4.Utils2;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: Q4.c, reason: use source file name */
/* JADX INFO: compiled from: CompositionLayer.java */
/* JADX INFO: loaded from: classes2.dex */
public class CompositionLayer extends BaseLayer {

    /* JADX INFO: renamed from: D */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f4782D;

    /* JADX INFO: renamed from: E */
    public final List<BaseLayer> f4783E;

    /* JADX INFO: renamed from: F */
    public final RectF f4784F;

    /* JADX INFO: renamed from: G */
    public final RectF f4785G;

    /* JADX INFO: renamed from: H */
    public final Paint f4786H;

    /* JADX INFO: renamed from: I */
    public boolean f4787I;

    /* JADX INFO: renamed from: Q4.c$a */
    /* JADX INFO: compiled from: CompositionLayer.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4788a;

        static {
            int[] iArr = new int[Layer2.b.values().length];
            f4788a = iArr;
            try {
                iArr[Layer2.b.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4788a[Layer2.b.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public CompositionLayer(LottieDrawable lottieDrawable, Layer2 layer2, List<Layer2> list, LottieComposition lottieComposition) {
        int i9;
        BaseLayer baseLayer;
        super(lottieDrawable, layer2);
        this.f4783E = new ArrayList();
        this.f4784F = new RectF();
        this.f4785G = new RectF();
        this.f4786H = new Paint();
        this.f4787I = true;
        AnimatableFloatValue animatableFloatValueM5497u = layer2.m5497u();
        if (animatableFloatValueM5497u != null) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m = animatableFloatValueM5497u.mo4731m();
            this.f4782D = baseKeyframeAnimationMo4731m;
            m5458i(baseKeyframeAnimationMo4731m);
            this.f4782D.m3600a(this);
        } else {
            this.f4782D = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(lottieComposition.m12650k().size());
        int size = list.size() - 1;
        BaseLayer baseLayer2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            Layer2 layer3 = list.get(size);
            BaseLayer baseLayerM5443u = BaseLayer.m5443u(this, layer3, lottieDrawable, lottieComposition);
            if (baseLayerM5443u != null) {
                longSparseArray.put(baseLayerM5443u.m5473y().m5480d(), baseLayerM5443u);
                if (baseLayer2 != null) {
                    baseLayer2.m5452I(baseLayerM5443u);
                    baseLayer2 = null;
                } else {
                    this.f4783E.add(0, baseLayerM5443u);
                    int i10 = a.f4788a[layer3.m5484h().ordinal()];
                    if (i10 == 1 || i10 == 2) {
                        baseLayer2 = baseLayerM5443u;
                    }
                }
            }
            size--;
        }
        for (i9 = 0; i9 < longSparseArray.size(); i9++) {
            BaseLayer baseLayer3 = (BaseLayer) longSparseArray.get(longSparseArray.keyAt(i9));
            if (baseLayer3 != null && (baseLayer = (BaseLayer) longSparseArray.get(baseLayer3.m5473y().m5486j())) != null) {
                baseLayer3.m5454K(baseLayer);
            }
        }
    }

    @Override // p149Q4.BaseLayer
    /* JADX INFO: renamed from: H */
    public void mo5451H(KeyPath keyPath, int i9, List<KeyPath> list, KeyPath keyPath2) {
        for (int i10 = 0; i10 < this.f4783E.size(); i10++) {
            this.f4783E.get(i10).mo3326c(keyPath, i9, list, keyPath2);
        }
    }

    @Override // p149Q4.BaseLayer
    /* JADX INFO: renamed from: J */
    public void mo5453J(boolean z9) {
        super.mo5453J(z9);
        Iterator<BaseLayer> it = this.f4783E.iterator();
        while (it.hasNext()) {
            it.next().mo5453J(z9);
        }
    }

    @Override // p149Q4.BaseLayer
    /* JADX INFO: renamed from: L */
    public void mo5455L(@FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN) float f9) {
        super.mo5455L(f9);
        if (this.f4782D != null) {
            f9 = ((this.f4782D.mo3607h().floatValue() * this.f4770q.m5478b().m12648i()) - this.f4770q.m5478b().m12655p()) / (this.f4769p.m12508G().m12644e() + 0.01f);
        }
        if (this.f4782D == null) {
            f9 -= this.f4770q.m5494r();
        }
        if (this.f4770q.m5498v() != 0.0f && !"__container".equals(this.f4770q.m5485i())) {
            f9 /= this.f4770q.m5498v();
        }
        for (int size = this.f4783E.size() - 1; size >= 0; size--) {
            this.f4783E.get(size).mo5455L(f9);
        }
    }

    /* JADX INFO: renamed from: O */
    public void m5475O(boolean z9) {
        this.f4787I = z9;
    }

    @Override // p149Q4.BaseLayer, p095K4.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo3327e(RectF rectF, Matrix matrix, boolean z9) {
        super.mo3327e(rectF, matrix, z9);
        for (int size = this.f4783E.size() - 1; size >= 0; size--) {
            this.f4784F.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f4783E.get(size).mo3327e(this.f4784F, this.f4768o, true);
            rectF.union(this.f4784F);
        }
    }

    @Override // p149Q4.BaseLayer, p122N4.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo3329g(T t9, @Nullable LottieValueCallback<T> lottieValueCallback) {
        super.mo3329g(t9, lottieValueCallback);
        if (t9 == LottieProperty.f11316E) {
            if (lottieValueCallback == null) {
                BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation = this.f4782D;
                if (baseKeyframeAnimation != null) {
                    baseKeyframeAnimation.m3613n(null);
                    return;
                }
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f4782D = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.m3600a(this);
            m5458i(this.f4782D);
        }
    }

    @Override // p149Q4.BaseLayer
    /* JADX INFO: renamed from: t */
    public void mo5469t(Canvas canvas, Matrix matrix, int i9) {
        L2.m12636a("CompositionLayer#draw");
        this.f4785G.set(0.0f, 0.0f, this.f4770q.m5488l(), this.f4770q.m5487k());
        matrix.mapRect(this.f4785G);
        boolean z9 = this.f4769p.m12546b0() && this.f4783E.size() > 1 && i9 != 255;
        if (z9) {
            this.f4786H.setAlpha(i9);
            Utils2.m6582m(canvas, this.f4785G, this.f4786H);
        } else {
            canvas.save();
        }
        if (z9) {
            i9 = 255;
        }
        for (int size = this.f4783E.size() - 1; size >= 0; size--) {
            if ((!this.f4787I && "__container".equals(this.f4770q.m5485i())) || this.f4785G.isEmpty() || canvas.clipRect(this.f4785G)) {
                this.f4783E.get(size).mo3330h(canvas, matrix, i9);
            }
        }
        canvas.restore();
        L2.m12637b("CompositionLayer#draw");
    }
}
