package p149Q4;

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
import p086J4.LPaint;
import p095K4.Content;
import p095K4.DrawingContent;
import p104L4.BaseKeyframeAnimation;
import p104L4.FloatKeyframeAnimation;
import p104L4.MaskKeyframeAnimation;
import p104L4.TransformKeyframeAnimation;
import p122N4.KeyPath;
import p122N4.KeyPathElement;
import p140P4.BlurEffect;
import p140P4.Mask;
import p140P4.ShapeData;
import p167S4.DropShadowEffect;
import p185U4.Logger3;
import p185U4.Utils2;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: Q4.b, reason: use source file name */
/* JADX INFO: compiled from: BaseLayer.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseLayer implements DrawingContent, BaseKeyframeAnimation.b, KeyPathElement {

    /* JADX INFO: renamed from: A */
    @Nullable
    public Paint f4751A;

    /* JADX INFO: renamed from: B */
    public float f4752B;

    /* JADX INFO: renamed from: C */
    @Nullable
    public BlurMaskFilter f4753C;

    /* JADX INFO: renamed from: a */
    public final Path f4754a = new Path();

    /* JADX INFO: renamed from: b */
    public final Matrix f4755b = new Matrix();

    /* JADX INFO: renamed from: c */
    public final Matrix f4756c = new Matrix();

    /* JADX INFO: renamed from: d */
    public final Paint f4757d = new LPaint(1);

    /* JADX INFO: renamed from: e */
    public final Paint f4758e;

    /* JADX INFO: renamed from: f */
    public final Paint f4759f;

    /* JADX INFO: renamed from: g */
    public final Paint f4760g;

    /* JADX INFO: renamed from: h */
    public final Paint f4761h;

    /* JADX INFO: renamed from: i */
    public final RectF f4762i;

    /* JADX INFO: renamed from: j */
    public final RectF f4763j;

    /* JADX INFO: renamed from: k */
    public final RectF f4764k;

    /* JADX INFO: renamed from: l */
    public final RectF f4765l;

    /* JADX INFO: renamed from: m */
    public final RectF f4766m;

    /* JADX INFO: renamed from: n */
    public final String f4767n;

    /* JADX INFO: renamed from: o */
    public final Matrix f4768o;

    /* JADX INFO: renamed from: p */
    public final LottieDrawable f4769p;

    /* JADX INFO: renamed from: q */
    public final Layer2 f4770q;

    /* JADX INFO: renamed from: r */
    @Nullable
    public MaskKeyframeAnimation f4771r;

    /* JADX INFO: renamed from: s */
    @Nullable
    public FloatKeyframeAnimation f4772s;

    /* JADX INFO: renamed from: t */
    @Nullable
    public BaseLayer f4773t;

    /* JADX INFO: renamed from: u */
    @Nullable
    public BaseLayer f4774u;

    /* JADX INFO: renamed from: v */
    public List<BaseLayer> f4775v;

    /* JADX INFO: renamed from: w */
    public final List<BaseKeyframeAnimation<?, ?>> f4776w;

    /* JADX INFO: renamed from: x */
    public final TransformKeyframeAnimation f4777x;

    /* JADX INFO: renamed from: y */
    public boolean f4778y;

    /* JADX INFO: renamed from: z */
    public boolean f4779z;

    /* JADX INFO: renamed from: Q4.b$a */
    /* JADX INFO: compiled from: BaseLayer.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4780a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f4781b;

        static {
            int[] iArr = new int[Mask.a.values().length];
            f4781b = iArr;
            try {
                iArr[Mask.a.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4781b[Mask.a.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4781b[Mask.a.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4781b[Mask.a.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[Layer2.a.values().length];
            f4780a = iArr2;
            try {
                iArr2[Layer2.a.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4780a[Layer2.a.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4780a[Layer2.a.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f4780a[Layer2.a.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f4780a[Layer2.a.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f4780a[Layer2.a.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f4780a[Layer2.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public BaseLayer(LottieDrawable lottieDrawable, Layer2 layer2) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f4758e = new LPaint(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f4759f = new LPaint(1, mode2);
        LPaint lPaint = new LPaint(1);
        this.f4760g = lPaint;
        this.f4761h = new LPaint(PorterDuff.Mode.CLEAR);
        this.f4762i = new RectF();
        this.f4763j = new RectF();
        this.f4764k = new RectF();
        this.f4765l = new RectF();
        this.f4766m = new RectF();
        this.f4768o = new Matrix();
        this.f4776w = new ArrayList();
        this.f4778y = true;
        this.f4752B = 0.0f;
        this.f4769p = lottieDrawable;
        this.f4770q = layer2;
        this.f4767n = layer2.m5485i() + "#draw";
        if (layer2.m5484h() == Layer2.b.INVERT) {
            lPaint.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            lPaint.setXfermode(new PorterDuffXfermode(mode));
        }
        TransformKeyframeAnimation transformKeyframeAnimationM4736b = layer2.m5499w().m4736b();
        this.f4777x = transformKeyframeAnimationM4736b;
        transformKeyframeAnimationM4736b.m3657b(this);
        if (layer2.m5483g() != null && !layer2.m5483g().isEmpty()) {
            MaskKeyframeAnimation maskKeyframeAnimation = new MaskKeyframeAnimation(layer2.m5483g());
            this.f4771r = maskKeyframeAnimation;
            Iterator<BaseKeyframeAnimation<ShapeData, Path>> it = maskKeyframeAnimation.m3638a().iterator();
            while (it.hasNext()) {
                it.next().m3600a(this);
            }
            for (BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation : this.f4771r.m3640c()) {
                m5458i(baseKeyframeAnimation);
                baseKeyframeAnimation.m3600a(this);
            }
        }
        m5457N();
    }

    @Nullable
    /* JADX INFO: renamed from: u */
    public static BaseLayer m5443u(CompositionLayer compositionLayer, Layer2 layer2, LottieDrawable lottieDrawable, LottieComposition lottieComposition) {
        switch (a.f4780a[layer2.m5482f().ordinal()]) {
            case 1:
                return new ShapeLayer(lottieDrawable, layer2, compositionLayer);
            case 2:
                return new CompositionLayer(lottieDrawable, layer2, lottieComposition.m12654o(layer2.m5489m()), lottieComposition);
            case 3:
                return new SolidLayer(lottieDrawable, layer2);
            case 4:
                return new ImageLayer(lottieDrawable, layer2);
            case 5:
                return new NullLayer(lottieDrawable, layer2);
            case 6:
                return new TextLayer(lottieDrawable, layer2);
            default:
                Logger3.m6533c("Unknown layer type " + layer2.m5482f());
                return null;
        }
    }

    /* JADX INFO: renamed from: A */
    public boolean m5444A() {
        return this.f4773t != null;
    }

    /* JADX INFO: renamed from: B */
    public final void m5445B(RectF rectF, Matrix matrix) {
        this.f4764k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (m5474z()) {
            int size = this.f4771r.m3639b().size();
            for (int i9 = 0; i9 < size; i9++) {
                Mask mask = this.f4771r.m3639b().get(i9);
                Path pathMo3607h = this.f4771r.m3638a().get(i9).mo3607h();
                if (pathMo3607h != null) {
                    this.f4754a.set(pathMo3607h);
                    this.f4754a.transform(matrix);
                    int i10 = a.f4781b[mask.m5161a().ordinal()];
                    if (i10 == 1 || i10 == 2) {
                        return;
                    }
                    if ((i10 == 3 || i10 == 4) && mask.m5164d()) {
                        return;
                    }
                    this.f4754a.computeBounds(this.f4766m, false);
                    if (i9 == 0) {
                        this.f4764k.set(this.f4766m);
                    } else {
                        RectF rectF2 = this.f4764k;
                        rectF2.set(Math.min(rectF2.left, this.f4766m.left), Math.min(this.f4764k.top, this.f4766m.top), Math.max(this.f4764k.right, this.f4766m.right), Math.max(this.f4764k.bottom, this.f4766m.bottom));
                    }
                }
            }
            if (rectF.intersect(this.f4764k)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m5446C(RectF rectF, Matrix matrix) {
        if (m5444A() && this.f4770q.m5484h() != Layer2.b.INVERT) {
            this.f4765l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f4773t.mo3327e(this.f4765l, matrix, true);
            if (rectF.intersect(this.f4765l)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m5447D() {
        this.f4769p.invalidateSelf();
    }

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ void m5448E() {
        m5456M(this.f4772s.m3631p() == 1.0f);
    }

    /* JADX INFO: renamed from: F */
    public final void m5449F(float f9) {
        this.f4769p.m12508G().m12653n().m12630a(this.f4770q.m5485i(), f9);
    }

    /* JADX INFO: renamed from: G */
    public void m5450G(BaseKeyframeAnimation<?, ?> baseKeyframeAnimation) {
        this.f4776w.remove(baseKeyframeAnimation);
    }

    /* JADX INFO: renamed from: I */
    public void m5452I(@Nullable BaseLayer baseLayer) {
        this.f4773t = baseLayer;
    }

    /* JADX INFO: renamed from: J */
    public void mo5453J(boolean z9) {
        if (z9 && this.f4751A == null) {
            this.f4751A = new LPaint();
        }
        this.f4779z = z9;
    }

    /* JADX INFO: renamed from: K */
    public void m5454K(@Nullable BaseLayer baseLayer) {
        this.f4774u = baseLayer;
    }

    /* JADX INFO: renamed from: L */
    public void mo5455L(@FloatRange(from = 0.0d, m9174to = Contrast.RATIO_MIN) float f9) {
        this.f4777x.m3665j(f9);
        if (this.f4771r != null) {
            for (int i9 = 0; i9 < this.f4771r.m3638a().size(); i9++) {
                this.f4771r.m3638a().get(i9).mo3612m(f9);
            }
        }
        FloatKeyframeAnimation floatKeyframeAnimation = this.f4772s;
        if (floatKeyframeAnimation != null) {
            floatKeyframeAnimation.mo3612m(f9);
        }
        BaseLayer baseLayer = this.f4773t;
        if (baseLayer != null) {
            baseLayer.mo5455L(f9);
        }
        for (int i10 = 0; i10 < this.f4776w.size(); i10++) {
            this.f4776w.get(i10).mo3612m(f9);
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m5456M(boolean z9) {
        if (z9 != this.f4778y) {
            this.f4778y = z9;
            m5447D();
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m5457N() {
        if (this.f4770q.m5481e().isEmpty()) {
            m5456M(true);
            return;
        }
        FloatKeyframeAnimation floatKeyframeAnimation = new FloatKeyframeAnimation(this.f4770q.m5481e());
        this.f4772s = floatKeyframeAnimation;
        floatKeyframeAnimation.m3611l();
        this.f4772s.m3600a(new BaseKeyframeAnimation.b() { // from class: Q4.a
            @Override // p104L4.BaseKeyframeAnimation.b
            /* JADX INFO: renamed from: a */
            public final void mo3324a() {
                this.f4750a.m5448E();
            }
        });
        m5456M(this.f4772s.mo3607h().floatValue() == 1.0f);
        m5458i(this.f4772s);
    }

    @Override // p104L4.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo3324a() {
        m5447D();
    }

    @Override // p122N4.KeyPathElement
    /* JADX INFO: renamed from: c */
    public void mo3326c(KeyPath keyPath, int i9, List<KeyPath> list, KeyPath keyPath2) {
        BaseLayer baseLayer = this.f4773t;
        if (baseLayer != null) {
            KeyPath keyPathM4554a = keyPath2.m4554a(baseLayer.getName());
            if (keyPath.m4556c(this.f4773t.getName(), i9)) {
                list.add(keyPathM4554a.m4562i(this.f4773t));
            }
            if (keyPath.m4561h(getName(), i9)) {
                this.f4773t.mo5451H(keyPath, keyPath.m4558e(this.f4773t.getName(), i9) + i9, list, keyPathM4554a);
            }
        }
        if (keyPath.m4560g(getName(), i9)) {
            if (!"__container".equals(getName())) {
                keyPath2 = keyPath2.m4554a(getName());
                if (keyPath.m4556c(getName(), i9)) {
                    list.add(keyPath2.m4562i(this));
                }
            }
            if (keyPath.m4561h(getName(), i9)) {
                mo5451H(keyPath, i9 + keyPath.m4558e(getName(), i9), list, keyPath2);
            }
        }
    }

    @Override // p095K4.DrawingContent
    @CallSuper
    /* JADX INFO: renamed from: e */
    public void mo3327e(RectF rectF, Matrix matrix, boolean z9) {
        this.f4762i.set(0.0f, 0.0f, 0.0f, 0.0f);
        m5467r();
        this.f4768o.set(matrix);
        if (z9) {
            List<BaseLayer> list = this.f4775v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f4768o.preConcat(this.f4775v.get(size).f4777x.m3661f());
                }
            } else {
                BaseLayer baseLayer = this.f4774u;
                if (baseLayer != null) {
                    this.f4768o.preConcat(baseLayer.f4777x.m3661f());
                }
            }
        }
        this.f4768o.preConcat(this.f4777x.m3661f());
    }

    @Override // p122N4.KeyPathElement
    @CallSuper
    /* JADX INFO: renamed from: g */
    public <T> void mo3329g(T t9, @Nullable LottieValueCallback<T> lottieValueCallback) {
        this.f4777x.m3658c(t9, lottieValueCallback);
    }

    @Override // p095K4.Content
    public String getName() {
        return this.f4770q.m5485i();
    }

    @Override // p095K4.DrawingContent
    /* JADX INFO: renamed from: h */
    public void mo3330h(Canvas canvas, Matrix matrix, int i9) {
        Paint paint;
        L2.m12636a(this.f4767n);
        if (!this.f4778y || this.f4770q.m5500x()) {
            L2.m12637b(this.f4767n);
            return;
        }
        m5467r();
        L2.m12636a("Layer#parentMatrix");
        this.f4755b.reset();
        this.f4755b.set(matrix);
        for (int size = this.f4775v.size() - 1; size >= 0; size--) {
            this.f4755b.preConcat(this.f4775v.get(size).f4777x.m3661f());
        }
        L2.m12637b("Layer#parentMatrix");
        int iIntValue = (int) ((((i9 / 255.0f) * (this.f4777x.m3663h() == null ? 100 : this.f4777x.m3663h().mo3607h().intValue())) / 100.0f) * 255.0f);
        if (!m5444A() && !m5474z()) {
            this.f4755b.preConcat(this.f4777x.m3661f());
            L2.m12636a("Layer#drawLayer");
            mo5469t(canvas, this.f4755b, iIntValue);
            L2.m12637b("Layer#drawLayer");
            m5449F(L2.m12637b(this.f4767n));
            return;
        }
        L2.m12636a("Layer#computeBounds");
        mo3327e(this.f4762i, this.f4755b, false);
        m5446C(this.f4762i, matrix);
        this.f4755b.preConcat(this.f4777x.m3661f());
        m5445B(this.f4762i, this.f4755b);
        this.f4763j.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.f4756c);
        if (!this.f4756c.isIdentity()) {
            Matrix matrix2 = this.f4756c;
            matrix2.invert(matrix2);
            this.f4756c.mapRect(this.f4763j);
        }
        if (!this.f4762i.intersect(this.f4763j)) {
            this.f4762i.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        L2.m12637b("Layer#computeBounds");
        if (this.f4762i.width() >= 1.0f && this.f4762i.height() >= 1.0f) {
            L2.m12636a("Layer#saveLayer");
            this.f4757d.setAlpha(255);
            Utils2.m6582m(canvas, this.f4762i, this.f4757d);
            L2.m12637b("Layer#saveLayer");
            m5468s(canvas);
            L2.m12636a("Layer#drawLayer");
            mo5469t(canvas, this.f4755b, iIntValue);
            L2.m12637b("Layer#drawLayer");
            if (m5474z()) {
                m5464o(canvas, this.f4755b);
            }
            if (m5444A()) {
                L2.m12636a("Layer#drawMatte");
                L2.m12636a("Layer#saveLayer");
                Utils2.m6583n(canvas, this.f4762i, this.f4760g, 19);
                L2.m12637b("Layer#saveLayer");
                m5468s(canvas);
                this.f4773t.mo3330h(canvas, matrix, iIntValue);
                L2.m12636a("Layer#restoreLayer");
                canvas.restore();
                L2.m12637b("Layer#restoreLayer");
                L2.m12637b("Layer#drawMatte");
            }
            L2.m12636a("Layer#restoreLayer");
            canvas.restore();
            L2.m12637b("Layer#restoreLayer");
        }
        if (this.f4779z && (paint = this.f4751A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.f4751A.setColor(-251901);
            this.f4751A.setStrokeWidth(4.0f);
            canvas.drawRect(this.f4762i, this.f4751A);
            this.f4751A.setStyle(Paint.Style.FILL);
            this.f4751A.setColor(1357638635);
            canvas.drawRect(this.f4762i, this.f4751A);
        }
        m5449F(L2.m12637b(this.f4767n));
    }

    /* JADX INFO: renamed from: i */
    public void m5458i(@Nullable BaseKeyframeAnimation<?, ?> baseKeyframeAnimation) {
        if (baseKeyframeAnimation == null) {
            return;
        }
        this.f4776w.add(baseKeyframeAnimation);
    }

    /* JADX INFO: renamed from: j */
    public final void m5459j(Canvas canvas, Matrix matrix, BaseKeyframeAnimation<ShapeData, Path> baseKeyframeAnimation, BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation2) {
        this.f4754a.set(baseKeyframeAnimation.mo3607h());
        this.f4754a.transform(matrix);
        this.f4757d.setAlpha((int) (baseKeyframeAnimation2.mo3607h().intValue() * 2.55f));
        canvas.drawPath(this.f4754a, this.f4757d);
    }

    /* JADX INFO: renamed from: k */
    public final void m5460k(Canvas canvas, Matrix matrix, BaseKeyframeAnimation<ShapeData, Path> baseKeyframeAnimation, BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation2) {
        Utils2.m6582m(canvas, this.f4762i, this.f4758e);
        this.f4754a.set(baseKeyframeAnimation.mo3607h());
        this.f4754a.transform(matrix);
        this.f4757d.setAlpha((int) (baseKeyframeAnimation2.mo3607h().intValue() * 2.55f));
        canvas.drawPath(this.f4754a, this.f4757d);
        canvas.restore();
    }

    /* JADX INFO: renamed from: l */
    public final void m5461l(Canvas canvas, Matrix matrix, BaseKeyframeAnimation<ShapeData, Path> baseKeyframeAnimation, BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation2) {
        Utils2.m6582m(canvas, this.f4762i, this.f4757d);
        canvas.drawRect(this.f4762i, this.f4757d);
        this.f4754a.set(baseKeyframeAnimation.mo3607h());
        this.f4754a.transform(matrix);
        this.f4757d.setAlpha((int) (baseKeyframeAnimation2.mo3607h().intValue() * 2.55f));
        canvas.drawPath(this.f4754a, this.f4759f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: m */
    public final void m5462m(Canvas canvas, Matrix matrix, BaseKeyframeAnimation<ShapeData, Path> baseKeyframeAnimation, BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation2) {
        Utils2.m6582m(canvas, this.f4762i, this.f4758e);
        canvas.drawRect(this.f4762i, this.f4757d);
        this.f4759f.setAlpha((int) (baseKeyframeAnimation2.mo3607h().intValue() * 2.55f));
        this.f4754a.set(baseKeyframeAnimation.mo3607h());
        this.f4754a.transform(matrix);
        canvas.drawPath(this.f4754a, this.f4759f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: n */
    public final void m5463n(Canvas canvas, Matrix matrix, BaseKeyframeAnimation<ShapeData, Path> baseKeyframeAnimation, BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation2) {
        Utils2.m6582m(canvas, this.f4762i, this.f4759f);
        canvas.drawRect(this.f4762i, this.f4757d);
        this.f4759f.setAlpha((int) (baseKeyframeAnimation2.mo3607h().intValue() * 2.55f));
        this.f4754a.set(baseKeyframeAnimation.mo3607h());
        this.f4754a.transform(matrix);
        canvas.drawPath(this.f4754a, this.f4759f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: o */
    public final void m5464o(Canvas canvas, Matrix matrix) {
        L2.m12636a("Layer#saveLayer");
        Utils2.m6583n(canvas, this.f4762i, this.f4758e, 19);
        L2.m12637b("Layer#saveLayer");
        for (int i9 = 0; i9 < this.f4771r.m3639b().size(); i9++) {
            Mask mask = this.f4771r.m3639b().get(i9);
            BaseKeyframeAnimation<ShapeData, Path> baseKeyframeAnimation = this.f4771r.m3638a().get(i9);
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation2 = this.f4771r.m3640c().get(i9);
            int i10 = a.f4781b[mask.m5161a().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    if (i9 == 0) {
                        this.f4757d.setColor(ViewCompat.MEASURED_STATE_MASK);
                        this.f4757d.setAlpha(255);
                        canvas.drawRect(this.f4762i, this.f4757d);
                    }
                    if (mask.m5164d()) {
                        m5463n(canvas, matrix, baseKeyframeAnimation, baseKeyframeAnimation2);
                    } else {
                        m5465p(canvas, matrix, baseKeyframeAnimation);
                    }
                } else if (i10 != 3) {
                    if (i10 == 4) {
                        if (mask.m5164d()) {
                            m5461l(canvas, matrix, baseKeyframeAnimation, baseKeyframeAnimation2);
                        } else {
                            m5459j(canvas, matrix, baseKeyframeAnimation, baseKeyframeAnimation2);
                        }
                    }
                } else if (mask.m5164d()) {
                    m5462m(canvas, matrix, baseKeyframeAnimation, baseKeyframeAnimation2);
                } else {
                    m5460k(canvas, matrix, baseKeyframeAnimation, baseKeyframeAnimation2);
                }
            } else if (m5466q()) {
                this.f4757d.setAlpha(255);
                canvas.drawRect(this.f4762i, this.f4757d);
            }
        }
        L2.m12636a("Layer#restoreLayer");
        canvas.restore();
        L2.m12637b("Layer#restoreLayer");
    }

    /* JADX INFO: renamed from: p */
    public final void m5465p(Canvas canvas, Matrix matrix, BaseKeyframeAnimation<ShapeData, Path> baseKeyframeAnimation) {
        this.f4754a.set(baseKeyframeAnimation.mo3607h());
        this.f4754a.transform(matrix);
        canvas.drawPath(this.f4754a, this.f4759f);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m5466q() {
        if (this.f4771r.m3638a().isEmpty()) {
            return false;
        }
        for (int i9 = 0; i9 < this.f4771r.m3639b().size(); i9++) {
            if (this.f4771r.m3639b().get(i9).m5161a() != Mask.a.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    public final void m5467r() {
        if (this.f4775v != null) {
            return;
        }
        if (this.f4774u == null) {
            this.f4775v = Collections.emptyList();
            return;
        }
        this.f4775v = new ArrayList();
        for (BaseLayer baseLayer = this.f4774u; baseLayer != null; baseLayer = baseLayer.f4774u) {
            this.f4775v.add(baseLayer);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m5468s(Canvas canvas) {
        L2.m12636a("Layer#clearLayer");
        RectF rectF = this.f4762i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f4761h);
        L2.m12637b("Layer#clearLayer");
    }

    /* JADX INFO: renamed from: t */
    public abstract void mo5469t(Canvas canvas, Matrix matrix, int i9);

    @Nullable
    /* JADX INFO: renamed from: v */
    public BlurEffect mo5470v() {
        return this.f4770q.m5477a();
    }

    /* JADX INFO: renamed from: w */
    public BlurMaskFilter m5471w(float f9) {
        if (this.f4752B == f9) {
            return this.f4753C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f9 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.f4753C = blurMaskFilter;
        this.f4752B = f9;
        return blurMaskFilter;
    }

    @Nullable
    /* JADX INFO: renamed from: x */
    public DropShadowEffect mo5472x() {
        return this.f4770q.m5479c();
    }

    /* JADX INFO: renamed from: y */
    public Layer2 m5473y() {
        return this.f4770q;
    }

    /* JADX INFO: renamed from: z */
    public boolean m5474z() {
        MaskKeyframeAnimation maskKeyframeAnimation = this.f4771r;
        return (maskKeyframeAnimation == null || maskKeyframeAnimation.m3638a().isEmpty()) ? false : true;
    }

    @Override // p095K4.Content
    /* JADX INFO: renamed from: b */
    public void mo3325b(List<Content> list, List<Content> list2) {
    }

    /* JADX INFO: renamed from: H */
    public void mo5451H(KeyPath keyPath, int i9, List<KeyPath> list, KeyPath keyPath2) {
    }
}
