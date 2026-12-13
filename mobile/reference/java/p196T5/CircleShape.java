package p196T5;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import p146O5.Content;
import p146O5.EllipseContent;
import p186S5.AnimatablePointValue;
import p186S5.AnimatableValue;
import p206U5.BaseLayer;

/* JADX INFO: renamed from: T5.b, reason: use source file name */
/* JADX INFO: compiled from: CircleShape.java */
/* JADX INFO: loaded from: classes2.dex */
public class CircleShape implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f10022a;

    /* JADX INFO: renamed from: b */
    public final AnimatableValue<PointF, PointF> f10023b;

    /* JADX INFO: renamed from: c */
    public final AnimatablePointValue f10024c;

    /* JADX INFO: renamed from: d */
    public final boolean f10025d;

    /* JADX INFO: renamed from: e */
    public final boolean f10026e;

    public CircleShape(String str, AnimatableValue<PointF, PointF> animatableValue, AnimatablePointValue animatablePointValue, boolean z9, boolean z10) {
        this.f10022a = str;
        this.f10023b = animatableValue;
        this.f10024c = animatablePointValue;
        this.f10025d = z9;
        this.f10026e = z10;
    }

    @Override // p196T5.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo10831a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new EllipseContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public String m11534b() {
        return this.f10022a;
    }

    /* JADX INFO: renamed from: c */
    public AnimatableValue<PointF, PointF> m11535c() {
        return this.f10023b;
    }

    /* JADX INFO: renamed from: d */
    public AnimatablePointValue m11536d() {
        return this.f10024c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m11537e() {
        return this.f10026e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m11538f() {
        return this.f10025d;
    }
}
