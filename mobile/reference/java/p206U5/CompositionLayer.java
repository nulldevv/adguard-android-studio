package p206U5;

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
import p156P5.BaseKeyframeAnimation;
import p156P5.ValueCallbackKeyframeAnimation;
import p176R5.KeyPath;
import p186S5.AnimatableFloatValue;
import p246Y5.Utils2;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: U5.c, reason: use source file name */
/* JADX INFO: compiled from: CompositionLayer.java */
/* JADX INFO: loaded from: classes2.dex */
public class CompositionLayer extends BaseLayer {

    /* JADX INFO: renamed from: D */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f10388D;

    /* JADX INFO: renamed from: E */
    public final List<BaseLayer> f10389E;

    /* JADX INFO: renamed from: F */
    public final RectF f10390F;

    /* JADX INFO: renamed from: G */
    public final RectF f10391G;

    /* JADX INFO: renamed from: H */
    public final Paint f10392H;

    /* JADX INFO: renamed from: I */
    public boolean f10393I;

    /* JADX INFO: renamed from: U5.c$a */
    /* JADX INFO: compiled from: CompositionLayer.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10394a;

        static {
            int[] iArr = new int[Layer2.b.values().length];
            f10394a = iArr;
            try {
                iArr[Layer2.b.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10394a[Layer2.b.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public CompositionLayer(LottieDrawable lottieDrawable, Layer2 layer2, List<Layer2> list, LottieComposition lottieComposition) {
        int i10;
        BaseLayer baseLayer;
        super(lottieDrawable, layer2);
        this.f10389E = new ArrayList();
        this.f10390F = new RectF();
        this.f10391G = new RectF();
        this.f10392H = new Paint();
        this.f10393I = true;
        AnimatableFloatValue animatableFloatValueM11845u = layer2.m11845u();
        if (animatableFloatValueM11845u != null) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m = animatableFloatValueM11845u.mo10827m();
            this.f10388D = baseKeyframeAnimationMo10827m;
            m11806i(baseKeyframeAnimationMo10827m);
            this.f10388D.m9613a(this);
        } else {
            this.f10388D = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(lottieComposition.m24628k().size());
        int size = list.size() - 1;
        BaseLayer baseLayer2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            Layer2 layer3 = list.get(size);
            BaseLayer baseLayerM11791u = BaseLayer.m11791u(this, layer3, lottieDrawable, lottieComposition);
            if (baseLayerM11791u != null) {
                longSparseArray.put(baseLayerM11791u.m11821y().m11828d(), baseLayerM11791u);
                if (baseLayer2 != null) {
                    baseLayer2.m11800I(baseLayerM11791u);
                    baseLayer2 = null;
                } else {
                    this.f10389E.add(0, baseLayerM11791u);
                    int i11 = a.f10394a[layer3.m11832h().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        baseLayer2 = baseLayerM11791u;
                    }
                }
            }
            size--;
        }
        for (i10 = 0; i10 < longSparseArray.size(); i10++) {
            BaseLayer baseLayer3 = (BaseLayer) longSparseArray.get(longSparseArray.keyAt(i10));
            if (baseLayer3 != null && (baseLayer = (BaseLayer) longSparseArray.get(baseLayer3.m11821y().m11834j())) != null) {
                baseLayer3.m11802K(baseLayer);
            }
        }
    }

    @Override // p206U5.BaseLayer
    /* JADX INFO: renamed from: H */
    public void mo11799H(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2) {
        for (int i11 = 0; i11 < this.f10389E.size(); i11++) {
            this.f10389E.get(i11).mo9239c(keyPath, i10, list, keyPath2);
        }
    }

    @Override // p206U5.BaseLayer
    /* JADX INFO: renamed from: J */
    public void mo11801J(boolean z9) {
        super.mo11801J(z9);
        Iterator<BaseLayer> it = this.f10389E.iterator();
        while (it.hasNext()) {
            it.next().mo11801J(z9);
        }
    }

    @Override // p206U5.BaseLayer
    /* JADX INFO: renamed from: L */
    public void mo11803L(@FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN) float f10) {
        super.mo11803L(f10);
        if (this.f10388D != null) {
            f10 = ((this.f10388D.mo9620h().floatValue() * this.f10376q.m11826b().m24626i()) - this.f10376q.m11826b().m24633p()) / (this.f10375p.m24484G().m24622e() + 0.01f);
        }
        if (this.f10388D == null) {
            f10 -= this.f10376q.m11842r();
        }
        if (this.f10376q.m11846v() != 0.0f && !"__container".equals(this.f10376q.m11833i())) {
            f10 /= this.f10376q.m11846v();
        }
        for (int size = this.f10389E.size() - 1; size >= 0; size--) {
            this.f10389E.get(size).mo11803L(f10);
        }
    }

    /* JADX INFO: renamed from: O */
    public void m11823O(boolean z9) {
        this.f10393I = z9;
    }

    @Override // p206U5.BaseLayer, p146O5.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo9240e(RectF rectF, Matrix matrix, boolean z9) {
        super.mo9240e(rectF, matrix, z9);
        for (int size = this.f10389E.size() - 1; size >= 0; size--) {
            this.f10390F.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f10389E.get(size).mo9240e(this.f10390F, this.f10374o, true);
            rectF.union(this.f10390F);
        }
    }

    @Override // p206U5.BaseLayer, p176R5.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo9242g(T t10, @Nullable LottieValueCallback<T> lottieValueCallback) {
        super.mo9242g(t10, lottieValueCallback);
        if (t10 == LottieProperty.f25703E) {
            if (lottieValueCallback == null) {
                BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation = this.f10388D;
                if (baseKeyframeAnimation != null) {
                    baseKeyframeAnimation.m9626n(null);
                    return;
                }
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f10388D = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.m9613a(this);
            m11806i(this.f10388D);
        }
    }

    @Override // p206U5.BaseLayer
    /* JADX INFO: renamed from: t */
    public void mo11817t(Canvas canvas, Matrix matrix, int i10) {
        L2.m24614a("CompositionLayer#draw");
        this.f10391G.set(0.0f, 0.0f, this.f10376q.m11836l(), this.f10376q.m11835k());
        matrix.mapRect(this.f10391G);
        boolean z9 = this.f10375p.m24523b0() && this.f10389E.size() > 1 && i10 != 255;
        if (z9) {
            this.f10392H.setAlpha(i10);
            Utils2.m13873m(canvas, this.f10391G, this.f10392H);
        } else {
            canvas.save();
        }
        if (z9) {
            i10 = 255;
        }
        for (int size = this.f10389E.size() - 1; size >= 0; size--) {
            if ((!this.f10393I && "__container".equals(this.f10376q.m11833i())) || this.f10391G.isEmpty() || canvas.clipRect(this.f10391G)) {
                this.f10389E.get(size).mo9243h(canvas, matrix, i10);
            }
        }
        canvas.restore();
        L2.m24615b("CompositionLayer#draw");
    }
}
