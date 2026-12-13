package p095K4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import java.util.ArrayList;
import java.util.List;
import p086J4.LPaint;
import p104L4.BaseKeyframeAnimation;
import p104L4.TransformKeyframeAnimation;
import p122N4.KeyPath;
import p122N4.KeyPathElement;
import p131O4.AnimatableTransform;
import p140P4.ContentModel;
import p140P4.ShapeGroup;
import p149Q4.BaseLayer;
import p185U4.Utils2;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: K4.d, reason: use source file name */
/* JADX INFO: compiled from: ContentGroup.java */
/* JADX INFO: loaded from: classes2.dex */
public class ContentGroup implements DrawingContent, PathContent, BaseKeyframeAnimation.b, KeyPathElement {

    /* JADX INFO: renamed from: a */
    public final Paint f2644a;

    /* JADX INFO: renamed from: b */
    public final RectF f2645b;

    /* JADX INFO: renamed from: c */
    public final Matrix f2646c;

    /* JADX INFO: renamed from: d */
    public final Path f2647d;

    /* JADX INFO: renamed from: e */
    public final RectF f2648e;

    /* JADX INFO: renamed from: f */
    public final String f2649f;

    /* JADX INFO: renamed from: g */
    public final boolean f2650g;

    /* JADX INFO: renamed from: h */
    public final List<Content> f2651h;

    /* JADX INFO: renamed from: i */
    public final LottieDrawable f2652i;

    /* JADX INFO: renamed from: j */
    @Nullable
    public List<PathContent> f2653j;

    /* JADX INFO: renamed from: k */
    @Nullable
    public TransformKeyframeAnimation f2654k;

    public ContentGroup(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeGroup shapeGroup) {
        this(lottieDrawable, baseLayer, shapeGroup.m5203c(), shapeGroup.m5204d(), m3336f(lottieDrawable, baseLayer, shapeGroup.m5202b()), m3337i(shapeGroup.m5202b()));
    }

