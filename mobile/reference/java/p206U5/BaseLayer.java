package p206U5;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.L2;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.google.android.material.color.utilities.Contrast;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p136N5.LPaint;
import p146O5.Content;
import p146O5.DrawingContent;
import p156P5.BaseKeyframeAnimation;
import p156P5.FloatKeyframeAnimation;
import p156P5.MaskKeyframeAnimation;
import p156P5.TransformKeyframeAnimation;
import p176R5.KeyPath;
import p176R5.KeyPathElement;
import p196T5.BlurEffect;
import p196T5.Mask;
import p196T5.ShapeData;
import p226W5.DropShadowEffect;
import p246Y5.Logger3;
import p246Y5.Utils2;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: U5.b, reason: use source file name */
/* JADX INFO: compiled from: BaseLayer.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseLayer implements DrawingContent, BaseKeyframeAnimation.b, KeyPathElement {

    /* JADX INFO: renamed from: A */
    @Nullable
    public Paint f10357A;

    /* JADX INFO: renamed from: B */
    public float f10358B;

    /* JADX INFO: renamed from: C */
    @Nullable
    public BlurMaskFilter f10359C;

    /* JADX INFO: renamed from: a */
    public final Path f10360a = new Path();

    /* JADX INFO: renamed from: b */
    public final Matrix f10361b = new Matrix();

    /* JADX INFO: renamed from: c */
    public final Matrix f10362c = new Matrix();

    /* JADX INFO: renamed from: d */
    public final Paint f10363d = new LPaint(1);

    /* JADX INFO: renamed from: e */
    public final Paint f10364e;

    /* JADX INFO: renamed from: f */
    public final Paint f10365f;

    /* JADX INFO: renamed from: g */
    public final Paint f10366g;

    /* JADX INFO: renamed from: h */
    public final Paint f10367h;

    /* JADX INFO: renamed from: i */
    public final RectF f10368i;

    /* JADX INFO: renamed from: j */
    public final RectF f10369j;

    /* JADX INFO: renamed from: k */
    public final RectF f10370k;

    /* JADX INFO: renamed from: l */
    public final RectF f10371l;

    /* JADX INFO: renamed from: m */
    public final RectF f10372m;

    /* JADX INFO: renamed from: n */
    public final String f10373n;

    /* JADX INFO: renamed from: o */
    public final Matrix f10374o;

    /* JADX INFO: renamed from: p */
    public final LottieDrawable f10375p;

    /* JADX INFO: renamed from: q */
    public final Layer2 f10376q;

    /* JADX INFO: renamed from: r */
    @Nullable
    public MaskKeyframeAnimation f10377r;

    /* JADX INFO: renamed from: s */
    @Nullable
    public FloatKeyframeAnimation f10378s;

    /* JADX INFO: renamed from: t */
    @Nullable
    public BaseLayer f10379t;

    /* JADX INFO: renamed from: u */
    @Nullable
    public BaseLayer f10380u;

    /* JADX INFO: renamed from: v */
    public List<BaseLayer> f10381v;

    /* JADX INFO: renamed from: w */
    public final List<BaseKeyframeAnimation<?, ?>> f10382w;

    /* JADX INFO: renamed from: x */
    public final TransformKeyframeAnimation f10383x;

    /* JADX INFO: renamed from: y */
    public boolean f10384y;

    /* JADX INFO: renamed from: z */
    public boolean f10385z;

    /* JADX INFO: renamed from: U5.b$a */
    /* JADX INFO: compiled from: BaseLayer.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10386a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f10387b;

        static {
            int[] iArr = new int[Mask.a.values().length];
            f10387b = iArr;
            try {
                iArr[Mask.a.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10387b[Mask.a.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10387b[Mask.a.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10387b[Mask.a.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[Layer2.a.values().length];
            f10386a = iArr2;
            try {
                iArr2[Layer2.a.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10386a[Layer2.a.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10386a[Layer2.a.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10386a[Layer2.a.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10386a[Layer2.a.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10386a[Layer2.a.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f10386a[Layer2.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public BaseLayer(LottieDrawable lottieDrawable, Layer2 layer2) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f10364e = new LPaint(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f10365f = new LPaint(1, mode2);
        LPaint lPaint = new LPaint(1);
        this.f10366g = lPaint;
        this.f10367h = new LPaint(PorterDuff.Mode.CLEAR);
        this.f10368i = new RectF();
        this.f10369j = new RectF();
        this.f10370k = new RectF();
        this.f10371l = new RectF();
        this.f10372m = new RectF();
        this.f10374o = new Matrix();
        this.f10382w = new ArrayList();
        this.f10384y = true;
        this.f10358B = 0.0f;
        this.f10375p = lottieDrawable;
        this.f10376q = layer2;
        this.f10373n = layer2.m11833i() + "#draw";
        if (layer2.m11832h() == Layer2.b.INVERT) {
            lPaint.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            lPaint.setXfermode(new PorterDuffXfermode(mode));
        }
        TransformKeyframeAnimation transformKeyframeAnimationM10832b = layer2.m11847w().m10832b();
        this.f10383x = transformKeyframeAnimationM10832b;
        transformKeyframeAnimationM10832b.m9670b(this);
        if (layer2.m11831g() != null && !layer2.m11831g().isEmpty()) {
            MaskKeyframeAnimation maskKeyframeAnimation = new MaskKeyframeAnimation(layer2.m11831g());
            this.f10377r = maskKeyframeAnimation;
            Iterator<BaseKeyframeAnimation<ShapeData, Path>> it = maskKeyframeAnimation.m9651a().iterator();
            while (it.hasNext()) {
                it.next().m9613a(this);
            }
            for (BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation : this.f10377r.m9653c()) {
                m11806i(baseKeyframeAnimation);
                baseKeyframeAnimation.m9613a(this);
            }
        }
        m11805N();
    }

    @Nullable
    /* JADX INFO: renamed from: u */
    public static BaseLayer m11791u(CompositionLayer compositionLayer, Layer2 layer2, LottieDrawable lottieDrawable, LottieComposition lottieComposition) {
        switch (a.f10386a[layer2.m11830f().ordinal()]) {
            case 1:
                return new ShapeLayer(lottieDrawable, layer2, compositionLayer);
            case 2:
                return new CompositionLayer(lottieDrawable, layer2, lottieComposition.m24632o(layer2.m11837m()), lottieComposition);
            case 3:
                return new SolidLayer(lottieDrawable, layer2);
            case 4:
                return new ImageLayer(lottieDrawable, layer2);
            case 5:
                return new NullLayer(lottieDrawable, layer2);
            case 6:
                return new TextLayer(lottieDrawable, layer2);
            default:
                Logger3.m13824c("Unknown layer type " + layer2.m11830f());
                return null;
        }
    }

    /* JADX INFO: renamed from: A */
    public boolean m11792A() {
        return this.f10379t != null;
    }

    /* JADX INFO: renamed from: B */
    public final void m11793B(RectF rectF, Matrix matrix) {
        this.f10370k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (m11822z()) {
            int size = this.f10377r.m9652b().size();
            for (int i10 = 0; i10 < size; i10++) {
                Mask mask = this.f10377r.m9652b().get(i10);
                Path pathMo9620h = this.f10377r.m9651a().get(i10).mo9620h();
                if (pathMo9620h != null) {
                    this.f10360a.set(pathMo9620h);
                    this.f10360a.transform(matrix);
                    int i11 = a.f10387b[mask.m11564a().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        return;
                    }
                    if ((i11 == 3 || i11 == 4) && mask.m11567d()) {
                        return;
                    }
                    this.f10360a.computeBounds(this.f10372m, false);
                    if (i10 == 0) {
                        this.f10370k.set(this.f10372m);
                    } else {
                        RectF rectF2 = this.f10370k;
                        rectF2.set(Math.min(rectF2.left, this.f10372m.left), Math.min(this.f10370k.top, this.f10372m.top), Math.max(this.f10370k.right, this.f10372m.right), Math.max(this.f10370k.bottom, this.f10372m.bottom));
                    }
                }
            }
            if (rectF.intersect(this.f10370k)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m11794C(RectF rectF, Matrix matrix) {
        if (m11792A() && this.f10376q.m11832h() != Layer2.b.INVERT) {
            this.f10371l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f10379t.mo9240e(this.f10371l, matrix, true);
            if (rectF.intersect(this.f10371l)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m11795D() {
        this.f10375p.invalidateSelf();
    }

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ void m11796E() {
        m11804M(this.f10378s.m9644p() == 1.0f);
    }

    /* JADX INFO: renamed from: F */
    public final void m11797F(float f10) {
        this.f10375p.m24484G().m24631n().m24608a(this.f10376q.m11833i(), f10);
    }

    /* JADX INFO: renamed from: G */
    public void m11798G(BaseKeyframeAnimation<?, ?> baseKeyframeAnimation) {
        this.f10382w.remove(baseKeyframeAnimation);
    }

    /* JADX INFO: renamed from: I */
    public void m11800I(@Nullable BaseLayer baseLayer) {
        this.f10379t = baseLayer;
    }

    /* JADX INFO: renamed from: J */
    public void mo11801J(boolean z9) {
        if (z9 && this.f10357A == null) {
            this.f10357A = new LPaint();
        }
        this.f10385z = z9;
    }

    /* JADX INFO: renamed from: K */
    public void m11802K(@Nullable BaseLayer baseLayer) {
        this.f10380u = baseLayer;
    }

    /* JADX INFO: renamed from: L */
    public void mo11803L(@FloatRange(from = 0.0d, m14824to = Contrast.RATIO_MIN) float f10) {
        this.f10383x.m9678j(f10);
        if (this.f10377r != null) {
            for (int i10 = 0; i10 < this.f10377r.m9651a().size(); i10++) {
                this.f10377r.m9651a().get(i10).mo9625m(f10);
            }
        }
        FloatKeyframeAnimation floatKeyframeAnimation = this.f10378s;
        if (floatKeyframeAnimation != null) {
            floatKeyframeAnimation.mo9625m(f10);
        }
        BaseLayer baseLayer = this.f10379t;
        if (baseLayer != null) {
            baseLayer.mo11803L(f10);
        }
        for (int i11 = 0; i11 < this.f10382w.size(); i11++) {
            this.f10382w.get(i11).mo9625m(f10);
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m11804M(boolean z9) {
        if (z9 != this.f10384y) {
            this.f10384y = z9;
            m11795D();
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m11805N() {
        if (this.f10376q.m11829e().isEmpty()) {
            m11804M(true);
            return;
        }
        FloatKeyframeAnimation floatKeyframeAnimation = new FloatKeyframeAnimation(this.f10376q.m11829e());
        this.f10378s = floatKeyframeAnimation;
        floatKeyframeAnimation.m9624l();
        this.f10378s.m9613a(new BaseKeyframeAnimation.b() { // from class: U5.a
            @Override // p156P5.BaseKeyframeAnimation.b
            /* JADX INFO: renamed from: a */
            public final void mo9237a() {
                this.f10356a.m11796E();
            }
        });
        m11804M(this.f10378s.mo9620h().floatValue() == 1.0f);
        m11806i(this.f10378s);
    }

    @Override // p156P5.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo9237a() {
        m11795D();
    }

    @Override // p176R5.KeyPathElement
    /* JADX INFO: renamed from: c */
    public void mo9239c(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2) {
        BaseLayer baseLayer = this.f10379t;
        if (baseLayer != null) {
            KeyPath keyPathM10350a = keyPath2.m10350a(baseLayer.getName());
            if (keyPath.m10352c(this.f10379t.getName(), i10)) {
                list.add(keyPathM10350a.m10358i(this.f10379t));
            }
            if (keyPath.m10357h(getName(), i10)) {
                this.f10379t.mo11799H(keyPath, keyPath.m10354e(this.f10379t.getName(), i10) + i10, list, keyPathM10350a);
            }
        }
        if (keyPath.m10356g(getName(), i10)) {
            if (!"__container".equals(getName())) {
                keyPath2 = keyPath2.m10350a(getName());
                if (keyPath.m10352c(getName(), i10)) {
                    list.add(keyPath2.m10358i(this));
                }
            }
            if (keyPath.m10357h(getName(), i10)) {
                mo11799H(keyPath, i10 + keyPath.m10354e(getName(), i10), list, keyPath2);
            }
        }
    }

    @Override // p146O5.DrawingContent
    @CallSuper
    /* JADX INFO: renamed from: e */
    public void mo9240e(RectF rectF, Matrix matrix, boolean z9) {
        this.f10368i.set(0.0f, 0.0f, 0.0f, 0.0f);
        m11815r();
        this.f10374o.set(matrix);
        if (z9) {
            List<BaseLayer> list = this.f10381v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f10374o.preConcat(this.f10381v.get(size).f10383x.m9674f());
                }
            } else {
                BaseLayer baseLayer = this.f10380u;
                if (baseLayer != null) {
                    this.f10374o.preConcat(baseLayer.f10383x.m9674f());
                }
            }
        }
        this.f10374o.preConcat(this.f10383x.m9674f());
    }

    @Override // p176R5.KeyPathElement
    @CallSuper
    /* JADX INFO: renamed from: g */
    public <T> void mo9242g(T t10, @Nullable LottieValueCallback<T> lottieValueCallback) {
        this.f10383x.m9671c(t10, lottieValueCallback);
    }

    @Override // p146O5.Content
    public String getName() {
        return this.f10376q.m11833i();
    }

    @Override // p146O5.DrawingContent
    /* JADX INFO: renamed from: h */
    public void mo9243h(Canvas canvas, Matrix matrix, int i10) {
        Paint paint;
        L2.m24614a(this.f10373n);
        if (!this.f10384y || this.f10376q.m11848x()) {
            L2.m24615b(this.f10373n);
            return;
        }
        m11815r();
        L2.m24614a("Layer#parentMatrix");
        this.f10361b.reset();
        this.f10361b.set(matrix);
        for (int size = this.f10381v.size() - 1; size >= 0; size--) {
            this.f10361b.preConcat(this.f10381v.get(size).f10383x.m9674f());
        }
        L2.m24615b("Layer#parentMatrix");
        int iIntValue = (int) ((((i10 / 255.0f) * (this.f10383x.m9676h() == null ? 100 : this.f10383x.m9676h().mo9620h().intValue())) / 100.0f) * 255.0f);
        if (!m11792A() && !m11822z()) {
            this.f10361b.preConcat(this.f10383x.m9674f());
            L2.m24614a("Layer#drawLayer");
            mo11817t(canvas, this.f10361b, iIntValue);
            L2.m24615b("Layer#drawLayer");
            m11797F(L2.m24615b(this.f10373n));
            return;
        }
        L2.m24614a("Layer#computeBounds");
        mo9240e(this.f10368i, this.f10361b, false);
        m11794C(this.f10368i, matrix);
        this.f10361b.preConcat(this.f10383x.m9674f());
        m11793B(this.f10368i, this.f10361b);
        this.f10369j.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.f10362c);
        if (!this.f10362c.isIdentity()) {
            Matrix matrix2 = this.f10362c;
            matrix2.invert(matrix2);
            this.f10362c.mapRect(this.f10369j);
        }
        if (!this.f10368i.intersect(this.f10369j)) {
            this.f10368i.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        L2.m24615b("Layer#computeBounds");
        if (this.f10368i.width() >= 1.0f && this.f10368i.height() >= 1.0f) {
            L2.m24614a("Layer#saveLayer");
            this.f10363d.setAlpha(255);
            Utils2.m13873m(canvas, this.f10368i, this.f10363d);
            L2.m24615b("Layer#saveLayer");
            m11816s(canvas);
            L2.m24614a("Layer#drawLayer");
            mo11817t(canvas, this.f10361b, iIntValue);
            L2.m24615b("Layer#drawLayer");
            if (m11822z()) {
                m11812o(canvas, this.f10361b);
            }
            if (m11792A()) {
                L2.m24614a("Layer#drawMatte");
                L2.m24614a("Layer#saveLayer");
                Utils2.m13874n(canvas, this.f10368i, this.f10366g, 19);
                L2.m24615b("Layer#saveLayer");
                m11816s(canvas);
                this.f10379t.mo9243h(canvas, matrix, iIntValue);
                L2.m24614a("Layer#restoreLayer");
                canvas.restore();
                L2.m24615b("Layer#restoreLayer");
                L2.m24615b("Layer#drawMatte");
            }
            L2.m24614a("Layer#restoreLayer");
            canvas.restore();
            L2.m24615b("Layer#restoreLayer");
        }
        if (this.f10385z && (paint = this.f10357A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.f10357A.setColor(-251901);
            this.f10357A.setStrokeWidth(4.0f);
            canvas.drawRect(this.f10368i, this.f10357A);
            this.f10357A.setStyle(Paint.Style.FILL);
            this.f10357A.setColor(1357638635);
            canvas.drawRect(this.f10368i, this.f10357A);
        }
        m11797F(L2.m24615b(this.f10373n));
    }

    /* JADX INFO: renamed from: i */
    public void m11806i(@Nullable BaseKeyframeAnimation<?, ?> baseKeyframeAnimation) {
        if (baseKeyframeAnimation == null) {
            return;
        }
        this.f10382w.add(baseKeyframeAnimation);
    }

    /* JADX INFO: renamed from: j */
    public final void m11807j(Canvas canvas, Matrix matrix, BaseKeyframeAnimation<ShapeData, Path> baseKeyframeAnimation, BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation2) {
        this.f10360a.set(baseKeyframeAnimation.mo9620h());
        this.f10360a.transform(matrix);
        this.f10363d.setAlpha((int) (baseKeyframeAnimation2.mo9620h().intValue() * 2.55f));
        canvas.drawPath(this.f10360a, this.f10363d);
    }

    /* JADX INFO: renamed from: k */
    public final void m11808k(Canvas canvas, Matrix matrix, BaseKeyframeAnimation<ShapeData, Path> baseKeyframeAnimation, BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation2) {
        Utils2.m13873m(canvas, this.f10368i, this.f10364e);
        this.f10360a.set(baseKeyframeAnimation.mo9620h());
        this.f10360a.transform(matrix);
        this.f10363d.setAlpha((int) (baseKeyframeAnimation2.mo9620h().intValue() * 2.55f));
        canvas.drawPath(this.f10360a, this.f10363d);
        canvas.restore();
    }

    /* JADX INFO: renamed from: l */
    public final void m11809l(Canvas canvas, Matrix matrix, BaseKeyframeAnimation<ShapeData, Path> baseKeyframeAnimation, BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation2) {
        Utils2.m13873m(canvas, this.f10368i, this.f10363d);
        canvas.drawRect(this.f10368i, this.f10363d);
        this.f10360a.set(baseKeyframeAnimation.mo9620h());
        this.f10360a.transform(matrix);
        this.f10363d.setAlpha((int) (baseKeyframeAnimation2.mo9620h().intValue() * 2.55f));
        canvas.drawPath(this.f10360a, this.f10365f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: m */
    public final void m11810m(Canvas canvas, Matrix matrix, BaseKeyframeAnimation<ShapeData, Path> baseKeyframeAnimation, BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation2) {
        Utils2.m13873m(canvas, this.f10368i, this.f10364e);
        canvas.drawRect(this.f10368i, this.f10363d);
        this.f10365f.setAlpha((int) (baseKeyframeAnimation2.mo9620h().intValue() * 2.55f));
        this.f10360a.set(baseKeyframeAnimation.mo9620h());
        this.f10360a.transform(matrix);
        canvas.drawPath(this.f10360a, this.f10365f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: n */
    public final void m11811n(Canvas canvas, Matrix matrix, BaseKeyframeAnimation<ShapeData, Path> baseKeyframeAnimation, BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation2) {
        Utils2.m13873m(canvas, this.f10368i, this.f10365f);
        canvas.drawRect(this.f10368i, this.f10363d);
        this.f10365f.setAlpha((int) (baseKeyframeAnimation2.mo9620h().intValue() * 2.55f));
        this.f10360a.set(baseKeyframeAnimation.mo9620h());
        this.f10360a.transform(matrix);
        canvas.drawPath(this.f10360a, this.f10365f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: o */
    public final void m11812o(Canvas canvas, Matrix matrix) {
        L2.m24614a("Layer#saveLayer");
        Utils2.m13874n(canvas, this.f10368i, this.f10364e, 19);
        L2.m24615b("Layer#saveLayer");
        for (int i10 = 0; i10 < this.f10377r.m9652b().size(); i10++) {
            Mask mask = this.f10377r.m9652b().get(i10);
            BaseKeyframeAnimation<ShapeData, Path> baseKeyframeAnimation = this.f10377r.m9651a().get(i10);
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation2 = this.f10377r.m9653c().get(i10);
            int i11 = a.f10387b[mask.m11564a().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    if (i10 == 0) {
                        this.f10363d.setColor(ViewCompat.MEASURED_STATE_MASK);
                        this.f10363d.setAlpha(255);
                        canvas.drawRect(this.f10368i, this.f10363d);
                    }
                    if (mask.m11567d()) {
                        m11811n(canvas, matrix, baseKeyframeAnimation, baseKeyframeAnimation2);
                    } else {
                        m11813p(canvas, matrix, baseKeyframeAnimation);
                    }
                } else if (i11 != 3) {
                    if (i11 == 4) {
                        if (mask.m11567d()) {
                            m11809l(canvas, matrix, baseKeyframeAnimation, baseKeyframeAnimation2);
                        } else {
                            m11807j(canvas, matrix, baseKeyframeAnimation, baseKeyframeAnimation2);
                        }
                    }
                } else if (mask.m11567d()) {
                    m11810m(canvas, matrix, baseKeyframeAnimation, baseKeyframeAnimation2);
                } else {
                    m11808k(canvas, matrix, baseKeyframeAnimation, baseKeyframeAnimation2);
                }
            } else if (m11814q()) {
                this.f10363d.setAlpha(255);
                canvas.drawRect(this.f10368i, this.f10363d);
            }
        }
        L2.m24614a("Layer#restoreLayer");
        canvas.restore();
        L2.m24615b("Layer#restoreLayer");
    }

    /* JADX INFO: renamed from: p */
    public final void m11813p(Canvas canvas, Matrix matrix, BaseKeyframeAnimation<ShapeData, Path> baseKeyframeAnimation) {
        this.f10360a.set(baseKeyframeAnimation.mo9620h());
        this.f10360a.transform(matrix);
        canvas.drawPath(this.f10360a, this.f10365f);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m11814q() {
        if (this.f10377r.m9651a().isEmpty()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f10377r.m9652b().size(); i10++) {
            if (this.f10377r.m9652b().get(i10).m11564a() != Mask.a.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    public final void m11815r() {
        if (this.f10381v != null) {
            return;
        }
        if (this.f10380u == null) {
            this.f10381v = Collections.emptyList();
            return;
        }
        this.f10381v = new ArrayList();
        for (BaseLayer baseLayer = this.f10380u; baseLayer != null; baseLayer = baseLayer.f10380u) {
            this.f10381v.add(baseLayer);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m11816s(Canvas canvas) {
        L2.m24614a("Layer#clearLayer");
        RectF rectF = this.f10368i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f10367h);
        L2.m24615b("Layer#clearLayer");
    }

    /* JADX INFO: renamed from: t */
    public abstract void mo11817t(Canvas canvas, Matrix matrix, int i10);

    @Nullable
    /* JADX INFO: renamed from: v */
    public BlurEffect mo11818v() {
        return this.f10376q.m11825a();
    }

    /* JADX INFO: renamed from: w */
    public BlurMaskFilter m11819w(float f10) {
        if (this.f10358B == f10) {
            return this.f10359C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f10 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.f10359C = blurMaskFilter;
        this.f10358B = f10;
        return blurMaskFilter;
    }

    @Nullable
    /* JADX INFO: renamed from: x */
    public DropShadowEffect mo11820x() {
        return this.f10376q.m11827c();
    }

    /* JADX INFO: renamed from: y */
    public Layer2 m11821y() {
        return this.f10376q;
    }

    /* JADX INFO: renamed from: z */
    public boolean m11822z() {
        MaskKeyframeAnimation maskKeyframeAnimation = this.f10377r;
        return (maskKeyframeAnimation == null || maskKeyframeAnimation.m9651a().isEmpty()) ? false : true;
    }

    @Override // p146O5.Content
    /* JADX INFO: renamed from: b */
    public void mo9238b(List<Content> list, List<Content> list2) {
    }

    /* JADX INFO: renamed from: H */
    public void mo11799H(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2) {
    }
}
