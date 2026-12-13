package p140P4;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import p095K4.Content;
import p095K4.EllipseContent;
import p131O4.AnimatablePointValue;
import p131O4.AnimatableValue;
import p149Q4.BaseLayer;

/* JADX INFO: renamed from: P4.b, reason: use source file name */
/* JADX INFO: compiled from: CircleShape.java */
/* JADX INFO: loaded from: classes2.dex */
public class CircleShape implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f4354a;

    /* JADX INFO: renamed from: b */
    public final AnimatableValue<PointF, PointF> f4355b;

    /* JADX INFO: renamed from: c */
    public final AnimatablePointValue f4356c;

    /* JADX INFO: renamed from: d */
    public final boolean f4357d;

    /* JADX INFO: renamed from: e */
    public final boolean f4358e;

    public CircleShape(String str, AnimatableValue<PointF, PointF> animatableValue, AnimatablePointValue animatablePointValue, boolean z9, boolean z10) {
        this.f4354a = str;
        this.f4355b = animatableValue;
        this.f4356c = animatablePointValue;
        this.f4357d = z9;
        this.f4358e = z10;
    }

    @Override // p140P4.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo4735a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new EllipseContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public String m5131b() {
        return this.f4354a;
    }

    /* JADX INFO: renamed from: c */
    public AnimatableValue<PointF, PointF> m5132c() {
        return this.f4355b;
    }

    /* JADX INFO: renamed from: d */
    public AnimatablePointValue m5133d() {
        return this.f4356c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m5134e() {
        return this.f4358e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m5135f() {
        return this.f4357d;
    }
}