    /* JADX INFO: renamed from: f */
    public static List<Content> m3336f(LottieDrawable lottieDrawable, BaseLayer baseLayer, List<ContentModel> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i9 = 0; i9 < list.size(); i9++) {
            Content contentMo4735a = list.get(i9).mo4735a(lottieDrawable, baseLayer);
            if (contentMo4735a != null) {
                arrayList.add(contentMo4735a);
            }
        }
        return arrayList;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public static AnimatableTransform m3337i(List<ContentModel> list) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            ContentModel contentModel = list.get(i9);
            if (contentModel instanceof AnimatableTransform) {
                return (AnimatableTransform) contentModel;
            }
        }
        return null;
    }

    @Override // p104L4.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo3324a() {
        this.f2652i.invalidateSelf();
    }

    @Override // p095K4.Content
    /* JADX INFO: renamed from: b */
    public void mo3325b(List<Content> list, List<Content> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f2651h.size());
        arrayList.addAll(list);
        for (int size = this.f2651h.size() - 1; size >= 0; size--) {
            Content content = this.f2651h.get(size);
            content.mo3325b(arrayList, this.f2651h.subList(0, size));
            arrayList.add(content);
        }
    }

    @Override // p122N4.KeyPathElement
    /* JADX INFO: renamed from: c */
    public void mo3326c(KeyPath keyPath, int i9, List<KeyPath> list, KeyPath keyPath2) {
        if (keyPath.m4560g(getName(), i9) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                keyPath2 = keyPath2.m4554a(getName());
                if (keyPath.m4556c(getName(), i9)) {
                    list.add(keyPath2.m4562i(this));
                }
            }
            if (keyPath.m4561h(getName(), i9)) {
                int iM4558e = i9 + keyPath.m4558e(getName(), i9);
                for (int i10 = 0; i10 < this.f2651h.size(); i10++) {
                    Content content = this.f2651h.get(i10);
                    if (content instanceof KeyPathElement) {
                        ((KeyPathElement) content).mo3326c(keyPath, iM4558e, list, keyPath2);
                    }
                }
            }
        }
    }

    @Override // p095K4.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo3327e(RectF rectF, Matrix matrix, boolean z9) {
        this.f2646c.set(matrix);
        TransformKeyframeAnimation transformKeyframeAnimation = this.f2654k;
        if (transformKeyframeAnimation != null) {
            this.f2646c.preConcat(transformKeyframeAnimation.m3661f());
        }
        this.f2648e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f2651h.size() - 1; size >= 0; size--) {
            Content content = this.f2651h.get(size);
            if (content instanceof DrawingContent) {
                ((DrawingContent) content).mo3327e(this.f2648e, this.f2646c, z9);
                rectF.union(this.f2648e);
            }
        }
    }

    @Override // p122N4.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo3329g(T t9, @Nullable LottieValueCallback<T> lottieValueCallback) {
        TransformKeyframeAnimation transformKeyframeAnimation = this.f2654k;
        if (transformKeyframeAnimation != null) {
            transformKeyframeAnimation.m3658c(t9, lottieValueCallback);
        }
    }

    @Override // p095K4.Content
    public String getName() {
        return this.f2649f;
    }

    @Override // p095K4.PathContent
    public Path getPath() {
        this.f2646c.reset();
        TransformKeyframeAnimation transformKeyframeAnimation = this.f2654k;
        if (transformKeyframeAnimation != null) {
            this.f2646c.set(transformKeyframeAnimation.m3661f());
        }
        this.f2647d.reset();
        if (this.f2650g) {
            return this.f2647d;
        }
        for (int size = this.f2651h.size() - 1; size >= 0; size--) {
            Content content = this.f2651h.get(size);
            if (content instanceof PathContent) {
                this.f2647d.addPath(((PathContent) content).getPath(), this.f2646c);
            }
        }
        return this.f2647d;
    }

    @Override // p095K4.DrawingContent
    /* JADX INFO: renamed from: h */
    public void mo3330h(Canvas canvas, Matrix matrix, int i9) {
        if (this.f2650g) {
            return;
        }
        this.f2646c.set(matrix);
        TransformKeyframeAnimation transformKeyframeAnimation = this.f2654k;
        if (transformKeyframeAnimation != null) {
            this.f2646c.preConcat(transformKeyframeAnimation.m3661f());
            i9 = (int) (((((this.f2654k.m3663h() == null ? 100 : this.f2654k.m3663h().mo3607h().intValue()) / 100.0f) * i9) / 255.0f) * 255.0f);
        }
        boolean z9 = this.f2652i.m12546b0() && m3340l() && i9 != 255;
        if (z9) {
            this.f2645b.set(0.0f, 0.0f, 0.0f, 0.0f);
            mo3327e(this.f2645b, this.f2646c, true);
            this.f2644a.setAlpha(i9);
            Utils2.m6582m(canvas, this.f2645b, this.f2644a);
        }
        if (z9) {
            i9 = 255;
        }
        for (int size = this.f2651h.size() - 1; size >= 0; size--) {
            Content content = this.f2651h.get(size);
            if (content instanceof DrawingContent) {
                ((DrawingContent) content).mo3330h(canvas, this.f2646c, i9);
            }
        }
        if (z9) {
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: j */
    public List<PathContent> m3338j() {
        if (this.f2653j == null) {
            this.f2653j = new ArrayList();
            for (int i9 = 0; i9 < this.f2651h.size(); i9++) {
                Content content = this.f2651h.get(i9);
                if (content instanceof PathContent) {
                    this.f2653j.add((PathContent) content);
                }
            }
        }
        return this.f2653j;
    }

    /* JADX INFO: renamed from: k */
    public Matrix m3339k() {
        TransformKeyframeAnimation transformKeyframeAnimation = this.f2654k;
        if (transformKeyframeAnimation != null) {
            return transformKeyframeAnimation.m3661f();
        }
        this.f2646c.reset();
        return this.f2646c;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m3340l() {
        int i9 = 0;
        for (int i10 = 0; i10 < this.f2651h.size(); i10++) {
            if ((this.f2651h.get(i10) instanceof DrawingContent) && (i9 = i9 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    public ContentGroup(LottieDrawable lottieDrawable, BaseLayer baseLayer, String str, boolean z9, List<Content> list, @Nullable AnimatableTransform animatableTransform) {
        this.f2644a = new LPaint();
        this.f2645b = new RectF();
        this.f2646c = new Matrix();
        this.f2647d = new Path();
        this.f2648e = new RectF();
        this.f2649f = str;
        this.f2652i = lottieDrawable;
        this.f2650g = z9;
        this.f2651h = list;
        if (animatableTransform != null) {
            TransformKeyframeAnimation transformKeyframeAnimationM4736b = animatableTransform.m4736b();
            this.f2654k = transformKeyframeAnimationM4736b;
            transformKeyframeAnimationM4736b.m3656a(baseLayer);
            this.f2654k.m3657b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            Content content = list.get(size);
            if (content instanceof GreedyContent) {
                arrayList.add((GreedyContent) content);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((GreedyContent) arrayList.get(size2)).mo3350f(list.listIterator(list.size()));
        }
    }
}
