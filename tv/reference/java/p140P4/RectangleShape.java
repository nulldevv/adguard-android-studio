package p140P4;

import android.graphics.PointF;
import ch.qos.logback.core.CoreConstants;
import com.airbnb.lottie.LottieDrawable;
import p095K4.Content;
import p095K4.RectangleContent;
import p131O4.AnimatableFloatValue;
import p131O4.AnimatableValue;
import p149Q4.BaseLayer;

/* JADX INFO: renamed from: P4.k, reason: use source file name */
/* JADX INFO: compiled from: RectangleShape.java */
/* JADX INFO: loaded from: classes2.dex */
public class RectangleShape implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f4402a;

    /* JADX INFO: renamed from: b */
    public final AnimatableValue<PointF, PointF> f4403b;

    /* JADX INFO: renamed from: c */
    public final AnimatableValue<PointF, PointF> f4404c;

    /* JADX INFO: renamed from: d */
    public final AnimatableFloatValue f4405d;

    /* JADX INFO: renamed from: e */
    public final boolean f4406e;

    public RectangleShape(String str, AnimatableValue<PointF, PointF> animatableValue, AnimatableValue<PointF, PointF> animatableValue2, AnimatableFloatValue animatableFloatValue, boolean z9) {
        this.f4402a = str;
        this.f4403b = animatableValue;
        this.f4404c = animatableValue2;
        this.f4405d = animatableFloatValue;
        this.f4406e = z9;
    }

    @Override // p140P4.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo4735a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new RectangleContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public AnimatableFloatValue m5179b() {
        return this.f4405d;
    }

    /* JADX INFO: renamed from: c */
    public String m5180c() {
        return this.f4402a;
    }

    /* JADX INFO: renamed from: d */
    public AnimatableValue<PointF, PointF> m5181d() {
        return this.f4403b;
    }

    /* JADX INFO: renamed from: e */
    public AnimatableValue<PointF, PointF> m5182e() {
        return this.f4404c;
    }

    /* JADX INFO: renamed from: f */
    public boolean m5183f() {
        return this.f4406e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f4403b + ", size=" + this.f4404c + CoreConstants.CURLY_RIGHT;
    }
}
