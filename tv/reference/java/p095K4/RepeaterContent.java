package p095K4;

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
import p104L4.BaseKeyframeAnimation;
import p104L4.TransformKeyframeAnimation;
import p122N4.KeyPath;
import p140P4.Repeater;
import p149Q4.BaseLayer;
import p185U4.MiscUtils;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: K4.p, reason: use source file name */
/* JADX INFO: compiled from: RepeaterContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class RepeaterContent implements DrawingContent, PathContent, GreedyContent, BaseKeyframeAnimation.b, KeyPathElementContent {

    /* JADX INFO: renamed from: a */
    public final Matrix f2742a = new Matrix();

    /* JADX INFO: renamed from: b */
    public final Path f2743b = new Path();

    /* JADX INFO: renamed from: c */
    public final LottieDrawable f2744c;

    /* JADX INFO: renamed from: d */
    public final BaseLayer f2745d;

    /* JADX INFO: renamed from: e */
    public final String f2746e;

    /* JADX INFO: renamed from: f */
    public final boolean f2747f;

    /* JADX INFO: renamed from: g */
    public final BaseKeyframeAnimation<Float, Float> f2748g;

    /* JADX INFO: renamed from: h */
    public final BaseKeyframeAnimation<Float, Float> f2749h;

    /* JADX INFO: renamed from: i */
    public final TransformKeyframeAnimation f2750i;

    /* JADX INFO: renamed from: j */
    public ContentGroup f2751j;

    public RepeaterContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, Repeater repeater) {
        this.f2744c = lottieDrawable;
        this.f2745d = baseLayer;
        this.f2746e = repeater.m5185c();
        this.f2747f = repeater.m5188f();
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m = repeater.m5184b().mo4731m();
        this.f2748g = baseKeyframeAnimationMo4731m;
        baseLayer.m5458i(baseKeyframeAnimationMo4731m);
        baseKeyframeAnimationMo4731m.m3600a(this);
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m2 = repeater.m5186d().mo4731m();
        this.f2749h = baseKeyframeAnimationMo4731m2;
        baseLayer.m5458i(baseKeyframeAnimationMo4731m2);
        baseKeyframeAnimationMo4731m2.m3600a(this);
        TransformKeyframeAnimation transformKeyframeAnimationM4736b = repeater.m5187e().m4736b();
        this.f2750i = transformKeyframeAnimationM4736b;
        transformKeyframeAnimationM4736b.m3656a(baseLayer);
        transformKeyframeAnimationM4736b.m3657b(this);
    }

    @Override // p104L4.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo3324a() {
        this.f2744c.invalidateSelf();
    }

    @Override // p095K4.Content
    /* JADX INFO: renamed from: b */
    public void mo3325b(List<Content> list, List<Content> list2) {
        this.f2751j.mo3325b(list, list2);
    }

    @Override // p122N4.KeyPathElement
    /* JADX INFO: renamed from: c */
    public void mo3326c(KeyPath keyPath, int i9, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.m6569k(keyPath, i9, list, keyPath2, this);
    }

    @Override // p095K4.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo3327e(RectF rectF, Matrix matrix, boolean z9) {
        this.f2751j.mo3327e(rectF, matrix, z9);
    }

    @Override // p095K4.GreedyContent
    /* JADX INFO: renamed from: f */
    public void mo3350f(ListIterator<Content> listIterator) {
        if (this.f2751j != null) {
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
        this.f2751j = new ContentGroup(this.f2744c, this.f2745d, "Repeater", this.f2747f, arrayList, null);
    }

    @Override // p122N4.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo3329g(T t9, @Nullable LottieValueCallback<T> lottieValueCallback) {
        if (this.f2750i.m3658c(t9, lottieValueCallback)) {
            return;
        }
        if (t9 == LottieProperty.f11347u) {
            this.f2748g.m3613n(lottieValueCallback);
        } else if (t9 == LottieProperty.f11348v) {
            this.f2749h.m3613n(lottieValueCallback);
        }
    }

    @Override // p095K4.Content
    public String getName() {
        return this.f2746e;
    }

    @Override // p095K4.PathContent
    public Path getPath() {
        Path path = this.f2751j.getPath();
        this.f2743b.reset();
        float fFloatValue = this.f2748g.mo3607h().floatValue();
        float fFloatValue2 = this.f2749h.mo3607h().floatValue();
        for (int i9 = ((int) fFloatValue) - 1; i9 >= 0; i9--) {
            this.f2742a.set(this.f2750i.m3662g(i9 + fFloatValue2));
            this.f2743b.addPath(path, this.f2742a);
        }
        return this.f2743b;
    }

    @Override // p095K4.DrawingContent
    /* JADX INFO: renamed from: h */
    public void mo3330h(Canvas canvas, Matrix matrix, int i9) {
        float fFloatValue = this.f2748g.mo3607h().floatValue();
        float fFloatValue2 = this.f2749h.mo3607h().floatValue();
        float fFloatValue3 = this.f2750i.m3664i().mo3607h().floatValue() / 100.0f;
        float fFloatValue4 = this.f2750i.m3660e().mo3607h().floatValue() / 100.0f;
        for (int i10 = ((int) fFloatValue) - 1; i10 >= 0; i10--) {
            this.f2742a.set(matrix);
            float f9 = i10;
            this.f2742a.preConcat(this.f2750i.m3662g(f9 + fFloatValue2));
            this.f2751j.mo3330h(canvas, this.f2742a, (int) (i9 * MiscUtils.m6567i(fFloatValue3, fFloatValue4, f9 / fFloatValue)));
        }
    }
}
