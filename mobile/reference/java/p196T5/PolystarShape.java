package p196T5;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import p146O5.Content;
import p146O5.PolystarContent;
import p186S5.AnimatableFloatValue;
import p186S5.AnimatableValue;
import p206U5.BaseLayer;

/* JADX INFO: renamed from: T5.j, reason: use source file name */
/* JADX INFO: compiled from: PolystarShape.java */
/* JADX INFO: loaded from: classes2.dex */
public class PolystarShape implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f10059a;

    /* JADX INFO: renamed from: b */
    public final a f10060b;

    /* JADX INFO: renamed from: c */
    public final AnimatableFloatValue f10061c;

    /* JADX INFO: renamed from: d */
    public final AnimatableValue<PointF, PointF> f10062d;

    /* JADX INFO: renamed from: e */
    public final AnimatableFloatValue f10063e;

    /* JADX INFO: renamed from: f */
    public final AnimatableFloatValue f10064f;

    /* JADX INFO: renamed from: g */
    public final AnimatableFloatValue f10065g;

    /* JADX INFO: renamed from: h */
    public final AnimatableFloatValue f10066h;

    /* JADX INFO: renamed from: i */
    public final AnimatableFloatValue f10067i;

    /* JADX INFO: renamed from: j */
    public final boolean f10068j;

    /* JADX INFO: renamed from: k */
    public final boolean f10069k;

    /* JADX INFO: renamed from: T5.j$a */
    /* JADX INFO: compiled from: PolystarShape.java */
    public enum a {
        STAR(1),
        POLYGON(2);

        private final int value;

        a(int i10) {
            this.value = i10;
        }

        public static a forValue(int i10) {
            for (a aVar : values()) {
                if (aVar.value == i10) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public PolystarShape(String str, a aVar, AnimatableFloatValue animatableFloatValue, AnimatableValue<PointF, PointF> animatableValue, AnimatableFloatValue animatableFloatValue2, AnimatableFloatValue animatableFloatValue3, AnimatableFloatValue animatableFloatValue4, AnimatableFloatValue animatableFloatValue5, AnimatableFloatValue animatableFloatValue6, boolean z9, boolean z10) {
        this.f10059a = str;
        this.f10060b = aVar;
        this.f10061c = animatableFloatValue;
        this.f10062d = animatableValue;
        this.f10063e = animatableFloatValue2;
        this.f10064f = animatableFloatValue3;
        this.f10065g = animatableFloatValue4;
        this.f10066h = animatableFloatValue5;
        this.f10067i = animatableFloatValue6;
        this.f10068j = z9;
        this.f10069k = z10;
    }

    @Override // p196T5.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo10831a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new PolystarContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public AnimatableFloatValue m11571b() {
        return this.f10064f;
    }

    /* JADX INFO: renamed from: c */
    public AnimatableFloatValue m11572c() {
        return this.f10066h;
    }

    /* JADX INFO: renamed from: d */
    public String m11573d() {
        return this.f10059a;
    }

    /* JADX INFO: renamed from: e */
    public AnimatableFloatValue m11574e() {
        return this.f10065g;
    }

    /* JADX INFO: renamed from: f */
    public AnimatableFloatValue m11575f() {
        return this.f10067i;
    }

    /* JADX INFO: renamed from: g */
    public AnimatableFloatValue m11576g() {
        return this.f10061c;
    }

    /* JADX INFO: renamed from: h */
    public AnimatableValue<PointF, PointF> m11577h() {
        return this.f10062d;
    }

    /* JADX INFO: renamed from: i */
    public AnimatableFloatValue m11578i() {
        return this.f10063e;
    }

    /* JADX INFO: renamed from: j */
    public a m11579j() {
        return this.f10060b;
    }

    /* JADX INFO: renamed from: k */
    public boolean m11580k() {
        return this.f10068j;
    }

    /* JADX INFO: renamed from: l */
    public boolean m11581l() {
        return this.f10069k;
    }
}
