package p196T5;

import android.graphics.PointF;
import ch.qos.logback.core.CoreConstants;
import com.airbnb.lottie.LottieDrawable;
import p146O5.Content;
import p146O5.RectangleContent;
import p186S5.AnimatableFloatValue;
import p186S5.AnimatableValue;
import p206U5.BaseLayer;

/* JADX INFO: renamed from: T5.k, reason: use source file name */
/* JADX INFO: compiled from: RectangleShape.java */
/* JADX INFO: loaded from: classes2.dex */
public class RectangleShape implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f10070a;

    /* JADX INFO: renamed from: b */
    public final AnimatableValue<PointF, PointF> f10071b;

    /* JADX INFO: renamed from: c */
    public final AnimatableValue<PointF, PointF> f10072c;

    /* JADX INFO: renamed from: d */
    public final AnimatableFloatValue f10073d;

    /* JADX INFO: renamed from: e */
    public final boolean f10074e;

    public RectangleShape(String str, AnimatableValue<PointF, PointF> animatableValue, AnimatableValue<PointF, PointF> animatableValue2, AnimatableFloatValue animatableFloatValue, boolean z9) {
        this.f10070a = str;
        this.f10071b = animatableValue;
        this.f10072c = animatableValue2;
        this.f10073d = animatableFloatValue;
        this.f10074e = z9;
    }

    @Override // p196T5.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo10831a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new RectangleContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public AnimatableFloatValue m11582b() {
        return this.f10073d;
    }

    /* JADX INFO: renamed from: c */
    public String m11583c() {
        return this.f10070a;
    }

    /* JADX INFO: renamed from: d */
    public AnimatableValue<PointF, PointF> m11584d() {
        return this.f10071b;
    }

    /* JADX INFO: renamed from: e */
    public AnimatableValue<PointF, PointF> m11585e() {
        return this.f10072c;
    }

    /* JADX INFO: renamed from: f */
    public boolean m11586f() {
        return this.f10074e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f10071b + ", size=" + this.f10072c + CoreConstants.CURLY_RIGHT;
    }
}
