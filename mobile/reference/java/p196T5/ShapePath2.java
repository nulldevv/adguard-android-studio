package p196T5;

import ch.qos.logback.core.CoreConstants;
import com.airbnb.lottie.LottieDrawable;
import p146O5.Content;
import p146O5.ShapeContent;
import p186S5.AnimatableShapeValue;
import p206U5.BaseLayer;

/* JADX INFO: renamed from: T5.q, reason: use source file name */
/* JADX INFO: compiled from: ShapePath.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapePath2 implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f10094a;

    /* JADX INFO: renamed from: b */
    public final int f10095b;

    /* JADX INFO: renamed from: c */
    public final AnimatableShapeValue f10096c;

    /* JADX INFO: renamed from: d */
    public final boolean f10097d;

    public ShapePath2(String str, int i10, AnimatableShapeValue animatableShapeValue, boolean z9) {
        this.f10094a = str;
        this.f10095b = i10;
        this.f10096c = animatableShapeValue;
        this.f10097d = z9;
    }

    @Override // p196T5.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo10831a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new ShapeContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public String m11608b() {
        return this.f10094a;
    }

    /* JADX INFO: renamed from: c */
    public AnimatableShapeValue m11609c() {
        return this.f10096c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m11610d() {
        return this.f10097d;
    }

    public String toString() {
        return "ShapePath{name=" + this.f10094a + ", index=" + this.f10095b + CoreConstants.CURLY_RIGHT;
    }
}
