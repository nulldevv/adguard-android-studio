package p146O5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import p156P5.BaseKeyframeAnimation;
import p156P5.TransformKeyframeAnimation;
import p176R5.KeyPath;
import p196T5.Repeater;
import p206U5.BaseLayer;
import p246Y5.MiscUtils;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: O5.p, reason: use source file name */
/* JADX INFO: compiled from: RepeaterContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class RepeaterContent implements DrawingContent, PathContent, GreedyContent, BaseKeyframeAnimation.b, KeyPathElementContent {

    /* JADX INFO: renamed from: a */
    public final Matrix f7916a = new Matrix();

    /* JADX INFO: renamed from: b */
    public final Path f7917b = new Path();

    /* JADX INFO: renamed from: c */
    public final LottieDrawable f7918c;

    /* JADX INFO: renamed from: d */
    public final BaseLayer f7919d;

    /* JADX INFO: renamed from: e */
    public final String f7920e;

    /* JADX INFO: renamed from: f */
    public final boolean f7921f;

    /* JADX INFO: renamed from: g */
    public final BaseKeyframeAnimation<Float, Float> f7922g;

    /* JADX INFO: renamed from: h */
    public final BaseKeyframeAnimation<Float, Float> f7923h;

    /* JADX INFO: renamed from: i */
    public final TransformKeyframeAnimation f7924i;

    /* JADX INFO: renamed from: j */
    public ContentGroup f7925j;

    public RepeaterContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, Repeater repeater) {
        this.f7918c = lottieDrawable;
        this.f7919d = baseLayer;
        this.f7920e = repeater.m11588c();
        this.f7921f = repeater.m11591f();
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m = repeater.m11587b().mo10827m();
        this.f7922g = baseKeyframeAnimationMo10827m;
        baseLayer.m11806i(baseKeyframeAnimationMo10827m);
        baseKeyframeAnimationMo10827m.m9613a(this);
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m2 = repeater.m11589d().mo10827m();
        this.f7923h = baseKeyframeAnimationMo10827m2;
        baseLayer.m11806i(baseKeyframeAnimationMo10827m2);
        baseKeyframeAnimationMo10827m2.m9613a(this);
        TransformKeyframeAnimation transformKeyframeAnimationM10832b = repeater.m11590e().m10832b();
        this.f7924i = transformKeyframeAnimationM10832b;
        transformKeyframeAnimationM10832b.m9669a(baseLayer);
        transformKeyframeAnimationM10832b.m9670b(this);
    }

    @Override // p156P5.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo9237a() {
        this.f7918c.invalidateSelf();
    }

    @Override // p146O5.Content
    /* JADX INFO: renamed from: b */
    public void mo9238b(List<Content> list, List<Content> list2) {
        this.f7925j.mo9238b(list, list2);
    }

    @Override // p176R5.KeyPathElement
    /* JADX INFO: renamed from: c */
    public void mo9239c(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.m13860k(keyPath, i10, list, keyPath2, this);
    }

    @Override // p146O5.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo9240e(RectF rectF, Matrix matrix, boolean z9) {
        this.f7925j.mo9240e(rectF, matrix, z9);
    }

    @Override // p146O5.GreedyContent
    /* JADX INFO: renamed from: f */
    public void mo9263f(ListIterator<Content> listIterator) {
        if (this.f7925j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f7925j = new ContentGroup(this.f7918c, this.f7919d, "Repeater", this.f7921f, arrayList, null);
    }

    @Override // p176R5.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo9242g(T t10, @Nullable LottieValueCallback<T> lottieValueCallback) {
        if (this.f7924i.m9671c(t10, lottieValueCallback)) {
            return;
        }
        if (t10 == LottieProperty.f25734u) {
            this.f7922g.m9626n(lottieValueCallback);
        } else if (t10 == LottieProperty.f25735v) {
            this.f7923h.m9626n(lottieValueCallback);
        }
    }

    @Override // p146O5.Content
    public String getName() {
        return this.f7920e;
    }

    @Override // p146O5.PathContent
    public Path getPath() {
        Path path = this.f7925j.getPath();
        this.f7917b.reset();
        float fFloatValue = this.f7922g.mo9620h().floatValue();
        float fFloatValue2 = this.f7923h.mo9620h().floatValue();
        for (int i10 = ((int) fFloatValue) - 1; i10 >= 0; i10--) {
            this.f7916a.set(this.f7924i.m9675g(i10 + fFloatValue2));
            this.f7917b.addPath(path, this.f7916a);
        }
        return this.f7917b;
    }

    @Override // p146O5.DrawingContent
    /* JADX INFO: renamed from: h */
    public void mo9243h(Canvas canvas, Matrix matrix, int i10) {
        float fFloatValue = this.f7922g.mo9620h().floatValue();
        float fFloatValue2 = this.f7923h.mo9620h().floatValue();
        float fFloatValue3 = this.f7924i.m9677i().mo9620h().floatValue() / 100.0f;
        float fFloatValue4 = this.f7924i.m9673e().mo9620h().floatValue() / 100.0f;
        for (int i11 = ((int) fFloatValue) - 1; i11 >= 0; i11--) {
            this.f7916a.set(matrix);
            float f10 = i11;
            this.f7916a.preConcat(this.f7924i.m9675g(f10 + fFloatValue2));
            this.f7925j.mo9243h(canvas, this.f7916a, (int) (i10 * MiscUtils.m13858i(fFloatValue3, fFloatValue4, f10 / fFloatValue)));
        }
    }
}
