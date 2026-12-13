package p146O5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import java.util.ArrayList;
import java.util.List;
import p136N5.LPaint;
import p156P5.BaseKeyframeAnimation;
import p156P5.TransformKeyframeAnimation;
import p176R5.KeyPath;
import p176R5.KeyPathElement;
import p186S5.AnimatableTransform;
import p196T5.ContentModel;
import p196T5.ShapeGroup;
import p206U5.BaseLayer;
import p246Y5.Utils2;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: O5.d, reason: use source file name */
/* JADX INFO: compiled from: ContentGroup.java */
/* JADX INFO: loaded from: classes2.dex */
public class ContentGroup implements DrawingContent, PathContent, BaseKeyframeAnimation.b, KeyPathElement {

    /* JADX INFO: renamed from: a */
    public final Paint f7818a;

    /* JADX INFO: renamed from: b */
    public final RectF f7819b;

    /* JADX INFO: renamed from: c */
    public final Matrix f7820c;

    /* JADX INFO: renamed from: d */
    public final Path f7821d;

    /* JADX INFO: renamed from: e */
    public final RectF f7822e;

    /* JADX INFO: renamed from: f */
    public final String f7823f;

    /* JADX INFO: renamed from: g */
    public final boolean f7824g;

    /* JADX INFO: renamed from: h */
    public final List<Content> f7825h;

    /* JADX INFO: renamed from: i */
    public final LottieDrawable f7826i;

    /* JADX INFO: renamed from: j */
    @Nullable
    public List<PathContent> f7827j;

    /* JADX INFO: renamed from: k */
    @Nullable
    public TransformKeyframeAnimation f7828k;

    public ContentGroup(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeGroup shapeGroup) {
        this(lottieDrawable, baseLayer, shapeGroup.m11606c(), shapeGroup.m11607d(), m9249f(lottieDrawable, baseLayer, shapeGroup.m11605b()), m9250i(shapeGroup.m11605b()));
    }

