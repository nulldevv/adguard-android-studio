package p140P4;

import ch.qos.logback.core.CoreConstants;
import com.airbnb.lottie.LottieDrawable;
import p095K4.Content;
import p095K4.ShapeContent;
import p131O4.AnimatableShapeValue;
import p149Q4.BaseLayer;

/* JADX INFO: renamed from: P4.q, reason: use source file name */
/* JADX INFO: compiled from: ShapePath.java */
/* JADX INFO: loaded from: classes2.dex */
public class ShapePath2 implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f4426a;

    /* JADX INFO: renamed from: b */
    public final int f4427b;

    /* JADX INFO: renamed from: c */
    public final AnimatableShapeValue f4428c;

    /* JADX INFO: renamed from: d */
    public final boolean f4429d;

    public ShapePath2(String str, int i9, AnimatableShapeValue animatableShapeValue, boolean z9) {
        this.f4426a = str;
        this.f4427b = i9;
        this.f4428c = animatableShapeValue;
        this.f4429d = z9;
    }

    @Override // p140P4.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo4735a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new ShapeContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public String m5205b() {
        return this.f4426a;
    }

    /* JADX INFO: renamed from: c */
    public AnimatableShapeValue m5206c() {
        return this.f4428c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m5207d() {
        return this.f4429d;
    }

    public String toString() {
        return "ShapePath{name=" + this.f4426a + ", index=" + this.f4427b + CoreConstants.CURLY_RIGHT;
    }
}
