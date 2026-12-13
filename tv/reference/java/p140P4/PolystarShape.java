package p140P4;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import p095K4.Content;
import p095K4.PolystarContent;
import p131O4.AnimatableFloatValue;
import p131O4.AnimatableValue;
import p149Q4.BaseLayer;

/* JADX INFO: renamed from: P4.j, reason: use source file name */
/* JADX INFO: compiled from: PolystarShape.java */
/* JADX INFO: loaded from: classes2.dex */
public class PolystarShape implements ContentModel {

    /* JADX INFO: renamed from: a */
    public final String f4391a;

    /* JADX INFO: renamed from: b */
    public final a f4392b;

    /* JADX INFO: renamed from: c */
    public final AnimatableFloatValue f4393c;

    /* JADX INFO: renamed from: d */
    public final AnimatableValue<PointF, PointF> f4394d;

    /* JADX INFO: renamed from: e */
    public final AnimatableFloatValue f4395e;

    /* JADX INFO: renamed from: f */
    public final AnimatableFloatValue f4396f;

    /* JADX INFO: renamed from: g */
    public final AnimatableFloatValue f4397g;

    /* JADX INFO: renamed from: h */
    public final AnimatableFloatValue f4398h;

    /* JADX INFO: renamed from: i */
    public final AnimatableFloatValue f4399i;

    /* JADX INFO: renamed from: j */
    public final boolean f4400j;

    /* JADX INFO: renamed from: k */
    public final boolean f4401k;

    /* JADX INFO: renamed from: P4.j$a */
    /* JADX INFO: compiled from: PolystarShape.java */
    public enum a {
        STAR(1),
        POLYGON(2);

        private final int value;

        a(int i9) {
            this.value = i9;
        }

        public static a forValue(int i9) {
            for (a aVar : values()) {
                if (aVar.value == i9) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public PolystarShape(String str, a aVar, AnimatableFloatValue animatableFloatValue, AnimatableValue<PointF, PointF> animatableValue, AnimatableFloatValue animatableFloatValue2, AnimatableFloatValue animatableFloatValue3, AnimatableFloatValue animatableFloatValue4, AnimatableFloatValue animatableFloatValue5, AnimatableFloatValue animatableFloatValue6, boolean z9, boolean z10) {
        this.f4391a = str;
        this.f4392b = aVar;
        this.f4393c = animatableFloatValue;
        this.f4394d = animatableValue;
        this.f4395e = animatableFloatValue2;
        this.f4396f = animatableFloatValue3;
        this.f4397g = animatableFloatValue4;
        this.f4398h = animatableFloatValue5;
        this.f4399i = animatableFloatValue6;
        this.f4400j = z9;
        this.f4401k = z10;
    }

    @Override // p140P4.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo4735a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new PolystarContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public AnimatableFloatValue m5168b() {
        return this.f4396f;
    }

    /* JADX INFO: renamed from: c */
    public AnimatableFloatValue m5169c() {
        return this.f4398h;
    }

    /* JADX INFO: renamed from: d */
    public String m5170d() {
        return this.f4391a;
    }

    /* JADX INFO: renamed from: e */
    public AnimatableFloatValue m5171e() {
        return this.f4397g;
    }

    /* JADX INFO: renamed from: f */
    public AnimatableFloatValue m5172f() {
        return this.f4399i;
    }

    /* JADX INFO: renamed from: g */
    public AnimatableFloatValue m5173g() {
        return this.f4393c;
    }

    /* JADX INFO: renamed from: h */
    public AnimatableValue<PointF, PointF> m5174h() {
        return this.f4394d;
    }

    /* JADX INFO: renamed from: i */
    public AnimatableFloatValue m5175i() {
        return this.f4395e;
    }

    /* JADX INFO: renamed from: j */
    public a m5176j() {
        return this.f4392b;
    }

    /* JADX INFO: renamed from: k */
    public boolean m5177k() {
        return this.f4400j;
    }

    /* JADX INFO: renamed from: l */
    public boolean m5178l() {
        return this.f4401k;
    }
}