    /* JADX INFO: renamed from: f */
    public static List<Content> m9249f(LottieDrawable lottieDrawable, BaseLayer baseLayer, List<ContentModel> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            Content contentMo10831a = list.get(i10).mo10831a(lottieDrawable, baseLayer);
            if (contentMo10831a != null) {
                arrayList.add(contentMo10831a);
            }
        }
        return arrayList;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public static AnimatableTransform m9250i(List<ContentModel> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            ContentModel contentModel = list.get(i10);
            if (contentModel instanceof AnimatableTransform) {
                return (AnimatableTransform) contentModel;
            }
        }
        return null;
    }

    @Override // p156P5.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo9237a() {
        this.f7826i.invalidateSelf();
    }

    @Override // p146O5.Content
    /* JADX INFO: renamed from: b */
    public void mo9238b(List<Content> list, List<Content> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f7825h.size());
        arrayList.addAll(list);
        for (int size = this.f7825h.size() - 1; size >= 0; size--) {
            Content content = this.f7825h.get(size);
            content.mo9238b(arrayList, this.f7825h.subList(0, size));
            arrayList.add(content);
        }
    }

    @Override // p176R5.KeyPathElement
    /* JADX INFO: renamed from: c */
    public void mo9239c(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2) {
        if (keyPath.m10356g(getName(), i10) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                keyPath2 = keyPath2.m10350a(getName());
                if (keyPath.m10352c(getName(), i10)) {
                    list.add(keyPath2.m10358i(this));
                }
            }
            if (keyPath.m10357h(getName(), i10)) {
                int iM10354e = i10 + keyPath.m10354e(getName(), i10);
                for (int i11 = 0; i11 < this.f7825h.size(); i11++) {
                    Content content = this.f7825h.get(i11);
                    if (content instanceof KeyPathElement) {
                        ((KeyPathElement) content).mo9239c(keyPath, iM10354e, list, keyPath2);
                    }
                }
            }
        }
    }

    @Override // p146O5.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo9240e(RectF rectF, Matrix matrix, boolean z9) {
        this.f7820c.set(matrix);
        TransformKeyframeAnimation transformKeyframeAnimation = this.f7828k;
        if (transformKeyframeAnimation != null) {
            this.f7820c.preConcat(transformKeyframeAnimation.m9674f());
        }
        this.f7822e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f7825h.size() - 1; size >= 0; size--) {
            Content content = this.f7825h.get(size);
            if (content instanceof DrawingContent) {
                ((DrawingContent) content).mo9240e(this.f7822e, this.f7820c, z9);
                rectF.union(this.f7822e);
            }
        }
    }

    @Override // p176R5.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo9242g(T t10, @Nullable LottieValueCallback<T> lottieValueCallback) {
        TransformKeyframeAnimation transformKeyframeAnimation = this.f7828k;
        if (transformKeyframeAnimation != null) {
            transformKeyframeAnimation.m9671c(t10, lottieValueCallback);
        }
    }

    @Override // p146O5.Content
    public String getName() {
        return this.f7823f;
    }

    @Override // p146O5.PathContent
    public Path getPath() {
        this.f7820c.reset();
        TransformKeyframeAnimation transformKeyframeAnimation = this.f7828k;
        if (transformKeyframeAnimation != null) {
            this.f7820c.set(transformKeyframeAnimation.m9674f());
        }
        this.f7821d.reset();
        if (this.f7824g) {
            return this.f7821d;
        }
        for (int size = this.f7825h.size() - 1; size >= 0; size--) {
            Content content = this.f7825h.get(size);
            if (content instanceof PathContent) {
                this.f7821d.addPath(((PathContent) content).getPath(), this.f7820c);
            }
        }
        return this.f7821d;
    }

    @Override // p146O5.DrawingContent
    /* JADX INFO: renamed from: h */
    public void mo9243h(Canvas canvas, Matrix matrix, int i10) {
        if (this.f7824g) {
            return;
        }
        this.f7820c.set(matrix);
        TransformKeyframeAnimation transformKeyframeAnimation = this.f7828k;
        if (transformKeyframeAnimation != null) {
            this.f7820c.preConcat(transformKeyframeAnimation.m9674f());
            i10 = (int) (((((this.f7828k.m9676h() == null ? 100 : this.f7828k.m9676h().mo9620h().intValue()) / 100.0f) * i10) / 255.0f) * 255.0f);
        }
        boolean z9 = this.f7826i.m24523b0() && m9253l() && i10 != 255;
        if (z9) {
            this.f7819b.set(0.0f, 0.0f, 0.0f, 0.0f);
            mo9240e(this.f7819b, this.f7820c, true);
            this.f7818a.setAlpha(i10);
            Utils2.m13873m(canvas, this.f7819b, this.f7818a);
        }
        if (z9) {
            i10 = 255;
        }
        for (int size = this.f7825h.size() - 1; size >= 0; size--) {
            Content content = this.f7825h.get(size);
            if (content instanceof DrawingContent) {
                ((DrawingContent) content).mo9243h(canvas, this.f7820c, i10);
            }
        }
        if (z9) {
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: j */
    public List<PathContent> m9251j() {
        if (this.f7827j == null) {
            this.f7827j = new ArrayList();
            for (int i10 = 0; i10 < this.f7825h.size(); i10++) {
                Content content = this.f7825h.get(i10);
                if (content instanceof PathContent) {
                    this.f7827j.add((PathContent) content);
                }
            }
        }
        return this.f7827j;
    }

    /* JADX INFO: renamed from: k */
    public Matrix m9252k() {
        TransformKeyframeAnimation transformKeyframeAnimation = this.f7828k;
        if (transformKeyframeAnimation != null) {
            return transformKeyframeAnimation.m9674f();
        }
        this.f7820c.reset();
        return this.f7820c;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m9253l() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f7825h.size(); i11++) {
            if ((this.f7825h.get(i11) instanceof DrawingContent) && (i10 = i10 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    public ContentGroup(LottieDrawable lottieDrawable, BaseLayer baseLayer, String str, boolean z9, List<Content> list, @Nullable AnimatableTransform animatableTransform) {
        this.f7818a = new LPaint();
        this.f7819b = new RectF();
        this.f7820c = new Matrix();
        this.f7821d = new Path();
        this.f7822e = new RectF();
        this.f7823f = str;
        this.f7826i = lottieDrawable;
        this.f7824g = z9;
        this.f7825h = list;
        if (animatableTransform != null) {
            TransformKeyframeAnimation transformKeyframeAnimationM10832b = animatableTransform.m10832b();
            this.f7828k = transformKeyframeAnimationM10832b;
            transformKeyframeAnimationM10832b.m9669a(baseLayer);
            this.f7828k.m9670b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            Content content = list.get(size);
            if (content instanceof GreedyContent) {
                arrayList.add((GreedyContent) content);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((GreedyContent) arrayList.get(size2)).mo9263f(list.listIterator(list.size()));
        }
    }
}
